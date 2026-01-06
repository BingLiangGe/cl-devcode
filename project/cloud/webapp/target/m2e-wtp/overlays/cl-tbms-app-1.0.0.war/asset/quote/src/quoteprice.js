/**
 * Title: 报价模块 Author: jerry.chen Date: 2015-04-02
 */

define(function(require) {

	var $ = require('$'), jslet = require('jslet-ui'), Utils = require('utils'), Clui = require('clui'), DataSet = require('./quoteprice-ds');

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
		quotePriceDs.query({quoteType:1});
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
			quotePriceDs.submitUrl('/cl-restapi/quoteprice/save.do');
			quotePriceDs.setFieldValue('quoteName',quotePriceDs.getFieldValue('quoteName'));
			quotePriceDs.getRecord().details = quoteDetailDs.dataList();
			quotePriceDs.submit({quoteType:1}).done(function(model) {
				quotePriceDs.query({quoteType:1});
				quotePriceDs.readOnly(true);
				quoteDetailDs.readOnly(true);
				Clui.show(model.extraInfo.success);
			});
		},
		
		quoteEdit : function() {
			quotePriceDs.readOnly(false);
			$('.editBtns').removeAttr('disabled');
			quotePriceDs.focusEditControl('quoteName');
		},

		quoteCancel : function() {
			quotePriceDs.cancel();
		},

		quoteAdd : function() {
			quotePriceDs.appendRecord();
			quotePriceDs.setFieldValue('startTime', datestart);
			quotePriceDs.setFieldValue('endTime', dateend);
			quotePriceDs.setFieldValue('branchCode', sessionStorage.getItem('branchCode'));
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
		},

		ExpAdd : function() {
			quoteDetailDs.appendRecord();
			quoteDetailDs.readOnly(false);
			$('.editBtns').removeAttr('disabled');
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

	// 点击事件
	var eventMap = {
		'#btnQuoteEdit click' : events.quoteEdit,
		'#btnQuoteCancel click' : events.quoteCancel,
		'#btnQuoteAdd click' : events.quoteAdd,
		'#btnQuoteCopy click' : events.quoteCopy,

		'#btnExpEdit click' : events.ExpEdit,
		'#btnExpCancel click' : events.ExpCancel,
		'#btnExpAdd click' : events.ExpAdd,
		'#btnQuoteSave click' : events.quoteSave,

		'#btnAppendLessThan click' : events.appendLessThan,
		'#btnAppendLessEq click' : events.appendLessEq,
		'#btnAppendPlus click' : events.appendPlus,
		'#btnAppendMinus click' : events.appendMinus,
		
		'#btnAppendMul click' : events.appendMul,
		'#btnAppendDiv click' : events.appendDiv,
		'#btnAppendLeftBra click' : events.appendLeftBra,
		'#btnAppendRightBra click' : events.appendRightBra,
		
		     
		'#btnExpCalc click' : events.calc,
		'#btnExpSave click' : events.quoteSave,
	};

	// 启用事件
	Utils.fireEvent(eventMap);

	jslet.ui.install(null, top.parent.globalModule.pageDone);
	
});