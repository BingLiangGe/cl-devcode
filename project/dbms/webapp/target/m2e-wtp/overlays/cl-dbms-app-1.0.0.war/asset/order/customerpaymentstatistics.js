/**
 * Title: customerpaymentstatistics  
 * Author: abin.ge
 * Date: 2015-08-20
 * 客户货款统计 -js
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
		DataSet = require('./customerpaymentstatistics-ds');
		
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
		var dsCustomerPaymentStatistics = DataSet.dsCustomerPaymentStatistics;
		dsCustomerPaymentStatistics.recordClass('com.chenlai.cloud.dms.order.entity.Order');
		dsCustomerPaymentStatistics.queryUrl('/cl-restapi/order/customerpaymentstatistics/query.do');
		
		

		var customerPaymentStatisticsCriteria  = DataSet.customerPaymentStatisticsCriteria;
		customerPaymentStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		customerPaymentStatisticsCriteria.insertRecord();
		customerPaymentStatisticsCriteria.setFieldValue('orderTime', datestart, 0);
		customerPaymentStatisticsCriteria.setFieldValue('orderTime',dateend, 1);
		
		/***********客户业务end************/
		
		
		
		/***********日期业务start**************************************************/
		
		var dsDatePaymentStatistics  = DataSet.dsDatePaymentStatistics;
		dsDatePaymentStatistics.recordClass('com.chenlai.cloud.dms.order.entity.Order');
		dsDatePaymentStatistics.queryUrl('/cl-restapi/order/customerpaymentstatistics/query.do');
		
		
		var datePaymentStatisticsCriteria  = DataSet.datePaymentStatisticsCriteria;
		datePaymentStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		datePaymentStatisticsCriteria.insertRecord();
		datePaymentStatisticsCriteria.setFieldValue('orderTime', datestart, 0);
		datePaymentStatisticsCriteria.setFieldValue('orderTime',dateend, 1);
		
		/***********日期业务end*********************************************/
		
		
		// 1,加载客户业务  现金票数明细
		var CustomerCashVotesOrderDetailDialog = require('orderdetaildialog');
		var customerCashVotesOrderDetailDialog = new CustomerCashVotesOrderDetailDialog({root: "#customerCashVotesOrderDetailWin"});
		
		// 2. 客户业务 现金票数明细
		var customerCashVotesOrderDetailWin = Clui.createDialog({
			title: '订单明细',
			contentId: 'customerCashVotesOrderDetailDialog',
			width: '80%',
	        height: '80%',
	        buttons:[]
		});
		
		/**
		 * 
		 * @obj 查询条件对象
		 */
		window.showCustomerCashVotesOrderDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =customerPaymentStatisticsCriteria.getRecord();
			
			switch(stateStr){
				case 'ORDER': 
					window.setTimeout(function(){
						//1. 获取当前行数据
						var countDataObj = dsCustomerPaymentStatistics.getRecord();
						
						//2. 如果订单数据为0，就不查询明细数据
						if(countDataObj.cashVotes === 0){
							return;
						}
						//3. 设置查询条件
					    var senderCustomerId = countDataObj.senderCustomerId;
						criteriaByOrderObj.senderCustomerId= senderCustomerId;
						criteriaByOrderObj.createTime = criteriaObj.orderTime;
						criteriaByOrderObj.createBranchCode = countDataObj.createBranchCode;
						//设置支付方式(现金)
						criteriaByOrderObj.payMethod = 1;
						//4. 查询订单明细
						customerCashVotesOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
						customerCashVotesOrderDetailWin.show(); 
					});
					break;
			}
		}
		
		
		
		
		// 1,加载客户业务  pos票数明细
		var CustomerPostVotesOrderDetailDialog = require('orderdetaildialog');
		var customerPostVotesOrderDetailDialog = new CustomerPostVotesOrderDetailDialog({root: "#customerPostVotesOrderDetailWin"});
		
		// 2. 客户业务  pos票数明细
		var customerPostVotesOrderDetailWin = Clui.createDialog({
			title: '订单明细',
			contentId: 'customerPostVotesOrderDetailDialog',
			width: '80%',
	        height: '80%',
	        buttons:[]
		});
		
		
		/**
		 * 
		 * @obj 查询条件对象
		 */
		window.showCustomerPostVotesOrderDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =customerPaymentStatisticsCriteria.getRecord();
			
			switch(stateStr){
				case 'ORDER': 
					window.setTimeout(function(){
						//1. 获取当前行数据
						var countDataObj = dsCustomerPaymentStatistics.getRecord();
						
						//2. 如果订单数据为0，就不查询明细数据
						if(countDataObj.postVotes === 0){
							return;
						}
						//3. 设置查询条件
					    var senderCustomerId = countDataObj.senderCustomerId;
						criteriaByOrderObj.senderCustomerId= senderCustomerId;
						criteriaByOrderObj.createTime = criteriaObj.orderTime;
						criteriaByOrderObj.createBranchCode = countDataObj.createBranchCode;
						//设置支付方式(pos)
						criteriaByOrderObj.payMethod = 3;
						//4. 查询订单明细
						customerPostVotesOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
						customerPostVotesOrderDetailWin.show(); 
					});
					break;
			}
		}
		
		
		
		// 1,加载日期业务  现金票数明细
		var DateCashVotesOrderDetailDialog = require('orderdetaildialog');
		var dateCashVotesOrderDetailDialog = new DateCashVotesOrderDetailDialog({root: "#dateCashVotesOrderDetailWin"});
		
		// 2. 客户业务   现金票数明细
		var dateCashVotesOrderDetailWin = Clui.createDialog({
			title: '订单明细',
			contentId: 'dateCashVotesOrderDetailDialog',
			width: '80%',
	        height: '80%',
	        buttons:[]
		});
		
		
		/**
		 * 
		 * @obj 查询条件对象
		 */
		window.showDateCashVotesOrderDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =datePaymentStatisticsCriteria.getRecord();
			
			switch(stateStr){
				case 'ORDER': 
					window.setTimeout(function(){
						//1. 获取当前行数据
						var countDataObj = dsDatePaymentStatistics.getRecord();
						
						//2. 如果订单数据为0，就不查询明细数据
						if(countDataObj.cashVotes === 0){
							return;
						}
						//3. 设置查询条件
					    var senderCustomerId = countDataObj.senderCustomerId;
						criteriaByOrderObj.senderCustomerId= senderCustomerId;
						criteriaByOrderObj.createTime = criteriaObj.orderTime;
						criteriaByOrderObj.createBranchCode = countDataObj.createBranchCode;
						//设置支付方式(现金)
						criteriaByOrderObj.payMethod = 1;
						//4. 查询订单明细
						dateCashVotesOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
						dateCashVotesOrderDetailWin.show(); 
					});
					break;
			}
		}
		
		// 1,加载日期业务  pos票数明细
		var DatePostVotesOrderDetailDialog = require('orderdetaildialog');
		var datePostVotesOrderDetailDialog = new DatePostVotesOrderDetailDialog({root: "#datePostVotesOrderDetailWin"});
		
		// 2. 客户业务   pos票数明细
		var datePostVotesOrderDetailWin = Clui.createDialog({
			title: '订单明细',
			contentId: 'datePostVotesOrderDetailDialog',
			width: '80%',
	        height: '80%',
	        buttons:[]
		});
		
		
		/**
		 * 
		 * @obj 查询条件对象
		 */
		window.showDatePostVotesOrderDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =datePaymentStatisticsCriteria.getRecord();
			
			switch(stateStr){
				case 'ORDER': 
					window.setTimeout(function(){
						//1. 获取当前行数据
						var countDataObj = dsDatePaymentStatistics.getRecord();
						
						//2. 如果订单数据为0，就不查询明细数据
						if(countDataObj.postVotes === 0){
							return;
						}
						//3. 设置查询条件
					    var senderCustomerId = countDataObj.senderCustomerId;
						criteriaByOrderObj.senderCustomerId= senderCustomerId;
						criteriaByOrderObj.createTime = criteriaObj.orderTime;
						criteriaByOrderObj.createBranchCode = countDataObj.createBranchCode;
						//设置支付方式(pos)
						criteriaByOrderObj.payMethod = 3;
						//4. 查询订单明细
						datePostVotesOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
						datePostVotesOrderDetailWin.show(); 
					});
					break;
			}
		}
		
		 var events = {
					
					// 客户
				    btnCustomerQuery:function(){
				    	if(customerPaymentStatisticsCriteria.getFieldValue('senderCustomerId') != null){
				    		dsCustomerPaymentStatistics.query({senderCustomerId: customerPaymentStatisticsCriteria.getFieldValue('senderCustomerId')});
						//2. 如果编号为空，就按其它条件查询，时间必须要填写
						}else if(customerPaymentStatisticsCriteria.confirm()) {
							var timeStart = customerPaymentStatisticsCriteria.getFieldValue('orderTime',0).getTime();
							var timeEnd = customerPaymentStatisticsCriteria.getFieldValue('orderTime',1).getTime();
							if((timeEnd - timeStart)/(1000*60*60*24) > 31){
								Clui.show('订单时间查询跨度不能超过一个月！');
								return false;
							}else{
								dsCustomerPaymentStatistics.query(customerPaymentStatisticsCriteria.getRecord());
							}
						}else {
							var timeStart = customerPaymentStatisticsCriteria.getFieldValue('orderTime',0).getTime();
							var timeEnd = customerPaymentStatisticsCriteria.getFieldValue('orderTime',1).getTime();
							if(timeEnd < timeStart){
								Clui.show('查询的开始时间不能大于结束时间');
								return false;
							}
						}
				    	
				    	
					},
					
					// 日期
					btnDateQuery:function(){
						
						if(datePaymentStatisticsCriteria.getFieldValue('senderCustomerId') != null){
							dsDatePaymentStatistics.query({senderCustomerId: datePaymentStatisticsCriteria.getFieldValue('senderCustomerId')});
						//2. 如果编号为空，就按其它条件查询，时间必须要填写
						}else if(datePaymentStatisticsCriteria.confirm()) {
							var timeStart = datePaymentStatisticsCriteria.getFieldValue('orderTime',0).getTime();
							var timeEnd = datePaymentStatisticsCriteria.getFieldValue('orderTime',1).getTime();
							if((timeEnd - timeStart)/(1000*60*60*24) > 31){
								Clui.show('订单时间查询跨度不能超过一个月！');
								return false;
							}else{
								dsDatePaymentStatistics.query(datePaymentStatisticsCriteria.getRecord());
							}
						}else {
							var timeStart = datePaymentStatisticsCriteria.getFieldValue('orderTime',0).getTime();
							var timeEnd = datePaymentStatisticsCriteria.getFieldValue('orderTime',1).getTime();
							if(timeEnd < timeStart){
								Clui.show('查询的开始时间不能大于结束时间');
								return false;
							}
						}
					},
					
					// 客户
					btnCustomerClear:function(){
						customerPaymentStatisticsCriteria.cancel();
						customerPaymentStatisticsCriteria.insertRecord();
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
						customerPaymentStatisticsCriteria.setFieldValue('orderTime', datestart, 0);
						customerPaymentStatisticsCriteria.setFieldValue('orderTime',dateend, 1);
					},
					
					//日期
					btnDateClear:function(){
						datePaymentStatisticsCriteria.cancel();
						datePaymentStatisticsCriteria.insertRecord();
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
						datePaymentStatisticsCriteria.setFieldValue('orderTime', datestart, 0);
						datePaymentStatisticsCriteria.setFieldValue('orderTime',dateend, 1);
					},
					//客户
					btnCustomerExport: function(e){
						var fileName = '客户货款统计.csv', data = dsCustomerPaymentStatistics.exportCsv(true, true);
						Utils.exportsGbkCSV(data, fileName);
						
					},
					//日期
					btnDateExport: function(e){
						var fileName = '客户货款统计.csv', data = dsDatePaymentStatistics.exportCsv(true, true);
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