define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};
	
	//货主名称下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//查询条件
	var feeFldCfg = [
 		{ name: 'tenantId', type: 'N', length: 6, label: '租户ID',visible:false},
 	   	{ name: 'customerId', type: 'S', length: 50, unique: true, label: '货主名称',displayWidth: 8,lookupSource: "customerDs",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
 	]; 
 	DataSet.dsFee = jslet.data.createDataset('dsFee',feeFldCfg);
	
	
	//定义列的表头属性
	var feeListFldCfg = [
		{ name: 'tenantId', type: 'N', length: 6, label: '租户ID',visible:false},
	   	{ name: 'customerId', type: 'N', length: 50, required: true, unique: true, label: '货主名称',displayWidth: 12,lookupSource: "customerDs"},
	]; 
	DataSet.dsFeeList = jslet.data.createDataset('dsFeeList',feeListFldCfg);
	        		
	module.exports = DataSet;
});