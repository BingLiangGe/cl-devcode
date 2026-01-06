/**
 * Title: 报价模块 Author: abin.ge Date: 2015-04-02
 */

define(function(require) {
	
	//引入程序第三方包
	var $ = require("$"), 
		jslet = require("jslet-ui"), 
		Utils = require("common").utils,
		Clui = require("clui"), 
		DataSet = require("./quotepricequery-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var quotePriceCriteria = DataSet.quotePriceCriteria,
	quotePriceDs = DataSet.quotePriceDs;
	quotePriceCriteria.insertRecord();
	quotePriceDs.recordClass('com.chenlai.cloud.tms.quote.quoteprice.QuotePrice');
	quotePriceDs.queryUrl('/cl-restapi/quoteprice/queryquoteprice.do');
	
	// 试算弹出框
	var detailDialog = Clui.createDialog({
		title: '费用报价详细',
		contentId: 'detailDialog',
		width: '95%',
        height: 500,
        buttons:[]
	});
	
	DataSet.showPage = function(){
		var quoteType = quotePriceCriteria.getFieldValue('quoteType');
		var pageUrl;
		if(quoteType == '1'){
			pageUrl = "quoteprice.html?type=query"
		}
		else if(quoteType == '2'){
			pageUrl = "quotepricetransitfee.html?type=query"
		}
		else if(quoteType == '3'){
			pageUrl = "quotepricesendfee.html?type=query"
		}
		$("#detailFrame").attr('src',pageUrl);
		detailDialog.show();
	}
	
	//全局事件
	window.getCurrentQuoteId = function() {
		return quotePriceDs.getRecord().quoteId;
	}
     //事件组
	 var events = {
        //查询		
		quoteQuery : function() {
			$('body').showLoading();
			quotePriceDs.query(quotePriceCriteria).done(function(){
				$('body').hideLoading();
			});
		},
		
		//取消,清空查询条件
		quoteCancel:function(){
			if(quotePriceDs){
				quotePriceCriteria.deleteRecord();
			    quotePriceDs.cancel();
			    DataSet.quotePriceCriteria.setFieldValue("quoteType","1");
			    DataSet.quotePriceCriteria.setFieldValue('branchName', user.branchCode);
			  }
			},
	};
	var actions =  [
    	{selector: '#btnSearch', evt:'click', func:events.quoteQuery, actionCode: 'trycalc_query'},
    	{selector: '#btnCancel', evt:'click', func:events.quoteCancel, actionCode: 'trycalc_query'}
    ];
	BizCommonUtils.createAction('quotepricequery_menu', actions);

	Utils.autoPageSize(120);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});