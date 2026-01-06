/**
 * Title: problemAdd
 * Author: tenny.peng 
 * Date: 2015-10-22
 */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		DataSet = require('./problemadd-ds');
	var BizCommonUtils = require("bizcommon").bizutils;
	
	var Utils = require("common").utils;
	var menuId = Utils.request('menuId');
	// 创建各个数据集
	var dsTenant = DataSet.dsTenant;
	var dsProduct = DataSet.dsProduct;
	var dsTopMenu = DataSet.dsTopMenu;
	var dsMenu = DataSet.dsMenu;
	var dsUser = DataSet.dsUser;
	var dsProblemAdd = DataSet.dsProblemAdd;
	
	//创建各个变量
	var tenantId;
	var productCode;
	var topMenuCode;
	
	// 初始化
	dsProblemAdd.recordClass('com.chenlai.cloud.boss.problemfeedback.entity.Problem');
	dsProblemAdd.submitUrl('/cl-restapi/problemfeedback/saveproblem.do');
	DataSet.init();
	dsTenant.query().done(function(data){
		getParentInfo();
	});
	var nowTime = new Date();
	dsProblemAdd.setFieldValue('proposeTime', nowTime);
	// 获取父窗口数据
	function getParentInfo(){
		if(window.parent && window.parent.getProblemInfo) {
			var problemInfo = window.parent.getProblemInfo();
			if(problemInfo != null){
				dsProblemAdd.setFieldValue('questionId',problemInfo.questionId);
				dsProblemAdd.setFieldValue('tenantId',problemInfo.tenantId);
				dsProblemAdd.setFieldValue('productCode',problemInfo.productCode);
				dsProblemAdd.setFieldValue('topMenuCode',problemInfo.topMenuCode);
				dsProblemAdd.setFieldValue('menuCode',problemInfo.menuCode);
				dsProblemAdd.setFieldValue('questionType',problemInfo.questionType);
				dsProblemAdd.setFieldValue('questioner',problemInfo.questioner);
				var proposeTime = new Date(problemInfo.proposeTime);
				dsProblemAdd.setFieldValue('proposeTime',proposeTime);
				dsProblemAdd.setFieldValue('questionerTel',problemInfo.questionerTel);
				dsProblemAdd.setFieldValue('questionContent',problemInfo.questionContent);
			}
		}
	}
	
	// 字段值改变触发事件
	dsProblemAdd.onFieldChange(function(fieldName, fieldValue) {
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
		}else if(fieldName == 'questionerId'){
			//选中人后，自动填入电话
			dsProblemAdd.setFieldValue('questionerTel', dsUser.getFieldValue('tel'));
		}
	});
	
	/**
	 * 事件组
	 */
	var events = {
		doSaveProblem : function() {
			dsProblemAdd.submit().done(function(data){
				if(!data) {
					return;
				}
				Clui.alert(data.errorMessage,function(){
					//新增或编辑后，即时在问题列表中刷新问题信息
					if(window.parent && window.parent.refreshProblemList){
						window.parent.refreshProblemList();
					}
					//关闭当前窗口
					if(window.parent && window.parent.closeProblemAddDialog){
						window.parent.closeProblemAddDialog();
					}
				});
			});
		},
		doClearProblem : function() {
			dsProblemAdd.dataList(null);
			var nowTime = new Date();
			dsProblemAdd.setFieldValue('proposeTime', nowTime);
		}
	}
	
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
        {selector: '#btnSaveProblem', evt:'click', func:events.doSaveProblem, actionCode: 'edit'},
		{selector: '#btnClearProblem', evt:'click', func:events.doClearProblem, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('b_problem_feedback', actions);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		top.globalModule.pageDone(menuId);
	});
	
});
