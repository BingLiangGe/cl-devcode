/**
 * Title: Delivery
 * Author: Jerry.Chen
 * Date: 2015-03-01
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DetailView = require('../waybill/waybilldetail');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	var DataSet = require("./deliveryquery-ds");
	
	var deliveryDs = DataSet.deliveryDs;
	deliveryDs.recordClass('com.chenlai.cloud.tms.delivery.Delivery');
	deliveryDs.queryUrl('/cl-restapi/delivery/find.do');
	deliveryDs.submitUrl('/cl-restapi/delivery/update.do');
	
	//设置默认时间为当天00：00:00；
	datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	//设置默认时间为当天23:59:59；
	dateend= new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);
	
	var deliveryCriteria = DataSet.deliveryCriteria;
	deliveryCriteria.getField('deliveryTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	deliveryCriteria.insertRecord();
	deliveryCriteria.setFieldValue('deliveryTime', datestart, 0);
	deliveryCriteria.setFieldValue('deliveryTime',dateend, 1);
	
	var deliveryDetailDs = DataSet.deliveryDetailDs;
	var stockDs = DataSet.stockDs;
	var feesDs = DataSet.feesDs;
	var dsdeliveryNo = DataSet.dsdeliveryNo;
	var dsdeliveryNoCriteria = DataSet.dsdeliveryNoCriteria; 
	
	var stockCriteria = DataSet.stockCriteria;
	stockCriteria.getField('etd').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	stockCriteria.insertRecord();
	stockCriteria.setFieldValue('etd', datestart, 0);
	stockCriteria.setFieldValue('etd',dateend, 1);
	
	var customerDs = DataSet.customerDs;
	customerDs.queryUrl('/cl-restapi/stock/getcustomer.do');
	customerDs.query();

	
	var skipTextareaChange = false;
	stockCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "wayBillNos") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(stockCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('运单最多输入500行');
   		   });
   	   }
    });
	
	// 目的地数据集
	var destinationDs = DataSet.destinationDs;
	destinationDs.queryUrl("/cl-restapi/dynamicentity/query.do");
	destinationDs.query({bocode:'pub_destination'});
	
	// 运单详情弹出框
	DataSet.showPage = function(){
		var wayBillNo = deliveryDetailDs.getFieldValue('wayBillNo');
		dialogDeliveryDetail.hide();
		DetailView.showPage(wayBillNo, 1,function(){
			dialogDeliveryDetail.show();
		});
	};
	
	DataSet.limitDeleteRecord = function(){
		Clui.show('该运单已签收，无法删除！');
	};
	
	var deleteWayBillNos = [];
	DataSet.saveDeleteRecord = function(wayBillNo){
		deleteWayBillNos.push(wayBillNo);
		console.log(deleteWayBillNos);
	};
	
	DataSet.emptyDeleteRecord = function(wayBillNo){
		deleteWayBillNos.splice(0,deleteWayBillNos.length);
		console.log(deleteWayBillNos);
	};
	
	// 送货详情弹出框
	var dialogDeliveryDetail = Clui.createDialog({
		title: '送货详情',
		contentId: 'dialogDeliveryDetail',
		width: '80%',
        height: 470,
        buttons:[],
        cancel:function(){
        	DataSet.emptyDeleteRecord();
        	events.doDeliveryQuery();
        }
	});
	
	// 库存查询弹出框
	var dialogStockQuery = Clui.createDialog({
		title: '库存查询',
		contentId: 'dialogStockQuery',
		width: '80%',
        height: 470,
        buttons:[],
        cancel:function(){
        	dialogDeliveryDetail.show();
        }
	});
	
	// 弹出送货详情页
	DataSet.showDeliveryDetailPage = function(){
		dialogDeliveryDetail.show();
	};
	
	// 弹出库存查询页
	DataSet.showStockQueryPage = function(){
		stockDs.dataList(null);
		dialogDeliveryDetail.hide();
		events.doStockClear();
		dialogStockQuery.show();
	};
	
	
	var events = {
			
			// 编辑修改送货信息
			updateDelivery:function(){
				if (deliveryDs.confirm()){
					// 设置送货明细和费用明细子数据集的值
					deliveryDs.setFieldValue('deliveryDetails',deliveryDetailDs.dataList());
					deliveryDs.setFieldValue('deliveryFees',feesDs.dataList());
					var deleteWayBillNoStr = deleteWayBillNos.join(",");
					deliveryDs.submit({deleteWayBillNos:deleteWayBillNoStr}).done(function(model){
						if(!model) { 
					        return;
					    }
						DataSet.emptyDeleteRecord();
						dialogDeliveryDetail.close();
						Clui.alert(model.extraInfo.success);
					});
				}
			},
			
			// 选择库存到送货信息
			addDeliveryDetail:function(){
				var deliveryDetails = stockDs.selectedRecords();
				if(deliveryDetails == null || deliveryDetails.length==0){
					 Clui.show('请从库存中选择货物!');
					 return;
				 }
				$.each(deliveryDetails,function(key,obj) {
					deliveryDetailDs.appendRecord();
					deliveryDetailDs.setFieldValue('wayBillNo',obj.wayBillNo);
					deliveryDetailDs.setFieldValue('wayBillState',obj.wayBillState);
					deliveryDetailDs.setFieldValue('goodsName',obj.goodsName);
					deliveryDetailDs.setFieldValue('receiverDestination',obj.receiverDestination);
					deliveryDetailDs.setFieldValue('senderCustomer',obj.senderCustomer);
					deliveryDetailDs.setFieldValue('receiverCustomer',obj.receiverCustomer);
					deliveryDetailDs.setFieldValue('receiver',obj.receiver);
					deliveryDetailDs.setFieldValue('receiverTel',obj.receiverTel);
					deliveryDetailDs.setFieldValue('receiverAddress',obj.receiverAddress);
					deliveryDetailDs.setFieldValue('goodsArrivalDate',obj.goodsArrivalDate);
					deliveryDetailDs.setFieldValue('quantity',obj.currStock);
					deliveryDetailDs.setFieldValue('weight',obj.weight);
					deliveryDetailDs.setFieldValue('volume',obj.volume);
					deliveryDetailDs.setFieldValue('billDetailId',obj.billDetailId);
					deliveryDetailDs.confirm();
					console.log(obj);
				});
				dialogStockQuery.close();
				dialogDeliveryDetail.show();
			},
			
			// 查询方法
			doDeliveryQuery:function(){
				
				$('body').showLoading();
				
				if(deliveryCriteria.confirm()){
					deliveryDs.query(deliveryCriteria.getRecord()).done(function(){
						$('body').hideLoading();
					});
				}
			},
			
			// 查询条件清空方法
			doCriteriaClear:function(){
				deliveryCriteria.cancel();
				deliveryCriteria.insertRecord();
				
				//设置默认时间为当天00：00:00；
				datestart = new Date();
				datestart.setHours(0);
				datestart.setMinutes(0);
				datestart.setSeconds(0);
				//设置默认时间为当天23:59:59；
				dateend= new Date();
				dateend.setHours(23);
				dateend.setMinutes(59);
				dateend.setSeconds(59);
				
				deliveryCriteria.setFieldValue('deliveryTime', datestart, 0);
				deliveryCriteria.setFieldValue('deliveryTime',dateend, 1);
			},
			
			// 点击修改按钮,启用相关控件
			doModifyEnable:function(){
				deliveryDs.readOnly(false);				
				deliveryDetailDs.readOnly(false);
				
				var deliveryNo = deliveryDs.getFieldValue("deliveryNo");
				dsdeliveryNoCriteria.setFieldValue("deliveryNo",deliveryNo);
				dsdeliveryNoCriteria.setFieldValue("confirmType",7);				
				dsdeliveryNo.queryUrl('/cl-restapi/cashinoutconfirm/finddeliveryno.do');
				dsdeliveryNo.query(dsdeliveryNoCriteria.getRecord()).done(function(data){
					var datas = data.main;
					if(datas.length>0){
					  for(var i in datas){
						if(deliveryNo===datas[i].outBillNo){
							feesDs.readOnly(true);
							break;
						}						
					  }
					}else{
						feesDs.readOnly(false);
						$("#btnAddFee").removeAttr("disabled");
					}												
				});	
				
				$("#btnSave").removeAttr("disabled");
				$("#btnShowStockQuery").removeAttr("disabled");
			},
			
			// 增加一项费用
			addFeeRow:function(){
				DataSet.feesDs.appendRecord();
			},
			
			// 查询库存
			doStockQuery:function(){
				DataSet.stockDs.query(stockCriteria.getRecord());
			},
			
			// 清空库存查询条件
			doStockClear:function(){
				stockCriteria.cancel();
				stockCriteria.insertRecord();
				
				//设置默认时间为当天00：00:00；
				datestart = new Date();
				datestart.setHours(0);
				datestart.setMinutes(0);
				datestart.setSeconds(0);
				//设置默认时间为当天23:59:59；
				dateend= new Date();
				dateend.setHours(23);
				dateend.setMinutes(59);
				dateend.setSeconds(59);
				
				stockCriteria.setFieldValue('etd', datestart, 0);
				stockCriteria.setFieldValue('etd',dateend, 1);
			},
			
			// 关闭送货详情弹出框
			closeDialog:function(){
				DataSet.emptyDeleteRecord();
				dialogDeliveryDetail.close();
				events.doDeliveryQuery();
			},
			
			//送货清单报表打印
			printreport: function(){
				var ds = {};
				var dtl = [];
				var fee = [];
				
				Utils.clone(ds, deliveryDs.dataList()[0]);
				Utils.clone(dtl, deliveryDetailDs.dataList())
				Utils.clone(fee, feesDs.dataList())
				
				var amount = 0;
				for(var f in fee){
					amount += fee[f].amount;
				}
				ds.otherfee = amount;
				var userName = DataSet.userDs.lookup('userId',deliveryDs.getFieldValue('creator') , 'userName');
				ds.receivercity = userName;
				
				for(var i in ds){
					var toString = Object.prototype.toString;
					if(toString.call(ds[i]) !== '[object Array]' && toString.call(ds[i]) !== '[object Object]'){
						for(var k = dtl.length - 1; k >= 0; k--){
							dtl[k][i] = ds[i];
						}
					}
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
				}
				BizCommonUtils.printReport({'view_delivery': dtl}, user.tenantId, '送货清单');
			}
						
	};

	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.doDeliveryQuery, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.doCriteriaClear, actionCode: 'query'},
		
		{selector: '#btnModify', evt:'click', func:events.doModifyEnable, actionCode: 'edit'},
		{selector: '#btnAddFee', evt:'click', func:events.addFeeRow, actionCode: 'edit'},
		{selector: '#btnShowStockQuery', evt:'click', func:DataSet.showStockQueryPage, actionCode: 'edit'},
		{selector: '#btnStockQuery', evt:'click', func:events.doStockQuery, actionCode: 'edit'},
		{selector: '#btnStockClear', evt:'click', func:events.doStockClear, actionCode: 'edit'},
		{selector: '#btnConfirmAdd', evt:'click', func:events.addDeliveryDetail, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:events.updateDelivery, actionCode: 'edit'},
		{selector: '#btnClose', evt:'click', func:events.closeDialog, actionCode: 'query'},
		{selector: '#btnPrint', evt:'click', func:events.printreport, actionCode: 'query'},
	];
	
	BizCommonUtils.createAction('st_deliveryquery', actions);
	        	
	window.filterDestination = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};	
	
	window.filterCustomer = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};	
	
	Utils.autoPageSize();
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});
