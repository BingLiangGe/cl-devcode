/*
 * Date 2015-8-6
 * Author: abin.ge
 * Title: 入库登记 
 */
define(function(require, exports, module) {
	var $ = require("$"), jslet = require("jslet-ui"),
		Cache = require('bizcommon').bizcache, 
		Clui = require('clui'), 
		tabFldCfg = [],
		data = [], Utils = require('common').utils, 
		DataSet = require('./materialreceiptadd-ds');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var dsMaterialReceipts = DataSet.dsMaterialReceipts, 
		 dsMaterial = DataSet.dsMaterial;
	
	var isSettlementCenter = sessionStorage.getItem("isSettlementCenter");
	//非中心收款人不可新增
	if(isSettlementCenter == 0){
		dsMaterialReceipts.readOnly(true);
		$("#btnSave").attr('disabled',true);
		$("#btnCancel").attr('disabled',true);
	}
	
	// 定义
	var submitUrl = "/cl-restapi/materialreceiptsadd/savematerialreceipts.do", getUrl = '/cl-restapi/materialreceiptsadd/getReceiptsNo.do';
	dsMaterialReceipts.submitUrl(submitUrl);

	var perpack = 0;// 每包数量
	var price = 0;// 单价
	var quantity = 0;// 实际数量
	
	//设置默认时间为当天00：00:00；
	function defaultTime(){
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		dsMaterialReceipts.setFieldValue('receiptDate',etd);
	}
	defaultTime();
	
	// 计算实际数量和应收款
	dsMaterialReceipts.onFieldChange(function(fieldName, fieldValue) {
		if (fieldName == "materialId" && fieldValue != null) {
			for ( var key in dsMaterial.dataList()) {
				if (dsMaterial.dataList()[key].materialId == fieldValue) {
					perpack = dsMaterial.dataList()[key].perPack;
					price = dsMaterial.dataList()[key].price;
					dsMaterialReceipts.setFieldValue('supplier', dsMaterial.dataList()[key].supplier);
				}
			}
		}
		if (fieldName == "packQuantity" && fieldValue != null) {
			var count = parseInt(fieldValue);
			quantity = count * perpack;
			dsMaterialReceipts.setFieldValue('quantity', quantity);
			dsMaterialReceipts
					.setFieldValue('needPay', count * perpack * price);
		}
		if (fieldName == 'startNo' && fieldValue != null) {
			var startChar = fieldValue.match(/^\D+/);	//形如 W110，这里获得 W
			var startNo = fieldValue.match(/\d+$/);	//这里获得 110
			var curQuantity = dsMaterialReceipts.getFieldValue('quantity');
			if(startNo && curQuantity){
				var endNo = parseInt(startNo) + parseInt(curQuantity) - 1;
				dsMaterialReceipts.setFieldValue('endNo', startChar+endNo);
			}else{
				dsMaterialReceipts.setFieldValue('endNo', "");
			}			
		}
	});

	// 获取发放编号
	function getReceiptsNo() {
		$.post(getUrl, function(data) {
			if (data) {
				dsMaterialReceipts.setFieldValue('receiptsNo', data);
			} else {
				dsMaterialReceipts.setFieldValue('receiptsNo', '未生成');
			}
		});
	}
	getReceiptsNo();

	//校验起始单号是否小于等于终止单号
	function validateNo(){
		var startNo = dsMaterialReceipts.getFieldValue("startNo");
		if(!startNo){
			return true;
		}else{
			startNo = startNo.toString().match(/\d+$/);
			if(startNo){
				startNo = parseInt(startNo);
			}
		}

		var endNo = dsMaterialReceipts.getFieldValue("endNo");
		if(!endNo){
			return true;
		}else{
			endNo = endNo.toString().match(/\d+$/);
			if(endNo){
				endNo = parseInt(endNo);
			}
		}
		
		if(startNo && endNo && startNo>endNo){
			return false;
		}else{
			return true;
		}
	}
	/**
	 * 事件组
	 */

	var events = {
		saveData : function() {
			if(!validateNo()){
				Clui.alert("起始单号不能大于终止单号！",null,"warning");
				return;
			}
			
			var doneEvent = dsMaterialReceipts.submit();
			if (doneEvent) {
				doneEvent.done(function(result) {
					if(!result){
						return;
					}
					var reinfo = result.extraInfo.sendInfo.split("_");
					if (result.extraInfo.saveOk == true) {
						Clui.alert(reinfo[1]);
						dsMaterialReceipts.dataList(null);
						getReceiptsNo();
						defaultTime();
					} else {
						if(reinfo[0]=="repeat"){
							Clui.alert(reinfo[1], null, 'warning');
							if(reinfo[2]){
								dsMaterialReceipts.setFieldValue('startNo',reinfo[2]);
							}
						}else{
							Clui.alert(reinfo[1], null, 'warning');
						}
						
					}
				});
			}
		},
		cleanData : function() {
			dsMaterialReceipts.dataList(null);
			getReceiptsNo();
			defaultTime();
		}
	}

	// 点击事件
	var actions = [ {
		selector : '#btnSave',
		evt : 'click',
		func : events.saveData,
		actionCode : 'save'
	}, {
		selector : '#btnCancel',
		evt : 'click',
		func : events.cleanData,
		actionCode : 'save'
	} ];

	BizCommonUtils.createAction("ma_materialreceipt_add", actions);
	Utils.autoPageSize(100);

	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
