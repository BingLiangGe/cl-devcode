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
	var BizCommonUtils = require("bizcommon").bizutils;
	
	var queryCriteria = DataSet.queryCriteria;
	var branchDs = DataSet.branchDs;
	queryCriteria.insertRecord();
	var menuId = Utils.request('menuId');
	
	setEtdTime();	
	//queryCriteria.setFieldValue("dispatchBranch",user.branchCode);
	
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
			if(obj.allAmount){
				allgoodsPay += obj.allAmount;
			}
			if(obj.cashAmount){
				cashgoodsPay += obj.cashAmount;
			}
			
			if(obj.posAmount){
				posgoodsPay += obj.posAmount;
			}
		});
		sumDs.setFieldValue('goodsPaymentSum',allgoodsPay.toFixed(2));
		sumDs.setFieldValue('payAmountCash',cashgoodsPay.toFixed(2));
		sumDs.setFieldValue('payAmountPos',posgoodsPay.toFixed(2));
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
				$('body').showLoading();
				dstotalTable.submitSelected('/cl-restapi/goodspaymentaccount/updatereceive.do').done(function(model) {
					if(!model) { 
				        return;
				    }
					events.doQuery();
					sumDs.dataList(null);
					Clui.alert(model.extraInfo.success);
					$('body').hideLoading();
				}).fail(function(data){
					$('body').hideLoading();
				});
			},
			
			doQuery:function() {
				$('body').showLoading();
				dstotalTable.query(queryCriteria.getRecord()).done(function(result){
					$('body').hideLoading();
				}).fail(function(data){
					$('body').hideLoading();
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

	BizCommonUtils.createAction('d_fin_goodspaymentaccount_cr', actions);
	
	Utils.autoPageSize(200);
	
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});
