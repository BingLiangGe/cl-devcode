/*
 * Title: 群发消息添加ds-js 
 * Author: abin.ge
 * Date: 2015-10-21
 */
define(function(require,exports,module) {
	
	//引入js公共包
	var jslet = require("jslet-ui"),
    fldCfg=[],// 定义dataset结构对象
    DataSet = {};// 定义数据集对象
	var BizCommonUtils = require("bizcommon").bizutils;
	//消息名称枚举数据集
	DataSet.dsMessageType = jslet.data.createEnumDataset('dsMessageType',{'1':'群发消息'});
	//用户接收类型
	DataSet.userReceiverTypeDs = jslet.data.createEnumDataset('userReceiverTypeDs',{'0':'用户', '1':'管理员'});
	
	//消息发布人
	 var userFldCfg =[{ name: 'userId', type: 'N', length: 30},
	                  { name: 'userCode', type: 'S', length: 30,visible:false},
	                  { name: 'userName', type: 'S', length: 30,visible:false},
	                  ];
	DataSet.dsUserTwo = jslet.data.createDataset('dsUserTwo', userFldCfg, 
				{keyField: 'userId', codeField: 'userName', nameField: 'userName'});
	DataSet.dsUserTwo.recordClass('com.chenlai.cloud.paas.user.User');	 
	DataSet.dsUserTwo.queryUrl("/cl-restapi/user/query.do");
	DataSet.dsUserTwo.query();
	
	 //消息群查询条件数据集
	infoMsgpublishCriteriaCfg = [ 
	         {name : 'msgTitle',type : 'S',length :10,displayWidth : 5,label : '消息标题' }, 
	         {name : 'publishTime',type : 'D',label : '发布时间',required:true,displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 10,length : 19, valueStyle: 1}, 
	];
	DataSet.infoMsgpublishCriteria = new jslet.data.createDataset('infoMsgpublishCriteria', infoMsgpublishCriteriaCfg);
	
	//消息群发数据集
    var infoMsgpublishFldCfg = [ 
		         {name : 'msgId' , type : 'N' , length : 20 , displayWidth : 10 , label : '消息ID' ,visible:false}, 
		         {name : 'tenantId',type : 'N' , length : 20 , displayWidth :20 , label : '租户ID',visible:false}, 
		  	     {name : 'msgType' , type : 'N' , length : 30 , displayWidth : 10 , label : '消息发送方式' , lookup: "dsMessageType",defaultValue:1}, 
		         {name : 'msgTitle' , type : 'S' , length : 10 , label : '消息标题' , displayWidth : 10 , length : 10}, 
		         {name : 'msgContent' , type : 'S',length : 1000,label : '消息内容'}, 
		  	     {name : 'publisher' , type : 'S' , length : 10 ,	label : '消息发布人' ,	displayWidth : 10 , length : 10 ,lookup:"dsUserTwo" },
		  	     {name : 'publishTime' , type : 'D' , label : '发布时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 15 , length : 20 },
		];
  DataSet.dsInfoMsgpublish = new jslet.data.createDataset('dsInfoMsgpublish',infoMsgpublishFldCfg);
  module.exports = DataSet;
});
	
