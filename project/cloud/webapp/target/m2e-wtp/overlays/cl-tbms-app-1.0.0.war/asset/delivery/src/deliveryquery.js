/**
 * Title: Delivery
 * Author: Jerry.Chen
 * Date: 2015-03-01
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Utils = require("utils"),
	Clui = require("clui"),
	DetailView = require('../../waybill/src/waybilldetail');
	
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
   		   skipTextareaChange = Utils.limitTextAreaLines(stockCriteria,fieldName,skipTextareaChange,function(){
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
	
	// 送货详情弹出框
	var dialogDeliveryDetail = Clui.createDialog({
		title: '送货详情',
		contentId: 'dialogDeliveryDetail',
		width: '80%',
        height: 470,
        buttons:[],
        cancel:function(){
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
		dialogDeliveryDetail.hide();
		dialogStockQuery.show();
	};
	
	
	var events = {
			
			// 编辑修改送货信息
			updateDelivery:function(){
				if (deliveryDs.confirm()){
					// 设置送货明细和费用明细子数据集的值
					deliveryDs.setFieldValue('deliveryDetails',deliveryDetailDs.dataList());
					deliveryDs.setFieldValue('deliveryFees',feesDs.dataList());
					deliveryDs.submit().done(function(model){
						dialogDeliveryDetail.close();
						Clui.alert(model.extraInfo.success);
					}).fail(function(model){
						Clui.alert(model.errorMessage,null,'error');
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
					console.log(obj);
				});
				dialogStockQuery.close();
				dialogDeliveryDetail.show();
			},
			
			// 查询方法
			doDeliveryQuery:function(){
				deliveryDs.query(deliveryCriteria.getRecord());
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
				feesDs.readOnly(false);
				deliveryDetailDs.readOnly(false);
				
				$("#btnSave").removeAttr("disabled");
				$("#btnAddFee").removeAttr("disabled");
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
				dialogDeliveryDetail.close();
				events.doDeliveryQuery();
			}
			
	};
	
	//点击事件
	var eventMap = {
		"#btnSearch click":events.doDeliveryQuery,
		"#btnCancel click":events.doCriteriaClear,
		"#btnModify click":events.doModifyEnable,
		"#btnAddFee click":events.addFeeRow,
		"#btnShowStockQuery click":DataSet.showStockQueryPage,
		"#btnStockQuery click":events.doStockQuery,
		"#btnStockClear click":events.doStockClear,
		"#btnConfirmAdd click":events.addDeliveryDetail,
		"#btnSave click":events.updateDelivery,
		"#btnClose click":events.closeDialog,
	}
	
	//启用事件
	Utils.fireEvent(eventMap);
	
	jslet.ui.install(null,parent.globalModule.pageDone);
	
	Utils.autoPageSize();
});
