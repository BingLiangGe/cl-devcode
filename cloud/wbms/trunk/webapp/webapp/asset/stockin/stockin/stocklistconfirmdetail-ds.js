/*
 * Title:上架确认明细
 * Date 2015-5-25
 * Author: abin.ge
 */

define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
   
	//委托客户与收货客户下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'orderCode', type: 'S', length: 5000, label: '入库单号', displayWidth: 10, editControl:'DBTextArea'},
	   	{ name: 'sales', type: 'N', length: 4,label: '业务员',displayWidth: 20,editControl: {"type": "DBAutoComplete"},lookupSource: "dsSales"},
	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
		{ name: 'receiverId', type: 'S', length: 50, lookupSource: "dsCustomer", editControl: "DBSelect",label: '寄件客户', displayWidth: 12, visible:false,lookupParam: {"returnFieldMap":{"receiverName":"customerName"}}},
	   	{ name: 'receiverName', type: 'S', length: 50,label: '收货客户', displayWidth: 12, editControl: {"type": "DBAutoComplete","lookupField": "receiverId","onGetFilterField":"doGetCustomerFilterField"},visible:false},
	   	{ name: 'sendAddress', type: 'S', length: 30, label: '送货地址', displayWidth: 10,visible:false},
	   	{ name: 'orderDate', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:false,required: true},
	   	
		
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
   
	//定义下架清单列表头属性
	 var stockOutOrderConfirmFldCfg = [
	               	{ name: 'orderCode', type: 'S', length: 30, label: '订单号', displayWidth: 10,editControl:'DBTextArea'},
		           	{ name: 'customerId', type: 'S', length: 50, label: '委托客户', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
		           	{ name: 'receiverName', type: 'S', length: 50,label: '收货客户', displayWidth: 12},
	           	   	{ name: 'contactor', type: 'S', length: 50,label: '联系人', displayWidth: 12},
		    	 	{ name: 'contactorPhone', type: 'S', length: 30, label: '联系电话', displayWidth: 10},
		    	 	{ name: 'totalQuantity', type: 'N', length: 4,label: '总件数',displayWidth: 6},
		    	 	{ name: 'quantity',type: 'N', length: 30, label: '已拣货总件数', displayWidth: 10},
               	   	{ name: 'totalVolume', type: 'N', length: 4,label: '总体积(CM³)',displayWidth: 6},
               	   	{ name: 'sendAddress', type: 'S', length: 30, label: '送货地址', displayWidth: 10},
               	   	{ name: 'orderDate', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:true,required: true},
	                ];
	 // 创建下架清单表的数据集
	DataSet.dsStockInConfirmDetail = jslet.data.createDataset('dsStockInConfirmDetail', stockOutOrderConfirmFldCfg);
	//入库清单库位表格创建
	//默认创建五十列
	var warehouseFldCfg = [];
	var columns = [];
	for(var i = 1; i <= 10; i++){
		var fldObj = {name: 'column' + i, label: i +'列', type: 'S', displayWidth:12}
		warehouseFldCfg.push(fldObj);
		var cloumn = {field: 'column' + i};
		columns.push(cloumn);
	}
	DataSet.dsWarehousePick = jslet.data.createDataset('dsWarehousePick', warehouseFldCfg); 
	tblCfgByWareHousePick = { 
		type: "DBTable", dataset: "dsWarehousePick", rowHeight: 50, reverseSeqCol: true,autoClearSelection: true,
		columns: columns
	}
	
	//PDA拣货结果库位表格创建
	warehouseFldCfg = [];
	columns = [];
	for(var i = 1; i <= 50; i++){
		var fldObj = {name: 'column' + i, label: i +'列', type: 'S', displayWidth:12}
		warehouseFldCfg.push(fldObj);
		var cloumn = {field: 'column' + i};
		columns.push(cloumn);
	}
	DataSet.dsWarehousePda = jslet.data.createDataset('dsWarehousePda', warehouseFldCfg); 
	tblCfgByWareHousePda = { 
		type: "DBTable", dataset: "dsWarehousePda", rowHeight: 50, reverseSeqCol: true,autoClearSelection: true,
		columns: columns
	}
	
	var goodsTblFldCfg = [
	              		{ name:'goodsCode', type:'S', label:'货物编号', displayWidth:10},
	              		{ name:'goodsName', type:'S', label:'货物名称', displayWidth:10},
	              		{ name:'supplierName', type:'S', label:'供应商', displayWidth:10},
	              		{ name:'goodsTypeId', type:'N', label:'类型', displayWidth:10},
	              		{ name:'packageTypeId', type:'N', label:'包装', displayWidth:10}
	              		]; 
	//出库订单商品列表
	DataSet.dsOrderGoods = jslet.data.createDataset('dsOrderGoods', goodsTblFldCfg);
	tblCfgByGoodsPick = { 
			type: "DBTable", dataset: "dsOrderGoods", rowHeight: 50, reverseSeqCol: true,
			columns: [{field:'goodsCode'},{field:'goodsName'},{field:'supplierName'},{field:'goodsTypeId'},{field:'packageTypeId'}]
		}
	DataSet.dsPickGoods = jslet.data.createDataset('dsPickGoods', goodsTblFldCfg);
	tblCfgByGoodsPda = { 
			type: "DBTable", dataset: "dsPickGoods", rowHeight: 50, reverseSeqCol: true,
			columns: [{field:'goodsCode'},{field:'goodsName'},{field:'supplierName'},{field:'goodsTypeId'},{field:'packageTypeId'}]
		}
	
	module.exports = DataSet;
	
});