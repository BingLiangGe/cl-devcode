define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache=require("bizcommon").bizcache,
	DataSet = {};
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 从本地缓存中读取数据
	var tenantId = user.tenantId;
	
	// 账单状态下拉框数据集0:未批带 1：已批带 2：批带后修改  
	DataSet.sheetSateDs = jslet.data.createEnumDataset('sheetStateDs', {'0':'未批带','1':'已批带','2':'批带后修改 '});
	
	//确认状态下拉数据集 确认状态 0：未确认 1：已确认 
	DataSet.confirmStateDs = jslet.data.createEnumDataset('confirmStateDs', {'0':'未确认 ','1':'已确认'});
	
	DataSet.wayBillStateDs = jslet.data.createEnumDataset('wayBillStateDs', {'10':'已入库','20':'运输中','30':'短驳中','40':'配送中','50':'已签收'});
	
	var fldCfg = [
		  {name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	      {name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10},
	      {name: 'settlementCenter',  type: 'S', length: 30, label: '所属财务中心', displayWidth: 10,visible:false},
	];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName'});
	Cache.queryData("pub_branch").done(function(data){
		DataSet.branchDs.dataList(data);
    });
	    	
	// 客户资料DBAutoComplete数据集
	fldCfg = [{name: 'customerId',  type: 'N', length: 60, label: '客户ID', displayWidth: 10,visible:false},
	          {name: 'customerCode',  type: 'S', length: 60, label: '客户编码', displayWidth: 10},
	          {name: 'customerName',  type: 'S', length: 60, label: '客户名称', displayWidth: 10}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerId',codeField : 'customerName',nameField : 'customerName'}); 
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.customerDs.dataList(data);
    	}
    });
	
	// 基础资料信息 - 目的地下拉框数据集
	fldCfg =[
	        {name: 'destinationCode', type: 'S', displayWidth: 10, length: 30},
            {name: 'destinationName', type: 'S', displayWidth: 10, length: 60},
            {name: 'branchCode', type: 'S', displayWidth: 10, length: 30, visible : false},
            {name: 'province', type: 'S', displayWidth: 10, length: 30, visible : false},
            {name: 'city', type: 'S', displayWidth: 10, length: 30, visible : false}
	];
	DataSet.destinationDs = jslet.data.createDataset('destinationDs', fldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	Cache.queryData("pub_destination").done(function(data){
    	if(data){
    		DataSet.destinationDs.dataList(data);
    	}
    });
	
	// 运输类型
	fldCfg = [
          {name : 'transportTypeId',  type : 'N',length : 12,label : '运输类型'},
          {name : 'transportTypeName',  type : 'S',length : 12,label : '运输类型名称'}
    ];
	DataSet.transportTypeDs = jslet.data.createDataset('transportTypeDs',fldCfg, {keyField: 'transportTypeId',codeField: 'transportTypeName', nameField: 'transportTypeName', autoRefreshHostDataset: true});
	Cache.queryData("pub_transporttype").done(function(data){
		DataSet.transportTypeDs.dataList(data);
    });
	
	// 送货方式
	fldCfg = [
          {name : 'shippingMethodId',  type : 'N',length : 12,label : '送货方式'},
          {name : 'shippingMethodName',  type : 'S',length : 12,label : '送货方式名称'}
    ];
	DataSet.shippingMethodDs = jslet.data.createDataset('shippingMethodDs',fldCfg, {keyField: 'shippingMethodId',codeField: 'shippingMethodName', nameField: 'shippingMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_shippingmethod").done(function(data){
		DataSet.shippingMethodDs.dataList(data);
    });
	
	// 收货方式
	fldCfg = [
          {name : 'pickupMethodId',  type : 'N',length : 12,label : '收货方式'},
          {name : 'pickupMethodName',  type : 'S',length : 12,label : '收货方式名称'}
    ];
	DataSet.pickupMethodDs = jslet.data.createDataset('pickupMethodDs',fldCfg, {keyField: 'pickupMethodId',codeField: 'pickupMethodName', nameField: 'pickupMethodName', autoRefreshHostDataset: true});
	Cache.queryData("d_pub_pickupmethod").done(function(data){
    		DataSet.pickupMethodDs.dataList(data);
    });
	
	// 计费方式
	fldCfg = [
          {name : 'weighingMethodId',  type : 'N',length : 12,label : '计费方式'},
          {name : 'weighingMethodName',  type : 'S',length : 12,label : '计费方式名称'}
    ];
	DataSet.weighingMethodDs = jslet.data.createDataset('weighingMethodDs',fldCfg,{keyField: 'weighingMethodId',codeField: 'weighingMethodName', nameField: 'weighingMethodName', autoRefreshHostDataset: true});
	Cache.queryData("d_pub_weighingmethod").done(function(data){
		DataSet.weighingMethodDs.dataList(data);
    });
	
	//扫描人、派件人数据集
	fldCfg =[
          {name: 'userId', type: 'S', displayWidth: 10, length: 30, visible:false},
          {name: 'userCode', type: 'S', length: 30,visible:false},
          {name: 'userName', type: 'S', displayWidth: 10, length: 30},
          {name: 'branchCode', type: 'S', displayWidth: 10, length: 30,visible:false},
    ];
   	DataSet.userDs = jslet.data.createDataset('userDs', fldCfg, {keyField: 'userCode', codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset:true});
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

	//存储租户的各级分支机构的业务选项（下一站刷新目的地:用下一站branchCode去查询默认网点编号）
	var fldCfg = [
		  {name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	      {name: 'defaultDestination',  type: 'S', length: 30, label: '网点所对应的默认的目的地', displayWidth: 10},
	];
	DataSet.branchSettingDs = jslet.data.createDataset('branchSettingDs', fldCfg, {keyField : 'branchCode',codeField : 'defaultDestination',nameField : 'defaultDestination'});
	Cache.queryData("d_pub_branchsetting").done(function(data){
		DataSet.branchSettingDs.dataList(data);
    });
	// 定义表格列属性
	var fldCfg = [
	    {name: 'sheetId',  type: 'N', length: 20, label: '主键ID', displayWidth: 10 ,visible:false},
        {name: 'error',  type: 'S', length: 200, label: '算费提示信息', displayWidth: 10, readOnly:true, visible:true},
        {name: 'orderNo',  type: 'S', length: 30, label: '订单编号', displayWidth: 15,readOnly:true,mergeSame:true ,aggraded: true, aggradedBy:'orderNo'},
        {name: 'waybillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 15,readOnly:true,mergeSame:true ,aggraded: true, aggradedBy:'waybillNo'},//ebms
        {name: 'createTime', type: 'D', length: 19, label: '账单时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss', readOnly:true},
        {name: 'clientCode', type: 'S', length: 30, label: '客户名称', displayWidth: 10, lookup: {dataset: "customerDs"}, readOnly:true },
        {name: 'senderBranch', type: 'S', length: 30, label: '寄件网点', displayWidth: 6, lookup: {dataset: "branchDs"} ,editControl:{'type':'DBAutoComplete', "onGetFilterField":"filterBranch"}},//ebms
        {name: 'weight', type: 'N', length: 10, label: '运单重量(kg)', displayWidth: 5, aggraded: true, scale:2 },
        {name: 'realWeight', type: 'N', length: 10, label: '称重重量(kg)', displayWidth: 5, aggraded: true, scale:2 },
  		{name: 'quantity',  type: 'N', length: 9, label: '件数',   displayWidth: 5, aggraded: true},
  		{name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"},editControl:{'type':'DBAutoComplete', "onGetFilterField":"filterDestination"}},
  		{name: 'receiverBranch', type: 'S', length: 30, label: '派件网点', displayWidth: 10, lookup: {dataset: "branchDs"},editControl:{'type':'DBAutoComplete', "onGetFilterField":"filterBranch"}},
  		{name: 'manual', type: 'B', length: 200, label: '手工算费', displayWidth: 5,trueValue:1, falseValue:0,defaultValue:0},
  		{name: 'apDeliveryFee',  type: 'N', length: 10, label: '派件费', displayWidth: 6, scale:2, aggraded: true},
  		{name: 'arTransferFee',  type: 'N', length: 10, label: '中转费', displayWidth: 6, scale:2, aggraded: true },//ebms
  		{name: 'arGoodsPaymentFee',  type: 'N', length: 10, label: '货款手续费', displayWidth: 8, scale:2, aggraded: true},
  		{name: 'arCollectFee',  type: 'N', length: 10, label: '到付款手续费', displayWidth: 8, scale:2, aggraded: true},
  		{name: 'premium',  type: 'N', length: 10, label: '保费', displayWidth: 8, scale:2, aggraded: true},//ebms
  		{name: 'arOtherFee',  type: 'N', length: 10, label: '其他应收费', displayWidth: 6, scale:2, aggraded: true},
  		{name: 'receiverProvince', type: 'S', length: 30, label: '收件人省份', displayWidth: 8, readOnly:true, lookup: {dataset: "provinceDs"}},
	   	{name: 'receiverCity', type: 'S', length: 30, label: '收件人城市', displayWidth: 10, readOnly:true, lookup: {dataset: "cityDs"}},
	   	{name: 'receiverDistrict', type: 'S', length: 100, label: '收件人区县', displayWidth: 10, readOnly:true, lookup: {dataset: "districtDs"}},
	   	{name: 'receiverStreet', type: 'S', length: 100,label: '收件人街道', displayWidth: 12, readOnly:true},
	   	{name: 'receiverAddress', type: 'S', length: 150, label: '收件人详细地址', displayWidth: 12, readOnly:true},
	   	{name: 'scanner', type: 'N', length: 30, label: '扫描人', displayWidth: 10,lookup: {dataset: "userDs"}, readOnly:true },
	   	{name: 'senderCode', type: 'N', length: 30, label: '派件员', displayWidth: 10,lookup: {dataset: "userDs"}, readOnly:true },
	   	{name: 'totalFreight',  type: 'N', length: 10, label: '运费', displayWidth: 6, aggraded: true, readOnly:true, scale:2},
	   	{name: 'insureMoney',  type: 'N', length: 10, label: '保价金额', displayWidth: 6, aggraded: true, readOnly:true, scale:2},//ebms
	   	{name: 'collectAmount',  type: 'N', length: 10, label: '到付款', displayWidth: 6, readOnly:true, scale:2, aggraded: true},
	   	{name: 'goodsPayment',  type: 'N', length: 10, label: '代收货款', displayWidth: 6, readOnly:true, scale:2, aggraded: true},
	   	{name: 'transportTypeId',  type: 'S', length: 11, label: '运输类型', displayWidth: 6,readOnly:true,lookup: {dataset: "transportTypeDs"}},
	   	{name: 'payGoodsMethod',  type: 'N', length: 11, label: '货款支付类型', displayWidth: 8,lookup: {dataset: "payMethodDs"}},
	   	{name: 'payGoodsMethodFalse',  type: 'N', length: 11, label: '货款支付类型（为了给空值设置默认值时不影响批带功能）', displayWidth: 8,visible:false},
	   	{name: 'backBillRemark',  type: 'S', length: 30, label: '回单备注', displayWidth: 6, readOnly:true},
	   	{name: 'signBranch', type: 'S', length: 30, label: '签收网点', displayWidth: 10,lookup: {dataset: "branchDs"}, readOnly:true},
	   	{name: 'signDate', type: 'D', length: 19, label: '签收时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss', readOnly:true},
	   	{name: 'nextSiteCode',  type: 'S', length: 30, label: '下一站', displayWidth: 10, lookup: {dataset: "branchDs"},editControl:{'type':'DBAutoComplete', "onGetFilterField":"filterBranch"}},
	   	{name: 'nextSiteCenter',  type: 'S', length: 30, label: '下一站财务中心', displayWidth: 10, lookup: {dataset: "branchDs"}, readOnly:true},
	   	{name: 'confirmGroup',label : '下一站确认',type : 'G',children : [
		{name: 'confirmState',  type: 'N', length: 2, label: '确认状态', displayWidth: 6 ,lookup: {dataset: "confirmStateDs"}, readOnly:true},
		{name: 'confirmer',  type: 'N', length: 11, label: '确认人', displayWidth: 8 ,lookup: {dataset: "confirmerDs"}, readOnly:true},
		{name: 'confirmTime', type: 'D', length: 19, label: '确认时间', readOnly:true, displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},]},
		{name: 'orderTime', type: 'D', length: 19, label: '运单时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss', readOnly:true},
		{name: 'center', type: 'S', length: 30, label: '财务中心', displayWidth: 10, lookup: {dataset: "branchDs"}, readOnly:true,visible:false  },
		{name: 'pickupMethodId',  type: 'S', length: 30, label: '收货方式', displayWidth: 6,readOnly:true,lookup: {dataset: "pickupMethodDs"},visible:false},
		{name: 'shippingMethodId',  type: 'S', length: 30, label: '送货方式', displayWidth: 6,readOnly:true,lookup: {dataset: "shippingMethodDs"},visible:false},
		{name: 'calFeeMode', type: 'N', length: 200, label: '计费方式', displayWidth: 5,readOnly:true, lookup: {dataset: "weighingMethodDs"} ,visible:false},
		{name: 'volume', type: 'N', length: 200, label: '体积(M³)', displayWidth: 5, aggraded: true, scale:2,visible:false },
  		{name: 'sheetState', type: 'S', length: 30, label: '账单状态', displayWidth: 10,lookup: {dataset: "sheetStateDs"} , visible:false},
  		{name: 'senderBranchCode', type: 'S', length: 30, label: '寄件网点编号', displayWidth: 10 , visible:false},
  		{name: 'falseState',  type: 'N', length: 20, label: '虚设有数据更新状态（为了防止做批量、批带后不允许提交数据）', displayWidth: 10 ,visible:false},
  	];
	
	// 账单表格定义
	DataSet.sheetDs = jslet.data.createDataset('sheetDs', fldCfg);
	
	//运单与订单的切换
	DataSet.waybillNoDs = jslet.data.createEnumDataset('waybillNoDs','1:运单, 2:订单');
	
	// 查询条件
	fldCfg = [
          {name: 'queryType', type : 'S',label : ' ',displayWidth : 15,length : 20,defaultValue:'1',lookup:{dataset:"waybillNoDs"}, editControl:'DBRadioGroup'},
	      {name: 'orderNos',  type : 'S',length : 10000,label : '运单编号',editControl:'DBTextArea'},
	      {name: 'clientCode',type : 'S',length : 60,label : '客户名称', lookup: {dataset: "customerDs"},editControl:'DBAutoComplete'},
	      {name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"} },
	      {name: 'receiverBranch', type: 'S', length: 30, label: '派件网点', displayWidth: 10, lookup: {dataset: "branchDs"}},
	      {name: 'sheetState', type: 'S', length: 30, label: '账单状态', displayWidth: 10,lookup: {dataset: "sheetStateDs"} ,nullText:'全部'},
	      {name: 'createTime', type: 'D',label:'账单日期', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name: 'apDeliveryFeeIsNull', type: 'B', length: 200, label: ' ', displayWidth: 5,trueValue:1, falseValue:0, defaultValue:0},
	      {name: 'weightIsNull', type: 'B', length: 200, label: '', displayWidth: 5,trueValue:1, falseValue:0, defaultValue:0},
	      {name: 'destinationIsNull', type: 'B', length: 200, label: '', displayWidth: 5,trueValue:1, falseValue:0, defaultValue:0},
	      {name: 'senderBranchIsNull', type: 'B', length: 200, label: '', displayWidth: 5,trueValue:1, falseValue:0, defaultValue:0}
	];
	
	DataSet.sheetCriteria = jslet.data.createDataset('sheetCriteria', fldCfg);
	
	fldCfg = [
		  {name: 'clientCode',type : 'S',length : 60,label : '客户名称', lookup: {dataset: "customerDs"},editControl:'DBAutoComplete'},
		  {name: 'nextSiteCode',type : 'S',length : 60,label : '下一站', lookup: {dataset: "branchDs"},editControl:'DBAutoComplete'},
		  {name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"} },
		  {name: 'receiverBranch', type: 'S', length: 30, label: '派件网点', displayWidth: 10, lookup: {dataset: "branchDs"}},
	      {name: 'weight', type: 'N', length: 10, label: '重量(kg)', displayWidth: 5, scale:2 },
	];
	
	DataSet.manualRefreshDs = jslet.data.createDataset('manualRefreshDs', fldCfg);
	
	module.exports = DataSet;
});