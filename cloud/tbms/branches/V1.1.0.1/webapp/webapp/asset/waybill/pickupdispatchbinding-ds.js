define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	    Cache = require("bizcommon").bizcache;//引入缓存包
	
	var Utils = require('common').utils;
	
	// 取得当前财务中心编码
	var _settlementCenter = Utils.getUser().settlementCenter;
	
	// 定义数据集对象
	var DataSet = {};
	
	// 计费方式下拉框数据集
	var weighingMethodFldCfg =[{ name: 'weighingMethodId', type: 'N', length: 11},{ name: 'weighingMethodName', type: 'S', length: 60}];
	DataSet.dsWeighingMethod = jslet.data.createDataset('dsWeighingMethod', weighingMethodFldCfg, {keyField: 'weighingMethodId', codeField: 'weighingMethodId', nameField: 'weighingMethodName', autoRefreshHostDataset:true});
	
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
	                              { name: 'amount', type: 'N', displayWidth: 10, length: 10, scale:2, label: '费用金额', aggraded:true},
	                              { name: 'stage', type: 'N', length: 11, label: '环节',visible : false}
	];
	DataSet.dsPickupDispatchFee = jslet.data.createDataset('dsPickupDispatchFee', pickupDispatchFeeFldCfg, {keyField: 'feeId', codeField: 'feeId', nameField: 'feeName', autoRefreshHostDataset:true});
	
	// 派车主数据集
	var pickupDispatchFldCfg =[{ name: 'dispatchId', type: 'N', length: 11, displayWidth: 10, label: '出车ID', visible : false},
	                           { name: 'dispatchNo', type: 'S', length: 30, displayWidth: 10, label: '出车编号', required: true},
	                           { name: 'truckNo', type: 'S', length: 60, displayWidth: 10, label: '车辆编号'},
		                       { name: 'vehicleSupplierId', type: 'N', length: 11, displayWidth: 10, label: '车辆供应商', lookup: {dataset: 'dsVehicleSupplier', returnFieldMap:{vehicleSupplierId:'supplierId', vehicleSupplier: 'supplierName'}}},
		                       { name: 'vehicleSupplier', type: 'S', length: 60, label: '供应商名称', required: true},
		                       { name: 'vehicle', type: 'S', length: 12,label: '车牌号', lookup: {dataset: 'dsVehicle', returnFieldMap:{vehicleNo: 'vehicleNo',vehicleSupplierId:'supplierId',vehicleSupplier:'supplierId.supplierName'}}},
		                       { name: 'vehicleNo', type: 'S', length: 12,label: '车牌号', displayWidth: 10, required: true},
		                       { name: 'driver', type: 'S', length: 30, label: '司机'},
		                       { name: 'driverTel', type: 'S', length: 13, label: '司机电话'},
		                       { name: 'departureTime', type: 'D', label: '出车时间', displayFormat : 'yyyy-MM-dd hh:mm:ss', length : 19 , required: true},
		                       { name: 'returnTime', type: 'D', label: '返回时间', displayFormat : 'yyyy-MM-dd hh:mm:ss', length : 19 , required: true},
		                       { name: 'pickupAddress', type: 'S', length: 200, label: '接货地址'},
		                       { name: 'calFeeMode', type: 'N', length: 11, label: '计费方式', lookup: {dataset:"dsWeighingMethod"}, required: true},
		                       { name: 'remark', type: 'S', length: 200, label: '备注'},
		                       { name: 'dsPickupDispatchFee', type: 'V', label: '费用列表', subDataset:DataSet.dsPickupDispatchFee, visible : false}
	];
	DataSet.dsPickupDispatch = jslet.data.createDataset('dsPickupDispatch', pickupDispatchFldCfg, {keyField: 'dispatchNo', codeField: 'dispatchNo', nameField: 'dispatchNo', autoRefreshHostDataset:true});
	
	// 运单数据集
	var waybillFldCfg =[{ name: 'wayBillDetailAction',  type: 'S', length: 30, label: '操作', fixedValue: '<span class="tbl-cell-event">详细</span>', displayWidth: 5, readOnly:true, urlExpr: '"javascript:rowDetailAction(\'" +[wayBillNo] + "\')"', urlTarget:'_self',alignment:'center'},
	                    { name: 'wayBillNo', type: 'S', length: 30, displayWidth: 10, label: '运单号'},
	                    { name: 'senderCustomer', type: 'S', length: 60, displayWidth: 10, label: '客户名称'},
	                    { name: 'sender', type: 'S', length: 30, displayWidth: 10, label: '寄件联系人'},
	                    { name: 'senderTel', type: 'S', length: 13, displayWidth: 10, label: '寄件联系人电话'},
	                    { name: 'pickupAddress', type: 'S', length: 200, displayWidth: 10, label: '取件地址'},
	                    { name: 'createTime', type: 'D', length: 20, displayWidth: 11, label: '下单时间', displayFormat : 'yyyy-MM-dd hh:mm:ss'},
	                    { name: 'goodsName', type: 'S', length: 500, displayWidth: 10, label: '货物'},
	                    { name: 'totalQuantity', type: 'N', length: 30, displayWidth: 10, label: '总件数',aggraded: true},
	                    { name: 'totalWeight', type: 'N', length: 30, displayWidth: 10, label: '总重量(Kg)',aggraded: true},
	                    { name: 'totalVolume', type: 'N', length: 30, displayWidth: 10, label: '总体积(M3)',aggraded: true}
	];
	DataSet.dsWayBill = jslet.data.createDataset('dsWayBill', waybillFldCfg, {keyField: 'wayBillNo', codeField: 'wayBillNo', nameField: 'wayBillNo', autoRefreshHostDataset:true});
	
	// 明细列
	window.rowDetailAction = function(wayBillNo) {
		DataSet.showPage(wayBillNo);
	};
	
	// 数据集
	var dapFldCfg =[
	    { name: 'deliveryNo', type: 'S', length: 30, displayWidth: 10, label: '出车编号', required: true},		                      
	];
	DataSet.dsDispatchNo = jslet.data.createDataset('dsDispatchNo', dapFldCfg);
	
    var dispatchcriteriaFldCfg = [	                      	                     
	               	      { name: 'deliveryNo', type: 'S', length: 30, displayWidth: 10, label: '出车编号', required: true},
	               	      { name: 'confirmType', type: 'N', length: 30, displayWidth: 10, label: '类型', required: true},
	               	   	  ]
	DataSet.dsdispatchCriteria = jslet.data.createDataset('dsdispatchCriteria', dispatchcriteriaFldCfg, {autoRefreshHostDataset : false});
	
	
	module.exports = DataSet;
});