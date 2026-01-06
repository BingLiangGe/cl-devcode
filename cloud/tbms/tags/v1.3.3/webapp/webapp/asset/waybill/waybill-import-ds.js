define(function(require,exports,module){
	// 引入第三方包
	var jslet = require("jslet-ui");
	var Utils = require("common").utils;
	var Clui = require("clui");
	var Cache = require("common").bizcache;
	
	// 定义数据集对象
	var DataSet = {};
	
	// 列表定义
	var fldCfg = [{name : 'customerId',type : 'N',length : 11,label : '客户ID', visible: false}, 
	              {name : 'customerCode',type : 'N',length : 30,label : '客户编码', displayWidth:10}, 
	              {name : 'customerName',type : 'S',length : 30,label : '客户名称', displayWidth:10} 
	]; 
	
	// 定义客户数据集
   	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', fldCfg, {
   		keyField : 'customerId',
   		codeField : 'customerCode',
   		nameField : 'customerName',
   		autoRefreshHostDataset:true
   	});

   	// 定义选择区数据集
	fldCfg = [{name: 'customer', type: 'S',label: '客户',lookup: {dataset:"dsCustomer"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetCustomerFilterField"}, displayWidth: 20},
	          { name: 'defaultTemplate', type: 'B', label: '默认模版', displayWidth: 5, trueValue:1, falseValue:0}];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', fldCfg);
	
	// 租户参数设置
	fldCfg = [{ name: 'asChildBill',  type: 'N', length: 3, label: '主单是否作为子单', displayWidth: 10}];
	DataSet.dsTenantSetting = jslet.data.createDataset('dsTenantSetting', fldCfg, {keyField : 'asChildBill',codeField : 'asChildBill',nameField : 'asChildBill'});
	Cache.queryData("pub_tenantsetting").done(function(data){
		DataSet.dsTenantSetting.dataList(data);
    });
	
	module.exports = DataSet;
});