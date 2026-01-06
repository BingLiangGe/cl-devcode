/**
 * Title: 物料申购
 * Author: wolf.lang
 * Date: 2015-11-09
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./materialapplication-ds'),
		Cache = require("bizcommon").bizcache;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	
	var ENI = require('common').ENI;
	
	var menuId = Utils.request('menuId');
	
	var cutTab = 0;
	Clui.createTabPanel({
		tabs : '.btn-tab-item',
	}).done(function(tabPanel){
		tabPanel.changeTab = function(n){
			cutTab = n;
		}
	});//引入菜单切换
	
	// 取得各个数据集
	var dsMaterialApplication = DataSet.dsMaterialApplication,
		dsCriteria = DataSet.dsCriteria,
		dsMaterial = DataSet.dsMaterial,
		dsMaterialApplicationAlert = DataSet.dsMaterialApplicationAlert,
		dsAlertQuery = DataSet.dsAlertQuery;

	
	dsMaterialApplication.onFieldChange(function(fieldName, fieldValue){	  
		if (fieldName == "applyPacks" && fieldValue != null) {
			var count = parseInt(fieldValue);
			var perPackNum = dsMaterialApplication.getFieldValue("perPackNum");
			if(!perPackNum){
				perPackNum = 0;
			}
			var purchasePrice = dsMaterialApplication.getFieldValue("purchasePrice");
			var  applyQuantity = count * perPackNum;
			dsMaterialApplication.setFieldValue('applyQuantity', applyQuantity);
			dsMaterialApplication.setFieldValue('shouldPay', Number((applyQuantity * purchasePrice).toFixed(2)));
		}
    });
	
	dsMaterialApplicationAlert.onFieldChange(function(fieldName, fieldValue){	  
		if (fieldName == "applyPacks" && fieldValue != null) {
			var count = parseInt(fieldValue);
			var perPackNum = dsMaterialApplicationAlert.getFieldValue("perPackNum");
			if(!perPackNum){
				perPackNum = 0;
			}
			var purchasePrice = dsMaterialApplicationAlert.getFieldValue("purchasePrice");
			var  applyQuantity = count * perPackNum;
			dsMaterialApplicationAlert.setFieldValue('applyQuantity', applyQuantity);
			dsMaterialApplicationAlert.setFieldValue('shouldPay', Number((applyQuantity * purchasePrice).toFixed(2)));
		}
    });
	
	var datas=[]; //用于存放弹出框中的数据
	/**
	 * 事件组
	 */
	var events = {
		submitOptions : function(){
			dsAlertQuery.appendRecord();	//防止第一次进入无法选择下拉框中的值
			materialApplicationDialog.show();
			
			mergeAndPushArray(datas,dsMaterialApplication.selectedRecords());
			dsMaterialApplicationAlert.dataList(null);
			dsMaterialApplicationAlert.batchAppendRecords(datas);
			datas = [];
		},
		
		search : function(){
			var materialData = DataSet.materialData;
    		dsMaterialApplication.dataList(null);
    		dsMaterialApplication.filtered(false);
    		dsMaterialApplication.dataList(materialData);
    		
    		var materialCode = dsCriteria.getFieldValue("materialCode");
    		var materialName = dsCriteria.getFieldValue("materialName");
    		
    		var queryStr = '[state] != "0"';//过滤出只有非停用的数据 '1':'启用','0':'停用'
    		
    		if(materialCode){
    			queryStr = queryStr + ' && [materialCode] == "'+materialCode +'"';
    		}
    		
    		if(materialName){
    			queryStr = queryStr + '&& [materialName] == "'+materialName +'"';
    		}
    		
  			dsMaterialApplication.fixedFilter(queryStr);
			dsMaterialApplication.filtered(true);
		},
		
		criteriaCancel : function(){
			dsCriteria.cancel();
		},
		
		confirmSubmit : function(){
			var selectedData = dsMaterialApplicationAlert.selectedRecords();
			if(!selectedData || selectedData.length == 0){
				Clui.show("无申购数据，请选择要提交的数据！","error");
				return;
			}
			var doneEvent = dsMaterialApplicationAlert.submitSelected("/cl-restapi/material/save.do",null,{"payMethod":dsAlertQuery.getFieldValue("payMethod")});
			if(doneEvent){
				doneEvent.done(function(result){
					if(result.errorMessage){
						Clui.show(result.errorMessage,"error");
						return;
					}
					$("#applicationNo").text(result.extraInfo.applicationNo);
					successDialog.show();
				});
			}
		},
		
		backPrePage : function(){
			Utils.clone(datas , dsMaterialApplicationAlert.dataList());
			materialApplicationDialog.close();
		},
		
		alertCancel : function(){
			materialApplicationDialog.close();
		},
		
		successConfirm : function(){
			successDialog.close();
			materialApplicationDialog.close();
		}
	};
	
	// 打开所选物料的弹出框
	var materialApplicationDialog = Clui.createDialog({
		title: '申购明细',
		contentId: 'materialApplicationDialog',
		width: "95%",
        height: 430,
        buttons:[]
	});
	
	// 申购成功的弹出框
	var successDialog = Clui.createDialog({
		title : '',
		contentId : 'successDialog',
		width : 350,
		height : 220,
		buttons: []
	});
	
	//点击事件
	var actions =  [
        	{selector: '#btnSearch', evt:'click', func:events.search, actionCode: 'query'},
        	{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
        	{selector: '#btnSubmit', evt:'click', func:events.submitOptions, actionCode: 'edit'},
        	
        	{selector: '#btnConfirm', evt:'click', func:events.confirmSubmit, actionCode: 'edit'},
        	{selector: '#btnBackPage', evt:'click', func:events.backPrePage, actionCode: 'edit'},
        	{selector: '#btnAlertCancel', evt:'click', func:events.alertCancel, actionCode: 'edit'},
        	{selector: '#btnSuccessConfirm', evt:'click', func:events.successConfirm, actionCode: 'edit'},
        ];

	BizCommonUtils.createAction('mat_materialapplication', actions);
	
	// 监听
	dsMaterialApplication.datasetListener(doDatasetEvent);

	// 选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
			countTotal();
		}
	}
	
	// 合计数据
	function countTotal() {
		var selectedData = dsMaterialApplication.selectedRecords(),
		applyTotal = 0,
		shouldTotal = 0;
		$("#applyTotal").text(0);
		$("#shouldTotal").text(0);
		if (selectedData && selectedData.length > 0) {
			$.each(selectedData, function(key, value) {
				applyTotal = applyTotal+value.applyQuantity;
				shouldTotal =  shouldTotal+value.shouldPay;
			});
		}
		if(applyTotal){
			$("#applyTotal").text(applyTotal);
		}
		if(shouldTotal){
			$("#shouldTotal").text(Number(shouldTotal.toFixed(2)));
		}
	}
	
	// 合并相同单号的记录
	function mergeAndPushArray(src,descOld){
		var desc = [];
		Utils.clone(desc,descOld);
		$.each(desc,function(i,descObj){
			var isExist = false;
			$.each(src,function(j,srcObj){
				if(descObj.materialId == srcObj.materialId){	//说明是同一个物料，只需要修改对应的字段
					srcObj.applyPacks = srcObj.applyPacks + descObj.applyPacks;
					srcObj.applyQuantity = srcObj.applyQuantity + descObj.applyQuantity;
					srcObj.shouldPay = srcObj.shouldPay + descObj.shouldPay;
					isExist = true;
					return;
				}
			});
			if(isExist == false){
				src.push(descObj);
			}
		});
	}
	
  	Utils.autoPageSize(120);

	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
