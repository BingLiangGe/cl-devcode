/*
 * Title: 系统登录入口 
 * Author: henry.liu 
 * Date: 2015-01-19
 */
define(function(require, exports, module) {
	require('css-main'); 
	var bizCache = require('common').bizcache;
	var $ = require("$");
	var Utils = require("common").utils;
	var Banner = require('./banner');
	var client = require('common').client;
	
	new Banner({banner: '.banner'});
	var productDatas = null;
	
	//判断版本是否兼容
	if(!!client.browser.chrome && client.browser.chrome < 40){
		$("#divTip").html('当前浏览器版本较低，为了更好的操作体验，建议您下载最新版本。<a href=http://www.google.cn/intl/zh-CN/chrome/browser/desktop/index.html>点击下载</a>');
    	$("#version").show();
	}
	if(!!client.browser.ie && client.browser.ie < 10){
		$("#divTip").html('当前浏览器版本较低，为了更好的操作体验，建议您下载最新版本。<a href=http://windows.microsoft.com/zh-cn/internet-explorer/download-ie>点击下载</a>');
    	$("#version").show();
	}		
    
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
			
			Utils.ajax({
				url : url,
				data : reqData,
				success : function(data) {
					if (data.status === "1") {
						// 登录成功写入cookie
						localStorage.setItem("tenantCode", tenantCode);
						localStorage.setItem("userCode", userCode);
						
						sessionStorage.setItem("userCode", userCode);
						sessionStorage.setItem("tenantCode", tenantCode);
						sessionStorage.setItem("password", password);
						sessionStorage.setItem('token', data.token);
						//存储产品信息
						sessionStorage.setItem('productCode', productCode);
						sessionStorage.setItem('productName', productName);
						events.sessionProduct(productCode);
						
						var sessionUser = data.sessionUser;
						for(var paramName in sessionUser) {
							sessionStorage.setItem(paramName, sessionUser[paramName]);
						}
						
						$('#loginBox').fadeOut();$('#loading').fadeIn();
						
						bizCache.openDB().done(function(){
							bizCache.refresh(true,false,function(){
								top.location.replace("../index/index.html?product="+productCode);
						    });
						})
						
					} else {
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
					if (!data.errorCode) {
						if(data.products && data.products.length > 1){
							$("#productFormGroup").show();
						}
						productDatas = data.products;
						events.builderProduct(productDatas);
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
		sessionProduct:function(productCode){
			$.each(productDatas,function(i,item){
				if(item.productCode == productCode){
					sessionStorage.setItem('product', Utils.stringifyJSON(item));
				}
			})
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
		'#tenantCode change': events.findProduct,
		'#userCode change': events.findProduct
	};

	// 从cookie中读取租户代号
	var value = localStorage.getItem("tenantCode");
	if(value){
		$('#tenantCode').val(value);
	}
	
	// 从cookie中读取用户登录名
	value = localStorage.getItem("userCode");
	if(value){
		$('#userCode').val(value);
	}
	
	var tenantCode = $('#tenantCode').trim();
	var userCode = $('#userCode').trim();
	if(tenantCode !=='' && userCode !=='' ){
		events.findProduct();
	}
	Utils.fireEvent(eventMap);
	
	initPage();
	
	function initPage(){
		var h = $(window).height() - 90;
		$('.banners').height(h);
	}
	
	var resizeTimeout = null;
	$( window ).resize(function() {
		clearTimeout(resizeTimeout);
		resizeTimeout = setTimeout(initPage, 500);
	});
});
