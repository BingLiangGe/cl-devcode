/**
 * Title: 物料申购审核
 * Author: wolf.lang
 * Date: 2015-08-10
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./materialapplicationaudit-ds'),
		Cache = require("bizcommon").bizcache;//引入缓存包
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	var ENI = require('common').ENI;
	
	// 取得各个数据集
	var dsMaterialApplication = DataSet.dsMaterialApplication,
		dsCriteria = DataSet.dsCriteria,
		dsMaterial = DataSet.dsMaterial;

		dsMaterialApplication.queryUrl("/cl-restapi/material/applicationaudit/query.do");
		
	//得到当前处理人编号
	var userId = user.userId;
	//得到当前处理网点编号
	var branchCode = user.branchCode;
									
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
		
	/**
	 * 事件组
	 */
	var events = {
		queryForm : function() {
			dsMaterialApplication.query(dsCriteria.getRecord()).done(function(result){
				if(result.main.length==0){	//说明没有查询到数据，给出提示信息
					Clui.show('无查询记录，请重新输入查询条件','warning');
				}
			});
		},
		
		criteriaCancel : function() {
			dsCriteria.cancel();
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
		
		sumbitAudit : function(){
			if(dsMaterialApplication.selected()){
				dsMaterialApplication.submitSelected("/cl-restapi/material/applicationaudit/save.do",null,{"optType":1}).done(function(){
					Clui.alert("审核成功","","success");
					dsMaterialApplication.query(dsCriteria.getRecord());
				});
			}else{
				Clui.alert("请至少勾选一条记录，再进行审核操作","","warrning");
			}
			
		},

		sumbitAbolish : function(){
			if(dsMaterialApplication.selected()){
				dsMaterialApplication.submitSelected("/cl-restapi/material/applicationaudit/save.do",null,{"optType":2}).done(function(){
					Clui.alert("作废成功","","success");
					dsMaterialApplication.query(dsCriteria.getRecord());
				});
			}else{
				Clui.alert("请至少勾选一条记录，再进行作废操作","","warrning");
			}
		},
		
		//物料申购审核信息导出
		exports: function(){
		    var fileName = '物料申购审核信息.xlsx', data = dsMaterialApplication.exportCsv(true, true);
		    ENI.exports(data, fileName);
		}
	};
	
	//点击事件
	var actions =  [
    	{selector: '#btnSearch', evt:'click', func:events.queryForm, actionCode: 'query'},
    	{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
    	{selector: '#btnAudit', evt:'click', func:events.sumbitAudit, actionCode: 'edit'},
    	{selector: '#btnAbolish', evt:'click', func:events.sumbitAbolish, actionCode: 'edit'},	
    	{selector: '#btnExport', evt:'click', func:events.exports, actionCode: 'edit'}
    ];

	BizCommonUtils.createAction('ma_materialapplication_audit', actions);
	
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
  	
  	//已经审核或者作废的申购单，不能被选中
  	dsMaterialApplication.onCheckSelectable(function(){
  		var auditState = dsMaterialApplication.getFieldValue('auditState');
		var cancelState = dsMaterialApplication.getFieldValue('cancelState');
		if(auditState || cancelState){
			return false;
		}else{
			return true;
		}
	});
  	
  	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
  	
  	Utils.autoPageSize(245);

	// 展示jslet控件效果
  	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
