define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var GoodsSet = {};

	
	var fldCfg =[{ name: 'goodsTypeId', type: 'N', visible:false},
		         { name: 'goodsTypeCode', type: 'S'},
		         { name: 'goodsTypeName', type: 'S'}];
	GoodsSet.goodstypeDs = jslet.data.createDataset('goodstypeDs', fldCfg, {keyField: 'goodsTypeId', codeField: 'goodsTypeCode', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
	
	//包装类型数据源
	fldCfg =[{ name: 'packageTypeId', type: 'N', visible:false},
	         { name: 'packageTypeCode', type: 'S'},
	         { name: 'packageTypeName', type: 'S'}];
	GoodsSet.packageTypeDs = jslet.data.createDataset('packageTypeDs', fldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeCode', nameField: 'packageTypeName', autoRefreshHostDataset:true});

	
	//定义列的表头属性
	var goodsCriteriaFldCfg = [
		    { name: 'goodsCode', type:'S',label:'货物代码', displayWidth:10},
		    { name:'goodsName', type:'S',label:'货物名称', displayWidth:10}
	]; 
	GoodsSet.dsGoodsCriteria = jslet.data.createDataset('dsGoodsCriteria',goodsCriteriaFldCfg);
	
	//定义列的表头属性
	var goodsTblFldCfg = [
		    { name: 'goodsId', type: 'N', length: 40, label: '货物id',visible:false},
		    { name: 'goodsCode', type:'S',label:'货物代码',required:true,displayWidth:10},
		    { name:'goodsName', type:'S',label:'货物名称',required:true,displayWidth:10},
		    { name:'goodsTypeId', type:'N',label:'类型',required:false,displayWidth:10,lookup: {dataset: 'goodstypeDs'}},
		    { name:'packageTypeId',type:'S',label:'包装',required:true,displayWidth:10,lookup: {dataset: 'packageTypeDs'}},
		    { name:'unitWeight', type:'N',label:'重量(kg)',required:false,displayWidth:10},
		    { name:'unitVolume', type:'N', label:'体积(m³)', displayWidth:10},
		    { name:'length', type:'N',label:'长',required:true,displayWidth:6},
		    { name:'width', type:'N',label:'宽',required:true,displayWidth:6},
		    { name:'height', type:'N',label:'高',required:true,displayWidth:6},
		    { name:'supplierName', type:'S',label:'供应商名称',required:true,displayWidth:10},
		    { name:'properties', type:'S',label:'货物属性',required:false,displayWidth:16},
		    { name:'color', type:'S',label:'颜色',required:true,displayWidth:10, visible: false},
		    { name:'size', type:'S',label:'尺寸',required:true,displayWidth:10 , visible: false},
		    { name:'customerId', type:'S',label:'所属客户',required:true,displayWidth:10, lookup: {dataset: 'dsCustomer'}},
		    { name:'barCode', type:'S',label:'货物条码',required:true,displayWidth:10}
	]; 
	GoodsSet.dsGoodsList = jslet.data.createDataset('dsGoodsList',goodsTblFldCfg);
	
	GoodsSet.query = function(){
		GoodsSet.dsGoodsList.query( GoodsSet.dsGoodsCriteria.getRecord());
	}
	module.exports = GoodsSet;
});