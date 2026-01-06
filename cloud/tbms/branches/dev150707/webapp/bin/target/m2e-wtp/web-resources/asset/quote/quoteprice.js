/**
 * Title: 报价模块 Author: jerry.chen Date: 2015-04-02
 */

define(function(require) {

	var $ = require('$'), 
	jslet = require('jslet-ui'),
	Utils = require('common').utils,
	Clui = require('clui'),
	DataSet = require('./quoteprice-ds'),
	BizCache = require('bizcommon').bizcache;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var type =decodeURIComponent(Utils.request('type'));
	
	var mainCommandCellRender = {
		createCell: function (otd, colCfg) {
		var oDiv = document.createElement("div");
		var a = document.createElement("a");
		a.innerHTML = '删除';
		a.href = 'javascript:void(0);';
	    a.onclick=function(){
	    	setTimeout(function(){
	    		var quoteId = DataSet.quotePriceDs.getFieldValue('quoteId');
	    		var confirmStr = quoteId==null || quoteId == '' ? "该报价尚未保存，确认是否删除？": "请确认是否删除？";
	    		Clui.confirm(confirmStr,function() {
	    			DataSet.quotePriceDs.deleteRecord();
	    			if(quoteId != null && quoteId !='' && quoteId > 0){
	    				DataSet.quotePriceDs.submitUrl('/cl-restapi/quoteprice/delete.do');
		        		DataSet.quotePriceDs.submit({quoteId:quoteId}).done(function(model){
		        			   if(!model) { 
		        			        return;
		        			    }
		        			DataSet.quotePriceDs.query({quoteType:1});
		        			Clui.show(model.extraInfo.success);
		        		});
	    			}
	    		});
	    	}, 1);
	    }
	    oDiv.style.textAlign = 'center';
	    $(oDiv).addClass('tbl-cell-event')
	    otd.appendChild(oDiv);
	    oDiv.appendChild(a);
	}};
	
	var commandCellRender = {createCell: function (otd, colCfg) {
		var oDiv = document.createElement("div");
		var a = document.createElement("a");
		a.innerHTML = '删除';
		a.href = 'javascript:void(0);';
        a.onclick=function(){
        	setTimeout(function(){
        		var detailId = DataSet.quoteDetailDs.getFieldValue('detailId');
        		var confirmStr = detailId==null || detailId == '' ? "该报价计算公式尚未保存，确认是否删除？": "请确认是否删除？";
        		Clui.confirm(confirmStr, function(){
        			DataSet.quoteDetailDs.deleteRecord();
        			if(detailId != null && detailId !='' && detailId > 0){
        				DataSet.quoteDetailDs.submitUrl('/cl-restapi/quoteprice/deletedetail.do');
                		DataSet.quoteDetailDs.submit({detailId:detailId}).done(function(model){
                			   if(!model) { 
                			        return;
                			    }
                			Clui.show(model.extraInfo.success);
                		});
        			}
        		});
        	}, 1);
        }
        oDiv.style.textAlign = 'center';
        $(oDiv).addClass('tbl-cell-event')
        otd.appendChild(oDiv);
        oDiv.appendChild(a);
	}};
	
	if(type == "query"){
		quotePriceCfg = { type: "DBTable", dataset: "quotePriceDs",  hasSeqCol: false, onlySpecifiedCol: true, rowHeight:28,
	            columns:[
			              { field: "quoteName"},{ field: "branchCode"},{ field: "goodsTypeId"},{ field: "calFeeMode"},
			              { field: "getValueMode"},{ field: "transportTypeId"},{ field: "shippingMethodId"},{ field: "pickupMethodId"},
			              { field: "customerGroup"},{ field: "minimumCharge"},{ field: "isPaymentCollect"},{ field: "isBackBill"},
			              { field: "startTime"},{ field: "endTime"},{ field: "destinationRegion"},
		           ]
	    };
		quoteDetailCfg = { type: "DBTable", dataset: "quoteDetailDs",  hasSeqCol: false, onlySpecifiedCol: false, rowHeight:28,
	            columns: []
	    };
	}else{
		quotePriceCfg = { type: "DBTable", dataset: "quotePriceDs",  hasSeqCol: false, onlySpecifiedCol: true, rowHeight:28,
	            columns:[
		                  {cellRender: mainCommandCellRender,width:100,label:'操作'},
			              { field: "quoteName"},{ field: "branchCode"},{ field: "goodsTypeId"},{ field: "calFeeMode"},
			              { field: "getValueMode"},{ field: "transportTypeId"},{ field: "shippingMethodId"},{ field: "pickupMethodId"},
			              { field: "customerGroup"},{ field: "minimumCharge"},{ field: "isPaymentCollect"},{ field: "isBackBill"},
			              { field: "startTime"},{ field: "endTime"},{ field: "destinationRegion"},
		           ]
	    };
		quoteDetailCfg = { type: "DBTable", dataset: "quoteDetailDs",  hasSeqCol: false, onlySpecifiedCol: false, rowHeight:28,
	            columns: [{cellRender: commandCellRender,width:100,label:'操作',displayWidth: 5}]
	    };
	}
	
	// 设置默认时间为当天00：00:00；
	datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	// 设置默认时间为当天23:59:59；
	dateend = new Date();
	dateend.setFullYear(dateend.getFullYear()+1);  
	dateend.setHours(0);
	dateend.setMinutes(0);
	dateend.setSeconds(0);

	var quotePriceDs;
	var quoteDetailDs;
	var destinationRegionDs;
	var customerGroupDs;
	
	//编辑保存后定位修改的数据
	var quoteNameQuery;
	
	// 同步区，等待基础资料加载完才执行
	DataSet.synchronizer.done(function(){
		
	// 报价基本资料
	quotePriceDs = DataSet.quotePriceDs;
	quotePriceDs.recordClass('com.chenlai.cloud.tms.quote.quoteprice.QuotePrice');
	quotePriceDs.queryUrl('/cl-restapi/quoteprice/findquoteprice.do');
	quotePriceDs.readOnly(true);
	
	if(window.parent && window.parent.getCurrentQuoteId) {
		quotePriceDs.queryUrl('/cl-restapi/quoteprice/findbyid.do');
		var quoteId = window.parent.getCurrentQuoteId();
		quotePriceDs.query({quoteId:quoteId});
	}else{
		quotePriceDs.query({quoteType:1}).done(function(model){
			if(model.main.length==0){
				$("#btnQuoteEdit").attr('disabled',true);
				$("#btnQuoteCopy").attr('disabled',true);
			}else{
				$("#btnQuoteEdit").removeAttr('disabled');
				$("#btnQuoteCopy").removeAttr('disabled');
			}
		});
	}

	quoteDetailDs = DataSet.quoteDetailDs;
	quoteDetailDs.recordClass('com.chenlai.cloud.tms.quote.quoteprice.QuotePriceDetail');
	quoteDetailDs.queryUrl('/cl-restapi/quoteprice/findquotepricedetail.do');
	quoteDetailDs.readOnly(true);

	destinationRegionDs = DataSet.destinationRegionDs;
	customerGroupDs = DataSet.customerGroupDs;
	
	$('.editBtns').attr('disabled','true');
	
	// 表格行选中事件
	var funcAfterRowSelect = jslet.debounce(doRowAfterSelect, 500);

	quotePriceDs.datasetListener(function(eventType, dataset) {
		if (eventType == jslet.data.DatasetEvent.AFTERSCROLL) {
			funcAfterRowSelect.call();
		}
	});
	
	function doRowAfterSelect() {
		var quoteId = quotePriceDs.getFieldValue('quoteId');
		quoteNameQuery = quotePriceDs.getFieldValue('quoteName');
		console.log('quoteName:'+quoteNameQuery);
		if (quoteId != null && quoteId != 0 && quoteId != undefined) {
			quoteDetailDs.query({quoteId : quoteId});
			quotePriceDs.readOnly(true);
			quoteDetailDs.readOnly(true);
			$('.editBtns').attr('disabled','true');
		}
	}
	
	quotePriceDs.onFieldChange(function(fieldName, fieldValue) {
		// 选择目的区域，带出目的地
		if (fieldName == 'region') {
			var destination = destinationRegionDs.getFieldValue('destination');
			quotePriceDs.setFieldValue('destinationRegion', destination);
		}
		// 选择客户组，带出客户
		if (fieldName == 'customer') {
			var customers = customerGroupDs.getFieldValue('customer');
			quotePriceDs.setFieldValue('customerGroup', customers);
		}
	});
	
});

	// 试算弹出框
	var calcDialog = Clui.createDialog({
		title: '试算',
		contentId: 'calcDialog',
		width: '93%',
        height: 470,
        buttons:[]
	});

	var events = {

		quoteSave : function() {
			if(quotePriceDs.getFieldValue("startTime") >= quotePriceDs.getFieldValue("endTime")){
				Clui.show("启用时间必须小于失效时间");
				return;
			}
			if(quoteDetailDs.confirm()){
				quotePriceDs.submitUrl('/cl-restapi/quoteprice/save.do');
				quotePriceDs.setFieldValue('quoteName',quotePriceDs.getFieldValue('quoteName'));
				quotePriceDs.getRecord().details = quoteDetailDs.dataList();
				$('body').showLoading();
				quotePriceDs.submit({quoteType:1}).done(function(model) {
					$('body').hideLoading();
					if(!model){
						return;
					}
					quotePriceDs.query({quoteType:1}).done(function(){
						quotePriceDs.find('[quoteName] == "'+ quoteNameQuery +'"');
					});
					quotePriceDs.readOnly(true);
					quoteDetailDs.readOnly(true);
					Clui.show(model.extraInfo.success);
					
					// 刷新缓存
					BizCache.deleteDB('cl-tms-cache-' + user.tenantId, function(result) {
						BizCache.refresh(true, false);
					});
				}).fail(function(){
					$('body').hideLoading();
				});
			}
		},
		
		quoteEdit : function() {
			quotePriceDs.readOnly(false);
			$('.editBtns').removeAttr('disabled');
			quotePriceDs.focusEditControl('quoteName');
		},

		quoteCancel : function() {
			quotePriceDs.cancel();
			//quotePriceDs.insertRecord();
			quotePriceDs.setFieldValue('branchCode', user.branchCode);
			quotePriceDs.setFieldValue('startTime', datestart);
			quotePriceDs.setFieldValue('endTime', dateend);
		},

		quoteAdd : function() {
			quotePriceDs.appendRecord();
			quotePriceDs.setFieldValue('startTime', datestart);
			quotePriceDs.setFieldValue('endTime', dateend);
			quotePriceDs.setFieldValue('branchCode', user.branchCode);
			quotePriceDs.readOnly(false);
			quoteDetailDs.readOnly(false);
			quoteDetailDs.dataList(null);
			$('.editBtns').removeAttr('disabled');
			quotePriceDs.focusEditControl('quoteName');
		},

		quoteCopy : function() {
			var srcRec = quotePriceDs.getRecord();
			quotePriceDs.appendRecord();
			srcRec.quoteName = srcRec.quoteName + '_副本';
			srcRec.quoteId = null;
			quotePriceDs.cloneRecord(srcRec, quotePriceDs.getRecord());
			quotePriceDs.confirm();
			quotePriceDs.readOnly(false);
			quoteDetailDs.readOnly(false);
			quoteDetailDs.dataList(null);
			$('.editBtns').removeAttr('disabled');
			quotePriceDs.focusEditControl('quoteName');
		},

		ExpEdit : function() {
			quoteDetailDs.readOnly(false);
			$('.editBtns').removeAttr('disabled');
		},

		ExpCancel : function() {
			quoteDetailDs.cancel();
//			quoteDetailDs.insertRecord();
		},

		ExpAdd : function() {
			quoteDetailDs.appendRecord();
			quoteDetailDs.readOnly(false);
			$('.editBtns').removeAttr('disabled');
			
			quoteDetailDs.focusEditControl('rowNo');
		},

		appendLessThan : function() {
			jslet('#paraRange').inputText('<');
		},
		
		appendLessEq : function() {
			jslet('#paraRange').inputText('<=');
		},
		
		appendPlus : function() {
			jslet('#calFormula').inputText('+');
		},
		
		appendMinus : function() {
			jslet('#calFormula').inputText('-');
		},
		
		appendMul : function() {
			jslet('#calFormula').inputText('*');
		},
		
		appendDiv : function() {
			jslet('#calFormula').inputText('/');
		},
		
		appendLeftBra : function() {
			jslet('#calFormula').inputText('(');
		},
		
		appendRightBra : function() {
			jslet('#calFormula').inputText(')');
		},
		
		calc : function(){
			calcDialog.show();
			$("#calcFrame").attr('src','trycalculation.html');
		}
	};
	
	window.getCurrentQuotePrice = function() {
		return quotePriceDs.getRecord();
	}


	var actions =  [
		{selector: '#btnQuoteEdit', evt:'click', func:events.quoteEdit, actionCode: 'customer_edit'},
		{selector: '#btnQuoteCancel', evt:'click', func:events.quoteCancel, actionCode: 'customer_edit'},
		{selector: '#btnQuoteAdd', evt:'click', func:events.quoteAdd, actionCode: 'customer_edit'},
		{selector: '#btnQuoteCopy', evt:'click', func:events.quoteCopy, actionCode: 'customer_edit'},
		{selector: '#btnQuoteSave', evt:'click', func:events.quoteSave, actionCode: 'customer_edit'},
		
		{selector: '#btnExpEdit', evt:'click', func:events.ExpEdit, actionCode: 'customer_edit'},
		{selector: '#btnExpCancel', evt:'click', func:events.ExpCancel, actionCode: 'customer_edit'},
		{selector: '#btnExpAdd', evt:'click', func:events.ExpAdd, actionCode: 'customer_edit'},
		{selector: '#btnExpCalc', evt:'click', func:events.calc, actionCode: 'customer_edit'},
		{selector: '#btnExpSave', evt:'click', func:events.quoteSave, actionCode: 'customer_edit'},
		
		{selector: '#btnAppendLessThan', evt:'click', func:events.appendLessThan, actionCode: ''},
		{selector: '#btnAppendLessEq', evt:'click', func:events.appendLessEq, actionCode: ''},
		{selector: '#btnAppendPlus', evt:'click', func:events.appendPlus, actionCode: ''},
		{selector: '#btnAppendMinus', evt:'click', func:events.appendMinus, actionCode: ''},
		{selector: '#btnAppendMul', evt:'click', func:events.appendMul, actionCode: ''},
		{selector: '#btnAppendDiv', evt:'click', func:events.appendDiv, actionCode: ''},
		{selector: '#btnAppendLeftBra', evt:'click', func:events.appendLeftBra, actionCode: ''},
		{selector: '#btnAppendRightBra', evt:'click', func:events.appendRightBra, actionCode: ''},
	];
	
	BizCommonUtils.createAction('fin_quoteprice', actions).done(function(){
		if(window.parent && window.parent.getCurrentQuoteId) {
			quotePriceCfg.columns.splice(0, 1);
			quoteDetailCfg.columns.splice(0, 1);
			$('.btn-default').hide();
		}
	});
	
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});