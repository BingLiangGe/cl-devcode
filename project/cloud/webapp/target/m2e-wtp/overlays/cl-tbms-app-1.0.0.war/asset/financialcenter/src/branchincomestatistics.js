/**
 * Title: branchincomestatistics  网点营业收入统计
 * Author: arvin.yang
 * Date: 2015-04-21
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("utils"),
		Clui = require("clui"),
		Filesystem = require('filesystem'),
		DataSet = require("./branchincomestatistics-ds");
	
	//网点营业收入统计明细DataSet
	var dsBranchIncomeStatisticsDetail = null;
	//网点营业收入统计查询条件DataSet
    var dsBranchIncomeCriteria = DataSet.dsBranchIncomeCriteria;
    //网点营业收入DataSet
    var dsBranchIncome = DataSet.dsBranchIncome;
    // 网点信息集合Dataset
	var dsBranch = DataSet.dsBranch;
	
	//查询网点信息集处理
	dsBranch.queryUrl('/cl-restapi/stock/getbranch.do');
	dsBranch.query().done(function(result){
		console.log(result);
	});
	
	
	
	
	function setQueryTime(){
		datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(1);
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
	doQueryFields();
	
	var historyCriteria = null;
	
	function doQueryFields() {
		var settings = {};
		//如果条件搜索有数据，则将该条件传到后台，进行条件查询，如果没有输入，则传一个空{}，后台代码取当前登录网点等信息作为条件进行查询
		if(dsBranchIncomeCriteria.dataList() != null) {
			settings = dsBranchIncomeCriteria.dataList()[0];
			historyCriteria = settings;
		}
		var url = '/cl-restapi/branchincome/query.do';
		
		Utils.ajax({
			url : url,
			dataJson:settings,
			successHandler : function(data) {
				//dsBranchIncome = jslet.data.createDataset('dsBranchIncome', data.extraInfo.metas);
				//获取后台动态生成的DataSet数据模板配置信息，遍历动态添加到网点营业收入DataSet模板中
				for(var i = 0; i < data.extraInfo.metas.length;i++) {
					dsBranchIncome.addField( jslet.data.createField(data.extraInfo.metas[i]));
				}
				dsBranchIncome.dataList(data.extraInfo.dataList);
				// 展示jslet控件效果
				jslet.ui.install(null, parent.globalModule.pageDone);
			}
		});
	}
	
	
	//====================================================================================明细逻辑开始
	
	//网点营业收入统计明细的弹出窗口定义
	var dialogBranchIncomeStatisticsDetailWin = Clui.createDialog({
		title: '网点营业收入明细',
		contentId: 'dialogBranchIncomeStatisticsDetail',
		width: 700,
        height: 375,
        buttons:[]
	});
	
	var html = '<div class="form-group-sm" data-jslet="type:\'DBTable\',dataset:\'dsBranchIncomeStatisticsDetail\',readOnly:false,fixedCols:0"  style="height:280px!important"></div>';
	// 查询网点营业收入统计明细数据
	function doQueryBranchIncomeStatisticsDetail(branchCode){
		 var url = '/cl-restapi/branchincome/queryDetail.do';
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
		queryBranchIncome : function(){
			doQueryFields();
		},
		criteriaCancel : function() {
			dsBranchIncomeCriteria.cancel();
			setQueryTime();
		}
	};
	var eventMap = {
		"#btnSearch click" : events.queryBranchIncome,
		"#btnCancel click" : events.criteriaCancel
	};
	
	//启用事件
	Utils.fireEvent(eventMap);
	
	Utils.autoPageSize();
});