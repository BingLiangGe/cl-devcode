/**
 * Title: 单据设置
 * Author: wolf.lang
 * Date: 2015-07-08
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");

	// 定义数据集对象
	var DataSet = {};
	
	var fldCfg = [
		{ name: 'tenantId', type: 'N', length: 50, label: '租户ID', displayWidth: 5},
		{ name: 'tenantName', type: 'S', length: 50, label: '租户', displayWidth: 15},
	];
	DataSet.tenantDs = jslet.data.createDataset('tenantDs', fldCfg, {keyField: 'tenantId', codeField: 'tenantId', nameField: 'tenantName', autoRefreshHostDataset:true});
	
	fldCfg = [
		{ name: 'tenantId', type: 'N', length: 50, label: '租户',displayWidth: 20, editControl:{type: "DBAutoComplete","onGetFilterField": "doTenantField"}, lookup: {dataset:"tenantDs"},required:true},
	];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', fldCfg);
	
	fldCfg = [
        { name: 'tenantId', type: 'N', label: '租户ID', displayWidth: 10,visible:false},
		{ name: 'pickupMethodId', type: 'S', label: '收货方式', lookup: {dataset:"dsPickupmethod"},editControl: "DBSelect"},
		{ name: 'prepaidPayMethod', type: 'S', label: '支付方式', lookup: {dataset:"dsPrepaidPayMethod"},editControl: "DBSelect"},
		{ name: 'settlementTypeId', type: 'S', label: '结算类型', lookup: {dataset:"dsSettlementType"},editControl: "DBSelect"},
		{ name: 'shippingMethodId', type: 'S', label: '送货方式', lookup: {dataset:"dsShippingMethod"},editControl: "DBSelect"},
		{ name: 'transportTypeId', type: 'S', label: '运输类型', lookup: {dataset:"dsTransportType"},editControl: "DBSelect"},
		{ name: 'calFeeMode', type: 'S', label: '计费方式', lookup: {dataset:"dsCalFeeMode"},editControl: "DBSelect"},
		{ name: 'goodsTypeId', type: 'S', label: '货物类型', lookup: {dataset:"dsGoodsType"},editControl: "DBSelect"},
		{ name: 'packageTypeId', type: 'S', label: '包装类型', lookup: {dataset:"dsPackageType"},editControl: "DBSelect"},
    ];
  	DataSet.dsFields = jslet.data.createDataset('dsFields', fldCfg);
	  	
	fldCfg = [
	    { name: 'module', type: 'S', label: '功能名称', displayWidth: 10},
	    { name: 'fields', type: 'V', label: '可配字段', subDataset: DataSet.dsFields}
	];
	DataSet.dsModule = jslet.data.createDataset('dsModule', fldCfg);
	
	module.exports = DataSet;
});