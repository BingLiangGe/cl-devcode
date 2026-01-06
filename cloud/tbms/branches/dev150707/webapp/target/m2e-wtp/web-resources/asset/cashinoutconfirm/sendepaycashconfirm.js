/**
 * Title: sendepaycashconfirm
 * Author: Lance.Lin
 * Date: 2015-04-14
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		BizCache = require("bizcommon").bizcache;//引入缓存包
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	var DataSet = require('./sendepaycashconfirm-ds');
	
	// 取得各个数据集
	var dsSendePayCashConfirm = DataSet.dsSendePayCashConfirm,
		dsBranch = DataSet.dsBranch,
		dsDestination = DataSet.dsDestination,
		dsCriteria  = DataSet.dsCriteria,
		dsStaff = DataSet.dsStaff,
		dsCashInoutConfirm = DataSet.dsCashInoutConfirm;
	
	//得到当前网点
	var branchCode = user.branchCode;
	var innerCode = user.innerCode;
	
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	var saveUrl = '/cl-restapi/cashinoutconfirm/save.do';
	dsSendePayCashConfirm.recordClass('com.chenlai.cloud.tms.cashinoutconfirm.CashInoutConfirm');
	//现金收支信息
	dsCashInoutConfirm.queryUrl('/cl-restapi/cashinout/query.do');
	
	// 运单信息数据集
	dsSendePayCashConfirm.queryUrl('/cl-restapi/cashinoutconfirm/querycash.do');
	
	//寄件网点/目的网点数据集
	dsBranch.queryUrl(selectUrl);
	dsBranch.query({bocode:'pub_branch'});
	BizCache.queryData("pub_branch").done(
		   	function(data){
		   		if(data){							
		   			dsBranch.dataList(data);  
		   			dsBranch.filtered(true);
		       	}
		   	});
	
	//目的地数据集
	dsDestination.queryUrl(selectUrl);
	dsDestination.query({bocode:'pub_destination'});
	
	//员工信息数据集
	BizCache.queryData("pub_staff").done(function(staffs){
		DataSet.dsStaff.dataList(staffs);
		DataSet.dsStaff.fixedFilter('([branchCode]=="' + branchCode + '")');
		DataSet.dsStaff.filtered(true);
	});
	
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);

	//设置默认时间为当天00:00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsCriteria.setFieldValue('createTime', etd, 0);
	//设置默认时间为当天23:59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsCriteria.setFieldValue('createTime', eta, 1);
	dsCriteria.setFieldValue('prepaidAuditState', '0');
	
	  var staffId = null;
	  var skipTextareaChange = false;
	    dsCriteria.onFieldChange(function(fieldName, fieldValue){
	    	//经手人名字
	    	if(fieldName == "staffId") {
	     	   if(fieldValue != null && fieldValue != "") {
	     		   staffId = fieldValue;
	     	   } else {
	     		   staffId = null;
	     	   }
	 	   }else{
	 		   staffId = null;
	 	   }
	    
	   	   if(!skipTextareaChange && fieldName == "wayBillNo") {
	   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
	   			   Clui.show('单号最多输入500行数');
	   		   });
	   	   }
	   	   
	   	   // 判断时间跨度是否超过一个月
	       if(fieldName == "createTime" && fieldValue != null) {
	    	   window.setTimeout(function(){
	    		   etd = dsCriteria.getFieldValue('createTime',0).getTime();
	        	   eta = dsCriteria.getFieldValue('createTime',1).getTime();
	        	   if((eta - etd)/(1000*60*60*24) > 31){
	    				Clui.show('寄件日期查询跨度不能超过一个月！');
	    				return false;
	    			}
	    	   }, 300);
	   	   }
	    });
	
	//合计数据
	function countWayBillData(){
	    var data = dsSendePayCashConfirm.selectedRecords();
	    var billnoCount = 0,
	    	prepaidAmount = 0;
	    var wayBillNo = {};
	    if(data && data.length > 0){
	    	$.each(data, function(key,value){
	    		if(value.prepaidAmount != null){
	    			prepaidAmount = Utils.accAdd(prepaidAmount,value.prepaidAmount);
	    		}
	    		if(!wayBillNo[value.waybillNo]){
	    			wayBillNo[value.waybillNo] = value.waybillNo;
	    			billnoCount++;
	    		}
	    		// 遍历运单列表，填充确认类型类型、运单号、金额
	    		for(var index in data) {
	    			data[index].confirmType = 1;
	    			data[index].billNo = data[index].wayBillNo;
	    			data[index].amount = data[index].prepaidAmount;
	    		};
	    	});
	    }
	    $('#wayNoCountLab').text(billnoCount);
    	$('#prepaidAmountLab').text(prepaidAmount);
	 }
	
	// 监听
	dsSendePayCashConfirm.datasetListener(doDatasetEvent);
	
	// 选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
			countWayBillData();
			if(this.selected()) {
				this.setFieldValue('staffId', staffId);
			} else {
				this.setFieldValue('staffId', null);
			}
		}
	}
	
	//隐藏已确认的复选框
	dsSendePayCashConfirm.onCheckSelectable(function(){
		return this.getFieldValue('prepaidAuditState') == '0'; 
	});
	
	/**
	 * 事件组
	 */
	var events = {
		queryWayBill : function() {
			//给当前网点设默认值
			$('#wayNoCountLab').text(0);
	    	$('#prepaidAmountLab').text(0);
			if(dsCriteria.confirm()) {
				etd = dsCriteria.getFieldValue('createTime',0).getTime();
				eta = dsCriteria.getFieldValue('createTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('寄件日期查询跨度不能超过一个月！');
					return false;
				}else{
					$('body').showLoading();
					dsSendePayCashConfirm.query(dsCriteria.getRecord()).done(function(waybilldata){
						$('body').hideLoading();
					});
				}
			}
		},
		
		criteriaCancel : function() {
			dsCriteria.dataList(null);
			//设置默认时间为当天00:00:00；
			var etd = new Date();
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			dsCriteria.setFieldValue('createTime', etd, 0);
			//设置默认时间为当天23:59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('createTime', eta, 1);
			dsCriteria.setFieldValue('prepaidAuditState', '0');
		},
		
		sendePayCashConfirmSave : function(){
			//判断是否选择了数据
			if(dsSendePayCashConfirm.selectedRecords() == null){
				Clui.alert('没有可保存的数据！');
			}else if(dsSendePayCashConfirm.selectedRecords() == 0){
				Clui.alert('请选择保存的数据！');
			}else{
				DataSet.showConfirmSave();
				$('#wayNoCountLab').text(0);
		    	$('#prepaidAmountLab').text(0);
			}
		}
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryWayBill, actionCode: 'sendpayquery'},
		{selector: '#btnCancle', evt:'click', func: events.criteriaCancel, actionCode: 'sendpayquery'},
		{selector: '#btnSave', evt:'click', func:events.sendePayCashConfirmSave, actionCode: 'sendpaysave'}
	];
	BizCommonUtils.createAction('fin_cashinoutconfirm_sendpay', actions);
	
	//保存确认
	DataSet.showConfirmSave = function(){
		Clui.confirm('您确认要保存所勾选的数据吗?',function(){
			var doneEvent = dsSendePayCashConfirm.submitSelected(saveUrl);
			if (doneEvent) {
				doneEvent.done(function(result) {
					 if(!result) { 
					        return;
					    }
					if (result.extraInfo) {
						if (result.extraInfo.result == 'success') {
							dsSendePayCashConfirm.filtered(false);
							dsSendePayCashConfirm.query(dsCriteria.getRecord()).done(function(waybilldata){
								// 参数键值对
								var params = {
									confirmType : '1',
								};
								dsCashInoutConfirm.query(params).done(function(cashdara){
									for ( var index in waybilldata.main) {
										for(var cash in cashdara.main){
											if(waybilldata.main[index].wayBillNo == cashdara.main[cash].billNo){
												waybilldata.main[index].staffId = cashdara.main[cash].staffId;
											}
										}
									}
									//寄付金额小于0时不做显示
						  			dsSendePayCashConfirm.fixedFilter('[prepaidAmount] > 0');
						  			dsSendePayCashConfirm.filtered(true);
						  			
									Clui.alert('保存成功！');
									return false;
								});
							});
						}
						
						if(result.extraInfo.result == "fail"){
							Clui.alert("保存失败！");
							return false;
						}
					} 
				});
			}
		});
	};
    dsCriteria.focusEditControl('wayBillNo');
    
    //适应全屏
    Utils.autoPageSize(230);
    
	// 展示jslet控件效果
    jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
	// 经手人按编码及名称搜索
	window.doGetStaffFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'staffCode';
		else return 'staffName';
	};
});
