define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache=require("bizcommon").bizcache,
	DataSet = {};
	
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
	
	// 确认人数据集
	fldCfg =[
          {name: 'userId', type: 'N', displayWidth: 10, length: 30},
          {name: 'userName', type: 'S', displayWidth: 10, length: 30},
    ];
   	DataSet.userDs = jslet.data.createDataset('userDs', fldCfg, {keyField: 'userId', codeField: 'userId', nameField: 'userName', autoRefreshHostDataset:true});
   	Cache.queryData("pub_user").done(function(data){
   		if(data){
   			DataSet.userDs.dataList(data);
   		}
   	});
	
	// 网点数据集
	var fldCfg = [
	          {name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          {name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    	}
    });
	
	//运输类型数据集
	var fldCfg = [
	          {name: 'transportTypeId',  type: 'N', length: 30, label: '运输类型ID', displayWidth: 10},
	          {name: 'transportTypeName',  type: 'S', length: 30, label: '运输类型名称', displayWidth: 10}];
	DataSet.transportTypeDs = jslet.data.createDataset('transportTypeDs', fldCfg, {keyField : 'transportTypeId',codeField : 'transportTypeId',nameField : 'transportTypeName',autoRefreshHostDataset:true});
	Cache.queryData("pub_transporttype").done(function(data){
    	if(data){
    		DataSet.transportTypeDs.dataList(data);
    	}
    });
	
	//送货方式数据集
	var fldCfg = [
	          {name: 'shippingMethodId',  type: 'N', length: 30, label: '送货方式ID', displayWidth: 10},
	          {name: 'shippingMethodName',  type: 'S', length: 30, label: '送货方式名称', displayWidth: 10}];
	DataSet.shippingMethodDs = jslet.data.createDataset('shippingMethodDs', fldCfg, {keyField : 'shippingMethodId',codeField : 'shippingMethodId',nameField : 'shippingMethodName',autoRefreshHostDataset:true});
	Cache.queryData("pub_shippingmethod").done(function(data){
    	if(data){
    		DataSet.shippingMethodDs.dataList(data);
    	}
    });
	
	// 收货方式
	fldCfg = [
          {name : 'pickupMethodId',  type : 'N',length : 12,label : '收货方式'},
          {name : 'pickupMethodName',  type : 'S',length : 12,label : '收货方式名称'}
    ];
	DataSet.pickupMethodDs = jslet.data.createDataset('pickupMethodDs',fldCfg, {keyField: 'pickupMethodId',codeField: 'pickupMethodName', nameField: 'pickupMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_pickupmethod").done(function(data){
		DataSet.pickupMethodDs.dataList(data);
    });
	
	//确认状态下拉数据集 确认状态 0：未确认 1：已确认 
	DataSet.confirmStateDs = jslet.data.createEnumDataset('confirmStateDs', {'0':'未确认 ','1':'已确认'});
	
	// 签收状态下拉框数据集0-未签收 1-已签收   
	DataSet.signStateDs = jslet.data.createEnumDataset('signStateDs', {'0':'未签收','1':'已签收'});
	
	/****************网点对账信息****************/
	// 定义表格列属性
	var fldCfg = [
        {name: 'confirmState',  type: 'N', length: 2, label: '确认状态', displayWidth: 6 ,lookup: {dataset: "confirmStateDs"}},
        {name: 'confirmer',  type: 'N', length: 11, label: '确认人', displayWidth: 6 ,lookup: {dataset: "userDs"}},
        {name: 'confirmTime', type: 'D', length: 19, label: '确认时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
        {name: 'createTime', type: 'D', length: 19, label: '账单时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{name: 'waybillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 15,mergeSame:true ,aggraded: true},
  		{name: 'quantity',  type: 'N', length: 11, label: '件数',   displayWidth: 5 , aggraded: true, scale:2},
  		{name: 'weight', type: 'N', length: 11, label: '重量(kg)', displayWidth: 5, aggraded: true, scale:2 },
  		{name: 'volume', type: 'N', length: 110, label: '体积(M3)', displayWidth: 5, aggraded: true, scale:2 },
  		{name: 'senderBranch', type: 'S', length: 30, label: '寄件网点', displayWidth: 10,lookup: {dataset: "branchDs"} },
  		{name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"} },
  		{name: 'transportTypeId',  type: 'N', length: 11, label: '运输类型', displayWidth: 6,lookup: {dataset: "transportTypeDs"}},
  		{name: 'pickupMethodId',  type: 'N', length: 11, label: '收货方式', displayWidth: 6,lookup: {dataset: "pickupMethodDs"}},
  		
  		{name: 'shippingMethodId',  type: 'N', length: 11, label: '送货方式', displayWidth: 6,lookup: {dataset: "shippingMethodDs"}},
  		{name: 'goodsPayment',  type: 'N', length: 13, label: '代收货款', displayWidth: 6, aggraded: true, scale:2},
  		{name: 'collectAmount',  type: 'N', length: 13, label: '到付款', displayWidth: 6, aggraded: true, scale:2},
  		{name: 'backBillRemark', type: 'B', length: 200, label: '回单', displayWidth: 5,trueValue:'1', falseValue:'0',defaultValue:'0'},
  		
  		{name: 'preSiteCode',  type: 'S', length: 30, label: '上一站', displayWidth: 6,lookup: {dataset: "branchDs"}},
  		{name: 'preSiteCenter',  type: 'S', length: 30, label: '上一站财务中心', displayWidth: 10,lookup: {dataset: "branchDs"}},
  		{name: 'arTransferFee',  type: 'N', length: 30, label: '应付中转费', displayWidth: 10, aggraded: true, scale:2},
  		{name: 'arCollectFee',  type: 'N', length: 30, label: '应付到付手续费', displayWidth: 10, aggraded: true, scale:2},
  		{name: 'arGoodsPaymentFee',  type: 'N', length: 30, label: '应付货款手续费', displayWidth: 10, aggraded: true, scale:2},
  		{name: 'arOtherFee',  type: 'N', length: 30, label: '其它应付费', displayWidth: 10, aggraded: true, scale:2},
  		
  		{name: 'nextSiteCode',  type: 'S', length: 30, label: '下一站', displayWidth: 6,visible:false, lookup: {dataset: "branchDs"}},
  		{name: 'nextSiteCenter',  type: 'S', length: 30, label: '下一站财务中心', displayWidth: 10,lookup: {dataset: "branchDs"},visible:false},
  		{name: 'apDeliveryFee',  type: 'N', length: 30, label: '应收派件费', displayWidth: 10,visible:false, aggraded: true, scale:2},
  		{name: 'apOtherFee',  type: 'N', length: 30, label: '其它应收费', displayWidth: 10,visible:false, aggraded: true, scale:2},
  		
  		{name: 'signState',  type: 'N', length: 30, label: '签收状态', displayWidth: 6,lookup: {dataset: "signStateDs"}},
  		{name: 'signDate', type: 'D', length: 19, label: '签收时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{name: 'signBranch', type: 'S', length: 30, label: '签收网点', displayWidth: 10,lookup: {dataset: "destinationDs"} }
  	];
	
	// 账单表格定义
	DataSet.accountSheetDs = jslet.data.createDataset('accountSheetDs', fldCfg);
	
	// 账单查询数据集
	fldCfg = [
	      {name: 'waybillNos',  type : 'S',length : 10000,label : '运单编号',editControl:'DBTextArea'},
	     
	      {name: 'senderBranch',type : 'S',length : 60,label : '寄件网点', lookup: {dataset: "branchDs"},editControl: {"type": "DBAutoComplete","onGetFilterField":"filterBranch"},visible:false},
	      {name: 'nextSiteCode',  type: 'S', length: 30, label: '下一站', displayWidth: 6,visible:false, lookup: {dataset: "branchDs"}},
	      
	      {name: 'signState', type: 'S', length: 30, label: '签收状态', displayWidth: 10,lookup: {dataset: "signStateDs"} ,nullText:'全部'},
	      {name: 'confirmState',  type: 'S', length: 2, label: '确认状态', displayWidth: 6 ,lookup: {dataset: "confirmStateDs"},nullText:'全部'},
	      {name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"} ,editControl: {"type": "DBAutoComplete","onGetFilterField":"filterDestination"}},
	      {name: 'createTime', type: 'D',label:'账单时间', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name: 'branchQuery', type: 'S', length: 30, label: '网点查询', visible:false,defaultValue:'1'},
	];
	
	DataSet.accountSheetCriteria = jslet.data.createDataset('accountSheetCriteria', fldCfg);
	
	module.exports = DataSet;
});