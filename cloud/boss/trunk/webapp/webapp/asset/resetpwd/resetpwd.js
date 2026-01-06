/**
 * Title: reset user password
 * Author: Terry.Zhong
 * Date: 2015-04-23
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./resetpwd-ds');
	
	var BizUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	
	// 取得各个数据集
	var dsTenant = DataSet.dsTenant;
	var dsUser = DataSet.dsUser;
	var dsResetUserPwd = DataSet.dsResetUserPwd;
	
	// 初始化控件
	// 租户名称下拉框
	dsTenant.queryUrl('/cl-restapi/tenant/query.do');
	dsTenant.query();
	// 用户名字下拉框
	dsUser.queryUrl('/cl-restapi/user/findForBoss.do');
	// 提交修改密码
	dsResetUserPwd.submitUrl('/cl-restapi/user/resetPssword.do');
	dsResetUserPwd.recordClass('com.chenlai.cloud.paas.user.User');
	// 获取随机密码
	var getUrl = '/cl-restapi/user/getPassword.do';
	
	//点击事件
	var actions =  [
		{selector: '#btnSave', evt:'click', func:function(){
			// 验证输入项
			var currRec = dsResetUserPwd.getRecord();
			if(null == currRec || null == currRec.tenantId) {
				Clui.alert("请输入租户!");
				dsResetUserPwd.focusEditControl('tenantId');
				return false;
			}
			if(null == currRec || null == currRec.userId) {
				Clui.alert("请输入用户名!");
				dsResetUserPwd.focusEditControl('userId');
				return false;
			}
			
			Clui.confirm('您确认重置用户的密码吗?',function(){
				dsResetUserPwd.submit().done(function(data) {
					 if(!data) { 
					        return;
					    }
					Clui.alert(data.errorMessage);
					
				});
			});
		}, actionCode: 'edit'}
	];
	
	BizUtils.createAction('b_user_resetpwd', actions);
	
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		top.globalModule.pageDone(menuId);
		
		// 自动定位到输入框
		dsResetUserPwd.focusEditControl('tenantId');
	});
	
	// 下拉框改变时触发重新生成密码
	dsResetUserPwd.onFieldChange(function(fieldName,fieldValue){
		if(fieldName == 'tenantId') {
			dsUser.dataList(null);
			dsResetUserPwd.setFieldValue('userId', null);
			dsResetUserPwd.setFieldValue('userCode', null);
			dsResetUserPwd.setFieldValue('password', null);
			//根据租户id查询对应用户
			dsUser.query({'tenantId':fieldValue});
		}else if(fieldName == 'userId' && fieldValue != null) {
			dsResetUserPwd.setFieldValue('userCode', dsUser.getFieldValue('userCode'));
			createRandomCode();
		}
	});
	
	// 从服务端生成一个4位的随机码
	function createRandomCode() {
		Utils.ajax({
			url : getUrl,
			type : 'post',	
			async : true,
			data : {},
			success : function(data) {
				dsResetUserPwd.setFieldValue('password', data);
			}
		});
	}
	
	//租户模糊查询
	window.doGetTenantFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'tenantCode';
		else return 'tenantName';
	};
	//用户模糊查询
	window.doGetUserFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'userCode';
		else return 'userName';
	};
});
