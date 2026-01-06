/*
 * Title: 客户登陆入口
 * Author: bruce.li
 * Date: 2015-05-27
 */
define(function(require, exports, module) {
	require("./customerlogin.css");
	require('css-bootstrap'); 
	require('css-font-awesome');
	var bizCache = require('bizcache');
	
	var $ = require("$"),
		Utils = require("utils");
	
	var events = {
		login: function(e) {
			var url = '/cl-wms/customer/login.do',
				tenantCode = $('#tenantCode').trim(),
				customerCode = $('#customerCode').trim(),
				password = $('#password').trim(),
				clientType = 'B'; //客户端为Browser
			
			if (!events.validate(tenantCode,customerCode,password)) return;
			
			var isExpire = false;
			reqData = {tenantCode : tenantCode,customerCode : customerCode,password : password , isExpire : isExpire, clientType: clientType};
			
			Utils.ajax({
				url : url,
				data : reqData,
				success : function(data) {
					if (data.status === "1") {
						sessionStorage.setItem("tenantCode", tenantCode);
						sessionStorage.setItem("customerCode", customerCode);
						sessionStorage.setItem("password", password);
						sessionStorage.setItem('token', data.token);
						var sessionUser = data.sessionUser;
						for(var paramName in sessionUser) {
							sessionStorage.setItem(paramName, sessionUser[paramName]);
						}
						
						$('#loginBox').fadeOut();$('#loading').fadeIn();
						bizCache.refresh(false,false,function(){
							top.location.replace("index.html");
					    });
						
					} else {
						$("#errMsg").show(200).find(".message-info").html(data.message);
					}
				}
			});
			
			return false;
		},

		reloadValidateCode : function() {
			$("#imgValidate").attr("src","/cl-wms/validateCode.do?data=" + new Date() + Math.floor(Math.random() * 24));
		},
		
		validate: function(tenantCode,customerCode,password) {
			if (!tenantCode) {
				$("#errMsg").show(200).find('.message-info').html("请输入租户名称");
				return false;
			}
			if (!customerCode) {
				$("#errMsg").show(200).find('.message-info').html("请输入客户编号");
				return false;
			}
			if (!password) {
				$("#errMsg").show(200).find('.message-info').html("请输入密码");
				return false;
			}
			return true;
		}
	};

	var eventMap = {
		'#btnLogin click': events.login
	};
	Utils.fireEvent(eventMap);
});
