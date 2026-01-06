/**
 * Title: 备用金登记
 * Author: wolf.lang
 * Date: 2015-04-10
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./pettycashbookadd-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var pettyCashBookDs;
	
	// 同步区，等待基础资料加载完才执行
	DataSet.synchronizer.done(function(){
		//取得数据集
		pettyCashBookDs = DataSet.pettyCashBookDs;
		pettyCashBookDs.recordClass('com.chenlai.cloud.tms.pettycashbook.PettyCashBook');
		pettyCashBookDs.queryUrl('/cl-restapi/pettycashbook/findbalance.do');
		pettyCashBookDs.submitUrl('/cl-restapi/pettycashbook/save.do');
		
		var isSettlementCenter = user.isSettlementCenter;
		if(isSettlementCenter == 0){
			pettyCashBookDs.readOnly(true);
			$("#btnSave").attr('disabled',true);
			$("#btnCancel").attr('disabled',true);
		}
		
		pettyCashBookDs.onFieldChange(function(fieldName, fieldValue) {
			// 统计直营网点余额
			if (fieldName == 'branchCode') {
				pettyCashBookDs.query(pettyCashBookDs.getRecord()).done(function(model){
					pettyCashBookDs.setFieldValue('beforeAmount',model.extraInfo.balance);
				});
			}
			if (fieldName == 'tradeAmount') {
				var afterAmount = Utils.accAdd(pettyCashBookDs.getFieldValue('beforeAmount'),pettyCashBookDs.getFieldValue('tradeAmount'));
				pettyCashBookDs.setFieldValue('afterAmount',afterAmount);
			}
		});
		
		if(window.parent && window.parent.getCurrentPettyCashBook) {
			var pettyCashBook = window.parent.getCurrentPettyCashBook();
			pettyCashBookDs.setFieldValue('branchCode',pettyCashBook.branchCode);
		}
		//光标
		pettyCashBookDs.focusEditControl("branchCode");
	});
	
	
	/**
	 * 事件组
	 */
	var events = {
			
		save:function() {
			if(pettyCashBookDs.confirm()){
				
				$('body').showLoading();
				
				pettyCashBookDs.submit().done(function(model){
					
					$('body').hideLoading();
					
					if(!model) { 
				        return;
				    }
					events.cancel();
					Clui.show(model.extraInfo.success);
					if(window.parent && window.parent.closePage) {
						window.parent.closePage();
					}
				}).fail(function(){
					$('body').hideLoading();
				});
			}
		},
		
		cancel:function(){
			pettyCashBookDs.setFieldValue('branchCode','');
			pettyCashBookDs.setFieldValue('beforeAmount','');
			pettyCashBookDs.setFieldValue('tradeAmount','');
			pettyCashBookDs.setFieldValue('afterAmount','');
			pettyCashBookDs.setFieldValue('remark','');
		}
	};
	
	
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'add'},
		{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'add'},
	];
	
	BizCommonUtils.createAction('fin_pettycashbook', actions);
	        	
	        	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};	
	
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});