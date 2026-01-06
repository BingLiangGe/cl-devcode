/*
 * Date 2015-6-12
 * Author: abin.ge
 * Title: 到货登记
 */
define(function(require,exports,module){
	var jslet = require("jslet-ui");
	var Cache = require('bizcommon').bizcache;
	var DataSet = {};
	var data=[];
	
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
	
	//订单状态枚举数据集
	DataSet.dsInOrderState = jslet.data.createEnumDataset('dsInOrderState',{'1':'全部','2':'确认','3':'到货'});
	
	//定义查询列的表头属性arrivalRegistration
    var arrivalRegistrationCriteria = [
	   	{ name: 'orderCode', type: 'S', length: 5000, label: '订单号', displayWidth: 10, editControl:'DBTextArea'},
	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 8,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	   	{ name: 'orderDate', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
	   	{ name: 'state', type: 'N',label:'订单状态',displayWidth: 8,  lookupSource: "dsInOrderState",required: true}
	]; 
	DataSet.dsArrivalRegistrationCriteria = jslet.data.createDataset('dsArrivalRegistrationCriteria',arrivalRegistrationCriteria, {autoRefreshHostDataset : false});
   
	 //定义入库订单审核表格数据集
	 var arrivalRegistrationCfg = [
	                            { name: 'orderId', type: 'N', length: 11, label: '订单Id',visible:false ,readOnly:true},
	                            { name: 'tenantId',type: 'N', length: 11, label: '租户Id',visible:false ,readOnly:true},
	                     	   	{ name: 'orderCode', type: 'S', length: 2000, label: '订单号', displayWidth: 15, editControl:'DBTextArea',aggraded: true ,readOnly:true},
	                     	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 15,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"},readOnly:true},
	                     		{ name: 'totalQuantity', type: 'N', length: 4,label: '总件数',displayWidth: 6,aggraded: true,readOnly:true},
	                     	   	{ name: 'totalVolume', type: 'N', length: 4,label: '总体积(m³)',displayWidth: 6,aggraded: true,readOnly:true},
	                     		{ name: 'state', type: 'N', length: 4,label: '订单状态',lookup: {dataset:"dsInOrderState"},displayWidth: 6},
	                     		{ name: 'arrivedTime', type: 'D', label: '货物到达时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
	                     	   	{ name: 'orderDate', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:true,required: false },
	                     	   	{ name: 'arrivingTime', type: 'D', label: '预到时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:true,required: false},
	                     	 	{ name: 'contactor', type: 'S', length: 50,label: '联系人', displayWidth: 10},
	                    	   	{ name: 'contactTel', type: 'S', length: 50, label: '联系电话', displayWidth: 13, regularExpr:/^[0-9\(\),/|\-]{0,30}$/, regularMessage:'电话号码格式不正确'},
	                    	   	{ name: 'pickUpAddress', type: 'S', length: 30, label: '取货地址', displayWidth: 25},
	                    	   	{ name: 'remark', type: 'S', length: 30, label: '备注', displayWidth: 20},
	                     	   	]
	 DataSet.dsArrivalRegistration = jslet.data.createDataset('dsArrivalRegistration', arrivalRegistrationCfg);
	 
	//设置到货时间
	DataSet.dsOperateTime = DataSet.dsArrivalRegistration.clone('dsOperateTime', ['arrivedTime']);
	 
	 module.exports = DataSet;
});