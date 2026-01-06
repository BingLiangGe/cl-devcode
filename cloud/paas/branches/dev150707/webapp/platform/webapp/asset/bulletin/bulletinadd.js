/*
 * Title: 公告添加JS 
 * Author: summer.wu 
 * Date: 2015-03-06
 */
define(function(require) {

	var $ = require("$"), 
		jslet = require("jslet-ui"), 
		Clui = require("clui"),
		CKEDITOR = require('ckeditor'),
		DataSet = require("./bulletinadd-ds"), 
		moment=require("moment");
	
	var Utils = require("common").utils;
	
	var BizUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	
	var menuId = Utils.request('menuId');
	    
	var dsBulletin=DataSet.dsBulletin,
		dsSubBranch=DataSet.dsSubBranch;
	
		dsBulletin.recordClass('com.chenlai.cloud.paas.bulletin.Bulletin');
		dsBulletin.submitUrl("/cl-restapi/bulletin/add.do");
		
	//文件上传
	Clui.createCusUpload({
		browse_button:'pickfiles',filelist:'filelist',container:'container',
		resize: false,
		limits: 1,
		max_file_size: '1mb',
		fileUploaded:function(url,fileName){
			dsBulletin.setFieldValue("attachUrl",url);
			dsBulletin.setFieldValue("attachName",fileName);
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
				editor.setData('');
			}
		},
		
		submit : function(){
			var recieveBranchs = dsBulletin.getFieldValue("receiveBranchCode");
			if(recieveBranchs == null){
				Clui.show("请选择接收网点！",null,"warning");
				  return;
			}
			if (!editor.getData()) {
		        Clui.show("请输入内容！",null,"warning");
		        return;
			}
			dsBulletin.setFieldValue("bulletinContent",editor.getData());
			
			var doneEvent=dsBulletin.submit();
			if (doneEvent) {
				$('body').showLoading();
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
								editor.setData('');
								$('#btnPreview').html();
							}
						} else {
							Clui.alert("添加出现错误！");
						}
					} 
					$('body').hideLoading();
				})
			}
		} 
	};
	var actions =  [
	        		{selector: '#btnCancel', evt:'click', func: event.cancel, actionCode: ''},
	        		{selector: '#btnSave', evt:'click', func:event.submit, actionCode: 'bulletin_create_submit'},
	        		{selector: '#pickfiles', evt:'click', actionCode: ''},
	        	];
	
    BizUtils.createAction('pub_bulletin_create', actions); 
	
	//得到当前网点编号
	var pubishBranchCode = user.branchCode;
	
	var editor = CKEDITOR.replace("editor");
	
	Utils.autoPageSize();
	jslet.ui.install(null, function() {
		parent.globalModule.pageDone(menuId);
	});
	//光标
	dsBulletin.focusEditControl("bulletinName");
});
	
