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
    
    // 产品编码
    var productCodes = Utils.getUser().productCodes;
    
    //请求的url 
	var url = '/cl-wms/menu/query.do',
		bulletinUrl = '/cl-wms/bulletinreadrecord/queryunreadbulletin.do',
		bulletinReadRecordUrl = '/cl-wms/bulletinreadrecord/addbulletinreadrecord.do';
	
	//加载目录
	doQueryCustomerMenu();
	
	//仅支持chrome
	if(window.chrome){
		//文件系统： 删除临时文件
	}

    //页面中的按钮点击事件
    var events = {
    	logout: function(){
    		Clui.confirm('您确定退出本系统吗？',function(){
    			Utils.ajax({
        			url: '/cl-wms/logout.do',
        			success: function(data){window.location.replace("login.html");}
        		});
    		});
    	},
    	showNoticeDialog: function(){},
    	setting: function(){},
    	help: function(){},
    	refreshCache: function(e){
    		// 取得当前租户ID
			var tenantId = sessionStorage.getItem("tenantId");
			tenantId = tenantId ? tenantId: 0;
			
    		// 先删除缓存
    		BizCache.deleteDB('cl-tms-cache-' + tenantId, function(result) {
    			e.stopPropagation();
    			BizCache.refreshAll();
    			events.hideDrop();
    		});
    	},
    	deleteCache: function(e){
    		// 取得当前租户ID
			var tenantId = sessionStorage.getItem("tenantId");
			tenantId = tenantId ? tenantId: 0;
    		e.stopPropagation();
    		BizCache.deleteDB('cl-tms-cache-' + tenantId, null);
    		events.hideDrop();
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
        		$('.toggle-txt').show();
    		}else{
    			$('.clui-page-wrapper-nav').addClass('clui-page-wrapper-nav-toggle');
        		$('.clui-page-wrapper-content').addClass('clui-page-wrapper-content-toggle');
        		$('.clui-accordion').addClass('clui-accordion-toggle');
        		$('.clui-accordion-arrow').addClass('clui-accordion-arrow-toggle');
        		$('.clui-accordion-content').addClass('clui-accordion-content-toggle');
        		$('.toggle-txt').hide();
    		}
    	}
    };
    var eventMap = {
		'#btnLogout click': events.logout,
		'#cluiMarquee click a': events.showNoticeDialog,
		'#btnSetting click': events.setting,
		'#btnHelp click': events.help,
		'#btnRefresh click': events.refreshCache,
		'#btndeleteCache click': events.deleteCache,
		'.header-userinfo click': events.userinfo,
		'.changetheme click a': events.changeTheme,
		'#navToggle click': events.toggleNav
    }
    Utils.fireEvent(eventMap);
    
	/**   helper 类   */
    //加载库存查询界面
    function doLoadCustomerStockInfo(){
    	$('#customerStockIframe').attr('src','../../view/stock/stock/customerstockinfo.html');
    }
    //加载客户菜单
    function doQueryCustomerMenu() {
    	var customerName = sessionStorage.getItem("customerName");
		var tenantCode = sessionStorage.getItem("tenantCode");
		console.log('----aaa '+customerName);
		if(customerName){
			$('.lblUserName').attr('title',customerName).html(customerName);

			//实例tabNav组件
			Clui.createTabNav({render:'#tabNav'}).done(function(tabNav){
				globalModule = new Accordion({
					root : 'cluiAccordion',
					data : null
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
				globalModule.openMenu({name : '客户库存查询',url : '../../view/stock/stock/customerstockinfo.html'});
			});
			
		}else{
			var url = Utils.baseUrl() + '/wbms/view/customer/login.html';
			window.location.replace(url);
		}
    }
    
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
						
						if($.inArray('TMS', productCodes) > -1){
							globalModule.openMenu({name : '首页',url : 'welcome.html'});
						}else if($.inArray('WMS', productCodes) > -1){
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
					Clui.createNoticeDialog({
						bodyContent : data[0].bulletinContent
					}).done(function(noticeDialog){
						noticeDialog.indexNew = 1;
						noticeDialog.bodyContents = data;
						noticeDialog.callback = function(n) {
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
	
	$( window ).resize(function() {
		var h = $(window).height()-120;
		$('.clui-page-wrapper').height(h+24);
		$('.tab-content-container').height(h);
	});
	
});