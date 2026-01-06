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
	
//	var setDefaultDate = function(){
//		//设置为当前时间；
//		var etd = new Date();
//		dsDataCriteria.setFieldValue('createTime', etd, 0);
//		//设置为当前时间的前一个月；
//		var eta = new Date();
//		eta.setMonth(eta.getMonth()-1);
//		dsDataCriteria.setFieldValue('createTime', eta, 1);
//	};
//	setDefaultDate();
//	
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
//			setDefaultDate();
		},
		
		//14. 导出
		dsTableExports: function(e){
//			Filesystem.init();
//		    Filesystem.done = function(root){
//		    	var fileName = '月结单.csv', data = dsMonthlyBill.exportCsv(true, true);
//		    	console.log(data);
//		    	this.writeFile(fileName,data,'text/csv');
//		    	var downUrl = root+'/'+fileName;
//		    	Clui.exports(downUrl);
//		    };
		},
		
		verifyCancel : function(){
			//点击保存时候执行的方法
			remarkDialog.saveHandler = function() {
				dsMonthlyBill.setFieldValue("remark",$("#content").val());
				dsMonthlyBill.submitSelected(selectedUrl, null, {"hasDiff":1}).done(function(){
					dsMonthlyBill.query(dsDataCriteria.getRecord()).done(function(){
						Clui.show("核消成功！");
						remarkDialog.close();
					});
				});
			}
			
			var selectData = dsMonthlyBill.selectedRecords();
			if(!selectData || selectData.length < 1){
				Clui.show("请选择一条记录，再进行核消！");
				return;
			}
			if(selectData.length > 1){
				Clui.show("只能选择一条记录进行核消！");
				return;
			}
			
			var monthlyAmount = dsMonthlyBill.getFieldValue("monthlyAmount");
			var paidAmount = dsMonthlyBill.getFieldValue("paidAmount");
			
			var result = Utils.accSub(monthlyAmount,paidAmount);
			
			//只有金额有差异的时候才需要弹出差异原因框
			if(result != "0"){
				remarkDialog.show();
			}else{
				Clui.confirm("确认进行核消？",function(){
					dsMonthlyBill.submitSelected(selectedUrl, null, {"hasDiff":0}).done(function(){
						dsMonthlyBill.query(dsDataCriteria.getRecord()).done(function(){
							Clui.show("核消成功！");
						});
					});
				});
			}
		},
		
		forceVerifyCancel : function(){
			//点击保存时候执行的方法
			remarkDialog.saveHandler = function() {
				var remark = $("#content").val();
				remark = remark + "（强制核销）";
				dsMonthlyBill.setFieldValue("remark",remark);
				dsMonthlyBill.submitSelected(selectedUrl, null, {"forceCancel":1}).done(function(){
					dsMonthlyBill.query(dsDataCriteria.getRecord()).done(function(){
						Clui.show("强制核消成功！");
						remarkDialog.close();
					});
				});
			}
			
			var selectData = dsMonthlyBill.selectedRecords();
			if(!selectData || selectData.length < 1){
				Clui.show("请选择一条记录，再进行强制核消！");
				return;
			}
			if(selectData.length > 1){
				Clui.show("只能选择一条记录进行强制核消！");
				return;
			}
			
			var monthlyAmount = dsMonthlyBill.getFieldValue("monthlyAmount");
			var paidAmount = dsMonthlyBill.getFieldValue("paidAmount");
			
			var result = Utils.accSub(monthlyAmount,paidAmount);
			
			//只有金额有差异的时候才需要弹出差异原因框
			if(result != "0"){
				remarkDialog.show();
			}else{
				Clui.confirm("确认进行强制核消？",function(){
					dsMonthlyBill.submitSelected(selectedUrl, null, {"forceCancel":1}).done(function(){
						dsMonthlyBill.query(dsDataCriteria.getRecord()).done(function(){
							Clui.show("核消成功！");
						});
					});
				});
			}
		},
	}
	
	/**
	 * 动态给按钮加事件
	 */
	var eventMap = {
		'#btnSearch click' : events.query,
		'#btnMonthlyBillVerifyCancel click' : events.verifyCancel,
		'#btnMonthlyBillVerifyForceCancel click' : events.forceVerifyCancel,
		'#btnCancel click' : events.cancel,
		'#btnexport click' : events.dsTableExports,
	};
	Utils.fireEvent(eventMap);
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
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(wayBillDetail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(feeDetail);
			}
		};
	
	// 月结单表格特殊列表格
	childFldCfg = { type: "DBTable", dataset: "dsMonthlyBill",onlySpecifiedCol: true, rowHeight:28,
			 readOnly:true,fixedCols:0, hasSelectCol:true, hasSeqCol:true,
		columns: [
		          {cellRender: commandCellRender,width:130,label:'操作'}, { field: "monthlyBillNo" }, { field: "customerName" },
		          { field: "monthlyAmount" }, { field: "paidAmount" }, { field: "createTime" }, { field: "collector" }, { field: "collectTime" },
		          { field: "verifyState" }, { field: "verifyTime" }, { field: "remark" }
		        ]
	};
	//--------------------------------表格操作---------------------------------//
	
	//显示月结单明细
	showWayBillDetail = function(){
		var wayBillNos = dsMonthlyBill.getFieldValue("wayBillNos");
		dsWayBill.query({"wayBillNos" : wayBillNos}).done(function(){
				dialogWayBillDetail.show();
		});
	};
	
	//显示收款明细
	showFeeDetail = function(){
		monthlyBillNo = dsMonthlyBill.getFieldValue("monthlyBillNo");
		dsCollectorder.query({"monthlyBillNo" : monthlyBillNo}).done(function(){
			dialogFee.show();
		});
	};
	
	//差异原因弹出框
	var remarkDialog = Clui.createDialog({
		contentId : 'remark',
		width : "80%",
		height : 300,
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
	
	jslet.ui.install(null, parent.globalModule.pageDone);
	
});