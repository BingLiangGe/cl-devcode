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
        Utils = require('utils'),
        
        BizCache = require('bizcache');
    
    //请求的url 
	var url = '/cl-restapi/menu/query.do',
		bulletinUrl = '/cl-restapi/bulletinreadrecord/queryunreadbulletin.do',
		bulletinReadRecordUrl = '/cl-restapi/bulletinreadrecord/addbulletinreadrecord.do';
    
	initPage();
	
    //加载菜单
    doQueryMenu();
    
    //判断用户是否有公告未读
	queryUnReadBulletin();
	
	
    //获取用户产品
	queryProduct();
	
	//仅支持chrome
	if(window.chrome){
		//文件系统： 删除临时文件
		require.async('filesystem',function(Filesystem){ 
			Filesystem.init();
		    Filesystem.done = function(root){
		    	this.listFiles('exports/');
		    	this.removeDir('exports/');
		    };
		});
	}

    //页面中的按钮点击事件
    var events = {
    	logout: function(){
    		Clui.confirm('您确定退出本系统吗？',function(){
    			Utils.ajax({
        			url: '/cl-restapi/logout.do',
        			success: function(data){window.location.replace(data);}
        		});
    		});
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
    	switchProduct: function(productCode,productName){
    		//设置当前产品编号
    		sessionStorage.setItem('productCode', productCode);
    		sessionStorage.setItem('productName', productName);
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
		'#navToggle click': events.toggleNav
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
						$('.lblUserName').attr('title',data.extraInfo.user.loginUser).html(data.extraInfo.user.branchName + " - " + data.extraInfo.user.loginUser);
						globalModule = new Accordion({
							root : 'cluiAccordion',
							data : {menus : data.main}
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
						var productCode = sessionStorage.getItem('productCode');
						if(productCode == 'TMS'){
							globalModule.openMenu({name : '首页',url : 'welcome.html'});
						}else if(productCode == 'WMS'){
							globalModule.openMenu({name : '首页',url : '../../../wbms/view/common/welcome.html'});
						}else{
							globalModule.openMenu({name : '首页',url : 'welcome.html'});
						}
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
					events.switchProduct(item.productCode,item.productName);
				})
			}
			$item.append($a);
			$("#productList").append($item);
		});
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
	
});