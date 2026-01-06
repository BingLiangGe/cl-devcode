/**
 * Title:核销月结单
 * Author: Summer.Wu
 * Date: 2015-04-16
 */
define(function(require){
	
	// 引入所需要的第三方包
	var Clui = require("clui"), 
		$ = require('$'),
		jslet = require("jslet-ui"), 
		Utils = require("utils"),
		moment = require('moment'),
		DataSet = require("./verifycancelmonthlybill-ds");
	
	var dsDataCriteria = DataSet.dsDataCriteria,
		dsWayBill = DataSet.dsWayBill,
		dsCollectorder = DataSet.dsCollectorder,
		dsMonthlyBill = DataSet.dsMonthlyBill;
	
	dsMonthlyBill.recordClass("com.chenlai.cloud.tms.monthlybillmanage.MonthlyBill");
	dsMonthlyBill.queryUrl("/cl-restapi/monthlybillmanage/findmonthlybillforverifycancel.do");
	dsWayBill.recordClass("com.chenlai.cloud.tms.waybill.WayBill");
	dsWayBill.queryUrl("/cl-restapi/monthlybillmanage/findmonthlywaybills.do");
	dsCollectorder.queryUrl("/cl-restapi/monthlybillmanage/findcollectororder.do");
	var selectedUrl = ("/cl-restapi/monthlybillmanage/verifycancel.do");
	
	var criteriaData = [];//查询一次就记录一次查询条件里面的数据
	
	var setDefaultData = function(){
		//设置默认的查询时间
		var startTime = moment().hour(0).minute(0).second(0).subtract(1, 'months').format("YYYY-MM-DD HH:mm:ss");

		var endTime= moment().hour(23).minute(59).second(59).format("YYYY-MM-DD HH:mm:ss");
		
		//将默认时间绑定到field上
		dsDataCriteria.setFieldValue('timeQuery', new Date(startTime), 0);
		dsDataCriteria.setFieldValue('timeQuery',new Date(endTime), 1);	
	}
	setDefaultData();

	/**
	 * 事件组
	 */
	var events = {
		query : function() {
				var doneEvent = dsMonthlyBill.query(dsDataCriteria.getRecord());
				if (doneEvent) {
					doneEvent.done(function(result) {
						criteriaData = dsDataCriteria.getRecord();
						if(result.main.length==0){	//说明没有查询到数据，给出提示信息
							Clui.show('无查询记录，请重新输入查询条件');
						}
						if (result && result.main) {
						    console.log("查询成功！");
						}
					});
				}
		},
		
		cancel : function(){
			dsDataCriteria.deleteRecord();
			dsDataCriteria.insertRecord();
			setDefaultData();
		},
		
		verifyCancel : function(){
			//点击保存时候执行的方法
			remarkDialog.saveHandler = function() {
				var remark = $("#content").val();
				if(remark == null || remark == ""){
					Clui.alert("请填写差异原因！",null,"warning");
					return;
				}
				dsMonthlyBill.setFieldValue("remark",remark);
				dsMonthlyBill.submitSelected(selectedUrl, null, {"hasDiff":1}).done(function(){
					dsMonthlyBill.query(dsDataCriteria.getRecord()).done(function(){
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
			
			var selectData = dsMonthlyBill.selectedRecords();
			if(!selectData || selectData.length < 1){
				Clui.show("请选择一条记录，再进行核销！");
				return;
			}
			if(selectData.length > 1){
				Clui.show("只能选择一条记录进行核销！");
				return;
			}
			
			var monthlyAmount = dsMonthlyBill.getFieldValue("monthlyAmount");
			var paidAmount = dsMonthlyBill.getFieldValue("paidAmount");
			
			var result = Utils.accSub(monthlyAmount,paidAmount);
			
			//只有金额有差异的时候才需要弹出差异原因框
			if(result != "0"){
				remarkDialog.show();
			}else{
				Clui.confirm("确认进行核销？",function(){
					dsMonthlyBill.submitSelected(selectedUrl, null, {"hasDiff":0}).done(function(){
						dsMonthlyBill.query(dsDataCriteria.getRecord()).done(function(){
							Clui.show("核销成功！");
						});
					});
				});
			}
		},
		
		forceVerifyCancel : function(){
			//点击保存时候执行的方法
			remarkDialog.saveHandler = function() {
				var remark = $("#content").val();
				if(remark == null || remark == ""){
					Clui.alert("请填写差异原因！",null,"warning");
					return;
				}
				remark = remark + "（强制核销）";
				dsMonthlyBill.setFieldValue("remark",remark);
				dsMonthlyBill.submitSelected(selectedUrl, null, {"forceCancel":1}).done(function(){
					dsMonthlyBill.query(dsDataCriteria.getRecord()).done(function(){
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
			
			var selectData = dsMonthlyBill.selectedRecords();
			if(!selectData || selectData.length < 1){
				Clui.show("请选择一条记录，再进行强制核销！");
				return;
			}
			if(selectData.length > 1){
				Clui.show("只能选择一条记录进行强制核销！");
				return;
			}
			
			var monthlyAmount = dsMonthlyBill.getFieldValue("monthlyAmount");
			var paidAmount = dsMonthlyBill.getFieldValue("paidAmount");
			
			var result = Utils.accSub(monthlyAmount,paidAmount);
			
			//只有金额有差异的时候才需要弹出差异原因框
			if(result != "0"){
				remarkDialog.show();
			}else{
				Clui.confirm("确认进行强制核销？",function(){
					dsMonthlyBill.submitSelected(selectedUrl, null, {"forceCancel":1}).done(function(){
						dsMonthlyBill.query(dsDataCriteria.getRecord()).done(function(){
							Clui.show("核销成功！");
						});
					});
				});
			}
		},
	}
	
	/**
	 * 动态给按钮加事件
	 */
//	var eventMap = {
//		'#btnSearch click' : events.query,
//		'#btnMonthlyBillVerifyCancel click' : events.verifyCancel,
//		'#btnMonthlyBillVerifyForceCancel click' : events.forceVerifyCancel,
//		'#btnCancel click' : events.cancel,
//		'#btnexport click' : events.dsTableExports,
//	};
	var actions =  [
	        		{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: ''},
	        		{selector: '#btnSearch', evt:'click', func: events.query, actionCode: 'monthlybill_cancle_query'},
	        		{selector: '#btnMonthlyBillVerifyCancel', evt:'click', func: events.verifyCancel, actionCode: 'monthlybill_cancle_edit'},
	        		{selector: '#btnMonthlyBillVerifyForceCancel', evt:'click', func:events.forceVerifyCancel, actionCode: 'monthlybill_cancle_edit'},
	        		{selector: '#btnexport', evt:'click', func:events.dsTableExports, actionCode: 'monthlybill_cancle_query'},
	        	];
	
    Utils.createAction('fin_monthlybill_cancle', actions);
	
	dsDataCriteria.onFieldChange(function(fldName,fldValue){
		if(fldName == "verifyState"){
			var verifyState = dsDataCriteria.getFieldValue("verifyState");
			if(verifyState == 1){//已核销
				if(dsDataCriteria.getFieldValue("timeQueryType") != 1){
					dsDataCriteria.setFieldValue("timeQueryType",1);
					}else{
						return;
					}
			}else{
				if(dsDataCriteria.getFieldValue("timeQueryType") != 2){
					dsDataCriteria.setFieldValue("timeQueryType",2);
					}else{
						return;
					}
			}
		}
		if(fldName == "timeQueryType"){
			var timeQueryType = dsDataCriteria.getFieldValue("timeQueryType");
			if(timeQueryType == 1){//核销时间
				if(dsDataCriteria.getFieldValue("verifyState") != 1){
					dsDataCriteria.setFieldValue("verifyState",1);
					}else{
						return;
					}
			}else{
				if(dsDataCriteria.getFieldValue("verifyState") != 0){
					dsDataCriteria.setFieldValue("verifyState",0);
					}else{
						return;
					}
			}
		}
	});
	
	//--------------------------------表格操作---------------------------------//
	//月结单表格操作
	var commandCellRender = {
			
			createCell: function (otd, colCfg) {
	        	var oDiv = document.createElement("div");
				var wayBillDetail = document.createElement("a");
				wayBillDetail.innerHTML = '运单明细';
				wayBillDetail.href = 'javascript:void(0);';
				wayBillDetail.onclick=function(){
					setTimeout(function(){showWayBillDetail();}, 1);
	            };
				
	            var feeDetail = document.createElement("a");
	            feeDetail.innerHTML = '收款明细';
	            feeDetail.href = 'javascript:void(0);';
	            feeDetail.onclick=function(){
	            	setTimeout(function(){showFeeDetail();}, 1);
	            }
	            
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event');
	            
	            otd.appendChild(oDiv);
	            oDiv.appendChild(wayBillDetail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(feeDetail);
			},
	
	//改记录为差异记录时，改变操作列里面的样式。
	refreshCell: function(cellPanel, colCfg, recNo){
		var state = dsMonthlyBill.getFieldValue('differenceStatus');
		$(cellPanel.firstChild).removeClass('tbl-cell-disable');
		if(state == 1){
			$(cellPanel.firstChild).addClass('tbl-cell-disable');
		}
	}
	}
	
	// 月结单表格特殊列表格
	childFldCfg = { type: "DBTable", dataset: "dsMonthlyBill",onlySpecifiedCol: true, rowHeight:28,
			 readOnly:true,fixedCols:0, hasSelectCol:true, hasSeqCol:true,
		columns: [
		          {cellRender: commandCellRender,width:130,label:'操作'}, { field: "monthlyBillNo" }, { field: "customerName" },
		          { field: "monthlyAmount" }, { field: "paidAmount" }, { field: "createTime" }, { field: "verifyState" }, 
		          { field: "verifyTime" }, { field: "remark" }
		        ]
	};
	
	//--------------------------------表格操作---------------------------------//
	
	//显示月结单明细
	showWayBillDetail = function(){
		var wayBillNos = dsMonthlyBill.getFieldValue("wayBillNos");
		var state = dsMonthlyBill.getFieldValue('differenceStatus');
		if(state == 0){
			dsWayBill.query({"wayBillNos" : wayBillNos}).done(function(){
					dialogWayBillDetail.show();
			});
		}
	};
	
	//显示收款明细
	showFeeDetail = function(){
		var monthlyBillNo = dsMonthlyBill.getFieldValue("monthlyBillNo");
	    var monthlyBillId =  dsMonthlyBill.getFieldValue("monthlyBillId");
		var state = dsMonthlyBill.getFieldValue('differenceStatus');
		if(state == 0){
			dsCollectorder.query({"monthlyBillNo" : monthlyBillNo,"monthlyBillId" : monthlyBillId}).done(function(){
				dialogFee.show();
			});
		}
	};
	
	//差异原因弹出框start
	var remarkDialog = Clui.createDialog({
		contentId : 'remark',
		width : "60%",
		height : 200,
		cancel:function(){
			$("#content").val(null);
		}
	});

	//创建月结单明细弹出窗
	var dialogWayBillDetail = Clui.createDialog({
		title : '月结单明细',
		contentId : 'monthlyBillDetailShow',
		width : "75%",
		height : 350,
		buttons:[]
	});
	
	//创建收款明细弹出窗
	var dialogFee = Clui.createDialog({
		title : '收款明细',
		contentId : 'FeeShow',
		width : "75%",
		height : 350,
		buttons:[]
	});
	
	// 监听
	dsMonthlyBill.datasetListener(doDatasetEvent);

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
		var selectData = dsMonthlyBill.selectedRecords();
		var monthlyAmountCount = 0;
		var paidAmountCount = 0;
		$.each(selectData, function(key, value) {
			if(value.monthlyAmount > 0){
				monthlyAmountCount = Utils.accAdd(monthlyAmountCount, value.monthlyAmount);
			}
			if(value.paidAmount > 0){
				paidAmountCount = Utils.accAdd(paidAmountCount, value.paidAmount);
			}
		})
		$('#monthlyAmoutTotal').text(monthlyAmountCount);
		$('#paidAmountCount').text(paidAmountCount);
	}
	
	//隐藏已核销的复选框
	dsMonthlyBill.onCheckSelectable(function(){
		return this.getFieldValue('verifyState') == '0'; 
	});
	
	Utils.autoPageSize(135);
	jslet.ui.install(null, parent.globalModule.pageDone);
	
});