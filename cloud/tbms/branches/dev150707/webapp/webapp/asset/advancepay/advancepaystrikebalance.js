/**
 * Title: rechargeAdvancePay Author: Summer.Wu Date: 2015-09-01
 */
define(function(require) {
	
	var jslet = require('jslet-ui'),// 引入jslet包
		Clui = require('clui'),// 引入文件上传包
		DataSet = require('./advancepaystrikebalance-ds'),// 引入dataset
	 	Utils = require('common').utils;//引入公共资源包
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	
	var dsAdvanceRecord = DataSet.dsAdvanceRecord;
	dsAdvanceRecord.submitUrl("/cl-restapi/advancerecord/strikebalance.do");
	dsAdvanceRecord.recordClass("com.chenlai.cloud.tms.advancepay.AdvanceRecord");

	/**
	 * 事件组
	 */
	var events = {
		save : function(){
			dsAdvanceRecord.submit().done(function(data){
				 if(!data) {
				        return;
				 }
				 if(!data.errorCode){
					 Clui.show("冲账成功！");
					 dsAdvanceRecord.dataList(null);
				 } else {
					 Clui.show(result.errorCode,null,"error");
				 }
			});
		},
		
		cancel : function(){
			dsAdvanceRecord.dataList(null);
		}
	};
	
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'strike_balance_save'},
		{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'strike_balance_save'}
	];
	
	BizCommonUtils.createAction('fin_advancerecord_strike_balance', actions);
	
	
	//网点模糊查询
	window.doGetFilterByBranch=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
//	Utils.autoPageSize(320);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
