/**
 * Title: branchincomestatistics-ds  网点营业收入统计
 * Author: arvin.yang
 * Date: 2015-04-21
 * */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	// 定义数据集对象
	DataSet = {},
	Cache=require("bizcache");
	
	var fldCfg = [{ name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
		          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName'});
		
	
	
	//定义查询条件的数据模板属性
    var criteriaFldCfg = [
        { name: 'branchCode', type: 'S', length: 50, lookup: {dataset:"dsBranch"},editControl:'DBAutoComplete',label: '操作网点', displayWidth: 10},
	   	{ name: 'queryTime', type: 'D', label: '查询时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false,required: true,valueStyle: 1},
	]; 
	DataSet.dsBranchIncomeCriteria = jslet.data.createDataset('dsBranchIncomeCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
	
	
	//网点营业收入统计的模板
	var fidCfg =  [
	               { name: 'detailAction',  type: 'S', length: 15, label: '操作', fixedValue: '明细', displayWidth: 5, readOnly: true, urlExpr: '"javascript:rowDetailAction(\'" +[branchCode] + "\')"', urlTarget:'_self'}
	               ];
	DataSet.dsBranchIncome = jslet.data.createDataset('dsBranchIncome',fidCfg);
		
	// 干线费用统计明细列
	window.rowDetailAction = function(branchCode) {
		DataSet.showPage(branchCode);
	};

	module.exports = DataSet;
});