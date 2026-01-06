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
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	DataSet.taskStatus = jslet.data.createEnumDataset('taskStatus','0:停止,1:启动');
	tenantFldCfg =[
                  	{ name: 'tenantId', type: 'N', length: 11, label: '租户ID'},
                  	{ name: 'tenantName', type: 'S', length: 30, label: '租户名称'}
                  	]
	jobdefinationFid=[      
	                 {name:'taskId',type:'N',length: 11,label: '任务ID',displayWidth: 11},
	      	         {name:'taskName',type:'S',length: 60,label: '任务名称',displayWidth: 12},
	                ]
    var dsTenant = jslet.data.createDataset('tenant', tenantFldCfg, {keyField: 'tenantId', codeField: 'tenantId', nameField: 'tenantName', autoRefreshHostDataset:true});
    dsTenant.queryUrl('/cl-restapi/tenant/query.do');
    dsTenant.query();
    var productCode = user.productCode;
    var dsJobDefination=jslet.data.createDataset('dsJobDefination', jobdefinationFid, {keyField: 'taskId', codeField: 'taskId', nameField: 'taskName', autoRefreshHostDataset:true});
    dsJobDefination.queryUrl('/cl-restapi/query/tasks.do?productCode='+productCode+'');
    dsJobDefination.query();   
	fldCfg=[
	        {name:'scheduleId',type:'N',length: 11,label: 'ID',displayWidth: 11},
	        {name:'taskId',type:'N',length: 11,label: '任务',displayWidth: 12,disabled:true,required:true,lookup: {dataset: 'dsJobDefination'}},
	        {name:'tenantId',type:'N',length: 11,label: '租户',displayWidth: 12,disabled:true,required:true,lookup: {dataset: 'tenant'}},
	        {name:'startTimeStr',type:'S',length: 60,label: '开始执行时间',displayWidth: 15,required:true},
	        {name:'endTimeStr',type:'S',length: 60,label: '结束执行时间',displayWidth: 15},
	        {name:'sleepTime',type:'S',length: 11,label: '休眠时间(S)',displayWidth: 15},
	        {name:'customparam',type:'S',length: 11,label: '自定义参数',displayWidth: 15,visible:false},
	        {name:'status',type:'N',length: 11,label: '状态',displayWidth: 10,required:true,lookup: {dataset: 'taskStatus'}},
	         ]
	criteriafld=[
	             {name:'tenantId',type:'N',length: 20,label: '租户',displayWidth: 12,lookup: {dataset: 'tenant'}}
	             ]
  
 	//构建查询条件
 	DataSet.criteriaDs=new jslet.data.createDataset('criteriaDs',criteriafld);
     //构建表格数据
 	DataSet.jobScheduleDS = new jslet.data.createDataset('jobScheduleDS',fldCfg);
 	module.exports = DataSet;
});