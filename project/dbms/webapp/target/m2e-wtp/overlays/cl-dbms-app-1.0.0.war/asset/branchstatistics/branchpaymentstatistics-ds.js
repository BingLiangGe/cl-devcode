
/**
 * Author: abin.ge
 * Date: 2015-08-20
 * Title:网点货款统计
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
		branchfldCfg = [
				{ name: 'sheetId',  type: 'N', length: 30, label: '对账ID', displayWidth: 10, aggraded: true,visible:false},
				{ name: 'receiverBranch',  type: 'S', length: 30, label: '网点名称', displayWidth: 10,lookupSource: "branchDs",mergeSame:true},
				{ name: 'payGoodsMethod',  type: 'S', length: 30, label: '支付方式', displayWidth: 10,lookupSource: "payMethodDs",visible:false},
				{ name: 'orderTime', type: 'D', length: 30, label: '订单日期', displayWidth:19, displayFormat:'yyyy-MM-dd hh:mm:ss',mergeSame:true},
				{ name: 'totalNumber',  type: 'N', length: 30, label: '总件数', displayWidth: 10, aggraded: true},
				{ name: 'totalWeight',  type: 'N', length: 30, label: '总重量', displayWidth: 10, aggraded: true},
				{ name: 'cashVotes',  type: 'N', length: 30, label: '票数', displayWidth: 10, aggraded: true ,alignment:"center",
			       	 urlExpr: '"javascript:showBranchCashVotesOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
				{ name: 'amount',  type: 'N', length: 30, label: '现金', displayWidth: 10, aggraded: true},
				{ name: 'postVotes',  type: 'N', length: 30, label: '票数', displayWidth: 10, aggraded: true,alignment:"center",
			       	 urlExpr: '"javascript:showBranchPostVotesOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
				{ name: 'pos',  type: 'N', length: 30, label: 'POS', displayWidth: 10, aggraded: true},
				{ name: 'totalVotes',  type: 'N', length: 30, label: '票数', displayWidth: 10, aggraded: true},
				{ name: 'totalAmountAndPos',  type: 'N', length: 30, label: '合计', displayWidth: 10, aggraded: true},
			];
		
		//表格定义 网点业务数据(tab)
		DataSet.dsBranchPaymentStatistics = jslet.data.createDataset('dsBranchPaymentStatistics', branchfldCfg);
		// 定义表格列属性
		datefldCfg = [
				{ name: 'sheetId',  type: 'N', length: 30, label: '对账ID', displayWidth: 10, aggraded: true,visible:false},
				{ name: 'receiverBranch',  type: 'S', length: 30, label: '网点名称', displayWidth: 10,lookupSource: "branchDs"},
				{ name: 'payGoodsMethod',  type: 'S', length: 30, label: '支付方式', displayWidth: 10,lookupSource: "payMethodDs",visible:false},
				{ name: 'orderTime', type: 'D', length: 30, label: '订单日期', displayWidth:19, displayFormat:'yyyy-MM-dd hh:mm:ss'},
				{ name: 'totalNumber',  type: 'N', length: 30, label: '总件数', displayWidth: 10, aggraded: true},
				{ name: 'totalWeight',  type: 'N', length: 30, label: '总重量', displayWidth: 10, aggraded: true},
				{ name: 'cashVotes',  type: 'N', length: 30, label: '票数', displayWidth: 10, aggraded: true ,alignment:"center",
			       	 urlExpr: '"javascript:showDateCashVotesOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
				{ name: 'amount',  type: 'N', length: 30, label: '现金', displayWidth: 10, aggraded: true},
				{ name: 'postVotes',  type: 'N', length: 30, label: '票数', displayWidth: 10, aggraded: true,alignment:"center",
			       	 urlExpr: '"javascript:showDatePostVotesOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
				{ name: 'pos',  type: 'N', length: 30, label: 'POS', displayWidth: 10, aggraded: true},
				{ name: 'totalVotes',  type: 'N', length: 30, label: '票数', displayWidth: 10, aggraded: true},
				{ name: 'totalAmountAndPos',  type: 'N', length: 30, label: '合计', displayWidth: 10, aggraded: true},
			];
		//表格定义 日期业务数据(tab)
		DataSet.dsDateBranchPaymentStatistics = jslet.data.createDataset('dsDateBranchPaymentStatistics', datefldCfg);
		
		//表格展示数据 网点业务(tab)
		branchPaymentStatisticsTblCfg = { type: "DBTable", dataset: "dsBranchPaymentStatistics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28};
		//表格展示数据 日期业务(tab)
		dateBranchPaymentStatisticsTblCfg = { type: "DBTable", dataset: "dsDateBranchPaymentStatistics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28 };
		
		//网点业务 查询条件数据集
		fldCfg = [	  
		     { name: 'receiverBranch', type: 'S', length: 50, label: '派件网点', displayWidth: 8,lookupSource: "branchDs"},
		     { name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
		     {name : 'queryType',type : 'S',length : 60,label : '查询方式', visible:false,defaultValue:'C' },
		    ];
		DataSet.branchPaymentStatisticsCriteria = jslet.data.createDataset('branchPaymentStatisticsCriteria', fldCfg);
		
		//日期业务查询数据集
		fldCfg = [	  
		     { name: 'receiverBranch', type: 'S', length: 50, label: '派件网点', displayWidth: 8,  lookupSource: "branchDs"},
		     { name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
		     {name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'C'},
	      ];
		DataSet.dateBranchPaymentStatisticsCriteria = jslet.data.createDataset('dateBranchPaymentStatisticsCriteria', fldCfg);
		module.exports = DataSet;
});