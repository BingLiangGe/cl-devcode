/**
 * Title: Delivery
 * Author: Jerry.Chen
 * Date: 2015-05-21
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./goodspaymentreceive-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var queryCriteria = DataSet.queryCriteria;
	queryCriteria.insertRecord();
	setEtdTime();	
	
	var paymentAccountDs = DataSet.paymentAccountDs;
	paymentAccountDs.recordClass('com.chenlai.cloud.tms.collectionfee.GoodsPaymentAccount');
	paymentAccountDs.queryUrl('/cl-restapi/goodspaymentaccount/findreceive.do');
	
	var sumDs = DataSet.sumDs;
	
	paymentAccountDs.datasetListener(doSelectSum);

	// 选择后调用的函数
	function doSelectSum(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {
			sum();
		}
	}
	
	/**
	 * 计算选择合计项
	 */
	function sum(){
		var selectData = paymentAccountDs.selectedRecords();
		var goodsPayment = 0,payAmountCash = 0,payAmountPos=0;
		var count = 0;
		
		$.each(selectData, function(key, obj) {
			goodsPayment += obj.goodsPayment;
			if(obj.payMethod == 1){
				payAmountCash += obj.payAmount;
			} else if (obj.payMethod == 3){
				payAmountPos += obj.payAmount;
			}
			count+=1;
		});
		
		sumDs.setFieldValue('wayBillNoSum',count);
		sumDs.setFieldValue('goodsPaymentSum',goodsPayment);
		sumDs.setFieldValue('payAmountCash',payAmountCash);
		sumDs.setFieldValue('payAmountPos',payAmountPos);
	}
	
	var events = {
			
			doSave:function(){
				
				var selectData = paymentAccountDs.selectedRecords();
				if(selectData == null ||  selectData.length == 0) {
					Clui.show('无数据可提交，请先选择数据');
					return;
				}
				$("#table").showLoading();
				paymentAccountDs.submitSelected('/cl-restapi/goodspaymentaccount/updatereceive.do').done(function(model) {
					$("#table").hideLoading();
					if(!model) { 
				        return;
				    }
					events.doQuery();
					sumDs.dataList(null);
					Clui.alert(model.extraInfo.success);
				});
			},
			
			doQuery:function() {
				$("#table").showLoading();
				paymentAccountDs.query(queryCriteria.getRecord()).done(function(result){
					$("#table").hideLoading();
					var wayBillNos = queryCriteria.getFieldValue('wayBillNos');
					
//					if(wayBillNos != null && wayBillNos != '' ){
//						var targetcollectstate = paymentAccountDs.getFieldValue('targetCollectState');
//						if(targetcollectstate != 1){
//							queryCriteria.setFieldValue('collectState',2);
//						}
//					}
					
					var collectState = queryCriteria.getFieldValue('collectState');
					if (collectState == true){
						if (result.main.length > 0){
							$('#btnSave').attr('disabled',true);
						}
					}else{
						if(collectState != null){
							if (result.main.length > 0){
								$('#btnSave').attr('disabled',true);
							}
						}
						$('#btnSave').removeAttr('disabled');
					}
				});
			},
			
			doCriteriaClear:function(){
				queryCriteria.cancel();
				queryCriteria.insertRecord();
				setEtdTime();
			},
	};
	
	
	function setEtdTime() {
		var datestart = new Date();
		datestart.setMonth(datestart.getMonth()-3);
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		var dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		queryCriteria.getField('etd').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		queryCriteria.setFieldValue('etd', datestart, 0);
		queryCriteria.setFieldValue('etd', dateend, 1);
	}
	
	window.filterCustomer = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	
	window.filterBranch = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
//	//点击事件
//	var eventMap = {
//			"#btnSave click":events.doSave,
//			"#btnQuery click":events.doQuery,
//			"#btnClear click":events.doCriteriaClear,
//	};
//	
//	//启用事件
//	Utils.fireEvent(eventMap);
	
	var actions =  [
	            	{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: 'goodspaymentreceive_query'},
	            	{selector: '#btnClear', evt:'click', func:events.doCriteriaClear, actionCode: 'goodspaymentreceive_query'},
	            	{selector: '#btnSave', evt:'click', func:events.doSave, actionCode: 'goodspaymentreceive_edit'},	            	
	            ];

	BizCommonUtils.createAction('fin_goodspaymentaccount_goodspaymentreceive', actions);
	
	Utils.autoPageSize(180);
	
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
	
});
