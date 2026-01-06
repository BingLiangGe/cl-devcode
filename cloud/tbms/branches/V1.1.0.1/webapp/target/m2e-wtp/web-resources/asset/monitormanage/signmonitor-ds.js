define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
		Cache=require("bizcommon").bizcache,
		Utils = require('common').utils,
		DataSet = {};
	
	// 寄件网点数据集（寄件）
	var sendBranchCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'innerCode',  type: 'S', length: 30, label: '网点编码', displayWidth: 10,visible:false},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.sendBranchDs = jslet.data.createDataset('sendBranchDs', sendBranchCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	
	// 目的网点数据集(寄件)
	var destinationBranchCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.destinationBranchDs = jslet.data.createDataset('destinationBranchDs', destinationBranchCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});

	// 派件网点数据集(派件)
	var deliverBranchCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'innerCode',  type: 'S', length: 30, label: '网点编码', displayWidth: 10,visible:false},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.deliverBranchDs = jslet.data.createDataset('deliverBranchDs', deliverBranchCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	
	// 寄件网点数据集（派件）
	var sendBranchCfg1 = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.sendBranchDs1 = jslet.data.createDataset('sendBranchDs1', sendBranchCfg1, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	
	// 用于表格中 lookup
	var allBranchCfg = [
   	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
   	          { name: 'innerCode',  type: 'S', length: 30, label: '网点编码', displayWidth: 10,visible:false},
   	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
   	DataSet.allBranchDs = jslet.data.createDataset('allBranchDs', allBranchCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	
	var _innerCode = Utils.getUser().innerCode;
	
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.sendBranchDs.dataList(data);
  			DataSet.sendBranchDs.fixedFilter('like([innerCode], "' + _innerCode + '%")');
			DataSet.sendBranchDs.filtered(true);
    		
    		DataSet.destinationBranchDs.dataList(data);
    		
    		DataSet.deliverBranchDs.dataList(data);
  			DataSet.deliverBranchDs.fixedFilter('like([innerCode], "' + _innerCode + '%")');
			DataSet.deliverBranchDs.filtered(true);
			
    		DataSet.sendBranchDs1.dataList(data);
    		
    		DataSet.allBranchDs.dataList(data);
    	}
    });

	// 寄件、收件客户（寄件）
	var customerFldCfg = [
              {name : 'customerId',type : 'N',length : 11,label : '客户ID', visible: false}, 
              {name : 'customerCode',type : 'N',length : 30,label : '客户编码', displayWidth:10}, 
              {name : 'customerName',type : 'S',length : 30,label : '客户名称', displayWidth:10},
              {name : 'branchCode',type : 'S',length : 30,label : '所属网点', visible: false, lookup:"allBranchDs"}];
	DataSet.senderCustomerDs = jslet.data.createDataset('senderCustomerDs', customerFldCfg, 
			{keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	
	// 寄件、收件客户（派件）
	var customerFldCfg1 = [
              {name : 'customerId',type : 'N',length : 11,label : '客户ID', visible: false}, 
              {name : 'customerCode',type : 'N',length : 30,label : '客户编码', displayWidth:10}, 
              {name : 'customerName',type : 'S',length : 30,label : '客户名称', displayWidth:10},
              {name : 'branchCode',type : 'S',length : 30,label : '所属网点', visible: false, lookup:"allBranchDs"}];
	DataSet.deliverCustomerDs = jslet.data.createDataset('deliverCustomerDs', customerFldCfg1, 
			{keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	
	// 查询数据集（寄件）
	var senderQueryFldCfg = [
	      {name: 'senderBranch',type : 'S',length : 60,label : '寄件网点', lookup: {dataset: "sendBranchDs"},editControl: {"type": "DBAutoComplete","onGetFilterField":"filterBranch"}},
	      {name: 'destinationBranch',type : 'S',length : 60,label : '目的网点', lookup: {dataset: "destinationBranchDs"},editControl: {"type": "DBAutoComplete","onGetFilterField":"filterBranch"}},
	      {name: 'senderCustomer',type : 'S',length : 60,label : '寄件客户', lookup: {dataset: "senderCustomerDs"},editControl: {"type": "DBAutoComplete","onGetFilterField":"filterCustomer"}},
	      {name: 'pickUpCustomer',type : 'S',length : 60,label : '收件客户', lookup: {dataset: "senderCustomerDs"},editControl: {"type": "DBAutoComplete","onGetFilterField":"filterCustomer"}},
	      {name: 'senderTime', type: 'D',label:'寄件时间', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss', valueStyle:1},
	];
	DataSet.senderQueryDs = jslet.data.createDataset('senderQueryDs', senderQueryFldCfg);
	
	
	// 查询数据集（派件）
	var deliverQueryFldCfg = [
 	      {name: 'deliverBranch',type : 'S',length : 60,label : '派件网点', lookup: {dataset: "deliverBranchDs"},editControl: {"type": "DBAutoComplete","onGetFilterField":"filterBranch"}},
 	      {name: 'senderBranch',type : 'S',length : 60,label : '寄件网点', lookup: {dataset: "sendBranchDs1"},editControl: {"type": "DBAutoComplete","onGetFilterField":"filterBranch"}},
 	      {name: 'senderCustomer',type : 'S',length : 60,label : '寄件客户', lookup: {dataset: "deliverCustomerDs"},editControl: {"type": "DBAutoComplete","onGetFilterField":"filterCustomer"}},
 	      {name: 'pickUpCustomer',type : 'S',length : 60,label : '收件客户', lookup: {dataset: "deliverCustomerDs"},editControl: {"type": "DBAutoComplete","onGetFilterField":"filterCustomer"}},
 	      {name: 'arrivedTime', type: 'D',label:'到货时间', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss', valueStyle:1},
 	];
 	DataSet.deliverQueryDs = jslet.data.createDataset('deliverQueryDs', deliverQueryFldCfg);
 	
 	//目的地下拉框
	var destinationFldCfg =[{ name: 'destinationCode', type: 'S', length: 30, displayWidth:10},
	                        { name: 'branchCode', type: 'S', length: 30, displayWidth:10, visible:false},
	                        { name: 'destinationName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsDestination = jslet.data.createDataset('dsDestination', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	//目的地数据集
	Cache.queryData('pub_destination').done(function(data){
		if(data){
			DataSet.dsDestination.dataList(data);
		}
	});
	
	
	
	// 数据展示主表格（寄件）
	var senderCfg = [
        { name: 'senderBranch',  type: 'S', length: 30, label: '寄件网点', displayWidth: 6 ,lookup: {dataset: "sendBranchDs"}},
        { name: 'senderTotal',  type: 'N', length: 11, label: '寄件数', urlExpr: '"javascript:queryWaybillDetail(\'" +[senderTotalWaybillNo] + "\')"', urlTarget:'_self',alignment:'center', displayWidth: 6, aggraded: true},
        { name: 'senderTotalWaybillNo',  type: 'S', length: 2000, label: '总运单数',visible: false },
        { name: 'signed', type: 'N', length: 11, label: '已签收', urlExpr: '"javascript:queryWaybillDetail(\'" +[signedWaybillNo] + "\')"', urlTarget:'_self',alignment:'center', displayWidth:6, aggraded: true},
        { name: 'signedWaybillNo',  type: 'S', length: 2000, label: '已签收运单',visible: false },
        { name: 'unsigned', type: 'N', length: 11, label: '未签收', urlExpr: '"javascript:queryWaybillDetail(\'" +[unSignedWaybillNo] + "\')"', urlTarget:'_self',alignment:'center', displayWidth:6, aggraded: true},
        { name: 'unSignedWaybillNo',  type: 'S', length: 2000, label: '未签收运单',visible: false },
  		{ name: 'signedRate',  type: 'S', length: 30, label: '签收率', displayWidth:6},
  		{ name: 'unsignedRate',  type: 'S', length: 11, label: '未签收率',   displayWidth: 6},
  	];
	DataSet.senderDs = jslet.data.createDataset('senderDs', senderCfg);
	
	// 数据展示主表格（派件）
	var deliverCfg = [
        { name: 'deliverBranch',  type: 'S', length: 30, label: '派件网点', displayWidth: 6 ,lookup: {dataset: "sendBranchDs"}},
        { name: 'arrivedTotal',  type: 'N', length: 11, label: '到货数', urlExpr: '"javascript:queryWaybillDetail(\'" +[arrivedTotalWaybillNo] + "\')"', urlTarget:'_self',alignment:'center', displayWidth: 6, aggraded: true},
        { name: 'arrivedTotalWaybillNo',  type: 'S', length: 2000, label: '到货总运单数',visible: false },
        { name: 'signed', type: 'N', length: 11, label: '已签收', urlExpr: '"javascript:queryWaybillDetail(\'" +[signedWaybillNo] + "\')"', urlTarget:'_self',alignment:'center', displayWidth:6, aggraded: true},
        { name: 'signedWaybillNo',  type: 'S', length: 2000, label: '已签收运单',visible: false },
        { name: 'unsigned', type: 'N', length: 11, label: '未签收', urlExpr: '"javascript:queryWaybillDetail(\'" +[unSignedWaybillNo] + "\')"', urlTarget:'_self',alignment:'center', displayWidth:6, aggraded: true},
        { name: 'unSignedWaybillNo',  type: 'S', length: 2000, label: '未签收运单',visible: false },
  		{ name: 'signedRate',  type: 'S', length: 30, label: '签收率', displayWidth:6},
  		{ name: 'unsignedRate',  type: 'S', length: 11, label: '未签收率',   displayWidth: 6},
  	];
	DataSet.deliverDs = jslet.data.createDataset('deliverDs', deliverCfg);
	
	// 运输方式
	var transportTypeFldCfg=[{ name: 'transportTypeId', type: 'N', length: 10},
	                         { name: 'transportTypeCode', type: 'S', length: 30},
			                 { name: 'transportTypeName', type: 'S', length: 60}];
	DataSet.dsTransportType = jslet.data.createDataset('dsTransportType', transportTypeFldCfg, {keyField: 'transportTypeId',codeField: 'transportTypeCode', nameField: 'transportTypeName',  autoRefreshHostDataset: true});
	Cache.queryData('pub_transporttype').done(function(data){
		DataSet.dsTransportType.dataList(data);
	});
	
	// 送货方式
	var shippingMethodFldCfg=[{ name: 'shippingMethodId', type: 'N', length: 10},
	                          { name: 'shippingMethodCode', type: 'S', length: 30},
			                  { name: 'shippingMethodName', type: 'S', length: 60}];
	DataSet.dsShippingMethod = jslet.data.createDataset('dsShippingMethod', shippingMethodFldCfg, {keyField: 'shippingMethodId',codeField: 'shippingMethodCode', nameField: 'shippingMethodName',  autoRefreshHostDataset: true});
	Cache.queryData('pub_shippingmethod').done(function(data){
		DataSet.dsShippingMethod.dataList(data);
	});
	
	// 收货方式
	var pickupMethodFldCfg=[{ name: 'pickupMethodId', type: 'N', length: 10},
	                        { name: 'pickupMethodCode', type: 'S', length: 30},
			                { name: 'pickupMethodName', type: 'S', length: 60}];
	DataSet.dsPickupMethod = jslet.data.createDataset('dsPickupMethod', pickupMethodFldCfg, {keyField: 'pickupMethodId',codeField: 'pickupMethodCode', nameField: 'pickupMethodName',  autoRefreshHostDataset: true});
	Cache.queryData('pub_pickupmethod').done(function(data){
		DataSet.dsPickupMethod.dataList(data);
	});
	
	// 运单货物明细数据表格
	 var wayBillFldCfg = [
	    { name: 'createTime', type: 'D', label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false},
  	   	{ name: 'wayBillNo', type: 'S', length: 50, label: '运单号', displayWidth: 10, aggraded: true, mergeSame:true, aggradedBy:'wayBillNo'},
  	   	{ name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"allBranchDs"},label: '寄件网点', displayWidth: 10},
  	   	{ name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"dsDestination"},label: '目的地', displayWidth: 10},
  	   	{ name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"allBranchDs"},label: '目的网点', displayWidth: 10},
  	   	{ name: 'receiverCustomer', type: 'S', length: 50, label: '收件客户', displayWidth: 6},
  	   	{ name: 'receiver', type: 'S', length: 50, label: '收件联系人', displayWidth: 6},
  	   	{ name: 'receiverTel', type: 'S', length: 50, label: '收件人电话', displayWidth: 10},
  	    { name: 'receiverAddress', type: 'S', length: 50, label: '收件地址', displayWidth: 10},
  	    { name: 'signedPeople', type: 'S', length: 50, label: '签收人', displayWidth: 6},
  	    { name: 'signDate', type: 'D', label: '签收时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false},
  	    { name: 'goodsName', type: 'S', length: 50, label: '货物名称', displayWidth: 10},
  		{ name: 'quantity', type: 'N', length: 10, label: '件数', displayWidth: 6, aggraded: true},
  		{ name: 'weight', type: 'N', length: 10, label: '重量', displayWidth: 6, scale:2, aggraded: true},
  		{ name: 'volume', type: 'N', length: 10, label: '体积', displayWidth: 6, scale:2, aggraded: true},
  	   	{ name: 'transportTypeId', type: 'N', length: 10, label: '运输方式', lookup: {dataset:"dsTransportType"}, displayWidth: 6},
  	   	{ name: 'pickupMethodId', type: 'N', length: 10, label: '收货方式', lookup: {dataset:"dsPickupMethod"}, displayWidth: 6},
  	   	{ name: 'shippingMethodId', type: 'N', length: 10, label: '送货方式', lookup: {dataset:"dsShippingMethod"}, displayWidth: 6},
  	]; 
  	DataSet.dsWayBill = jslet.data.createDataset('dsWayBill',wayBillFldCfg, {autoRefreshHostDataset : false});

  	module.exports = DataSet;
});