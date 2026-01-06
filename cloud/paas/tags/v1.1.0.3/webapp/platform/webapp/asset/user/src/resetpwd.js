/**
 * Title: reset user password
 * Author: Terry.Zhong
 * Date: 2015-04-23
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('utils'),
		Clui = require('clui'),
		DataSet = require('./resetpwd-ds');
	
	// 取得各个数据集
	var dsUser = DataSet.dsUser;
	var dsResetUserPwd = DataSet.dsResetUserPwd;
	
	// 初始化控件
	var submitUrl = '/cl-restapi/user/reset.do';
	dsResetUserPwd.submitUrl(submitUrl);
	dsResetUserPwd.recordClass('com.chenlai.cloud.paas.user.User');
	
	//点击事件
	var actions =  [
		{selector: '#btnSave', evt:'click', func:function(){
			// 验证输入项
			var currRec = dsResetUserPwd.getRecord();
			if(!currRec || !currRec.userId) {
				Clui.alert("请输入用户名!");
				dsResetUserPwd.focusEditControl('userId');
				return false;
			}
			
			Clui.confirm('您确认重置用户的密码吗?',function(){
				dsResetUserPwd.submit().done(function(data) {
					Clui.alert(data.errorMessage);
					
					// 清空数据集中的数据
					dsResetUserPwd.dataList(null);
				});
			});
		}, actionCode: 'resetpwd'}
	];
	Utils.createAction('pub_user_resetpwd', actions);
	
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone();
		
		// 自动定位到输入框
		dsResetUserPwd.focusEditControl('userId');
	});
	
	//用户模糊查询
	window.doGetUserFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'userCode';
		else return 'userName';
	};
});
