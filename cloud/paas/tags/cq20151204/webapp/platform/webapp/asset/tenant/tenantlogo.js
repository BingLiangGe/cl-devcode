/**
 * Title: tenant
 * Author: Terry.Zhong
 * Date: 2015-04-14
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./tenantlogo-ds');
	
	var BizUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	
	// 取得各个数据集
	var dsTenant = DataSet.dsTenant;
	var dsFieldTenant = DataSet.dsFieldTenant;
	dsFieldTenant.queryUrl("/cl-restapi/tenant/query.do");
	dsFieldTenant.recordClass('com.chenlai.cloud.paas.tenant.entity.Tenant');
	dsFieldTenant.query();
	
	// 初始化控件
	var submitUrl = '/cl-restapi/tenant/update.do';
	var queryUrl = '/cl-restapi/tenant/getTenantById.do';
	dsTenant.submitUrl(submitUrl);
	dsTenant.recordClass('com.chenlai.cloud.paas.tenant.entity.Tenant');
	
	//点击事件
	var actions =  [
		{selector: '#btnSave', evt:'click', func:function(){
			// 判断当前是否有上传图片
			var curr = dsTenant.getRecord();
			if(!curr || !curr.tenantId) {
				Clui.alert("请选择租户！");
				return false;
			}
			
			if(!curr.loginLogo && !curr.statusBarLogo) {
				Clui.alert("请上传图标！");
				return false;
			}
			
			dsTenant.submit().done(function(data){
				 if(!data) { 
				        return;
				    }
				Clui.alert(data.errorMessage);
			});
		}, actionCode: 'upload'},
		{selector: '#btnCancle', evt:'click', func:function(){
			// 清空数据集中的数据
			$('div.filelist').html('');
			dsTenant.dataList(null);
			
			// 清空图片的展示
			$('#img-home').attr("src", "");
    		$('#img-banner').attr("src", "");
		}, actionCode: 'upload'}
	];
	BizUtils.createAction('sys_tenant_logo', actions);
	
	//文件上传
	Clui.createCusUpload({
		browse_button:'pickfiles1',filelist:'filelist1',container:'container1',
		resize: false,
		max_file_size: '1mb',
		fileUploaded:function(url, fileName) {
			dsTenant.setFieldValue("loginLogo",url);
			// 展示缩略图
			if (!Utils.isUrl(url)) {
				url = Utils.getImageURL(Utils.getUser(), url);
			}
			$('#img-home').attr("src", url);
		},
		deletes: function(url,fileName){
			dsTenant.setFieldValue("loginLogo",null);
			$('#img-home').attr("src", "");
		}
	});
	Clui.createCusUpload({
		browse_button:'pickfiles2',filelist:'filelist2',container:'container2',
		resize: false,
		max_file_size: '1mb',
		fileUploaded:function(url, fileName) {
			dsTenant.setFieldValue("statusBarLogo",url);
			// 展示缩略图
			$('#img-banner').attr("src", Utils.getImageURL(Utils.getUser(), url));
		},
		deletes: function(url,fileName){
			dsTenant.setFieldValue("statusBarLogo",null);
			$('#img-banner').attr("src", "")
		}
	});

	// 查询当前租户的图标数据
	function doQueryData(tenantId) {
		// 参数键值对
		var params = {tenantId: tenantId};
		
		// 发起查询
		Utils.ajax({
			url : queryUrl,
			data: params,
			successHandler : function(data) {
				if(data && data.main && data.main.length > 0) {
		    		var records = data.main;
		    		dsTenant.dataList(records);
		    		var loginUrl = records[0].loginLogo;
		    		if (!Utils.isUrl(loginUrl)) {
		    			loginUrl = Utils.getImageURL(Utils.getUser(), loginUrl);
		    		}
		    		$('#img-home').attr("src", loginUrl);
		    		var statusBarUrl =  records[0].statusBarLogo;
		    		if (!Utils.isUrl(statusBarUrl)) {
		    			statusBarUrl = Utils.getImageURL(Utils.getUser(), statusBarUrl);
					}
		    		$('#img-banner').attr("src", statusBarUrl);
		    	}
			}
		});
		
	}
	
	dsTenant.onFieldChange(function(fieldName, fieldValue){
	    if(fieldName == "tenantId") {
	    	// 清空界面 
	    	//$('div.filelist').html('');
	    	//$('#img-home').attr("src", '');
    		//$('#img-banner').attr("src", '');
    		
	    	doQueryData(fieldValue);
	    }
    });
	
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
		
		// 自动定位到输入框
		dsTenant.focusEditControl('tenantId');
	});
});
