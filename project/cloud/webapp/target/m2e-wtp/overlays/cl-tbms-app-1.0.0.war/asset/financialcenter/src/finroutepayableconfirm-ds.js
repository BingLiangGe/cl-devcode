/**
 * Title: 干线费应付确认 
 * Author: arvin.yang
 * Date: 2015-04-13
 */

define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	// 定义数据集对象
	DataSet = {},
	Cache=require("bizcache");
	
	// 数据类型下拉框数据集
	DataSet.dsConfirmState = jslet.data.createEnumDataset('dsConfirmState','2:全部,0:未确认, 1:已确认');
	
	
	var fldCfg = [{ name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
		          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName'});
		
	
	
	
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
        { name: 'branchCode', type: 'S', length: 50, lookup: {dataset:"dsBranch"},editControl:'DBAutoComplete',label: '网点名称', displayWidth: 10},
        { name: 'confirmState', type: 'N', length: 4,label: '审核状态',lookup: {dataset:"dsConfirmState"}, nullText:'(空)',displayWidth: 4},
	   	{ name: 'queryTime', type: 'D', label: '查询时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false,required: true,valueStyle: 1},
	]; 
	DataSet.dsFinRoutePayableConfirmCriteria = jslet.data.createDataset('dsFinRoutePayableConfirmCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
	
	/*var fldCfg = [
           { name: 'confirmId', type: 'S', length: 10, label: '确认ID',visible : false},
           { name: 'tenantId', type: 'S', length: 30, label: '租户ID',visible : false},
           { name: 'payableBranch', type: 'S', length: 10, label: '应付网点',visible : true},
           { name: 'receiveBranch', type: 'S', length: 30, label: '应收网点',visible : false},
           { name: 'needPayTotal', type: 'S', length: 10, label: '应付金额',visible : true},
           { name: 'creator', type: 'S', length: 30, label: '确认人',visible : false},
           { name: 'createTime', type: 'S', length: 10, label: '确认时间',visible : false},
           { name: 'confirmState', type: 'S', length: 30, label: ' 确认状态',visible : true}
      ];*/
	
	
	var fidCfg =  [
	           { name: 'detailAction',  type: 'S', length: 15, label: '操作', fixedValue: '明细', displayWidth: 5, readOnly: true, urlExpr: '"javascript:rowDetailAction(\'" +[receiveBranch] + "\',\'" +[confirmState] + "\')"', urlTarget:'_self'},
	           { name: 'payableBranch', type: 'S', length: 30, label: '支付网点',visible : true, readOnly: true, lookup: {dataset:"dsBranch"}, visible : false},
	           { name: 'receiveBranch', type: 'S', length: 30, label: '应收网点',visible : true, readOnly: true, lookup: {dataset:"dsBranch"}},
	           { name: 'needPayTotal', type: 'N', length: 10, label: '应付金额',visible : true, readOnly: true, aggraded: true},
	           { name: 'tenantId', type: 'S', length: 10, label: '租户ID',visible : true, readOnly: true,visible : false},
	           { name: 'confirmState', type: 'S', length: 10, label: ' 确认状态',visible : true, readOnly: true,lookup: {dataset:"dsConfirmState"}}
	      ];
	DataSet.dsFinRoutePayableConfirm = jslet.data.createDataset('dsFinRoutePayableConfirm',fidCfg, {keyField: 'receiveBranch',codeField: 'receiveBranch', nameField: 'receiveBranch', autoRefreshHostDataset: true});
	
	// 预配载明细列
	window.rowDetailAction = function(receiveBranch ,confirmState) {
		DataSet.showPage(receiveBranch ,confirmState);
	};
	
	
	//干线费应付明细
	
	var detailFidCfg =  [
		           { name: 'stowageNo', type: 'S', length: 12, label: '配载单号',visible : true, readOnly: true,},
		           { name: 'needPayAmount', type: 'N', length: 10, label: '应付金额合计',visible : true, readOnly: true, aggraded: true},
		           { name: 'tenantId', type: 'S', length: 10, label: '租户ID',visible : true, readOnly: true,visible : false},
		       	   { name: 'createTime', type: 'S', label: '费用产生时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 14, readOnly:true},
		          ];
	DataSet.dsFinRoutePayableConfirmDetail = jslet.data.createDataset('dsFinRoutePayableConfirmDetail',detailFidCfg, {keyField: 'receiveBranch',codeField: 'receiveBranch', nameField: 'receiveBranch', autoRefreshHostDataset: true});
	
	
	//下拉框数据集 查询时间选择
	DataSet.dsTime = jslet.data.createEnumDataset('time','1:发车时间, 2:到达时间');
	
	module.exports = DataSet;
});