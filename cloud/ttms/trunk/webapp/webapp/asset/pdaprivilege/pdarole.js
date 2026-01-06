/*
 * Title: 系统登录入口 
 * Author: henry.liu 
 * Date: 2015-01-19
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		clui = require('clui'),
		DataSet = require('./pdarole-ds');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	// 初始化控件
	DataSet.dataDs.recordClass('com.chenlai.cloud.ttms.privilege.entity.PdaRole');
	DataSet.dataDs.submitUrl('/cl-restapi/pdarole/save.do');
	DataSet.dataDs.queryUrl('/cl-restapi/pdarole/datalist.do');
	DataSet.dataDs.autoShowError(true);
	
	// 初始化权限数据源
	DataSet.privilegeDs.recordClass('com.chenlai.cloud.ttms.privilege.entity.PdaPrivilege');
	DataSet.privilegeDs.queryUrl('/cl-restapi/pdaprivilege/listbytenant.do');
	DataSet.privilegeDs.query().done(function(){
		//加载表格
		DataSet.dataDs.query();
	});
	
	/**
	 * 事件组
	 */
	var events = {
		queryRole: function() {
			DataSet.dataDs.query();
		},
		
		saveRole: function(){
			if(!DataSet.dataDs.confirm()) {
				return ;
			}
			
			var submit = DataSet.dataDs.submit();
			if(submit){
				submit.done(function(data){
					clui.show("保存成功。","success");
				}).fail(function(data){
					   if(!data) { 
					        return;
					    }
					clui.show(data.errorMessage || "数据保存失败。","error");
				});
			}
		},
		
		addRole: function() {
			DataSet.dataDs.appendRecord();
		},
		
		deleteRole: function() {
			DataSet.dataDs.deleteRecord();
		}
	};
	
	// 按钮点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryRole, actionCode: 'query'},
		{selector: '#btnSubmit', evt:'click', func:events.saveRole, actionCode: 'edit'},
		{selector: '#btnNew', evt:'click', func:events.addRole, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.deleteRole, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('pda_role', actions);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});