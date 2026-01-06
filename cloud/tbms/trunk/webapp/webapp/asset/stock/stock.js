/**
 * Title: Stock
 * Author: Jerry.Chen
 * Date: 2015-01-30
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./stock-ds"),
		_branchCode = Utils.getUser().branchCode,
		DetailView = require('../waybill/waybilldetail');
	
	var ENI = require('common').ENI;
	var menuId = Utils.request('menuId');
	var BizCommonUtils = require('bizcommon').bizutils;
	
	// 构建Tab控件
	var tabPanel = Clui.createTabPanel();
	
	/***********寄货货库存业务************/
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
	
	// 寄货库存数据集表格
	var dsSenderBranchStock = DataSet.dsSenderBranchStock;
	dsSenderBranchStock.recordClass('com.chenlai.cloud.tms.stock.Stock');
	dsSenderBranchStock.queryUrl('/cl-restapi/stock/query.do');
	
	// 寄货库存查询条件集
	var senderBranchCriteria = DataSet.senderBranchCriteria;
	senderBranchCriteria.getField('etd').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	senderBranchCriteria.insertRecord();
	senderBranchCriteria.setFieldValue('etd', datestart, 0);
	senderBranchCriteria.setFieldValue('etd',dateend, 1);
	
	
	/***********到货库存业务************/
	// 到货库存数据集表格
	var dsReceiverBranchStock = DataSet.dsReceiverBranchStock;
	dsReceiverBranchStock.recordClass('com.chenlai.cloud.tms.stock.Stock');
	dsReceiverBranchStock.queryUrl('/cl-restapi/stock/query.do');
	
	// 到货库存查询条件集
	var receiverBranchCriteria = DataSet.receiverBranchCriteria;
	receiverBranchCriteria.getField('etd').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	receiverBranchCriteria.insertRecord();
	receiverBranchCriteria.setFieldValue('etd', new Date(datestart.getTime()), 0);
	receiverBranchCriteria.setFieldValue('etd',new Date(dateend.getTime()), 1);
	
	DataSet.showPage = function(wayBillNo){
		DetailView.showPage(wayBillNo, 1);
	};
	
	var events = {
			
			// 寄货库存查询事件
			doSenderBranchQuery:function(){
				$("body").showLoading();
				var callBack = dsSenderBranchStock.query(senderBranchCriteria.getRecord());
				if(callBack){
					callBack.done(function(){
						$("body").hideLoading();
					});
					callBack.fail(function(){
						$("body").hideLoading();
					});
				}else{
					$("body").hideLoading();
				}
			},
			
			// 到货库存查询事件
			doReceiverBranchQuery:function(){
				if(receiverBranchCriteria.confirm()){
					$("body").showLoading();
					var callBack = dsReceiverBranchStock.query(receiverBranchCriteria.getRecord());
					if(callBack){
						callBack.done(function(){
							$("body").hideLoading();
						});
						callBack.fail(function(){
							$("body").hideLoading();
						});
					}else{
						$("body").hideLoading();
					}
				}
			},
			
			// 寄货库存查询条件清空方法
			doSenderBranchCriteriaClear:function(){
				senderBranchCriteria.cancel();
				senderBranchCriteria.insertRecord();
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
				senderBranchCriteria.setFieldValue('etd', datestart, 0);
				senderBranchCriteria.setFieldValue('etd',dateend, 1);
				senderBranchCriteria.setFieldValue("branchCode",_branchCode);
			},
			
			// 到货库存查询条件清空方法
			doReceiverBranchCriteriaClear:function(){
				receiverBranchCriteria.cancel();
				receiverBranchCriteria.insertRecord();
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
				receiverBranchCriteria.setFieldValue('etd', datestart, 0);
				receiverBranchCriteria.setFieldValue('etd',dateend, 1);
				receiverBranchCriteria.setFieldValue("branchCode",_branchCode);
			},
			
			//导出寄货库存信息
			senderBranchDataExport: function(e){
				var fileName = '寄货库存信息.xlsx', data = dsSenderBranchStock.exportCsv(true, true);
				ENI.exports(data, fileName);
			},
			
			//导出到货库存信息
			receiverBranchDataExport: function(e){
				var fileName = '到货库存信息.xlsx', data = dsReceiverBranchStock.exportCsv(true, true);
				ENI.exports(data, fileName);
			}
	};
	
	
	var actions =  [
		{selector: '#btnStockSenderBranchQuery', evt:'click', func:events.doSenderBranchQuery, actionCode: 'sender_query'},
		{selector: '#btnStockSenderBranchClear', evt:'click', func:events.doSenderBranchCriteriaClear, actionCode: 'sender_query'},
		{selector: '#btnStockSenderBranchExport', evt:'click', func:events.senderBranchDataExport, actionCode: 'sender_query'},
		
		{selector: '#btnStockReceiverBranchQuery', evt:'click', func:events.doReceiverBranchQuery, actionCode: 'receiver_query'},
		{selector: '#btnStockReceiverBranchClear', evt:'click', func:events.doReceiverBranchCriteriaClear, actionCode: 'receiver_query'},
		{selector: '#btnStockReceiverBranchExport', evt:'click', func:events.receiverBranchDataExport, actionCode: 'receiver_query'}
	];
	
	BizCommonUtils.createAction('st_stock', actions);

	        	
	window.filterBranch = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};	
	
	window.filterCustomer = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};	
	
	window.filterDestination = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};	
	
	Utils.autoPageSize(160);
	
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
