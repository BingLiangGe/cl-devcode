/*
 * Title: 系统登录日志JS
 * Author: abin.ge
 * Date: 2015-12-11
 */
define(function(require) {

	var $ = require("$"), 
		Clui = require("clui"), 
		jslet = require("jslet-ui"), 
		Utils = require("common").utils,
		DataSet = require("./sysloginlog-ds");
	
	var BizUtils = require('bizcommon').bizutils;
	
	var menuId = Utils.request('menuId');

	var dsDataCriteria = DataSet.dsDataCriteria, 
	dsLoginlog = DataSet.dsLoginlog;

	dsLoginlog.recordClass('com.chenlai.cloud.paas.log.entity.LoginLog');
	dsLoginlog.queryUrl("/cl-restapi/sysloginlog/query.do");

	var beginTime = new Date();
	//预置开始时间
	function presetBeginTime() {
		beginTime = new Date();
		beginTime.setHours(0);
		beginTime.setMinutes(0);
		beginTime.setSeconds(1);
		dsDataCriteria.setFieldValue('loginTime', beginTime, 0);
	}
	
	var endTime = new Date();
	//预置结束时间
	function presetEndTime() {
		endTime = new Date();
		endTime.setHours(23);
		endTime.setMinutes(59);
		endTime.setSeconds(59);
		dsDataCriteria.setFieldValue('loginTime', endTime, 1);
	}
	
	function initCriteria() {
		presetBeginTime();
		presetEndTime();
	}
	
	// 查询
	function query() {
	 	 dsLoginlog.query(dsDataCriteria);
	}

	// 构建事件
	var event = {
		cancel : function() {
			if (dsDataCriteria) {
				initCriteria();
			}
		},
		query : function() {
			query();
		},
	};

	//初始化查询条件
	initCriteria();
	
	var actions = [ {
		selector : '#btnCancel',
		evt : 'click',
		func : event.cancel,
		actionCode : ''
	}, {
		selector : '#btnSearch',
		evt : 'click',
		func : event.query,
		actionCode : 'query'
	}, ];

	BizUtils.createAction('log_loginlog', actions);

	Utils.autoPageSize(60);
	// 展示jslet控件效果
	jslet.ui.install(null, function() {
		parent.globalModule.pageDone(menuId);
	});

});