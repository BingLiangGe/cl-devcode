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
		Clui = require('clui'),
		data=[],
		Utils = require('common').utils,
		DataSet = require('./customerpaymentstatistics-ds');
		var ENI = require('common').ENI;
		var BizCommonUtils = require("bizcommon").bizutils;	
		// 构建Tab控件
		var tabPanel = Clui.createTabPanel();
		var menuId = Utils.request('menuId');
		//获取各个数据集
		var dsCustomerPaymentStatistics = DataSet.dsCustomerPaymentStatistics;
		var customerPaymentStatisticsCriteria = DataSet.customerPaymentStatisticsCriteria;
		
		var dsDatePaymentStatistics = DataSet.dsDatePaymentStatistics;
		var datePaymentStatisticsCriteria = DataSet.datePaymentStatisticsCriteria;
		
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
			customerPaymentStatisticsCriteria.insertRecord();
			customerPaymentStatisticsCriteria.setFieldValue('orderTime', startOrderTime, 0);
			customerPaymentStatisticsCriteria.setFieldValue('orderTime',endOrderTime, 1);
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
			datePaymentStatisticsCriteria.insertRecord();
			datePaymentStatisticsCriteria.setFieldValue('orderTime', startOrderTimeDate, 0);
			datePaymentStatisticsCriteria.setFieldValue('orderTime',endOrderTimeDate, 1);
		}
		
		//客户业务
		dsCustomerPaymentStatistics.recordClass('com.chenlai.cloud.dms.order.entity.Order');
		dsCustomerPaymentStatistics.queryUrl('/cl-restapi/order/customerpaymentstatistics/query.do');
		customerPaymentStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		//设置默认时间
		setDefaultValueByCustomer();
  
		//日期业务
		dsDatePaymentStatistics.recordClass('com.chenlai.cloud.dms.order.entity.Order');
		dsDatePaymentStatistics.queryUrl('/cl-restapi/order/customerpaymentstatistics/query.do');
		datePaymentStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		//设置默认时间
		setDefaultValueByDate();
		
		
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
						//设置支付方式(现金)
						criteriaByOrderObj.payMethod = 1;
						criteriaByOrderObj.notPaymentGoods = true;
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
						//设置支付方式(pos)
						criteriaByOrderObj.payMethod = 3;
						criteriaByOrderObj.notPaymentGoods = true;
						//4. 查询订单明细
						customerPostVotesOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
						customerPostVotesOrderDetailWin.show(); 
					});
					break;
			}
		}
		
		// 1,加载客户业务票数合计
		var CustomerCashVotesAndPostVotesOrderDetailDialog = require('orderdetaildialog');
		var customerCashVotesAndPostVotesOrderDetailDialog = new CustomerCashVotesAndPostVotesOrderDetailDialog({root: "#customerCashVotesAndPostVotesOrderDetailWin"});
		
		// 2. 客户业务票数合计
		var customerCashVotesAndPostVotesOrderDetailWin = Clui.createDialog({
			title: '订单明细',
			contentId: 'customerCashVotesAndPostVotesOrderDetailDialog',
			width: '80%',
	        height: '80%',
	        buttons:[]
		});
		
		
		/**
		 * 
		 * @obj 查询条件对象
		 */
		window.showCustomerCashVotesAndPostVotesOrderDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =customerPaymentStatisticsCriteria.getRecord();
			
			switch(stateStr){
				case 'ORDER': 
					window.setTimeout(function(){
						//1. 获取当前行数据
						var countDataObj = dsCustomerPaymentStatistics.getRecord();
						
						//2. 如果订单数据为0，就不查询明细数据
						if(countDataObj.totalVotes === 0){
							return;
						}
					    var senderCustomerId = countDataObj.senderCustomerId;
						criteriaByOrderObj.senderCustomerId= senderCustomerId;
						criteriaByOrderObj.createTime = criteriaObj.orderTime;
						criteriaByOrderObj.notPaymentGoods = true;
						//4. 查询订单明细
						customerCashVotesAndPostVotesOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
						customerCashVotesAndPostVotesOrderDetailWin.show(); 
					});
					break;
			}
		}
		
		// 1,加载日期业务  现金票数明细
		var DateCashVotesOrderDetailDialog = require('orderdetaildialog');
		var dateCashVotesOrderDetailDialog = new DateCashVotesOrderDetailDialog({root: "#dateCashVotesOrderDetailWin"});
		
		//    现金票数明细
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
						//查询条件客户名称
						criteriaByOrderObj.senderCustomerId= criteriaObj.senderCustomerId;
						criteriaByOrderObj.createTime = orderTime;
						//设置支付方式(现金)
						criteriaByOrderObj.payMethod = 1;
						criteriaByOrderObj.notPaymentGoods = true;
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
						//查询条件客户名称
						criteriaByOrderObj.senderCustomerId= criteriaObj.senderCustomerId;
						criteriaByOrderObj.createTime = orderTime;
						//设置支付方式(pos)
						criteriaByOrderObj.payMethod = 3;
						criteriaByOrderObj.notPaymentGoods = true;
						//4. 查询订单明细
						datePostVotesOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
						datePostVotesOrderDetailWin.show(); 
					});
					break;
			}
		}
		
		
		//1,日期业务票数合计
		var DateCashVotesAndPostVotesOrderDetailDialog = require('orderdetaildialog');
		var dateCashVotesAndPostVotesOrderDetailDialog = new DateCashVotesAndPostVotesOrderDetailDialog({root: "#dateCashVotesAndPostVotesOrderDetailWin"});
		
		// 2. 日期业务票数合计
		var dateCashVotesAndPostVotesOrderDetailWin = Clui.createDialog({
			title: '订单明细',
			contentId: 'dateCashVotesAndPostVotesOrderDetailDialog',
			width: '80%',
	        height: '80%',
	        buttons:[]
		});
		
		
		/**
		 * 
		 * @obj 查询条件对象
		 */
		window.showDateCashVotesAndPostVotesOrderDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =datePaymentStatisticsCriteria.getRecord();
			
			switch(stateStr){
				case 'ORDER': 
					window.setTimeout(function(){
						//1. 获取当前行数据
						var countDataObj = dsDatePaymentStatistics.getRecord();
						
						//2. 如果订单数据为0，就不查询明细数据
						if(countDataObj.totalVotes === 0){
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
						//查询条件客户名称
						criteriaByOrderObj.senderCustomerId= criteriaObj.senderCustomerId;
						criteriaByOrderObj.createTime = orderTime;
						criteriaByOrderObj.notPaymentGoods = true;
						//4. 查询订单明细
						dateCashVotesAndPostVotesOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
						dateCashVotesAndPostVotesOrderDetailWin.show(); 
					});
					break;
			}
		}
		
		 var events = {
					// 客户
				    btnCustomerQuery:function(){
				    	 if(customerPaymentStatisticsCriteria.confirm()) {
							var timeStart = customerPaymentStatisticsCriteria.getFieldValue('orderTime',0).getTime();
							var timeEnd = customerPaymentStatisticsCriteria.getFieldValue('orderTime',1).getTime();
							if((timeEnd - timeStart)/(1000*60*60*24) > 31){
								Clui.show('订单时间查询跨度不能超过一个月！');
								return false;
							}else{
								$('body').showLoading();
								dsCustomerPaymentStatistics.query(customerPaymentStatisticsCriteria.getRecord()).done(function(result){
									$('body').hideLoading();
								});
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
					if(datePaymentStatisticsCriteria.confirm()) {
							var timeStart = datePaymentStatisticsCriteria.getFieldValue('orderTime',0).getTime();
							var timeEnd = datePaymentStatisticsCriteria.getFieldValue('orderTime',1).getTime();
							if((timeEnd - timeStart)/(1000*60*60*24) > 31){
								Clui.show('订单时间查询跨度不能超过一个月！');
								return false;
							}else{
								$('body').showLoading();
								dsDatePaymentStatistics.query(datePaymentStatisticsCriteria.getRecord()).done(function(result){
									$('body').hideLoading();
								});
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
						//默认时间
						setDefaultValueByCustomer();
					},
					
					//日期
					btnDateClear:function(){
						datePaymentStatisticsCriteria.cancel();
						//设置默认时间
						setDefaultValueByDate();
						
					},
					//客户
					btnCustomerExport: function(e){
						var fileName = '客户货款统计.xlsx', data = dsCustomerPaymentStatistics.exportCsv(true, true);
						ENI.exports(data, fileName);
						
					},
					//日期
					btnDateExport: function(e){
						var fileName = '客户货款统计.xlsx', data = dsDatePaymentStatistics.exportCsv(true, true);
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
			
			BizCommonUtils.createAction('d_customerpaymentstatistics', actions);
			
			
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