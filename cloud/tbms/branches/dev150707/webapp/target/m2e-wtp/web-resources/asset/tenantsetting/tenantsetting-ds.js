define(function(require,exports,module){
	
	var jslet = require("jslet-ui"),
	Cache=require("bizcommon").bizcache,
	DataSet = {};
	
	fldCfg = [
		{ name: 'tenantId', type: 'N', length: 50, label: '租户ID', displayWidth: 5,visible:false},
		{ name: 'tenantCode', type: 'S', length: 50, label: '租户编码', displayWidth: 5},
		{ name: 'tenantName', type: 'S', length: 50, label: '租户', displayWidth: 15},
	];
	DataSet.tenantDs = jslet.data.createDataset('tenantDs', fldCfg, {keyField: 'tenantId', codeField: 'tenantCode', nameField: 'tenantName', autoRefreshHostDataset:true});
	
	// 主单作为子单
	DataSet.asChildBillDs = jslet.data.createEnumDataset('asChildBillDs', {'1':'是','0':'否'});
	
	// 子单扫描设置 0- 无需扫描子单；1-需扫描子单     
	DataSet.scanChildBillTypeDs = jslet.data.createEnumDataset('scanChildBillTypeDs', {'0':'无需扫描子单','1':'需扫描子单 '});
	
	// 先到车确认 0- 不需要； 1- 需要
	DataSet.goodsArrivalTypeDs = jslet.data.createEnumDataset('goodsArrivalTypeDs', {'0':'不需要','1':'需要 '});
	
	// 设备管理状态 1启用 0禁用  
	DataSet.manageDeviceDs = jslet.data.createEnumDataset('manageDeviceDs', {'1':'启用','0':'禁用 '});
	
	fldCfg = [
        { name: 'tenantId', type: 'N', length: 10, label: '租户', displayWidth: 10, lookup: {dataset:"tenantDs"}, required:true},
  		{ name: 'asChildBill', type: 'N', length: 3, label: '主单作为子单', displayWidth: 8, lookup: {dataset:"asChildBillDs"}, required:true},
  		{ name: 'scanChildBillType',   type: 'N', length: 3, label: '子单扫描设置', displayWidth: 10, lookup: {dataset:"scanChildBillTypeDs"}, required:true},
  		{ name: 'goodsArrivalType',   type: 'N', length: 3, label: '先到车确认', displayWidth: 10, lookup: {dataset:"goodsArrivalTypeDs"}, required:true},
  		{ name: 'ruleVersion',   type: 'N', length: 3, label: '运单规则版本号', displayWidth: 8},
  		{ name: 'expressTraceUrl',   type: 'S', length: 200, label: '快件跟踪地址', displayWidth: 15},
  		{ name: 'manageDevice',  type: 'N', length: 3, label: '设备管理状态', displayWidth: 10, lookup: {dataset:"manageDeviceDs"}},
  		{ name: 'interfaceType', type: 'S', length: 3, label: '接口类型', displayWidth: 8},
  		{ name: 'appVersion', type: 'N', length: 3, label: 'App版本信息', displayWidth: 8, visible:false},
  		{ name: 'appLink', type: 'S', length: 200, label: 'App升级地址', displayWidth: 15, visible:false}
  	];
	
	DataSet.tenantsettingDs = jslet.data.createDataset('tenantsettingDs', fldCfg, {keyField: 'tenantId', codeField: 'tenantId', nameField: 'tenantId', autoRefreshHostDataset:true});
	
	module.exports = DataSet;
});