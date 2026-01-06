define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};
	
	// 核销下拉框数据集 0-未核销；1-已核销
	DataSet.dsVerifyState = jslet.data.createEnumDataset('dsVerifyState','0:未核销,1:已核销');

	//目的网点下拉框
	var receiverBranchFldCfg =[{ name: 'branchCode', type: 'S', length: 30, displayWidth:10}, 
	                           { name: 'innerCode', type: 'S', length: 30, displayWidth:10,visible:false}, 
	                           { name: 'branchName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsReceiverBranch = jslet.data.createDataset('dsReceiverBranch', receiverBranchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});

	//目的地下拉框
	var destinationFldCfg =[{ name: 'destinationCode', type: 'S', length: 30, displayWidth:10},
	                        { name: 'destinationName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsDestination = jslet.data.createDataset('dsDestination', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});

	//寄件客户
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10},
	                      { name: 'branchCode', type: 'S', label: '网点编号', visible: false,lookup:"dsReceiverBranch"}
	                     ];
	DataSet.dsCustomerName = jslet.data.createDataset('dsCustomerName', customerFldCfg, {keyField: 'customerName', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//回付清单号
	var backPaidListNoFldCfg = [{ name: 'backPaidListNo', type: 'S', length: 10, label: '回付清单号',visible : true}];
	DataSet.dsBackPaidListNo = jslet.data.createDataset('dsBackPaidListNo', backPaidListNoFldCfg, {keyField: 'backPaidListNo',codeField: 'backPaidListNo', nameField: 'backPaidListNo',autoRefreshHostDataset: true});
	
	//员工下拉框
	var staffFldCfg=[
	                  { name: 'staffId', type: 'S', length: 10, label: '员工ID',visible : false},
	                  { name: 'staffCode', type: 'S', length: 15, label: '员工编号',visible : true},
			          { name: 'staffName', type: 'S', length: 15, label: '员工名称',visible : true},
			          { name: 'branchCode', type: 'S', label: '员工网点编号', visible: false}
			          ];
	DataSet.dsStaff = jslet.data.createDataset('dsStaff',staffFldCfg,{keyField: 'staffId',codeField: 'staffName', nameField: 'staffName',  autoRefreshHostDataset: true});
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'customerName', type: 'S', length: 60, label: '寄件客户', displayWidth: 12,lookupSource: "dsCustomerName",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
		{ name: 'backPaidListNo', type: 'S', length: 30, label: '回付清单号', displayWidth: 10,lookupSource: "dsBackPaidListNo",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBackPaidListNoFilterField"}},
		{ name: 'verifyState', type: 'N', length: 4,label: '核销状态',lookup: {dataset:"dsVerifyState"}, nullText:'全部',displayWidth: 6},
		{ name: 'createTime', type: 'D', label: '产生时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false,required: true}
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
	
	//主表属性
    var backPaidCashFldCfg = [
	    { name: 'verifyState', type: 'N', length: 4,label: '核销状态',lookup: {dataset:"dsVerifyState"}, nullText:'全部',displayWidth: 6},
	    { name: 'backPaidListNo', type: 'S', length: 30, label: '回付清单号', displayWidth: 10,aggraded: true},
	   	{ name: 'backPaidAmount', type: 'N', length: 13, label: '回付应收', displayWidth: 10, scale:2, aggraded: true},
	   	{ name: 'collectAmount', type: 'N', length: 13, label: '回付已收', displayWidth: 6, scale:2, aggraded: true},
	   	{ name: 'uncollectedAmount', type: 'N', length: 13, label: '回付未收', displayWidth: 6, scale:2, aggraded: true},
	   	{ name: 'createTime', type: 'D', label: '产生时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false},
	   	{ name: 'customerName', type: 'S', length: 60, label: '寄件客户', displayWidth: 12}
	]; 
  
	DataSet.dsBackPaidCash = jslet.data.createDataset('dsBackPaidCash',backPaidCashFldCfg, {autoRefreshHostDataset : false});
	
	//运单明细属性
    var wayBillFldCfg = [
 	   	{ name: 'senderCustomer', type: 'S', length: 50,label: '寄件客户', displayWidth: 12, editControl: {"type": "DBAutoComplete","lookupField": "senderCustomerId","onGetFilterField":"doGetCustomerFilterField"}},
	   	{ name: 'wayBillNo', type: 'S', length: 30, label: '运单号', displayWidth: 10,aggraded: true},
		{ name: 'backBillNo', type: 'S', length: 30, label: '回单号', displayWidth: 10,aggraded: true},
	   	{ name: 'backpaidAmount', type: 'N', length: 13, label: '回付应收', displayWidth: 10,aggraded: true},
 	   	{ name: 'goodsName', type: 'S', length: 100, label: '货物', displayWidth: 12},
	   	{ name: 'totalQuantity', type: 'N', length: 11, label: '件数', displayWidth: 6,aggraded: true},
 	   	{ name: 'totalVolume', type: 'N', length: 12, label: '体积(M3)', displayWidth: 6,aggraded: true},
 	   	{ name: 'totalWeight', type: 'N', length: 12, label: '重量(Kg)', displayWidth: 6,aggraded: true},
 	   	{ name: 'receiverDestination', type: 'S', length: 50, lookupSource: "dsDestination", label: '目的地', displayWidth: 6,lookupParam: {"returnFieldMap":{"receiverBranch":"branchCode"}},editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetDestinationFilterField"}},
 	   	{ name: 'receiverBranch', type: 'S', length: 50,lookupSource: "dsReceiverBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"},label: '目的网点', displayWidth: 10},
	]; 
  
	DataSet.dsWayBill = jslet.data.createDataset('dsWayBill',wayBillFldCfg, {autoRefreshHostDataset : false});
	
	//收款明细显示表头属性
	var collectFldCfg = [
   	   { name: 'backPaidListNo', type: 'S', length: 30, label: '回付清单号', displayWidth: 10,readOnly:true},
   	   { name: 'backPaidAmount', type: 'N', length: 10, scale:2, label: '回付应收', displayWidth: 10,readOnly:true},
   	   { name: 'collectAmount', type: 'N', length: 10, scale:2, label: '回付已收', displayWidth: 6,readOnly:true}
    ]; 
     
   	DataSet.dsCollect = jslet.data.createDataset('dsCollect',collectFldCfg, {autoRefreshHostDataset : false});
   	
   	//收款明细属性
	var collectOrderFldCfg = [
       { name: 'collectOrderId', type: 'N', length: 13, scale:2, label: '收款ID', displayWidth: 10,visible:false},
   	   { name: 'collectOrderNo', type: 'S', length: 30, label: '收款编号', displayWidth: 15,aggraded: true},
   	   { name: 'collectAmount', type: 'N', length: 10, scale:2, label: '收款金额', displayWidth: 10,required: true,aggraded: true},
	   { name: 'collectTime', type: 'D', label: '收款时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false},
   	   { name: 'collector', type: 'N', length: 13, label: '经手人', displayWidth: 8,lookupSource: "dsStaff",required: true},
   	   { name: 'customerName', type: 'S', length: 13, label: '客户名称', displayWidth: 6,visible:false},
   	   { name: 'billNo', type: 'S', length: 13, label: '单号', displayWidth: 6,visible:false}
    ]; 
     
   	DataSet.dsCollectOrder = jslet.data.createDataset('dsCollectOrder',collectOrderFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});