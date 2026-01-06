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
		moment = require('moment'),
		DataSet = require('./stockoutorderfind-ds'),
		StockOutOrderDataSet = require("./stockoutorder-ds"),
        Cache = require("bizcommon").bizcache;
       // Filesystem = require('common').filesystem;//引入缓存包;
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

	
	dsStockOutOrderList.recordClass('com.chenlai.cloud.wms.goods.entity.OrderGoods');
	dsStockOutOrder.recordClass('com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder');
	dsStockOutOrder.submitUrl('/cl-wms/stockoutorder/update.do');
	
	dsGoodsList.queryUrl('/cl-wms/goods/findstockgoodslist/byorder/query.do');
	
	//缓存数据，作为过滤条件
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;
	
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
	
	// infi.wang 20150615 添加
	var GoodsDetail = require('goodsdetail');
	var goodsDetail = new GoodsDetail({root: "#goodsDetailWin", queryUrl: '/cl-wms/stockoutorder/querydetail/find.do', isShowGoods: false});
	
	// 商品明细 infi.wang 20150615添加
	function showGoodsDetailWin(){
		var orderId = dsQueryStockOutOrder.getFieldValue('orderId');
		dialogOutOrderDetailWindow.show();
		var objdata = goodsDetail.queryGoodsDetail(orderId, function(result){
			if(!result || result.extraInfo.orderGoods.length < 1){
				Clui.show('没有货物明细数据');
			}
		});
	}
	
	
	
	//委托客户与收货客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			StockOutOrderDataSet.dsCustomer.dataList(data);
			StockOutOrderDataSet.dsCustomer.fixedFilter('([tenantId]=="' + tenantId + '" && [branchCode]=="' + branchCode + '" )');
			StockOutOrderDataSet.dsCustomer.filtered(true);
			
			DataSet.dsCustomer.dataList(data);
			DataSet.dsCustomer.fixedFilter('([tenantId]=="' + tenantId + '" && [branchCode]=="' + branchCode + '" )');
			DataSet.dsCustomer.filtered(true);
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
	//用户信息
	Cache.queryData('pub_user').done(function(data){
		if(data){
			StockOutOrderDataSet.dsUser.dataList(data);
		}
	});
	
	
	//員工数据集
	Cache.queryData('pub_staff').done(function(data){
		if(data){
			StockOutOrderDataSet.dsSales.dataList(data);
		}
	});
	//出库订单提交前的清单页面的类别触发事件函数
	window.detailByClass = function(obj,param){
		obj = $(obj);
	    $('.btn-tabs-item').removeClass('active');
	    obj.parent().addClass('active');
	    
		dsStockOutOrderList.confirm();
		dsStockOutOrderList.fixedFilter('[goodsTypeId] == "'+param+'"');
		dsStockOutOrderList.filtered(true);
		
		var data = dsStockOutOrderList.filteredDataList();
		var regExp = new RegExp('ext');
		var fields = dsStockOutOrderList.getFields();
		for(var i = 0 , iLength = fields.length; i < iLength; i++) {
			var name = fields[i].name();
			if(name.match(regExp) && name.length  <= 5){
				fields[i].visible(false);
          	}
		}
		$.each(data, function(i, obj){
			for(var prop in obj){   
				if(prop.match(regExp) && prop.length  <= 5){
					var field =dsStockOutOrderList.getField(prop);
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
		jslet("#stockOutOrderListId").renderAll();  //刷新表格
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
			//查询商品明细
			DataSet.orderGoodsDs.queryUrl('/cl-wms/stockoutorder/queryorderdetail.do');
			DataSet.orderGoodsDs.query({"orderId": orderId,"customerId":customerId});
		} else if(state == 0 || state == 1){
			dialogOutOrderUpdateWindow.show();
			dsStockOutOrder.dataList(null);
			// 修改传递数据到修改页面
			var orderId = dsQueryStockOutOrder.getFieldValue('orderId');
			var orderCode = dsQueryStockOutOrder.getFieldValue('orderCode');
			var customerId = dsQueryStockOutOrder.getFieldValue('customerId');
			var customerName = dsQueryStockOutOrder.getFieldValue('customerName');
			var receiverId = dsQueryStockOutOrder.getFieldValue('receiverId');
			var receiverName = dsQueryStockOutOrder.getFieldValue('receiverName');
			var orderDate = dsQueryStockOutOrder.getFieldValue('orderDate');
			var contactor = dsQueryStockOutOrder.getFieldValue('contactor');
			var contactorPhone = dsQueryStockOutOrder.getFieldValue('contactorPhone');
			var sendAddress = dsQueryStockOutOrder.getFieldValue('sendAddress');
			var receiveTime = dsQueryStockOutOrder.getFieldValue('receiveTime');
			var remark = dsQueryStockOutOrder.getFieldValue('remark');
			
			if(customerId){
				StockOutOrderDataSet.dsReceiver.fixedFilter('[customerId] == "'+customerId+'"');
				StockOutOrderDataSet.dsReceiver.filtered(true);
			}
			dsStockOutOrder.setFieldValue("orderId",orderId);
			dsStockOutOrder.setFieldValue("orderCode",orderCode);
			dsStockOutOrder.setFieldValue("customerId",customerId);
			dsStockOutOrder.setFieldValue("customerName",customerName);
			dsStockOutOrder.setFieldValue("receiverId",receiverId);
			dsStockOutOrder.setFieldValue("receiverName",receiverName);
			dsStockOutOrder.setFieldValue("orderDate",orderDate);
			dsStockOutOrder.setFieldValue("sendAddress",sendAddress);
			dsStockOutOrder.setFieldValue("receiveTime",receiveTime);
			
			dsStockOutOrder.setFieldValue("contactor",contactor);
			dsStockOutOrder.setFieldValue("contactorPhone",contactorPhone);
			dsStockOutOrder.setFieldValue("remark",remark);
			dsStockOutOrder.getField("customerId").readOnly(true);
			dsStockOutOrder.getField("orderCode").readOnly(true);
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
			var update = document.createElement("a");
			update.innerHTML = '修改';
			update.href = 'javascript:void(0);';
			update.onclick=function(){
            	window.setTimeout(function(){DataSet.queryShowPage();}, 1);
            }
            var empty = document.createElement("span");
            empty.innerHTML = ' ';
            oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            otd.appendChild(oDiv);
            oDiv.appendChild(detail);
            oDiv.appendChild(empty);
            oDiv.appendChild(update);
		},
		//当订单状态为2:已确认,3:已出库,4:已发货'时使a标签变成不可用
		refreshCell: function(cellPanel, colCfg, recNo){
			var state = DataSet.dsQueryStockOutOrder.getFieldValue('state');
			if(state != 1){
				$(cellPanel.firstChild).find('a:last').attr('id','fnDisable');
			}else{
				$(cellPanel.firstChild).find('a:last').attr('id',null);
			}
		}
	};
	
	
	// 带有特殊列表格，如编辑图标等
    childFldCfg = { type: "DBTable", dataset: "dsQueryStockOutOrder",hasSeqCol:true, hasSelectCol:true,onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: commandCellRender,width:80,label:'操作'},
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
			var customerName = DataSet.dsCustomer.lookup('customerId',stockOutOrderData[0].customerId,'customerName');
			$("#labCustomerName").text(customerName);
			$("#labReceiverName").text(stockOutOrderData[0].receiverName);
			var receiveTime = moment(stockOutOrderData[0].receiveTime).format("YYYY-MM-DD HH:mm:ss");
			$("#labReceiveTime").text(receiveTime);
			$("#labSumQuantity").text(totalQuantity);
			
			var contactTel = stockOutOrderData[0].contactorPhone;
			var pickUpAddress = stockOutOrderData[0].sendAddress;
			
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
			
			//$("#labContactTel").text(stockOutOrderData[0].contactorPhone);
			//$("#labPickUpAddress").text(stockOutOrderData[0].sendAddress);
			$("#labRemark").text(stockOutOrderData[0].remark);
			//1、准备表格数据
			var destination = [];
			Utils.clone(destination, stockOutOrderDataList);
			dsStockOutOrderList.dataList(destination);
			//自动生成类别按钮
			var data = dsStockOutOrderList.dataList();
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
			//Clui.show("定位");
			var goodsName = StockOutOrderDataSet.dsStockOutOrderLocal.getFieldValue("goodsName");
			var barCode = StockOutOrderDataSet.dsStockOutOrderLocal.getFieldValue("barCode");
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
			StockOutOrderDataSet.dsGoodsList.fixedFilter(str);
			StockOutOrderDataSet.dsGoodsList.filtered(true);
		},
		//入库订单提交到数据
		stockOutOrderApply : function(){
			//在清单中修改数量有误 则不让提交保存入库
			if(!dsStockOutOrderList.confirm()){
				return false;
			}
			//计算总数量和总体积
			var dataList = dsStockOutOrderList.dataList();
			var totalVolume = 0;
			var totalQuantity = 0;
			for(var i = 0,iLength = dataList.length; i < iLength ;i++){
				var temp = dataList[i];
				var length = StockOutOrderDataSet.packageTypeDs.lookup('packageTypeId',temp.packageTypeId,'length');
				var width = StockOutOrderDataSet.packageTypeDs.lookup('packageTypeId',temp.packageTypeId,'width');
				var height = StockOutOrderDataSet.packageTypeDs.lookup('packageTypeId',temp.packageTypeId,'height');
				totalVolume += length*width*height*temp.quantity;
				totalQuantity += temp.quantity;
			}
			totalVolume = totalVolume/1000000;
			dsStockOutOrder.setFieldValue('totalVolume',totalVolume.toFixed(2));
			dsStockOutOrder.setFieldValue('totalQuantity',totalQuantity);
			
			dsStockOutOrder.submit().done(function(data){
				if(!data) { 
    		        return;
    		    }
				$("#stockOutOrderStatusId").text(data.extraInfo.message);
				if(data.extraInfo.status == 1){
					$("#stockOutOrderCode").text(data.main[0].orderCode);
				}else{
					$("#stockOutOrderCode").text("无");
				}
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
			dsStockOutOrder.dataList(null);
			stockOutOrderDataList= [];
			var orderDate = new Date();
			var receiveTime = new Date();
			dsStockOutOrder.setFieldValue('orderDate', orderDate, 0);
			dsStockOutOrder.setFieldValue('receiveTime', receiveTime, 0);
			dialogOutOrderUpdateWindow.close();
			events.queryStockoutOrder();
		},
		goodsClose : function(){
			dialogOutOrderDataListWindow.close();
			//数据同步
			stockOutOrderDataList = dsStockOutOrderList.dataList();
			
			//取得该货主下的所有货号
			var goodsListData = StockOutOrderDataSet.dsGoodsList.dataList();
			//遍历该货号集，修正总数量
			for (var i = 0 , length = goodsListData.length ; i < length; i++) {
				var barCode = goodsListData[i].barCode;
				StockOutOrderDataSet.dsGoodsDetail.dataList(stockOutOrderDataList);
				StockOutOrderDataSet.dsGoodsDetail.fixedFilter('([barCode]=="' + barCode + '")');
				StockOutOrderDataSet.dsGoodsDetail.filtered(true);
				var aggradedValues = StockOutOrderDataSet.dsGoodsDetail.aggradedValues();
				var sum = aggradedValues.quantity.sum;
				goodsListData[i].totalQuantity = sum;
			}
			StockOutOrderDataSet.dsGoodsList.dataList(goodsListData);
			jslet("#stockoutorderGoodsList-update").renderAll();
		},
		//清空查询条件
		criteriaCancel : function(){
			dsCriteria.dataList(null);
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
		},
		//出库订单修改页面的取消按钮
		doReset : function() {
			var orderId = dsQueryStockOutOrder.getFieldValue('orderId');
			var orderCode = dsQueryStockOutOrder.getFieldValue('orderCode');
			var customerId = dsQueryStockOutOrder.getFieldValue('customerId');
			var customerName = dsQueryStockOutOrder.getFieldValue('customerName');
			var receiverId = dsQueryStockOutOrder.getFieldValue('receiverId');
			var receiverName = dsQueryStockOutOrder.getFieldValue('receiverName');
			var orderDate = dsQueryStockOutOrder.getFieldValue('orderDate');
			var contactor = dsQueryStockOutOrder.getFieldValue('contactor');
			var contactorPhone = dsQueryStockOutOrder.getFieldValue('contactorPhone');
			var sendAddress = dsQueryStockOutOrder.getFieldValue('sendAddress');
			var receiveTime = dsQueryStockOutOrder.getFieldValue('receiveTime');
			var remark = dsQueryStockOutOrder.getFieldValue('remark');
			
			dsStockOutOrder.setFieldValue("orderId",orderId);
			dsStockOutOrder.setFieldValue("orderCode",orderCode);
			dsStockOutOrder.setFieldValue("customerId",customerId);
			dsStockOutOrder.setFieldValue("customerName",customerName);
			dsStockOutOrder.setFieldValue("receiverId",receiverId);
			dsStockOutOrder.setFieldValue("receiverName",receiverName);
			dsStockOutOrder.setFieldValue("orderDate",orderDate);
			dsStockOutOrder.setFieldValue("sendAddress",sendAddress);
			dsStockOutOrder.setFieldValue("receiveTime",receiveTime);
			
			dsStockOutOrder.setFieldValue("contactor",contactor);
			dsStockOutOrder.setFieldValue("contactorPhone",contactorPhone);
			dsStockOutOrder.setFieldValue("remark",remark);
			dsStockOutOrder.getField("customerId").readOnly(true);
			dsStockOutOrder.getField("orderCode").readOnly(true);
		},
		goodsDetailClose : function(){
			dialogGoodsListWindow.close();
		},
		//修改订单打印
		updatePrintOutOrder : function(){
			var orderId = dsStockOutOrder.getFieldValue('orderId').toString();
			if(orderId == null){
				return;
			}
			Utils.ajax({
				url : '/cl-wms/stockoutorder/print/data/find.do',
				type : 'post',	
				async : false,
				data : {
					"orderIds" : orderId
				},
				
				success : function(data){ //上传成功回调函数
					var temp = data.main;
					var customerName = DataSet.dsCustomer.lookup('customerId',temp[0].customerId,'customerName');
					//var operatorName = DataSet.dsUser.lookup('userId',temp[0].operatorId,'userName');
					var staffId = StockOutOrderDataSet.dsUser.lookup('userId',temp[0].operatorId,'staffId');
					var operatorName = StockOutOrderDataSet.dsSales.lookup('staffId',staffId,'staffName');
					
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
		            BizCommonUtils.printReport({'w_view_stockoutorder': dtl},tenantId,'出库订单打印');
				}
			});
		},
		
		//订单批量打印
		printOutOrder : function(){
			//1. 没有选中数据就跳出打印操作
			var dataList = dsQueryStockOutOrder.selectedRecords();
			if(!dataList && dataList.length == 0){
				Clui.alert('请选择要打印的数据');
				return;
			}
			//2. 获取选择数据的orderid
			var orderIdArray = [];
			var count = dataList.length;
			for(var i = 0; i < count; i++){
				if(dataList[i] && dataList[i].orderId && !orderIdArray[dataList[i].orderId]){
					orderIdArray.push(dataList[i].orderId);
				}
			}
			//3. 如果选中对象的orderid为空就跳出打印操作
			if(!orderIdArray || orderIdArray.length == 0){
				return;
			}
			var orderIdStr;
			
			// 保存客户信息
			Utils.ajax({
				url: '/cl-wms/stockoutorder/print/data/find.do',
				data: {"orderIds" : orderIdArray.join(',')},
				successHandler: function(data) {
					var temp = data.main;
					
			    	var customerName = DataSet.dsCustomer.lookup('customerId',temp[0].customerId,'customerName');
					//var operatorName = StockOutOrderDataSet.dsUser.lookup('userId',temp[0].operatorId,'userName');
					var staffId = StockOutOrderDataSet.dsUser.lookup('userId',temp[0].operatorId,'staffId');
					var operatorName = StockOutOrderDataSet.dsSales.lookup('staffId',staffId,'staffName');
					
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
		            BizCommonUtils.printReport({'w_view_stockoutorder': dtl},tenantId,'出库订单打印');
				}
			})
		}
	}
	
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryStockoutOrder, actionCode: 'query'},
		{selector: '#btnCancle', evt:'click', func:events.criteriaCancel, actionCode: 'edit'},
		{selector: '#outOrderDetailLocal', evt:'click', func:events.outOrderDetailLocal, actionCode: 'query'},
		{selector: '#btnGoodsConfirm', evt:'click', func:events.goodsConfirm, actionCode: 'edit'},
		{selector: '#btnStockOutOrderApply', evt:'click', func:events.stockOutOrderApply, actionCode: 'edit'},
		{selector: '#btnOK', evt:'click', func:events.applySuccessDialogClose, actionCode: 'edit'},
		{selector: '#btnGoodsDetailClose', evt:'click', func:events.goodsDetailClose, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:events.doSaveStockOutOrder, actionCode: 'edit'},
		{selector: '#btnPrintOutOrder', evt:'click', func:events.printOutOrder, actionCode: 'query'},
		{selector: '#btnUpdatePrintOutOrder', evt:'click', func:events.updatePrintOutOrder, actionCode: 'query'},
		{selector: '#btnReset', evt:'click', func:events.doReset, actionCode: 'query'},
		{selector: '#btnClose', evt:'click', func:events.goodsClose, actionCode: 'edit'}
	];
	BizCommonUtils.createAction("w_out_order_query", actions);
	
	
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
	
	// 基础资料商品
	var dialogGoodsListWindow = Clui.createDialog({
		title: '商品资料',
		contentId: 'dialogGoodsList',
		width: '80%',
        height: 400,
        buttons:[]
	});
	//创建弹出窗
	//var dialog = Clui.createDialog({
	var	dialogOutOrderDetailWindow = Clui.createDialog({
		title : '订单详情',
		//contentId : 'dialogContent',
		contentId : 'dialogOutOrderDetail',
		width: '80%',
        height: '530',
		buttons:[]
	});
	
	// 订单修改窗口
	var dialogOutOrderUpdateWindow = Clui.createDialog({
		title: '订单修改',
		contentId: 'dialogOutOrderUpdate',
		width: '95%',
        height: 560,
        buttons:[],
		cancel : function(){
			stockOutOrderDataList = [];
	    }
	});
	// 订单录入数据清单弹出框（提交到数据库的订单清单信息）
	var dialogOutOrderDataListWindow = Clui.createDialog({
		title: '订单录入数据清单',
		contentId: 'dialogOutOrderDataList',
		width: '97%',
        height: 610,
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
	//入库订单提交前的清单页面的类别触发事件函数
	window.orderDetailByClass = function(obj,param){
		 obj = $(obj);
	     $('.btn-tabs-item').removeClass('active');
	     obj.parent().addClass('active');
	     DataSet.orderGoodsDs.confirm();
		 if(param != undefined){
			 DataSet.orderGoodsDs.fixedFilter('[goodsTypeId] == "'+param+'"');
			 DataSet.orderGoodsDs.filtered(true);
		 }
	}
	var  orderDetailDataCashe = [];
	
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
				if(o.totalQuantity == 0){
					for(var a = 0, alength = goods.length; a < alength; a++){
						goods[a].quantity = 0;
					}
				}
	        }
		});
		

		//取得上次输入的数量
		var dsStockOutOrderListData = dsStockOutOrderList.dataList();
		if(dsStockOutOrderListData != null){
			var mLength = dsStockOutOrderListData.length;
			for(var n = 0 ,nLength = goods.length ; n < nLength ; n++){
				var flag = false;
				var oldGoodsId = goods[n].goodsId;
				for(var m = 0 ; m < mLength; m++){
					if(dsStockOutOrderListData[m].goodsId == oldGoodsId){
						goods[n].quantity = dsStockOutOrderListData[m].quantity;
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
		jslet("#outGoodsDetailId").renderAll();  // 刷新表格
		dialogGoodsListWindow.show();
		
	};
	
	// 根据货号和货物名称定为功能的js逻辑
	StockOutOrderDataSet.dsStockOutOrderLocal.onFieldChange(function(fieldName, fieldValue) {
		events.outOrderDetailLocal();
	});
	
	StockOutOrderDataSet.dsStockOutOrderList.datasetListener(function(evtType) {
		var data = StockOutOrderDataSet.dsStockOutOrderList.dataList();
		var sum = 0;
		for(var i = 0; i < data.length; i++) {
			sum += data[i].quantity;
		}
		$("#labSumQuantity").text(sum);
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
		if(fieldName == 'orderDate'){
			var orderDate = StockOutOrderDataSet.dsStockOutOrder.getFieldValue("orderDate");
			var receiveTime = StockOutOrderDataSet.dsStockOutOrder.getFieldValue("receiveTime");
			if(orderDate != null && receiveTime != null){
				if((receiveTime - orderDate ) < 0 ) {
					Clui.show('要求到货时间不能小于订单时间！');
					StockOutOrderDataSet.dsStockOutOrder.focusEditControl('orderDate');
					StockOutOrderDataSet.dsStockOutOrder.setFieldValue('orderDate',null);
					setTimeout(function(){
						StockOutOrderDataSet.dsStockOutOrder.setFieldValue("orderDate",null);
					},2000);
				}
			}
		}
		if(fieldName == 'receiveTime'){
			var orderDate = StockOutOrderDataSet.dsStockOutOrder.getFieldValue("orderDate");
			var receiveTime = StockOutOrderDataSet.dsStockOutOrder.getFieldValue("receiveTime");
			if(orderDate != null && receiveTime != null){
				if((receiveTime - orderDate ) < 0 ) {
					Clui.show('要求到货时间不能小于订单时间！');
					StockOutOrderDataSet.dsStockOutOrder.focusEditControl('receiveTime');
					setTimeout(function(){
						StockOutOrderDataSet.dsStockOutOrder.setFieldValue("receiveTime",null);
					},2000);
				}
			}
		}
	});
	// 修改订单清单页面删除处理
	StockOutOrderDataSet.deleteRow = function(goodsId){
		var isFound = StockOutOrderDataSet.dsStockOutOrderList.find('[goodsId] == "'+ goodsId +'"');
		if(isFound){
			//DataSet.dsStockInOrderList.deleteRecord();
			var data = StockOutOrderDataSet.dsStockOutOrderList.dataList();
			for(var n = 0,nLength = data.length ; n < nLength; n++){
				var goodsIdOld = data[n].goodsId;
				if(goodsIdOld == goodsId){
					data.splice(n,1);
					break;
				}
			}
			StockOutOrderDataSet.dsStockOutOrderList.dataList(data);
			jslet("#stockOutOrderListId").renderAll();  //刷新表格
		}
	}
	//出库订单，展开功能中  输入下单数量不能大于库存数量的业务逻辑 验证下单数量
	StockOutOrderDataSet.dsGoodsDetail.getField('quantity').customValidator(function(fieldName, fldValue){
		   var stockQuantity = StockOutOrderDataSet.dsGoodsDetail.getFieldValue('stockQuantity');
		   if(stockQuantity < fldValue){
			   StockOutOrderDataSet.dsGoodsDetail.focusEditControl('quantity');
			   return '下单数量不能大于库存数量！';
		   }
		   return null;
	});
	//出库订单，清单中的下单数量修改功能中  输入下单数量不能大于库存数量的业务逻辑 验证下单数量
	StockOutOrderDataSet.dsStockOutOrderList.getField('quantity').customValidator(function(fieldName, fldValue){
		   var stockQuantity = StockOutOrderDataSet.dsStockOutOrderList.getFieldValue('stockQuantity');
		   if(stockQuantity < fldValue){
			   StockOutOrderDataSet.dsStockOutOrderList.focusEditControl('quantity');
			   return '下单数量不能大于库存数量！';
		   }
		   return null;
	});
	
	//图片预览
	StockOutOrderDataSet.previewImage = function(){
		previewImageDialog.show();
	}
	
	var previewImageDialog = Clui.createDialog({
		title: '图片预览',
		contentId: 'previewImage',
		width: 400,
        height: 400,
        buttons:[],
	});
	
    //适应全屏
	Utils.autoPageSize(100);
    
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
});
