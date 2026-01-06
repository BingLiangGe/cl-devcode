define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	
	// 定义数据集对象
	var DataSet = {};
	
	//来源下拉框数据集
	DataSet.dsLocation = jslet.data.createEnumDataset('fieldLocation', {'S':'Server端','B':'Browser端','M':'移动端'});
	
	//是否下拉框数据集
	DataSet.dsUpdateAlone = jslet.data.createEnumDataset('fieldUpdateAlone', {'0':'否','1':'是'});
	
	// 业务对象下拉框数据集
	var bizObjectFldCfg =[{ name: 'boCode', type: 'S', length: 50},{ name: 'boName', type: 'S', length: 100}];
	DataSet.dsBizObject = jslet.data.createDataset('fieldBizObject', bizObjectFldCfg, {keyField: 'boCode', codeField: 'boCode', nameField: 'boName', autoRefreshHostDataset:true});
	
	// 定义列的表头属性
	var fldCfg = [
		{ name: 'boCode', type: 'S', length: 50, label: '业务对象编码', displayWidth: 20, lookup: {dataset:"fieldBizObject"}, nullText: '--请选择--', required: false },
		{ name: 'location', type: 'S', length: 30, label: '缓存位置', displayWidth: 20, lookup: {dataset:"fieldLocation"}, nullText: '--请选择--', required: false },
		{ name: 'updateAlone', type: 'N', length: 30, label: '是否单独更新', displayWidth: 20, lookup: {dataset:"fieldUpdateAlone"}, nullText: '--请选择--', defaultValue: '0', required: true },
		{ name: 'includeFields', type: 'S', length: 2000,  label: '需缓存字段', displayWidth: 20 },
		{ name: 'excludeFields', type: 'S', length: 2000,  label: '无需缓存字段', displayWidth: 20 }
	];
	// 创建列的数据集
	DataSet.dsCacheConfig = jslet.data.createDataset('cacheConfig', fldCfg, {recordClass: 'com.chenlai.cloud.paas.bizcache.entity.CacheConfig'});
	
	module.exports = DataSet;
});