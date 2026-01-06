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
        emqttd = require('common').emqttd,
        BizCache = require('bizcommon').bizcache,
        BizUtils = require('bizcommon').bizutils,
        jslet = require('jslet-ui'),
        DataSet = require('../user/userpwd-ds');
    
    //请求的url 
	var url = '/cl-restapi/menu/query.do',
		bulletinUrl = '/cl-restapi/bulletinreadrecord/queryunreadbulletin.do',
		bulletinReadRecordUrl = '/cl-restapi/bulletinreadrecord/addbulletinreadrecord.do'
	
	// 取得登录用户数据模型
	var dsUser = DataSet.dsUser;
	// 登录用户密码修改url设置
	var submitUrl = '/cl-restapi/user/update.do';
		dsUser.submitUrl(submitUrl);
		dsUser.recordClass('com.chenlai.cloud.paas.user.User');
		var user = Utils.getUser();
	initialLogin(function() {
		if (!user.sessionId) {
			Utils.gotoLoginPage();
			return;
		}	
			
		initPage(user.product);
		
	    //加载菜单
	    doQueryMenu(user.product);
	    
	    //判断用户是否有公告未读
		queryUnReadBulletin();
		
	    //获取用户产品
		queryProduct(user.client);
		
		//获取消息监听信息
		listener(user);
		
	});
	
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
						Utils.gotoLoginPage();
        			}
        				
        			
        		});
    		});
    	},
    	//密码修改
    	editPwd: function(){
    		//Clui.show("用户密码修改");
    		var userCode =user.userCode;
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
    		var userCode = user.userCode;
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
    		Utils.setStorage('product', product);
    		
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
		'#btnHistory click': events.newsHistory,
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
    
    function initPage(product){
    	
    	product = product || {};
    	
    	var productCode = product.productCode,
    		productName = product.productName;
    	
    	$('#productCode').html(productCode + '™');
    	$('title').html(productName);
    	var url = Utils.getUser().loginLogo || '/jslib/asset/common/1.0.0/img/tlogo-default.png';
    	if (!Utils.isUrl(url)) {
    		if(url.indexOf("tlogo-default.png")<0){
    			url = Utils.getImageURL(Utils.getUser(), url);
    		}
    		
		}
		addImgElement('header-left',url)		
			
    }
    
    function addImgElement(obj,url){
    	var ele = document.getElementById(obj);
    	//添加 img
    	var img = document.createElement("img");
    	//设置 img 属性，如 id
    	img.setAttribute("id", "pic");
    	img.onload = function() {
    		width = this.width;
    		height = this.height;
    		if(height>45){
    			img.setAttribute("style","height:45px;vertical-align:baseline;margin-bottom:5px;marign-left:5px;");
    		}else{
    			img.setAttribute("style","vertical-align:baseline;margin-bottom:"+(54-height)/2+"px;marign-left:5px;");
    		}
    		
    	}
    	//设置 img 图片地址
    	img.src = url ;
    	ele.appendChild(img);
    }
   
    function loadCache(cb){
    	BizCache.openDB().done(function(){
    		BizCache.refresh(false, false, function(){
    			cb();
    			$('body').hideLoading();
    		});
    	}).fail(function(error) {
    		$('body').hideLoading();
    		console.error(error);
    	}) 
    }
	
	/**   helper 类   */
    //加载菜单
	function doQueryMenu(product) {
		//实例tabNav组件
		Clui.createTabNav({render:'#tabNav'}).done(function(tabNav){
			$('body').showLoading();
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
						
						var menuArr = [];
						globalModule.openMenu = function(data) {
							if (!checkState(data)) {
								return;
							}
							
							var href = data.url;
							
							if (~href.indexOf('?')) {
								href += '&menuId=' + data.menuid;
							} else {
								href += '?menuId=' + data.menuid;
							}
							
							var menuData = {
								id: data.menuid,
								title: data.name,
								href: href
							};
							
							menuArr.push(menuData);
							tabNav.addTab(menuData);
							this.hideContents();
							this.pageDone = function(menuId, obj){
								for (var i = 0, len = menuArr.length; i < len; i++) {
									if (menuId == menuArr[i].id) {
										var iframeMenu = $('iframe[src="' + menuArr[i].href + '"]');
										if (iframeMenu.size() > 0) {
											iframeMenu.fadeIn(400, function(){
												if(obj) Utils.enterFocus(obj);
											}).prev().remove();
											menuArr.splice(i, 1);
											break;
										}
									}
								}
							};
						};
						//加载缓存后打开默认需要打开的菜单
						loadCache(function() {
							doOpenDefmenu(data.main);
						});
						
						$('#headerLogo').addClass((product.remark || 't-logo'));
						
						globalModule.tabNav = tabNav;
					} else {
						Utils.gotoLoginPage();
					}
				}
			});
		});
	}
	
	function checkState(data) {
		var advanceAccountState = Utils.getStorage('advanceAccountState');
		if(data.name == '运单录入' || data.name == '运单导入'){
			if(advanceAccountState && (advanceAccountState == 0 || advanceAccountState == '0')) {
				Clui.alert('当前预付款余额低于关闭金额，部分功能将不能使用，请及时充值!',null,'warning');
				return false;
			}
		}
		return true;
	}
	
    //打开默认需要打开的菜单
	function doOpenDefmenu(menuDatas){
		for(var i in menuDatas){
			var itemMenu=menuDatas[i];	
			if(itemMenu.autoOpen===1){//1：表示默认打开，0：表示不打开
				var menuid=itemMenu.menuId,menuName=itemMenu.menuName,menuUrl=itemMenu.url;
				globalModule.openMenu({menuid:menuid,name : menuName,url : menuUrl});
			}
			var childMenus=itemMenu.children;
			if(childMenus!=undefined&&childMenus.length>0){
				doOpenDefmenu(childMenus);
			}
		}	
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
	function queryProduct(client){
		
		client = client || {};
		
		var userCode = client.userCode;
		var tenantCode = client.tenantCode;
		var productCode = client.productCode;
		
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
					if(!sessionStorage.initProduct) {
						builderProduct(data.products,productCode);
					} else {
						$('#btnSwitch').hide();
					}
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
		$('body').hideLoading();
		$("#sessionPwdId").val("");
		$("#sessionPwdTip").text("");
		sessionPwdWindow.show();
		$("#sessionPwdId").focus(); 
		pwd_save.on('click', function(){
			var sessionPwd = $("#sessionPwdId").val();
			if(sessionPwd.length < 4) {
				$("#sessionPwdTip").text("请输入4位以上的密码！");
				return false;
			}
			var url = '/cl-restapi/login.do';
			
			var reqData = Utils.getUser().client;
			if(!reqData){
				Utils.gotoLoginPage();
			}
			reqData.password = sessionPwd;
			reqData.isExpire = true;
			
			Utils.ajax({
				url : url,
				data : reqData,
				success : function(data) {
					if (data.status === "1") {
						var user = Utils.getUser();
						user.sessionId = data.sessionUser.sessionId;
						Utils.setUser(user);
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
			if(!children)continue;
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
		}, 100);
	});
	
	
	//---------------消息监听-----------------------------
	// 监听
	function listener(user) {
		var topic = user.tenantId + '_' + user.userId;
		emqttd.onMsgArrived = function(msg) {
			var obj = JSON.parse(msg);
			Clui.alertNews(obj.title,obj.content.substring(3,obj.content.length-5),function(){
				//调用的方法
			});
		 };
		emqttd.connect(user.domainName, user.httpPort, user.userId+"");
		emqttd.onConnected = function() {
			emqttd.subscribe(topic, 1);
		}
	}

	
	//------------消息监听------------------------------
	
	// 初始化登陆信息
	function initialLogin(cb) {
		var proxyURL = 'proxy.html';
		var dataURL = window.document.referrer;
		if (dataURL !== '') {
			Utils.setStorage('dataURL', dataURL);
		} else {
			dataURL = Utils.getStorage('dataURL');
			if (typeof dataURL == 'object') {
				dataURL = "";
			}
		}
		// Hack: IE document.referrer is parent window, not child.
		if (!~dataURL.indexOf('view')) {
			dataURL = dataURL + 'paas/view/login/login.html';
		}
		var state = 0;
		var iframe = document.createElement('iframe');
		iframe.style.display = 'none';
		
		iframe.onload = function() {
			if (state === 0) {
				state = 1;
				iframe.contentWindow.location = proxyURL;
			} else if (state === 1) {
				var user = {};
				try {
					user = $.parseJSON(iframe.contentWindow.name);
				} catch(ex) {
					console.log('无登陆信息');
				}
				if (!Utils.isEmptyObject(user)) {
					Utils.setUser(user);
				}
				// 辰来浏览器 bug
				if (!window.CLCef) {
					iframe.contentWindow.close();
					document.body.removeChild(iframe);
				}
				cb();
			}
		}
		
		iframe.src = dataURL;
		
		document.body.appendChild(iframe);
	}
	
	//绘制页面
	jslet.ui.install();
});