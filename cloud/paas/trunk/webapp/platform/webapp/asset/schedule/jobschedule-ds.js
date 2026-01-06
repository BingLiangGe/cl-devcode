/**
 * Title: schedule
 * Author: gavin.Zhou
 * Date: 2015-08-11
 * */
define(function(require,exports,module){
	// 引入所需要的第三方包
	var jslet = require('jslet-ui');
	var fldCfg=[],tenantFldCfg=[],jobdefinationFid=[];
	var DataSet = {};// 定义数据集对象
	
	// 任务状态的数据集
	DataSet.taskStatus = jslet.data.createEnumDataset('taskStatus','0:停止,1:启动');
	
	// 租户字段定义
	tenantFldCfg =[{ name: 'tenantId', type: 'N', length: 11, label: '租户ID', visible:false},
	               { name: 'tenantCode', type: 'S', length: 50, label: '租户编码', displayWidth: 10},
                   { name: 'tenantName', type: 'S', length: 30, label: '租户名称', displayWidth: 15}];
	DataSet.dsTenant = jslet.data.createDataset('dsTenant', tenantFldCfg, {keyField: 'tenantId', codeField: 'tenantCode', nameField: 'tenantName', autoRefreshHostDataset:true});

	// 任务字段定义
	jobdefinationFid=[{name:'taskId',type:'N',length: 11,label: '任务ID',displayWidth: 11},
	      	          {name:'taskName',type:'S',length: 60,label: '任务名称',displayWidth: 12}];
	DataSet.dsJobDefination=jslet.data.createDataset('dsJobDefination', jobdefinationFid, {keyField: 'taskId', codeField: 'taskId', nameField: 'taskName', autoRefreshHostDataset:true});
    
	// 查询字段定义 
	criteriafld=[{name:'tenantId',type:'N',label: '租户',displayWidth: 20, required:true, editControl:{'type': 'DBAutoComplete', 'onGetFilterField': 'doGetTenantFilterField'}, lookup: 'dsTenant'}];
 	DataSet.dsCriteria=new jslet.data.createDataset('dsCriteria', criteriafld);
 	
    // 业务字段定义
	fldCfg=[{name:'scheduleId',type:'N',length: 11,label: 'ID',visible:false},
	        {name:'tenantId',type:'N',length: 11,label: '租户',displayWidth: 12,lookup: {dataset: 'dsTenant'}},
	        {name:'taskId',type:'N',length: 11,label: '任务',displayWidth: 12,disabled:true,required:true,lookup: {dataset: 'dsJobDefination'}},
	        {name:'startTimeStr',type:'S',length: 60,label: '开始执行时间',displayWidth: 15,required:true},
	        {name:'endTimeStr',type:'S',length: 60,label: '结束执行时间',displayWidth: 15},
	        {name:'sleepTime',type:'S',length: 11,label: '休眠时间(S)',displayWidth: 15},
	        {name:'customparam',type:'S',length: 11,label: '自定义参数',displayWidth: 15,visible:false},
	        {name:'status',type:'N',length: 11,label: '状态',displayWidth: 10,required:true,lookup: {dataset: 'taskStatus'}}];
 	DataSet.jobScheduleDS = new jslet.data.createDataset('jobScheduleDS',fldCfg);
 	
 	module.exports = DataSet;
});