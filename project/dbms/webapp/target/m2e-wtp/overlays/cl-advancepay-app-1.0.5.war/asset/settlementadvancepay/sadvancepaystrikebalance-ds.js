define(function(require,exports,module){
	
	var common = require("common");
	
	var jslet = require('jslet-ui'),// 引入jslet包
		$ = require("$"), 
		Clui = require("clui"),
		Utils = require("common").utils;
	
	var Cache = require("bizcommon").bizcache;
	
	var advancepayTypeNum = 2;//结算预付款
	
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
	           { name: 'branchName', type: 'S', length: 10, label: '网点名称'},
    ];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',tabFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	var reqData =  {'advancepayType':advancepayTypeNum};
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
	
	// ============================================账户数据集 start==========================================
	
	var accountFldCfg=[];// 定义dataset结构对象
	
	accountFldCfg=[{ name: 'accountId', type: 'S', length: 10, label: '账户编号'},
	               { name: 'accountName', type: 'S', length: 10, label: '账户名称'},
    ];
	DataSet.dsAccount = jslet.data.createDataset('dsAccount',accountFldCfg, 
			{keyField: 'accountId',codeField: 'accountName', nameField: 'accountName', 
			 autoRefreshHostDataset: true});
	DataSet.dsAccount.recordClass('com.chenlai.cloud.advancepay.AdvanceAccount');
	DataSet.dsAccount.queryUrl("/cl-restapi/advanceaccount/query.do");
	DataSet.dsAccount.autoShowError(false);
	
	// ============================================账户数据集 end==========================================
	
	//费用类型
	tabFldCfg=[{ name: 'feeId', type: 'N', length: 5, label: '费用类型',visible : false},
	           { name: 'feeCode', type: 'S', length: 10, label: '费用编码',visible : true},
	           { name: 'feeName', type: 'S', length: 5, label: '费用名称',visible : true},
	           ] 
	//全部费用类型
	DataSet.feeTpyeDs = jslet.data.createDataset('feeTpyeDs',tabFldCfg,
			{keyField:'feeCode',codeField:'feeName',nameField:'feeName',autoRefreshHostDataset: true});
	Cache.queryData('d_pub_fee').done(function(data){
    	if(data){
    		DataSet.feeTpyeDs.dataList(data);
    		DataSet.feeTpyeDs.fixedFilter('([feeName] != "充值" && [feeName] != "提现")');
    		DataSet.feeTpyeDs.filtered(true);
    	}
    })
	
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 30, label: '网点名称', lookup: {dataset:"dsBranch"},editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetFilterByBranch"},required: true},
	           { name: 'feeCode', type: 'S', length: 30,displaywidth:10, label: '费用名称',lookup:{dataset:"feeTpyeDs"},editControl:{"type": "DBSelect"}, defaultValue:'CL9',required: true},
	           { name: 'accountId', type: 'S', length: 30, label: '账户名称', lookup: {dataset:"dsAccount"},required: true},
	           { name: 'amount', type: 'N', scale: 2, length: 10, label: '金额（元）',required: true},
	           { name: 'waybillNo', type: 'S', length: 30, label: '订单编号'}, 
	           { name: 'remark', type: 'S', length: 200, label: '备注'},
	           { name: 'advancepayType', type: 'S', length: 15, label: '货款预付款(1:货款预付款；2：结算预付款)',defauleValue: advancepayTypeNum, visible : false},
    ];
	DataSet.dsAdvanceRecord = jslet.data.createDataset('dsAdvanceRecord',tabFldCfg);
	
	
	
	DataSet.dsAdvanceRecord.onFieldChange(function(fieldName, fieldValue) {
		
		if(fieldName == 'branchCode' &&  fieldValue != null) {
			
			var accountDoneEvent = DataSet.dsAccount.query({"branchCode":fieldValue,"advancepayType":advancepayTypeNum});
			if (accountDoneEvent) {
				accountDoneEvent.done(function(result) {
					if(!result) { 
				        return;
				    } 
					if (result && result.main) {
						var data =  result.main;
						DataSet.dsAccount.dataList(null);
						DataSet.dsAccount.dataList(data);
						//jslet("#accountNameId").renderAll();
					}
				 }).fail(function(result){
					  if(!result) { //由于数据校验有错误时，data的值为undefined，不加此判断，则代码会报错。
					        return;
					    }
						Clui.show(result.errorCode,null,"warning");
				});
			};
		}
	});
	module.exports = DataSet;
});