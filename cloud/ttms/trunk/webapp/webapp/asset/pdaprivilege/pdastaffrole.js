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
		DataSet = require('./pdastaffrole-ds');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	// 初始化控件
	DataSet.dataDs.submitUrl('/cl-restapi/pdastaff/saverole.do');
	DataSet.dataDs.queryUrl('/cl-restapi/pdastaff/listUser.do');
	DataSet.dataDs.autoShowError(true);
    
    //查询条件
	DataSet.criteriaDs.insertRecord();
	
	
	DataSet.roleDs.recordClass('com.chenlai.cloud.ttms.privilege.entity.PdaRole');
	DataSet.roleDs.queryUrl('/cl-restapi/pdarole/datalist.do');
	DataSet.roleDs.autoShowError(true);
	
	/**
	 * 事件组
	 */
	var events = {
		queryUserRole: function() {
			
			$('#btnSearch').attr('disabled',true);
			$('#device_fix').showLoading();
			
			DataSet.dataDs.query(DataSet.criteriaDs.getRecord()).done(function(){
		   		$('#btnSearch').removeAttr('disabled');
				$('#device_fix').hideLoading();
		   	});
		},
		
		cancelUserRole: function() {
			DataSet.dataDs.query(DataSet.criteriaDs.cancel());
		},
		
		saveUserRole: function(){
			DataSet.dataDs.submit().done(function(data){
				clui.show("保存成功。","success");
			}).fail(function(data){
			   if(!data) { 
			        return;
			    }
				clui.show(data.errorMessage || "数据保存失败。","error");
			});
		},
		
		addUserRole: function() {
			DataSet.dataDs.appendRecord();
		},
		
		deleteUserRole: function() {
			DataSet.dataDs.deleteRecord();
		},
		
		setUserRole: function(){
			var records =  DataSet.dataDs.selectedRecords();
			var roleName = DataSet.editDs.getFieldValue("roleName");
			if(records == 0 ){
				clui.show("请选择用户。","error");
    			return;
			}
			var dsUser = DataSet.dataDs;
			var oldRecno = dsUser.recno();
			try {
				dsUser.first();
				while(!dsUser.isEof()) {
					if(dsUser.selected()) {
						dsUser.setFieldValue("roleName", roleName);
					}
					dsUser.next();
				}
			}finally {
				dsUser.recno(oldRecno);
			}
		}
	};
	
	// 按钮点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryUserRole, actionCode: 'query'},
		{selector: '#btnCancle', evt:'click', func:events.cancelUserRole, actionCode: 'query'},
		{selector: '#btnSubmit', evt:'click', func:events.saveUserRole, actionCode: 'edit'},
		{selector: '#btnNew', evt:'click', func:events.addUserRole, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.deleteUserRole, actionCode: 'edit'},
		{selector: '#btnSetRole', evt:'click', func:events.setUserRole, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('pda_role_privilege', actions);
	
	// 展示jslet控件效果
	Utils.autoPageSize(170);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});