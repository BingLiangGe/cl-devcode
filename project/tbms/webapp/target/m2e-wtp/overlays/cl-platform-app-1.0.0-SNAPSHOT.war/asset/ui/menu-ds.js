define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};

	//父菜单名称模块下拉框数数据集
	var parentMenuFldCfg =[{ name: 'menuId', type: 'N', length: 11},{ name: 'menuName', type: 'S', length: 10}];
	DataSet.dsParentMenu = jslet.data.createDataset('dsParentMenu', parentMenuFldCfg, {keyField: 'menuId', codeField: 'menuId', nameField: 'menuName', autoRefreshHostDataset:true});
	
	//定义列的表头属性
	var menuFldCfg = [
		{ name: 'menuId', type: 'N', length: 6, label: '菜单ID',visible : false},
	   	{ name: 'productCode', type: 'S', length: 30, label: '产品名称', displayWidth: 8},
	   	{ name: 'menuCode', type: 'S', length: 30, label: '菜单编码', displayWidth: 8},
	   	{ name: 'menuName', type: 'S', length: 100,required: true,unique: true,label: '菜单名称', displayWidth: 10},
	   	{ name: 'parentMenuId', type: 'N', length: 11, label: '父菜单名称', lookup: {dataset: "dsParentMenu"},displayWidth: 10},
	   	{ name: 'icon', type: 'S', length: 200, label: '菜单图标', displayWidth: 6},
	   	{ name: 'url', type: 'S', length: 200, label: '访问地址', displayWidth: 20, antiXss:false},
		{ name: 'boCode', type: 'S', length: 50, label: '业务编号', displayWidth: 10},
	   	{ name: 'actionCode', type: 'S', length: 50, label: '动作编号', displayWidth: 10},
	   	{ name: 'displayOrder', type: 'N', length: 11, label: '排序', displayWidth: 10},
	   	{ name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 10}
	]; 
	DataSet.dsMenu = jslet.data.createDataset('dsMenu',menuFldCfg);
	        		
	module.exports = DataSet;
});