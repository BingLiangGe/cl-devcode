/*
 * Title: 群发消息查询ds-js 
 * Author: abin.ge
 * Date: 2015-10-21
 */
define(function(require,exports,module) {
	
	//引入js公共包
	var jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache,
    fldCfg=[],// 定义dataset结构对象
    DataSet = {};// 定义数据集对象
	var BizCommonUtils = require("bizcommon").bizutils;
	//消息名称枚举数据集
	DataSet.dsMessageType = jslet.data.createEnumDataset('dsMessageType',{'1':'群发消息'});
	//用户接收类型
	DataSet.userReceiverTypeDs = jslet.data.createEnumDataset('userReceiverTypeDs',{'1':'用户', '2':'管理员'});
	
	//是否发送成功状态
	DataSet.isSuccessType = jslet.data.createEnumDataset('isSuccessType',{'1':'成功', '0':'失败'});
	//是否已阅读
	DataSet.isReadType = jslet.data.createEnumDataset('isReadType',{'1':'已阅读', '0':'未阅读'});
	//用户信息
	var userCfg =[{ name: 'userId', type: 'N', length: 30},
	                  { name: 'userCode', type: 'S', length: 30,visible:false},
	                  { name: 'userName', type: 'S', length: 30,visible:false},
	                  ];
	 
	DataSet.dsUserTwo = jslet.data.createDataset('dsUserTwo', userCfg, 
				{keyField: 'userId', codeField: 'userCode', nameField: 'userName',autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		DataSet.dsUserTwo.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//租户信息
	var tenantFldCfg =[{ name: 'tenantId', type: 'N', length: 11,displayWidth:8},
	                   { name: 'tenantCode', type: 'S', length: 10,displayWidth:8},
	                   { name: 'tenantName', type: 'S', length: 10,displayWidth:8},
	                   ];
	DataSet.dsTenant = jslet.data.createDataset('dsTenant', tenantFldCfg,
			{keyField: 'tenantId',codeField: 'tenantCode', 
		nameField: 'tenantName',autoRefreshHostDataset: true});
    DataSet.dsTenant.recordClass('com.chenlai.cloud.paas.tenant.entity.Tenant');
	DataSet.dsTenant.queryUrl("/cl-restapi/tenant/query.do");
	DataSet.dsTenant.query();
	
	//网点信息
	var fldCfg = [
		          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
		          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
		DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
		Cache.queryData("pub_branch").done(function(data){
	    	if(data){
	    		DataSet.branchDs.dataList(data);
	    	}
	    });
	//内容详情页面
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var a = document.createElement("a");
				a.innerHTML = '详细';
				a.href = 'javascript:void(0);';
	            a.onclick=function(){
	            	window.setTimeout(DataSet.showConfirmPage, 1);
	        		DataSet.showConfirmPage();
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(a);
			}
	    };
	
	
    //消息群查询条件数据集
	bulkMessagingfldCfg = [ 
	         {name : 'title',type : 'S',length :10,displayWidth : 5,label : '消息标题' }, 
	         {name : 'sendTime',type : 'D',label : '发布时间',required:true,displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 10,length : 19, valueStyle: 1}, 
	];
	DataSet.bulkMessagingCriteria = new jslet.data.createDataset('bulkMessagingCriteria', bulkMessagingfldCfg);
	 //消息群发明细数据集
    var bulkMessagingFldCfg = [ 
       	    	 {name : 'recordId' , type : 'N' , length : 20 , displayWidth : 10 , label : '记录ID',visible:false}, 
		         {name : 'tenantId',type : 'N' , length : 20 , displayWidth :10 , label : '租户名称',lookup: {dataset:"dsTenant"}},  
		         {name : 'productCode', type : 'S',label : '产品名称',displayWidth : 15, length : 20,visible:false},
		         {name : 'branchCode' , type : 'S' , length : 20 , displayWidth : 15 , label : '网点名称',lookup: {dataset:"branchDs"},visible:false},
		         {name : 'messageContent' , type : 'S' , length : 500 , displayWidth : 30 , label : '消息内容'},
		         {name : 'senderId' , type : 'S',length : 20,label : '发送方用户代码',displayWidth : 10,visible:false},
		         {name : 'senderName' , type : 'S',length : 20,label : '发送方用户名称',displayWidth : 10}, 
		  	     {name : 'receiverId' , type : 'S' , length : 30 , displayWidth : 10 , label : '目标用户编码或者pda串码' ,visible:false}, 
		         {name : 'receiverName' , type : 'S' , length : 10 , label : '目标用户名称' , displayWidth : 10 , length : 10 }, 
		         {name : 'messageId' , type : 'S',length : 20, label : '消息ID',visible:false}, 
		  	     {name : 'messageType' , type : 'N' , length : 10 ,label : '消息类型' ,displayWidth : 10 ,visible:false},
		  	     {name : 'messageSource' , type : 'S' , label : '消息来源', displayWidth : 15 , length : 20 ,visible:false},
		  	     {name : 'keyWord' , type : 'S' , label : '关键词',length : 10 , displayWidth : 10 ,visible:false },
		  	     {name : 'title' , type : 'S' , label : '消息标题',length : 10 , displayWidth : 10 },
		  	     {name : 'isSuccess' , type : 'N' , label : '是否发送成功',length : 10 , displayWidth : 10, lookup: "isSuccessType",visible:false} ,
		  	     {name : 'sendTime' , type : 'D' , label : '发送时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 15 , length : 20 },
		  	     {name : 'isRead' , type : 'N' , label : '是否阅读' , displayWidth : 15 , length : 20, lookup: "isReadType",visible:false}, 
		  	     {name : 'readTime' , type : 'D' , label : '阅读时间',length : 20 , displayFormat : 'yyyy-MM-dd hh:mm:ss' ,displayWidth : 15 ,visible:false } 
		];
    DataSet.dsBulkMessagingQuery = new jslet.data.createDataset('dsBulkMessagingQuery',bulkMessagingFldCfg);
    tblCfg = {type: "DBTable" ,  dataset: "dsBulkMessagingQuery" ,  onlySpecifiedCol: true ,  rowHeight:28 ,
            columns: [ 
                       { field: "tenantId" } ,
                       { field: "productCode" } , 
                       { field: "branchCode" } , 
                       {cellRender: commandCellRender , width:80 ,length : 5 , displayWidth : 8 , label:'消息内容'} , 
                       { field: "senderId" } , 
                       { field: "senderName"} , 
                       { field: "receiverId" } , 
                       { field: "receiverName" } , 
                       { field: "messageId" } , 
                       { field: "messageType" } , 
                       { field: "messageSource" } ,
                       { field: "keyWord" } ,
                       { field: "title" } ,
                       { field: "isSuccess" } ,
                       { field: "sendTime" } ,
                       { field: "isRead" } ,
                       { field: "readTime" }
                     ]
			}; 
  module.exports = DataSet;
  
});
	
