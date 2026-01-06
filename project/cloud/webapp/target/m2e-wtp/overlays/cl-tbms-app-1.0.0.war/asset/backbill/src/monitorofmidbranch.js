/**
 * Title: 回单监控（中转网点）
 * Author: wolf.lang
 * Date: 2015-03-25
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("utils"),
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./monitorofmidbranch-ds"),
		DetailView = require('../../waybill/src/waybilldetail');
	
	//取得数据集
	var dsTable = DataSet.dsTable,
		dsCriteria = DataSet.dsCriteria,
		dsBackBillDetail = DataSet.dsBackBillDetail;
	
	setDefaultTime();
	
	// 初始化控件
	dsTable.dataList(null);
	dsTable.queryUrl('/cl-restapi/backbillmonitor/midbranchquery.do');
	
	/**
	 * 事件组
	 */
	var events = {
		cancel : function(){
			dsCriteria.cancel();
			setDefaultTime();
		},
		search : function(){
			dsTable.query(dsCriteria.getRecord());
		}
	};
	
	var eventMap = {
		"#btnCancel click":events.cancel,
		"#btnSearch click":events.search
	};
	
	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '详细信息',
		contentId : 'backBillDetail',
		width : "90%",
		height : 400,
		buttons:[]
	});

	DataSet.showDetailPage = function(data) {
		DataSet.dsBackBillDetail.queryUrl("/cl-restapi/backbillmonitor/querydetail.do");
		DataSet.dsBackBillDetail.query({"backBillNos":data});
		dialog.show();
	};
	
	//详情
	DataSet.showPage = function(){
		var wayBillNo = dsBackBillDetail.getFieldValue('waybillNo');
		DetailView.showPage(wayBillNo, 1);
	};
	
	function setDefaultTime(){
		//设置默认的查询时间
		startTime = moment().hour(0).minute(0).second(0).subtract(1, 'months').format("YYYY-MM-DD HH:mm:ss");

		endTime= moment().hour(23).minute(59).second(59).format("YYYY-MM-DD HH:mm:ss");
		
		//将默认时间绑定到field上
		dsCriteria.setFieldValue('senderTime', new Date(startTime), 0);
		dsCriteria.setFieldValue('senderTime',new Date(endTime), 1);	
	}
	
	//启用事件
	Utils.fireEvent(eventMap);
	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});