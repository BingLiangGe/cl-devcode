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
	Bizutils = require("bizutils");
	Cache = require("common").bizcache;
	
	var fldCfg = [
	   { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	   { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10},
	   { name: 'innerCode',  type: 'S', length: 30, label: '网点内部编号', visible :false}
	];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName'});
	
	var branchCode = sessionStorage.branchCode;
	//加载当前登录网点所属财务中心下的网点
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		var currentBranch;
    		$.each(data, function(key, value){
    			if(value.branchCode === branchCode){
    				currentBranch = value;
    			}
    		})
    		
    		//1. 获取用户所在中心网点
    		var centerBranch = Bizutils.recursionQueryCenterBranch(data, currentBranch);
    		var _innerCode = centerBranch.innerCode;
    		
    		DataSet.dsBranch.dataList(data);
    		DataSet.dsBranch.fixedFilter('like([innerCode], "' + _innerCode + '%")');
			DataSet.dsBranch.filtered(true);
    	}
    });

	
	//定义查询条件的数据模板属性
    var criteriaFldCfg = [
        { name: 'branchCode', type: 'S', length: 50, lookup: {dataset:"dsBranch"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},label: '操作网点', displayWidth: 10},
	   	{ name: 'queryTime', type: 'D', label: '查询时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false,required: true,valueStyle: 1},
	]; 
	DataSet.dsBranchIncomeCriteria = jslet.data.createDataset('dsBranchIncomeCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
	
	//网点营业收入统计的模板
	var fidCfg = [
	     { name: 'detailAction', type: 'S', length: 15, label: '操作', fixedValue: '<span class ="tbl-cell-event" >明细</span>', alignment:'center', displayWidth: 4, readOnly: true, urlExpr: '"javascript:rowDetailAction(\'" +[branchCode] + "\')"', urlTarget:'_self'}
	];
	DataSet.dsBranchIncome = jslet.data.createDataset('dsBranchIncome',fidCfg);
		
	// 干线费用统计明细列
	window.rowDetailAction = function(branchCode) {
		DataSet.showPage(branchCode);
	};

	module.exports = DataSet;
});