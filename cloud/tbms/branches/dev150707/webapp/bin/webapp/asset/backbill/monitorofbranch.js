/**
 * Title: 回单监控（网点）
 * Author: wolf.lang
 * Date: 2015-03-19
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./monitorofbranch-ds"),
		DetailView = require('../waybill/waybilldetail');
	var isWelcome =  Utils.request("isWelcome");//欢迎页未返回单
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	//取得数据集
	var dsTable = DataSet.dsTable,
		dsCriteria = DataSet.dsCriteria,
		dsBackBillDetail = DataSet.dsBackBillDetail;
	
	setDefaultTime();
	// 初始化控件
	dsTable.dataList(null);
	dsTable.queryUrl('/cl-restapi/backbillmonitor/branchquery.do');
	
	function queryWelcomDetail(){
		if(isWelcome == 'true'){
			dsCriteria.dataList(null);
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			//设置为当前时间的前一个月；
			var etm = new Date();
			etm.setHours(0);
			etm.setMinutes(0);
			etm.setSeconds(0);
			etm.setMonth(etm.getMonth()-1);
			
			dsCriteria.setFieldValue('senderTime', etm, 0);
			dsCriteria.setFieldValue('senderTime', eta, 1);
			dsCriteria.setFieldValue('branchCode', user.branchCode);
			dsTable.query(dsCriteria.getRecord()).done(function(data){
				dsCriteria.dataList(null);
				setDefaultTime();
			});
		}
	}
	queryWelcomDetail();
	/**
	 * 事件组
	 */
	var events = {
		cancel : function(){
			dsCriteria.dataList(null);
			setDefaultTime();
		},
		search : function(){
			if(dsCriteria.confirm()) {
				$("body").showLoading();
				var callBack = dsTable.query(dsCriteria.getRecord());
				if(callBack){
					callBack.done(function(){
						$("body").hideLoading();
					});
					callBack.fail(function(){
						$("body").hideLoading();
					});
				}else{
					$("body").hideLoading();
				}
			}
		}
	};
	
	var actions =  [
		{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'backbill_query'},
		{selector: '#btnSearch', evt:'click', func:events.search, actionCode: 'backbill_query'}
	];
	BizCommonUtils.createAction('monitorofbranch_menu', actions);
	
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
		var params = data.split("_");
		DataSet.dsBackBillDetail.query({"branchCode":params[0],"type":params[1],"senderTime":dsCriteria.getFieldValue("senderTime")}).done(function(){
			dialog.show();
		});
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

		dsCriteria.setFieldValue('senderTime', Utils.newDate(startTime), 0);
		dsCriteria.setFieldValue('senderTime', Utils.newDate(endTime), 1);
	}
	
	
	
	// 客户按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	window.previewImage = function(obj){
		var url = obj.getAttribute('data-href');
		//判断url是否为文件名称
		if (!Utils.isUrl(url)) {
			url = Utils.getImageURL(Utils.getUser(), url);
		}
			Clui.previewImage(url);
	}
	
	Utils.autoPageSize(60);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});