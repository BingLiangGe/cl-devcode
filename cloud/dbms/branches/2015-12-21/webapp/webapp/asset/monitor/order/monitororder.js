/*
 * Title: 订单监控
 * Author: hardy.wang
 * Date: 2015-08-24
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		Cache = require("bizcommon").bizcache,
		DataSet = require('./monitororder-ds');
	var ENI = require('common').ENI;
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	//创建Tab页	
	Clui.createTabPanel();
		
	var	dsOrder = DataSet.dsOrder,
		dsCustomer = DataSet.dsCustomer,
		dsCriteria = DataSet.dsCriteria;
	// 订单监控查询url
	dsOrder.queryUrl('/cl-restapi/monitor/order/find.do');
	//用户数据，用作过滤条件
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;
	// 查询字段设置
	dsCriteria.getField('createDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsCriteria.insertRecord();
	dsCriteria.autoShowError(false);
	setDefaultValue();
	
	// 加载订单明细自定义控件
	var OrderDetailDialog = require('orderdetaildialog');
	var orderDetailDialog = new OrderDetailDialog({root: "#orderDetailWin"});
	
	//委托客户与收货客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			dsCustomer.dataList(data);
			dsCustomer.fixedFilter('[tenantId]=="' + tenantId + '"');
			dsCustomer.filtered(true);
		}
	});
	var senderCustomerId,
		createDate;
	//事件组
	var events = {
		query: function(){
			if(dsCriteria.confirm()){
				//1. 验证订单查询时间
				var orderStartTime = dsCriteria.getFieldValue('createDate', 0).getTime();
				var orderEndTime = dsCriteria.getFieldValue('createDate', 1).getTime();
				if(orderEndTime < orderStartTime){
					Clui.show('订单开始时间不能大于结束时间');
					return;
				}else if((orderEndTime - orderStartTime)/(1000*60*60*24) > 31){
					Clui.show('订单时间查询跨度不能超过一个月');
					return;
				}
				$('body').showLoading();
				dsOrder.query(dsCriteria.getRecord()).done(function(result){
					senderCustomerId = dsCriteria.getRecord().senderCustomerId;
					createDate = dsCriteria.getRecord().createDate;
					$('body').hideLoading();
				});
			}
		},
		cancel: function(){
			dsCriteria.deleteRecord();
			setDefaultValue();
		},
		exportExcel: function(){
			var fileName = '订单监控扫描统计数据.xlsx', data = dsOrder.exportCsv(true, true);
			ENI.exports(data, fileName);
		}
	};
	//根据权限加载按钮时间
	var actions =  [
	    {selector: '#btnQuery', evt:'click', func:events.query, actionCode: 'query'},
	    {selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'query'},
	    {selector: '#btnExportExcel', evt:'click', func:events.exportExcel, actionCode: 'edit'}
	];
	BizCommonUtils.createAction("d_order_monitor", actions);
	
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
		window.setTimeout(function(){
			//1. 获取当前行数据
			var rowDataObj = dsOrder.getRecord();
			//2. 状态和当前统计数据
			var count = 0;
			var state;//单个状态
			var states;//状态数组
			switch(stateStr){
				case 'COUNTNUM': count= rowDataObj.countNum; break;
				
				case 'PLACEORDER': state = 1; count= rowDataObj.placeOrderQuantity; break;
				case 'SORTED': state = 2; count= rowDataObj.sortedQuantity; break;
				case 'PLACERECEIV': state = 3; count= rowDataObj.placeReceivQuantity; break;
				case 'PLACEARRIVE': state = 4; count= rowDataObj.placeArriveQuantity; break;
				case 'DISTRIBUTION': state = 5; count= rowDataObj.distributionQuantity; break;
				
				case 'DELIVERING': state = 6; count= rowDataObj.deliveringQuantity; break;
				case 'PROBLEM': state = 7; count= rowDataObj.problemQuantity; break;
				case 'INWAREHOUSE': state = 8; count= rowDataObj.inwarehouseQuantity; break;
				case 'PLACESIGN': state = 9; count= rowDataObj.placeSignQuantity; break;
				case 'CANCELED': state = 10; count= rowDataObj.canceledQuantity; break;
				case 'BOUNCE': state = 11; count= rowDataObj.bounceQuantity; break;
				
			}
			//3. 如果当前统计数据为0，就不显示明细窗口
			if(count === 0){
				return;
			}
			//4. 获取页面查询条件，这个地方要修改TODO.
			var criteriaByOrderObj = {};
			var criteriaObj = dsCriteria.getRecord();
			criteriaByOrderObj.createTime = criteriaObj.createDate;
			criteriaByOrderObj.senderCustomerId = rowDataObj.senderCustomerId;//后台添加
			criteriaByOrderObj.state = state;//后台添加
			criteriaByOrderObj.states = states;//后台添加
			//5. 查询订单明细
			orderDetailDialog.queryOrderDetail(criteriaByOrderObj, null);
			orderDetailWin.show();
		});
	}
	
	
	// 页面表格自适应高度
	Utils.autoPageSize(160);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});