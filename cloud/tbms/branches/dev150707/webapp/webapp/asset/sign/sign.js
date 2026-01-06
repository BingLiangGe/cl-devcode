/**
 * Title: Sign
 * Author: Jerry.Chen
 * Date: 2015-02-04
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$");
	var jslet = require("jslet-ui");
	var Utils = require("common").utils;
	var Clui = require("clui");
	var DataSet = require("./sign-ds");
	var ENI = require('common').ENI;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	// 自提运单信息
	var stockDs = DataSet.stockDs;
	stockDs.recordClass('com.chenlai.cloud.tms.stock.Stock');
	stockDs.queryUrl('/cl-restapi/sign/getstock.do');
	
	// 自提运单信息查询条件
	var stockCriteria = DataSet.stockCriteria;
	stockCriteria.insertRecord();
	stockCriteria.autoShowError(false);
	setEtdTime();
	
	// 自提录入信息
	var signDs = DataSet.signDs;
	signDs.insertRecord();
	signDs.recordClass('com.chenlai.cloud.tms.sign.Sign');
	signDs.submitUrl('/cl-restapi/sign/save.do');

	
	// 运单货物明细信息
	var stockDetailDs = DataSet.stockDetailDs;
	stockDetailDs.recordClass('com.chenlai.cloud.tms.stock.Stock');
	stockDetailDs.queryUrl('/cl-restapi/sign/getstock.do');
	
	var deliveryPwdDs = DataSet.deliveryPwdDs;
	
	// 添加事件规则,由寄件网点过滤寄件客户
    var rule = {
    	condition: '[senderBranch]',
    	rules: [{field: "customer", lookup: {fixedFilter: "[branchCode] == '${senderBranch}'"}}]
    };
    
    var rule1 = {
    	condition: '![senderBranch]',
		rules:[
			{field: "customer",lookup: {fixedFilter: "1"}}
		]
	};
    
    stockCriteria.contextRules([rule,rule1]);
    stockCriteria.enableContextRule();
    
	// 自提详细弹出框
	var dialogEdit = Clui.createDialog({
		title: '自提登记',
		contentId: 'dialogDetail',
		width: '90%',
        height: 530,
        buttons:[]
	});
	
	// 密码确认弹出框
	var dialogPwdConfirm = Clui.createDialog({
		title: '请输入自提密码',
		contentId: 'dialogPwdConfirm',
		width: 300,
        height: 100,
        buttons:[]
	});
	
	// 弹出自提详细框
	DataSet.showEditPage = function(){
		var curTime = new Date();
		signDs.setFieldValue('shippingDate', curTime);
		signDs.setFieldValue('getCollectDate', curTime);
		signDs.setFieldValue('getPaymentDate', curTime);
		signDs.setFieldValue('signDate', curTime);
		dialogEdit.show();
	};
	
	// 弹出密码确认框
	DataSet.showPwdConfirmPage = function(deliveryPwd){
		dialogPwdConfirm.show();
		deliveryPwdDs.focusEditControl('deliveryPwd');
		dialogPwdConfirm.deliveryPwd = deliveryPwd;
	};
	
	var skipTextareaChange = false;
	stockCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "wayBillNos") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(stockCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   }
    });
	
	deliveryPwdDs.onFieldChange(function(fieldName, fieldValue){
   	   if(fieldName == "deliveryPwd") {
   		   if(fieldValue.trim() != ''){
   			   events.confirmPwd();
   		   }
   	   }
    });
	
	function setEtdTime() {
		var datestart = new Date();
		datestart.setDate(datestart.getDate()-7);
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		var dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		stockCriteria.getField('etd').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		stockCriteria.setFieldValue('etd', datestart, 0);
		stockCriteria.setFieldValue('etd', dateend, 1);
	}
	
	var events = {
			
			// 密码匹配确认
			confirmPwd:function(){
				var inputDeliveryPwd = deliveryPwdDs.getFieldValue('deliveryPwd');
				if(inputDeliveryPwd == dialogPwdConfirm.deliveryPwd){
					dialogPwdConfirm.close();
					DataSet.showEditPage();
				} else {
					Clui.show('提货密码不正确!');
					deliveryPwdDs.focusEditControl('deliveryPwd');
				}
			},
			
			// 提交自提货物信息
			submitSign:function(){
				
				if (signDs.confirm()) {
					
					var realCollectAmount = signDs.getFieldValue('realCollectAmount');// 实收到付款
					var realGoodsPayment = signDs.getFieldValue('realGoodsPayment');// 实代收货款金额
					
					var collectAmount = stockDs.getFieldValue('collectAmount');//到付金额 
					var goodsPayment = stockDs.getFieldValue('goodsPayment');//代收货款 
					
					if(realCollectAmount != collectAmount){
						var collectDifference = signDs.getFieldValue('collectDifference');
						if(collectDifference == null || collectDifference == ''){
							Clui.show('实际到付款与到付款有差异，请输入差异原因');
							return;
						}
					}
					
					if(realGoodsPayment != goodsPayment){
						var paymentDifference = signDs.getFieldValue('paymentDifference');
						if(paymentDifference == null || paymentDifference == ''){
							Clui.show('实际代收货款与代收货款有差异，请输入差异原因');
							return;
						}
					}
					
					var list = stockDetailDs.dataList();
					var goodsName = '';
					for(var i=0,len = list.length;i<len;i++){
						var stock = list[i];
						if(stock.currStock != stock.quantity){
							goodsName += stock.goodsName + " ";
							break;
						}
					}
					
					if(goodsName != '') {
						Clui.confirm('货物：['+goodsName+'] 库存数量与运单数量不一致，确认签收吗？',function(){
							signDs.setFieldValue('wayBillNo',stockDs.getFieldValue('wayBillNo'));
							signDs.getRecord().goods = stockDetailDs.dataList();
							signDs.getRecord().signType = 'self';
							
							$('body').showLoading();
							signDs.submit().done(function(model){
								$('body').hideLoading();
								if(!model){
									return;
								}
								dialogEdit.close();
								stockDs.query(stockCriteria.getRecord());
								Clui.show(model.extraInfo.success);
							}).fail(function(){
								$('body').hideLoading();
							});
						});
					} else {
						signDs.setFieldValue('wayBillNo',stockDs.getFieldValue('wayBillNo'));
						signDs.getRecord().goods = stockDetailDs.dataList();
						signDs.getRecord().signType = 'self';
						$('body').showLoading();
						signDs.submit().done(function(model){
							$('body').hideLoading();
							if(!model){
								return;
							}
							dialogEdit.close();
							stockDs.query(stockCriteria.getRecord());
							Clui.show(model.extraInfo.success);
						}).fail(function(){
							$('body').hideLoading();
						});
					}
				}
			},
				
			// 查询方法
			doStockQuery:function() {
				
				$('body').showLoading();
				stockDs.query(stockCriteria.getRecord()).done(function(){
					$('body').hideLoading();
				});
			},
			
			// 查询条件清空方法
			doCriteriaClear:function() {
				stockCriteria.cancel();
				stockCriteria.insertRecord();
				setEtdTime();
			},
				
			// 签收信息清空方法
			doSignClear:function() {
				dialogEdit.close();
			},
			
			//导出
			doExports:function(e){
				
				stockDs.iterate(function(){
				 	this.getField('wayBillAction').visible(false);
				 	this.getField('packageType').visible(false);
				 	this.getField('collectAmount').visible(false);
				 	this.getField('goodsPayment').visible(false);
				 	this.getField('backpaidAmount').visible(false);
				 	this.getField('sendTime').visible(false);
				 	this.getField('backBillNo').visible(false);
				 	this.getField('existBackBill').visible(false);
				 	this.getField('backBillRemark').visible(false);
				 	this.getField('deliveryPwd').visible(false);
				}); 	
				
				var fileName = '自提管理.xlsx', data = stockDs.exportCsv(true, true);
				ENI.exports(data, fileName);
				
				stockDs.iterate(function(){
				 	this.getField('wayBillAction').visible(true);
				 	this.getField('packageType').visible(true);
				 	this.getField('collectAmount').visible(true);
				 	this.getField('goodsPayment').visible(true);
				 	this.getField('backpaidAmount').visible(true);
				 	this.getField('sendTime').visible(true);
				 	this.getField('backBillNo').visible(true);
				 	this.getField('existBackBill').visible(true);
				 	this.getField('backBillRemark').visible(true);
				 	this.getField('deliveryPwd').visible(true);
				}); 	
			}
	};
	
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
	
	window.filterReceiverCustomer = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};	
	
	var actions =  [
		{selector: '#btnStockQuery', evt:'click', func:events.doStockQuery, actionCode: 'query'},
		{selector: '#btnStockClear', evt:'click', func:events.doCriteriaClear, actionCode: 'query'},
		{selector: '#btnPwdConfirm', evt:'click', func:events.confirmPwd, actionCode: 'save'},
		{selector: '#btnSign',		 evt:'click', func:events.submitSign, actionCode: 'save'},
		{selector: '#btnSignCancel', evt:'click', func:events.doSignClear, actionCode: 'query'},
		{selector: '#btnExports', evt:'click', func:events.doExports, actionCode: 'query'},
	];
	
	BizCommonUtils.createAction('st_signfor', actions);
	        	
	Utils.autoPageSize(120);
	
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});
