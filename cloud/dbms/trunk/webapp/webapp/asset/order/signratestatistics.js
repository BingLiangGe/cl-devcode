/**
 * Title: 签收率统计  
 * Author: abin.ge
 * Date: 2015-08-20
 * */
define(function(require){
	
	//引入jslet公共文件类
	var $ = require("$");
	jslet = require("jslet-ui"),
	Cache = require('bizcommon').bizcache,
	Clui = require('clui'),
	tabFldCfg=[],
	data=[],
	Utils = require('common').utils,
	DataSet = require('./signratestatistics-ds');
	var ENI = require('common').ENI;
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	// 构建Tab控件
	var tabPanel = Clui.createTabPanel();
	
	
	//取得各个数据集
	var dsSignRateStatistics = DataSet.dsSignRateStatistics;
	var signRateStatisticsCriteria = DataSet.signRateStatisticsCriteria;
	var dsDateSignRateStatistics = DataSet.dsDateSignRateStatistics;
	var dateSignRateStatisticsCriteria = DataSet.dateSignRateStatisticsCriteria;
	
	/**
	 * 设置按客户查询条件的默认值
	 */
	function setDefaultValueByCustomer(){
		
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
		signRateStatisticsCriteria.insertRecord();
		signRateStatisticsCriteria.setFieldValue('orderTime', startOrderTime, 0);
		signRateStatisticsCriteria.setFieldValue('orderTime',endOrderTime, 1);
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
		dateSignRateStatisticsCriteria.insertRecord();
		dateSignRateStatisticsCriteria.setFieldValue('orderTime', startOrderTimeDate, 0);
		dateSignRateStatisticsCriteria.setFieldValue('orderTime',endOrderTimeDate, 1);
	}
	
	//文件查询
	function fileQuery(){
		$('body').showLoading();
	}
	//文件错误
	function fileError(){
		$('body').hideLoading();
	}
	
	
	/*客户业务*/
	dsSignRateStatistics.recordClass('com.chenlai.cloud.dms.order.entity.SignRateStatistics');
	dsSignRateStatistics.queryUrl('/cl-restapi/order/signratestatistics/query.do');
	signRateStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	//设置客户查询日期
	setDefaultValueByCustomer();
	
	dsDateSignRateStatistics.recordClass('com.chenlai.cloud.dms.order.entity.SignRateStatistics');
	dsDateSignRateStatistics.queryUrl('/cl-restapi/order/signratestatistics/query.do');
	dateSignRateStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	//设置默认查询日期
	setDefaultValueByDate();
	
	
	// 1,加载客户业务  订单数合计
	var CustomerOrderDetailDialog = require('orderdetaildialog');
	var customerOrderDetailDialog = new CustomerOrderDetailDialog({root: "#customerOrderDetailWin"});
	
	// 2. 客户业务订单明细窗口
	var customerOrderDetailWin = Clui.createDialog({
		title: '订单明细',
		contentId: 'customerOrderDetailDialog',
		width: '80%',
        height: '80%',
        buttons:[],

	});
	
	//按客户查询，查询时间
	var customerQueryTime;
	//按时间查询，查询时间
	var dateQueryTime;
	/**
	 * 客户业务查询订单明细（点击表格中的数字来链接）
	 * 
	 * @obj 查询条件对象
	 */
	window.showCustomerOrderDetailWin = function(stateStr){
		var criteriaByOrderObj = {};
		var criteriaObj =signRateStatisticsCriteria.getRecord();
		
		switch(stateStr){
			case 'ORDER': 
				window.setTimeout(function(){
					
					//1. 获取当前行数据
					var countDataObj = dsSignRateStatistics.getRecord();
					
					//2. 如果订单数据为0，就不查询明细数据
					if(countDataObj.totalOrders === 0){
						return;
					}
					//3. 设置查询条件
				    var senderCustomerId = countDataObj.senderCustomerId;
					criteriaByOrderObj.senderCustomerId= senderCustomerId;
					criteriaByOrderObj.createTime = customerQueryTime;
					
					//4. 查询订单明细
					customerOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
					customerOrderDetailWin.show(); 
				});
				break;
		}
	}
	
	// 加载日期业务订单明细自定义控件
	var DateOrderDetailDialog = require('orderdetaildialog');
	var dateOrderDetailDialog = new DateOrderDetailDialog({root: "#dateOrderDetailWin"});
	
	// 2. 日期业务订单明细窗口
	var dateOrderDetailWin = Clui.createDialog({
		title: '订单明细',
		contentId: 'dateOrderDetailDialog',
		width: '80%',
        height: '80%',
        buttons:[]
	});
	
	
	/**
	 * 日期业务订单数合计
	 * 
	 * @obj 查询条件对象
	 */
	window.showDateOrderDetailWin = function(stateStr){
		var criteriaByOrderObj = {};
		var criteriaObj =dateSignRateStatisticsCriteria.getRecord();
		
		switch(stateStr){
			case 'ORDER': 
				window.setTimeout(function(){
					//1. 获取当前行数据 
					var countDataObj = dsDateSignRateStatistics.getRecord();
					//2. 如果订单数据为0，就不查询明细数据
					if(countDataObj.totalOrders === 0){
						return;
					}
					//获得年月日
					var dateTime = countDataObj.orderTime;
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
				   //4. 设置查询条件
					criteriaByOrderObj.createTime = orderTime;
					criteriaByOrderObj.senderCustomerId  = criteriaObj.senderCustomerId;
					//5. 查询订单明细
					dateOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
					dateOrderDetailWin.show(); 
					
				});
				break;
		}
	}
	
	
	
	// 1,加载客户业务 签收总计明细
	var CustomerOrderSingnDetailDialog = require('orderdetaildialog');
	var customerOrderSingnDetailDialog = new CustomerOrderDetailDialog({root: "#customerOrderSignDetailWin"});
	
	// 2. 客户业务签收总计明细窗口
	var customerOrderSignDetailWin = Clui.createDialog({
		title: '订单明细',
		contentId: 'customerOrderSingnDetailDialog',
		width: '80%',
        height: '80%',
        buttons:[]
	});
	
	/**
	 * 
	 * @obj 查询条件对象
	 */
	window.showCustomerOrderSignDetailWin = function(stateStr){
		var criteriaByOrderObj = {};
		var criteriaObj =signRateStatisticsCriteria.getRecord();
		
		switch(stateStr){
			case 'ORDER': 
				window.setTimeout(function(){
					//1. 获取当前行数据
					var countDataObj = dsSignRateStatistics.getRecord();
					
					//2. 如果订单数据为0，就不查询明细数据
					if(countDataObj.totalNumberSign === 0){
						return;
					}
					//3. 设置查询条件
				    var senderCustomerId = countDataObj.senderCustomerId;
					criteriaByOrderObj.senderCustomerId= senderCustomerId;
					criteriaByOrderObj.createTime = customerQueryTime;
					criteriaByOrderObj.signState = 'SIGNED';
					//4. 查询订单明细
					customerOrderSingnDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
					customerOrderSignDetailWin.show(); 
				});
				break;
		}
	}
	
	
	
	// 1,加载日期业务签收总计明细自定义控件
	var DateOrderSignDetailDialog = require('orderdetaildialog');
	var dateOrderSignDetailDialog = new DateOrderSignDetailDialog({root: "#dateOrdersignDetailWin"});
	
	// 2.日期业务签收总计明细窗口
	var dateOrdersignDetailWin = Clui.createDialog({
		title: '订单明细',
		contentId: 'dateOrderSignDetailDialog',
		width: '80%',
        height: '80%',
        buttons:[]
	});
	
	
	/**
	 * 
	 * @obj 查询条件对象
	 */
	window.showDateOrderSignDetailWin = function(stateStr){
		var criteriaByOrderObj = {};
		var criteriaObj =dateSignRateStatisticsCriteria.getRecord();
		
		switch(stateStr){
			case 'ORDER': 
				window.setTimeout(function(){
					//1. 获取当前行数据
					var countDataObj = dsDateSignRateStatistics.getRecord();
					
					//2. 如果订单数据为0，就不查询明细数据
					if(countDataObj.totalNumberSign === 0){
						return;
					}
					//获得年月日
					var dateTime = countDataObj.orderTime;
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
					
					//3. 设置查询条件
					criteriaByOrderObj.createTime = orderTime;
					criteriaByOrderObj.senderCustomerId  = criteriaObj.senderCustomerId;
					criteriaByOrderObj.signState = 'SIGNED';
					//4. 查询订单明细
					dateOrderSignDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
					dateOrdersignDetailWin.show(); 
				});
				break;
		}
	}
	//事件棒定
	 var events = {
				// 客户
			    btnCustomerQuery:function(){
			    	if(signRateStatisticsCriteria.confirm()) {
			    		customerQueryTime = signRateStatisticsCriteria.getFieldValue('orderTime');
						var timeStart = signRateStatisticsCriteria.getFieldValue('orderTime',0).getTime();
						var timeEnd = signRateStatisticsCriteria.getFieldValue('orderTime',1).getTime();
						if(timeEnd < timeStart){
							Clui.show('查询的开始时间不能大于结束时间');
							return false;
						}else if((timeEnd - timeStart)/(1000*60*60*24) > 31){
							Clui.show('订单时间查询跨度不能超过一个月！');
							return false;
						}else{
							$('body').showLoading();
							dsSignRateStatistics.query(signRateStatisticsCriteria.getRecord()).done(function(result){
								$('body').hideLoading();
							});
						}
					}
				},
				// 日期
				btnDateQuery:function(){
			    	if(dateSignRateStatisticsCriteria.confirm()) {
			    		dateQueryTime = dateSignRateStatisticsCriteria.getFieldValue('orderTime');
						var timeStart = dateSignRateStatisticsCriteria.getFieldValue('orderTime',0).getTime();
						var timeEnd = signRateStatisticsCriteria.getFieldValue('orderTime',1).getTime();
						if(timeEnd < timeStart){
							Clui.show('查询的开始时间不能大于结束时间');
							return false;
						}else if((timeEnd - timeStart)/(1000*60*60*24) > 31){
							Clui.show('订单时间查询跨度不能超过一个月！');
							return false;
						}else{
							$('body').showLoading();
							dsDateSignRateStatistics.query(dateSignRateStatisticsCriteria.getRecord()).done(function(result){
								$('body').hideLoading();
							});
						}
					}
				},
				// 客户
				btnCustomerClear:function(){
					signRateStatisticsCriteria.cancel();
					setDefaultValueByCustomer();
				},
				
				//日期
				btnDateClear:function(){
					dateSignRateStatisticsCriteria.cancel();
					setDefaultValueByDate();
				},
				//客户
				btnCustomerExport: function(e){
					var fileName = '网点签收率统计.xlsx', data = dsDateSignRateStatistics.exportCsv(true, true);
					ENI.exports(data, fileName);
					
				},
				//日期
				btnDateExport: function(e){
					var fileName = '网点签收率统计.xlsx', data = dsDateSignRateStatistics.exportCsv(true, true);
					ENI.exports(data, fileName);
				}
				
		};
		

		var actions =  [
			{selector: '#btnCustomerQuery', evt:'click', func:events.btnCustomerQuery, actionCode: 'query'},
			{selector: '#btnCustomerClear', evt:'click', func:events.btnCustomerClear, actionCode: 'query'},
			{selector: '#btnCustomerExport', evt:'click', func:events.btnCustomerExport, actionCode: 'query'},
			
			{selector: '#btnDateQuery', evt:'click', func:events.btnDateQuery, actionCode: 'query'},
			{selector: '#btnDateClear', evt:'click', func:events.btnDateClear, actionCode: 'query'},
			{selector: '#btnDateExport', evt:'click', func:events.btnDateExport, actionCode: 'query'}
		];
		
		BizCommonUtils.createAction('d_signratestatistics', actions);
		
		
		/*模糊查询客户名称*/
		window.filterCustomer = function(lkds, inputValue) {
			var c = inputValue.substring(0, 1);
			if (c >= '0' && c <= '9') return 'customerCode';
			else return 'customerName';
		};	
	
	Utils.autoPageSize(100); 
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});