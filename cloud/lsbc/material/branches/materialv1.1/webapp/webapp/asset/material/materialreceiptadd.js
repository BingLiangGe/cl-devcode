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
	
	var ENI = require('common').ENI;
	
	var menuId = Utils.request('menuId');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var dsMaterialReceipts = DataSet.dsMaterialReceipts, 
		 dsMaterial = DataSet.dsMaterial;
	
	var dsCriteria = DataSet.dsCriteria;
	
	var isSettlementCenter = sessionStorage.getItem("isSettlementCenter");
	//非中心收款人不可新增
	if(isSettlementCenter == 0){
		dsMaterialReceipts.readOnly(true);
		$("#btnSave").attr('disabled',true);
		$("#btnCancel").attr('disabled',true);
	}
	
	// 定义
	var submitUrl = "/cl-restapi/materialreceiptsadd/savematerialreceipts.do", 
	getUrl = '/cl-restapi/materialreceiptsadd/getReceiptsNo.do',
	queryUrl = '/cl-restapi/materialreceiptsadd/queryMaterialReceipts.do';
	dsMaterialReceipts.submitUrl(submitUrl);
	dsMaterialReceipts.queryUrl(queryUrl);
	var perpack = 0;// 每包数量
	var price = 0;// 单价
	var quantity = 0;// 实际数量
	//记录修改前的数量
	var oldQuantity = 0;
	//判断是新增保存还是修改保存,0:新增保存,1:修改保存
	var isSave ;
	//设置默认时间为当天00：00:00；
	function defaultTime(){
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		dsCriteria.setFieldValue('receiptDate',etd,0);
		
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsCriteria.setFieldValue('receiptDate', eta, 1);
	}
	defaultTime();
	
	//默认只读
	dsMaterialReceipts.readOnly(true);
	
	// 计算实际数量和应收款
	dsMaterialReceipts.onFieldChange(function(fieldName, fieldValue) {
		if (fieldName == "materialId" && fieldValue != null) {
			for ( var key in dsMaterial.dataList()) {
				if (dsMaterial.dataList()[key].materialId == fieldValue) {
					perpack = dsMaterial.dataList()[key].perPackNum;
					price = dsMaterial.dataList()[key].purchasePrice;
					dsMaterialReceipts.setFieldValue('supplier', dsMaterial.dataList()[key].supplier);
					dsMaterialReceipts.setFieldValue('purchasePrice', dsMaterial.dataList()[key].purchasePrice);
					if(dsMaterial.dataList()[key].materialPackUnitId){
						dsMaterialReceipts.setFieldValue('materialPackUnitId', dsMaterial.dataList()[key].materialPackUnitId.materialPackUnitName);
					}
					if(dsMaterial.dataList()[key].materialUnitId){
						dsMaterialReceipts.setFieldValue('materialUnitId', dsMaterial.dataList()[key].materialUnitId.materialUnitName);
					}
				}
			}
		}
		if (fieldName == "packQuantity" && fieldValue != null) {
			if(perpack == 0){
				var materialIdtemp = dsMaterialReceipts.getFieldValue("materialId");
				for ( var key in dsMaterial.dataList()) {
					if (dsMaterial.dataList()[key].materialId == materialIdtemp) {
						perpack = dsMaterial.dataList()[key].perPackNum;
						price = dsMaterial.dataList()[key].purchasePrice;
					}
				}
			}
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
		Utils.ajax({
			url : getUrl,
			successHandler : function(data) {
				if (data) {
					dsMaterialReceipts.setFieldValue('receiptsNo', data);
				} else {
					dsMaterialReceipts.setFieldValue('receiptsNo', '未生成');
				}
			}
		});
	}

	//校验起始单号是否小于等于终止单号
	function validateNo(){
		var startNo = dsMaterialReceipts.getFieldValue("startNo");
		var startLength = 0;
		if(!startNo){
			return true;
		}else{
			startNo = startNo.toString().match(/\d+$/);
			if(startNo){
				startLength = startNo[0].length;
				startNo = parseInt(startNo);
			}
		}

		var endNo = dsMaterialReceipts.getFieldValue("endNo");
		var endLength = 0;
		if(!endNo){
			return true;
		}else{
			endNo = endNo.toString().match(/\d+$/);
			if(endNo){
				endLength = endNo[0].length;
				endNo = parseInt(endNo);
			}
		}
		
		if(startNo && endNo && startNo>endNo){
			return "false_amount";
		}else if (startLength !=endLength){
			return "false_length"
		}else{
			return true;
		}
	}
	/**
	 * 事件组
	 */

	var events = {
		saveData : function() {
			if(isSave == 1){
				updateData();
				return;
			}
			var validataStr = validateNo();
			if(validataStr =="false_amount"){
				Clui.alert("起始单号不能大于终止单号！",null,"warning");
				return;
			}else if(validataStr == "false_length"){
				Clui.alert("起始单号和终止单号的长度不一样！",function(){
					dsMaterialReceipts.focusEditControl("endNo");
				},"warning");
				return;
			}
			dsMaterialReceipts.recordClass(null);
			dsMaterialReceipts.submitUrl(submitUrl);
			var doneEvent = dsMaterialReceipts.submit();
			if (doneEvent) {
				doneEvent.done(function(result) {
					if(!result){
						return;
					}
					var reinfo = result.extraInfo.sendInfo.split("_");
					if (result.extraInfo.saveOk == true) {
						Clui.alert(reinfo[1]);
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
		newData:function(){
			isSave = 0;
			getReceiptsNo();
			dsMaterialReceipts.appendRecord();
			dsMaterialReceipts.readOnly(false);
		},
		editData:function(){
			isSave = 1;
			dsMaterialReceipts.readOnly(false);
			oldQuantity = dsMaterialReceipts.getFieldValue("quantity");
		},
		delData:function(){
			var isSelected = dsMaterialReceipts.selectedRecords();
			if(isSelected.length == 0){
				Clui.alert("请选择要删除的记录！",null,"warning");
			}
			for(var key in isSelected){
			 	var receiptsNo = isSelected[key].receiptsNo;
				 Clui.confirm("您确认要删除编号："+receiptsNo +" 这条入库记录吗?",function(){
					 dsMaterialReceipts.recordClass('com.chenlai.cloud.material.CustomerMaterialReceipts');
					 dsMaterialReceipts.submitUrl("/cl-restapi/materialreceipts/delete.do");
					 dsMaterialReceipts.deleteRecord();
					 var doneEvent = dsMaterialReceipts.submit();
					 if(doneEvent){
						 doneEvent.done(function(data){
							 if(data.extraInfo.info=="true"){
								 Clui.show("编号:"+receiptsNo+" 入库记录删除成功！","success");
							 }else{
								 Clui.alert("库存不足，删除失败！",null,"error");
								 events.searchData();
							 }
						 });
						 doneEvent.fail(function(){
							 events.searchData();
						 });
					 }
				 });
			}
		},
		searchData:function(){

			if(dsCriteria.getFieldValue('receiptsNo') != null){
				$('body').showLoading();
				dsMaterialReceipts.recordClass('com.chenlai.cloud.material.CustomerMaterialReceipts');
				dsMaterialReceipts.query(dsCriteria.getRecord()).done(function(data) {
					dsMaterialReceipts.dataList(data.main);
					$('body').hideLoading();
				}).fail(function(data){
					$('body').hideLoading();
				});
			}else if(dsCriteria.confirm()) {
				etd = dsCriteria.getFieldValue('receiptDate',0).getTime();
				eta = dsCriteria.getFieldValue('receiptDate',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('下单时间查询跨度不能超过一个月！');
					return false;
				}else{
					$('body').showLoading();
					dsMaterialReceipts.query(dsCriteria.getRecord()).done(function(data){
						$('body').hideLoading();
						dsMaterialReceipts.dataList(data.main);
						}).fail(function(data){
						$('body').hideLoading();
					});
				}
			}
			dsMaterialReceipts.readOnly(true);
		},
		cleanData : function() {
			dsMaterialReceipts.dataList(null);
			dsCriteria.dataList(null);
			defaultTime();
		},
		//入库查询数据集导出
  		 btnExport:function(e){
  			var fileName = '入库登记表.xlsx', data = dsMaterialReceipts.exportCsv(true, true);
  			ENI.exports(data, fileName);
  		 }
	}
	
	function updateData(){

		var validataStr = validateNo();
		if(validataStr =="false_amount"){
			Clui.alert("起始单号不能大于终止单号！",null,"warning");
			return;
		}else if(validataStr == "false_length"){
			Clui.alert("起始单号和终止单号的长度不一样！",function(){
				dsMaterialReceipts.focusEditControl("endNo");
			},"warning");
			return;
		}
		 
		 //保存
		 var packQuantity = dsMaterialReceipts.getFieldValue("packQuantity");
		 var needPay  = dsMaterialReceipts.getFieldValue("needPay");
		 if(packQuantity < 0 ){
			 Clui.alert("包装数量不能小于0",null,"warning");
				return ;
		 }
		 if(needPay < 0 ){
		    Clui.alert("应付款不能小于0",null,"warning");
		    return ;
		 }
		 dsMaterialReceipts.recordClass('com.chenlai.cloud.material.CustomerMaterialReceipts');
		 dsMaterialReceipts.submitUrl('/cl-restapi/materialreceipts/update.do');
		 var doneEvent = dsMaterialReceipts.submit({"oldQuantity" : oldQuantity});
		 if(doneEvent){
			 doneEvent.done(function(result){
				 	if(!result){
				 		return;
				 	}
					var reinfo = result.extraInfo.sendInfo.split("_");
					if (result.extraInfo.saveOk==true) {
						Clui.alert(reinfo[1]);
						dsMaterialReceipts.readOnly(false);
					}else{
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
	}
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	// 点击事件
	var actions = [ 
	                {selector : '#btnNew',evt : 'click',func : events.newData,actionCode : 'save'}, 
	                {selector : '#btnEdit',evt : 'click',func : events.editData,actionCode : 'save'}, 
	                {selector : '#btnSave',evt : 'click',func : events.saveData,actionCode : 'save'}, 
	                {selector : '#btnCancel',evt : 'click',func : events.cleanData,actionCode : 'save'}, 
	                {selector : '#btnSearch',evt : 'click',func : events.searchData,actionCode : 'save'}, 
	                {selector : '#btnDel',evt : 'click',func : events.delData,actionCode : 'save'}, 
	                {selector : '#btnExport',evt : 'click',func : events.btnExport,actionCode : 'save'}
	                ];

	BizCommonUtils.createAction("mat_materialreceipts", actions);
	Utils.autoPageSize(240);

	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
