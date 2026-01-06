/**
 * Title: schedule
 * Author: gavin.Zhou
 * Date: 2015-08-11
 * */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	var Cache=require("bizcommon").bizcache;
	var criteriafld=[],tenantFldCfg=[],fldCfg=[];//定义查询条件
	var DataSet = {};// 定义数据集对象

	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	DataSet.taskType = jslet.data.createEnumDataset('taskType','Schedule:Schedule,Java:Java,Bean:Bean');
	fldCfg=[
	        {name:'taskId',type:'N',length: 11,label: '任务ID',displayWidth: 11},
	        {name:'taskName',type:'S',length: 60,label: '任务名称',displayWidth: 12,required:true,disabled:true,regularExpr:/^\w+$/,regularMessage:'任务名限定为字母、数字或下划线的组合'},
	        {name:'taskObject',type:'S',length: 60,label: '任务对象',displayWidth: 12,required:true,regularExpr:/^\w+$/,regularMessage:'任务对象限定为字母、数字或下划线的组合'},
	        {name:'description',type:'S',length: 200,label: '任务描述',displayWidth: 15},
	        {name:'productCode',type:'S',length: 30,label: '产品编码',displayWidth: 30,required:true,lookup: {dataset: 'productCodes'}},
	        {name:'strategyName',type:'S',length: 11,label: '策略名称',displayWidth: 15},
	        {name:'taskType',type:'S',length: 11,label: '任务类型',displayWidth: 15,required:true,lookup: {dataset: 'taskType'}},
	        {name:'maxThreadGroup',type:'N',length: 11,label: '单机最大线程组数量',displayWidth: 10},
	        {name:'allMaxThreadGroup',type:'N',length: 11,label: '集群最大线程组数量',displayWidth: 10},
	        ]
	criteriafld=[
	             {name:'taskName',type:'S',length: 20,label: '任务名称',displayWidth: 12},
	 	         {name:'taskObject',type:'S',length: 11,label: '任务对象',displayWidth: 12},
	             ]
	productFldCfg =[
                  	{ name: 'productCode', type: 'S', length: 10, label: '产品编码'},
                  	{ name: 'productName', type: 'S', length: 30, label: '产品名称'},
                 ]
	var tenantCode = user.tenantCode;
	var userCode = user.userCode;
    var dsProduct = jslet.data.createDataset('productCodes', productFldCfg, {keyField: 'productCode', codeField: 'productCode', nameField: 'productName', autoRefreshHostDataset:true});
    dsProduct.queryUrl('/cl-restapi/product/findbyuser.do?tenantCode='+tenantCode+'&&userCode='+userCode+'');
    dsProduct.query().done(function(result){
    	 dsProduct.dataList(result.products);
    });
    
	//构建查询条件
	DataSet.criteriaDs=new jslet.data.createDataset('criteriaDs',criteriafld);
	//构建表格数据
	DataSet.taskTableDS = new jslet.data.createDataset('taskTableDS',fldCfg);
	module.exports = DataSet;
});