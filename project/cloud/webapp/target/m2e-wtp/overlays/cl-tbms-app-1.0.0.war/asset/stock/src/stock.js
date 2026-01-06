/**
 * Title: Stock
 * Author: Jerry.Chen
 * Date: 2015-01-30
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Utils = require("utils"),
	Filesystem = require('filesystem'),
	Clui = require("clui"),
	DataSet = require("./stock-ds"),
	DetailView = require('../../waybill/src/waybilldetail');
	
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
	receiverBranchCriteria.setFieldValue('etd', datestart, 0);
	receiverBranchCriteria.setFieldValue('etd',dateend, 1);
	
	DataSet.showPage = function(){
		var wayBillNo = dsSenderBranchStock.getFieldValue('wayBillNo');
		DetailView.showPage(wayBillNo, 1);
	};
	
	var events = {
			
			// 寄货库存查询事件
			doSenderBranchQuery:function(){
				dsSenderBranchStock.query(senderBranchCriteria.getRecord());
			},
			
			// 到货库存查询事件
			doReceiverBranchQuery:function(){
				dsReceiverBranchStock.query(receiverBranchCriteria.getRecord());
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
			},
			
			//导出寄货库存信息
			senderBranchDataExport: function(e){
				Filesystem.init();
			    Filesystem.done = function(root){
			    	var fileName = '寄货库存信息.csv', data = dsSenderBranchStock.exportCsv(true, true);
			    	console.log(data);
			    	this.writeFile(fileName,data,'text/csv');
			    	var downUrl = root+'/'+fileName;
			    	Clui.exports(downUrl);
			    };
			},
			
			//导出到货库存信息
			receiverBranchDataExport: function(e){
				Filesystem.init();
			    Filesystem.done = function(root){
			    	var fileName = '到货库存信息.csv', data = dsReceiverBranchStock.exportCsv(true, true);
			    	console.log(data);
			    	this.writeFile(fileName,data,'text/csv');
			    	var downUrl = root+'/'+fileName;
			    	Clui.exports(downUrl);
			    };
			}
	};
	
	//点击事件
	var eventMap = {
		"#btnStockSenderBranchQuery click":events.doSenderBranchQuery,
		"#btnStockSenderBranchClear click":events.doSenderBranchCriteriaClear,
		"#btnStockReceiverBranchQuery click":events.doReceiverBranchQuery,
		"#btnStockReceiverBranchClear click":events.doReceiverBranchCriteriaClear,
		"#btnStockSenderBranchExport click":events.senderBranchDataExport,
		"#btnStockReceiverBranchExport click":events.receiverBranchDataExport,
	}
	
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
	
	//启用事件
	Utils.fireEvent(eventMap);
	
	jslet.ui.install(null,parent.globalModule.pageDone);
	
	Utils.autoPageSize(40);
});
