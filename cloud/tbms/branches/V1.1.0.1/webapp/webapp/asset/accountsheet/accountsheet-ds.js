define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache=require("bizcommon").bizcache,
	DataSet = {};
	
	
	// 账单状态下拉框数据集0:未批带 1：已批带 2：批带后修改  
	DataSet.sheetSateDs = jslet.data.createEnumDataset('sheetStateDs', {'0':'未批带','1':'已批带','2':'批带后修改 '});
	
	// 签收状态下拉框数据集0-未签收 1-已签收   
	DataSet.signStateDs = jslet.data.createEnumDataset('signStateDs', {'0':'未签收','1':'已签收'});
	
	DataSet.wayBillStateDs = jslet.data.createEnumDataset('wayBillStateDs', {'10':'已入库','20':'运输中','30':'短驳中','40':'配送中','50':'已签收'});
	
	var fldCfg = [
		  {name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	      {name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10},
	      {name: 'settlementCenter',  type: 'S', length: 30, label: '所属财务中心', displayWidth: 10,visible:false},
	];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName'});
	Cache.queryData("pub_branch").done(function(data){
		DataSet.branchDs.dataList(data);
    });
	
	// 财务中心
	fldCfg = [
		  {name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	      {name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10},
	      {name: 'settlementCenter',  type: 'S', length: 30, label: '所属财务中心', displayWidth: 10,visible:false},
	      {name: 'isSettlementCenter',  type: 'N', length: 30, label: '是否财务中心', displayWidth: 10,visible:false},
	];
	DataSet.branchCenterDs = jslet.data.createDataset('branchCenterDs', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName'});
	Cache.queryData("pub_branch").done(function(data){
		DataSet.branchCenterDs.dataList(data);
		DataSet.branchCenterDs.fixedFilter('[isSettlementCenter] == '+ 1);
		DataSet.branchCenterDs.filtered(true);
    });
		
		
	// 客户资料DBAutoComplete数据集
	fldCfg = [
	          {name: 'customerCode',  type: 'S', length: 60, label: '客户编码', displayWidth: 10},
	          {name: 'customerName',  type: 'S', length: 60, label: '寄件名称', displayWidth: 10}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerName',codeField : 'customerCode',nameField : 'customerName'});  
	
	// 基础资料信息 - 目的地下拉框数据集
	fldCfg =[
	        {name: 'destinationCode', type: 'S', displayWidth: 10, length: 30},
            {name: 'destinationName', type: 'S', displayWidth: 10, length: 60},
            {name: 'branchCode', type: 'S', displayWidth: 10, length: 30, visible : false},
            {name: 'province', type: 'S', displayWidth: 10, length: 30, visible : false},
            {name: 'city', type: 'S', displayWidth: 10, length: 30, visible : false}
	];
	DataSet.destinationDs = jslet.data.createDataset('destinationDs', fldCfg, {keyField: 'destinationCode', codeField: 'destinationCode', nameField: 'destinationName', autoRefreshHostDataset:true});
	Cache.queryData("pub_destination").done(function(data){
    	if(data){
    		DataSet.destinationDs.dataList(data);
    	}
    });
	
	
	// 手续费率
	fldCfg = [
          {name : 'feeCode',  type : 'S',length : 12,label : '费率编码'},
          {name : 'rate',  type : 'N',length : 12,label : '运输类型名称'}
    ];
	DataSet.serviceFeeDs = jslet.data.createDataset('serviceFeeDs',fldCfg, {keyField: 'feeCode',codeField: 'feeCode', nameField: 'rate', autoRefreshHostDataset: true});
	Cache.queryData("pub_servicefee").done(function(data){
		DataSet.serviceFeeDs.dataList(data);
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
	Cache.queryData("pub_pickupmethod").done(function(data){
    		DataSet.pickupMethodDs.dataList(data);
    });
	
	// 计费方式
	fldCfg = [
          {name : 'weighingMethodId',  type : 'N',length : 12,label : '计费方式'},
          {name : 'weighingMethodName',  type : 'S',length : 12,label : '计费方式名称'}
    ];
	DataSet.weighingMethodDs = jslet.data.createDataset('weighingMethodDs',fldCfg,{keyField: 'weighingMethodId',codeField: 'weighingMethodName', nameField: 'weighingMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_weighingmethod").done(function(data){
		DataSet.weighingMethodDs.dataList(data);
    });
	
	// 货物类型
	fldCfg = [
          {name : 'goodsTypeId',  type : 'N',length : 12,label : '货物类型'},
          {name : 'goodsTypeName',  type : 'S',length : 12,label : '货物类型名称'}
    ];
	DataSet.goodsTypeDs = jslet.data.createDataset('goodsTypeDs',fldCfg,{keyField: 'goodsTypeId',codeField: 'goodsTypeName', nameField: 'goodsTypeName', autoRefreshHostDataset: true});
	Cache.queryData("pub_goodstype").done(function(data){
		DataSet.goodsTypeDs.dataList(data);
    });
	
	fldCfg =[
          {name: 'userId', type: 'S', displayWidth: 10, length: 30, visible:false},
          {name: 'userName', type: 'S', displayWidth: 10, length: 30},
          {name: 'branchCode', type: 'S', displayWidth: 10, length: 30,visible:false},
    ];
   	DataSet.userDs = jslet.data.createDataset('userDs', fldCfg, {keyField: 'userId', codeField: 'userId', nameField: 'userName', autoRefreshHostDataset:true});
   	Cache.queryData("pub_user").done(function(data){
   		if(data){
   			DataSet.userDs.dataList(data);
   		}
   	});
	       	
	// 定义表格列属性
	var fldCfg = [
	    {name: 'sheetId',  type: 'N', length: 20, label: '主键ID', displayWidth: 10 ,visible:false},
	    {name: 'version',  type: 'N', length: 30, label: '版本号', displayWidth: 6, visible:false},
	    {name: 'sheetNo', type: 'S', length: 30, label: '账单编号', displayWidth: 10, visible:false},
        {name: 'error',  type: 'S', length: 200, label: '算费操作信息', displayWidth: 10, readOnly:true, visible:true},
        
        {name: 'transError',  type: 'S', length: 200, label: '中转费操作信息', displayWidth: 10, readOnly:true, visible:false},
        {name: 'deliveryError',  type: 'S', length: 200, label: '派件费操作信息', displayWidth: 10, readOnly:true, visible:false},
        
        {name: 'center', type: 'S', length: 30, label: '财务中心', displayWidth: 10, lookup: {dataset: "branchDs"}, readOnly:true },
        {name: 'createTime', type: 'D', length: 19, label: '账单时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss', readOnly:true},
  		{name: 'waybillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 15,readOnly:true,mergeSame:true ,aggraded: true, aggradedBy:'waybillNo'},
  		{name: 'quantity',  type: 'N', length: 50, label: '件数',   displayWidth: 5, aggraded: true},
  		{name: 'weight', type: 'N', length: 200, label: '重量(kg)', displayWidth: 5, aggraded: true, scale:2 },
  		{name: 'volume', type: 'N', length: 200, label: '体积(M3)', displayWidth: 5, aggraded: true, scale:2 },
  		{name: 'branchCode', type: 'S', length: 30, label: '所属网点', displayWidth: 10, lookup: {dataset: "branchDs"}, readOnly:true, visible:false},
  		{name: 'senderBranch', type: 'S', length: 30, label: '寄件网点', displayWidth: 10, lookup: {dataset: "branchDs"}, readOnly:true },
  		{name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"}, readOnly:true },
  		{name: 'receiverBranch', type: 'S', length: 30, label: '目的网点', displayWidth: 10, lookup: {dataset: "branchDs"}, readOnly:true, visible:false},
  		{name: 'calFeeMode', type: 'N', length: 200, label: '计费方式', displayWidth: 5,readOnly:true, lookup: {dataset: "weighingMethodDs"} },
  		{name: 'transportTypeId',  type: 'S', length: 30, label: '运输类型', displayWidth: 6,readOnly:true,lookup: {dataset: "transportTypeDs"}},
  		{name: 'pickupMethodId',  type: 'S', length: 30, label: '收货方式', displayWidth: 6,readOnly:true,lookup: {dataset: "pickupMethodDs"}},
  		{name: 'shippingMethodId',  type: 'S', length: 30, label: '送货方式', displayWidth: 6,readOnly:true,lookup: {dataset: "shippingMethodDs"}},
  		{name: 'goodsTypeId',  type: 'S', length: 30, label: '货物类型', displayWidth: 6,readOnly:true,lookup: {dataset: "goodsTypeDs"}},
  		{name: 'goodsPayment',  type: 'N', length: 30, label: '代收货款', displayWidth: 6, readOnly:true, scale:2, aggraded: true},
  		{name: 'collectAmount',  type: 'N', length: 30, label: '到付款', displayWidth: 6, readOnly:true, scale:2, aggraded: true},
  		{name: 'backBillRemark', type: 'B', length: 200, label: '回单', displayWidth: 5,trueValue:'1', falseValue:'0',defaultValue:'0'},
  		{name: 'manual', type: 'B', length: 200, label: '手工算费', displayWidth: 5,trueValue:1, falseValue:0,defaultValue:0},
  		{name: 'preSiteCode',  type: 'S', length: 30, label: '上一站', displayWidth: 10, lookup: {dataset: "branchDs"}, editControl:{'type':'DBAutoComplete', "onGetFilterField":"filterBranch"}},
  		{name: 'preSiteCenter',  type: 'S', length: 30, label: '上一站财务中心', displayWidth: 10, lookup: {dataset: "branchDs"}, readOnly:true},
  		{name: 'arTransferFee',  type: 'N', length: 30, label: '应收中转费', displayWidth: 6, scale:2, aggraded: true},
  		{name: 'arCollectFee',  type: 'N', length: 30, label: '应收到付手续费', displayWidth: 8, scale:2, aggraded: true},
  		{name: 'arGoodsPaymentFee',  type: 'N', length: 30, label: '应收货款手续费', displayWidth: 8, scale:2, aggraded: true},
  		{name: 'arOtherFee',  type: 'N', length: 30, label: '其它应收费', displayWidth: 6, aggraded: true, scale:2},
  		{name: 'nextSiteCode',  type: 'S', length: 30, label: '下一站', displayWidth: 10, lookup: {dataset: "branchDs"},editControl:{'type':'DBAutoComplete', "onGetFilterField":"filterBranch"}},
  		{name: 'nextSiteCenter',  type: 'S', length: 30, label: '下一站财务中心', displayWidth: 10, lookup: {dataset: "branchDs"}, readOnly:true},
  		{name: 'apDeliveryFee',  type: 'N', length: 30, label: '应付派件费', displayWidth: 6, scale:2, aggraded: true},
  		{name: 'apCollectFee',  type: 'N', length: 30, label: '应付到付手续费', displayWidth: 8, scale:2, aggraded: true, visible:false},
  		{name: 'apGoodsPaymentFee',  type: 'N', length: 30, label: '应付货款手续费', displayWidth: 8, scale:2, aggraded: true, visible:false},
  		{name: 'apOtherFee',  type: 'N', length: 30, label: '其它应付费', displayWidth: 6, scale:2, aggraded: true},
  		{name: 'signState',  type: 'S', length: 30, label: '签收状态', displayWidth: 6,readOnly:true,lookup: {dataset: "signStateDs"}},
  		{name: 'signDate', type: 'D', length: 19, label: '签收时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss', readOnly:true},
  		{name: 'signBranch', type: 'S', length: 30, label: '签收网点', displayWidth: 10,lookup: {dataset: "branchDs"}, readOnly:true},
  		{name: 'lastModifier', type: 'N', length: 30, label: '最后修改人', displayWidth: 10,lookup: {dataset: "userDs"}, readOnly:true },
  		{name: 'lastModifyTime', type: 'D', length: 19, label: '最后修改时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss', readOnly:true},
  		{name: 'lastModifyBranch', type: 'S', length: 30, label: '最后修改网点', displayWidth: 10,lookup: {dataset: "branchDs"}, readOnly:true },
  		{name: 'sheetState', type: 'S', length: 30, label: '账单状态', displayWidth: 10,lookup: {dataset: "sheetStateDs"} , visible:false},
  	];
	
	// 库存表格定义
	DataSet.sheetDs = jslet.data.createDataset('sheetDs', fldCfg);
	
	
	// 查询条件
	fldCfg = [
	      {name: 'waybillNos',  type : 'S',length : 10000,label : '运单编号',editControl:'DBTextArea'},
	      {name: 'senderBranch',type : 'S',length : 60,label : '寄件网点', lookup: {dataset: "branchDs"},editControl:'DBAutoComplete'},
	      {name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"} },
	      {name: 'sheetState', type: 'S', length: 30, label: '账单状态', displayWidth: 10,lookup: {dataset: "sheetStateDs"} ,nullText:'全部'},
	      {name: 'preSiteCode',type : 'S',length : 60,label : '上一站', lookup: {dataset: "branchDs"},editControl:'DBAutoComplete'},
	      {name: 'preSiteCenter',type : 'S',length : 60,label : '上一站财务中心', lookup: {dataset: "branchCenterDs"},editControl:'DBAutoComplete'},
	      {name: 'signState', type: 'S', length: 30, label: '签收状态', displayWidth: 10,lookup: {dataset: "signStateDs"} ,nullText:'全部'},
	      {name: 'nextSiteCode',type : 'S',length : 60,label : '下一站', lookup: {dataset: "branchDs"},editControl:'DBAutoComplete'},
	      {name: 'nextSiteCenter',type : 'S',length : 60,label : '下一站财务中心', lookup: {dataset: "branchCenterDs"},editControl:'DBAutoComplete'},
	      {name: 'createTime', type: 'D',label:'账单时间', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name: 'arTransferFeeIsNull', type: 'B', length: 200, label: '', displayWidth: 5,trueValue:1, falseValue:0, defaultValue:0},
	      {name: 'apDeliveryFeeIsNull', type: 'B', length: 200, label: '', displayWidth: 5,trueValue:1, falseValue:0, defaultValue:0},
	];
	
	DataSet.sheetCriteria = jslet.data.createDataset('sheetCriteria', fldCfg);
	
	fldCfg = [
	      {name: 'preSiteCode',type : 'S',length : 60,label : '上一站', lookup: {dataset: "branchDs"},editControl:'DBAutoComplete'},
	      {name: 'nextSiteCode',type : 'S',length : 60,label : '下一站', lookup: {dataset: "branchDs"},editControl:'DBAutoComplete'},
	      {name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"} },
	      {name: 'weight', type: 'N', length: 200, label: '重量(kg)', displayWidth: 5, aggraded: true },
	];
	
	DataSet.manualRefreshDs = jslet.data.createDataset('manualRefreshDs', fldCfg);
	
	module.exports = DataSet;
});