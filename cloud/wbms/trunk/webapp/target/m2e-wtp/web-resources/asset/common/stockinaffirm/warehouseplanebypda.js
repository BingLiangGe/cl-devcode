/**
 * 库位平面图
 */
define(function(require,exports,module){
	
	var $ = require('$'),
		Handlebars = require('handlebars'),
		jslet = require('jslet-ui'),
		DataSet = require('./warehouseplanebypda-ds');
	var Utils = require('common').utils;
	var Clui = require('clui');// 引入公共包
	var allocationUtils = require('allocationutils');
	
	var	dsWarehouseByPDA = DataSet.dsWarehouseByPDA,
		dsGoodsByPDA = DataSet.dsGoodsByPDA,
		dsGoodsForSave = DataSet.dsGoodsForSave;
	dsGoodsByPDA.queryUrl('/cl-wms/stockinscan/detail/find.do');
	dsGoodsForSave.submitUrl('/cl-wms/allocation/stockdetail/save.do');
	
	//订单中对应的该商品对象
	var orderGoodsObj;

	// 页面传递的参数
	var pageParam;
	// 页面头部对象
	var _warehouseHead;
	//仓库对象，排对象
	var warehouseForRowObj;
	// 操作动作类型
	var _actionType;
	var WarehousePlane = function(config){
		var self = this;
		this._root = $(config.root);
		pageParam = $(config.pageParam);
		_warehouseHead = config.warehouseHead;
		_actionType = config.actionType;
		orderGoodsObj = pageParam[0].queryCriteria;
		this.render();
	}
	
	WarehousePlane.prototype = {
		render: function(){
//			var source = '<div class="" id="tabWarehouseByPDA" data-jslet="tblCfgWareHouseByPDA" style="height:300px!important"></div>';
			var source ='<div class="panel panel-default col-sm-12">'
				+  	'<div class="panel-heading form-horizontal">'
				+	'</div><i class="fa fa-list"></i> PDA上架结果'
				+	'<div class="panel-body">'
				+		'<div class="" id="tabWarehouseByPDA" data-jslet="tblCfgWareHouseByPDA" style="height:300px!important"></div>'
				+	'</div>'
				+'</div>'
				+'<div class="panel panel-default col-sm-12">'
				+  	'<div class="panel-heading form-horizontal">'
				+	'</div><i class="fa fa-list"></i> 库位商品明细'
				+	'<div class="panel-body">'
				+		'<div class="" data-jslet="tblCfgGoodsDetailByPDA" style="height:200px!important"></div>'
				+	'</div>'
				+'</div>';
            var template = Handlebars.compile(source);
            var result = $(template(this._data));
            this._root.append(result);
            //查询该订单的所有商品
            dsGoodsByPDA.query({orderId: pageParam[0].queryCriteria.orderId}).done(function(result){
            	dsGoodsByPDA.dataList(result.main);
//            	console.log(result.main);
            })
		},
		//点击库位树的巷道和排节点的时候出发这个事件
		createWarehousePlan: function(warehouse){
			//库位树节点对象
			warehouseForRowObj = warehouse;
			//1. 如果节点对象为空，就跳出
			if(!warehouseForRowObj || !warehouseForRowObj.columns
					|| warehouseForRowObj.columns <= 0){
				return false;
			}
			//2. 画表格,构建相同的列
			//仓位树节点指定的排列数
			var clomunCount = warehouseForRowObj.columns;
			//当前仓库的列数
			var cloumnCountByNow = dsWarehouseByPDA.getFields().length;
			//当前仓库的列集合
			var cloumnArray = dsWarehouseByPDA.getFields();
			//当前仓库列名称的集合
			var cloumnNameArray = getClomunNameArray(cloumnArray);
			//如果选中的节点对应的列数和当前仓库对应的列数相同，就跳出
			if(clomunCount > cloumnCountByNow - 1){//增加少的列
				for(var i= cloumnCountByNow; i <= clomunCount; i++){
					if($.inArray('column'+1, cloumnNameArray) == -1){
	    				cloumnObj = {name: 'column' + i, label: i +'列', type: 'S', displayWidth:12};
	    				dsWarehouseByPDA.addField(jslet.data.createField(cloumnObj));
	    			}
				}
			}else if(clomunCount < cloumnCountByNow - 1){//删除多出来的列
				for(var i= clomunCount + 1; i <= cloumnCountByNow; i++){
					if(!$.inArray('column'+1, cloumnNameArray) >= 0){
	    				dsWarehouseByPDA.removeField('column'+1);
	    			}
				}
			}
    		jslet('#tabWarehouseByPDA').renderAll();//刷新表格 
    		
    		//3. 填充临时数据
    		var warehouseData = [];
    		for(var layer = warehouse.layers; layer > 0; layer--){
    			warehouseData.push({remark: ''});
    		}
    		dsWarehouseByPDA.dataList(warehouseData);
    		
    		//4.渲染平面图,只有选中排才会渲染平面图
    		if(!warehouseForRowObj.warehouseType){
    			if(dsGoodsByPDA.dataList()){
    				renderingWarehousePlaneByGoods(dsGoodsByPDA.dataList(), warehouse);
    			}
    		}
		}
	}

	/**
	 * 在库位平面图中呈现商品的分布数据
	 * @param goodsData 库存中已经存在的商品
	 * @param warehouse 库位对象（排对象）
	 */
	function renderingWarehousePlaneByGoods(goodsData, warehouse){
		var warePlaneData=[];
		for(var i = 0; i < goodsData.length; i++){
			//遍历DataSet找到指定单元格，修改单元格内容
			//开始行
			var startRecno = warehouse.layers - goodsData[i].layerNo;
			//结束行
			var endRecno = warehouse.layers - goodsData[i].layerNo;
			var columnName = 'column' + goodsData[i].columnNo;
			var fieldValue = goodsData[i].warehouseCode
			dsWarehouseByPDA.iterate(function(){
				var ratioObject = getStockGoodsTotalVolume(goodsData, goodsData[i].warehouseCode);
				dsWarehouseByPDA.setFieldValue(columnName, allocationUtils.createCellHtml(fieldValue, ratioObject.totalUnOrderIdVolumeRatio, ratioObject.totalOrderIdVolumeRation));
			}, startRecno, endRecno)
		}
	}
	
	
	/**
	 * 查询指定仓位商品的体积比例
	 * 
	 * @param goodsData商品数据
	 * @param warehouseCode 仓位编号（精确到层）
	 * @return 返回该仓位商品动态体积百分比
	 */
	function getStockGoodsTotalVolume(goodsData, warehouseCode){
		var ratioObject = {};
		var totalUnOrderIdVolumeRatio = 0;
		var totalOrderIdVolumeRation = 0;
		var dataSize = goodsData.length;
		for(var i = 0; i < dataSize; i++){
			if(goodsData[i].warehouseCode == warehouseCode ){
				if(goodsData[i].orderId != orderGoodsObj.orderId){
					totalUnOrderIdVolumeRatio = Utils.accAdd(totalUnOrderIdVolumeRatio, goodsData[i].unitVolumeRatio);
				}else{
					totalOrderIdVolumeRation = Utils.accAdd(totalOrderIdVolumeRation, goodsData[i].unitVolumeRatio);
				}
				
			}
		}
		ratioObject['totalUnOrderIdVolumeRatio'] = Utils.accMul(totalUnOrderIdVolumeRatio, 100);
		ratioObject['totalOrderIdVolumeRation'] = Utils.accMul(totalOrderIdVolumeRation, 100)
		return ratioObject;
	}
	
	/**
	 * 保存数据
	 */
	window.saveStockDetail = function(){
		var goodsForSaveData = [];
		var dataCount = dsGoodsByPDA.dataList().length;
		var data = dsGoodsByPDA.dataList();
		for(var i = 0; i < dataCount; i++){
			if(data[i].orderId == orderGoodsObj.orderId){
				goodsForSaveData.push(data[i]);
			}
		}
		if(goodsForSaveData && goodsForSaveData.length > 0){
			//给DataSet赋值
			for(var i = 0; i < goodsForSaveData.length; i++){
				if(i > 0){
					dsGoodsForSave.appendRecord();
				}
				dsGoodsForSave.setFieldValue('branchCode', goodsForSaveData[i].branchCode);
				dsGoodsForSave.setFieldValue('customerId', parseInt(orderGoodsObj.customerId));
				
				dsGoodsForSave.setFieldValue('warehouseCode', goodsForSaveData[i].warehouseCode);
				dsGoodsForSave.setFieldValue('prefixCode', goodsForSaveData[i].wholeCode);
				dsGoodsForSave.setFieldValue('orderId', goodsForSaveData[i].orderId);
				dsGoodsForSave.setFieldValue('goodsId', goodsForSaveData[i].goodsId);
				dsGoodsForSave.setFieldValue('quantity', goodsForSaveData[i].quantity);
				
				dsGoodsForSave.setFieldValue('stockType', '0');
				dsGoodsForSave.setFieldValue('rowNo', parseInt(goodsForSaveData[i].rowNo));
				dsGoodsForSave.setFieldValue('columnNo', parseInt(goodsForSaveData[i].columnNo));
				dsGoodsForSave.setFieldValue('layerNo', parseInt(goodsForSaveData[i].layerNo));
//				dsGoodsForSave.setFieldValue('volumeIn', goodsForSaveData[i].volumeIn);
				dsGoodsForSave.setFieldValue('seqNo', goodsForSaveData[i].seqNo);
			}
			//提交商品分配的数据
			dsGoodsForSave.submit();
		}
	}
	/**
	 * 当选中单元格的时候触发这个事件
	 * 
	 * @param startRecno 开始行
	 * @param endRecno 结束行
	 * @param fields 被选中的列集合
	 * @param selected 是否被选中
	 */
	dsWarehouseByPDA.selection.onChanged(function(startRecno, endRecno, fields, selected){ 
		dsWarehouseByPDA.iterate(function(){
			$.each(fields, function(key, value){
				//1. 获得当前选中单元格的库位编码
				var layerNum = warehouseForRowObj.layers - dsWarehouseByPDA.recno();
				var columnNum = value.replace('column', '');
				layerNo = allocationUtils.padLeft(layerNum + '', 2, '0');
				columnNo = allocationUtils.padLeft(columnNum + '', 2, '0');
				var warehouseCode = warehouseForRowObj.warehouseCode + columnNo + layerNo;
				
				dsGoodsByPDA.fixedFilter('[warehouseCode] == "'+ warehouseCode +'"');
				dsGoodsByPDA.filtered(true);
				dsGoodsByPDA.fixedIndexFields("seqNo desc"); 
			})
		}, startRecno, endRecno);
	});
	
	
	/**
	 * 把dataset列对象中的列名抽取出来，放在一个数组中
	 * 
	 * @param cloumnArray dataset的列对象数组
	 */
	function getClomunNameArray(cloumnArray){
		//如果dataset没有列，就返回null
		if(!cloumnArray || cloumnArray.length <= 0){
			return null;
		}
		
		var clomunNameArray = [];
		for(var i = 0; i < cloumnArray.length; i++){
			clomunNameArray.push(cloumnArray[i]._fieldName);
		}
		return clomunNameArray;
	}
	
	
	return WarehousePlane;
})