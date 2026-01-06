/**
 * Title: Sign
 * Author: Jerry.Chen
 * Date: 2015-02-04
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$");
	var jslet = require("jslet-ui");
	var Utils = require("utils");
	var Clui = require("clui");
	var DataSet = require("./sign-ds");
	
	//设置默认时间为当天00：00:00；
	datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	//设置默认时间为当天23:59:59；
	dateend= new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);
	
	// 自提运单信息
	var stockDs = DataSet.stockDs;
	stockDs.recordClass('com.chenlai.cloud.tms.stock.Stock');
	stockDs.queryUrl('/cl-restapi/sign/getstock.do');
	
	// 自提运单信息查询条件
	var stockCriteria = DataSet.stockCriteria;
	stockCriteria.insertRecord();
	stockCriteria.autoShowError(false);
	
	// 自提录入信息
	var signDs = DataSet.signDs;
	signDs.insertRecord();
	signDs.recordClass('com.chenlai.cloud.tms.sign.Sign');
	signDs.submitUrl('/cl-restapi/sign/save.do');

	
	// 运单货物明细信息
	var stockDetailDs = DataSet.stockDetailDs;
	stockDetailDs.recordClass('com.chenlai.cloud.tms.stock.Stock');
	stockDetailDs.queryUrl('/cl-restapi/sign/getwaybillgoods.do');
	
	
	// 添加事件规则,由寄件网点过滤寄件客户
    var rule = {
    	condition: '[senderBranch]',
    	rules: [{field: "senderCustomer", lookup: {fixedFilter: "[branchCode] == '${senderBranch}'"}}]
    };
    stockCriteria.contextRules([rule]);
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
		dialogPwdConfirm.deliveryPwd = deliveryPwd;
	};
	
	var skipTextareaChange = false;
	stockCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "wayBillNos") {
   		   skipTextareaChange = Utils.limitTextAreaLines(stockCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   }
    });
	
	
	var events = {
			
			// 密码匹配确认
			confirmPwd:function(){
				var inputDeliveryPwd = $("#deliveryPwd").val();
				if(inputDeliveryPwd == dialogPwdConfirm.deliveryPwd){
					dialogPwdConfirm.close();
					DataSet.showEditPage();
				} else {
					Clui.alert('密码不正确!');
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

					signDs.setFieldValue('wayBillNo',stockDs.getFieldValue('wayBillNo'));
					signDs.getRecord().goods = stockDetailDs.dataList();
					signDs.getRecord().signType = 'self';
					signDs.submit().done(function(model){
						dialogEdit.close();
						stockDs.query(stockCriteria.getRecord());
						Clui.show(model.extraInfo.success);
					});
				}
			},
				
			// 查询方法
			doStockQuery:function() {
				stockDs.query(stockCriteria.getRecord());
			},
			
			// 查询条件清空方法
			doCriteriaClear:function() {
				stockCriteria.cancel();
				stockCriteria.insertRecord();
			},
				
			// 签收信息清空方法
			doSignClear:function() {
				dialogEdit.close();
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
	
	// 点击事件
	var eventMap = {
		"#btnStockQuery click":events.doStockQuery,
		"#btnStockClear click":events.doCriteriaClear,
		"#btnPwdConfirm click":events.confirmPwd,
		"#btnSign click":events.submitSign,
		"#btnSignCancel click":events.doSignClear,
	};
	
	// 启用事件
	Utils.fireEvent(eventMap);
	
	jslet.ui.install(null,parent.globalModule.pageDone);
	
	Utils.autoPageSize();
});
