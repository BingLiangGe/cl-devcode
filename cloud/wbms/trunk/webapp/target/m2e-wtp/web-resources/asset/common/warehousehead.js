/**
 * 库位页面头部
 */
define(function(require,exports,module){
	
	var $ = require('$'),
		Handlebars = require('handlebars'),
		jslet = require('jslet-ui');
	var Clui = require('clui');// 引入公共包
	var Utils = require('common').utils;
	var Cache = require("bizcommon").bizcache;
	var DataSet1 = require('./warehousehead-ds');
	
	var dsGoods1 = DataSet1.dsGoods1,
		  dsGoodsSummryHead = DataSet1.dsGoodsSummryHead,
		  dsCustomer1 = DataSet1.dsCustomer1,
		  dsWarehouseHeadGoods = DataSet1.dsWarehouseHeadGoods;
	dsWarehouseHeadGoods.queryUrl('/cl-wms/stock/detail/warehoue/head/goods/find.do');
	
	var actionType = '';
	var warehouseHead;
	
	var WarehouseHead = function(config){
		var self = this;
		this._root = $(config.root);
		actionType = config.actionType;
		this.render();
		warehouseHead = this;
	}
	
	
	
	WarehouseHead.prototype = {
		render: function(){
			var self = this;
			var source = '<div class="panel panel-default">'
						+ '<div class="panel-heading"></div>'
						+ '<div class="panel-body">'
						+		'<div class="form-group-sm col-sm-12">'
						+			'<label id="labBarCode" class="col-sm-4 control-label fn-tl" ></label>'
						+			'<label id="labGoodsName" class="col-sm-4 control-label fn-tl"></label>'
						+			'<label id="labCustomerName" class="col-sm-4 control-label fn-tl"></label>'
						+		'</div>'
						+		'<div class="form-group-sm col-sm-12">'
						+			'<label id="labQuantity" class="col-sm-4 control-label fn-tl" ></label>'
						+			'<label id="labVolume" class="col-sm-4 control-label fn-tl" ></label>'
						+		'</div>'
						+		'<div class="form-group-sm col-sm-12">'
						+		'</div>'
						+		'<div class="form-group-sm col-sm-12 fn-mt15">'
						+			'<div class="fn-abs-left col-sm-8">'
						+				'<label class=" per2_title">当前货物</label>'
						+				'<label class=" per1_title">其他货物</label>'
						+			'</div>'
						+		'</div>'
						+'	</div>'
						+'</div>';
            						
			var template = Handlebars.compile(source);
            var result = $(template(this._data));
            this._root.append(result);
            
            // 设置头部信息的默认显示内容
            $('#labBarCode').html('货号：');
			$('#labGoodsName').html('货物名称：');
			$('#labCustomerName').html('货主名称：');
			$('#labQuantity').html('总数量：');
			$('#labVolume').html('总体积(m³)：');
		},
		
		/**
		 * 
		 * 设置商品数据
		 * 
		 * @param orderGoods 商品信息
		 */
		setGoodsInfo: function(orderGoods){
			var barCode = orderGoods.barCode ? orderGoods.barCode : '';
			var goodsName = orderGoods.goodsName ? orderGoods.goodsName : '';
			var customerName = orderGoods.customerName ? orderGoods.customerName : '';
			var totalQuantity =	orderGoods.totalQuantity ? orderGoods.totalQuantity : 0;
			var totalVolume = orderGoods.totalVolume ? orderGoods.totalVolume : 0;
			$('#labBarCode').html('货号：' + barCode);
			$('#labGoodsName').html('货物名称：' + goodsName);
			$('#labCustomerName').html('货主名称：' + customerName);
			$('#labQuantity').html('总数量：' + totalQuantity);
			$('#labVolume').html('总体积(m³)：' + totalVolume);
		},
		/**
		 * 1. 当选择左侧库位树节点的时候，设置库位平面图头部信息
		 * 
		 * @param warehouseCodeByGoods 货物所在的库位号
		 * @param warehouseCodeByRow 被选中的库位树节点
		 */
		setGoodsInfoByWarehouseRowChange: function(warehouseCode){
			if(dsWarehouseHeadGoods.findByField('warehouseCode', warehouseCode)){
				var obj = dsWarehouseHeadGoods.getRecord();
				warehouseHead.setGoodsInfo(obj);
			}else{
				warehouseHead.reflushGoodsInfo();
			}
		},
		/**
		 * 
		 * 重置商品信息
		 * 
		 * Bruce.li
		 */
		reflushGoodsInfo: function(){
			$('#labBarCode').html('货号：');
			$('#labGoodsName').html('货物名称：');
			$('#labCustomerName').html('货主名称：');
			$('#labQuantity').html('总数量：');
			$('#labVolume').html('总体积(m³)：');
		},
		/**
		 * 
		 * 通用设置Head商品信息
		 * 
		 * @param labKeys 需要设置的标签Id，数组
		 * @param labValues 需要设置的标签值，与labKeys中元素对应，数组
		 */
		setHeadGoodsInfo: function(labKeys,labValues){
			if(labKeys && labKeys.length>0){
				for(var i = 0; i < labKeys.length; i++){
					if(labValues && labValues.length>i){
						$('#'+labKeys[i]).html(labValues[i]);
					}	
				}
			}
		},
	}
	
	/**
	 * 根据条件查询商品信息，比如给定商品条件
	 * 
	 * @param criteria 查询条件
	 * @param warehouseDivObj div对象
	 */
	window.queryOrderGoods = function(criteria, warehouseDivObj){
		dsWarehouseHeadGoods.query(criteria).done(function(result){
			var headData = result.main;
			if(!headData || headData.length == 0){
				warehouseHead.reflushGoodsInfo();
				Clui.show('该库位没有任何货物');
			}else{
				var count = 0;
				var totalQuantity = 0;
				var totalVolume = 0;
				var barCode,
					goodsName,
					customerName,
					customerId;
				//2. 遍历该库位中的所有货物数据
				for(var i = 0; i < headData.length; i++){
					if(headData[i].warehouseCode == criteria.warehouseCode.toUpperCase()){
						count++;
						totalQuantity = totalQuantity + headData[i].totalQuantity;
						totalVolume = totalVolume + headData[i].totalVolume;
						barCode = headData[i].barCode;
						goodsName = headData[i].goodsName;
						customerId = headData[i].customerId;
					}
				}
				//3. 如果该仓位只有一种货物，就呈现货物名称和总数量，否则只呈现总数量
				var headObj;
				if(count === 1){
					if(dsCustomer1.findByField('customerId', customerId)){
						var customer = dsCustomer1.getRecord();
						customerName = customer.customerName;
						headObj = {warehouseCode: criteria.warehouseCode, barCode: barCode, goodsName: goodsName, customerName: customerName, totalQuantity: totalQuantity, totalVolume: totalVolume};
						warehouseHead.setGoodsInfo(headObj);
					} 
				}else if(count > 1){
					headObj = {warehouseCode: criteria.warehouseCode, totalQuantity: totalQuantity, totalVolume: totalVolume};
					warehouseHead.setGoodsInfo(headObj);
				}else{
					warehouseHead.reflushGoodsInfo();
				}
				
				// 4. 如果货物信息不为空就赋值给dsWarehouseHeadGoods
				if(headObj){
					var headDataList = [];
					headDataList.push(headObj);
					dsWarehouseHeadGoods.dataList(headDataList);
				}
			}
		})
	}
	
	
	//事件组
	 var events = {	
		saveGoodsToWarehouse: function(){
			window.saveGoodsAllocation();
		},
	};
	// 点击事件
	var eventMap = {
		'#btnWarehouseSave click' : events.saveGoodsToWarehouse,
	};
	// 启用事件
	Utils.fireEvent(eventMap);
	
	return WarehouseHead;
})