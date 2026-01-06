/**
 * Title: 系统主界面入口 
 * Author: honger.zheng 
 * Date: 2015-01-14
 */
define(function(require, exports, module) {
	window.globalModule = {};
	
	// 引入所需要的第三方包
    var $ = require('$'),
        Accordion = require('./nav-accordion'),
        Clui = require('clui'),
        Utils = require('common').utils,
        BizCache = require('common').bizcache,
        jslet = require('jslet-ui'),
        DataSet = require('../user/userpwd-ds');
    
    //请求的url 
	var url = '/cl-restapi/menu/query.do',
		bulletinUrl = '/cl-restapi/bulletinreadrecord/queryunreadbulletin.do',
		bulletinReadRecordUrl = '/cl-restapi/bulletinreadrecord/addbulletinreadrecord.do';
	
	// 取得登录用户数据模型
	var dsUser = DataSet.dsUser;
	// 登录用户密码修改url设置
	var submitUrl = '/cl-restapi/user/update.do';
		dsUser.submitUrl(submitUrl);
		dsUser.recordClass('com.chenlai.cloud.paas.user.User');
	
	initPage();
	
    //加载菜单
    doQueryMenu();
    
    //判断用户是否有公告未读
	queryUnReadBulletin();
	
	
    //获取用户产品
	queryProduct();
	
	//修改密码功能的dsUser数据集校验控制
	DataSet.dsUser.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == "oldPassword" && fieldValue != null) {
			$("#warmOldPwdId").text("");
		}
		if(fieldName == "password" && fieldValue != null && fieldValue.length >= 4) {
			$("#warmNewPwdId").text("");
		}
		if(fieldName == "confirmPassword" && fieldValue != null && fieldValue.length >= 4) {
			$("#warmConPwdId").text("");
		}
		if(fieldName == "confirmPassword" && fieldValue != null ) {
			var records = dsUser.dataList();
			var pwd = records[0].password;
			var confirmPwd = records[0].confirmPassword;
			if(pwd != confirmPwd) {
				$("#warmConPwdId").text("");
			}
		}
	});
	
    //页面中的按钮点击事件
    var events = {
    	logout: function(){
    		Clui.confirm('您确定退出本系统吗？',function(){
    			Utils.ajax({
        			url: '/cl-restapi/logout.do',
        			success: function(){
        				window.location.replace("../login/login.html");
        			}
        				
        			
        		});
    		});
    	},
    	//密码修改
    	editPwd: function(){
    		//Clui.show("用户密码修改");
    		var userCode = sessionStorage.getItem('userCode');
    		DataSet.dsUser.setFieldValue("userCode",userCode);
    		editPwdWindow.show();	
    	},
    	//密码修改确认
    	editPwdSave: function(){
    		// 验证输入项
			var records = dsUser.dataList();
			if(records == null) {
				return;
			}
			// 取得各个值
			var oldPwd = records[0].oldPassword;
			if(!oldPwd) {
				//Clui.alert("请输入4位以上的原密码！");
				$("#warmOldPwdId").text("请输入原始密码！");
				dsUser.focusEditControl('oldPassword');
				return false;
			}
			
			var pwd = records[0].password;
			if(!pwd || pwd.length < 4) {
				//Clui.alert("请输入4位以上的新密码！");
				$("#warmNewPwdId").text("请输入4位以上的新密码！");
				dsUser.focusEditControl('password');
				return false;
			}
			
			var confirmPwd = records[0].confirmPassword;
			if(!confirmPwd || confirmPwd.length < 4) {
				//Clui.alert("请输入4位以上的确认密码！");
				$("#warmConPwdId").text("请输入4位以上的确认密码！");
				dsUser.focusEditControl('confirmPassword');
				return false;
			}
			
			if(pwd != confirmPwd) {
				//Clui.alert("两次密码输入不一致！");
				$("#warmConPwdId").text("两次密码输入不一致！");
				dsUser.focusEditControl('confirmPassword');
				return false;
			}
			
			dsUser.submit().done(function(data) {
				if(!data) { 
					return;
			    }
				//Clui.alert(data.errorMessage);
				var code = data.extraInfo.errorCode;
				// 清空数据集中的数据
	    		if(code == "p1011"){
	    			dsUser.dataList(null);
	    			editPwdWindow.close();
	    			Clui.show(data.errorMessage);
	    		} else if(code == "p1013" || code == "p1017"){
	    			$("#warmOldPwdId").text(data.errorMessage);
	    		} else if(code == "p1014"){
	    			$("#warmNewPwdId").text(data.errorMessage);
	    		} else if(code == "p1015" || code == "p1016" || code == "p1012"){
	    			$("#warmConPwdId").text(data.errorMessage);
	    		} 
			});
    	},
    	editPwdCancle : function(){
    		dsUser.dataList(null);
    		var userCode = sessionStorage.getItem('userCode');
    		DataSet.dsUser.setFieldValue("userCode",userCode);
    		$("#warmConPwdId").text(null);
    		$("#warmNewPwdId").text(null);
    		$("#warmOldPwdId").text(null);
    		editPwdWindow.close();
    	},
    	showNoticeDialog: function(){},
    	setting: function(){},
    	help: function(){},
    	refreshCache: function(e){
    		e.stopPropagation();
    		events.hideDrop();
			BizCache.refreshAll();
    	},
    	hideDrop : function(){
    		$('#settingDrop').hide();
    		$('#productDrop').hide();
    	},
    	userinfo: function(e){
    		e.stopPropagation();
    		$('#settingDrop').show();
    	},
    	changeTheme: function(e){
    		window.localStorage.clTheme = this.className;
    		window.location.reload();
    	},
    	toggleNav: function(){
    		if($('.clui-page-wrapper-nav')[0].className.indexOf('toggle') != -1){
    			$('.clui-page-wrapper-nav').removeClass('clui-page-wrapper-nav-toggle');
        		$('.clui-page-wrapper-content').removeClass('clui-page-wrapper-content-toggle');
        		$('.clui-accordion').removeClass('clui-accordion-toggle');
        		$('.clui-accordion-arrow').removeClass('clui-accordion-arrow-toggle');
        		$('.clui-accordion-content').removeClass('clui-accordion-content-toggle');
        		$('#productCode').show();
    		}else{
    			$('.clui-page-wrapper-nav').addClass('clui-page-wrapper-nav-toggle');
        		$('.clui-page-wrapper-content').addClass('clui-page-wrapper-content-toggle');
        		$('.clui-accordion').addClass('clui-accordion-toggle');
        		$('.clui-accordion-arrow').addClass('clui-accordion-arrow-toggle');
        		$('.clui-accordion-content').addClass('clui-accordion-content-toggle');
        		$('#productCode').hide();
    		}
    	},
    	/*产品start*/
    	showProduct: function(){
    		$('#productDrop').show();
    	},
    	hideProduct: function(){
    		$('#productDrop').hide();
    	},
    	switchProduct: function(product){
    		var productCode = product.productCode;
    		var productName = product.productName;
    		
    		//设置当前产品编号
    		sessionStorage.setItem('productCode', productCode);
    		sessionStorage.setItem('productName', productName);
    		sessionStorage.setItem('product', Utils.stringifyJSON(product));
    		var msg = "请确认切换至"+productName;
    		Clui.confirm(msg,function(){
    			var url = '/cl-restapi/switchproduct.do',
				reqData = {productCode : productCode};
	    		Utils.ajax({
	    			url : url,
	    			data : reqData,
	    			success : function(data) {
	    				if (!data.errorCode) {
	    					top.location.replace("../index/index.html?product="+productCode);
	    				} else {
	    					Clui.alert(data.errorMessage);
	    				}
	    			},
	    			error:function(){
	    				Clui.alert("对不起，产品切换出现异常，请联系管理员。");
	    			}
	    		});
    		});
    	},
    	download: function(){
    		top.location.replace("http://dl.chenlaisoft.com/clexplorer_setup.exe");
    	}
    	
    	
    	/*产品end*/
    };
    var eventMap = {
		'#btnLogout click': events.logout,
		'#cluiMarquee click a': events.showNoticeDialog,
		'#btnSetting click': events.setting,
		'#btnHelp click': events.help,
		'#btnSwitch click': events.showProduct,
		'#btnRefresh click': events.refreshCache,
		'#btndeleteCache click': events.deleteCache,
		'.header-userinfo click': events.userinfo,
		'.changetheme click a': events.changeTheme,
		'#navToggle click': events.toggleNav,
		'#btnEditPwd click': events.editPwd,
		'#btnEditPwdSave click': events.editPwdSave,
		'#btnEditPwdCancle click':events.editPwdCancle,
		'#btnDownload click':events.download
		
    }
    Utils.fireEvent(eventMap);
    
    function initPage(){
    	var productCode = sessionStorage.getItem('productCode'),
    		productName = sessionStorage.getItem('productName');
    	
    	$('#productCode').html(productCode + '™');
    	$('title').html(productName);
    }
    
	/**   helper 类   */
    //加载菜单
	function doQueryMenu() {
		//实例tabNav组件
		Clui.createTabNav({render:'#tabNav'}).done(function(tabNav){
			Utils.ajax({
				url : url,
				successHandler : function(data) {
					if (data && data.extraInfo && data.extraInfo.user) {
						$('.lblUserName').attr('title',data.extraInfo.user.userName).html(data.extraInfo.user.branchName  + 
								" - " + data.extraInfo.user.userName);
						var menuData = sortMenu(data.main);
						globalModule = new Accordion({
							root : 'cluiAccordion',
							data : {menus : menuData}
						});
						globalModule.openMenu = function(data) {
							var url = data.url;
							tabNav.addTab({id: data.menuid,title: data.name,href: url});
							this.hideContents();
							this.pageDone = function(rurl,obj){
								if(rurl) url = rurl;
								$('iframe[src="'+url+'"]').fadeIn(400,function(){
									if(obj) Utils.enterFocus(obj);
								}).prev().remove();
							};
						};
						var product = $.parseJSON(sessionStorage.getItem('product'));
						globalModule.openMenu({name : '首页',url : product.mainPage});
						$('#headerLogo').addClass(product.remark);
						globalModule.tabNav = tabNav;
					} else {
						var url = Utils.baseUrl() + '/paas/view/login/login.html';
						window.location.replace(url);
					}
				}
			});
		});
	}

	//判断用户是否有公告未读
	function queryUnReadBulletin() {
		Utils.ajax({
			url : bulletinUrl,
			successHandler : function(data) {// 请求成功的回调函数
				if (data && data[0]) {
					console.log(data);
					Clui.createNoticeDialog({
						bodyContent : data[0].bulletinContent
					}).done(function(noticeDialog){
						noticeDialog.indexNew = 1;
						noticeDialog.bodyContents = data;
						noticeDialog.callback = function(n) {
							console.log(n - 1);
							Utils.ajax({
								url : bulletinReadRecordUrl,
								dataJson : {
									simpleCriteria : data[n - 1]
								},
								successHandler : function() {
								}
							});
						}
						noticeDialog.show();
					});
				}
			}
		})
	}

	/**
	 * 密码修改窗口定义
	 */
	var editPwdWindow = Clui.createDialog({
		title: '修改密码',
		contentId: 'dialogEditPwd',
		width: 500,
        height: 320,
        buttons:[],
        cancel : function(){
        	events.editPwdCancle();
        }
	});
	/**
	 * 登陆超时密码输入窗口定义
	 */
	var sessionPwdWindow = Clui.createDialog({
		title: '登陆超时',
		contentId: 'sessionPwd',
		width: 500,
        height: 200,
        buttons:[],
        cancel : function(){
        	$("#sessionPwdId").val("");
    		$("#sessionPwdTip").text("");
        	sessionPwdWindow.close();
        }
	});

	//获取产品信息
	function queryProduct(){
		var userCode = sessionStorage.getItem("userCode");
		var tenantCode = sessionStorage.getItem("tenantCode");
		var productCode = sessionStorage.getItem('productCode');
		var url = '/cl-restapi/product/findbyuser.do';
		if(tenantCode === '' || userCode === ''){
			return;
		}
		var reqData = {tenantCode : tenantCode,userCode : userCode};
		Utils.ajax({
			url : url,
			data : reqData,
			success : function(data) {
				if (!data.errorCode) {
					builderProduct(data.products,productCode);
				} else {
					
				}
			},
			error:function(){
				//events.appendOption("","**"+获取产品信息异常+"**");
			}
		});
	}

	//构建产品
	function builderProduct(products,curProductCode){
		var $item = null;
		var $a = null;
		$.each(products,function(i,item ){
			var $item = $("<li/>");
			var $a = $("<a/>").text(item.productName);
			if(curProductCode === item.productCode){
				 $a.addClass("product-item-cur");
			}else{
				$a.on("click",function(){
					events.switchProduct(item);
				})
			}
			$item.append($a);
			$("#productList").append($item);
		});
	}
	
//登录超时保存
	var pwd_save = $('#btnSessionPwdSave');
	
	window.relogin = function() {
		$("#sessionPwdId").val("");
		$("#sessionPwdTip").text("");
		sessionPwdWindow.show();
		pwd_save.on('click', function(){
			var sessionPwd = $("#sessionPwdId").val();
			if(sessionPwd.length < 4) {
				$("#sessionPwdTip").text("请输入4位以上的密码！");
				return false;
			}
			var url = '/cl-restapi/login.do';
			var userCode = sessionStorage.getItem("userCode");
			var tenantCode = sessionStorage.getItem("tenantShortCode");
			var branchCode = sessionStorage.getItem("branchCode");
			var productCode = sessionStorage.getItem("productCode");
			var isExpire = true;
			var clientType = 'B';
			reqData = {tenantCode : tenantCode,userCode : userCode,password : sessionPwd,isExpire : isExpire, clientType: clientType,productCode : productCode};
			
			Utils.ajax({
				url : url,
				data : reqData,
				success : function(data) {
					
					if (data.status === "1") {
						sessionPwdWindow.close();
					} else {
						$("#sessionPwdTip").text(data.message);
					}
					
				}
			});
			
			return false;
		})
	}
	
	function sortMenu(menus){
		var temp = [];
		for(var i in menus){
			var flag = false;
			var children = menus[i].children;
			for(var j = 0, jlen = children.length; j < jlen; j++){
				if(children[j].children){
					flag = true;
				}
			}
			if(flag){
				temp.push(menus[i]);
			}
		}
		return temp;
	}
	
	var resizeTimeout = null;
	$( window ).resize(function() {
		clearTimeout(resizeTimeout);
		resizeTimeout = setTimeout(function(){
			var h = $(window).height()-120;
			$('.clui-page-wrapper').height(h+24);
			$('.bui-nav-tab').height(h+24);
			$('.tab-content-container').height(h);
		},500);
	});
	//绘制页面
	jslet.ui.install();
});