/**
 * Title: businessStatistics 
 * Author: tenny.peng 
 * Date: 2015-11-23
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};
	
	//统计类型下拉框数据集
	DataSet.dsStatisticalType = jslet.data.createEnumDataset('dsStatisticalType', {'1':'按省份统计', '2':'按产品统计'});
	
	//租户状态下拉框
	DataSet.dsTenantState = jslet.data.createEnumDataset('dsTenantState', {'0':'已启用', '1':'未启用'});
	
	// 查询条件
	var criteriaFldCfg = [
      { name: 'statisticalType', type: 'N', length: 4, label: '统计类型', displayWidth: 10, lookup:{dataset:'dsStatisticalType'}, nullText:'--请选择--', defaultValue:'1',required: true},
      { name: 'tenantState', type: 'N', length: 4, label: '租户状态', displayWidth: 10, lookup:{dataset:'dsTenantState'}, nullText:'全部'}
	];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', criteriaFldCfg);
	
	// 统计结果
	var statisticsResultFldCfg = [
	                    { name: 'name', type: 'S', length: 30, label: '省份|产品', displayWidth: 10},
	                    { name: 'value', type: 'N', length: 11, label: '租户数量', displayWidth: 10}
	];
	DataSet.dsStatisticsResult = jslet.data.createDataset('dsStatisticsResult', statisticsResultFldCfg);
	
	module.exports = DataSet;
});