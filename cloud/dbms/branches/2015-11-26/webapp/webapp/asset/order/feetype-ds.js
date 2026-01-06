
/* 
 *  费用类型-ds 用于客户费用统计动态生成费用名称
 *  
 * */

define(function(require,exports,module){
	
	
	var jslet = require('jslet-ui');// 引入jslet包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	
	
	//一、货物类型
	tabFldCfg = [
  		{ name: 'feeId', label: '费用类型ID', type: 'N', length: 30, displayWidth: 10},
  		{ name: 'feeCode', label: '费用编号', type: 'S', length: 30, displayWidth: 10},
  		{ name: 'feeName', label: '费用名称', type: 'S', length: 30, displayWidth: 10},
  	  ];
  	DataSet.dsFeeType = jslet.data.createDataset('dsFeeType', tabFldCfg, {autoRefreshHostDataset: false, 
  		keyField: 'feeId', codeField: 'feeCode', nameField: 'feeName'});
  	Cache.queryData("d_pub_fee").done(function(data){
    	if(data){
    		DataSet.dsFeeType.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	module.exports = DataSet;
});