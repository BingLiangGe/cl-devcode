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
	DataSet.dsSenderType = jslet.data.createEnumDataset('dsSenderType',{'1':'群发消息'});
	//用户接收类型
	DataSet.userReceiverTypeDs = jslet.data.createEnumDataset('userReceiverTypeDs',{'0':'用户', '1':'管理员'});
	
	//是否发送成功状态
	DataSet.dsSuccessType = jslet.data.createEnumDataset('dsSuccessType',{'1':'成功', '0':'失败'});
	//是否已阅读
	DataSet.dsReadState = jslet.data.createEnumDataset('dsReadState',{'1':'已读', '0':'未读'});
    //消息接收类型
	DataSet.dsReceiverType = jslet.data.createEnumDataset('dsReceiverType',{'0':'用户','1':'管理员'});
	
	
	//根据租户ID去获取用户
	 var userFldCfg =[{ name: 'userId', type: 'N', length: 30},
	                  { name: 'userCode', type: 'S', length: 30,visible:false},
	                  { name: 'userName', type: 'S', length: 30,visible:false},
	                  ];
	DataSet.dsUserTwo = jslet.data.createDataset('dsUserTwo', userFldCfg, 
				{keyField: 'userId', codeField: 'userName', nameField: 'userName'});
	DataSet.dsUserTwo.recordClass('com.chenlai.cloud.paas.user.User');	 
	DataSet.dsUserTwo.queryUrl("/cl-restapi/user/query.do");
	DataSet.dsUserTwo.query();
	
	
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
		DataSet.branchDs.recordClass('com.chenlai.cloud.paas.branch.Branch');
		DataSet.branchDs.queryUrl("/cl-restapi/branch/getsubbranch.do");
		var doneEvent = DataSet.branchDs.query();
		if (doneEvent) {
			doneEvent.done(function(result) {
				if (result && result.main) {
					DataSet.branchDs.dataList(result.main);
				}
			})
		}
		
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
	
	 //消息群发明细数据集
    var msgpublishFldCfg = [ 
		         {name : 'msgContent' , type : 'S' , length : 500 , displayWidth : 30 , label : '消息内容',visible:false},
		         {name : 'msgId' , type : 'N' , length : 20 , displayWidth : 10 , label : '消息ID', visible:false},
		         {name : 'msgDetailId' , type : 'N' , length : 20 , displayWidth : 10 , label : '消息明细ID',visible:false},
		         {name : 'tenantId' , type : 'N' , length : 20 , displayWidth : 10 , label : '租户ID',visible:false},
		         {name : 'msgTitle' , type : 'S' , length : 20 , displayWidth : 10 , label : '消息标题'},
		         {name : 'msgType' , type : 'S' , length : 20 , displayWidth : 10 , label : '消息发送方式',lookup: {dataset:"dsSenderType"}},
		         {name : 'publisher' , type : 'S' , length : 20 , displayWidth : 10 , label : '消息发布人',lookup: {dataset:"dsUserTwo"}},
		         {name : 'receiverId' , type : 'N' , length : 20 , displayWidth : 18 , label : '消息接收者',lookup: {dataset:"dsTenant"}},
		         {name : 'userName' , type : 'N' , length : 20 , displayWidth : 10 , label : '用户名称'},
		         {name : 'receiverType' , type : 'N' , length : 20 , displayWidth : 10 , label : '消息接收类型',lookup: {dataset:"dsReceiverType"}},
		         {name : 'sendTime' , type : 'D' , label : '消息发布时间',length : 20 , displayFormat : 'yyyy-MM-dd hh:mm:ss' ,displayWidth : 15}, 
		];
    DataSet.dsMsgPublishDetail = new jslet.data.createDataset('dsMsgPublishDetail',msgpublishFldCfg);
    
    tblCfg = {type: "DBTable" ,  dataset: "dsMsgPublishDetail" ,  onlySpecifiedCol: true ,  rowHeight:28 ,
            columns: [ 
                       {cellRender: commandCellRender , width:80 ,length : 5 , displayWidth : 8 , label:'消息内容'} , 
                       { field: "msgTitle" } , 
                       { field: "msgType"} , 
                       { field: "publisher" },
                       { field: "receiverId"}, 
                       { field: "userName"}, 
                       { field: "publishTime"}, 
                     ]
			}; 
  module.exports = DataSet;
});
	
