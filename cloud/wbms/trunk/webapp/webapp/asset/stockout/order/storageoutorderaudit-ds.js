/*
 * Date 2015-6-8
 * Author: abin.ge
 * Title: 入库订单审核
 */
define(function(require,exports,module){
	var jslet = require("jslet-ui");
	var Cache = require("bizcommon").bizcache;
	var Clui = require('clui');
	var DataSet = {};
	var data=[];
	//货主名称下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.dsCustomer.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	//客户名称下拉框
	var receiveCustomerCfg =[{ name: 'receiverId', type: 'N', length: 11, displayWidth:10, visible:false},
		                     { name: 'receiverCode', type: 'S', length: 30, displayWidth:10},
		                     { name: 'receiverName', type: 'S', length: 60, displayWidth:10},
		                     { name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false}
		                     ];
		DataSet.dsReceiveCustomer = jslet.data.createDataset('dsReceiveCustomer', receiveCustomerCfg, {keyField: 'receiverId', codeField: 'receiverName', nameField: 'receiverName',parentFieldName :'customerId' ,autoRefreshHostDataset:true});
		Cache.queryData("pub_customerreceiver").done(function(data){
	    	if(data){
	    		DataSet.dsReceiveCustomer.dataList(data);
	    	}else{
	    	}
	    }).fail(function(jqXHR, textStatus, errorThrown) {
		});
		
	//出库订单审核状态'1':'全部','2':'制单','3':'全部'
	DataSet.dsInOrderState = jslet.data.createEnumDataset('dsInOrderState',{'1':'制单','2':'确认','3':'全部'});
	
	//定义查询列的表头属性
    var storageOrderAuditCriteria = [
	   	{ name: 'orderCode', type: 'S', length: 5000, label: '订单号', displayWidth: 10, editControl:'DBTextArea'},
	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	   	{ name: 'orderDate', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
	   	{ name: 'receiverId', type: 'S', length: 50, label: '客户名称', displayWidth: 12,lookupSource: "dsReceiveCustomer",editControl: {"type": "DBAutoComplete","lookupField": "receiverId","matchMode": "any","onGetFilterField":"filterReceiverCustomer"}},
	   	{ name: 'state', type: 'N',label:'订单状态',displayWidth: 12,  lookupSource: "dsInOrderState",required: true},
	]; 
	DataSet.dsStorageOrderAuditCriter = jslet.data.createDataset('dsStorageOrderAuditCriter',storageOrderAuditCriteria, {autoRefreshHostDataset : false});
	 //定义出库订单审核表格数据集
	 var storageOrderAuditCfg = [
	                            { name: 'orderId', type: 'N', length: 11, label: '订单Id',visible:false ,required: true},
	                     	   	{ name: 'orderCode', type: 'S', length: 2000, label: '订单号', displayWidth: 15, editControl:'DBTextArea',aggraded: true ,readOnly:true},
	                     	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 15,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"},readOnly:true},
	                     		{ name: 'receiverId', type: 'S', length: 50, label: '客户名称', displayWidth: 15,  lookupSource: "dsReceiveCustomer",readOnly:true},
	                     		{ name: 'contactor', type: 'S', length: 50,label: '联系人', displayWidth: 12},
	                     	   	{ name: 'contactorPhone', type: 'S', length: 50, label: '联系电话', displayWidth: 12, regularExpr:/^[0-9\(\),/|\-]{0,30}$/, regularMessage:'电话号码格式不正确' ,readOnly:true},
	                     		{ name: 'totalQuantity', type: 'N', length: 4,label: '总件数',displayWidth: 6,aggraded: true,readOnly:true},
	                     	   	{ name: 'totalVolume', type: 'N', length: 4,label: '总体积(m³)',displayWidth: 6,aggraded: true,readOnly:true},
	                     		{ name: 'sendAddress', type: 'S', length: 30, label: '送货地址', displayWidth: 25},
	                     		{ name: 'state', type: 'N', length: 4,label: '订单状态',lookup: {dataset:"dsInOrderState"},displayWidth: 6},
	                     	   	{ name: 'orderDate', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:true,required: false ,readOnly:true},
	                     	    { name: 'deliveryTime', type: 'D', length: 50,label: '要求到货时间', displayWidth: 10},
	                     	    { name: 'remark', type: 'S', length: 50,label: '备注', displayWidth: 10},
	                     	   	]
	 DataSet.dsStorageOrderAudit = jslet.data.createDataset('dsStorageOrderAudit', storageOrderAuditCfg);
	 module.exports = DataSet;
});