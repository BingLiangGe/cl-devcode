/**
 * Title: pickupdispatchbinding
 * Author: Terry.Zhong
 * Date: 2015-03-03
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		Cache = require("bizcommon").bizcache;//引入缓存包
	var menuId = Utils.request('menuId');
	var BizCommonUtils = require('bizcommon').bizutils;
	
	// 数据集
	var DataSet = require("./pickupdispatchbinding-ds"),
	    DetailView = require('./waybilldetail');
	
	// 定义查询地址
	var loadUrl = "/cl-restapi/pickupdispatch/load.do";
	var submitUrl = "/cl-restapi/pickupdispatch/update.do";
	
	// 派车主数据集
	var dsPickupDispatch = DataSet.dsPickupDispatch;
	dsPickupDispatch.submitUrl(submitUrl);
		
	// 派车费用数据
	var dsPickupDispatchFee = DataSet.dsPickupDispatchFee;
	
	// 运单数据集
	var dsWayBill = DataSet.dsWayBill;
	var dsDispatchNo = DataSet.dsDispatchNo,
	    dsdispatchCriteria = DataSet.dsdispatchCriteria;
	
	// 获取参数
	var dispatchno = Utils.request("dispatchno");

	// 计费方式
	Cache.queryData("pub_weighingmethod").done(
	function(data){
		DataSet.dsWeighingMethod.dataList(data);
		doQueryData(dispatchno);//根据出车编号查询数据
	});
	
	//合计数据
	function countBindingData(){
	    var data = dsWayBill.selectedRecords();
	    var billnoCount = 0,
	    	quantitySum = 0,
	    	volumeSum = 0,
	    	weightSum = 0;
	    var wayBillNo = {};
	    if(data && data.length > 0){
	    	$.each(data, function(key,value){
	    		if(value.totalQuantity != null){
	    			quantitySum = Utils.accAdd(quantitySum,value.totalQuantity);
	    		}
	    		if(value.totalWeight != null){
	    			weightSum = Utils.accAdd(weightSum,value.totalWeight);
	    		}
	    		if(value.totalVolume != null){
	    			volumeSum = Utils.accAdd(volumeSum,value.totalVolume);
	    		}
	    		if(!wayBillNo[value.waybillNo]){
	    			wayBillNo[value.waybillNo] = value.waybillNo;
	    			billnoCount++;
	    		}
	    	})
	    }
	    $('#wayNoCountLab').text(billnoCount);
    	$('#quantitySumLab').text(quantitySum);
    	$('#weightSumLab').text(weightSum);
    	$('#volumeSumLab').text(volumeSum);
	}
	
	// 监听
	dsWayBill.datasetListener(doDatasetEvent);
	
	// 选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
			countBindingData();
			dsPickupDispatch.editRecord(); //打勾时可做提交防止第二次提交时出现无数据提交
		}
	}
	
	DataSet.showPage = function(wayBillNo){
		DetailView.showPage(wayBillNo, 1,function(){
		});
	};
	
	/**
	 * 事件组
	 */
	var events = {
		doSave:function() {
			// 验证出车时间必须小于等于返回时间
			var departureTime = dsPickupDispatch.getFieldValue('departureTime');
			var returnTime = dsPickupDispatch.getFieldValue('returnTime');
			
			if(departureTime && returnTime) {
				if(departureTime.getTime() > returnTime.getTime()) {
					Clui.alert('出车时间不能早于返回时间!');
					return false;
				}
			}
			
			// 取得选择的运单列表
			var waybillno = [];
			var records = dsWayBill.selectedRecords();
			if(records && records.length > 0) {
				for(var index in records) {
					waybillno.push(records[index].wayBillNo);
				}
			}
			
			var doneEvent = dsPickupDispatch.submit({waybillno: waybillno.join(",")});
			if(doneEvent) {
				doneEvent.done(function(data){
				   if(!data) { 
				        return;
				    }
					Clui.alert(data.errorMessage,function(){
						// 保存成功之后关闭对话框
						if(parent.window.newDialog){
							parent.window.newDialog.__attrVals.cancel();
							parent.window.newDialog.close();
						}
					},"success");
				});
			}
		},
		

		pdaImport : function(){
				var truckNo = dsPickupDispatch.getFieldValue('truckNo');
				if(truckNo == null){
					Clui.show('请输入车辆编号！',null,'warning');
					return;
				}
				
				if(dsWayBill == null || dsWayBill.dataList() == null || dsWayBill.dataList().length == 0){
					Clui.show('运单信息为空，无法完成PDA数据匹配！',null,'warning');
					return;
				}
				
				var setting  = {'truckNo':truckNo};
				Utils.ajax({
					url: '/cl-restapi/pickupdispatch/pdaimport.do',
					dataJson:setting,
					successHandler : function(data) {
						if(data.extraInfo){
		  					var obj = data.extraInfo;
							var checkData = [];
							var uncheckData = [];
							
							dsWayBill.iterate(function(){
							 	var waybillNo = this.getFieldValue('wayBillNo');
							 	var isWayBillNoIn = false;
							 	
								$.each(obj, function (key, value) {
									if(waybillNo == key){
										isWayBillNoIn = true;
									}
								});
								
								if(isWayBillNoIn) {
							 		this.selected(true);
							 		checkData.push(this.getRecord());
							 	} else {
							 		this.selected(false);
							 		uncheckData.push(this.getRecord());
							 	}
							})
							
							var allData = checkData.concat(uncheckData);
							dsWayBill.dataList(null);
							dsWayBill.dataList(allData);
							jslet('#waybilltable').renderAll();
		  				}else{
		  					Clui.show('没有找到对应的PDA数据导入！',null,'warning');
		  				}
					}
				})
		},
	};
    
	/**
	 * [F1:112],[F2:113],[F3:114],[F4:115],[F5:116],[F6:117]
	 * [F7:118],[F8:119],[F9:120],[F10:121],[F11:122],[F12:123]
	 */
    var keyMap = {
		'118': function(){
			events.doSave();
		}
    };
    Utils.fireKeyEvent(keyMap);
	
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.doSave, actionCode: 'pickupdispatchedit'},
		{selector: '#btnImport', evt:'click', func:events.pdaImport, actionCode: 'pickupdispatchedit'}
	];
	BizCommonUtils.createAction('wb_pickupdispatch_menu', actions);
	
	// 根据出车编号查询数据
	function doQueryData(dispatchno) {
		// 参数键值对
		var params = {
			dispatchno : dispatchno
		};
		
		// 发起查询
		Utils.ajax({
	    	url: loadUrl,
			data: params,
			successHandler: function(data,textStatus,jqXHR){
				if(data.errorCode == "t1011"){
		    		Clui.show('此出车编号未绑定！');
		    		return false;
		    	}
		    	// 派车数据
		    	dsPickupDispatch.dataList(data.extraInfo.pickupDispatchs);
		    	
		    	Cache.queryData("pub_fee").done(
				function(resp){
					if(resp) {
						// 查询配置费用数据
						var records = [];
						for(var i in resp) {
							if(resp[i].stage == 2) {
								records.push(resp[i]);
							}
						}
						
			    		// 派车费用明细数据
			    		var fees = data.extraInfo.fees;
				    	if(fees && fees.length > 0) {
				    		// 遍历费用列表，填充费用金额
							for(var index in records) {
								var feeid = records[index].feeId;
								for(var i=0; i<fees.length; i++) {
									if(fees[i].feeId == feeid) {
										records[index].amount = fees[i].amount;
										break;
									}
								}
							}
				    	} else {
				    		// 将配置的费用金额置为0
				    		for(var index in records) {
								records[index].amount = 0;
							}
				    	}
				    	
				    	// 填充数据
				    	dsPickupDispatchFee.dataList(records);
				    	
						dsdispatchCriteria.setFieldValue('deliveryNo',dispatchno);
						dsdispatchCriteria.setFieldValue('confirmType',5);				
					 	dsDispatchNo.queryUrl('/cl-restapi/cashinoutconfirm/finddeliveryno.do');
				    	dsDispatchNo.query(dsdispatchCriteria.getRecord()).done(function(data){
							var datas = data.main;
							if(datas.length>0){												
									var rule = {
							            	condition: '1',
							                rules:[{field: 'amount', meta: {disabled: true}}]
							            };						                       
										dsPickupDispatchFee.contextRules([rule]);
										dsPickupDispatchFee.enableContextRule();												
							}												
						});	
					}
				});
		    	
	            // 运单数据
		    	dsWayBill.selectField('checked');
		    	var wayBills = data.extraInfo.wayBills;
	            
	            // 派车与运单的绑定数据
	            var details = data.extraInfo.details;
	            if(details && details.length > 0) {
	            	for(var index in details) {
	            		var wayBillNo = details[index].bindOrderNo;
	            		// 根据运单编号在运单列表中查找数据
	            		for(var i in wayBills) {
		            		if(wayBills[i].wayBillNo == wayBillNo) {
		            			wayBills[i]['checked'] = true;
		            		}
	            		}
	            	}
	            }
		    	
	            // 填充数据
		    	dsWayBill.dataList(wayBills);
		    	
	            // 出车编号不可修改
	            var rule1 = {
	            	condition: '1',
	                rules:[{field: 'dispatchNo', meta: {disabled: true}}]
	            };
	                       
	            dsPickupDispatch.contextRules([rule1]);
	            dsPickupDispatch.enableContextRule();
	            
	            //加载合计
	        	countBindingData();
			},
			error: function(jqXHR,textStatus,errorThrown){
				console.error("请求异常，请稍后重试！");
			}
	    });
	}
	
	// 供应商模糊查询
	window.doGetSupplierFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'supplierCode';
		else return 'supplierName';
	};
	
	jslet.ui.install(null,function(){
		top.globalModule.pageDone(menuId);
	});
	
});