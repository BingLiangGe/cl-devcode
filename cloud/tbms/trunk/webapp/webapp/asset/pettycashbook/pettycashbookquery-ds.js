/**
 * Title: 备用金查询
 * Author: wolf.lang
 * Date: 2015-04-10
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache;//引入缓存包
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 定义数据集对象
	var DataSet = {};
	
	// 网点下拉框数据集
	var fldCfg =[
       { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
       { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
       { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false},
       { name: 'branchType', type: 'S', displayWidth: 10, length: 30,visible:false},
       { name: 'settlementCenter', type: 'S', displayWidth: 10, length: 30,visible:false}
    ];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.branchDs.dataList(data);
		}
	});
	
	fldCfg =[
         { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
         { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
         { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'branchType', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'manageMode', type: 'N', displayWidth: 10, length: 30,visible:false},
    ];
  	DataSet.branchOneDs = jslet.data.createDataset('branchOneDs', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
  	Cache.queryData("pub_branch").done(function(data){
  		if(data){
  			DataSet.branchOneDs.dataList(data);
  			var innerCode = DataSet.branchDs.lookup('branchCode', user.branchCode, 'innerCode');
  			DataSet.branchOneDs.fixedFilter('(like([innerCode], "' + innerCode + '%") && [manageMode]==1) || ([innerCode]=="'+innerCode+'")');
			DataSet.branchOneDs.filtered(true);
			
			var isSettlementCenter = user.isSettlementCenter;
			if(isSettlementCenter == 0){
				DataSet.queryCriteriaCfgDs.setFieldValue('branchCode',user.branchCode);
			}
  		}
  	});
  	
  	fldCfg =[
         { name: 'userId', type: 'S', displayWidth: 10, length: 30},
         { name: 'userName', type: 'S', displayWidth: 10, length: 30},
    ];
  	DataSet.userDs = jslet.data.createDataset('userDs', fldCfg, {keyField: 'userId', codeField: 'userId', nameField: 'userName', autoRefreshHostDataset:true});
  	Cache.queryData("pub_user").done(function(data){
  		if(data){
  			DataSet.userDs.dataList(data);
  		}
  	});
  	  	
	
	//扫描类型数据集
	DataSet.typeDs = jslet.data.createEnumDataset('typeDs','1:收入, 2:支出');
	
	var queryCriteriaCfg = [
	       {name: 'branchCode', type: 'S', label: '直营网点',displayWidth: 10,lookup:{"dataset":"branchOneDs"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
	       {name: 'inoutType', type: 'S', label: '类型', displayWidth: 10, lookup: {dataset:"typeDs"}},
	       {name: 'center', type: 'S', label: '财务中心', displayWidth: 10, visible:true},
	       {name: 'costItem', type: 'S', label: '用途', displayWidth: 10},
	       {name: 'bookTime', type: 'D',length:19, label: '操作时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	];
	DataSet.queryCriteriaCfgDs = jslet.data.createDataset('queryCriteriaCfgDs', queryCriteriaCfg);
	
  //定义表头属性(主表格)
	var fldCfg = [
	     { name: 'bookId', type: 'N', label: 'ID', displayWidth: 5},
	     { name: 'center', type: 'S', label: '财务中心', displayWidth: 10, lookup: {dataset:"branchDs"}},
	     { name: 'branchCode', type: 'S', label: '直营网点', displayWidth: 12, lookup: {dataset:"branchDs"}},
	     { name: 'inOutType', type: 'S', label: '类型', displayWidth: 7, lookup: {dataset:"typeDs"}},
	     { name: 'costItem', type: 'S', label: '用途', displayWidth: 10},
	     { name: 'beforeAmount', type: 'S', label: '交易前余额', displayWidth: 7, scale:2},
	     { name: 'tradeAmount', type: 'S', label: '交易金额', displayWidth: 7, scale:2},
	     { name: 'afterAmount', type: 'S', label: '交易后余额', displayWidth: 7, scale:2},
	     { name: 'bookBranch', type: 'S', label: '操作网点', displayWidth: 7,lookup: {dataset:"branchDs"}},
	     { name: 'booker', type: 'S', label: '操作人', displayWidth: 7,lookup: {dataset:"userDs"}},
	     { name: 'bookTime', type: 'D', length:19, label: '操作时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	     { name: 'remark', type: 'S', label: '备注', displayWidth: 7}
	];
	// 创建表的数据集
	DataSet.pettyCashBookDs = jslet.data.createDataset('pettyCashBookDs', fldCfg);
	
	module.exports = DataSet;
});