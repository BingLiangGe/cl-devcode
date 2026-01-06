/**
 * Title: 干线费统计报表 
 * Author: arvin.yang
 * Date: 2015-04-17
 */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui');
		DataSet = require('./finRoutepayablestatistics-ds');
		
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;		
	var dsFinRoutePayableStatisticsDetail = null,
	    dsFinRoutePayableStatisticsCriteria = DataSet.dsFinRoutePayableStatisticsCriteria;
	
	// 网点信息集合
	var dsBranch = DataSet.dsBranch;
	dsBranch.queryUrl('/cl-restapi/stock/getbranch.do');
	dsBranch.query();
	var queryUrl = '/cl-restapi/statistics/query.do';
	var dsStatistics = DataSet.dsStatistics ;
	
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
		dsFinRoutePayableStatisticsCriteria.setFieldValue('queryTime', datestart, 0);
		dsFinRoutePayableStatisticsCriteria.setFieldValue('queryTime',dateend, 1);
	}
	
	setQueryTime();
	// 发起查询请求
	doQueryFields(0);
	
	var historyCriteria = null;
	// 从后台加载列表字段信息
	function doQueryFields(index) {
		var settings = {};
		if(dsFinRoutePayableStatisticsCriteria.dataList() != null) {
			settings = dsFinRoutePayableStatisticsCriteria.dataList()[0];
			historyCriteria = settings;
		}
		$("body").showLoading();
		Utils.ajax({
			url : queryUrl,
			dataJson:settings,
			successHandler : function(data) {
				$("body").hideLoading();
				if(index == 0){	//这个时候需要 addField
					//取得表结构，以及数据集
					for(var i = 0; i < data.extraInfo.metas.length;i++) {
						dsStatistics.addField( jslet.data.createField(data.extraInfo.metas[i]));
					}
				}
				if(index == 1){
					dsStatistics.dataList(data.extraInfo.dataList);	//update by wolf.lang
				}
				// 展示jslet控件效果
				jslet.ui.install(null,function(){
					parent.globalModule.pageDone(menuId);
				});

			}
		 });
	}
	//===========================================================================
	//干线费统计明细的弹出窗口定义
	var dialogFinRoutePayableStatisticsDetailWin = Clui.createDialog({
		title: '干线费统计明细',
		contentId: 'dialogFinRoutePayableStatisticsDetail',
		width: '92%',
        height: '375',
        buttons:[]
	});
	
	var html = '<div class="form-group-sm" data-jslet="type:\'DBTable\',dataset:\'dsFinRoutePayableStatisticsDetail\',readOnly:false,fixedCols:0"  style="height:280px!important"></div>';
	// 查询干线费统计明细数据
	function doQueryFinRoutePayableStatisticsDetail(createTime){
		 var url = '/cl-restapi/statistics/querydetail.do';
		 var settings = {'createTime': createTime};
		 Utils.ajax({
			 url : url,
			 dataJson : settings,
			 successHandler : function(data) {
				 //取得表结构，以及数据集
				 dsFinRoutePayableStatisticsDetail = jslet.data.createDataset('dsFinRoutePayableStatisticsDetail', data.extraInfo.metas);
				 var dataArr = [];
				 var resultDataList = data.extraInfo.dataList;
				 for(var i=0,len=resultDataList.length; i<len; i++){
					 if(resultDataList[i].feeSum){
						 dataArr.push(resultDataList[i]);
					 }
				 }
				 
				 dsFinRoutePayableStatisticsDetail.dataList(dataArr);
				 $("#dialogid").html(html);
				 jslet.ui.install($("#dialogid"), parent.globalModule.pageDone);
			}
		 });
	}
	
	DataSet.showPage = function(createTime){
		// 加载数据
		doQueryFinRoutePayableStatisticsDetail(createTime);
		// 打开对话框
		dialogFinRoutePayableStatisticsDetailWin.show();
	};
	//==================================================================================================
	/**
	 * 事件组
	 */
	var events = {
		queryFinRoutePayableStatisticData : function(){
			doQueryFields(1);
		},
		
		criteriaCancel : function() {
			dsFinRoutePayableStatisticsCriteria.cancel();
			setQueryTime();
		},
		
		exports: function(){
						
			dsStatistics.iterate(function(){
			 	this.getField('detailAction').visible(false);
			}); 
			
			var fileName = '干线费统计报表.xlsx', data = dsStatistics.exportCsv(true, true);
			ENI.exports(data, fileName);
			
			dsStatistics.iterate(function(){
			 	this.getField('detailAction').visible(true);
			}); 
		},
		
		detailExports: function(){
			var fileName = '干线费统计报表明细.xlsx', data = dsFinRoutePayableStatisticsDetail.exportCsv(true, true);
			ENI.exports(data, fileName);
		}
	};
	 
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryFinRoutePayableStatisticData, actionCode: 'routepayablestatistics_query'},
		{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'routepayablestatistics_query'},
		{selector: '#btnExport', evt:'click', func:events.exports, actionCode: 'routepayablestatistics_query'},
		{selector: '#btnDetailExports', evt:'click', func:events.detailExports, actionCode: 'routepayablestatistics_query'}
	];
	BizCommonUtils.createAction('finRoutepayablestatistics_menu', actions);
	//适应全屏
	Utils.autoPageSize(70);
});
