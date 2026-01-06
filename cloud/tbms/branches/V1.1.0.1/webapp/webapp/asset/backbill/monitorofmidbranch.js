/**
 * Title: 回单监控（中转网点）
 * Author: wolf.lang
 * Date: 2015-03-25
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./monitorofmidbranch-ds"),
		DetailView = require('../waybill/waybilldetail');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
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
	BizCommonUtils.createAction('monitorofmidbranch_menu', actions);
	        	
	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '详细信息',
		contentId : 'backBillDetail',
		width : "90%",
		height : 400,
		buttons:[]
	});
	
	DataSet.showDetailPage = function(data,type) {
		DataSet.dsBackBillDetail.queryUrl("/cl-restapi/backbillmonitor/querydetail.do");
		DataSet.dsBackBillDetail.query({"branchCode":data,"type":type,"senderTime":dsCriteria.getFieldValue("senderTime")}).done(function(){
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
		
		//将默认时间绑定到field上
		dsCriteria.setFieldValue('senderTime',Utils.newDate(startTime), 0);
		dsCriteria.setFieldValue('senderTime',Utils.newDate(endTime), 1);	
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