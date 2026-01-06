/*
 * Title: 签收件
 * Author: infi.wang
 * Date: 2015-08-14
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		Highcharts = require('highcharts'),
		Cache = require("common").bizcache,
		Moment = require('moment'),
		DataSet = require('./signbillquery-ds'),
		Filesystem = require('common').filesystem;
	//创建Tab页
	Clui.createTabPanel();
	
	var	dsSignExplanation = DataSet.dsSignExplanation,
		dsSignBill = DataSet.dsSignBill,
		dsCriteria = DataSet.dsCriteria,
		dsBranch = DataSet.dsBranch,
		dsCustomer = DataSet.dsCustomer;

	
	// 库位平面图头部的货物信息
	dsSignBill.queryUrl('/cl-restapi/signbill/find.do');
	var deleteUrl = "/cl-restapi/signbill/delete.do";
	
	//用户数据，用作过滤条件
	var tenantId = sessionStorage.getItem('tenantId');
	var branchCode = sessionStorage.getItem('branchCode');
	// 查询字段设置
	dsCriteria.getField('createDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsCriteria.insertRecord();
	dsCriteria.autoShowError(false);
	setDefaultValue();
	
	//事件组
	var events = {
		query: function(){
			var orderNo = dsCriteria.getFieldValue('orderNo');
			//1. 如果编号不为空，就只按编号查询
			if(!$.isEmptyObject(orderNo) && !$.isEmptyObject(orderNo.trim())){
				dsSignBill.query({orderNo: dsCriteria.getFieldValue('orderNo')});
			//2. 如果编号为空，就按其它条件查询，时间必须要填写
			}else if(dsCriteria.confirm()) {
				var timeStart = dsCriteria.getFieldValue('createDate',0).getTime();
				var timeEnd = dsCriteria.getFieldValue('createDate',1).getTime();
				if((timeEnd - timeStart)/(1000*60*60*24) > 31){
					Clui.show('订单时间查询跨度不能超过一个月！');
					return false;
				}else{
					var rowCriteria = dsCriteria.getRecord();
					dsSignBill.query({createDate: rowCriteria.createDate, customerId: rowCriteria.customerId, 
						siteCode: rowCriteria.siteCode, signExplanationId: rowCriteria.signExplanationId});
				}
			}else {
				var timeStart = dsCriteria.getFieldValue('createDate',0).getTime();
				var timeEnd = dsCriteria.getFieldValue('createDate',1).getTime();
				if(timeEnd < timeStart){
					Clui.show('查询的开始时间不能大于结束时间');
					return false;
				}
			}
		},
		cancel: function(){
			dsCriteria.deleteRecord();
			dsCriteria.insertRecord();
			setDefaultValue();
		},
		exportExcel: function(){
		    var fileName = '签收导入模板.csv', data = dsSignBill.exportCsv(true, true);
			Utils.exportsGbkCSV(data, fileName);
		},
	};
	var actions =  [
	    {selector: '#btnQuery', evt:'click', func:events.query, actionCode: 'query'},
	    {selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'query'},
	    {selector: '#btnExportExcel', evt:'click', func:events.exportExcel, actionCode: 'deit'},
	];
	Utils.createAction("d_scan_signbillquery", actions);
	
	 
	/**
	 * 设置默认值
	 */
	function setDefaultValue(){
		//设置默认时间为当天00：00:00；
		var orderDateStart = new Date();
		orderDateStart.setHours(0);
		orderDateStart.setMinutes(0);
		orderDateStart.setSeconds(0);
		dsCriteria.setFieldValue('createDate', orderDateStart, 0);
		//设置默认时间为当天23：59:59；
		var orderDateEnd = new Date();
		orderDateEnd.setHours(23);
		orderDateEnd.setMinutes(59);
		orderDateEnd.setSeconds(59);
		dsCriteria.setFieldValue('createDate', orderDateEnd, 1);
	}
	/**
	 * 删除签收数据
	 */
	window.deleteSignBillAction = function() {
		window.setTimeout(function(){
			var signBillId = dsSignBill.getFieldValue('signBillId');
			var orderNo = dsSignBill.getFieldValue('orderNo');

			Clui.confirm('您确认要删除选中的签收单吗?',function(){
				var params = {signBillId: signBillId, orderNo: orderNo};
				// 发起删除请求
			    $.post(deleteUrl, params).done(function(data, textStatus, jqXHR) {
			    	Clui.alert(data.errorMessage);
			    	// 删除列表记录
			    	dsSignBill.deleteRecord();
			    });
			});
		}, 1);
	};
	
	//浏览图片
	var signImgShowDialog = Clui.createDialog({
		title: '图片预览',
		contentId: 'signImgShowDialog',
		width: 400,
        height: 400,
        buttons:[]
	});
	window.showSignImg = function(){
		signImgShowDialog.show();
	}
	
	
	/**
	 * 客户按编码及名称搜索.TODO.还没有Reviewer
	 * 
	 * @param lkds 客户数据集
	 * @param inputValue 输入的字符
	 */
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerCode && 
					data[i].customerCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'customerCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerName && 
					data[i].customerName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'customerName';
		}
	};
	/**
	 * 网点编码及名称搜索.TODO.还没有Reviewer
	 * 
	 * @param lkds 网点数据集
	 * @param inputValue 输入的字符
	 */
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].branchCode && 
					data[i].branchCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'branchCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].branchName && 
					data[i].branchName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'branchName';
		}
	};
	
	/**
	 * 签收说明Id及名称搜索.TODO.还没有Reviewer
	 * 
	 * @param lkds 签收说明数据集
	 * @param inputValue 输入的字符
	 */
	window.doGetExplanationFilterField=function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'explanationId';
		else return 'explanation';
	};
	
	//签收说明
	Cache.queryData('d_sg_signexplanation').done(function(data){
		if(data){
			dsSignExplanation.dataList(data);
			dsSignExplanation.fixedFilter('([tenantId]=="' + tenantId + '")');
			dsSignExplanation.filtered(true);
		}
	});
	
	//委托客户与收货客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			dsCustomer.dataList(data);
			dsCustomer.fixedFilter('[tenantId]=="' + tenantId + '"');
			dsCustomer.filtered(true);
		}
	});
	
	// 网点数据集缓存
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			dsBranch.dataList(data);
			dsBranch.fixedFilter('[tenantId]=="' + tenantId + '"');
			dsBranch.filtered(true);
		}
	});
	
	
	Utils.autoPageSize(160);
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});