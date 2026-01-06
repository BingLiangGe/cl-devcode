/**
 * Title:修改月结单
 * Author: Summer.Wu
 * Date: 2015-04-14
 */
define(function(require){
	
	// 引入所需要的第三方包
	var Clui = require("clui"), 
		$ = require('$'),
		jslet = require("jslet-ui"), 
		Utils = require("utils"),
		Filesystem = require('filesystem'),
		DetailView = require('../../waybill/src/waybilldetail'),
		DataSet = require("./updatemonthlybill-ds");
	
	var dsDataCriteria = DataSet.dsDataCriteria,
		dsWayBill = DataSet.dsWayBill,
		dsMonthlyBill = DataSet.dsMonthlyBill,
		dsAddWayBill = DataSet.dsAddWayBill,
		dsAddWayBillDataCriteria = DataSet.dsAddWayBillDataCriteria;
	
	dsMonthlyBill.recordClass("com.chenlai.cloud.tms.monthlybillmanage.MonthlyBill");
	dsMonthlyBill.queryUrl("/cl-restapi/monthlybillmanage/findmonthlybillforupdate.do");
	dsWayBill.recordClass("com.chenlai.cloud.tms.waybill.WayBill");
	dsWayBill.queryUrl("/cl-restapi/monthlybillmanage/findmonthlywaybills.do");
	dsAddWayBill.recordClass("com.chenlai.cloud.tms.waybill.WayBill");
	dsAddWayBill.queryUrl("/cl-restapi/monthlybillmanage/findwaybill.do");
	
	var criteriaData = [];//查询一次就记录一次查询条件里面的数据
	
	var setDefaultDate = function(){
		//设置为当前时间；
		var etd = new Date();
		dsDataCriteria.setFieldValue('createTime', etd, 0);
		//设置为当前时间的前一个月；
		var eta = new Date();
		eta.setMonth(eta.getMonth()-1);
		dsDataCriteria.setFieldValue('createTime', eta, 1);
	};
//	setDefaultDate();
	
	/**
	 * 事件组
	 */
	var events = {
		query : function() {
				var doneEvent = dsMonthlyBill.query(dsDataCriteria.getRecord());
				if (doneEvent) {
					doneEvent.done(function(result) {
						criteriaData = dsDataCriteria.getRecord();
						if (result && result.main) {
						}
					});
				};
		},
		
		cancel : function(){
			dsDataCriteria.deleteRecord();
			setDefaultDate();
		},
		
		//14. 导出
		dsTableExports: function(e){
			Filesystem.init();
		    Filesystem.done = function(root){
		    	var fileName = '月结单.csv', data = dsMonthlyBill.exportCsv(true, true);
		    	this.writeFile(fileName,data,'text/csv');
		    	var downUrl = root+'/'+fileName;
		    	Clui.exports(downUrl);
		    };
		},
		
		//新增运单
		wayBillAdd: function(){
			var doneEvent = dsAddWayBill.query(dsDataCriteria.getRecord());
			if (doneEvent) {
				doneEvent.done(function(result) {
//					criteriaData = dsDataCriteria.getRecord();
					if (result && result.main) {
						dialogToAddWayBill.show();
					}
				});
			};
		},
		
		//查询需要新增的运单
		wayBillQuery: function(){
			var doneEvent = dsAddWayBill.query(dsAddWayBillDataCriteria.getRecord());
			if (doneEvent) {
				doneEvent.done(function(result) {
//					criteriaData = dsDataCriteria.getRecord();
					if (result && result.main) {
					}
				});
			};
		},
		
		//新增运单的查询清空
		wayBillCancel : function(){
			dsAddWayBillDataCriteria.cancel();
			dsAddWayBillDataCriteria.deleteRecord();
		},
		
		//保存需要新增的运单
		wayBillAddSubmit : function(){
			var doneEvent = dsAddWayBill.submitSelected('/cl-restapi/monthlybillmanage/updatemonthlybill.do?monthlyBillNo='+monthlyBillNo);
			if (doneEvent) {
				doneEvent.done(function(result) {
					if (result.info) {
						var wayBillNos = dsMonthlyBill.getFieldValue("wayBillNos");
						dsWayBill.query({"wayBillNos" : wayBillNos}).done(function(){
							alert(result.info);
							dialogToAddWayBill.close();
						});
					} else {
//						console.log(result.errorMessage);
//						Clui.alert(result.errorMessage);
					}
				})
//				doneEvent.fail(function(errorCode, errorMsg){
//					Clui.alert(errorCode.errorMessage);
//			});
			}
		},
	}
	
	/**
	 * 动态给按钮加事件
	 */
	var eventMap = {
		'#btnSearch click' : events.query,
		'#btnCancel click' : events.cancel,
		'#btnexport click' : events.dsTableExports,
		'#btnWayBillAdd click' : events.wayBillAdd,
		'#btnWayBillAddSearch click' : events.wayBillQuery,
		'#btnWayBillAddCancel click' : events.wayBillCancel,
		'#btnWayBillAddSubmit click' : events.wayBillAddSubmit,
	};
	Utils.fireEvent(eventMap);
	
	
	var monthlyBillNo = null;//用于记录点击详细或修改时所对应的月结单号
	
	//弹出窗显示函数 key=1 显示明细，key=2显示修改
	showPage = function(key){
		var wayBillNos = dsMonthlyBill.getFieldValue("wayBillNos");
		monthlyBillNo = dsMonthlyBill.getFieldValue("monthlyBillNo");
		dsWayBill.query({"wayBillNos" : wayBillNos}).done(function(){
			if(key == 1){
				dialogDetail.show();
			}else if(key == 2){
				var paidState = dsMonthlyBill.getFieldValue("paidState");
            	if(paidState == 0){
            		dialogUpdate.show();
            	}else{
            		Clui.alert("此月结单已收款不能再修改！");
            	}
			}
		});
	};
	
	//调用运单查询页面
	window.showWayBillAction = function(wayBillNo){
		DetailView.showPage(wayBillNo, 1);
	};
	
	//删除操作
	window.deleteAction = function() {
		var wayBillNo = dsWayBill.getFieldValue("wayBillNo");
		Clui.confirm('确定删除运单号为： '+wayBillNo+'的记录?',function(){
			dsWayBill.deleteRecord();
			dsWayBill.submitUrl("/cl-restapi/monthlybillmanage/updatemonthlybill.do?monthlyBillNo="+monthlyBillNo);
			var doneEvent=dsWayBill.submit();
			if (doneEvent) {
				doneEvent.done(function(result) {
					if (result) {
						if (result.info=="删除成功！") {
							Clui.alert("删除成功！");
						}else if(result.info == "全部删除！"){
							dialog2.close();
							var doneEvent = dsMonthlyBill.query(criteriaData);
							if (doneEvent) {
								doneEvent.done(function(result) {
									if (result && result.main) {
									}
								})
							}
						} else {
							Clui.alert("删除出现错误！");
						}
					} 
				});
			};
		});
	};
	
	//----------------------------Dialog----------------------------//
	
	// 创建添加运单的弹出窗
	var dialogToAddWayBill = Clui.createDialog({
		title : '添加运单',
		contentId : 'dialogAddMonthlyBill',
		width : "90%",
		height : 500,
		buttons: []
	});
	
	//创建月结单明细弹出窗
	var dialogDetail = Clui.createDialog({
		title : '月结单明细',
		contentId : 'monthlyBillDetailShow',
		width : "90%",
		height : 400,
		buttons:[]
	});
	
	//创建月结单修改弹出窗
	var dialogUpdate = Clui.createDialog({
		title : '',
		contentId : 'monthlyBillDetailUpdate',
		width : "90%",
		height : 400,
		buttons:[]
	});
	//-------------------------Dialog---------------------------//
	
	//-------------------------表格操作------------------------------------//
	//月结单表格操作
	var commandCellRender1 = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '详细';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					setTimeout(function(){showPage(1);}, 1);
	            }
				
	            var dlt = document.createElement("a");
	            dlt.innerHTML = '修改';
	            dlt.href = 'javascript:void(0);';
	            dlt.onclick=function(){
	            		setTimeout(function(){showPage(2);}, 1);
	            }
	            
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(dlt);
			}
		};
	
	// 月结单表格特殊列表格
	childFldCfg1 = { type: "DBTable", dataset: "dsMonthlyBill",onlySpecifiedCol: true, rowHeight:28,
			 readOnly:true,fixedCols:0, hasSelectCol:true, hasSeqCol:true,
		columns: [
		          {cellRender: commandCellRender1,width:70,label:'操作'}, { field: "monthlyBillNo" }, { field: "customerName" },
		          { field: "monthlyAmount" }, { field: "creator" }, { field: "createTime" }
		        ]
	};
	
	//运单表格操作
	var commandCellRender2 = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '明细';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					var wayBillNo = dsWayBill.getFieldValue("wayBillNo");
					setTimeout(function(){showWayBillAction(wayBillNo);}, 1);
	            }
				
	            var dlt = document.createElement("a");
	            dlt.innerHTML = '删除';
	            dlt.href = 'javascript:void(0);';
	            dlt.onclick=function(){
	            	setTimeout(function(){deleteAction();}, 1);
	            }
	            
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(dlt);
			}
		};
	
	// 运单表格特殊列表格
	childFldCfg2 = { type: "DBTable", dataset: "dsWayBill",onlySpecifiedCol: true, rowHeight:28,
		columns: [
		          {cellRender: commandCellRender2,width:70,label:'操作'}, { field: "wayBillNo" }, { field: "senderCustomer" },
		          { field: "createTime" }, { field: "receiverCustomer" }, { field: "receiverDestination" }, { field: "receiverBranch" }
		          , { field: "prepaidAmount" }
		        ]
	};
	
	//添加运单表格操作
	var commandCellRender3 = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '明细';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					var wayBillNo = dsAddWayBill.getFieldValue("wayBillNo");
					setTimeout(function(){showWayBillAction(wayBillNo);}, 1);
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
			}
		};
	
	// 运单表格特殊列表格
	childFldCfg3 = { type: "DBTable", dataset: "dsAddWayBill",onlySpecifiedCol: true, rowHeight:28,
			 readOnly:true,fixedCols:0, hasSelectCol:true, hasSeqCol:true,
		columns: [
		          {cellRender: commandCellRender3,width:65,label:'操作'}, { field: "wayBillNo" }, { field: "senderCustomer" },
		          { field: "createTime" }, { field: "receiverCustomer" }, { field: "receiverDestination" }, { field: "receiverBranch" }
		          , { field: "prepaidAmount" }
		        ]
	};
	//-------------------------表格操作------------------------------------//
	
	// 监听
	dsAddWayBill.datasetListener(doDatasetEvent);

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
		var selectData = dsAddWayBill.selectedRecords();
		var count = 0;
		$.each(selectData, function(key, value) {
			if(value.prepaidAmount > 0){
				count = Utils.accAdd(count, value.prepaidAmount);
			}
		})
		$('#monthlyAmount').text(count);
	}
	
	jslet.ui.install(null, parent.globalModule.pageDone);
	
});