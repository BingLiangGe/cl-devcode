/*
 * Title: 上架详情
 * Author:abin.ge
 * Date: 2015-6-4
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		Highcharts = require('highcharts'),
		DataSet = require('./stocklistconfirmdetailitem-ds');
	var Utils = require("common").utils;
	var Cache = require("bizcommon").bizcache;
	var menuId = Utils.request('menuId');
	
	// 初始化控件
	DataSet.dataDs.recordClass('com.chenlai.cloud.wms.stock.stock.entity.WMSStock');
	DataSet.dataDs.queryUrl('/cl-wms/stock/bygoodsname/find.do');
	DataSet.dsDataWarehouse.queryUrl('/cl-wms/stock/warehouse/bywarehousecode/find.do');
	
	var WarehouseTree = require('warehousetree');
	var WarehousePlane = require('warehouseplane');
	var WarehouseHead = require('warehousehead');
	
	var warehouseHead = new WarehouseHead({root: "#warehouseHead", actionType: 'stockQuery'});
	
	var warehousePlane = new WarehousePlane({root: "#warehousePlane", actionType: 'stockQuery', warehouseHead: warehouseHead});
	
	var warehouseTree = new WarehouseTree({root: "#warehouseTree", actionType: 'stockQuery', warehousePlane: warehousePlane,warehouseHead: warehouseHead});
	
	//无数据隐藏
	warehouseTree.onChageWarehouseDivHide = function(){
		$("#warehouseDiv").hide();
		$("#warehouseMsg").show(200).find('.message-info').html("该库位没有任何货物");
	}
	//库位树有数据，展示
	warehouseTree.onChageWarehouseDivShow = function(){
		$("#warehouseMsg").hide();
		$("#warehouseDiv").show();
	}
	//注册分页事件
	window.registerWarehousePageEvent("stockQuery",warehouseTree);
	
	
	
	//委托客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.customerDs.dataList(data);
		}
	});
	
	//商品数据集
	Cache.queryData('w_pub_goods').done(function(data){
		if(data){
			DataSet.goodsDs.dataList(data);
		}
	});
	
	//商品类型
	Cache.queryData("w_pub_goodstype").done(function(data){
    	if(data){
    		DataSet.goodsTypeDs.dataList(data);
    	}
    });
	
	//包装类型
	Cache.queryData("w_pub_packagetype").done(function(data){
    	if(data){
    		DataSet.packageTypeDs.dataList(data);
    	}
    });
	//委托客户下拉框与商品下拉框联动
	var rule1 = {
		condition: '[customerId]',
		rules: [{field: 'goodsId', lookup: {fixedFilter: '[goodsDs!customerId] == "${customerId}"'}}]
	};
	var rule2 = {
		condition: '![customerId]',
		rules: [{field: 'goodsId', lookup: {fixedFilter: null}}]
	};
	DataSet.criteriaDs.contextRules([rule1,rule2]);
	DataSet.criteriaDs.enableContextRule();
	
	var searchRecord;
	//初始化按钮
	initButton();
	
	//初始化查询条件默认数据
	//initQueryValue();
	
	function  initButton(){
		 $("#btnSearch").on("click",function(){
			 //获得查询条件
			 searchRecord = DataSet.criteriaDs.getRecord();
			 //Head商品信息查询
			 window.queryOrderGoods("/cl-wms/stock/stocksummary/bygoods/find.do", searchRecord,"stockQuery");
			 //库位信息查询
			 window.queryWarehouseTree('/cl-wms/warehouse/tree/bygoods/find.do', searchRecord);
		});
		 
		/*$("#btnCancel").on("click",function(){
			DataSet.criteriaDs.cancel();
			//TODO 先展示
			event.warehouseHide();
		});*/
	}
	
	//初始化入库时间查询条件
	DataSet.criteriaDs.getField('operateTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	//全局事件  打开库位分配页面时调用
	window.getCriteria = function() {
		//queryType: 查询类型，queryCriteria: 查询条件
		return {queryType: 'stocksearch', queryCriteria: searchRecord};
	}
	
	// 构建事件
	var event = {
		//库存查询
		serach : function(){
			//TODO 先展示
			event.warehouseShow();
			 //获得查询条件
			 searchRecord = DataSet.criteriaDs.getRecord();
			 //Head商品信息查询
			 window.queryOrderGoods("/cl-wms/stock/stocksummary/bygoods/find.do", searchRecord,"stockQuery");
			 //库位信息查询
			 window.queryWarehouseTree('/cl-wms/warehouse/tree/bygoods/find.do', searchRecord);
		},	
		//详情页面 弹出框 关闭
		dialogHide : function() {
			DataSet.warehouseDialog.hide();
		},
		//查询库存详情 弹出框弹出
		queryDetail : function(){
			var paraCfg = {warehouseCode:DataSet.criteriaDs.getFieldValue("warehouseCode")};
			DataSet.dsDataWarehouse.query(paraCfg).done(function(data){
				DataSet.dsGoods.dataList(data.extraEntities.goodsList);
				//画库位占用率图
				//drawCharts();
				//先计算百分比
				getDataByResult(data);
				char = new Highcharts.Chart(options_3D_pie);
				//显示弹出框
				DataSet.warehouseDialog.show();
			});
		},
		//查询条件初始化
		cancel : function(){
			DataSet.criteriaDs.cancel();
			initQueryValue(); //默认条件不能清除
			//TODO 先因此树形结构
			//event.warehouseHide();
		},
		//库存信息 显示(有记录)
		warehouseShow : function() {
			$("#warehouseMsg").hide();
			$("#warehouseDiv").show();
		},
		//库存信息 关闭(无记录)
		warehouseHide : function() {
			$("#warehouseDiv").hide();
			$("#warehouseMsg").show(200).find('.message-info').html("你查询的货物无库存信息");
		}
		
	};
	

	var eventMap = {
		"#btnSearch"	: event.serach,
		"#btnClose click" : event.dialogHide,
		"#btnDetailSearch click" : event.queryDetail,
		"#btnCancel click" : event.cancel
	};
	
	Utils.fireEvent(eventMap);
	
	/**
	 * infi 添加的打开商品明细窗口
	 * 20150525
	 * 
	 */
	window.showGoodsWindow = function(warehouseCode){
		var paraCfg = {warehouseCode: warehouseCode};
		DataSet.dsDataWarehouse.query(paraCfg).done(function(data){
			DataSet.dsGoods.dataList(data.extraEntities.goodsList);
			//画库位占用率图
			//先计算百分比，然后画饼状图
			getDataByResult(data);
			char = new Highcharts.Chart(options_3D_pie);
			//显示弹出框
			DataSet.warehouseDialog.show();
		});
	}
	
	var $ = require('$'),
	Handlebars = require('handlebars'),
	jslet = require('jslet-ui'),
	DataSet = require('./warehousegoods-ds');


var WarehouseGoods = function(config){
	var self = this;
	this._root = $(config.root);
	this.render();
}

WarehouseGoods.prototype = {
	render: function(){
		var self = this;
		var source = '<div class="panel panel-default"><div class="panel-heading"><i class="fa fa-list"></i> 库位商品明细<div class="btn-group btn-group-sm fn-abs-right"></div></div><div class="panel-body"><div class="clui-display-form" data-jslet="type:\'DBTable\',dataset:\'dsGoods\',readOnly:false,fixedCols:0" style="height:145px!important"></div></div>';
        var template = Handlebars.compile(source);
        var result = $(template(this._data));
        this._root.append(result);
        
	}	
}

return WarehouseGoods;
  
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		top.globalModule.pageDone(menuId);
	});
	
});