/*
 * Title: 公告添加JS 
 * Author: summer.wu 
 * Date: 2015-03-06
 */
define(function(require) {

	var $ = require("$"), 
		jslet = require("jslet-ui"), 
		Clui = require("clui"),
		kindeditor = require('kindeditor'),
		DataSet = require("./bulletinadd-ds"), 
		moment=require("moment"),
		Utils = require("common").utils;
	    
	var dsBulletin=DataSet.dsBulletin,
		dsSubBranch=DataSet.dsSubBranch;
	
		dsBulletin.recordClass('com.chenlai.cloud.paas.bulletin.Bulletin');
		dsBulletin.submitUrl("/cl-restapi/bulletin/add.do");
		
	//文件上传
	Clui.createCusUpload({
		browse_button:'pickfiles',filelist:'filelist',container:'container',
		resize: false,
		limits: 1,
		max_file_size: '5mb',
		init:{
			FileUploaded:function(up,file,result){
				var filename = file.name;
				var url=result.response.replace(/\"/g,'');
				dsBulletin.setFieldValue("attachUrl",url);
				dsBulletin.setFieldValue("attachName",filename);
			}
		},
		deletes: function(url,fileName){
			dsBulletin.setFieldValue("attachUrl","");
		}
	});
		
	// 构建事件
	var event = {
		cancel : function() {
			if (dsBulletin) {
				dsBulletin.deleteRecord();
				dsBulletin.cancel();
				editor.html(null);
			}
		},
		
		submit : function(){
			var recieveBranchs = dsBulletin.getFieldValue("receiveBranchCode");
			if(recieveBranchs == null){
				Clui.show("请选择接收网点！",null,"warning");
				  return;
			}
			if (editor.isEmpty()) {
		        Clui.show("请输入内容！",null,"warning");
		        return;
			}
			dsBulletin.setFieldValue("bulletinContent",editor.html());
			
			var doneEvent=dsBulletin.submit();
			if (doneEvent) {
				doneEvent.done(function(result) {
					if(!result) { 
					       return;
					    }
					if (result) {
						console.log(result.extraInfo.result);
						if (result.extraInfo.result) {
							Clui.alert(result.extraInfo.result);
							if(result.extraInfo.result == "保存公告成功！"){
								if (dsBulletin) {
									dsBulletin.deleteRecord();
									dsBulletin.cancel();
									
								}
								//清除上传图片的连接内容
								$('.delupload').trigger('del.upload');
								editor.html(null);
								$('#btnPreview').html();
							}
							
						} else {
							Clui.alert("添加出现错误！");
						}
					} 
				})
			}
		} 
	};
	var actions =  [
	        		{selector: '#btnCancel', evt:'click', func: event.cancel, actionCode: ''},
	        		{selector: '#btnSave', evt:'click', func:event.submit, actionCode: 'bulletin_create_submit'},
	        		{selector: '#pickfiles', evt:'click', actionCode: ''},
	        	];
	
    Utils.createAction('pub_bulletin_create', actions); 
	
	//得到当前网点编号
	var pubishBranchCode = sessionStorage.getItem('branchCode');
	
	//引入kindeditor编辑器
	var editor;
	KindEditor.ready(function(K) {
		editor = K.create('textarea[name="content"]', {
			resizeType : 1,
			allowPreviewEmoticons : false,
			allowImageUpload : false,
			items : [
				'formatblock','fontname', 'fontsize', '|', 'forecolor', 'hilitecolor', 'bold', 'underline',
				'removeformat', '|', 'justifyleft', 'justifycenter', 'justifyright' ]
		});
	});
	
	Utils.autoPageSize();
	jslet.ui.install(null, parent.globalModule.pageDone);
	//光标
	dsBulletin.focusEditControl("bulletinName");
});
	
