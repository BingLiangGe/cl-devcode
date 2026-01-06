/**
 * Title: rechargeAdvancePay Author: Summer.Wu Date: 2015-09-01
 */
define(function(require) {
	
	var jslet = require('jslet-ui'),// 引入jslet包
		Clui = require('clui'),// 引入文件上传包
		DataSet = require('./rechargeadvancepay-ds'),// 引入dataset
	 	Utils = require('common').utils;//引入公共资源包
	
	var menuId = Utils.request('menuId');
	var BizCommonUtils = require("bizcommon").bizutils;
	
	var advancepayTypeNum = 1;//货款预付款
	
	var dsAdvanceRecord = DataSet.dsAdvanceRecord;
	dsAdvanceRecord.submitUrl("/cl-restapi/advancerecord/recharge.do");
	dsAdvanceRecord.recordClass("com.chenlai.cloud.advancepay.AdvanceRecord");
	
	initialize();  
	
	dsAdvanceRecord.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'branchCode' &&  fieldValue != null) {
			var accountDoneEvent = DataSet.dsAccount.query({"branchCode":fieldValue,"advancepayType":advancepayTypeNum});
			if (accountDoneEvent) {
				accountDoneEvent.done(function(result) {
					if(!result) {
				        return;
				    } 
					if (result && result.main) {
						var data =  result.main;
						DataSet.dsAccount.dataList(null);
						DataSet.dsAccount.dataList(data);
					}
				 }).fail(function(result){
					  if(!result) {
						  return;
					  }
					Clui.show(result.errorCode,null,"warning");
				});
			};
		}
	});
	
	
	//初始化
	function initialize() {
		dsAdvanceRecord.insertRecord();
		dsAdvanceRecord.setFieldValue("payDate",new Date());//默认交款日期为当前时间
	}
	
	/**
	 * 事件组
	 */
	var events = {
		save : function(){
			//费用类型为提现，则amout为负
			if(dsAdvanceRecord.getFieldValue('feeCode') == 'CL10'){
				var amount = dsAdvanceRecord.getFieldValue('amount');
				dsAdvanceRecord.setFieldValue('amount',-amount);
			}
			dsAdvanceRecord.setFieldValue("advancepayType",advancepayTypeNum);
			DataSet.dsAccount.iterate(function(){
				var accountId = this.getFieldValue("accountId");
				if(dsAdvanceRecord.getFieldValue("accountId") == accountId){
					dsAdvanceRecord.setFieldValue("accountType",this.getFieldValue("accountType"));
				}
			});
			dsAdvanceRecord.submit().done(function(data){
				 if(!data) { 
				        return;
				 }
				 if(!data.errorCode){
					 Clui.show("操作成功！");
					 dsAdvanceRecord.dataList(null);
					 initialize();
				 } else {
					 Clui.show(result.errorCode,null,"error");
				 }
			});
		},
		
		cancel : function(){
			dsAdvanceRecord.dataList(null);
			initialize();  
		}
	};
	
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'recharge_save'},
		{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'recharge_save'}
	];
	BizCommonUtils.createAction('ap_fin_advancerecord_recharge', actions);
	
	//网点模糊查询
	window.doGetFilterByBranch=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	jslet.ui.install(null,parent.globalModule.pageDone(menuId));
});
