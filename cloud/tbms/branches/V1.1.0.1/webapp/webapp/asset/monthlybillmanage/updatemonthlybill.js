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
		Utils = require("common").utils,
		DetailView = require('../waybill/waybilldetail'),
		DataSet = require("./updatemonthlybill-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var ENI = require('common').ENI;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var dsDataCriteria = DataSet.dsDataCriteria,
		dsWayBill = DataSet.dsWayBill,
		dsMonthlyBill = DataSet.dsMonthlyBill,
		dsAddWayBill = DataSet.dsAddWayBill,
		dsAddWayBillDataCriteria = DataSet.dsAddWayBillDataCriteria;
	
	// 创建网点数据集
	var	dsBranch = DataSet.dsBranch;
	// 创建目的地数据集
	var dsDestination = DataSet.destinationDs;
	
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
		etd.setHours(23);
		etd.setMinutes(59);
		etd.setSeconds(59);
		dsDataCriteria.setFieldValue('createTime', etd, 1);
		dsAddWayBillDataCriteria.setFieldValue('sendDate',etd,1);
		//设置为当前时间的前一个月；
		var eta = new Date();
		eta.setHours(0);
		eta.setMinutes(0);
		eta.setSeconds(0);
		eta.setMonth(eta.getMonth()-1);
		dsDataCriteria.setFieldValue('createTime', eta, 0);
		dsAddWayBillDataCriteria.setFieldValue('sendDate', eta, 0);
	};
	setDefaultDate();
	
	/**
	 * 事件组
	 */
	var events = {
		query : function() {
				var doneEvent = dsMonthlyBill.query(dsDataCriteria.getRecord());
				if (doneEvent) {
					$('body').showLoading();
					doneEvent.done(function(result) {
						criteriaData = dsDataCriteria.getRecord();
						if (result && result.main) {
						}
						$('body').hideLoading();
					});
				};
		},
		
		cancel : function(){
			dsDataCriteria.deleteRecord();
			setDefaultDate();
		},
		
		//新增运单
		wayBillAdd: function(){
			var customer = dsMonthlyBill.getFieldValue("customerName");
			dsAddWayBillDataCriteria.setFieldValue("customer",customer);
			var doneEvent = dsAddWayBill.query(dsAddWayBillDataCriteria.getRecord());
			if (doneEvent) {
				doneEvent.done(function(result) {
					if (result && result.main) {
						dialogUpdate.hide();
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
					if (result && result.main) {
					}
				});
			};
		},
		
		//新增运单的查询清空
		wayBillCancel : function(){
			dsAddWayBillDataCriteria.cancel();
			dsAddWayBillDataCriteria.deleteRecord();
			//设置为当前时间；
			var etd = new Date();
			etd.setHours(23);
			etd.setMinutes(59);
			etd.setSeconds(59);
			dsAddWayBillDataCriteria.setFieldValue('sendDate',etd,1);
			//设置为当前时间的前一个月；
			var eta = new Date();
			eta.setHours(0);
			eta.setMinutes(0);
			eta.setSeconds(0);
			eta.setMonth(eta.getMonth()-1);
			dsAddWayBillDataCriteria.setFieldValue('sendDate', eta, 0);
			var customer = dsMonthlyBill.getFieldValue("customerName");
			dsAddWayBillDataCriteria.setFieldValue("customer",customer);
		},
		
		//保存需要新增的运单
		wayBillAddSubmit : function(){
			var submitData = dsAddWayBill.selectedRecords();
			if(submitData == null || !submitData.length > 0){
				Clui.show("请先选择一条纪录再保存！",null,"warning");
				return;
			}
			var doneEvent = dsAddWayBill.submitSelected('/cl-restapi/monthlybillmanage/updatemonthlybill.do?monthlyBillNo='+monthlyBillNo);
			if (doneEvent) {
				doneEvent.done(function(result) {
					if(!result) { 
				        return;
				    }
					var data = result.extraInfo;
					if (data) {
						dsMonthlyBill.setFieldValue("wayBillNos",data.wayBillNos);
						dsWayBill.query({"wayBillNos" : data.wayBillNos}).done(function(){
							Clui.alert(data.info);
							dialogToAddWayBill.close();
							dialogUpdate.show();
							var doneEvent = dsMonthlyBill.query(criteriaData);
							doneEvent.done(function(result) {
								});
						});
					} else {
						Clui.alert(result.errorMessage);
					}
				})
			}
		},
		
		// 月结单导出
		dsTableExports: function(e){
			dsMonthlyBill.iterate(function(){
			 	this.getField('wayBillNos').visible(false);
			}); 
			
			var fileName = '月结单.xlsx', data = dsMonthlyBill.exportCsv(true, true);
			ENI.exports(data, fileName);
			
			dsMonthlyBill.iterate(function(){
			 	this.getField('wayBillNos').visible(true);
			}); 
		},
		
		//月结单明细导出
		wayBillDetailExport : function(e){
			var monthlyBillNo = dsMonthlyBill.getFieldValue("monthlyBillNo");
			var fileName ="月结单号为"+ monthlyBillNo + '的明细.xlsx', data = dsWayBill.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		//月结单明细打印
		dataPrint : function(){
			var monthlyBillNo = dsMonthlyBill.getFieldValue("monthlyBillNo");
				var settings={"monthlyBillNo" : monthlyBillNo};
				printMethod(settings);
		},
		
		print : function(){
			var selectData = dsMonthlyBill.selectedRecords();
			if(!selectData){
				Clui.show("请选择记录后再进行生成操作",null,"warning");
				return;
			}else if(selectData.length <= 0){
				Clui.show("请选择记录后再进行生成操作",null,"warning");
				return;
			}
			for(var key in selectData){
				var settings={"monthlyBillNo" : selectData[key].monthlyBillNo};
				printMethod(settings);
			}
		}	
	}
	//打印方法
	function printMethod(settings){
			if(settings){
			var url = '/cl-restapi/monthlybillmanage/printdata.do';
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
					
					BizCommonUtils.printReport({'view_monthlybill': dtl}, user.tenantId, '月结清单');
				}
			});
			}
	}
	/**
	 * 动态给按钮加事件
	 */
	var actions =  [
	        		{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: ''},
	        		{selector: '#btnSearch', evt:'click', func:events.query, actionCode: 'monthlybill_update_query'},
	        		{selector: '#btnWayBillAdd', evt:'click', func:events.wayBillAdd, actionCode: 'monthlybill_update_edit'},
	        		{selector: '#btnWayBillAddSearch', evt:'click', func:events.wayBillQuery, actionCode: 'monthlybill_update_query'},
	        		{selector: '#btnWayBillAddCancel', evt:'click', func:events.wayBillCancel, actionCode: ''},
	        		{selector: '#btnWayBillAddSubmit', evt:'click', func:events.wayBillAddSubmit, actionCode: 'monthlybill_update_edit'},
	        		{selector: '#btnexport', evt:'click', func:events.dsTableExports, actionCode: 'monthlybill_update_query'},
	        		{selector: '#btnWayBillDetailExport', evt:'click', func:events.wayBillDetailExport, actionCode: 'monthlybill_update_query'},
	        		{selector: '#btnPrintDetail', evt:'click', func:events.dataPrint, actionCode: 'monthlybill_update_query'},
	        		{selector: '#btnPrint', evt:'click', func:events.print, actionCode: 'monthlybill_update_query'}
	        	];
	
	BizCommonUtils.createAction('fin_monthlybill_update', actions);
	
	
	var monthlyBillNo = null;//用于记录点击详细或修改时所对应的月结单号
	
	//弹出窗显示函数 key=1 显示明细，key=2显示修改
	showPage = function(key){
		var wayBillNos = dsMonthlyBill.getFieldValue("wayBillNos");
		monthlyBillNo = dsMonthlyBill.getFieldValue("monthlyBillNo");
		dsWayBill.query({"wayBillNos" : wayBillNos}).done(function(){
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
			dialogUpdate.hide();
		}else if(reference == 2){
			dialogToAddWayBill.hide();
		}
		DetailView.showPage(wayBillNo, 1, function(f,r){
			if(r == 1){
				dialogUpdate.show();
			}else if(r == 2){
				dialogToAddWayBill.show();
			}
		}, reference);
		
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
					if(!result) { 
				        return;
				    }
					var data = result.extraInfo;
					if (data) {
						dsMonthlyBill.setFieldValue("wayBillNos",data.wayBillNos);
						dsWayBill.query({"wayBillNos" : data.wayBillNos}).done(function(){
							if (data.info) {
								Clui.alert(data.info);
								if(data.info == "全部删除！"){
									dialogUpdate.close();
								}
							} else {
								Clui.alert("删除出现错误！");
							}
							var doneEvent = dsMonthlyBill.query(criteriaData);
							doneEvent.done(function(result) {
								});
						});
					} else{
						Clui.alert(result.errorMessage);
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
		height : 530,
		buttons: [],
		cancel:function(){
			dialogUpdate.show();
		}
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
		title : '月结单修改',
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
		           {cellRender: commandCellRender1,width:70,label:'操作'}, {field: "monthlyBillNo"}, {field: "customerName"},
		           {field: "monthlyAmount"}, {field: "creator"}, {field: "createTime"}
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
					setTimeout(function(){showWayBillAction(wayBillNo, 1);}, 1);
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
		           {cellRender: commandCellRender2,width:70,label:'操作'}, {field: "wayBillNo"}, {field: "senderBranch"},{field: "senderCustomer"},
		           {field: "createTime" }, {field: "receiverCustomer"}, {field: "receiverDestination"}, {field: "receiverBranch"}, {field: "prepaidAmount"}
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
					setTimeout(function(){showWayBillAction(wayBillNo, 2);}, 1);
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
		          {cellRender: commandCellRender3,width:65,label:'操作'}, {field: "wayBillNo"}, { field: "senderBranch"},{field: "senderCustomer"},
		          {field: "createTime"}, {field: "receiverCustomer"}, {field: "receiverDestination"}, {field: "receiverBranch"}, {field: "prepaidAmount"}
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
				count = count + value.prepaidAmount;
			}
		})
		$('#monthlyAmount').text(count.toFixed(2));
	}
	
	Utils.autoPageSize(80);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});