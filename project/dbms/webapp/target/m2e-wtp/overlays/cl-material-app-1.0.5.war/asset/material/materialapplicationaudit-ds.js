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
	
	Cache.queryData("mat_materialmaintain").done(function(data){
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
	
	var materialPackUnitCfg = [{ name: 'materialPackUnitId', type: 'N', length: 30,visible:false},
						       { name: 'materialPackUnitName', type: 'S', length: 30,visible:false},
						       { name: 'settlementCenter', type: 'S', length: 30,visible:false},
						       ];
	DataSet.pub_materialpackunit = jslet.data.createDataset('pub_materialpackunit', materialPackUnitCfg, {keyField: 'materialPackUnitId', codeField: 'materialPackUnitName', nameField: 'materialPackUnitName', autoRefreshHostDataset:true});
	Cache.queryData("mat_materialpackunit").done(
		function(data){
			if(data){ 
				DataSet.pub_materialpackunit.dataList(data);    
	  			DataSet.pub_materialpackunit.fixedFilter('[settlementCenter] == "'+user.settlementCenter+'"');
	  			DataSet.pub_materialpackunit.filtered(true); 
	    	}
	});
	
	var materialUnitCfg = [{ name: 'materialUnitId', type: 'N', length: 30,visible:false},
						       { name: 'materialUnitName', type: 'S', length: 30,visible:false},
						       { name: 'settlementCenter', type: 'S', length: 30,visible:false},
						       ];
	DataSet.pub_materialunit = jslet.data.createDataset('pub_materialunit', materialUnitCfg, {keyField: 'materialUnitId', codeField: 'materialUnitName', nameField: 'materialUnitName', autoRefreshHostDataset:true});
	Cache.queryData("mat_materialunit").done(
		function(data){
			if(data){ 
				DataSet.pub_materialunit.dataList(data);    
	  			DataSet.pub_materialunit.fixedFilter('[settlementCenter] == "'+user.settlementCenter+'"');
	  			DataSet.pub_materialunit.filtered(true); 
	    	}
	}); 
	
	//审核状态
	DataSet.auditStateDs = jslet.data.createEnumDataset('auditStateDs','0:未审核, 1:已审核, 2:审核取消, 3:已作废');
	
//	//审核状态
//	DataSet.DsauditState1 = jslet.data.createEnumDataset('DsauditState1','false:未审核, true:已审核');
//	
//	//作废状态
//	DataSet.DscancelState = jslet.data.createEnumDataset('DscancelState','0:未作废, 1:已作废');
//	
//	//作废状态
//	DataSet.DscancelState1 = jslet.data.createEnumDataset('DscancelState1','false:未作废, true:已作废');
		
	//查询条件
	var applicationFldCfg = [
		{ name: 'applyBranch', type: 'S', length: 60, lookup: {dataset:"dsBranch"},editControl:' {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}',label: '申购网点', displayWidth: 12},
		{ name: 'materialId', type: 'N', length: 60, lookup: {dataset:"dsMaterial"},editControl:'DBAutoComplete',label: '物料名称', displayWidth: 12},
		{ name: 'payMethod', type: 'N', length: 4, label: '付款方式', displayWidth: 6,lookup: {dataset:"dsPayMethod"}},
		{ name: 'auditState', type: 'S', length: 4, label: '审核状态', displayWidth: 6,lookup: {dataset:"auditStateDs"}, nullText:'(全部)'}, 
 	   	{ name: 'applyTime', type: 'D', label: '申购时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,valueStyle: 1},
	];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',applicationFldCfg);
	
	//列的表头属性 
	materialapplicationFldCfg = [  
    	{ name: 'applicationId', type: 'N', length: 11,label: '申购ID',displayWidth: 6,visible : false},
    	{ name: 'applicationNo', type: 'N', length: 11,label: '申购单号',displayWidth: 6,readOnly:true, mergeSame: true,}, 
    	{ name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false},
        { name: 'materialCode', type: 'S', length: 60, label: '物料编码', displayWidth: 8, readOnly:true, lookup:{dataset:"dsMaterialCode"}},  
        
        { name: 'materialName', type: 'S', length: 60, label: '物料名称', displayWidth: 8, readOnly:true, lookup:{dataset:"dsMaterial"}},
        { name: 'sellPrice', type: 'N', scale:2, length: 60, label: '销售单价', displayWidth: 6, readOnly:true, aggraded:true},
        { name: 'applyPacks', type: 'N', length: 60, label: '申购包装数', displayWidth: 6, readOnly:true, aggraded:true},
        { name: 'materialPackUnitId', type: 'S', length: 60, label: '包装单位', displayWidth: 6, readOnly:true, lookup:{dataset:"pub_materialpackunit"}},
        
        { name: 'applyQuantity', type: 'N', length: 60, label: '申购数量', displayWidth: 6, readOnly:true, aggraded:true}, 
        { name: 'shouldPay', type: 'N', length: 4, label: '应付款', displayWidth: 6,readOnly:false, aggraded:true},
        { name: 'payMethod', type: 'N', length: 4, label: '付款方式', displayWidth: 6, editControl: "DBSelect", readOnly :false, lookup: {dataset:"dsPayMethod"}},
        { name: 'auditRemark', type: 'S', length: 200, label: '操作原因', displayWidth: 12, readOnly:false}, 
        { name: 'materialUnitId', type: 'S', length: 60, label: '物料单位', displayWidth: 12, readOnly:true,lookup: {dataset:"pub_materialunit"}},
        
        { name: 'applyBranch', type: 'S', length: 60, lookup: {dataset:"dsBranch"}, label: '申购网点', displayWidth: 12, readOnly:true},
        { name: 'applicant', type: 'N', length: 60, lookup: {dataset:"pub_user"}, label: '申购人', displayWidth: 12, readOnly:true},
        { name: 'applyTime', type: 'D', label: '申购时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,readOnly:true},
        { name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 12, readOnly:true},
         
        { name: 'auditState', type: 'S', label: '审核状态',length : 4,displayWidth: 12,readOnly:true, lookup:"auditStateDs"},
        { name: 'auditor', type: 'N', length: 60, lookup: {dataset:"pub_user"}, label: '操作人', displayWidth: 12, readOnly:true},
        { name: 'auditBranch', type: 'S', length: 60, lookup: {dataset:"dsBranch"}, label: '操作网点', displayWidth: 12, readOnly:true},
        { name: 'auditTime', type: 'D', label: '操作时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,readOnly:true},
        { name: 'releaseState', type: 'N', label: '发放状态',length : 4,displayWidth: 12, visible :false},
    ];
	DataSet.dsMaterialApplication = jslet.data.createDataset('dsMaterialApplication',materialapplicationFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});