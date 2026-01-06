/*
 * 
 * Date 2015-6-16
 * Author: abin.ge
 * Title: 出库订单审核
 */

define(function(require,exports,module){
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache,
	Clui = require('clui'),
	//Filesystem = require('common').filesystem,
	Utils = require("common").utils,
	DataSet = require('./storageoutorderaudit-ds')
	var bocode = Utils.request("bocode");
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	var settings = {
		bocode: bocode
	};
	//获取出库订单审核查询条件数据集
	var dsStorageOrderAuditCriter = DataSet.dsStorageOrderAuditCriter;
	
	//获取出库订单审核表格数据集
	var dsStorageOrderAudit = DataSet.dsStorageOrderAudit;
	
	// 查询条件
	dsStorageOrderAuditCriter.insertRecord();
	dsStorageOrderAuditCriter.getField('orderDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	
	  //初始化入库订单审核查询数据
	dsStorageOrderAudit.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
	dsStorageOrderAudit.queryUrl('/cl-wms/storageoutorderaudit/find.do');
	
	//设置默认时间为当天00：00:00；
	var datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	//设置默认时间为当天23:59:59；
	var dateend= new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);
	//将默认时间绑定到field上
	dsStorageOrderAuditCriter.setFieldValue('orderDate', datestart, 0);
	dsStorageOrderAuditCriter.setFieldValue('orderDate',dateend, 1);
	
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
	window.filterReceiverCustomer = function(lkds, inputValue) {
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
	
	
	//增加出库订单审核明细链接
	var commandCellRender = {createCell: function (otd, colCfg) {
		var oDiv = document.createElement("div");
		var a = document.createElement("a");
		a.innerHTML = '明细';
		a.href = 'javascript:void(0);';
        a.onclick=function(){
        	setTimeout(function(){
        		 showGoodsDetailWin();
        	}, 1);
        }
        oDiv.style.textAlign = 'center';
        $(oDiv).addClass('tbl-cell-event')
        otd.appendChild(oDiv);
        oDiv.appendChild(a);
	}};
	
	//出库订单审核结果数据集
	storageInOrderAuditTableCfg = { type:'DBTable',dataset:'dsStorageOrderAudit', fixedCols:0, hasSelectCol:true, hasSeqCol:true,
           columns: [
                      {cellRender: 
                      commandCellRender, width:100, label:'操作'},
                      { field: "orderCode" },
                      { field: "customerId" },
                      { field: "receiverId" },
                      { field: "totalQuantity" },
                      { field: "totalVolume" },
                      { field: "state" },
                      { field: "orderDate" },
                      { field: "contactor" },
                      { field: "contactorPhone" },
                      { field: "sendAddress" },
                      { field: "deliveryTime" },
                      { field: "remark" },
                      ]
    };
	 
	//判断订单号是否超过了500行
	   var skipTextareaChange = false;
	   dsStorageOrderAuditCriter.onFieldChange(function(fieldName, fieldValue){
	   	   if(!skipTextareaChange && fieldName == "orderCode") {
	   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsStorageOrderAuditCriter,fieldName,skipTextareaChange,function(){
	   			   Clui.show('单号最多输入500行数');
	   		   });
	   	   };
	    });
	    
	 //事件组
	 var events = {
				   //查询
				   btnSearch:function(e){
						if(dsStorageOrderAuditCriter.getFieldValue('orderCode') != null){
							dsStorageOrderAudit.query({orderCode: dsStorageOrderAuditCriter.getFieldValue('orderCode'), state: 3}).done(function(result){
								if(result){
									dsStorageOrderAudit.dataList(result.main);
								}
							});
						}else {
							var timeStart = dsStorageOrderAuditCriter.getFieldValue('orderDate',0).getTime();
							var timeEnd = dsStorageOrderAuditCriter.getFieldValue('orderDate',1).getTime();
							if(timeEnd < timeStart){
								Clui.show('查询的开始时间不能大于结束时间');
								return false;
							}
							if((timeEnd - timeStart)/(1000*60*60*24) > 31){
								Clui.show('订单时间查询跨度不能超过一个月！');
								return false;
							}else{
								dsStorageOrderAudit.query(dsStorageOrderAuditCriter).done(function(result){
									if(result){
										dsStorageOrderAudit.dataList(result.main);
									}
								});
							}
						}
			       },
					 
		       //取消
		       btnCancle:function(e){
		    	   dsStorageOrderAuditCriter.dataList(null);
					//设置默认时间为当天00：00:00；
					var etd = new Date();
					etd.setHours(0);
					etd.setMinutes(0);
					etd.setSeconds(0);
					dsStorageOrderAuditCriter.setFieldValue('orderDate', etd, 0);
					//设置默认时间为当天23：59:59；
					var eta = new Date();
					eta.setHours(23);
					eta.setMinutes(59);
					eta.setSeconds(59);
					dsStorageOrderAuditCriter.setFieldValue('orderDate', eta, 1);
		       },
		       
		       //出库订单审核通过
		       btnAuditPass:function(e){
		    	   
		    	   var orderData = dsStorageOrderAudit.selectedRecords();
					if(!orderData || orderData.length <= 0){
						Clui.show('请选择要提交的数据');
						return false;
					}
					dsStorageOrderAudit.recordClass('com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder');
		    	    var doneEvent =  dsStorageOrderAudit.submitSelected("/cl-wms/storageoutorderaudit/confirm/update.do",null);
		    	    if(doneEvent){
		    	    	doneEvent.done(function(result) {
		    	    		if(!result) { 
		        		        return;
		        		    }
		    	    		 //动态查询一次
		    	    		 events.btnSearch();
						})
		    	    }
		        
		       },
		      //出库订单审核取消
		       btnAuditCancle:function(e){
		    	   var orderData = dsStorageOrderAudit.selectedRecords();
					if(!orderData || orderData.length <= 0){
						Clui.show('请选择要提交的数据');
						return false;
					}
	    		   dsStorageOrderAudit.recordClass('com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder');
	    	       var doneEvent = dsStorageOrderAudit.submitSelected("/cl-wms/storageoutorderaudit/modified/update.do",null);
	    	       if(doneEvent){
		    	    	doneEvent.done(function(result) {
		    	    		if(!result) { 
		        		        return;
		        		    }
		    	    		  //动态查询一次
		    	    		 events.btnSearch();
						})
		    	    }
		       
		       },
		       //订单取消
		      btnOrderCancle :function(e){
		    	   var orderData = dsStorageOrderAudit.selectedRecords();
					if(!orderData || orderData.length <= 0){
						Clui.show('请选择需要取消订单的数据');
						return false;
					}
	    		   dsStorageOrderAudit.recordClass('com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder');
	    	       var doneEvent = dsStorageOrderAudit.submitSelected("/cl-wms/storageoutorderaudit/stockoutorder/cancel.do",null);
	    	       if(doneEvent){
		    	    	doneEvent.done(function(result) {
		    	    		if(!result) { 
		        		        return;
		        		    }
		    	    		  //动态查询一次
		    	    		 events.btnSearch();
						})
		    	    }
		      }
		       
	 };
	    var GoodsDetail = require('goodsdetail');
		var goodsDetail = new GoodsDetail({root: "#goodsDetailWin", queryUrl: '/cl-wms/stockoutorder/goods/detail/find.do', isShowGoods: false});
		
		//商品明细 
		function showGoodsDetailWin(){
			var orderId = dsStorageOrderAudit.getFieldValue('orderId');
			stockInorderDetailDialog.show();
			goodsDetail.queryGoodsDetail(orderId);
		} 
		 
		//订单明细
		var stockInorderDetailDialog = Clui.createDialog({
			title: '订单明细',
			contentId: 'dialogInOrderDetail',
			width: '95%',
	        height: 470,
	         buttons:[]
		});
		
		//订单明细
		DataSet.showPage = function(){
			window.setTimeout(function(){
				stockInorderDetailDialog.show();
			}, 1);
		}
	 
	// 点击事件
	var actions = [
	       		{selector: '#btnSearch', evt:'click', func:events.btnSearch, actionCode: 'query'},
	       		{selector: '#btnCancle', evt:'click', func:events.btnCancle, actionCode: 'query'},
	       		{selector: '#btnAuditPass', evt:'click', func:events.btnAuditPass, actionCode: 'query'},
	       		{selector: '#btnAuditCancle', evt:'click', func:events.btnAuditCancle, actionCode: 'query'},
	       		{selector: '#btnOrderCancle', evt:'click', func:events.btnOrderCancle, actionCode: 'query'},
	       	];
	BizCommonUtils.createAction("w_storageoutorderaudit",actions);
    Utils.autoPageSize(85); 
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});

});