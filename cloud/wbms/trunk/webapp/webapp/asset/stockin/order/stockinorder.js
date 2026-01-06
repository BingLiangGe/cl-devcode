/**
 * Title: WMS 入库订单js
 * Author: arvin.yang 
 * Date: 2015-05-08
 */
define(function(require){
	// 引入所需要的第三方包
	var jslet = require("jslet-ui"),
		Utils = require("common").utils,
		$ = require("$"),
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./stockinorder-ds"),
		Cache = require("bizcommon").bizcache;//引入缓存包;
	var user = Utils.getUser();
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	
	//取得各个数据集
	var dsGoodsList = DataSet.dsGoodsList, //商品信息（按类别）
		dsStockInOrder = DataSet.dsStockInOrder,//订单主表数据
		dsGoodsDetail = DataSet.dsGoodsDetail, //展开视图商品明细的dataSet
		dsStockInOrderList = DataSet.dsStockInOrderList; //入库订单的提交时的清单
	
	dsStockInOrderList.recordClass('com.chenlai.cloud.wms.stockin.order.entity.StockInOrderGoods');
	dsStockInOrder.recordClass('com.chenlai.cloud.wms.stockin.order.entity.StockInOrder');
	dsStockInOrder.submitUrl('/cl-wms/order/save.do');
	
	dsGoodsList.queryUrl('/cl-wms/goods/findgoodslist.do');
	dsGoodsDetail.queryUrl('/cl-wms/goods/findgoodsdetaillist.do');
	
	//缓存数据，作为过滤条件
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;
	
	/**
	 * 客户按编码及名称搜索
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
	 * 业务员按编码及名称搜索
	 * 
	 * @param lkds 业务员数据集
	 * @param inputValue 输入的字符
	 */
	window.doGetSalesFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配业务员编号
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
		
		//2. 匹配不到业务员编号的情况下，就匹配业务员名称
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

	//货主信息数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.dsCustomer.dataList(data);
			DataSet.dsCustomer.fixedFilter('([tenantId]=="' + tenantId + '" && [branchCode]=="' + branchCode + '" )');
			DataSet.dsCustomer.filtered(true);
		}
	});
	
	//业务员客户数据集
	Cache.queryData('pub_staff').done(function(data){
		if(data){
			DataSet.dsSales.dataList(data);
			//对业务员进行过滤，条件为tenantId，branchCode ，state != 0(即不能为离职的员工)
			DataSet.dsSales.fixedFilter('([tenantId]=="' + tenantId + '" && [branchCode]=="' + branchCode + '" && [state] != 0)');
			DataSet.dsSales.filtered(true);
		}
	});
	
	//货物类型数据集
	Cache.queryData('w_pub_goodstype').done(function(data){
		if(data){
			DataSet.goodstypeDs.dataList(data);
		}
	});
	
	//包装类型数据集
	Cache.queryData('w_pub_packagetype').done(function(data){
		if(data){
			DataSet.packageTypeDs.dataList(data);
		}
	});
	//用户信息
	Cache.queryData('pub_user').done(function(data){
		if(data){
			DataSet.dsUser.dataList(data);
		}
	});
	
	//设置默认时间为当天00：00:00；
	var orderDate = new Date();
	var arrivingTime = new Date();
	dsStockInOrder.setFieldValue('orderDate', orderDate, 0);
	dsStockInOrder.setFieldValue('arrivingTime', arrivingTime, 0);
	
	/**
	 * 入库订单提交前的清单页面的类别触发事件函数
	 * 
	 * @param obj dom对象
	 * @param param 商品类别id
	 */
	window.detailByClass = function(obj, param){
		obj = $(obj);
	    $('.btn-tabs-item').removeClass('active');
	    obj.parent().addClass('active');
		dsStockInOrderList.confirm();
		
		//通过商品类别进行过滤，达到分类展示商品信息
		dsStockInOrderList.fixedFilter('[goodsTypeId] == "'+param+'"');
		dsStockInOrderList.filtered(true);
		var data = dsStockInOrderList.filteredDataList();//过滤后的数据集
		var regExp = new RegExp('ext');
		var fields = dsStockInOrderList.getFields();//货物信息清单数据集的完整字段集
		/*
		 * 动态属性ext0-ext10  都默认隐藏
		 */
		for(var i = 0 , iLength = fields.length; i < iLength; i++) {
			var name = fields[i].name();
			if(name.match(regExp) && name.length  <= 5){ //只匹配ext0-ext10的字段
				fields[i].visible(false);
          	}
		}
		/*
		 * 对按照商品类别进行过滤后的数据集设置动态属性的label值 以及设置让其展示
		 */
		$.each(data, function(i, obj){
			for(var prop in obj){   
				if(prop.match(regExp) && prop.length  <= 5){
					var field =dsStockInOrderList.getField(prop);
        		    // var flag =  prop.charAt(prop.length -1);
        		    var flag = prop.substr(3);//截取ext0-ext10的数字，比如ext0的0数字
        		    var cloumn = "extprop"+flag;//拼接extprop0   即ext0属性在货物类型中的货物属性值extprop0
        		    var label = obj[cloumn]; //取得extprop0值
        		    if(label != null && label != undefined && label != ''){
	        		    field.label(label); //将extprop[0-10]的值赋值给ext[0,10]字段的label
	        		    field.visible(true);
        		    }
	          	}
			}
		});
		jslet("#stockInOrderListId").renderAll();  //刷新表格
	}
	
	//需要提交的数据封装 
	var stockInOrderDataList = [];
	
	//事件组
	var events = {
		/*
		 * 订单保存,打开入库订单清单页面
		 */
		doSaveStockInOrder : function(){
			if(!dsStockInOrder.confirm()){ //判断dsStockInOrder中输入的数据是否合格，如果不合格则直接返回，jslet弹出输入数据不合格
				return;
			}
			//判断dsGoodsList的totalQuantity合计数量是否小于0  如果为0则警告
			var aggradedValues = dsGoodsList.aggradedValues();
			var totalQuantity = aggradedValues.totalQuantity.sum;
			if(totalQuantity <= 0) {
				Clui.alert("订单数量为0，请重新输入！");
				return;
			}
			//1、订单清单头部数据信息
			var stockInOrderData = dsStockInOrder.dataList();
			$("#labCustomerName").text(stockInOrderData[0].customerName);
			var arrivingTime = moment(stockInOrderData[0].arrivingTime).format("YYYY-MM-DD HH:mm:ss"); //格式化日期时间
			$("#labArrivingTime").text(arrivingTime);
			$("#labSumQuantity").text(totalQuantity);
			//将地址和电话拼接在一起 作为整体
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
			$("#labContactTel").text(telAndAddress); //将地址和电话拼接后的字符串 赋值给labContactTel标签展示
			$("#labRemark").text(stockInOrderData[0].remark);
			//2、准备表格数据
			var destination = [];
			Utils.clone(destination, stockInOrderDataList); //克隆stockInOrderDataList数据给destination
			dsStockInOrderList.dataList(destination);
			//自动生成类别按钮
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
			jslet("#stockInOrderListId").renderAll();  //刷新表格
			dialogInOrderDataListWindow.show();
		},
		
		/*
		 * 商品类别明细功能页面，填写商品具体数量后保存处理。
		 */
		goodsConfirm : function(){
			var goodsData = dsGoodsDetail.dataList(); //明细商品数据集
			if(!dsGoodsDetail.confirm()){ //输入数据是否合格，不合格直接返回
				return false;
			}
			//将该货号下明细商品数量保存到stockInOrderDataList数组中
			$.each(goodsData, function(i, goods){
				var flag = false;  //stockInOrderDataList 是否存在该goods； true 为存在，false 不存在
				for(var n = 0,nLength = stockInOrderDataList.length ; n < nLength; n++){
					var goodsIdOld = stockInOrderDataList[n].goodsId;
					var goodsId = goods.goodsId;
					if(goodsIdOld == goodsId){   //stockInOrderDataList数组中已经存在该goodsId商品，则先删除该goodsid 并且重新田加goods（前提重新添加的goodsid的下单数量>0）
						stockInOrderDataList.splice(n,1); //删除
						if(goods.quantity > 0){
							stockInOrderDataList.push(goods); //添加
						}
						flag = true;
					}
				}
				if(!flag) {  //stockInOrderDataList中不存在该goods 那么直接添加进stockInOrderDataList
					if(goods.quantity > 0){
						stockInOrderDataList.push(goods);
					}
				}
			});
			var aggradedValues = dsGoodsDetail.aggradedValues();  //取得明细数据的合计数据集
			var sum = aggradedValues.quantity.sum;  //取得明细数据的quantity合计值
			dsGoodsList.setFieldValue('totalQuantity',sum);
			dialogGoodsListWindow.close();
		},
		
		/*
		 * 定位 （通过条件过滤方式实现）
		 */
		inorderDetailLocal : function(){
			var goodsName = DataSet.dsStockInOrderLocal.getFieldValue("goodsName");
			var barCode = DataSet.dsStockInOrderLocal.getFieldValue("barCode");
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
				dsGoodsList.filtered(false);
			}else{
				dsGoodsList.fixedFilter(str);
				dsGoodsList.filtered(true);
			}
		},
		
		/*
		 * 入库订单提交到数据库
		 */
		stockInOrderApply : function(){
			//计算总数量和总体积
			var dataList = dsStockInOrderList.dataList();
			var totalVolume = 0;
			var totalQuantity = 0;
			for(var i = 0,iLength = dataList.length; i < iLength ;i++){
				var temp = dataList[i];
				var length = DataSet.packageTypeDs.lookup('packageTypeId',temp.packageTypeId,'length');
				var width = DataSet.packageTypeDs.lookup('packageTypeId',temp.packageTypeId,'width');
				var height = DataSet.packageTypeDs.lookup('packageTypeId',temp.packageTypeId,'height');
				totalVolume += length*width*height*temp.quantity;
				totalQuantity += temp.quantity;
			}
			totalVolume = totalVolume/1000000; //立方厘米换算成立方米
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
		
		/*
		 * 入库订单提交成功后的提示对话框上的确认按钮
		 */
		applySuccessDialogClose : function(){
			dialogApplySuccessWindow.close();
			dialogInOrderDataListWindow.close();
			dsGoodsList.dataList(null);
			dsGoodsDetail.dataList(null);
			dsStockInOrder.dataList(null);
			stockInOrderDataList= [];
			dsStockInOrder.setFieldValue('orderDate', new Date(), 0);
			dsStockInOrder.setFieldValue('arrivingTime', new Date(), 0);
			$("#labCustomerName").text('');
			$("#labArrivingTime").text('');
			$("#labSumQuantity").text('');
			$("#labContactTel").text('');
			$("#labRemark").text('');
		},
		
		/*
		 * 入库订单主页的取消按钮
		 */
		doReset : function() {
			DataSet.dsGoodsList.dataList(null);
			DataSet.dsStockInOrder.dataList(null);
			DataSet.dsStockInOrderLocal.dataList(null);
			dsStockInOrder.setFieldValue('orderDate', new Date(), 0);
			dsStockInOrder.setFieldValue('arrivingTime', new Date(), 0);
			stockInOrderDataList = [];   //入库清单数据清0
		},
		
		/*
		 * 明细功能页面的关闭处理
		 */
		goodsDetailClose : function(){
			dialogGoodsListWindow.close();
		},
		
		/*
		 * 录入订单清单页面的返回按钮
		 */
		goodsClose : function(){
			dialogInOrderDataListWindow.close();
			stockInOrderDataList = dsStockInOrderList.dataList();
			//取得该货主下的所有货号
			//遍历所有货号，查询明细
			var goodsListData = DataSet.dsGoodsList.dataList();
			for(var i = 0 ,length = goodsListData.length; i < length ; i++) {
				var barCode = goodsListData[i].barCode;
				dsGoodsDetail.dataList(stockInOrderDataList);
				//根据barCode过滤
				dsGoodsDetail.fixedFilter('([barCode]=="' + barCode + '")');
				dsGoodsDetail.filtered(true);
				var aggradedValues = dsGoodsDetail.aggradedValues();
				var sum = aggradedValues.quantity.sum;
				goodsListData[i].totalQuantity = sum;
			}
			DataSet.dsGoodsList.dataList(goodsListData);
			jslet("#stockinorderGoodsList").renderAll();
		},
		
		/*
		 * 订单打印
		 */
		printInOrder : function(){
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
				success : function(data){
					var temp = data.main;
					var customerName = DataSet.dsCustomer.lookup('customerId',temp[0].customerId,'customerName');
					//var operatorName = DataSet.dsUser.lookup('userId',temp[0].operatorId,'userName');
					var staffId = DataSet.dsUser.lookup('userId',temp[0].operatorId,'staffId');  //根据操作员id（userId）查询该userId所对应的staffId（员工Id）
					var operatorName = DataSet.dsSales.lookup('staffId',staffId,'staffName'); //在员工表（pub_staff）中去该员工的姓名
					var tenantName  = user.tenantName;
					var dtl = [];
					Utils.clone(dtl, data.main);
		            for(var k = dtl.length - 1; k >= 0; k--){
		                var value = dtl[k];
		                dtl[k].customerId = customerName;	//打印中需要展示货主的名称
		                dtl[k].operatorId = operatorName;   //订单打印操作员 不能显示id 而是显示该操作员id在员工表中的姓名
		                dtl[k].tenantId = tenantName;		//打印中需要展示租户的名称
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
		            BizCommonUtils.printReport({'w_view_stockinorder': dtl},tenantId,'入库订单打印');//调用打印接口
				}
			});
		},
		
		/*
		 * 打印条码
		 */
		printInOrderBarCode : function(){
			var orderCode = dsStockInOrder.getFieldValue('orderCode');
			var goods = dsStockInOrder.getField('goods').getValue();
			var total = 0;
			for (var i=0 , iLength = goods.length; i < iLength; i++)
			{
				total += goods[i].quantity;
			}
			var customerId = dsStockInOrder.getFieldValue('customerId');
			var customerShortName = DataSet.dsCustomer.lookup('customerId',customerId,'customerShortName');
			var dataList = [];
			for(var j = 0, len = total; j < len; j++){
				var m = j+1, temp = {};
				temp.barCode = orderCode + Utils.formatNumber(m,'00000');
				temp.orderCode = orderCode;
				temp.customerName = customerShortName;
				dataList.push(temp);
			 }
			BizCommonUtils.printVoucher(dataList, 3);
		}
	}
	
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.doSaveStockInOrder, actionCode: 'query'},
		{selector: '#btnReset', evt:'click', func:events.doReset, actionCode: 'edit'},
		{selector: '#inorderDetailLocal', evt:'click', func:events.inorderDetailLocal, actionCode: 'query'},
		{selector: '#btnGoodsConfirm', evt:'click', func:events.goodsConfirm, actionCode: 'edit'},
		{selector: '#btnStockInOrderApply', evt:'click', func:events.stockInOrderApply, actionCode: 'edit'},
		{selector: '#btnOK', evt:'click', func:events.applySuccessDialogClose, actionCode: 'edit'},
		{selector: '#btnGoodsDetailClose', evt:'click', func:events.goodsDetailClose, actionCode: 'edit'},
		{selector: '#btnPrintInOrder', evt:'click', func:events.printInOrder, actionCode: 'query'},
		{selector: '#btnPrintBarcode', evt:'click', func:events.printInOrderBarCode, actionCode: 'query'},
		{selector: '#btnClose', evt:'click', func:events.goodsClose, actionCode: 'edit'}
	];
	BizCommonUtils.createAction("w_in_order", actions);
	

	// 明细功能页面
	var dialogGoodsListWindow = Clui.createDialog({
		title: '商品明细资料',
		contentId: 'dialogGoodsList',
		width: '70%',
        height: 390,
        buttons:[]
	});
	
	// 订单录入数据清单弹出框（提交到数据库的订单清单信息）
	var dialogInOrderDataListWindow = Clui.createDialog({
		title: '订单录入数据清单',
		contentId: 'dialogInOrderDataList',
		width: '92%',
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
		width: 420,
        height: 200,
        buttons:[],
        cancel : function(){
        	 events.applySuccessDialogClose();
        }
	});
	
	
	//删除处理
	DataSet.deleteRow = function(goodsId){
		var isFound = dsStockInOrderList.find('[goodsId] == "'+ goodsId +'"');
		if(isFound){
			//DataSet.dsStockInOrderList.deleteRecord();
			var data = dsStockInOrderList.dataList();
			for(var n = 0,nLength = data.length ; n < nLength; n++){
				var goodsIdOld = data[n].goodsId;
				if(goodsIdOld == goodsId){
					data.splice(n,1);
					break;
				}
			}
			dsStockInOrderList.dataList(data);
			jslet("#stockInOrderListId").renderAll();  //刷新表格
		}
	}

	//图片预览
	DataSet.previewImage = function(flag){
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
	
	
	/**
	 * 动态封装  入库订单主页数据表格明细功能所显示的表格的动态货物属性
	 * 
	 * @param  barCode  货号
	 */
	DataSet.showPage = function(barCode){
		var customerId = dsStockInOrder.getFieldValue("customerId");
		dsGoodsDetail.query({"barCode": barCode , "customerId":customerId}).done(function(data){
			if(data) {
				var datalist = data.main;
				//将货物明细数据表格模型的动态属性（ext0-ext10）恢复默认（visible=false）不显示
				var regExp = new RegExp('ext');
				var fields = dsGoodsDetail.getFields();
				for(var i = 0 , iLength = fields.length; i < iLength; i++) {
					var name = fields[i].name();
					if(name.match(regExp) && name.length  <= 5){
						fields[i].visible(false);
		          	}
				}
				//将该barCode的货物明细数据的动态属性值（ext0-ext10），如果该货物存在该属性，则让其展示，并且设置对应的label值（ext0 对应的label值为extprop0）
				$.each(datalist, function(i, obj){
					for(var prop in obj){   
						if(prop.match(regExp) && prop.length  <= 5){
							var field =dsGoodsDetail.getField(prop);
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
				//取得上次输入的数量
				var mLength = stockInOrderDataList.length;
				for(var n = 0 ,nLength = datalist.length ; n < nLength ; n++){
					var oldGoodsId = datalist[n].goodsId;
					for(var m = 0 ; m < mLength; m++){
						if(stockInOrderDataList[m].goodsId == oldGoodsId){
							datalist[n].quantity = stockInOrderDataList[m].quantity;
						}
					}
				}
				dsGoodsDetail.filtered(false);
				jslet("#goodsDetailId").renderAll();  //刷新表格
				dsGoodsDetail.dataList(datalist);
				dialogGoodsListWindow.show(); 
			}
		});
	};
	
	
	/**
	 * 根据货号和货物名称定为功能的js逻辑
	 */
	DataSet.dsStockInOrderLocal.onFieldChange(function(fieldName, fieldValue) {
		events.inorderDetailLocal();
	});
	
	
	/**
	 * 下单清单  修改下单数量，或者删除货物，更新labSumQuantity下单数量合计
	 */
	DataSet.dsStockInOrderList.datasetListener(function(evtType) {
		var data = DataSet.dsStockInOrderList.dataList();  //取得修改后的数据集
		var sum = 0;
		for(var i = 0, iLength = data.length; i < iLength; i++) {
			sum += data[i].quantity;
		}
		$("#labSumQuantity").text(sum);
	});

	
	/**
	 * 选择货主，查询货主下的所有商品信息，并且按照货号分类展示在入库订单主页下面的数据表格
	 */
	DataSet.dsStockInOrder.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'customerId'){
			var customerId = dsStockInOrder.getFieldValue("customerId");
			DataSet.dsStockInOrder.setFieldValue('pickUpAddress',null);
			DataSet.dsStockInOrder.setFieldValue('contactor',null);
			DataSet.dsStockInOrder.setFieldValue('contactTel',null);
			/*
			 *根据货主id（customerId）查询该货主下的所有货物信息，按货号来展示 
			 */
			dsGoodsList.query({"customerId":customerId}).done(function(data){ 
				stockInOrderDataList = [];  
				dsGoodsList.filtered(false); //不能过滤，显示所有货号
				//自动带出联系人
				var contactor = DataSet.dsCustomer.getFieldValue('contactor');
				if(contactor) {
					DataSet.dsStockInOrder.setFieldValue('contactor',contactor);
				}
				//自动带出联系电话
				var contactTel = DataSet.dsCustomer.getFieldValue('contactTel');
				if(contactTel) {
					DataSet.dsStockInOrder.setFieldValue('contactTel',contactTel);
				}
				//自动带出取货地址
				var receiptPlace = DataSet.dsCustomer.getFieldValue('receiptPlace');
				if(receiptPlace) {
					DataSet.dsStockInOrder.setFieldValue('pickUpAddress',receiptPlace);
				}
			});
		}
		/*
		 * 下单时间与预到时间的大小判断（预到时间不能小于订单时间）
		 */
		if(fieldName == 'orderDate'){
			var orderDate = dsStockInOrder.getFieldValue("orderDate");
			var arrivingTime = dsStockInOrder.getFieldValue("arrivingTime");
			if(orderDate != null && arrivingTime != null){
				if((arrivingTime - orderDate ) < 0 ) {
					Clui.show('预到时间不能小于订单时间！');
					dsStockInOrder.focusEditControl('orderDate');
					setTimeout(function(){
						dsStockInOrder.setFieldValue("arrivingTime",null);
					},2000);
				}
			}
		}
		if(fieldName == 'arrivingTime'){
			var orderDate = dsStockInOrder.getFieldValue("orderDate");
			var arrivingTime = dsStockInOrder.getFieldValue("arrivingTime");
			if(orderDate != null && arrivingTime != null){
				if((arrivingTime - orderDate ) < 0 ) {
					Clui.show('预到时间不能小于订单时间！');
					dsStockInOrder.focusEditControl('arrivingTime');
					setTimeout(function(){
						dsStockInOrder.setFieldValue("arrivingTime",null); //2000毫秒后，去掉输入的不合格的数据
					},2000);
				}
			}
		}
	});
	
	// 展示jslet控件效果
	Utils.autoPageSize(145);
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
});