/***
 * 
 * Date 2015-5-15 
 * Author: abin.ge
 * Title: 下架确认清单 -ds.js
 */

define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
   
	//货主下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//收货客户下拉框
	customerFldCfg =[{ name: 'receiverId', type: 'N', length: 11, displayWidth:10, visible:false},
	                 { name: 'receiverCode', type: 'S', length: 30, displayWidth:10},
	                 { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                 { name: 'receiverName', type: 'S', length: 60, displayWidth:10}];
	DataSet.receiverCusDs = jslet.data.createDataset('receiverCusDs', customerFldCfg, {keyField: 'receiverId', codeField: 'receiverCode', nameField: 'receiverName', autoRefreshHostDataset:true});
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'pickListCode', type: 'S', length: 5000, label: '拣货单号', displayWidth: 10, editControl:'DBTextArea'},
	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl:"DBAutoComplete"},
	   	{ name: 'receiverId', type: 'S', length: 50,label: '客户名称', displayWidth: 12,lookupSource:"receiverCusDs",editControl: "DBAutoComplete"},
	   	{ name: 'sendAddress', type: 'S', length: 30, label: '送货地址', displayWidth: 10},
	   	{ name: 'orderDate', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:false,required: true},
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
   
	//定义下架清单列表头属性
	 var stockOutOrderConfirmFldCfg = [
	                { name: 'pickListId', type: 'N', length: 30, label: '拣货单ID', displayWidth: 10,visible:false},
	               	{ name: 'pickListCode', type: 'S', length: 30, label: '拣货单号', displayWidth: 18,aggraded: true},
		           	{ name: 'customerId', type: 'N', length: 50, label: '货主名称', displayWidth: 12,lookup: {dataset:"dsCustomer"} , valueStyle: 2},
		           	{ name: 'receiverId', type: 'N', length: 50,label: '客户名称', displayWidth: 12 ,lookup: {dataset:"receiverCusDs"} , valueStyle: 2},
	           	   	{ name: 'contactor', type: 'S', length: 50,label: '联系人', displayWidth: 12},
		    	 	{ name: 'contactorPhone', type: 'S', length: 30, label: '联系电话', displayWidth: 12},
		    	 	{ name: 'totalQuantity', type: 'N', length: 4,label: '总件数',displayWidth: 6,aggraded: true},
               	   	{ name: 'totalVolume', type: 'N', length: 4,label: '总体积(CM³)',displayWidth: 6,aggraded: true,scale:2},
               	   	{ name: 'sendAddress', type: 'S', length: 30, label: '送货地址', displayWidth: 20},
               	   	{ name: 'orderDate', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 15, readOnly:true,required: true},
               	   	
	                ];
	 // 创建下架清单表的数据集
	DataSet.dsStockoutConfirmDetail = jslet.data.createDataset('dsStockoutConfirmDetail', stockOutOrderConfirmFldCfg);
	
	module.exports = DataSet;
	
});