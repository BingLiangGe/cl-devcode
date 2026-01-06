define(function(require,exports,module){
	
	var jslet = require('jslet-ui'),// 引入jslet包
		$ = require("$"), 
		Utils = require("common").utils,
		Clui = require("clui");
	
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	
	var accountTypeDefaultValue = Utils.request('accounttype');//默认账户类型
	
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
	           { name: 'branchName', type: 'S', length: 10, label: '网点名称'},
    ];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',tabFldCfg, {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset: true});
	var reqData =  {'accountType':accountTypeDefaultValue};
	Utils.ajax({
		url : "/cl-restapi/advanceaccount/getadvanceaccountbranch.do",
		async : false,
		data: reqData,
		successHandler : function(result) {
			if (result && result.main) {
				var data =  result.main;
				DataSet.dsBranch.dataList(data);
			}
		},
	});
	
	//费用数据集 
	DataSet.feeTpyeDs = jslet.data.createEnumDataset('feeTpyeDs','CL10:提现,CL9:充值');  
	
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 30, label: '网点名称', lookup: {dataset:"dsBranch"},editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetFilterByBranch"},required: true},
	           { name: 'payDate', type: 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss', length : 20, label: '交款日期',required: true},
	           { name: 'feeCode', type: 'S', length: 30,displaywidth:10, label: '费用名称',lookup:{dataset:"feeTpyeDs"},editControl:{"type": "DBSelect"}, defaultValue:'CL9',required: true},
	           { name: 'amount', type: 'N', scale: 2, length: 10, label: '交款金额',required: true, regularExpr:/^(?!0+(?:\.0+)?$)\d+(?:\.\d{1,2})?$/, regularMessage:"交款金额大于0且最多两位小数！"},  
	           { name: 'remark', type: 'S', length: 200, label: '备注'},
	           { name: 'accountType', type: 'S', length: 10,label: '账户类型', defaultValue: accountTypeDefaultValue, displayWidth: 10, visible : false},
    ];
	DataSet.dsAdvanceRecord = jslet.data.createDataset('dsAdvanceRecord',tabFldCfg);
	
	module.exports = DataSet;
});