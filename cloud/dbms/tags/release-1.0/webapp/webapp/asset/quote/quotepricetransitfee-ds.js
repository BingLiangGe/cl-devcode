/**
 * Title:报价模块
 * Author: jerry.chen
 * Date: 2015-04-02
 */
define(function(require,exports,module){
	
	var jslet = require("jslet-ui"),
		Cache=require("bizcommon").bizcache,
		Synchronizer = require("common").synchronizer,
		DataSet = {};
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	DataSet.synchronizer = new Synchronizer(11);
	
	// 寄件网点DBAutoComplete数据集
	var fldCfg = [
		  { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	      { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}
	];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName'});
	Cache.queryData("pub_branch").done(function(data){
		DataSet.branchDs.dataList(data);
		DataSet.synchronizer.endTask();
    });
	
	// 货物类型
	fldCfg = [
          {name : 'goodsTypeId',  type : 'N',length : 12,label : '货物类型'},
          {name : 'goodsTypeName',  type : 'S',length : 12,label : '货物类型名称'}
    ];
	DataSet.goodsTypeDs = jslet.data.createDataset('goodsTypeDs',fldCfg,{keyField: 'goodsTypeId',codeField: 'goodsTypeName', nameField: 'goodsTypeName', autoRefreshHostDataset: true});
	Cache.queryData("d_pub_goodstype").done(function(data){
		DataSet.goodsTypeDs.dataList(data);
		DataSet.synchronizer.endTask();
    });
	
	// 计费方式
	fldCfg = [
          {name : 'weighingMethodId',  type : 'N',length : 12,label : '计费方式'},
          {name : 'weighingMethodName',  type : 'S',length : 12,label : '计费方式名称'}
    ];
	DataSet.weighingMethodDs = jslet.data.createDataset('weighingMethodDs',fldCfg,{keyField: 'weighingMethodId',codeField: 'weighingMethodName', nameField: 'weighingMethodName', autoRefreshHostDataset: true});
	Cache.queryData("d_pub_weighingmethod").done(function(data){
		DataSet.weighingMethodDs.dataList(data);
		DataSet.synchronizer.endTask();
    });
	
	// 取重方式
	DataSet.getValueModeDs = jslet.data.createEnumDataset('getValueModeDs', {'1':'实重','2':'进位','3':'取整','4':'四舍五入','5':'0.5进位'});
	
	// 运输类型
	fldCfg = [
          {name : 'transportTypeId',  type : 'N',length : 12,label : '运输类型'},
          {name : 'transportTypeName',  type : 'S',length : 12,label : '运输类型名称'}
    ];
	DataSet.transportTypeDs = jslet.data.createDataset('transportTypeDs',fldCfg, {keyField: 'transportTypeId',codeField: 'transportTypeName', nameField: 'transportTypeName', autoRefreshHostDataset: true});
	Cache.queryData("pub_transporttype").done(function(data){
		DataSet.transportTypeDs.dataList(data);
		DataSet.synchronizer.endTask();
    });
	
	// 送货方式
	fldCfg = [
          {name : 'shippingMethodId',  type : 'N',length : 12,label : '送货方式'},
          {name : 'shippingMethodName',  type : 'S',length : 12,label : '送货方式名称'}
    ];
	DataSet.shippingMethodDs = jslet.data.createDataset('shippingMethodDs',fldCfg, {keyField: 'shippingMethodId',codeField: 'shippingMethodName', nameField: 'shippingMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_shippingmethod").done(function(data){
		DataSet.shippingMethodDs.dataList(data);
		DataSet.synchronizer.endTask();
    });
	
	// 收货方式
	fldCfg = [
          {name : 'pickupMethodId',  type : 'N',length : 12,label : '收货方式'},
          {name : 'pickupMethodName',  type : 'S',length : 12,label : '收货方式名称'}
    ];
	DataSet.pickupMethodDs = jslet.data.createDataset('pickupMethodDs',fldCfg, {keyField: 'pickupMethodId',codeField: 'pickupMethodName', nameField: 'pickupMethodName', autoRefreshHostDataset: true});
	Cache.queryData("d_pub_pickupmethod").done(function(data){
    		DataSet.pickupMethodDs.dataList(data);
    		DataSet.synchronizer.endTask();
    });
	
	// 目的地
	fldCfg =[
        { name: 'destinationCode', type: 'S', displayWidth: 10, length: 30},
        { name: 'destinationName', type: 'S', displayWidth: 10, length: 60},
	];
	DataSet.destinationDs = jslet.data.createDataset('destinationDs',fldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	Cache.queryData("pub_destination").done(function(data){
    		DataSet.destinationDs.dataList(data);
    		DataSet.synchronizer.endTask();
    });
	
	// 目的区域
	fldCfg =[
        { name: 'regionId', type: 'S', displayWidth: 10, length: 30,visible:false},
        { name: 'regionName', type: 'S', displayWidth: 10, length: 60},
        { name: 'destination', type: 'S', displayWidth: 10, length: 10000,visible:false},
        { name: 'regionType', type: 'N', displayWidth: 10, length: 10,visible:false},
        { name: 'branchCode',  type: 'S', length: 30,  displayWidth: 10,visible:false}
	];
	DataSet.destinationRegionDs = jslet.data.createDataset('destinationRegionDs',fldCfg, {keyField: 'regionId', codeField: 'regionName', nameField: 'regionName', autoRefreshHostDataset:true});
	Cache.queryData("d_pub_quoteregion").done(function(data){
		DataSet.destinationRegionDs.dataList(data);
		DataSet.destinationRegionDs.fixedFilter('[regionType] == '+ 2 +'&& [branchCode] == "'+ user.branchCode+'"');
		DataSet.destinationRegionDs.filtered(true);
		DataSet.synchronizer.endTask();
    });
	
	// 寄件区域
	fldCfg =[
        { name: 'regionId', type: 'S', displayWidth: 10, length: 30,visible:false},
        { name: 'regionName', type: 'S', displayWidth: 10, length: 60},
        { name: 'destination', type: 'S', displayWidth: 10, length: 10000,visible:false},
        { name: 'regionType', type: 'N', displayWidth: 10, length: 10,visible:false},
        { name: 'branchCode',  type: 'S', length: 30,  displayWidth: 10,visible:false}
	];
	DataSet.senderRegionDs = jslet.data.createDataset('senderRegionDs',fldCfg, {keyField: 'regionId', codeField: 'regionName', nameField: 'regionName', autoRefreshHostDataset:true});
	Cache.queryData("d_pub_quoteregion").done(function(data){
		DataSet.senderRegionDs.dataList(data);
		DataSet.senderRegionDs.fixedFilter('[regionType] == '+ 1 +'&& [branchCode] == "'+ user.branchCode+'"');
		DataSet.senderRegionDs.filtered(true);
		DataSet.synchronizer.endTask();
    });
	
	// 客户资料数据集
	fldCfg = [
  		{ name: 'customerId',  type: 'S', length: 60,  displayWidth: 10},
        { name: 'customerName',  type: 'S', length: 60,  displayWidth: 10},
	];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField: 'customerId',codeField : 'customerName',nameField : 'customerName'});
	Cache.queryData("pub_customer").done(function(data){
		DataSet.customerDs.dataList(data);
		DataSet.synchronizer.endTask();
    });
    
	// 客户组资料数据集
	fldCfg = [
  		{ name: 'groupId',  type: 'S', length: 60, displayWidth: 10,visible:false},
        { name: 'groupName',  type: 'S', length: 60,  displayWidth: 10},
  		{ name: 'customer',  type: 'S', length: 60,  displayWidth: 10,visible:false},
	];
	DataSet.customerGroupDs = jslet.data.createDataset('customerGroupDs', fldCfg,{keyField: 'groupId',codeField : 'groupName',nameField : 'groupName'});
	Cache.queryData("d_pub_customergroup").done(function(data){
		DataSet.customerGroupDs.dataList(data);
		DataSet.synchronizer.endTask();
    });
	
	// 将目的区域中的目的地转为NAME或者Code
    window.destinationRegionValueConverter = {
		textToValue: function(fldObj, inputText) {
			var names = inputText.split(','), name, code, codes = [];
			for(var i = 0, len = names.length; i < len; i++) {
				var name = names[i];
				if(DataSet.destinationDs.findByField('destinationName', name)) {
					code = DataSet.destinationDs.getFieldValue('destinationCode');
					codes.push(code);
				}
			}
			var value = codes.join(',');
			return value;
		},
		
		valueToText: function(fldObj, value, isEditing) {
			var names = value.split(','), name, code, codes = [];
			for(var i = 0, len = names.length; i < len; i++) {
				var name = names[i];
				if(DataSet.destinationDs.findByField('destinationCode', name)) {
					code = DataSet.destinationDs.getFieldValue('destinationName');
					codes.push(code);
				}
			}
			var values = codes.join(',');
			return values;
		}
	};
	
    // 将寄件区域中的目的地转为NAME或者Code
    window.senderRegionValueConverter = {
		textToValue: function(fldObj, inputText) {
			var names = inputText.split(','), name, code, codes = [];
			for(var i = 0, len = names.length; i < len; i++) {
				var name = names[i];
				if(DataSet.branchDs.findByField('branchName', name)) {
					code = DataSet.branchDs.getFieldValue('branchCode');
					codes.push(code);
				}
			}
			var value = codes.join(',');
			return value;
		},
		
		valueToText: function(fldObj, value, isEditing) {
			var names = value.split(','), name, code, codes = [];
			for(var i = 0, len = names.length; i < len; i++) {
				var name = names[i];
				if(DataSet.branchDs.findByField('branchCode', name)) {
					code = DataSet.branchDs.getFieldValue('branchName');
					codes.push(code);
				}
			}
			var values = codes.join(',');
			return values;
		}
	};
    
	// 定义表格列属性
	fldCfg = [
	    { name: 'quoteId',  type: 'S', length: 200, label: '报价ID', displayWidth: 10,visible:false},
		{ name: 'quoteName',  type: 'S', length: 200, label: '报价名称', displayWidth: 10,required:true},
		{ name: 'branchCode',  type: 'S', length: 60, label: '所属网点', displayWidth: 8 ,readOnly:true, lookup: {dataset: "branchDs"},required:true},
		{ name: 'calFeeMode', type: 'N', length: 60, label: '计费方式', displayWidth: 8,lookup: {dataset: "weighingMethodDs"},required:true},
		{ name: 'getValueMode', type: 'N', length: 60, label: '取重方式', displayWidth: 8,defaultValue:'10',lookup: {dataset: "getValueModeDs"},required:true},
		{ name: 'goodsTypeId', type: 'N', length: 13, label: '货物类型', displayWidth: 10, lookup: {dataset: "goodsTypeDs"} },
		{ name: 'transportTypeId', type: 'N', length: 200, label: '运输类型', displayWidth: 10, lookup: {dataset: "transportTypeDs"}},
		{ name: 'pickupMethodId', type: 'N', length: 200, label: '收货方式', displayWidth:12, lookup: {dataset: "pickupMethodDs"}},
		{ name: 'shippingMethodId',  type: 'N', length: 50, label: '送货方式',   displayWidth: 5, lookup: {dataset: "shippingMethodDs"}},
		{ name: 'isPaymentCollect', type: 'B', length: 200, label: '代收货款', displayWidth: 5,trueValue:1, falseValue:0},
		{ name: 'isBackBill', type: 'B', length: 200, label: '回单', displayWidth: 5,trueValue:1, falseValue:0},
		{ name: 'quoteType', type: 'S', length: 200, label: '报价类型', displayWidth: 5},
		
		{ name: 'customer', type: 'S', length: 200, label: '客户组', displayWidth: 5,lookup: {dataset: "customerGroupDs"}},
		{ name: 'customerGroup', type: 'S', length: 10000, label: '客户组', displayWidth: 12,lookup: {dataset: "customerDs"}},
		
		{ name: 'sender', type: 'S', length: 200, label: '寄件区域', displayWidth: 5, lookup: {dataset: "senderRegionDs"}},
		{ name: 'senderRegion', type: 'S', length: 10000, label: '寄件区域', displayWidth: 5, customValueConverter:senderRegionValueConverter,required:true},
		
		{ name: 'region', type: 'S', length: 200, label: '目的区域', displayWidth: 5, lookup: {dataset: "destinationRegionDs"}},
		{ name: 'destinationRegion', type: 'S', length: 10000, label: '目的区域', displayWidth: 12, customValueConverter: destinationRegionValueConverter,required:true},
		
		{ name: 'minimumCharge', type: 'N', scale:2,length: 200, label: '最低收费', displayWidth: 6},
  		{ name: 'startTime', type: 'D', length: 19, label: '启用时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss',required:true},
  		{ name: 'endTime', type: 'D', length: 19, label: '失效时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss',required:true},
	];
	
	
	// 表格定义
	DataSet.quotePriceDs = jslet.data.createDataset('quotePriceDs', fldCfg);
	
	// 定义计算公式表格列属性
	fldCfg = [
	    { name: 'detailId',  type: 'N', length: 200, label: '详细ID', displayWidth: 8,visible:false},
		{ name: 'rowNo',  type: 'N', length: 200, label: '序号', displayWidth: 5,required:true},
		{ name: 'paraRange',  type: 'S', length: 60, label: '参数范围', displayWidth: 12,required:true},
		{ name: 'calFormula', type: 'S', length: 60, label: '计算公式', displayWidth: 12,required:true},
	];
	
	// 表格定义
	DataSet.quoteDetailDs = jslet.data.createDataset('quoteDetailDs', fldCfg);
	
	module.exports = DataSet;
});