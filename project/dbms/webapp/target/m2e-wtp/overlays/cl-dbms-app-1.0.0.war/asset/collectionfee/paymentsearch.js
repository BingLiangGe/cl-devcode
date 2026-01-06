/**
 * Title: Delivery
 * Author: Jerry.Chen
 * Date: 2015-05-21
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Utils = require("common").utils,
	Clui = require("clui"),
	DataSet = require("./paymentsearch-ds");
	
	var queryCriteria = DataSet.queryCriteria;
	queryCriteria.insertRecord();
	setEtdTime();	
	
	var dstotalTable = DataSet.dstotalTable,
	    dsTable = DataSet.dsTable;
	
	
	
	dstotalTable.queryUrl('/cl-restapi/goodspaymentaccount/findallpayment.do');

	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '详细信息',
		contentId : 'backBillDetail',
		width : "90%",
		height : 400,
		buttons:[]
	});

	DataSet.showDetailPage = function(data) {
		DataSet.dsTable.queryUrl("/cl-restapi/goodspaymentaccount/findpaymentbyno.do");
		DataSet.dsTable.query({"orderNos":data}).done(function(data){
			dialog.show();
		});
	};
	
	var events = {
						
			doQuery:function() {				
				dstotalTable.query(queryCriteria.getRecord()).done(function(result){					
				});
			},
			
			doCriteriaClear:function(){
				queryCriteria.cancel();
				queryCriteria.insertRecord();
				setEtdTime();
			},
	};
	
	
	function setEtdTime() {
		var datestart = new Date();		
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		var dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		queryCriteria.getField('etd').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		queryCriteria.setFieldValue('etd', datestart, 0);
		queryCriteria.setFieldValue('etd', dateend, 1);
	}
	
	window.filterCustomer = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	
	window.filterBranch = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
		
	var actions =  [
	            	{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: ''},
	            	{selector: '#btnClear', evt:'click', func:events.doCriteriaClear, actionCode: ''},	                        	
	            ];

	Utils.createAction('fin_goodspaymentaccount_goodspaymentreceive', actions);
	
	Utils.autoPageSize(180);
	
	jslet.ui.install(null,parent.globalModule.pageDone);
	
	
});
