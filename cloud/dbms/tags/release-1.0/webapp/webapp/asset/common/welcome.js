/**
 * Title: 欢迎界面入口 
 * Author: honger.zheng 
 * Date: 2015-01-14
 */
define(function(require, exports, module) {

	var $ = require('$');
	var Utils = require("common").utils;
	var menuId = Utils.request('menuId');
	var Clui = require("clui");
	top.globalModule.pageDone(menuId);
	
	autoImageSize();
	
	function autoImageSize(){
		var imageArr=document.getElementById("welcome");
		var maxWidth = $(window).width(),maxHeight = $(window).height();
		var offsetWidth = 1800,offsetHeight = 1000;
	    var imageRate = offsetWidth / offsetHeight; 
	    if(offsetWidth > maxWidth){
	    	var h = (maxWidth / imageRate);
	        imageArr.style.width=maxWidth + "px";
	        imageArr.style.height= (h > maxHeight ? maxHeight : h) + "px";
	    }
	}	
	 
	//预付款账户金额提醒
	var accountUrl = "/cl-restapi/advanceaccount/queryAlert.do";
	var accountReadRecordUrl = "";
	queryAdvanceAccount();
	function queryAdvanceAccount() {
		Utils.ajax({
			url : accountUrl,
			successHandler : function(data) {// 请求成功的回调函数
				if (data && data.extraInfo) {
					var state  = data.extraInfo.state;
					Utils.setStorage('advanceAccountState', state);
					
					if(data.extraInfo.info){
						Clui.alert(data.extraInfo.info, null ,'warnning');
					}
				}
			}
		})
	}
	
	window.onresize = autoImageSize;
	
});