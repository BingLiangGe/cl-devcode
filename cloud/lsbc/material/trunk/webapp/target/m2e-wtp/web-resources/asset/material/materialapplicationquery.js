/**
 * Title: 申购查询
 * Author: hardy.cui
 * Date: 2015-11-20
 */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./materialapplicationquery-ds'),
		Cache = require("bizcommon").bizcache,//引入缓存包
		BizCommonUtils = require('bizcommon').bizutils,
		ENI = require('common').ENI;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	// 得到当前处理人ID
	var userId = user.userId;
	// 得到当前处理网点编号
	var branchCode = user.branchCode;
	
	// 取得各个数据集
	var materialApplicationQueryDs = DataSet.materialApplicationQueryDs,
		criteriaDs = DataSet.criteriaDs,
		materialDs = DataSet.materialDs;
	
	materialApplicationQueryDs.recordClass('com.chenlai.cloud.material.MaterialApplication');
	materialApplicationQueryDs.submitUrl('/cl-restapi/materialapplicationquery/save.do');
	materialApplicationQueryDs.queryUrl("/cl-restapi/materialapplicationquery/query.do");
		
	// 设置默认时间 默认申购网点
	function setDefaultValue(){
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		criteriaDs.setFieldValue('applyTime', etd, 0);
		criteriaDs.setFieldValue('applyTime', eta, 1);
		criteriaDs.setFieldValue('applyBranch',branchCode);
	}
	setDefaultValue();
	
	/**
	 * 事件组
	 */
	var events = {
		query : function() {
			var etd = criteriaDs.getFieldValue('applyTime',0).getTime();
			var eta = criteriaDs.getFieldValue('applyTime',1).getTime();
			if(etd > eta){
				Clui.show('申购查询开始时间不能大于结束时间！');
		 		return;
			}
		 	if((eta - etd)/(1000*60*60*24) > 31){
		 		Clui.show('申购查询时间跨度不能超过一个月！');
		 		return;
		 	}
		 	$('body').showLoading();
		 	materialApplicationQueryDs.query(criteriaDs.getRecord()).done(function(result){
				if(result.main.length==0){	//说明没有查询到数据，给出提示信息
					Clui.show('无查询记录，请重新输入查询条件','warning');
				}
				$('body').hideLoading();
				materialApplicationQueryDs.getField("applyPacks").readOnly(true);
				materialApplicationQueryDs.getField("payMethod").readOnly(true);
				materialApplicationQueryDs.getField("remark").readOnly(true);
				jslet("#materialApplicationQueryDsId").renderAll();
			}).fail(function(){
				$('body').hideLoading();
			});
		},
		
		cancel : function() {
			criteriaDs.cancel();
			// 设置默认时间为
			setDefaultValue();	
		},
		edit : function(){
			// 规则
			var rule = {condition: '[auditState] == "1" || [auditState] == "3" ',
						rules: [
						        {field: 'applyPacks',meta: {readOnly: true}},
						        {field: 'payMethod',meta: {readOnly: true}},
						        {field: 'remark',meta: {readOnly: true}}
						]
					};
			var rule1 = {condition: '[auditState] == "0" || [auditState] == "2" ',
					rules: [
					        {field: 'applyPacks',meta: {readOnly: false}},
					        {field: 'payMethod',meta: {readOnly: false}},
					        {field: 'remark',meta: {readOnly: false}}
					]
				};
			materialApplicationQueryDs.contextRules([rule,rule1]);
			materialApplicationQueryDs.enableContextRule();
			jslet("#materialApplicationQueryDsId").renderAll();
		},
		doDelete : function(){
			var auditState = materialApplicationQueryDs.getFieldValue("auditState");	
			if(auditState == 1 || auditState == 3){
				Clui.show("此申购已审核或已作废无法删除.");
				return;
			}else{
				Clui.confirm("确认删除物料申购记录吗？",function(){
					materialApplicationQueryDs.deleteRecord();		
				});
			}
		},
		doSave : function(){
			materialApplicationQueryDs.submit().done(function(result){
				if(result){
					Clui.alert("保存数据成功.");
				}
			});
		},
		exports: function(){
		    var fileName = '申购信息.xlsx', data = materialApplicationQueryDs.exportCsv(true, true);
		    ENI.exports(data, fileName);
		}
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.query, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'query'},
    	{selector: '#btnEdit', evt:'click', func:events.edit, actionCode: 'edit'},
    	{selector: '#btnDelete', evt:'click', func:events.doDelete, actionCode: 'edit'},
    	{selector: '#btnSave', evt:'click', func:events.doSave, actionCode: 'edit'},
    	{selector: '#btnExport', evt:'click', func:events.exports, actionCode: 'query'}
    ];

	BizCommonUtils.createAction('mat_materialapplication_query', actions);
	
  	//根据处理状态变色  
  	window.doDisposeState = function(otr, dataset) {
  		// 审核状态
		var auditState = dataset.getFieldValue('auditState');
		var jqTr = $(otr);
		switch(auditState){
		case 0:
			jqTr.attr("class","");
			jqTr.addClass("pro-white");
			break;
		case 1:
			jqTr.attr("class","");
			jqTr.addClass("pro-blue");
			break;
		case 2:
			jqTr.attr("class","");
			jqTr.addClass("pro-yellow");
			break;
		case 3:
			jqTr.attr("class","");
			jqTr.addClass("pro-red");
			break;
		default:
			jqTr.attr("class","");
			jqTr.addClass("pro-white");
		}
    }
  	
  	//已经审核或者作废的申购单，不能被选中
  	materialApplicationQueryDs.onCheckSelectable(function(){
  		var auditState = materialApplicationQueryDs.getFieldValue('auditState');
		if(auditState == 1 || auditState == 3){
			return false;
		}else{
			return true;
		}
	});
  	// 编辑申购包数时自动计算申购应付款和数量
  	materialApplicationQueryDs.onFieldChange(function(fieldName, fieldValue){
  		if(fieldName == 'applyPacks'){
	  		var sellPrice = materialApplicationQueryDs.getFieldValue('sellPrice');
	  		var applyPacks = materialApplicationQueryDs.getFieldValue('applyPacks');
	  		var shouldPay = sellPrice*applyPacks;
	  		materialApplicationQueryDs.setFieldValue('shouldPay',shouldPay);
	  		var materialId = materialApplicationQueryDs.getFieldValue('materialId');
	  		var perPackNum = 0; 
	  		for(var i in materialDs._dataList){
	  			var materialObj = materialDs._dataList[i];
	  			if(materialObj.materialId == materialId){
	  				perPackNum = materialObj.perPackNum;
	  				break;
	  			}
	  		}
	  		var applyQuantity = perPackNum*applyPacks;
	  		materialApplicationQueryDs.setFieldValue('applyQuantity',applyQuantity);
  		}
  	});
  	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	// 物料按编码及名称搜索
	window.doGetMaterialFilterField = function(lkds,inputValue){
		var c = inputValue.substring(0,1);
		if(c >= '0' && c <= '9')
			return 'materialCode';
		else return 'materialName';
	}
	
  	Utils.autoPageSize(160);
	// 展示jslet控件效果
  	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
