define(function(require,exports,module){
	var jslet = require('jslet-ui');// 引入jslet包
	var Cache = require('bizcommon').bizcache;//引入缓存包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	
	//商品明细
	var goodsTblFldCfg = [
		{ name: 'goodsDeleteAction',  type: 'S', length: 15, label: '操作', alignment:'center', displayWidth: 6, readOnly: true, 
			fixedValue: '<a onclick="goodsDeleteAction()"><span class="tbl-cell-event">删除</span></a>' },
		{ name:'goodsId', type:'N', label:'商品ID', displayWidth:10, visible: false},
		
		{ name:'indexRow', type:'N', label:'排序', displayWidth:3},
		{ name:'goodsCode', type:'S', label:'商品编码', displayWidth:6},
		{ name:'goodsName', type:'S', label:'商品名称', displayWidth:10},
		{ name:'supplierName', type:'S', label:'供应商名称', displayWidth:10},
		
		{ name:'goodsTypeId', type:'N', label:'货物类型', displayWidth:6},
		{ name:'packageTypeId', type:'N', label:'包装类型', displayWidth:6},
		]; 
	DataSet.dsGoods = jslet.data.createDataset('dsGoods', goodsTblFldCfg);

	
	module.exports = DataSet;
});