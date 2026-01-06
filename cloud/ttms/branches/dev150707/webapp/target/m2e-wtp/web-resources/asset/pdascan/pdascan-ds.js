define(function(require,exports,module){
	
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache,
	DataSet = {};
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 网点DBAutoComplete数据集
	var fldCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    		DataSet.scanCriteria.setFieldValue('branchCode', user.branchCode);
    	}
    });
	
	
	fldCfg =[
	         { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
	         { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
	         { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false},
	    ];
	  	DataSet.branchOneDs = jslet.data.createDataset('branchOneDs', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	  	Cache.queryData("pub_branch").done(function(data){
	  		if(data){
	  			DataSet.branchOneDs.dataList(data);
	  			var innerCode = DataSet.branchOneDs.lookup('branchCode', user.branchCode, 'innerCode');
	  			DataSet.branchOneDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
				DataSet.branchOneDs.filtered(true);
				DataSet.scanCriteria.setFieldValue("branchCode", user.branchCode);//设置扫描网点的默认值
	  		}
	  	});
	  	
	// 客户资料DBAutoComplete数据集
	fldCfg = [
	          { name: 'customerId',  type: 'N', length: 60, label: '客户ID', displayWidth: 10, visible:false},
	          { name: 'customerCode',  type: 'S', length: 60, label: '客户编码', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 60, label: '客户名称', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '客户网点', displayWidth: 10,visible:false}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerCode',codeField : 'customerCode',nameField : 'customerName'});  
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.customerDs.dataList(data);
    	}
    });
	
	
	// 客户资料DBAutoComplete数据集
	fldCfg = [
	          { name: 'userCode',  type: 'S', length: 60, label: '员工编码', displayWidth: 10},
	          { name: 'userName',  type: 'S', length: 60, label: '员工名称', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '员工网点', displayWidth: 10,visible:false}];
	DataSet.userDs = jslet.data.createDataset('userDs', fldCfg,{keyField  : 'userCode',codeField : 'userCode',nameField : 'userName'});  
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		DataSet.userDs.dataList(data);
    	}
    });
	
	
	
	// 目的地
	fldCfg =[
        { name: 'destinationCode', type: 'S', displayWidth: 10, length: 30},
        { name: 'destinationName', type: 'S', displayWidth: 10, length: 60},
	];
	DataSet.destinationDs = jslet.data.createDataset('destinationDs',fldCfg, {keyField: 'destinationCode', codeField: 'destinationCode', nameField: 'destinationName', autoRefreshHostDataset:true});
	Cache.queryData("pub_destination").done(function(data){
    		DataSet.destinationDs.dataList(data);
    });
	
	DataSet.photoGraphDs = jslet.data.createEnumDataset('photoGraphDs', {'1':'已拍照','0':'未拍照'});
	
	DataSet.scanTypeDs = jslet.data.createEnumDataset('scanTypeDs', {'02':'接货扫描','03':'收货扫描','04':'卸车扫描','05':'装车扫描','06':'送货登记','20':'自提扫描',
		'08':'问题件扫描','09':'库存扫描','10':'回单到件扫描','11':'回单发件扫描','12':'回单返件扫描','13':'回单收件扫描','99':'揽件扫描'});
	
	// 库存查询数据集
	fldCfg = [
	      {name: 'wayBillNos',  type : 'S',length : 10000,label : '运单号',editControl:'DBTextArea',visible:false},
	      {name: 'branchCode', type: 'S', length: 30, label: '扫描网点', displayWidth: 15, lookup: {dataset: "branchOneDs"}, editControl:{'type':'DBAutoComplete', "onGetFilterField":"doGetFilterByBranch"}},
	      {name: 'scanType',  type: 'S', length: 30, label: '扫描类型', displayWidth: 10, lookup: {dataset: "scanTypeDs"},defaultValue:'02',nullText:null},
	      {name: 'staffCode', type: 'S', length: 60, label: '扫描人', displayWidth: 10, lookup: {dataset: "userDs"},editControl:{"type": "DBAutoComplete"}},
	      {name: 'operateTime', type: 'D',label:'扫描时间', length: 19,displayWidth: 12,valueStyle:jslet.data.FieldValueStyle.BETWEEN,visible:false, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      
	      {name: 'signedPeople', type: 'S', length: 30, label: '签收人', displayWidth: 10, visible:false},
	      
	      {name: 'customerCode', type: 'N', length: 60, label: '客户名称', displayWidth: 10, visible:false, lookup: {dataset: "customerDs"},editControl:{"type": "DBAutoComplete"} },
	      {name: 'truckNo', type: 'S', length: 60, label: '接货编号', displayWidth: 10},
	      {name: 'siteCode', type: 'S', length: 60, label: '上一站', displayWidth: 12,visible:false},
	      {name: 'receiverDestination', type: 'S', length: 60, label: '目的地', displayWidth: 12,visible:false, lookup: {dataset: "destinationDs"},editControl:{"type": "DBAutoComplete"}},
	];
	DataSet.scanCriteria = jslet.data.createDataset('scanCriteria', fldCfg, {keyField: 'branchCode', codeField: 'branchCode', nameField: 'branchCode', autoRefreshHostDataset:true});
	
	// 定义表格列属性 
	fldCfg = [
  		{name: 'branchCode', type: 'S', length: 30, label: '扫描网点', displayWidth: 10, lookup: {dataset: "branchDs"}},
  		{name: 'orderNo',  type: 'S', length: 30, label: '运单号', displayWidth: 15,readOnly:true,mergeSame:true ,aggraded: true},
  		{name: 'scanType',  type: 'N', length: 30, label: '扫描类型', displayWidth: 10, lookup: {dataset: "scanTypeDs"}},
  		{name: 'signedPeople',  type: 'S', length: 30, label: '签收人', displayWidth: 10},
  		{name: 'signRemark',  type: 'S', length: 60, label: '签收说明', displayWidth: 12, visible:false},
  		{name: 'realCollectAmount', type: 'N', length: 30, scale:2, label: '实际到付费用', displayWidth: 8,readOnly:true,aggraded: true },
  		{name: 'realGoodsPayment', type: 'N', length: 60, scale:2, label: '实际代收费用', displayWidth: 8 ,aggraded: true},
  		{name: 'troubleTypeName',  type: 'S', length: 60, label: '差异原因', displayWidth: 12 ,readOnly:true},
  		{name: 'photoGraph', type: 'N', length: 60, label: '已拍照', displayWidth: 6, lookup:{dataset:"photoGraphDs"}},
  		{name: 'operateTimeConvert', type: 'D',label:'扫描时间', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{name: 'staffCode', type: 'S', length: 60, label: '扫描人', displayWidth: 10, lookup: {dataset: "userDs"}},
  		{name: 'comments', type: 'S', length: 60, label: '备注', displayWidth: 12}
  	];
	
	// 签收扫描表格定义
	DataSet.signScanDs = jslet.data.createDataset('signScanDs', fldCfg);
	
	fldCfg = [
  		{name: 'branchCode', type: 'S', length: 30, label: '扫描网点', displayWidth: 10, lookup: {dataset: "branchDs"}},
  		{name: 'orderNo',  type: 'S', length: 30, label: '单号', displayWidth: 15,readOnly:true,mergeSame:true ,aggraded: true},
  		{name: 'scanType',  type: 'N', length: 30, label: '扫描类型', displayWidth: 10, lookup: {dataset: "scanTypeDs"}},
  		{name: 'customerCode',  type: 'N', length: 30, label: '客户名称', displayWidth: 10, visible:false,lookup:{dataset:"customerDs"}},
  		{name: 'truckNo', type: 'S', length: 60, label: '接货编号', displayWidth: 10},
  		{name: 'siteCode',  type: 'S', length: 60, label: '目的网点', displayWidth: 12, visible:false, lookup: {dataset: "branchDs"}},
  		{name: 'weight', type: 'N',scale:2, length: 30, label: '重量', displayWidth: 8, aggraded: true , visible:false},
  		{name: 'volume', type: 'N',scale:2, length: 30, label: '体积', displayWidth: 8, aggraded: true , visible:false},
  		{name: 'operateTimeConvert', type: 'D',label:'扫描时间', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{name: 'staffCode', type: 'S', length: 60, label: '扫描人', displayWidth: 10, lookup: {dataset: "userDs"}},
  		{name: 'comments', type: 'S', length: 60, label: '备注', displayWidth: 12}
  	];
	
	// 扫描表格定义
	DataSet.billScanDs = jslet.data.createDataset('billScanDs', fldCfg);
	
	
	fldCfg = [
  		{name: 'billCode',  type: 'S', length: 30, label: '运单号', displayWidth: 15,mergeSame:true ,aggraded: true},
  		{name: 'senderBranch', type: 'S', length: 30, label: '发件地', displayWidth: 10, lookup: {dataset: "branchDs"}},
  		{name: 'receiverBranch', type: 'S', length: 30, label: '目的网点', displayWidth: 10, lookup: {dataset: "branchDs"}},
  		{name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10, lookup: {dataset: "destinationDs"}},
  		{name: 'receiverCustomerName',  type: 'S', length: 30, label: '收件人', displayWidth: 10},
  		{name: 'receiverTel', type: 'S', length: 30, label: '收件电话', displayWidth: 10},
  		{name: 'quantity', type: 'N',scale:2, length: 30, label: '货物件数', displayWidth: 8, aggraded: true},
  		{name: 'childBillCode', type: 'S',label:'子单号', length: 19,displayWidth: 12},
  		{name: 'operationTime', type: 'D',label:'扫描时间', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{name: 'staffCode', type: 'S', length: 60, label: '扫描人', displayWidth: 10, lookup: {dataset: "userDs"}},
  		{name: 'branchCode', type: 'S', length: 30, label: '扫描网点', displayWidth: 10, lookup: {dataset: "branchDs"}}
  	];
	
	// 揽件扫描表格定义
	DataSet.collectScanDs = jslet.data.createDataset('collectScanDs', fldCfg);
	
	module.exports = DataSet;
});