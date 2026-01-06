/*
 * Title: 群发消息查询
 * Author: abin.ge
 * Date: 2015-10-21
 */
define(function(require) {
	var $ = require("$"), 
	jslet = require("jslet-ui"),
	Clui = require("clui"),
	Utils = require("common").utils;
	var BizCommonUtils = require("bizcommon").bizutils;
	
	
	DataSet = require("./bulkmessagingquery-ds")
	
	var menuId = Utils.request('menuId');
	var bulkMessagingCriteria =DataSet.bulkMessagingCriteria,
	
	dsBulkMessagingQuery = DataSet.dsBulkMessagingQuery;

	dsBulkMessagingQuery.recordClass('com.chenlai.cloud.boss.onlinemessage.entity.MessageQueryInfo');
	dsBulkMessagingQuery.queryUrl("/cl-restapi/bulkmessaging/message/query.do"); 
	
	// 设置默认值
	datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	datestart.setDate(datestart.getDate());
	// 设置默认时间为当天23:59:59；
	dateend = new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);
	
	bulkMessagingCriteria.setFieldValue('sendTime', datestart, 0);
	bulkMessagingCriteria.setFieldValue('sendTime', dateend, 1);
	
	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '消息内容',
		contentId : 'dialogmsgContent',
		width : 750,
		height : 500,
		buttons:[]
	});

	
	DataSet.showConfirmPage = function() {
	var msgContent = dsBulkMessagingQuery.getFieldValue('messageContent');
	$("#html").html(msgContent);
	dialog.show();
 };
	
	//事件组
	var events = {
			//查询
			btnQuery:function(){
		    	if(bulkMessagingCriteria.confirm()) {
		    		var queryData = bulkMessagingCriteria.getRecord();
		    		var timeStart = bulkMessagingCriteria.getFieldValue('sendTime',0).getTime();
					var timeEnd = bulkMessagingCriteria.getFieldValue('sendTime',1).getTime();
					if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('发布时间查询跨度不能超过一个月！');
						return false;
					}else if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('发布时间查询跨度不能超过一个月！');
						return false;
					}else{
						dsBulkMessagingQuery.query(bulkMessagingCriteria.getRecord());
					}
				}
			},
			//取消
			btnCancel:function(){
				bulkMessagingCriteria.dataList(null);
				//设置默认时间为当天00：00:00；
				var etd = new Date();
				etd.setHours(0);
				etd.setMinutes(0);
				etd.setSeconds(0);
				bulkMessagingCriteria.setFieldValue('sendTime', etd, 0);
				//设置默认时间为当天23：59:59；
				var eta = new Date();
				eta.setHours(23);
				eta.setMinutes(59);
				eta.setSeconds(59);
				bulkMessagingCriteria.setFieldValue('sendTime', eta, 1);
			}
		}
                         
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.btnQuery, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.btnCancel, actionCode: 'query'},
	];
	
	BizCommonUtils.createAction('b_onlinemessage_query', actions); 
 
	Utils.autoPageSize();
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

	
});
