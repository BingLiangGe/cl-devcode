define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	    Cache = require("common").bizcache;//引入缓存包
	
	// 取得当前财务中心编码
	var _settlementCenter = sessionStorage.settlementCenter;
	
	// 定义数据集对象
	var DataSet = {};
	
	// 计费方式下拉框数据集
	var weighingMethodFldCfg =[{ name: 'weighingMethodId', type: 'N', length: 11},{ name: 'weighingMethodName', type: 'S', length: 60}];
	DataSet.dsWeighingMethod = jslet.data.createDataset('dsWeighingMethod', weighingMethodFldCfg, {keyField: 'weighingMethodId', codeField: 'weighingMethodId', nameField: 'weighingMethodName', autoRefreshHostDataset:true});
	Cache.queryData("pub_weighingmethod").done(
	function(data){
		DataSet.dsWeighingMethod.dataList(data);
	});
	
	// 车辆供应商数据集
	var vehicleSupplierFldCfg =[{ name: 'supplierId', type: 'N', length: 12, label: '供应商ID',visible : false},
	                            { name: 'supplierCode', type: 'S', length: 5, label: '编号',visible : false},
	                            { name: 'branchCode', type: 'S', length: 30, label: '网点编号',visible : false},
					            { name: 'supplierName', type: 'S', length: 15, label: '供应商名称'}];
	DataSet.dsVehicleSupplier = jslet.data.createDataset('dsVehicleSupplier',vehicleSupplierFldCfg, {keyField: 'supplierId',codeField: 'supplierCode', nameField: 'supplierName', autoRefreshHostDataset: true});
	Cache.queryData("pub_vehiclesupplier").done(
	function(data){
		DataSet.dsVehicleSupplier.dataList(data);
		if(data) {
			DataSet.dsVehicleSupplier.fixedFilter('([branchCode]=="' + _settlementCenter + '")');								
			DataSet.dsVehicleSupplier.filtered(true);
		}
	});
	
	// 车辆信息数据集
	var vehicleFldCfg = [{ name: 'vehicleId', type: 'N', length: 10, label: '车辆ID',visible : false},
			             { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号',visible : true},
			             { name: 'branchCode', type: 'S', length: 30, label: '网点编号',visible : false},
			             { name: 'supplierId', type: 'N', length: 12, label: '供应商编号',visible : false,lookup: {dataset: 'dsVehicleSupplier'}}];
	DataSet.dsVehicle = jslet.data.createDataset('dsVehicle', vehicleFldCfg, {keyField: 'vehicleNo',codeField: 'vehicleNo', nameField: 'vehicleNo', autoRefreshHostDataset: true});
	Cache.queryData("pub_vehicle").done(
	function(data){
		DataSet.dsVehicle.dataList(data);
		if(data) {
			DataSet.dsVehicle.fixedFilter('([branchCode]=="' + _settlementCenter + '")');								
			DataSet.dsVehicle.filtered(true);
		}
	});
	
	// 派车费用子数据集
	var pickupDispatchFeeFldCfg =[{ name: 'feeId', type: 'N', displayWidth: 10, length: 11, label: '费用ID', visible : false},
	                              { name: 'feeName', type: 'S', displayWidth: 10, length: 30, label: '费用名称', readOnly:true},
	                              { name: 'amount', type: 'N', displayWidth: 10, scale:2, length: 10, label: '费用金额', aggraded:true},
	                              { name: 'stage', type: 'N', length: 11, label: '环节',visible : false}
	];
	DataSet.dsPickupDispatchFee = jslet.data.createDataset('dsPickupDispatchFee', pickupDispatchFeeFldCfg, {keyField: 'feeId', codeField: 'feeId', nameField: 'feeName', autoRefreshHostDataset:true});
	Cache.queryData("pub_fee").done(
	function(data){
		if(data) {
			var records = [];
			for(var i in data) {
				if(data[i].stage == 2 &&　data[i].isEnabled == 1) {
					records.push(data[i]);
				}
			}
			DataSet.dsPickupDispatchFee.dataList(records);
		}
	});
	
	// 派车主数据集
	var pickupDispatchFldCfg =[{ name: 'dispatchNo', type: 'S', length: 30, displayWidth: 10, label: '出车编号', required: true,readOnly: true},
		                       { name: 'vehicleSupplierId', type: 'N', length: 11, displayWidth: 10, label: '车辆供应商', lookup: {dataset: 'dsVehicleSupplier', returnFieldMap:{vehicleSupplierId:'supplierId', vehicleSupplier: 'supplierName'}}},
		                       { name: 'vehicleSupplier', type: 'S', length: 60, label: '供应商名称', required: true},
		                       { name: 'vehicle', type: 'S', length: 10,label: '车牌号', lookup: {dataset: 'dsVehicle', returnFieldMap:{vehicleNo: 'vehicleNo',vehicleSupplierId:'supplierId',vehicleSupplier:'supplierId.supplierName'}}},
		                       { name: 'vehicleNo', type: 'S', length: 10,label: '车牌号', displayWidth: 10, required: true},
		                       { name: 'driver', type: 'S', length: 30, label: '司机'},
		                       { name: 'driverTel', type: 'S', length: 13, label: '司机电话', regularExpr:/^((0\d{2,3}\-?\d{7,8})|(13[0-9]|15[0|3|6|7|8|9]|18[8|9])\d{8})$/, regularMessage:'电话号码格式不正确'},
		                       { name: 'departureTime', type: 'D', label: '出车时间', displayFormat : 'yyyy-MM-dd hh:mm:ss', length: 19 , required: true},
		                       { name: 'returnTime', type: 'D', label: '返回时间', displayFormat : 'yyyy-MM-dd hh:mm:ss', length: 19, required: true},
		                       { name: 'pickupAddress', type: 'S', length: 200, label: '接货地址'},
		                       { name: 'calFeeMode', type: 'N', length: 11, label: '计费方式', lookup: {dataset:"dsWeighingMethod"}, required: true},
		                       { name: 'remark', type: 'S', length: 200, label: '备注'},
		                       { name: 'dsPickupDispatchFee', type: 'V', label: '费用列表', subDataset:DataSet.dsPickupDispatchFee, visible : false}
	];
	DataSet.dsPickupDispatch = jslet.data.createDataset('dsPickupDispatch', pickupDispatchFldCfg, {keyField: 'dispatchNo', codeField: 'dispatchNo', nameField: 'dispatchNo', autoRefreshHostDataset:true});
	
	module.exports = DataSet;
});