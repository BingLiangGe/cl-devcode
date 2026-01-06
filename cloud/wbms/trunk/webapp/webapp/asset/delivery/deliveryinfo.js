/*
 * Title: 送货信息查询JS 
 * Author: fly.wen 
 * Date: 2015-05-13
 */
define(function(require) {

	var $ = require("$"), 
		Clui = require("clui"), 
		jslet = require("jslet-ui"), 
		//Filesystem = require('common').filesystem,
		//送货信息数据源
		DataSet = require("./deliveryinfo-ds"), 
		//送货-商品数据源
        Cache = require("bizcommon").bizcache,//引入缓存包
		Utils = require("common").utils;
	var user = Utils.getUser();
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	// 从本地缓存中读取数据
	var branchCode = user.branchCode;
	var tenantName = user.tenantName;
	var tenantId = user.tenantId;
	
	var dsDataCriteria = DataSet.dsDataCriteria,
		dsDataDelivery = DataSet.dsDataDelivery,
		dsPrint = DataSet.dsPrint,
	    dsDataDeliveryStockOutOrder=DataSet.dsDataDeliveryStockOutOrder;
	
	//送货信息列表
	dsDataDeliveryStockOutOrder.recordClass('com.chenlai.cloud.wms.delivery.entity.DeliveryInfo');
	dsDataDeliveryStockOutOrder.queryUrl("/cl-wms/deliveryinfo/find.do");
	
	//送货信息修改保存
	dsDataDelivery.recordClass('com.chenlai.cloud.wms.delivery.entity.DeliveryInfo');
	dsDataDelivery.submitUrl("/cl-wms/deliveryinfo/update.do");
	
	//查询送货信息
	dsDataDelivery.recordClass('com.chenlai.cloud.wms.delivery.entity.DeliveryInfo');
	dsDataDelivery.queryUrl("/cl-wms/deliveryinfo/finddetail.do");
	
	//装箱单打印查询
	dsPrint.queryUrl('/cl-wms/stockout/packscan/querypackscan.do');
	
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
            if(action != 3){
            	dialog.show();
            }
            if(action == 1 && action != 3){
            	$('.header-title')[0].innerHTML = '货物明细';
            	$('#deliveryForm').hide();
            }else if(action == 2 && action != 3){
            	$('.header-title')[0].innerHTML = '发货信息修改';
            	$('#deliveryForm').show();
            }
        });
	}
	
	//委托客户缓存数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.customerDs.dataList(data);
			DataSet.customerDs.fixedFilter('like([branchCode], "' + branchCode + '%")');
			DataSet.customerDs.filtered(true);
		}
	});
	
	//货物类型缓存数据集
	Cache.queryData('w_pub_goodstype').done(function(data){
		if(data){
			DataSet.goodstypeDs.dataList(data);
		}
	});
	
	//包装类型缓存数据集
	Cache.queryData('w_pub_packagetype').done(function(data){
		if(data){
			DataSet.packageTypeDs.dataList(data);
		}
	});

	//初始化送货时间查询条件
	dsDataCriteria.getField('operateTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	//设置默认时间为当天00：00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsDataCriteria.setFieldValue('operateTime', etd, 0);
	//设置默认时间为当天23：59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsDataCriteria.setFieldValue('operateTime', eta, 1);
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
				dsDataCriteria.setFieldValue('operateTime', etd, 0);
				//设置默认时间为当天23：59:59；
				var eta = new Date();
				eta.setHours(23);
				eta.setMinutes(59);
				eta.setSeconds(59);
				dsDataCriteria.setFieldValue('operateTime', eta, 1);
			}
		},
		
		//查询按钮事件实现
		doQuery : function() {
			if(dsDataCriteria.getFieldValue('orderCode') != null || dsDataCriteria.getFieldValue('sendOrderCode') != null){
				dsDataDeliveryStockOutOrder.query(dsDataCriteria.getRecord());
			}else {
				etd = dsDataCriteria.getFieldValue('operateTime',0).getTime();
				eta = dsDataCriteria.getFieldValue('operateTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('发货时间查询跨度不能超过一个月！');
					return;
				}else{
					dsDataDeliveryStockOutOrder.query(dsDataCriteria);
				}
			}
		},
		//打印按钮事件实现
		doPrint : function() {
			var data = dsDataDeliveryStockOutOrder.selectedRecords();
			var updateState = dsDataDelivery.getFieldValue('updateState');
			if(data == null && updateState != 1){
				Clui.show('没有数据可打印！');
				return;
			}else if(data.length > 1 && updateState != 1){
				Clui.show('对不起！您只能勾选一条记录。');
				return;
			} else if(data.length < 1 && updateState != 1){
				Clui.show('请选择要打印的订单！');
				return;
			}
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
	            dsDataDeliveryStockOutOrder.query(dsDataCriteria.getRecord());
			});
		},
		//送货信息保存事件实现
		doSave : function() {
			dsDataDelivery.submit().done(function(data){
				Clui.show("保存成功","success");
				$("#btnUpdatePrint").attr("disabled", false);
				dsDataDeliveryStockOutOrder.query(dsDataCriteria.getRecord());
			});
		},
		//取消修改，将字段值重置为未修改的状态
		doDataReset : function() {
			DataSet.dsDataDelivery.query({sendOrderId:dsDataDelivery.getFieldValue("sendOrderId")});
		}
	};

	/**
	 * 按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnCancel', evt:'click', func:events.doCancel, actionCode: 'query'},
		{selector: '#btnSearch', evt:'click', func:events.doQuery, actionCode: 'query'},
		{selector: '#btnPrint', evt:'click', func:events.doPrint, actionCode: 'edit'},
		{selector: '#btnUpdatePrint', evt:'click', func:events.doPrint, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:events.doSave, actionCode: 'edit'},
		{selector: '#btnEmpty', evt:'click', func:events.doDataReset, actionCode: 'query'}
	];
	BizCommonUtils.createAction('w_out_delivery_query', actions);

	//操作列渲染函数定义
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				//详情超链接
				var aDetail = document.createElement("a");
				//修改超链接
				var aUpdate = document.createElement("a");
				aDetail.innerHTML = '详细';
				aDetail.href = 'javascript:void(0);';
				aDetail.onclick=function(){
					window.setTimeout(function(){
						showGoodsDetailWin(1);
					}, 1);
	            }
				
				aUpdate.innerHTML = '修改';
				aUpdate.href = 'javascript:void(0);';
				aUpdate.onclick=function(){
					window.setTimeout(function(){
						var paraCfg = {sendOrderId:DataSet.dsDataDeliveryStockOutOrder.getFieldValue("sendOrderId")};
						DataSet.dsDataDelivery.query(paraCfg).done(function(data){
							dsDataDelivery.setFieldValue('orderCode', dsDataDeliveryStockOutOrder.getFieldValue('orderCode'));//添加订单号做为打印查询与生成条码所用
							dsDataDelivery.setFieldValue('sendOrderId', dsDataDeliveryStockOutOrder.getFieldValue('sendOrderId'));//发单号ID给取消查询所用
							dsDataDelivery.setFieldValue('updateState',1);//判断是否修改状态,用来区分修改页面与主页面的打印功能
							//显示弹出框
							showGoodsDetailWin(2);
							$("#btnUpdatePrint").attr("disabled", true);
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
			},
	    };
	//操作列
	tblCfg = {type: "DBTable" ,  dataset: "dsDataDeliveryStockOutOrder" ,  onlySpecifiedCol: true ,  rowHeight:28 ,hasSelectCol:true,
            columns: [ {cellRender: commandCellRender , width:80 ,length : 5 , displayWidth : 8 , label:'操作'},
                       { field: "sendOrderCode" },{ field: "orderCode" } ,  { field: "customerId" } ,  {field: "receiverCompany" } ,
                       {field: "totalQuantity" } ,{ field: "contactor" } ,{ field: "contactorPhone" } ,{ field: "sendCompany" },
                       { field: "senderName" },{ field: "senderTel" } , { field: "sendCompanyOrderId" },{ field: "sendFee" },
                       { field: "sendAddress" } ,  { field: "operateTime" }, { field: "remark" }]
	};
	
	 var skipTextareaChange = false;
	 dsDataCriteria.onFieldChange(function(fieldName, fieldValue){
	   	   if(!skipTextareaChange && fieldName == "sendOrderCode") {
	   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsDataCriteria,fieldName,skipTextareaChange,function(){
	   			   Clui.show('单号最多输入500行数');
	   		   });
	   	   };
	   	   // 判断时间跨度是否超过一个月
	       if(fieldName == "operateTime" && fieldValue != null) {
	    	   window.setTimeout(function(){
	    		   etd = dsDataCriteria.getFieldValue('operateTime',0).getTime();
	        	   eta = dsDataCriteria.getFieldValue('operateTime',1).getTime();
	        	   if((eta - etd)/(1000*60*60*24) > 31){
	    				Clui.show('发货时间查询跨度不能超过一个月！');
	    				return;
	    			}
	    	   }, 300);
	   	   }
	    });
	 //控制修改页面中的打印功能，仿止修改后未保存就打印
	 dsDataDelivery.onFieldChange(function(fieldName, fieldValue){
		 $("#btnUpdatePrint").attr("disabled", true);
	   });
	 
	//打印选择复选框
	function countAuditData(){
	    var data = dsDataDeliveryStockOutOrder.selectedRecords();
	    var orderCodeCount = 0;
	    var orderCode = {};
	    if(data && data.length > 0){
	    	$.each(data, function(key,value){
	    		if(!orderCode[value.orderCode]){
	    			orderCodeCount++;
	    		}
	    		if(orderCodeCount > 1){
	    	    	Clui.show('对不起！您只能勾选一条记录。');
	    	    	return;
	    	    }
    			DataSet.dsDataDelivery.query({sendOrderId:value.sendOrderId}).done(function(){
    				//添加订单号做为打印查询与生成条码所用
    				dsDataDelivery.setFieldValue('orderCode', value.orderCode);
    			});
    			showGoodsDetailWin(3);
	    	})
	    }
	}
	
	// 监听
	dsDataDeliveryStockOutOrder.datasetListener(doDatasetEvent);
	
	// 选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
			countAuditData();
		}
	}
	
	//适用全屏
	Utils.autoPageSize(123);
	
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
	
	//获取焦点
	dsDataCriteria.focusEditControl('sendOrderCode');
	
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
});
	
	