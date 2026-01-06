/**
 * Title: 干线费统计报表 
 * Author: arvin.yang
 * Date: 2015-04-17
 */

define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	// 定义数据集对象
	DataSet = {},
	Cache=require("bizcache");
	
	var fldCfg = [{ name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
		          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName'});
		
	//定义查询列的表头属性
    var criteriaFldCfg = [
        { name: 'sendBranch', type: 'S', length: 50, lookup: {dataset:"dsBranch"},editControl:'DBAutoComplete',label: '发车网点', displayWidth: 10},
	   	{ name: 'queryTime', type: 'D', label: '查询时间',displayFormat:'yyyy-MM-dd' ,length : 19, displayWidth: 12, readOnly:false,required: true,valueStyle: 1},
	]; 
	DataSet.dsFinRoutePayableStatisticsCriteria = jslet.data.createDataset('dsFinRoutePayableStatisticsCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
	
	//干线费统计的模板
	var fidCfg =  [
	               { name: 'detailAction',  type: 'S', length: 15, label: '操作', fixedValue: '明细', displayWidth: 5, readOnly: true, urlExpr: '"javascript:rowDetailAction(\'" +[createTime] + "\')"', urlTarget:'_self'}
	             //  { name: 'branchCode',  type: 'S', length: 30, label: '网点名称', readOnly: true, displayWidth: 15, lookup: {dataset:"dsBranch"}},
	              // { name: 'tenantId', type: 'S', length: 10, label: '租户ID', visible : true, readOnly: true,visible : true},
	              // { name: 'feeSum', type: 'S', length: 10, label: '总额',visible: true, readOnly: true},
		      ];
	DataSet.dsStatistics = jslet.data.createDataset('dsStatistics',fidCfg);
		
	// 干线费用统计明细列
	window.rowDetailAction = function(createTime) {
		DataSet.showPage(createTime);
	};
	
	module.exports = DataSet;
});