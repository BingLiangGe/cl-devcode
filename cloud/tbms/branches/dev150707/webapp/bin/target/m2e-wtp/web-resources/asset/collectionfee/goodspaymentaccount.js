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
		DataSet = require("./goodspaymentaccount-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var queryCriteria = DataSet.queryCriteria;
	queryCriteria.insertRecord();
	setEtdTime();	
	
	var paymentAccountDs = DataSet.paymentAccountDs;
	paymentAccountDs.recordClass('com.chenlai.cloud.tms.collectionfee.GoodsPaymentAccount');
	paymentAccountDs.queryUrl('/cl-restapi/goodspaymentaccount/find.do');
	var submitUrl = '/cl-restapi/goodspaymentaccount/update.do';
	
	var sumDs = DataSet.sumDs;
	var payTargetDs = DataSet.payTargetDs;
	payTargetDs.insertRecord();
	var payTargetGuideObj = null;
	
	//付款给单选按钮改变事件
	payTargetDs.onFieldChange(function(fieldName, fieldValue) {
		if (fieldName == "payTarget") {
   		   if (fieldValue == 0 || fieldValue == '0') {
   			   paymentAccountDs.getField('payTarget').visible(false);
   			   paymentAccountDs.getField('payTargetCustomer').visible(true);
   		   } else if (fieldValue == 1 || fieldValue == '1') {
   			   paymentAccountDs.getField('payTarget').visible(true);
   			   paymentAccountDs.getField('payTargetCustomer').visible(false);
   		   }
   		   
   		   jslet.ui.rebindControl(document.getElementById('paymentAccountTable'));
   	   }
    });
	
	paymentAccountDs.datasetListener(doSelectSum);

	// 选择后调用的函数
	function doSelectSum(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {
			sum();
			if(this.selected() && payTargetGuideObj != null && payTargetGuideObj != "") {
				this.setFieldValue('payTarget', payTargetGuideObj);
			} 
		}
	}
	
	//应付对象值改变调用函数 
	queryCriteria.onFieldChange(function(fieldName, fieldValue) {
		 if(fieldValue != null && fieldValue != "" && fieldName == "payTargetGuide") {
		 	payTargetGuideObj = fieldValue;
			paymentAccountDs.iterate(function(){
				if(this.selected()){
					this.setFieldValue('payTarget', payTargetGuideObj);
				}
			})
		   }else{
			    payTargetGuideObj = null;
		   }
	});
	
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
				if(selectData == null || selectData.length == 0) {
					Clui.show('无数据可提交，请先选择数据',null,'warning');
					return;
				}
				
				var selectPayTarget = payTargetDs.getFieldValue('payTarget');
				
				 var waybillnos = '';
				 for(var i=0,len=selectData.length;i<len;i++){
					 var obj = selectData[i];
					 if((selectPayTarget == 1 ||  selectPayTarget == '1')&&(obj.payTarget == null || obj.payTarget == '')){
						 Clui.show("运单号："+ obj.waybillNo + " 的应付对象没有填写！",null,'warning');
						 return ;
					 }
					 var payTarget = selectPayTarget == 1 ||  selectPayTarget == '1'? obj.payTarget : obj.payTargetCustomer;
					 if(payTarget == null || payTarget == '' || payTarget == undefined) {
						 if(waybillnos.indexOf(obj.waybillNo) < 0){
							 waybillnos += obj.waybillNo + ' ';
						 }
					 }
				 }
				 
				 
				 if(waybillnos != '') {
					 Clui.show("操作失败！请选择应付对象！",null,"warning");    
//					 Clui.confirm('[' + waybillnos + ']应付对象  为空，将不进行付款，是否继续？',function() {
//						 paymentAccountDs.submitSelected(submitUrl,false,payTargetDs.getRecord()).done(function(model){
//							 if(!model) { 
//							        return;
//							    }
//							events.doQuery();
//							sumDs.dataList(null);
//							Clui.alert(model.extraInfo.success);
//						});
//					 });
				 } else {
					 $("#table").showLoading();
					 paymentAccountDs.submitSelected(submitUrl,false,payTargetDs.getRecord()).done(function(model){
						 $("#table").hideLoading();
						 if(!model) { 
						        return;
						    }
						 events.doQuery();
						sumDs.dataList(null);
						Clui.show(model.extraInfo.success);
					});
				 }
			},
			
			doQuery:function() {
				
				var wayBillNos = queryCriteria.getFieldValue('wayBillNos');	
				$("#table").showLoading();
				paymentAccountDs.query(queryCriteria.getRecord()).done(function(result){
					$("#table").hideLoading();
//					if(wayBillNos != null && wayBillNos != '' ){
//						var targetcollectstate = paymentAccountDs.getFieldValue('targetCollectState');
//						if(targetcollectstate != 0){
//							queryCriteria.setFieldValue('collectState',2);
//						}
//					}														
					var collectState = queryCriteria.getFieldValue('collectState');
					if (collectState == true){
						if (result.main.length > 0){
							$('#btnSave').attr('disabled',true);
						}
					}else{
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
	
	var actions =  [
	            	{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: 'goodspaymentaccount_query'},
	            	{selector: '#btnClear', evt:'click', func:events.doCriteriaClear, actionCode: 'goodspaymentaccount_query'},
	            	{selector: '#btnSave', evt:'click', func:events.doSave, actionCode: 'goodspaymentaccount_edit'},	            	
	            ];

	BizCommonUtils.createAction('fin_goodspaymentaccount_goodspaymentaccount', actions);
	
	//网点
	window.filterBranch=function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	Utils.autoPageSize(180);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	

});
