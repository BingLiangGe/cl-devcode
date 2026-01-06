/**
 * 库位平面图
 */
define(function(require,exports,module){
	
	var $ = require('$'),
		Handlebars = require('handlebars'),
		jslet = require('jslet-ui'),
		DataSet = require('./warehouseplane-ds');
	var Utils = require('common').utils;
	var Clui = require('clui');// 引入公共包
	
	var	dsWarehouse = DataSet.dsWarehouse,
		dsGoodsWarehouseForRow = DataSet.dsGoodsWarehouseForRow,
		dsOrderGoods = DataSet.dsOrderGoods,
		dsGoodsType = DataSet.dsGoodsType,
		dsCustomer = DataSet.dsCustomer;
	
	dsGoodsWarehouseForRow.queryUrl('/cl-wms/stockinorder/goods/detail/bywarehouse/find.do');
	
	//订单中对应的该商品对象
	var orderGoodsObj;
	//仓库中商品的数据
	var warehouseGoodsList;
	//仓库对象，排对象
	var warehouseForRowObj;
	//保存在库存的商品数据
	var goodsForSaveData = [];
	
	// 页面传递的参数
	var pageParam;
	// 页面头部对象
	var _warehouseHead;
	// 操作动作类型
	var _actionType;
	//保存查询的条件，在创建库位面板时会传入
	var queryParam;
	var WarehousePlane = function(config){
		var self = this;
		this._root = $(config.root);
		pageParam = $(config.pageParam);
		_warehouseHead = config.warehouseHead;
		_actionType = config.actionType;
		this.render();
	}
	
	WarehousePlane.prototype = {
		render: function(){
			var source = '<div class="panel panel-default">'
						+	'<div class="panel-heading"><i class="fa fa-file-text-o"></i> 库位分布'
						+	'</div>'
						+	'<div class="panel-body">'
						+		'<div class="" id="tabWarehouse" data-jslet="tblCfgByWareHouse" style="height:300px!important">'
						+		'</div>'
						+	'</div>'
						+'</div>';
            var template = Handlebars.compile(source);
            var result = $(template(this._data));
            this._root.append(result);
            
        	if(pageParam && pageParam[0]){
                dsOrderGoods.query({'orderId': pageParam[0].orderId, goodsId: pageParam[0].queryCriteria.goodsId}).done(function(result){
                	orderGoodsObj = result.main[0];
                	_warehouseHead.setGoodsInfo(orderGoodsObj);
                })
        	}
		},
		//点击库位树的巷道和排节点的时间触发这个事件(增加了查询条件查询)
		createWarehousePlanByCriteria: function(warehouse, warehouseCode){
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
			var cloumnCountByNow = dsWarehouse.getFields().length;
			//当前仓库的列集合
			var cloumnArray = dsWarehouse.getFields();
			//当前仓库列名称的集合
			var cloumnNameArray = getClomunNameArray(cloumnArray);
			//如果选中的节点对应的列数和当前仓库对应的列数相同，就跳出
			if(clomunCount > cloumnCountByNow - 1){//增加少的列
				for(var i= cloumnCountByNow; i <= clomunCount; i++){
					if($.inArray('column'+i, cloumnNameArray) == -1){
	    				cloumnObj = {name: 'column' + i, label: i +'列', type: 'S', displayWidth:12};
	    				dsWarehouse.addField(jslet.data.createField(cloumnObj));
	    			}
				}
			}else if(clomunCount < cloumnCountByNow - 1){//删除多出来的列
				for(var i= clomunCount + 1; i <= cloumnCountByNow; i++){
					if(!$.inArray('column'+i, cloumnNameArray) >= 0){
						dsWarehouse.removeField('column'+i);
	    			}
				}
			}
    		jslet('#tabWarehouse').renderAll();//刷新表格 
    		
    		//3. 填充临时数据
    		var warehouseData = [];
    		for(var layer = warehouse.layers; layer > 0; layer--){
    			warehouseData.push({remark: ''});
    		}
    		dsWarehouse.dataList(warehouseData);
    		
    		
    		// 清除库位平面图头部信息
    		_warehouseHead.reflushGoodsInfo();
    		//4. 查询这一排的商品(如果点击的是排，就查询商品)
    		if(!warehouse.warehouseType){
    			queryGoodsForWarehouseRow(warehouse, warehouseCode ? warehouseCode.toUpperCase() : undefined);
    		}
		}
	}
	
	/**
	 * 查询某一排的商品数据
	 * @param warehouse 库位对象（排对象）
	 * @param warehouseCode 查询条件输入的库位号（精确到层）
	 */
	function queryGoodsForWarehouseRow(warehouse, warehouseCode){
		//如果是库存查询，则设置查询一排的URL,并带入库存查询的条件(库存查询单独处理)，展示出此排所有库位信息和库位中当前货物、其他货物
		dsGoodsWarehouseForRow.queryUrl('/cl-wms/stockinorder/goods/detail/bywarehouse/find.do');
		dsGoodsWarehouseForRow.query({wholeCode: warehouse.wholeCode, rowNo:  warehouse.sortOrder}).done(function(result){
			if(result && result.extraInfo){
				//货物体积统计数据
				dsGoodsWarehouseForRow.dataList(result.extraInfo.goodsVolumeRatio);
				//货物明细数据
				dsOrderGoods.dataList(result.extraInfo.goodsDetail);
				//货物类型数据
				dsGoodsType.dataList(result.extraInfo.goodsTypes);
				
				// 1. 渲染库位平面图
				renderingWarehousePlaneByGoods(result.extraInfo.goodsVolumeRatio, warehouse, warehouseCode);

				// 2. 修改库位平面图的头部信息
				var wholeCode;
				if(warehouseCode && warehouseCode.length>4){
					wholeCode = warehouseCode.substring(0, warehouseCode.length-4)
				}
				// 1. 只有当库位树选中的是行，2.查询条件库位号是该排中的某一个库位。只有这两个条件满足的时候才会显示头部信息
				if(warehouse.isRow && warehouseCode && wholeCode == warehouse.warehouseCode){
					_warehouseHead.setGoodsInfoByWarehouseRowChange(warehouseCode);
				}
			}
		})
	}
	/**
	 * 在库位平面图中呈现商品的分布数据
	 * @param goodsData 库存中已经存在的商品
	 * @param warehouse 库位对象（排对象）
	 * @param warehouseCode 查询条件输入的库位号（精确到层）
	 */
	function renderingWarehousePlaneByGoods(goodsData, warehouse, warehouseCode){
		var startRecno = 0;
		var endRecno = warehouse.layers - 1;
		dsWarehouse.iterate(function(){
			//当前行号
			var rowNo = warehouse.layers - dsWarehouse.recno();
			//列的数组
			var fields = dsWarehouse.getNormalFields();
			var columnLength = fields.length;
			//循环列
			for(var i = 1; i < columnLength; i++){
				var nowWarehouseCode = warehouse.warehouseCode + Utils.padLeft(2, i.toString(), '0') + Utils.padLeft(2, rowNo.toString(), '0');
				
				if(dsGoodsWarehouseForRow.findByField('warehouseCode', nowWarehouseCode)){
					goodsWarehouseObj = dsGoodsWarehouseForRow.getRecord();
					if(goodsWarehouseObj){
						var columnName = 'column' + i;
						//渲染仓位平面图
						var goodsCurrentHeightRatio = 0;//当前仓位
						var goodsOtherHeightRatio = 0;//其它仓位
						//如果货物体积占有率大于100就显示成100
						var maxRatio = Math.round(goodsWarehouseObj.goodsVolumeRatio * 100) > 100 ? 100 : Math.round(goodsWarehouseObj.goodsVolumeRatio * 100);
						//当前库位颜色为蓝色，其它为绿色
						if(nowWarehouseCode == warehouseCode){
							goodsCurrentHeightRatio = maxRatio;
						}else{
							goodsOtherHeightRatio = maxRatio;
						}
						dsWarehouse.setFieldValue(columnName, createCellHtml(nowWarehouseCode, goodsCurrentHeightRatio, goodsOtherHeightRatio));
					}
				}else{
					var columnName = 'column' + i;
					dsWarehouse.setFieldValue(columnName, createCellHtml(nowWarehouseCode, 0, 0));
				}
			}
		}, startRecno, endRecno);
	}
	
	
	
	/**
	 * 当选中单元格的时候触发这个事件
	 * 
	 * @param startRecno 开始行
	 * @param endRecno 结束行
	 * @param fields 被选中的列集合
	 * @param selected 是否被选中
	 */
	dsWarehouse.selection.onChanged(function(startRecno, endRecno, fields, selected){ 
		dsWarehouse.iterate(function(){
			$.each(fields, function(key, value){
				//1. 获得当前选中单元格的库位编码
				var layerNum = warehouseForRowObj.layers - dsWarehouse.recno();
				var columnNum = value.replace('column', '');
				layerNo = Utils.padLeft(2, layerNum.toString() + '', '0');
				columnNo = Utils.padLeft(2, columnNum.toString() + '', '0');
				var warehouseCode = warehouseForRowObj.warehouseCode.toUpperCase() + columnNo + layerNo;
				
				selectCellEntry(_actionType, warehouseCode, selected, columnNum, layerNum, value);
			})
		}, startRecno, endRecno);
	});
	/**
	 * 选择单元格以后的程序入口
	 * 
	 * @param actionType 操作动作
	 * @param warehouseCode 库位号
	 * @param selected 是否选中
	 * @param columnNum 列号
	 * @param layerNum 层号
	 * @param value 字段
	 */
	function selectCellEntry(actionType, warehouseCode, selected, columnNum, layerNum, value){
		switch(actionType){
			case 'stockQuery': queryStockShowGoodsWindow(warehouseCode, selected); break;
			case 'allocation': allocationWarehouse(warehouseCode, selected, columnNum, layerNum, value); break;
		}
	}
	/**
	 * 库存查询动作，打开商品明细窗口
	 */
	function queryStockShowGoodsWindow(warehouseCode, selected){
		if(selected){
			// 打开仓位明细页面stockinfo.html
			window.showGoodsWindow(warehouseCode);
		}
	}
	/**
	 * 库存分配动作，把商品分配到库位
	 */
	function allocationWarehouse(warehouseCode, selected, columnNum, layerNum, value){
		
		//2. 计算商品包装体积和库位体积
		var packVolume,
			warehouseVolume;
		packVolume = Utils.accMul( Utils.accMul(orderGoodsObj.packLength, orderGoodsObj.packWidth), orderGoodsObj.packHeight);
		warehouseVolume = Utils.accMul( Utils.accMul(warehouseForRowObj.length, warehouseForRowObj.width), warehouseForRowObj.height);
		
		if(selected){
			//如果订单中的货物可分配的数量大于0就执行分批，否则就不执行分批
			if(orderGoodsObj.quantityIn > 0){
				//查询本次被分配的商品对象
				var allocationGoods;
				$.each(goodsForSaveData, function(key, value){
					if(value.warehouseCode === warehouseCode){
						allocationGoods = value;
					}
				})
				//如果本仓位没有分配商品，就执行分配
				if(!allocationGoods){
					//2. 单元格中方入货物，生成该单元格的html代码
					var html = allocationGoodsForWarehouse(orderGoodsObj.packHeight, warehouseForRowObj.height, warehouseCode, packVolume, warehouseVolume, columnNum, layerNum, value);
					dsWarehouse.setFieldValue(value, html);
				}
				
			}else{
				Clui.show('商品已经分配完');
			}
		}else{
			var html = clearGoodsForWarehouse(warehouseCode, packVolume);
			dsWarehouse.setFieldValue(value, html);
		}
	}
	
		
	/**
	 * 创建库位内容的html代码
	 * 
	 * @param fieldValue 显示文字
	 * @param 已经存在货物的比例
	 * @param 现在放进去的货物体积比例
	 */
	function createCellHtml(fieldValue, previousRatio, nowRatio){
		var html = '<div class="col-sm-12">'
			+ '<div>' + fieldValue + '</div>'
			+ '<div class="per col-sm-12">'
			+ '<p class="per2" style="width: '+ previousRatio +'%;"></p><p class="per1" style="width: '+ nowRatio +'%;"></p>'
			+ '</div>'
			+ '</div>';
		return html;
	}
	
	/**
	 * 
	 * bruce 添加 help 辅助方法.
	 * 将对象s中元素添加到对象r中(如果对象s中元素存在)
	 */
	function mix(r, s){
		for(var p in s){
			if(s.hasOwnProperty(p)){
				r[p] = s[p];
			}
		}
	}
	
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