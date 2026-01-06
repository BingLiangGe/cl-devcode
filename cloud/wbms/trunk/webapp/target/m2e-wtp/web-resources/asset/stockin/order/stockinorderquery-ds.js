/**
 * Title: 入库订单查询 数据模板js文件
 * Author: arvin.yang 
 * Date: 2015-05-13
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	// 定义数据集对象
	var DataSet = {};
	
	//入库订单状态    全部、制单、确认、到货、收货中、已收货、入库中、完成
	DataSet.dsInOrderState = jslet.data.createEnumDataset('dsInOrderState',{'1':'制单','2':'确认','3':'到货','4':'收货中','5':'已收货','6':'入库中','7':'完成', '8':'全部'});
	
	//货主信息
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:5 },
	                     { name: 'tenantId', type: 'N' , visible:false},
	                     { name: 'branchCode', type: 'N' , visible:false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10},
	                     { name: 'customerShortName', type: 'S', length: 60, displayWidth:10,visible:false}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//查询条件
	var criteriaFldCfg = [
  	  	    { name: 'orderCode', type: 'S', length: 2000, label: '订单号', displayWidth: 12, editControl:'DBTextArea'},
  	  	    { name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
  	  		//{ name: 'customerId', type: 'N', length: 30, label: '货主名称', editControl: 'DBAutoComplete', displayWidth: 12, lookup : {dataset: "dsCustomer"}},
  	  		{ name: 'orderDate', type: 'D', label: '订单日期',displayFormat:'yyyy-MM-dd hh:mm:ss',length: 19, displayWidth: 12 ,readOnly: false, required: true, valueStyle: 1},
  	  		{ name: 'state', type: 'S', length: 30, label: '订单状态', displayWidth: 12, defaultValue : 8, lookup : {dataset : "dsInOrderState"}}
	];
	DataSet.dsQueryCriteria = jslet.data.createDataset('dsQueryCriteria',criteriaFldCfg);
	
	var fldCfg = [
	  	    { name: 'orderId', type: 'N', length: 30, label: '订单ID', displayWidth: 12, visible: false},
	  	    { name: 'orderCode', type: 'S', length: 2000, label: '订单号', displayWidth: 10 , editControl:'DBTextArea', aggraded: true},
	  	    { name: 'customerId', type: 'N', length: 30, label: '货主名称', required: true, displayWidth: 12, 
		    	lookupParam:{ returnFieldMap:{customerName: 'customerName'}},
				lookupSource : "dsCustomer",
				editControl: "DBAutoComplete"
		    },
		    { name: 'customerName', type: 'S', length: 30, label: '货主', required: true, displayWidth: 12,visible: false},
	  		{ name: 'totalQuantity', type: 'N', length: 30, label: '总件数', displayWidth: 7, aggraded: true},
	  		{ name: 'totalVolume', type: 'N', length: 30, label: '总体积(m³)', displayWidth: 8, aggraded: true, scale: 2},
	  		{ name: 'state', type: 'S', length: 30, label: '订单状态', displayWidth: 8, lookup: {dataset:'dsInOrderState'}},
	  		{ name: 'orderDate', type: 'D', label: '订单日期',displayFormat:'yyyy-MM-dd hh:mm:ss',displayWidth: 12},
	  		{ name: 'contactor', type: 'S', length: 30, label: '联系人', displayWidth: 12},
	  		{ name: 'contactTel', type: 'S', length: 30, label: '联系电话', displayWidth: 12},
	  		{ name: 'pickUpAddress', type: 'S', length: 100, label: '取货地址', displayWidth: 20, visible: true},
	  		{ name: 'remark', type: 'S', length: 100, label: '备注', displayWidth: 20},
	  		{ name: 'arrivingTime', type: 'D', length: 30, label: '预到时间', displayWidth: 12 ,displayFormat:'yyyy-MM-dd hh:mm:ss',},
		    
	  		{ name: 'sales', type: 'S', length: 30, label: '业务员', displayWidth: 12 , lookup: {dataset:"dsSales"} , visible: false},
	  		{ name: 'chargeMode', type: 'N', length: 30, label: '计费方式', displayWidth: 8,lookup: {dataset: 'dsChargeMode'}},
	  		{ name: 'tenantId', type: 'N', length: 30, label: '租户ID', displayWidth: 12, visible: false},
	  		{ name: 'branchCode', type: 'S', length: 30, label: '所属仓库', displayWidth: 12 , visible: false},
	  		{ name: 'feeSum', type: 'N', length: 30, label: '入库费用', displayWidth: 8, aggraded: true}
	];
	var orderData =[
    	{orderId:1,  orderCode:'1001',customerId:6,sales:'IPhone',state:1,feeSum:1,sales:9},
    	{orderId:2,  orderCode:'1002',customerId:6,sales:'IPad',state:2,feeSum:2,sales:9},
    	{orderId:233,orderCode:'1003',customerId:6,sales:'IMac',state:2,feeSum:3,sales:9}
    ];
	DataSet.dsQueryStockInOrder = jslet.data.createDataset('dsQueryStockInOrder',fldCfg);
	module.exports = DataSet;
});