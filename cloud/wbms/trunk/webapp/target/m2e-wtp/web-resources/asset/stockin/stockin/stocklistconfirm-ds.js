define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var Cache = require("bizcommon").bizcache;//引入缓存包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象

	//客户名称下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	// 业务员名称下拉框架数据集
	var salesFldCfg =[
	                 { name:"staffId",type: 'N', length: 60, displayWidth:10},
	                 { name:"staffCode",type: 'S', length: 60, displayWidth:10},
	                 { name:"staffName",type: 'S', length: 60, displayWidth:10},
	                 ];
	DataSet.dsSales = jslet.data.createDataset('dsSales', salesFldCfg, {keyField: 'staffId', codeField: 'staffCode', nameField: 'staffName', autoRefreshHostDataset:true});
	Cache.queryData("pub_staff").done(function(data){
    	if(data){
    		DataSet.dsSales.dataList(data);
    	}
    });
	
	
	//计费方式下拉框数据集
	DataSet.dsFeeType = jslet.data.createEnumDataset('dsFeeType', {'0':'标准计费','1':'指定计费'});
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'orderCode', type: 'S', length: 5000, label: '入库单号', displayWidth: 50, editControl:'DBTextArea',aggraded: true},
	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 50,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	   	{ name: 'sales', type: 'N', length: 4,label: '业务员',displayWidth: 20, lookupSource: "dsSales"},
	   	{ name: 'orderDate', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:25, readOnly:false,required: true},
		
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
	
	//定义列的表头属性
    var dsOrder = [
        { name: 'tenantId', type: 'N', length: 11, label: '租户Id',visible: false},
        { name: 'orderId', type: 'N', length: 11, label: '订单ID', visible: true},
        { name: 'orderCode', type: 'N', length: 11, label: '入库单号'},
	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 12,  lookupSource: "dsCustomer"},
	   	{ name: 'orderQuantity', type: 'N', length: 4,label: '总数量',displayWidth: 11},
	   	{ name: 'stockQuantity', type: 'N', length: 4,label: '已上架数量',displayWidth: 11},
	   	
	   	{ name: 'packageVolunme', type: 'N', length: 4,label: '总体积(CM³)',displayWidth: 8},
	    { name: 'amount', type: 'N', length: 30, label: '入库费用(元)', displayWidth: 8}, 
	   	{ name: 'feeid', type: 'N', length: 4,label: '计费方式',displayWidth: 11},
	   	{ name: 'operateTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 20},
	]; 
  
	DataSet.dsOrder = jslet.data.createDataset('dsOrder',dsOrder, {autoRefreshHostDataset : false});
	module.exports = DataSet;
});

