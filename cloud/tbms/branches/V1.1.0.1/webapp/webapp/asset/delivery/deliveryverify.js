/**
 * Title: Delivery
 * Author: Jerry.Chen
 * Date: 2015-03-01
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./deliveryverify-ds"),
		DetailView = require('../waybill/waybilldetail');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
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
	
	// 搜索送货运单货物 条件
	var deliveryCriteria = DataSet.deliveryCriteria;
	deliveryCriteria.getField('deliveryTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	deliveryCriteria.insertRecord();
	deliveryCriteria.setFieldValue('deliveryTime', datestart, 0);
	deliveryCriteria.setFieldValue('deliveryTime',dateend, 1);
	
	var subDeliveryDetailDs = DataSet.tempSubDeliveryDetailDs;
	
	// 送货运单货物表格
	var deliveryDs = DataSet.deliveryDs;
	deliveryDs.queryUrl('/cl-restapi/delivery/finddeliverystock.do');
	
	// 基础资料 - 客户信息
	var customerDs = DataSet.customerDs;
	customerDs.queryUrl('/cl-restapi/stock/getcustomer.do');
	customerDs.query();
	
	// 签收输入信息
	var signDs = DataSet.signDs;
	signDs.insertRecord();
	signDs.recordClass('com.chenlai.cloud.tms.sign.Sign');
	signDs.queryUrl('/cl-restapi/sign/query.do');
	signDs.submitUrl('/cl-restapi/sign/save.do');
	signDs.readOnly(true);
	
	//按钮业务可用控制
	$("#btnSign").attr("disabled","true");
	$("#btnSignCancel").attr("disabled","true");
	$("#btnException").attr("disabled","true");
	
	// 送货车辆费用总和
	var feesDs = DataSet.feesDs;
	feesDs.recordClass('com.chenlai.cloud.tms.delivery.fee.DeliveryFee');
	feesDs.queryUrl('/cl-restapi/delivery/findtotalfee.do');
	
	
	DataSet.showPage = function(){
		var wayBillNo = deliveryDs.getFieldValue('wayBillNo');
		DetailView.showPage(wayBillNo, 1);
	};
	
	
	var skipTextareaChange = false;
	deliveryCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "wayBillNos") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(deliveryCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   }
    });
	
	
	deliveryDs.onFieldChange(function(fieldName, fieldValue){
   	   if(fieldName == "wayBillNo") {
   		   console.log('定位运单号');
   		   events.doLocation();
   	   }
    });
	
	// 配送弹出框
	var exceptionDialog = Clui.createDialog({
		title: '配送异常处理',
		contentId: 'exceptionDialog',
		width: '40%',
        height: 530,
        buttons:[]
	});
    
	// 供问题件登记回调用
	window.getDeliveryWayBillNo = function() {
		return deliveryDs.getFieldValue('wayBillNo');
	}
	
	// 供问题件登记回调用
	window.restoreStock = function() {
		var wayBillNo = deliveryDs.getFieldValue('wayBillNo');
		var deliveryNo = deliveryDs.getFieldValue('deliveryNo');
		
		deliveryDs.setFieldValue('deliveryNo',deliveryNo);
		deliveryDs.submitUrl('/cl-restapi/delivery/restorestock.do');
		deliveryDs.submit({deliveryNo:deliveryNo,wayBillNo:wayBillNo}).done(function(model){
			exceptionDialog.close();
			events.doDeliveryQuery();
			Clui.alert(model.extraInfo.success);
		});
	}
	
	var events = {
		
		// 提交货物签收信息
		submitSign:function(){
			if (signDs.confirm()) {
				
				var realCollectAmount = signDs.getFieldValue('realCollectAmount');// 实收到付款
				var realGoodsPayment = signDs.getFieldValue('realGoodsPayment');// 实代收货款金额
				
				var collectAmount = deliveryDs.getFieldValue('collectAmount');//到付金额 
				var goodsPayment = deliveryDs.getFieldValue('goodsPayment');//代收货款 
				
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
				
				signDs.setFieldValue('wayBillNo',deliveryDs.getFieldValue('wayBillNo'));
				signDs.getRecord().goods = DataSet.tempSubDeliveryDetailDs.selectedRecords();
				signDs.getRecord().signType = 'delivery';
				
				$('body').showLoading();
				
				signDs.submit().done(function(model){
					$('body').hideLoading();
					if(!model) { 
				        return;
				    }
					events.doDeliveryQuery();
					Clui.alert(model.extraInfo.success);
				}).fail(function(){
					$('body').hideLoading();
				});
			}
		},
		
		// 查询方法
		doDeliveryQuery:function(){
			
			
			$('body').showLoading();
			
			deliveryDs.query(deliveryCriteria.getRecord()).done(function(){
				DataSet.tempSubDeliveryDetailDs.dataList(deliveryDs.dataList());
				
				$('body').hideLoading();
			});
		},
		
		// 查询条件清空方法
		doCriteriaClear:function(){
			deliveryCriteria.cancel();
			deliveryCriteria.insertRecord();
			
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
			deliveryCriteria.setFieldValue('deliveryTime', datestart, 0);
			deliveryCriteria.setFieldValue('deliveryTime',dateend, 1);
			
		},
		
		// 定位数据
		doLocation:function(){
			var wayBillNo = deliveryDs.getFieldValue('wayBillNo');
			deliveryDs.cancel();
			deliveryDs.find('[wayBillNo] == "'+ wayBillNo +'"');
		},
		
		// 签收信息清空方法
		doSignClear:function(){
			signDs.cancel();
			signDs.insertRecord();
		},
		
		// 异常处理
		doException:function(){
			exceptionDialog.show();
			$("#exceptionFrame").attr('src','../waybill/troublepackageadd.html');
		}
	};
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.doDeliveryQuery, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.doCriteriaClear, actionCode: 'query'},
		{selector: '#btnLocation', evt:'click', func:events.doLocation, actionCode: 'save'},
		{selector: '#btnSign', evt:'click', func:events.submitSign, actionCode: 'save'},
		{selector: '#btnSignCancel', evt:'click', func:events.doSignClear, actionCode: 'save'},
		{selector: '#btnException', evt:'click', func:events.doException, actionCode: 'save'},
	];
	
	BizCommonUtils.createAction('st_deliveryverify', actions);
	        	
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});
