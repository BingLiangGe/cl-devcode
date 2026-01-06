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
	Cache = require('common').bizcache,
	Clui = require('clui'),
	tabFldCfg=[],
	data=[],
	Utils = require('common').utils,
	filesaver = require('common').filesaver,
	DataSet = require('./feetype-ds');
	
	var	dsFeeType = DataSet.dsFeeType;
	Utils.autoPageSize(100); 
	jslet.ui.install(null, parent.globalModule.pageDone);
});