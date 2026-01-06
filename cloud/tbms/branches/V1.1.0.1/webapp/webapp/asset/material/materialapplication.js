/**
 * Title: 物料申购
 * Author: vincent.deng
 * Date: 2015-08-06
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./materialapplication-ds'),
		Cache = require("bizcommon").bizcache;//引入缓存包
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	var ENI = require('common').ENI;
	
	// 取得各个数据集
	var dsmaterialapplication = DataSet.dsmaterialapplication,
		dsCriteria = DataSet.dsCriteria,
		dsMaterial = DataSet.dsMaterial,
		dsMaterialCode = DataSet.dsMaterialCode;
		
	//得到当前处理人编号
	var userId = user.userId;
	//得到当前处理网点编号
	var branchCode = user.branchCode;
	
	//默认不能编辑
	dsmaterialapplication.readOnly(true);
									
	//设置默认时间为当天00：00:00；
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsCriteria.setFieldValue('applyTime', etd, 0);
		dsCriteria.setFieldValue('applyTime', eta, 1);		
		
		var skipTextareaChange = false;
		dsCriteria.onFieldChange(function(fieldName, fieldValue){	   	  
	   	   // 判断时间跨度是否超过一个月
	       if(fieldName == "applyTime" && fieldValue != null) {
	    	   window.setTimeout(function(){
	    		   etd = dsCriteria.getFieldValue('applyTime',0).getTime();
	        	   eta = dsCriteria.getFieldValue('applyTime',1).getTime();
	        	   if((eta - etd)/(1000*60*60*24) > 31){
	        		   Clui.show('登记时间查询跨度不能超过一个月！');
	    				return false;
	    			}
	    	   }, 300);
	   	   }
		});
		
		var perpack=0;
		dsmaterialapplication.onFieldChange(function(fieldName, fieldValue){	  
			var materialId = dsmaterialapplication.getFieldValue("materialId");
			for ( var key in dsMaterial.dataList()) {
				if (dsMaterial.dataList()[key].materialId == materialId) {
					perpack = dsMaterial.dataList()[key].perPack;
				}
			 }
			
			if(fieldName == "materialId" && fieldValue != null) {
				dsmaterialapplication.setFieldValue("materialName",fieldValue)
			}       
			   
			if (fieldName == "applyPacks" && fieldValue != null) {
				var count = parseInt(fieldValue);
				dsmaterialapplication.setFieldValue('applyQuantity', count * perpack);
			}
	    });
		
	/**
	 * 事件组
	 */
	var events = {
		search : function() {
			dsmaterialapplication.queryUrl('/cl-restapi/material/find.do');
			var doneEvent = dsmaterialapplication.query(dsCriteria.getRecord())
			if(doneEvent){
				doneEvent.done(function(result){
					if(result.main.length==0){	//说明没有查询到数据，给出提示信息
						Clui.show('无查询记录，请重新输入查询条件','warning');
					}else{
						result.main;
					}
				});
			}
			dsmaterialapplication.readOnly(true);
		},
		
		criteriaCancel : function() {
			dsCriteria.dataList(null);
			//设置默认时间为当天00：00:00；
			var etd = new Date();
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			//设置默认时间为当天23：59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('applyTime', etd, 0);
			dsCriteria.setFieldValue('applyTime', eta, 1);		
		},
		
		insert : function(){
			//dsmaterialapplication.insertRecord();
			dsmaterialapplication.appendRecord();
			dsmaterialapplication.readOnly(false);
			dsmaterialapplication.getField("materialId").readOnly(false);
		},				
		
		save : function(){
			var materialId = dsmaterialapplication.getFieldValue("materialId");
			dsMaterialCode = DataSet.dsMaterialCode;
			//检验该物料是否停用
			for(var key in dsMaterialCode.dataList()){
				var tempId = dsMaterialCode.dataList()[key].materialId;
				var state = dsMaterialCode.dataList()[key].state;
				if( materialId == tempId && state == 0){
					Clui.alert('该物料已停用！',null,'warning');
					return;
				}
			}
			dsmaterialapplication.submitUrl('/cl-restapi/material/save.do');
			dsmaterialapplication.submit().done(function(data){
				if(data){
					var saveOk = data.extraInfo.success;
					 if(saveOk=="操作成功"){
						 Clui.alert("操作成功！");
						 dsmaterialapplication.queryUrl('/cl-restapi/material/find.do');
						 dsmaterialapplication.query(dsCriteria.getRecord());
						 dsmaterialapplication.readOnly(true);
					 }else{
						 Clui.alert('操作失败！');
					 }	
				}
			});
		},
		
		deleteapplication : function(){
			if(!validateState()){
				return;
			}
			Clui.confirm('您确认删除吗?',function(){
				dsmaterialapplication.deleteRecord();
			});
		},

		edit : function(){
			if(!validateState()){
				return;
			}
			dsmaterialapplication.readOnly(false);
			dsmaterialapplication.getField("materialId").readOnly(true);
		},
		
		exportApplication : function(){
			var fileName = '物料申购.xlsx';
			var data = dsmaterialapplication.exportCsv(true, true);
			ENI.exports(data, fileName);
		}
	};
	
	function validateState(){
		var auditState = dsmaterialapplication.getFieldValue("auditState");
		var cancelState = dsmaterialapplication.getFieldValue("cancelState");
		if(auditState){
			Clui.alert("该记录已审核，不能进行修改或删除操作！",null,"warning");
			return false;
		}else if(cancelState){
			Clui.alert("该记录已作废，不能进行修改或删除操作！",null,"warning");
			return false;
		}
		return true;
	}
	
	//根据处理状态变色  
  	window.doDisposeState = function(otr, dataset) {
		var auditState = dataset.getFieldValue('auditState');
		var cancelState = dataset.getFieldValue('cancelState');
		
		var jqTr = $(otr);
		if(auditState){
			jqTr.addClass("pro-blue");
			jqTr.removeClass("pro-red");
			jqTr.removeClass("pro-white");
		}else{
			jqTr.removeClass("pro-blue");
		}
		if(cancelState){
			jqTr.addClass("pro-red");
			jqTr.removeClass("pro-blue");
			jqTr.removeClass("pro-white");
		}else{
			jqTr.removeClass("pro-red");
		}
    }
	
	//点击事件
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.search, actionCode: 'query'},
	            	{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
	            	{selector: '#btnNew', evt:'click', func:events.insert, actionCode: 'edit'},
	            	{selector: '#btnEdit', evt:'click', func:events.edit, actionCode: 'edit'},
	            	{selector: '#btnDel', evt:'click', func:events.deleteapplication, actionCode: 'edit'},	
	            	{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'edit'},
	            	{selector: '#btnExport', evt:'click', func:events.exportApplication, actionCode: 'query'},
	            ];

	BizCommonUtils.createAction('ma_materialapplication', actions);
	
  	Utils.autoPageSize(320);

	// 展示jslet控件效果
  	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
