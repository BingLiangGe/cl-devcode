/**
 * Title: user 
 * Author: Terry.Zhong 
 * Date: 2015-04-15
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
	    Utils = require('common').utils,
	    Cache = require("bizcommon").bizcache;//引入缓存包
	var BizCommonUtils = require('bizcommon').bizutils;
	
	// 定义数据集对象
	var DataSet = {};
	
	// 租户名称模块下拉框数据集
	var tenantFldCfg =[{ name: 'tenantId', type: 'N', length: 11, visible:false},
	                   { name: 'tenantCode', type: 'S', length: 50, label: '租户编码', displayWidth: 5},
	                   { name: 'tenantName', type: 'S', length: 30}
    ];
	DataSet.dsTenant = jslet.data.createDataset('dsTenant', tenantFldCfg, {keyField: 'tenantId', codeField: 'tenantCode', nameField: 'tenantName', autoRefreshHostDataset:true});
	
	//当前租户下用户数据集
	var userFldCfg = [{ name: 'userId', type: 'N', length: 11, label: '用户ID', displayWidth: 10, visible: false},
	                  { name: 'userCode', type: 'S', length: 30, label: '用户账号', displayWidth: 10},
	                  { name: 'userName', type: 'S', length: 30, label: '用户姓名', displayWidth: 10}
	];
	DataSet.dsUser = jslet.data.createDataset('dsUser', userFldCfg, {keyField: 'userId', codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset: true});
	
	//定义列的表头属性
	var resetUserFldCfg = [
	   { name: 'tenantId', type: 'N', length: 30, label: '租户', displayWidth: 10, required:true, lookup:'dsTenant'},
	   { name: 'userId', type: 'N', length: 30, label: '用户姓名', displayWidth: 10, required: true, lookup:'dsUser'},
	   { name: 'userCode', type: 'S', length: 30, label: '用户账号', displayWidth: 10, readOnly: true},
	   { name: 'password', type: 'S', length: 30, label: '用户密码', displayWidth: 10, readOnly: true}
	];
	DataSet.dsResetUserPwd = jslet.data.createDataset('dsResetUserPwd', resetUserFldCfg);
	
	module.exports = DataSet;
});