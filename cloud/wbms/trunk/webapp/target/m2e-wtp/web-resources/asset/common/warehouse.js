define(function(require,exports,module){
//	var jslet = require('jslet-ui');// 引入jslet包
//	var Cache = require('bizcache');//引入缓存包
	var Clui = require('clui');// 引入公共包
	var Utils = require('common').utils;
	var menuId = Utils.request('menuId');
	
	
	//获取传递的值	
	//页面传递过来的数据,该页面用于库位分配
	var pageParam;
	var orderId;
	if(window.parent && window.parent.getCriteria) {
		pageParam = window.parent.getCriteria();
	}
	
	var WarehouseTree = require('warehousetree');
	var WarehousePlane = require('warehouseplane');
	var WarehouseGoods = require('warehousegoods');
	var WarehouseHead = require('warehousehead');
	
	var warehouseHead = new WarehouseHead({root: "#warehouseHead"});
	
	var	warehousePlane = new WarehousePlane({root: "#warehousePlane", actionType: pageParam.queryType == undefined ? 'allocation' : pageParam.queryType, 
											pageParam: pageParam, warehouseHead: warehouseHead});
	
	var warehouseTree = new WarehouseTree({root: "#warehouseTree", actionType: pageParam.queryType == undefined ? 'allocation' : pageParam.queryType, 
											pageParam: pageParam, warehousePlane: warehousePlane});
	
	var warehouseGoods = new WarehouseGoods({root: "#warehouseGoods"});
	
	warehouseTree._dsWarehouseTree
	
	
	
	
	
  //事件组
	 var events = {
     //查询		
//		orderQuery: function(){
//			if(dsCriteria.confirm){
//				dsOrder.query(dsCriteria.getRecord()).done(function(result){
//					console.log(result);
//				  });
//			}
//		},
	};
	// 点击事件
	var eventMap = {
//		'#btnQuery click' : events.orderQuery,
//		'#btnCancel click' : events.orderCancel,
	};
	

	
		
	// 启用事件
	Utils.fireEvent(eventMap);
	jslet.ui.install(null, function(){
		top.globalModule.pageDone(menuId);
	});
	Utils.autoPageSize(50);
});