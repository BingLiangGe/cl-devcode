/**
 * Title: AccountSheet
 * Author: Lance.Lin
 * Date: 2015-08-21
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Utils = require("common").utils,
	Clui = require("clui"),
	BizUtils = require("bizUtils");
	AreaDs =require("area-common-ds"),
	DataSet = require("./accountsheet-ds");
	var ENI = require('common').ENI;
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	var sheetDs = DataSet.sheetDs;
	sheetDs.recordClass('com.chenlai.cloud.dms.accountsheet.entity.AccountSheet');
	sheetDs.queryUrl('/cl-restapi/accountsheet/query.do');
	
	var sheetCriteria = DataSet.sheetCriteria;
	sheetCriteria.insertRecord();
	initTime();

	var manualRefreshDs = DataSet.manualRefreshDs;
	
	var skip = false;
	var syncChange = false;
	sheetDs.onFieldChange(function(fieldName, fieldValue){
		
	   // 选择下一站带出财务中心
   	   if(!skip && fieldName == "nextSiteCode") {
   		   var settlementCenter = DataSet.branchDs.lookup('branchCode', fieldValue, 'settlementCenter');
   		   skip = true;
   		   try {
   			   sheetDs.setFieldValue('nextSiteCenter',settlementCenter)
   		   } finally{
   			   skip = false;
   		   }
   	   }
   	   
   	   //控制批带后手工修改列表的值时颜色状态为批带后修改  
   	   if(!skip && syncChange && (fieldName == "realWeight" || fieldName == "quantity" || fieldName == "receiverDestination"
   		   || fieldName == "weight" || fieldName == "receiverBranch" || fieldName == "apDeliveryFee" || fieldName == "arGoodsPaymentFee" 
   		   || fieldName == "arCollectFee" || fieldName == "arOtherFee" || fieldName == "payGoodsMethod" || fieldName == "nextSiteCode")){
   		   
    		   try {
    			   var sheetState = sheetDs.getFieldValue('sheetState');
    			   skip = true;
    			   if(sheetState === '1' || sheetState === 1){
    				   sheetDs.setFieldValue('sheetState',2);
    			   }
    		   } finally{
    			   skip = false;
    		   }
   	   }
    });
	
	var events = {
			
			/**
			 * 编辑后保存方法
			 */
			save: function(){
				sheetDs.setFieldValue('falseState', 1);//默认有数据增加
				sheetDs.submitUrl('/cl-restapi/accountsheet/save.do');
				$('body').showLoading();
				sheetDs.submit().done(function(data){
					
					if(!data) {
				        return;
				    }
					
					if(data.extraInfo.success){
						Clui.show(data.extraInfo.success);
					}
					var payGoodsMethod = sheetDs.getFieldValue('payGoodsMethod');
					sheetDs.setFieldValue('payGoodsMethodFalse',payGoodsMethod);
					$('body').hideLoading();
				});
			},
			
			/**
			 * 查询方法
			 */
			query: function(){
				if(sheetCriteria.confirm() && verificationTime()) {
					$('body').showLoading();
					sheetDs.query(sheetCriteria.getRecord()).done(function(){
						// 取得货款支付类型（类型为空时默认为1=现金）
						sheetDs.iterate(function(){
							var payGoodsMethod = this.getFieldValue('payGoodsMethod');
							if(!payGoodsMethod) {this.setFieldValue('payGoodsMethod',1);}
						});
						syncChange = true;
						$('body').hideLoading(); 
					});
				}
			},
			
			/**
			 * 重置查询条件
			 */
			clear: function(){
				sheetCriteria.dataList(null);
				initTime();
			},
			
			/**
			 * 数据导出
			 */
			dataExport: function(){
				if(sheetDs.dataList() == null || sheetDs.dataList().length==0){
					Clui.alert("没有数据可以导出。。",null,"error");
					 return;
				 }
				var fileName = '与网点结算.xlsx', data = sheetDs.exportCsv(true, true);
				ENI.exports(data, fileName);
			},
			
			/**
			 * 批带
			 */
			reSync: function(){
				
				 if(sheetDs.selectedRecords() == null || sheetDs.selectedRecords().length==0){
					 Clui.show('请选择数据!');
					 return;
				 }
				 
				sheetDs.submitSelected('/cl-restapi/accountsheet/resync.do').done(function(data){
					if(!data) {
				        return;
				    }
					//计算费用入口
					callFeeData();
				})
				.fail(function(data){
					if(!data) {
				        return;
				    }
				});
			},
			
			/**
			 * 选中单条记录进行报价计算
			 */
			calc: function(){
				callFeeData();
			},
			
			/**
			 * 删除选中的数据
			 */
			deleteSheet: function(){
				var sheetLength = sheetDs.selectedRecords().length
				if(sheetLength > 1){
					Clui.show('只能删除一条记录，请重新选择!');
					return;
				}
				Clui.confirm('您确认删除吗?',function(){
					sheetDs.deleteRecord();
					sheetDs.submitUrl('/cl-restapi/accountsheet/deletebysheetid.do');
					sheetDs.submit().done(function(){
						Clui.alert("删除成功！",null,"success");
					});
				});
			},
			
			/**
			 * 取消
			 */
			dataCancel: function(){
				events.query();
			},
			
			/**
			 * 关闭指定批量刷新弹出框
			 */
			manualRefreshCancel: function(){
				dialogManualRefresh.close();
			},
			
			/**
			 * 指定批量刷新
			 */
			manualRefreshConfirm: function(){
				if(!manualRefreshDs.confirm()) {
					return;
				}
				var clientCode = manualRefreshDs.getFieldValue('clientCode');
				var nextSiteCode = manualRefreshDs.getFieldValue('nextSiteCode');
				var receiverDestination = manualRefreshDs.getFieldValue('receiverDestination');
				var receiverBranch = manualRefreshDs.getFieldValue('receiverBranch');
				var weight = manualRefreshDs.getFieldValue('weight');
				sheetDs.iterate(function(){
					if(this.selected()){
						if(clientCode){
							this.setFieldValue('clientCode',clientCode);
						}
						if(nextSiteCode){
							this.setFieldValue('nextSiteCode',nextSiteCode);
						}
						if(receiverDestination){
							this.setFieldValue('receiverDestination',receiverDestination);
						}
						if(receiverBranch){
							this.setFieldValue('receiverBranch',receiverBranch);
						}
						if(weight){
							this.setFieldValue('weight',weight);
						}
					}
				});
				//计算费用入口
				callFeeData();
				events.manualRefreshCancel();
			},
	};
	
	/**
	 * 计算费用入口
	 */
	var callFeeData = function(){
		var dataList = getSelectedList();
		if(!dataList || dataList.length < 1){
			return;
		}
		var runNum = 0;
		var size = dataList.length;
		for(var i =0 ; i < size ; i++){
			var dataItem = dataList[i];
			calcFees(dataItem,function(){
				runNum++;
				console.log("计算完成第"+runNum +"条")
				if( runNum == size){
					fineCall(dataList);
				}
			});
		}
	}

	/**
	 * 获取选中记录的行数
	 */
	var getSelectedList = function(){
		var selectData = sheetDs.selectedRecords();
		if(selectData == null || selectData.length == 0){
			Clui.show('请选择数据!');
			return null;
		}
		
		var dataList = [];
		sheetDs.iterate(function(){
			if(this.selected()){
				var dataItem = {}; 
				//是否手工计费
				var manual = sheetDs.getFieldValue('manual');
				if(manual == null || manual == 0){ 
					dataItem.recno = sheetDs.recno();
					dataItem.senderBranchCode = sheetDs.getFieldValue('senderBranchCode');
					dataItem.senderBranch = sheetDs.getFieldValue('senderBranch');
					dataItem.center = sheetDs.getFieldValue('center');
					dataItem.shippingMethodId = sheetDs.getFieldValue('shippingMethodId');
					dataItem.transportTypeId = sheetDs.getFieldValue('transportTypeId');
					dataItem.pickupMethodId = sheetDs.getFieldValue('pickupMethodId');
					dataItem.receiverDestination = sheetDs.getFieldValue('receiverDestination');
					dataItem.calFeeMode = sheetDs.getFieldValue('calFeeMode');
					dataItem.weight = sheetDs.getFieldValue('weight');
					dataItem.quantity = sheetDs.getFieldValue('quantity');
					dataItem.volume = sheetDs.getFieldValue('volume');
					dataItem.goodsPayment = sheetDs.getFieldValue('goodsPayment');
					dataItem.collectAmount = sheetDs.getFieldValue('collectAmount');
					dataItem.clientCode = sheetDs.getFieldValue('clientCode');
					dataItem.insureMoney = sheetDs.getFieldValue('insureMoney');
					dataItem.manual = manual;
					dataList.push(dataItem);
				}	
			}
		});
		return dataList;
	}
	
	/**
	 * 费用计算完成后回调处理
	 */
	var fineCall = function(dataList){
		var size = dataList.length;
		for(var i =0 ; i < size ; i++){
			var dataItem = dataList[i];
			sheetDs.recno(dataItem.recno);
			sheetDs.setFieldValue("error" ,dataItem.error);
			sheetDs.setFieldValue("apDeliveryFee" ,dataItem.apDeliveryFee);
			sheetDs.setFieldValue("arGoodsPaymentFee" ,dataItem.arGoodsPaymentFee);
			sheetDs.setFieldValue("arCollectFee" ,dataItem.arCollectFee);
			sheetDs.setFieldValue("arTransferFee" ,dataItem.arTransferFee);
			sheetDs.setFieldValue("premium" ,dataItem.premium);
			sheetDs.setFieldValue('sheetState',1);//控制已批带（含界面的批量刷新、批带、算费）后为已批带
		}
	}

	/**
	 * 调用报价公式计算费用
	 */
	function calcFees(dataItem ,fineback){
		
		var senderBranchCode = dataItem.senderBranchCode;
		var senderBranch = dataItem.senderBranch;
		var center = dataItem.center;
		var shippingMethodId = dataItem.shippingMethodId;
		var transportTypeId = dataItem.transportTypeId;
		var pickupMethodId = dataItem.pickupMethodId;
		var receiverDestination = dataItem.receiverDestination;
		var calFeeMode = dataItem.calFeeMode;
		var weight = dataItem.weight;
		var quantity = dataItem.quantity;
		var volume = dataItem.volume;
		var manual = dataItem.manual;
		var goodsPayment = dataItem.goodsPayment;
		var collectAmount = dataItem.collectAmount;
		var clientCode = dataItem.clientCode;
		var insureMoney = dataItem.insureMoney;
		
		// 如果不是手工算费，则调用报价公式计算费用
		if(manual == null || manual == 0){
			// 计算派件费
			var params3 = {
			   "branchCode" : center,					//网点编号(必填)
			   "calFeeMode" : "1",						//计费方式(必填)重量算
			   "quoteType" : "3",						//报价类型（必填） 可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价；7-货款手续费
			   "shippingMethodId" : shippingMethodId,	//送货方式
			   "transportTypeId" : transportTypeId,		//运输方式
			   "pickupMethodId" : pickupMethodId,		//收货方式
			   "weight" : weight,						//重量（重量、体积、件数三者必选其一）
			   "volume" : volume,						//体积
			   "counts" : quantity,						//件数
			   "destination": receiverDestination,		//目的地(必填)
			   "senderBranch": senderBranchCode,		//寄件网点编号
			   "showAlert": false,						//不弹框提示
			   "customer": clientCode                   //客户ID(基础的客户组)
	   	   };
			BizUtils.calFee(params3,function(result,errMsg){
				
				var deliveryFeeResultMsg = "";
				var goodsPaymentFeeResultMsg = "";
				var arCollectFeeMsg = "";
				var arTransferFeeMsg = "";
				var premiumMsg = "";
				if(errMsg){
					deliveryFeeResultMsg = "<span style='color:red'>" + "派件:"+errMsg +"</span>";
					dataItem.apDeliveryFee = 0;
				} else {
					deliveryFeeResultMsg = '派件费成功！';
					dataItem.apDeliveryFee = result;
				}
				
				//计算货款手续费
				BizUtils.calServiceFee(goodsPayment,"CL6",function(result,errMsg){
					if(errMsg){
						goodsPaymentFeeResultMsg = "<span style='color:red'>" + "货款:"+errMsg +"</span>";
						dataItem.arGoodsPaymentFee = 0;
					} else {
						goodsPaymentFeeResultMsg = '货款手续费成功！';
						dataItem.arGoodsPaymentFee = result;
					}
					
					//计算到付款手续费
					BizUtils.calServiceFee(collectAmount,"CL5",function(result,errMsg){
						if(errMsg){
							arCollectFeeMsg = "<span style='color:red'>" + "到付款:"+errMsg +"</span>";
							dataItem.arCollectFee = 0;
						} else {
							arCollectFeeMsg = '到付款手续费成功！';
							dataItem.arCollectFee = result;
						}
						//ebms计算中转费，保费
						if (user.tenantId === 58) {
							var params2 = {
							   "branchCode" : center,					//网点编号(必填)
							   "calFeeMode" : "1",						//计费方式(必填)重量算
							   "quoteType" : "2",						//报价类型（必填） 可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价；7-货款手续费
							   "shippingMethodId" : shippingMethodId,	//送货方式
							   "transportTypeId" : transportTypeId,		//运输方式
							   "pickupMethodId" : pickupMethodId,		//收货方式
							   "weight" : weight,						//重量（重量、体积、件数三者必选其一）
							   "volume" : volume,						//体积
							   "counts" : quantity,						//件数
							   "destination": receiverDestination,		//目的地(必填)
							   "senderBranch": senderBranch,			//寄件网点编号
							   "showAlert": false						//不弹框提示
					   	   };
							//计算中转费
						   BizUtils.calFee(params2,function(result,errMsg){
								if(errMsg){
									arTransferFeeMsg = "<span style='color:red'>" + "中转:"+errMsg +"</span>";
									dataItem.arTransferFee = 0;
								} else {
									arTransferFeeMsg = '中转费成功！';
									dataItem.arTransferFee = result;
								}
								//计算保费
								BizUtils.calServiceFee(insureMoney,"CL4",function(result,errMsg){
									if(errMsg){
										premiumMsg = "<span style='color:red'>" + "保费:"+errMsg +"</span>";
										dataItem.premium = 0;
									} else {
										premiumMsg = '保费成功！';
										dataItem.premium = result;
									}
									dataItem.error = deliveryFeeResultMsg+"\n"+goodsPaymentFeeResultMsg+"\n"+arCollectFeeMsg+"\n"+arTransferFeeMsg+"\n"+premiumMsg;
									fineback();
								});
						   });
						}
					});
				});
			});
		}
	}
	
	/**
	 * 批量刷新功能
	 */
	window.onRefreshItemClick = function(menuid, checked) {
		
		var selectData = sheetDs.selectedRecords();
		if(selectData == null || selectData.length == 0){
			Clui.show('请选择数据!');
			return;
		}
		
		if(menuid != 'sortingBranchToNextSiteCode'){
			if(menuid == 'manualRefresh'){
				DataSet.showDialogManualRefresh();
			}else{
				sheetDs.iterate(function(){
					if(this.selected()){
						if(menuid == 'nextSiteToReceiverBranch') {
							var nextSiteCode = this.getFieldValue('nextSiteCode');
							if(nextSiteCode){
								this.setFieldValue('receiverBranch',nextSiteCode);
							}
						} else if(menuid == 'signBranchToNextSiteCode'){
							sheetDs.submitSelected('/cl-restapi/accountsheet/branchtonextsite.do').done(function(data){
								if(!data) {
							        return;
							    }
							})
							.fail(function(data){
								if(!data) {
							        return;
							    }
							});
						} else if(menuid == 'nextSiteToDestination'){
							var nextSiteCode = this.getFieldValue('nextSiteCode');
							//取出下一站所对应的默认目的地
							var defaultDestination = DataSet.branchSettingDs.lookup('branchCode',nextSiteCode,'defaultDestination');
							if(defaultDestination){
								this.setFieldValue('receiverDestination',defaultDestination);
							}
						} 
					}
				});
				//计算费用入口
				callFeeData();
			}
		} else {
			sheetDs.submitSelected('/cl-restapi/accountsheet/orderdesttodest.do').done(function(data){
				if(!data) {
			        return;
			    }
				//计算费用入口
				callFeeData();
			})
			.fail(function(data){
				if(!data) {
			        return;
			    }
			});
		}
	}
	
	window.showDropDownMenu = function(btn) {
		var jqButton = $(btn);
		var offset = jqButton.offset();
		jslet('#popmenu').show(offset.left, offset.top + jqButton.outerHeight());
	}
	 
	popupMenuCfg = { type: 'Menu', onItemClick: onRefreshItemClick, items: [
          { id: 'nextSiteToReceiverBranch', name: '下一站刷新派件网点'},
          { id: 'nextSiteToDestination', name: '下一站刷新目的地'},
          { id: 'signBranchToNextSiteCode', name: '签收网点刷新下一站'},
          { id: 'sortingBranchToNextSiteCode', name: '订单分拣网点刷新下一站'},
          { id: 'manualRefresh', name: '指定批量刷新'},
      ]
	};
	
	var dialogManualRefresh = Clui.createDialog({
		title: '指定刷新',
		contentId: 'dialogManualRefresh',
		width: 300,
        height: 220,
        buttons:[]
	});
	
	DataSet.showDialogManualRefresh = function(){
		manualRefreshDs.cancel();
		dialogManualRefresh.show();
	};
	
	var actions =  [
		{selector: '#btnStockQuery', evt:'click', func:events.query, actionCode: 'query'},
		{selector: '#btnStockClear', evt:'click', func:events.clear, actionCode: 'query'},
		{selector: '#btnUpdate', evt:'click', func:events.printreport, actionCode: 'edit'},
		{selector: '#btnReSync', evt:'click', func:events.reSync, actionCode: 'edit'},
		{selector: '#btnCountFee', evt:'click', func:events.calc, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'edit'},
		{selector: '#btnCancel', evt:'click', func:events.dataCancel, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.deleteSheet, actionCode: 'edit'},
		{selector: '#btnExport', evt:'click', func:events.dataExport, actionCode: 'edit'},
		{selector: '#manualRefreshConfirmBtn', evt:'click', func:events.manualRefreshConfirm, actionCode: 'edit'},
		{selector: '#manualRefreshCancelBtn', evt:'click', func:events.manualRefreshCancel, actionCode: 'edit'},
	];
	
	BizCommonUtils.createAction('d_fin_accountsheet', actions);
	
	window.filterBranch = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};	
	
	window.filterCustomer = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};	
	
	window.filterDestination = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};
	
	function initTime(){
		//设置默认时间为当天00：00:00；
		var datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		//设置默认时间为当天23:59:59；
		var dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		sheetCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		sheetCriteria.setFieldValue('createTime', datestart, 0);
		sheetCriteria.setFieldValue('createTime', dateend, 1);
	}
	
	sheetCriteria.onFieldChange(function(fieldName, fieldValue){
		   if(fieldName == "orderNos") {
			   BizCommonUtils.limitTextAreaLines(sheetCriteria,fieldName,false,function(){
	   			   Clui.show('单号最多输入1000行数');
	   		  },1000);
		   };
	   	   // 判断时间跨度是否超过一个月
	       if(fieldName == "createTime" && fieldValue != null) {
	    	   window.setTimeout(function(){
	    		   verificationTime();
	    	   }, 300);
	   	   }
	  });
	
	//时间验证
	function verificationTime(){
		datestart = sheetCriteria.getFieldValue('createTime',0).getTime();
		dateend = sheetCriteria.getFieldValue('createTime',1).getTime();
		if((dateend - datestart)/(1000*60*60*24) > 31){
			Clui.show('账单日期查询跨度不能超过一个月！');
			return false;
		}
		return true;
	}
	
	 //根据账单状态变色  0:未批带 1：已批带 2：批带后修改
	window.doSheetState = function(otr, dataset) {
		var sheetState = dataset.getFieldValue('sheetState');
		var jqTr = $(otr);
		if(sheetState == 0){
			jqTr.addClass("pro-dealing");
			jqTr.removeClass("pro-undeal");
			jqTr.removeClass("pro-dealed");
		}else if(sheetState == 1){
			jqTr.addClass("pro-undeal");
			jqTr.removeClass("pro-dealing");
			jqTr.removeClass("pro-dealed");
		}else if(sheetState == 2){
			jqTr.addClass("pro-dealed");
			jqTr.removeClass("pro-dealing");
			jqTr.removeClass("pro-undeal");
		}
    };
    
   //***********************************************************************************ebms所用的控制功能开始
  //切换更换字段名称
	if (user.tenantId === 58) {
		//每选择一次清除数据
		sheetDs.dataList(null);
		sheetDs.getField('senderBranch').visible(true);
		sheetDs.getField('arTransferFee').visible(true);
		sheetDs.getField('premium').visible(true);
		sheetDs.getField('insureMoney').visible(true);
		sheetDs.getField('waybillNo').visible(true);
		sheetDs.getField('orderNo').visible(false); 
		sheetDs.getField('receiverStreet').visible(false);
		sheetDs.getField('receiverDistrict').visible(false);
		sheetDs.getField('weight').label('运单重量(kg)');
		sheetDs.getField('orderTime').label('运单时间');
		sheetCriteria.getField('orderNos').label('运单编号');
		$('#weightIsNull').text('运单重量为空');
	}
  //***********************************************************************************ebms所用的控制功能结束	
	
	Utils.autoPageSize();

	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});
