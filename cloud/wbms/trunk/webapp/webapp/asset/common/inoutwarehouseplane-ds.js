/*
 * 上架、下架确认详情中库位平板图数据表格js
 *  fly.wen
 */

define(function(require,exports,module){
	var jslet = require('jslet-ui');// 引入jslet包
	var Cache = require('bizcommon').bizcache;//引入缓存包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	var Utils = require('common').utils;
	
	//左、右部库位表格创建, 默认创建五十列
	var warehouseFldCfg = [];
	var columns = [];
	for(var i = 1; i <= 50; i++){
		warehouseFldCfg.push({name: 'column' + i, label: i +'列', type: 'S', displayWidth:12});
		columns.push({field: 'column' + i});
	}
	//左侧库位面板
	DataSet.dsWarehouseLeft = jslet.data.createDataset('dsWarehouseLeft', warehouseFldCfg); 
	
	tblCfgByWareHouseLeft = { 
		type: "DBTable", dataset: "dsWarehouseLeft", rowHeight: 50, reverseSeqCol: true, seqColHeader: '层',
		columns: columns
	}
	//右侧库位面板
	DataSet.dsWarehouseRight = jslet.data.createDataset('dsWarehouseRight', warehouseFldCfg); 
	tblCfgByWareHouseRight = { 
		type: "DBTable", dataset: "dsWarehouseRight", rowHeight: 50, reverseSeqCol: true, seqColHeader: '层',
		columns: columns
	}
	
	//货物类型数据源
	var fldCfg =[{ name: 'goodsTypeId', type: 'N', visible:false},
	         { name: 'goodsTypeCode', type: 'S'},
	         { name: 'goodsTypeName', type: 'S'}];
	DataSet.goodstypeDs = jslet.data.createDataset('goodstypeDs', fldCfg, {keyField: 'goodsTypeId', codeField: 'goodsTypeCode', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
	
	//包装类型数据源
	fldCfg =[{ name: 'packageTypeId', type: 'N', visible:false},
	         { name: 'packageTypeCode', type: 'S'},
	         { name: 'packageTypeName', type: 'S'}];
	DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs', fldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeCode', nameField: 'packageTypeName', autoRefreshHostDataset:true});
	
	var goodsTblFldCfg = [
	                    { name:'seqNo', type:'N', label:'顺序号', displayWidth:10},
	              		{ name:'goodsCode', type:'S', label:'商品编码', displayWidth:10},
	              		{ name:'goodsName', type:'S', label:'商品名称', displayWidth:10},
	              		{ name:'supplierName', type:'S', label:'供应商名称', displayWidth:10},
	              		{ name:'goodsTypeId', type:'N', label:'货物类型', displayWidth:10,lookup: {dataset:"goodstypeDs"} , valueStyle: 2},
	              		{ name:'packageTypeId', type:'N', label:'包装类型', displayWidth:10,lookup: {dataset:"packageTypeDs"} , valueStyle: 2}
	              		]; 
	//出库订单商品列表
	DataSet.dsGoodsLeft = jslet.data.createDataset('dsGoodsLeft', goodsTblFldCfg);
	tblCfgByGoodsLeft = { 
			type: "DBTable", dataset: "dsGoodsLeft", rowHeight: 25,
			columns: [{field:'seqNo'},{field:'goodsCode'},{field:'goodsName'},{field:'supplierName'},{field:'goodsTypeId'},{field:'packageTypeId'}]
		}
	DataSet.dsGoodsRight = jslet.data.createDataset('dsGoodsRight', goodsTblFldCfg);
	tblCfgByGoodsRight = { 
			type: "DBTable", dataset: "dsGoodsRight", rowHeight: 25,
			columns: [{field:'seqNo'},{field:'goodsCode'},{field:'goodsName'},{field:'supplierName'},{field:'goodsTypeId'},{field:'packageTypeId'}]
		}
	module.exports = DataSet;
});