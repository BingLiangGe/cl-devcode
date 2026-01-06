/**
 * Title: 签收监控
 * Author: wolf.lang
 * Date: 2015-08-31
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Utils = require("common").utils,
	Clui = require("clui"),
	moment = require('moment'),
	DataSet = require("./signmonitor-ds");
	
	var senderQueryDs = DataSet.senderQueryDs;
	var deliverQueryDs = DataSet.deliverQueryDs;
	var senderDs = DataSet.senderDs;
	var deliverDs = DataSet.deliverDs;
	
	senderDs.queryUrl('/cl-restapi/signmonitor/query.do');
	deliverDs.queryUrl('/cl-restapi/signmonitor/query.do');
	
	initQueryCondition();
	//引入菜单切换
	var cutTab = 0;
	Clui.createTabPanel({
		tabs : '.clui-tab-item',
	}).done(function(tabPanel){
		tabPanel.changeTab = function(n){
			cutTab = n;

			//每选择一次清除数据
			//senderDs.dataList(null);
			//deliverDs.dataList(null);
			
			//cutTab == 0时切换到寄件 cutTab == 1时切换到派件
			if(cutTab == 0){
				$("#senderTable").show();
				$("#deliverTable").hide();
			}
			else if(cutTab == 1){
				$("#senderTable").hide();
				$("#deliverTable").show();
			}
		}
	});
	
	var events = {
		//查询方法
		doAccountQuery:function(){
			//cutTab == 0为寄件 cutTab == 1为派件
			if(cutTab == 0){
				senderDs.query(senderQueryDs.getRecord());
			}else if(cutTab == 1){
				deliverDs.query(deliverQueryDs.getRecord());
			}
		},
		
		// 查询条件清空方法
		doCriteriaClear:function(){
			//cutTab == 0为寄件 cutTab == 1为派件
			if(cutTab == 0){
				senderDs.cancel();
				initQueryCondition();
			}else if(cutTab == 1){
				deliverDs.cancel();
				initQueryCondition();
			}
		},
		
		//导出方法
		doTableExports: function(){
			var fileName = '运输作业单.csv', 
			var data;
			
			//cutTab == 0为寄件 cutTab == 1为派件
			if(cutTab == 0){
				data = senderDs.exportCsv(true, true);
			}else if(cutTab == 1){
				data = deliverDs.exportCsv(true, true);
			}
			Utils.exportsGbkCSV(data, fileName);
		}
	};
	
	function initQueryCondition(){
		//设置默认的查询时间
		startTime = moment().hour(0).minute(0).second(0).subtract(7, 'day').format("YYYY-MM-DD HH:mm:ss");

		endTime= moment().hour(23).minute(59).second(59).format("YYYY-MM-DD HH:mm:ss");
		
		//将默认时间绑定到field上
		senderQueryDs.setFieldValue('senderTime', new Date(startTime), 0);
		senderQueryDs.setFieldValue('senderTime',new Date(endTime), 1);
		
		deliverQueryDs.setFieldValue('arrivedTime', new Date(startTime), 0);
		deliverQueryDs.setFieldValue('arrivedTime',new Date(endTime), 1);
	}
	
	var waybillDialog = Clui.createDialog({
		title: '运单信息',
		contentId: 'waybillDialog',
		width: 800,
        height: 450,
        buttons:[]
	});
	
	var	 dsWayBill = DataSet.dsWayBill; 
	dsWayBill.queryUrl("/cl-restapi/signmonitor/querywaybill.do");
	window.queryWaybillDetail = function(waybillNos){
		if(!waybillNos){
			Clui.show("无运单信息！");
			return;
		}
		var doneEvent = dsWayBill.query({"waybillNos":waybillNos});
		if(doneEvent){
			doneEvent.done(function(){
				waybillDialog.show();
			});
		}
	}
	
	//网点搜索
	window.filterBranch = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};	
	//客户网点搜索
	window.filterCustomer = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};	
	
	var actions =  [
		{selector: '#btAccountQuery', evt:'click', func:events.doAccountQuery, actionCode: 'sign_monitor_query'},
		{selector: '#btnAccountClear', evt:'click', func:events.doCriteriaClear, actionCode: 'sign_monitor_query'},
		{selector: '#btnAccountExport', evt:'click', func:events.doTableExports, actionCode: 'sign_monitor_query'},
	];
	
	Utils.createAction('sign_monitor_menu', actions);
	
	Utils.autoPageSize(140);

	jslet.ui.install(null,parent.globalModule.pageDone);
});
