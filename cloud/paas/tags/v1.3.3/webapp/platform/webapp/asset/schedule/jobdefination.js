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
	DataSet = require("./jobdefination-ds.js");
	var taskTableDS=DataSet.taskTableDS;
	var criteriaDs=DataSet.criteriaDs;
	taskTableDS.recordClass("com.chenlai.cloud.paas.schedule.entity.JobDefination");
	taskTableDS.queryUrl("/cl-restapi/query/tasks.do");
	taskTableDS.submitUrl("/cl-restapi/save/task.do");
	taskTableDS.query();  
	taskTableDS.datasetListener(function(eventType, dataset) {
		 if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
			 var taskName = taskTableDS.getFieldValue("taskName");  
			 //根据taskName是否有值来判断是否禁用输入框
			 if(taskName)
			 {
				 DataSet.taskTableDS.getField('taskName').disabled(true); 
			 }else{
				 DataSet.taskTableDS.getField('taskName').disabled(false);  
			 }
		   }
		 });
	
	
	// 构建事件
	var events = {
		//查询
		doSearch: function(){
			taskTableDS.query(criteriaDs.getRecord());
		},
		//清空
		doCancel: function(){
			DataSet.criteriaDs.cancel();
		},
		//保存
		doSubmit : function(){
			 DataSet.taskTableDS.submit().done(function(data){
				 if(!data) { 
				        return;
				    }
				Clui.show("操作成功。","success");
				taskTableDS.query();
			});
		},
		//新增
		doNew : function(){
		    if( DataSet.taskTableDS.dataList()  ==  null || DataSet.taskTableDS.dataList().length < 1){
		    	DataSet.taskTableDS.appendRecord();
			}
		    DataSet.taskTableDS.appendRecord();
		},
		//删除
		doDelete:function(){
			var taskName = taskTableDS.getFieldValue("taskName");
			Clui.confirm('确定删除任务： '+taskName+'?',function(){
				taskTableDS.deleteRecord();	
				var doneEvent = taskTableDS.submit();
				doneEvent.done(function(result){
					 if(!result) { 
					        return;
					    }
					Clui.show("删除成功!");
				});
			});
		},
		//清空输入数据
		doClear:function(){
	       DataSet.taskTableDS.cancel();	
		}
	};
	/**
	 * 按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.doSearch, actionCode: 'query'},
		{selector: '#btnCancle', evt:'click', func:events.doCancel, actionCode: 'query'},
		{selector: '#addTask', evt:'click', func:events.doNew, actionCode: 'edit'},
		{selector: '#btnSubmit', evt:'click', func:events.doSubmit, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.doDelete, actionCode: 'edit'},
		{selector: '#btnClear', evt:'click', func:events.doDelete, actionCode: 'edit'}
	];
	Utils.createAction('job_defination', actions);
	// 展示jslet控件效果
	jslet.ui.install(null, parent.globalModule.pageDone);
});