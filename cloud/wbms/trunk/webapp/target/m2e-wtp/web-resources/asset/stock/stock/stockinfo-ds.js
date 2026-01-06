define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	var Clui = require("clui");
	
	
	// 定义数据集对象
	var DataSet = {};
	
	//缓存数据
	var customerDs = DataSet.customerDs,
		  goodsDs = DataSet.goodsDs,
		  goodsTypeDs = DataSet.goodsTypeDs,
		  packageTypeDs = DataSet.packageTypeDs;
	
	
	
	//定时本地缓存中的商品typeId
	var goodsTypeIdCfg= [
	                     { name: 'goodsTypeId',  type: 'S'},
	                     { name: 'goodsTypeName',  type: 'S'}
	                     ];
	DataSet.goodsTypeDs = jslet.data.createDataset('goodsTypeDs', goodsTypeIdCfg,{keyField : 'goodsTypeId',codeField: 'goodsTypeName',nameField: 'goodsTypeName'});  
	
	
	//定义包装类型本地缓存
	var packageTypeCfg = [
	                      { name: 'packageTypeId',  type: 'S', length: 60, label: '包装类型', displayWidth: 10},
	                      { name: 'packageTypeName',  type: 'S', length: 60, label: '包装类型名', displayWidth: 10}
	                      ];
	DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs', packageTypeCfg,{keyField : 'packageTypeId',codeField: 'packageTypeName',nameField: 'packageTypeName'});  
	
	
	//委托客户下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//商品下拉框
	var goodsFldCfg =[{ name: 'branchCode', type: 'S', length: 30, displayWidth:10, visible: false},
	                  { name: 'barCode', type: 'S', length: 30, displayWidth:10},
//                     { name: 'goodsCode', type: 'S', length: 30, displayWidth:10},
                     { name: 'customerId', type: 'N', length: 11, displayWidth:10, visible: false},
                     { name: 'goodsName', type: 'S', length: 60, displayWidth:10}];
	DataSet.goodsDs = jslet.data.createDataset('goodsDs', goodsFldCfg, {keyField: 'barCode', codeField: 'barCode', nameField: 'goodsName', autoRefreshHostDataset:true});

	//查询条件
	var stockSearchCfg = [
        { name: 'warehouseCode', type: 'S', length: 200, label: '库位号', displayWidth: 10, required:true},
	]; 
	DataSet.criteriaDs = jslet.data.createDataset('criteriaDs',stockSearchCfg);
	//测试用
	DataSet.criteriaDs.setFieldValue('warehouseCode', '');
	
	//二期。库位信息
	tabFldCfg = [ 
         {name: 'warehouseCode', label: '库位号', type: 'S', length: 40 , displayWidth: 10, readOnly: true}, 
         {name: 'warehouseLength', label: '长' , type: 'N', length: 20 , displayWidth: 10, readOnly: true}, 
         {name: 'warehouseWidth', label: '宽' , type: 'N', length: 20 , displayWidth: 10, readOnly: true},
         {name: 'warehouseHeight', label: '高', type: 'N', length: 20 , displayWidth: 10, readOnly: true},
         {name: 'occupancyRate', label: '货物所在比例', type: 'N', length: 20 , displayWidth: 10,  scale: 1},
         {name: 'inOccupancyRate', label: '库位剩余比例', type: 'N', length: 20 , displayWidth: 10,  scale: 1},
	];
	DataSet.dsDataWarehouse = new jslet.data.createDataset('dsDataWarehouse', tabFldCfg, {autoRefreshHostDataset: false});
	

	//二期。商品明细
  	tabFldCfg = [
  	        { name: 'goodsTypeId', label: '货物类型ID', type: 'N', length: 30, displayWidth: 10, visible: false},
    		{ name: 'goodsId', type:'N', label:'货物ID', displayWidth:10, visible: true},
    		{ name: 'goodsCode', type:'S', label:'货物编号', displayWidth:10},
    		{ name: 'goodsName', type:'S', label:'货物名称', displayWidth:10},
    		{ name: 'barCode', type:'S', label:'货号', displayWidth:10},
    		{ name: 'customerId', type:'N', label:'货主名称', displayWidth:10, lookupSource: 'customerDs'},
    		{ name: 'brand', type:'S', label:'品牌', displayWidth:10},
    		{ name: 'supplierName', type:'S', label:'供应商', displayWidth:10},
    		{ name: 'packageTypeName', type:'S', label:'包装', displayWidth:10},
    		
    		{ name: 'ext1', type:'S', label:'扩展属性1', displayWidth:10},
    		{ name: 'ext2', type:'S', label:'扩展属性2', displayWidth:10},
    		{ name: 'ext3', type:'S', label:'扩展属性3', displayWidth:10},
    		{ name: 'ext4', type:'S', label:'扩展属性4', displayWidth:10},
    		{ name: 'ext5', type:'S', label:'扩展属性5', displayWidth:10},
    		
    		{ name: 'ext6', type:'S', label:'扩展属性6', displayWidth:10},
    		{ name: 'ext7', type:'S', label:'扩展属性7', displayWidth:10},
    		{ name: 'ext8', type:'S', label:'扩展属性8', displayWidth:10},
    		{ name: 'ext9', type:'S', label:'扩展属性9', displayWidth:10},
    		{ name: 'ext10', type:'S', label:'扩展属性10', displayWidth:10},
    		
    		{ name: 'totalQuantity', type:'N', label:'数量', displayWidth:10, aggraded: true},
    		{ name: 'goodsNos', type:'S', label:'条码', displayWidth:10, visible: false, readOnly:true},
    		]; 
    DataSet.dsGoodsByWarehouse = jslet.data.createDataset('dsGoodsByWarehouse', tabFldCfg, {autoRefreshHostDataset: false, 
  		keyField: 'goodsId', codeField: 'goodsCode', nameField: 'goodsName'});
   
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '明细';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					window.setTimeout(function(){
						showGoodsNos();
					},1)
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            $(detail).addClass('jl-color-blue')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
			},
			refreshCell: function(cellPanel, colCfg, recNo){
				var goodsNos = DataSet.dsGoodsByWarehouse.getFieldValue('goodsNos');
				if(goodsNos){
					$(cellPanel.firstChild).find("a:last").css({"visibility": "visible"});
				}else{
					$(cellPanel.firstChild).find("a:last").css({"visibility": "hidden"});
				}
			}
	};
	
	goodsByWarehouseCfg = { type: "DBTable", dataset: "dsGoodsByWarehouse", onlySpecifiedCol: true, rowHeight:50,
		columns: [
	    	{ field: 'goodsCode'},
	    	{ field: 'goodsName'},
	    	{ field: 'barCode'},
	    	{ field: 'customerId'},
	    	{ field: 'brand'},
	    	{ field: 'supplierName'},
	    	{ field: 'packageTypeName'},

	    	{ field: 'ext1'},
	    	{ field: 'ext2'},
	    	{ field: 'ext3'},
	    	{ field: 'ext4'},
	    	{ field: 'ext5'},

	    	{ field: 'ext6'},
	    	{ field: 'ext7'},
	    	{ field: 'ext8'},
	    	{ field: 'ext9'},
	    	{ field: 'ext10'},

	    	{ field: 'totalQuantity'},
	    	{ field: 'goodsNos'},
	    	{cellRender: commandCellRender,width:80, label:'条码'},
          ]
		};
	
	
	//二期需求
	//一、货物类型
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

  	
  	//二、商品统计数据
  	tabFldCfg = [
       	{ name: 'img', label: '图片', type: 'S', length: 15, displayWidth: 10},
        { name: 'imgUrl', label: '图片', type: 'S', length: 30, displayWidth: 10, visible: false},
		{ name: 'customerId', type:'N', label:'货主名称', displayWidth:10, lookupSource: 'customerDs'},
		{ name: 'goodsName', type:'S', label:'货物名称', displayWidth:10},
		{ name: 'barCode', type:'S', label:'货号', displayWidth:10},
		
		{ name: 'totalQuantity',  type: 'N', label: '数量', displayWidth: 4, alignment:"center",
			urlExpr: '"javascript:showGoodsDetail(\'stateAll\')"', urlTarget:'_self', aggraded: true}, 
			
		{ name: 'arriveQuantity', type:'N', label:'到货', displayWidth:8, alignment:"center",
			urlExpr: '"javascript:showGoodsDetail(\'ARRIVE\')"', urlTarget:'_self', aggraded: true},
			
		{ name: 'availableQuantity', type:'N', label:'可用库存', displayWidth:8, alignment:"center",
        	urlExpr: '"javascript:showGoodsDetail(\'AVAILABLE\')"', urlTarget:'_self', aggraded: true},
		
		{ name: 'unQualifiedQuantity', type:'N', label:'不合格', displayWidth:8, alignment:"center",
    		urlExpr: '"javascript:showGoodsDetail(\'UNQUALIFIED\')"', urlTarget:'_self', aggraded: true},
    		
		{ name: 'waitDownquantity', type:'N', label:'待下架', displayWidth:8, alignment:"center",
    		urlExpr: '"javascript:showGoodsDetail(\'WAIT_DOWN\')"', urlTarget:'_self', aggraded: true},
    		
		{ name: 'waitOutQuantity', type:'N', label:'待出库', displayWidth:8, alignment:"center",
    		urlExpr: '"javascript:showGoodsDetail(\'WAIT_OUT\')"', urlTarget:'_self', aggraded: true},
		]; 
    DataSet.dsStockDetailCount = jslet.data.createDataset('dsStockDetailCount', tabFldCfg, {autoRefreshHostDataset: false, 
  		keyField: 'barCode', codeField: 'barCode', nameField: 'goodsName'});
    
    //设置单元格的样式
    window.doSetCellStyle = function(otr, dataset,fldName) {
		if(fldName == 'totalQuantity' || fldName == 'arriveQuantity' ||
				fldName == 'availableQuantity' || fldName == 'unQualifiedQuantity' ||
				fldName == 'waitDownquantity' || fldName == 'waitOutQuantity'){
			var jqTr = $(otr);
			if(jqTr){
				jqTr.addClass("jl-link");
			}
		}
    }
    // 图片链接列
    var commandCellRenderForImg = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("img");
				detail.onclick=function(){
					window.setTimeout(function(){
						showGoodsImg();
					},1)
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
			},
			refreshCell: function(cellPanel, colCfg, recNo){
				var imgUrl = DataSet.dsStockDetailCount.getFieldValue('imgUrl');
				if(imgUrl){
					$(cellPanel.firstChild).find("img:last").css({"visibility": "visible", "width": "35px", "height": "35px"}).attr('src', imgUrl);
					
				}else{
					$(cellPanel.firstChild).find("img:last").css({"visibility": "hidden"});
				}
			}
	};

    //商品统计对象
    stockDetailTblCfg = { type: "DBTable", dataset: "dsStockDetailCount", onlySpecifiedCol: true,
		onFillCell: doSetCellStyle,  rowHeight: 40,
		columns: [
					{ field: 'img', cellRender: commandCellRenderForImg, width: 80, label: '图片'},

			    	{ field: 'customerId'},
			    	{ field: 'goodsName'},
			    	{ field: 'barCode'},
			    	{ field: 'totalQuantity'},
			    	{ field: 'arriveQuantity'},
			    	{ field: 'availableQuantity'},

			    	{ field: 'unQualifiedQuantity'},
			    	{ field: 'waitDownquantity'},
			    	{ field: 'waitOutQuantity'},
		          ]
    };

    //三、商品明细
  	tabFldCfg = [
  	        { name: 'goodsTypeId', label: '货物类型ID', type: 'N', length: 30, displayWidth: 10, visible: false},
			{ name: 'goodsCode', type:'S', label:'货物编码', displayWidth:10, aggraded: true, aggraedBy:'goodsCode'},
			{ name: 'goodsName', type:'S', label:'货物名称', displayWidth:10},
			{ name: 'totalQuantity', type:'N', label:'数量', displayWidth:10, aggraded: true},
			
			{ name: 'ext1', type:'S', label:'扩展属性1', displayWidth:10},
    		{ name: 'ext2', type:'S', label:'扩展属性2', displayWidth:10},
    		{ name: 'ext3', type:'S', label:'扩展属性3', displayWidth:10},
    		{ name: 'ext4', type:'S', label:'扩展属性4', displayWidth:10},
    		{ name: 'ext5', type:'S', label:'扩展属性5', displayWidth:10},
    		
    		{ name: 'ext6', type:'S', label:'扩展属性6', displayWidth:10},
    		{ name: 'ext7', type:'S', label:'扩展属性7', displayWidth:10},
    		{ name: 'ext8', type:'S', label:'扩展属性8', displayWidth:10},
    		{ name: 'ext9', type:'S', label:'扩展属性9', displayWidth:10},
    		{ name: 'ext10', type:'S', label:'扩展属性10', displayWidth:10},
    		
    		{ name: 'brand', type:'S', label:'品牌', displayWidth:10},
    		{ name: 'supplierName', type:'S', label:'供应商名称', displayWidth:10},
    		{ name: 'packageTypeId', type:'N', label:'包装类型ID', displayWidth:10, visible: false},
    		{ name: 'packageTypeName', type:'S', label:'包装类型名称', displayWidth:10},
    		{ name: 'warehouseCodes', type:'S', label:'库位号', displayWidth:10, visible: false, readOnly:true},
    		]; 
    DataSet.dsGoodsDetail = jslet.data.createDataset('dsGoodsDetail', tabFldCfg, {autoRefreshHostDataset: false, 
  		keyField: 'goodsCode', codeField: 'goodsCode', nameField: 'goodsName'});
   
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '明细';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					window.setTimeout(function(){
						var obj = DataSet.dsGoodsDetail.getRecord();
						showWarehouses(obj.warehouseCodes);
					},1)
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            $(detail).addClass('jl-link')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
			},
			refreshCell: function(cellPanel, colCfg, recNo){
				var warehouseCodes = DataSet.dsGoodsDetail.getFieldValue('warehouseCodes');
				if(warehouseCodes){
					$(cellPanel.firstChild).find("a:last").css({"visibility": "visible"});
				}else{
					$(cellPanel.firstChild).find("a:last").css({"visibility": "hidden"});
				}
			}
	};

	goodsDetailCfg = { type: "DBTable", dataset: "dsGoodsDetail", onlySpecifiedCol: true, rowHeight:25,
		columns: [
	      	{ field: 'goodsTypeId'},
	    	{ field: 'goodsCode'},
	    	{ field: 'goodsName'},
	    	{ field: 'totalQuantity'},
	    	
	    	{ field: 'ext1'},
	    	{ field: 'ext2'},
	    	{ field: 'ext3'},
	    	{ field: 'ext4'},
	    	{ field: 'ext5'},

	    	{ field: 'ext6'},
	    	{ field: 'ext7'},
	    	{ field: 'ext8'},
	    	{ field: 'ext9'},
	    	{ field: 'ext10'},

	    	{ field: 'brand'},
	    	{ field: 'supplierName'},
	    	{ field: 'packageTypeId'},
	    	{ field: 'packageTypeName'},
	    	{ field: 'warehouseCodes'},
	    	{cellRender: commandCellRender,width:80, label:'库位号'},
          ]
		};
	//四、 查询条件(按货主查询)
	tabFldCfg = [
		{ name: 'barCode', label: '货号', type: 'S', length: 500, displayWidth: 10},
		{ name: 'customerId', label: '货主名称', type: 'S', length: 30, displayWidth: 10, lookup: {dataset: 'customerDs'}},
		
		{ name: 'goodsCode', label: '货物名称', type: 'S', length: 30, displayWidth: 10, 
			lookup: {dataset: 'goodsDs', returnFieldMap:{goodsName: 'goodsName'}},},
		{ name: 'goodsName', label: '货物名称', type: 'S', length: 30, displayWidth: 10, visible: false},
		{ name: 'stockinTime', label: '入库时间', type: 'D', length: 30, displayWidth: 10, displayFormat: 'yyyy-MM-dd hh:mm:ss', required: true},
	  ];
	DataSet.dsCriteriaByCustomer = jslet.data.createDataset('dsCriteriaByCustomer', tabFldCfg, {autoRefreshHostDataset: false});
	
	
	//三：库位树Dataset
	tabFldCfg = [{ name: 'tenantid', label: '租户ID', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'warehouseId', label: '库位ID', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'warehouseCode', label: '库位编号', type: 'S', length: 30, displayWidth: 10},
 		{ name: 'warehouseName', label: '库位名称', type: 'S', length: 30, displayWidth: 10},
 		{ name: 'parentId', label: '父级ID', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'warehouseType', label: '库位类型ID', type: 'N', length: 30, displayWidth: 10},
 		
 		{ name: 'sortOrder', label: '排序', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'length', label: '长', type: 'N', length: 30, displayWidth: 10, scale: 2},
 		{ name: 'width', label: '宽', type: 'N', length: 30, displayWidth: 10, scale: 2},
 		{ name: 'height', label: '搞', type: 'N', length: 30, displayWidth: 10, scale: 2},
 		
 		{ name: 'rows', label: '排', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'columns', label: '列', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'layers', label: '层', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'remark', label: '备注', type: 'S', length: 30, displayWidth: 10},
 		{ name: 'wholeCode', label: '库位前缀编号', type: 'S', length: 30, displayWidth: 10, visible: false},
 	  ];
 	DataSet.dsWarehouseTree = jslet.data.createDataset('dsWarehouseTree', tabFldCfg, {autoRefreshHostDataset: false, 
 		keyField: 'warehouseId', codeField: 'warehouseCode', nameField: 'warehouseName', parentField: 'parentId'});
 	
 	
 	//四、库存信息头部数据
 	tabFldCfg = [
		{ name: 'warehouseCode', type:'S', label:'库位号', displayWidth:10},
	 	{ name: 'barCode', type:'S', label:'货号', displayWidth:10},
 		{ name: 'goodsName', label: '货物名称', type: 'S', length: 30, displayWidth: 10},
 		{ name: 'customerId', label: '货主名称', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'customerName', label: '货主名称', type: 'S', length: 30, displayWidth: 10},
 		{ name: 'totalQuantity', label: '总数量', type: 'N', length: 30, displayWidth: 10},
 		{ name: 'totalVolume', label: '总体积', type: 'N', length: 30, displayWidth: 10, scale: 2},
 	  ];
	DataSet.dsWarehouseHeadGoods = jslet.data.createDataset('dsWarehouseHeadGoods', tabFldCfg, {autoRefreshHostDataset: false});
 	
 	
	module.exports = DataSet;
});