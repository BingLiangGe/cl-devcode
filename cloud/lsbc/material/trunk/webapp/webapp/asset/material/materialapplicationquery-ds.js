/**
 * Title: 申购查询
 * Author: hardy.cui
 * Date: 2015-11-20
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
	    Cache = require("bizcommon").bizcache,//引入缓存包
		Utils = require('common').utils;
	
	var user = Utils.getUser();
	// 定义数据集对象
	var DataSet = {};
	
	//查询条件
	fldCfg = [
		{ name: 'applyBranch', type: 'S', length: 60, lookup: {dataset:"branchDs"},editControl:' {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}',label: '申购网点', displayWidth: 12},
		{ name: 'materialId', type: 'N', length: 60, lookup: {dataset:"materialDs"},editControl:' {"type": "DBAutoComplete","onGetFilterField":"doGetMaterialFilterField"}',label: '物料名称', displayWidth: 12},
		{ name: 'payMethod', type: 'N', length: 4, label: '付款方式', displayWidth: 6,lookup: {dataset:"payMethodDs"}, nullText: '全部'},
		{ name: 'auditState', type: 'N', length: 4, label: '审核状态', displayWidth: 6,lookup: {dataset:"auditStateDs"}, nullText: '全部'},
 	   	{ name: 'applyTime', type: 'D', label: '申购时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,valueStyle: 1},
	];
	DataSet.criteriaDs = jslet.data.createDataset('criteriaDs',fldCfg);
	
	//审核状态
	DataSet.auditStateDs = jslet.data.createEnumDataset('auditStateDs','0:未审核, 1:已审核, 2:审核取消, 3:已作废');
	
	//本网点及下属网点数据集
	var fldCfg =[{ name: 'branchCode', type: 'S', length: 30, displayWidth:10},
	             { name: 'innerCode ', type: 'S', length: 20, label: '网点内码',visible : false},
	             { name: 'branchName', type: 'S', length: 30, displayWidth:10}
	           ];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
		if(data){		
    		DataSet.branchDs.dataList(data);     		
  			DataSet.branchDs.fixedFilter('like([innerCode], "' + user.innerCode + '%")');
			DataSet.branchDs.filtered(true);
			// 设置默认申购网点
			DataSet.criteriaDs.setFieldValue('applyBranch',user.branchCode);
    	}
	});
	
	//物料数据集
	fldCfg =[{ name: 'materialId', type: 'N', label: '物料ID', length: 11, displayWidth:10, visible : false},
	         { name: 'materialCode', type: 'S', label: '物料编码', length: 30, displayWidth:10},
	         { name: 'materialName', type: 'S', label: '物料名称', length: 30, displayWidth:10},
	         { name: 'sellPrice', type: 'N', label: '物料销售单价', length: 10, displayWidth:10, visible : false},
	         { name: 'materialTypeId', type: 'S', label: '物料种类ID', length: 11, displayWidth:10, visible : false},
	         { name: 'materialUnitId', type: 'S', label: '物料单位ID', length: 11, displayWidth:10, visible : false},
	         { name: 'materialPackUnitId', type: 'S', label: '物料包装单位ID', length: 11, displayWidth:10, visible : false}
	        ];	
	DataSet.materialDs = jslet.data.createDataset('materialDs', fldCfg, {keyField: 'materialId', codeField: 'materialName', nameField: 'materialName', autoRefreshHostDataset:true});
	Cache.queryData("mat_materialmaintain").done(function(data){
		DataSet.materialDs.dataList(data);
	});
	
	//支付方式数据集
	fldCfg =[{ name: 'payMethodId', type: 'N', label: '支付方式ID', length: 30, displayWidth:10},
		     { name: 'payMethodCode', type: 'S', label: '支付方式编码', length: 30, displayWidth:10, visible : false},
		     { name: 'payMethodName', type: 'S', label: '支付方式名称', length: 30, displayWidth:10}
		    ];	
	DataSet.payMethodDs = jslet.data.createDataset('payMethodDs', fldCfg, {keyField: 'payMethodId', codeField: 'payMethodCode', nameField: 'payMethodName', autoRefreshHostDataset:true});
	Cache.queryData("pub_paymethod").done(function(data){
		if(data){		
    		DataSet.payMethodDs.dataList(data);     
  			DataSet.payMethodDs.fixedFilter('[payMethodName] != "月结"');
			DataSet.payMethodDs.filtered(true);
    	}
	});
	
	//用户数据集
	fldCfg =[{ name: 'userId', type: 'N', length: 30,visible:false},
	         { name: 'userCode', type: 'S', length: 30,visible:false},
	         { name: 'userName', type: 'S', length: 30}
	        ];
	DataSet.userDs = jslet.data.createDataset('userDs', fldCfg, {keyField: 'userId', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(function(data){
		if(data){
    		DataSet.userDs.dataList(data);
    	}
	});
	
	// 物料包装单位数据集
	fldCfg = [
	       { name: 'materialPackUnitId ',  type: 'N', length: 10, label: '物料包装单位ID'},
	       { name: 'materialPackUnitCode ', type: 'S', length: 10, label: '物料包装单位编号'},
	       { name: 'materialPackUnitName ', type: 'S', length: 10, label: '物料包装单位名称'},
	      ];
	DataSet.materialPackUnitDs = jslet.data.createDataset('materialPackUnitDs', fldCfg,{keyField: 'materialPackUnitId',
					codeField: 'materialPackUnitName',nameField: 'materialPackUnitName',autoRefreshHostDataset: true});
	Cache.queryData("mat_materialpackunit").done(function(data){
		if(data){
			DataSet.materialPackUnitDs.dataList(data);
		}
	});
	
	// 物料包装单位数据集
	fldCfg = [
	       { name: 'materialUnitId ',  type: 'N', length: 10, label: '物料单位ID'},
	       { name: 'materialUnitCode ', type: 'S', length: 10, label: '物料单位编号'},
	       { name: 'materialUnitName ', type: 'S', length: 10, label: '物料单位名称'},
	      ];
	DataSet.materialUnitDs = jslet.data.createDataset('materialUnitDs', fldCfg,{keyField: 'materialUnitId',
					codeField: 'materialUnitName',nameField: 'materialUnitName',autoRefreshHostDataset: true});
	Cache.queryData("mat_materialunit").done(function(data){
		DataSet.materialUnitDs.dataList(data);
	});
	
	// 物料种类数据集
	fldCfg = [
	       { name: 'materialTypeId ',  type: 'N', length: 10, label: '物料种类ID', visible : false},
	       { name: 'materialTypeCode ', type: 'S', length: 10, label: '物料种类编号'},
	       { name: 'materialTypeName ', type: 'S', length: 10, label: '物料种类名称'},
	      ];
	DataSet.materialTypeDs = jslet.data.createDataset('materialTypeDs', fldCfg,{keyField: 'materialTypeId',
					codeField: 'materialTypeName',nameField: 'materialTypeName',autoRefreshHostDataset: true});
	Cache.queryData("mat_materialtype").done(function(data){
		if(data){
			DataSet.materialTypeDs.dataList(data);
		}
	});
	//列的表头属性 
	fldCfg = [      
    	{ name: 'applicationId', type: 'N', length: 11,label: '申购ID',displayWidth: 6, visible: false, readOnly:true},
    	{ name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6, visible: false, readOnly:true},
    	{ name: 'applicationNo', type: 'S', length: 30,label: '申购单号',displayWidth: 10, mergeSame: true, aggraded: true, readOnly:true},
    	{ name: 'materialId', type: 'N', length: 11, label: '物料ID', displayWidth: 10, lookup: {dataset: 'materialDs'}, visible: false, readOnly:true},
        { name: 'materialCode', type: 'S', length: 60, label: '物料编码', displayWidth: 10, formula:'[materialId.materialCode]', readOnly:true},
        { name: 'materialName', type: 'S', length: 60, label: '物料名称', displayWidth: 10, formula:'[materialId.materialName]', readOnly:true},
        { name: 'sellPrice', type: 'N', length: 10, label: '销售单价', displayWidth: 10, scale: 2, formula:'[materialId.sellPrice]', readOnly:true},
        { name: 'applyPacks', type: 'N', length: 11, label: '申购包装数', displayWidth: 10, readOnly: true, required: true},
        { name: 'materialTypeId', type: 'N', length: 11, label: '物料种类', displayWidth: 10, formula:'[materialId.materialTypeId]',
        		lookup: {dataset:'materialTypeDs'}, readOnly:true},
        { name: 'materialPackUnitId', type: 'N', length: 11, label: '包装单位', displayWidth: 10, formula:'[materialId.materialPackUnitId]',
        		lookup: {dataset: 'materialPackUnitDs'}, readOnly:true},
        { name: 'applyQuantity', type: 'N', length: 11, label: '申购数量', displayWidth: 10, aggraded: true, readOnly:true},
        { name: 'materialUnitId', type: 'N', length: 11, label: '物料单位', displayWidth: 10, formula:'[materialId.materialUnitId]',
        		lookup: {dataset: 'materialUnitDs'}, readOnly:true},
        { name: 'shouldPay', type: 'N', length: 10, label: '应付款', displayWidth: 10, scale: 2, aggraded: true, readOnly:true},
        { name: 'payMethod', type: 'N', length: 11, label: '付款方式', displayWidth: 10,lookup: {dataset:"payMethodDs"}, readOnly:true},
        { name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 15, readOnly:true},
        { name: 'applyBranch', type: 'S', length: 60, label: '申购网点', displayWidth: 10, lookup: {dataset:"branchDs"}, readOnly:true},
        { name: 'applicant', type: 'N', length: 60, label: '申购人', displayWidth: 10, lookup: {dataset:"userDs"}, readOnly:true},
        { name: 'applyTime', type: 'D', label: '申购时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 15,displayWidth: 12, readOnly:true},
        { name: 'auditState', type: 'N', label: '审核状态',length : 4,displayWidth: 10, lookup: {dataset: "auditStateDs"}, readOnly:true},
        { name: 'auditor', type: 'N', length: 60,  label: '操作人', displayWidth: 10, lookup: {dataset:"userDs"}, readOnly:true},
        { name: 'auditBranch', type: 'S', length: 60, label: '操作网点', displayWidth: 10, lookup: {dataset:"branchDs"}, readOnly:true},
        { name: 'auditTime', type: 'D', label: '操作时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 15,displayWidth: 12, readOnly:true},
        { name: 'auditRemark', type: 'S', length: 60, label: '操作原因', displayWidth: 15, readOnly:true}
    ]; 
	DataSet.materialApplicationQueryDs = jslet.data.createDataset('materialApplicationQueryDs',fldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});