define(function(require,exports,module){
	
	var jslet = require('jslet-ui'),// 引入jslet包
		$ = require("$"), 
		Bizutils = require("bizutils"),
		Clui = require("clui");
	
	var Utils = require("common").utils;
	var user = Utils.getUser();
	
	var Synchronizer = require("common").synchronizer;
	
	var Cache = require('bizcommon').bizcache;
	
	var accountTypeDefaultValue = Utils.request('accounttype');//默认账户类型
	
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象  
	synchronizer = new Synchronizer(2);
	
	//用户数据集
	tabFldCfg=[{ name: 'userId', type: 'N', length: 10, label: '用户ID'},
	           { name: 'userName', type: 'S', length: 10, label: '用户名称'},
   ];
	DataSet.dsUser = jslet.data.createDataset('dsUser',tabFldCfg,
			{keyField: 'userId',codeField: 'userName', nameField: 'userName',
			 autoRefreshHostDataset: true});
   Cache.queryData('pub_user').done(function(data){
    	if(data){
    		DataSet.dsUser.dataList(data);
    	}
    })
	
	//中心网点数据集
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
	           { name: 'branchName', type: 'S', length: 10, label: '网点名称'},
	           { name: 'isSettlementCenter', type: 'S', length: 10, label: '是否为中心',visible:false},
    ];
	DataSet.dsCenterBranch = jslet.data.createDataset('dsCenterBranch',tabFldCfg,
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',
			 autoRefreshHostDataset: true});
	Cache.queryData('pub_branch').done(function(data){
    	if(data){
    		DataSet.dsCenterBranch.dataList(data);
    		DataSet.dsCenterBranch.fixedFilter('[isSettlementCenter] == "'+1+'"');
			DataSet.dsCenterBranch.filtered(true);
			synchronizer.endTask();
    	}
    })
	
    //查询网点查询集
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
	           { name: 'branchName', type: 'S', length: 10, label: '网点名称'},
    ];
	DataSet.dsCriteriaBranch = jslet.data.createDataset('dsCriteriaBranch',tabFldCfg,
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',
			 autoRefreshHostDataset: true});
	if(user.isSettlementCenter == 1){//中心网点显示本网点及其子网点
		var reqData =  {'accountType':accountTypeDefaultValue};
		Utils.ajax({
			url : "/cl-restapi/advanceaccount/getadvanceaccountbranch.do",
			async : false,
			data: reqData,
			successHandler : function(result) {
				if (result && result.main) {
					var data =  result.main;
					DataSet.dsCriteriaBranch.dataList(data);
					}
				synchronizer.endTask();
			},
		});
	}else {
		DataSet.dsCriteriaBranch.insertRecord();
		DataSet.dsCriteriaBranch.setFieldValue("branchCode", user.branchCode);
		DataSet.dsCriteriaBranch.setFieldValue("branchName", user.branchName);
		synchronizer.endTask();
	}
	
	//全网点数据集
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
	           { name: 'branchName', type: 'S', length: 10, label: '网点名称'},
    ];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',tabFldCfg,
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',
			 autoRefreshHostDataset: true});
	Cache.queryData('pub_branch').done(function(data){
    	if(data){
    		DataSet.dsBranch.dataList(data);
    	}
    });
	
	//费用类型
	tabFldCfg=[
	           { name: 'feeId', type: 'S', length: 5, label: '费用类型',visible : true},
	           { name: 'feeName', type: 'S', length: 5, label: '费用名称',visible : true},
	           { name: 'feeCode', type: 'S', length: 5, label: '费用名称',visible : false}
	           ]
	//全部费用类型
	DataSet.feeTpyeDs = jslet.data.createDataset('feeTpyeDs',tabFldCfg,
			{keyField:'feeCode',codeField:'feeName',nameField:'feeName',autoRefreshHostDataset: true});
	Cache.queryData('d_pub_fee').done(function(data){
    	if(data){ 
    		DataSet.feeTpyeDs.dataList(data);
    		
    	}
    });
    
    // 查询时间选择
	DataSet.timeTypeDs = jslet.data.createEnumDataset('timeTypeDs','1:产生时间, 2:寄件时间');
	
	 // 数据来源
	DataSet.dataFromDs = jslet.data.createEnumDataset('dataFromDs','1:系统, 2:用户');
	
	 // 中心阅读状态
	DataSet.centerRedStateDs = jslet.data.createEnumDataset('centerRedStateDs','0:未读, 1:已读');
	
	 // 网点阅读状态
	DataSet.branchRedStateDs = jslet.data.createEnumDataset('branchRedStateDs','0:未读, 1:已读');
	
	   
     //预付款台账查询数据集
	 tabFldCfg=[
	            { name: 'center', type: 'S', length: 30, label: '中心名称', lookup: {dataset:"dsCenterBranch"},editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetFilterByBranch"}},
	            { name: 'branchCode', type: 'S', length: 30, label: '网点名称', lookup: {dataset:"dsCriteriaBranch"},editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetFilterByBranch"}},
	            { name: 'feeCode', type: 'S', length: 30,displaywidth:10, label: '费用名称',lookup:{dataset:"feeTpyeDs"}},
	            { name: 'centerRedState', type: 'N', length: 11, label: '中心阅读状态',lookup:{dataset:"centerRedStateDs"},nullText:'全部'},
	            { name: 'branchRedState', type: 'N', length: 11, label: '网点阅读状态',lookup:{dataset:"branchRedStateDs"},nullText:'全部'},
	            { name: 'dataFrom', type: 'N', length: 10, label: '来源',lookup:{dataset:"dataFromDs"},nullText:'全部'},
	            {name: 'timeQueryType', type : 'N',label : ' ',displayWidth : 15, length : 20,lookup:{dataset:"timeTypeDs"}, editControl:'DBRadioGroup'},
	            {name: 'timeQuery', length: 19, type: 'D', label: ' ',displayFormat:'yyyy-MM-dd hh:mm:ss', displayWidth: 12,valueStyle:1},
	            { name: 'waybillNo', type: 'S', length: 30, label: '订单编号'},  
	            { name: 'accountType', type: 'S', length: 15, label: '货款预付款(1:货款预付款；2：结算预付款)',defauleValue: accountTypeDefaultValue, visible : false},
	 ];
		DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',tabFldCfg);
	
    //预付款台账数据集
	tabFldCfg=[{ name: 'tenantId', type: 'N', length: 11, label: '租户ID', visible:false}, 
	           { name: 'recordNo', type: 'S', displayWidth: 15, length: 30, label: '流水号', aggraded:true}, 
	           { name: 'bookDate', type: 'D',displayWidth: 11,  displayFormat : 'yyyy-MM-dd hh:mm:ss', length : 20, label: '产生日期'},
	           { name: 'sendDate', type: 'D',displayWidth: 11,  displayFormat : 'yyyy-MM-dd hh:mm:ss', length : 20, label: '寄件日期'},
	           { name: 'wayBillNo', type: 'S',displayWidth: 10,  length: 30, label: '订单编号'}, 
	           { name: 'center', type: 'S', displayWidth: 8, length: 30, label: '中心名称', lookup: {dataset:"dsBranch"},editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetFilterByBranch"}},
	           { name: 'branchCode', type: 'S', displayWidth: 8, length: 30, label: '网点名称', lookup: {dataset:"dsBranch"},editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetFilterByBranch"}},
	           { name: 'dataFrom', type: 'N', displayWidth: 6, length: 10, label: '来源',lookup:{dataset:"dataFromDs"}},
	           { name: 'feeCode', type: 'S', displayWidth: 8, length: 30,displaywidth:10, label: '费用名称',lookup:{dataset:"feeTpyeDs"}},
	           { name: 'beforeBalance', type: 'N', scale: 2, displayWidth: 8, length: 10, label: '前余额'},
	           { name: 'amount', type: 'N', scale: 2, displayWidth: 8, length: 10, label: '发生金额',aggraded:true},
	           { name: 'afterBalance', type: 'N', displayWidth: 8, scale: 2, length: 10, label: '后余额'},
	           { name: 'remark', type: 'S', displayWidth: 15, length: 200, label: '备注'},
	           { name: 'operator', type: 'S', displayWidth: 6, length: 30, label: '操作人',lookup:{dataset:"dsUser"}},
	           { name: 'centerRedState', type: 'N', displayWidth: 8, length: 11, label: '中心阅读状态',lookup:{dataset:"centerRedStateDs"}},
	           { name: 'centerRedTime', type: 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth: 12,  length : 20, label: '中心阅读时间'},
	           { name: 'centerRedUser', type: 'S',displayWidth: 6,  length: 30, label: '中心阅读人',lookup:{dataset:"dsUser"}},
	           { name: 'branchRedState', type: 'N',displayWidth: 8,  length: 11, label: '网点阅读状态',lookup:{dataset:"branchRedStateDs"}},
	           { name: 'branchRedTime', type: 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth: 12,  length : 20, label: '网点阅读时间'},
	           { name: 'branchRedUser', type: 'S', displayWidth: 6, length: 30, label: '网点阅读人',lookup:{dataset:"dsUser"}}, 
	           { name: 'accountType', type: 'S', length: 15, label: '货款预付款(1:货款预付款；2：结算预付款)',defauleValue: accountTypeDefaultValue, visible : false},
    ];
	DataSet.dsAdvanceRecord = jslet.data.createDataset('dsAdvanceRecord',tabFldCfg);
	
	module.exports = DataSet;
});