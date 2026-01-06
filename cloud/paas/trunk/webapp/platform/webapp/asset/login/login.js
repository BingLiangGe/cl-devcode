
/*
 * Title: 系统登录入口 
 * Author: henry.liu 
 * Date: 2015-01-19
 */
define(function(require, exports, module) {
	require('css-main'); 
	
	var $ = require("$");
	
	var Utils = require("common").utils;
	var client = require('common').client;
	
	setWindowName();
	
	//判断版本是否兼容
	if(!!client.browser.chrome && client.browser.chrome < 40 || !!client.browser.ie && client.browser.ie < 10){
    	var tip = '<div>当前浏览器版本较低，为了更好的操作体验，建议您下载最新版本。<a target="_blank" href=http://www.google.cn/intl/zh-CN/chrome/browser/desktop/index.html>点击下载</a></div>';
		$('body').append(tip);
	}
	$("input").focus(function(){
		$("#errMsg").hide(200);
	});
	
	var events = {
		login: function(e) {
			var url = '/cl-restapi/login.do',
				tenantCode = $('#tenantCode').trim(),
				userCode = $('#userCode').trim(),
				password = $('#password').trim(),
				validateCode = $('#validateCode').trim(),
				clientType = 'B'; //客户端为Browser
			
			if (!events.validate(tenantCode,userCode,password)) return;
			
			var isExpire = false;
			reqData = {tenantCode : tenantCode,userCode : userCode,password : password ,validateCode : validateCode, isExpire : isExpire, clientType: clientType};
			
			$('#btnLogin').showLoading({addClass: 'loading-indicator2'});
			
			Utils.ajax({
				url : url,
				data : reqData,
				success : function(data) {
					if (data.status === "1") {
						Utils.setStorage('client', {tenantCode: tenantCode, userCode: userCode}, true);
						delete reqData.password;
						var user = data.sessionUser;
						user.grayMark = data.grayMark;
						user.client = reqData;
						Utils.setUser(user);
						
						// 页面跳转
						var remoteUrl="/paas/view/index/index.html";
						top.location.replace(remoteUrl);
					} else {
						$('#btnLogin').hideLoading();
						events.reloadValidateCode();
						$("#errMsg").show(200).find(".message-info").html(data.message);
					}
				}
			});
			
			return false;
		},

		reloadValidateCode : function() {
			$("#imgValidate").attr("src","/cl-restapi/validateCode.do?data=" + new Date() + Math.floor(Math.random() * 24));
		},
		
		validate: function(tenantCode,userCode,password) {
			if (!tenantCode) {
				$("#errMsg").show(200).find('.message-info').html("请输入公司代号");
				return false;
			}
			if (!userCode) {
				$("#errMsg").show(200).find('.message-info').html("请输入用户账号");
				return false;
			}
			if (!password) {
				$("#errMsg").show(200).find('.message-info').html("请输入密码");
				return false;
			}
			return true;
		}
		/*产品相关end*/
	};

	// 绑定按钮事件
	var eventMap = {
		'#btnLogin click': events.login,
		'#imgValidate click': events.reloadValidateCode,
		'#imgChange click': events.reloadValidateCode
	};
	Utils.fireEvent(eventMap);
	
	// 从 localStorage 中读取租户代号
	var clientStorage = Utils.getStorage('client', true);
	var value = clientStorage.tenantCode;
	if(value){
		$('#tenantCode').val(value);
	}
	
	// 从 localStorage 中读取用户登录名
	value = clientStorage.userCode;
	if(value){
		$('#userCode').val(value);
	}
	
	function setWindowName() {
		var name = Utils.stringifyJSON(Utils.getUser());
		window.name = name;
	}
});
