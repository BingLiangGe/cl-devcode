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
	
	//领用人
	var staffFldCfg =[{ name: 'staffCode', type: 'S', length: 30, displayWidth:10},{ name: 'staffName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsStaff = jslet.data.createDataset('dsStaff', staffFldCfg, {keyField: 'staffCode', codeField: 'staffName', nameField: 'staffName', autoRefreshHostDataset:true});
	//领用人数据集   
	Cache.queryData('pub_staff').done(function(data){
		if(data){
			DataSet.dsStaff.dataList(data);
			DataSet.synchronizer.endTask();
		}
	});
	
	//所属网点
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 30, displayWidth:10},{ name: 'branchName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	//所属网点
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
			DataSet.synchronizer.endTask();
		}
	});
	
	//查询条件
	var devicegetFldCfg = [
	    { name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false},
		{ name: 'deviceNo', type: 'S', length: 60, label: 'PDA编号', displayWidth: 10},
		{ name: 'userCode', type: 'S', length: 14, label: '领用人', displayWidth: 10,lookupSource: "dsStaff",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetStaffFilterField"}},
 	   	{ name: 'status', type: 'N', length: 4, lookup: {dataset:"status"},nullText:'(空)',label: '设备状态', displayWidth: 12},
 	   	{ name: 'siteCode', type: 'S', length: 14, label: '所属网点', displayWidth: 10,lookupSource: "dsBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
 	   	{ name: 'purchesDate', type: 'D', label: '购买日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,valueStyle: 1},
 		{ name: 'getDate', type: 'D', label: '领用日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,valueStyle: 1}
	];
	DataSet.dsCriteria = jslet.data.createDataset('criteria',devicegetFldCfg)
	
	//列的表头属性 
	devicegetFldCfg = [
    	{ name: 'deviceSerialNo', type: 'N', length: 11,label: '设备号',displayWidth: 10,visible : false}, 
    	{ name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false},
    	{ name: 'deviceNo', type: 'S', length: 60,label: 'PDA编号',displayWidth: 12,required: true},
		{ name: 'userCode', type: 'S', length: 14, label: '领用人', displayWidth: 10, lookupSource: "dsStaff",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetStaffFilterField"}},
		{ name: 'siteCode', type: 'S', length: 14, label: '所属网点', displayWidth: 10,lookupSource: "dsBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
 	   	{ name: 'status', type: 'N', length: 4, lookup: {dataset:"status"},nullText:'(空)',label: '设备状态', displayWidth: 6},
 	   	{ name: 'purchesDate', type: 'D', label: '购买日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 11},
 		{ name: 'getDate', type: 'D', label: '领用日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 11},
 		{ name: 'returnDate', type: 'D', label: '归还日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 11}
 	]; 
	DataSet.dsDeviceget = jslet.data.createDataset('deviceget',devicegetFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});