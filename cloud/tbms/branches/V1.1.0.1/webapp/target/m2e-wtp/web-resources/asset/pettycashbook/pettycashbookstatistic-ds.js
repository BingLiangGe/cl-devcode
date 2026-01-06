/**
 * Title: 备用金统计
 * Author: wolf.lang
 * Date: 2015-04-10
 */
define(function(require,exports,module){
	
	var jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache;
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 定义数据集对象
	var DataSet = {};
	
	// 网点下拉框数据集
	var branchFldCfg =[
       { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
       { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false},
       { name: 'branchType', type: 'N', displayWidth: 10, length: 30,visible:false},
       { name: 'manageMode', type: 'N', displayWidth: 10, length: 30,visible:false},
       { name: 'branchName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsBranch = jslet.data.createDataset('pub_branch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
			var innerCode = DataSet.dsBranch.lookup('branchCode', user.branchCode, 'innerCode');
  			DataSet.dsBranch.fixedFilter('(like([innerCode], "' + innerCode + '%") && [manageMode]==1)');
			DataSet.dsBranch.filtered(true);
			
			var isSettlementCenter = user.isSettlementCenter;
			if(isSettlementCenter == 1){
				DataSet.queryCriteriaCfgDs.setFieldValue("center", user.branchCode);
			}
		}
	});
	
	var queryCriteriaCfg = [
	       { name: 'center', type: 'S', label: '财务中心', displayWidth: 10, readOnly:true, lookup:{"dataset":"pub_branch"}, editControl:{"type": "DBAutoComplete"}},
	       { name: 'branchCode', type: 'S', label: '直营网点', displayWidth: 10,lookup:{"dataset":"pub_branch"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
	];
	DataSet.queryCriteriaCfgDs = jslet.data.createDataset('queryCriteriaCfgDs', queryCriteriaCfg);

	//定义表头属性(主表格)
	var fldCfg = [
	     { name: 'center', type: 'S', label: '财务中心', displayWidth: 10, lookup: {dataset:"pub_branch"}},
	     { name: 'branchCode', type: 'S', label: '直营网点', displayWidth: 12, lookup: {dataset:"pub_branch"}},
	     { name: 'balance', type: 'N',scale:2, label: '当前余额', displayWidth: 10}
	];
	// 创建表的数据集
	DataSet.pettyCashBookDs = jslet.data.createDataset('pettyCashBookDs', fldCfg);
	
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '转入';
			a.href = 'javascript:void(0);';
            a.onclick=function(){
            	setTimeout(function(){
            		$("#pcbFrame").attr('src','pettycashbookadd.html');
            		DataSet.showPage();
            	}, 1);
            }
            oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            otd.appendChild(oDiv);
            oDiv.appendChild(a);
		}
    };
	
	tblCfg = { type: "DBTable", dataset: "pettyCashBookDs", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28,
            columns: [
	              {cellRender: commandCellRender,width:100,label:'操作',displayWidth: 5}
	        ]
    };
	module.exports = DataSet;
});