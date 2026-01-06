/**
 * Title:回付清单生成
 * Author: wolf.lang
 * Date: 2015-04-16
 */
define(function(require){
	
	// 引入所需要的第三方包
	var Clui = require("clui"), 
		$ = require('$'),
		jslet = require("jslet-ui"), 
		Utils = require("common").utils,
		DetailView = require('../waybill/waybilldetail'),
		moment = require('moment'),
		DataSet = require("./backpaidlistadd-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;

	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
	
	var user = Utils.getUser();
	
	var dsDataCriteria = DataSet.dsDataCriteria,
		dsWayBill = DataSet.dsWayBill,
		dsPrintInfo = DataSet.dsPrintInfo;
	
	// 创建网点数据集
	var	dsBranch = DataSet.dsBranch;
	// 创建目的地数据集
	var dsDestination = DataSet.destinationDs;
	
	var setDefaultData = function(){
		//设置默认的查询时间
		var startTime = moment().hour(0).minute(0).second(0).subtract(1, 'months').format("YYYY-MM-DD HH:mm:ss");

		var endTime= moment().hour(23).minute(59).second(59).format("YYYY-MM-DD HH:mm:ss");
		
		//将默认时间绑定到field上
		dsDataCriteria.setFieldValue('sendDate',Utils.newDate(startTime), 0);
		dsDataCriteria.setFieldValue('sendDate',Utils.newDate(endTime), 1);
	};
	setDefaultData();

	dsWayBill.queryUrl("/cl-restapi/backpaidadd/findwaybills.do");
	
	/**
	 * 事件组
	 */
	var events = {
		query : function() {
			if(dsDataCriteria.confirm()){
				var doneEvent = dsWayBill.query(dsDataCriteria.getRecord());
				if (doneEvent) {
					$('body').showLoading();
					doneEvent.done(function(result) {
						if(result.main.length==0){	//说明没有查询到数据，给出提示信息
							Clui.show('无查询记录，请重新输入查询条件',null,"warning");
						}
						$('body').hideLoading();
					});
				}
			}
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
						if(value.backpaidAmount > 0){
							map[mapIndex] = Utils.accAdd(map[mapIndex], value.backpaidAmount);	//累加
						}else{
							map[mapIndex] = 0;
						}
					}else{
						if(value.backpaidAmount > 0){
							map[mapIndex] = value.backpaidAmount;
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
				var customerNameTemp = key.split("_");
				$("[name='customerName']",hiderow).text(customerNameTemp[0]);
				$("[name='backPaidTotal']",hiderow).text(map[key]);
				$("#content").append(hiderow);
			}
			confirmDialog.show();
		},
		cancel : function(){
			dsDataCriteria.dataList(null);
			setDefaultData();
		},
		
		closeDialog : function(){
			confirmDialog.close();
		},
		
		dialogSumbit : function(){
			dsWayBill.submitSelected("/cl-restapi/backpaidadd/submit.do").done(function(result){
				if(!result) { 
			        return;
			    }
				confirmDialog.close();
				var extraInfo = result.extraInfo;
				if(extraInfo){
					$("#successContent").empty();
					for(var key in extraInfo){	//动态添加客户与回付金额的信息
						if(key == 'insertEntityList'){
							continue;
						}
						var sendcus = key.split("_");
						var hiderow = $("#successhiderow").clone();
						hiderow.attr("hidden",false);
						$("[name='customerName']",hiderow).text(sendcus[0]);
						$("[name='backPaidListNo']",hiderow).text(extraInfo[key]);
						$("#successContent").append(hiderow);
					}
					dsWayBill.query(dsDataCriteria.getRecord());
					dsPrintInfo.dataList(extraInfo.insertEntityList);
					successDialog.show();
				}else{
					Clui.alert(result.errorMessage,null,"warning");
				}
			});
		},
		
		exportData : function(){
			var time= moment().format("YYYYMMDDHHmmss"); 
			var fileName = time + '回付清单.xlsx', data = dsPrintInfo.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		
		printData : function(){
			var backPaidListNo;
			var url = '/cl-restapi/backpaidadd/printdata.do';
			for(var key in dsPrintInfo._dataList){
				backPaidListNo = dsPrintInfo._dataList[key].backPaidListNo;
				var settings={"backPaidListNo" : backPaidListNo};
				Utils.ajax({
					url : url,
					dataJson:settings,
					successHandler : function(data) {
						var dtl = data.main;
						for (var int = 0; int < dtl.length; int++) {
							dtl[int].receiverdestination =  user.tenantName;
							dtl[int].receiverBranchName = dsBranch.lookup("branchCode",dtl[int].receiverBranchName,"branchName");
							dtl[int].receiverDestinationName = dsDestination.lookup("destinationCode",dtl[int].receiverDestinationName,"destinationName");
						}
						
						BizCommonUtils.printReport({'view_backpaid': dtl}, user.tenantId, '回付清单');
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
	        		{selector: '#btnSearch', evt:'click', func: events.query, actionCode: 'backpaidlist_create_query'},
	        		{selector: '#btnDialogConfirm', evt:'click', func:events.dialogSumbit, actionCode: 'backpaidlist_create_edit'},
	        		{selector: '#btnSubmit', evt:'click', func: events.submit, actionCode: 'backpaidlist_create_edit'},
	        		{selector: '#btnDialogCancel', evt:'click', func: events.closeDialog, actionCode: ''},
	        		{selector: '#btnExport', evt:'click', func: events.exportData, actionCode: 'backpaidlist_create_query'},
	        		{selector: '#btnPrint', evt:'click', func:events.printData, actionCode: 'backpaidlist_create_query'},
	        	];
	
	BizCommonUtils.createAction('fin_backpaidlist_create', actions);
	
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
	function countMonthlFee(){
		var selectData = dsWayBill.selectedRecords();
		var count = 0;
		$.each(selectData, function(key, value) {
			if(value.backpaidAmount > 0){
				count += value.backpaidAmount;
			}
		});
		$('#backPaidAmount').text(count);
	}
	
	//创建提交弹出框
	var confirmDialog = Clui.createDialog({
		title : '回付清单确认',
		contentId : 'confirmDialog',
		width : 350,
		height : 220,
		buttons: []
	});
	
	// 创建弹出窗
	var successDialog = Clui.createDialog({
		title : '回付清单',
		contentId : 'successDialog',
		width : 350,
		height : 220,
		buttons: []
	});
	
	window.showWayBillAction = function(wayBillNo){
		DetailView.showPage(wayBillNo, 1);
	};
	
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	Utils.autoPageSize(160);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});