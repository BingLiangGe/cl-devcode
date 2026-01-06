define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};
	var Cache = require("bizcommon").bizcache;//引入缓存包
	var Synchronizer = require("common").synchronizer;
	DataSet.synchronizer = new Synchronizer(2);
	
	// 数据类型下拉框数据集
	DataSet.dsState = jslet.data.createEnumDataset('status','0:购买,1:借用,2:测试,3:归还,4:作废');
	
	//所属机构
	var tenantFldCfg =[
       { name: 'tenantCode', type: 'S', length: 30, displayWidth:10},
       { name: 'tenantName', type: 'S', length: 30, displayWidth:10},
       { name: 'tenantId', type: 'N', length: 30, displayWidth:10,visible:false}
	];
	DataSet.dsTenant = jslet.data.createDataset('dsTenant', tenantFldCfg, 
			{keyField: 'tenantId', codeField: 'tenantName', nameField: 'tenantName', autoRefreshHostDataset:true});
	
	//所属机构数据集   
	function gettenantData(){
		var queryUrl = '/cl-restapi/tenant/query.do';
		DataSet.dsTenant.queryUrl(queryUrl);
		DataSet.dsTenant.query();
		DataSet.synchronizer.endTask();
	}
	
	gettenantData();
	
	
	//所属网点
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 30, displayWidth:10},{ name: 'branchName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	//拉取缓存数据
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
			DataSet.synchronizer.endTask();
		}
	});
	
	//获取租户ID
	var tenantIdFldCfg =[{ name: 'tenantId', type: 'N', length: 30, displayWidth:10}];
	DataSet.dsTenantId = jslet.data.createDataset('dsTenantId', tenantIdFldCfg);

	
	//查询条件
	var deviceFldCfg = [
		{ name: 'deviceNo', type: 'S', length: 60, label: 'PDA编号', displayWidth: 10},
		{ name: 'tenantId', type: 'N', length: 14, label: '所属机构', displayWidth: 10, lookupSource: "dsTenant",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetUserCodeFilterField"}},
 	   	{ name: 'status', type: 'N', length: 4, lookup: {dataset:"status"},nullText:'(空)',label: '设备状态', displayWidth: 12},
 	   	{ name: 'siteCode', type: 'S', length: 14, label: '所属网点', displayWidth: 10,lookupSource: "dsBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
 	   	{ name: 'purchesDate', type: 'D', label: '购买日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,valueStyle: 1},
 		{ name: 'getDate', type: 'D', label: '发生日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,valueStyle: 1}
	];
	DataSet.dsCriteria = jslet.data.createDataset('criteria',deviceFldCfg)
	
	//列的表头属性 
	deviceFldCfg = [
    	{ name: 'deviceSerialNo', type: 'N', length: 11,label: '设备号',displayWidth: 10,visible : false}, 
    	{ name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false},
    	{ name: 'deviceNo', type: 'S', length: 60,label: 'PDA编号',displayWidth: 12,required: true,regularExpr:/^([A-Z0-9a-z]){1,19}(,{1}([A-Z0-9a-z]){1,19}){0,2}$/, regularMessage:'每个PDA编号最大长度为19，由数字和英文字母组成;PDA编号之间用英文逗号分隔，最多三个pda编号'},
		{ name: 'tenantId', type: 'N', length: 14, label: '所属机构', displayWidth: 10, lookupSource: "dsTenant",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetUserCodeFilterField"},required: true},
 	   	{ name: 'status', type: 'N', length: 4, lookup: {dataset:"status"},nullText:'(空)',label: '设备状态', displayWidth: 6},
 	   	{ name: 'assetsId', type: 'S', length: 12,label: '设备型号', displayWidth: 12},
 	   	{ name: 'siteCode', type: 'S', length: 14, label: '所属网点', displayWidth: 10,lookupSource: "dsBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
 	   	{ name: 'purchesDate', type: 'D', label: '购买日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 11},
 		{ name: 'getDate', type: 'D', label: '发生日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 11},
 		{ name: 'returnDate', type: 'D', label: '归还日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 11}
 	]; 
	DataSet.dsDevice = jslet.data.createDataset('device',deviceFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});