define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Clui = require('clui'),
	    BizCache = require("bizcommon").bizcache;//引入缓存包;
		
	// 定义数据集对象
	var DataSet = {};
	
	// 数据类型下拉框数据集 10-已入库，20-运输中，30-短驳中，40-配送中，50-已签收
	DataSet.dsState = jslet.data.createEnumDataset('dsState','10:已入库,20:运输中,30:短驳中,40:配送中,50:已签收');
	DataSet.dsAuditState = jslet.data.createEnumDataset('dsAuditState','0:未审核');
	
	//寄件网点下拉框
	var senderBranchFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
	                        { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
				            { name: 'branchName', type: 'S', length: 15, label: '网点名称',visible : true}
				           ];
	DataSet.dsSenderBranch = jslet.data.createDataset('dsSenderBranch',senderBranchFldCfg,{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',  autoRefreshHostDataset: true});
	
	//寄件客户/收件客户下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//目的地下拉框
	var destinationFldCfg =[{ name: 'destinationCode', type: 'S', length: 30, displayWidth:10},
	                        { name: 'branchCode', type: 'S', length: 30, displayWidth:10, visible:false},
	                        { name: 'destinationName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsDestination = jslet.data.createDataset('dsDestination', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});

	//当前位置网点/目的网点下拉框
	var branchFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
			          { name: 'branchName', type: 'S', length: 15, label: '网点名称',visible : true}
			          ];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',branchFldCfg,{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',  autoRefreshHostDataset: true});
	
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'wayBillNo', type: 'S', length: 5000, label: '运单号', displayWidth: 10, editControl:'DBTextArea'},
	   	{ name: 'senderBranch', type: 'S', length: 50, lookupSource: "dsSenderBranch", editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"},label: '寄件网点', displayWidth: 10},
	   	{ name: 'senderCustomerId', type: 'S', length: 50, lookupSource: "dsCustomer", editControl: "DBSelect",label: '寄件客户', displayWidth: 12, visible:false,lookupParam: {"returnFieldMap":{"senderCustomer":"customerName"}}},
	   	{ name: 'senderCustomer', type: 'S', length: 50,label: '寄件客户', displayWidth: 12, editControl: {"type": "DBAutoComplete","lookupField": "senderCustomerId","onGetFilterField":"doGetCustomerFilterField"}},
	   	{ name: 'senderTel', type: 'S', length: 30, label: '寄件人电话', displayWidth: 10, regularExpr:/^[0-9\(\),/|\-]{0,30}$/, regularMessage:'电话号码格式不正确'},
	   	{ name: 'createTime', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:false,required: true},
	   	{ name: 'receiverDestination', type: 'S', length: 50, lookupSource: "dsDestination", label: '目的地', displayWidth: 6,lookupParam: {"returnFieldMap":{"receiverBranch":"branchCode"}},editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetDestinationFilterField"}},
	   	{ name: 'receiverBranch', type: 'S', length: 50, lookupSource: "dsBranch", editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"},label: '目的网点', displayWidth: 10},
	   	{ name: 'state', type: 'N', length: 4,label: '运单状态',lookup: {dataset:"dsState"}, nullText:'(空)',displayWidth: 6},
	   	{ name: 'receiverCustomerId', type: 'S', length: 50, lookupSource: "dsCustomer", editControl: "DBSelect",label: '收件客户', displayWidth: 12, visible:false,lookupParam: {"returnFieldMap":{"receiverCustomer":"customerName"}}},
	   	{ name: 'receiverCustomer', type: 'S', length: 50,label: '收件客户', displayWidth: 12,editControl: {"type": "DBAutoComplete","lookupField": "receiverCustomerId","onGetFilterField":"doGetCustomerFilterField"}},
	   	{ name: 'receiverTel', type: 'S', length: 50, label: '收件人电话', displayWidth: 10, regularExpr:/^[0-9\(\),/|\-]{0,30}$/, regularMessage:'电话号码格式不正确'},
	   	{ name: 'auditState', type: 'N', length: 4,label: '审核状态',lookup: {dataset:"dsAuditState"}, nullText:'(空)',displayWidth: 6},
	   	{ name: 'branchCode', type: 'S', length: 50,label: '操作网点', displayWidth: 10,visible:false}
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', criteriaFldCfg, {autoRefreshHostDataset : false});
	
	
	// 支付方式
	var payMethodFldCfg=[{ name: 'payMethodId', type: 'N', length: 10},
	                     { name: 'payMethodCode', type: 'S', length: 30},
			             { name: 'payMethodName', type: 'S', length: 60}];
	DataSet.dsPayMethod = jslet.data.createDataset('dsPayMethod', payMethodFldCfg, {keyField: 'payMethodId',codeField: 'payMethodCode', nameField: 'payMethodName',  autoRefreshHostDataset: true});
	BizCache.queryData('pub_paymethod').done(function(data){
		DataSet.dsPayMethod.dataList(data);
	});
	
	// 运输方式
	var transportTypeFldCfg=[{ name: 'transportTypeId', type: 'N', length: 10},
	                         { name: 'transportTypeCode', type: 'S', length: 30},
			                 { name: 'transportTypeName', type: 'S', length: 60}];
	DataSet.dsTransportType = jslet.data.createDataset('dsTransportType', transportTypeFldCfg, {keyField: 'transportTypeId',codeField: 'transportTypeCode', nameField: 'transportTypeName',  autoRefreshHostDataset: true});
	BizCache.queryData('pub_transporttype').done(function(data){
		DataSet.dsTransportType.dataList(data);
	});
	
	// 送货方式
	var shippingMethodFldCfg=[{ name: 'shippingMethodId', type: 'N', length: 10},
	                          { name: 'shippingMethodCode', type: 'S', length: 30},
			                  { name: 'shippingMethodName', type: 'S', length: 60}];
	DataSet.dsShippingMethod = jslet.data.createDataset('dsShippingMethod', shippingMethodFldCfg, {keyField: 'shippingMethodId',codeField: 'shippingMethodCode', nameField: 'shippingMethodName',  autoRefreshHostDataset: true});
	BizCache.queryData('pub_shippingmethod').done(function(data){
		DataSet.dsShippingMethod.dataList(data);
	});
	
	// 收货方式
	var pickupMethodFldCfg=[{ name: 'pickupMethodId', type: 'N', length: 10},
	                        { name: 'pickupMethodCode', type: 'S', length: 30},
			                { name: 'pickupMethodName', type: 'S', length: 60}];
	DataSet.dsPickupMethod = jslet.data.createDataset('dsPickupMethod', pickupMethodFldCfg, {keyField: 'pickupMethodId',codeField: 'pickupMethodCode', nameField: 'pickupMethodName',  autoRefreshHostDataset: true});
	BizCache.queryData('pub_pickupmethod').done(function(data){
		DataSet.dsPickupMethod.dataList(data);
	});
	
	// 取件人
	var pickupUserFldCfg=[{ name: 'staffId', type: 'N', length: 10},
	                      { name: 'staffCode', type: 'S', length: 30},
			              { name: 'staffName', type: 'S', length: 60}];
	DataSet.dsPickupUser = jslet.data.createDataset('dsPickupUser', pickupUserFldCfg, {keyField: 'staffId',codeField: 'staffCode', nameField: 'staffName',  autoRefreshHostDataset: true});
	BizCache.queryData('pub_staff').done(function(data){
		DataSet.dsPickupUser.dataList(data);
	});
	
	//定义列的表头属性 
	var wayBillFldCfg = [
	   	{ name: 'wayBillNo', type: 'S', length: 5000, label: '运单号', displayWidth: 10, editControl:'DBTextArea',aggraded: true},
	   	{ name: 'orderNo', type: 'S', length: 500, label: '订单号', displayWidth: 10,visible:false},
	   	{ name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"dsSenderBranch"},editControl:'DBAutoComplete',label: '寄件网点', displayWidth: 10},
	   	{ name: 'senderCustomer', type: 'S', length: 50, label: '寄件客户', displayWidth: 12},
	   	{ name: 'senderTel', type: 'S', length: 30, label: '寄件人电话', displayWidth: 10},
	   	{ name: 'createTime', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12, length : 19},
	   	{ name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"dsDestination"},editControl:'DBAutoComplete',label: '目的地', displayWidth: 6},
	   	{ name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"dsBranch"},editControl:'DBAutoComplete',label: '目的网点', displayWidth: 10},
	   	{ name: 'branchCode', type: 'S', length: 30,lookup: {dataset:"dsBranch"}, label: '当前位置', displayWidth: 8},
	   	{ name: 'state', type: 'N', length: 4,label: '运单状态',lookup: {dataset:"dsState"}, nullText:'(空)',displayWidth: 6},
	   	{ name: 'receiverCustomer', type: 'S', length: 50,label: '收件客户', displayWidth: 12},
	   	{ name: 'receiver', type: 'S', length: 50, label: '收件联系人', displayWidth: 8},
	   	{ name: 'receiverTel', type: 'S', length: 50, label: '收件人电话', displayWidth: 10},
		{ name: 'auditState', type: 'N', length: 4,label: '审核状态',lookup: {dataset:"dsAuditState"}, nullText:'(空)',displayWidth: 6},
		{ name: 'totalQuantity', type: 'N', length: 13, scale:2, label: '件数', displayWidth: 6,aggraded: true},
		{ name: 'totalFreight', type: 'N', length: 13, scale:2, label: '运费', displayWidth: 6,aggraded: true},
	   	{ name: 'totalInsurance', type: 'N', length: 13, scale:2, label: '保费', displayWidth: 6,aggraded: true},
	   	{ name: 'otherFee', type: 'N', length: 13, scale:2, label: '其他费用', displayWidth: 6,aggraded: true},
	   	{ name: 'remark', type: 'S', length: 200, label: '运单备注', displayWidth: 12},
	   	{ name: 'pickupState', type: 'N', length: 200, label: '绑定状态', displayWidth: 6,visible:false},
	   	{ name: 'prepaidAmount', type: 'N', length: 10, scale:2, label: '寄付金额', displayWidth: 6,aggraded: true},
	   	{ name: 'prepaidPayMethod', type: 'N', length: 10, label: '支付方式', lookup: {dataset:"dsPayMethod"}, displayWidth: 6},
	   	{ name: 'collectAmount', type: 'N', length: 10, scale:2, label: '到付金额', displayWidth: 6,aggraded: true},
	   	{ name: 'backpaidAmount', type: 'N', length: 10, scale:2, label: '回付金额', displayWidth: 6,aggraded: true},
	   	{ name: 'totalAmount', type: 'N', length: 10, scale:2, label: '合计金额', displayWidth: 10, aggraded: true},
	   	{ name: 'transportTypeId', type: 'N', length: 10, label: '运输方式', lookup: {dataset:"dsTransportType"}, displayWidth: 6},
	   	{ name: 'shippingMethodId', type: 'N', length: 10, label: '送货方式', lookup: {dataset:"dsShippingMethod"}, displayWidth: 6},
	   	{ name: 'pickupMethodId', type: 'N', length: 10, label: '收货方式', lookup: {dataset:"dsPickupMethod"}, displayWidth: 6},
	   	{ name: 'goodsPayment', type: 'N', length: 10, scale:2, label: '代收货款', displayWidth: 6, aggraded: true},
	   	{ name: 'pickupUserId', type: 'N', length: 10, label: '取件人', lookup: {dataset:"dsPickupUser"}, displayWidth: 6},
	   	{ name: 'releaseCondition', type: 'N', length: 200, label: '放货条件', displayWidth: 10},
	   	{ name: 'backBillNo', type: 'S', length: 30, label: '回单号', displayWidth: 6},
	   	{ name: 'backBillRemark', type: 'S', length: 200, label: '回单备注', displayWidth: 10},
	   	{ name: 'paymentState', type: 'S', length: 30, label: '货款状态', displayWidth: 10},
	   	{ name: 'createBranch', type: 'S', visible:false}
	]; 
	DataSet.dsWayBill = jslet.data.createDataset('dsWayBill',wayBillFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});