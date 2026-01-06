define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
		Utils = require("common").utils;
	
	// 定义数据集对象
	var DataSet = {};
	
	// 数据类型下拉框数据集
	DataSet.dsOrderType = jslet.data.createEnumDataset('orderType',{'1':'订单','2':'运单'});

	var fldCfg = [{name : 'customerId',type : 'N',length : 10,label : '客户ID', visible: false}, 
	              {name : 'customerCode',type : 'N',length : 30,label : '客户编码', displayWidth:10},
	              {name : 'customerName',type : 'S',length : 10,label : '客户名称', displayWidth:10} 
	];

   	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', fldCfg, {
   		keyField : 'customerId',
   		codeField : 'customerCode',
   		nameField : 'customerName'
   	});
	
	fldCfg = [{name: 'customer', type: 'S',label: '客户',lookup: {dataset:"dsCustomer"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetCustomerFilterField"}, displayWidth: 20},
	          { name: 'defaultTemplate', type: 'B', label: '默认模版', displayWidth: 5, trueValue:1, falseValue:0},
	          { name: 'orderType', type: 'S', label: '单据类型', lookup: {dataset:"orderType"}, defaultValue:'2',required:true}];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', fldCfg);
	
	// 包装类型下拉框数据集
	var templateTypeCfg =[{ name: 'headName', type: 'S'}];
	DataSet.dsTemplateType = jslet.data.createDataset('dsTemplateType', templateTypeCfg, {keyField: 'headName', codeField: 'headName', nameField: 'headName', autoRefreshHostDataset:true});
	
	// 定义列的表头属性
	fldCfg = [{ name: 'dbHeadName', type: 'S', label: '匹配项目', displayWidth: 20,readOnly: true},
	          { name: 'fieldName', type: 'S', label: '匹配项目', displayWidth: 20,readOnly: true,visible : false},
	          { name: 'headName', type: 'S', label: '导入项目', displayWidth: 20, editControl:'DBAutoComplete', lookup: {dataset:"dsTemplateType"}}];
	
	// 创建列的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', fldCfg, {
		keyField : 'dbHeadName',
		codeField : 'dbHeadName',
		nameField : 'dbHeadName',
		autoRefreshHostDataset:true
	});
	
	module.exports = DataSet;
});