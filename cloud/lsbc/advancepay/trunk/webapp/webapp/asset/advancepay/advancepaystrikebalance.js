/**
 * Title: rechargeAdvancePay Author: Summer.Wu Date: 2015-09-01
 */
define(function(require) {
	
	var jslet = require('jslet-ui'),// 引入jslet包
		Clui = require('clui'),// 引入文件上传包
		DataSet = require('./advancepaystrikebalance-ds'),// 引入dataset
	 	Utils = require('common').utils;//引入公共资源包
	var menuId = Utils.request('menuId');
	var BizCommonUtils = require("bizcommon").bizutils;
	var Cache = require("bizcommon").bizcache;
	
	var accountTypeDefaultValue = Utils.request('accounttype');//默认账户类型
	var actionBocode = "";//动作权限
	if(accountTypeDefaultValue == 0){
		actionBocode = "ap_js_advancerecord_strike_balance";
	}else if(accountTypeDefaultValue == 1){
		actionBocode = "ap_fin_advancerecord_strike_balance";
	}
	
	var dsAdvanceRecord = DataSet.dsAdvanceRecord;
	dsAdvanceRecord.submitUrl("/cl-restapi/advancerecord/strikebalance.do");
	dsAdvanceRecord.recordClass("com.chenlai.cloud.advancepay.AdvanceRecord");

	var feeTpyeCloneDs = DataSet.feeTpyeDs.clone();
	
	Cache.queryData('d_pub_fee').done(function(data) {
    	if(data){
    		DataSet.feeTpyeDs.dataList(data);
    		if(accountTypeDefaultValue == 1){
    			DataSet.feeTpyeDs.fixedFilter('([feeCode] == "CL8")');
    		} else if(accountTypeDefaultValue == 0){
    			DataSet.feeTpyeDs.fixedFilter('([feeCode] != "CL8")');
    		}
    		DataSet.feeTpyeDs.filtered(true);
    		feeTpyeCloneDs.dataList(DataSet.feeTpyeDs.dataList());
    	}
    });
	
	//选择网点时，费用名称发生改变，根据预付款费用设置来改变
	dsAdvanceRecord.onFieldChange(function(fieldName, fieldValue){
		if(fieldName == 'branchCode'){
			
			// 只有常用费用才有预付款费用设置
			if (accountTypeDefaultValue == 0){
				
				DataSet.feeTpyeDs.dataList(null);
				var reqData =  {'branchCode':fieldValue};
				var newData = [];
				
				Utils.ajax({
					url : "/cl-restapi/advanceaccount/getadvancefeetypebybranch.do",
					async : false,
					data: reqData,
					successHandler : function(result) {
						if (result && result.main) {
							var data =  result.main;
							for(var i=0; i<data.length; i++) {
								var obj = data[i];
								var feeName = getFeeNameByCode(obj.feeCode);
								var newObj = new Object();
								newObj.feeCode = obj.feeCode;
								newObj.feeName = feeName;
								newData.push(newObj);
							}
							DataSet.feeTpyeDs.dataList(newData);
						} else {
							DataSet.feeTpyeDs.dataList(null);
						}
					},
				});
			}
		}
	});
	
	function getFeeNameByCode(feeCode) {
		var data = feeTpyeCloneDs.dataList();
		var feeName;
		for(var i=0; i<data.length; i++) {
			var obj = data[i];
			if(obj.feeCode == feeCode) {
				feeName = obj.feeName;
			}
		}
		return feeName;
	}
	
	/**
	 * 事件组
	 */
	var events = {
		save : function(){
			
			var feeTypeData = DataSet.feeTpyeDs.dataList();
			if(!feeTypeData || feeTypeData.length <= 0){
				Clui.show('费用名称不能为空',null,"error");
				return;
			}
			
			dsAdvanceRecord.setFieldValue("accountType",accountTypeDefaultValue);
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
	
	BizCommonUtils.createAction('ap_fin_advancerecord_strike_balance', actions);
	
	
	//网点模糊查询
	window.doGetFilterByBranch=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
//	Utils.autoPageSize(320);
	jslet.ui.install(null,parent.globalModule.pageDone(menuId));
});
