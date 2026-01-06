
/**
 * Author: abin.ge
 * Date: 2015-08-20
 * 网点货量-ds
 * */
define(function(require,exports,module){
	
		// 引入jslet公共文件类
		var jslet = require("jslet-ui");
		var Cache = require('common').bizcache;
		var Clui = require('clui');
		var Utils = require('common').utils;
		var DataSet = {};
		var data=[];
		
		fldCfg =[
	         { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
	         { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
	         { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false},
	         { name: 'branchType', type: 'S', displayWidth: 10, length: 30,visible:false}
	    ];
	  	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	  	Cache.queryData("pub_branch").done(function(data){
	  		if(data){
	  			DataSet.branchDs.dataList(data);
	  			var innerCode = DataSet.branchDs.lookup('branchCode', sessionStorage.branchCode, 'innerCode');
	  			DataSet.branchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
				DataSet.branchDs.filtered(true);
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
	customerFldCfg = [
  		{ name: 'sheetId',  type: 'N', length: 30, label: '对账ID', displayWidth: 10, aggraded: true,visible:false},
  		{ name: 'receiverBranch',  type: 'S', length: 30, label: '网点名称', displayWidth: 10,lookupSource: "branchDs"},
  		{ name: 'senderBranch',  type: 'S', length: 30, label: '客户名名', displayWidth: 10,lookupSource: "customerDs",visible:false},
  		{ name: 'orderTime', type: 'D', length: 30, label: '订单日期', displayWidth:19, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{ name: 'totalVotes',  type: 'N', length: 30, label: '总票数', displayWidth: 10, aggraded: true,alignment:"center",
       	 urlExpr: '"javascript:showCustomerOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
  		{ name: 'totalNumberOfGoods',  type: 'N', length: 30, label: '货物件数合计', displayWidth: 10, aggraded: true},
  		{ name: 'totalWeight',  type: 'N', length: 30, label: '总重量', displayWidth: 10, aggraded: true},
  		{ name: 'totalDeliveryFee',  type: 'N', length: 30, label: '派件费合计', displayWidth: 10, aggraded: true},
  		
  	];

	//表格定义 网点业务(tab)数据集
	DataSet.dsBranchShipmentsStatics = jslet.data.createDataset('dsBranchShipmentsStatics', customerFldCfg);
	
	// 定义表格列属性
	dateFldCfg = [
  		{ name: 'sheetId',  type: 'N', length: 30, label: '对账ID', displayWidth: 10, aggraded: true,visible:false},
  		{ name: 'receiverBranch',  type: 'S', length: 30, label: '网点名称', displayWidth: 10,lookupSource: "branchDs"},
  		{ name: 'senderBranch',  type: 'S', length: 30, label: '客户名名', displayWidth: 10,lookupSource: "customerDs",visible:false},
  		{ name: 'orderTime', type: 'D', length: 30, label: '订单日期', displayWidth:19, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{ name: 'totalVotes',  type: 'N', length: 30, label: '总票数', displayWidth: 10, aggraded: true,alignment:"center",
       	 urlExpr: '"javascript:showDateOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
  		{ name: 'totalNumberOfGoods',  type: 'N', length: 30, label: '货物件数合计', displayWidth: 10, aggraded: true},
  		{ name: 'totalWeight',  type: 'N', length: 30, label: '总重量', displayWidth: 10, aggraded: true},
  		{ name: 'totalDeliveryFee',  type: 'N', length: 30, label: '派件费合计', displayWidth: 10, aggraded: true},
  		
  	];
	
	//表格定义日期业务(tab)数据集
	DataSet.dsDateBranchShipmentsStatics = jslet.data.createDataset('dsDateBranchShipmentsStatics', dateFldCfg);
	
	//展示表格数据集 网点业务
	branchShipmentsStaticsTblCfg = { type: "DBTable", dataset: "dsBranchShipmentsStatics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28};
	//展示表格数据集 日期业务
	dateBranchShipmentsStaticsTblCfg = { type: "DBTable", dataset: "dsDateBranchShipmentsStatics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28};
	
	//网点业务 查询条件数据集
	fldCfg = [	  
	     { name: 'receiverBranch', type: 'S', length: 50, label: '派件网点', displayWidth: 8,  lookupSource: "branchDs"},
	     { name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
	     {name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'C'},
	  ];
	DataSet.branchShipmentsStaticsCriteria = jslet.data.createDataset('branchShipmentsStaticsCriteria', fldCfg);
	
	//日期业务查询条件数据集
	fldCfg = [
	    { name: 'receiverBranch', type: 'S', length: 50, label: '派件网点', displayWidth: 8,  lookupSource: "branchDs"},
	   	{ name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
	   	{name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'D'},
	];
	DataSet.dateBranchShipmentsStaticsCriteria = jslet.data.createDataset('dateBranchShipmentsStaticsCriteria', fldCfg);
	
    module.exports = DataSet;
     
});