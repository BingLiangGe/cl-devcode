/*
 * Title: 签收件
 * Author: infi.wang
 * Date: 2015-08-14
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		Highcharts = require('highcharts'),
		Cache = require("bizcommon").bizcache,
		Moment = require('moment'),
		DataSet = require('./signbillquery-ds');
	var ENI = require('common').ENI;
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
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
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;
	// 查询字段设置
	dsCriteria.getField('createDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsCriteria.insertRecord();
	dsCriteria.autoShowError(false);
	setDefaultValue();
	
	// 输入查询条件后检查输入的内容是否有错误
	var skipTextareaChange = false;
	dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "orderNo") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
			   Clui.show('单号最多输入1000行数');
		   }, 1000);
   	   };
    });
	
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
					$('body').showLoading();
					dsSignBill.query({createDate: rowCriteria.createDate, customerId: rowCriteria.customerId, 
						siteCode: rowCriteria.siteCode, signExplanationId: rowCriteria.signExplanationId}).done(function(result){
						$('body').hideLoading();
					});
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
		    var fileName = '签收导入模板.xlsx', data = dsSignBill.exportCsv(true, true);
		    ENI.exports(data, fileName);
		},
	};
	var actions =  [
	    {selector: '#btnQuery', evt:'click', func:events.query, actionCode: 'query'},
	    {selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'query'},
	    {selector: '#btnExportExcel', evt:'click', func:events.exportExcel, actionCode: 'deit'},
	];
	BizCommonUtils.createAction("d_scan_signbillquery", actions);
	
	 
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
			    Utils.ajax({
					url : deleteUrl,
					dataJson : params,
					successHandler : function(data) {
						Clui.show(data.errorMessage);
				    	// 删除列表记录
				    	dsSignBill.deleteRecord();
					},
					error:function(){
					}
				});
			});
		}, 1);
	};	
	/**
	 * 客户按编码及名称搜索.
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
	 * 网点编码及名称搜索.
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
	 * 签收说明Id及名称搜索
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
	//用户
	Cache.queryData('pub_user').done(function(data){
		if(data){
			DataSet.dsUser.dataList(data);
		}
	});
	
	window.previewImage = function(obj){
		var url = obj.getAttribute('data-href');
		var extension = ['jpg','gif','png','bmp','BMP','JPG','JPEG','PNG','GIF'];
        var ext = Utils.parseURL(url).file.split('.')[1];
        if($.inArray(ext,extension) !== -1){
        	url = Utils.getImageURL(Utils.getUser(), url);
			Clui.previewImage(url);
		}
	}
		
	Utils.autoPageSize(160);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});