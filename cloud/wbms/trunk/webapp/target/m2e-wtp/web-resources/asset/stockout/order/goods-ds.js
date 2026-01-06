define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var GoodsSet = {};

	
	var goodsType = jslet.data.createEnumDataset('goodsType','1:凉鞋,2:拖鞋');
	
	
	var packageType = jslet.data.createEnumDataset('packageType','1:大包,2:中包,3:小包');
	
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
	var goodsTblFldCfg = [
		    { name: 'goodsCode', type:'S',label:'货物代码'},
		    { name:'goodsName', type:'S',label:'货物名称'}
	]; 
	GoodsSet.goodsCriteriaDs = jslet.data.createDataset('goodsCriteriaDs',goodsTblFldCfg);
	
	//定义列的表头属性
	var goodsTblFldCfg = [
  			{ name:'tenantId', type:'N', label:'租户ID', displayWidth:10, visible:false },
		    { name:'goodsId', type:'N', label:'货物ID', displayWidth:10, visible:false},
		    { name:'goodsCode', type:'S', label:'货物代码', displayWidth:10},
		    { name:'goodsName', type:'S', label:'货物名称', displayWidth:10},
		    { name:'branchCode', type:'S', label:'所属仓库', displayWidth:10,lookupSource: "dsBranch"},
		    { name:'goodsTypeId', type:'N', label:'货物类型', displayWidth:10,lookupSource: "goodstypeDs"},
		    { name:'packageTypeId', type:'N', label:'包装类型', displayWidth:10,lookupSource: "packageTypeDs"},
		    { name:'unitWeight', type:'N', label:'单件重量(kg)', displayWidth:10},
		    { name:'unitVolume', type:'N', label:'单件体积(m³)', displayWidth:10},
		    { name:'remark', type:'S', label:'备注', displayWidth:10},
		    { name:'length', type:'N', label:'长', displayWidth:10},
		    { name:'widht', type:'N', label:'宽', displayWidth:10},
		    { name:'height', type:'N', label:'高', displayWidth:10},
		    { name:'supplierName', type:'S', label:'供应商名称', displayWidth:10},
		    { name:'customerId', type:'N', label:'所属客户',readOnly:true, displayWidth:10},
		    { name:'size', type:'S', label:'尺码',readOnly:true, displayWidth:10},
		    { name:'color', type:'S', label:'颜色',readOnly:true, displayWidth:10},
		    { name:'lotNo', type:'S', label:'批次号', displayWidth:10},
		    
		    
	]; 
	GoodsSet.goodsDs = jslet.data.createDataset('goodsDs',goodsTblFldCfg);
	
	//货物数据查询
	GoodsSet.query = function(){
		GoodsSet.goodsDs.query( GoodsSet.goodsCriteriaDs.getRecord());
	}
	
	//清空查询条件
	GoodsSet.clear = function(){
		 GoodsSet.goodsCriteriaDs.cancel();
	}
	module.exports = GoodsSet;
});