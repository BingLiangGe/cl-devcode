/**
 * Title: customerfeesstatistics  
 * Author: abin.ge
 * Date: 2015-08-20
 * 客户费用统计 -js
 * */
define(function(require){
	
	//引入jslet公共文件类
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Cache = require('bizcommon').bizcache,
	Clui = require('clui'),
	data=[],
	Utils = require('common').utils,
	DataSet = require('./customerfeesstatistics-ds');
	var ENI = require('common').ENI;
	var menuId = Utils.request('menuId');
	var BizCommonUtils = require("bizcommon").bizutils;
	// 获得各个数据集
	var dsCustomerFeesStatistics =  DataSet.dsCustomerFeesStatistics,
		customerFeesStatisticsCriteria  = DataSet.customerFeesStatisticsCriteria,
		dsDateFeesStatistics  = DataSet.dsDateFeesStatistics,
		dateFeesStatisticsCriteria  = DataSet.dateFeesStatisticsCriteria;
	
	/**
	 * 设置按客户查询条件的默认值
	 */
	function setDefaultValue(){
		
		//设置默认时间为当天00：00:00；
		var startOrderTime = new Date();
		startOrderTime.setHours(0);
		startOrderTime.setMinutes(0);
		startOrderTime.setSeconds(0);
		//设置默认时间为当天23:59:59；
		var endOrderTime= new Date();
		endOrderTime.setHours(23);
		endOrderTime.setMinutes(59);
		endOrderTime.setSeconds(59);
		customerFeesStatisticsCriteria.insertRecord();
		customerFeesStatisticsCriteria.setFieldValue('orderTime', startOrderTime, 0);
		customerFeesStatisticsCriteria.setFieldValue('orderTime',endOrderTime, 1);
	}
	
	/**
	 * 设置按日期查询条件的默认值
	 */
	function setDefaultValueByDate(){
		//设置默认时间为当天00：00:00；
		var startOrderTimeDate = new Date();
		startOrderTimeDate.setHours(0);
		startOrderTimeDate.setMinutes(0);
		startOrderTimeDate.setSeconds(0);
		//设置默认时间为当天23:59:59；
		var endOrderTimeDate = new Date();
		endOrderTimeDate.setHours(23);
		endOrderTimeDate.setMinutes(59);
		endOrderTimeDate.setSeconds(59);
		dateFeesStatisticsCriteria.insertRecord();
		dateFeesStatisticsCriteria.setFieldValue('orderTime', startOrderTimeDate, 0);
		dateFeesStatisticsCriteria.setFieldValue('orderTime',endOrderTimeDate, 1);
	}
	
	dsCustomerFeesStatistics.queryUrl('/cl-restapi/report/customer/cost/sum/query.do');
	customerFeesStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	setDefaultValue();
	
	dsDateFeesStatistics.queryUrl('/cl-restapi/report/customer/cost/sum/bydate/query.do');
	dateFeesStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	setDefaultValueByDate();
	
	// 构建Tab控件
	var tabPanel = Clui.createTabPanel();
	
   var events = {
			// 客户
		    btnCustomerQuery:function(){
		    	if(customerFeesStatisticsCriteria.confirm()) {
					var timeStart = customerFeesStatisticsCriteria.getFieldValue('orderTime',0).getTime();
					var timeEnd = customerFeesStatisticsCriteria.getFieldValue('orderTime',1).getTime();
					if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('订单时间查询跨度不能超过一个月！');
						return false;
					}else{
						$('body').showLoading();
						dsCustomerFeesStatistics.dataList(null);
						dsCustomerFeesStatistics.query(customerFeesStatisticsCriteria.getRecord()).done(function(result){
							$('body').hideLoading();
						});
					}
				}
			},
			
			// 日期
			btnDateQuery:function(){
				if(dateFeesStatisticsCriteria.confirm()) {
					var timeStart = dateFeesStatisticsCriteria.getFieldValue('orderTime',0).getTime();
					var timeEnd = dateFeesStatisticsCriteria.getFieldValue('orderTime',1).getTime();
					if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('订单时间查询跨度不能超过一个月！');
						return false;
					}else{
						$('body').showLoading();
						dsDateFeesStatistics.dataList(null);
						dsDateFeesStatistics.query(dateFeesStatisticsCriteria.getRecord()).done(function(result){
							$('body').hideLoading();
						});
					}
				}
			},
			
			// 客户
			btnCustomerClear:function(){
				customerFeesStatisticsCriteria.cancel();
				setDefaultValue();
			},
			
			//日期
			btnDateClear:function(){
				dateFeesStatisticsCriteria.cancel();
				setDefaultValueByDate();
			},
			//客户
			btnCustomerExport: function(e){
				var fileName = '客户费用统计.xlsx', data = dsCustomerFeesStatistics.exportCsv(true, true);
				ENI.exports(data, fileName);
			},
			
			//日期
			btnDateExport: function(e){
				var fileName = '客户费用统计.xlsx', data = dsDateFeesStatistics.exportCsv(true, true);
				ENI.exports(data, fileName);
			}
	};
	
 	
	// 1. 初始化订单明细对象
	var OrderDetailFee = require('orderdetailfee');
	var orderDetailFee = new OrderDetailFee({root: "#orderDetailFee"});
	
	// 2. 创建订单明细窗口
	var orderDetailFeeDialog = Clui.createDialog({
		title: '订单明细',
		contentId: 'orderDetailFeeDialog',
		width: '80%',
        height: 500,
        buttons:[]
	});
	
	/**
	 * 查询订单明细，包括费用金额
	 * 
	 * @param stateStr 查询类型
	 */
	window.showOrderDetailFeeDialog = function(stateStr){
		// 查询条件
		var criteria;
		switch(stateStr){
			case 'CUSTOMER': 
				var criteriaObj =customerFeesStatisticsCriteria.getRecord();
				window.setTimeout(function(){
					var rowObj = dsCustomerFeesStatistics.getRecord();
					criteria = {orderTime: criteriaObj.orderTime,senderCustomerId: rowObj.senderCustomerId};
					orderDetailFee.queryOrderDetail(criteria, null);
					orderDetailFeeDialog.show();
				},1);
				break;
			case 'DATE':
				window.setTimeout(function(){
					
					var rowObj = dsDateFeesStatistics.getRecord();
					//获得年月日
					var dateTime = rowObj.orderTime;
					//设置默认时间为当天00：00:00；
					var startOrderTime = new Date(dateTime);
					startOrderTime.setHours(0);
					startOrderTime.setMinutes(0);
					startOrderTime.setSeconds(0);
					//设置默认时间为当天23:59:59；
					var endOrderTime= new Date(dateTime);
					endOrderTime.setHours(23);
					endOrderTime.setMinutes(59);
					endOrderTime.setSeconds(59);
					var orderTime = [startOrderTime, endOrderTime];
					criteria = {orderTime: orderTime};
					orderDetailFee.queryOrderDetail(criteria, null);
					orderDetailFeeDialog.show();
				},1);
				break;
		}
	}
   
	//	添加按钮事件
	var actions =  [
		{selector: '#btnCustomerQuery', evt:'click', func:events.btnCustomerQuery, actionCode: 'query'},
		{selector: '#btnCustomerClear', evt:'click', func:events.btnCustomerClear, actionCode: 'query'},
		{selector: '#btnCustomerExport', evt:'click', func:events.btnCustomerExport, actionCode: 'query'},
		
		{selector: '#btnDateQuery', evt:'click', func:events.btnDateQuery, actionCode: 'query'},
		{selector: '#btnDateClear', evt:'click', func:events.btnDateClear, actionCode: 'query'},
		{selector: '#btnDateExport', evt:'click', func:events.btnDateExport, actionCode: 'query'}
	];
	BizCommonUtils.createAction('d_customerpaymentstatistics', actions);
	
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
	 * 获得费用类型数据，给统计表格增加其他费用列
	 */
	Cache.queryData("d_pub_fee").done(function(data){
    	if(data){
    		// 1. 获得费用类型缓存
    		DataSet.dsFee.dataList(data);
    		// 2. 添加其他费用
    		for (var i = 0, count = data.length; i < count; i++) {
				var feeObj = data[i];
				var fieldName = feeObj.feeId + '';
				var fieldLabel = feeObj.feeName;
				var cloumnObj = {name: fieldName, label: fieldLabel, type: 'N', length: 11, displayWidth: 8, aggraded: true,alignment:"center",
			  			urlExpr: '"javascript:showOrderDetailFeeDialog(\'CUSTOMER\')"', urlTarget:'clk', scale:2, displayFormat: '###0.00'};
				var cloumnObjDate = {name: fieldName, label: fieldLabel, type: 'N', length: 11, displayWidth: 8, aggraded: true,alignment:"center",
			  			urlExpr: '"javascript:showOrderDetailFeeDialog(\'DATE\')"', urlTarget:'clk', scale:2, displayFormat: '###0.00'};
				dsCustomerFeesStatistics.addField(jslet.data.createField(cloumnObj));
				dsDateFeesStatistics.addField(jslet.data.createField(cloumnObjDate));
			}
    	}
    	// 3. 添加合计列
    	var totalCloumn = { name: 'total',  type: 'N', length: 30, label: '合计', displayWidth: 12, aggraded: true,alignment:"center",
    			urlExpr: '"javascript:showOrderDetailFeeDialog(\'CUSTOMER\')"', urlTarget:'clk', scale:2};
    	var totalCloumnDate = { name: 'total',  type: 'N', length: 30, label: '合计', displayWidth: 12, aggraded: true,alignment:"center",
    			urlExpr: '"javascript:showOrderDetailFeeDialog(\'DATE\')"', urlTarget:'clk', scale:2};
    	dsCustomerFeesStatistics.addField(jslet.data.createField(totalCloumn));
    	dsDateFeesStatistics.addField(jslet.data.createField(totalCloumnDate));
    	jslet('#customerFeeSumDiv').renderAll();//刷新表格
    	jslet('#dateFeesSumDiv').renderAll();//刷新表格 
    	
    });
	
	Utils.autoPageSize(160); 
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});


});