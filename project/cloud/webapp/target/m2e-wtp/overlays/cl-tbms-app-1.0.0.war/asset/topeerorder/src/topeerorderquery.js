/*
 * Title: 转同行运单信息查询JS 
 * Author: summer.wu 
 * Date: 2015-01-29
 */
define(function(require) {

	var $ = require("$"),
		Clui = require("clui"), 
		jslet = require("jslet-ui"), 
		DataSet = require("./topeerorderquery-ds"), 
		Utils = require("utils");

	var dsvehicles = DataSet.dsvehicles, 
	    dsvehiclesupplier = DataSet.dsvehiclesupplier, 
	    dsBranch = DataSet.dsBranch, 
	    dsTopeerOrderDetail = DataSet.dsTopeerOrderDetail, 
	    dsDataCriteria = DataSet.dsDataCriteria, 
    	dsTopeerOrder = DataSet.dsTopeerOrder;

	dsDataCriteria.insertRecord();
	//设置默认时间为当天00：00:00；
	datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	//设置默认时间为当天23:59:59；
	dateend= new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);

	dsDataCriteria.setFieldValue('etd', datestart, 0);
	dsDataCriteria.setFieldValue('etd',dateend, 1);

	dsBranch.recordClass("com.chenlai.cloud.tms.branch.Branch");
	dsBranch.queryUrl("/cl-restapi/branch/getpeerbranch.do");
	dsBranch.query();

	dsTopeerOrder
			.recordClass("com.chenlai.cloud.tms.stowage.topeerorder.ToPeerOrder");
	dsTopeerOrder.queryUrl("/cl-restapi/topeerorder/querytopeerorder.do");

	//查询
	function query() {
		if (dsDataCriteria.confirm()) {
			var doneEvent = dsTopeerOrder.query(dsDataCriteria.getRecord());
			if (doneEvent) {
				doneEvent.done(function(result) {
					if (result && result.main) {
						console.log('查询成功');
					}
				})
			}
		  }
		};
    //查询
	query();
	
	// 构建事件
	var event = {
		query : function() {
			query();
		},

		criteriaCancel : function() {
			if(dsDataCriteria){
				dsDataCriteria.deleteRecord();
				dsDataCriteria.cancel();
				dsDataCriteria.insertRecord();
				//设置默认时间为当天00：00:00；
				datestart = new Date();
				datestart.setHours(0);
				datestart.setMinutes(0);
				datestart.setSeconds(0);
				//设置默认时间为当天23:59:59；
				dateend= new Date();
				dateend.setHours(23);
				dateend.setMinutes(59);
				dateend.setSeconds(59);

				dsDataCriteria.setFieldValue('etd', datestart, 0);
				dsDataCriteria.setFieldValue('etd',dateend, 1);
			}
		}
	};

	var eventMap = {
		"#btnSearch click" : event.query,
		"#btnCancel click" : event.criteriaCancel,
	};

	Utils.fireEvent(eventMap);

	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '',
		contentId : 'dialogTopeerorderdetail',
		width : 650,
		height : 550,
		buttons:[]
	});

	DataSet.showConfirmPage = function() {
		var topeerorderno = DataSet.dsTopeerOrder.getFieldValue('toPeerOrderNo');
		DataSet.dsTopeerOrderDetail.queryUrl("/cl-restapi/topeerorder/gettopeerorderdetail.do?topeerorderno="+ topeerorderno);
		DataSet.dsTopeerOrderDetail.query();
		dialog.show();
	};
	
	window.doGetFilterByPeerBranchCode=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};

	jslet.ui.install(null, parent.globalModule.pageDone);

});