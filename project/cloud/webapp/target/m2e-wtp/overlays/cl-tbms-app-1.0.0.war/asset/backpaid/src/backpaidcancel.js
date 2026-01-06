/**
 * Title: 生成回付清单
 * Author: wolf.lang
 * Date: 2015-04-13
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("utils"),
		Clui = require("clui"),
		Filesystem = require('filesystem'),
		moment = require('moment'),
		DataSet = require("./backpaidcancel-ds");
	
	var dsCriteria = DataSet.dsCriteria,
		dsBackPaidCancel = DataSet.dsBackPaidCancel,
		dsCollectorder = DataSet.dsCollectorder,
		waybillDs = DataSet.waybillDs;
	
	var selectedUrl = "/cl-restapi/backpaidcancel/submit.do";
	
	// 查询条件 初始化
	dsCriteria.insertRecord();
	
	var setDefaultData = function(){
		//设置默认的查询时间
		var startTime = moment().hour(0).minute(0).second(0).subtract(1, 'months').format("YYYY-MM-DD HH:mm:ss");

		var endTime= moment().hour(23).minute(59).second(59).format("YYYY-MM-DD HH:mm:ss");
		
		//将默认时间绑定到field上
		dsCriteria.setFieldValue('cancelTime', new Date(startTime), 0);
		dsCriteria.setFieldValue('cancelTime',new Date(endTime), 1);	
		
		dsCriteria.setFieldValue('createTime', new Date(startTime), 0);
		dsCriteria.setFieldValue('createTime',new Date(endTime), 1);
	}
	setDefaultData();
	
	dsBackPaidCancel.queryUrl("/cl-restapi/backpaidcancel/query.do");
	dsBackPaidCancel.submitUrl("/cl-restapi/backpaidcancel/submit.do");
	
	//----------------差异原因弹出框start----------------------------------------------
	var remarkDialog = Clui.createDialog({
		contentId : 'remark',
		width : "60%",
		height : 200,
	});
	//----------------差异原因弹出框end------------------------------------------------

	/**
	 * 事件组
	 */
	var events = {
		//查询	
		queryForm : function() {
			if(dsCriteria.confirm()) {
				dsBackPaidCancel.query(dsCriteria.getRecord()).done(function(result){
					if(result.main.length==0){	//说明没有查询到数据，给出提示信息
						Clui.show('无查询记录，请重新输入查询条件');
					}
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
				dsBackPaidCancel.setFieldValue("remark",$("#content").val());
				dsBackPaidCancel.submitSelected(selectedUrl, null, {"hasDiff":1}).done(function(){
					dsBackPaidCancel.query(dsCriteria.getRecord()).done(function(){
						Clui.show("核销成功！");
						remarkDialog.close();
					});
				});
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
			if(result != "0"){
				remarkDialog.show();
			}else{
				Clui.confirm("确认进行核销？",function(){
					dsBackPaidCancel.submitSelected(selectedUrl, null, {"hasDiff":0}).done(function(){
						dsBackPaidCancel.query(dsCriteria.getRecord()).done(function(){
							Clui.show("核销成功！");
						});
					});
				});
			}
		},
		
		//强制核销
		backPaidForceCancel : function(){
			//点击保存时候执行的方法
			remarkDialog.saveHandler = function() {
				dsBackPaidCancel.setFieldValue("remark",$("#content").val());
				dsBackPaidCancel.submitSelected(selectedUrl, null, {"forceCancel":1}).done(function(){
					dsBackPaidCancel.query(dsCriteria.getRecord()).done(function(){
						Clui.show("强制核销成功！");
						remarkDialog.close();
					});
				});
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
			if(result != "0"){
				remarkDialog.show();
			}else{
				Clui.confirm("确认进行强制核销？",function(){
					dsBackPaidCancel.submitSelected(selectedUrl, null, {"forceCancel":1}).done(function(){
						dsBackPaidCancel.query(dsCriteria.getRecord()).done(function(){
							Clui.show("强制核销成功！");
						});
					});
				});
			}
		}
	};
	
	var eventMap = {
		"#btnSearch click" : events.queryForm,
		"#btnCancel click" : events.criteriaCancel,
		'#btnBackPaidCancel click':events.backPaidCancel,
		'#btnBackPaidForceCancel click':events.backPaidForceCancel,
	};
	
	dsCriteria.onFieldChange(function(fldName,fldValue){
		if(fldName == "verifyState"){
			var verifyState = dsCriteria.getFieldValue("verifyState");
			if(verifyState == 1){
				dsCriteria.getField("cancelTime").readOnly(false);
			}else{
				dsCriteria.getField("cancelTime").readOnly(true);
			}
		}
	});
	
	//----------------运单信息弹出框 start----------------------------------------------
	//创建弹出窗
	var waybillDialog = Clui.createDialog({
		title : '详细信息',
		contentId : 'waybills',
		width : "90%",
		height : 400,
		buttons:[]
	});
	
	waybillDs.queryUrl("/cl-restapi/backpaidcancel/querywaybills.do");
	DataSet.showPage = function(){
		var waybillNos = dsBackPaidCancel.getFieldValue("waybillNos");
		waybillDs.query({"waybillNos" : waybillNos}).done(function(){
			waybillDialog.show();
		});
	}
	
	//创建收款明细弹出窗
	var dialogFee = Clui.createDialog({
		title : '收款明细',
		contentId : 'FeeShow',
		width : "75%",
		height : 350,
		buttons:[]
	});

	dsCollectorder.queryUrl("/cl-restapi/backpaidcancel/querycollector.do");
	DataSet.showCollection = function(){
		var backPaidListNo = dsBackPaidCancel.getFieldValue("backPaidListNo");
		dsCollectorder.query({"backPaidListNo" : backPaidListNo}).done(function(){
			dialogFee.show();
		});
	}
	//--------------运单信息弹出框end------------------------------------------------------
	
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
		$('#backPaidTotal').text(backPaidTotal);
		$('#paidTotal').text(paidTotal);
	}
	//----------表格下方合计 end--------------------------------------------
	
	//启用事件
	Utils.fireEvent(eventMap);
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});