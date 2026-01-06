﻿/**
 * Title: AccountSheet
 * Author: Lance.Lin
 * Date: 2015-08-21
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Clui = require("clui"),
	BizUtils = require("bizutils");
	DataSet = require("./accountsheet-ds");
	
	var Utils = require("common").utils;
	var ENI = require('common').ENI;
	var menuId = Utils.request('menuId');
	
	var BizCommonUtils = require("bizcommon").bizutils;
	
	var sheetDs = DataSet.sheetDs;
	sheetDs.recordClass('com.chenlai.cloud.tms.accountsheet.AccountSheet');
	sheetDs.queryUrl('/cl-restapi/accountsheet/query.do');
	sheetDs.submitUrl('/cl-restapi/accountsheet/save.do');
	
	var sheetCriteria = DataSet.sheetCriteria;
	sheetCriteria.insertRecord();
	initTime();

	var manualRefreshDs = DataSet.manualRefreshDs;
	var serviceFeeDs = DataSet.serviceFeeDs;
	
	var skip = false;
	var syncChange = false;//控制批带后，计算的金额重新赋值不改颜色状态为批带后修改
	sheetDs.onFieldChange(function(fieldName, fieldValue){
		
	   // 选择下一站、上一站带出财务中心
   	   if(!skip && (fieldName == "preSiteCode") || fieldName == "nextSiteCode") {
   		   var settlementCenter = DataSet.branchDs.lookup('branchCode', fieldValue, 'settlementCenter');
   		   skip = true;
   		   try {
   			   sheetDs.setFieldValue(fieldName == 'preSiteCode' ? 'preSiteCenter' : 'nextSiteCenter',settlementCenter)
   		   } finally{
   			   skip = false;
   		   }
   	   }
   	   
   	   if(!skip && !syncChange && (fieldName == "arTransferFee" || fieldName == "quantity" 
   		   || fieldName == "weight" || fieldName == "volume" || fieldName == "preSiteCode" || fieldName == "arCollectFee" 
   		   || fieldName == "arGoodsPaymentFee" || fieldName == "arOtherFee" || fieldName == "apDeliveryFee" || fieldName == "apOtherFee")){
   		   
    		   try {
    			   var sheetState = sheetDs.getFieldValue('sheetState');
    			   skip = true;
    			   if(sheetState === '1' || sheetState === 1){
    				   sheetDs.setFieldValue('sheetState',2);
    			   }
    		   } finally {
    			   skip = false;
    		   }
   	   }
    });
	
	var events = {
			
			/**
			 * 编辑后保存方法
			 */
			save: function(){
				
				$('body').showLoading();
				
				sheetDs.submit().done(function(data){
					
					$('body').hideLoading();
					
					if(!data) {
						return;
					}
					if(data.extraInfo.success){
						Clui.show(data.extraInfo.success);
					}
					
				}).fail(function(){
					$('body').hideLoading();
					if(!data) {return;}
				});
			},
			
			/**
			 * 查询方法
			 */
			query: function(){
				$('body').showLoading();
				sheetDs.query(sheetCriteria.getRecord()).done(function(model){
					$('body').hideLoading();
				});
			},
			
			/**
			 * 重置查询条件
			 */
			clear: function(){
				sheetCriteria.cancel();
				initTime();
			},
			
			/**
			 * 数据导出
			 */
			dataExport: function() {
			    var fileName = '中心对账单.xlsx', 
			    data = sheetDs.exportCsv(true, true);
			    data = data.replace(/true/g, '是').replace(/false/g, '否').replace(/<font color=red>/g, '').replace(/<\/font>/g,'');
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
					if(!data) {return;}
					callFeeData();//计算费用入口
				})
				.fail(function(data){
					if(!data) {return;}
				});
			},
			
			/**
			 * 算费
			 */
			calc: function(){
				//计算费用入口
				callFeeData();
			},
			
			/**
			 * 删除选中的数据
			 */
			deleteSheet: function(){
				sheetDs.deleteRecord();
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
				var preSiteCode = manualRefreshDs.getFieldValue('preSiteCode');
				var nextSiteCode = manualRefreshDs.getFieldValue('nextSiteCode');
				var receiverDestination = manualRefreshDs.getFieldValue('receiverDestination');
				var weight = manualRefreshDs.getFieldValue('weight');
				
				sheetDs.iterate(function(){
					if(this.selected()){
						if(preSiteCode){
							this.setFieldValue('preSiteCode',preSiteCode);
						}
						if(nextSiteCode){
							this.setFieldValue('nextSiteCode',nextSiteCode);
						}
						if(receiverDestination){
							this.setFieldValue('receiverDestination',receiverDestination);
						}
						if(weight){
							this.setFieldValue('weight',weight);
						}
					}
				});
				callFeeData();
				events.manualRefreshCancel();
			},
	};
	
	
	/**
	 * 批量刷新功能
	 */
	window.onRefreshItemClick = function(menuid, checked) {
		
		var selectData = sheetDs.selectedRecords();
		if(selectData == null || selectData.length == 0){
			Clui.show('请选择数据!');
			return;
		}
		
		
		//指定批量刷新
		if(menuid == 'manualRefresh'){
			DataSet.showDialogManualRefresh();
		}
		
		else if(menuid == 'senderToPreSiteCode' || menuid == 'signBranchToNextSiteCode'){
			//指定批量刷新
			sheetDs.iterate(function(){
				if(this.selected()) {
					// 寄件网点刷新上一站
					if(menuid == 'senderToPreSiteCode') {
						var senderBranch = this.getFieldValue('senderBranch');
						if(senderBranch){
							this.setFieldValue('preSiteCode',senderBranch);
						}
					}
					// 签收网点刷新下一站
					else if(menuid == 'signBranchToNextSiteCode') {
						var signBranch = this.getFieldValue('signBranch');
						if(signBranch) {
							this.setFieldValue('nextSiteCode',signBranch);
						}
					}
				}
			});
			callFeeData();
		} else {
			var submitUrl = "";
			if (menuid == 'signBranchToReceiverDest') {
				// 签收站刷新目的地
				submitUrl = '/cl-restapi/accountsheet/signbranchtoreceiverdest.do';
			} else {
				// 运单目的地刷新目的地
				submitUrl = '/cl-restapi/accountsheet/waybilldesttodest.do';
			}
			sheetDs.submitSelected(submitUrl).done(function(data){
				if(!data) {return;}
				//计算费用
				callFeeData();
			}).fail(function(data){
				if(!data) {return;}
			});
		}
	}
	
	/**
	 * 显示批量刷新下拉菜单
	 */
	window.showDropDownMenu = function(btn) {
		var jqButton = $(btn);
		var offset = jqButton.offset();
		jslet('#popmenu').show(offset.left, offset.top + jqButton.outerHeight());
	}
	 
	/**
	 * 批量刷菜单配置项
	 */
	popupMenuCfg = { type: 'Menu', onItemClick: onRefreshItemClick, items: [
          { id: 'senderToPreSiteCode', name: '寄站刷新上一站'},
          { id: 'signBranchToNextSiteCode', name: '签收站刷新下一站'},
          { id: 'signBranchToReceiverDest', name: '签收目的地刷新目的地'},
          { id: 'waybillDestToReceiverDest', name: '运单目的地刷新目的地'},
          { id: 'manualRefresh', name: '指定批量刷新'},
      ]
	};
	
	
	var dialogManualRefresh = Clui.createDialog({
		title: '批量刷新',
		contentId: 'dialogManualRefresh',
		width: 300,
        height: 200,
        buttons:[]
	});
	
	DataSet.showDialogManualRefresh = function(){
		manualRefreshDs.cancel();
		dialogManualRefresh.show();
	};
	
	
	
	var callFeeData = function(){
		var dataList = getSelectedList();
		if(!dataList){
			return;
		}
		var runNum = 0;
		var size = dataList.length;
		for(var i =0 ; i < size ; i++){
			var dataItem = dataList[i];
			calcFees(dataItem,function(){
				runNum++;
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
					dataItem.backBillRemark = sheetDs.getFieldValue('backBillRemark');
					dataItem.goodsTypeId = sheetDs.getFieldValue('goodsTypeId');
					
					dataItem.arCollectFee = sheetDs.getFieldValue('arCollectFee');
					dataItem.arGoodsPaymentFee = sheetDs.getFieldValue('arGoodsPaymentFee');
					dataItem.goodsPayment = sheetDs.getFieldValue('goodsPayment');
					dataItem.collectAmount = sheetDs.getFieldValue('collectAmount');
					
					dataItem.manual = manual;
					dataList.push(dataItem);
				}
			}
		});
		return dataList;
	}
	
	var success = '成功';
	var fineCall = function(dataList){
		var size = dataList.length;
		try {
			syncChange = true;
			for(var i =0 ; i < size ; i++){
				var dataItem = dataList[i];
				sheetDs.recno(dataItem.recno);
				
				var transError = dataItem.transError;
				var deliveryError = dataItem.deliveryError;
				
				// 到付手续费
				if(dataItem.arCollectFee){
					sheetDs.setFieldValue("arCollectFee" ,dataItem.arCollectFee);
				}
				//货款手续费
				if(dataItem.arGoodsPaymentFee){
					sheetDs.setFieldValue("arGoodsPaymentFee" ,dataItem.arGoodsPaymentFee);
				}
				
				if(transError == success && deliveryError == success){
					sheetDs.setFieldValue("error" ,'<font color=red>' + success + '</font>');
					sheetDs.setFieldValue("arTransferFee" ,dataItem.arTransferFee);
					sheetDs.setFieldValue("apDeliveryFee" ,dataItem.apDeliveryFee);
				} else {
					var error = '';
					if(transError != success){
						error += transError;
						sheetDs.setFieldValue("arTransferFee" ,0);
					}else{
						sheetDs.setFieldValue("arTransferFee" ,dataItem.arTransferFee);
					}
					
					if(deliveryError != success) {
						error += deliveryError;
						sheetDs.setFieldValue("apDeliveryFee" ,0);
					}else{
						sheetDs.setFieldValue("apDeliveryFee" ,dataItem.apDeliveryFee);
					}
					sheetDs.setFieldValue("error" ,'<font color=red>' + error + '</font>');
				}
			}
		} finally {
			syncChange = false;
		}
	}
	
	
	
	/**
	 * 调用报价公式计算费用
	 */
	function calcFees(dataItem ,fineback){
		
		var arCollectFee = dataItem.arCollectFee;
		var arGoodsPaymentFee = dataItem.arGoodsPaymentFee;
		
		var goodsPayment = dataItem.goodsPayment;
		var collectAmount = dataItem.collectAmount;
		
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
		var goodsTypeId = dataItem.goodsTypeId;
		
		var backBillRemark = dataItem.backBillRemark;
		var isBackBill = backBillRemark ? '1' : '0';
		
		var isPaymentCollect = goodsPayment != null && goodsPayment > 0 ? '1' : '0';
		
		// 如果不是手工算费，则调用报价公式计算费用
		if(manual == null || manual == 0){
			
			var params2 = {
			   "branchCode" : center,					//网点编号(必填)
			   "calFeeMode" : calFeeMode,				//计费方式(必填)
			   "quoteType" : "2",						//报价类型 (必填)可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价
			   "shippingMethodId" : shippingMethodId,	//送货方式
			   "transportTypeId" : transportTypeId,		//运输方式
			   "goodsTypeId" : goodsTypeId,				//货物类型
			   "pickupMethodId" : pickupMethodId,		//收货方式
			   "isPaymentCollect" : isPaymentCollect,	//代收货款
			   "isBackBill" : isBackBill,				//回单
			   "weight" : weight,						//重量（重量、体积、件数三者必选其一）
			   "volume" : volume,						//体积
			   "counts" : quantity,   					//件数
			   "destination": receiverDestination,		//目的地(必填)
			   "senderBranch": senderBranch,			//寄件网点(必填)
			   "showAlert": false,						//不弹框提示
	   	   };
				
			var params3 = {
			   "branchCode" : center,					//网点编号(必填)
			   "calFeeMode" : calFeeMode,				//计费方式(必填)
			   "quoteType" : "3",						//报价类型（必填） 可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价
			   "shippingMethodId" : shippingMethodId,	//送货方式
			   "transportTypeId" : transportTypeId,		//运输方式
			   "pickupMethodId" : pickupMethodId,		//收货方式
			   "goodsTypeId" : goodsTypeId,				//货物类型
			   "isPaymentCollect" : isPaymentCollect,	//代收货款
			   "isBackBill" : isBackBill,				//回单
			   "weight" : weight,						//重量（重量、体积、件数三者必选其一）
			   "volume" : volume,						//体积
			   "counts" : quantity,						//件数
			   "destination": receiverDestination,		//目的地(必填)
			   "senderBranch": senderBranch,			//寄件网点(必填)
			   "showAlert": false,						//不弹框提示
	   	   };
			
			var serviceList = serviceFeeDs.dataList();
			for(var i=0; i<serviceList.length; i++){
				var fee = serviceList[i];
				if('CL5' == fee.feeCode){
					dataItem.arCollectFee = Utils.accMul(collectAmount,fee.rate);
				}
				if('CL6' == fee.feeCode){
					dataItem.arGoodsPaymentFee = Utils.accMul(goodsPayment,fee.rate);
				}
			}
			
			//计算中转费
			BizUtils.calFee(params2,function(result,errMsg) {
				if(errMsg){
					dataItem.transError = '中转费 > ' + errMsg;
					dataItem.arTransferFee = 0;
				}else{
					dataItem.transError = '成功';
					dataItem.arTransferFee = result;
				}
				
				
				// 计算派件费
				BizUtils.calFee(params3,function(result,errMsg){
					if(errMsg){
						dataItem.deliveryError = '派件费 > ' + errMsg;
						dataItem.apDeliveryFee = 0;
					} else {
						dataItem.deliveryError = '成功';
						dataItem.apDeliveryFee = result;
					}
					fineback();
				});
			});
		}
	}
	
	/**
	 * 按钮绑定事件
	 */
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
	
	BizCommonUtils.createAction('fin_accountsheet', actions);
	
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
	        	
	Utils.autoPageSize();

	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});
