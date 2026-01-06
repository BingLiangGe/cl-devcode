/*
 * Title: 转同行运单信息ds 
 * Author: summer.wu 
 * Date: 2015-01-29
 */

define(function(require,exports,module){
	
	var $ = require("$"),
	    Cache = require("common").bizcache,
	    jslet = require("jslet-ui"),
	    Bizutils = require("bizutils"),
	    Utils = require("common").utils;
	
	var DataSet = {},
		tabFldCfg = [],
	    data = [];
	
	var branchCode = sessionStorage.getItem('branchCode');
	
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		var currentBranch;
    		$.each(data, function(key, value){
    			if(value.branchCode === branchCode){
    				currentBranch = value;
    			}
    		}) 
    		//1. 获取用户所在中心网点
    		var centerBranch = Bizutils.recursionQueryCenterBranch(data, currentBranch);
    		
    		findCenterdsVehiclesSupplier(centerBranch.branchCode);
    		
    		findCenterdsVehicles(centerBranch.branchCode);
    	}
	});
	
	//供应商
	tabFldCfg = [
	            { name: 'supplierId ', type: 'N', length: 12, label: '供应商ID',visible : false},
	            { name: 'tenantId ', type: 'S', length: 12, label: '租户ID',visible : false},
	            { name: 'branchCode ', type: 'S', length: 12, label: '网点编号',visible : false},
	            { name: 'supplierCode ', type: 'S', length: 5, label: '编号',visible : true},
	            { name: 'supplierName ', type: 'S', length: 60, label: '供应商名称',visible : true},
	            { name: 'tel', type: 'S', length: 60, label: '联系电话',visible : false},
	            { name: 'chief ', type: 'S', length: 12, label: '联系人',visible : false}
	];
	
	DataSet.dsVehiclesSupplier = jslet.data.createDataset('vehiclesupplierDs',tabFldCfg, 
			{keyField: 'supplierId',codeField: 'supplierName', nameField: 'supplierName', 
			 autoRefreshHostDataset: true});
	function findCenterdsVehiclesSupplier(centerCode){
		Cache.queryData("pub_vehiclesupplier")
	    .done(function(data){
	    	if(data){
	    		DataSet.dsVehiclesSupplier.dataList(data);
	    		DataSet.dsVehiclesSupplier.fixedFilter('[branchCode] == "'+centerCode+'"');
				DataSet.dsVehiclesSupplier.filtered(true);
	    	}
	    })
	}
	
	//车辆信息
	tabFldCfg=[{ name: 'vehicleId', type: 'N', length: 11, label: '车辆ID',visible : false},
	           { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号',visible : true},
	           { name: 'tenantId', type: 'N', length: 12, label: '租户ID',visible : false},
	           { name: 'branchCode', type: 'S', length: 12, label: '区域编号',visible : false},
	           { name: 'supplierId', type: 'N', length: 11, label: '供应商编号',visible : false,lookup: {dataset:"vehiclesupplierDs"}},
	           { name: 'tel', type: 'S', length: 60, label: '联系电话',visible : false},
	           { name: 'contactor', type: 'S', length: 30, label: '联系人',visible : false},
	           { name: 'vehicleTypeId', type: 'N', length: 11, label: '车辆类型',visible : false}];
	
	DataSet.dsVehicles = jslet.data.createDataset('vehicleidDs',tabFldCfg, 
			{keyField: 'vehicleNo',codeField: 'vehicleNo', nameField: 'vehicleNo', 
			 autoRefreshHostDataset: true});
	function findCenterdsVehicles(centerCode){
		Cache.queryData("pub_vehicle")
	    .done(function(data){
	    	if(data){
	    		DataSet.dsVehicles.dataList(data);
	    		DataSet.dsVehicles.fixedFilter('[branchCode] == "'+centerCode+'"');
				DataSet.dsVehicles.filtered(true);
	    	}else{
	    		
	    	}
	    })
	    .fail(function(jqXHR, textStatus, errorThrown) {
		});
	}
	//创建网点数据集
	tabFldCfg = [ 
			  {name : 'branchCode',type : '30',length : 10,label : '网点编号'}, 
			  {name : 'branchName',type : '60',length : 10,label : '网点名称'} 
	 ]; 

    DataSet.dsBranch = jslet.data.createDataset('dsBranch', tabFldCfg,
		   	   {keyField : 'branchCode',
		      	codeField : 'branchCode',
		   		nameField : 'branchName',
		   		autoRefreshHostDataset: true
			   	});
    
  //创建转同行详细信息数据集
	tabFldCfg = [ 
		       {name : 'tenantId',type : 'N',length : 11,displayWidth : 10,label : '租户',visible : false}, 
		       {name : 'toPeerOrderNo',type : 'S',length : 30,displayWidth : 10,label : '转同行单号',required: true,visible : false}, 
		       {name : 'wayBillNo',type : 'S',length : 30,label : '运单编号',displayWidth : 14,required: true, unique:true}, 
		       {name : 'peerBillNo',type : 'S',length : 30,label : '对方单号',displayWidth : 10,required: true},
		       {name : 'freight',type : 'N',length : 10,label : '金额', scale : 2,displayWidth : 8 ,required: true, aggraded:true},
			   {name : 'remark',type : 'S',length : 200,label : '备注',displayWidth : 25}
	];
	
	DataSet.dsTopeerOrderDetail = jslet.data.createDataset('dsTopeerOrderDetail', tabFldCfg, {autoRefreshHostDataset : false});
	
    //创建转同行信息数据集
	tabFldCfg = [ 
			   {name : 'toPeerOrderNo',type : 'S',length : 30,displayWidth : 10,label : '转同行单号'}, 
			   {name : 'tenantId',type : 'N',length : 11,displayWidth : 10,label : '租户'}, 
		       {name : 'peerBranchName',type : 'S',length : 30,displayWidth : 10,label : '同行网点', required: true}, 
		       {name: 'peerBranchCode', type: 'S', length: 11, label: '同行网点', displayWidth: 10, editControl: "DBSelect",
		    	lookupParam:{ returnFieldMap:{peerBranchName: 'branchName'}}, lookupSource : "dsBranch", visible :false, required: true},
		       {name : 'vehicleSupplier',type : 'S',length : 60,label : '车辆供应商名',displayWidth : 10}, 
		       {name: 'vehicleSupplierId', type: 'S', length: 11, label: '车辆供应商', displayWidth: 10,editControl: "DBSelect",
		    	lookupParam:{ returnFieldMap:{vehicleSupplier: 'supplierName'}}, lookupSource : "vehiclesupplierDs", visible :false},
				//车牌号，可以选择也可以修改
			   { name: 'vehicleNo', type: 'S', length: 10,label: '车牌号', displayWidth: 7},
			   { name: 'vehicleId', type: 'S', length: 10,label: '车牌号',editControl: "DBSelect", lookupSource : "vehicleidDs", visible :false,
				lookupParam:{ returnFieldMap:{vehicleNo: 'vehicleNo',vehicleSupplierId:'supplierId',tel:'tel',contactor:'contactor',vehicleSupplier:'supplierId.supplierName'}}},
		       
			   {name : 'contactor',type : 'S',length : 30,label : '联系人',displayWidth : 10,length : 10}, 
		       {name : 'tel',type : 'S',length : 60,label : '联系电话',displayWidth : 10,length : 10}, 
		       {name : 'totalFreight',type : 'N',length : 10,label : '运输费用',displayWidth : 10, scale: 2, required: true},
		       {name : 'etd',type : 'D',label : '发车时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15, length:19, defaultValue: new Date()}, 
		       {name : 'eta',type : 'D',label : '到达时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15, length:19}, 
		   	   {name: 'topeerorderdetail', type: 'V', label: '转同行运单明细', subDataset: DataSet.dsTopeerOrderDetail} 
	];
	
	DataSet.dsTopeerOrder = new jslet.data.createDataset('dsTopeerOrder', tabFldCfg ,{autoRefreshHostDataset : false});
	
	module.exports = DataSet;
	
});