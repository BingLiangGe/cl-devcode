define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};
	
	//装箱人
	var staffFldCfg =[{ name: 'staffId', type: 'N', length: 11, displayWidth:10, visible:false},
                     { name: 'staffName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsStaff = jslet.data.createDataset('dsStaff', staffFldCfg, {keyField: 'staffId', codeField: 'staffName', nameField: 'staffName', autoRefreshHostDataset:true});
	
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
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'orderCode', type: 'S', length: 5000, label: '订单号', displayWidth: 10, editControl:'DBTextArea'},
	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
		{ name: 'receiverId', type: 'S', length: 50, lookupSource: "dsReceiver", editControl: "DBSelect",label: '客户名称Id', displayWidth: 12, visible:false,lookupParam: {"returnFieldMap":{"receiverName":"receiverName"}}},
	   	{ name: 'receiverName', type: 'S', length: 50,label: '客户名称', displayWidth: 12, editControl: {"type": "DBAutoComplete","lookupField": "receiverId","matchMode": "any","onGetFilterField":"doGetReceiverFilterField"}},
	   	{ name: 'orderDate', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:false,required: true},
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
	
	//定义列的表头属性
    var stockOutOrderFldCfg = [
        { name: 'orderId', type: 'N', length: 11, label: '订单Id',visible:false},
	   	{ name: 'orderCode', type: 'S', length: 2000, label: '订单号', displayWidth: 15, editControl:'DBTextArea',aggraded: true},
	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	   	{ name: 'receiverName', type: 'S', length: 50,label: '客户名称', displayWidth: 12},
	   	{ name: 'contactor', type: 'S', length: 50,label: '联系人', displayWidth: 6},
	   	{ name: 'contactorPhone', type: 'S', length: 50, label: '联系电话', displayWidth: 10, regularExpr:/^[0-9\(\),/|\-]{0,30}$/, regularMessage:'电话号码格式不正确'},
	   	{ name: 'totalQuantity', type: 'N', length: 4,label: '总件数',displayWidth: 6,aggraded: true},
	   	{ name: 'totalVolume', type: 'N', length: 4,label: '总体积(m³)',displayWidth: 6,aggraded: true},
	   	{ name: 'sendAddress', type: 'S', length: 30, label: '送货地址', displayWidth: 15},
	   	{ name: 'orderDate', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false},
	   	{ name: 'deliveryTime', type: 'D', label: '要求到货时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false},
	   	{ name: 'remark', type: 'S', length: 200,label: '备注', displayWidth: 12}
	]; 
  
	DataSet.dsStockOutOrder = jslet.data.createDataset('dsStockOutOrder',stockOutOrderFldCfg, {autoRefreshHostDataset : false});
	
	//装箱打印表头属性
	var packScanFldCfg = [
	        { name: 'tenantId', type: 'N', length: 11, label: '租户id',visible:false},
		    { name: 'orderId', type: 'N', length: 11, label: '出货订单id',visible:false},
		    { name: 'cartonNo', type: 'S', length: 30, label: '箱号',visible:false},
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
	DataSet.dsPackScan = jslet.data.createDataset('dsPackScan',packScanFldCfg);
	
	module.exports = DataSet;
});