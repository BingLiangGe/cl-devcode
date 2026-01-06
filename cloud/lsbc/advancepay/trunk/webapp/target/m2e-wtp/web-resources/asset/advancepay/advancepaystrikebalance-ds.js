define(function(require,exports,module){
	
	var common = require("common");
	
	var jslet = require('jslet-ui'),// 引入jslet包
		$ = require("$"), 
		Clui = require("clui"),
		Utils = require("common").utils;
	
	
	var accountTypeDefaultValue = Utils.request('accounttype');//默认账户类型
	
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
	           { name: 'branchName', type: 'S', length: 10, label: '网点名称'},
    ];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',tabFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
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
	
	//费用类型
	tabFldCfg=[
           { name: 'feeId', type: 'N', length: 5, label: '费用类型',visible : false},
           { name: 'feeCode', type: 'S', length: 10, label: '费用编码',visible : true},
           { name: 'feeName', type: 'S', length: 5, label: '费用名称',visible : true},
    ]; 
	DataSet.feeTpyeDs = jslet.data.createDataset('feeTpyeDs',tabFldCfg, {keyField:'feeCode',codeField:'feeName',nameField:'feeName',autoRefreshHostDataset: true});
	
	tabFldCfg=[
           {name: 'branchCode', type: 'S', length: 30, label: '网点名称', lookup: {dataset:"dsBranch"},editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetFilterByBranch"},required: true},
           {name: 'feeCode', type: 'S', length: 30,displaywidth:10, label: '费用名称',lookup:{dataset:"feeTpyeDs"},editControl:{"type": "DBSelect"},required: true},
           {name: 'amount', type: 'N', scale: 2, length: 10, label: '金额（元）',required: true},
           {name: 'waybillNo', type: 'S', length: 30, label: '订单编号'}, 
           {name: 'remark', type: 'S', length: 200, label: '备注'},
           {name: 'accountType', type: 'S', length: 15, label: '货款预付款(1:货款预付款；0：结算预付款)',defauleValue: accountTypeDefaultValue, visible : false},
    ];
	DataSet.dsAdvanceRecord = jslet.data.createDataset('dsAdvanceRecord',tabFldCfg);
	
	module.exports = DataSet;
});