/**
 * Title: Delivery
 * Author: Jerry.Chen
 * Date: 2015-02-04
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Utils = require("utils"),
	Clui = require("clui"),
	DetailView = require('../../waybill/src/waybilldetail'),
	DataSet = require("./delivery-ds");
	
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
	
	
	var deliveryDs = DataSet.deliveryDs;
	deliveryDs.recordClass('com.chenlai.cloud.tms.delivery.Delivery');
	deliveryDs.submitUrl('/cl-restapi/delivery/save.do');
	deliveryDs.appendRecord();
	deliveryDs.setFieldValue('deliveryTime',new Date());
	
	var stockDs = DataSet.stockDs;
	stockDs.recordClass('com.chenlai.cloud.tms.stock.Stock');
	stockDs.queryUrl('/cl-restapi/delivery/getstock.do');
	
	var deliveryCriteria = DataSet.deliveryCriteria;
	deliveryCriteria.getField('etd').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	deliveryCriteria.insertRecord();
	deliveryCriteria.setFieldValue('etd', datestart, 0);
	deliveryCriteria.setFieldValue('etd', dateend, 1);
	
	var customerDs = DataSet.customerDs;
	customerDs.queryUrl('/cl-restapi/stock/getcustomer.do');
	customerDs.query();
	
	var feesDs = DataSet.feesDs;
	
	DataSet.showPage = function(){
		var wayBillNo = stockDs.getFieldValue('wayBillNo');
		DetailView.showPage(wayBillNo, 1);
	};
	
	
	var skipTextareaChange = false;
	deliveryCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "wayBillNos") {
   		   skipTextareaChange = Utils.limitTextAreaLines(deliveryCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   }
    });
	
	var events = {
			
			// 提交配载
			submitDelivery:function(){
				
				if(deliveryDs.confirm()){
					 if(stockDs.selectedRecords() == null || stockDs.selectedRecords().length==0){
						 Clui.show('请选择要配载的货物');
						 return;
					 }
					 
					 deliveryDs.setFieldValue('deliveryDetails',stockDs.selectedRecords());
					 deliveryDs.setFieldValue('deliveryFees',feesDs.dataList());
						
					 if (feesDs.dataList() == null || feesDs.dataList().length==0) {
						 Clui.confirm('您未录入费用明细，请确认是否生效？',function(){
								deliveryDs.submit().done(function(model) {
									$("#txtDeliveryNo").val(model.extraInfo.deliveryNo);
									$("#btnConfirmDelivery").attr('disabled',true);
									Clui.alert(model.extraInfo.success);
								});
						 });
					 } else {
						 deliveryDs.submit().done(function(model) {
								$("#txtDeliveryNo").val(model.extraInfo.deliveryNo);
								$("#btnConfirmDelivery").attr('disabled',true);
								Clui.alert(model.extraInfo.success);
						});
					 }
				}
			},
			
			// 增加一项费用
			addFeeRow:function(){
				feesDs.appendRecord();
			},
			
			// 删除一项费用
			deleteFeeRow:function(){
				feesDs.deleteRecord();
			},
			
			// 查询方法
			doStockQuery:function(){
				stockDs.query(deliveryCriteria.getRecord());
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
				deliveryCriteria.setFieldValue('etd', datestart, 0);
				deliveryCriteria.setFieldValue('etd', dateend, 1);
			}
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
	
	//点击事件
	var eventMap = {
		"#btnStockQuery click":events.doStockQuery,
		"#btnStockClear click":events.doCriteriaClear,
		"#btnAddFee click":events.addFeeRow,
		"#btnConfirmDelivery click":events.submitDelivery
	};
	
	//启用事件
	Utils.fireEvent(eventMap);
	
	jslet.ui.install(null,parent.globalModule.pageDone);
	
	Utils.autoPageSize(250);
});
