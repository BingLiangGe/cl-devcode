
define(function(require,exports,module){
	
	var $ = require("$");
	var Clui = require("clui");
	var DataSet = require("./tenantsetting-ds");
	var Utils 	= require("common").utils;
	var menuId = Utils.request('menuId');
	var BizCommonUtils = require('bizcommon').bizutils;
	
	// 租户参数设置
	var tenantsettingDs = DataSet.tenantsettingDs;
	tenantsettingDs.recordClass('com.chenlai.cloud.tms.tenantsetting.TenantSetting');
	tenantsettingDs.queryUrl("/cl-restapi/tenantsetting/find.do");
	tenantsettingDs.submitUrl("/cl-restapi/tenantsetting/save.do");
	tenantsettingDs.readOnly(true);
	
	// 加载所有的租户信息
	var tenantDs = DataSet.tenantDs;
	tenantDs.recordClass('com.chenlai.cloud.paas.tenant.entity.Tenant');
	tenantDs.queryUrl("/cl-restapi/tenant/query.do");
	tenantDs.query();
	
	var event = {
			
		query: function(){
			tenantsettingDs.query();
		},
		
		save: function() {
			tenantsettingDs.submit().done(function(data){
				 if(!data) { 
				        return;
				    }
				if(data){
					Clui.alert(data.extraInfo.success);
					tenantsettingDs.readOnly(true);
				}
			});
		},
		
		edit: function() {
			tenantsettingDs.readOnly(false);
			tenantsettingDs.getField('tenantId').readOnly(true);
		},
	}
	//点击事件
	var actions =  [
	    {selector: '#btnQuery', evt:'click', func:event.query, actionCode: 'query'},
		{selector: '#btnEdit', evt:'click', func:event.edit, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:event.save, actionCode: 'edit'},
	];
	BizCommonUtils.createAction('pub_tenantsetting', actions);
	
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});
