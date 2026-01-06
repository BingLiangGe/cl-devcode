define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
	    Cache = require("bizcommon").bizcache;//引入缓存包
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 定义数据集对象
	var DataSet = {};
		
	//申购网点
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 30, displayWidth:10},
	                   { name: 'innerCode ', type: 'S', length: 20, label: '网点内码',visible : false},
	                   { name: 'branchName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(
		function(data){
			if(data){		
	    		DataSet.dsBranch.dataList(data);     		
	  			DataSet.dsBranch.fixedFilter('like([innerCode], "' + user.innerCode + '%")');
				DataSet.dsBranch.filtered(true);
	    	}
		});
	
	//物料名称
	var materialFldCfg =[{ name: 'materialId', type: 'N', label: '物料ID', length: 30, displayWidth:10, visible : false},
	                     { name: 'materialCode', type: 'S', label: '物料编码', length: 30, displayWidth:10},
	                     { name: 'materialName', type: 'S', label: '物料名称', length: 30, displayWidth:10}
		];	
	DataSet.dsMaterial = jslet.data.createDataset('dsMaterial', materialFldCfg, {keyField: 'materialId', codeField: 'materialCode', nameField: 'materialName', autoRefreshHostDataset:true});
	
	var materialCodeFldCfg =[{ name: 'materialId', type: 'N', label: '物料ID', length: 30, displayWidth:10, visible : false},
	                     { name: 'materialCode', type: 'S', label: '物料编码', length: 30, displayWidth:10},
	                     { name: 'materialName', type: 'S', label: '物料名称', length: 30, displayWidth:10}
		];	
	DataSet.dsMaterialCode = jslet.data.createDataset('dsMaterialCode', materialCodeFldCfg, {keyField: 'materialId', codeField: 'materialCode', nameField: 'materialCode', autoRefreshHostDataset:true});
	
	Cache.queryData("pub_material").done(function(data){
		DataSet.dsMaterial.dataList(data);
		DataSet.dsMaterialCode.dataList(data);
	});
	
	//支付方式pub_paymethod
	var paymethodFldCfg =[{ name: 'payMethodId', type: 'N', label: '支付方式ID', length: 30, displayWidth:10},
		                  { name: 'payMethodCode', type: 'S', label: '支付方式编码', length: 30, displayWidth:10, visible : false},
		                  { name: 'payMethodName', type: 'S', label: '支付方式名称', length: 30, displayWidth:10}
			];	
	DataSet.dsPayMethod = jslet.data.createDataset('dsPayMethod', paymethodFldCfg, {keyField: 'payMethodId', codeField: 'payMethodCode', nameField: 'payMethodName', autoRefreshHostDataset:true});
	Cache.queryData("pub_paymethod").done(
		function(data){
			if(data){		
	    		DataSet.dsPayMethod.dataList(data);     
	  			DataSet.dsPayMethod.fixedFilter('[payMethodName] != "月结"');
				DataSet.dsPayMethod.filtered(true);
	    	}
	});
	
	//用户
	var operateBranchFldCfg =[{ name: 'userId', type: 'N', length: 30,visible:false},
	                          { name: 'userCode', type: 'S', length: 30,visible:false},
	                          { name: 'userName', type: 'S', length: 30}];
	DataSet.pub_user = jslet.data.createDataset('pub_user', operateBranchFldCfg, {keyField: 'userId', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(
		function(data){
			if(data){
	    		DataSet.pub_user.dataList(data);
	    	}
	});
	
	//审核状态
	DataSet.DsauditState = jslet.data.createEnumDataset('DsauditState','0:未审核, 1:已审核');
	
	//审核状态
	DataSet.DsauditState1 = jslet.data.createEnumDataset('DsauditState1','false:未审核, true:已审核');
	
	//作废状态
	DataSet.DscancelState = jslet.data.createEnumDataset('DscancelState','0:未作废, 1:已作废');
	
	//作废状态
	DataSet.DscancelState1 = jslet.data.createEnumDataset('DscancelState1','false:未作废, true:已作废');
		
	//查询条件
	var applicationFldCfg = [
		{ name: 'applyBranch', type: 'S', length: 60, lookup: {dataset:"dsBranch"},editControl:' {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}',label: '申购网点', displayWidth: 12},
		{ name: 'materialId', type: 'N', length: 60, lookup: {dataset:"dsMaterial"},editControl:'DBAutoComplete',label: '物料名称', displayWidth: 12},
		{ name: 'payMethod', type: 'N', length: 4, label: '付款方式', displayWidth: 6,lookup: {dataset:"dsPayMethod"}},
		{ name: 'auditState', type: 'N', length: 4, label: '审核状态', displayWidth: 6,lookup: {dataset:"DsauditState"}, nullText:'(全部)'},
		{ name: 'cancelState', type: 'N', length: 4, label: '作废状态', displayWidth: 6,lookup: {dataset:"DscancelState"}, nullText:'(全部)'},	   	
 	   	{ name: 'applyTime', type: 'D', label: '申购时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,valueStyle: 1},
	];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',applicationFldCfg);
		
	//列的表头属性 
	materialapplicationFldCfg = [      
    	{ name: 'applicationId', type: 'N', length: 11,label: '申购ID',displayWidth: 6,visible : false},
    	{ name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false},
        { name: 'materialCode', type: 'S', length: 60, label: '物料编码', displayWidth: 12, readOnly:true, lookup:{dataset:"dsMaterialCode"}},
        { name: 'materialName', type: 'S', length: 60, label: '物料名称', displayWidth: 12, readOnly:true, lookup:{dataset:"dsMaterial"}},
        { name: 'applyPacks', type: 'N', length: 60, label: '申购包数', displayWidth: 12, readOnly:true},
        { name: 'applyQuantity', type: 'N', length: 60, label: '申购数量', displayWidth: 12, readOnly:true},
        { name: 'payMethod', type: 'N', length: 4, label: '付款方式', displayWidth: 6,lookup: {dataset:"dsPayMethod"},readOnly:true},
        { name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 12, readOnly:true},
        { name: 'applyBranch', type: 'S', length: 60, lookup: {dataset:"dsBranch"}, label: '申购网点', displayWidth: 12, readOnly:true},
        { name: 'applicant', type: 'N', length: 60, lookup: {dataset:"pub_user"}, label: '申购人', displayWidth: 12, readOnly:true},
        { name: 'applyTime', type: 'D', label: '申购时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,readOnly:true},
        { name: 'auditState', type: 'B', label: '审核状态',length : 4,displayWidth: 12,readOnly:true, lookup:"DsauditState1"},
        { name: 'auditor', type: 'N', length: 60, lookup: {dataset:"pub_user"}, label: '审核人', displayWidth: 12, readOnly:true},
        { name: 'auditBranch', type: 'S', length: 60, lookup: {dataset:"dsBranch"}, label: '审核网点', displayWidth: 12, readOnly:true},
        { name: 'auditTime', type: 'D', label: '审核时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,readOnly:true},
        { name: 'cancelState', type: 'B', label: '作废状态',length : 4,displayWidth: 12,readOnly:true, lookup:"DscancelState1"},
        { name: 'cancelPeople', type: 'N', length: 60, lookup: {dataset:"pub_user"}, label: '作废人', displayWidth: 12, readOnly:true},
        { name: 'cancelBranch', type: 'S', length: 60, lookup: {dataset:"dsBranch"}, label: '作废网点', displayWidth: 12, readOnly:true},
        { name: 'cancelTime', type: 'D', label: '作废时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12, readOnly:true}
    ]; 
	DataSet.dsMaterialApplication = jslet.data.createDataset('dsMaterialApplication',materialapplicationFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});