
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
	
	var validProducts = null;
	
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
				productCode = $('#selectProductCode').val(),
				productName = $('#selectProductCode').find("option:selected").text();
				clientType = 'B'; //客户端为Browser
			
			if (!events.validate(tenantCode,userCode,password,productCode)) return;
			
			var isExpire = false;
			reqData = {tenantCode : tenantCode,userCode : userCode,password : password, productCode:productCode ,validateCode : validateCode, isExpire : isExpire, clientType: clientType};
			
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
						user.product = events.sessionProduct(productCode);
						Utils.setUser(user);
						var remoteUrl=user.product.mainPage+"/paas/view/index/index.html?g="+data.grayMark;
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
		
		validate: function(tenantCode,userCode,password,productCode) {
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
			if (!productCode) {
				$("#errMsg").show(200).find('.message-info').html("请选择产品");
				return false;
			}
			return true;
		},
		/*产品相关start*/
		findProduct : function(){
			//清空选项
			events.clearOption();
			
			var url = '/cl-restapi/product/findbyuser.do',
			tenantCode = $('#tenantCode').trim(),
			userCode = $('#userCode').trim();
			if(tenantCode === ''){
				return;
			}
			
			if(userCode === ''){
				return;
			}
			
			events.appendOption("","加载中...");
			var reqData = {tenantCode : tenantCode,userCode : userCode};
			Utils.ajax({
				url : url,
				data : reqData,
				success : function(data) {
					if (!data.errorCode && data.products) {
						var productDatas = data.products, productObj;
						validProducts = productDatas;
						var initProduct = sessionStorage.getItem('initProduct');
						if(initProduct) {
							for(var i = 0, len = productDatas.length; i < len; i++) {
								productObj = productDatas[i];
								if(productObj.productCode == initProduct) {
									validProducts = [productObj];
									break;
								}
							}
						}
						if(validProducts.length > 1){
							$("#productFormGroup").show();
						}
						events.builderProduct(validProducts);
					} else {
						events.clearOption();
						$("#productFormGroup").addClass("has-error");
						events.appendOption("","**"+data.errorMessage+"**");
					}
				},
				error:function(){
					events.appendOption("","**获取产品信息异常**");
				}
			});
		},
		/**
		 * 将选择的产品存放到sessionStorage中
		 */
		sessionProduct: function(productCode){
			var product;
			$.each(validProducts, function(i,item){
				if(item.productCode == productCode){
					product = item;
				}
			});
			return product;
		},
		builderProduct : function(products){
			events.clearOption();
			$.each(products,function(i,item ){
				events.appendOption(item.productCode,item.productName);
			});
		},
		clearOption : function(){
			$("#productFormGroup").removeClass("has-error");
			$("#selectProductCode").empty();
		},
		appendOption : function(productCode,productName){
			var $option = $("<option/>").attr("value",productCode).text(productName); 
			$("#selectProductCode").append($option);
		}
		/*产品相关end*/
	};

	var eventMap = {
		'#btnLogin click': events.login,
		'#imgValidate click': events.reloadValidateCode,
		'#imgChange click': events.reloadValidateCode,
		'#tenantCode change': events.findProduct,
		'#userCode change': events.findProduct
	};

	// 从 localStorage 中读取租户代号
	var clientStorage = Utils.getStorage('client', true);
	var value = clientStorage.tenantCode;
	if(value){
		$('#tenantCode').val(value);
	}
	
	// 从cookie中读取用户登录名
	value = clientStorage.userCode;
	if(value){
		$('#userCode').val(value);
	}
	
	var tenantCode = $('#tenantCode').trim();
	var userCode = $('#userCode').trim();
	if(tenantCode !=='' && userCode !=='' ){
		events.findProduct();
	}
	Utils.fireEvent(eventMap);
	
	function setWindowName() {
		var name = Utils.stringifyJSON(Utils.getUser());
		window.name = name;
	}
	
});
