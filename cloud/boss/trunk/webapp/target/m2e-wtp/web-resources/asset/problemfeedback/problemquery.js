/**
 * Title: problemQuery
 * Author: tenny.peng 
 * Date: 2015-10-21
 */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./problemquery-ds');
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
	
	//创建各个变量
	var tenantId;
	var productCode;
	var topMenuCode;
	var isAddClick;
	
	//初始化
	dsProblem.readOnly(true);
	dsProblem.recordClass('com.chenlai.cloud.boss.problemfeedback.entity.Problem');
	dsProblem.queryUrl('/cl-restapi/problemfeedback/queryproblem.do');
	dsProblem.submitUrl('/cl-restapi/problemfeedback/deleteproblem.do');
	dsProductEx.queryUrl('/cl-restapi/product/query.do');
	dsTopMenuEx.queryUrl('/cl-restapi/menu/queryparentmenu.do');
	dsMenuEx.queryUrl('/cl-restapi/menu/queryMenu.do');
	dsUserEx.queryUrl('/cl-restapi/user/query.do');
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
		doAddProblemDialog : function() {
			isAddClick = true;
			problemAddDialog.show();
			$("#problemAddFrame").attr('src','problemadd.html');
		},
		doUpdateProblemDialog : function() {
			if(dsProblem.getRecord() == null){
				Clui.alert("没有数据！", null, "warning");
				return;
			}
			//编辑前先判断状态，如果不是待处理就不可编辑
			if(dsProblem.getFieldValue('state') == 4){
				Clui.alert("该问题正在处理，不可编辑！", null, "warning");
				return;
			}
			if(dsProblem.getFieldValue('state') == 5){
				Clui.alert("该问题已处理，不可编辑！", null, "warning");
				return;
			}
			isAddClick = false;
			problemAddDialog.show();
			$("#problemAddFrame").attr('src','problemadd.html');
		},
		doDeleteProblem : function() {
			if(dsProblem.getRecord() == null){
				Clui.alert("没有数据！", null, "warning");
				return;
			}
			//是否有用复选框
			var hasSelect = false;
			var problems = dsProblem.selectedRecords();
			if(problems && problems.length > 0 ){
				hasSelect = true;
			}
			Clui.confirm('您确认要删除吗?',function(){
				//如果有复选框，就根据复选框删除多个，否则就删除当前行
				if(hasSelect){
					dsProblem.deleteSelected();
				}else{
					dsProblem.deleteRecord();
				}
				dsProblem.submit().done(function(data){
					if(!data){
						return;
					}
					Clui.alert(data.errorMessage);
				});
			});
		}
	}
	//向问题信息弹窗传递数据
	window.getProblemInfo = function() {
		//如果点击新增
		if(isAddClick){
			return null;
		}else{
			//如果点击编辑,将当前行数据传入弹窗
			return dsProblem.getRecord();
		}
	}
	//关闭问题弹窗
	window.closeProblemAddDialog = function() {
		problemAddDialog.close();
	}
	//问题弹窗关闭后，如果搜索结果中有值，则要刷新搜索内容，使编辑后的内容即刻显示
	window.refreshProblemList = function() {
		if(dsProblem.getRecord() != null){
			events.doQueryProblem();
		}
	}
	
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnQueryProblem', evt:'click', func:events.doQueryProblem, actionCode: 'query'},
		{selector: '#btnClearCriteria', evt:'click', func:events.doClearCriteria, actionCode: 'query'},
		{selector: '#btnAddProblemDialog', evt:'click', func:events.doAddProblemDialog, actionCode: 'edit'},
		{selector: '#btnUpdateProblemDialog', evt:'click', func:events.doUpdateProblemDialog, actionCode: 'edit'},
		{selector: '#btnDeleteProblem', evt:'click', func:events.doDeleteProblem, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('b_problem_query', actions);
	
	// 问题录入弹窗
	var problemAddDialog = Clui.createDialog({
		title: '问题录入',
		contentId: 'problemAddDialog',
		width: '70%',
		height: 450,
		buttons:[]
	});
	
	//查询结果列表自适应
	Utils.autoPageSize(100);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});
