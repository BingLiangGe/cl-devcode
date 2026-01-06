/**
 * Title: Delivery
 * Author: Jerry.Chen
 * Date: 2015-02-04
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DetailView = require('../waybill/waybilldetail'),
		DataSet = require("./delivery-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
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
	
	
	var pdaImportDs = DataSet.pdaImportDs;
	pdaImportDs.recordClass('com.chenlai.cloud.ttms.express.entity.TransitBill');
	pdaImportDs.queryUrl('/cl-restapi/delivery/importpdadata.do');
	
	$('#btnPrint').attr('disabled',true);
	$('#btnPdaimport').attr('disabled',true);
	
	feesDs.onFieldChange(function(fieldName, fieldValue){
   	   if(fieldName == "amount") {
   		   	feesDs.confirm();
   	   }
    });
	
	DataSet.showPage = function(){
		var wayBillNo = stockDs.getFieldValue('wayBillNo');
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
	
	function submitSuccessAction(model){
		feesDs.readOnly(true);
	 	stockDs.readOnly(true);
	 	deliveryCriteria.readOnly(true);
	 	deliveryDs.readOnly(true);
	 	
	 	$('#btnStockQuery').attr('disabled',true);
	 	$('#btnStockClear').attr('disabled',true);
	 	$('#btnAddFee').attr('disabled',true);
	 	$("#btnConfirmDelivery").attr('disabled',true);
	 	
		$("#txtDeliveryNo").val(model.extraInfo.deliveryNo);
		$('#btnPrint').removeAttr('disabled');
		
		Clui.show(model.extraInfo.success);
	}
	
	var events = {
			
			// 提交配载
			submitDelivery:function(){
				
				if(deliveryDs.confirm()){
					
					if(feesDs != null && feesDs.dataList() !=null && feesDs.dataList().length > 0){
						var arr = feesDs.dataList();
						var newArr = [];
						for(var i=0;i<arr.length;i++){
							var obj = arr[i];
							newArr.push(obj.feeId);
						}
						var sortArr = newArr.sort();
						var flag = false;
						for(var i=0;i<newArr.length;i++){
							if (sortArr[i]==sortArr[i+1]){
								Clui.show('费用不能重复，请重新调整!');
								return false;
							}
						}
					}
					
					 if(stockDs.selectedRecords() == null || stockDs.selectedRecords().length==0){
						 Clui.show('请选择要配载的货物');
						 return;
					 }
					 
					 $('body').showLoading();
					 
					 deliveryDs.setFieldValue('deliveryDetails',stockDs.selectedRecords());
					 deliveryDs.setFieldValue('deliveryFees',feesDs.dataList());
					 
					 if (feesDs.dataList() == null || feesDs.dataList().length==0) {
						 Clui.confirm('您未录入费用明细，请确认是否生效？',function(){
								deliveryDs.submit().done(function(model) {
									 $('body').hideLoading();
									 if(!model) { return; }
									 submitSuccessAction(model);
								}).fail(function(){
									$('body').hideLoading();
								});
						 });
					 } else {
						 deliveryDs.submit().done(function(model) {
							 $('body').hideLoading();
							 if(!model) { return; }
							 submitSuccessAction(model);
							 deliveryDs.setFieldValue('deliveryNo',model.extraInfo.deliveryNo);
						}).fail(function(){
							$('body').hideLoading();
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
				
				
				$('body').showLoading();
				
				stockDs.query(deliveryCriteria.getRecord()).done(function(model){
					if(model.main && model.main.length>0) {
						$('#btnPdaimport').removeAttr('disabled');
					}else {
						$('#btnPdaimport').attr('disabled',true);
					}
					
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
				deliveryCriteria.setFieldValue('etd', datestart, 0);
				deliveryCriteria.setFieldValue('etd', dateend, 1);
			},
			
			doNewDelivery:function(){
				feesDs.readOnly(false);
			 	stockDs.readOnly(false);
			 	deliveryCriteria.readOnly(false);
			 	deliveryDs.readOnly(false);
			 	
				deliveryDs.dataList(null);
				feesDs.dataList(null);
				stockDs.dataList(null);
				events.doCriteriaClear();
				$("#btnStockQuery").removeAttr("disabled");
				$("#btnStockClear").removeAttr("disabled");
				$("#btnAddFee").removeAttr("disabled");
				$("#btnConfirmDelivery").removeAttr("disabled");
				$("#txtDeliveryNo").val('系统自动生成');
				
				deliveryDs.setFieldValue('deliveryTime',new Date());
			},
			
			printreport: function(){
				var ds = deliveryDs.dataList()[0];
				var dtl = ds.deliveryDetails;
				var fee = ds.deliveryFees;
				var amount = 0;
				for(var f in fee){
					amount += fee[f].amount;
				}
				ds.otherfee = amount;
				for(var i in ds){
					var toString = Object.prototype.toString;
					if(toString.call(ds[i]) !== '[object Array]' && toString.call(ds[i]) !== '[object Object]'){
						for(var k = dtl.length - 1; k >= 0; k--){
							dtl[k][i] = ds[i];
						}
					}
				}
				for(var k = dtl.length - 1; k >= 0; k--){
					var value = dtl[k];
					for(var p in value){
						if(value.hasOwnProperty(p)){
							var low = p.toLowerCase();
							if(!value[low]){
								value[low] = value[p];
								delete value[p];	
							}
						}
					}
				}
				BizCommonUtils.printReport({'view_delivery': dtl}, user.tenantId, '送货清单');
			},
			
			pdaImport: function(){
				
				var truckNo = deliveryDs.getFieldValue('truckNo');
				if(truckNo == null || truckNo == ''){
					Clui.show('请输入车辆编号!');
					return;
				}
				
				if(stockDs == null || stockDs.dataList() == null || stockDs.dataList().length == 0){
					Clui.show('库存信息为空，无法完成PDA数据匹配！');
					return;
				}
				
				$('body').showLoading();
				pdaImportDs.query({'truckNo':truckNo}).done(function(model){
					console.log(model.main);
					var pdalist = model.main;
					if(pdalist){
						
						var checkData = [];
						var uncheckData = [];
						
						stockDs.iterate(function(){
						 	var wayBillNo = this.getFieldValue('wayBillNo');
						 	var isWayBillNoIn = false;
						 	for(var i=0;i<pdalist.length;i++) {
						 		var obj = pdalist[i];
						 		if(obj.orderNo == wayBillNo){
						 			isWayBillNoIn = true;
						 		}
						 	}
						 	if(isWayBillNoIn) {
						 		this.selected(true);
						 		checkData.push(this.getRecord());
						 	} else {
						 		this.selected(false);
						 		uncheckData.push(this.getRecord());
						 	}
						});
						
						var allData = checkData.concat(uncheckData);
						
						stockDs.dataList(null);
						stockDs.dataList(allData);
						
						jslet('#stockTable').renderAll();
					}
					$('body').hideLoading();
				});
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
	
	var actions =  [
		{selector: '#btnStockQuery', evt:'click', func:events.doStockQuery, actionCode: 'query'},
		{selector: '#btnStockClear', evt:'click', func:events.doCriteriaClear, actionCode: 'query'},
		{selector: '#btnAddFee', evt:'click', func:events.addFeeRow, actionCode: 'save'},
		{selector: '#btnConfirmDelivery', evt:'click', func:events.submitDelivery, actionCode: 'save'},
		{selector: '#btnNewDelivery', evt:'click', func:events.doNewDelivery, actionCode: 'save'},
		{selector: '#btnPrint', evt:'click', func:events.printreport, actionCode: 'save'},
		{selector: '#btnPdaimport', evt:'click', func:events.pdaImport, actionCode: ''},
	];
	
	BizCommonUtils.createAction('st_delivery', actions);
	        	
	Utils.autoPageSize(330);

	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
