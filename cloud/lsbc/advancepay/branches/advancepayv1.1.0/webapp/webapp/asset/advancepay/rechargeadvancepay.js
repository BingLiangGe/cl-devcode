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
	
	var accountTypeDefaultValue = Utils.request('accounttype');//默认账户类型
	var actionBocode = "";//动作权限
	if(accountTypeDefaultValue == 0){ 
		actionBocode = "ap_js_advancerecord_recharge";
	}else if(accountTypeDefaultValue == 1){
		actionBocode = "ap_fin_advancerecord_recharge";
	}
	
	var dsAdvanceRecord = DataSet.dsAdvanceRecord;
	dsAdvanceRecord.submitUrl("/cl-restapi/advancerecord/recharge.do");
	dsAdvanceRecord.recordClass("com.chenlai.cloud.advancepay.AdvanceRecord");
	
	initialize();  
	
	//初始化
	function initialize() {
		dsAdvanceRecord.insertRecord();
		dsAdvanceRecord.setFieldValue("payDate",new Date());//默认交款日期为当前时间
		dsAdvanceRecord.setFieldValue("accountType",accountTypeDefaultValue);//默认账户类型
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
			if(dsAdvanceRecord.getFieldValue('accountType') == null){
				Clui.alert("获取账户类型失败！请重试或联系管理员！");
				return false;
			}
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
