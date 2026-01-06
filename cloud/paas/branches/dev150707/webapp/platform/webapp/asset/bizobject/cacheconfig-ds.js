define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	var Cache = require('bizcommon').bizcache;
	
	// 定义数据集对象
	var DataSet = {};
	
	//来源下拉框数据集
	DataSet.dsLocation = jslet.data.createEnumDataset('dsLocation', {'S':'Server端','B':'Browser端','M':'移动端'});
	
	//是否下拉框数据集
	DataSet.dsUpdateAlone = jslet.data.createEnumDataset('dsUpdateAlone', {'0':'否','1':'是'});
	
	//数据范围下拉框数据集
	DataSet.dsDataRange = jslet.data.createEnumDataset('dsDataRange', {'0':'租户级别数据','1':'网点级别数据'});
	
	// 业务对象下拉框数据集
	var bizObjectFldCfg =[{ name: 'boCode', type: 'S', displayWidth: 15},{ name: 'boName', type: 'S', displayWidth: 15}];
	DataSet.dsBizObject = jslet.data.createDataset('dsBizObject', bizObjectFldCfg, {keyField: 'boCode', codeField: 'boCode', nameField: 'boCode', autoRefreshHostDataset:true});
	
	//modify by abin.ge add++
	Cache.queryData("bo_bizobjectmeta").done(function(data){
    	if(data){
    		DataSet.dsBizObject.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	// 查询条件
	var criteriaFldCfg = [{ name: 'productCode', type: 'S', label: '产品名称', displayWidth: 10, editControl:{'type': 'DBAutoComplete', 'onGetFilterField': 'doGetProductFilterField'}, lookup: {dataset:"dsProduct"}, required: true},
	                      { name: 'location', type: 'S', length: 30, label: '缓存位置', displayWidth: 20, lookup: {dataset:"dsLocation"}, nullText: '--请选择--'}];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', criteriaFldCfg);
	    	
	// 定义列的表头属性
	var fldCfg = [
	    { name: 'productCode', type: 'S', label: '产品名称', displayWidth: 10, editControl:{'type': 'DBAutoComplete', 'onGetFilterField': 'doGetProductFilterField'}, lookup: {dataset:"dsProduct"}, required:true},
	    { name: 'boCode', type: 'S', length: 50, label: '业务对象编码', displayWidth: 20, editControl:{'type': 'DBAutoComplete', 'onGetFilterField': 'doGetBoCodeFilterField'}, lookup: "dsBizObject", nullText: '--请选择--', required: true },
		{ name: 'location', type: 'S', length: 30, label: '缓存位置', displayWidth: 20, lookup: {dataset:"dsLocation"}, nullText: '--请选择--', required: true },
		{ name: 'updateAlone', type: 'N', length: 30, label: '是否单独更新', displayWidth: 20, lookup: {dataset:"dsUpdateAlone"}, nullText: '--请选择--', defaultValue: '0', required: true },
		{ name: 'includeFields', type: 'S', length: 2000,  label: '需缓存字段', displayWidth: 20},
		{ name: 'excludeFields', type: 'S', length: 2000,  label: '无需缓存字段', displayWidth: 20},
		{ name: 'dataRange', type: 'N', length: 10, label: '数据范围', displayWidth: 10, lookup: {dataset:"dsDataRange"}, required: true }
	];
	
	// 创建列的数据集
	DataSet.dsCacheConfig = jslet.data.createDataset('cacheConfig', fldCfg, {recordClass: 'com.chenlai.cloud.paas.bizcache.entity.CacheConfig'});
	
	// 产品名称下拉框数据集
	var productFldCfg =[{ name: 'productCode', type: 'S', displayWidth: 10},{ name: 'productName', type: 'S', displayWidth: 15}];
	DataSet.dsProduct = jslet.data.createDataset('dsProduct', productFldCfg, {keyField: 'productCode', codeField: 'productCode', nameField: 'productName', autoRefreshHostDataset:true});

	module.exports = DataSet;
});