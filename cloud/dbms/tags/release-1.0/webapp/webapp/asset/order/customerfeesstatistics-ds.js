
/**
 * Title: customerfeesstatistics  
 * Author: abin.ge
 * Date: 2015-08-20
 * 客户费用统计-ds
 * */
define(function(require,exports,module){
	
		// 引入jslet公共文件类
		var jslet = require("jslet-ui");
		var Cache = require('bizcommon').bizcache;
		var Utils = require('common').utils;
		var user = Utils.getUser();
		
		var DataSet = {};
		var data=[];
		
		// 费用类型
		var fldCfg = [
		          { name: 'feeId',  type: 'N', length: 30, label: '费用ID', displayWidth: 10},
		          { name: 'feeCode',  type: 'S', length: 30, label: '费用编号', displayWidth: 10},
		          { name: 'feeName',  type: 'S', length: 30, label: '费用名称', displayWidth: 10},];
		DataSet.dsFee = jslet.data.createDataset('dsFee', fldCfg, {keyField : 'feeId',codeField : 'feeCode',nameField : 'feeName',autoRefreshHostDataset:true});
		
		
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
		
		//客户资料数据集
		fldCfg = [
		      { name: 'customerId',  type: 'N', length: 60, label: '客户编号', displayWidth: 10, visible: false},
	          { name: 'customerCode',  type: 'S', length: 60, label: '客户编号', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 60, label: '客户名称', displayWidth: 10}
		];
		DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField : 'customerId',codeField : 'customerCode',nameField : 'customerName'});  
		Cache.queryData("pub_customer").done(function(data){
	    	if(data){
	    		DataSet.customerDs.dataList(data);
	    	}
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
		
		
	// 定义表格列属性
	customerfldCfg = [
  		{ name: 'senderCustomerId',  type: 'N', length: 30, label: '客户名称', displayWidth: 10,lookup: {dataset: "customerDs"} },
  		{ name: 'senderCustomer',  type: 'S', length: 30, label: '客户名称', displayWidth: 10,visible:false },
  		{ name: 'totalFreight',  type: 'N', length: 30, label: '运费', displayWidth: 12 ,aggraded: true,alignment:"center",
  			urlExpr: '"javascript:showOrderDetailFeeDialog(\'CUSTOMER\')"', urlTarget:'clk', scale:2, displayFormat: '###0.00'},
  		{ name: 'totalGoodsValue',  type: 'N', length: 30, label: '保价费', displayWidth: 12 ,aggraded: true ,alignment:"center",
           	urlExpr: '"javascript:showOrderDetailFeeDialog(\'CUSTOMER\')"', urlTarget:'clk', scale:2, displayFormat: '###0.00'},
  	];

	//表格定义客户业务(tab)数据集
	DataSet.dsCustomerFeesStatistics = jslet.data.createDataset('dsCustomerFeesStatistics', customerfldCfg);
	
	
	// 定义表格列属性
	datefldCfg = [
  		{ name: 'orderTime', type: 'D', length: 30, label: '订单时间', displayWidth:19, displayFormat:'yyyy-MM-dd'},
  		{ name: 'totalFreight',  type: 'N', length: 30, label: '运费', displayWidth: 12 ,aggraded: true,alignment:"center",
       	 urlExpr: '"javascript:showOrderDetailFeeDialog(\'DATE\')"', urlTarget:'clk'},
  		{ name: 'totalGoodsValue',  type: 'N', length: 30, label: '保价费', displayWidth: 12 ,aggraded: true ,alignment:"center",
       	 urlExpr: '"javascript:showOrderDetailFeeDialog(\'DATE\')"', urlTarget:'clk'},
  	];
	
	//表格定义日期业务(tab)数据集
	DataSet.dsDateFeesStatistics = jslet.data.createDataset('dsDateFeesStatistics', datefldCfg);
	
	//展示表格数据集 客户业务
	customerFeesStatisticsTblCfg = { type: "DBTable", dataset: "dsCustomerFeesStatistics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28,     
    };
	//展示表格数据集 日期业务
	dateFeesStatisticsTblCfg = { type: "DBTable", dataset: "dsDateFeesStatistics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28, };
	
	//客户业务 查询条件数据集
	fldCfg = [	  
	     { name: 'senderCustomerId', type: 'N', length: 50, label: '客户名称', displayWidth: 8,  lookupSource: "customerDs"},
	     { name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
	     {name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'C'},
	  ];
	DataSet.customerFeesStatisticsCriteria = jslet.data.createDataset('customerFeesStatisticsCriteria', fldCfg);
	
	//日期业务查询条件数据集
	fldCfg = [
	    { name: 'senderCustomerId', type: 'N', length: 50, label: '客户名称', displayWidth: 8,  lookupSource: "customerDs"},
	   	{ name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
	   	{name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'D'},
	];
	DataSet.dateFeesStatisticsCriteria = jslet.data.createDataset('dateFeesStatisticsCriteria', fldCfg);
	
    module.exports = DataSet;
     
});