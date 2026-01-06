/**
 * Title: 备用金登记
 * Author: Jerry.chen
 * Date: 2015-04-14
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache,//引入缓存包
	Synchronizer = require("common").synchronizer;
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 定义数据集对象
	var DataSet = {};
	DataSet.synchronizer = new Synchronizer(2);
	
	// 网点下拉框数据集
	var fldCfg =[
       { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
       { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
       { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false},
       { name: 'branchType', type: 'S', displayWidth: 10, length: 30,visible:false}
    ];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.branchDs.dataList(data);
			var isSettlementCenter = user.isSettlementCenter;
			if(isSettlementCenter==1){
				DataSet.pettyCashBookDs.setFieldValue("center",user.branchCode);
			}
			DataSet.synchronizer.endTask();
		}
	});
	
	fldCfg =[
         { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
         { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
         { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'branchType', type: 'N', displayWidth: 10, length: 30,visible:false},
         { name: 'manageMode', type: 'N', displayWidth: 10, length: 30,visible:false},
    ];
  	DataSet.branchOneDs = jslet.data.createDataset('branchOneDs', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
  	Cache.queryData("pub_branch").done(function(data){
  		if(data){
  			DataSet.branchOneDs.dataList(data);
  			var innerCode = DataSet.branchDs.lookup('branchCode', user.branchCode, 'innerCode');
  			DataSet.branchOneDs.fixedFilter('like([innerCode], "' + innerCode + '%") && [manageMode]==1');
			DataSet.branchOneDs.filtered(true);
			DataSet.synchronizer.endTask();
  		}
  	});
	
  	  	
  //定义表头属性(主表格)
	fldCfg = [
	     { name: 'center', type: 'S', label: '财务中心', displayWidth: 10, readOnly:true,lookup:{dataset:"branchDs"},editControl:{"type": "DBAutoComplete"}},
	     { name: 'branchCode', type: 'S', label: '直营网点', displayWidth: 10, lookup:{dataset:"branchOneDs"}, required:true, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
	     { name: 'beforeAmount', type: 'N', label: '交易前金额', displayWidth: 10,scale:2, readOnly:true},
	     { name: 'tradeAmount', type: 'N', label: '交易金额',displayWidth: 10, length:10,scale:2, required:true},
	     { name: 'afterAmount', type: 'N', label: '交易后金额', displayWidth: 10, readOnly:true,scale:2},
	     { name: 'remark', type: 'S', label: '备注', displayWidth: 10}
	];
	// 创建表的数据集
	DataSet.pettyCashBookDs = jslet.data.createDataset('pettyCashBookDs',fldCfg);
	
	module.exports = DataSet;
});