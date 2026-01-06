
/*
 * Titel:上架详情
 * Auto:abin.ge
 * Date:2015-6-4
 * 
 * 
 */
define(function(require,exports,module){
		// 引入jslet包
		var jslet = require('jslet-ui');
		var Clui = require("clui");
		var Cache = require("bizcommon").bizcache;//引入缓存包
		var DataSet = {};// 定义数据集对象
		var tabFldCfg=[];// 定义dataset结构对象
		var data=[];// 定义dataset数据对象
		
		
		// 定义数据集对象
		var DataSet = {};
		
		//缓存数据
		var customerDs = DataSet.customerDs,
			  goodsDs = DataSet.goodsDs,
			  goodsTypeDs = DataSet.goodsTypeDs,
			  packageTypeDs = DataSet.packageTypeDs;
		
		// 库存查询弹出框
		var dialogWarehouseGoods = Clui.createDialog({
			title: '库存详情',
			contentId: 'dialogGoods',
			width: '90%',
	        height: '90%',
	        buttons: []
		});
		DataSet.warehouseDialog = dialogWarehouseGoods;
		
		//定时本地缓存中的商品typeId
		var goodsTypeIdCfg= [
		                     { name: 'goodsTypeId',  type: 'S'},
		                     { name: 'goodsTypeName',  type: 'S'}
		                     ];
		DataSet.goodsTypeDs = jslet.data.createDataset('goodsTypeDs', goodsTypeIdCfg,{keyField  : 'goodsTypeId',codeField : 'goodsTypeName',nameField : 'goodsTypeName'});  
		
		
		//定义包装类型本地缓存
		var packageTypeCfg = [
		                      { name: 'packageTypeId',  type: 'S', length: 60, label: '包装类型', displayWidth: 10},
		                      { name: 'packageTypeName',  type: 'S', length: 60, label: '包装类型名', displayWidth: 10}
		                      ];
		DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs', packageTypeCfg,{keyField  : 'packageTypeId',codeField : 'packageTypeName',nameField : 'packageTypeName'});  
		
		
		//委托客户下拉框
		var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
		                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
		                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
		DataSet.customerDs = jslet.data.createDataset('customerDs', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
		
		//商品下拉框
		var goodsFldCfg =[{ name: 'goodsId', type: 'N', length: 11, displayWidth:10, visible:false},
		                     { name: 'goodsCode', type: 'S', length: 30, displayWidth:10},
		                     { name: 'customerId', type: 'N', length: 11, displayWidth:10},
		                     { name: 'goodsName', type: 'S', length: 60, displayWidth:10}];
		DataSet.goodsDs = jslet.data.createDataset('goodsDs', goodsFldCfg, {keyField: 'goodsId', codeField: 'goodsName', nameField: 'goodsName', autoRefreshHostDataset:true});
		
		//查询条件
		var stockSearchCfg = [
		    {name : 'customerId',type : 'N',length : 500,displayWidth : 10,label : '货主名称',lookupSource: "customerDs", editControl: "DBAutoComplete",regularExpr:/^[0-9]*$/, regularMessage:'只能为数字'}, 
	        { name: 'goodsId', type: 'N', length: 200, label: '货物名称', displayWidth: 10,lookupSource: "goodsDs", editControl: "DBAutoComplete"},
	        { name: 'lotNo', type: 'S', length: 200, label: '批次号', displayWidth: 10},
	        { name: 'warehouseCode', type: 'S', length: 200, label: '库位号', displayWidth: 10},
	        {name : 'operateTime',type : 'D',label : '入库时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 10,length : 19, valueStyle: 1} 
		]; 
		DataSet.criteriaDs = jslet.data.createDataset('criteriaDs',stockSearchCfg);
		
		//库位信息详细-表头属性
		fldCfg = [ 
			         {name : 'warehouseCode',type : 'S', length : 40 , displayWidth : 10,label : '库位号',readOnly:true}, 
			         {name : 'length',type : 'N', length : 20 , displayWidth : 10,label : '长' ,readOnly:true,required:true}, 
			         {name : 'width',type : 'N', length : 20 , displayWidth : 10,label : '宽' ,readOnly:true,required:true,regularExpr:/^[0-9]+(\.[0-9]{2})?$/, regularMessage:'只能为整数或小数点后两位'},
			         {name : 'height',type : 'N', length : 20 , displayWidth : 10,label : '高' ,readOnly:true,required:true}
		];
		
		DataSet.dsDataWarehouse = new jslet.data.createDataset('dsDataWarehouse', fldCfg, {autoRefreshHostDataset : false});
		
		//库位信息详情-商品信息-表头属性
		fldCfg = [ 
		          {name : 'seqNo' , type : 'S' , length : 10 , displayWidth : 10,label : '排序'}, 
		         {name : 'goodsCode' , type : 'S' , length : 10 , displayWidth : 10,label : '货物编码',aggraded:true}, 
		         {name : 'goodsName' , type : 'S' , length : 15 , displayWidth : 10 , label : '货物名称'}, 
		         {name : 'supplierName' , type : 'S' , length : 15 , displayWidth : 10,label : '供应商'},
		         {name : 'goodsTypeId' , type : 'S' , length : 15 , displayWidth : 10,label : '类型',lookup: {dataset:"goodsTypeDs"} , valueStyle: 2}, 
		         {name : 'packageTypeId' , type : 'S' , length : 15 , displayWidth : 10,label : '包装',lookup: {dataset:"packageTypeDs"} , valueStyle: 2},
		         {name : 'lotNo' , type : 'S' , length : 15 , displayWidth : 10,label : '批次号'},
		         {name : 'stockAge' , type : 'S' , length : 15 , displayWidth : 10,label : '库龄(天)'}
		];
			
		DataSet.dsGoods = new jslet.data.createDataset('dsGoods', fldCfg, {autoRefreshHostDataset : false});
		goodstblCfg = {type: "DBTable" ,  dataset: "dsGoods" ,  onlySpecifiedCol: true ,  rowHeight:28 ,
	            columns: [{ field: "seqNo" },{ field: "goodsCode" },{ field: "goodsName" },{ field: "goodsTypeId" }
	            ,{ field: "packageTypeId" },{ field: "lotNo" },{ field: "stockAge" }]
		};
		
		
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
