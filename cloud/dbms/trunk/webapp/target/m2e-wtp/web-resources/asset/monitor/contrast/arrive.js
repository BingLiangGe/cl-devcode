/*
 * Title: 到件监控
 * Author: hardy.cui
 * Date: 2015-08-25
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		Cache = require("bizcommon").bizcache,
		DataSet = require('./arrive-ds');
	var ENI = require('common').ENI;
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var dsArriveCount = DataSet.dsArriveCount,
		dsCriteria = DataSet.dsCriteria,
		dsArriveDetail = DataSet.dsArriveDetail;
	
	//  到件监控url
	dsArriveCount.queryUrl('/cl-restapi/monitor/contrast/arrive/count/find.do');
	dsArriveDetail.queryUrl('/cl-restapi/monitor/contrast/arrive/count/finddetail.do');
	//	用户数据，用作过滤条件
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;
	dsCriteria.getField('receiverDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsCriteria.getField('arriveDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsCriteria.insertRecord();
	dsCriteria.autoShowError(false);
	//	设置默认值
	setDefaultValue();
	function setDefaultValue(){
		//设置默认时间为当天00：00:00；
		var receiverStartDate = new Date();
		receiverStartDate.setHours(0);
		receiverStartDate.setMinutes(0);
		receiverStartDate.setSeconds(0);
		dsCriteria.setFieldValue('receiverDate',receiverStartDate,0);
		//设置默认时间为当天23：59:59；
		var receiverEndDate = new Date();
		receiverEndDate.setHours(23);
		receiverEndDate.setMinutes(59);
		receiverEndDate.setSeconds(59);
		dsCriteria.setFieldValue('receiverDate', receiverEndDate, 1);
		//设置默认时间为当天00：00:00；
		var arriveStartDate = new Date();
		arriveStartDate.setHours(0);
		arriveStartDate.setMinutes(0);
		arriveStartDate.setSeconds(0);
		dsCriteria.setFieldValue('arriveDate',arriveStartDate,0);
		//设置默认时间为当天23：59:59；
		var arriveEndDate = new Date();
		arriveEndDate.setHours(23);
		arriveEndDate.setMinutes(59);
		arriveEndDate.setSeconds(59);
		dsCriteria.setFieldValue('arriveDate', arriveEndDate, 1);
	}
	// 事件组
	var events = {
		query: function(){
			if(dsCriteria.confirm()){
				// 获取查询时间段值
				var receiverStartDate = dsCriteria.getFieldValue("receiverDate",0).getTime();
				var receiverEndDate = dsCriteria.getFieldValue("receiverDate",1).getTime();
				var arriveStartDate = dsCriteria.getFieldValue("arriveDate",0).getTime();
				var arriveEndDate = dsCriteria.getFieldValue("arriveDate",1).getTime();
				if(receiverStartDate > receiverEndDate || arriveStartDate > arriveEndDate){
					Clui.show("扫描时间开始时间不能大于结束时间！");
					return;
				}
				if((receiverEndDate-receiverStartDate)/(24*60*60*1000)>31 || (arriveEndDate-arriveStartDate)/(24*60*60*1000)>31){
					Clui.show("扫描时间查询跨度不能超过一个月！");
					return;
				}
				$('body').showLoading();
				dsArriveCount.query(
						{"branchCode":branchCode,"receiverDate":dsCriteria.getFieldValue("receiverDate"),"arriveDate":dsCriteria.getFieldValue("arriveDate")}
				).done(function(result){
					console.log(result);
					$('body').hideLoading();
				});
			}
		},
		cancel: function(){
			dsArriveCount.dataList(null);
			dsCriteria.deleteRecord();
			setDefaultValue();
		},
		exportExcel: function(){
			var rows = dsArriveCount.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '到件监控扫描统计数据.xlsx', data = dsArriveCount.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		exportDetailExcel: function(){
			var rows = dsArriveDetail.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '到件监控扫描明细数据.xlsx', data = dsArriveDetail.exportCsv(true, true);
			ENI.exports(data, fileName);
		}
	};
	
	//	根据权限加载按钮时间
	var actions =  [
	    {selector: '#btnQuery', evt:'click', func:events.query, actionCode: 'query'},
	    {selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'query'},
	    {selector: '#btnExportExcel', evt:'click', func:events.exportExcel, actionCode: 'edit'},
	    {selector: '#btnTransitBillDetailExport', evt:'click', func:events.exportDetailExcel, actionCode: 'edit'}
	];
	BizCommonUtils.createAction("d_arrive_monitor", actions);
	/**
	 * 到件监控扫描详情
	 */
	window.showArriveDetail = function(type){
		//获得当前行数据
		var rowDataObj = dsArriveCount.getRecord();
		var count=0;
		var scanType;
		switch(type){
			case 'RECEIVER': scanType='1';count = rowDataObj.receiverQuantity; break;
			case 'ARRIVE': scanType='2';count = rowDataObj.arriveQuantity; break;
			case 'ONLYRECEIVER': scanType='3';count = rowDataObj.onlyReceiverQuantity; break;
			case 'ONLYARRIVE': scanType='4';count = rowDataObj.onlyArriveQuantity; break;
		}
		if(count == 0){
			return;
		}
		$('body').showLoading();
		dsArriveDetail.query({"branchCode":branchCode,"receiverDate":dsCriteria.getFieldValue("receiverDate"),
								"arriveDate":dsCriteria.getFieldValue("arriveDate"),"scanType":scanType}
						).done(function(result){
							transitBillDetailDialog.show();
							$('body').hideLoading();
						});
		
	}
	// 到件扫描详情弹出框
	var transitBillDetailDialog = Clui.createDialog({
		title: '扫描明细',
		contentId: 'transitBillDetailDialog',
		width: '80%',
        height: 400,
        buttons:[]
	});
	// 页面表格自适应高度
	Utils.autoPageSize(160);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});