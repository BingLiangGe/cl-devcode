/*
 * Title: 到件监控
 * Author: hardy.cui
 * Date: 2015-08-25
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		DataSet = require('./goodstrackquery-ds');
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	
	var dsGoodStrackQuery = DataSet.dsGoodStrackQuery,
		dsOrderState = DataSet.dsOrderState,
		dsOrderStateDetail = DataSet.dsOrderStateDetail,
		dsCriteria = DataSet.dsCriteria;

	//  跟踪信息查询订单信息url
	dsGoodStrackQuery.queryUrl('/cl-restapi/expresstrack/findbyordernos.do');
	// 订单状态查询url
	dsOrderState.queryUrl('/cl-restapi/expresstrack/findstatebyordernos.do');
	// 订单状态详情
	dsOrderStateDetail.queryUrl('/cl-restapi/expresstrack/findstatedetail.do');
	//	用户数据，用作过滤条件
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;

	// 输入查询条件后检查输入的内容是否有错误
	var skipTextareaChange = false;
	dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "orderNo") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
			   Clui.show('单号最多输入10行数');
		   }, 10);
   	   };
    });
	
	// 事件组
	var events = {
		query: function(){
			var orderNos = dsCriteria.getFieldValue("orderNo");
			if(orderNos == null || $.trim(orderNos) == ""){
				Clui.show("订单编号不能为空！","error",null);
				return;
			}
			$('body').showLoading();
			dsOrderState.query(dsCriteria.getRecord()).done(function(result){
				console.log(result);
				$('body').hideLoading();
			});
			dsGoodStrackQuery.query(dsCriteria.getRecord()).done(function(result){
				console.log(result);
			});
		},
		cancel: function(){
			dsGoodStrackQuery.dataList(null);
			dsOrderState.dataList(null);
			dsCriteria.deleteRecord();
		},

	};
	
	//	根据权限加载按钮时间
	var actions =  [
	    {selector: '#btnQuery', evt:'click', func:events.query, actionCode: 'query'},
	    {selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'query'}
	];
	BizCommonUtils.createAction("d_goodstrackquery", actions);
	//点击详情显示
	var dialog= Clui.createDialog({
		title: '状态详情',
		contentId : 'orderStateDetail',
		width: '40%',
        height: '400',
        buttons:[]
	});
	window.showDialog = function(){
		var orderNo = DataSet.dsOrderState.getFieldValue('orderNo');
		$('body').showLoading();
		dsOrderStateDetail.query({"orderNo":orderNo}).done(function(result){
			dialog.show();
			$('body').hideLoading();
		});
	};
	// 页面表格自适应高度
	Utils.autoPageSize(330);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});