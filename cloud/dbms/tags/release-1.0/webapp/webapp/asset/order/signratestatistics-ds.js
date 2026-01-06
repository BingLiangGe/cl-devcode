/**
 * Title: 签收率统计  
 * Author: abin.ge
 * Date: 2015-08-20
 * */
define(function(require,exports,module){
	
		// 引入jslet公共文件类
		var jslet = require("jslet-ui");
		var Cache = require('bizcommon').bizcache;
		var BizCommonUtils = require("bizcommon").bizutils;
		var DataSet = {};
		var data=[];
		var Utils = require('common').utils;
		var user = Utils.getUser();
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
		
		fldCfg =[
	         { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
	         { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
	         { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false},
	         { name: 'branchType', type: 'S', displayWidth: 10, length: 30,visible:false}
	    ];
	  	DataSet.branchOneDs = jslet.data.createDataset('branchOneDs', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	  	Cache.queryData("pub_branch").done(function(data){
	  		if(data){
	  			DataSet.branchOneDs.dataList(data);
	  			var innerCode = DataSet.branchOneDs.lookup('branchCode', user.branchCode, 'innerCode');
	  			DataSet.branchOneDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
				DataSet.branchOneDs.filtered(true);
	  		}
	  	});
		
	  	 //获取innerCode编码
		  var _innerCode = user.innerCode;
			//客户资料数据集
			fldCfg = [
			      { name: 'customerId',  type: 'N', length: 60, label: '客户Id', displayWidth: 10, visible: false},
		          { name: 'customerCode',  type: 'S', length: 60, label: '客户编号', displayWidth: 10},
		          { name: 'customerName',  type: 'S', length: 60, label: '客户名称', displayWidth: 10}
			];
			DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerId',codeField : 'customerCode',nameField : 'customerName'});  
			Cache.queryData("pub_customer").done(function(customers){
				Cache.queryData("pub_branch").done(function(branchs){
		            // 过滤本网点及其自网点的客户数据
		            var datas = BizCommonUtils.filterByInnerCode(customers, branchs, _innerCode);
		            DataSet.customerDs.dataList(datas); 
				});
		    });
		
	    //支付方式
		fldCfg =[
			        { name: 'settlementTypeId', type: 'S', displayWidth: 10, length: 30},
		            { name: 'settlementTypeCode', type: 'S', displayWidth: 10, length: 30},
		            { name: 'settlementTypeName', type: 'S', displayWidth: 10, length: 30},
			];
		DataSet.settlementTypeDs = jslet.data.createDataset('settlementTypeDs', fldCfg, {keyField: 'settlementTypeCode', codeField: 'settlementTypeCode', nameField: 'settlementTypeName', autoRefreshHostDataset:true});
		Cache.queryData("pub_settlementtype").done(function(data){
	    	if(data){
	    		DataSet.settlementTypeDs.dataList(data);
	    	}
	    });		
			
		//货款币别数据集
		fldCfg =[
			        { name: 'currencyId', type: 'S', displayWidth: 10, length: 30},
		            { name: 'currencyCode', type: 'S', displayWidth: 10, length: 30},
		            { name: 'currencyName', type: 'S', displayWidth: 10, length: 30},
			];
		DataSet.currencyDs = jslet.data.createDataset('currencyDs', fldCfg, {keyField: 'currencyCode', codeField: 'currencyCode', nameField: 'currencyName', autoRefreshHostDataset:true});
		Cache.queryData("pub_currency").done(function(data){
	    	if(data){
	    		DataSet.currencyDs.dataList(data);
	    	}
	    });
		
		//支付方式数据集
		fldCfg =[
			        { name: 'payMethodId', type: 'S', displayWidth: 10, length: 30},
		            { name: 'payMethodCode', type: 'S', displayWidth: 10, length: 30},
		            { name: 'payMethodName', type: 'S', displayWidth: 10, length: 30},
			];
		DataSet.payMethodDs = jslet.data.createDataset('payMethodDs', fldCfg, {keyField: 'payMethodCode', codeField: 'payMethodCode', nameField: 'payMethodName', autoRefreshHostDataset:true});
		Cache.queryData("pub_paymethod").done(function(data){
	    	if(data){
	    		DataSet.payMethodDs.dataList(data);
	    	}
	    });	
	
	//订单状态枚举数据集1:下单、2:已分捡、3:已收货、4:已到件、5:配送中、6:派件中、7:问题件、8:留仓件、9:已签收、10:已取消、11:退件 
	DataSet.dsOrderState = jslet.data.createEnumDataset('dsOrderState',{'1':'下单','2':'已分捡','3':'已收货','4':'已到件','5':'配送中','6':'派件中','7':'问题件','8':'留仓件','9':'已签收','10':'已取消','11':'退件'});
		
	// 定义表格列属性
	customerfldCfg = [
	          
  		{ name: 'orderNo',  type: 'S', length: 30, label: '订单编号', displayWidth: 10, aggraded: true,visible:false},
  		{ name: 'waybillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 10, aggraded: true,visible:false},
  		{ name: 'senderCustomerId',  type: 'N', length: 30, label: '客户名称', displayWidth: 10,lookup: {dataset: "customerDs"} },
		{ name: 'state',  type: 'N', length: 30, label: '订单状态', displayWidth: 10,lookupSource: "dsOrderState",visible:false},
  		{ name: 'orderTime', type: 'D', length: 30, label: '订单时间', displayWidth:19, displayFormat:'yyyy-MM-dd hh:mm:ss',visible:false},
  		{name: 'createBranchCode',  type: 'S', length: 30, label: '创建网点', displayWidth: 10,lookup: {dataset: "branchDs"},visible:false},
  		{ name: 'totalOrders',  type: 'N', length: 30, label: '订单数合计', displayWidth: 12 ,aggraded: true ,alignment:"center",
       	 urlExpr: '"javascript:showCustomerOrderDetailWin(\'ORDER\')"', urlTarget:'clk',style:"TEXT-DECORATION: underline"},
  		{ name: 'totalNumberSign',  type: 'N', length: 30, label: '签收数合计', displayWidth: 12 ,aggraded: true,alignment:"center",
         urlExpr: '"javascript:showCustomerOrderSignDetailWin(\'ORDER\')"', urlTarget:'clk'},
  		{ name: 'signRate',  type: 'S', length: 30, label: '签收率', displayWidth: 12},
  		
  	];
	datefldCfg = [
	          
	    		{ name: 'orderNo',  type: 'S', length: 30, label: '订单编号', displayWidth: 10, aggraded: true,visible:false},
	    		{ name: 'waybillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 10, aggraded: true,visible:false},
	    		{ name: 'senderCustomerId',  type: 'N', length: 30, label: '客户名称', displayWidth: 10,lookup: {dataset: "customerDs"},visible:false },
	    		{name: 'createBranchCode',  type: 'S', length: 30, label: '网点名称', displayWidth: 10,lookup: {dataset: "branchDs"},visible:false},
	    		{ name: 'orderTime', type: 'D', length: 20, label: '订单时间', displayWidth:19, displayFormat:'yyyy-MM-dd'},
	    		{ name: 'state',  type: 'N', length: 30, label: '订单状态', displayWidth: 10,lookupSource: "dsOrderState",visible:false},
	    		{ name: 'totalOrders',  type: 'N', length: 30, label: '订单数合计', displayWidth: 12 ,aggraded: true ,alignment:"center",
	         	 urlExpr: '"javascript:showDateOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
	    		{ name: 'totalNumberSign',  type: 'N', length: 30, label: '签收数合计', displayWidth: 12 ,aggraded: true,alignment:"center",
	           urlExpr: '"javascript:showDateOrderSignDetailWin(\'ORDER\')"', urlTarget:'clk'},
	    		{ name: 'signRate',  type: 'S', length: 30, label: '签收率', displayWidth: 12},
	    		
	    	];
	

	//表格定义客户业务(tab)数据集
	DataSet.dsSignRateStatistics = jslet.data.createDataset('dsSignRateStatistics', customerfldCfg);
	//表格定义日期业务(tab)数据集
	DataSet.dsDateSignRateStatistics  = jslet.data.createDataset('dsDateSignRateStatistics', datefldCfg);
	
	//展示表格数据集 客户业务
	signRateStatisticsTblCfg = { type: "DBTable", dataset: "dsSignRateStatistics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28,};
	//展示表格数据集 日期业务
	dateSignRateStatisticsTblCfg = { type: "DBTable", dataset: "dsDateSignRateStatistics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28,};
	
	//客户业务 查询条件数据集
	fldCfg = [	  
	     { name: 'senderCustomerId', type: 'N', length: 50, label: '客户名称', displayWidth: 8,  lookupSource: "customerDs"},
	     { name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
	     { name: 'createTime', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,visible:false},
	     {name: 'createBranchCode',  type: 'S', length: 30, label: '创建网点', displayWidth: 10,lookup: {dataset: "branchDs"},visible:false},
	     {name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'C'},
	  ];
	DataSet.signRateStatisticsCriteria = jslet.data.createDataset('signRateStatisticsCriteria', fldCfg);
	
	//日期业务查询条件数据集
	fldCfg = [
	    { name: 'senderCustomerId', type: 'N', length: 50, label: '客户名称', displayWidth: 8,  lookupSource: "customerDs"},
	   	{ name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
	    { name: 'createTime', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,visible:false},
	   	{name: 'createBranchCode',  type: 'S', length: 30, label: '网点名称', displayWidth: 10,lookup: {dataset: "branchDs"},visible:false},
	   	{name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'D'},
	];
	DataSet.dateSignRateStatisticsCriteria = jslet.data.createDataset('dateSignRateStatisticsCriteria', fldCfg);
    
    module.exports = DataSet;
     
});