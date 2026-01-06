define(function(require,exports,module){
	var jslet = require('jslet-ui');// 引入jslet包
	var Cache = require('bizcommon').bizcache;//引入缓存包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	var Utils = require('common').utils;
	var AllocationUtils = require('allocationutils');//库位分配公共js
	

	//一、仓位表格
	//初始化表格，添加一个备注列，且不显示该列，只因为要先构建表格
	var warehouseFldCfg = [{name: 'remark', label: '备注', type: 'S', displayWidth:12, visible: false}];
	DataSet.dsWarehouseByStock = jslet.data.createDataset('dsWarehouseByStock', warehouseFldCfg); 
	tblCfgWareHouseByStock = { 
		type: "DBTable", dataset: "dsWarehouseByStock", rowHeight: 50, reverseSeqCol: true, seqColHeader: '层', autoClearSelection: false
	}
	
	//二、仓库中的商品dataset
	tabFldCfg = [
 		{ name: 'warehouseCode', label: '库位编码', type: 'S', length: 30, displayWidth: 10},
 		{ name: 'rowWarehouseCode', label: '排的库位编码', type: 'S', length: 30, displayWidth: 10, visible: false},
 		
 		{ name: 'wholeCode', label: '库位前缀编码', type: 'S', length: 30, displayWidth: 10, visible: false},
 		{ name: 'orderId', label: '订单ID', type: 'N', length: 30, displayWidth: 10, visible: false},
 		{ name: 'goodsId', label: '商品ID', type: 'N', length: 30, displayWidth: 10, visible: false},
 		
 		{ name: 'seqNo', label: '排序', type: 'N', length: 30, displayWidth: 4},
 		{ name: 'goodsCode', label: '货物编号', type: 'S', length: 30, displayWidth: 10, aggraded: true, aggradedBy: 'goodsCode'},
 		{ name: 'goodsName', label: '货物名称', type: 'S', length: 30, displayWidth: 10},
 		{ name: 'supplierName', label: '供应商', type: 'S', length: 30, displayWidth: 10},
 		{ name: 'goodsTypeId', label: '类型', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'packageTypeId', label: '包装', type: 'N', length: 30, displayWidth: 10},
 		
 		{ name: 'quantity', label: '数量', type: 'N', length: 30, displayWidth: 10, visible: false},
 		{ name: 'plength', label: '包装长度', type: 'S', length: 30, displayWidth: 10, scale: 2, visible: false},
 		{ name: 'pwidth', label: '包装宽度', type: 'N', length: 30, displayWidth: 10, scale: 2, visible: false},
 		{ name: 'pheight', label: '包装高度', type: 'N', length: 30, displayWidth: 10, scale: 2, visible: false},
 		{ name: 'totalPackageVolume', label: '包装体积', type: 'N', length: 30, displayWidth: 10, visible: false},
 		
 		{ name: 'wlength', label: '仓位长度', type: 'N', length: 30, displayWidth: 10, scale: 2, visible: false},
 		{ name: 'wwidth', label: '仓位宽度', type: 'N', length: 30, displayWidth: 10, scale: 2, visible: false},
 		{ name: 'wheight', label: '仓位高度', type: 'N', length: 30, displayWidth: 10, scale: 2, visible: false},
 		{ name: 'warehouseVolume', label: '仓位体积', type: 'N', length: 30, displayWidth: 10, scale: 2, visible: false},
 		{ name: 'unitVolumeRatio', label: '商品所在体积比例', type: 'N', length: 30, displayWidth: 10, scale: 2, visible: false},
 		
 		{ name: 'isStock', label: '是否已经入库', type: 'N', length: 30, displayWidth: 10, visible: false},
 		{ name: 'similarGoods', label: '是否为同类商品', type: 'N', length: 30, displayWidth: 10, visible: false},
 		{ name: 'rowNo', label: '排序号', type: 'N', length: 30, displayWidth: 10, visible: false},
 		{ name: 'columnNo', label: '列序号', type: 'N', length: 30, displayWidth: 10, visible: false},
 		{ name: 'layerNo', label: '层序号', type: 'N', length: 30, displayWidth: 10, visible: false},
 	  ];
 	DataSet.dsGoodsByStock = jslet.data.createDataset('dsGoodsByStock', tabFldCfg, {autoRefreshHostDataset: false});
 	tblCfgGoodsDetailByStock = { 
 			type: "DBTable", dataset: "dsGoodsByStock"
 		}
	
	
	//四、要保存在库存的商品数据集
//	tabFldCfg = [
//		{ name: 'branchCode', type:'S', label:'网点编号', displayWidth:10, visible: true},
//	 	{ name: 'customerId', type:'N', label:'客户ID', displayWidth:10, visible: true},
//		
// 		{ name: 'warehouseCode', label: '库位编码', type: 'S', length: 30, displayWidth: 10},
// 		{ name: 'prefixCode', label: '库位前缀编码（排）', type: 'S', length: 30, displayWidth: 10},
// 		{ name: 'orderId', label: '订单ID', type: 'N', length: 30, displayWidth: 10},
// 		{ name: 'goodsId', label: '商品ID', type: 'N', length: 30, displayWidth: 10},
// 		{ name: 'goodscode', label: '商品编号', type: 'S', length: 30, displayWidth: 10},
// 		
// 		{ name: 'quantity', label: '数量', type: 'N', length: 30, displayWidth: 10},
// 		
// 		{ name: 'stockType', label: '库存类型(1:预分配)', type: 'S', length: 30, displayWidth: 10},
// 		{ name: 'rowNo', label: '排', type: 'N', length: 30, displayWidth: 10},
// 		{ name: 'columnNo', label: '列', type: 'N', length: 30, displayWidth: 10},
// 		{ name: 'layerNo', label: '层', type: 'N', length: 30, displayWidth: 10},
// 		{ name: 'volumeIn', label: '仓位剩余体积', type: 'N', length: 30, displayWidth: 10, scale: 2},
// 		{ name: 'seqNo', label: '商品在仓位中的摆放位置', type: 'S', length: 30, displayWidth: 10},
// 	  ];
// 	DataSet.dsGoodsByStock = jslet.data.createDataset('dsGoodsByStock', tabFldCfg, {autoRefreshHostDataset: false, 
// 		keyField: 'warehouseCode', codeField: 'warehouseCode', nameField: 'warehouseCode'});
 	
 	
 	
 	
		
		
		
	
	module.exports = DataSet;
});