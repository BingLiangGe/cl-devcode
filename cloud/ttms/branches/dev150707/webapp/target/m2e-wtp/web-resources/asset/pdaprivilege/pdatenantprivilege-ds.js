define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};
	
	//创建租户ds
	DataSet.tenantDs = jslet.data.createDataset('tenantDs',
		[{ name: 'tenantId', type: 'N', length: 10},{ name: 'tenantName', type: 'S', length: 60}],
		{keyField: 'tenantId',codeField: 'tenantId', nameField: 'tenantName', autoRefreshHostDataset:true});
	
	
	//创建主菜单权限ds
	DataSet.privilegeDs = jslet.data.createDataset('privilegeDs',
		[{ name: 'privilegeId', type: 'N', length: 10},{ name: 'privilegeName', type: 'S', length: 60}],
		{keyField: 'privilegeId',codeField: 'privilegeId', nameField: 'privilegeName', autoRefreshHostDataset:true});
	
	//创建页面ds
	DataSet.dataDs = jslet.data.createDataset('dataDs',[
		{ name: 'tenantId', type: 'N', length: 10,label: '租户',lookup: {dataset:"tenantDs"}, required:true},
		{ name: 'privilegeIds', type: 'N', length: 60,label: '权限',lookup: {dataset:"privilegeDs"}}
	]);

	module.exports = DataSet;
});