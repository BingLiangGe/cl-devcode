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
		Cache=require("bizcommon").bizcache,
		DataSet = require("./signmonitor-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	var ENI = require('common').ENI;
	
	var senderQueryDs = DataSet.senderQueryDs;
	var deliverQueryDs = DataSet.deliverQueryDs;
	var senderDs = DataSet.senderDs;
	var deliverDs = DataSet.deliverDs;
	var senderCustomerDs = DataSet.senderCustomerDs;
	var deliverCustomerDs = DataSet.deliverCustomerDs;
	
	senderDs.queryUrl('/cl-restapi/signmonitor/query.do');
	deliverDs.queryUrl('/cl-restapi/signmonitor/query.do');
	
	var customerDataList;
	var _innerCode = user.innerCode;
	var _branchCode = user.branchCode;
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		customerDataList = data;	//所有客户的数组，用于下面过滤客户
    		initCustomer();
    	}
    });	
	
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
				senderQueryDs.cancel(); 
				initQueryCondition();
				initCustomer("s");
			}else if(cutTab == 1){
				deliverQueryDs.cancel();
				initQueryCondition();
				initCustomer("d");
			}
		},
		
		//导出方法
		doTableExports: function(){
			var fileName; 
			var data;
			
			//cutTab == 0为寄件 cutTab == 1为派件
			if(cutTab == 0){
				fileName = '寄件网点签收监控.xlsx', 
				data = senderDs.exportCsv(true, true);
			}else if(cutTab == 1){
				fileName = '派件网点签收监控.xlsx', 
				data = deliverDs.exportCsv(true, true);
			}
			ENI.exports(data, fileName);
		},
		
		doDetailExports: function(){
			var fileName = '签收监控运单明细.xlsx';
			var data = dsWayBill.exportCsv(true, true);
			ENI.exports(data, fileName);
		}
	};
	
	function initQueryCondition(){
		//设置默认的查询时间
		var startTime = moment().hour(0).minute(0).second(0).subtract(7, 'day').format("YYYY-MM-DD HH:mm:ss");

		var endTime= moment().hour(23).minute(59).second(59).format("YYYY-MM-DD HH:mm:ss");
		
		//将默认时间绑定到field上
		senderQueryDs.setFieldValue('senderTime', Utils.newDate(startTime), 0);
		senderQueryDs.setFieldValue('senderTime',Utils.newDate(endTime), 1);
		
		deliverQueryDs.setFieldValue('arrivedTime', Utils.newDate(startTime), 0);
		deliverQueryDs.setFieldValue('arrivedTime',Utils.newDate(endTime), 1);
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
	
	//当前网点即其下属网点的客户
	function initCustomer(type){
		if(!type || type == "s"){
			senderCustomerDs.dataList(customerDataList);
			senderCustomerDs.fixedFilter('like([branchCode.innerCode], "' + _innerCode + '%")');
			senderCustomerDs.filtered(true);
		}
		if(!type || type == "d"){
			deliverCustomerDs.dataList(customerDataList);
			deliverCustomerDs.fixedFilter('like([branchCode.innerCode], "%")');
			deliverCustomerDs.filtered(true);
		}
	}
	
	senderQueryDs.onFieldChange(function(fldName,fldValue){
		if(fldName == 'senderBranch'){
			if(!fldValue){
				senderCustomerDs.dataList(customerDataList);
				senderCustomerDs.fixedFilter('like([branchCode.innerCode], "' + _innerCode + '%")');
				senderCustomerDs.filtered(true);
			}else{
				senderCustomerDs.dataList(customerDataList);
				senderCustomerDs.fixedFilter('([branchCode]=="'+fldValue+'")');
	    		senderCustomerDs.filtered(true);
			}
		}
	});
	
	deliverQueryDs.onFieldChange(function(fldName,fldValue){
		if(fldName == 'senderBranch'){
			if(!fldValue){
				deliverCustomerDs.dataList(customerDataList);
				deliverCustomerDs.fixedFilter('like([branchCode.innerCode], "%")');
				deliverCustomerDs.filtered(true);
			}else{
				deliverCustomerDs.dataList(customerDataList);
				deliverCustomerDs.fixedFilter('([branchCode]=="'+fldValue+'")');
				deliverCustomerDs.filtered(true);
			}
		}
	});
	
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
		{selector: '#btnQuery', evt:'click', func:events.doAccountQuery, actionCode: 'query'},
		{selector: '#btnClear', evt:'click', func:events.doCriteriaClear, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.doTableExports, actionCode: 'query'},
		{selector: '#btnDetailExport', evt:'click', func:events.doDetailExports, actionCode: 'query'},
	];
	
	BizCommonUtils.createAction('sign_monitor_menu', actions);
	
	Utils.autoPageSize(140);

	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
