define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache=require("bizcommon").bizcache,
	Synchronizer = require("common").synchronizer,
	DataSet = {};
	
	DataSet.synchronizer = new Synchronizer(1);
	
	// 网点DBAutoComplete数据集
	var fldCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    	}
    });
	
	
	fldCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10},
	          { name: 'settlementCenter',  type: 'S', length: 30, label: '网点中心', displayWidth: 10},];
	DataSet.branchCenterDs = jslet.data.createDataset('branchCenterDs', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchCenterDs.dataList(data);
    	}
    });
	
	// 客户资料DBAutoComplete数据集
	fldCfg = [
	          { name: 'customerCode',  type: 'S', length: 60, label: '寄件客户编码', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 60, label: '寄件客户', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '寄件客户', displayWidth: 10,visible:false}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerName',codeField : 'customerName',nameField : 'customerName'});  
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.customerDs.dataList(data);
    	}
    });
	
	fldCfg = [{name : 'payMethodId',  type : 'S',length : 12,label : '支付方式编码'},
	          {name : 'payMethodName',  type : 'S',length : 12,label : '支付方式名称'}];
	DataSet.paymentPaymethodDs = jslet.data.createDataset('paymentPaymethodDs',fldCfg, {keyField: 'payMethodId',codeField: 'payMethodId', nameField: 'payMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_paymethod").done(function(data){
    	if(data){
    		DataSet.paymentPaymethodDs.dataList(data);
    		DataSet.paymentPaymethodDs.fixedFilter('[payMethodId] == 1 || [payMethodId]==3');
			DataSet.paymentPaymethodDs.filtered(true);
    	}
    });
	
	
	// 付款给DS
	DataSet.payForDs = jslet.data.createEnumDataset('payForDs', {'0':'客户','1':'网点'}); 
	
	fldCfg = [
	      {name: 'payForLabel',type : 'S',length : 20,label : '付款给'},
	      {name: 'payTarget',type : 'S',length : 20,label : ' ', defaultValue:'1', lookup: {dataset: "payForDs"},editControl:'DBRadioGroup'},
	];
	DataSet.payTargetDs = jslet.data.createDataset('payTargetDs', fldCfg);
	
	// 查询条件
	fldCfg = [
	      {name: 'wayBillNos', type : 'S',length : 10000,label : '运单号', editControl:'DBTextArea'},
	      {name: 'etd', type: 'D', length: 20, label: '寄件日期',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name: 'senderCustomer', type : 'S',length : 60,label : '寄件客户',lookup: {dataset: "customerDs"}},
	      {name: 'senderBranch', type : 'S',length : 30,label : '寄件网点', lookup: {dataset: "branchDs"}},
	      {name: 'receiverBranch', type : 'S',length : 30,label : '目的网点', lookup: {dataset: "branchDs"}},
	      {name: 'collectState',type : 'B',length : 60,label : '已付', trueValue:2, falseValue:0 ,defaultValue:false},
	      {name: 'payTargetGuide',  type: 'S', length: 60, label: '应付对象', displayWidth: 12 ,readOnly:false,  lookup: {dataset: "branchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "filterBranch"}},
	];
	DataSet.queryCriteria = jslet.data.createDataset('queryCriteria', fldCfg);
	
	
	// 合计显示
	fldCfg = [
	      {name: 'wayBillNoSum', type : 'N',length : 20,label : '运单个数'},
	      {name: 'goodsPaymentSum', type: 'N', length: 20, label: '货款'},
	      {name: 'payAmountCash', type : 'N',length : 20,label : '应付现金'},
	      {name: 'payAmountPos', type : 'N',length : 20,label : '应付POS'},
	];
	DataSet.sumDs = jslet.data.createDataset('sumDs', fldCfg);
	DataSet.sumDs.readOnly(true);
	
	window.doDisposeState = function(otr, dataset,fldName) {
		if(fldName == 'collectAmount'){
			var goodsPayment = dataset.getFieldValue('goodsPayment');
			var collectAmount = dataset.getFieldValue('collectAmount');
			var jqTr = $(otr);
			if(goodsPayment != collectAmount){
				jqTr.addClass("pro-red");
			}else{
				jqTr.removeClass("pro-red");
			}
		}
    }  
	
	// 定义表格列属性 
	fldCfg = [
	    {name: 'version',  type: 'N', length: 60, label: '版本号', displayWidth: 8 ,readOnly:true,visible:false}, 
	    {name: 'gcVersion',  type: 'N', length: 60, label: 'collect表版本号', displayWidth: 8 ,readOnly:true,visible:false}, 
  		{name: 'waybillNo',  type: 'S', length: 30, label: '运单号', displayWidth: 15,readOnly:true,mergeSame:true ,aggraded: true},
  		{name: 'goodsPayment',  type: 'N', length: 30, label: '货款', displayWidth: 6,readOnly:true, scale:2, aggraded: true},
  		{name: 'collectAmount',  type: 'N', length: 30, label: '实收货款', displayWidth: 10 ,scale:2, readOnly:true},
  		{name: 'branchCode',  type: 'S', length: 60, label: '操作网点', displayWidth: 8 ,readOnly:true,visible:false, lookup: {dataset: "branchDs"}},
  		{name: 'payTarget',  type: 'S', length: 60, label: '应付对象', displayWidth: 12 ,readOnly:false,  lookup: {dataset: "branchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "filterBranch"}},
  		{name: 'payTargetCustomer', type: 'S', length: 60, label: '应付对象', displayWidth: 12,readOnly:true,visible:false },
  		{name: 'payTargetCopy',  type: 'S', length: 60, label: '应付对象Copy', displayWidth: 8 ,readOnly:true,visible:false}, 
  		{name: 'payAmount', type: 'N', length: 30, label: '应付货款', displayWidth: 8,readOnly:true,scale:2, aggraded: true },
  		{name: 'payMethod', type: 'N', length: 60, label: '付款类型', displayWidth: 8, lookup: {dataset: "paymentPaymethodDs"} },
  		{name: 'senderBranch', type: 'S', length: 60, label: '寄件网点', displayWidth: 10,readOnly:true, lookup: {dataset: "branchDs"}},
  		{name: 'senderBranchCenter', type: 'S', length: 60, label: '寄件网点财务中心', displayWidth: 10, readOnly:true, lookup: {dataset: "branchDs"}},
  		{name: 'receiverBranch', type: 'S', length: 60, label: '目的网点', displayWidth: 10,readOnly:true, lookup: {dataset: "branchDs"} },
  		{name: 'receiverBranchCenter', type: 'S', length: 60, label: '目的网点财务中心', displayWidth: 10,readOnly:true, lookup: {dataset: "branchDs"}},
  		{name: 'senderCustomer', type: 'S', length: 60, label: '寄件客户', displayWidth: 12,readOnly:true },
  		{name: 'collectDifference', type: 'S', length: 200, label: '差异原因', displayWidth: 15,readOnly:true },
  		
  		{name: 'targetCollectState', type: 'N', length: 60,displayWidth: 8, label: '收付款状态', visible:false},
  	]; 
	
	// 库存表格定义
	DataSet.paymentAccountDs = jslet.data.createDataset('paymentAccountDs', fldCfg);
	
	tblCfg = { type: "DBTable", dataset: "paymentAccountDs", hasSeqCol: true,hasSelectCol:true,readOnly:false,onFillCell: doDisposeState, onlySpecifiedCol: false,selectBy:"waybillNo", rowHeight:28,
            columns: []
    };
	
	module.exports = DataSet;
});