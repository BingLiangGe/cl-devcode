/**
 * Title: 出库订单查询
 * Author: Lance.Lin
 * Date: 2015-05-12
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		PickingList = require('./pickinglist'),
		moment = require('moment'),
		DataSet = require('./stockoutorderfind-ds'),
		StockOutOrderDataSet = require("./stockoutorder-ds"),
        Cache = require("bizcommon").bizcache;
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	
	// 取得各个数据集
	var dsQueryStockOutOrder = DataSet.dsQueryStockOutOrder,
		dsCustomer = DataSet.dsCustomer,
		dsCriteria  = DataSet.dsCriteria;
	// 取得各个数据集
	var dsGoodsList = StockOutOrderDataSet.dsGoodsList, // 商品信息（按类别）
		dsStockOutOrder = StockOutOrderDataSet.dsStockOutOrder,// 订单主表数据
		dsGoodsDetail = StockOutOrderDataSet.dsGoodsDetail, // 展开视图商品明细的dataSet
		dsStockOutOrderList = StockOutOrderDataSet.dsStockOutOrderList; // 入库订单的提交时的清单
	
	// 出库订单信息数据集
	dsQueryStockOutOrder.queryUrl('/cl-wms/stockoutorder/query.do');
	//dsQueryStockOutOrder.recordClass('com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder');
	//查找定的
	
	dsStockOutOrderList.recordClass('com.chenlai.cloud.wms.goods.entity.OrderGoods');
	dsStockOutOrder.recordClass('com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder');
	dsStockOutOrder.submitUrl('/cl-wms/stockoutorder/update.do');
	
	dsGoodsList.queryUrl('/cl-wms/goods/findstockgoodslist/byorder/query.do');
	//dsGoodsDetail.queryUrl('/cl-wms/goods/findstockgoodsdetaillist.do');
	
	var GoodsDetail = require('goodsdetail');
	var goodsDetail = new GoodsDetail({root: "#goodsDetailWin", queryUrl: '/cl-wms/stockoutorder/querydetail/find.do', isShowGoods: true});
	
	function showGoodsDetailWin(){
		var orderId = dsQueryStockOutOrder.getFieldValue('orderId');
		dialogOutOrderDetailWindow.show();
		var objdata = goodsDetail.queryGoodsDetail(orderId, function(result){
			if(!result || result.extraInfo.orderGoods.length < 1){
				Clui.show('没有货物明细数据');
			}
		});
	}
	window.doGetReceiverFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].receiverCode && 
					data[i].receiverCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'receiverCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].receiverName && 
					data[i].receiverName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'receiverName';
		}
	};
	// 从本地缓存中读取数据
	var branchCode = user.branchCode;
	
	//委托客户与收货客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			StockOutOrderDataSet.dsCustomer.dataList(data);
			DataSet.dsCustomer.dataList(data);
			PickingList.customerDs.dataList(data);
		}
	});
	
	Cache.queryData('pub_customerreceiver').done(function(data){
		if(data){
			StockOutOrderDataSet.dsReceiver.dataList(data);
			DataSet.dsReceiver.dataList(data);
		}
	});
	
	//货物类型数据集
	Cache.queryData('w_pub_goodstype').done(function(data){
		if(data){
			StockOutOrderDataSet.goodstypeDs.dataList(data);
		}
	});
	
	//包装类型数据集
	Cache.queryData('w_pub_packagetype').done(function(data){
		if(data){
			StockOutOrderDataSet.packageTypeDs.dataList(data);
		}
	});
	
	//出库订单提交前的清单页面的类别触发事件函数
	window.detailByClass = function(param){
		dsStockOutOrderList.confirm();
		dsStockOutOrderList.fixedFilter('[barCode] == "'+param+'"');
		dsStockOutOrderList.filtered(true);
	}
	
	/**
	 * 弹出出库订单明细与修改页面
	 */
	DataSet.queryShowPage = function(action){
		//获取点击的当前行的出车编号
		var customerId = DataSet.dsQueryStockOutOrder.getFieldValue('customerId');
		var orderCode = DataSet.dsQueryStockOutOrder.getFieldValue('orderCode');
		var receiverName = DataSet.dsQueryStockOutOrder.getFieldValue('receiverName');
		var orderId = DataSet.dsQueryStockOutOrder.getFieldValue('orderId');
		var state = DataSet.dsQueryStockOutOrder.getFieldValue('state');
		// 明细页面
		if(action == 1) {
			
			DataSet.orderGoodsDs.queryUrl('/cl-wms/stockoutorder/queryorderdetail.do');
			DataSet.orderGoodsDs.query({"orderId": orderId,"customerId":customerId});
		} 
	};
	
	//操作
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var detail = document.createElement("a");
			detail.innerHTML = '明细';
			detail.href = 'javascript:void(0);';
			detail.onclick=function(){
				//window.setTimeout(function(){DataSet.queryShowPage(1);}, 1);
				window.setTimeout(function(){showGoodsDetailWin()}, 1);
			}
            oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            otd.appendChild(oDiv);
            oDiv.appendChild(detail);
		},
		//当订单状态为2:已确认,3:已出库,4:已发货'时使a标签变成不可用
		refreshCell: function(cellPanel, colCfg, recNo){
		
		}
	};
	
	
	// 带有特殊列表格，如编辑图标等
    childFldCfg = { type: "DBTable", dataset: "dsQueryStockOutOrder",hasSeqCol:true, hasSelectCol:false,onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: commandCellRender,width:80,label:'操作'},{ field: "orderId" },
    		          { field: "orderCode" },{ field: "customerId" },{field: "customerName"},{ field: "receiverName" }, 
    		          { field: "contactor" },{ field: "contactorPhone" }, { field: "totalQuantity" }, 
    		          { field: "totalVolume" },{ field: "state" }, { field: "sendAddress" },
    		          { field: "orderDate" },{field: "receiveTime"},{field: "remark"}]
    };
	
	//需要提交的数据封装
	var stockOutOrderDataList = [];
	
	/**
	 * 事件组
	 */
	var events = {
		//订单查询
		queryStockoutOrder : function() {
			if(dsCriteria.getFieldValue('orderCode') != null){
				dsQueryStockOutOrder.query(dsCriteria.getRecord());
			}else {
				etd = dsCriteria.getFieldValue('orderDate',0).getTime();
				eta = dsCriteria.getFieldValue('orderDate',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('订单时间查询跨度不能超过一个月！');
					return false;
				}else{
					dsQueryStockOutOrder.query(dsCriteria);
				}
			}
		},
	
		//订单保存，打开清单对话框
		doSaveStockOutOrder : function(){
			if(!dsStockOutOrder.confirm()){
				return;
			}
			//1、准备头部 主表数据
			var aggradedValues = dsGoodsList.aggradedValues();
			var totalQuantity = aggradedValues.totalQuantity.sum;
			if(totalQuantity <= 0) {
				Clui.alert("订单数量为0，请重新输入！");
				return;
			}
			var stockOutOrderData = dsStockOutOrder.dataList();
			$("#labCustomerName").text(stockOutOrderData[0].customerName);
			$("#labReceiverName").text(stockOutOrderData[0].receiverName);
			var receiveTime = moment(stockOutOrderData[0].receiveTime).format("YYYY-MM-DD HH:mm:ss");
			//$("#labReceiveTime").text(stockOutOrderData[0].receiveTime);
			$("#labReceiveTime").text(receiveTime);
			$("#labSumQuantity").text(totalQuantity);
			$("#labContactTel").text(stockOutOrderData[0].contactorPhone);
			$("#labPickUpAddress").text(stockOutOrderData[0].sendAddress);
			$("#labRemark").text(stockOutOrderData[0].remark);
			//1、准备表格数据
			dsStockOutOrderList.dataList(stockOutOrderDataList);
			//自动生成类别按钮
			var data = dsStockOutOrderList.dataList();
			var param = '';
			$("#goodsClassId").empty();
			$.each(data, function(i, obj){ 
				if(i == 0) {
					param = obj.barCode;
				}
				var goodsClassName = obj.goodsName;
				var barCode = obj.barCode;
				if($("#"+barCode).length <= 0 && obj.quantity > 0 ){
					$("#goodsClassId").append('<button class="btn btn-default" id="'+barCode+'" onClick="detailByClass(\''+barCode+'\')"><i class="fa fa-search"></i> '+goodsClassName+'</button>');
				}
			});
			detailByClass(param);
			//动态表格
			var regExp = new RegExp('ext');
			var index = 20;
			$.each(stockOutOrderDataList, function(i, obj){
				for(var prop in obj){   
					if(prop.match(regExp) && prop.length  <= 5){
						var field =dsStockOutOrderList.getField(prop);
						if(field == null) {
			        		  var flag =  prop.charAt(prop.length -1);
			        		  var cloumn = "extprop"+flag;
			        		  var value = obj[cloumn];
			        		  var fldObj = jslet.data.createField({"name": prop, "type":'S', "visible":true,"label": value, "readOnly" : true , "displayOrder" : index});
			        		  dsStockOutOrderList.addField(fldObj);
						}
		          	}
				}
				index++;
			});
			jslet("#stockOutOrderListId").renderAll();  //刷新表格
			dialogOutOrderDataListWindow.show();
		},
		//商品类别展开，填写商品具体数量后保存处理。
		goodsConfirm : function(){
			var goodsData = dsGoodsDetail.dataList();
			if(!dsGoodsDetail.confirm()){
				return false;
			}
			$.each(goodsData, function(i, goods){
				var flag = false;
				for(var n = 0; n < stockOutOrderDataList.length; n++){
					var goodsIdOld = stockOutOrderDataList[n].goodsId;
					var goodsId = goods.goodsId;
					if(goodsIdOld == goodsId){
						stockOutOrderDataList.splice(n,1);
						if(goods.quantity > 0){
							stockOutOrderDataList.push(goods);
						}
						flag = true;
					}
				}
				if(!flag) {
					if(goods.quantity > 0){
						stockOutOrderDataList.push(goods);
					}
				}
			});
			var aggradedValues = dsGoodsDetail.aggradedValues();
			var sum = aggradedValues.quantity.sum;
			dsGoodsList.setFieldValue('totalQuantity',sum);
			dialogGoodsListWindow.close();
		},
		//定位
		outOrderDetailLocal : function(){
			Clui.show("定位");
		},
		//入库订单提交到数据
		stockOutOrderApply : function(){
			//在清单中修改数量有误 则不让提交保存入库
			if(!dsStockOutOrderList.confirm()){
				return false;
			}
			dsStockOutOrder.submit().done(function(data){
				if(!data) { 
    		        return;
    		    }
				$("#stockOutOrderStatusId").text(data.extraInfo.status);
				$("#stockOutOrderCode").text(data.main[0].orderCode);
				dialogApplySuccessWindow.show();
				dialogOutOrderDataListWindow.close();
			});
		},
		//入库订单提交成功后的提示对话框上的确认按钮
		applySuccessDialogClose : function(){
			dialogApplySuccessWindow.close();
			dialogOutOrderDataListWindow.close();
			dsGoodsList.dataList(null);
			dsGoodsDetail.dataList(null);
			dsStockInOrder.dataList(null);
			stockOutOrderDataList= [];
			dsStockOutOrder.setFieldValue('orderDate', etd, 0);
			dialogOutOrderUpdateWindow.close();
		},
		//入库订单主页的取消按钮
		doReset : function() {
			DataSet.dsGoodsList.dataList(null);
			DataSet.dsStockOutOrder.dataList(null);
			dsStockOutOrder.setFieldValue('orderDate', etd, 0);
			stockOutOrderDataList = [];   //入库清单数据清0
		},
		goodsDetailClose : function(){
			dialogGoodsListWindow.close();
		},
		//生产拣货作业单
		showPickList: function(){
			var orderId = dsQueryStockOutOrder.getFieldValue("orderId");
			if(!orderId){
				Clui.alert("请选择出库订单！",null,"error");
				return;
			}
			//拣货单生成后回调方法
			var finishBack = function(data){
				$("#pick_code").text(data.main[0].pickListCodes);
				dsQueryStockOutOrder.query(dsCriteria.getRecord()).done(function(){
					if(orderId){
						dsQueryStockOutOrder.find('[orderId] == "'+ orderId +'"')
					}
				});
			}
			PickingList.builderList(orderId,finishBack);
		},
		// 导出出货单（拣货单）
		dsPickListExports: function(e){
			PickingList.exports();
		},
		//取消拣货作业单
		cancelPick :function(){
			var orderId = dsQueryStockOutOrder.getFieldValue("orderId");
			var state = dsQueryStockOutOrder.getFieldValue("state");
			if(!orderId){
				Clui.alert("请选择出库订单！",null,"error");
				return;
			}
			//判断订单是否已拣货，如果未拣货不能取消
			if(state != 3){
				Clui.alert("非拣货中的订单不能取消。",null,"error");
				return;
			}
			
			Clui.confirm("请确认是否取消拣货作业单？",function(){
				 Utils.ajax({
					url: "/cl-wms/picklist/cancel.do",
	    			data: {"orderId":orderId},
	    			successHandler:function(data){
	    				Clui.alert("拣货作业单取消成功",null,"success");
	    				dsQueryStockOutOrder.query(dsCriteria.getRecord()).done(function(){
	    					if(orderId){
	    						dsQueryStockOutOrder.find('[orderId] == "'+ orderId +'"')
	    					}
	    				});
	    			}
				})
			 })
		},
		/**
		 * 打印拣货清单
		 */
		printPick : function(){
			PickingList.print();
		}
	}
	
	/**
	 * 按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryStockoutOrder, actionCode: 'query'},
		{selector: '#btnCancle', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
		{selector: '#outOrderDetailLocal', evt:'click', func:events.outOrderDetailLocal, actionCode: 'query'},
		{selector: '#btnGoodsConfirm', evt:'click', func:events.goodsConfirm, actionCode: 'edit'},
		{selector: '#btnStockOutOrderApply', evt:'click', func:events.stockOutOrderApply, actionCode: 'query'},
		{selector: '#btnOK', evt:'click', func:events.applySuccessDialogClose, actionCode: 'query'},
		{selector: '#btnGoodsDetailClose', evt:'click', func:events.goodsDetailClose, actionCode: 'query'},
		{selector: '#btnSave', evt:'click', func:events.doSaveStockOutOrder, actionCode: 'edit'},
		{selector: '#btnPickList', evt:'click', func:events.showPickList, actionCode: 'edit'},
		{selector: '#btnPickListExport', evt:'click', func:events.dsPickListExports, actionCode: 'edit'},
		{selector: '#btnCancelPick', evt:'click', func:events.cancelPick, actionCode: 'query'},
		{selector: '#btnPickListPrint', evt:'click', func:events.printPick, actionCode: 'query'}
	];
	BizCommonUtils.createAction('w_stockoutorderlist', actions);
	
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('orderDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	//设置默认时间为当天00：00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsCriteria.setFieldValue('orderDate', etd, 0);
	//设置默认时间为当天23：59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsCriteria.setFieldValue('orderDate', eta, 1);
	
//*******************************************************************************************************************************************************	
	// 基础资料商品
	var dialogGoodsListWindow = Clui.createDialog({
		title: '商品资料',
		contentId: 'dialogGoodsList',
		width: '80%',
        height: 400,
        buttons:[]
	});
	var	dialogOutOrderDetailWindow = Clui.createDialog({
		title : '订单详情',
		//contentId : 'dialogContent',
		contentId : 'dialogOutOrderDetail',
		width: '80%',
        height: '530',
		buttons:[]
	});
	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '出库订单明细',
		contentId : 'dialogContent',
		width: '80%',
        height: '450',
		buttons:[]
	});
	
	// 订单修改窗口
	var dialogOutOrderUpdateWindow = Clui.createDialog({
		title: '订单修改',
		contentId: 'dialogOutOrderUpdate',
		width: '90%',
        height: 600,
        buttons:[]
	});
	// 订单录入数据清单弹出框（提交到数据库的订单清单信息）
	var dialogOutOrderDataListWindow = Clui.createDialog({
		title: '订单录入数据清单',
		contentId: 'dialogOutOrderDataList',
		width: '80%',
        height: 570,
        buttons:[]
	});
	// 订单录入数据清单弹出框（提交到数据库的订单清单信息）
	var dialogApplySuccessWindow = Clui.createDialog({
		title: '信息提示',
		contentId: 'dialogApplySuccess',
		width: 450,
        height: 200,
        buttons:[]
	});
	//入库订单提交前的清单页面的类别触发事件函数
	window.orderDetailByClass = function(param){
		 dsStockOutOrderList.confirm();
		 if(param != undefined){
			 dsStockOutOrderList.fixedFilter('[barCode] == "'+param+'"');
			 dsStockOutOrderList.filtered(true);
		 }
	}
	var  orderDetailDataCashe = [];
	
	
//*******************************************************************************************************************************************************	

	
    var skipTextareaChange = false;
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "orderCode") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   };
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "orderDate" && fieldValue != null) {
    	   window.setTimeout(function(){
    		   etd = dsCriteria.getFieldValue('orderDate',0).getTime();
        	   eta = dsCriteria.getFieldValue('orderDate',1).getTime();
        	   if((eta - etd)/(1000*60*60*24) > 31){
    				Clui.show('订单时间查询跨度不能超过一个月！');
    				return false;
    			}
    	   }, 300);
   	   }
    });
	
	// 动态封装 入库订单主页数据表格展开功能所显示的表格的动态货物属性
	StockOutOrderDataSet.showPage = function(barCode ,confirmState){
		var customerId = dsStockOutOrder.getFieldValue("customerId");
		var goods = [];
		var datalist = dsGoodsList.dataList();
		$.each(datalist, function(i, o){
			if(o.barCode == barCode){
				goods = o.goods;
	        }
		});
		var regExp = new RegExp('ext');
		$.each(goods, function(i, obj){
			for(var prop in obj){   
				if(prop.match(regExp) && prop.length  <= 5){
					var field =dsGoodsDetail.getField(prop);
					if(field == null) {
		        		  var flag =  prop.charAt(prop.length -1);
		        		  var cloumn = "extprop"+flag;
		        		  var value = obj[cloumn];
		        		  var fldObj = jslet.data.createField({"name": prop, "type":'S', "visible":true,"label": value, "readOnly" : true});
		        		  dsGoodsDetail.addField(fldObj);
					}
	          	}
			}
		});
		dsGoodsDetail.dataList(goods);
		jslet("#goodsDetailId").renderAll();  // 刷新表格
		dialogGoodsListWindow.show();
		
	};
	
	// 根据货号和货物名称定为功能的js逻辑
	StockOutOrderDataSet.dsStockOutOrderLocal.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'barCode'){
			var cacheData =[];
			dsGoodsList.selectAll(false);
			var barCode = dsGoodsList.getFieldValue("barCode");
			var data = dsGoodsList.dataList();
			$.each(data, function(key, value){
				if(value.barCode == fieldValue){
					cacheData.push(value);
				}
			});
			$.each(cacheData, function(key, value){
				if(dsGoodsList.findByField('barCode', value.barCode)){
					dsGoodsList.editRecord();
				}
			});
		}
		if(fieldName == 'goodsName'){
			var cacheData =[];
			dsGoodsList.selectAll(false);
			var barCode = dsGoodsList.getFieldValue("goodsName");
			var data = dsGoodsList.dataList();
			$.each(data, function(key, value){
				if(value.goodsName == fieldValue){
					cacheData.push(value);
				}
			});
			$.each(cacheData, function(key, value){
				if(dsGoodsList.findByField('goodsName', value.goodsName)){
					dsGoodsList.editRecord();
				}
			});
		}
	});
	// 选择货主，查询货主下的所有商品信息，并且按照货号分类展示在入库订单主页下面的数据表格
	StockOutOrderDataSet.dsStockOutOrder.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'customerId'){
			var orderId = dsQueryStockOutOrder.getFieldValue('orderId');
			var customerId = StockOutOrderDataSet.dsStockOutOrder.getFieldValue("customerId");
			StockOutOrderDataSet.dsGoodsList.query({"customerId":customerId,"orderId":orderId}).done(function(data){
				var goods = [];
				var datalist = data.main;
				$.each(datalist, function(i, o){
					goodsData = o.goods;
					$.each(goodsData, function(i, goods){
						var flag = false;
						for(var n = 0; n < stockOutOrderDataList.length; n++){
							var goodsIdOld = stockOutOrderDataList[n].goodsId;
							var goodsId = goods.goodsId;
							if(goodsIdOld == goodsId){
								stockOutOrderDataList.splice(n,1);
								if(goods.quantity > 0){
									stockOutOrderDataList.push(goods);
								}
								flag = true;
							}
						}
						if(!flag) {
							if(goods.quantity > 0){
								stockOutOrderDataList.push(goods);
							}
						}
					});
				});
			});
		}
	});
    
    //适应全屏
	Utils.autoPageSize(100);
    
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
	/////////////////////////////////////////////////////////////////////////////////////////////
	//获取焦点
	dsCriteria.focusEditControl('orderCode');
	
	
	var fldObj = jslet.data.createStringField('multiStates', 10);
    fldObj.label('Name');
    fldObj.visible(true);
    dsCriteria.addField(fldObj);
    dsCriteria.setFieldValue("multiStates","2,3");//设置查找订单状态2-确认, 3-拣货中
	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	// 目的地按编码及名称搜索
	window.doGetDestinationFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};
	// 客户按编码及名称搜索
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
});
