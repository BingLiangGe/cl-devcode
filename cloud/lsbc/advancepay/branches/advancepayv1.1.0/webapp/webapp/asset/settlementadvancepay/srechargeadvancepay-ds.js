define(function(require,exports,module){
	
	var jslet = require('jslet-ui'),// 引入jslet包
		$ = require("$"), 
		Utils = require("common").utils,
		Clui = require("clui");
	
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	
	var advancepayTypeNum = 2;//结算预付款
	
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
//	DataSet.dsBranch.recordClass('com.chenlai.cloud.paas.branch.Branch');
//	DataSet.dsBranch.queryUrl("/cl-restapi/advanceaccount/getadvanceaccountbranch.do");
//	DataSet.dsBranch.autoShowError(false);
//	var doneEvent = DataSet.dsBranch.query();
//	if (doneEvent) {
//		doneEvent.done(function(result) {
//			if(!result) { 
//		        return;
//		    } 
//			if (result && result.main) {
//				var data =  result.main;
//				DataSet.dsBranch.dataList(data);
//			}
//		 }).fail(function(result){
//			  if(!result) { //由于数据校验有错误时，data的值为undefined，不加此判断，则代码会报错。
//			        return;
//			    }
//				Clui.show(result.errorCode,null,"warning");
//		});
//	};
	
	
	
	
	// ============================================账户数据集 start==========================================
	
	var accountFldCfg=[];// 定义dataset结构对象
	
	accountFldCfg=[{ name: 'accountId', type: 'S', length: 10, label: '账户编号'},
	               { name: 'accountName', type: 'S', length: 10, label: '账户名称'},
	               { name: 'accountType', type: 'S', length: 10,label: '账户类型'},
    ];
	DataSet.dsAccount = jslet.data.createDataset('dsAccount',accountFldCfg, 
			{keyField: 'accountId',codeField: 'accountName', nameField: 'accountName', 
			 autoRefreshHostDataset: true});
	DataSet.dsAccount.recordClass('com.chenlai.cloud.advancepay.AdvanceAccount');
	DataSet.dsAccount.queryUrl("/cl-restapi/advanceaccount/query.do");
	DataSet.dsAccount.autoShowError(false);
	
	// ============================================账户数据集 end==========================================
	//费用数据集 
	DataSet.feeTpyeDs = jslet.data.createEnumDataset('feeTpyeDs','CL10:提现,CL9:充值');  
	
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 30, label: '网点名称', lookup: {dataset:"dsBranch"},editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetFilterByBranch"},required: true},
	           { name: 'accountId', type: 'S', length: 30, label: '账户名称', lookup: {dataset:"dsAccount"},required: true},
	           { name: 'payDate', type: 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss', length : 20, label: '交款日期',required: true},
	           { name: 'feeCode', type: 'S', length: 30,displaywidth:10, label: '费用名称',lookup:{dataset:"feeTpyeDs"},editControl:{"type": "DBSelect"}, defaultValue:'CL9',required: true},
	           { name: 'amount', type: 'N', scale: 2, length: 10, label: '交款金额',required: true, regularExpr:/^(?!0+(?:\.0+)?$)\d+(?:\.\d{1,2})?$/, regularMessage:"交款金额大于0且最多两位小数！"},  
	           { name: 'remark', type: 'S', length: 200, label: '备注'},
	           { name: 'accountType', type: 'S', length: 10,label: '账户类型', lookup: {dataset:"dsAccount"}, displayWidth: 10, visible : false},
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