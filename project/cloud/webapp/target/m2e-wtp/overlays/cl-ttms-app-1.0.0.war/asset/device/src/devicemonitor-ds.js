define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};
	
	// 数据类型下拉框数据集
	var fixStatus = jslet.data.createEnumDataset('fixStatus','0:已登记,1:维修中,2:已返厂,3:已修复,4:已返还,5:报废');
	
	//所属网点
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 30, displayWidth:10},{ name: 'branchName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	
	//查询条件
	var devicefixFldCfg = [
	    { name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false},
		{ name: 'deviceNo', type: 'S', length: 60, label: 'PDA编号', displayWidth: 10},
 	   	{ name: 'siteCode', type: 'S', length: 14, label: '所属网点', displayWidth: 10,lookupSource: "dsBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
 	   	{ name: 'fixStatus', type: 'N', length: 4, lookup: {dataset:"fixStatus"},nullText:'(空)',label: '维修状态', displayWidth: 12},
	];
	DataSet.dsCriteria = jslet.data.createDataset('criteria',devicefixFldCfg)
	
	//列的表头属性 
	devicefixFldCfg = [
    	{ name: 'deviceSerialNo', type: 'N', length: 11,label: '设备号',displayWidth: 10,visible : false}, 
    	{ name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false},
    	{ name: 'tenantName', type: 'S', length: 14, label: '所属机构', displayWidth: 10},
    	{ name: 'siteCode', type: 'S', length: 14, label: '所属网点', displayWidth: 10,lookupSource: "dsBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
    	{ name: 'normalUseNum',type : 'I',length : 8,alignment : 'right',label : '正常使用',urlExpr : '"javascript:openDeviceDetail(\'"+[tenantId] + "\',\'"+[siteCode] + "\',\'-1\',\'\',\'"+[tenantName] + "\')"',urlTarget : '_self'},
    	{ name: 'repairingGroup',label : '维修中',type : 'G',children : [ 
    	        { name : 'registeredNum',type : 'I',length : 5,alignment : 'right',label : '已登记',urlExpr : '"javascript:openDeviceDetail(\'"+[tenantId] + "\',\'"+[siteCode] + "\',\'\',\'0\',\'"+[tenantName] + "\')"',urlTarget : '_self'}, 
    	        { name : 'repairingNum',type : 'I',length : 5,alignment : 'right',label : '维修中',urlExpr : '"javascript:openDeviceDetail(\'"+[tenantId] + "\',\'"+[siteCode] + "\',\'\',\'1\',\'"+[tenantName] + "\')"',urlTarget : '_self'}, 
    	        { name : 'retrofitNum',type : 'I',length : 5,alignment : 'right',label : '已返厂',urlExpr : '"javascript:openDeviceDetail(\'"+[tenantId] + "\',\'"+[siteCode] + "\',\'\',\'2\',\'"+[tenantName] + "\')"',urlTarget : '_self'}, 
    	        { name : 'recoveredNum',type : 'I',length : 5,alignment : 'right',label : '已修复',urlExpr : '"javascript:openDeviceDetail(\'"+[tenantId] + "\',\'"+[siteCode] + "\',\'\',\'3\',\'"+[tenantName] + "\')"',urlTarget : '_self'},
    	        { name : 'scrapNum',type : 'I',length : 5,alignment : 'right',label : '报废',urlExpr : '"javascript:openDeviceDetail(\'"+[tenantId] + "\',\'"+[siteCode] + "\',\'\',\'5\',\'"+[tenantName] + "\')"',urlTarget : '_self'} ]
		},
		{ name : 'deviceCount',type : 'I',length : 8,alignment : 'right',label : '合计',urlExpr : '"javascript:openDeviceDetail(\'"+[tenantId] + "\',\'"+[siteCode] + "\',\'\',\'\',\'"+[tenantName] + "\')"',urlTarget : '_self'} 
 	]; 
	DataSet.dsDeviceMonitor = jslet.data.createDataset('devicemonitor',devicefixFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});