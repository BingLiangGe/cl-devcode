$(function(){
	jslet.global.serverErrorHandler = function(errCode, errMsg) {
		if(errCode === '9996'){
			window.top.toLoginPage();
			return true;
		}
		return false;
	};
})