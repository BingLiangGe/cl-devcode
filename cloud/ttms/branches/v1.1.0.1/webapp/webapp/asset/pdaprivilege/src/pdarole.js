/*
 * Title: 系统登录入口 
 * Author: henry.liu 
 * Date: 2015-01-19
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		utils = require('utils'),
		clui = require('clui'),
		DataSet = require('./pdarole-ds');
	
	
	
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
	
	
	//初始化按钮
	initButton();
	
	function  initButton(){
		 $("#btnSearch").on("click",function(){
			DataSet.dataDs.query();
		});
			
		$("#btnNew").on("click",function(){
			DataSet.dataDs.appendRecord();
		});
		
		$("#btnDelete").on("click",function(){
			DataSet.dataDs.deleteRecord();
		});
		
		$("#btnSubmit").on("click",function(){
			var submit = DataSet.dataDs.submit();
			if(submit){
				submit.done(function(data){
					clui.show("保存成功。","success");
				}).fail(function(data){
					clui.show(data.errorMessage || "数据保存失败。","error");
				});
			}
		});
	}
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});