/*
 * Title: 发货管理JS 
 * Author: fly.wen 
 * Date: 2015-05-16
 */
define(function(require) {

	var $ = require("$"), 
		Clui = require("clui"), 
		jslet = require("jslet-ui"), 
		//送货信息数据源
		DataSet = require("./deliverymanage-ds"), 
		//送货-商品数据源
        Cache = require("bizcommon").bizcache,//引入缓存包
		Utils = require("common").utils;
	
	var ENI = require('common').ENI;
	
	var user = Utils.getUser();
	var BizCommonUtils = require("bizcommon").bizutils;
	
	var menuId = Utils.request('menuId');

	var dsDataCriteria=DataSet.dsDataCriteria,
		dsDataDelivery=DataSet.dsDataDelivery,
	    dsDataDeliveryStockOutOrder=DataSet.dsDataDeliveryStockOutOrder,
	    dsPrint = DataSet.dsPrint,
	    dsGoods = DataSet.dsGoods;
	
	// 从本地缓存中读取数据
	var tenantName = user.tenantName;
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;
	
	// 出库明细查询弹出框
	var dialog = Clui.createDialog({ 
		title: '发货登记',
		contentId: 'dialogDeliveryGoods',
		width: '80%',
        height: '53%',
        buttons: []
	});
	
	//infi.wang 20150615 添加
	var GoodsDetail = require('goodsdetail');
	var goodsDetail = new GoodsDetail({root: "#goodsDetailWin", queryUrl: '/cl-wms/stockoutorder/goods/detail/find.do', isShowGoods: true});
	
	//商品明细 infi.wang 20150615添加
	function showGoodsDetailWin(action){
		var orderId = dsDataDeliveryStockOutOrder.getFieldValue('orderId');
		goodsDetail.queryGoodsDetail(orderId, function(result){
            if(!result && action != 1 || result.extraInfo.orderGoods.length < 1 && action != 1){
                Clui.show('没有货物明细数据不能发货！');
                return;
            }
            dialog.show();
            if(action == 1){
            	$('.header-title')[0].innerHTML = '订单明细';
            	$('#deliveryForm').hide();
            }else{
            	$('.header-title')[0].innerHTML = '发货登记';
            	$('#deliveryForm').show();
            }
        });
	}
	
	//装箱单打印查询
	dsPrint.queryUrl('/cl-wms/stockout/packscan/querypackscan.do');
	
	//操作列渲染函数定义
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				//详情超链接
				var aDetail = document.createElement("a");
				//修改超链接
				var aUpdate = document.createElement("a");
				aDetail.innerHTML = '明细';
				aDetail.href = 'javascript:void(0);';
				aDetail.onclick=function(){
					window.setTimeout(function(){
						showGoodsDetailWin(1);
					}, 1);
	            }
				
				aUpdate.innerHTML = '发货';
				aUpdate.href = 'javascript:void(0);';
				aUpdate.onclick=function(){
					window.setTimeout(function(){
						var paraCfg = {orderId:DataSet.dsDataDeliveryStockOutOrder.getFieldValue("orderId")};
						DataSet.dsDataDelivery.query(paraCfg).done(function(data){
							//显示弹出框
							showGoodsDetailWin();
							//改变按键可用与不可用
							$("#btnPrint").attr("disabled", true);
							$("#btnSave").attr("disabled", false);
							$("#btnEmpty").attr("disabled", false);
							dsDataDelivery.readOnly(false);
						});
					}, 1);
	            }
				var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(aDetail);
	            $(oDiv).append(empty);
	            oDiv.appendChild(aUpdate);
			}
	    };
	
	tblCfg = {type: "DBTable" ,  dataset: "dsDataDeliveryStockOutOrder",  onlySpecifiedCol: true ,  rowHeight:28 ,
            columns: [ {cellRender: commandCellRender , width:80 ,length : 5 , displayWidth : 8 , label:'操作'},{ field: "orderCode" } ,  { field: "customerId" } ,{field:"receiverName"}, { field: "contactor" } , { field: "contactorPhone" } , 
                       { field: "totalQuantity" } ,{ field: "totalVolume" } , { field: "sendAddress" } ,  { field: "orderDate" },{field:"receiveTime"} ]
	};
	
	//出库订单数据列表
	dsDataDeliveryStockOutOrder.recordClass('com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder');
	dsDataDeliveryStockOutOrder.queryUrl("/cl-wms/deliveryinfo/findstockorder.do");
	
	//送货信息保存
	dsDataDelivery.recordClass('com.chenlai.cloud.wms.delivery.entity.DeliveryInfo');
	dsDataDelivery.submitUrl("/cl-wms/deliveryinfo/save.do");
	
	//查询收货地址与自动生成发货单号
	DataSet.dsDataDelivery.recordClass('com.chenlai.cloud.wms.delivery.entity.DeliveryInfo');
	DataSet.dsDataDelivery.queryUrl('/cl-wms/deliveryinfo/findoutorder.do');
	
	//货主客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.dsCustomer.dataList(data);
			DataSet.dsCustomer.fixedFilter('([tenantId]=="' + tenantId + '" && [branchCode]=="' + branchCode + '" )');
			DataSet.dsCustomer.filtered(true);
		}
	});
	
	//客户名称数据集
	Cache.queryData('pub_customerreceiver').done(function(data){
		if(data){
			DataSet.dsReceiver.dataList(data);
		}
	});

	//初始化订单时间查询条件
	dsDataCriteria.getField('orderDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	//设置默认时间为当天00：00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsDataCriteria.setFieldValue('orderDate', etd, 0);
	//设置默认时间为当天23：59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsDataCriteria.setFieldValue('orderDate', eta, 1);
	
	// 构建事件
	var events = {
		//清空按钮事件实现
		doCancel : function() {
			if (dsDataCriteria) {
				dsDataCriteria.deleteRecord();
				//设置默认时间为当天00：00:00；
				var etd = new Date();
				etd.setHours(0);
				etd.setMinutes(0);
				etd.setSeconds(0);
				dsDataCriteria.setFieldValue('orderDate', etd, 0);
				//设置默认时间为当天23：59:59；
				var eta = new Date();
				eta.setHours(23);
				eta.setMinutes(59);
				eta.setSeconds(59);
				dsDataCriteria.setFieldValue('orderDate', eta, 1);
			}
		},
		
		//查询按钮事件实现
		doQuery : function() {
			if(dsDataCriteria.getFieldValue('orderCode') != null){
				dsDataDeliveryStockOutOrder.query(dsDataCriteria.getRecord());
			}else if(dsDataCriteria.confirm()) {
				etd = dsDataCriteria.getFieldValue('orderDate',0).getTime();
				eta = dsDataCriteria.getFieldValue('orderDate',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('下单时间查询跨度不能超过一个月！');
					return false;
				}else{
					dsDataDeliveryStockOutOrder.query(dsDataCriteria.getRecord());
				}
			}
		},
		//打印按钮事件实现
		doPrint : function() {
			dsPrint.query({orderId: dsDataDelivery.getFieldValue('orderId')}).done(function(data){
				var orderCode = dsDataDelivery.getFieldValue('orderCode');
				var receiverCompany = dsDataDelivery.getFieldValue('receiverCompany');
				var sendAddress = dsDataDelivery.getFieldValue('sendAddress');
				var contactorPhone = dsDataDelivery.getFieldValue('contactorPhone');
				var senderName = dsDataDelivery.getFieldValue('senderName');
				var sendCompany = dsDataDelivery.getFieldValue('sendCompany');
				
				var dtl = [];
				Utils.clone(dtl, data.main);
				if(dtl == null || dtl.length < 1){
					Clui.show("此订单未装箱扫描不可打印。。。");
					return;
				}
	            for(var k = dtl.length - 1; k >= 0; k--){
	                var value = dtl[k];
	                for(var p in value){
	                    if(value.hasOwnProperty(p)){
	                        var low = p.toLowerCase();
	                        if(!value[low]){
	                            value[low] = value[p];
	                            delete value[p];
	                        }
	                    }
	                }
	                if(value.tenantid != null){
	                	value.tenantid = tenantName;
	                }
	                value.ordercode = orderCode;
	                value.receivercompany = receiverCompany;
	                value.sendaddress = sendAddress;
	                value.contactorphone = contactorPhone;
	                value.sendername = senderName;
	                value.sendcompany = sendCompany;
	            }
	            
	            BizCommonUtils.printReport({'w_view_packscan': dtl},tenantId,'发货打印');
			});
		},
		//导出商品事件实现
		doExportGoods : function() {
			var fileName = '送货商品信息.csv', data = dsGoods.exportCsv(true, true);
			//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
		    //filesaver(blob, fileName);
			ENI.exports(data, fileName);
				
		},
		//导出出库单面板数据事件实现
		doExportOrder : function() {
			var fileName = '出库订单信息.csv', data = dsDataDeliveryStockOutOrder.exportCsv(true, true);
			//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
		    //filesaver(blob, fileName);
		    ENI.exports(data, fileName);
		},
		//送货信息保存事件实现
		doSave : function() {
			//给发货管理添加订单id与订单号做为打印查询与生成条码所用
			dsDataDelivery.setFieldValue('orderId', dsDataDeliveryStockOutOrder.getFieldValue('orderId'));
			dsDataDelivery.setFieldValue('orderCode', dsDataDeliveryStockOutOrder.getFieldValue('orderCode'));
			dsDataDelivery.submit().done(function(data){
				Clui.show("保存成功","success");
				$("#btnPrint").attr("disabled", false);
				$("#btnSave").attr("disabled", true);
				$("#btnEmpty").attr("disabled", true);
				dsDataDelivery.readOnly(true);
				dsDataDeliveryStockOutOrder.query(dsDataCriteria.getRecord());
			});
		},
		//送货基本信息清空
		doSetEmpty : function() {
			dsDataDelivery.getField("sendCompany").setValue("");
			dsDataDelivery.getField("sendFee").setValue("");
			dsDataDelivery.getField("contactor").setValue("");
			dsDataDelivery.getField("contactorPhone").setValue("");
			dsDataDelivery.getField("sendCompanyOrderId").setValue("");
			dsDataDelivery.getField("receiverCompany").setValue("");
			dsDataDelivery.getField("senderName").setValue("");
			dsDataDelivery.getField("senderTel").setValue("");
			dsDataDelivery.getField("sendAddress").setValue("");
		}
	};

	/**
	 * 按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnCancel', evt:'click', func:events.doCancel, actionCode: 'query'},
		{selector: '#btnSearch', evt:'click', func:events.doQuery, actionCode: 'query'},
		{selector: '#btnPrint', evt:'click', func:events.doPrint, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:events.doSave, actionCode: 'edit'},
		{selector: '#btnEmpty', evt:'click', func:events.doSetEmpty, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.doExportGoods, actionCode: 'query'},
		{selector: '#btnOrderExport', evt:'click', func:events.doExportOrder, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('w_out_delivery', actions);
	
	 var skipTextareaChange = false;
	 dsDataCriteria.onFieldChange(function(fieldName, fieldValue){
		 if(fieldName == 'customerId' && fieldValue){
				var customerId = dsDataCriteria.getFieldValue("customerId");
					if(customerId){
						DataSet.dsReceiver.fixedFilter('[customerId] == "'+customerId+'"');
						DataSet.dsReceiver.filtered(true);
		    		}
			}else{
				//客户名称数据集
				Cache.queryData('pub_customerreceiver').done(function(data){
					if(data){
						DataSet.dsReceiver.dataList(data);
						DataSet.dsReceiver.fixedFilter('([tenantId]=="' + tenantId +'" )');
						DataSet.dsReceiver.filtered(true);
					}
				});
			}
		 
	   	   if(!skipTextareaChange && fieldName == "orderCode") {
	   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsDataCriteria,fieldName,skipTextareaChange,function(){
	   			   Clui.show('单号最多输入500行数');
	   		   });
	   	   };
	   	   // 判断时间跨度是否超过一个月
	       if(fieldName == "orderDate" && fieldValue != null) {
	    	   window.setTimeout(function(){
	    		   etd = dsDataCriteria.getFieldValue('orderDate',0).getTime();
	        	   eta = dsDataCriteria.getFieldValue('orderDate',1).getTime();
	        	   if((eta - etd)/(1000*60*60*24) > 31){
	    				Clui.show('下单时间查询跨度不能超过一个月！');
	    				return false;
	    			}
	    	   }, 300);
	   	   }
	    });
	
 	$("#btnPrint").attr("disabled", true);
	
	Utils.autoPageSize(100);
	
	jslet.ui.install(null,function(){
		 parent.globalModule.pageDone(menuId);
	});
	
	//获取焦点
	dsDataCriteria.focusEditControl('orderCode');
	
	// 货主名称按编码及名称搜索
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
	
	// 客户名称按编码及名称搜索 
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
});
	
	