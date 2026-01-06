/**
 * Title: user
 * Author: Terry.Zhong
 * Date: 2015-04-15
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./userpwd-ds');
	
	var BizUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	
	// 取得各个数据集
	var dsUser = DataSet.dsUser;
	
	// 初始化控件
	var submitUrl = '/cl-restapi/user/update.do';
	dsUser.submitUrl(submitUrl);
	dsUser.recordClass('com.chenlai.cloud.paas.user.User');
	
	//点击事件
	var actions =  [
		{selector: '#btnSave', evt:'click', func:function(){
			// 验证输入项
			var records = dsUser.dataList();
			if(!records || records.length == 0) {
				Clui.alert("请输入原密码！");
				dsUser.focusEditControl('oldPassword');
				return false;
			}
			
			// 取得各个值
			var oldPwd = records[0].oldPassword;
			if(!oldPwd || oldPwd.length < 4) {
				Clui.alert("请输入4位以上的原密码！");
				dsUser.focusEditControl('oldPassword');
				return false;
			}
			
			var pwd = records[0].password;
			if(!pwd || pwd.length < 4) {
				Clui.alert("请输入4位以上的新密码！");
				dsUser.focusEditControl('password');
				return false;
			}
			
			var confirmPwd = records[0].confirmPassword;
			if(!confirmPwd || confirmPwd.length < 4) {
				Clui.alert("请输入4位以上的确认密码！");
				dsUser.focusEditControl('confirmPassword');
				return false;
			}
			
			if(pwd != confirmPwd) {
				Clui.alert("两次密码输入不一致！");
				dsUser.focusEditControl('password');
				return false;
			}
			
			dsUser.submit().done(function(data) {
				 if(!data) { 
				        return;
				    }
				Clui.alert(data.errorMessage);
				
				// 清空数据集中的数据
				dsUser.dataList(null);
			});
		}, actionCode: 'editpwd'},
		{selector: '#btnCancle', evt:'click', func:function(){
			// 清空数据集中的数据
			dsUser.dataList(null);
		}, actionCode: 'editpwd'}
	];
	
	BizUtils.createAction('pub_user_editpwd', actions);
	
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
		
		// 自动定位到输入框
		dsUser.focusEditControl('oldPassword');
	});
});
