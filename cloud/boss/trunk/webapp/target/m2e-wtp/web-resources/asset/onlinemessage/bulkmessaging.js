/*
 * Title: 群发消息添加JS 
 * Author: abin.ge
 * Date: 2015-10-21
 */
define(function(require) {
	var $ = require("$"), 
		jslet = require("jslet-ui"), 
		Clui = require("clui"),
		CKEDITOR = require('ckeditor'),
		Utils = require("common").utils;
	    DataSet = require("./bulkmessaging-ds")
	    dsBulkMessaging = DataSet.dsBulkMessaging;
	    
	    var BizCommonUtils = require("bizcommon").bizutils;
	    var menuId = Utils.request('menuId'); 
	    dsBulkMessaging.recordClass('com.chenlai.cloud.boss.onlinemessage.entity.CustomInfoMsgpublish');
	    dsBulkMessaging.submitUrl("/cl-restapi/bulkmessaging/add.do");
	    // 构建事件
		var event = {
			cancel : function() {
				if (dsBulkMessaging) {
					dsBulkMessaging.deleteRecord();
					dsBulkMessaging.cancel();
					editor.setData('');
				}
			},
			submit : function(){
				//接收类型
				var receiverType = dsBulkMessaging.getFieldValue("receiverType");
				if(receiverType == null){
					Clui.show("请选择消息接收者类型！",null,"warning");
					  return;
				}
				//消息名称
				var msgTitle = dsBulkMessaging.getFieldValue("msgTitle");
				if(msgTitle == null){
					Clui.show("请输入消息名称！",null,"warning");
					  return;
				}
				//消息发送方式
				var senderType = dsBulkMessaging.getFieldValue("senderType");
				if(senderType == null){
					Clui.show("请选择消息发送方式！",null,"warning");
					  return;
				}
				//消息类型
				var msgType = dsBulkMessaging.getFieldValue("msgType");
				if(msgType == null){
					Clui.show("请选择消息类型！",null,"warning");
					  return;
				}
				
				var receiverId = dsBulkMessaging.getFieldValue("receiverIds");
				if(receiverId == null){
					Clui.show("请选择接消息接收者！",null,"warning");
					  return;
				}
				if (!editor.getData()) {
			        Clui.show("请输入消息内容！",null,"warning");
			        return;
				}
				dsBulkMessaging.setFieldValue("msgContent",editor.getData());
				
				var doneEvent=dsBulkMessaging.submit();
				if (doneEvent) {
					doneEvent.done(function(result) {
						if(!result) { 
						       return;
						    }
						if (result) {
							console.log(result.extraInfo.result);
							if (result.extraInfo.result) {
								Clui.alert(result.extraInfo.result);
								dsBulkMessaging.deleteRecord();
								dsBulkMessaging.cancel();
								editor.setData('');
								if(result.extraInfo.result == "消息发送成功!"){
									if (dsBulkMessaging) {
										dsBulkMessaging.deleteRecord();
										dsBulkMessaging.cancel();
										//动态取消
										event.cancel();
									}
									editor.setData('');
								}
							} else {
								Clui.alert("消息发送出现错误！");
							}
						} 
					})
				}
			} 
		};
		//业务对象动作
		var actions =  [
		        		{selector: '#btnCancel', evt:'click', func: event.cancel, actionCode: 'sender'},
		        		{selector: '#btnSave', evt:'click', func:event.submit, actionCode: 'sender'},
		        	];
		
		BizCommonUtils.createAction('b_onlinemessage_sender', actions); 
		
	    var editor = CKEDITOR.replace("editor");
	   
	   Utils.autoPageSize();
	   jslet.ui.install(null,function(){
			parent.globalModule.pageDone(menuId);
		});
});
	
