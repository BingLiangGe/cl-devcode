/**
 * Title: feetype   
 * Author: abin.ge
 * Date: 2015-9-6
 * 费用类型
 * */
define(function(require){
	
	//引入jslet公共文件类
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Utils = require('common').utils,
	DataSet = require('./feetype-ds');
	var menuId = Utils.request('menuId');
	var	dsFeeType = DataSet.dsFeeType;
	Utils.autoPageSize(100); 
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});