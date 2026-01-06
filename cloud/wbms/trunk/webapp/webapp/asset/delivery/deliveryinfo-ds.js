/*
 * Title: dataset 
 * Author: fly.wen 
 * Date: 2015-05-13
 */
define(function(require,exports,module){
	
	var fldCfg=[] ,// 定义dataset结构对象
		$ = require("$"),
		Clui = require("clui"),
		DataSet = {} ;// 定义数据集对象
	
	//委托客户下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//货物类型数据源
	fldCfg =[{ name: 'goodsTypeId', type: 'N', visible:false},
	         { name: 'goodsTypeCode', type: 'S'},
	         { name: 'goodsTypeName', type: 'S'}];
	DataSet.goodstypeDs = jslet.data.createDataset('goodstypeDs', fldCfg, {keyField: 'goodsTypeId', codeField: 'goodsTypeCode', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
	
	//包装类型数据源
	fldCfg =[{ name: 'packageTypeId', type: 'N', visible:false},
	         { name: 'packageTypeCode', type: 'S'},
	         { name: 'packageTypeName', type: 'S'}];
	DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs', fldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeCode', nameField: 'packageTypeName', autoRefreshHostDataset:true});
	
	//送货查询条件-表头属性
	fldCfg = [ 
	         {name : 'sendOrderCode',type : 'S',length : 5000,displayWidth : 8,label : '发货单号', editControl:'DBTextArea'}, 
	         {name : 'orderCode',type : 'S',length : 20,displayWidth : 10,label : '订单号' }, 
	         {name : 'customerId',type : 'S',length : 20,displayWidth : 10,label : '货主名称',lookupSource: "customerDs", editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}, regularMessage:'请选择正确货主名称'}, 
	         {name : 'receiverCompany',type : 'S',length : 20,displayWidth : 10,label : '收货公司' },
	         {name : 'contactor',type : 'S',length : 20,displayWidth : 10,label : '收货人' }, 
	         {name : 'contactorPhone',type : 'S',length : 11,displayWidth : 10,label : '收货人电话' }, 
	         {name : 'operateTime',type : 'D',label : '发货时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15,length : 19, valueStyle: 1,required:true} 
	];
	
	DataSet.dsDataCriteria = new jslet.data.createDataset('dsDataCriteria', fldCfg, {autoRefreshHostDataset : false});
	
	//送货信息-表头属性
	fldCfg = [
	         {name : 'sendOrderId',type : 'S',length : 15,displayWidth : 10,label : '发货单号ID'}, 
	         {name : 'sendOrderCode',type : 'S',length : 30,displayWidth : 12,label : '发货单号',aggraded: true}, 
	         {name : 'orderId',type : 'N',length : 15,displayWidth : 10,label : '订单ID'}, 
	         {name : 'orderCode' , type : 'S' , length : 50 , label : '订单号' , displayWidth : 12}, 
	         {name : 'customerId' , type : 'S' , length : 15 , displayWidth : 12 , label : '货主名称',lookup: {dataset:"customerDs"} , valueStyle: 2}, 
	         {name : 'receiverCompany',type : 'S',length : 20,displayWidth : 12,label : '收货公司' },
	         {name : 'totalQuantity' , type : 'N' , length : 20 , displayWidth : 6,label : '总件数',aggraded: true},
	         {name : 'contactor' , type : 'S' , length : 500 , displayWidth : 8 , label : '收货人'}, 
	         {name : 'contactorPhone' , type : 'S' , length : 20 , displayWidth : 10,label : '收货人电话'}, 
	         {name : 'sendCompany',type : 'S',length : 20,displayWidth : 12,label : '送货公司' },
	         {name : 'senderName' , type : 'S' , length : 500 , displayWidth : 8 , label : '送货人'},
	         {name : 'senderTel' , type : 'S' , length : 20 , displayWidth : 10,label : '送货人电话'},
	         {name : 'sendCompanyOrderId' , type : 'S' , length : 15 , displayWidth : 12,label : '送货公司单号'},
	         {name : 'sendFee' , type : 'S' , length : 15 , displayWidth : 6,label : '送货费用'}, 
	         {name : 'sendAddress' , type : 'S' , length : 20 , displayWidth : 20,label : '送货地址'},
	         {name : 'operateTime' , type : 'D' ,label : '发货时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20}, 
	         {name : 'remark' , type : 'S' , length : 200 , displayWidth : 10,label : '备注'},
	         {name : 'state' , type : 'N' , length : 4 , displayWidth : 10,label : '出库订单状态'}
	];
		
	DataSet.dsDataDeliveryStockOutOrder = new jslet.data.createDataset('dsDataDeliveryStockOutOrder', fldCfg, {autoRefreshHostDataset : false});
	
	
	//送货信息登记的详细-表头属性
	fldCfg = [
	         {name : 'sendOrderId',type : 'S',length : 15,displayWidth : 10,label : '发货单号ID'}, 
	         {name : 'orderId' , type : 'N' , label : '出库订单ID',visible:false},
	         {name : 'orderCode' , type : 'S' , label : '出库订单号',visible:false},
	         {name : 'sendOrderCode',type : 'S', length : 20 , displayWidth : 10,label : '发货单号',readOnly:true},
	 	   	 {name : 'receiverCompany', type: 'S', length: 50,label: '收货公司', displayWidth: 12,required:true},
	         {name : 'contactor',type : 'S', length : 20 , displayWidth : 10,label : '收货人' ,required:true},
	         {name : 'contactorPhone',type : 'S', length : 20 , displayWidth : 10,label : '收货人电话' ,required:true,regularExpr:/^((0\d{2,3}\-?\d{7,8})|(13[0-9]|15[0|1|2|3|5|6|7|8|9]|18[0-9])\d{8})$/, regularMessage:'电话格式有误'},
	         {name : 'sendCompany',type : 'S', length : 20 , displayWidth : 10,label : '送货公司' ,required:true}, 
	         {name : 'senderName',type : 'S', length : 20 , displayWidth : 10,label : '送货人' }, 
	         {name : 'senderTel',type : 'S', length : 20 , displayWidth : 10,label : '送货人电话' ,regularExpr:/^((0\d{2,3}\-?\d{7,8})|(13[0-9]|15[0|1|2|3|5|6|7|8|9]|18[0-9])\d{8})$/, regularMessage:'电话格式有误'},
	         {name : 'sendCompanyOrderId', type : 'S', length : 20 , displayWidth : 10,label : '送货公司单号'},
	         {name : 'sendAddress',type : 'S', length : 20 , displayWidth : 10,label : '收货地址' ,required:true}, 
	         {name : 'sendFee',type : 'N', length : 20 , displayWidth : 10,label : '送货费用' ,scale:2,regularExpr:/^[0-9]+(\.[0-9]{2})?$/, regularMessage:'只能为整数或小数点后两位'},
	         {name : 'updateState' , type : 'N' , length : 4 , displayWidth : 10,label : '判断是否修改状态'}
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