/**
 * Title: 备用金统计
 * Author: wolf.lang
 * Date: 2015-04-10
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./pettycashbookstatistic-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	//取得数据集
	var queryCriteriaCfgDs = DataSet.queryCriteriaCfgDs;
	queryCriteriaCfgDs.insertRecord();

	var pettyCashBookDs = DataSet.pettyCashBookDs;
	pettyCashBookDs.recordClass('com.chenlai.cloud.tms.pettycashbook.PettyCashBook');
	pettyCashBookDs.queryUrl('/cl-restapi/pettycashbook/findstatistics.do');
	
	var isSettlementCenter = user.isSettlementCenter;
	if(isSettlementCenter == 0){
		queryCriteriaCfgDs.readOnly(true);
		$("#btnSearch").attr('disabled',true);
		$("#btnCancel").attr('disabled',true);
	}
	
	var calcDialog = Clui.createDialog({
		title: '备用金登记',
		contentId: 'pcbDialog',
		width: '80%',
        height: 300,
        buttons:[]
	});
	
	DataSet.showPage = function(){
		calcDialog.show();
	};
	
	window.closePage = function(){
		calcDialog.close();
		events.queryStatistics();
	};
	
	/**
	 * 事件组
	 */
	var events = {
		queryStatistics : function(){
			$('body').showLoading();
			pettyCashBookDs.query(queryCriteriaCfgDs.getRecord()).done(function(){
				$('body').hideLoading();
			});
		},
		cancel : function(){
			queryCriteriaCfgDs.setFieldValue('branchCode','');
		}
	};
	
	window.getCurrentPettyCashBook = function() {
		return pettyCashBookDs.getRecord();
	}
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryStatistics, actionCode: 'statistic'},
		{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'statistic'},
	];
	
	BizCommonUtils.createAction('fin_pettycashbook_statistic', actions);
	        	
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