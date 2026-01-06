define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	var AreaDs =require("area-common-ds");
	
	// 定义数据集对象
	var DataSet = {};
	
	//登录网点
	fldCfg = [{name : 'branchName',type : 'S',length : 25,label : '网点名称'}, 
	          { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
	          {name : 'branchCode',type : 'S',length : 25,label : '网点编号'}];
	DataSet.dsSubBranch = jslet.data.createDataset('dsSubBranch',fldCfg,{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',autoRefreshHostDataset: true});
	//接收网点/目的网点/寄件网点
	var branchCodeFldCfg = [{ name: 'branchCode', type: 'S', length: 12, label: '网点编号',visible : true},
	                        { name: 'branchName', type: 'S', length: 10, label: '网点名称',visible : true}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', branchCodeFldCfg, {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',autoRefreshHostDataset: true});
	//问题件类型
	var troubleTypeIdFldCfg = [{ name: 'troubleTypeId', type: 'N', length: 10, label: '问题件类型编号',visible : true},
	                           { name: 'troubleTypeName', type: 'S', length: 12, label: '问题件类型名称',visible : false}];
	DataSet.dsTroubleTypeId = jslet.data.createDataset('dsTroubleTypeId', troubleTypeIdFldCfg, {keyField: 'troubleTypeId',codeField: 'troubleTypeName', nameField: 'troubleTypeName', autoRefreshHostDataset: true});
	
	// 数据类型下拉框数据集 10-已入库，20-运输中，30-短驳中，40-配送中，50-已签收
	DataSet.dsState = jslet.data.createEnumDataset('dsState','10:已入库,20:运输中,30:短驳中,40:配送中,50:已签收');
	//目的地
	var destinationFldCfg =[{ name: 'destinationCode', type: 'S', length: 30, displayWidth:10},
	                        { name: 'branchCode', type: 'S', length: 30, displayWidth:10, visible:false},
	                        { name: 'destinationName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsDestination = jslet.data.createDataset('dsDestination', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	//客户下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	//货物类型
	var goodTypeFldCfg =[       
             { name: 'goodTypeId', type: 'N', length: 30, displayWidth:10, visible:false},
             { name: 'goodTypeCode', type: 'S', length: 30, displayWidth:10, visible:false},
             { name: 'goodTypeName', type: 'S', length: 30, displayWidth:10}];                       	                 
	DataSet.dsGoodType = jslet.data.createDataset('dsGoodType', goodTypeFldCfg, {keyField: 'goodTypeId', codeField: 'goodTypeCode', nameField: 'goodTypeName', autoRefreshHostDataset:true});
	
	//运输类型
	var transporttypeFldCfg =[       
			                 { name: 'transportTypeId', type: 'N', length: 30, displayWidth:10, visible:false},
			                 { name: 'transportTypeCode', type: 'S', length: 30, displayWidth:10, visible:false},
			                 { name: 'transportTypeName', type: 'S', length: 30, displayWidth:10}];                       	                 
	DataSet.dsTransportType = jslet.data.createDataset('dsTransportType', transporttypeFldCfg, {keyField: 'transportTypeId', codeField: 'transportTypeCode', nameField: 'transportTypeName', autoRefreshHostDataset:true});
	// 币种实体对象
	var fldCfg =[
	         { name: 'currencyId', type: 'N', length: 10, label: '币种ID',visible : true}, 
	         { name: 'tenantId', type: 'N', length: 10, label: '租户Id',visible : false},   
	         { name: 'currencyName', type: 'S', length: 10, label: '币种名称',visible : true}, 
	];
	DataSet.dsCurrency = jslet.data.createDataset('dsCurrency',fldCfg, 
			{keyField: 'currencyId',codeField: 'currencyId', nameField: 'currencyName', 
			 autoRefreshHostDataset: true});
	// 支付方式下拉框数据集
	var prepaidPayMethodFldCfg =[
       { name: 'payMethodId', type: 'S', displayWidth: 10, length: 30,visible:false},
       { name: 'payMethodCode', type: 'S', displayWidth: 10, length: 30,visible:false},
       { name: 'payMethodName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsPrepaidPayMethod = jslet.data.createDataset('dsPrepaidPayMethod', prepaidPayMethodFldCfg, 
			{keyField: 'payMethodId', codeField: 'payMethodCode', nameField: 'payMethodName', autoRefreshHostDataset:true});
	
	
	// 问题件登记主数据集
	var troublePackageFldCfg =[{ name: 'troublePackageId', type: 'N', length: 11, displayWidth: 10, label: '问题件ID', visible : false},
	                           { name: 'tenantId', type: 'N', length: 11, displayWidth: 10, label: '租户ID', visible : false},
	                           { name: 'bookBranchCode', type: 'S', length: 30, displayWidth: 10, label: '登录网点',lookup: {dataset:"dsSubBranch"}, required: true,readOnly:true},
	                           { name: 'booker', type: 'N', length: 11, displayWidth: 10, label: '登记人编号', visible : false},
	                           { name: 'bookTime', type: 'D', label: '登记时间', displayFormat:'yyyy-MM-dd hh:mm:ss',visible : false},
		                       { name: 'orderNo', type: 'S', length: 30, displayWidth: 10, label: '订单编号', required: true},
		                       { name: 'receiveBranchCode', type: 'S', length: 30,label: '接收网点', lookup: {dataset: 'dsBranch'}, required: true},     
		                       { name: 'troubleTypeId', type: 'N', length: 11,label: '问题件类型', displayWidth: 10,lookup: {dataset:"dsTroubleTypeId"},required: true},
		                       { name: 'remark', type: 'S', length: 500, label: '问题描述'},
		                       { name: 'attachUrl', type: 'S', length: 200, label: '附件',visible : false},
		                       { name: 'attachName', type: 'S', length: 100, label: '附件名称',visible : false}
	]; 
	DataSet.dsTroublePackage = jslet.data.createDataset('dsTroublePackage', troublePackageFldCfg, {autoRefreshHostDataset : false});
	DataSet.dsTroublePackageCopy = jslet.data.createDataset('dsTroublePackageCopy', troublePackageFldCfg, {autoRefreshHostDataset : false});

	// 订单对象
	var orderFldCfg = [{name: 'orderNo', label: '订单编号', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'customerOrderNo', label: '客户订单号', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'receiverDestination', label: '目的地', type: 'S', length:30, lookupSource: 'dsDestination', displayWidth:10, visible: false}, 
	                   {name: 'dispatchBranch', label: '派件网点', type: 'S', length:30, lookupSource: 'dsBranch', displayWidth:10, visible: false}, 
	                   {name: 'createTime', label: '下单时间', type: 'D', length:30, displayWidth:19, visible: false}, 
	                   {name: 'senderCustomer', label: '客户名称 ', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'senderCustomerId', label: '客户ID', type: 'N', length:30, lookupSource: 'dsCustomer', displayWidth:10, visible: false}, 
	                   {name: 'senderTel', label: '电话', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'senderAddress', label: '详细地址', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'receiverCustomer', label: '收件人', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'receiverCustomerId', label: '收件客户ID ', type: 'N', length:30, lookupSource: 'dsCustomer', displayWidth:10, visible: false}, 
	                   {name: 'receiverTel', label: '电话', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'receiverProvince', label: '省份', type: 'S', length:30, lookupSource: 'provinceDs', displayWidth:10, visible: false}, 
	                   {name: 'receiverCity', label: '城市', type: 'S', length:30, lookupSource: 'cityDs', displayWidth:10, visible: false}, 
	                   {name: 'receiverDistrict', label: '区县', type: 'S', length:30, lookupSource: 'districtDs', displayWidth:10, visible: false}, 
	                   {name: 'receiverStreet', label: '街道', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'receiverAddress', label: '详细地址', type: 'S', length:50, displayWidth:30, visible: false}, 
	                   {name: 'goodsId', label: '货物ID', type: 'N', length:30, displayWidth:10, visible: false}, 
	                   {name: 'goodsName', label: '货物名称', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'goodsTypeId', label: '货物类型', type: 'N', length:30, lookupSource: 'dsGoodType', displayWidth:10, visible: false}, 
	                   {name: 'totalWeight', label: '重量', type: 'N', length:30, displayWidth:10, visible: false}, 
	                   {name: 'totalQuantity', label: '件数', type: 'N', length:30, displayWidth:10, visible: false}, 
	                   {name: 'transportTypeId', label: '运输类型', type: 'N', length:30, lookupSource: 'dsTransportType', displayWidth:10, visible: false}, 
	                   {name: 'orderDetailNo', label: '子单号', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'backBillNo', label: '回单号', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'backBillRemark', label: '回单备注', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'totalFreight', label: '运费', type: 'N', length:30, displayWidth:10}, 
	                   {name: 'freightCurrencyId', label: '运费币别', type: 'N', length:11, lookupSource: 'dsCurrency', displayWidth:10}, 
	                   {name: 'sortingBranch', label: '分拣网点编号', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'settlementType', label: '付款方式', type: 'N', length:11, lookupSource: 'dsPrepaidPayMethod', displayWidth:0}, 
	                   {name: 'paymentGoods', label: '代收货款', type: 'N', length:30, displayWidth:10}, 
	                   {name: 'paymentCurrencyId', label: '货款币别', type: 'N', length:30, lookupSource: 'dsCurrency', displayWidth:10}, 
	                   {name: 'payMethod', label: '货款支付方式', type: 'N', length:30, lookupSource: 'dsPrepaidPayMethod', displayWidth:10}, 
	                   {name: 'totalGoodsValue', label: '保价金额', type: 'N', length:30, displayWidth:10}, 
	                   {name: 'totalPremium', label: '保价费', type: 'N', length:30, displayWidth:10}, 
	                   {name: 'otherFee', label: '其他费用', type: 'N', length:30, displayWidth:10}, 
	                   {name: 'comments', label: '备注', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'orderTime', label: '订单时间', type: 'D', length:30, displayWidth:10, visible: false}, 
	                   {name: 'creator', label: '操作人', type: 'N', length:30, displayWidth:10, visible: false}, 
	                   {name: 'orderSource', label: '订单来源', type: 'N', length:30, displayWidth:10, visible: false}, 
	                   {name: 'state', label: '订单状态', type: 'N', length:30, displayWidth:10, lookupSource: 'dsState', visible: false}, 
	                   {name: 'senderBranch', label: '寄件网点', type: 'S', length:30, displayWidth:10, visible: false}, 
	                   {name: 'waybillNo', label: '运单编号', type: 'S', length:30, displayWidth:10, visible: false}];
	DataSet.dsOrder = jslet.data.createDataset('dsOrder', orderFldCfg);
	
	
	module.exports = DataSet;
});