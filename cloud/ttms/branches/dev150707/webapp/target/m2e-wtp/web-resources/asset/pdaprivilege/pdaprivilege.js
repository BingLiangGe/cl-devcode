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
		DataSet = require('./pdaprivilege-ds');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	// 初始化控件
	DataSet.dataDs.recordClass('com.chenlai.cloud.ttms.privilege.entity.PdaPrivilege');
	DataSet.dataDs.submitUrl('/cl-restapi/pdaprivilege/save.do');
	DataSet.dataDs.queryUrl('/cl-restapi/pdaprivilege/datalist.do');
	DataSet.dataDs.autoShowError(true);
	DataSet.dataDs.query();
	
	/**
	 * 事件组
	 */
	var events = {
		queryPrivilege: function() {
			DataSet.dataDs.query();
		},
		
		savePrivilege: function(){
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
		
		addPrivilege: function() {
			DataSet.dataDs.appendRecord();
		},
		
		deletePrivilege: function() {
			DataSet.dataDs.deleteRecord();
		}
	};
	
	// 按钮点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryPrivilege, actionCode: 'query'},
		{selector: '#btnSubmit', evt:'click', func:events.savePrivilege, actionCode: 'edit'},
		{selector: '#btnNew', evt:'click', func:events.addPrivilege, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.deletePrivilege, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('pda_privilege', actions);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});