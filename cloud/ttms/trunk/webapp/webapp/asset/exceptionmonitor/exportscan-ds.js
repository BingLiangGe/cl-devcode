define(function(require,exports,module){
	
	// 引入jslet包
	var jslet = require('jslet-ui'),
	Cache=require("bizcommon").bizcache,
	DataSet = {};
	
	// 基础资料信息 - 员工信息
	var fldCfg =[
	        { name: 'staffCode', label: '员工编号', type: 'S', displayWidth: 10, length: 30},
            { name: 'staffName', label: '员工名称', type: 'S', displayWidth: 10, length: 30},
	];
	DataSet.staffDs = jslet.data.createDataset('staffDs', fldCfg, {keyField: 'staffCode', codeField: 'staffCode', nameField: 'staffName', autoRefreshHostDataset:true});
	Cache.queryData("pub_staff").done(function(data){
    	if(data){
    		DataSet.staffDs.dataList(data);
    	}
    });
	
	fldCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 30},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 30}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    	}
    });
		
	DataSet.dsScanType = jslet.data.createEnumDataset('dsScanType1','00:签收,02:接货,03:收货,04:卸车,05:装车,06:送货,07：自提,08:问题件,09:库存件,10:回单收件,11:回单发件,12:回单返还');
	//定义列的表头属性
	var exportscanFldCfg=[
		{ name: 'orderNo', type: 'N', length: 10, label: '单号'},
		{ name: 'scanType', type: 'S', length: 10, label: '扫描类型', lookup: {dataset:"dsScanType1"}},
		{ name: 'snNumber', type: 'S', length: 10, label: 'PDA编号'},
		{ name: 'userName', type: 'S', length: 10, label: '扫描用户', lookup: {dataset:"staffDs"}},
		{ name: 'siteName', type: 'S', length: 15, label: '扫描站点', lookup: {dataset:"branchDs"}},
		{ name: 'dateTime', type: 'D', length: 19, label: '扫描时间', displayFormat : 'yyyy-MM-dd hh:mm:ss'},
		{ name: 'comments', type: 'S', length: 10, label: '错误信息',visible : false},
		{ name: 'businessType', type: 'S', length: 10, label: '业务类型',visible : false},
		{ name: 'tenantId', type: 'N', length: 10, label: '租户Id',visible : false},
		{ name: 'branchCode', type: 'S', length: 10, label: '网点编号',visible : false}
		]
	DataSet.dsExportScan = jslet.data.createDataset('exportscan',exportscanFldCfg);
	module.exports = DataSet;
})