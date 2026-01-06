/*
 * Title: 系统登录入口 
 * Author: henry.liu 
 * Date: 2015-01-19
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		utils = require('utils'),
		clui = require('clui'),
		DataSet = require('./pdastaffrole-ds');
	// 初始化控件
	DataSet.dataDs.recordClass('com.chenlai.cloud.paas.staff.entity.Staff');
	DataSet.dataDs.submitUrl('/cl-restapi/pdastaff/saverole.do');
	DataSet.dataDs.queryUrl('/cl-restapi/pdastaff/datalist.do');
	DataSet.dataDs.autoShowError(true);
	//增加updated字段
	var fldObj = jslet.data.createBooleanField('updated');
    fldObj.label('锁定更新');
    fldObj.trueValue(1);
    fldObj.falseValue(0);
    fldObj.displayWidth(10);
    fldObj.readOnly(false);
    DataSet.dataDs.addField(fldObj);
    
    //查询条件
	DataSet.criteriaDs.insertRecord();
	
	
	DataSet.roleDs.recordClass('com.chenlai.cloud.ttms.privilege.entity.PdaRole');
	DataSet.roleDs.queryUrl('/cl-restapi/pdarole/datalist.do');
	DataSet.roleDs.autoShowError(true);
	DataSet.roleDs.query().done(function(){
		//加载表格
		DataSet.dataDs.query();
	});
	
	//初始化按钮
	initButton();
	function  initButton(){
		 $("#btnSearch").on("click",function(){
			DataSet.dataDs.query(DataSet.criteriaDs.getRecord());
		});
		 
		 $("#btnCancle").on("click",function(){
			DataSet.dataDs.query(DataSet.criteriaDs.cancel());
		});
		$("#btnNew").on("click",function(){
			DataSet.dataDs.appendRecord();
		});
		$("#btnDelete").on("click",function(){
			DataSet.dataDs.deleteRecord();
		});
		$("#btnSubmit").on("click",function(){
			DataSet.dataDs.submit()
				.done(function(data){
					clui.show("保存成功。","success");
				}).fail(function(data){
					clui.show(data.errorMessage || "数据保存失败。","error");
				});
		});
		$("#btnSetRole").on("click",function(){
			var records =  DataSet.dataDs.selectedRecords();
			var roleName = DataSet.editDs.getFieldValue("roleName");
			if(records == 0 ){
				clui.show("请选择用户。","error");
    			return;
			}
			var dsUser = DataSet.dataDs;
			var oldRecno = dsUser.recno();
			try {
				dsUser.first();
				while(!dsUser.isEof()) {
					if(dsUser.selected()) {
						dsUser.setFieldValue("roleName", roleName);
					}
					dsUser.next();
				}
			}finally {
				dsUser.recno(oldRecno);
			}
		});
	}
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});