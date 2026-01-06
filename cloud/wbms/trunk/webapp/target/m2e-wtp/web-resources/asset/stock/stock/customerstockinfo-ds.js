define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui')
	Cache = require("bizcommon").bizcache;
	
	// 定义数据集对象
	var DataSet = {};
	
	//定时本地缓存中的商品typeId
	var goodsTypeIdCfg= [
	                     { name: 'goodsTypeId',  type: 'S'},
	                     { name: 'goodsTypeName',  type: 'S'}
	                     ];
	DataSet.goodsTypeDs = jslet.data.createDataset('goodsTypeDs', goodsTypeIdCfg,{keyField  : 'goodsTypeId',codeField : 'goodsTypeName',nameField : 'goodsTypeName'});  
	Cache.queryData("w_pub_goodstype").done(function(data){
    	if(data){
    		DataSet.goodsTypeDs.dataList(data);
    	}
    });
	
	//定义包装类型本地缓存
	var packageTypeCfg = [
	                      { name: 'packageTypeId',  type: 'S', length: 60, label: '包装类型', displayWidth: 10},
	                      { name: 'packageTypeName',  type: 'S', length: 60, label: '包装类型名', displayWidth: 10}
	                      ];
	DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs', packageTypeCfg,{keyField  : 'packageTypeId',codeField : 'packageTypeName',nameField : 'packageTypeName'});  
	Cache.queryData("w_pub_packagetype").done(function(data){
    	if(data){
    		DataSet.packageTypeDs.dataList(data);
    	}
    });
	
	//定义列的表头属性
	var tblFldCfg = [
        { name: 'goodsName', type: 'S', length: 20, label: '货物名称',required: true, unique: false,displayWidth: 12},
        { name: 'totalQuantity', type: 'N', length: 10, label: '数量',displayWidth: 8, scale:0, aggraded: true},
        { name: 'goodsTypeId', type: 'S', length: 12, label: '类型',required: true, unique: true,displayWidth: 12, lookup: {dataset: "goodsTypeDs"} },
        { name: 'packageTypeId', type: 'S', length: 12, label: '包装',required: true, unique: false,displayWidth: 12, lookup: {dataset: "packageTypeDs"}},
        { name: 'unitWeight', type: 'N', length: 10, label: '单位重量(Kg)',displayWidth: 8, scale:2, aggraded: true},
        { name: 'length', type: 'N', length: 10, label: '长(cm)',displayWidth: 8, scale:2, aggraded: true},
        { name: 'width', type: 'N', length: 10, label: '宽(cm)',displayWidth: 8, scale:2, aggraded: true},
        { name: 'height', type: 'N', length: 10, label: '高(cm)',displayWidth: 8, scale:2, aggraded: true},
	    { name: 'supplierName', type: 'S', length: 20, label: '供应商',required: true, unique: true,displayWidth: 10},
	    { name: 'properties', type: 'S', length: 100, label: '货物属性',required: true, unique: true,displayWidth: 20}
	    
	]; 
	DataSet.dataDs = jslet.data.createDataset('dataDs',tblFldCfg);
	//第二种方式，显示的在这里配置
	tblCfg = {type: "DBTable" ,  dataset: "dataDs" ,  onlySpecifiedCol: true ,  rowHeight:28 ,
	};
	
	//查询条件
	var stockSearchCfg = [
        { name: 'goodsName', type: 'S', length: 20, label: '货物名称', required: false, displayWidth: 12}
	]; 
	DataSet.criteriaDs = jslet.data.createDataset('criteriaDs',stockSearchCfg);
	DataSet.criteriaDs.insertRecord();
	module.exports = DataSet;
});