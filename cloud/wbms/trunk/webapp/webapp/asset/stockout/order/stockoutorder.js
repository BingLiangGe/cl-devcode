/**
 * Title: WMS 出库订单js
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
		DataSet = require("./stockoutorder-ds"),
		Cache = require("bizcommon").bizcache;//引入缓存包;
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');

	//取得各个数据集
	var dsGoodsList = DataSet.dsGoodsList, //商品信息（按类别）
		dsGoodsDetail = DataSet.dsGoodsDetail, //展开视图商品明细的dataSet
		dsStockOutOrder = DataSet.dsStockOutOrder,//订单主表数据
		dsStockOutOrderList = DataSet.dsStockOutOrderList; //出库订单的提交时的清单
	
	dsStockOutOrderList.recordClass('com.chenlai.cloud.wms.goods.entity.OrderGoods');
	dsStockOutOrder.recordClass('com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder');
	dsStockOutOrder.submitUrl('/cl-wms/stockoutorder/save.do');
	
	dsGoodsList.queryUrl('/cl-wms/goods/findstockgoodslist.do');
	dsGoodsDetail.queryUrl('/cl-wms/goods/findstockgoodsdetaillist.do');
	
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;

	
	
	//委托客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.dsCustomer.dataList(data);
			DataSet.dsCustomer.fixedFilter('([tenantId]=="' + tenantId + '" && [branchCode]=="' + branchCode + '" )');
			DataSet.dsCustomer.filtered(true);
		}
	});
	
	var receiverData = null;
	Cache.queryData('pub_customerreceiver').done(function(data){
		if(data){
			DataSet.dsReceiver.dataList(data);
			receiverData = data;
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
	
	//員工数据集
	Cache.queryData('pub_staff').done(function(data){
		if(data){
			DataSet.dsSales.dataList(data);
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
	var receiveTime = new Date();
	dsStockOutOrder.setFieldValue('orderDate', orderDate, 0);
	dsStockOutOrder.setFieldValue('receiveTime', receiveTime, 0);
	
	/**
	 * 入库订单提交前的清单页面的类别触发事件函数
	 * 
	 * @param obj dom对象
	 * @param param 商品类别id
	 */
	window.detailByClass = function(obj,param){
		obj = $(obj);
	    $('.btn-tabs-item').removeClass('active');
	    obj.parent().addClass('active');
	    
		dsStockOutOrderList.confirm();
		//通过商品类别进行过滤，达到分类展示商品信息
		dsStockOutOrderList.fixedFilter('[goodsTypeId] == "'+param+'"');
		dsStockOutOrderList.filtered(true);
		var data = dsStockOutOrderList.filteredDataList();//过滤后的数据集
		var regExp = new RegExp('ext');
		var fields = dsStockOutOrderList.getFields();//货物信息清单数据集的完整字段集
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
					var field =dsStockOutOrderList.getField(prop);
        		    //var flag =  prop.charAt(prop.length -1);
        		    var flag = prop.substr(3);//截取ext0-ext10的数字，比如ext0的0数字
        		    var cloumn = "extprop"+flag;//拼接extprop0   即ext0属性在货物类型中的货物属性值extprop0
        		    var label = obj[cloumn];//取得extprop0值
        		    if(label != null && label != undefined && label != ''){
	        		    field.label(label);//将extprop[0-10]的值赋值给ext[0,10]字段的label
	        		    field.visible(true);
        		    }
	          	}
			}
		});
		jslet("#stockOutOrderListId").renderAll();  //刷新表格
	}
	
	//需要提交的数据封装
	var stockOutOrderDataList = [];
	
	//事件组
	var events = {
		//订单保存，打开清单对话框
		doSaveStockOutOrder : function(){
			if(!dsStockOutOrder.confirm()){//判断dsStockOutOrder中输入的数据是否合格，如果不合格则直接返回，jslet弹出输入数据不合格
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
			var stockOutOrderData = dsStockOutOrder.dataList();
			$("#labCustomerName").text(stockOutOrderData[0].customerName);
			$("#labReceiverName").text(stockOutOrderData[0].receiverName);
			var receiveTime = moment(stockOutOrderData[0].receiveTime).format("YYYY-MM-DD HH:mm:ss");
			$("#labReceiveTime").text(receiveTime);
			$("#labSumQuantity").text(totalQuantity);
			//将地址和电话拼接在一起 作为整体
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
			$("#labContactTel").text(telAndAddress);//将地址和电话拼接后的字符串 赋值给labContactTel标签展示
			$("#labRemark").text(stockOutOrderData[0].remark);
			//2、准备表格数据
			var destination = [];
			Utils.clone(destination, stockOutOrderDataList);//克隆stockInOrderDataList数据给destination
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
		/*
		 * 商品类别展开，填写商品具体数量后保存处理。
		 */
		goodsConfirm : function(){
			var goodsData = dsGoodsDetail.dataList();//明细商品数据集
			if(!dsGoodsDetail.confirm()){//输入数据是否合格，不合格直接返回
				return false;
			}
			//将该货号下明细商品数量保存到stockOutOrderDataList数组中
			$.each(goodsData, function(i, goods){
				var flag = false; //stockOutOrderDataList 是否存在该goods； true 为存在，false 不存在
				for(var n = 0; n < stockOutOrderDataList.length; n++){
					var goodsIdOld = stockOutOrderDataList[n].goodsId;
					var goodsId = goods.goodsId;
					if(goodsIdOld == goodsId){//stockOutOrderDataList数组中已经存在该goodsId商品，则先删除该goodsid 并且重新田加goods（前提重新添加的goodsid的下单数量>0）
						stockOutOrderDataList.splice(n,1);
						if(goods.quantity > 0){
							stockOutOrderDataList.push(goods);
						}
						flag = true;
					}
				}
				if(!flag) {//stockOutOrderDataList中不存在该goods 那么直接添加进stockOutOrderDataList
					if(goods.quantity > 0){
						stockOutOrderDataList.push(goods);
					}
				}
			});
			var aggradedValues = dsGoodsDetail.aggradedValues(); //取得明细数据的合计数据集
			var sum = aggradedValues.quantity.sum;  //取得明细数据的quantity合计值
			dsGoodsList.setFieldValue('totalQuantity',sum);
			dialogGoodsListWindow.close();
		},
		//定位
		outOrderDetailLocal : function(){
			var goodsName = DataSet.dsStockOutOrderLocal.getFieldValue("goodsName");
			var barCode = DataSet.dsStockOutOrderLocal.getFieldValue("barCode");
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
			dsGoodsList.fixedFilter(str);
			dsGoodsList.filtered(true);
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
				var length = DataSet.packageTypeDs.lookup('packageTypeId',temp.packageTypeId,'length');
				var width = DataSet.packageTypeDs.lookup('packageTypeId',temp.packageTypeId,'width');
				var height = DataSet.packageTypeDs.lookup('packageTypeId',temp.packageTypeId,'height');
				totalVolume += length*width*height*temp.quantity;
				totalQuantity += temp.quantity;
			}
			totalVolume = totalVolume/1000000;//立方厘米换算成立方米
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
			dsStockOutOrder.setFieldValue('orderDate', new Date(), 0);
			dsStockOutOrder.setFieldValue('receiveTime', new Date(), 0);
			
			$("#labCustomerName").text('');
			$("#labReceiverName").text('');
			$("#labReceiveTime").text('');
			$("#labSumQuantity").text('');
			$("#labContactTel").text('');
			$("#labRemark").text('');
		},
		//入库订单主页的取消按钮
		doReset : function() {
			DataSet.dsGoodsList.dataList(null);
			DataSet.dsStockOutOrder.dataList(null);
			DataSet.dsStockOutOrderLocal.dataList(null);
			dsStockOutOrder.setFieldValue('orderDate', orderDate, 0);
			dsStockOutOrder.setFieldValue('receiveTime', receiveTime, 0);
			stockOutOrderDataList = [];   //入库清单数据清0
		},
		goodsDetailClose : function(){
			dialogGoodsListWindow.close();
		},
		goodsClose : function(){
			dialogOutOrderDataListWindow.close();
			//数据同步
			stockOutOrderDataList = dsStockOutOrderList.dataList();
			
			//取得该货主下的所有货号
			var goodsListData = DataSet.dsGoodsList.dataList();
			//遍历该货号集，修正总数量
			for (var i = 0 , length = goodsListData.length ; i < length; i++) {
				var barCode = goodsListData[i].barCode;
				dsGoodsDetail.dataList(stockOutOrderDataList);
				dsGoodsDetail.fixedFilter('([barCode]=="' + barCode + '")');
				dsGoodsDetail.filtered(true);
				var aggradedValues = dsGoodsDetail.aggradedValues();
				var sum = aggradedValues.quantity.sum;
				goodsListData[i].totalQuantity = sum;
			}
			DataSet.dsGoodsList.dataList(goodsListData);
			jslet("#stockoutorderGoodsList").renderAll();
		},
		//订单打印
		printOutOrder : function(){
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
					var staffId = DataSet.dsUser.lookup('userId',temp[0].operatorId,'staffId');
					var operatorName = DataSet.dsSales.lookup('staffId',staffId,'staffName');
					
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
		}
		
	}
	
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.doSaveStockOutOrder, actionCode: 'query'},
		{selector: '#btnReset', evt:'click', func:events.doReset, actionCode: 'edit'},
		{selector: '#outOrderDetailLocal', evt:'click', func:events.outOrderDetailLocal, actionCode: 'query'},
		{selector: '#btnGoodsConfirm', evt:'click', func:events.goodsConfirm, actionCode: 'edit'},
		{selector: '#btnStockOutOrderApply', evt:'click', func:events.stockOutOrderApply, actionCode: 'edit'},
		{selector: '#btnOK', evt:'click', func:events.applySuccessDialogClose, actionCode: 'edit'},
		{selector: '#btnGoodsDetailClose', evt:'click', func:events.goodsDetailClose, actionCode: 'edit'},
		{selector: '#btnPrintOutOrder', evt:'click', func:events.printOutOrder, actionCode: 'query'},
		{selector: '#btnClose', evt:'click', func:events.goodsClose, actionCode: 'edit'}
	];
	BizCommonUtils.createAction("w_out_order", actions);
	
	

	// 库存查询弹出框
	var dialogGoodsListWindow = Clui.createDialog({
		title: '商品明细资料',
		contentId: 'dialogGoodsList',
		width: '70%',
        height: 400,
        buttons:[]
	});
	
	// 订单录入数据清单弹出框（提交到数据库的订单清单信息）
	var dialogOutOrderDataListWindow = Clui.createDialog({
		title: '订单录入数据清单',
		contentId: 'dialogOutOrderDataList',
		width: '95%',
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
	
	//删除处理
	DataSet.deleteRow = function(goodsId){
		
		var isFound = dsStockOutOrderList.find('[goodsId] == "'+ goodsId +'"');
		if(isFound){
			//DataSet.dsStockInOrderList.deleteRecord();
			var data = dsStockOutOrderList.dataList();
			for(var n = 0,nLength = data.length ; n < nLength; n++){
				var goodsIdOld = data[n].goodsId;
				if(goodsIdOld == goodsId){
					data.splice(n,1);
					break;
				}
			}		
			DataSet.dsStockOutOrderList.dataList(data);
			jslet("#stockOutOrderListId").renderAll();  //刷新表格
		}
	}
	
	//动态封装  入库订单主页数据表格展开功能所显示的表格的动态货物属性
	DataSet.showPage = function(barCode ,confirmState){
		
		var customerId = dsStockOutOrder.getFieldValue("customerId");
		dsGoodsDetail.query({"barCode": barCode , "customerId":customerId}).done(function(data){
			if(data) {
				var datalist = data.main;
				
				var regExp = new RegExp('ext');
				var fields = dsGoodsDetail.getFields();
				for(var i = 0 , iLength = fields.length; i < iLength; i++) {
					var name = fields[i].name();
					if(name.match(regExp) && name.length  <= 5){
						fields[i].visible(false);
		          	}
				}
				
				$.each(datalist, function(i, obj){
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
				
				//取得上次输入的数量
				var mLength = stockOutOrderDataList.length;
				for(var n = 0 ,nLength = datalist.length ; n < nLength ; n++){
					var oldGoodsId = datalist[n].goodsId;
					for(var m = 0 ; m < mLength; m++){
						if(stockOutOrderDataList[m].goodsId == oldGoodsId){
							datalist[n].quantity = stockOutOrderDataList[m].quantity;
						}
					}
				}
				dsGoodsDetail.filtered(false);
				jslet("#outGoodsDetailId").renderAll();  //刷新表格
				dsGoodsDetail.dataList(datalist);
				dialogGoodsListWindow.show(); 
			}
		});
	};
	
	
	//出库订单，展开功能中  输入下单数量不能大于库存数量的业务逻辑 验证下单数量
	DataSet.dsGoodsDetail.getField('quantity').customValidator(function(fieldName, fldValue){
		   var stockQuantity = dsGoodsDetail.getFieldValue('stockQuantity');
		   if(stockQuantity < fldValue){
			   dsGoodsDetail.focusEditControl('quantity');
			   return '下单数量不能大于库存数量！';
		   }
		   return null;
	});
	//出库订单，清单中的下单数量修改功能中  输入下单数量不能大于库存数量的业务逻辑 验证下单数量
	DataSet.dsStockOutOrderList.getField('quantity').customValidator(function(fieldName, fldValue){
		   var stockQuantity = dsStockOutOrderList.getFieldValue('stockQuantity');
		   if(stockQuantity < fldValue){
			   dsStockOutOrderList.focusEditControl('quantity');
			   return '下单数量不能大于库存数量！';
		   }
		   return null;
	});
	
	//根据货号和货物名称定为功能的js逻辑
	DataSet.dsStockOutOrderLocal.onFieldChange(function(fieldName, fieldValue) {
		events.outOrderDetailLocal();
	});
	
	DataSet.dsStockOutOrderList.datasetListener(function(evtType) {
		var data = DataSet.dsStockOutOrderList.dataList();
		var sum = 0;
		for(var i = 0; i < data.length; i++) {
			sum += data[i].quantity;
		}
		$("#labSumQuantity").text(sum);
	});
	
	//选择货主，查询货主下的所有商品信息，并且按照货号分类展示在入库订单主页下面的数据表格
	DataSet.dsStockOutOrder.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'customerId' && fieldValue){
			var customerId = dsStockOutOrder.getFieldValue("customerId");
			dsGoodsList.query({"customerId":customerId}).done(function(data){
				stockOutOrderDataList = [];
				dsGoodsList.filtered(false);
				
				if(customerId){
					DataSet.dsStockOutOrder.setFieldValue('receiverId', '');
					DataSet.dsStockOutOrder.setFieldValue('receiverName', '');
					DataSet.dsStockOutOrder.setFieldValue('contactor', '');
					DataSet.dsStockOutOrder.setFieldValue('contactorPhone', '');
					DataSet.dsStockOutOrder.setFieldValue('sendAddress', '');
					
					DataSet.dsReceiver.fixedFilter('[customerId] == "'+customerId+'"');
					DataSet.dsReceiver.filtered(true);
	    		}
			});
		}
		
		if(fieldName == 'orderDate'){
			var orderDate = dsStockOutOrder.getFieldValue("orderDate");
			var receiveTime = dsStockOutOrder.getFieldValue("receiveTime");
			if(orderDate != null && receiveTime != null){
				if((receiveTime - orderDate ) < 0 ) {
					Clui.show('要求到货时间不能小于订单时间！');
					dsStockOutOrder.focusEditControl('orderDate');
					dsStockOutOrder.setFieldValue('orderDate',null);
					setTimeout(function(){
						dsStockOutOrder.setFieldValue("orderDate",null);
					},2000);
				}
			}
		}
		
		
		if(fieldName == 'receiveTime'){
			var orderDate = dsStockOutOrder.getFieldValue("orderDate");
			var receiveTime = dsStockOutOrder.getFieldValue("receiveTime");
			if(orderDate != null && receiveTime != null){
				if((receiveTime - orderDate ) < 0 ) {
					Clui.show('要求到货时间不能小于订单时间！');
					dsStockOutOrder.focusEditControl('receiveTime');
					setTimeout(function(){
						dsStockOutOrder.setFieldValue("receiveTime",null);
					},2000);
				}
			}
		}
		if(fieldName == 'receiverId'){
			//联系人
			var contactor = DataSet.dsReceiver.getFieldValue('contactor');
			if(contactor) {
				DataSet.dsStockOutOrder.setFieldValue('contactor',contactor);
			}
			//联系电话
			var contactorPhone = DataSet.dsReceiver.getFieldValue('contactorPhone');
			if(contactorPhone) {
				DataSet.dsStockOutOrder.setFieldValue('contactorPhone',contactorPhone);
			}
			//送货货地址
			var address = DataSet.dsReceiver.getFieldValue('address');
			if(address) {
				DataSet.dsStockOutOrder.setFieldValue('sendAddress',address);
			}
		}
	});
	
	//图片预览
	DataSet.previewImage = function(){
		previewImageDialog.show();
	}
	
	var previewImageDialog = Clui.createDialog({
		title: '图片预览',
		contentId: 'previewImage',
		width: 400,
        height: 400,
        buttons:[],
	});
	// 展示jslet控件效果
	Utils.autoPageSize(145);
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
});