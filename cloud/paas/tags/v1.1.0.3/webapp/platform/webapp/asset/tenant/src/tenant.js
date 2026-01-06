/**
 * Title: tenant
 * Author: Lance.Lin
 * Date: 2015-01-20
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('utils'),
		Clui = require('clui'),
		DataSet = require('./tenant-ds');
	
	// 取得各个数据集
	var dsTenant = DataSet.dsTenant;
	var dsProvince = DataSet.dsProvince;
	var dsCity = DataSet.dsCity;
	
	// 初始化控件
	var submitUrl = '/cl-restapi/tenant/save.do';
	var queryUrl = '/cl-restapi/tenant/query.do';
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	dsTenant.submitUrl(submitUrl);
	dsTenant.queryUrl(queryUrl);
	dsTenant.recordClass('com.chenlai.cloud.paas.tenant.entity.Tenant');
	
	// 省份
	dsProvince.queryUrl(selectUrl);
	dsProvince.query({bocode:'view_province'});
	
	// 城市
	dsCity.queryUrl(selectUrl);
	dsCity.query({bocode:'view_city'});
	
	//查询条件
	var dsCriteria = dsTenant.clone('dsCriteria', ['tenantName', 'status']);
	
	//取消必选框
	dsCriteria.getField('tenantName').required(false);
	dsCriteria.getField('status').required(false);
	dsCriteria.insertRecord();
	
	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:function(){dsTenant.query(dsCriteria.getRecord());}, actionCode: 'query'},
		{selector: '#btnNew', evt:'click', func:function(){dsTenant.appendRecord();dsTenant.focusEditControl('tenantCode');}, actionCode: 'edit'},
		{selector: '#btnSubmit', evt:'click', func:function(){
			dsTenant.submit().done(function(data){
				Clui.alert(data.errorMessage);
				
				// 成功之后重新发起查询请求
				dsTenant.query(dsCriteria.getRecord());
			});
		}, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:function(){dsTenant.deleteRecord();}, actionCode: 'edit'},
		{selector: '#btnCancle', evt:'click', func:function(){dsCriteria.cancel();}, actionCode: 'query'}
	];
	Utils.createAction('sys_tenant', actions);
	
	// 添加事件规则
	var rule1 = {condition: '[province]',rules: [{field: 'city', lookup: {filter: '[parentAreaCode] == "${province}"'}}]};
	var rule2 = {status: ["update", "other"],rules:[{field:"tenantCode",meta:{"disabled":true}}]};
	var rule3 = {status: ["insert"],rules:[{field:"tenantCode",meta:{"disabled":false}}]};
	
	dsTenant.contextRules([rule1, rule2, rule3]);
	dsTenant.enableContextRule();
    
	// 展示jslet控件效果
	jslet.ui.install(null, parent.globalModule.pageDone);
});
