define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache=require("bizcommon").bizcache,
	Synchronizer = require("common").synchronizer,
	DataSet = {};
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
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
	
	
	// 查询条件
	fldCfg = [
	      {name: 'wayBillNos', type : 'S',length : 10000,label : '运单号', editControl:'DBTextArea'},
	      {name: 'etd', type: 'D', length: 20, label: '寄件日期',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name: 'senderBranch', type : 'S',length : 30,label : '寄件网点', lookup: {dataset: "branchDs"}},
	      {name: 'receiverBranch', type : 'S',length : 30,label : '目的网点', lookup: {dataset: "branchDs"}},
	      {name: 'collectState',type : 'S',length : 60,label : '已收', trueValue:true, falseValue:false, defaultValue:false},
	];
	DataSet.queryCriteria = jslet.data.createDataset('queryCriteria', fldCfg);
	
	
	// 合计显示
	fldCfg = [
	      {name: 'wayBillNoSum', type : 'N',length : 20,label : '运单个数'},
	      {name: 'goodsPaymentSum', type: 'N', length: 20, label: '货款'},
	      {name: 'payAmountCash', type : 'N',length : 20,label : '应收现金'},
	      {name: 'payAmountPos', type : 'N',length : 20,label : '应收POS'},
	];
	DataSet.sumDs = jslet.data.createDataset('sumDs', fldCfg);
	DataSet.sumDs.readOnly(true);
	
	
	function findRecord(dataList,branchCode){
		var returnObj;
		$.each(dataList, function(key, obj) {
			if(obj.branchCode == branchCode) {
				returnObj = obj;
				return false;
			}
		});
		return returnObj;
	}
	
	function getRoute(curBranch) {
		var route = [];
		//表示一级网点
		if(curBranch.branchType == 3){
			//console.log('当前为一级网点：BranchCode : '+curBranch.branchCode);
			route.push(curBranch.branchCode);
			var centerBranch = findRecord(DataSet.branchCenterDs.dataList(),curBranch.parentBranch);
			//console.log('财务中心网点编号：BranchCode : '+centerBranch.branchCode);
			route.push(centerBranch.branchCode);
		}
		
		//表示二级网点
		else if(curBranch.branchType == 4){
			//console.log('当前为二级网点：BranchCode : '+curBranch.branchCode);
			route.push(curBranch.branchCode);
			
			var parentBranch = findRecord(DataSet.branchCenterDs.dataList(),curBranch.parentBranch);
			//console.log('一级网点编号 : '+parentBranch.branchCode);
			route.push(parentBranch.branchCode);
			
			var centerBranch = findRecord(DataSet.branchCenterDs.dataList(),parentBranch.parentBranch);
			//console.log('财务中心网点编号：BranchCode : '+centerBranch.branchCode);
			route.push(centerBranch.branchCode);
		}
		//表示财务中心
		else if(curBranch.branchType == 2){
			//console.log('当前为财务中心网点：BranchCode : '+curBranch.branchCode);
			route.push(curBranch.branchCode);
		}
		return route;
	}
	
	var skipChange = false;
	window.doDisposeState = function(otr, dataset,fldName) {
		
		if(!skipChange && fldName == 'senderBranch') {
			
			var receiverBranch = user.branchCode;
			var senderBranch = dataset.getFieldValue('senderBranch');
			var branch = dataset.getFieldValue('branchCode');
			
			var curReceiverBranch = findRecord(DataSet.branchCenterDs.dataList(),receiverBranch);
			var curSenderBranch = findRecord(DataSet.branchCenterDs.dataList(),senderBranch);
			
			var receiverRoute = getRoute(curReceiverBranch);
			var senderRoute = getRoute(curSenderBranch);
			senderRoute.reverse();
			
			var allRoutes = receiverRoute.concat(senderRoute);
			
			var  allRoute = [];
			for(var i=0;i<allRoutes.length;i++) {
				if(allRoutes[i]!=allRoutes[i+1]){
					allRoute.push(allRoutes[i]);
				}
			}
			
			console.log(allRoute);
			
			var branchIndex = allRoute.indexOf(branch);
			if(branchIndex > -1) {
				var payTarget = allRoute[branchIndex+1];
				skipChange = true;
				try{
					dataset.setFieldValue('payTarget',payTarget);
	   			}finally{
	   				skipChange = false;
	   			}
			}
		}
		
		if(fldName == 'collectAmount'){
			if(fldName == 'payAmount'){
				var goodsPayment = dataset.getFieldValue('goodsPayment');
				var payAmount = dataset.getFieldValue('payAmount');
				var jqTr = $(otr);
				if(goodsPayment != payAmount){
					jqTr.addClass("pro-red");
				}else{
					jqTr.removeClass("pro-red");
				}
			}
		}
    }
	
	
	// 定义表格列属性 
	fldCfg = [
  		{name: 'waybillNo',  type: 'S', length: 30, label: '运单号', displayWidth: 15,readOnly:true,mergeSame:true ,aggraded: true},
  		{name: 'goodsPayment',  type: 'N', length: 30, label: '货款', displayWidth: 6,readOnly:true,aggraded: true},
  		{name: 'branchCode',  type: 'S', length: 60, label: '应收网点', displayWidth: 8 ,readOnly:true, lookup: {dataset: "branchDs"}},
  		{name: 'preBranchCode',  type: 'S', length: 60, label: '上一站网点', displayWidth: 8 ,readOnly:true, lookup: {dataset: "branchDs"},visible:false},
  		{ name: 'version', type: 'N', length: 5, label: '版本号', displayWidth: 10,readOnly:true,visible:false},  
  		{name: 'payTarget',  type: 'S', length: 60, label: '应付网点', displayWidth: 8 ,readOnly:true, lookup: {dataset: "branchDs"},visible:false},
  		{name: 'payAmount', type: 'N', length: 30, label: '应收货款', displayWidth: 8,readOnly:true,aggraded: true },
  		{name: 'payMethod', type: 'N', length: 60, label: '收款类型', displayWidth: 8,readOnly:true, lookup: {dataset: "paymentPaymethodDs"} },
  		{name: 'senderBranch', type: 'S', length: 60, label: '寄件网点', displayWidth: 10,readOnly:true, lookup: {dataset: "branchDs"}},
  		{name: 'senderBranchCenter', type: 'S', length: 60, label: '寄件网点财务中心', displayWidth: 10, readOnly:true, lookup: {dataset: "branchDs"}},
  		{name: 'receiverBranch', type: 'S', length: 60, label: '目的网点', displayWidth: 10,readOnly:true, lookup: {dataset: "branchDs"} },
  		{name: 'receiverBranchCenter', type: 'S', length: 60, label: '目的网点财务中心', displayWidth: 10,readOnly:true, lookup: {dataset: "branchDs"}},
  		{name: 'senderCustomer', type: 'S', length: 60, label: '寄件客户', displayWidth: 12,readOnly:true },
  		{name: 'collectDifference', type: 'S', length: 200, label: '差异原因', displayWidth: 15,readOnly:true },
  		{name: 'targetCollectState', type: 'N', length: 60, label: '收付款状态', visible:false},
  	];
	
	// 库存表格定义
	DataSet.paymentAccountDs = jslet.data.createDataset('paymentAccountDs', fldCfg);
	
	tblCfg = { type: "DBTable", dataset: "paymentAccountDs", hasSeqCol: true,hasSelectCol:true,readOnly:false,onFillCell: doDisposeState, onlySpecifiedCol: false,selectBy:"waybillNo", rowHeight:28,
            columns: []
    };
	
	module.exports = DataSet;
});