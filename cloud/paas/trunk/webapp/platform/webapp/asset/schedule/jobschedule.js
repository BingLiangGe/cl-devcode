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
	
	// 查询数据集
	var dsCriteria=DataSet.dsCriteria;
	dsCriteria.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'tenantId') {
			queryJobDefination(fieldValue);
			
			// 清空列表
			jobScheduleDS.dataList(null);
		}
	});
	
	// 租户数据集
	var dsTenant=DataSet.dsTenant;
	dsTenant.queryUrl('/cl-restapi/tenant/query.do');
	dsTenant.query().done(function(data) {
		if(data && data.main && data.main.length > 0) {
			// 默认为第一个租户
			var tenantId = data.main[0].tenantId;
			dsCriteria.setFieldValue('tenantId', tenantId);
		}
	});
	
	// 任务定义数据集
	var dsJobDefination = DataSet.dsJobDefination;
	dsJobDefination.queryUrl('/cl-restapi/query/tasks.do');
    
	// 任务调度列表
	var jobScheduleDS=DataSet.jobScheduleDS;
	jobScheduleDS.recordClass("com.chenlai.cloud.paas.schedule.entity.JobSchedule");
	jobScheduleDS.queryUrl("/cl-restapi/query/jobschedule.do");
	jobScheduleDS.submitUrl("/cl-restapi/save/jobschedule.do");
	
	jobScheduleDS.datasetListener(function(eventType, dataset) {
		 if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
			 var taskId = jobScheduleDS.getFieldValue("taskId");  
			 var tenantId = jobScheduleDS.getFieldValue("tenantId");  
			 if(!taskId||!tenantId) {
				 jobScheduleDS.getField('taskId').disabled(false);  
				 jobScheduleDS.getField('tenantId').disabled(false);  
			 }
		 }
     });
	
	// 构建事件
	var events = {
	    //查询
	    doSearch: function(){
	    	var tenantId = dsCriteria.getFieldValue('tenantId');
			if(tenantId || tenantId === 0) {
				jobScheduleDS.query(dsCriteria.getRecord());
			} else {
				Clui.show("请选择租户!");
			}
	    },
	    
		//保存
		doSubmit : function(){
			 jobScheduleDS.submit().done(function(data){
				if(!data) { 
				        return;
				}
				Clui.show("操作成功。","success");
				events.doSearch();
			});
		},
		
		//清空查询条件
		doClear:function(){
			dsCriteria.cancel();
		},
		
		//新增
		doNew : function(){
			var tenantId = dsCriteria.getFieldValue('tenantId');
			if(tenantId || tenantId === 0) {
				jobScheduleDS.appendRecord();
				jobScheduleDS.setFieldValue('tenantId', tenantId);
			} else {
				Clui.show("请选择租户!");
			}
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
	    {selector: '#btnSearch', evt:'click', func:events.doSearch, actionCode: 'query'},
        {selector: '#btnClear', evt:'click', func:events.doClear, actionCode: 'edit'},
		{selector: '#addTask', evt:'click', func:events.doNew, actionCode: 'edit'},
		{selector: '#btnSubmit', evt:'click', func:events.doSubmit, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.doDelete, actionCode: 'edit'}
	];
	BizUtils.createAction('job_schedule', actions);
	
	// 任务定义查询
	function queryJobDefination(tenantId) {
		dsJobDefination.query({tenantId: parseInt(tenantId)});  
	}
	
	// 展示jslet控件效果
	jslet.ui.install(null, function() {
		parent.globalModule.pageDone(menuId);
	});
	
	// 租户按编码及名称搜索
	window.doGetTenantFilterField = function(lkds, inputValue) {
		var reg=/^[a-zA-Z0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'tenantCode';
        }  else{
        	return 'tenantName';
        }
	};
});