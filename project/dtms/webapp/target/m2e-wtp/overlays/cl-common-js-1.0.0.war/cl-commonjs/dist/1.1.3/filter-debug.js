define("cl-commonjs/dist/1.1.3/filter-debug", ["$","jslet-ui"], function(require, exports, module){
/**
 * Title: filter 过滤器
 * Author: honger.zheng
 * Date: 2015-01-22
 */
//define(function(require,exports,module){
	var $ = require("$"),
	    jslet = require("jslet-ui");
	
	$(document).on('click',function(){top.globalModule && top.globalModule.hideContents && top.globalModule.hideContents();});
	
	jslet.global.defaultRecordClass = 'com.chenlai.cloud.paas.common.entity.DynamicEntity';
	jslet.global.defaultFocusKeyCode = 13; //按回车键切换焦点
	jslet.global.serverErrorHandler = function(errCode, errMsg) {
		console.log(errCode+"------"+errMsg);
		if(!sessionStorage.getItem('userCode')){
			top.location.replace("../login/login.html");
		}
		if(errCode === '6666'){
			if (top.relogin) {
				top.relogin();
			}
			return true;
		}
		return false;
	};
	
    function forbidBackSpace(e) {
        var ev = e || window.event; 
        var obj = ev.target || ev.srcElement;
        var t = obj.type || obj.getAttribute('type'); 
        var vReadOnly = obj.readOnly;
        var vDisabled = obj.disabled;
        vReadOnly = (vReadOnly == undefined) ? false : vReadOnly;
        vDisabled = (vDisabled == undefined) ? true : vDisabled;
        var flag1 = ev.keyCode == 8 && (t == "password" || t == "text" || t == "textarea") && (vReadOnly == true || vDisabled == true);
        var flag2 = ev.keyCode == 8 && t != "password" && t != "text" && t != "textarea";
        if (flag2 || flag1) return false;
    }
    document.onkeydown = forbidBackSpace;
	
//});


});
