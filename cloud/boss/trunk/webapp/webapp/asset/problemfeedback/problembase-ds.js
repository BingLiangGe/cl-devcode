/**
 * Title: problemBase 
 * Author: tenny.peng 
 * Date: 2015-10-29
 */
define(function(require,exports,module){
	// 定义数据集对象
	var DataSet = {};
	
	// 租户名称模块下拉框数据集
	var tenantFldCfg =[{ name: 'tenantId', type: 'N', length: 11, visible:false},
	                   { name: 'tenantCode', type: 'S', length: 50, label: '租户编码', displayWidth: 5},
	                   { name: 'tenantName', type: 'S', length: 30}
    ];
	DataSet.dsTenant = jslet.data.createDataset('dsTenant', tenantFldCfg, {keyField: 'tenantId', codeField: 'tenantCode', nameField: 'tenantName', autoRefreshHostDataset:true});
	
	// 产品名称下拉框数据集
	var productFldCfg =[{ name: 'productCode', type: 'S', length: 30},
	                    { name: 'productName', type: 'S', length: 60}
	];
	DataSet.dsProduct = jslet.data.createDataset('dsProduct', productFldCfg, {keyField: 'productCode', codeField: 'productCode', nameField: 'productName', autoRefreshHostDataset:true});
	
	// 模块名称下拉框数据集
	var topMenuFldCfg = [{ name: 'menuCode', type: 'S', length: 30},
	                    { name: 'menuName', type: 'S', length: 30}
    ];
	DataSet.dsTopMenu = jslet.data.createDataset('dsTopMenu', topMenuFldCfg, {keyField: 'menuCode', codeField: 'menuCode', nameField: 'menuName', autoRefreshHostDataset:true});
	
	// 菜单项名称下拉框数据集
	var menuFldCfg = [{ name: 'menuCode', type: 'S', length: 30},
	                  { name: 'menuName', type: 'S', lengtg: 30}
    ];
	DataSet.dsMenu = jslet.data.createDataset('dsMenu', menuFldCfg, {keyField: 'menuCode', codeField: 'menuCode', nameField: 'menuName', autoRefreshHostDataset:true});
	
	//问题类型下拉框数据集
	DataSet.dsQuestionType = jslet.data.createEnumDataset('dsQuestionType', {'1':'界面优化', '2':'界面操作', '3':'系统响应', '4':'数据异常', '5':'其它'});
	
	// 提出人名字下拉框数据集
	var userFldCfg = [{ name: 'userId', type: 'N', length: 11, visible:false},
	                  { name: 'userCode', type: 'S', length: 30},
	                  { name: 'userName', type: 'S', lengtg: 30},
	                  { name: 'tel', type: 'S', lengtg: 30}
    ];
	DataSet.dsUser = jslet.data.createDataset('dsUser', userFldCfg, {keyField: 'userId', codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset:true});
	
	DataSet.init = function(){
		// 租户名称下拉框
		DataSet.dsTenant.queryUrl('/cl-restapi/tenant/query.do');
		// 产品名称下拉框
		DataSet.dsProduct.queryUrl('/cl-restapi/product/findByTenantId.do');
		// 模块名称下拉框
		DataSet.dsTopMenu.queryUrl('/cl-restapi/menu/findTopByProduct.do');
		// 菜单名称下拉框
		DataSet.dsMenu.queryUrl('/cl-restapi/menu/findByProductMenu.do');
		// 提出人名字下拉框
		DataSet.dsUser.queryUrl('/cl-restapi/user/findByTanantId.do');
	} 
	module.exports = DataSet;
});