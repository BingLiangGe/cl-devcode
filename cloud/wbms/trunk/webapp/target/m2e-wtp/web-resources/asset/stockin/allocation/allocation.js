define(function(require,exports,module){
	var jslet = require('jslet-ui');// 引入jslet包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	var Utils = require('common').utils;
	var menuId = Utils.request('menuId');
	DataSet = require('./allocation-ds')
	//获取上架清单查询数据集
	
	var dsCriteria = DataSet.dsCriteria,
		dsOrder = DataSet.dsOrder,
		dsGoods = DataSet.dsGoods;
	
	
	//设置默认时间为当天00：00:00；
	datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	//设置默认时间为当天23:59:59；
	dateend= new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);
	dsCriteria.setFieldValue('orderDate', datestart, 0);
	//将默认时间绑定到field上
	dsCriteria.setFieldValue('orderDate',dateend, 1);
	
	//初始化数据
	dsOrder.dataList(null);
	dsOrder.insertRecord();
	dsOrder.queryUrl('/cl-wms/stockinorder/byallocation/find.do');
	dsGoods.queryUrl('/cl-wms/stockinorder/goods/find.do');
	
	//查询订单数据
	dsOrder.query();
	
  //事件组
	 var events = {
     //查询		
		orderQuery: function(){
			dsOrder.query(dsCriteria).done(function(result){
				console.log(result);
			  });
		},
		//取消,清空查询条件
		orderCancel: function(){
			//设置默认时间为当天00：00:00；
			dsCriteria.deleteRecord();
			
			datestart = new Date();
			datestart.setHours(0);
			datestart.setMinutes(0);
			datestart.setSeconds(0);
			//设置默认时间为当天23:59:59；
			dateend= new Date();
			dateend.setHours(23);
			dateend.setMinutes(59);
			dateend.setSeconds(59);
			//将默认时间绑定到field上
			dsCriteria.setFieldValue('orderDate', datestart, 0);
			dsCriteria.setFieldValue('orderDate',dateend, 1);
		},
	};
	// 点击事件
	var eventMap = {
		'#btnQuery click' : events.orderQuery,
		'#btnCancel click' : events.orderCancel,
	};
	
	// 库位分配按钮，打开货物明细窗口
	var allocationDialog = Clui.createDialog({
		title: '库位分配',
		contentId: 'allocationDialog',
		width: 800,
        height: 500,
        buttons:[]
	});
	
	//库位分配按钮动作
	//订单ID
	var orderId;
	window.finGoodsAction = function() {
		dsGoods.dataList(null);
		window.setTimeout(function(){
				orderId = dsOrder.getFieldValue('orderId');
				dsGoods.query({'orderId': orderId}).done(function(result){
					dsGoods.dataList(result.main);
				})
				allocationDialog.show();
			}, 1);
		
		
	};
	
	var warehouseDialog = Clui.createDialog({
		title: '库位分配',
		contentId: 'warehouseDialog',
		width: 1000,
        height: 700,
        buttons:[]
	});
	
	var goods;
	window.allocationAction = function(){
		window.setTimeout(function(){
			goods = dsGoods.getRecord();
			$('#warehouseIframe').attr('src','/wbms/view/common/warehouse.html');
			warehouseDialog.show();
		}, 1);
	}
	
	//全局事件  打开库位分配页面时调用
	window.getCriteria = function() {
		//queryType: 查询类型，queryCriteria: 查询条件
		return {queryType: 'allocation', queryCriteria: goods, orderId: orderId};
	}
	
		
	// 启用事件
	Utils.fireEvent(eventMap);
	jslet.ui.install(null,function(){
		 parent.globalModule.pageDone(menuId);
	});
	Utils.autoPageSize(153);
});