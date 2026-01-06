/**
 * Title: tenant 
 * Author: Terry.Zhong 
 * Date: 2015-04-14
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};
	
	// 租户下拉框数据集
	var tenantFldCfg =[{ name: 'tenantId', type: 'N', length: 10},{ name: 'tenantName', type: 'S', length: 60}];
	DataSet.dsFieldTenant = jslet.data.createDataset('dsFieldTenant', tenantFldCfg, {keyField: 'tenantId', codeField: 'tenantId', nameField: 'tenantName', autoRefreshHostDataset:true});

	//定义列的表头属性
	var tenantFldCfg = [
	                    { name: 'tenantId', type: 'N', length: 200, label: '租户', displayWidth: 15, lookup: {dataset:"dsFieldTenant"}},
	                    { name: 'loginLogo', type: 'S', length: 200, label: '登录图标', displayWidth: 15},
	                    { name: 'statusBarLogo', type: 'S', length: 200, label: '状态栏图标', displayWidth: 15}
	];
	DataSet.dsTenant = jslet.data.createDataset('dsTenant', tenantFldCfg);
	        		
	module.exports = DataSet;
});