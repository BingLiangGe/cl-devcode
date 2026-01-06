/**
 * Title: warehouse
 * Author: gavin.Zhou
 * Date: 2015-05-13
 * */
define(function(require) {
	// 引入所需要的第三方包
	var $ = require('$'), 
	jslet = require('jslet-ui'),
	Utils = require("common").utils,
	Clui = require("clui"),
	DataSet = require("./pushmanage-ds.js");
	
	var menuId = Utils.request('menuId');
	
	var messageTableDS=DataSet.messageTableDS,
	   criteriaDs=DataSet.criteriaDs,
	   inputText=DataSet.inputText;
	inputText.recordClass("com.chenlai.cloud.paas.pushmessage.entity.PaasPushMessage");
	messageTableDS.queryUrl("/cl-restapi/query/message.do");
	inputText.submitUrl("/cl-restapi/send/message.do");
	messageTableDS.query();
	//根据条件查询
	var queryByCriteria=function(){
		messageTableDS.query(criteriaDs.getRecord());
	};
	//查询条件情况按钮
	var criteriaClear=function(){
		criteriaDs.deleteRecord();
	}
	var inputTextClear=function(){
		inputText.deleteRecord();
	}
	//发送消息
	var submitMessage=function(){
		inputText.submit().done(function(result){
			 if(!result) { 
			        return;
			    }
			Clui.alert("消息推送成功!");
		}).fail(function(result){
			 if(!result) { 
			        return;
			    }
			if(result.errorCode == "p00001"||result.errorCode == "p00002"||result.errorCode == "p00003"||result.errorCode == "p00004") {
				var extraInfo = result.extraInfo;
				if(extraInfo){
					var msg = "";
					if(extraInfo.code){
						msg += extraInfo.code;
					}
					if(extraInfo.name){
						msg += extraInfo.name;
					}
					if(msg){
						Clui.alert(msg);
					}
					return;
				}
			}
		});
	};
	tableCfg = { type:'DBTable',dataset:'messageTableDS',readOnly:false,fixedCols:0, hasSelectCol:true, hasSeqCol:true,
            columns: [
                      { field: "branchCode" },
                      { field:"targetCode"},
                      { field: "read" },
                      { field: "sendTime" },
                      { field: "messageType" },
                      { field: "success" },
                      { field: "tenantId" },
                      { field: "messageContent" },
                      ]
     };
	
	/**
	 * 动态为按钮绑定事件
	 */
	var eventMap = {
			"#btnSearch click": queryByCriteria,
			"#sendMessage click":submitMessage,
			"#btnCancle click":criteriaClear,
			"#clearMessage click":inputTextClear
	};
	Utils.fireEvent(eventMap);
	// 展示jslet控件效果
	jslet.ui.install(null, function() {
		parent.globalModule.pageDone(menuId);
	});
});