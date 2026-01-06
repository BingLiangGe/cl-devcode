/**
 * Title: 投诉类型
 * Author: Hardy.cui
 * Date: 2015-11-05
 */
 
define(function(require,exports,module){
	
	var $ = require("$");
	var Clui = require("clui");
	var DataSet = require("./complainttype-ds");
	var Utils 	= require("common").utils;
	var ENI = require('common').ENI;
	var BizCache = require('bizcommon').bizcache;
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	// 租户参数设置
	var complaintTypeDs = DataSet.complaintTypeDs;
	complaintTypeDs.recordClass('com.chenlai.cloud.complaint.complainttype.ComplaintType');
	complaintTypeDs.queryUrl("/cl-restapi/complainttype/find.do");
	complaintTypeDs.submitUrl("/cl-restapi/complainttype/save.do");
	complaintTypeDs.readOnly(true);
	
	var typeCriteria = DataSet.typeCriteria;
	typeCriteria.insertRecord();
	
	var event = {
			
		query: function(){
			$('body').showLoading();
			complaintTypeDs.query(typeCriteria.getRecord()).done(function(result){
				$('body').hideLoading();
			}).fail(function(){
				$('body').hideLoading();
			});
			complaintTypeDs.readOnly(true);
		},
		add: function(){
			if(complaintTypeDs.confirm()){
				complaintTypeDs.appendRecord();
				complaintTypeDs.focusEditControl('typeCode');
				complaintTypeDs.readOnly(false);
			}
		},
		save: function() {
			if(complaintTypeDs.confirm()){
				$('body').showLoading();
				complaintTypeDs.submit().done(function(data){
					$('body').hideLoading();
					if(data){
						// 刷新缓存
						BizCache.refresh(false, false, null);
						Clui.show(data.extraInfo.success);
					}
				}).fail(function(){
					$('body').hideLoading();
					event.query();
				});
			}
		},
		edit: function() {
			complaintTypeDs.readOnly(false);
			complaintTypeDs.focusEditControl('typeCode');
		},
		deleteRecord: function() {
			complaintTypeDs.deleteRecord();
		},
		cancel: function(){
			typeCriteria.cancel();
			typeCriteria.focusEditControl('typeName');
			typeCriteria.insertRecord();
		},
		exportFile: function(){
			var fileName = '投诉类型.xlsx', data = complaintTypeDs.exportCsv(true, true);
			ENI.exports(data, fileName);
		}
	}
	//点击事件
	var actions =  [
	    {selector: '#btnQuery', evt:'click', func:event.query, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:event.cancel, actionCode: 'query'},
		{selector: '#btnAdd', evt:'click', func:event.add, actionCode: 'edit'},
		{selector: '#btnEdit', evt:'click', func:event.edit, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:event.deleteRecord, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:event.save, actionCode: 'edit'},
		{selector: '#btnExport', evt:'click', func:event.exportFile, actionCode: 'query'},
	];
	BizCommonUtils.createAction('cp_complainttype', actions);
	
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});
