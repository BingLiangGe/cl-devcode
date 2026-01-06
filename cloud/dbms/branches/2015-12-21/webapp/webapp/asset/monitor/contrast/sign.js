/*
 * Title: 签收监控
 * Author: infi.wang
 * Date: 2015-08-14
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		Cache = require("bizcommon").bizcache,
		DataSet = require('./sign-ds');
	var ENI = require('common').ENI;

	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var	dsSignCount = DataSet.dsSignCount,
		dsSignCriteria = DataSet.dsSignCriteria,
		dsSignDetail = DataSet.dsSignDetail,
		dsAccountCount = DataSet.dsAccountCount,
		dsAccountCriteria = DataSet.dsAccountCriteria;
	//创建Tab页
	Clui.createTabPanel();
	
	//	用户数据，用作过滤条件
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;
	var innerCode = user.innerCode;
	
	//	扫描监控签收--统计数据集url
	dsSignCount.queryUrl('/cl-restapi/monitor/contrast/sign/andtransit/count/find.do');
	dsSignCount.recordClass('com.chenlai.cloud.dms.monitor.contrast.entity.SignOrder');
	//  扫描监控签收--明细数据集url
	dsSignDetail.queryUrl('/cl-restapi/monitor/contrast/sign/andtransit/detail/find.do');
	dsSignDetail.recordClass('com.chenlai.cloud.dms.monitor.contrast.entity.SignOrderDetail');
	//  扫描监控签收--查询条件
	dsSignCriteria.getField('scanDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsSignCriteria.insertRecord();
	dsSignCriteria.autoShowError(false);
	
	
	//	账单监控签收--统计数据集url
	dsAccountCount.queryUrl('/cl-restapi/monitor/contrast/sign/andaccount/count/find.do');
	dsAccountCount.recordClass('com.chenlai.cloud.dms.monitor.contrast.entity.SignOrder');
	//  账单监控签收--查询条件
	dsAccountCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsAccountCriteria.insertRecord();
	dsAccountCriteria.autoShowError(false);
	
	// 加载账单明细自定义控件
	var AccountSheetDetailDialog = require('accountsheetdetaildialog');
	var accountSheetDetailDialog = new AccountSheetDetailDialog({root: "#accountSheetDetailWin"});
	
	
	//	设置默认值
	setDefaultValue();
	//	事件组
	var events = {
		querySign: function(){
			if(dsSignCriteria.confirm()){
				//1. 验证扫描时间
				var scanStartDate= dsSignCriteria.getFieldValue('scanDate', 0).getTime();
				var scanEndDate= dsSignCriteria.getFieldValue('scanDate', 1).getTime();
				if(scanEndDate < scanStartDate){
					Clui.show('扫描开始时间不能大于结束时间');
					return;
				}else if((scanEndDate - scanStartDate)/(1000*60*60*24) > 31){
					Clui.show('扫描时间查询跨度不能超过一个月');
					return;
				}
				
				var signCriteria = {};
				signCriteria.siteCode = branchCode;
				signCriteria.scanDate = dsSignCriteria.getRecord().scanDate;
				$('body').showLoading();
				dsSignCount.query(signCriteria).done(function(result){
					console.log(result);
					$('body').hideLoading();
				});
			}
		},
		cancelSign: function(){
			dsSignCount.dataList(null);
			signCriteria.cancel();
			setDefaultValue();
		},
		exportSignExcel: function(){
			var rows = dsSignCount.dataList();
			if(!rows || rows.length<1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '签收监控库位扫描统计数据.xlsx', data = dsSignCount.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		transitBillExport: function(){
			var rows = dsSignDetail.dataList();
			if(!rows || rows.length<1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '签收监控库位扫描明细数据.xlsx', data = dsSignDetail.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		queryAccount: function(){
			if(dsAccountCriteria.confirm()){
				//1. 验证账单时间
				var createStartTime= dsAccountCriteria.getFieldValue('createTime', 0).getTime();
				var createEndTime= dsAccountCriteria.getFieldValue('createTime', 1).getTime();
				if(createEndTime < createStartTime){
					Clui.show('账单开始时间不能大于结束时间');
					return;
				}else if((createEndTime - createStartTime)/(1000*60*60*24) > 31){
					Clui.show('账单时间查询跨度不能超过一个月');
					return;
				}
				$('body').showLoading();
				dsAccountCount.query(dsAccountCriteria.getRecord()).done(function(result){
					console.log(result);
					$('body').hideLoading();
				});
			}
		},
		cancelAccount: function(){
			dsAccountCount.dataList(null);
			dsAccountCriteria.deleteRecord();
			setDefaultValue();
		},
		exportAccountExcel: function(){
			var rows = dsAccountCount.dataList();
			if(!rows || rows.length<1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '签收监控货主扫描统计数据.xlsx', data = dsAccountCount.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
	};
	//	根据权限加载按钮时间
	var actions =  [
	    {selector: '#btnQuery', evt:'click', func:events.querySign, actionCode: 'query'},
	    {selector: '#btnCancel', evt:'click', func:events.cancelSign, actionCode: 'query'},
	    {selector: '#btnExportExcel', evt:'click', func:events.exportSignExcel, actionCode: 'edit'},
	    {selector: '#btnTransitBillDetailExport', evt:'click', func:events.transitBillExport, actionCode: 'edit'},
	    {selector: '#btnAccountQurey', evt:'click', func:events.queryAccount, actionCode: 'query'},
	    {selector: '#btnAccountCancel', evt:'click', func:events.cancelAccount, actionCode: 'query'},
	    {selector: '#btnAccountExportExcel', evt:'click', func:events.exportAccountExcel, actionCode: 'edit'}
	];
	BizCommonUtils.createAction("d_sign_monitor", actions);
	
	
	//1. 收件明细窗口
	//查询货物明细数据
	var signDetailDialog = Clui.createDialog({
		title: '扫描明细',
		contentId: 'signDetailDialog',
		width: '80%',
        height: 500,
        buttons:[]
	});
	
	/**
	 * 查询货物明细（点击表格中的数字来链接）
	 * 
	 * @obj 查询条件对象
	 */
	window.showSignDetailWin = function(stateStr){
		window.setTimeout(function(){
			//1. 获取统计表当前行数据
			var rowDataObj = dsSignCount.getRecord();
			//2. 收件扫描数量 或 有扫描无订单数量
			var count = 0;
			var signStatus;
			switch(stateStr){
				case 'TRANSIT': 
					count = rowDataObj.transitQuantity;
					dsSignDetail.getField('signName').visible(false);
					dsSignDetail.getField('signDate').visible(false);
					dsSignDetail.getField('scanDate').visible(true);
					dsSignDetail.getField('scanType').visible(true);
					break;
				case 'SIGNED': 
					count = rowDataObj.signedQuantity;
					signStatus = 'signed';
					dsSignDetail.getField('signName').visible(true);
					dsSignDetail.getField('signDate').visible(true);
					dsSignDetail.getField('scanDate').visible(false);
					dsSignDetail.getField('scanType').visible(false);
					break;
				case 'UNSIGNED': 
					count = rowDataObj.unsignedQuantity;
					signStatus = 'unsigned';
					dsSignDetail.getField('signName').visible(false);
					dsSignDetail.getField('signDate').visible(false);
					dsSignDetail.getField('scanDate').visible(true);
					dsSignDetail.getField('scanType').visible(true);
					break;
			}
			jslet('#dsSignDetailDiv').renderAll();//刷新表格 
			//3. 如果统计数据为0，就不查询明细数据
			if(count === 0){
				return;
			}
			//4. 查询扫描明细数据
			var criteriaObj = {};
			criteriaObj.siteCode = rowDataObj.siteCode;
			criteriaObj.signStatus = signStatus;
			criteriaObj.scanDate = dsSignCriteria.getRecord().scanDate;
			$('body').showLoading();
			dsSignDetail.query(criteriaObj).done(function(result){
				signDetailDialog.show();
				$('body').hideLoading();
			})
		},1)
	}
	
	// 2. 账单明细窗口
	var accountSheetDetailWin = Clui.createDialog({
		title: '账单明细',
		contentId: 'accountSheetDetailDialog',
		width: '80%',
        height: 500,
        buttons:[]
	});
	
	/**
	 * 查询货物明细（点击表格中的数字来链接）
	 * 
	 * @obj 查询条件对象
	 */
	window.showAccountSheetDetailWin = function(stateStr){
		window.setTimeout(function(){
			//1. 获取统计表当前行数据
			var rowDataObj = dsAccountCount.getRecord();
			//2. 收件扫描数量 或 有扫描无订单数量
			var count = 0;
			var statustr;
			switch(stateStr){
				case 'ACCOUNT': 
					count = rowDataObj.accountQuantity;
					break;
				case 'SIGNED': 
					count = rowDataObj.signedQuantity;
					statustr = 'SIGNED';
					break;
				case 'UNSIGNED': 
					count = rowDataObj.unsignedQuantity;
					statustr = 'UNSIGNED';
					break;
			}
//			jslet('#dsSignDetailDiv').renderAll();//刷新表格 
			
			//3. 如果统计数据为0，就不查询明细数据
			if(count === 0){
				return;
			}
			//4. 查询扫描明细数据
			var criteriaObj = {};
			// 判断网点名称编号是否存在
//			if (!rowDataObj.siteCode){
//				Clui.show('网点名称不存在,无法查看明细数据！','error',null);
//				return;
//			}
			criteriaObj.branchCode = rowDataObj.siteCode;
			criteriaObj.statustr = statustr;
			criteriaObj.createTime = dsAccountCriteria.getRecord().createTime;
			accountSheetDetailDialog.queryAccountSheetDetail(criteriaObj, null);
			accountSheetDetailWin.show();
		},1)
	}
	
	
	/**
	 * 设置默认值
	 */
	function setDefaultValue(){
		//设置默认时间为当天00：00:00；
		var createDateStart = new Date();
		createDateStart.setHours(0);
		createDateStart.setMinutes(0);
		createDateStart.setSeconds(0);
		dsAccountCriteria.setFieldValue('createTime', createDateStart, 0);
		//设置默认时间为当天23：59:59；
		var createDateEnd = new Date();
		createDateEnd.setHours(23);
		createDateEnd.setMinutes(59);
		createDateEnd.setSeconds(59);
		dsAccountCriteria.setFieldValue('createTime', createDateEnd, 1);
		
		//设置默认时间为当天00：00:00；
		var scanDateStart = new Date();
		scanDateStart.setHours(0);
		scanDateStart.setMinutes(0);
		scanDateStart.setSeconds(0);
		dsSignCriteria.setFieldValue('scanDate', scanDateStart, 0);
		//设置默认时间为当天23：59:59；
		var scanDateEnd = new Date();
		scanDateEnd.setHours(23);
		scanDateEnd.setMinutes(59);
		scanDateEnd.setSeconds(59);
		dsSignCriteria.setFieldValue('scanDate', scanDateEnd, 1);
	}
	
	/**
	 * 网点编号搜索功能.TODO.还没有Reviewer
	 * 
	 * @param lkds 网点数据集
	 * @param inputValue 输入的字符
	 */
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配网点编号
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
		
		//2. 匹配不到网点编号的情况下，就匹配网点名称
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
	
	//网点数据集
	Cache.queryData("pub_branch").done(
		function(data){
			if(data){		
				DataSet.dsBranch.dataList(data); 
				//滤网点。本网点 + 其子网点
				DataSet.dsBranch.fixedFilter('like([innerCode], "' + innerCode + '%")');
				DataSet.dsBranch.filtered(true);
				DataSet.dsBranch.indexFields('innerCode');
	    	}
	});
	
	//去缓存中查询用户信息
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		DataSet.dsUser.dataList(data);
    		DataSet.dsUser.fixedFilter('[tenantId] == "'+tenantId+'"');//根据租户过滤
    		DataSet.dsUser.filtered(true);
    		
    		DataSet.dsTransitUser.dataList(data);
    		DataSet.dsTransitUser.fixedFilter('[tenantId] == "'+tenantId+'"');//根据租户过滤
    		DataSet.dsTransitUser.filtered(true);
    	}
    });
	
	
	// 页面表格自适应高度
	Utils.autoPageSize(160);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});