/**
 * Title:生成月结单
 * Author: Summer.Wu
 * Date: 2015-04-10
 */
define(function(require){
	
	// 引入所需要的第三方包
	var Clui = require("clui"), 
		$ = require('$'),
		jslet = require("jslet-ui"), 
		Utils = require("common").utils,
		moment = require('moment'),
		DetailView = require('../waybill/waybilldetail'),
		DataSet = require("./createmonthlybill-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
	
	var user = Utils.getUser();
	
	var dsDataCriteria = DataSet.dsDataCriteria,
		dsPrintInfo = DataSet.dsPrintInfo,
		dsWayBill = DataSet.dsWayBill;
	
	//查询一次就记录一次查询条件里面的数据
	var criteriaData = [];
	
	// 创建网点数据集
	var	dsBranch = DataSet.dsBranch;
	// 创建目的地数据集
	var dsDestination = DataSet.destinationDs;
	
	//设置默认时间
	var setDefaultDate = function(){
		//设置默认时间为前一个月23:59:59；
		eta= new Date();
		eta.setHours(0);
		eta.setMinutes(0);
		eta.setSeconds(0);
		eta.setMonth(eta.getMonth()-1);
		dsDataCriteria.setFieldValue('sendDate', eta, 0);
		//设置默认时间为当天00：00:00；
		var etd = new Date();
		etd = new Date();
		etd.setHours(23);
		etd.setMinutes(59);
		etd.setSeconds(59);
		dsDataCriteria.setFieldValue('sendDate', etd, 1);
		var eta = new Date();
		
	};
	setDefaultDate();
	
	dsWayBill.recordClass("com.chenlai.cloud.tms.waybill.WayBill");
	dsWayBill.queryUrl("/cl-restapi/monthlybillmanage/findwaybill.do");
	
	/**
	 * 事件组
	 */
	var events = {
		query : function() {
				var doneEvent = dsWayBill.query(dsDataCriteria.getRecord());
				if (doneEvent) {
					$('body').showLoading();
					doneEvent.done(function(result) {
						criteriaData = dsDataCriteria.getRecord();
						if (result && result.main) {
						console.log("查询成功！");
						}
						$('body').hideLoading();
					})
				}
		},
		
		cancel : function(){
			dsDataCriteria.deleteRecord();
			setDefaultDate();
		},
		
		//导出
		dsTableExports: function(e){
			var time= moment().format("YYYYMMDDHHmmss"); 
			var fileName = time + '月结单.xlsx', data = dsPrintInfo.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		
		submit : function(){
			var map = {};
			var selectData = dsWayBill.selectedRecords();
			if(!selectData){
				Clui.show("请选择记录后再进行生成操作",null,"warning");
				return;
			}else if(selectData.length == 0){
				Clui.show("请选择记录后再进行生成操作",null,"warning");
				return;
			}
			$.each(selectData, function(key, value) {
				if(value.senderCustomer){
					var customer = value.senderCustomer;
					var senderTel = value.senderTel;
					var mapIndex = customer+"_"+senderTel;
					if(map[mapIndex]){	//为真,说明有这个客户了
						if(value.prepaidAmount > 0){
							map[mapIndex] = Utils.accAdd(map[mapIndex], value.prepaidAmount);	//累加
						}else{
							map[mapIndex] = 0;
						}
					}else{
						if(value.prepaidAmount > 0){
							map[mapIndex] = value.prepaidAmount;
						}else{
							map[mapIndex] = 0;
						}
					}
				}
			});
			
			$("#content").empty();
			for(var key in map){	//动态添加客户与回付金额的信息
				var hiderow = $("#hiderow").clone();
				hiderow.attr("hidden",false);
				var customerNameTemp = new Array();
				customerNameTemp = key.split("_");
				$("[name='customerName']",hiderow).text(customerNameTemp[0]);
				$("[name='monthlyAmountTotal']",hiderow).text(map[key]);
				$("#content").append(hiderow);
			}
			confirmDialog.show();
		},
		
		dialogSumbit : function(){
					var doneEvent = dsWayBill.submitSelected("/cl-restapi/monthlybillmanage/save.do");
					if(doneEvent){
						doneEvent.done(function(result) {
							if(!result) { 
						        return;
						    }
							confirmDialog.close();
							var extraInfo = result.extraInfo;
							if(extraInfo){
								$("#successContent").empty();
								for(var key in extraInfo){	//动态添加客户与月结金额的信息
									if(key == 'insertEntityList'){
										continue;
									}
									var sendcus = key.split("_");
									var hiderow = $("#successhiderow").clone();
									hiderow.attr("hidden",false);
									$("[name='customerName']",hiderow).text(sendcus[0]);
									$("[name='monthlyBillNo']",hiderow).text(extraInfo[key]);
									$("#successContent").append(hiderow);
								}
								dsWayBill.query(criteriaData);
								dsPrintInfo.dataList(extraInfo.insertEntityList);
								successDialog.show();
							}else{
								Clui.alert(result.errorMessage,null,"warning");
							}
						})
					}
		},
		
		closeDialog : function(){
			confirmDialog.close();
		},
		dataPrint : function(){
			var monthlyBillNo;
			var url = '/cl-restapi/monthlybillmanage/printdata.do';
			for(var key in dsPrintInfo._dataList){
				monthlyBillNo = dsPrintInfo._dataList[key].monthlyBillNo;
				var settings={"monthlyBillNo" : monthlyBillNo};
				Utils.ajax({
					url : url,
					dataJson:settings,
					successHandler : function(data) {
						var dtl = data.main;
						for (var int = 0; int < dtl.length; int++) {
							dtl[int].receiverDestination =  user.tenantName;
							dtl[int].receiverBranchName = dsBranch.lookup("branchCode",dtl[int].receiverBranchName,"branchName");
							dtl[int].receiverDestinationName = dsDestination.lookup("destinationCode",dtl[int].receiverDestinationName,"destinationName");
						}
						
						BizCommonUtils.printReport({'view_monthlybill': dtl},user.tenantId, '月结清单');
					}
				});
			}
			
		}
	}
	
	/**
	 * 动态给按钮加事件
	 */
	var actions =  [
	        		{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: ''},
	        		{selector: '#btnSearch', evt:'click', func:events.query, actionCode: 'monthlybill_create_query'},
	        		{selector: '#btnDialogConfirm', evt:'click', func:events.dialogSumbit, actionCode: 'monthlybill_create_edit'},
	        		{selector: '#btnDialogCancel', evt:'click', func:events.closeDialog, actionCode: ''},
	        		{selector: '#btnSubmit', evt:'click', func:events.submit, actionCode: 'monthlybill_create_edit'},
	        		{selector: '#btnexport', evt:'click', func:events.dsTableExports, actionCode: 'monthlybill_create_query'},
	        		{selector: '#btnPrint', evt:'click', func:events.dataPrint, actionCode: 'monthlybill_create_query'}
	        	];
	
	BizCommonUtils.createAction('fin_monthlybill_create', actions);
	
	// 监听
	dsWayBill.datasetListener(doDatasetEvent);

	// 选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
			if (this.selected()) {
				countMonthlFee();
			} else {
				countMonthlFee();
			}
		}
	}
	
	//合计金额
	var monthlyTotalFee = 0;
	function countMonthlFee(){
		var selectData = dsWayBill.selectedRecords();
		var count = 0;
		$.each(selectData, function(key, value) {
			if(value.prepaidAmount > 0){
				count = Utils.accAdd(count, value.prepaidAmount);
			}
		})
		$('#monthlyAmount').text(count);
		monthlyTotalFee = count;
	}
	
	
	//创建提交弹出框
	var confirmDialog = Clui.createDialog({
		title : '月结单确认',
		contentId : 'confirmDialog',
		width : 350,
		height : 220,
		buttons: []
	});
	
	// 创建弹出窗
	var successDialog = Clui.createDialog({
		title : '月结单',
		contentId : 'successDialog',
		width : 350,
		height : 220,
		buttons: []
	});
	
	window.showWayBillAction = function(wayBillNo){
		DetailView.showPage(wayBillNo, 1);
};
	
	Utils.autoPageSize(100);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});