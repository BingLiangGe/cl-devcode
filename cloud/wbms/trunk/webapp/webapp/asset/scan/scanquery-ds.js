define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};
	
	//货主名称下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//包装下拉框
	var packageTypeFldCfg =[{ name: 'packageTypeId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'packageTypeName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsPackageType = jslet.data.createDataset('dsPackageType', packageTypeFldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeName', nameField: 'packageTypeName', autoRefreshHostDataset:true});
	
	//扫描共用查询的数据集
	var scanFldCfg = [
	   { name: 'goodsNo', type: 'S', length: 5000, label: '条码', displayWidth: 10, editControl:'DBTextArea'},
	]; 
	DataSet.dsScan = jslet.data.createDataset('dsScan',scanFldCfg, {autoRefreshHostDataset : false});
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'goodsNo', type: 'S', length: 5000, label: '货物条码', displayWidth: 10, editControl:'DBTextArea'},
	  	{ name: 'orderCode', type: 'S', length: 5000, label: '订单号', displayWidth: 10},
	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	   	{ name: 'operateTime', type: 'D', label: '扫描时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:false,required: true},
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
	
	//定义收货扫描的表头属性
    var preStockInScanFldCfg = [
        { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false},
        { name: 'orderId', type: 'N', length: 11, label: '订单Id',visible:false},
    	{ name: 'goodsNo', type: 'S', length: 50,label: '货物条码', displayWidth: 12,aggraded: true},
	   	{ name: 'orderCode', type: 'S', length: 2000, label: '订单号', displayWidth: 15},
	   	{ name: 'customerId', type: 'N', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
	   	{ name: 'goodsName', type: 'S', length: 50,label: '货物名称', displayWidth: 12},
	   	{ name: 'barCode', type: 'S', length: 50,label: '货号', displayWidth: 6},
	   	{ name: 'properties', type: 'S', length: 50, label: '货物属性', displayWidth: 10},
	   	{ name: 'brand', type: 'S', length: 50,label: '品牌',displayWidth: 10},
	   	{ name: 'packageTypeId', type: 'N', length: 4,label: '包装',displayWidth: 10,lookupSource: "dsPackageType"},
	   	{ name: 'supplierName', type: 'S', length: 30, label: '供应商', displayWidth: 15},
	   	{ name: 'operateTime', type: 'D', label: '扫描时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false,required: true},
	]; 
	DataSet.dsPreStockInScan = jslet.data.createDataset('dsPreStockInScan',preStockInScanFldCfg, {autoRefreshHostDataset : false});
	
	//定义不合格的表头属性
    var ngScanFldCfg = [
        { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false},
        { name: 'orderId', type: 'N', length: 11, label: '订单Id',visible:false},
    	{ name: 'goodsNo', type: 'S', length: 50,label: '货物条码', displayWidth: 12,aggraded: true},
	   	{ name: 'orderCode', type: 'S', length: 2000, label: '订单号', displayWidth: 15},
	   	{ name: 'customerId', type: 'N', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
	   	{ name: 'goodsName', type: 'S', length: 50,label: '货物名称', displayWidth: 12},
	   	{ name: 'barCode', type: 'S', length: 50,label: '货号', displayWidth: 6},
	   	{ name: 'properties', type: 'S', length: 50, label: '货物属性', displayWidth: 10},
	   	{ name: 'brand', type: 'S', length: 50,label: '品牌',displayWidth: 10},
	   	{ name: 'packageTypeId', type: 'N', length: 4,label: '包装',displayWidth: 10,lookupSource: "dsPackageType"},
	   	{ name: 'supplierName', type: 'S', length: 30, label: '供应商', displayWidth: 15},
		{ name: 'issueDesc', type: 'S', length: 50, label: '不合格原因', displayWidth: 15},
	   	{ name: 'operateTime', type: 'D', label: '扫描时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false,required: true},
	]; 
	DataSet.dsNgScan = jslet.data.createDataset('dsNgScan',ngScanFldCfg, {autoRefreshHostDataset : false});
	
	//定义上架扫描的表头属性
    var stockinScanFldCfg = [
        { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false},
        { name: 'orderId', type: 'N', length: 11, label: '订单Id',visible:false},
    	{ name: 'goodsNo', type: 'S', length: 50,label: '货物条码', displayWidth: 12,aggraded: true},
	   	{ name: 'orderCode', type: 'S', length: 2000, label: '订单号', displayWidth: 15},
	   	{ name: 'customerId', type: 'N', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
	   	{ name: 'goodsName', type: 'S', length: 50,label: '货物名称', displayWidth: 12},
	   	{ name: 'barCode', type: 'S', length: 50,label: '货号', displayWidth: 6},
	   	{ name: 'properties', type: 'S', length: 50, label: '货物属性', displayWidth: 10},
	   	{ name: 'brand', type: 'S', length: 50,label: '品牌',displayWidth: 10},
	   	{ name: 'packageTypeId', type: 'N', length: 4,label: '包装',displayWidth: 10,lookupSource: "dsPackageType"},
	   	{ name: 'supplierName', type: 'S', length: 30, label: '供应商', displayWidth: 15},
	   	{ name: 'operateTime', type: 'D', label: '扫描时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false,required: true},
	]; 
	DataSet.dsStockinScan = jslet.data.createDataset('dsStockinScan',stockinScanFldCfg, {autoRefreshHostDataset : false});
	
	//定义拣货扫描的表头属性
    var pickUpScanFldCfg = [
        { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false},
        { name: 'orderId', type: 'N', length: 11, label: '订单Id',visible:false},
    	{ name: 'goodsNo', type: 'S', length: 50,label: '货物条码', displayWidth: 12,aggraded: true},
	   	{ name: 'orderCode', type: 'S', length: 2000, label: '订单号', displayWidth: 15},
	   	{ name: 'customerId', type: 'N', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
	   	{ name: 'goodsName', type: 'S', length: 50,label: '货物名称', displayWidth: 12},
	   	{ name: 'barCode', type: 'S', length: 50,label: '货号', displayWidth: 6},
	   	{ name: 'properties', type: 'S', length: 50, label: '货物属性', displayWidth: 10},
	   	{ name: 'brand', type: 'S', length: 50,label: '品牌',displayWidth: 10},
	   	{ name: 'packageTypeId', type: 'N', length: 4,label: '包装',displayWidth: 10,lookupSource: "dsPackageType"},
	   	{ name: 'supplierName', type: 'S', length: 30, label: '供应商', displayWidth: 15},
	   	{ name: 'operateTime', type: 'D', label: '扫描时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false,required: true},
	]; 
	DataSet.dsPickUpScan = jslet.data.createDataset('dsPickUpScan',pickUpScanFldCfg, {autoRefreshHostDataset : false});
	
	//定义装箱扫描的表头属性
    var packScanFldCfg = [
        { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false},
        { name: 'orderId', type: 'N', length: 11, label: '订单Id',visible:false},
    	{ name: 'goodsNo', type: 'S', length: 2000,label: '货物条码', displayWidth: 12,aggraded: true},
	   	{ name: 'orderCode', type: 'S', length: 50, label: '订单号', displayWidth: 15},
	   	{ name: 'cartonNo', type: 'S', length: 30, label: '装箱编号', displayWidth: 6},
	   	{ name: 'customerId', type: 'N', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
	   	{ name: 'goodsName', type: 'S', length: 50,label: '货物名称', displayWidth: 12},
	   	{ name: 'barCode', type: 'S', length: 50,label: '货号', displayWidth: 6},
	   	{ name: 'properties', type: 'S', length: 50, label: '货物属性', displayWidth: 10},
	   	{ name: 'brand', type: 'S', length: 50,label: '品牌',displayWidth: 10},
	   	{ name: 'packageTypeId', type: 'N', length: 4,label: '包装',displayWidth: 10,lookupSource: "dsPackageType"},
	   	{ name: 'supplierName', type: 'S', length: 30, label: '供应商', displayWidth: 15},
	   	{ name: 'operateTime', type: 'D', label: '扫描时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false,required: true},
	]; 
	DataSet.dsPackScan = jslet.data.createDataset('dsPackScan',packScanFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});