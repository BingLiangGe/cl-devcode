/*
 * Title: 群发消息添加ds-js 
 * Author: abin.ge
 * Date: 2015-10-21
 */
define(function(require,exports,module) {
	
	//引入js公共包
	var jslet = require("jslet-ui"),
    fldCfg=[],// 定义dataset结构对象
	Cache = require("bizcommon").bizcache,
    DataSet = {};// 定义数据集对象
	var BizCommonUtils = require("bizcommon").bizutils;
	//消息发送方式数据集
	DataSet.dsSenderType = jslet.data.createEnumDataset('dsSenderType',{'1':'群发消息'});
	//用户接收类型
	DataSet.userReceiverTypeDs = jslet.data.createEnumDataset('userReceiverTypeDs',{'0':'用户', '1':'管理员'});
	
	//消息类型下拉框
	var mmsClassFldCfg =[{ name: 'tenantid', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'code', type: 'S', length: 30, displayWidth:10},
	                     { name: 'name', type: 'S', length: 60, displayWidth:10},
	                    
	                     ];
	DataSet.dsmmsClassType = jslet.data.createDataset('dsmmsClassType', mmsClassFldCfg, {keyField: 'tenantid', codeField: 'code', nameField: 'name', autoRefreshHostDataset:true});
	Cache.queryData("pub_mmsclass").done(function(data){
    	if(data){
    		DataSet.dsmmsClassType.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	
	//根据租户ID去获取用户
	 var userFldCfg =[{ name: 'userId', type: 'N', length: 30},
	                  { name: 'userCode', type: 'S', length: 30,visible:false},
	                  { name: 'userName', type: 'S', length: 30,visible:false},
	                  { name: 'tenantId', type: 'N', length: 30,visible:false},
	                  ];
	 
	DataSet.dsUser = jslet.data.createDataset('dsUser', userFldCfg, 
				{keyField: 'tenantId', codeField: 'userCode', nameField: 'userName', parentField: 'userId',autoRefreshHostDataset:true});
	DataSet.dsUser.recordClass('com.chenlai.cloud.paas.user.User');	 
	DataSet.dsUser.queryUrl("/cl-restapi/user/query.do");
	var doneEvent = DataSet.dsUser.query();
	if (doneEvent) {
		doneEvent.done(function(result) {
			if (result && result.main) {
				var data =  result.main;
				DataSet.dsUser.dataList(BizCommonUtils.sortTreeData(data, "userCode", "userId"));
			}
		})
	}	
	//租户信息
	var tenantFldCfg =[{ name: 'tenantId', type: 'N', length: 11,displayWidth:8},
	                   { name: 'tenantCode', type: 'S', length: 10,displayWidth:8},
	                   { name: 'tenantName', type: 'S', length: 10,displayWidth:8},
	                   ];
	DataSet.dsTenant = jslet.data.createDataset('dsTenant', tenantFldCfg,
			{keyField: 'tenantId',codeField: 'tenantCode', 
		nameField: 'tenantName',parentField: 'tenantId',autoRefreshHostDataset: true});
    DataSet.dsTenant.recordClass('com.chenlai.cloud.paas.tenant.entity.Tenant');
	DataSet.dsTenant.queryUrl("/cl-restapi/tenant/query.do");
	var doneEvent = DataSet.dsTenant.query();
	if (doneEvent) {
		doneEvent.done(function(result) {
			if (result && result.main) {
				var data =  result.main;
				DataSet.dsTenant.dataList(BizCommonUtils.sortTreeData(data,"tenantCode","tenantId"));
			}
		})
	}
	
	//消息群发数据集
    var bulkMessagingFldCfg = [ 
		         {name : 'msgId' , type : 'N' , length : 20 , displayWidth : 10 , label : '消息ID' , visible:false}, 
		         {name : 'tenantId',type : 'N' , length : 20 , displayWidth :20 , label : '租户ID',visible:false}, 
		         {name : 'receiverIds' , type : 'S' , length : 20 , displayWidth : 5 , label : '消息接收者',lookup:  {dataset:"dsTenant", onlyLeafLevel:false},valueStyle: 2},
		         {name:  'receiverType', type : 'N',label : ' ',displayWidth : 15, length : 20,lookup:{dataset:"userReceiverTypeDs"}, editControl:'DBRadioGroup' ,defaultValue:1}, 
		         {name : 'tenantUser' , type : 'S',length : 1000,label : '租户用户',displayWidth : 15}, //租户用户
		         {name : 'tenantAdmin' , type : 'S',length : 1000,label : '租户管理员',displayWidth : 15}, //租户管理员
		         {name : 'senderType' , type : 'N' , length : 30 , displayWidth : 10 , label : '消息发送方式' , lookup: "dsSenderType"}, 
		         {name : 'msgType' , type : 'S' , length : 30 , displayWidth : 10 , label : '消息类型' , lookup: "dsmmsClassType"}, 
		         {name : 'msgTitle' , type : 'S' , length : 10 , label : '消息名称' , displayWidth : 10 , length : 10 , visible : false}, 
		         {name : 'msgContent' , type : 'S',length : 1000,label : '消息内容'}, 
		  	     {name : 'publisher' , type : 'S' , length : 10 ,	label : '消息发布人' ,	displayWidth : 10 , length : 10 , visible : false},
		  	     {name : 'publishTime' , type : 'D' , label : '发布时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 15 , length : 20 , visible : false},
		  	     {name : 'jobTask' , type : 'B' , label : '定时发送',length : 20 , displayWidth : 10 ,visible:false } 
		];
    
  DataSet.dsBulkMessaging = new jslet.data.createDataset('dsBulkMessaging',bulkMessagingFldCfg);
  
  module.exports = DataSet;
});
	
