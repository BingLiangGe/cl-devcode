/**
 * Title: branchquery
 * Author: Summer.Wu
 * Date: 2015-04-28
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
	    jslet = require("jslet-ui"),
	    Utils = require("common").utils,
	    Clui = require("clui"),
	    filesaver = require('common').filesaver,
	    DataSet = require("./branchquery-ds"),
	    Cache = require("common").bizcache;
	
	// 定义数据集对象
	var dsBranch = DataSet.dsBranch,
		dsCriteria = DataSet.dsCriteria;
	
	dsBranch.readOnly(true);
	
	//生成树
	function buildTree() {
	 treeCfg = { 
	        type: 'DBTreeView', 
			dataset: 'dsBranch', 
			displayFields: '[branchName]+"("+[branchCode]+")"',
	        hasCheckBox: false, 
	        expandLevel: 0
	 	};
	};
	buildTree();

		var events = {
				query: function(){
					dsBranch.queryUrl("/cl-restapi/branch/find.do");
					var doneEvent = dsBranch.query(dsCriteria.getRecord());
					doneEvent.done(function(result){
						dsBranch.dataList(Utils.sortTreeData(result.main,'branchCode','parentBranch'));
					});
				},
				
				cancel : function(){
					dsCriteria.deleteRecord();
				},
				
				dsTableExports : function(e){
					var fileName = '网点.csv', data = dsBranch.exportCsv(true, true);
					var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
				    filesaver(blob, fileName);
				},
		};
		
		/**
		 * 动态为按钮绑定事件
		 */
		var actions =  [
		        		{selector: '#btnCancle', evt:'click', func:events.cancel, actionCode: ''},
		        		{selector: '#btnSearch', evt:'click', func: events.query, actionCode: 'branch_query'},
		        		{selector: '#btnexport', evt:'click', func:events.dsTableExports, actionCode: 'branch_query'},
		        	];
	    Utils.createAction('pub_branch_query', actions);
	    
	//网点模糊查询
	window.doGetFilterByBranch = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	jslet.ui.install(null, parent.globalModule.pageDone);
});