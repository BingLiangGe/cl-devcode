/**
 * Title: warehouse
 * Author: gavin.Zhou
 * Date: 2015-05-13
 * */
define(function(require,exports,module){
	var jslet = require("jslet-ui"),
    fldCfg=[],// 定义dataset结构对象
    DataSet = {};// 定义数据集对象
	fldCfg=[
	        {name: 'warehouseId', type: 'N', length: 10, displayWidth:10, label: '主键ID',visible : false},
	        {name: 'tenantId', type: 'N', length: 10, displayWidth:10, label: '租户ID',visible : false},
	        {name: 'warehouseType', type: 'N', length: 30, displayWidth:10, label: '库位类型',visible : false},
	        {name: 'parentId', type: 'N', length: 10, displayWidth:10,label:'所属公司ID',visible : true},
	        {name: 'parentName', type: 'S', length: 10, displayWidth:10,label:'所属公司',disabled:true,visible : true},
	        {name: 'warehouseCode', type: 'S', length: 30, displayWidth:10,label:'库位中代码',visible : true,required:true},
	        {name: 'warehouseName', type: 'S', length: 30, displayWidth:10,label:'公司名称',visible : true,required:true},
	        {name: 'sortOrder', type: 'N', length: 5, displayWidth:10, label: '排序',visible : true,required:true},
	        {name: 'length', type: 'N', length: 5, displayWidth:10, label: '库位长(cm)',disabled:true,visible : true,required:true},
	        {name: 'width', type: 'N', length: 5, displayWidth:10, label: '库位宽(cm)',disabled:true,visible : true,required:true},
	        {name: 'height', type: 'N', length: 5, displayWidth:10, label: '库位高(cm)',disabled:true,visible : true,required:true},
	        {name: 'rows', type: 'N', length: 2, displayWidth:10, label: '排数',disabled:true,visible : true,required:true},
	        {name: 'columns', type: 'N', length: 2, displayWidth:10, label: '列数',disabled:true,visible : true,required:true},
	        {name: 'layers', type: 'N', length: 2, displayWidth:10, label: '层数',disabled:true,visible : true,required:true},
	        {name: 'wholeCode', type: 'S', length: 100, displayWidth:100,disabled:true,visible : true},
	        {name: 'isRoot', type: 'S', length: 10, displayWidth:100,disabled:true,visible : true}
	       ]
	warehouseTypeFidCfg=[
	                    {name: 'warehouseTypeId', type: 'N', length: 10, displayWidth:10,visible : false},
	                    {name: 'tenantId', type: 'N', length: 10, displayWidth:10,visible : false},
	                    {name: 'warehouseTypeCode', type: 'S', length: 20, displayWidth:10,visible : false},
	                    {name: 'warehouseTypeName', type: 'S', length: 20, displayWidth:10,visible : false},
	                    {name: 'parentId', type: 'N', length: 10, displayWidth:10,visible : false},
	                    {name: 'length', type: 'N', length: 10, displayWidth:10,visible : false},
	                    {name: 'validchars', type: 'N', length: 10, displayWidth:10,visible : false,defaultValue:'0'}
	                    ]
	//库位类型结果集
	DataSet.warehouseTypeDs=jslet.data.createDataset("warehouseTypeDs",warehouseTypeFidCfg,
			{keyField: 'warehouseTypeId',codeField: 'warehouseTypeCode', nameField: 'warehouseTypeName', parentField: 'parentId',autoRefreshHostDataset: true});
	//库位结果集
	DataSet.warehouseTreeDs=jslet.data.createDataset("warehouseTree",fldCfg,
			{keyField: 'warehouseId',codeField: 'warehouseCode', nameField: 'warehouseName', parentField: 'parentId',autoRefreshHostDataset: true});
	module.exports = DataSet;
});