/**
 * Title: 欢迎界面入口 
 * Author: honger.zheng 
 * Date: 2015-01-14
 */
define(function(require, exports, module) {	var Utils = require("common").utils;

	var $ = require('$');
	var Utils = require("common").utils;
	var menuId = Utils.request('menuId');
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
	
	window.onresize = autoImageSize;
	
});