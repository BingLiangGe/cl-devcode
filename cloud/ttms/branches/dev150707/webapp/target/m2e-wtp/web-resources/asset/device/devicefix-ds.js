define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	var Cache = require("bizcommon").bizcache;//引入缓存包
	
	// 定义数据集对象
	var DataSet = {};
	var Synchronizer = require("common").synchronizer;
	DataSet.synchronizer = new Synchronizer(2);
	
	// 数据类型下拉框数据集
	var fixStatus = jslet.data.createEnumDataset('fixStatus','0:已登记,1:维修中,2:已返厂,3:已修复,4:已返还,5:报废');
	
	//所属机构
	var tenantFldCfg =[{ name: 'tenantCode', type: 'S', length: 30, displayWidth:10},{ name: 'tenantName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsTenant = jslet.data.createDataset('dsTenant', tenantFldCfg, {keyField: 'tenantCode', codeField: 'tenantName', nameField: 'tenantName', autoRefreshHostDataset:true});
	function getTenantData(){
		//所属机构数据集   
		var queryUrl = '/cl-restapi/tenant/query.do';
		DataSet.dsTenant.queryUrl(queryUrl);
		DataSet.dsTenant.query();
		DataSet.synchronizer.endTask();
	}
	getTenantData();
	
	//所属网点
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 30, displayWidth:10},{ name: 'branchName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	//所属网点
	Cache.queryData('pub_branch').done(function(data){
		DataSet.dsBranch.dataList(data);
		DataSet.synchronizer.endTask();
	});
	
	//查询条件
	var devicefixFldCfg = [
	    { name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false},
		{ name: 'deviceNo', type: 'S', length: 60, label: 'PDA编号', displayWidth: 10},
 	   	{ name: 'siteCode', type: 'S', length: 14, label: '所属网点', displayWidth: 10,lookupSource: "dsBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
 	   	{ name: 'fixStatus', type: 'N', length: 4, lookup: {dataset:"fixStatus"},nullText:'(空)',label: '维修状态', displayWidth: 12},
 	   	{ name: 'fixedDate', type: 'D', label: '登记日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,valueStyle: 1},
	];
	DataSet.dsCriteria = jslet.data.createDataset('criteria',devicefixFldCfg)
	
	//列的表头属性 
	devicefixFldCfg = [
    	{ name: 'deviceSerialNo', type: 'N', length: 11,label: '设备号',displayWidth: 10,visible : false}, 
    	{ name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false},
    	{ name: 'deviceNo', type: 'S', length: 60,label: 'PDA编号',displayWidth: 12,required: true},
    	{ name: 'siteCode', type: 'S', length: 14, label: '所属网点', displayWidth: 10,lookupSource: "dsBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
    	{ name: 'faultInfo', type: 'S', length: 200,label: '故障信息',displayWidth: 15},
 	   	{ name: 'fixStatus', type: 'N', length: 4, lookup: {dataset:"fixStatus"},nullText:'(空)',label: '维修状态', displayWidth: 12},
 	   	{ name: 'fixedDate', type: 'D', label: '登记日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,defaultValue: new Date(),length : 19,displayWidth: 11},
		{ name: 'userCode', type: 'S', length: 14, label: '所属机构', displayWidth: 10, lookupSource: "dsTenant",editControl: {"type": "DBAutoComplete"},visible : false,readOnly:true}
 	]; 
	DataSet.dsDevicefix = jslet.data.createDataset('devicefix',devicefixFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});