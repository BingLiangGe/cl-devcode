
/**
 * Title: customerpaymentstatistics.  
 * Author: abin.ge
 * Date: 2015-08-20
 * 客户货款统计-ds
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
			
			
			
			// 目的地下拉框数据集
			fldCfg =[
			        { name: 'destinationCode', type: 'S', displayWidth: 10, length: 30},
		            { name: 'destinationName', type: 'S', displayWidth: 10, length: 60},
		            { name: 'branchCode', type: 'S', displayWidth: 10, length: 30, visible : false},
		            { name: 'province', type: 'S', displayWidth: 10, length: 30, visible : false},
		            { name: 'city', type: 'S', displayWidth: 10, length: 30, visible : false}
			];
			DataSet.destinationDs = jslet.data.createDataset('destinationDs', fldCfg, {keyField: 'destinationCode', codeField: 'destinationCode', nameField: 'destinationName', autoRefreshHostDataset:true});
			Cache.queryData("pub_destination").done(function(data){
		    	if(data){
		    		DataSet.destinationDs.dataList(data);
		    	}
		    });
			
			//货物名称数据集
			fldCfg =[
				        { name: 'goodsId', type: 'S', displayWidth: 10, length: 30},
			            { name: 'goodsCode', type: 'S', displayWidth: 10, length: 30},
			            { name: 'goodsName', type: 'S', displayWidth: 10, length: 30},
				];
				DataSet.goodsDs = jslet.data.createDataset('goodsDs', fldCfg, {keyField: 'goodsCode', codeField: 'goodsCode', nameField: 'goodsName', autoRefreshHostDataset:true});
				Cache.queryData("d_pub_goods").done(function(data){
			    	if(data){
			    		DataSet.goodsDs.dataList(data);
			    	}
			    });
				
			//货物类型
			fldCfg =[
				        { name: 'goodsTypeId', type: 'S', displayWidth: 10, length: 30},
			            { name: 'goodsTypeCode', type: 'S', displayWidth: 10, length: 30},
			            { name: 'goodsTypeName', type: 'S', displayWidth: 10, length: 30},
				];
				DataSet.goodsTypeDs = jslet.data.createDataset('goodsTypeDs', fldCfg, {keyField: 'goodsTypeCode', codeField: 'goodsTypeCode', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
				Cache.queryData("d_pub_goodstype").done(function(data){
			    	if(data){
			    		DataSet.goodsTypeDs.dataList(data);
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
			
			//运输方式pub_transporttype
			fldCfg =[
				        { name: 'transportTypeId', type: 'S', displayWidth: 10, length: 30},
			            { name: 'transportTypeCode', type: 'S', displayWidth: 10, length: 30},
			            { name: 'transportTypeName', type: 'S', displayWidth: 10, length: 30},
				];
			DataSet.transportTypeDs = jslet.data.createDataset('transportTypeDs', fldCfg, {keyField: 'transportTypeCode', codeField: 'transportTypeCode', nameField: 'transportTypeName', autoRefreshHostDataset:true});
			Cache.queryData("pub_transporttype").done(function(data){
		    	if(data){
		    		DataSet.transportTypeDs.dataList(data);
		    	}
		    });	
		 
		// 定义表格列属性
		customerFldCfg = [
				{ name: 'orderNo',  type: 'S', length: 30, label: '订单编号', displayWidth: 10, aggraded: true,visible:false},
				{ name: 'waybillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 10, aggraded: true,visible:false},
				{ name: 'senderCustomerId',  type: 'N', length: 30, label: '客户名称', displayWidth: 10,lookup: {dataset: "customerDs"} },
				{ name: 'senderCustomer',  type: 'S', length: 30, label: '客户名称', displayWidth: 10 ,visible:false  },
				{ name: 'payMethod',  type: 'N', length: 30, label: '支付方式', displayWidth: 10 ,visible:false  },
				{ name: 'orderTime', type: 'D', length: 30, label: '订单时间', displayWidth:19, displayFormat:'yyyy-MM-dd hh:mm:ss',visible:false},
				{ name: 'cashVotes',  type: 'N', length: 30, label: '现金票数', displayWidth: 10, aggraded: true,alignment:"center",
	            	 urlExpr: '"javascript:showCustomerCashVotesOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
				{ name: 'amount',  type: 'N', length: 30, label: '现金金额', displayWidth: 10,scale:2, aggraded: true},
				{ name: 'postVotes',  type: 'N', length: 30, label: 'POS票数', displayWidth: 10, aggraded: true ,alignment:"center",
	            	 urlExpr: '"javascript:showCustomerPostVotesOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
				{ name: 'pos',  type: 'N', length: 30, label: 'POS金额', displayWidth: 10, scale:2, aggraded: true},
				{ name: 'totalVotes',  type: 'N', length: 30, label: '合计票数', displayWidth: 10, aggraded: true,alignment:"center",
	            	 urlExpr: '"javascript:showCustomerCashVotesAndPostVotesOrderDetailWin(\'ORDER\')"',urlTarget:'clk'},
				{ name: 'totalAmountAndPos',  type: 'N', length: 30, label: '合计金额', displayWidth: 10, scale:2,aggraded: true,},
			];
		
		//表格定义 客户业务数据(tab)
		DataSet.dsCustomerPaymentStatistics = jslet.data.createDataset('dsCustomerPaymentStatistics', customerFldCfg);
		
		// 定义表格列属性
		dateFldCfg = [
				{ name: 'orderNo',  type: 'S', length: 30, label: '订单编号', displayWidth: 10, aggraded: true,visible:false},
				{ name: 'waybillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 10, aggraded: true,visible:false},
				{ name: 'senderCustomerId',  type: 'N', length: 30, label: '客户名称', displayWidth: 10,lookup: {dataset: "customerDs"},visible:false },
				{ name: 'payMethod',  type: 'N', length: 30, label: '支付方式', displayWidth: 10 ,visible:false  },
				{ name: 'senderCustomer',  type: 'S', length: 30, label: '客户名称', displayWidth: 10 ,visible:false  },
				{ name: 'orderTime', type: 'D', length: 30, label: '订单时间', displayWidth:19, displayFormat:'yyyy-MM-dd'},
				{ name: 'cashVotes',  type: 'N', length: 30, label: '现金票数', displayWidth: 10, aggraded: true,alignment:"center",
	            	 urlExpr: '"javascript:showDateCashVotesOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
				{ name: 'amount',  type: 'N', length: 30, label: '现金金额', displayWidth: 10, scale:2,aggraded: true},
				{ name: 'postVotes',  type: 'N', length: 30, label: 'POS票数', displayWidth: 10, aggraded: true ,scale:2,alignment:"center",
	            	 urlExpr: '"javascript:showDatePostVotesOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
				{ name: 'pos',  type: 'N', length: 30, label: 'POS金额', displayWidth: 10,scale:2, aggraded: true},
				{ name: 'totalVotes',  type: 'N', length: 30, label: '合计票数', displayWidth: 10, aggraded: true,alignment:"center",
	            	 urlExpr: '"javascript:showDateCashVotesAndPostVotesOrderDetailWin(\'ORDER\')"',urlTarget:'clk'},
				{ name: 'totalAmountAndPos',  type: 'N', length: 30, label: '合计金额', displayWidth: 10, scale:2,aggraded: true},
			];
		
		//表格定义 日期业务数据(tab)
		DataSet.dsDatePaymentStatistics = jslet.data.createDataset('dsDatePaymentStatistics', dateFldCfg);
		//表格展示数据 客户业务(tab)
		customerPaymentStatisticsTblCfg = { type: "DBTable", dataset: "dsCustomerPaymentStatistics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28,};
		//表格展示数据 日期业务(tab)
		datePaymentStatisticsTblCfg = { type: "DBTable", dataset: "dsDatePaymentStatistics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28,
		};
		
		//客户业务  查询数据集
		fldCfg = [	  
		     { name: 'senderCustomerId', type: 'N', length: 50, label: '客户名称', displayWidth: 8,  lookupSource: "customerDs"},
		     { name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
		     {name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'C'},
		  ];
		DataSet.customerPaymentStatisticsCriteria = jslet.data.createDataset('customerPaymentStatisticsCriteria', fldCfg);
		//日期业务查询数据集
		fldCfg = [
		    { name: 'senderCustomerId', type: 'N', length: 50, label: '客户名称', displayWidth: 8,  lookupSource: "customerDs"},
		   	{ name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
		   	{name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'D'},
		];
		DataSet.datePaymentStatisticsCriteria = jslet.data.createDataset('datePaymentStatisticsCriteria', fldCfg);
		
		module.exports = DataSet;
		
});