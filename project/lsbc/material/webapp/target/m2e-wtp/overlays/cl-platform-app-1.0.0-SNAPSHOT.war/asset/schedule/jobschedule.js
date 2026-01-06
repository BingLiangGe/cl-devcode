/**
 * Title: schedule
 * Author: gavin.Zhou
 * Date: 2015-08-11
 * */
define(function(require) {
	// 引入所需要的第三方包
	var $ = require('$'), 
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		Utils = require('common').utils,
		DataSet = require("./jobschedule-ds.js");
	
	var BizUtils = require('bizcommon').bizutils;
	
	var menuId = Utils.request('menuId');
	
	var jobScheduleDS=DataSet.jobScheduleDS;
	var criteriaDs=DataSet.criteriaDs;
	jobScheduleDS.recordClass("com.chenlai.cloud.paas.schedule.entity.JobSchedule");
	jobScheduleDS.queryUrl("/cl-restapi/query/jobschedule.do");
	jobScheduleDS.submitUrl("/cl-restapi/save/jobschedule.do");
	jobScheduleDS.query();
	
	jobScheduleDS.datasetListener(function(eventType, dataset) {
		 if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
			 var taskId = jobScheduleDS.getFieldValue("taskId");  
			 var tenantId = jobScheduleDS.getFieldValue("tenantId");  
			 if(!taskId||!tenantId)
			 {
				 DataSet.jobScheduleDS.getField('taskId').disabled(false);  
				 DataSet.jobScheduleDS.getField('tenantId').disabled(false);  
			 }
		   }
       });
	// 构建事件
	var events = {
			//查询
	   doSearch: function(){
		   DataSet.jobScheduleDS.query(criteriaDs.getRecord());
		},
		//保存
		doSubmit : function(){
			 DataSet.jobScheduleDS.submit().done(function(data){
				if(!data) { 
				        return;
				   }
				Clui.show("操作成功。","success");
				jobScheduleDS.query();
			});
		},
		//清空
		doCancel: function(){
			DataSet.jobScheduleDS.cancel();
		},
		//清空查询条件
		doClear:function(){
			DataSet.criteriaDs.cancel();
		},
		//新增
		doNew : function(){
			DataSet.jobScheduleDS.appendRecord();
		},
		//删除
		doDelete:function(){
			Clui.confirm('确定删除吗?',function(){
				jobScheduleDS.deleteRecord();	
				var doneEvent = jobScheduleDS.submit();
				doneEvent.done(function(result){
					 if(!result) { 
					        return;
					    }
					Clui.show("删除成功!");
				});
			});
		},
		//立即启动
		doStarUp:function(){
			var scheduleId = jobScheduleDS.getFieldValue("scheduleId");
			Utils.ajax({
				url : '/cl-restapi/startup/server.do',
				data : {"scheduleId":scheduleId},
				success : function(data){
					if(data && data.result == "success"){
						dsPreStowage.query();
						Clui.show("启动成功！","success");
					}else{
						Clui.show("启动失败！","error");
					}
				}
			});	
		}
	};
	/**
	 * 按钮绑定事件
	 */
	var actions =  [
	   // {selector: '#btnStartUp', evt:'click', func:events.doStarUp, actionCode: 'edit'},
	    {selector: '#btnSearch', evt:'click', func:events.doSearch, actionCode: 'query'},
        {selector: '#btnCancle', evt:'click', func:events.doCancel, actionCode: 'edit'},
        {selector: '#btnClear', evt:'click', func:events.doClear, actionCode: 'edit'},
		{selector: '#addTask', evt:'click', func:events.doNew, actionCode: 'edit'},
		{selector: '#btnSubmit', evt:'click', func:events.doSubmit, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.doDelete, actionCode: 'edit'}
	];
	
	BizUtils.createAction('job_schedule', actions);
	// 展示jslet控件效果
	jslet.ui.install(null, function() {
		parent.globalModule.pageDone(menuId);
	});
});