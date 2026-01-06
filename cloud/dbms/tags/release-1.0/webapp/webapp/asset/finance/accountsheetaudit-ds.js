define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache=require("bizcommon").bizcache,
	DataSet = {};
	var Utils = require("common").utils;
	var user = Utils.getUser();
	
	// 基础资料信息 - 目的地下拉框数据集
	fldCfg = [
	         { name: 'destinationCode', type: 'S', displayWidth: 10, length: 30},
             { name: 'destinationName', type: 'S', displayWidth: 10, length: 60},
             { name: 'branchCode', type: 'S', displayWidth: 10, length: 30, visible : false},
             { name: 'province', type: 'S', displayWidth: 10, length: 30, visible : false},
             { name: 'city', type: 'S', displayWidth: 10, length: 30, visible : false}];
	DataSet.destinationDs = jslet.data.createDataset('destinationDs', fldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	Cache.queryData("pub_destination").done(function(data){
    	if(data){
    		DataSet.destinationDs.dataList(data);
    	}
    });
	
	// 扫描人、派件人数据集
	fldCfg = [
	          { name: 'userId',  type: 'S', length: 60, label: '员工ID', displayWidth: 10,visible:false},
	          { name: 'userCode', type: 'S', length: 30,visible:false},
	          { name: 'userName',  type: 'S', length: 60, label: '员工名称', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '员工网点', displayWidth: 10,visible:false}];
	DataSet.userDs = jslet.data.createDataset('userDs', fldCfg,{keyField  : 'userCode',codeField : 'userName',nameField : 'userName'}); 
	// 确认人数据集
	fldCfg = [
	          { name: 'userId',  type: 'S', length: 60, label: '员工ID', displayWidth: 10,visible:false},
	          { name: 'userCode', type: 'S', length: 30,visible:false},
	          { name: 'userName',  type: 'S', length: 60, label: '员工名称', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '员工网点', displayWidth: 10,visible:false}];
	DataSet.confirmerDs = jslet.data.createDataset('confirmerDs', fldCfg,{keyField  : 'userId',codeField : 'userName',nameField : 'userName'});  
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		DataSet.userDs.dataList(data);
    		DataSet.confirmerDs.dataList(data);
    	}
    });
	
	// 网点数据集
	var fldCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    	}
    });
	
	//运输类型数据集
	var fldCfg = [
	          { name: 'transportTypeId',  type: 'N', length: 30, label: '运输类型ID', displayWidth: 10},
	          { name: 'transportTypeName',  type: 'S', length: 30, label: '运输类型名称', displayWidth: 10}];
	DataSet.transportTypeDs = jslet.data.createDataset('transportTypeDs', fldCfg, {keyField : 'transportTypeId',codeField : 'transportTypeId',nameField : 'transportTypeName',autoRefreshHostDataset:true});
	Cache.queryData("pub_transporttype").done(function(data){
    	if(data){
    		DataSet.transportTypeDs.dataList(data);
    	}
    });
	
	//客户名称数据集
	var fldCfg = [
	          { name: 'customerId',  type: 'N', length: 30, label: '客户ID', displayWidth: 10, visible : false},
	          { name: 'customerCode',  type: 'S', length: 30, label: '客户编号', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 30, label: '客户名称', displayWidth: 10}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg, {keyField : 'customerId',codeField : 'customerName',nameField : 'customerName',autoRefreshHostDataset:true});
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.customerDs.dataList(data);
    	}
    });
	
	//送货方式数据集
	var fldCfg = [
	          { name: 'shippingMethodId',  type: 'N', length: 30, label: '送货方式ID', displayWidth: 10},
	          { name: 'shippingMethodName',  type: 'S', length: 30, label: '送货方式名称', displayWidth: 10}];
	DataSet.shippingMethodDs = jslet.data.createDataset('shippingMethodDs', fldCfg, {keyField : 'shippingMethodId',codeField : 'shippingMethodId',nameField : 'shippingMethodName',autoRefreshHostDataset:true});
	Cache.queryData("pub_shippingmethod").done(function(data){
    	if(data){
    		DataSet.shippingMethodDs.dataList(data);
    	}
    });
	
	//支付方式数据集
	var fldCfg = [
	          { name: 'payMethodId',  type: 'N', length: 30, label: '支付方式ID', displayWidth: 10},
	          { name: 'payMethodName',  type: 'S', length: 30, label: '支付方式名称', displayWidth: 10}];
	DataSet.payMethodDs = jslet.data.createDataset('payMethodDs', fldCfg, {keyField : 'payMethodId',codeField : 'payMethodId',nameField : 'payMethodName',autoRefreshHostDataset:true});
	Cache.queryData("pub_paymethod").done(function(data){
    	if(data){
    		DataSet.payMethodDs.dataList(data);
    	}
    });
	
	//确认状态下拉数据集 确认状态 0：未确认 1：已确认 
	DataSet.confirmStateDs = jslet.data.createEnumDataset('confirmStateDs', {'0':'未确认 ','1':'已确认'});
	
	/****************网点对账信息****************/
	// 定义表格列属性
	var fldCfg = [
        { name: 'orderNo',  type: 'S', length: 30, label: '订单编号', displayWidth: 12,mergeSame:true ,aggraded: true, aggradedBy:'orderNo'},
        {name: 'waybillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 15,readOnly:true,mergeSame:true ,aggraded: true, aggradedBy:'waybillNo',visible:false},//ebms
        { name: 'createTime', type: 'D', length: 19, label: '账单时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
        { name: 'clientCode', type: 'S', length: 30, label: '客户名称', displayWidth: 10,lookup: {dataset: "customerDs"} },
        {name: 'senderBranch', type: 'S', length: 30, label: '寄件网点', displayWidth: 6, lookup: {dataset: "branchDs"} ,visible:false,editControl:{'type':'DBAutoComplete', "onGetFilterField":"filterBranch"}},//ebms
        { name: 'weight', type: 'N', length: 11, label: '订单重量(kg)', displayWidth: 5, scale:2, aggraded: true},
        { name: 'realWeight', type: 'N', length: 11, label: '称重重量(kg)', displayWidth: 5, scale:2,aggraded: true},
        { name: 'quantity',  type: 'N', length: 11, label: '件数',   displayWidth: 5 , aggraded: true},
        { name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"} },
        { name: 'receiverBranch', type: 'S', length: 30, label: '派件网点', displayWidth: 10,lookup: {dataset: "branchDs"} },
        { name: 'apDeliveryFee',  type: 'N', length: 13, label: '派件费', displayWidth: 6, aggraded: true, scale:2},
  		{name: 'arTransferFee',  type: 'N', length: 10, label: '中转费', displayWidth: 6, scale:2, aggraded: true ,visible:false},//ebms
  		{ name: 'arGoodsPaymentFee',  type: 'N', length: 30, label: '货款手续费', displayWidth: 8, aggraded: true, scale:2},
  		{ name: 'arCollectFee',  type: 'N', length: 30, label: '到付款手续费', displayWidth: 8, scale:2, aggraded: true},
		{name: 'premium',  type: 'N', length: 10, label: '保费', displayWidth: 8, scale:2, aggraded: true ,visible:false},//ebms
  		{ name: 'arOtherFee',  type: 'N', length: 30, label: '其它应收费', displayWidth: 10, aggraded: true, scale:2},
  		{ name: 'receiverProvince', type: 'S', length: 30, label: '收件人省份', displayWidth: 8, readOnly:true, lookup: {dataset: "provinceDs"}},
	   	{ name: 'receiverCity', type: 'S', length: 30, label: '收件人城市', displayWidth: 10, readOnly:true, lookup: {dataset: "cityDs"}},
	   	{ name: 'receiverDistrict', type: 'S', length: 100, label: '收件人区县', displayWidth: 10, readOnly:true, lookup: {dataset: "districtDs"}},
	   	{ name: 'receiverStreet', type: 'S', length: 100,label: '收件人街道', displayWidth: 12},
	   	{ name: 'receiverAddress', type: 'S', length: 150, label: '收件人详细地址', displayWidth: 12},
	   	{ name: 'scanner', type: 'N', length: 30, label: '扫描人', displayWidth: 10,lookup: {dataset: "userDs"}, readOnly:true },
	   	{ name: 'senderCode', type: 'N', length: 30, label: '派件员', displayWidth: 10,lookup: {dataset: "userDs"}, readOnly:true },
	   	{ name: 'totalFreight',  type: 'N', length: 13, label: '运费', displayWidth: 6, aggraded: true, scale:2},
	 	{name: 'insureMoney',  type: 'N', length: 10, label: '保价金额', displayWidth: 6, aggraded: true, readOnly:true, scale:2 ,visible:false},//ebms
	   	{ name: 'goodsPayment',  type: 'N', length: 13, label: '代收货款', displayWidth: 6, aggraded: true, scale:2},
  		{ name: 'transportTypeId',  type: 'N', length: 11, label: '运输类型', displayWidth: 6,lookup: {dataset: "transportTypeDs"}},
  		{ name: 'payGoodsMethod',  type: 'N', length: 11, label: '货款支付类型', displayWidth: 8,lookup: {dataset: "payMethodDs"}},
  		{ name: 'backBillRemark',  type: 'S', length: 200, label: '回单备注', displayWidth: 15 },
  		{ name: 'signBranch',  type: 'N', length: 11, label: '签收网点', displayWidth: 6 ,lookup: {dataset: "branchDs"}},
  		{ name: 'signDate', type: 'D', length: 19, label: '签收时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{ name: 'nextSiteCode',  type: 'S', length: 30, label: '下一站', displayWidth: 6,lookup: {dataset: "branchDs"}},
  		{ name: 'nextSiteCenter',  type: 'S', length: 30, label: '下一站财务中心', displayWidth: 10,lookup: {dataset: "branchDs"}},
  		{ name: 'orderTime', type: 'D', length: 19, label: '订单时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
        { name: 'confirmState',  type: 'N', length: 2, label: '确认状态', displayWidth: 6 ,lookup: {dataset: "confirmStateDs"}},
        { name: 'confirmer',  type: 'N', length: 11, label: '确认人', displayWidth: 8 ,lookup: {dataset: "confirmerDs"}},
        { name: 'confirmTime', type: 'D', length: 19, label: '确认时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
        { name: 'orderTime', type: 'D', length: 19, label: '订单时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss', readOnly:true}
  	];
	
	// 账单表格定义
	DataSet.accountSheetDs = jslet.data.createDataset('accountSheetDs', fldCfg);
	if (user.tenantId === 58) {
		// 运单、签收、账单日期下拉框数据集（EBMS）
		DataSet.timeTypeDs = jslet.data.createEnumDataset('timeTypeDs', {'1':'运单日期','2':'签收日期','3':'账单日期'});
	}else{
		// 订单、签收、账单日期下拉框数据集
		DataSet.timeTypeDs = jslet.data.createEnumDataset('timeTypeDs', {'1':'订单日期','2':'签收日期','3':'账单日期'});
	}
	
	
	// 账单查询数据集
	fldCfg = [
	      {name: 'orderNos',  type : 'S',length : 10000,label : '订单编号',editControl:'DBTextArea'},
	      {name: 'clientCode',type : 'S',length : 60,label : '客户名称', lookup: {dataset: "customerDs"}},
	      {name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"}},
	      {name: 'confirmState',  type: 'S', length: 2, label: '确认状态', displayWidth: 6 ,lookup: {dataset: "confirmStateDs"},defaultValue:'0',nullText:'全部'},
	      {name: 'timeType',type : 'N',length : 20,label : '时间', defaultValue:'1', lookup: {dataset: "timeTypeDs"},required: true},
	      {name: 'etd', type: 'D', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name: 'sheetQueryType', type: 'N', length: 19,displayWidth: 12,visible:false, defaultValue:'1'}
	];
	
	DataSet.accountSheetCriteria = jslet.data.createDataset('accountSheetCriteria', fldCfg);
	
	module.exports = DataSet;
});