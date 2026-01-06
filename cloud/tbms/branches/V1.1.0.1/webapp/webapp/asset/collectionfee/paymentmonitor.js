/**
 * Title: 货款监控
 * Author: vincent.deng
 * Date: 2015-05-27
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./paymentmonitor-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	    
	//取得数据集
	var dsTable = DataSet.dsTable,		
	    dsCriteria = DataSet.dsCriteria;
	 
			
	// 查询条件
	dsCriteria.insertRecord();
	
	dsCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	setDefaultTime();
		
	dsCriteria.onFieldChange(function(fieldName, fieldValue){
		if(fieldName=="senderBranch" && fieldValue != null){
			var branchCode = fieldValue;
			Cache.queryData("pub_customer").done(
					function(data){
						if(data){		
				    		DataSet.customerDs.dataList(data);  				    		
				    		DataSet.customerDs.filter('([branchCode]=="' + branchCode + '")');								
							DataSet.customerDs.filtered(true);
				    	}
					});
		}
	});	 
	
	/**
	 * 事件组
	 */
	var events = {
		//查询
		Search : function() {
			 var receiverBranch = dsCriteria.getFieldValue("receiverBranch");
			 var senderBranch = dsCriteria.getFieldValue("senderBranch");
			 if(receiverBranch==null && senderBranch == null){
				 var innerCode = user.innerCode;
				 dsCriteria.setFieldValue('innerCode', innerCode);				 
			 }
			 $("#table").showLoading();
			 dsTable.queryUrl('/cl-restapi/collectionfee/findpaymentmonitorInfo.do');
	    	 dsTable.query(dsCriteria.getRecord()).done(function(data){	  
	    		 $("#table").hideLoading();
	    	 });	    			
		},
		//清空
		Cancel : function() {
			dsCriteria.dataList(null);
			dsTable.dataList(null);
			//设置默认时间为当天00:00:00；
			var etd = new Date();			
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			dsCriteria.setFieldValue('createTime', etd, 0);
			//设置默认时间为当天23:59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('createTime', eta, 1);			
		},			  	
	};
	
//	var eventMap = {
//		"#btnSearch click" : events.Search,       
//		"#btnCancle click" : events.Cancel, 
//		'#btnSave click':events.save,
//	}
//	
//	//启用事件
//	Utils.fireEvent(eventMap);
	
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.Search, actionCode: 'paymentmonitor_query'},
	            	{selector: '#btnCancle', evt:'click', func:events.Cancel, actionCode: 'paymentmonitor_query'},	            	            	
	            ];

	BizCommonUtils.createAction('fin_goodspaymentaccount_paymentmonitor', actions);
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	// 目的地按编码及名称搜索
	window.doGetDestinationFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};
	function setDefaultTime(){
		//设置默认时间为当天00：00:00；
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		dsCriteria.setFieldValue('createTime', etd, 0);
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsCriteria.setFieldValue('createTime', eta, 1);
	}	
	 //适应全屏
	Utils.autoPageSize(145);
    
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});