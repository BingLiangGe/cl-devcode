/**
 * Title:报价模块
 * Author: abin.ge
 * Date: 2015-04-02
 */
define(function(require,exports,module){
	
	//引入第三方包
	var jslet = require("jslet-ui"),
		Cache=require("bizcommon").bizcache,
		Clui = require("clui"),
		DataSet = {};
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	//所属网点数据集
	var fldCfg = [
		  { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	      { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}
	];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName'});
	Cache.queryData("pub_branch").done(function(data){
		DataSet.branchDs.dataList(data);
		DataSet.quotePriceCriteria.setFieldValue('branchName', user.branchCode);
    });
	
	// 货物类型数据集
	fldCfg = [
          {name : 'goodsTypeId',  type : 'N',length : 12,label : '货物类型'},
          {name : 'goodsTypeName',  type : 'S',length : 12,label : '货物类型名称'}
    ];
	DataSet.goodsTypeDs = jslet.data.createDataset('goodsTypeDs',fldCfg,{keyField: 'goodsTypeId',codeField: 'goodsTypeName', nameField: 'goodsTypeName', autoRefreshHostDataset: true});
	Cache.queryData("pub_goodstype").done(function(data){
		DataSet.goodsTypeDs.dataList(data);
    });
	
	// 计费方式数据集
	fldCfg = [
          {name : 'weighingMethodId',  type : 'N',length : 12,label : '计费方式'},
          {name : 'weighingMethodName',  type : 'S',length : 12,label : '计费方式名称'}
    ];
	DataSet.weighingMethodDs = jslet.data.createDataset('weighingMethodDs',fldCfg,{keyField: 'weighingMethodId',codeField: 'weighingMethodName', nameField: 'weighingMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_weighingmethod").done(function(data){
		DataSet.weighingMethodDs.dataList(data);
    });
	
	// 取重方式数据集 
	DataSet.getValueModeDs = jslet.data.createEnumDataset('getValueModeDs', {'10':'实重','20':'进位','30':'取整','40':'四舍五入','50':'0.5进位'});
	
	// 运输类型数据集
	fldCfg = [
          {name : 'transportTypeId',  type : 'N',length : 12,label : '运输类型'},
          {name : 'transportTypeName',  type : 'S',length : 12,label : '运输类型名称'}
    ];
	DataSet.transportTypeDs = jslet.data.createDataset('transportTypeDs',fldCfg, {keyField: 'transportTypeId',codeField: 'transportTypeName', nameField: 'transportTypeName', autoRefreshHostDataset: true});
	Cache.queryData("pub_transporttype").done(function(data){
		DataSet.transportTypeDs.dataList(data);
    });
	
	
	// 送货方式数据集
	fldCfg = [
          {name : 'shippingMethodId',  type : 'N',length : 12,label : '送货方式'},
          {name : 'shippingMethodName',  type : 'S',length : 12,label : '送货方式名称'}
    ];
	DataSet.shippingMethodDs = jslet.data.createDataset('shippingMethodDs',fldCfg, {keyField: 'shippingMethodId',codeField: 'shippingMethodName', nameField: 'shippingMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_shippingmethod").done(function(data){
		DataSet.shippingMethodDs.dataList(data);
    });
	
	// 收货方式数据集
	fldCfg = [
          {name : 'pickupMethodId',  type : 'N',length : 12,label : '收货方式'},
          {name : 'pickupMethodName',  type : 'S',length : 12,label : '收货方式名称'}
    ];
	DataSet.pickupMethodDs = jslet.data.createDataset('pickupMethodDs',fldCfg, {keyField: 'pickupMethodId',codeField: 'pickupMethodName', nameField: 'pickupMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_pickupmethod").done(function(data){
    		DataSet.pickupMethodDs.dataList(data);
    });
	
	//目的网点数据集
	fldCfg =[
        { name: 'destinationCode', type: 'S', displayWidth: 10, length: 30},
        { name: 'destinationName', type: 'S', displayWidth: 10, length: 60},
	];
	DataSet.destinationDs = jslet.data.createDataset('destinationDs',fldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	Cache.queryData("pub_destination").done(function(data){  //缓存pub_destination
    		DataSet.destinationDs.dataList(data);
    });
	
	// 目的区域数据集
	fldCfg =[
        { name: 'regionId', type: 'S', displayWidth: 10, length: 30,visible:false},
        { name: 'regionName', type: 'S', displayWidth: 10, length: 60},
        { name: 'destination', type: 'S', displayWidth: 10, length: 10000,visible:false},
	];
	DataSet.destinationRegionDs = jslet.data.createDataset('destinationRegionDs',fldCfg, {keyField: 'regionId', codeField: 'regionName', nameField: 'regionName', autoRefreshHostDataset:true});
	Cache.queryData("pub_quoteregion").done(function(data){
		DataSet.destinationRegionDs.dataList(data);
    });
	
	// 客户资料数据集
	fldCfg = [
  		{ name: 'customerId',  type: 'N', length: 60,  displayWidth: 10 ,visible:false},
        { name: 'customerName',  type: 'S', length: 60,  displayWidth: 10},
	];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField: 'customerId',codeField : 'customerName',nameField : 'customerName'});
	Cache.queryData("pub_customer").done(function(data){
		DataSet.customerDs.dataList(data);
    });
    
	// 客户组资料数据集
	fldCfg = [
  		{ name: 'groupId',  type: 'S', length: 60, displayWidth: 10,visible:false},
        { name: 'groupName',  type: 'S', length: 60,  displayWidth: 10},
  		{ name: 'customer',  type: 'S', length: 60,  displayWidth: 10,visible:false},
	];
	DataSet.customerGroupDs = jslet.data.createDataset('customerGroupDs', fldCfg,{keyField: 'groupId',codeField : 'groupName',nameField : 'groupName'});
	Cache.queryData("pub_customergroup").done(function(data){
		DataSet.customerGroupDs.dataList(data);
    });
	
	//客户报价类型数据集 (采用枚举方式进行)：1,运费 2,中转费 3,派件费  
	DataSet.quoteTypeDs = jslet.data.createEnumDataset('quoteTypeDs',{'1':'运费','2':'中转费','3':'派件费'}); 
	
	//费用报价查询条件
	fldCfg = [
	         {name: "quoteTypeId", type:"S", label:'费用报价ID', length:60, displayWidth: 10 },
	         {name: 'quoteType', type: 'S', label: '报价类型',length:60, displayWidth: 10,lookup:{"dataset":"quoteTypeDs"},defaultValue:"1",required:true},
	         {name: "customerId", type:'S', label:'客户名称', length:60, displayWidth: 10 , lookup:{"dataset":"customerDs"}},
	         {name: "branchName", type:"S", label:'所属网点', length:60, displayWidth: 10,lookup:{"dataset":"branchDs"},readOnly:true},
	         {name: "sendBranchName", type:"S", label:'寄件网点', length:60, displayWidth: 10 ,lookup:{"dataset":"branchDs"} },
	         {name: "distBranchName", type:"S", label:'目的地', length:60, displayWidth: 10 ,lookup:{"dataset":"destinationDs"}},
	        ];
	 DataSet.quotePriceCriteria=jslet.data.createDataset("quotePriceCriteria",fldCfg);
	 
	// 将目的区域中的目的地转为NAME或者Code
    window.destinationRegionValueConverter = {
		textToValue: function(fldObj, inputText) {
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

    //将寄件区域当中的寄件地转化为Name或者Code
    window.senderRegionValueConverter = {
    		textToValue: function(fldObj, inputText) {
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
		{ name: 'branchCode',  type: 'S', length: 60, label: '所属网点', displayWidth: 8 ,readOnly:true, lookup: {dataset: "branchDs"}},
		{ name: 'customerGroup', type: 'S', length: 200, label: '客户组', displayWidth: 12,lookup: {dataset: "customerDs"}},
		{ name: 'senderRegion', type: 'S', length: 200, label: '寄件区域', displayWidth: 5,customValueConverter: senderRegionValueConverter}, 
		{ name: 'destinationRegion', type: 'S', length: 200, label: '目的区域', displayWidth: 12,customValueConverter: destinationRegionValueConverter},
		{ name: 'goodsTypeId', type: 'N', length: 13, label: '货物类型', displayWidth: 10, lookup: {dataset: "goodsTypeDs"} },
		{ name: 'getValueMode', type: 'N', length: 60, label: '取重方式', displayWidth: 8,defaultValue:'10',lookup: {dataset: "getValueModeDs"}},
		{ name: 'transportTypeId', type: 'N', length: 200, label: '运输类型', displayWidth: 10, lookup: {dataset: "transportTypeDs"}},
		{ name: 'calFeeMode', type: 'N', length: 60, label: '计费方式', displayWidth: 8,lookup: {dataset: "weighingMethodDs"}},
		{ name: 'shippingMethodId',  type: 'N', length: 50, label: '送货方式',   displayWidth: 5, lookup: {dataset: "shippingMethodDs"}},
		{ name: 'pickupMethodId', type: 'N', length: 200, label: '收货方式', displayWidth:12, lookup: {dataset: "pickupMethodDs"}},
		{ name: 'startTime', type: 'D', length: 19, label: '启用时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss',required:true},
		{ name: 'endTime', type: 'D', length: 19, label: '失效时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss',required:true},
		{ name: 'minimumCharge', type: 'N', scale:2,length: 200, label: '最低收费', displayWidth: 6},
		{ name: 'isPaymentCollect', type: 'B', length: 200, label: '代收货款', displayWidth: 5,trueValue:1, falseValue:0},
		{ name: 'isBackBill', type: 'B', length: 200, label: '回单', displayWidth: 5,trueValue:1, falseValue:0},
		{ name: 'quoteType', type: 'S', length: 200, label: '报价类型', displayWidth: 5},
	];
	
	// 表格定义
	DataSet.quotePriceDs = jslet.data.createDataset('quotePriceDs', fldCfg);
	var commandCellRender = {createCell: function (otd, colCfg) {
		var oDiv = document.createElement("div");
		var a = document.createElement("a");
		a.innerHTML = '详细';
		a.href = 'javascript:void(0);';
        a.onclick=function(){
        	setTimeout(function(){
        		DataSet.showPage();
        	}, 1);
        }
        oDiv.style.textAlign = 'center';
        $(oDiv).addClass('tbl-cell-event')
        otd.appendChild(oDiv);
        oDiv.appendChild(a);
	}};
	 //构建详细数据集
	quotePriceCfg = { type: "DBTable", dataset: "quotePriceDs",  hasSeqCol: false, onlySpecifiedCol: true, rowHeight:28,
            columns: [
                  {cellRender: 
                  commandCellRender,width:100,label:'报价详细'},
	              { field: "quoteName"},
	              { field: "branchCode"},
	              { field: "customerGroup"},
	              { field: "senderRegion"},
	              { field: "destinationRegion"},
	              { field: "goodsTypeId"},
	              { field: "calFeeMode"},
	              { field: "getValueMode"},
	              { field: "transportTypeId"},
	              { field: "shippingMethodId"},
	              { field: "pickupMethodId"},
	              { field: "startTime"},
	              { field: "endTime"},
	              { field: "minimumCharge"},
	              { field: "isPaymentCollect"},
	              { field: "isBackBill"},
           ]
    };
	module.exports = DataSet;
});