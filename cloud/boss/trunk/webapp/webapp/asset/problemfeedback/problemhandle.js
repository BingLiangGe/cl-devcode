/**
 * Title: problemHandle
 * Author: tenny.peng 
 * Date: 2015-10-21
 */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./problemhandle-ds');
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	// 创建各个数据集
	// 查询用
	var dsTenant = DataSet.dsTenant;
	var dsProduct = DataSet.dsProduct;
	var dsTopMenu = DataSet.dsTopMenu;
	var dsMenu = DataSet.dsMenu;
	var dsUser = DataSet.dsUser;
	// 列表显示转换用
	var dsProductEx = DataSet.dsProductEx;
	var dsTopMenuEx = DataSet.dsTopMenuEx;
	var dsMenuEx = DataSet.dsMenuEx;
	var dsUserEx = DataSet.dsUserEx;
	// 查询条件
	var dsCriteria = DataSet.dsCriteria;
	// 问题列表
	var dsProblem = DataSet.dsProblem;
	//问题处理
	var dsHandle = DataSet.dsHandle;
	var dsHandleDetail = DataSet.dsHandleDetail;
	
	//创建各个变量
	var tenantId;
	var productCode;
	var topMenuCode;
	
	//初始化
	dsProblem.readOnly(true);
	dsProblem.recordClass('com.chenlai.cloud.boss.problemfeedback.entity.Problem');
	dsProblem.queryUrl('/cl-restapi/problemfeedback/queryproblem.do');
	dsProductEx.queryUrl('/cl-restapi/product/query.do');
	dsTopMenuEx.queryUrl('/cl-restapi/menu/queryparentmenu.do');
	dsMenuEx.queryUrl('/cl-restapi/menu/queryMenu.do');
	dsUserEx.queryUrl('/cl-restapi/user/query.do');
	dsHandle.recordClass('com.chenlai.cloud.boss.problemfeedback.entity.ProblemHandle');
	dsHandle.submitUrl('/cl-restapi/problemhandle/saveproblemhandle.do');
	dsHandleDetail.queryUrl('/cl-restapi/problemhandle/queryproblemHandle.do');
	DataSet.init();
	dsTenant.query();
	dsProductEx.query();
	dsTopMenuEx.query();
	dsMenuEx.query();
	dsUserEx.query();
	
	
	// 查询字段值改变触发事件
	dsCriteria.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'tenantId') {
			tenantId = fieldValue;
			//清空产品，模块和菜单
			dsProduct.dataList(null);
			dsTopMenu.dataList(null);
			dsMenu.dataList(null);
			//根据租户id查询对应产品
			dsProduct.query({'tenantId':tenantId}).done(function(data){
				if(null == data.main || data.main.length == 0){
					Clui.alert('该租户没有开通产品！', null, 'warning');
				}
			});
			//根据租户id查询对应用户
			dsUser.query({'tenantId':tenantId});
		}else if(fieldName == 'productCode'){
			productCode = fieldValue;
			//清空模块和菜单
			dsTopMenu.dataList(null);
			dsMenu.dataList(null);
			//根据租户id和产品查询对应的模块
			dsTopMenu.query({'productCode':productCode}).done(function(data){
				if(null == data.main || data.main.length == 0){
					Clui.alert('该产品下没有模块！', null, 'warning');
				}
			});
		}else if(fieldName == 'topMenuCode'){
			topMenuCode = fieldValue;
			//清空菜单
			dsMenu.dataList(null);
			//根据产品编码和模块名称过滤出菜单项
			dsMenu.query({'productCode':productCode, 'topMenuCode':topMenuCode}).done(function(data){
				if(null == data.main || data.main.length == 0){
					Clui.alert('该模块下没有菜单！', null, 'warning');
				}
			});
		}
	});
	
	// 问题处理字段值改变触发事件
	dsHandle.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'handleMethod'){
			//如果处理方式为转发，则转发人框可编辑
			if(fieldValue == 2){
				dsHandle.getField('nextHandler').readOnly(false);
			}else{
				//处理方式为其他，置空转发人，并不可编辑
				if(dsHandle.getFieldValue('nextHandler') != null){
					dsHandle.setFieldValue('nextHandler', null);
				}
				dsHandle.getField('nextHandler').readOnly(true);
			}
		}
	});
	
	/**
	 * 事件组
	 */
	var events = {
		doQueryProblem : function() {
			dsProblem.dataList(null);
			dsProblem.query(dsCriteria.getRecord());
		},
		doClearCriteria : function() {
			dsCriteria.dataList(null);
		},
		doHandleDialog : function() {
			if(dsProblem.getRecord() == null){
				Clui.alert("没有数据！", null, "warning");
				return;
			}
			//处理前先判断状态，未处理的才可以处理。
			if(dsProblem.getFieldValue('state') == 5){
				Clui.alert("该问题已处理！", null, "warning");
				return;
			}
			handleDialog.show();
			//查询问题对应的处理历史
			dsHandleDetail.query({'questionId': dsProblem.getFieldValue('questionId')});
		},
		doHandleDetailDialog : function() {
			if(dsProblem.getRecord() == null){
				Clui.alert("没有数据！", null, "warning");
				return;
			}
			handleDetailDialog.show();
			//查询问题对应的处理历史
			dsHandleDetail.query({'questionId': dsProblem.getFieldValue('questionId')});
		},
		doSaveHandle: function() {
			dsHandle.setFieldValue('questionId', dsProblem.getFieldValue('questionId'));
			dsHandle.submit().done(function(data){
				if(!data){
					return;
				}
				Clui.alert(data.errorMessage, function(){
					//刷新问题信息（当前处理人和状态）
					refreshProblemList();
					//关闭当前弹窗
					handleDialog.close();
					//复位处理信息
					dsHandle.dataList(null);
					dsHandle.setFieldValue('handleMethod', 1);
				});
			});
		},
		doClearHandle: function() {
			dsHandle.dataList(null);
		}
	}
	
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnQueryProblem', evt:'click', func:events.doQueryProblem, actionCode: 'query'},
		{selector: '#btnClearCriteria', evt:'click', func:events.doClearCriteria, actionCode: 'query'},
		{selector: '#btnHandleDialog', evt:'click', func:events.doHandleDialog, actionCode: 'handle'},
		{selector: '#btnHandleDetailDialog', evt:'click', func:events.doHandleDetailDialog, actionCode: 'check'},
		{selector: '#btnSaveHandle', evt:'click', func:events.doSaveHandle, actionCode: 'handle'},
		{selector: '#btnClearHandle', evt:'click', func:events.doClearHandle, actionCode: 'handle'}
	];
	BizCommonUtils.createAction('b_problem_handle', actions);
	
	// 处理弹窗
	var handleDialog = Clui.createDialog({
		title: '处理问题',
		contentId: 'handleDialog',
		width: '70%',
		height: 800,
		buttons:[]
	});
	
	// 处理详情弹出框
	var handleDetailDialog = Clui.createDialog({
		title: '处理详情',
		contentId: 'handleDetailDialog',
		width: '70%',
        height: 600,
        buttons:[]
	});
	
	//查询结果列表自适应
	Utils.autoPageSize(100);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});
