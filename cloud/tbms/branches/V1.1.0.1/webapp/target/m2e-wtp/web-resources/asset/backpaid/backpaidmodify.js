/**
 * Title:回付清单修改
 * Author: wolf.lang
 * Date: 2015-04-20
 */
define(function(require){
	
	// 引入所需要的第三方包
	var Clui = require("clui"), 
		$ = require('$'),
		jslet = require("jslet-ui"), 
		Utils = require("common").utils,
		DetailView = require('../waybill/waybilldetail'),
		DataSet = require("./backpaidmodify-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var ENI = require('common').ENI;

	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	var dsDataCriteria = DataSet.dsDataCriteria,
		dsWayBill = DataSet.dsWayBill,
		dsBackPaidBill = DataSet.dsBackPaidBill,
		dsAddWayBill = DataSet.dsAddWayBill,
		dsAddWayBillDataCriteria = DataSet.dsAddWayBillDataCriteria;
	
	// 创建网点数据集
	var	dsBranch = DataSet.dsBranch;
	// 创建目的地数据集
	var dsDestination = DataSet.destinationDs;
	
	dsBackPaidBill.queryUrl("/cl-restapi/backpaidmodify/query.do");
	dsWayBill.recordClass("com.chenlai.cloud.tms.waybill.WayBill");
	dsWayBill.queryUrl("/cl-restapi/backpaidmodify/querywaybills.do");
	dsAddWayBill.recordClass("com.chenlai.cloud.tms.waybill.WayBill");
	dsAddWayBill.queryUrl("/cl-restapi/backpaidadd/findwaybills.do");
	
	var criteriaData = [];//查询一次就记录一次查询条件里面的数据
	
	var setDefaultDate = function(){
		//设置为当前时间的前一个月
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		etd.setMonth(etd.getMonth()-1);
		dsDataCriteria.setFieldValue('createTime', etd, 0);
		dsAddWayBillDataCriteria.setFieldValue('sendDate', etd, 0);
		
		//设置为当前时间
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsDataCriteria.setFieldValue('createTime', eta, 1);
		dsAddWayBillDataCriteria.setFieldValue('sendDate', eta, 1);
	};
	setDefaultDate();
	
	/**
	 * 事件组
	 */
	var events = {
		query : function() {
			if(dsDataCriteria.confirm()){
				var doneEvent = dsBackPaidBill.query(dsDataCriteria.getRecord());
				if (doneEvent) {
					$('body').showLoading();
					doneEvent.done(function(result) {
						criteriaData = dsDataCriteria.getRecord();
						if (result && result.main) {
						}
						$('body').hideLoading();
					})
				}
			}
		},
		
		cancel : function(){
			dsDataCriteria.deleteRecord();
			setDefaultDate();
		},
		
		//新增运单
		wayBillAdd: function(){
			var customerName = dsBackPaidBill.getFieldValue("customerName");
			dsAddWayBillDataCriteria.setFieldValue("customer",customerName);
			var doneEvent = dsAddWayBill.query(dsAddWayBillDataCriteria.getRecord());
			if (doneEvent) {
				doneEvent.done(function(result) {
//					criteriaData = dsDataCriteria.getRecord();
					if (result && result.main) {
						dialogUpdate.hide();
						dialogToAddWayBill.show();
					}
				})
			}
		},
		
		//查询需要新增的运单
		wayBillQuery: function(){
			var doneEvent = dsAddWayBill.query(dsAddWayBillDataCriteria.getRecord());
			if (doneEvent) {
				doneEvent.done(function(result) {
				
				});
			}
		},
		
		//新增运单的查询清空
		wayBillCancel : function(){
			dsAddWayBillDataCriteria.cancel();
			dsAddWayBillDataCriteria.deleteRecord();
			//设置为当前时间的前一个月
			var etd = new Date();
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			etd.setMonth(etd.getMonth()-1);
			dsAddWayBillDataCriteria.setFieldValue('sendDate', etd, 0);
			
			//设置为当前时间
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsAddWayBillDataCriteria.setFieldValue('sendDate', eta, 1);
			var customerName = dsBackPaidBill.getFieldValue("customerName");
			dsAddWayBillDataCriteria.setFieldValue("customer",customerName);
		},
		
		//保存需要新增的运单
		wayBillAddSubmit : function(){
			var submitData = dsAddWayBill.selectedRecords();
			if(submitData == null || !submitData.length > 0){
				Clui.show("请先选择一条纪录再保存！",null,"warning");
				return;
			}
			var doneEvent = dsAddWayBill.submitSelected('/cl-restapi/backpaidmodify/addwaybill.do',null,{'backPaidListNo' : backPaidListNo});
			if (doneEvent) {
				doneEvent.done(function(result) {
					 if(!result) { 
					        return;
					    }
					var data = result.extraInfo;
					if (data) {
						dsWayBill.query({"waybillNos" : data.waybillNos}).done(function(){
							dsBackPaidBill.setFieldValue("waybillNos",data.waybillNos);
							Clui.show("运单添加成功！");
							var doneEvent = dsBackPaidBill.query(criteriaData);
							if (doneEvent) {
								doneEvent.done(function(result) {
								})
							}
							dialogToAddWayBill.close();
							dialogUpdate.show();
						});
					} else {
						Clui.alert(result.errorMessage);
						dialogUpdate.show();
					}
				});
			}
		},
		
		//导出回复清单明细
		wayBillDetailExport: function(e){
			var backPaidListNo = dsBackPaidBill.getFieldValue("backPaidListNo");
			
			dsWayBill.iterate(function(){
			 	this.getField('showWayBillAction').visible(false);
			}); 	
			
			var fileName ="回付清单号为"+ backPaidListNo + '的明细.xlsx', data = dsWayBill.exportCsv(true, true);
			ENI.exports(data, fileName);
			
			dsWayBill.iterate(function(){
			 	this.getField('showWayBillAction').visible(true);
			}); 	
		},
		
		//导出回付清单
		dsTableExports: function(e){
			var fileName = '回付清单.xlsx', data = dsBackPaidBill.exportCsv(true, true);
			ENI.exports(data, fileName);
		},

		//打印回付清单
		print : function(){
			var selectData = dsBackPaidBill.selectedRecords();
			if(!selectData){
				Clui.show("请选择记录后再进行生成操作",null,"warning");
				return;
			}else if(selectData.length == 0){
				Clui.show("请选择记录后再进行生成操作",null,"warning");
				return;
			}
			for(var key in selectData){
				var settings={"backPaidListNo" : selectData[key].backPaidListNo};
				printMethod(settings);
			}
			
		},
		//打印回付清单
		printDetail:function(){
			var backPaidListNo = dsBackPaidBill.getFieldValue('backPaidListNo');
				var settings={"backPaidListNo" : backPaidListNo};
				printMethod(settings);
		}
	}
	//打印方法
	function printMethod(settings){
		if(settings){
			var url = '/cl-restapi/backpaidadd/printdata.do';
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
	/**
	 * 动态给按钮加事件
	 */
	var actions =  [
	        		{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: ''},
	        		{selector: '#btnSearch', evt:'click', func: events.query, actionCode: 'backpaidlist_update_query'},
	        		{selector: '#btnexport', evt:'click', func:events.dsTableExports, actionCode: 'backpaidlist_update_query'},
	        		{selector: '#btnWayBillAdd', evt:'click', func: events.wayBillAdd, actionCode: 'backpaidlist_update_edit'},
	        		{selector: '#btnWayBillAddSearch', evt:'click', func:events.wayBillQuery, actionCode: 'backpaidlist_update_query'},
	        		{selector: '#btnWayBillAddCancel', evt:'click', func: events.wayBillCancel, actionCode: ''},
	        		{selector: '#btnWayBillAddSubmit', evt:'click', func:events.wayBillAddSubmit, actionCode: 'backpaidlist_update_edit'},
	        		{selector: '#btnPrint', evt:'click', func: events.print, actionCode: 'backpaidlist_update_query'},
	        		{selector: '#btnWayBillDetailExport', evt:'click', func:events.wayBillDetailExport, actionCode: 'backpaidlist_update_query'},
	        		{selector: '#btnPrintDetail', evt:'click', func: events.printDetail, actionCode: 'backpaidlist_query'}
	        	];
	
	BizCommonUtils.createAction('fin_backpaidlist_update', actions);
	
	
	var backPaidListNo = null;//用于记录点击详细或修改时所对应的回付清单号
	
	//弹出窗显示函数 key=1 显示明细，key=2显示修改
	showPage = function(key){
		var waybillNos = dsBackPaidBill.getFieldValue("waybillNos");
		backPaidListNo = dsBackPaidBill.getFieldValue("backPaidListNo");
		dsWayBill.query({"waybillNos" : waybillNos}).done(function(data){
			if(key == 1){
				dialogDetail.show();
			}else if(key == 2){
            		dialogUpdate.show();
			}
		});
	};
	
	//调用运单查询页面
	window.showWayBillAction = function(wayBillNo, reference){
		if(reference == 1){
			dialogDetail.hide();
		}else if(reference == 2){
			dialogUpdate.hide();
		}else if(reference == 3){
			dialogToAddWayBill.hide();
		}
		DetailView.showPage(wayBillNo, 1, function(f,r){
			if(r == 1){
				dialogDetail.show();
			}else if(r == 2){
				dialogUpdate.show();
			}else if(r == 3){
				dialogToAddWayBill.show();
			}
		}, reference);
	};
	
	//删除操作
	window.deleteAction = function() {
		var wayBillNo = dsWayBill.getFieldValue("wayBillNo");
		Clui.confirm('确定删除运单号为： '+wayBillNo+'的记录?',function(){
			var backPaidMount = dsWayBill.getFieldValue("backpaidAmount");
			dsWayBill.deleteRecord();
			dsWayBill.submitUrl("/cl-restapi/backpaidmodify/deletewaybill.do");
			var doneEvent=dsWayBill.submit({"backPaidListNo":backPaidListNo,"wayBillNo":wayBillNo,"status":"d","backPaidMount":backPaidMount});
			if (doneEvent) {
				doneEvent.done(function(result) {
					if(!result) { 
				        return;
				    }
					var data = result.extraInfo;
					if (data.waybillNos != null) {
						dsBackPaidBill.setFieldValue("waybillNos",data.waybillNos);
						var doneEvent = dsBackPaidBill.query(criteriaData);
						if (doneEvent) {
							doneEvent.done(function(result) {
							})
						}
						Clui.show("运单删除成功！");
					}else if(data.waybillNos == null){
						dialogUpdate.close();
						var doneEvent = dsBackPaidBill.query(dsDataCriteria.getRecord());
						if (doneEvent) {
							doneEvent.done(function(result) {
								if (result && result.main) {
								}
							})
						}
						Clui.show("运单删除成功！");
					}
				});
			}
		});
	};
	
	//----------------------------Dialog----------------------------//
	
	// 创建添加运单的弹出窗
	var dialogToAddWayBill = Clui.createDialog({
		title : '添加运单',
		contentId : 'dialogAddWayBill',
		width : "90%",
		height : 500,
		buttons: [],
		cancel:function(){
			dialogUpdate.show();
		}
	});
	
	//创建回付清单明细弹出窗
	var dialogDetail = Clui.createDialog({
		title : '回付清单明细',
		contentId : 'backPaidBillDetailShow',
		width : "90%",
		height : 400,
		buttons:[]
	});
	
	//创建回付清单修改弹出窗
	var dialogUpdate = Clui.createDialog({
		title : '回付清单修改',
		contentId : 'backPaidBillDetailUpdate',
		width : "90%",
		height : 400,
		buttons:[]
	});
	//-------------------------Dialog---------------------------//
	
	//-------------------------表格操作------------------------------------//
	//回付清单表格操作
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
	
	// 回付清单表格特殊列表格
	childFldCfg1 = { type: "DBTable", dataset: "dsBackPaidBill",onlySpecifiedCol: true, rowHeight:28,
			 readOnly:true,fixedCols:0, hasSelectCol:true, hasSeqCol:true,
		columns: [
		          {cellRender: commandCellRender1,width:70,label:'操作'}, { field: "backPaidListNo" }, { field: "customerName" },
		          { field: "backPaidAmount" }, { field: "creator" }, { field: "createTime" }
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
					setTimeout(function(){
						showWayBillAction(wayBillNo, 2);
					}, 1);
	            }
				
	            var dlt = document.createElement("a");
	            dlt.innerHTML = '删除';
	            dlt.href = 'javascript:void(0);';
	            dlt.onclick=function(){
	            	setTimeout(function(){deleteAction()},1);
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
			readOnly:true,fixedCols:0, hasSelectCol:true, hasSeqCol:true,
		columns: [
		          {cellRender: commandCellRender2,width:70,label:'操作'}, { field: "wayBillNo" }, { field: "senderBranch" },{ field: "senderCustomer" },
		          { field: "createTime" }, { field: "receiverCustomer" }, { field: "receiverDestination" }, { field: "receiverBranch" }
		          , { field: "backpaidAmount" }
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
					setTimeout(function(){
						showWayBillAction(wayBillNo, 3);
					}, 1);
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
		          {cellRender: commandCellRender3,width:65,label:'操作'}, {field: "backBillNo"}, { field: "wayBillNo" }, { field: "senderBranch" }, { field: "senderCustomer" },
		          { field: "createTime" }, { field: "receiverDestination" }, { field: "receiverBranch" }
		          , { field: "backpaidAmount" }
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
	function countMonthlFee(){
		var selectData = dsAddWayBill.selectedRecords();
		var count = 0;
		$.each(selectData, function(key, value) {
			if(value.backpaidAmount > 0){
				count = count + value.backpaidAmount;
			}
		})
		$('#backPaidAmount').text(count.toFixed(2));
	}
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	Utils.autoPageSize(100);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});