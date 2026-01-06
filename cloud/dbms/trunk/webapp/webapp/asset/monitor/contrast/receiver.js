/*
 * Title: 收件监控
 * Author: infi.wang
 * Date: 2015-08-14
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		Cache = require("bizcommon").bizcache,
		DataSet = require('./receiver-ds');
	var ENI = require('common').ENI;
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	
	var	dsReceiverCount = DataSet.dsReceiverCount,
		dsCriteria = DataSet.dsCriteria,
		dsCustomer = DataSet.dsCustomer,
		dsCustomerKeyCode = DataSet.dsCustomerKeyCode,
		dsUser = DataSet.dsUser,
		dsTransitBillDetail = DataSet.dsTransitBillDetail,
		dsOrderNos = DataSet.dsOrderNos;
	
	//	订单查询url
	dsReceiverCount.queryUrl('/cl-restapi/monitor/contrast/receiver/count/find.do');
	//  查询订单编号列表
	dsOrderNos.queryUrl('/cl-restapi/monitor/contrast/receiver/onlyorder/orderno/find.do');
	
	//	用户数据，用作过滤条件
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;
	
	dsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsCriteria.getField('scanDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsCriteria.insertRecord();
	dsCriteria.autoShowError(false);
	// 加载订单明细自定义控件
	var OrderDetailDialog = require('orderdetaildialog');
	var orderDetailDialog = new OrderDetailDialog({root: "#orderDetailWin"});
	
	//	设置默认值
	setDefaultValue();
	// 查询时间
	var queryOrderTime;
	var querySignTime;
	//	事件组
	var events = {
		query: function(){
			if(dsCriteria.confirm()){
				//1. 验证订单查询时间
				var orderStartTime = dsCriteria.getFieldValue('orderTime', 0).getTime();
				var orderEndTime = dsCriteria.getFieldValue('orderTime', 1).getTime();
				queryOrderTime = dsCriteria.getFieldValue('orderTime');
				if(orderEndTime < orderStartTime){
					Clui.show('订单开始时间不能大于结束时间');
					return;
				}else if((orderEndTime - orderStartTime)/(1000*60*60*24) > 31){
					Clui.show('订单时间查询跨度不能超过一个月');
					return;
				}
				//2. 验证扫描时间
				var scanStartDate= dsCriteria.getFieldValue('scanDate', 0).getTime();
				var scanEndDate= dsCriteria.getFieldValue('scanDate', 1).getTime();
				querySignTime = dsCriteria.getFieldValue('scanDate');
				if(scanEndDate < scanStartDate){
					Clui.show('扫描开始时间不能大于结束时间');
					return;
				}else if((scanEndDate - scanStartDate)/(1000*60*60*24) > 31){
					Clui.show('扫描时间查询跨度不能超过一个月');
					return;
				}
				$('body').showLoading();
				dsReceiverCount.query(dsCriteria.getRecord()).done(function(result){
					console.log(result);
					$('body').hideLoading();
				});
			}
		},
		cancel: function(){
			dsReceiverCount.dataList(null);
			dsCriteria.deleteRecord();
			setDefaultValue();
		},
		exportCountExcel: function(){
			var rows = dsReceiverCount.dataList();
			if(!rows || rows.length<1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '收件监控统计数据.xlsx', data = dsReceiverCount.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		exportDetailExcel: function(){
			var rows = dsTransitBillDetail.dataList();
			if(!rows || rows.length<1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '收件监控扫描明细数据.xlsx', data = dsTransitBillDetail.exportCsv(true, true);
			ENI.exports(data, fileName);
		}
	};
	//	根据权限加载按钮时间
	var actions =  [
	    {selector: '#btnQuery', evt:'click', func:events.query, actionCode: 'query'},
	    {selector: '#btnCancel', evt: 'click', func:events.cancel, actionCode: 'query'},
	    {selector: '#btnCountExcel', evt:'click', func:events.exportCountExcel, actionCode: 'edit'},
	    {selector: '#btnTransitBillDetailExport', evt:'click', func:events.exportDetailExcel, actionCode: 'edit'},
	];
	BizCommonUtils.createAction("d_receiver_monitor", actions);
	
	
	//1. 收件明细窗口
	//查询货物明细数据
	var transitBillDetailDialog = Clui.createDialog({
		title: '扫描明细',
		contentId: 'transitBillDetailDialog',
		width: '80%',
        height: 500,
        buttons:[]
	});
	
	/**
	 * 查询货物明细（点击表格中的数字来链接）
	 * 
	 * @obj 查询条件对象
	 */
	window.showReceiverDetail = function(stateStr){
		//1. 获取统计表当前行数据
		var rowDataObj = dsReceiverCount.getRecord();
		//2. 收件扫描数量 或 有扫描无订单数量
		var count = 0;
		switch(stateStr){
			case 'TRANSIT': 
				dsTransitBillDetail.queryUrl('/cl-restapi/transitbill/detail/find.do'); 
				count = rowDataObj.transitQuantity;
				break;
			case 'ONLYTRANSIT': 
				dsTransitBillDetail.queryUrl('/cl-restapi/transitbill/detail/only/find.do'); 
				count = rowDataObj.onlyTransitQuantity;
				break;
		}
		//3. 如果统计数据为0，就不查询明细数据
		if(count === 0){
			return;
		}
		//4. 查询扫描明细数据
		var criteriaObj = {};
		// 通过客户id查询客户编号
		var customerCode = rowDataObj.customerCode;
		var senderCustomerId = rowDataObj.senderCustomerId;
		//传递查询条件
		criteriaObj.customerCode = customerCode;
		criteriaObj.senderCustomerId = senderCustomerId;
		criteriaObj.scanDate = querySignTime;
		criteriaObj.createTime = queryOrderTime;
		$('body').showLoading();
		//查询签收明细
		dsTransitBillDetail.query(criteriaObj).done(function(result){
			transitBillDetailDialog.show();
			$('body').hideLoading();
		});
	}
	
	// 2. 订单明细窗口
	var orderDetailWin = Clui.createDialog({
		title: '订单明细',
		contentId: 'orderDetailDialog',
		width: '80%',
        height: 500,
        buttons:[]
	});
	
	/**
	 * 查询货物明细（点击表格中的数字来链接）
	 * 
	 * @obj 查询条件对象
	 */
	window.showOrderDetailWin = function(stateStr){
		var criteriaByOrderObj = {};
		var criteriaObj = dsCriteria.getRecord();
		
		switch(stateStr){
			case 'ORDER': 
				//1. 获取当前行数据
				var countDataObj = dsReceiverCount.getRecord();
				//2. 如果统计数据为0，就不查询明细数据
				if(countDataObj.orderQuantity === 0){
					return;
				}
				//3. 设置查询条件
				var senderCustomerId = countDataObj.senderCustomerId;
				criteriaByOrderObj.senderCustomerId= senderCustomerId;
				criteriaByOrderObj.createTime = queryOrderTime;
				//4. 查询订单明细
				orderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
				orderDetailWin.show();
				break;
			case 'ONLYORDER': 
				//1. 获取当前行数据
				var countDataObj = dsReceiverCount.getRecord();
				//2. 如果统计数据为0，就不查询明细数据
				if(countDataObj.onlyOrderQuantity === 0){
					return;
				}
				//3. 设置查询条件
				var senderCustomerId = countDataObj.senderCustomerId;
				// 2015-9-29 hardy.cui增加客户编号
				var customerCode = countDataObj.customerCode;
				
				//4. 查询订单编号列表，这些订单编号没有对应的扫描数据。（有订单无扫描）
				var criteriaByOrderNosObj = {};
				criteriaByOrderNosObj.senderCustomerId = senderCustomerId;
				criteriaByOrderNosObj.customerCode = customerCode;
				criteriaByOrderNosObj.createTime = queryOrderTime;
				criteriaByOrderNosObj.scanDate = querySignTime;
				dsOrderNos.query(criteriaByOrderNosObj).done(function(result){
					if(result && result.main && result.main.length > 0){
						var orderNos = result.main;
						criteriaByOrderObj.orderNos = orderNos;
						// 2. 查询有单无扫描的数据
						orderDetailDialog.queryOrderDetail(criteriaByOrderObj, null);
					}
					orderDetailWin.show();
				});
				break;
		}
	}
	
	/**
	 * 设置默认值
	 */
	function setDefaultValue(){
		//设置默认时间为当天00：00:00；
		var orderDateStart = new Date();
		orderDateStart.setHours(0);
		orderDateStart.setMinutes(0);
		orderDateStart.setSeconds(0);
		dsCriteria.setFieldValue('orderTime', orderDateStart, 0);
		//设置默认时间为当天23：59:59；
		var orderDateEnd = new Date();
		orderDateEnd.setHours(23);
		orderDateEnd.setMinutes(59);
		orderDateEnd.setSeconds(59);
		dsCriteria.setFieldValue('orderTime', orderDateEnd, 1);
		
		//设置默认时间为当天00：00:00；
		var scanDateStart = new Date();
		scanDateStart.setHours(0);
		scanDateStart.setMinutes(0);
		scanDateStart.setSeconds(0);
		dsCriteria.setFieldValue('scanDate', scanDateStart, 0);
		//设置默认时间为当天23：59:59；
		var scanDateEnd = new Date();
		scanDateEnd.setHours(23);
		scanDateEnd.setMinutes(59);
		scanDateEnd.setSeconds(59);
		dsCriteria.setFieldValue('scanDate', scanDateEnd, 1);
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
	
	//委托客户与收货客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			dsCustomer.dataList(data);
			dsCustomer.fixedFilter('[tenantId]=="' + tenantId + '"');
			dsCustomer.filtered(true);
			
			dsCustomerKeyCode.dataList(data);
			dsCustomerKeyCode.fixedFilter('[tenantId]=="' + tenantId + '"');
			dsCustomerKeyCode.filtered(true);
		}
	});
	
	//去缓存中查询用户信息
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		dsUser.dataList(data);
    		dsUser.fixedFilter('[tenantId] == "'+tenantId+'"' && '[tenantId] == "'+tenantId+'"' );//根据租户过滤
			dsUser.filtered(true);
    	}
    });
	
	
	// 页面表格自适应高度
	Utils.autoPageSize(160);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});