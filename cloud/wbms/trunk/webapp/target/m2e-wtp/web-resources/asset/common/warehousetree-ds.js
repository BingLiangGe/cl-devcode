define(function(require,exports,module){
	var jslet = require('jslet-ui');// 引入jslet包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象

	// 仓位选择
	// 一、库位树
	tabFldCfg = [{ name: 'tenantid', label: '租户ID', type: 'N', length: 30, displayWidth: 10},
		{ name: 'warehouseId', label: '库位ID', type: 'N', length: 30, displayWidth: 10},
		{ name: 'warehouseCode', label: '库位编号', type: 'S', length: 30, displayWidth: 10},
		{ name: 'warehouseName', label: '库位名称', type: 'S', length: 30, displayWidth: 10},
		{ name: 'parentId', label: '父级ID', type: 'N', length: 30, displayWidth: 10},
		{ name: 'warehouseType', label: '库位类型ID', type: 'N', length: 30, displayWidth: 10},
		
		{ name: 'sortOrder', label: '排序', type: 'N', length: 30, displayWidth: 10},
		{ name: 'length', label: '长', type: 'N', length: 30, displayWidth: 10, scale: 2},
		{ name: 'width', label: '宽', type: 'N', length: 30, displayWidth: 10, scale: 2},
		{ name: 'height', label: '搞', type: 'N', length: 30, displayWidth: 10, scale: 2},
		
		{ name: 'rows', label: '排', type: 'N', length: 30, displayWidth: 10},
		{ name: 'columns', label: '列', type: 'N', length: 30, displayWidth: 10},
		{ name: 'layers', label: '层', type: 'N', length: 30, displayWidth: 10},
		{ name: 'remark', label: '备注', type: 'S', length: 30, displayWidth: 10},
		{ name: 'wholeCode', label: '库位前缀编号', type: 'S', length: 30, displayWidth: 10, visible: false},
	  ];
	DataSet.dsWarehouseTree = jslet.data.createDataset('dsWarehouseTree', tabFldCfg, {autoRefreshHostDataset: false, 
		keyField: 'warehouseId', codeField: 'warehouseCode', nameField: 'warehouseName', parentField: 'parentId'});
	
	warehouseTreeCfg = { 
        type: 'DBTreeView', 
        dataset: 'dsWarehouseTree', 
        displayFields: '[warehouseName]',
        hasCheckBox: false, 
        //iconClassField: 'iconcls', 
        correlateCheck: true,
        expandLevel: 0
       };
	
	module.exports = DataSet;
});