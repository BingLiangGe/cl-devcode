define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	var Cache = require("bizcommon").bizcache;//引入缓存包;
	
	var Utils = require('common').utils;
	
	// 定义数据集对象
	var DataSet = {};
	
	// 取得当前财务中心编码
	var _settlementCenter = Utils.getUser().settlementCenter;
	
	//详细
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '详细';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
	            	window.setTimeout(function(){DataSet.showPage(1);}, 1);
	            }
	            var binding = document.createElement("a");
	            binding.innerHTML = '绑定';
	            binding.href = 'javascript:void(0);';
	            binding.onclick=function(){
	            	window.setTimeout(function(){DataSet.showPage(2);}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(binding);
			}
	};

	// 所属运输类型框数据集
	var transportTypeFldCfg =[{ name: 'transportTypeId', type: 'N', length: 11},{ name: 'transportTypeName', type: 'S', length: 30}];
	DataSet.dsTransportType = jslet.data.createDataset('fieldTransportType', transportTypeFldCfg, {keyField: 'transportTypeId', codeField: 'transportTypeId', nameField: 'transportTypeName', autoRefreshHostDataset:true});
	
	//绑定状态下拉框
	DataSet.dsBindOrderState = jslet.data.createEnumDataset('bindOrderState','0:未绑定,1:已绑定');
	
	//运单状态下拉框
	DataSet.dsState = jslet.data.createEnumDataset('state','10:已入库,20:运输中,30:短驳中,40:配送中,50:已签收');
	
	// 查询时间选择数据集
	DataSet.dsTimeType = jslet.data.createEnumDataset('dsTimeType','1:出车时间, 2:返回时间');
	
	// 车辆信息数据集
	var vehicleFldCfg = [{ name: 'vehicleId', type: 'N', length: 10, label: '车辆ID',visible : false},
			            { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号',visible : true},
			            { name: 'branchCode', type: 'S', length: 30, label: '网点编号',visible : false},
				];
	DataSet.dsVehicle = jslet.data.createDataset('dsVehicle', vehicleFldCfg, {keyField: 'vehicleNo',codeField: 'vehicleNo', nameField: 'vehicleNo', autoRefreshHostDataset: true});
	
	Cache.queryData("pub_vehicle").done(function(data){
		if(data){
			DataSet.dsVehicle.dataList(data);
		}
	});	
	//查询条件
	var pickupDispatchFldCfg = [
		{ name: 'dispatchNo', type: 'S', length: 5000, label: '出车编号', displayWidth: 12,editControl:'DBTextArea'},
		//{ name: 'vehicleNo', type: 'S', length: 12,label: '车牌号', editControl:'DBAutoComplete',lookup: {dataset: 'dsVehicle'}},
		{ name: 'vehicle', type: 'S', length: 10,label: '车牌号', lookup: {dataset: 'dsVehicle', returnFieldMap:{vehicleNo: 'vehicleNo'}}},
        { name: 'vehicleNo', type: 'S', length: 10,label: '车牌号', displayWidth: 10},
		{ name: 'bindOrderState', type: 'S', length: 4, label: '绑定状态', displayWidth: 12,lookup: {dataset:"bindOrderState"}, nullText:'全部'},
		{ name: 'queryTimeType', type : 'S',label : ' ',displayWidth : 15,defaultValue:'1', length : 20,lookup:{dataset:"dsTimeType"}, editControl:'DBRadioGroup',required: true},
		{ name: 'departureTime', type: 'D', label: '出车时间',displayFormat:'yyyy-MM-dd hh:mm:ss',length : 19,displayWidth: 12, valueStyle: 1, required: true},
	 	{ name: 'branchCode', type: 'S', length: 50,label: '操作网点', displayWidth: 10,visible:false}
	];
	DataSet.dsCriteria = jslet.data.createDataset('criteria',pickupDispatchFldCfg);
	
	//定义列接货查询的表头属性
	pickupDispatchFldCfg = [
		{ name: 'dispatchId', type: 'N', length: 11, label: '序号', displayWidth: 12,readOnly:true,visible : false},
		{ name: 'dispatchNo', type: 'S', length: 30, label: '出车编号', displayWidth: 8,readOnly:true},
		{ name: 'vehicleSupplier', type: 'S', length: 60,label: '车辆供应商',displayWidth: 15,readOnly:true},
		{ name: 'vehicleNo', type: 'S', length: 10, label: '车牌号', displayWidth: 8,readOnly:true},
		{ name: 'driver', type: 'S', length: 30,label: '司机', displayWidth: 6,readOnly:true},
		{ name: 'driverTel', type: 'S', length: 13, label: '司机电话', displayWidth: 10,readOnly:true},
		{ name: 'departureTime', type: 'D', length: 19, label: '出车时间',displayFormat:'yyyy-MM-dd hh:mm:ss', displayWidth: 12,readOnly:true},
		{ name: 'returnTime', type: 'D', length: 19, label: '返回时间',displayFormat:'yyyy-MM-dd hh:mm:ss', displayWidth: 12,readOnly:true},
		{ name: 'bindOrderState', type: 'N', length: 4, label: '绑定状态',lookup: {dataset:"bindOrderState"}, displayWidth: 6,readOnly:true},
	]; 
	DataSet.dsPickupDispatch = jslet.data.createDataset('pickupdispatch',pickupDispatchFldCfg, {autoRefreshHostDataset : false});
	
	// 带有特殊列表格，如编辑图标等
	childFldCfg = { type: "DBTable", dataset: "pickupdispatch", onlySpecifiedCol: true, rowHeight:28,
			columns: [{cellRender: commandCellRender,width:80,label:'操作'},
			          { field: "dispatchId" },{ field: "dispatchNo" }, { field: "vehicleSupplier" },
			          { field: "vehicleNo" }, { field: "driver" }, { field: "driverTel" }, 
			          { field: "departureTime" }, { field: "returnTime" }, { field: "bindOrderState" }]
	};
	
	//详细信息表头属性
	var wayBillFldCfg = [
        { name: 'wayBillDetailAction',  type: 'S', length: 30, label: '操作', fixedValue: '<span class="tbl-cell-event">详细</span>', displayWidth: 5, readOnly:true, urlExpr: '"javascript:rowDetailAction(\'" +[wayBillNo] + "\')"', urlTarget:'_self',alignment:'center'},
 	   	{ name: 'wayBillNo', type: 'S', length: 30, label: '运单号', displayWidth: 12, editControl:'DBTextArea'},
 	   	{ name: 'state', type: 'N', length: 4,label: '运单状态',lookup: {dataset:"state"},displayWidth: 6},
 	   	{ name: 'goodsName', type: 'S', length: 100, label: '货物', displayWidth: 12},
	   	{ name: 'totalQuantity', type: 'N', length: 11, label: '总件数', displayWidth: 6},
 	   	{ name: 'totalWeight', type: 'N', length: 12, label: '总重量', displayWidth: 6},
 	   	{ name: 'totalVolume', type: 'N', length: 12, label: '总体积', displayWidth: 6},
 	    { name: 'senderCustomer', type: 'S', length: 50,label: '寄件客户', displayWidth: 10},
 	    { name: 'sender', type: 'S', length: 50, label: '寄件联系人', displayWidth: 8},
 	    { name: 'senderTel', type: 'S', length: 30, label: '寄件联系人电话', displayWidth: 10},
 	    { name: 'pickupAddress', type: 'S', length: 200, label: '取件地址', displayWidth: 12},
 	    { name: 'receiverCustomer', type: 'S', length: 50,label: '收件客户', displayWidth: 10},
 	    { name: 'receiver', type: 'S', length: 50, label: '收件联系人', displayWidth: 8},
	   	{ name: 'receiverTel', type: 'S', length: 50, label: '收件人电话', displayWidth: 10},
	   	{ name: 'receiverAddress', type: 'S', length: 200, label: '收件地址', displayWidth: 12},
	   	{ name: 'transportTypeId', type: 'N', length: 11, label: '运输类型', displayWidth: 6, lookup: {dataset: "fieldTransportType"}},
 	    { name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 15}
 	]; 
 	DataSet.dsWayBill = jslet.data.createDataset('wayBill',wayBillFldCfg, {autoRefreshHostDataset : false});
    
 	// 运单明细列
	window.rowDetailAction = function(wayBillNo) {
		DataSet.showDetailPage(wayBillNo, 1);
	};
	
 	module.exports = DataSet;
});