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
		Utils = require("utils"),
		Filesystem = require('filesystem'),
		DetailView = require('../../waybill/src/waybilldetail'),
		DataSet = require("./backpaidmodify-ds");
	
	var dsDataCriteria = DataSet.dsDataCriteria,
		dsWayBill = DataSet.dsWayBill,
		dsBackPaidBill = DataSet.dsBackPaidBill,
		dsAddWayBill = DataSet.dsAddWayBill,
		dsAddWayBillDataCriteria = DataSet.dsAddWayBillDataCriteria;
	
	dsBackPaidBill.queryUrl("/cl-restapi/backpaidmodify/query.do");
	dsWayBill.recordClass("com.chenlai.cloud.tms.waybill.WayBill");
	dsWayBill.queryUrl("/cl-restapi/backpaidmodify/querywaybills.do");
	dsAddWayBill.recordClass("com.chenlai.cloud.tms.waybill.WayBill");
	dsAddWayBill.queryUrl("/cl-restapi/backpaidadd/findwaybills.do");
	
	var criteriaData = [];//查询一次就记录一次查询条件里面的数据
	
	var setDefaultDate = function(){
		//设置为当前时间的前一个月
		var etd = new Date();
		etd.setMonth(etd.getMonth()-1);
		dsDataCriteria.setFieldValue('createTime', etd, 0);
		
		//设置为当前时间
		var eta = new Date();
		dsDataCriteria.setFieldValue('createTime', eta, 1);
		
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
					doneEvent.done(function(result) {
						criteriaData = dsDataCriteria.getRecord();
						if (result && result.main) {
						}
					})
				}
			}
		},
		
		cancel : function(){
			dsDataCriteria.deleteRecord();
			setDefaultDate();
		},
		
		//导出
		dsTableExports: function(e){
			Filesystem.init();
		    Filesystem.done = function(root){
		    	var fileName = '回付清单.csv', data = dsBackPaidBill.exportCsv(true, true);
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
		},
		
		//保存需要新增的运单
		wayBillAddSubmit : function(){
			var doneEvent = dsAddWayBill.submitSelected('/cl-restapi/backpaidmodify/addwaybill.do',null,{'backPaidListNo' : backPaidListNo});
			if (doneEvent) {
				doneEvent.done(function(result) {
					var data = result.extraInfo;
					if (data) {
						dsWayBill.query({"waybillNos" : data.waybillNos}).done(function(){
							dsBackPaidBill.setFieldValue("waybillNos",data.waybillNos);
							Clui.show("运单添加成功！");
							dialogToAddWayBill.close();
						});
					} else {
					}
				});
			}
		},
		
		//打印函数
		print : function(){
			alert("打印待完成");
		}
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
		'#btnPrint click' : events.print
	};
	Utils.fireEvent(eventMap);
	
	
	var backPaidListNo = null;//用于记录点击详细或修改时所对应的回付清单号
	
	//弹出窗显示函数 key=1 显示明细，key=2显示修改
	showPage = function(key){
		var waybillNos = dsBackPaidBill.getFieldValue("waybillNos");
		backPaidListNo = dsBackPaidBill.getFieldValue("backPaidListNo");
		dsWayBill.query({"waybillNos" : waybillNos}).done(function(data){
			if(key == 1){
				dialogDetail.show();
			}else if(key == 2){
				//var paidState = dsBackPaidBill.getFieldValue("paidState");
            	//if(paidState == 0){
            		dialogUpdate.show();
//            	}else{
//            		Clui.alert("此回付清单已收款不能再修改！");
//            	}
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
			dsWayBill.submitUrl("/cl-restapi/backpaidmodify/deletewaybill.do");
			var doneEvent=dsWayBill.submit({"backPaidListNo":backPaidListNo,"wayBillNo":wayBillNo,"status":"d"});
			if (doneEvent) {
				doneEvent.done(function(result) {
					var data = result.extraInfo;
					if (data) {
						dsBackPaidBill.setFieldValue("waybillNos",data.waybillNos);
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
		buttons: []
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
		title : '',
		contentId : 'backPaidBillDetailUpdate',
		width : "92%",
		height : 450,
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
					setTimeout(function(){showWayBillAction(wayBillNo);}, 1);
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
		columns: [
		          {cellRender: commandCellRender2,width:70,label:'操作'}, { field: "wayBillNo" }, { field: "senderCustomer" },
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
		          {cellRender: commandCellRender3,width:65,label:'操作'}, {field: "backBillNo"}, { field: "wayBillNo" }, { field: "senderCustomer" },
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
				count = Utils.accAdd(count, value.backpaidAmount);
			}
		})
		$('#backPaidAmount').text(count);
	}
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	
	jslet.ui.install(null, parent.globalModule.pageDone);
	
});