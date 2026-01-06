/**
 * 入库确认页面库位详情弹窗页面的js
 */
define(function(require,exports,module){
	var Clui = require('clui');// 引入公共包
	var Utils = require('common').utils;
	
	var menuId = Utils.request('menuId');
	
	//获取传递的值	
	//页面传递过来的数据,该页面用于库位分配
	var pageParam;
	var orderId;
	if(window.parent && window.parent.getCriteriaByAffirm) {
		pageParam = window.parent.getCriteriaByAffirm();
	}
	
	var WarehouseTree = require('warehousetree');
	var WarehousePlaneByStock = require('warehouseplanebystock');
	var WarehousePlaneByPDA = require('warehouseplanebypda');
	
	var	warehousePlaneByStock = new WarehousePlaneByStock({root: "#warehousePlaneByStock", actionType: 'stockinaffirm', pageParam: pageParam});
	var	warehousePlaneByPDA = new WarehousePlaneByPDA({root: "#warehousePlaneByPDA", actionType: 'stockinaffirm', pageParam: pageParam});
	var warehouseTree = new WarehouseTree({root: "#warehouseTree", actionType: 'stockinaffirm', pageParam: pageParam, warehousePlaneByStock: warehousePlaneByStock,
											warehousePlaneByPDA: warehousePlaneByPDA});

	
	
	
	/**
	 * 根据条件查询库位树，比如给定商品条件，查询显示商品所在的排
	 * @param queryUrl 查询地址
	 * @param criteria 查询条件
	 */
//	window.queryWarehouseTree = function(queryUrl, criteria){
//		dsWarehouseTree.queryUrl(queryUrl);
//		//查询库位树
//    	dsWarehouseTree.query(criteria).done(function(result){
//    		
//    		//展开全部，测试用
//    		jslet("#wtree").expandAll();
//    	});
//	}
	
	
  //事件组
	 var events = {
     //查询		
		saveStockDetail: function(){
			window.saveStockDetail();
		},
	};
	// 点击事件
	var eventMap = {
		'#btnSave click' : events.saveStockDetail,
//		'#btnCancel click' : events.orderCancel,
	};
	

	
		
	// 启用事件
	Utils.fireEvent(eventMap);
	jslet.ui.install(null, function() {
		top.globalModule.pageDone(menuId);
	});
	Utils.autoPageSize(50);
});