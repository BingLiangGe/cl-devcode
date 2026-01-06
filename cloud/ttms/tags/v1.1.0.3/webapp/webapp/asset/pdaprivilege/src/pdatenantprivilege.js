/*
 * Title: 系统登录入口 
 * Author: Swing.luo
 * Date: 2015-01-19
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		utils = require('utils'),
		clui = require('clui'),
		DataSet = require('./pdatenantprivilege-ds');

	var privilegeIds = [];
	
	//租户设置
	DataSet.tenantDs.recordClass('com.chenlai.cloud.paas.tenant.entity.Tenant');
	DataSet.tenantDs.queryUrl('/cl-restapi/tenant/query.do');
	DataSet.tenantDs.query();
	
	//权限初始化
	DataSet.privilegeDs.recordClass('com.chenlai.cloud.ttms.privilege.entity.PdaPrivilege');
	DataSet.privilegeDs.queryUrl('/cl-restapi/pdaprivilege/datalist.do');
	DataSet.privilegeDs.query().done(function(data){
		var privilegeData = data.main || [];
		$.each(privilegeData,function(index,item){
			privilegeIds.push(item.privilegeId);
		});
	});
	
	//数据源初始化
	DataSet.dataDs.recordClass('com.chenlai.cloud.ttms.privilege.entity.PdaTenantPrivilege');
	DataSet.dataDs.submitUrl('/cl-restapi/tenantprivilege/savedata.do')
	DataSet.dataDs.insertRecord();
	
	//提交事件
	$("#btnSave").on("click",function(){
		DataSet.dataDs.submit().done(function(data){
			clui.alert("操作成功。");
		});
	});
	
	//全选
	$("#btnSelect").on("click",function(){
		DataSet.dataDs.setFieldValue("privilegeIds",privilegeIds);
	});
	
	//清空
	$("#btnCancle").on("click",function(){
		DataSet.dataDs.setFieldValue("privilegeIds",null);
	});
	
	

	DataSet.dataDs.onFieldChange(function(fieldName, fieldValue){
	    if(fieldName == "tenantId") {
	    	doQueryData(fieldValue);
	    }
    });

	// 查询当前租户的权限数据
	function doQueryData(tenantId) {
		var queryUrl= "/cl-restapi/tenantprivilege/getprivilege.do"
		// 参数键值对
		var params = {tenantId: tenantId};
		// 发起查询
	    $.post(queryUrl, params).done(function(data, textStatus, jqXHR) {
	    	var privilegeIds = data.privilegeIds || [];
	    	DataSet.dataDs.setFieldValue("privilegeIds", privilegeIds);
	    });
	}
	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});