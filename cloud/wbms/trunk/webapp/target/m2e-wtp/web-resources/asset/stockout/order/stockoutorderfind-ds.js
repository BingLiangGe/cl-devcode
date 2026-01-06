/**
 * Title: 入库订单查询 数据模板js文件
 * Author: arvin.yang 
 * Date: 2015-05-13
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	// 定义数据集对象
	var DataSet = {};
	
	
	
	// 数据类型下拉框数据集 1-制单，2-确认，3-拣货中，4-已拣货，5-出库
	DataSet.dsState = jslet.data.createEnumDataset('state','1:制单,2:确认,3:拣货中,4:已拣货,5:出库,6:已取消');
	
	//委托客户与收货客户下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'tenantId', type: 'N' , visible:false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//所属仓库下拉框
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 11, displayWidth:10, visible:false},
	                     { name: 'branchName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	//包装类型数据源
	var packageTypeFldCfg =[{ name: 'packageTypeId', type: 'N', visible:false},
	         { name: 'packageTypeCode', type: 'S'},
	         { name: 'packageTypeName', type: 'S'}];
	DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs', packageTypeFldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeCode', nameField: 'packageTypeName', autoRefreshHostDataset:true});

	//收件客户（客户信息）
	var receiverFldCfg =[{ name: 'receiverId', type: 'N', length: 11 , visible:false},
	                     { name: 'receiverCode', type: 'S', length: 30,displayWidth:5 },
	                     { name: 'receiverName', type: 'S', length: 60 , displayWidth:10 },
	                     { name: 'customerId', type: 'N', length: 11 , visible:false}];
	DataSet.dsReceiver = jslet.data.createDataset('dsReceiver', receiverFldCfg, {keyField: 'receiverId', codeField: 'receiverCode', nameField: 'receiverName', autoRefreshHostDataset:true});
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'orderCode', type: 'S', length: 5000, label: '订单号', displayWidth: 10, editControl:'DBTextArea'},
	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
		{ name: 'receiverId', type: 'S', length: 50, lookupSource: "dsReceiver", editControl: {"type": "DBAutoComplete","lookupField": "receiverId","matchMode": "any","onGetFilterField":"doGetReceiverFilterField"},label: '收货客户', displayWidth: 12, visible:false,lookupParam: {"returnFieldMap":{"receiverName":"receiverName"}}},
	   	{ name: 'receiverName', type: 'S', length: 50,label: '客户名称', displayWidth: 12, editControl: {"type": "DBAutoComplete","lookupField": "receiverId","matchMode": "any","onGetFilterField":"doGetReceiverFilterField"}},
	   	{ name: 'state', type: 'N', length: 4,label: '订单状态',lookup: {dataset:"state"}, nullText:'全部',displayWidth: 6},
	   	{ name: 'sendAddress', type: 'S', length: 30, label: '送货地址', displayWidth: 10, visible : false},
	   	{ name: 'orderDate', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:false,required: false},
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
	
	//定义列的表头属性
    var stockOutOrderFldCfg = [
        { name: 'orderId', type: 'N', length: 11, label: '订单Id',visible:false},
	   	{ name: 'orderCode', type: 'S', length: 2000, label: '订单号', displayWidth: 15, editControl:'DBTextArea',aggraded: true},
	    { name: 'customerId', type: 'N', length: 30, label: '货主名称', required: true, displayWidth: 12, 
	    	//lookup: {dataset:"dsCustomer"}, editControl: "DBAutoComplete"
	    	lookupParam:{ returnFieldMap:{customerName: 'customerName'}},
			lookupSource : "dsCustomer",
			editControl: "DBAutoComplete"
	    },
	    { name: 'customerName', type: 'S', length: 30, label: '货主名称', required: false, displayWidth: 12,visible:false},
	   	
	    { name: 'receiverId', type: 'N', length: 30, label: '客户名称', required: true, displayWidth: 12, 
	    	//lookup: {dataset:"dsReceiver"}, editControl: "DBAutoComplete"
    		lookupParam:{ returnFieldMap:{receiverName: 'receiverName'}},
			lookupSource : "dsReceiver",
			editControl: "DBAutoComplete"
		},
		{ name: 'receiverName', type: 'S', length: 50,label: '客户名称', displayWidth: 12},
		   
	    { name: 'contactor', type: 'S', length: 50,label: '联系人', displayWidth: 6},
	   	{ name: 'contactorPhone', type: 'S', length: 50, label: '联系电话', displayWidth: 10, regularExpr:/^[0-9\(\),/|\-]{0,30}$/, regularMessage:'电话号码格式不正确'},
	   	{ name: 'totalQuantity', type: 'N', length: 4,label: '总件数',displayWidth: 6,aggraded: true},
	   	{ name: 'totalVolume', type: 'N', length: 4,label: '总体积(m³)',displayWidth: 6,aggraded: true,scale: 2},
	   	{ name: 'state', type: 'N', length: 4,label: '订单状态',lookup: {dataset:"state"},displayWidth: 6},
	   	{ name: 'sendAddress', type: 'S', length: 30, label: '送货地址', displayWidth: 15},
	   	{ name: 'orderDate', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false,required: true},
	   	{ name: 'receiveTime', type: 'D', label: '要求到货时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false,required: true},
	   	{ name: 'remark', type:'S', label:'备注', displayWidth:10,readOnly:true}
	]; 
  
	DataSet.dsQueryStockOutOrder = jslet.data.createDataset('dsQueryStockOutOrder',stockOutOrderFldCfg, {autoRefreshHostDataset : true});
	
	//定义商品明细的表头属性
	var goodsTblFldCfg = [
	        { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false},
	        { name: 'img',  type: 'S', length: 15, label: '图片', fixedValue: '<img style="width:50px;height:50px" src="viewsonic.jpg"></img>', displayWidth: 8, alignment:"center", readOnly: true},
		    { name: 'orderId', type: 'N', length: 2, label: '出货订单id',visible:false},
		    { name: 'goodsId', type: 'N', length: 40, label: '货物id',visible:false},
		    { name: 'goodsCode', type:'S',label:'货物代码',required:false,displayWidth:10,readOnly:true},
		    { name: 'goodsName', type:'S', label:'货物名称', displayWidth:10,readOnly:true},
		    { name: 'barCode', type:'S', label:'货号', displayWidth:10,readOnly:true },
		    { name: 'quantity', type: 'N', length: 40, label: '出货数量',readOnly:true,displayWidth: 10, aggraded: true},
		    { name: 'brand', type:'S', label:'品牌', displayWidth:10,readOnly:true },
		    { name: 'packageTypeId', type:'N', label:'包装类型', displayWidth:10,readOnly:true,lookupSource: "packageTypeDs"},
		    { name: 'unitWeight', type:'N', label:'单件重量(kg)', displayWidth:10,readOnly:true, aggraded: true,scale: 2},
		    { name: 'unitVolume', type:'N', label:'单件体积(m³)', displayWidth:10,readOnly:true, aggraded: true,scale: 2},
		    { name: 'remark', type:'S', label:'备注', displayWidth:10,readOnly:true},
		    { name: 'supplierName', type:'S', label:'供应商名称',readOnly:true, displayWidth:10},
		    { name: 'customerId', type:'N', label:'所属客户',readOnly:true, displayWidth:10},
		    { name: 'goodsTypeId', type: 'N', label: '类型', displayWidth: 10 ,readOnly: true},
		    { name: 'lotNo', type: 'S', length: 40, label: '批次号',displayWidth: 15,readOnly:true}
	    
	]; 
	DataSet.orderGoodsDs = jslet.data.createDataset('orderGoodsDs',goodsTblFldCfg);
	
	orderGoodsTblCfg = { type: "DBTable", dataset: "orderGoodsDs",hasSelectCol:false,rowHeight: 52 ,  hasSeqCol: true,onlySpecifiedCol: false, readOnly:true};
	
	module.exports = DataSet;
});