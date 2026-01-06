define(function(require,exports,module){
	var jslet = require('jslet-ui');// 引入jslet包
	var Cache = require('bizcommon').bizcache;//引入缓存包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	var Utils = require('common').utils;
	
	

	// 一、库位表格dataset
	var warehouseFldCfg = [{name: 'remark', label: '备注', type: 'S', displayWidth:12, visible: false}];
	DataSet.dsWarehouse = jslet.data.createDataset('dsWarehouse', warehouseFldCfg); 
	tblCfgByWareHouse = { 
		type: "DBTable", dataset: "dsWarehouse", rowHeight: 50, reverseSeqCol: true, seqColHeader: '层', autoClearSelection: false
	}
	
	//客户名称下拉框数据集
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
			{ name: 'customerName', type: 'S', length: 11, displayWidth:10, visible:false} ];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerId', nameField: 'customerName', autoRefreshHostDataset:true});
	Cache.queryData('pub_customer').done(function(data){
    	if(data){
    		DataSet.dsCustomer.dataList(data);
    	}
    });
	
	
	//二、查询仓库巷道中某一排的货物信息
	//库存中的商品数据集
	tabFldCfg = [
 		{ name: 'warehouseCode', label: '库位编码', type: 'S', length: 30, displayWidth: 10},
 		{ name: 'prefixCode', label: '库位前缀编码（排）', type: 'S', length: 30, displayWidth: 10},
 		{ name: 'totalQuantity', label: '本商品数量', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'totalPackageVolume', label: '包装总体积', type: 'N', length: 30, displayWidth: 10, scale: 2},
 		{ name: 'warehouseVolume', label: '库位体积', type: 'N', length: 30, displayWidth: 10, scale: 2},
 		
 		{ name: 'goodsVolumeRatio', label: '商品体积占库位体积的百分比', type: 'N', length: 30, displayWidth: 10, scale: 2},
 		{ name: 'totalPackageHeight', label: '商品包装总高度', type: 'N', length: 30, displayWidth: 10, scale: 2},
 		{ name: 'warehouseHeight', label: '库位高度', type: 'N', length: 30, displayWidth: 10, scale: 2},
 		{ name: 'rowNo', label: '排号', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'columnNo', label: '列号', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'layerNo', label: '层号', type: 'N', length: 30, displayWidth: 10},
 	  ];
 	DataSet.dsGoodsWarehouseForRow = jslet.data.createDataset('dsGoodsWarehouseForRow', tabFldCfg, {autoRefreshHostDataset: false, 
 		keyField: 'warehouseCode', codeField: 'warehouseCode', nameField: 'warehouseCode'});
	     	
 	
 	//三、订单中的商品信息
 	var goodsTblFldCfg = [
 	                      { name: 'warehouseCode', label: '库位编码', type: 'S', length: 30, displayWidth: 10},
		{ name: 'prefixCode', label: '库位前缀编码（排）', type: 'S', length: 30, displayWidth: 10},
		{ name: 'totalQuantity', label: '本商品数量', type: 'N', length: 30, displayWidth: 10},
		{ name: 'totalPackageVolume', label: '包装总体积', type: 'N', length: 30, displayWidth: 10, scale: 2},
		{ name: 'warehouseVolume', label: '库位体积', type: 'N', length: 30, displayWidth: 10, scale: 2},
		
		{ name: 'goodsVolumeRatio', label: '商品体积占库位体积的百分比', type: 'N', length: 30, displayWidth: 10, scale: 2},
		{ name: 'totalPackageHeight', label: '商品包装总高度', type: 'N', length: 30, displayWidth: 10, scale: 2},
		{ name: 'warehouseHeight', label: '库位高度', type: 'N', length: 30, displayWidth: 10, scale: 2},
		{ name: 'rowNo', label: '排号', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'columnNo', label: '列号', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'layerNo', label: '层号', type: 'N', length: 30, displayWidth: 10},
		
 	    { name:'branchCode', type:'S', label:'网点编号', displayWidth:10, visible: true},
		{ name:'goodsId', type:'N', label:'货物ID', displayWidth:10, visible: true},
		{ name:'goodsCode', type:'S', label:'货物编码', displayWidth:10},
		{ name:'goodsName', type:'S', label:'货物名称', displayWidth:10},
		{ name:'customerId', type:'N', label:'客户ID', displayWidth:10, visible: true},
		
		
		{ name:'barCode', type:'S', label:'货号', displayWidth:10},
		{ name:'brand', type:'S', label:'品牌', displayWidth:10},
		{ name:'supplierName', type:'S', label:'供应商名称', displayWidth:10},
		{ name:'packageTypeName', type:'S', label:'包装类型名称', displayWidth:10},
		{ name:'goodsTypeId', type:'N', label:'货物类型ID', displayWidth:10},
		
		{ name:'goodsTypeId', type:'N', label:'货物类型', displayWidth:10},
		{ name:'packageTypeId', type:'N', label:'包装类型', displayWidth:10},
		{ name:'unitWeight', type:'N', label:'重量(kg)', displayWidth:10, scale: 2},
		{ name:'length', type:'N', label:'长(cm)', displayWidth:10, scale: 2},
		{ name:'widht', type:'N', label:'宽(cm)', displayWidth:10, scale: 2},
		{ name:'height', type:'N', label:'高(cm)', displayWidth:10, scale: 2},
		
		/*货号*/
		/*属性*/
		{ name:'ext1', type:'S', label:'扩展属性1', displayWidth:10},
		{ name:'ext2', type:'S', label:'扩展属性2', displayWidth:10},
		{ name:'ext3', type:'S', label:'扩展属性3', displayWidth:10},
		{ name:'ext4', type:'S', label:'扩展属性4', displayWidth:10},
		{ name:'ext5', type:'S', label:'扩展属性5', displayWidth:10},
		
		{ name:'ext6', type:'S', label:'扩展属性6', displayWidth:10},
		{ name:'ext7', type:'S', label:'扩展属性7', displayWidth:10},
		{ name:'ext8', type:'S', label:'扩展属性8', displayWidth:10},
		{ name:'ext9', type:'S', label:'扩展属性9', displayWidth:10},
		{ name:'ext10', type:'S', label:'扩展属性10', displayWidth:10},
		]; 
	DataSet.dsOrderGoods = jslet.data.createDataset('dsOrderGoods', goodsTblFldCfg);
	
	//五、货物类型
	tabFldCfg = [
  		{ name: 'goodsTypeId', label: '货物类型ID', type: 'N', length: 30, displayWidth: 10},
  		{ name: 'goodsTypeName', label: '货物类型名称', type: 'S', length: 30, displayWidth: 10},
  		
  		{ name: 'ext1', label: '扩展字段1', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext2', label: '扩展字段2', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext3', label: '扩展字段3', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext4', label: '扩展字段4', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext5', label: '扩展字段5', type: 'S', length: 30, displayWidth: 10},
  		
  		{ name: 'ext6', label: '扩展字段6', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext7', label: '扩展字段7', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext8', label: '扩展字段8', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext9', label: '扩展字段9', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'ext10', label: '扩展字段10', type: 'S', length: 30, displayWidth: 10},
  	  ];
  	DataSet.dsGoodsType = jslet.data.createDataset('dsGoodsType', tabFldCfg, {autoRefreshHostDataset: false, 
  		keyField: 'goodsTypeId', codeField: 'goodsTypeName', nameField: 'goodsTypeName'});
	
	module.exports = DataSet;
});