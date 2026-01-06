/**
 * Title: WMS 入库订单查询js Author: arvin.yang Date: 2015-05-13
 */
define(function(require){
	// 引入所需要的第三方包
	var jslet = require("jslet-ui"),
		$ = require("$"), 
		Utils = require("common").utils,
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./stockinorderquery-ds"),
		StockinorderDataSet = require("./stockinorder-ds"),
		Cache = require("bizcommon").bizcache;// 引入缓存包;
	
	var user = Utils.getUser();
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	
	// 取得各个数据集
	var dsQueryStockInOrder = DataSet.dsQueryStockInOrder,
	 	dsQueryCriteria	= DataSet.dsQueryCriteria,
		dsStockInOrderDetail = StockinorderDataSet.dsStockInOrderDetail,
		dsStockInOrder = StockinorderDataSet.dsStockInOrder;
	
	// 取得各个数据集
	var dsGoodsList = StockinorderDataSet.dsGoodsList, // 商品信息（按类别）
		dsStockInOrder = StockinorderDataSet.dsStockInOrder,// 订单主表数据
		dsGoodsDetail = StockinorderDataSet.dsGoodsDetail, // 展开视图商品明细的dataSet
		dsStockInOrderList = StockinorderDataSet.dsStockInOrderList; // 入库订单的提交时的清单
	
	// 入库订单查询url
	dsQueryStockInOrder.queryUrl("/cl-wms/stockinorder/findstockinorderslist.do");
	
	// 入库订单修改提交数据到数据库url
	dsStockInOrderList.recordClass('com.chenlai.cloud.wms.stockin.order.entity.StockInOrderGoods');
	dsStockInOrder.recordClass('com.chenlai.cloud.wms.stockin.order.entity.StockInOrder');
	dsStockInOrder.submitUrl('/cl-wms/order/save.do');
	
	dsGoodsList.queryUrl('/cl-wms/goods/findgoodslist/byorder/query.do');
	
	//缓存数据，作为过滤条件
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;
	
	// infi.wang 20150615 添加
	var GoodsDetail = require('goodsdetail');
	var goodsDetail = new GoodsDetail({root: "#goodsDetailWin", queryUrl: '/cl-wms/stockinorder/goods/detail/find.do', isShowGoods: false});
	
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
	window.doGetSalesFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].staffCode && 
					data[i].staffCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'staffCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].staffName && 
					data[i].staffName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'staffName';
		}
	};
	
	// 商品明细 infi.wang 20150615添加
	function showGoodsDetailWin(){
		var orderId = dsQueryStockInOrder.getFieldValue('orderId');
		dialogInOrderDetailWindow.show();
		var objdata = goodsDetail.queryGoodsDetail(orderId, function(result){
			if(!result || result.extraInfo.orderGoods.length < 1){
				Clui.show('没有货物明细数据');
			}
		});
	}
	
	// 委托客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.dsCustomer.dataList(data);
			DataSet.dsCustomer.fixedFilter('([tenantId]=="' + tenantId + '" && [branchCode]=="' + branchCode + '" )');
			DataSet.dsCustomer.filtered(true);
			
			StockinorderDataSet.dsCustomer.dataList(data);
			StockinorderDataSet.dsCustomer.fixedFilter('([tenantId]=="' + tenantId + '" && [branchCode]=="' + branchCode + '" )');
			StockinorderDataSet.dsCustomer.filtered(true);
			// 业务员客户数据集
			Cache.queryData('pub_staff').done(function(data){
				if(data){
					StockinorderDataSet.dsSales.dataList(data);
					//对业务员进行过滤，条件为tenantId，branchCode ，state != 0(即不能为离职的员工)
					StockinorderDataSet.dsSales.fixedFilter('([tenantId]=="' + tenantId + '" && [branchCode]=="' + branchCode + '" && [state] != 0)');
					StockinorderDataSet.dsSales.filtered(true);
				}
			});
		}
	});
	
	// 货物类型数据集
	Cache.queryData('w_pub_goodstype').done(function(data){
		if(data){
			StockinorderDataSet.goodstypeDs.dataList(data);
		}
	});
	
	// 包装类型数据集
	Cache.queryData('w_pub_packagetype').done(function(data){
		if(data){
			StockinorderDataSet.packageTypeDs.dataList(data);
		}
	});
	//用户信息
	Cache.queryData('pub_user').done(function(data){
		if(data){
			StockinorderDataSet.dsUser.dataList(data);
		}
	});
	
	
	function setTime(){
		// 设置默认时间为当天00：00:00；
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		dsQueryCriteria.setFieldValue('orderDate', etd, 0);
		// 设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsQueryCriteria.setFieldValue('orderDate', eta, 1);
	}
	setTime();
	// 设置默认时间为当天00：00:00；
	var orderDate = new Date();
	var arrivingTime = new Date();
	dsStockInOrder.setFieldValue('orderDate', orderDate, 0);
	dsStockInOrder.setFieldValue('arrivingTime', arrivingTime, 0);
	// 订单查询页面的详情和修改操作定义
	DataSet.queryShowPage = function(action){
		// 获取参数
		var orderId = dsQueryStockInOrder.getFieldValue('orderId');
		var state = dsQueryStockInOrder.getFieldValue('state'); 
		if(action == 1){
			dialogInOrderDetailWindow.show();
			dsStockInOrderDetail.queryUrl('/cl-wms/stockinorder/detail/byorderid/find.do');
			dsStockInOrderDetail.query({"orderId": orderId});
		}else if(action != 1 && state == 1){
			dialogInOrderUpdateWindow.show();
			dsStockInOrder.dataList(null);
			// 修改传递数据到修改页面
			var orderId = dsQueryStockInOrder.getFieldValue('orderId');
			var orderCode = dsQueryStockInOrder.getFieldValue('orderCode');
			var customerId = dsQueryStockInOrder.getFieldValue('customerId');
			var customerName = dsQueryStockInOrder.getFieldValue('customerName');
			var orderDate = dsQueryStockInOrder.getFieldValue('orderDate');
			var pickUpAddress = dsQueryStockInOrder.getFieldValue('pickUpAddress');
			var sales = dsQueryStockInOrder.getFieldValue('sales');
			var arrivingTime = dsQueryStockInOrder.getFieldValue('arrivingTime');
			var contactor = dsQueryStockInOrder.getFieldValue('contactor');
			var contactTel = dsQueryStockInOrder.getFieldValue('contactTel');
			var remark = dsQueryStockInOrder.getFieldValue('remark');
			
			dsStockInOrder.setFieldValue("orderId",orderId);
			dsStockInOrder.setFieldValue("orderCode",orderCode);
			dsStockInOrder.setFieldValue("customerId",customerId);
			dsStockInOrder.setFieldValue("customerName",customerName);
			dsStockInOrder.setFieldValue("orderDate",orderDate);
			dsStockInOrder.setFieldValue("pickUpAddress",pickUpAddress);
			dsStockInOrder.setFieldValue("sales",sales);
			dsStockInOrder.setFieldValue("arrivingTime",arrivingTime);
			dsStockInOrder.setFieldValue("contactor",contactor);
			dsStockInOrder.setFieldValue("contactTel",contactTel);
			dsStockInOrder.setFieldValue("remark",remark);
			dsStockInOrder.getField("customerId").readOnly(true);
			dsStockInOrder.getField("orderCode").readOnly(true);
		}
	};
	
	// 操作
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var detail = document.createElement("a");
			detail.innerHTML = '详细';
			detail.href = 'javascript:void(0);';
			detail.onclick=function(){
				window.setTimeout(function(){
					showGoodsDetailWin()
				}, 1);
			}
			var update = document.createElement("a");
			update.innerHTML = '修改';
			update.href = 'javascript:void(0);';
			update.onclick=function(){
            	window.setTimeout(function(){DataSet.queryShowPage();}, 1);
            }
            var empty = document.createElement("span");
            empty.innerHTML = ' ';
            var emptys = document.createElement("span");
            emptys.innerHTML = ' ';
            oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            otd.appendChild(oDiv);
            oDiv.appendChild(detail);
            oDiv.appendChild(empty);
            oDiv.appendChild(update);
            oDiv.appendChild(emptys);
		},
		// 改记录为差异记录时，改变操作列里面的样式。
		refreshCell: function(cellPanel, colCfg, recNo){
			var state = dsQueryStockInOrder.getFieldValue('state');
			if(state != 1){
				$(cellPanel.firstChild).find("a:last").attr('id','fnDisable');
			}else{
				$(cellPanel.firstChild).find("a:last").attr('id',null);
			}
		}
	};
	
	// 带有特殊列表格，如编辑图标等
	queryStockInOrderDBTable = { type: "DBTable", dataset: "dsQueryStockInOrder", onlySpecifiedCol: true,hasSelectCol:true,
		columns: [
			{cellRender: commandCellRender,width:80,label:'操作'},
			{ field: "orderId" },
			{ field: "orderCode" },
			{ field: "customerId" },
			{ field: "customerName" }, 
			{ field: "totalQuantity" },
			{ field: "totalVolume" }, 
			{ field: "state" },
			{ field: "orderDate" },
			{ field: "contactor" },
			{ field: "contactTel" },
			{ field: "arrivingTime" },
			{ field: "pickUpAddress"},
			{ field: "remark"}
		]
	};
	//dialog弹出窗口定义
	
	// 基础资料商品
	var dialogGoodsListWindow = Clui.createDialog({
		title: '商品资料',
		contentId: 'dialogGoodsList',
		width: '80%',
        height: 300,
        buttons:[]
	});
	
	// 订单修改窗口
	var dialogInOrderUpdateWindow = Clui.createDialog({
		title: '订单修改',
		contentId: 'dialogInOrderUpdate',
		width: '90%',
        height: 560,
        buttons:[],
        cancel : function(){
        	stockInOrderDataList = [];
        }
	});
	
	
	// 订单详情窗口
	var dialogInOrderDetailWindow = Clui.createDialog({
		title: '订单详情',
		contentId: 'dialogInOrderDetail',
		width: '80%',
        height: 530,
        buttons:[]
	});
	// 订单录入数据清单弹出框（提交到数据库的订单清单信息）
	var dialogInOrderDataListWindow = Clui.createDialog({
		title: '订单录入数据清单',
		contentId: 'dialogInOrderDataList',
		width: '90%',
        height: 640,
        buttons:[],
        cancel : function(){
        	events.goodsClose();
        }
	});
	// 订单录入数据清单弹出框（提交到数据库的订单清单信息）
	var dialogApplySuccessWindow = Clui.createDialog({
		title: '信息提示',
		contentId: 'dialogApplySuccess',
		width: 450,
        height: 200,
        buttons:[],
		cancel : function(){
	   	 	events.applySuccessDialogClose();
	   }
	});
	// 事件
	function queryStockInOrderList(){
		var queryRecord = dsQueryCriteria.getRecord() ? dsQueryCriteria.getRecord() : {};
		dsQueryStockInOrder.query(queryRecord).done(function(data){
		});
	}
	
	// 事件组
	var events = {
		// 入库订单查询（查询页面的右上角的查询按钮）
		doQuery : function(){
			var queryRecord = dsQueryCriteria.getRecord() ? dsQueryCriteria.getRecord() : {};
			var orderCode = queryRecord.orderCode;
			if( !queryRecord.hasOwnProperty('orderCode') || orderCode == null ) {
				dsQueryStockInOrder.query(queryRecord).done(function(data){
				});;
			}else{
				dsQueryStockInOrder.query({"orderCode":orderCode}).done(function(data){
				});;
			}
			
		},
		// 入库订单查询页面的清除查询条件
		doReset : function(){
			dsQueryCriteria.dataList(null);
			setTime();
			dsQueryStockInOrder.dataList(null);
		},
		// 修改展开对话框关闭
		goodsDetailClose : function(){
			dialogGoodsListWindow.close();
		},
		// 订单保存
		doSaveStockInOrder : function(){
			if(!dsStockInOrder.confirm()){
				return;
			}
			// 1、准备头部 主表数据
			var aggradedValues = dsGoodsList.aggradedValues();
			var totalQuantity = aggradedValues.totalQuantity.sum;
			if(totalQuantity <= 0) {
				Clui.alert("订单数量为0，请重新输入！");
				return;
			}
			var stockInOrderData = dsStockInOrder.dataList();
			var customerName = DataSet.dsCustomer.lookup('customerId',stockInOrderData[0].customerId,'customerName');
			$("#labCustomerName").text(customerName);
			var arrivingTime = moment(stockInOrderData[0].arrivingTime).format("YYYY-MM-DD HH:mm:ss");
			$("#labArrivingTime").text(arrivingTime);
			$("#labSumQuantity").text(totalQuantity);
			
			var contactTel = stockInOrderData[0].contactTel;
			var pickUpAddress = stockInOrderData[0].pickUpAddress;
			
			var telAndAddress = '';
			if(pickUpAddress != null){
				telAndAddress += pickUpAddress;
			}
			if(contactTel != null && telAndAddress != '') {
				telAndAddress += '/'+ contactTel;
			}else if(contactTel != null){
				telAndAddress += contactTel;
			}
			$("#labContactTel").text(telAndAddress);
			
			//$("#labContactTel").text(stockInOrderData[0].contactTel);
			//$("#labPickUpAddress").text(stockInOrderData[0].pickUpAddress);
			$("#labRemark").text(stockInOrderData[0].remark);
			// 1、准备表格数据
			var destination = [];
			Utils.clone(destination, stockInOrderDataList);
			dsStockInOrderList.dataList(destination);
			// 自动生成类别按钮
			var data = dsStockInOrderList.dataList();
			var param = '';
			$("#goodsClassId").empty();
			$.each(data, function(i, obj){ 
				if(i == 0) {
					param = obj.goodsTypeId;
				}
				var goodsTypeId = obj.goodsTypeId;
				var goodsTypeName = obj.goodsTypeName;
				var barCode = obj.barCode;
				if($("#"+goodsTypeId).length <= 0 && obj.quantity > 0 ){
					$("#goodsClassId").append('<li class="btn-tabs-item" ><a id="'+goodsTypeId+'" onclick="detailByClass(this, \''+goodsTypeId+'\')">' + goodsTypeName + '</a><li class="spliter"></li>');
				}
			});
			var obj = $("#"+param);
			detailByClass(obj,param);
			jslet("#stockInOrderListId").renderAll();  // 刷新表格
			dialogInOrderDataListWindow.show();
		},
		// 商品类别展开，填写商品具体数量后保存处理。
		goodsConfirm : function(){
			var goodsData = dsGoodsDetail.dataList();
			
			$.each(goodsData, function(i, goods){
				var flag = false;
				for(var n = stockInOrderDataList.length - 1; n >= 0; n--){
					var goodsIdOld = stockInOrderDataList[n].goodsId;
					var goodsId = goods.goodsId;
					if(goodsIdOld == goodsId){
						stockInOrderDataList.splice(n,1);
						if(goods.quantity && goods.quantity > 0){
							stockInOrderDataList.push(goods);
						}
						flag = true;
					}
				}
				if(!flag && goods.quantity && goods.quantity > 0) {
					stockInOrderDataList.push(goods);
				}
			});
			var aggradedValues = dsGoodsDetail.aggradedValues();
			var sum = aggradedValues.quantity.sum;
			dsGoodsList.setFieldValue('totalQuantity',sum);
			dialogGoodsListWindow.close();
		},
		// 定位
		inorderDetailLocal : function(){
			var goodsName = StockinorderDataSet.dsStockInOrderLocal.getFieldValue("goodsName");
			var barCode = StockinorderDataSet.dsStockInOrderLocal.getFieldValue("barCode");
			var str = '';
			if(goodsName != null && goodsName != '') {
				str += 'like([goodsName], "%' + goodsName + '%")';
			}
			if(barCode != null && barCode != '') {
				if(str == '') {
					str += 'like([barCode], "%' + barCode + '%")';
				}else{
					str += ' && like([barCode], "%' + barCode + '%")';
				}
			}
			if(str == ''){
				StockinorderDataSet.dsGoodsList.filtered(false);
			}else{
				StockinorderDataSet.dsGoodsList.fixedFilter(str);
				StockinorderDataSet.dsGoodsList.filtered(true);
			}
		},
		//取消修改的数据，对修改页面的数据进行还原。
		doStockInOrderListClose : function(){
			//dialogInOrderUpdateWindow.close();
			var orderId = dsQueryStockInOrder.getFieldValue('orderId');
			var orderCode = dsQueryStockInOrder.getFieldValue('orderCode');
			var customerId = dsQueryStockInOrder.getFieldValue('customerId');
			var customerName = dsQueryStockInOrder.getFieldValue('customerName');
			var orderDate = dsQueryStockInOrder.getFieldValue('orderDate');
			var pickUpAddress = dsQueryStockInOrder.getFieldValue('pickUpAddress');
			var sales = dsQueryStockInOrder.getFieldValue('sales');
			var arrivingTime = dsQueryStockInOrder.getFieldValue('arrivingTime');
			var contactor = dsQueryStockInOrder.getFieldValue('contactor');
			var contactTel = dsQueryStockInOrder.getFieldValue('contactTel');
			var remark = dsQueryStockInOrder.getFieldValue('remark');
			
			dsStockInOrder.setFieldValue("orderId",orderId);
			dsStockInOrder.setFieldValue("orderCode",orderCode);
			dsStockInOrder.setFieldValue("customerId",customerId);
			dsStockInOrder.setFieldValue("customerName",customerName);
			dsStockInOrder.setFieldValue("orderDate",orderDate);
			dsStockInOrder.setFieldValue("pickUpAddress",pickUpAddress);
			dsStockInOrder.setFieldValue("sales",sales);
			dsStockInOrder.setFieldValue("arrivingTime",arrivingTime);
			dsStockInOrder.setFieldValue("contactor",contactor);
			dsStockInOrder.setFieldValue("contactTel",contactTel);
			dsStockInOrder.setFieldValue("remark",remark);
			dsStockInOrder.getField("customerId").readOnly(true);
			dsStockInOrder.getField("orderCode").readOnly(true);
		},
		
		//入库订单修改提交到数据库
		stockInOrderApply : function(){
			
			//计算总数量和总体积
			var dataList = dsStockInOrderList.dataList();
			var totalVolume = 0;
			var totalQuantity = 0;
			for(var i = 0,iLength = dataList.length; i < iLength ;i++){
				var temp = dataList[i];
				var length = StockinorderDataSet.packageTypeDs.lookup('packageTypeId',temp.packageTypeId,'length');
				var width = StockinorderDataSet.packageTypeDs.lookup('packageTypeId',temp.packageTypeId,'width');
				var height = StockinorderDataSet.packageTypeDs.lookup('packageTypeId',temp.packageTypeId,'height');
				totalVolume += length*width*height*temp.quantity;
				totalQuantity += temp.quantity;
			}
			totalVolume = totalVolume/1000000;
			dsStockInOrder.setFieldValue('totalVolume',totalVolume.toFixed(2));
			dsStockInOrder.setFieldValue('totalQuantity',totalQuantity);
			
			dsStockInOrder.submit().done(function(data){
			   if(!data) { 
			        return;
			    }
				$("#stockInOrderStatusId").text(data.extraInfo.message);
				if(data.extraInfo.status == 1){
					$("#stockInOrderCode").text(data.main[0].orderCode);
				}else{
					$("#stockInOrderCode").text("无");
				}
				dialogApplySuccessWindow.show();
				dialogInOrderDataListWindow.close();
			});
		},
		//入库订单提交成功后的提示对话框上的确认按钮
		applySuccessDialogClose : function(){
			dialogApplySuccessWindow.close();
			dialogInOrderDataListWindow.close();
			dsGoodsList.dataList(null);
			dsGoodsDetail.dataList(null);
			dsStockInOrder.dataList(null);
			stockInOrderDataList= [];
			dsStockInOrder.setFieldValue('orderDate', orderDate, 0);
			dsStockInOrder.setFieldValue('arrivingTime', arrivingTime, 0);
			dialogInOrderUpdateWindow.close();
			events.doQuery();
		},
		goodsClose : function(){
			dialogInOrderDataListWindow.close();
			//同步数据
			stockInOrderDataList = StockinorderDataSet.dsStockInOrderList.dataList();
			//取得该货主下的所有货号
			//遍历所有货号，查询明细
			var goodsListData = StockinorderDataSet.dsGoodsList.dataList();
			for(var i = 0 ,length = goodsListData.length; i < length ; i++) {
				var barCode = goodsListData[i].barCode;
				StockinorderDataSet.dsGoodsDetail.dataList(stockInOrderDataList);
				//根据barCode过滤
				StockinorderDataSet.dsGoodsDetail.fixedFilter('([barCode]=="' + barCode + '")');
				StockinorderDataSet.dsGoodsDetail.filtered(true);
				var aggradedValues = StockinorderDataSet.dsGoodsDetail.aggradedValues();
				var sum = aggradedValues.quantity.sum;
				goodsListData[i].totalQuantity = sum;
			}
			StockinorderDataSet.dsGoodsList.dataList(goodsListData);
			jslet("#stockinorderGoodsList-update").renderAll();
		},
		
		//修改功能中订单打印
		updatePrintInOrder : function(){
			var orderId = dsStockInOrder.getFieldValue('orderId');
			var customerId = dsStockInOrder.getFieldValue('customerId');
			if(orderId == null || customerId == null){
				return;
			}
			Utils.ajax({
				url : '/cl-wms/stockinorder/print/data/find.do',
				type : 'post',	
				async : false,
				data : {
					"customerId" : customerId,
					"orderIds" : orderId
				},
				success : function(data){ //上传成功回调函数
					var temp = data.main;
					var customerName = DataSet.dsCustomer.lookup('customerId',temp[0].customerId,'customerName');
					//var operatorName = DataSet.dsUser.lookup('userId',temp[0].operatorId,'userName');
					var staffId = StockinorderDataSet.dsUser.lookup('userId',temp[0].operatorId,'staffId');
					var operatorName = StockinorderDataSet.dsSales.lookup('staffId',staffId,'staffName');
					var tenantName  = user.tenantName;
					var dtl = [];
					Utils.clone(dtl, data.main);
		            for(var k = dtl.length - 1; k >= 0; k--){
		                var value = dtl[k];
		                dtl[k].customerId = customerName;
		                	   
		                dtl[k].operatorId = operatorName;
		                
		                dtl[k].tenantId = tenantName;
		                for(var p in value){
		                    if(value.hasOwnProperty(p)){
		                        var low = p.toLowerCase();
		                        if(!value[low]){
		                            value[low] = value[p];
		                            delete value[p];
		                        }
		                    }
		                }
		            }
		            BizCommonUtils.printReport({'w_view_stockinorder': dtl},tenantId,'入库订单打印');
				}
			});
		},
		//订单批量打印
		printInOrder : function(){
			var dataList = dsQueryStockInOrder.selectedRecords();
			if(!dataList || dataList.length == 0){
				Clui.show('请选中订单，再打印');
				return;
			}
			var orderIds = [];
			var count = dataList.length;
			for(var i = 0; i < count; i++){
				if(!orderIds[dataList[i].orderId]){
					orderIds.push(dataList[i].orderId);
				}
			}
			if(!orderIds || orderIds.length == 0){
				return;
			}
			
			Utils.ajax({
				url : '/cl-wms/stockinorder/print/data/find.do',
				type : 'post',	
				async : false,
				data : {
					"orderIds" : orderIds.join(',')
				},
				success : function(data){
					var temp = data.main;
					var customerName = DataSet.dsCustomer.lookup('customerId',temp[0].customerId,'customerName');
					//var operatorName = StockinorderDataSet.dsUser.lookup('userId',temp[0].operatorId,'userName');
					var staffId = StockinorderDataSet.dsUser.lookup('userId',temp[0].operatorId,'staffId');
					var operatorName = StockinorderDataSet.dsSales.lookup('staffId',staffId,'staffName');
					
					var tenantName  = user.tenantName;
					var dtl = [];
					Utils.clone(dtl, data.main);
		            for(var k = dtl.length - 1; k >= 0; k--){
		                var value = dtl[k];
		                dtl[k].customerId = customerName;
		                dtl[k].operatorId = operatorName;
		                dtl[k].tenantId = tenantName;
		                
		                for(var p in value){
		                    if(value.hasOwnProperty(p)){
		                        var low = p.toLowerCase();
		                        if(!value[low]){
		                            value[low] = value[p];
		                            delete value[p];
		                        }
		                    }
		                }
		            }
		            BizCommonUtils.printReport({'w_view_stockinorder': dtl},tenantId,'入库订单打印');
				}
			});
		},
		printInOrderBarCode : function(){
			//打印条码
			var orderCode = dsStockInOrder.getFieldValue('orderCode');
			var goods = dsStockInOrder.getField('goods').getValue();
			var total = 0;
			for (var i=0; i < goods.length; i++)
			{
				total += goods[i].quantity;
			}
			var customerId = dsStockInOrder.getFieldValue('customerId');
			var customerName = DataSet.dsCustomer.lookup('customerId',customerId,'customerShortName');
			var dataList = [];
			for(var j = 0, len = total; j < len; j++){
				var m = j+1, temp = {};
				temp.barCode = orderCode + Utils.formatNumber(m,'00000');
				temp.orderCode = orderCode;
				temp.customerName = customerName;
				dataList.push(temp);
			 }
			BizCommonUtils.printVoucher(dataList, 3);
		}
	}

	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.doQuery, actionCode: ''},//query
		{selector: '#btnReset', evt:'click', func:events.doReset, actionCode: 'edit'},
		{selector: '#btnEditPageOrderDetailLocal', evt:'click', func:events.inorderDetailLocal, actionCode: 'query'},
		{selector: '#btnEditPageGoodsConfirm', evt:'click', func:events.goodsConfirm, actionCode: 'edit'},
		{selector: '#btnEditPageGoodsDetailClose', evt:'click', func:events.goodsDetailClose, actionCode: 'edit'},
		{selector: '#btnEditPageSave', evt:'click', func:events.doSaveStockInOrder, actionCode: 'edit'},
		{selector: '#btnEditPageReset', evt:'click', func:events.doStockInOrderListClose, actionCode: 'edit'},
		{selector: '#btnEditStockInOrderApply', evt:'click', func:events.stockInOrderApply, actionCode: 'edit'},
		{selector: '#btnOK', evt:'click', func:events.applySuccessDialogClose, actionCode: 'edit'},
		{selector: '#btnPrintInOrder', evt:'click', func:events.printInOrder, actionCode: ''},//query
		{selector: '#btnUpatePrintInOrder', evt:'click', func:events.updatePrintInOrder, actionCode: 'query'},
		{selector: '#btnPrintBarcode', evt:'click', func:events.printInOrderBarCode, actionCode: 'query'},
		{selector: '#btnClose', evt:'click', func:events.goodsClose, actionCode: 'edit'}
	];
	BizCommonUtils.createAction("w_in_order_query", actions);

	// 入库订单提交前的清单页面的类别触发事件函数
	window.detailByClass = function(obj,param){
		obj = $(obj);
	    $('.btn-tabs-item').removeClass('active');
	    obj.parent().addClass('active');
		dsStockInOrderList.confirm();
		dsStockInOrderList.fixedFilter('[goodsTypeId] == "'+param+'"');
		dsStockInOrderList.filtered(true);
		var data = dsStockInOrderList.filteredDataList();
		var regExp = new RegExp('ext');
		var fields = dsStockInOrderList.getFields();
		for(var i = 0 , iLength = fields.length; i < iLength; i++) {
			var name = fields[i].name();
			if(name.match(regExp) && name.length  <= 5){
				fields[i].visible(false);
          	}
		}
		$.each(data, function(i, obj){
			for(var prop in obj){   
				if(prop.match(regExp) && prop.length  <= 5){
					var field =dsStockInOrderList.getField(prop);
        		   // var flag =  prop.charAt(prop.length -1);
        		    var flag = prop.substr(3);
        		    var cloumn = "extprop"+flag;
        		    var label = obj[cloumn];
        		    if(label != null && label != undefined && label != ''){
	        		    field.label(label);
	        		    field.visible(true);
        		    }
	          	}
			}
		});
		jslet("#stockInOrderListId").renderAll();  //刷新表格
	}
	
	// 需要提交的数据封装
	var stockInOrderDataList = [];
	
	// 修改订单清单页面删除处理
	StockinorderDataSet.deleteRow = function(goodsId){
		var isFound = StockinorderDataSet.dsStockInOrderList.find('[goodsId] == "'+ goodsId +'"');
		if(isFound){
			//DataSet.dsStockInOrderList.deleteRecord();
			var data = StockinorderDataSet.dsStockInOrderList.dataList();
			for(var n = 0,nLength = data.length ; n < nLength; n++){
				var goodsIdOld = data[n].goodsId;
				if(goodsIdOld == goodsId){
					data.splice(n,1);
					break;
				}
			}
			StockinorderDataSet.dsStockInOrderList.dataList(data);
			jslet("#stockInOrderListId").renderAll();  //刷新表格
		}
	}
	
	// 动态封装 入库订单主页数据表格展开功能所显示的表格的动态货物属性
	StockinorderDataSet.showPage = function(barCode ,confirmState){
		var customerId = dsStockInOrder.getFieldValue("customerId");
		var goods = [];
		var datalist = dsGoodsList.dataList();
		$.each(datalist, function(i, o){
			if(o.barCode == barCode){
				goods = o.goods;
				if(o.totalQuantity == 0){
					for(var a = 0, alength = goods.length; a < alength; a++){
						goods[a].quantity = 0;
					}
				}
	        }
		});

		//取得上次输入的数量
		var dsStockInOrderListData = dsStockInOrderList.dataList();
		if(dsStockInOrderListData != null){
			var mLength = dsStockInOrderListData.length;
			for(var n = 0 ,nLength = goods.length ; n < nLength ; n++){
				var flag = false;
				var oldGoodsId = goods[n].goodsId;
				for(var m = 0 ; m < mLength; m++){
					if(dsStockInOrderListData[m].goodsId == oldGoodsId){
						goods[n].quantity = dsStockInOrderListData[m].quantity;
						flag = true;
						break;
					}
				}
				if(!flag) {
					goods[n].quantity = 0;
				}
			}
		}
		
		var regExp = new RegExp('ext');
		var fields = dsGoodsDetail.getFields();
		for(var i = 0 , iLength = fields.length; i < iLength; i++) {
			var name = fields[i].name();
			if(name.match(regExp) && name.length  <= 5){
				fields[i].visible(false);
          	}
		}
	
		$.each(goods, function(i, obj){
			for(var prop in obj){   
				if(prop.match(regExp) && prop.length  <= 5){
					var field =dsGoodsDetail.getField(prop);
        		    //var flag =  prop.charAt(prop.length -1);
        		    var flag = prop.substr(3);
        		    var cloumn = "extprop"+flag;
        		    var label = obj[cloumn];
        		    if(label != null && label != undefined && label != ''){
	        		    field.label(label);
	        		    field.visible(true);
        		    }
	          	}
			}
		});
		dsGoodsDetail.filtered(false);
		dsGoodsDetail.dataList(goods);
		jslet("#goodsDetailId").renderAll();  // 刷新表格
		dialogGoodsListWindow.show();
	};
	
	// 根据货号和货物名称定为功能的js逻辑
	StockinorderDataSet.dsStockInOrderLocal.onFieldChange(function(fieldName, fieldValue) {
		events.inorderDetailLocal();
	});
	
	StockinorderDataSet.dsStockInOrderList.datasetListener(function(evtType) {
		var data = StockinorderDataSet.dsStockInOrderList.dataList();
		var sum = 0;
		for(var i = 0; i < data.length; i++) {
			sum += data[i].quantity;
		}
		$("#labSumQuantity").text(sum);
	});
	
	
	/**
	 * 修改 dsStockInOrder的货主字段赋值时会触发（即选择货主），
	 * 选择货主，查询货主下的所有商品信息，并且按照货号分类展示在入库订单主页下面的数据表格
	 */
	StockinorderDataSet.dsStockInOrder.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'customerId'){
			var orderId = dsQueryStockInOrder.getFieldValue('orderId'); //入库订单号
			var customerId = StockinorderDataSet.dsStockInOrder.getFieldValue("customerId"); //货主Id
			// 根据货主id和订单id 查询该货主该订单的下单数以及该货主下的所有货号信息
			StockinorderDataSet.dsGoodsList.query({"customerId":customerId,"orderId":orderId}).done(function(data){
				var goods = [];
				var datalist = data.main;
				$.each(datalist, function(i, o){
					goodsData = o.goods;
					$.each(goodsData, function(i, goods){
						var flag = false;
						for(var n = 0; n < stockInOrderDataList.length; n++){
							var goodsIdOld = stockInOrderDataList[n].goodsId;
							var goodsId = goods.goodsId;
							if(goodsIdOld == goodsId){
								stockInOrderDataList.splice(n,1);
								if(goods.quantity > 0){
									stockInOrderDataList.push(goods);
								}
								flag = true;
							}
						}
						if(!flag) {
							if(goods.quantity > 0){
								stockInOrderDataList.push(goods);
							}
						}
					});
				});
			});
		}
		if(fieldName == 'orderDate'){
			var orderDate = StockinorderDataSet.dsStockInOrder.getFieldValue("orderDate");
			var arrivingTime = StockinorderDataSet.dsStockInOrder.getFieldValue("arrivingTime");
			if(orderDate != null && arrivingTime != null){
				if((arrivingTime - orderDate ) < 0 ) {
					Clui.show('预到时间不能小于订单时间！');
					StockinorderDataSet.dsStockInOrder.focusEditControl('orderDate');
					setTimeout(function(){
						StockinorderDataSet.dsStockInOrder.setFieldValue("orderDate",null);
					},2000);
				}
			}
		}
		if(fieldName == 'arrivingTime'){
			var orderDate = StockinorderDataSet.dsStockInOrder.getFieldValue("orderDate");
			var arrivingTime = StockinorderDataSet.dsStockInOrder.getFieldValue("arrivingTime");
			if(orderDate != null && arrivingTime != null){
				if((arrivingTime - orderDate ) < 0 ) {
					Clui.show('预到时间不能小于订单时间！');
					StockinorderDataSet.dsStockInOrder.focusEditControl('arrivingTime');
					setTimeout(function(){
						StockinorderDataSet.dsStockInOrder.setFieldValue("arrivingTime",null);
					},2000);
				}
			}
		}
	});
	
	
	//图片预览
	StockinorderDataSet.previewImage = function(flag){
		if(flag == 0) {
			previewImageDialog.show();
		} else {
			orderListPreviewImageDialog.show();
		}
	}
	//货物列表中图片预览
	var previewImageDialog = Clui.createDialog({
		title: '图片预览',
		contentId: 'previewImage',
		width: 400,
        height: 400,
        buttons:[],
	});
	//订单的提交清单中图片预览
	var orderListPreviewImageDialog = Clui.createDialog({
		title: '图片预览',
		contentId: 'orderListPreviewImage',
		width: 400,
        height: 400,
        buttons:[],
	});
	// 展示jslet控件效果
	Utils.autoPageSize(100);
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
});