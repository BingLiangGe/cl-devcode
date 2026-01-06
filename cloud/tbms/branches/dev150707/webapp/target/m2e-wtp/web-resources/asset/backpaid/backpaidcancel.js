/**
 * Title: 生成回付清单
 * Author: wolf.lang
 * Date: 2015-04-13
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./backpaidcancel-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var dsCriteria = DataSet.dsCriteria,
		dsBackPaidCancel = DataSet.dsBackPaidCancel,
		dsCollectorder = DataSet.dsCollectorder,
		waybillDs = DataSet.waybillDs;
	
	var selectedUrl = "/cl-restapi/backpaidcancel/submit.do";
	
	// 查询条件 初始化
	dsCriteria.insertRecord();
	
	//设置默认的查询时间
	var setDefaultData = function(){
		var startTime = moment().hour(0).minute(0).second(0).subtract(1, 'months').format("YYYY-MM-DD HH:mm:ss");
		var endTime= moment().hour(23).minute(59).second(59).format("YYYY-MM-DD HH:mm:ss");
		//将默认时间绑定到field上
		dsCriteria.setFieldValue('timeQuery',Utils.newDate(startTime), 0);
		dsCriteria.setFieldValue('timeQuery',Utils.newDate(endTime), 1);	
	}
	setDefaultData();
	
	dsBackPaidCancel.queryUrl("/cl-restapi/backpaidcancel/query.do");
	dsBackPaidCancel.submitUrl("/cl-restapi/backpaidcancel/submit.do");
	
	//----------------差异原因弹出框start----------------------------------------------
	var remarkDialog = Clui.createDialog({
		contentId : 'remark',
		width : "60%",
		height : 200,
		cancel:function(){
			$("#content").val(null);
		}
	});
	//----------------差异原因弹出框end------------------------------------------------

	/**
	 * 事件组
	 */
	var events = {
		//查询	
		queryForm : function() { 
			if(dsCriteria.confirm()) {
				$('body').showLoading();
				dsBackPaidCancel.query(dsCriteria.getRecord()).done(function(result){
					if(result.main.length==0){	//说明没有查询到数据，给出提示信息
						Clui.show('无查询记录，请重新输入查询条件');
					}
					$('body').hideLoading();
				});
			}
		},
	    
		//清空
		criteriaCancel : function() {
			dsCriteria.cancel();
			setDefaultData();
		},
		
		//核销
		backPaidCancel : function(){
			//点击保存时候执行的方法
			remarkDialog.saveHandler = function() {
				var remark = $("#content").val();
				if(remark == null || remark == ""){
					Clui.alert("请填写差异原因！",null,"warning");
					return;
				}
				dsBackPaidCancel.setFieldValue("remark",remark);
				dsBackPaidCancel.submitSelected(selectedUrl, null, {"hasDiff":1}).done(function(){
					dsBackPaidCancel.query(dsCriteria.getRecord()).done(function(){
						Clui.show("核销成功！");
						remarkDialog.close();
						$("#content").val(null);
					});
				});
			}
			//点击取消时执行的方法
			remarkDialog.closeHandler = function(){
				$("#content").val(null);
			}
			
			var selectData = dsBackPaidCancel.selectedRecords();
			if(!selectData || selectData.length < 1){
				Clui.show("请选择一条记录，再进行核销！");
				return;
			}
			if(selectData.length > 1){
				Clui.show("只能选择一条记录进行核销！");
				return;
			}
			
			var backPaidAmount = dsBackPaidCancel.getFieldValue("backPaidAmount");
			var paidAmount = dsBackPaidCancel.getFieldValue("paidAmount");
			
			var result = Utils.accSub(backPaidAmount,paidAmount);
			
			//只有金额有差异的时候才需要弹出差异原因框
			if(backPaidAmount == paidAmount){
				Clui.confirm("确认进行核销？",function(){
					dsBackPaidCancel.submitSelected(selectedUrl, null, {"hasDiff":0}).done(function(){
						dsBackPaidCancel.query(dsCriteria.getRecord()).done(function(){
							Clui.show("核销成功！");
						});
					});
				});
			}else{
				remarkDialog.show();
			}
		},
		
		//强制核销
		backPaidForceCancel : function(){
			//点击保存时候执行的方法
			remarkDialog.saveHandler = function() {
				var remark = $("#content").val();
				if(remark == null || remark == ""){
					Clui.alert("请填写差异原因！",null,"warning");
					return;
				}
				remark = remark + "（强制核销）";
				dsBackPaidCancel.setFieldValue("remark",remark);
				dsBackPaidCancel.submitSelected(selectedUrl, null, {"forceCancel":1}).done(function(){
					dsBackPaidCancel.query(dsCriteria.getRecord()).done(function(){
						Clui.show("强制核销成功！");
						remarkDialog.close();
						$("#content").val(null);
					});
				});
			}
			
			//点击取消时执行的方法
			remarkDialog.closeHandler = function(){
				$("#content").val(null);
			}
			
			
			
			var selectData = dsBackPaidCancel.selectedRecords();
			if(!selectData || selectData.length < 1){
				Clui.show("请选择一条记录，再进行强制核销！");
				return;
			}
			if(selectData.length > 1){
				Clui.show("只能选择一条记录进行强制核销！");
				return;
			}
			
			var backPaidAmount = dsBackPaidCancel.getFieldValue("backPaidAmount");
			var paidAmount = dsBackPaidCancel.getFieldValue("paidAmount");
			
			var result = Utils.accSub(backPaidAmount,paidAmount);
			
			//只有金额有差异的时候才需要弹出差异原因框
			if(backPaidAmount == paidAmount){
				Clui.confirm("确认进行强制核销？",function(){
					dsBackPaidCancel.submitSelected(selectedUrl, null, {"forceCancel":1}).done(function(){
						dsBackPaidCancel.query(dsCriteria.getRecord()).done(function(){
							Clui.show("强制核销成功！");
						});
					});
				});
			}else{
				remarkDialog.show();
			}
		}
	};
	
	var actions =  [
	        		{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: ''},
	        		{selector: '#btnSearch', evt:'click', func: events.queryForm, actionCode: 'backpaidlist_cancle_query'},
	        		{selector: '#btnBackPaidCancel', evt:'click', func: events.backPaidCancel, actionCode: 'backpaidlist_cancle_edit'},
	        		{selector: '#btnBackPaidForceCancel', evt:'click', func:events.backPaidForceCancel, actionCode: 'backpaidlist_cancle_edit'},
	        	];
	
	BizCommonUtils.createAction('fin_backpaidlist_cancle', actions);
	
	dsCriteria.onFieldChange(function(fldName,fldValue){
		if(fldName == "verifyState"){
			var verifyState = dsCriteria.getFieldValue("verifyState");
			if(verifyState == 1){//已核销
				if(dsCriteria.getFieldValue("timeQueryType") != 1){
					dsCriteria.setFieldValue("timeQueryType",1);
					}else{
						return;
					}
			}else{
				if(dsCriteria.getFieldValue("timeQueryType") != 2){
					dsCriteria.setFieldValue("timeQueryType",2);
					}else{
						return;
					}
			}
		}
		if(fldName == "timeQueryType"){
			var timeQueryType = dsCriteria.getFieldValue("timeQueryType");
			if(timeQueryType == 1){//核销时间
				if(dsCriteria.getFieldValue("verifyState") != 1){
					dsCriteria.setFieldValue("verifyState",1);
					}else{
						return;
					}
			}else{
				if(dsCriteria.getFieldValue("verifyState") != 0){
					dsCriteria.setFieldValue("verifyState",0);
					}else{
						return;
					}
			}
		}
	});
	
	//----------------运单信息弹出框 start----------------------------------------------
	//创建弹出窗
	var waybillDialog = Clui.createDialog({
		title : '详细信息',
		contentId : 'waybills',
		width : "80%",
		height : 280,
		buttons:[]
	});
	
	waybillDs.queryUrl("/cl-restapi/backpaidcancel/querywaybills.do");
	DataSet.showPage = function(){
		//如果为差异记录，就不能查看明细
		var state = dsBackPaidCancel.getFieldValue('differenceStatus');
//		if(state == 1){
//			return;
//		}
		
		var waybillNos = dsBackPaidCancel.getFieldValue("waybillNos");
		waybillDs.query({"waybillNos" : waybillNos}).done(function(){
			waybillDialog.show();
		});
	}
	
	//创建收款明细弹出窗
	var dialogFee = Clui.createDialog({
		title : '收款明细',
		contentId : 'FeeShow',
		width : "60%",
		height : 280,
		buttons:[]
	});

	dsCollectorder.queryUrl("/cl-restapi/backpaidcancel/querycollector.do");
	DataSet.showCollection = function(){
		//如果为差异记录，就不能查看明细
		var state = dsBackPaidCancel.getFieldValue('differenceStatus');
//		if(state == 1){
//			return;
//		}
		
		var backPaidListNo = dsBackPaidCancel.getFieldValue("backPaidListNo");
		var backPaidListId = dsBackPaidCancel.getFieldValue("backPaidListId");
		dsCollectorder.query({"backPaidListNo" : backPaidListNo,"backPaidListId" : backPaidListId}).done(function(){
			dialogFee.show();
		});
	}
	//--------------运单信息弹出框end------------------------------------------------------
	
	//隐藏已核销的复选框
	dsBackPaidCancel.onCheckSelectable(function(){
		return this.getFieldValue('verifyState') == '0'; 
	});
	
	//----------表格下方合计 start---------------------------------------------------
	// 监听
	dsBackPaidCancel.datasetListener(doDatasetEvent);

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
		var selectData = dsBackPaidCancel.selectedRecords();
		var backPaidTotal = 0;
		var paidTotal = 0;
		$.each(selectData, function(key, value) {
			if(value.backPaidAmount > 0){
				backPaidTotal += value.backPaidAmount;
			}
			if(value.paidAmount > 0){
				paidTotal += value.paidAmount;
			}
		})
		$('#backPaidTotal').text(backPaidTotal.toFixed(2));  
		$('#paidTotal').text(paidTotal.toFixed(2));
	}
	//----------表格下方合计 end--------------------------------------------
	
	//启用事件
//	Utils.fireEvent(eventMap);
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	// 展示jslet控件效果
	Utils.autoPageSize(150);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});