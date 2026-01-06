/*
 * Date 2015-6-8
 * Author: abin.ge
 * Title: 条码打印
 */
define(function(require,exports,module){
	var jslet = require("jslet-ui");
	var Cache = require('bizcommon').bizcache;
	var DataSet = {};
	var data=[];
	var Utils = require('common').utils;
	
	// 模板列表定义
	var fldCfg = [{name : 'templateId',type : 'N',length : 30,label : '模板ID', displayWidth:10}, 
	              {name : 'orderType',type : 'N',length : 30,label : '模板类型', visible: false}, 
	              {name : 'templateName',type : 'S',length : 30,label : '模板名称', displayWidth:10} 
	]; 
	
	//货主名称下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10},
	                     ];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.dsCustomer.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//货主简称
	var customerShortNameFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'customerShortName', type: 'S', length: 60, displayWidth:10},
	                     ];
	DataSet.dsShortCustomer = jslet.data.createDataset('dsShortCustomer', customerShortNameFldCfg, {keyField: 'customerId', codeField: 'customerShortName', nameField: 'customerShortName', autoRefreshHostDataset:true});
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.dsShortCustomer.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	
	DataSet.dsInOrderState = jslet.data.createEnumDataset('dsInOrderState',{'1':'全部','2':'确认','3':'到货'});

	//定义查询列的表头属性
    var barCodePrintCriter = [
	   	{ name: 'orderCode', type: 'S', length: 5000, label: '订单号', displayWidth: 10, editControl:'DBTextArea'},
	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 8,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	   	{ name: 'orderDate', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:8, readOnly:false,required: true},
	   	{ name: 'state', type: 'N',label:'订单状态',displayWidth: 8,  lookupSource: "dsInOrderState",required: true}
	]; 
	DataSet.dsBarCodePrintCriter = jslet.data.createDataset('dsBarCodePrintCriter',barCodePrintCriter, {autoRefreshHostDataset : false});
	 //定义入库订单审核表格数据集
	 var barCodePrintCfg = [
	                            { name: 'orderId', type: 'N', length: 11, label: '订单Id',visible:false ,readOnly:true},
	                            { name: 'branchCode', type: 'S', length: 11, label: '仓库号码',visible:false ,readOnly:true},
	                     	   	{ name: 'orderCode', type: 'S', length: 2000, label: '订单号', displayWidth: 15, editControl:'DBTextArea',aggraded: true ,readOnly:true},
	                     	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 15,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"},readOnly:true},
	                     	    { name: 'customerName', type: 'S', length: 4,label: '货主名称',displayWidth:20,readOnly:true,visible:false},
	                     	   	{ name: 'totalQuantity', type: 'N', length: 4,label: '总件数',displayWidth: 6,aggraded: true,readOnly:true},
	                     	   	{ name: 'totalVolume', type: 'N', length: 4,label: '总体积(m³)',displayWidth: 6,aggraded: true,readOnly:true},
	                     		{ name: 'state', type: 'N', length: 4,label: '订单状态',lookup: {dataset:"dsInOrderState"},displayWidth: 6},
	                     	   	{ name: 'orderDate', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:true,required: false ,readOnly:true},
	                     	    { name: 'remark', type: 'S', length: 50,label: '备注', displayWidth:20},
	                     	    { name: 'barCode', type: 'S', length: 50,label: '重打条码段',length:20,visible:false,valueStyle:jslet.data.FieldValueStyle.BETWEEN,required:true},
	                     	   	]
	 DataSet.dsBarCodePrint = jslet.data.createDataset('dsBarCodePrint', barCodePrintCfg);
	 
	 module.exports = DataSet;
});