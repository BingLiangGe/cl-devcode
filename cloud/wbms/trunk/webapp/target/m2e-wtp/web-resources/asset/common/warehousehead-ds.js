define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui')
	Cache = require("bizcommon").bizcache;
	
	// 定义数据集对象
	var DataSet1 = {};
	
	//定义虚拟的一个Head ds
	var goodsTypeIdCfg= [{name: 'test', type: 'S'}];
	DataSet1.dsGoodsSummryHead = jslet.data.createDataset('dsGoodsSummryHead', goodsTypeIdCfg);  
	
	//定时本地缓存中的商品
	var goodsFldCfg1 =[{ name: 'goodsId', type: 'N', length: 11, displayWidth:10},
	                     { name: 'goodsCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'customerId', type: 'N', length: 11, displayWidth:10},
	                     { name: 'goodsName', type: 'S', length: 60, displayWidth:10}];
	DataSet1.dsGoods1 = jslet.data.createDataset('dsGoods1', goodsFldCfg1, {keyField: 'goodsId', codeField: 'goodsName', nameField: 'goodsName', autoRefreshHostDataset:true});
	Cache.queryData("w_pub_goods").done(function(data){
    	if(data){
    		DataSet1.dsGoods1.dataList(data);
    	}
    });

	//客户
	var customerFlgCfg1= [
	                     { name: 'customerId',  type: 'N'},
	                     { name: 'customerCode',  type: 'S'},
	                     { name: 'customerName',  type: 'S'}
	                     ];
	DataSet1.dsCustomer1 = jslet.data.createDataset('dsCustomer1', customerFlgCfg1,{keyField  : 'customerId',codeField : 'customerCode',nameField : 'customerName'});  
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet1.dsCustomer1.dataList(data);
    	}
    });
	
	
	//二、库存信息头部数据
	tabFldCfg = [
		{ name: 'warehouseCode', type:'S', label:'库位号', displayWidth:10},
	 	{ name: 'barCode', type:'S', label:'货号', displayWidth:10},
 		{ name: 'goodsName', label: '货物名称', type: 'S', length: 30, displayWidth: 10},
 		{ name: 'customerId', label: '货主名称', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'customerName', label: '货主名称', type: 'S', length: 30, displayWidth: 10},
 		{ name: 'totalQuantity', label: '总数量', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'totalVolume', label: '总体积', type: 'N', length: 30, displayWidth: 10, scale: 2},
 	  ];
	DataSet1.dsWarehouseHeadGoods = jslet.data.createDataset('dsWarehouseHeadGoods', tabFldCfg, {autoRefreshHostDataset: false});
	
	module.exports = DataSet1;
});