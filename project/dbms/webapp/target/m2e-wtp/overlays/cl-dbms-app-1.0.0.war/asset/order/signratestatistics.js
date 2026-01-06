/**
 * Title: 签收率统计  
 * Author: abin.ge
 * Date: 2015-08-20
 * */
define(function(require){
	
	//引入jslet公共文件类
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Cache = require('common').bizcache,
	Clui = require('clui'),
	tabFldCfg=[],
	data=[],
	Utils = require('common').utils,
	DataSet = require('./signratestatistics-ds');
	
	// 构建Tab控件
	var tabPanel = Clui.createTabPanel();
	
	//设置默认时间为当天00：00:00；
	datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	//设置默认时间为当天23:59:59；
	dateend= new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);
	
	
	/*客户业务*/
	var dsSignRateStatistics = DataSet.dsSignRateStatistics;
	dsSignRateStatistics.recordClass('com.chenlai.cloud.dms.order.entity.SignRateStatistics');
	dsSignRateStatistics.queryUrl('/cl-restapi/order/signratestatistics/query.do');
	
	

	var signRateStatisticsCriteria  = DataSet.signRateStatisticsCriteria;
	signRateStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	signRateStatisticsCriteria.insertRecord();
	signRateStatisticsCriteria.setFieldValue('orderTime', datestart, 0);
	signRateStatisticsCriteria.setFieldValue('orderTime',dateend, 1);
	
	/***********客户业务end************/
	
	
	
	/***********日期业务start**************************************************/
	
	var dsDateSignRateStatistics  = DataSet.dsDateSignRateStatistics;
	dsDateSignRateStatistics.recordClass('com.chenlai.cloud.dms.order.entity.SignRateStatistics');
	dsDateSignRateStatistics.queryUrl('/cl-restapi/order/signratestatistics/query.do');
	
	
	var dateSignRateStatisticsCriteria  = DataSet.dateSignRateStatisticsCriteria;
	dateSignRateStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dateSignRateStatisticsCriteria.insertRecord();
	dateSignRateStatisticsCriteria.setFieldValue('orderTime', datestart, 0);
	dateSignRateStatisticsCriteria.setFieldValue('orderTime',dateend, 1);
	
	/***********日期业务end*********************************************/
	
	// 1,加载客户业务  订单数合计
	var CustomerOrderDetailDialog = require('orderdetaildialog');
	var customerOrderDetailDialog = new CustomerOrderDetailDialog({root: "#customerOrderDetailWin"});
	
	// 2. 客户业务订单明细窗口
	var customerOrderDetailWin = Clui.createDialog({
		title: '订单明细',
		contentId: 'customerOrderDetailDialog',
		width: '80%',
        height: '80%',
        buttons:[]
	});
	
	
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
					criteriaByOrderObj.creatTime = criteriaObj.orderTime;
					criteriaByOrderObj.createBranchCode = countDataObj.createBranchCode;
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
	 * 日期业务查询订单明细（点击表格中的数字来链接）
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
					//4. 设置查询条件
					 var senderCustomerId = countDataObj.senderCustomerId;
						criteriaByOrderObj.senderCustomerId= senderCustomerId;
						criteriaByOrderObj.createTime = criteriaObj.orderTime;
						criteriaByOrderObj.createBranchCode = countDataObj.createBranchCode;
						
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
					criteriaByOrderObj.createTime = criteriaObj.orderTime;
					criteriaByOrderObj.createBranchCode = countDataObj.createBranchCode;
					//获取签收状态
					criteriaByOrderObj.state = 9;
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
					//3. 设置查询条件
				    var senderCustomerId = countDataObj.senderCustomerId;
					criteriaByOrderObj.senderCustomerId= senderCustomerId;
					criteriaByOrderObj.createTime = criteriaObj.orderTime;
					criteriaByOrderObj.createBranchCode = countDataObj.createBranchCode;
					//获取签收状态
					criteriaByOrderObj.state = 9;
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
			    	if(signRateStatisticsCriteria.getFieldValue('senderCustomerId') != null){
			    		dsSignRateStatistics.query({senderCustomerId: signRateStatisticsCriteria.getFieldValue('senderCustomerId')});
					//2. 如果编号为空，就按其它条件查询，时间必须要填写
					}else if(signRateStatisticsCriteria.confirm()) {
						var timeStart = signRateStatisticsCriteria.getFieldValue('orderTime',0).getTime();
						var timeEnd = signRateStatisticsCriteria.getFieldValue('orderTime',1).getTime();
						if((timeEnd - timeStart)/(1000*60*60*24) > 31){
							Clui.show('订单时间查询跨度不能超过一个月！');
							return false;
						}else{
							dsSignRateStatistics.query(signRateStatisticsCriteria.getRecord());
						}
					}else {
						var timeStart = signRateStatisticsCriteria.getFieldValue('orderTime',0).getTime();
						var timeEnd = signRateStatisticsCriteria.getFieldValue('orderTime',1).getTime();
						if(timeEnd < timeStart){
							Clui.show('查询的开始时间不能大于结束时间');
							return false;
						}
					}
			    	
				},
				// 日期
				btnDateQuery:function(){
			    	if(signRateStatisticsCriteria.getFieldValue('senderCustomerId') != null){
			    		dsDateSignRateStatistics.query({senderCustomerId: dateSignRateStatisticsCriteria.getFieldValue('senderCustomerId')});
					//2. 如果编号为空，就按其它条件查询，时间必须要填写
					}else if(dateSignRateStatisticsCriteria.confirm()) {
						var timeStart = dateSignRateStatisticsCriteria.getFieldValue('orderTime',0).getTime();
						var timeEnd = signRateStatisticsCriteria.getFieldValue('orderTime',1).getTime();
						if((timeEnd - timeStart)/(1000*60*60*24) > 31){
							Clui.show('订单时间查询跨度不能超过一个月！');
							return false;
						}else{
							dsDateSignRateStatistics.query(dateSignRateStatisticsCriteria.getRecord());
						}
					}else {
						var timeStart = dateSignRateStatisticsCriteria.getFieldValue('orderTime',0).getTime();
						var timeEnd = dateSignRateStatisticsCriteria.getFieldValue('orderTime',1).getTime();
						if(timeEnd < timeStart){
							Clui.show('查询的开始时间不能大于结束时间');
							return false;
						}
					}
				},
				// 客户
				btnCustomerClear:function(){
					signRateStatisticsCriteria.cancel();
					signRateStatisticsCriteria.insertRecord();
					//设置默认时间为当天00：00:00；
					datestart = new Date();
					datestart.setHours(0);
					datestart.setMinutes(0);
					datestart.setSeconds(0);
					//设置默认时间为当天23:59:59；
					dateend= new Date();
					dateend.setHours(23);
					dateend.setMinutes(59);
					dateend.setSeconds(59);
					signRateStatisticsCriteria.setFieldValue('orderTime', datestart, 0);
					signRateStatisticsCriteria.setFieldValue('orderTime',dateend, 1);
				},
				
				//日期
				btnDateClear:function(){
					dateSignRateStatisticsCriteria.cancel();
					dateSignRateStatisticsCriteria.insertRecord();
					//设置默认时间为当天00：00:00；
					datestart = new Date();
					datestart.setHours(0);
					datestart.setMinutes(0);
					datestart.setSeconds(0);
					//设置默认时间为当天23:59:59；
					dateend= new Date();
					dateend.setHours(23);
					dateend.setMinutes(59);
					dateend.setSeconds(59);
					dateSignRateStatisticsCriteria.setFieldValue('orderTime', datestart, 0);
					dateSignRateStatisticsCriteria.setFieldValue('orderTime',dateend, 1);
				},
				//客户
				btnCustomerExport: function(e){
					var fileName = '网点签收率统计.csv', data = dsDateSignRateStatistics.exportCsv(true, true);
					Utils.exportsGbkCSV(data, fileName);
					
				},
				//日期
				btnDateExport: function(e){
					var fileName = '网点签收率统计.csv', data = dsDateSignRateStatistics.exportCsv(true, true);
					Utils.exportsGbkCSV(data, fileName);
				}
				
		};
		

		var actions =  [
			{selector: '#btnCustomerQuery', evt:'click', func:events.btnCustomerQuery, actionCode: 'customerfeesstatistics_query'},
			{selector: '#btnCustomerClear', evt:'click', func:events.btnCustomerClear, actionCode: 'customerfeesstatistics_query'},
			{selector: '#btnCustomerExport', evt:'click', func:events.btnCustomerExport, actionCode: 'customerfeesstatistics_query'},
			
			{selector: '#btnDateQuery', evt:'click', func:events.btnDateQuery, actionCode: 'customerfeesstatistics_query'},
			{selector: '#btnDateClear', evt:'click', func:events.btnDateClear, actionCode: 'customerfeesstatistics_query'},
			{selector: '#btnDateExport', evt:'click', func:events.btnDateExport, actionCode: 'customerfeesstatistics_query'}
		];
		
		Utils.createAction('od_customerfeesstatistics', actions);
		
		
		/*模糊查询客户名称*/
		window.filterCustomer = function(lkds, inputValue) {
			var c = inputValue.substring(0, 1);
			if (c >= '0' && c <= '9') return 'customerCode';
			else return 'customerName';
		};	
	
	Utils.autoPageSize(100); 
	jslet.ui.install(null, parent.globalModule.pageDone);
	
});