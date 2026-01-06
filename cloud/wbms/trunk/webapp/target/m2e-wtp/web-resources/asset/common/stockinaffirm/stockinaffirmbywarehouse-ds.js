/**
 * 入库确认页面库位详情弹窗页面的js
 */
define(function(require,exports,module){
	var jslet = require('jslet-ui');// 引入jslet包
	var Cache = require('bizcommon').bizcache;//引入缓存包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	var Utils = require('common').utils;
	
	//头部信息dataset
	tabFldCfg = [
  		{ name: 'orderCode', label: '入库单号', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'totalQuantity', label: '总数量', type: 'N', length: 30, displayWidth: 10},
  		{ name: 'totalQuantity', label: '总体积', type: 'S', length: 30, displayWidth: 10, scale: 2},
  		{ name: 'putawayQuantity', label: '上架数量', type: 'N', length: 30, displayWidth: 10},
  		{ name: 'putawayVolume', label: '上架体积', type: 'N', length: 30, displayWidth: 10, scale: 2},
  		{ name: 'differenceNum', label: '差异数', type: 'N', length: 30, displayWidth: 10},
  		];
	DataSet.dsHeadInfo = jslet.data.createDataset('dsHeadInfo', tabFldCfg, {autoRefreshHostDataset: false});		
	
	module.exports = DataSet;
});