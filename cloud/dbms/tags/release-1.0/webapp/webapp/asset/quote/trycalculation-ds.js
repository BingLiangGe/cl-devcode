/**
 * Title: 费用报价试算
 * Author: wolf.lang
 * Date: 2015-04-03
 * */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
		Synchronizer = require("common").synchronizer,
		Cache=require("bizcommon").bizcache;
	var Utils = require('common').utils;
	var BizCommonUtils = require("bizcommon").bizutils;
	var user = Utils.getUser();
	var _innerCode = user.innerCode;
	// 定义数据集对象
	var DataSet = {};
	DataSet.synchronizer = new Synchronizer(5);
	
	// 客户下拉框数据集
	var customerFldCfg = [{name : 'customerId',type : 'N',length : 11,label : '客户ID', visible: false}, 
	 	                {name : 'customerCode',type : 'S',length : 30,label : '客户编码', displayWidth:10}, 
		                {name : 'customerName',type : 'S',length : 30,label : '客户名称', displayWidth:10},
		                {name : 'branchCode',type : 'S',length : 30,label : '所属网点', visible: false}
	];
	DataSet.dsCustomer = jslet.data.createDataset('pub_customer', customerFldCfg, 
			{keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	
	 // 过滤客户
    Cache.queryData("pub_customer").done(function(customers){
		Cache.queryData("pub_branch").done(function(branchs){
			// 填充数据
			DataSet.dsCustomer.dataList(BizCommonUtils.filterByInnerCode(customers, branchs, _innerCode));
		});
	});
    
	
	// 网点下拉框数据集
	var branchFldCfg =[{ name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
	                   { name: 'branchName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsBranch = jslet.data.createDataset('pub_branch', branchFldCfg, 
			{keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
		}
	});

	// 网点下拉框数据集(用于静态lookup)
	var branchFldCfg1 =[{ name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
	                   { name: 'branchName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsBranch1 = jslet.data.createDataset('pub_branch1', branchFldCfg1, 
			{keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.dsBranch1.dataList(data);
		}
	});
	
	// 目的地下拉框数据集
	var destinationFldCfg =[{ name: 'destinationCode', type: 'S', displayWidth: 10, length: 30},
	                   { name: 'destinationName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsDestination = jslet.data.createDataset('pub_destination', destinationFldCfg, 
			{keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	Cache.queryData("pub_destination").done(function(data){
		if(data){
			DataSet.dsDestination.dataList(data);
		}
	});
	
	// 收货方式下拉框数据集
	var pickupMethodFldCfg =[{ name: 'pickupMethodId', type: 'S', displayWidth: 10, length: 30},
	                   { name: 'pickupMethodName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsPickupMethod = jslet.data.createDataset('pub_pickupmethod', pickupMethodFldCfg, 
			{keyField: 'pickupMethodId', codeField: 'pickupMethodName', nameField: 'pickupMethodName', autoRefreshHostDataset:true});
	Cache.queryData("d_pub_pickupmethod").done(function(data){
		if(data){
			DataSet.dsPickupMethod.dataList(data);
		}
		DataSet.synchronizer.endTask();
	});
	
	// 货物类型下拉框数据集
	var goodsTypeFldCfg =[{ name: 'goodsTypeId', type: 'S', displayWidth: 10, length: 30},
	                   { name: 'goodsTypeName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsGoodsType = jslet.data.createDataset('pub_goodstype', goodsTypeFldCfg, 
			{keyField: 'goodsTypeId', codeField: 'goodsTypeName', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
	Cache.queryData("d_pub_goodstype").done(function(data){
		if(data){
			DataSet.dsGoodsType.dataList(data);
		}
		DataSet.synchronizer.endTask();
	});
	
	// 运输类型下拉框数据集
	var transportTypeFldCfg =[{ name: 'transportTypeId', type: 'S', displayWidth: 10, length: 30},
	                   { name: 'transportTypeName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsTransportType = jslet.data.createDataset('pub_transporttype', transportTypeFldCfg, 
			{keyField: 'transportTypeId', codeField: 'transportTypeName', nameField: 'transportTypeName', autoRefreshHostDataset:true});
	Cache.queryData("pub_transporttype").done(function(data){
		if(data){
			DataSet.dsTransportType.dataList(data);
		}
		DataSet.synchronizer.endTask();
	});
	
	// 送货方式下拉框数据集
	var shippingMethodFldCfg =[{ name: 'shippingMethodId', type: 'S', displayWidth: 10, length: 30},
	                   { name: 'shippingMethodName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsShippingMethod = jslet.data.createDataset('pub_shippingmethod', shippingMethodFldCfg, 
			{keyField: 'shippingMethodId', codeField: 'shippingMethodName', nameField: 'shippingMethodName', autoRefreshHostDataset:true});
	Cache.queryData("pub_shippingmethod").done(function(data){
		if(data){
			DataSet.dsShippingMethod.dataList(data);
		}
		DataSet.synchronizer.endTask();
	});
	
	//报价类型  可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价
	var dsQuoteType = jslet.data.createEnumDataset('dsQuoteType',{'1':'运费','3':'派件费'});
	
	//计费方式 可选值： 重量、体积、数量
	var calFeeModeFldCfg =[{ name: 'weighingMethodId', type: 'S', displayWidth: 10, length: 30},
	                   { name: 'weighingMethodName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsCalFeeMode = jslet.data.createDataset('pub_weighingmethod', calFeeModeFldCfg, 
			{keyField: 'weighingMethodId', codeField: 'weighingMethodName', nameField: 'weighingMethodName', autoRefreshHostDataset:true});
	Cache.queryData("d_pub_weighingmethod").done(function(data){
		if(data){
			DataSet.dsCalFeeMode.dataList(data);
		}
		DataSet.synchronizer.endTask();
	});
  //定义查询条件
	fldCfg = [
	     { name: 'customer', type: 'S', label: '客户名称', displayWidth: 10,lookup:{"dataset":"pub_customer"}, editControl:{"type": "DBAutoComplete", "onGetFilterField": "doGetCustomerFilterField"}},     
	     { name : 'senderBranch', type: 'S', label: '寄件网点', displayWidth: 10, lookup:{"dataset":"pub_branch"}, editControl:{"type":"DBAutoComplete", "onGetFilterField": "doGetBranchFilterField"}},
	     { name: 'destination', type: 'S', label: '目的地', displayWidth: 10, lookup:{"dataset":"pub_destination"}, editControl:{"type":"DBAutoComplete", "onGetFilterField": "doGetDestinationFilterField"}},
	     { name: 'branchCode', type: 'S', label: '所属网点', displayWidth: 10, lookup:{"dataset":"pub_branch1"}, readOnly:true},
	     { name: 'pickupMethodId', type: 'N', label: '收货方式', displayWidth: 10, lookup:{"dataset":"pub_pickupmethod"}},
	     { name: 'goodsTypeId', type: 'S', label: '货物类型', displayWidth: 10, lookup:{"dataset":"pub_goodstype"}},
	     { name: 'transportTypeId', type: 'S', label: '运输类型', displayWidth: 10, lookup:{"dataset":"pub_transporttype"}},
	     { name: 'shippingMethodId', type: 'N', label: '送货方式', displayWidth: 10, lookup:{"dataset":"pub_shippingmethod"}},
	     { name: 'quoteType', type: 'S', label: '报价类型', displayWidth: 5, lookup:{"dataset":"dsQuoteType"}},
	     { name: 'isPaymentCollect', type: 'B', label: '代收货款', displayWidth: 5, trueValue:1, falseValue:0},
	     { name: 'isBackBill', type: 'B', label: '回单', displayWidth: 5, trueValue:1, falseValue:0},
	     { name: 'calFeeMode', type: 'S', label: '计费方式', displayWidth: 7,lookup:{"dataset":"pub_weighingmethod"},required:true},
	     { name: 'weight', type: 'N', label: '重量', displayWidth: 7, length:10, scale : 2, dataRange:{min:0.01,max:999999999}},
	     { name: 'volume', type: 'N', label: '体积', displayWidth: 7, length:10, scale : 2, dataRange:{min:0.01,max:999999999}},
	     { name: 'counts', type: 'N', label: '件数', displayWidth: 7, length:10, dataRange:{min:1,max:999999999}}
	];
	// 创建表的数据集
	DataSet.dsCalculationCriteria = jslet.data.createDataset('dsCalculationCriteria', fldCfg);
	
	module.exports = DataSet;
});