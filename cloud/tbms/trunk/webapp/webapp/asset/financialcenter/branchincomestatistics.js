/**
 * Title: branchincomestatistics  网点营业收入统计
 * Author: arvin.yang
 * Date: 2015-04-21
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./branchincomestatistics-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
	//网点营业收入统计明细DataSet
	var dsBranchIncomeStatisticsDetail = null;
	//网点营业收入统计查询条件DataSet
    var dsBranchIncomeCriteria = DataSet.dsBranchIncomeCriteria;
    //网点营业收入DataSet
    var dsBranchIncome = DataSet.dsBranchIncome;
	
	function setQueryTime(){
		datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		datestart.setMonth(datestart.getMonth()-1);
		//设置默认时间为当天23:59:59；
		dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		dsBranchIncomeCriteria.setFieldValue('queryTime', datestart, 0);
		dsBranchIncomeCriteria.setFieldValue('queryTime',dateend, 1);
	}
	
	//=================================================================================
	setQueryTime();
	doQueryFields(0);
	
	var historyCriteria = null;
	
	function doQueryFields(index) {
		var settings = {};
		//如果条件搜索有数据，则将该条件传到后台，进行条件查询，如果没有输入，则传一个空{}，后台代码取当前登录网点等信息作为条件进行查询
		if(dsBranchIncomeCriteria.dataList() != null) {
			settings = dsBranchIncomeCriteria.dataList()[0];
			historyCriteria = settings;
		}
		$("body").showLoading();
		var url = '/cl-restapi/branchincome/query.do';
		Utils.ajax({
			url : url,
			dataJson:settings,
			successHandler : function(data) {
				$("body").hideLoading();
				if(index == 0) {
					//dsBranchIncome = jslet.data.createDataset('dsBranchIncome', data.extraInfo.metas);
					//获取后台动态生成的DataSet数据模板配置信息，遍历动态添加到网点营业收入DataSet模板中
					for(var i = 0; i < data.extraInfo.metas.length;i++) {
						dsBranchIncome.addField( jslet.data.createField(data.extraInfo.metas[i]));
					}
				}
				if(index == 1){
					dsBranchIncome.dataList(data.extraInfo.dataList);	//update by wolf.lang  bug 1194 进入页面不需要查询
				}
				// 展示jslet控件效果
				jslet.ui.install(null,function(){
					parent.globalModule.pageDone(menuId);
				});
			}
		});
	}
	
	
	//====================================================================================明细逻辑开始
	
	//网点营业收入统计明细的弹出窗口定义
	var dialogBranchIncomeStatisticsDetailWin = Clui.createDialog({
		title: '网点营业收入明细',
		contentId: 'dialogBranchIncomeStatisticsDetail',
		width: "92%",
        height: "375",
        buttons:[]
	});
	
	var html = '<div class="form-group-sm" data-jslet="type:\'DBTable\',dataset:\'dsBranchIncomeStatisticsDetail\',readOnly:false,fixedCols:0"  style="height:280px!important"></div>';
	// 查询网点营业收入统计明细数据
	function doQueryBranchIncomeStatisticsDetail(branchCode){
		 var url = '/cl-restapi/branchincome/querydetail.do';
		 var settings = {};
		 if(historyCriteria != null) {
			 settings = historyCriteria;  //将查询条件时间传到后台
		 }
		 settings.branchCode = branchCode; //将针对哪个网点（branchCode）的明细数据的查询条件branchCode传到后台
		 Utils.ajax({
			 url : url,
			 dataJson:settings,
			 successHandler : function(data) {
				 //取得表结构，以及数据集
				 dsBranchIncomeStatisticsDetail = jslet.data.createDataset('dsBranchIncomeStatisticsDetail', data.extraInfo.metas);
				 dsBranchIncomeStatisticsDetail.dataList(data.extraInfo.dataList);
				 //$("#dialogFinRoutePayableStatisticsDetail").append("<div id='dialogId' class='form-group-sm'  style='height:280px!important'></div>");
				 $("#dialogid").html(html);

				 
				 jslet.ui.install($("#dialogid"), parent.globalModule.pageDone);
			}
		 });
	}
	
	//弹出网点营业收入明细的窗口逻辑
	DataSet.showPage = function(branchCode){
		// 加载数据
		doQueryBranchIncomeStatisticsDetail(branchCode);
		// 打开对话框
		dialogBranchIncomeStatisticsDetailWin.show();
	};
	
	//=============================================================================================明细逻辑结束
	
	/**
	 * 事件组
	 */
	var events = {
		queryBranchIncome: function(){
			doQueryFields(1);
		},
		
		criteriaCancel: function() {
			dsBranchIncomeCriteria.cancel();
			setQueryTime();
		},
		
		detailExports: function(){
			var fileName = '网点营业收入明细统计.xlsx', data = dsBranchIncomeStatisticsDetail.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		
		branchIncomeExport: function(){
			dsBranchIncome.iterate(function(){
			 	this.getField('detailAction').visible(false);
			}); 	
			
			var fileName = '网点营业收入统计.xlsx', data = dsBranchIncome.exportCsv(true, true);
			ENI.exports(data, fileName);
			
			dsBranchIncome.iterate(function(){
			 	this.getField('detailAction').visible(true);
			}); 	
		}
	};
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryBranchIncome, actionCode: 'branchincomestatistics_query'},
		{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'branchincomestatistics_query'},
		{selector: '#btnExport', evt:'click', func:events.branchIncomeExport, actionCode: 'branchincomestatistics_query'},
		{selector: '#btnDetailExports', evt:'click', func:events.detailExports, actionCode: 'branchincomestatistics_query'}
	];
	BizCommonUtils.createAction('branchincomestatistics_menu', actions);
	
	// 客户按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	Utils.autoPageSize(70);
});