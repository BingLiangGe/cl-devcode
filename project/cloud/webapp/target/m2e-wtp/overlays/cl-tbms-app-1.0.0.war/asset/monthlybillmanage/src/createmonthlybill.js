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
		Utils = require("utils"),
		DetailView = require('../../waybill/src/waybilldetail'),
		Filesystem = require('filesystem'),
		DataSet = require("./createmonthlybill-ds");
	
	var dsDataCriteria = DataSet.dsDataCriteria,
		dsWayBill = DataSet.dsWayBill;
	
	var criteriaData = [];//查询一次就记录一次查询条件里面的数据
	var setDefaultDate = function(){
		//设置默认时间为当天00：00:00；
		var etd = new Date();
		dsDataCriteria.setFieldValue('sendDate', etd, 0);
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setMonth(eta.getMonth()-1);
		dsDataCriteria.setFieldValue('sendDate', eta, 1);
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
					doneEvent.done(function(result) {
						criteriaData = dsDataCriteria.getRecord();
						if (result && result.main) {
						console.log("查询成功！");
						}
					})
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
		    	var fileName = '月结单.csv', data = dsWayBill.exportCsv(true, true);
		    	console.log(data);
		    	this.writeFile(fileName,data,'text/csv');
		    	var downUrl = root+'/'+fileName;
		    	Clui.exports(downUrl);
		    };
		},
		
		submit : function(){
			Clui.confirm("是否确认生成月结单？", function(){
				$.post('/cl-restapi/monthlybillmanage/getmonthlybillno.do', function(data) {
					if (data.Message == 1) {
						var settings = {
								monthlyBillNo : data.monthlyBillNo,
								monthlyTotalFee : monthlyTotalFee,
						};
						var doneEvent = dsWayBill.submitSelected("/cl-restapi/monthlybillmanage/save.do", false, settings);
						if(doneEvent){
							doneEvent.done(function(result) {
								if(result.info == "true"){
									$('#monthlyBillNo').text(data.monthlyBillNo);
									console.log("单号为： "+data.monthlyBillNo+" 的月结单生成成功！");
									dsWayBill.query(criteriaData);
									dialog.show();
								}else{
									Clui.alert(result.info);
								}
							})
							doneEvent.fail(function(errorCode, errorMsg){
								Clui.alert(errorCode.errorMessage);
							});
						}
					} else {
						Clui.alert("月结单生成失败!");
						console.log('月结单号生成失败');
					}
				});
			});
		},
	}
	
	/**
	 * 动态给按钮加事件
	 */
	var eventMap = {
		'#btnSearch click' : events.query,
		'#btnSubmit click' : events.submit,
		'#btnCancel click' : events.cancel,
		'#btnexport click' : events.dsTableExports,
	};
	Utils.fireEvent(eventMap);
	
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
	
	// 创建弹出窗
	var dialog = Clui.createDialog({
		title : '',
		contentId : 'dialogMonthlyBill',
		width : 350,
		height : 200,
		buttons: []
	});
	
	window.showWayBillAction = function(wayBillNo){
		DetailView.showPage(wayBillNo, 1);
};
	jslet.ui.install(null, parent.globalModule.pageDone);
	
});