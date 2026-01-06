/**
 * Title: 物料申购DS
 * Author: wolf.lang
 * Date: 2015-11-09
 * */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
	    Cache = require("bizcommon").bizcache;//引入缓存包
	
	var Utils = require('common').utils;
	var user = Utils.getUser();

	var Synchronizer = require("common").synchronizer;	

	// 加载同步器
    var synchronizer = new Synchronizer(4);

    // 定义数据集对象
	var DataSet = {};
		
	//申购网点
	var branchFldCfg =[
		{ name: 'branchCode', type: 'S', length: 30, displayWidth:10},
		{ name: 'innerCode ', type: 'S', length: 20, label: '网点内码',visible : false},
		{ name: 'branchName', type: 'S', length: 30, displayWidth:10}
	];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(
			function(data){
				if(data){		
		    		DataSet.dsBranch.dataList(data);     		
		  			DataSet.dsBranch.fixedFilter('like([innerCode], "' + user.innerCode + '%")');
					DataSet.dsBranch.filtered(true);
		    	}
			});
	//物料
	var materialFldCfg =[
		{ name: 'materialId', type: 'N', length: 11, label: '物料ID', displayWidth: 8,visible:false},  
		{ name: 'materialCode', type: 'S', length: 30, label: '物料编号', displayWidth: 8},  
		{ name: 'materialName', type: 'S', length: 60, label: '物料名称', displayWidth: 8},
		{ name: 'supplier', type: 'S', length: 60, label: '供应商', displayWidth: 8},
		{ name: 'materialTypeId', type: 'N', length: 11, label: '物料种类', displayWidth: 8},
		{ name: 'materialUnitId', type: 'N', length: 11, label: '物料单位', displayWidth: 8},
		{ name: 'perPackNum', type: 'N', length: 11, label: '每包数量', displayWidth: 8},
		{ name: 'purchasePrice', type: 'N', length: 12, label: '采购单价', displayWidth: 8, scale:2},
		{ name: 'materialPackUnitId', type: 'N', length: 11, label: '包装', displayWidth: 4, lookup:"dsMaterialPackUnit"},
		{ name: 'sellPrice', type: 'N', length: 60, label: '销售单价', displayWidth: 8, scale:2},
		{ name: 'shouldPay', type: 'N', length: 10, label: '应付款', displayWidth: 8, scale:2},
		{ name: 'safetyStock', type: 'N', length: 10, label: '安全库存', displayWidth: 8},
		{ name: 'state', type: 'N', length: 10, label: '状态', displayWidth: 8},
		{ name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 8},
	];	
	DataSet.dsMaterial = jslet.data.createDataset('dsMaterial', materialFldCfg, {keyField: 'materialId', codeField: 'materialCode', nameField: 'materialName', autoRefreshHostDataset:true});

	//物料Code
	var materialCodeFldCfg =[
		{ name: 'materialId', type: 'N', label: '物料ID', length: 30, displayWidth:10, visible : false},
		{ name: 'materialCode', type: 'S', label: '物料编号', length: 30, displayWidth:10},
		{ name: 'materialName', type: 'S', label: '物料名称', length: 30, displayWidth:10, visible : false}
	];	
	DataSet.dsMaterialCode = jslet.data.createDataset('dsMaterialCode', materialCodeFldCfg, {keyField: 'materialCode', codeField: 'materialCode', nameField: 'materialCode', autoRefreshHostDataset:true});
	
	//物料Name
	var materialNameFldCfg =[
 		{ name: 'materialId', type: 'N', label: '物料ID', length: 30, displayWidth:10, visible : false},
 		{ name: 'materialCode', type: 'S', label: '物料编号', length: 30, displayWidth:10, visible : false},
 		{ name: 'materialName', type: 'S', label: '物料名称', length: 30, displayWidth:10}
 	];
 	DataSet.dsMaterialName = jslet.data.createDataset('dsMaterialName', materialNameFldCfg, {keyField: 'materialName', codeField: 'materialName', nameField: 'materialName', autoRefreshHostDataset:true});
	
 	DataSet.materialData;
	Cache.queryData("mat_materialmaintain").done(
			function(data){
				if(data){
					DataSet.materialData = data;
				    synchronizer.done(function(){
				    	DataSet.dsMaterial.dataList(data);
			    		DataSet.dsMaterialCode.dataList(data);
			    		DataSet.dsMaterialName.dataList(data);
			    		
			    		//过滤出只有非停用的数据 '1':'启用','0':'停用'
			    		DataSet.dsMaterialApplication.dataList(data);
			  			DataSet.dsMaterialApplication.fixedFilter('[state] != "0"');
						DataSet.dsMaterialApplication.filtered(true);
				    });
		    	}
			});
	
	//支付方式pub_paymethod
	var paymethodFldCfg =[
		{ name: 'payMethodId', type: 'N', label: '支付方式ID', length: 30, displayWidth:10},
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
					synchronizer.endTask();
		    	}
			});
	
	//用户
	var operateUserFldCfg =[
		{ name: 'userId', type: 'N', length: 30,visible:false},
		{ name: 'userCode', type: 'S', length: 30,visible:false},
		{ name: 'userName', type: 'S', length: 30}
	];
	DataSet.pub_user = jslet.data.createDataset('pub_user', operateUserFldCfg, {keyField: 'userId', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(function(data){
		if(data){
    		DataSet.pub_user.dataList(data);
    	}
	});
	
	// 物料种类
	var materialTypeFldCfg=[{ name: 'materialTypeId', type: 'N', length: 11, label: '物料种类Id', visible:false},
                  { name: 'materialTypeCode', type: 'S', length: 30, label: '物料种类编码'},
                  { name: 'materialTypeName', type: 'S', length: 30, label: '物料种类名称'}
	];
	DataSet.dsMaterialType = jslet.data.createDataset('dsMaterialType',materialTypeFldCfg, {keyField: 'materialTypeId',codeField: 'materialTypeCode', nameField: 'materialTypeName',  autoRefreshHostDataset: true});

	// 物料种类信息
	Cache.queryData("mat_materialtype").done(function(data){
		if(data){
			$("#materialType").append('<li class="btn-tab-item" id="allType"><a href="javascript:void(0)">不限</a></li>');
			$("#allType").bind('click', function() { 
				DataSet.dsMaterialApplication.filtered(false);
			});
			for(var i=0, len=data.length; i<len; i++){
				var materialTypeName =  data[i].materialTypeName;
				var materialTypeId = data[i].materialTypeId;
				$("#materialType").append('<li class="btn-tab-item" id='+materialTypeId+'><a href="javascript:void(0)">'+materialTypeName+'</a></li>');
				$("#"+materialTypeId).bind('click', function() { 
					var id = this.id;
					DataSet.dsMaterialApplication.fixedFilter('[materialTypeId] == "'+id +'"');
					DataSet.dsMaterialApplication.filtered(true);
				}); 
			}
			DataSet.dsMaterialType.dataList(data);
		}
		synchronizer.endTask();
	});
	
	
	// 物料包装
	var materialPackUnitFldCfg=[{ name: 'materialPackUnitId', type: 'N', length: 11, label: '物料包装单位Id', visible:false},
	              { name: 'materialPackUnitCode', type: 'S', length: 30, label: '物料包装单位编码'},
	              { name: 'materialPackUnitName', type: 'S', length: 30, label: '物料包装单位名称'}
	];
	DataSet.dsMaterialPackUnit = jslet.data.createDataset('dsMaterialPackUnit',materialPackUnitFldCfg, {keyField: 'materialPackUnitId',codeField: 'materialPackUnitCode', nameField: 'materialPackUnitName',  autoRefreshHostDataset: true});
	// 物料包装类型信息
	Cache.queryData("mat_materialpackunit").done(function(data){
		DataSet.dsMaterialPackUnit.dataList(data);
		synchronizer.endTask();
	});
	
	// 物料单位
	var materialUnitFldCfg=[{ name: 'materialUnitId', type: 'N', length: 11, label: '物料单位Id', visible:false},
  	              { name: 'materialUnitCode', type: 'S', length: 30, label: '物料单位编码'},
  	              { name: 'materialUnitName', type: 'S', length: 30, label: '物料单位名称'}
  	];
  	DataSet.dsMaterialUnit = jslet.data.createDataset('dsMaterialUnit',materialUnitFldCfg, {keyField: 'materialUnitId',codeField: 'materialUnitCode', nameField: 'materialUnitName',  autoRefreshHostDataset: true});
	// 物料单位
	Cache.queryData("mat_materialunit").done(function(data){
		DataSet.dsMaterialUnit.dataList(data);
		synchronizer.endTask();
	});
	
	//查询条件
	var applicationFldCfg = [
		{ name: 'materialCode', type: 'S', length: 60, lookup: {dataset:"dsMaterialCode"}, label: '物料编号', displayWidth: 12},
		{ name: 'materialName', type: 'S', length: 60, lookup: {dataset:"dsMaterialName"}, label: '物料名称', displayWidth: 12},
	];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',applicationFldCfg);

	//物料主表格信息 
	var materialApplicationFldCfg = [      
    	{ name: 'materialId', type: 'N', length: 11, label: '物料ID', lookup: {dataset:"dsMaterial"}, displayWidth: 8, readOnly:true, visible:false},
    	{ name: 'materialCode', type: 'S', length: 60, label: '物料编号', formula:"[materialId.materialCode]", displayWidth: 8, readOnly:true},
        { name: 'materialName', type: 'S', length: 60, label: '物料名称', displayWidth: 8, readOnly:true, formula:"[materialId.materialName]"},
        { name: 'materialTypeId', type: 'N', length: 60, label: '物料种类', displayWidth: 8, readOnly:true, lookup: {dataset:"dsMaterialType"}},
        { name: 'materialPackUnitId', type: 'N', length: 60, label: '包装单位', displayWidth: 8, readOnly:true, lookup: {dataset:"dsMaterialPackUnit"}},
        { name: 'materialUnitId', type: 'N', length: 60, label: '物料单位', displayWidth: 8, readOnly:true, lookup: {dataset:"dsMaterialUnit"}},
        { name: 'sellPrice', type: 'N', length: 60, label: '销售单价', displayWidth: 8, scale:2, readOnly:true},
        { name: 'applyPacks', type: 'N', length: 60, label: '申购包装数', displayWidth: 8, readOnly:false, required:true},
        { name: 'applyQuantity', type: 'N', length: 60, label: '申购数量', displayWidth: 8, readOnly:true},
        { name: 'shouldPay', type: 'N', length: 10, label: '应付款', displayWidth: 8, scale:2, readOnly:true},
        { name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 8, readOnly:false},
        { name: 'perPackNum', type: 'N', length: 11, label: '每包数量', displayWidth: 8, readOnly:true, visible:false},
		{ name: 'purchasePrice', type: 'N', length: 12, label: '采购单价', displayWidth: 8, scale:2, readOnly:true, visible:false},
		{ name: 'state', type: 'N', length: 10, label: '状态', displayWidth: 8, visible:false}
 	];
	DataSet.dsMaterialApplication = jslet.data.createDataset('dsMaterialApplication',materialApplicationFldCfg, {autoRefreshHostDataset : true});

	var alertQueryFldCfg = [
	    { name: 'payMethod', type: 'N', length: 4, label: '付款方式', displayWidth: 6,lookup: {dataset:"dsPayMethod"}, required:true},
    ];
	DataSet.dsAlertQuery = jslet.data.createDataset('dsAlertQuery',alertQueryFldCfg, {autoRefreshHostDataset : true});
	
	//物料弹出框表格信息 
	var materialApplicationAlertFldCfg = [      
		{ name: 'materialId', type: 'N', length: 11, label: '物料ID', lookup: {dataset:"dsMaterial"}, displayWidth: 8, readOnly:true, visible:false},
		{ name: 'materialCode', type: 'S', length: 60, label: '物料编号', formula:"[materialId.materialCode]", displayWidth: 8, readOnly:true},
		{ name: 'materialName', type: 'S', length: 60, label: '物料名称', displayWidth: 8, readOnly:true, formula:"[materialId.materialName]"},
		{ name: 'materialTypeId', type: 'N', length: 60, label: '物料种类', displayWidth: 8, readOnly:true, lookup: {dataset:"dsMaterialType"}},
		{ name: 'materialPackUnitId', type: 'N', length: 60, label: '包装单位', displayWidth: 8, readOnly:true, lookup: {dataset:"dsMaterialPackUnit"}},
        { name: 'materialUnitId', type: 'N', length: 60, label: '物料单位', displayWidth: 8, readOnly:true, lookup: {dataset:"dsMaterialUnit"}},
		{ name: 'sellPrice', type: 'N', length: 60, label: '销售单价', displayWidth: 8, scale:2, readOnly:true},
		{ name: 'applyPacks', type: 'N', length: 60, label: '申购包装数', displayWidth: 8, readOnly:false, required:true},
		{ name: 'applyQuantity', type: 'N', length: 60, label: '申购数量', displayWidth: 8, readOnly:true},
		{ name: 'shouldPay', type: 'N', length: 10, label: '应付款', displayWidth: 8, scale:2, readOnly:true},
		{ name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 8, readOnly:false},
		{ name: 'perPackNum', type: 'N', length: 11, label: '每包数量', displayWidth: 8, readOnly:true, visible:false},
		{ name: 'purchasePrice', type: 'N', length: 12, label: '采购单价', displayWidth: 8, scale:2, readOnly:true, visible:false},
		{ name: 'state', type: 'N', length: 10, label: '状态', displayWidth: 8, visible:false}
 	]; 
	DataSet.dsMaterialApplicationAlert = jslet.data.createDataset('dsMaterialApplicationAlert',materialApplicationAlertFldCfg, {autoRefreshHostDataset : true});
	
	module.exports = DataSet;
});