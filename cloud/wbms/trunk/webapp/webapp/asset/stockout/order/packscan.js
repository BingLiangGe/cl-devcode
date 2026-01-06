/**
 * Title: 装箱单打印
 * Author: Lance.Lin
 * Date: 2015-06-10
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./packscan-ds'),
        Cache = require("bizcommon").bizcache;//引入缓存包
      //  Filesystem = require('common').filesystem;//引入导出
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	
	// 取得各个数据集
	var dsStockOutOrder = DataSet.dsStockOutOrder,
		dsCustomer = DataSet.dsCustomer,
		dsCriteria  = DataSet.dsCriteria,
		dsPackScan = DataSet.dsPackScan,
		dsStaff = DataSet.dsStaff;
	
	// 从本地缓存中读取数据
	var tenantName = user.tenantName;
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;
	
	// 出库订单信息数据集
	dsStockOutOrder.queryUrl('/cl-wms/deliveryinfo/findstockorder.do');
	dsStockOutOrder.recordClass('com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder');
	
	//装箱单打印查询
	dsPackScan.queryUrl('/cl-wms/stockout/packscan/querypackscan.do');
	dsPackScan.recordClass('com.chenlai.cloud.wms.stockout.order.entity.PackScan');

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
	
	//装箱人数据集
	Cache.queryData('pub_staff').done(function(data){
		if(data){
			DataSet.dsStaff.dataList(data);
		}
	});
	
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
	/**
	 * 事件组
	 */
	var events = {
		//订单查询
		doQueryStockoutOrder : function() {
			if(dsCriteria.getFieldValue('orderCode') != null){
				dsStockOutOrder.query(dsCriteria.getRecord());
			}else {
				etd = dsCriteria.getFieldValue('orderDate',0).getTime();
				eta = dsCriteria.getFieldValue('orderDate',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('下单时间查询跨度不能超过一个月！');
					return;
				}else{
					dsStockOutOrder.query(dsCriteria);
				}
			}
		},
		
		//查询条件清空
		doCriteriaCancel : function() {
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
		
		//装箱单打印查询
		doQueryPackScan : function() {
			var outOrderData = dsStockOutOrder.selectedRecords();
			if(outOrderData == null){
				Clui.show('没有数据可打印！');
				return;
			} else if(outOrderData.length > 1){
				Clui.show('对不起！您只能勾选一条记录。');
				return;
			} else if(outOrderData.length < 1){
				Clui.show('请选择要打印的订单！');
				return;
			}
			dsPackScan.query({orderId: dsStockOutOrder.getFieldValue('orderId')}).done(function(data){
				var orderCode = dsStockOutOrder.getFieldValue('orderCode');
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
	                    if(value.operatorid != null){
	                    	value.operatorname = dsStaff.lookup('staffId',value.operatorid,'staffName');
	                    }
	                }
	                if(value.tenantid != null){
	                	value.tenantid = tenantName;
	                }
	                value.ordercode = orderCode;
	            }
	            BizCommonUtils.printReport({'w_view_packscan': dtl},tenantId,'装箱打印');
			});
		},
	}
	
	/**
	 * 按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.doQueryStockoutOrder, actionCode: 'query'},
		{selector: '#btnCancle', evt:'click', func:events.doCriteriaCancel, actionCode: 'query'},
		{selector: '#btnPrint', evt:'click', func:events.doQueryPackScan, actionCode: 'query'}
	];
	BizCommonUtils.createAction('w_out_packscan', actions);
	
	var GoodsDetail = require('goodsdetail');
	var goodsDetail = new GoodsDetail({root: "#goodsDetailWin", queryUrl: '/cl-wms/stockoutorder/goods/detail/find.do', isShowGoods: true});
	
	//商品明细 infi.wang 20150615添加
	function showGoodsDetailWin(){
		var orderId = dsStockOutOrder.getFieldValue('orderId');
		dialog.show();
		goodsDetail.queryGoodsDetail(orderId, function(result){
			if(!result || result.extraInfo.orderGoods.length < 1){
				Clui.show('没有货物明细数据');
			}
		});
	}
	
	// 出库明细查询弹出框
	var dialog = Clui.createDialog({ 
		title: '订单明细',
		contentId: 'dialogDeliveryGoods',
		width: '80%',
        height: '53%',
        buttons: []
	});
	
	//操作列渲染函数定义
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				//详情超链接
				var aDetail = document.createElement("a");
				aDetail.innerHTML = '明细';
				aDetail.href = 'javascript:void(0);';
				aDetail.onclick=function(){
					window.setTimeout(function(){
						showGoodsDetailWin();
					}, 1);
	            };
				
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(aDetail);
			}
	    };
	
	// 带有特殊列表格，如编辑图标等
    childFldCfg = { type: "DBTable", dataset: "dsStockOutOrder",hasSeqCol:true, hasSelectCol:true,onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: commandCellRender , width:60 ,length : 5 , displayWidth : 8 , label:'操作'},
    		          { field: "orderCode" },{ field: "customerId" },{ field: "receiverName" }, 
    		          { field: "contactor" },{ field: "contactorPhone" }, { field: "totalQuantity" }, 
    		          { field: "totalVolume" }, { field: "sendAddress" }, { field: "orderDate" },
    		          {field:"deliveryTime"},{field:"remark"}]
    };
	
    var skipTextareaChange = false;
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
    	if(fieldName == 'customerId' && fieldValue){
			var customerId = dsCriteria.getFieldValue("customerId");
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
    				Clui.show('下单时间查询跨度不能超过一个月！');
    				return;
    			}
    	   }, 300);
   	   }
    });
    
    // 监听复选框
    dsStockOutOrder.datasetListener(doDatasetEvent);
	
	// 复选框选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
			countAuditData();
		}
	}
	
	//复选框单选控制（根据选中的订单编号的数量来判断是否有多选的情况）
	function countAuditData(){
	    var data = dsStockOutOrder.selectedRecords();
	    var orderCodeCount = 0;
	    var orderCode = {};
	    if(data && data.length > 0){
	    	$.each(data, function(key,value){
	    		if(!orderCode[value.orderCode]){
	    			orderCode[value.orderCode] = value.orderCode;
	    			orderCodeCount++;
	    		}
	    	})
	    }
	    //判断是否多选
	    if(orderCodeCount > 1){
	    	Clui.show('对不起！您只能勾选一条记录。')
	    }
	}
    
    //适应全屏
	Utils.autoPageSize(100);
    
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
	
	//获取焦点
	dsCriteria.focusEditControl('orderCode');
	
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
