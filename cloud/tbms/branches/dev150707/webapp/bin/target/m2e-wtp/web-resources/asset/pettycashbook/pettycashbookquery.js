/**
 * Title: 备用金查询
 * Author: wolf.lang
 * Date: 2015-04-10
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./pettycashbookquery-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	//取得数据集
	var queryCriteriaCfgDs = DataSet.queryCriteriaCfgDs,
	pettyCashBookDs = DataSet.pettyCashBookDs;
	pettyCashBookDs.recordClass('com.chenlai.cloud.tms.pettycashbook.PettyCashBook');
	pettyCashBookDs.queryUrl('/cl-restapi/pettycashbook/find.do');
	
	//设置默认的查询时间
	startTime = moment().hour(0).minute(0).second(0).format("YYYY-MM-DD HH:mm:ss");
	endTime= moment().hour(23).minute(59).second(59).format("YYYY-MM-DD HH:mm:ss");
	
	//将默认时间绑定到field上
	queryCriteriaCfgDs.getField('bookTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	queryCriteriaCfgDs.setFieldValue('bookTime',Utils.newDate(startTime), 0);
	queryCriteriaCfgDs.setFieldValue('bookTime',Utils.newDate(endTime), 1);
	
	var isSettlementCenter = user.isSettlementCenter;
	if(isSettlementCenter == 0){
		queryCriteriaCfgDs.getField('branchCode').readOnly(true);
	}
	
	// 设置直营网点的财务中心
	queryCriteriaCfgDs.onFieldChange(function(fieldName, fieldValue) {
       if(fieldName == 'branchCode' && fieldValue != null) {
    	   var settlementCenter = DataSet.branchDs.lookup('branchCode', fieldValue, 'settlementCenter');
    	   queryCriteriaCfgDs.setFieldValue('center',settlementCenter);
   	   }
	});
	
	/**
	 * 事件组
	 */
	var events = {
			
		query:function() {
			//如果没有选择直营网点，直接查中心为登录网点的所有记录
			var branchCode = queryCriteriaCfgDs.getFieldValue('branchCode');
			if(branchCode == null || branchCode ==''){
				queryCriteriaCfgDs.setFieldValue('center', user.branchCode);
			}
			
			$('body').showLoading();
			
			pettyCashBookDs.query(queryCriteriaCfgDs.getRecord()).done(function(){
				$('body').hideLoading();
			});
		},
		
		cancel:function() {
			queryCriteriaCfgDs.cancel();
			queryCriteriaCfgDs.insertRecord();
			queryCriteriaCfgDs.setFieldValue('bookTime', Utils.newDate(startTime), 0);
			queryCriteriaCfgDs.setFieldValue('bookTime',Utils.newDate(endTime), 1);
			queryCriteriaCfgDs.setFieldValue('center',user.settlementCenter);
			var isSettlementCenter = user.isSettlementCenter;
			if(isSettlementCenter == 0){
				DataSet.queryCriteriaCfgDs.setFieldValue('branchCode', user.branchCode);
			}
		}
	};
	
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.query, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'query'},
	];
	
	BizCommonUtils.createAction('fin_pettycashbook_query', actions);
	        	
	        	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};	
	
	Utils.autoPageSize();
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});