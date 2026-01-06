/*
 * Title: 派件监控
 * Author: hardy.cui
 * Date: 2015-08-27
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		Cache = require("bizcommon").bizcache,
		DataSet = require('./dispatch-ds');
	var ENI = require('common').ENI;

	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	
	var dsDispatchCount = DataSet.dsDispatchCount,
		dsCriteria = DataSet.dsCriteria,
		dsDispatchDetail = DataSet.dsDispatchDetail;
	
	//  到件监控url
	dsDispatchCount.queryUrl('/cl-restapi/monitor/contrast/dispatch/count/find.do');
	dsDispatchDetail.queryUrl('/cl-restapi/monitor/contrast/dispatch/count/finddetail.do');
	//	用户数据，用作过滤条件
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;
	// 到件扫描时间
	dsCriteria.getField('arriveDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	// 派件扫描时间
	dsCriteria.getField('dispatchDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsCriteria.insertRecord();
	dsCriteria.autoShowError(false);
	//	设置默认值
	setDefaultValue();
	function setDefaultValue(){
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
		//设置默认时间为当天00：00:00；
		var dispatchStartDate = new Date();
		dispatchStartDate.setHours(0);
		dispatchStartDate.setMinutes(0);
		dispatchStartDate.setSeconds(0);
		dsCriteria.setFieldValue('dispatchDate',dispatchStartDate,0);
		//设置默认时间为当天23：59:59；
		var dispatchEndDate = new Date();
		dispatchEndDate.setHours(23);
		dispatchEndDate.setMinutes(59);
		dispatchEndDate.setSeconds(59);
		dsCriteria.setFieldValue('dispatchDate', dispatchEndDate, 1);
	}
	// 事件组
	var events = {
		query: function(){
			if(dsCriteria.confirm()){
				// 获取查询时间段值
				var arriveStartDate = dsCriteria.getFieldValue("arriveDate",0).getTime();
				var arriveEndDate = dsCriteria.getFieldValue("arriveDate",1).getTime();
				var dispatchStartDate = dsCriteria.getFieldValue("dispatchDate",0).getTime();
				var dispatchEndDate = dsCriteria.getFieldValue("dispatchDate",1).getTime();
				if(arriveStartDate > arriveEndDate || dispatchStartDate > dispatchEndDate){
					Clui.show("扫描时间开始时间不能大于结束时间！");
					return;
				}
				if((arriveEndDate-arriveStartDate)/(24*60*60*1000)>31 || (dispatchEndDate-dispatchStartDate)/(24*60*60*1000)>31){
					Clui.show("扫描时间查询跨度不能超过一个月！");
					return;
				}
				$('body').showLoading();
				dsDispatchCount.query(
						{"branchCode":branchCode,"arriveDate":dsCriteria.getFieldValue("arriveDate"),"dispatchDate":dsCriteria.getFieldValue("dispatchDate")}
				).done(function(result){
					console.log(result);
					$('body').hideLoading();
				});
			}
		},
		cancel: function(){
			dsDispatchCount.dataList(null);
			dsCriteria.deleteRecord();
			setDefaultValue();
		},
		exportExcel: function(){
			var rows = dsDispatchCount.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '派件监控扫描统计数据.xlsx', data = dsDispatchCount.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		exportDetailExcel: function(){
			var rows = dsDispatchDetail.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '派件监控扫描明细数据.xlsx', data = dsDispatchDetail.exportCsv(true, true);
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
	BizCommonUtils.createAction("d_dispatch_monitor", actions);
	/**
	 * 到件监控扫描详情
	 */
	window.showDispatchDetail = function(type){
		//获得当前行数据
		var rowDataObj = dsDispatchCount.getRecord();
		var count=0;
		var scanType;
		switch(type){
			case 'ARRIVE': 
				scanType='1';
				dsDispatchDetail.getField('preOrNextStation').label('上一站');
				dsDispatchDetail.getField("preOrNextStation").lookup().dataset("dsBranch");
				count = rowDataObj.arriveQuantity;
				break;
			case 'DISPATCH': 
				scanType='2';
				dsDispatchDetail.getField('preOrNextStation').label('派件员');
				dsDispatchDetail.getField("preOrNextStation").lookup().dataset("dsUser");
				count = rowDataObj.dispatchQuantity;
				break;
			case 'ONLYARRIVE': 
				scanType='3';
				dsDispatchDetail.getField('preOrNextStation').label('上一站');
				dsDispatchDetail.getField("preOrNextStation").lookup().dataset("dsBranch");
				count = rowDataObj.onlyArriveQuantity;
				break;
			case 'ONLYDISPATCH': 
				scanType='4';
				dsDispatchDetail.getField('preOrNextStation').label('派件员');
				dsDispatchDetail.getField("preOrNextStation").lookup().dataset("dsUser");
				count = rowDataObj.onlyDispatchQuantity;
			break;
		}
		if(count == 0){
			return;
		}
		$('body').showLoading();
		dsDispatchDetail.query({"branchCode":branchCode,"arriveDate":dsCriteria.getFieldValue("arriveDate"),
								"dispatchDate":dsCriteria.getFieldValue("dispatchDate"),"scanType":scanType}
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