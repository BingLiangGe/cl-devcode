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
	DataSet = require("./goodspaymentreceive-ds");
	
	var queryCriteria = DataSet.queryCriteria;
	var branchDs = DataSet.branchDs;
	queryCriteria.insertRecord();
		
	setEtdTime();	
	queryCriteria.setFieldValue("dispatchBranch",sessionStorage.branchCode);
	
	var dstotalTable = DataSet.dstotalTable,
	    dsTable = DataSet.dsTable;
			
	dstotalTable.queryUrl('/cl-restapi/goodspaymentaccount/findcenterpayment.do');
	
	var sumDs = DataSet.sumDs;
	
	dstotalTable.datasetListener(doSelectSum);

	// 选择后调用的函数
	function doSelectSum(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {
			sum();
		}
	}
			
	/**
	 * 计算选择合计项
	 */
	function sum(){
		var selectData = dstotalTable.selectedRecords();
		var allgoodsPay = 0,cashgoodsPay = 0,posgoodsPay=0;
		$.each(selectData, function(key, obj) {
			allgoodsPay += obj.allAmount;
			cashgoodsPay += obj.cashAmount;
			posgoodsPay += obj.posAmount;
		});
				
		sumDs.setFieldValue('goodsPaymentSum',allgoodsPay);
		sumDs.setFieldValue('payAmountCash',cashgoodsPay);
		sumDs.setFieldValue('payAmountPos',posgoodsPay);
	}
	
	
	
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
			
			doSave:function(){				
				var selectData = dstotalTable.selectedRecords();
				if(selectData == null ||  selectData.length == 0) {
					Clui.show('无数据可提交，请先选择数据');
					return;
				}				 
				dstotalTable.submitSelected('/cl-restapi/goodspaymentaccount/updatereceive.do').done(function(model) {
					if(!model) { 
				        return;
				    }
					events.doQuery();
					sumDs.dataList(null);
					Clui.alert(model.extraInfo.success);
				});
			},
			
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
	            	{selector: '#btnSave', evt:'click', func:events.doSave, actionCode: ''},	            	
	            ];

	Utils.createAction('fin_goodspaymentaccount_goodspaymentreceive', actions);
	
	Utils.autoPageSize(180);
	
	jslet.ui.install(null,parent.globalModule.pageDone);
	
	
});
