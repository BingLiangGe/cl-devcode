/*
 * Title: dataset 
 * Author: fly.wen 
 * Date: 2015-05-16
 */
define(function(require,exports,module){
	
	var fldCfg=[] ,// 定义dataset结构对象
		$ = require("$"),
		Clui = require("clui"),
		DataSet = {} ;// 定义数据集对象
	
	//货主名称下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'tenantId', type: 'S', length: 10, label: '租户ID',visible : false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//收件客户（客户信息）
	var receiverFldCfg =[{ name: 'receiverId', type: 'N', length: 11 , visible:false},
	                     { name: 'receiverCode', type: 'S', length: 30,displayWidth:5 },
	                     { name: 'receiverName', type: 'S', length: 60 , displayWidth:10 },
	                     { name: 'tenantId', type: 'S', length: 10, label: '租户ID',visible : false},
	                     { name: 'customerId', type: 'N', length: 11 , visible:false}];
	DataSet.dsReceiver = jslet.data.createDataset('dsReceiver', receiverFldCfg, {keyField: 'receiverId', codeField: 'receiverCode', nameField: 'receiverName', autoRefreshHostDataset:true});
	
	//送货查询条件-表头属性
	fldCfg = [ 
	         {name : 'orderCode',type : 'S',length : 5000,displayWidth : 10,label : '订单号' , editControl:'DBTextArea'}, 
	         { name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	 		 { name: 'receiverId', type: 'S', length: 50, lookupSource: "dsReceiver", editControl: "DBSelect",label: '客户名称Id', displayWidth: 12, visible:false,lookupParam: {"returnFieldMap":{"receiverName":"receiverName"}}},
	 	   	 { name: 'receiverName', type: 'S', length: 50,label: '客户名称', displayWidth: 12, editControl: {"type": "DBAutoComplete","lookupField": "receiverId","matchMode": "any","onGetFilterField":"doGetReceiverFilterField"}},
	         {name : 'orderDate',type : 'D',label : '下单时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15,length : 19, valueStyle: 1,required:true} 
	];
	
	DataSet.dsDataCriteria = new jslet.data.createDataset('dsDataCriteria', fldCfg, {autoRefreshHostDataset : false});
	
	//送货信息-表头属性
	fldCfg = [
	         {name : 'orderId',type : 'S',length : 15,displayWidth : 10,label : '订单ID', visible:false}, 
	         {name : 'orderCode' , type : 'S' , length : 12 , label : '订单号' , displayWidth : 12,aggraded: true}, 
	         {name : 'customerId' , type : 'N' , length : 15 , displayWidth : 12 , label : '货主名称',lookup: {dataset:"dsCustomer"}},
	         {name : 'receiverName',type : 'N',length : 20,displayWidth : 12,label : '客户名称'}, 
	         {name : 'contactor' , type : 'S' , length : 500 , displayWidth : 8 , label : '联系人'}, 
	         {name : 'contactorPhone' , type : 'S' , length : 20 , displayWidth : 10,label : '联系电话'}, 
	         {name : 'totalQuantity' , type : 'N' , length : 20 , displayWidth : 6,label : '总件数',aggraded: true},
	         {name : 'totalVolume' , type : 'N' , length : 20 , displayWidth : 6,label : '总体积(m³)',aggraded: true,scale:2},
	         {name : 'sendAddress' , type : 'S' , length : 200 , displayWidth : 20,label : '送货地址'},
	  	     {name : 'orderDate' , type : 'D' ,label : '下单时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20},
	  	     {name : 'receiveTime' , type : 'D' ,label : '要求到货时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20}
	];
		
	DataSet.dsDataDeliveryStockOutOrder = new jslet.data.createDataset('dsDataDeliveryStockOutOrder', fldCfg, {autoRefreshHostDataset : false});
	
	//送货信息详细-表头属性
	fldCfg = [
	         {name : 'orderId' , type : 'N' , label : '出库订单ID',visible:false},
	         {name : 'orderCode' , type : 'S' , label : '出库订单号',visible:false},
	         {name : 'sendOrderCode',type : 'S', length : 20 , displayWidth : 10,label : '发货单号',readOnly:true},
	 	   	 {name : 'receiverCompany', type: 'S', length: 50,label: '收货公司', displayWidth: 12,required:true},
	         {name : 'contactor',type : 'S', length : 20 , displayWidth : 10,label : '收货人' ,required:true},
	         {name : 'contactorPhone',type : 'S', length : 20 , displayWidth : 10,label : '收货人电话' ,required:true,regularExpr:/^[0-9\(\),/|\-]{0,30}$/, regularMessage:'电话格式有误'},
	         {name : 'sendCompany',type : 'S', length : 20 , displayWidth : 10,label : '送货公司' ,required:true}, 
	         {name : 'senderName',type : 'S', length : 20 , displayWidth : 10,label : '送货人' }, 
	         {name : 'senderTel',type : 'S', length : 20 , displayWidth : 10,label : '送货人电话' ,regularExpr:/^[0-9\(\),/|\-]{0,30}$/, regularMessage:'电话格式有误'},
	         {name : 'sendCompanyOrderId', type : 'S', length : 20 , displayWidth : 10,label : '送货公司单号'},
	         {name : 'sendAddress',type : 'S', length : 200 , displayWidth : 10,label : '收货地址' ,required:true}, 
	         {name : 'sendFee',type : 'N', length : 20 , displayWidth : 10,label : '送货费用' ,scale:2,regularExpr:/^[0-9]+(\.[0-9]{2})?$/, regularMessage:'只能为整数或小数点后两位'}
	];
	
	DataSet.dsDataDelivery = new jslet.data.createDataset('dsDataDelivery', fldCfg, {autoRefreshHostDataset : false});
	
	//打印表头属性
	var printFldCfg = [
	        { name: 'tenantId', type: 'N', length: 11, label: '租户id',visible:false},
		    { name: 'orderId', type: 'N', length: 11, label: '出货订单id',visible:false},
		    { name: 'goodsId', type:'N',label:'货物ID',required:false,displayWidth:10,readOnly:true},
		    { name: 'quantity', type: 'N', length: 11, label: '数量',readOnly:true,displayWidth: 10, aggraded: true},
		    { name:'operateTime', type:'D', label:'操作时间', displayWidth:10,readOnly:true},
		    { name:'operatorId', type:'N', label:'操作员ID', displayWidth:10,readOnly:true},
		    { name:'operatorName', type:'S', label:'操作名称', displayWidth:10,readOnly:true,lookupSource: "goodstypeDs"},
		    { name:'barCode', type:'S', label:'货号', displayWidth:10,readOnly:true,lookupSource: "packageTypeDs"},
		    { name:'goodsName', type:'S', label:'货物名称', displayWidth:10,readOnly:true, aggraded: true},
		    { name:'properties', type:'S', label:'货物属性', displayWidth:10,readOnly:true},
		    { name:'packageTypeId', type:'N', label:'包装类型ID', displayWidth:10,readOnly:true, aggraded: true},
		    { name:'packageTypeName', type:'S', label:'包装类型名称', displayWidth:10,readOnly:true, aggraded: true},
		    { name:'brand', type:'S', label:'品牌', displayWidth:10,readOnly:true, aggraded: true},
		    { name:'supplierName', type:'S', label:'供应商名称',readOnly:true, displayWidth:10},
		    { name:'remark', type:'S', label:'备注',readOnly:true, displayWidth:10}
	]; 
	DataSet.dsPrint = jslet.data.createDataset('dsPrint',printFldCfg);
	
	module.exports = DataSet;
	
});