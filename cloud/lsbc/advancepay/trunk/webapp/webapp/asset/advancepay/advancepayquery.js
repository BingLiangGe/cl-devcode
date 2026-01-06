/**
 * Title: rechargeAdvancePay Author: Summer.Wu Date: 2015-09-01
 */
define(function(require) {
	
	var jslet = require('jslet-ui'),// 引入jslet包
		Clui = require('clui'),
		DataSet = require('./advancepayquery-ds');//引入公共资源包
	
	var Utils = require('common').utils;
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
	
	var user = Utils.getUser();
	
	var BizCommonUtils = require("bizcommon").bizutils;
	
	var dsAdvanceRecord = DataSet.dsAdvanceRecord,
		dsCriteria = DataSet.dsCriteria,
		branchCode = user.branchCode;
	
	var accountTypeDefaultValue = Utils.request('accounttype');//默认账户类型
	var actionBocode = "";//动作权限
	if(accountTypeDefaultValue == 0){
		actionBocode = "ap_js_fin_advancerecord_query";
	}else if(accountTypeDefaultValue == 1){
		actionBocode = "ap_fin_advancerecord_query";
	}
	
	dsAdvanceRecord.queryUrl("/cl-restapi/advancerecord/query.do");
	var submitSelectedUrl = "/cl-restapi/advancerecord/savereadstate.do";
	dsAdvanceRecord.recordClass("com.chenlai.cloud.advancepay.AdvanceRecord");
	
	//初始化
	function initialize() {
		dsCriteria.insertRecord();
		//设置预付款账户类型
		dsCriteria.setFieldValue("accountType",accountTypeDefaultValue);
		//设置默认时间
		dsCriteria.setFieldValue("timeQueryType",1);
		var eta = new Date();
		eta.setHours(0);
		eta.setMinutes(0);
		eta.setSeconds(0);
		var etd = new Date();
		etd.setHours(23);
		etd.setMinutes(59);
		etd.setSeconds(59);
		dsCriteria.setFieldValue('timeQuery', eta, 0);
		dsCriteria.setFieldValue('timeQuery', etd, 1);
		
		synchronizer.done(function(){
			//判断是否为中心
			if(user.isSettlementCenter != 1){
				dsCriteria.setFieldValue("center", user.settlementCenter);//
				dsCriteria.setFieldValue("branchCode", user.branchCode);//设置为本网点 
			}else{
				dsCriteria.setFieldValue("center", user.branchCode);
			}
		});
	};
	initialize();
	
	dsAdvanceRecord.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'remark'){
			console.log(dsAdvanceRecord.dataList()[0].toString());
		}
	});
	/**
	 * 事件组
	 */
	var events = {
		save: function(){
				dsAdvanceRecord.autoShowError(false);
				var doneEvent = dsAdvanceRecord.submitSelected(submitSelectedUrl);
				doneEvent.done(function(result) {
					 if(!result) { //由于数据校验有错误时，data的值为undefined，不加此判断，则代码会报错。
					        return;
					 }
					 events.query();
				}).fail(function(result){
					  if(!result) { //由于数据校验有错误时，data的值为undefined，不加此判断，则代码会报错。
					        return;
					    }
						Clui.show(result.errorCode,null,"warning");
					});
		},
		
		setRead: function(){
			var data = dsAdvanceRecord.selectedRecords();
			$.each(data, function(key,value){
				if(branchCode == value.branchCode && value.branchRedState != 1){//当前网点为预付款网点且本条未读
					value.branchRedState = 2;//设置为2表示由未读改为已读，在后台转换成1；
				}else if(branchCode == value.center && value.centerRedState != 1){//当前网点为预付款中心网点且本条未读
					value.centerRedState = 2;//设置为2表示由未读改为已读，在后台转换成1；
				};
			});
			events.save();
		},
		
		setUnread: function(){
			var data = dsAdvanceRecord.selectedRecords();
			$.each(data, function(key,value){
				if(branchCode == value.branchCode && value.branchRedState != 0){//当前网点为预付款网点且本条已读
					value.branchRedState = 3;//设置为2表示由未读改为未读，在后台转换成0；
				}else if(branchCode == value.center && value.centerRedState != 0){//当前网点为预付款中心网点且本条已读
					value.centerRedState = 3;//设置为2表示由未读改为未读，在后台转换成0；
				};
			});
			events.save(); 
		},
		
		query : function(){
			etd = dsCriteria.getFieldValue('timeQuery',0).getTime();
			eta = dsCriteria.getFieldValue('timeQuery',1).getTime();
			if((eta - etd)/(1000*60*60*24) > 31){
				Clui.show('查询时间查询跨度不能超过一个月！');
				return false;
			}else{
				//设置预付款账户类型
				dsCriteria.setFieldValue("accountType",accountTypeDefaultValue);
				var doneEvent = dsAdvanceRecord.query(dsCriteria.getRecord());
				if (doneEvent) {
					doneEvent.done(function(result) {
							console.log('查询成功');
					})
				}
			}
		},
		
		cancel : function(){
			dsCriteria.dataList(null);
			dsCriteria.insertRecord();
			//设置预付款账户类型
			dsCriteria.setFieldValue("accountType",accountTypeDefaultValue);
			//设置默认时间
			dsCriteria.setFieldValue("timeQueryType",1);
			var eta = new Date();
			eta.setHours(0);
			eta.setMinutes(0);
			eta.setSeconds(0);
			var etd = new Date();
			etd.setHours(23);
			etd.setMinutes(59);
			etd.setSeconds(59);
			dsCriteria.setFieldValue('timeQuery', eta, 0);
			dsCriteria.setFieldValue('timeQuery', etd, 1);
			
			//判断是否为中心
			if(user.isSettlementCenter != 1){		
				dsCriteria.setFieldValue("center", user.settlementCenter);//
				dsCriteria.setFieldValue("branchCode", user.branchCode);//设置为本网点 
			}else{
				dsCriteria.setFieldValue("center", user.branchCode);
			}
		}, 
		
		exportTable: function(){
			var fileName = '预付款.xlsx', data = dsAdvanceRecord.exportCsv(true, true);
			ENI.exports(data, fileName);
		}
	};
	
	var actions =  [
		{selector: '#btnQuery', evt:'click', func:events.query, actionCode: 'advacerecord_query'},
		{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'advacerecord_query'},
		{selector: '#btnExport', evt:'click', func:events.exportTable, actionCode: 'advacerecord_query'},
		{selector: '#btnSetRead', evt:'click', func:events.setRead, actionCode: 'advacerecord_query'},
		{selector: '#btnSetUnRead', evt:'click', func:events.setUnread, actionCode: 'advacerecord_query'},
	];
	BizCommonUtils.createAction(actionBocode, actions);
	
	//根据阅读状态变色  
  	window.doDisposeState = function(otr, dataset) {
		var branchRedState = dataset.getFieldValue('branchRedState');
		var centerRedState = dataset.getFieldValue('centerRedState');
		var jqTr = $(otr);
		if(centerRedState == 1 && branchRedState == 1){
			//中心、网点均已读
			jqTr.addClass("pro-read");
			jqTr.removeClass("pro-read1");
			jqTr.removeClass("pro-read2");
			jqTr.removeClass("pro-read3");
		}else if(centerRedState == 1 && branchRedState == 0){
			//中心已读、网点未读
			jqTr.addClass("pro-read1");
			jqTr.removeClass("pro-read0");
			jqTr.removeClass("pro-read2");
			jqTr.removeClass("pro-read3");
		}else if(centerRedState == 0 && branchRedState == 1){
			//中心未读、网点已读
			jqTr.addClass("pro-read2");
			jqTr.removeClass("pro-read1");
			jqTr.removeClass("pro-read0");
			jqTr.removeClass("pro-read3");
		}else if(centerRedState == 0 && branchRedState == 0){
			//中心、网点均未读
			jqTr.addClass("pro-read3");
			jqTr.removeClass("pro-read1");
			jqTr.removeClass("pro-read2");
			jqTr.removeClass("pro-read0");
		}
    };
    
	//网点模糊查询
	window.doGetFilterByBranch=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	Utils.autoPageSize(200);  
	jslet.ui.install(null,parent.globalModule.pageDone(menuId));
});
