/**
 * Title: 运单打印 DS
 * Author: Terry.Zhong 
 * Date: 2015-05-07
 */
define(function(require,exports,module){
	// 引入第三方包
	var jslet = require("jslet-ui"),
	    BizUtils = require("bizcommon").bizutils,
	    Utils = require('common').utils;
	    Clui = require("clui"),
	    BizCache = require('bizcommon').bizcache;
	
	// 取得当前网点网点的内部编码
	var _innerCode = Utils.getUser().innerCode;
	
	// 定义数据集对象
	var DataSet = {};

	// 模板列表定义
	var fldCfg = [{name : 'templateId',type : 'N',length : 30,label : '模板ID', displayWidth:10}, 
	              {name : 'orderType',type : 'N',length : 30,label : '模板类型', visible: false}, 
	              {name : 'templateName',type : 'S',length : 30,label : '模板名称', displayWidth:10} 
	]; 
	// 定义模板数据集
   	DataSet.dsPrintTemplate = jslet.data.createDataset('dsPrintTemplate', fldCfg, {keyField : 'templateId', codeField : 'templateId', nameField : 'templateName', autoRefreshHostDataset:true });
   	BizCache.queryData("pub_printtemplate").done(
    function(data){
    	DataSet.dsPrintTemplate.dataList(data);
    	DataSet.dsPrintTemplate.fixedFilter('([orderType] == "1")');
    	DataSet.dsPrintTemplate.filtered(true);
    });
	
	//客户信息
	fldCfg = [{name : 'customerId',type : 'N',length : 11,label : '客户ID', visible: false}, 
	          {name : 'customerCode',type : 'N',length : 30,label : '客户编码', displayWidth:10}, 
	          {name : 'branchCode',type : 'S',length : 30,label : '网点编码', displayWidth:10, visible: false}, 
	          {name : 'customerName',type : 'S',length : 30,label : '客户名称', displayWidth:10}
	];
	// 定义客户数据集
   	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', fldCfg, {keyField : 'customerId', codeField : 'customerCode', nameField : 'customerName', autoRefreshHostDataset:true });
   	BizCache.queryData("pub_customer").done(function(customers){
		BizCache.queryData("pub_branch").done(function(branchs){
			// 填充数据
			DataSet.dsCustomer.dataList(BizUtils.filterByInnerCode(customers, branchs, _innerCode));
		});
	});
   	
   	// 定义选择区数据集
	fldCfg = [{name: 'templateId', type: 'N',label: '模板选择',lookup: {dataset:"dsPrintTemplate"}, displayWidth: 20},
	          {name: 'customerId', type: 'S',label: '客户名称',lookup: {dataset:"dsCustomer"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetCustomerFilterField"}, displayWidth: 20},
	          {name: 'defaultTemplate', type: 'B', label: '默认模版', displayWidth: 5, trueValue:1, falseValue:0}
	];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', fldCfg);
	
	module.exports = DataSet;
});