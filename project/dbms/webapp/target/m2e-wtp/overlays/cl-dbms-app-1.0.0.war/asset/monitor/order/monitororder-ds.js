/*
 * Title: 订单监控
 * Author: hardy.wang
 * Date: 2015-08-24
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	// 定义数据集对象
	var DataSet = {};
	// 数据集字段对象
	var tabFldCfg = [];
	
	// 1. 客户下拉框
	tabFldCfg =[{ name: 'tenantId', label: '租户ID', type: 'N', length: 11, displayWidth:10, visible:false},
	            { name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
                { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
                { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
                { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', tabFldCfg, {keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	
	// 1:已下单 、2:已分捡、3:已收货、4:已到件、5:配送中、6:派件中、7:问题件、8:留仓件、9:已签收、10:已取消、11:已退件
	// 2. 订单统计数据集配置
	tabFldCfg = [{ name: 'senderCustomerId', label: '客户名称', type: 'N', length: 11, displayWidth: 10, lookupSource: 'dsCustomer',
  		 			editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	            { name: 'countNum', label: '票数', type: 'N', length: 10, displayWidth: 10,alignment:"center",
		   			urlExpr: '"javascript:showOrderDetailWin(\'COUNTNUM\')"', urlTarget:'clk', aggraded: true},
		        { name: 'placeOrderQuantity', label: '已下单', type: 'N', length: 10, displayWidth: 8,alignment:"center",
					urlExpr: '"javascript:showOrderDetailWin(\'PLACEORDER\')"', urlTarget:'clk', aggraded: true},
				{ name: 'sortedQuantity', label: '已分捡', type: 'N', length: 10, displayWidth: 8,alignment:"center",
		    		urlExpr: '"javascript:showOrderDetailWin(\'SORTED\')"', urlTarget:'clk', aggraded: true},
	    		{ name: 'placeReceivQuantity', label: '已收货', type: 'N', length: 10, displayWidth: 8,alignment:"center",
	    			urlExpr: '"javascript:showOrderDetailWin(\'PLACERECEIV\')"', urlTarget:'clk', aggraded: true},
    			{ name: 'placeArriveQuantity', label: '已到件', type: 'N', length: 10, displayWidth: 8, alignment:"center",
		     		urlExpr: '"javascript:showOrderDetailWin(\'PLACEARRIVE\')"', urlTarget:'clk', aggraded: true},
    			{ name: 'distributionQuantity', label: '配送中', type: 'N', length: 10, displayWidth: 8, alignment:"center",
    				urlExpr: '"javascript:showOrderDetailWin(\'DISTRIBUTION\')"', urlTarget:'clk', aggraded: true},
				{ name: 'deliveringQuantity', label: '派件中', type: 'N', length: 10, displayWidth: 8, alignment:"center",
					urlExpr: '"javascript:showOrderDetailWin(\'DELIVERING\')"', urlTarget:'clk', aggraded: true},
				{ name: 'problemQuantity', label: '问题件', type: 'N', length: 10, displayWidth: 8, alignment:"center",
					urlExpr: '"javascript:showOrderDetailWin(\'PROBLEM\')"', urlTarget:'clk', aggraded: true},
				{ name: 'inwarehouseQuantity', label: '留仓件', type: 'N', length: 10, displayWidth: 8, alignment:"center",
		     		urlExpr: '"javascript:showOrderDetailWin(\'INWAREHOUSE\')"', urlTarget:'clk', aggraded: true},
	     		{ name: 'placeSignQuantity', label: '已签收', type: 'N', length: 10, displayWidth: 8, alignment:"center",
	     			urlExpr: '"javascript:showOrderDetailWin(\'PLACESIGN\')"', urlTarget:'clk', aggraded: true},
     			{ name: 'canceledQuantity', label: '已取消', type: 'N', length: 10, displayWidth: 8, alignment:"center",
					urlExpr: '"javascript:showOrderDetailWin(\'CANCELED\')"', urlTarget:'clk', aggraded: true},
				{ name: 'bounceQuantity', label: '已退件', type: 'N', length: 10, displayWidth: 8, alignment:"center",
					urlExpr: '"javascript:showOrderDetailWin(\'BOUNCE\')"', urlTarget:'clk', aggraded: true},
				{ name: 'createDate', label: '订单日期', type: 'D', length : 19, displayFormat:'yyyy-MM-dd hh:mm:ss' , displayWidth: 12, visible: false}
	             ];
	DataSet.dsOrder = new jslet.data.createDataset('dsOrder', tabFldCfg, {autoRefreshHostDataset: false});
	
	orderTableCfg = { type: "DBTable", dataset: "dsOrder", onlySpecifiedCol: true, rowHeight: 40,readOnly: true, seqColHeader: '序号',
		columns: [
	    	{ field: 'senderCustomerId'},
	    	{ field: 'countNum'},
	    	{ field: 'placeOrderQuantity'},
	    	{ field: 'sortedQuantity'},
	    	{ field: 'placeReceivQuantity'},
	    	{ field: 'placeArriveQuantity'},
	    	{ field: 'distributionQuantity'},
	    	{ field: 'deliveringQuantity'},
	    	{ field: 'problemQuantity'},
	    	{ field: 'inwarehouseQuantity'},
	    	{ field: 'placeSignQuantity'},
	    	{ field: 'canceledQuantity'},
	    	{ field: 'bounceQuantity'}]
		};
	// 4. 查询条件
	DataSet.dsCriteria = DataSet.dsOrder.clone('dsCriteria', [ 'senderCustomerId', 'createDate']);
	
	module.exports = DataSet;
});