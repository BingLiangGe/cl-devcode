/**
 * Title: 库存查询
 * Author: hardy.cui
 * Date: 2015-11-17
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui")
		BizCache=require("bizcommon").bizcache,
		Utils = require("common").utils,
		DataSet = {};
	var user = Utils.getUser();
	var fldCfg;
	// 网点数据集 查缓存
	fldCfg = [
           { name: 'branchCode ',  type: 'S', length: 10, label: '网点编码',visible : true},
           { name: 'branchName ', type: 'S', length: 10, label: '网点名称',visible : true},
           { name: 'innerCode ', type: 'S', length: 20, label: '网点内码',visible : false},
           { name: 'isSettlementCenter ', type: 'N', length: 4, label: '网点内码',visible : false}
         ];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});
	BizCache.queryData("pub_branch").done(function(data){
		var innerCode = user.innerCode;
		DataSet.branchDs.dataList(data);
		// 库存网点中心数据过滤
		DataSet.branchDs.fixedFilter('like([innerCode], "' + innerCode + '%") && [isSettlementCenter] === 1');
		DataSet.branchDs.filtered(true);	
	});
	
	// 物料种类数据集
	fldCfg = [
	       { name: 'materialTypeId ',  type: 'N', length: 10, label: '物料种类ID', visible : false},
	       { name: 'materialTypeCode ', type: 'S', length: 10, label: '物料种类编号'},
	       { name: 'materialTypeName ', type: 'S', length: 10, label: '物料种类名称'},
	      ];
	DataSet.materialTypeDs = jslet.data.createDataset('materialTypeDs', fldCfg,{keyField: 'materialTypeId',
					codeField: 'materialTypeName',nameField: 'materialTypeName',autoRefreshHostDataset: true});
	BizCache.queryData("mat_materialtype").done(function(data){
		if(data){
			DataSet.materialTypeDs.dataList(data);
			for(var i=0; i<data.length; i++){
				var materialTypeName = data[i].materialTypeName;
				var materialTypeId = data[i].materialTypeId;
				if(i == 0){
					$("#materialType").append('<li class="btn-tab-item active" id="all"><a href="javascript:void(0)">不限</a></li>');
					$("#all").bind('click', function() { 
						var id = this.id;
						$(".btn-tab-item").each(function(n){
							$(this).removeClass("active");
						});
						$(this).addClass("active");
						DataSet.materialStockDs.fixedFilter('[materialTypeId] != "'+ id +'"');
						DataSet.materialStockDs.filtered(true);
					});
				}
				$("#materialType").append('<li class="btn-tab-item" id='+materialTypeId+'><a href="javascript:void(0)">'+materialTypeName+'</a></li>');
				$("#"+materialTypeId).bind('click', function() { 
					var id = this.id;
					$(".btn-tab-item").each(function(n){
						$(this).removeClass("active");
					});
					$(this).addClass("active");
					DataSet.materialStockDs.fixedFilter('[materialTypeId] == "'+ id +'"');
					DataSet.materialStockDs.filtered(true);
				}); 
			}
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
	BizCache.queryData("mat_materialpackunit").done(function(data){
		DataSet.materialPackUnitDs.dataList(data);
	});
	
	// 物料包装单位数据集
	fldCfg = [
	       { name: 'materialUnitId ',  type: 'N', length: 10, label: '物料单位ID'},
	       { name: 'materialUnitCode ', type: 'S', length: 10, label: '物料单位编号'},
	       { name: 'materialUnitName ', type: 'S', length: 10, label: '物料单位名称'},
	      ];
	DataSet.materialUnitDs = jslet.data.createDataset('materialUnitDs', fldCfg,{keyField: 'materialUnitId',
					codeField: 'materialUnitName',nameField: 'materialUnitName',autoRefreshHostDataset: true});
	BizCache.queryData("mat_materialunit").done(function(data){
		DataSet.materialUnitDs.dataList(data);
	});

	// 物料维护数据集
 	fldCfg = [
   	      { name: 'materialId', type: 'N', length: 11, label: '物料ID',visible:false},
   	      { name: 'materialCode', type: 'S', length: 10, label: '物料编号'},
          { name: 'materialName', type: 'S', length: 10, label: '物料名称'},
          { name: 'perPackNum', type: 'N', length: 11, label: '包装数',visible:false},
          { name: 'safetyStock', type: 'N', length: 10, label: '安全库存',visible:false},
          { name: 'materialUnitId', type: 'N', length: 11, label: '物料单位ID',visible:false},
          { name: 'materialPackUnitId', type: 'N', length: 10, label: '物料包装单位ID',visible:false},
          { name: 'materialTypeId', type: 'N', length: 11, label: '物料种类ID',visible:false}
   	];
   	DataSet.materialDs = jslet.data.createDataset('materialDs',fldCfg, {keyField: 'materialId',
		codeField: 'materialName',nameField: 'materialName',autoRefreshHostDataset: true});
	BizCache.queryData("mat_materialmaintain").done(function(data){
		DataSet.materialDs.dataList(data);
	});
	
	
	//库存查询条件数据集
	fldCfg = [
	       { name: 'bocode', type: 'S', length: 30, label: '业务主键', visible:false},      
		   { name: 'branchCode', type: 'S', label: '库存网点', length: 10, displayWidth: 10, lookupSource: "branchDs",
	    	   editControl:' {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}'},
		   { name: 'materialId', type: 'S', label: '物料名称', length: 10, displayWidth: 15, lookupSource: "materialDs",
			   editControl:' {"type": "DBAutoComplete","onGetFilterField":"doGetMaterialFilterField"}'},
		   { name: 'materialTypeId', type: 'S', label: '物料种类', length: 10, displayWidth: 15, lookupSource: "materialTypeDs",
			   editControl:' {"type": "DBAutoComplete","onGetFilterField":"doGetMaterialTypeFilterField"}'}
	   ];
	DataSet.criteriaDs = new jslet.data.createDataset('criteriaDs', fldCfg);
	//库存查询表格数据集
	fldCfg = [
	       { name: 'stockId', type: 'N', length: 11, label: '库存id',visible:false},  
	       { name: 'tenantId', type: 'N', length: 11, label: '租户id', visible:false},
	       { name: 'materialId', type: 'N', length: 11, label: '物料id', visible:false, lookup: {dataset:"materialDs"}},
	       { name: 'materialCode', type: 'S', length: 30, label: '物料编号', displayWidth: 10, formula: '[materialId.materialCode]'},
	       { name: 'materialName', type: 'S', length: 30, label: '物料名称', displayWidth: 10, formula: '[materialId.materialName]', aggraded:true},
	       { name: 'materialTypeId', type: 'N', length: 10, label: '物料种类', displayWidth: 10, formula: '[materialId.materialTypeId]', lookup: {dataset:"materialTypeDs"}},
	       { name: 'materialPackUnitId', type: 'N', length: 10, label: '包装单位', displayWidth: 10, formula: '[materialId.materialPackUnitId]', lookup: {dataset:"materialPackUnitDs"}},
	       { name: 'perPackNum', type: 'N', length: 10, label: '包装数', displayWidth: 10, formula: '[materialId.perPackNum]'},
	       { name: 'materialUnitId', type: 'N', length: 10, label: '物料单位', displayWidth: 10, formula: '[materialId.materialUnitId]', lookup: {dataset:"materialUnitDs"}},
	       { name: 'quantity', type: 'N', length: 10, label: '库存数量', displayWidth: 10, aggraded:true},
	       { name: 'safetyStock', type: 'N', length: 10, label: '安全库存', displayWidth: 10, formula: '[materialId.safetyStock]'},
	       { name: 'branchCode', type: 'S', length: 20, label: '库存网点', displayWidth: 10, lookup: {dataset:"branchDs"}},
	       { name: 'updateTime', type: 'D', label: '最后变更时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12},
	       { name: 'version', type: 'N', length: 11, label: '版本号', visible:false}
       ];
	// 创建表的数据集
	DataSet.materialStockDs = jslet.data.createDataset('materialStockDs', fldCfg);

	module.exports = DataSet;
});