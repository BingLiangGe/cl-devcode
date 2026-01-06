/*
 * Title: 版本更新JS 
 * Author: abin.ge
 * Date: 2015-10-21
 */
define(function(require) {
	var $ = require("$"), jslet = require("jslet-ui"),
	Clui = require("clui"), 
	CKEDITOR = require('ckeditor'), 
	Utils = require("common").utils;
	var ENI = require('common').ENI;
	DataSet = require("./versionupdate-ds")
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	
	/**
	 * 版本更新数据集
	 */
	var dsVersionUpdate = DataSet.dsVersionUpdate;
	
	dsVersionUpdate.recordClass('com.chenlai.cloud.boss.versionmanagement.entity.VersionManagement');
	dsVersionUpdate.queryUrl("/cl-restapi/versionmanagement/find.do");
	dsVersionUpdate.submitUrl("/cl-restapi/versionmanagement/save.do");
	dsVersionUpdate.readOnly(true);
	
	/**
	 * 版本更新查询条件数据集
	 */
	var dsVersionUpdateCriteria = DataSet.dsVersionUpdateCriteria;
	// 查询条件
	dsVersionUpdateCriteria.getField('publishTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	//设置默认时间为当天00：00:00；
	var datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	//设置默认时间为当天23:59:59；
	var dateend= new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);
	//将默认时间绑定到field上
	dsVersionUpdateCriteria.setFieldValue('publishTime', datestart, 0);
	dsVersionUpdateCriteria.setFieldValue('publishTime',dateend, 1);
	
	var event = {
		query: function(){
			$('body').showLoading();
			dsVersionUpdate.query(dsVersionUpdateCriteria.getRecord()).done(function(){
				$('body').hideLoading();
			});
			dsVersionUpdate.readOnly(true);
			$("#pickfiles").attr("disabled",true);
		},
		add: function(){
			dsVersionUpdate.appendRecord();
			dsVersionUpdate.focusEditControl('versionNo');
			dsVersionUpdate.readOnly(false);
			$("#pickfiles").attr("disabled",false);
		},
		save: function() {
			$('body').showLoading();
			dsVersionUpdate.submit().done(function(data){
				$('body').hideLoading();
				if(data){
					 event.query();
				}
			}).fail(function(){
				$('body').hideLoading();
			});
		},
		edit: function() {
			dsVersionUpdate.readOnly(false);
			$("#pickfiles").attr("disabled",false);
		},
		deleteRecord: function() {
			dsVersionUpdate.deleteRecord();
		},
		cancel: function(){
			dsVersionUpdateCriteria.cancel();
			//设置默认时间为当天00：00:00；
			var datestart = new Date();
			datestart.setHours(0);
			datestart.setMinutes(0);
			datestart.setSeconds(0);
			//设置默认时间为当天23:59:59；
			var dateend= new Date();
			dateend.setHours(23);
			dateend.setMinutes(59);
			dateend.setSeconds(59);
			//将默认时间绑定到field上
			dsVersionUpdateCriteria.setFieldValue('publishTime', datestart, 0);
			dsVersionUpdateCriteria.setFieldValue('publishTime',dateend, 1);
			$("#pickfiles").attr("disabled",true);
		},
		exportFile: function(){
			var fileName = '版本列表信息.xlsx', data = dsVersionUpdate.exportCsv(true, true);
			ENI.exports(data, fileName);
		}
	}
	//点击事件
	var actions =  [
	    {selector: '#btnQuery', evt:'click', func:event.query, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:event.cancel, actionCode: 'query'},
		
		{selector: '#btnAdd', evt:'click', func:event.add, actionCode: 'query'},
		{selector: '#btnEdit', evt:'click', func:event.edit, actionCode: 'query'},
		{selector: '#btnDelete', evt:'click', func:event.deleteRecord, actionCode: 'query'},
		{selector: '#btnSave', evt:'click', func:event.save, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:event.exportFile, actionCode: 'query'},
		{selector: '#pickfiles', evt:'click', actionCode: ''},
	];
	BizCommonUtils.createAction('b_versionupdate', actions);
	
	//动态触发上传按钮事件
	dsVersionUpdate.onFieldChange(function(fieldName,fieldValue){
		if(fieldValue == "DMS"||fieldValue == "WMS"||fieldValue == "BOSS" ||fieldValue == "DBMS" 
			   ||fieldValue =="TMS"||fieldValue == "DTMS"||fieldValue == "EMS"){
			   $("#pickfiles").attr("disabled",true);
		    }else{
		        $("#pickfiles").attr("disabled",false);
		    }	
	});
	
	
	//版本文件上传
	//TODO 文件上传成功之后,如何把在页面当中显示的文件删除掉或者置灰
	Clui.createCusUpload({
		browse_button:'pickfiles',filelist:'filelist',container:'container',
		resize: false,
		limits: 1,
		max_file_size: '20mb',
		filters: [
      			{title: 'App files', extensions: 'apk,ipo'},
      		],
		fileUploaded:function(url,fileName){
			dsVersionUpdate.setFieldValue("attachUrl",url);
			dsVersionUpdate.setFieldValue("attachName",fileName);
		},
		deletes: function(url,fileName){
			dsVersionUpdate.setFieldValue("attachUrl","");
		}
	});
	
	jslet.ui.install(null, function() {
		parent.globalModule.pageDone(menuId);
	});
});
