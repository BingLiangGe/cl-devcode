/**
 * Title: 寄件货款登记确认
 * Author: vincent.deng
 * Date: 2015-05-20
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./sendgoodspayfeeconfirm-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');    
	//取得数据集
	var dsTable = DataSet.dsTable,		
	    dsWayBillTable = DataSet.dsWayBillTable,
	    dsCriteria = DataSet.dsCriteria,
	    dsGoodTable = DataSet.dsGoodTable;
			
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	setDefaultTime();
			
	/**
	 * 事件组
	 */
	var events = {
		//查询
		find : function() {
			 $("#table").showLoading();
			 dsTable.queryUrl('/cl-restapi/collectionfee/findsendgoodspay.do');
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
			etd.setMonth(etd.getMonth()-3);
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
		
		//确认
		confirm : function(){
			//判断是否选择了数据
			if(dsTable.selectedRecords() == null){
				Clui.alert('没有可确认的数据！');
			}else if(dsTable.selectedRecords() == 0){
				Clui.alert('请选择确认数据！');
			}else{			
				 $("#table").showLoading();
				dsTable.submitSelected('/cl-restapi/collectionfee/confirmsendgoodspay.do').done(function(data){		
					 $("#table").hideLoading();
					if(!data) {  
				        return;
				    }
					var saveOk = data.extraInfo.success;
					 if(saveOk=="操作成功"){										 
						 dsTable.queryUrl('/cl-restapi/collectionfee/findsendgoodspay.do');
				    	 dsTable.query(dsCriteria.getRecord()).done(function(data){
				    		 Clui.alert("确认成功！");	
				    	 });
					 }else{
						 Clui.alert('确认失败！');
					 }																								
				     });			
			}
		}	    	
	};
	
//	var eventMap = {
//		"#btnFind click" : events.find,       
//		"#btnCancel click" : events.Cancel, 
//		'#btnconfirm click':events.confirm
//	}
//	
//	//启用事件
//	Utils.fireEvent(eventMap);
	
	
	var actions =  [
	            	{selector: '#btnFind', evt:'click', func:events.find, actionCode: 'sendgoodspayfeeconfirm_query'},
	            	{selector: '#btnCancel', evt:'click', func:events.Cancel, actionCode: 'sendgoodspayfeeconfirm_query'},
	            	{selector: '#btnconfirm', evt:'click', func:events.confirm, actionCode: 'sendgoodspayfeeconfirm_edit'},	            	
	            ];
	BizCommonUtils.createAction('fin_goodspaymentcollect_sendgoodspayfeeconfirm', actions);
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
		etd.setMonth(etd.getMonth()-3);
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
	Utils.autoPageSize(550);
    
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});