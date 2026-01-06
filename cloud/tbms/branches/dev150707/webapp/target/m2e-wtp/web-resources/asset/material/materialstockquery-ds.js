/**
 * Title: 库存查询
 * Author: wolf.lang
 * Date: 2015-08-06
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui")
	BizCache=require("bizcommon").bizcache,
	// 定义数据集对象
	DataSet = {};
	
	// 网点资料DBAutoComplete数据集 查缓存
	var branchfldCfg = [
           { name: 'branchCode ',  type: 'S', length: 10, label: '网点编码',visible : true},
           { name: 'branchName ', type: 'S', length: 10, label: '网点名称',visible : true},
           { name: 'innerCode ', type: 'S', length: 20, label: '网点内码',visible : false},
           { name: 'isSettlementCenter ', type: 'N', length: 4, label: '网点内码',visible : false}
         ];
	DataSet.branchDs = jslet.data.createDataset('branchDs', branchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});
	
	var branchLookUpFldCfg = [
            { name: 'branchCode ',  type: 'S', length: 10, label: '网点编码',visible : true},
            { name: 'branchName ', type: 'S', length: 10, label: '网点名称',visible : true},
            { name: 'innerCode ', type: 'S', length: 20, label: '网点内码',visible : false},
            { name: 'isSettlementCenter ', type: 'N', length: 4, label: '网点内码',visible : false}
          ];
 	DataSet.branchLookUpDs = jslet.data.createDataset('branchLookUpDs', branchLookUpFldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});
	
	// pub_material 物料名称
	var materialFldCfgQuery=[
	      { name: 'materialId', type: 'N', length: 11, label: '物料ID',visible:false},
          { name: 'materialName', type: 'S', length: 10, label: '物料名称'},
	];
	DataSet.dsMaterialQuery = jslet.data.createDataset('dsMaterialQuery',materialFldCfgQuery, {keyField: 'materialId',codeField: 'materialName', nameField: 'materialName',  autoRefreshHostDataset: true});
	
	var materialNameFldCfg=[
   	      { name: 'materialId', type: 'N', length: 11, label: '物料ID',visible:false},
          { name: 'materialName', type: 'S', length: 10, label: '物料名称'},
   	];
   	DataSet.dsMaterialName = jslet.data.createDataset('dsMaterialName',materialNameFldCfg, {keyField: 'materialId',codeField: 'materialName', nameField: 'materialName',  autoRefreshHostDataset: true});
	
	var safetyStockFldCfg=[
  	      { name: 'materialId', type: 'N', length: 11, label: '物料ID',visible:false},
          { name: 'safetyStock', type: 'S', length: 10, label: '安全库存'}
  	];
  	DataSet.dsSafetyStock = jslet.data.createDataset('dsSafetyStock',safetyStockFldCfg, {keyField: 'materialId',codeField: 'safetyStock', nameField: 'safetyStock',  autoRefreshHostDataset: true});
	          	
	
	BizCache.queryData("pub_material").done(function(data){
		DataSet.dsMaterialQuery.dataList(data);
		DataSet.dsMaterialName.dataList(data);
		DataSet.dsSafetyStock.dataList(data);
	});
	
	
	//库存查询条件数据集
	var fldCfg = [
	       { name: 'bocode', type: 'S', length: 30, label: '业务主键', visible:false},      
		   { name: 'branchCode', type: 'S', length: 10, label: '库存网点', displayWidth: 10, lookup:{dataset:"branchDs"}, editControl:' {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}'},
		   { name: 'materialId', type : 'S',label : '物料名称',displayWidth : 15,length : 10,lookup:{dataset:"dsMaterialQuery"}, editControl:' {"type": "DBAutoComplete"}'}
	   ];
	DataSet.dsCriteria = new jslet.data.createDataset('dsCriteria', fldCfg);
	
	//库存查询表格数据集
	fldCfg = [
	       { name: 'stockId', type: 'N', length: 11, label: '库存id',visible:false},  
	       { name: 'tenantId', type: 'N', length: 11, label: '租户id', visible:false},
	       { name: 'materialId', type: 'N', length: 11,  label: '物料id', visible:false},
	       { name: 'materialName', type: 'S', length: 20, lookup: {dataset:"dsMaterialName"},label: '物料名称', displayWidth: 12, aggraded:true},
	       { name: 'quantity', type: 'N', length: 10, label: '库存数量', displayWidth: 10, aggraded:true},	   
	       { name: 'safetyStock', type: 'S', length: 20, lookup: {dataset:"dsSafetyStock"},label: '安全库存', displayWidth: 12},
	       { name: 'branchCode', type: 'S', length: 20, lookup: {dataset:"branchLookUpDs"},label: '库存网点', displayWidth: 10},
	       { name: 'updateTime', type: 'D', label: '最后更新时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12},
	       { name: 'version', type: 'N', length: 11, label: '版本号', visible:false}
       ];
	// 创建表的数据集
	DataSet.dsMaterialStock = jslet.data.createDataset('dsMaterialStock', fldCfg);

	module.exports = DataSet;
});