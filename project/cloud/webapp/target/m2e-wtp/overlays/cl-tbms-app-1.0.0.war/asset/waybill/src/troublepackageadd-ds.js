define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	
	// 定义数据集对象
	var DataSet = {};
	
	//登录网点
	fldCfg = [ 
	         {name : 'branchName',type : 'S',length : 25,label : '网点名称'}, 
	         {name : 'branchCode',type : 'S',length : 25,label : '网点编号'}
	];
		
	DataSet.dsSubBranch = new jslet.data.createDataset('dsSubBranch', fldCfg,
			     {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset: true}
	);
	
	//接收网点
	var receiveBranchCodeFldCfg = [{ name: 'branchName', type: 'S', length: 10, label: '接收网点名称',visible : true},
	                               { name: 'branchCode', type: 'S', length: 12, label: '接收网点编号',visible : false}];
	DataSet.dsReceiveBranchCode = jslet.data.createDataset('dsReceiveBranchCode', receiveBranchCodeFldCfg, {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',autoRefreshHostDataset: true});
	
	//问题件类型
	var troubleTypeIdFldCfg = [{ name: 'troubleTypeCode', type: 'S', length: 10, label: '问题件类型编号',visible : true},
	                           { name: 'troubleTypeName', type: 'S', length: 12, label: '问题件类型名称',visible : false}];
	DataSet.dsTroubleTypeId = jslet.data.createDataset('dsTroubleTypeId', troubleTypeIdFldCfg, {keyField: 'troubleTypeCode',codeField: 'troubleTypeName', nameField: 'troubleTypeName', autoRefreshHostDataset: true});
		
	//目的网点
	var receiverBranchFldCfg =[{ name: 'branchName', type: 'S', length: 30},{ name: 'branchCode', type: 'S', length: 30}];
	DataSet.dsReceiverBranch = jslet.data.createDataset('dsReceiverBranch', receiverBranchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	
	//运输类型
	var transportTypeIdFldCfg = [ 
		         {name : 'transportTypeName',type : 'S',length : 25,label : '运输类型名称'}, 
		         {name : 'transportTypeId',type : 'N',length : 25,label : '运输类型ID'}
		];
			
	DataSet.dsTransportTypeId = new jslet.data.createDataset('dsTransportTypeId', transportTypeIdFldCfg,
			     {keyField: 'transportTypeId',codeField: 'transportTypeId', nameField: 'transportTypeName', autoRefreshHostDataset: true}
	);
	
	//送货方式
	var shippingMethodIdFldCfg = [ 
		         {name : 'shippingMethodName',type : 'S',length : 25,label : '送货方式名称'}, 
		         {name : 'shippingMethodId',type : 'N',length : 25,label : '送货方式ID'}
		];
			
	DataSet.dsShippingMethodId = new jslet.data.createDataset('dsShippingMethodId', shippingMethodIdFldCfg,
			     {keyField: 'shippingMethodId',codeField: 'shippingMethodId', nameField: 'shippingMethodName', autoRefreshHostDataset: true}
	);
	
	//收货方式
	var pickupMethodIdFldCfg = [ 
		         {name : 'pickupMethodName',type : 'S',length : 25,label : '收货方式名称'}, 
		         {name : 'pickupMethodId',type : 'N',length : 25,label : '收货方式ID'}
		];
			
	DataSet.dsPickupMethodId = new jslet.data.createDataset('dsPickupMethodId', pickupMethodIdFldCfg,
			     {keyField: 'pickupMethodId',codeField: 'pickupMethodId', nameField: 'pickupMethodName', autoRefreshHostDataset: true}
	);
	
	//计算方式
	var calfeeModeFldCfg =[{ name: 'weighingMethodName', type: 'S', length: 30},{ name: 'weighingMethodId', type: 'N', length: 30}];
	DataSet.dsCalfeeMode = jslet.data.createDataset('dsCalfeeMode', calfeeModeFldCfg, {keyField: 'weighingMethodId', codeField: 'weighingMethodName', nameField: 'weighingMethodName', autoRefreshHostDataset:true});
	
	//包装
	var packageTypeIdFldCfg =[{ name: 'packageTypeName', type: 'S', length: 30},{ name: 'packageTypeId', type: 'N', length: 30}];
	DataSet.dsPackageTypeId = jslet.data.createDataset('dsPackageTypeId', packageTypeIdFldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeName', nameField: 'packageTypeName', autoRefreshHostDataset:true});
	
	//货物类型
	var goodsTypeIdFldCfg =[{ name: 'goodsTypeName', type: 'S', length: 30},{ name: 'goodsTypeId', type: 'N', length: 30}];
	DataSet.dsGoodsTypeId = jslet.data.createDataset('dsGoodsTypeId', goodsTypeIdFldCfg, {keyField: 'goodsTypeId', codeField: 'goodsTypeName', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
	
	// 问题件登记主数据集
	var troublePackageFldCfg =[{ name: 'troublePackageId', type: 'N', length: 11, displayWidth: 10, label: '问题件ID', visible : false},
	                           { name: 'tenantId', type: 'N', length: 11, displayWidth: 10, label: '租户ID', visible : false},
	                           { name: 'bookBranchCode', type: 'S', length: 30, displayWidth: 10, label: '登录网点',lookup: {dataset:"dsSubBranch"}, required: true,readOnly:true},
	                           { name: 'booker', type: 'N', length: 11, displayWidth: 10, label: '登记人编号', visible : false},
	                           { name: 'bookTime', type: 'D', label: '登记时间', displayFormat:'yyyy-MM-dd hh:mm:ss',visible : false},
		                       { name: 'wayBillNo', type: 'S', length: 30, displayWidth: 10, label: '运单号', required: true},
		                       { name: 'receiveBranchCode', type: 'S', length: 30,label: '接收网点', lookup: {dataset: 'dsReceiveBranchCode'},required: true},     
		                       { name: 'troubleTypeId', type: 'S', length: 11,label: '问题件类型', displayWidth: 10,lookup: {dataset:"dsTroubleTypeId"},required: true},
		                       { name: 'remark', type: 'S', length: 500, label: '问题描述',required: true},
		                       { name: 'attachUrl', type: 'S', length: 200, label: '附件',visible : false},
	]; 
	DataSet.dsTroublePackage = jslet.data.createDataset('dsTroublePackage', troublePackageFldCfg, {autoRefreshHostDataset : false});

	// 运单货物数据集
	var wayBillGoodsFldCfg =[{ name: 'billDetailId', type: 'N', displayWidth: 15, length: 11, label: '货物ID', visible : false},
	                         { name: 'goodsName', type: 'S', displayWidth: 8, length: 60, label: '货物名称', readOnly:true},
	                         { name: 'quantity', type: 'N', displayWidth: 6, length: 10, label: '件数',readOnly:true, aggraded: true},
	                         { name: 'weight', type: 'N', displayWidth: 6, length: 10, label: '重量(Kg)',readOnly:true, aggraded: true},
	                         { name: 'length', type: 'N', displayWidth: 6, length: 10, label: '长(M)',readOnly:true, aggraded: true},
	                         { name: 'width', type: 'N', displayWidth: 6, length: 10, label: '宽(M)',readOnly:true, aggraded: true},
	                         { name: 'height', type: 'N', displayWidth: 6, length: 10, label: '高(M)',readOnly:true, aggraded: true},
	                         { name: 'volume', type: 'N', displayWidth: 6, length: 10, label: '体积(M³)',readOnly:true, aggraded: true},
	                         { name: 'calFeeMode', type: 'N', displayWidth: 6, length: 11, label: '计费方式',readOnly:true,lookup: {dataset: 'dsCalfeeMode'}},
	                         { name: 'goodsValue', type: 'N', displayWidth: 6, length: 10, label: '货物价值',readOnly:true, aggraded: true},
	                         { name: 'packageTypeId', type: 'N', displayWidth: 8, length: 11, label: '包装',readOnly:true,lookup: {dataset: 'dsPackageTypeId'}},
	                         { name: 'goodsTypeId', type: 'N', displayWidth: 8, length: 11, label: '货物类型',readOnly:true,lookup: {dataset:"dsGoodsTypeId"}}
	                         ];
	DataSet.dsWayBillGoods = jslet.data.createDataset('dsWayBillGoods', wayBillGoodsFldCfg, {keyField: 'billdetailid', codeField: 'billdetailid', nameField: 'goodsname', autoRefreshHostDataset:true});
	
	// 运单数据集
	var wayBillFldCfg =[{ name: 'waybillNo', type: 'S', length: 30, displayWidth: 10, label: '运单号',readOnly:true},
	            	   	{ name: 'senderBranch', type: 'S', length: 50,label: '寄件网点',lookup: {dataset:"dsSubBranch"}, editControl:'DBText',displayWidth: 10,readOnly:true},
	            	   	{ name: 'receiverBranch', type: 'S', length: 50,label: '目的网点', lookup: {dataset:"dsReceiverBranch"}, editControl:'DBText', displayWidth: 10,readOnly:true},
	            	   	{ name: 'orderNo', type: 'S', length: 500, label: '关联订单', displayWidth: 10,readOnly:true,visible : false},
	                    { name: 'senderCustomer', type: 'S', length: 60, displayWidth: 10, label: '客户名称',readOnly:true},
	                    { name: 'sender', type: 'S', length: 30, displayWidth: 10, label: '联系人',readOnly:true},
	                    { name: 'senderTel', type: 'S', length: 13, displayWidth: 10, label: '电话',readOnly:true},
	                    { name: 'pickupAddress', type: 'S', length: 200, displayWidth: 10, label: '取件地址',readOnly:true},
	                    { name: 'receiverCustomer', type: 'S', length: 60, displayWidth: 10, label: '客户名称',readOnly:true},
	                    { name: 'receiver', type: 'S', length: 30, displayWidth: 10, label: '联系人',readOnly:true},
	                    { name: 'receiverTel', type: 'S', length: 13, displayWidth: 10, label: '电话',readOnly:true},
	                    { name: 'receiverAddress', type: 'S', length: 200, displayWidth: 10, label: '送达地址',readOnly:true},
	            	   	{ name: 'transportTypeId', type: 'N', length: 11, label: '运输类型', lookup: {dataset:"dsTransportTypeId"}, editControl:'DBText',displayWidth: 6,readOnly:true},
	            	   	{ name: 'shippingMethodId', type: 'N', length: 11, label: '送货方式', lookup: {dataset:"dsShippingMethodId"}, editControl:'DBText',displayWidth: 6,readOnly:true},
	            	   	{ name: 'pickupMethodId', type: 'N', length: 11, label: '收货方式',lookup: {dataset:"dsPickupMethodId"}, editControl:'DBText', displayWidth: 6,readOnly:true},
	            	   	{ name: 'goodsPayment', type: 'N', length: 11, label: '代收货款', displayWidth: 6,readOnly:true},
	            	   	{ name: 'releaseCondition', type: 'S', length: 200, label: '放款条件', displayWidth: 12,readOnly:true},
	                    { name: 'waybillGoods', type: 'V', label: '货物信息列表', subDataset:DataSet.dsWayBillGoods,readOnly:true}

	];
	DataSet.dsWayBill = jslet.data.createDataset('dsWayBill', wayBillFldCfg, {keyField: 'waybillNo', codeField: 'waybillNo', nameField: 'waybillNo', autoRefreshHostDataset:true});
	
	
	module.exports = DataSet;
});