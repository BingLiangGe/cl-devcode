/**
 * Title: pushmanage
 * Author: gavin.Zhou
 * Date: 2015-05-22
 * */
define(function(require,exports,module){
	var jslet = require("jslet-ui"),
	    fldCfg=[],// 定义dataset结构对象
	    fld=[],//定义查询条件
		Synchronizer = require("common").synchronizer,
	    DataSet = {};// 定义数据集对象
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	DataSet.fixStatus = jslet.data.createEnumDataset('messageType','1:通知');
	fldCfg = [
					{name: 'branchCode', type: 'S', length: 12, label: '目标仓库',displayWidth: 12,lookup: {dataset: 'branch'}}, 
				    {name: 'tenantId',type: 'N',length: 3,displayWidth:10,label: '发送用户', lookup: {dataset: 'Tenant'}}, 
					{name: 'targetCode', type: 'S', length: 12, label: '目标用户',displayWidth: 12,lookup: {dataset: 'user'}},
				    {name: 'read',type: 'B',length: 20,displayWidth:10,label: '是否已读',visible:true,trueValue:true, falseValue:false}, 
				    {name: 'sendTime', type: 'D', label: '发送日期',dateFormat:'yyyy-MM-dd hh:mm:ss'},
				    {name: 'messageType',type: 'N',length: 3,displayWidth:10,label: '消息类型',lookup: {dataset: 'messageType'}},
				    {name: 'success',type: 'B',length: 3,displayWidth:10,label: '发送结果',trueValue:true, falseValue:false},
				    {name: 'messageContent',type: 'S',length: 200,displayWidth:20,label: '消息内容'}
			    ]
	fld=[
           {name: 'branchCode', type: 'S', length: 12, label: '目标仓库',displayWidth: 12,lookup: {dataset: 'branch'}}, 
           {name: 'targetCode', type: 'S', length: 12, label: '目标用户',displayWidth: 12,lookup: {dataset: 'user'}},
           {name: 'read',type: 'B',length: 20,displayWidth:10,label: '是否已读',visible:true},
           {name: 'sendTime', type: 'D', label: '发送日期',dateFormat:'yyyy-MM-dd hh:mm:ss'},
           {name: 'messageType',type: 'N',length: 3,displayWidth:10,label: '消息类型',lookup: {dataset: 'messageType'}}
	     ]
	
	inputText = [
				{name: 'branchCode', type: 'S', length: 12, label: '目标仓库',displayWidth: 12,required : true,lookup: {dataset: 'branch'},editControl: "DBAutoComplete"}, 
			    {name: 'tenantId',type: 'N',length: 3,displayWidth:10,label: '发送用户', required : true,lookup: {dataset: 'Tenant'}}, 
				{name: 'targetCode', type: 'S', length: 12, label: '目标用户',displayWidth: 12,required : true,lookup: {dataset: 'user'},editControl: "DBAutoComplete"},
			    {name: 'messageType',type: 'N',length: 3,displayWidth:10,label: '消息类型',required : true,lookup: {dataset: 'messageType'}},
			    {name: 'messageContent',type: 'S',length: 200,displayWidth:20,label: '消息内容',required : true,editControl: 'DBTextArea'}
		    ]
	var tenantFldCfg =[
	                  	{ name: 'tenantId', type: 'N', length: 2, label: '机构ID'},
	                  	{ name: 'tenantName', type: 'S', length: 30, label: '机构名称'}
	                  	];
	var userFldCfg =[
	                { name: 'userCode', type: 'S', length: 9, label: '用户Code'},
	                { name: 'userName', type: 'S', length: 12, label: '用户名称'}
	               ];

	var siteFldCfg = [
	              	{ name: 'tenantId', type: 'N', length: 2, label: '所属机构'},
	              	{ name: 'branchCode', type: 'S', length: 30, label: '网点编号'},
	              	{ name: 'branchName', type: 'S', length: 30, label: '网点名称'}
	              ];
	//synchronizer = new Synchronizer(3);
	var dsUser = jslet.data.createDataset('user', userFldCfg, {keyField: 'userCode', codeField: 'userCode', nameField: 'userName',rowHeight : 28, autoRefreshHostDataset:true});
	dsUser.queryUrl('/cl-restapi/user/query.do');
	dsUser.query();
	var tenantId = user.tenantId;
	var dsTenant = jslet.data.createDataset('Tenant', tenantFldCfg, {keyField: 'tenantId', codeField: 'tenantId', nameField: 'tenantName', autoRefreshHostDataset:true});
	dsTenant.queryUrl('/cl-restapi/tenant/getTenantById.do?tenantId='+tenantId+'');
	dsTenant.query();

	var dsSite = jslet.data.createDataset('branch', siteFldCfg, {keyField: 'branchCode', codeField: 'branchCode', nameField: 'branchName', autoRefreshHostDataset:true});
	dsSite.queryUrl('/cl-restapi/branch/getallbranch.do');
	dsSite.query();
	//构建查询条件
	DataSet.criteriaDs=new jslet.data.createDataset('criteriaDs',fld);
	//构建表格数据
	DataSet.messageTableDS = new jslet.data.createDataset('messageTableDS',fldCfg);
	//发送消息文本域
	DataSet.inputText=new jslet.data.createDataset('inputText',inputText);
	
	module.exports = DataSet;
});