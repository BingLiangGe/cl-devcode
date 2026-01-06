/*
 * Title: 客户库存查询
 * Author: bruce.li
 * Date: 2015-05-12
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		Highcharts = require('highcharts'),
		Cache = require("bizcommon").bizcache,
		Moment = require('moment'),
		DataSet = require('./stockinfo-ds');
	var ENI = require('common').ENI;
	var user = Utils.getUser();
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	//创建Tab页
	Clui.createTabPanel();
	
	var dsGoodsType = DataSet.dsGoodsType,
		dsStockDetailCount = DataSet.dsStockDetailCount,
		dsGoodsDetail = DataSet.dsGoodsDetail,
		dsCriteriaByCustomer = DataSet.dsCriteriaByCustomer,
		dsGoodsByWarehouse = DataSet.dsGoodsByWarehouse,
		dsDataWarehouse = DataSet.dsDataWarehouse,
		dsWarehouseTree = DataSet.dsWarehouseTree,
		dsWarehouseHeadGoods = DataSet.dsWarehouseHeadGoods;

	//用户信息
	var branchCode = user.branchCode;
	// 库位平面图头部的货物信息
	dsWarehouseHeadGoods.queryUrl('/cl-wms/stock/detail/warehoue/head/goods/find.do');
	// 库位树对象
	dsWarehouseTree.queryUrl('/cl-wms/warehouse/tree/all/find.do');
	dsGoodsByWarehouse.queryUrl('/cl-wms/stock/warehouse/bywarehousecode/find.do');
	
	// 按货主
	dsStockDetailCount.queryUrl('/cl-wms/stock/detail/count/find.do');
	dsGoodsDetail.queryUrl("/cl-wms/stock/detail/goods/find.do");
	
	//查询货物类型数据。
	dsGoodsType.queryUrl("/cl-wms/goodstype/findgoodstype.do");
	dsGoodsType.query();
	
	
	var WarehouseTree = require('warehousetree');
	var WarehousePlane = require('warehouseplane');
	var WarehouseHead = require('warehousehead');
	
	var warehouseHead = new WarehouseHead({root: "#warehouseHead", actionType: 'stockQuery'});
	
	var warehousePlane = new WarehousePlane({root: "#warehousePlane", actionType: 'stockQuery', warehouseHead: warehouseHead});
	
	var warehouseTree = new WarehouseTree({root: "#warehouseTree", actionType: 'stockQuery', warehousePlane: warehousePlane,warehouseHead: warehouseHead});


	
	//初始化入库时间查询条件
	dsCriteriaByCustomer.getField('stockinTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	//初始化数据
	setDefaultValue();
	
	//委托客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.customerDs.dataList(data);
		}
	});
	
	/**
	 * 货物数据集
	 * 
	 */
	Cache.queryData('w_pub_goods').done(function(resultData){
		if(resultData){
			//去除重复记录
			var noRepeatData = [];
			var count = resultData.length;
			for(var i = 0; i < count; i++){
				var obj = {'branchCode': resultData[i].branchCode, 'barCode': resultData[i].barCode, 'customerId': resultData[i].customerId, 'goodsName': resultData[i].goodsName};
				var isFound = false;
				for(var j = noRepeatData.length -1; j >= 0; j--){
					if(obj.branchCode == noRepeatData[j].branchCode &&
							obj.barCode == noRepeatData[j].barCode &&
							obj.customerId == noRepeatData[j].customerId &&
							obj.goodsName == noRepeatData[j].goodsName){
						isFound = true;
						break;
					}
				}
				if(!isFound){
					noRepeatData.push(obj);
				}
			}
			if(noRepeatData){
				DataSet.goodsDs.dataList(noRepeatData);
			}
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
	//查询库位树
	dsWarehouseTree.query();
	
	var searchRecord;
	//执行初始化事件
	initialize();
	/**
	 * 页面初始化
	 */
	function initialize(){
		//1. 查询库位树
		warehouseTree.queryWarehouseTree('/cl-wms/warehouse/tree/all/find.do');
	}
	
	/**
	 * 按货主查询数据集字段内容发生变化的时候触发这个事件。
	 * 
	 * @param fieldName 字段名称
	 * @param fieldValue 字段内容
	 */
	dsCriteriaByCustomer.onFieldChange(function(fieldName, fieldValue){
		//1. 如果选择了客户，就呈现这个客户的货物
		if(fieldName == 'customerId' && fieldValue){
			dsCriteriaByCustomer.setFieldValue('goodsCode', '');
			dsCriteriaByCustomer.setFieldValue('goodsName', '');
			DataSet.goodsDs.fixedFilter('[customerId]=="' + fieldValue + '"');
			DataSet.goodsDs.filtered(true);
		}else if(!fieldValue){
			//2. 如果没有选择客户，就呈现这个用户权限范围内能看到的货物，这里的权限是根据branchcode来过滤的
			DataSet.goodsDs.fixedFilter('[branchCode]=="' + branchCode + '"');
			DataSet.goodsDs.filtered(true);
		}
	})
	
	
	//全局事件  打开库位分配页面时调用
	window.getCriteria = function() {
		//queryType: 查询类型，queryCriteria: 查询条件
		return {queryType: 'stocksearch', queryCriteria: searchRecord};
	}
	//查询条件（入库时间）
	var criteriaTime;
	// 构建事件
	var events = {
		//1. 库存查询(按库存查询入口)
		queryStockByGoods : function(){
			if(DataSet.criteriaDs.confirm 
				&& DataSet.criteriaDs.getRecord()
				&& DataSet.criteriaDs.getRecord().warehouseCode){
				//获得查询条件
				searchRecord = DataSet.criteriaDs.getRecord();
				var warehouseCode = searchRecord.warehouseCode ? searchRecord.warehouseCode.toUpperCase() : '';
				//1. 给库位树传递参数
				var prefixCode = searchRecord.warehouseCode.substring(0, searchRecord.warehouseCode.length - 4).toUpperCase();
				if(dsWarehouseTree.findByField('warehouseCode', prefixCode)){
					warehouse = dsWarehouseTree.getRecord();
					//查询这一排的库位分布数据
					warehouseTree.setCriteriaData(warehouse, warehouseCode);
				} 
				 //2. Head商品信息查询
				 var result = window.queryOrderGoods({'warehouseCode': warehouseCode}, $('#warehouseDiv'));
				
			 }else{
				 Clui.show('请输入库位号查询。');
			 }
		},	

		//查询条件初始化
		cancelByGoods : function(){
			DataSet.criteriaDs.cancel();
		},
		
		//按货主查询
		queryStock : function(){
			if(dsCriteriaByCustomer.getFieldValue('barCode') != undefined){
				var barCode = dsCriteriaByCustomer.getFieldValue('barCode');
				dsStockDetailCount.query({'barCode': barCode});
			}else {
				var timeStart = dsCriteriaByCustomer.getFieldValue('stockinTime',0).getTime();
				var timeEnd = dsCriteriaByCustomer.getFieldValue('stockinTime',1).getTime();
				if(timeEnd < timeStart){
					Clui.show('查询的开始时间不能大于结束时间');
					return false;
				}
				if((timeEnd - timeStart)/(1000*60*60*24) > 31){
					Clui.show('订单时间查询跨度不能超过一个月！');
					return false;
				}else{
					criteriaTime = dsCriteriaByCustomer.getFieldValue('stockinTime');
					dsStockDetailCount.query(dsCriteriaByCustomer);
				}
			}
		},
		
		cancelStock : function(){
			dsCriteriaByCustomer.deleteRecord();
			setDefaultValue();
		},
		//14. 导出
		dsTableExports: function(e){
			var fileName = '库存明细.csv', data = dsGoodsDetail.exportCsv(true, true);
			//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
		    //filesaver(blob, fileName);
		    ENI.exports(data, fileName);
		},
	};

	/**
	 * 按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSearchByGoods', evt:'click', func:events.queryStockByGoods, actionCode: 'query'},
		{selector: '#btnCancelByGoods', evt:'click', func:events.cancelByGoods, actionCode: 'query'},
		{selector: '#btnQueryStock', evt:'click', func:events.queryStock, actionCode: 'query'},
		{selector: '#btnCancleStock', evt:'click', func:events.cancelStock, actionCode: 'query'},
		{selector: '#btnExports', evt:'click', func:events.dsTableExports, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('w_stockinfo', actions);
	
	/*一、按库位查询Start*/
	/**
	 * infi 添加的打开商品明细窗口
	 * 20150525
	 * 
	 */
	// 库存查询弹出框
	var dialogWarehouseGoods = Clui.createDialog({
		title: '库存详情',
		contentId: 'dialogGoods',
		width: '90%',
        height: 650,
        buttons: []
	});
	/**
	 * 库位货物明细
	 */
	window.showGoodsWindow = function(warehouseCode){
		dsGoodsByWarehouse.query({'warehouseCode': warehouseCode}).done(function(result){
			if(result && result.extraInfo){
				dsGoodsByWarehouse.dataList(result.extraInfo.goods);
				dsDataWarehouse.dataList(result.extraInfo.warehouseInfos);
				if(result.extraInfo.warehouseInfos.length > 0 && result.extraInfo.goods.length > 0){
					//最大占有率100%
					var maxRate = result.extraInfo.warehouseInfos[0].occupancyRate > 100 ? 100 : result.extraInfo.warehouseInfos[0].occupancyRate;
					//最大空闲率
					var maxInRate = result.extraInfo.warehouseInfos[0].inOccupancyRate > 0 ? result.extraInfo.warehouseInfos[0].inOccupancyRate : 0;
					//1. 饼状图
					createGoodsChart(maxRate, maxInRate);
					//2. 货物明细
					showExtColumnsByWarehouseCode(result.extraInfo.goods[0].goodsTypeId);
					dialogWarehouseGoods.show();	
				}
			}
		})
	}
	
	/**
	 * 显示货物扩展列，列名
	 * 
	 * @param orderId 订单ID
	 * @param goodTypeId 货物类型ID
	 */
	function showExtColumnsByWarehouseCode(goodsTypeId){
		
		//1.修改表格中的扩展列
		var goodsTypeObj;
		var isFoundRoute = dsGoodsType.find('[goodsTypeId] == "'+ goodsTypeId +'"');
		if(isFoundRoute){
			goodsTypeObj = dsGoodsType.getRecord();
		}
		
		for(var i=1; i<=10;i++){
			var key = 'ext'+i
			if(goodsTypeObj[key]){
				dsGoodsByWarehouse.getField(key).label(goodsTypeObj[key]).visible(true);
			}else{
				dsGoodsByWarehouse.getField(key).visible(false);
			}
		}
		jslet('#goodsByWarehouseCodeDiv').renderAll();//刷新表格 
	}
	
	/**
	 * 创建库位占有率饼状图
	 * @param occupancyRate 库位占有率
	 * @param inOccupancyRate 库位空闲率
	 */
	function createGoodsChart(occupancyRate, inOccupancyRate){
		var chart = new Highcharts.Chart({
			 chart: {
		            renderTo: 'goodsChart',
					type: 'bar',
		            height: 250,
		            width: 450,
		            type: 'line'
		        },
		        title: {
		            text: null
		        },
		        
		        plotOptions: {
		        	pie: {
						allowPointSelect: true,
						cursor: 'pointer',
						dataLabels: {
							enabled: true,
							format: '<b>{point.name}</b>: {point.percentage:.1f} %',
							style: {
								color: (Highcharts.theme && Highcharts.theme.contrastTextColor) || 'black'
							}
						}
					}
		        },
		        exporting:{
	                enabled:false //用来设置是否显示‘打印’,'导出'等功能按钮，不设置时默认为显示 
	              },
		        credits : {
	                enabled:false//不显示highCharts版权信息
	              },
		        series: [{
							type: 'pie',
							name: '比例',
							data: [
								{
									name: '占有率',
									y: occupancyRate,
									sliced: true,
									selected: true,
									color: '#FF6720'
								},
								{
									name: '剩余',
									y: inOccupancyRate,
									color: '#A8DB41'
								}
							]
						}]
		});
	}
	
	//查看货物条码
	var goodsNosDialog = Clui.createDialog({
		title: '',
		contentId: 'goodsNosDialog',
		width: 280,
        height: 300,
        buttons:[]
	});
	window.showGoodsNos = function(){
		goodsNosDialog.show();
	}
	/*按库位查询End*/
	
	
	/*二、按货主查询Start*/
	//浏览货物图片
	var goodsImgDialog = Clui.createDialog({
		title: '图片浏览',
		contentId: 'goodsImgDialog',
		width: 400,
        height: 400,
        buttons:[]
	});
	window.showGoodsImg = function(){
		goodsImgDialog.show();
	}
	
	
	
	
	//查询货物明细数据
	var goodsDialog = Clui.createDialog({
		title: '库存明细',
		contentId: 'goodsDialog',
		width: '80%',
        height: 400,
        buttons:[]
	});
	
	/**
	 * 查询货物明细（点击表格中的数字来链接）
	 * 
	 * @obj 查询条件对象
	 */
	window.showGoodsDetail = function(stateStr){
		var state,
			ngMark,
			stateAll;
		switch(stateStr){
			case 'ARRIVE': state = 1; break;
			case 'AVAILABLE': state = 3; break;
			case 'UNQUALIFIED': ngMark = 2; break;
			case 'WAIT_DOWN': state = 4; break;
			case 'WAIT_OUT': state = 5; break;
			case 'stateAll': stateAll = 'stateAll'; break;
		}
		window.setTimeout(function(){
			var stockDetailObj = dsStockDetailCount.getRecord();
			dsGoodsDetail.query({'state': state, 'ngMark': ngMark, 'barCode': stockDetailObj.barCode, 'customerId': stockDetailObj.customerId, 'stockinTime': criteriaTime, 'stateAll': stateAll}).done(function(result){
				if(result && result.extraInfo){
					dsGoodsDetail.dataList(result.extraInfo.goodsDetail);
					dsGoodsType.dataList(result.extraInfo.goodsTypes);
					
					//默认选中第一个货物类型
					if(result.extraInfo.goodsTypes && result.extraInfo.goodsTypes.length > 0
							&& result.extraInfo.goodsDetail && result.extraInfo.goodsDetail.length > 0){
						window.showExtColumns(result.extraInfo.goodsDetail[0].goodsTypeId);
					}
				}
				goodsDialog.show();
				
			})
		},1)
	}
	/**
	 * 显示货物扩展列，列名
	 * 
	 * @param orderId 订单ID
	 * @param goodTypeId 货物类型ID
	 */
	window.showExtColumns = function(goodsTypeId){
		
		//1.修改表格中的扩展列
		var goodsTypeObj;
		var isFoundRoute = dsGoodsType.find('[goodsTypeId] == "'+ goodsTypeId +'"');
		if(isFoundRoute){
			goodsTypeObj = dsGoodsType.getRecord();
		}
		
		for(var i=1; i<=10;i++){
			var key = 'ext'+i
			if(goodsTypeObj[key]){
				dsGoodsDetail.getField(key).label(goodsTypeObj[key]).visible(true);
			}else{
				dsGoodsDetail.getField(key).visible(false);
			}
		}
		jslet('#goodsDetaildiv').renderAll();//刷新表格 
	}
	
	//显示库位号
	var warehousesDialog = Clui.createDialog({
		title: '库位明细',
		contentId: 'warehousesDialog',
		width: 280,
        height: 300,
        buttons:[]
	});
	window.showWarehouses = function(warehouseCodes){
		$('#warehouseCodesDiv').text(warehouseCodes);
		warehousesDialog.show();
	}
	/*按货主查询End*/
	
	
	/**
	 * 设置查询条件的默认值
	 */
	function setDefaultValue(){
		//设置默认时间为当天00：00:00；
		var stockInTimeStart = new Date();
		stockInTimeStart.setHours(0);
		stockInTimeStart.setMinutes(0);
		stockInTimeStart.setSeconds(0);
		dsCriteriaByCustomer.setFieldValue('stockinTime', stockInTimeStart, 0);
		//设置默认时间为当天23：59:59；
		var stockInTimeEnd = new Date();
		stockInTimeEnd.setHours(23);
		stockInTimeEnd.setMinutes(59);
		stockInTimeEnd.setSeconds(59);
		dsCriteriaByCustomer.setFieldValue('stockinTime', stockInTimeEnd, 1);
	}
	/**
	 * 客户按编码及名称搜索.TODO.还没有Reviewer
	 * 
	 * @param lkds 客户数据集
	 * @param inputValue 输入的字符
	 */
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerCode && 
					data[i].customerCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'customerCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerName && 
					data[i].customerName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'customerName';
		}
	};
	
	/**
	 * 货物按编码及名称搜索.TODO.还没有Reviewer
	 * 
	 * @param lkds 货物名称数据集
	 * @param inputValue 输入的字符
	 */
	window.doGetGoodsFilterField = function(lkds, inputValue) {
        var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].barCode && 
					data[i].barCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'barCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].goodsName && 
					data[i].goodsName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'goodsName';
		}
	};
	
	Utils.autoPageSize(160);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
	
});