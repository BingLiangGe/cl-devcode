/**
 * Title: 打印创建
 * Author: vincent.deng
 * Date: 2015-03-23
 */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require('common').utils,//引入公共资源包
		BizUtils = require('bizcommon').bizutils,
		Clui = require("clui"),
		DataSet = require("./bizlog-ds");
		
	var menuId = Utils.request('menuId');
	
	//取得数据集
	var dsbizlogTable = DataSet.dsbizlogTable,	
	dsCriteria = DataSet.dsCriteria,
	dsbizlogmodifyTable = DataSet.dsbizlogmodifyTable,
	dsbizlogdeleteTable = DataSet.dsbizlogdeleteTable;

	
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('operateTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	setDefaultTime();
	
//	dsbizlogTable.queryUrl("/cl-restapi/bizlog/findbizlog.do");
//	dsbizlogTable.query(dsCriteria.getRecord()).done(function(data){	    		 
//	 });
	
	

	//查看日志明细
	DataSet.showLogDetail = function(data){
		var logId = data.logId;
		var action = data.action;
		var operateTime = data.operateTime;
		var boCode = data.boCode;
		if(action=="U"){
			dsbizlogmodifyTable.queryUrl("/cl-restapi/bizlog/findBizLogDetail.do");
			dsbizlogmodifyTable.query({"logId":logId, "operateTime":operateTime, "boCode":boCode}).done(function(data){
			    dialog.show();	
			 });
	        
		}
		if(action=="D"){
			dsbizlogdeleteTable.queryUrl("/cl-restapi/bizlog/findBizLogDetail.do");
			dsbizlogdeleteTable.query({"logId":logId, "operateTime":operateTime, "boCode":boCode}).done(function(data){
				dialogdd.show();
			 });
	        
		}
		
	}
		
	/**
	 * 事件组
	 */
	var events = {
		Search : function(){
			dsbizlogTable.queryUrl("/cl-restapi/bizlog/findbizlog.do");
			dsbizlogTable.query(dsCriteria.getRecord()).done(function(data){	    		 
	    	 });	    						
		}
	};
	
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.Search, actionCode: 'log_bizlog_query'},	
	               ];
	BizUtils.createAction('log_bizlog', actions);

	            	
	var dialog = Clui.createDialog({
		title: '操作日志',
		contentId: 'log',
		width: 820,
        height: 300,
        buttons:[]
	});
	
	var dialogdd = Clui.createDialog({
		title: '操作日志',
		contentId: 'logd',
		width: 820,
        height: 300,
        buttons:[]
	});
	
	function setDefaultTime(){
		//设置默认时间为当天00：00:00；
		var etd = new Date();
		etd.setMonth(etd.getMonth()-1);
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		dsCriteria.setFieldValue('operateTime', etd, 0);
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsCriteria.setFieldValue('operateTime', eta, 1);
	}


				
    Utils.autoPageSize(180);
    
	// 展示jslet控件效果
	jslet.ui.install(null,function() {
		parent.globalModule.pageDone(menuId);
	});
	
});