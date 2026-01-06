/**
 * Author: abin.ge
 * Date: 2015-08-20
 * 网点货款统计js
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
		DataSet = require('./branchpaymentstatistics-ds');
		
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
		
		
		/*网点业务*/
		var dsBranchPaymentStatistics = DataSet.dsBranchPaymentStatistics;
		dsBranchPaymentStatistics.recordClass('com.chenlai.cloud.dms.accountsheet.entity.BranchPaymentStatistics');
		dsBranchPaymentStatistics.queryUrl('/cl-restapi/accountsheet/branchpaymentstatistics/query.do');
		
		var branchPaymentStatisticsCriteria  = DataSet.branchPaymentStatisticsCriteria;
		branchPaymentStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		branchPaymentStatisticsCriteria.insertRecord();
		branchPaymentStatisticsCriteria.setFieldValue('orderTime', datestart, 0);
		branchPaymentStatisticsCriteria.setFieldValue('orderTime',dateend, 1);
		
		/*日期业务*/
		var dsDateBranchPaymentStatistics  = DataSet.dsDateBranchPaymentStatistics;
		dsDateBranchPaymentStatistics.recordClass('com.chenlai.cloud.dms.accountsheet.entity.BranchPaymentStatistics');
		dsDateBranchPaymentStatistics.queryUrl('/cl-restapi/accountsheet/branchpaymentstatistics/query.do');
		
		
		var dateBranchPaymentStatisticsCriteria  = DataSet.dateBranchPaymentStatisticsCriteria;
		dateBranchPaymentStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		dateBranchPaymentStatisticsCriteria.insertRecord();
		dateBranchPaymentStatisticsCriteria.setFieldValue('orderTime', datestart, 0);
		dateBranchPaymentStatisticsCriteria.setFieldValue('orderTime',dateend, 1);
		
		

		//一 1,加载网点业务  现金票数订单明细
		var BranchCashVotesOrderDetailDialog = require('orderdetaildialog');
		var branchCashVotesOrderDetailDialog = new BranchCashVotesOrderDetailDialog({root: "#branchCashVotesOrderDetailWin"});
		
		// 2.加载网点业   现金票数订单明细
		var branchCashVotesOrderDetailWin = Clui.createDialog({
			title: '订单明细',
			contentId: 'branchCashVotesOrderDetailDialog',
			width: '80%',
	        height: '80%',
	        buttons:[]
		});
		
		/**
		 * 
		 * @obj 查询条件对象
		 */
		window.showBranchCashVotesOrderDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =branchPaymentStatisticsCriteria.getRecord();
			
			switch(stateStr){
				case 'ORDER': 
					window.setTimeout(function(){
						//1. 获取当前行数据
						var countDataObj = dsBranchPaymentStatistics.getRecord();
						
						//2. 如果订单数据为0，就不查询明细数据
						if(countDataObj.cashVotes === 0){
							return;
						}
						//3. 设置查询条件
					    var senderCustomerId = countDataObj.senderBranch;
						criteriaByOrderObj.senderCustomerId= senderCustomerId;
						criteriaByOrderObj.createTime = criteriaObj.orderTime;
						criteriaByOrderObj.payMethod = 1;
						//4. 查询订单明细
						branchCashVotesOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
						branchCashVotesOrderDetailWin.show(); 
					});
					break;
			}
		}
		
		
		//二 1,加载网点业务  pos票数订单明细
		var BranchPostVotesOrderDetailDialog = require('orderdetaildialog');
		var branchPostVotesOrderDetailDialog = new BranchPostVotesOrderDetailDialog({root: "#branchPostVotesOrderDetailWin"});
		
		// 2.加载网点业   pos票数订单明细
		var branchPostVotesOrderDetailWin = Clui.createDialog({
			title: '订单明细',
			contentId: 'branchPostVotesOrderDetailDialog',
			width: '80%',
	        height: '80%',
	        buttons:[]
		});
		
		/**
		 * 
		 * @obj 查询条件对象
		 */
		window.showBranchPostVotesOrderDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =branchPaymentStatisticsCriteria.getRecord();
			
			switch(stateStr){
				case 'ORDER': 
					window.setTimeout(function(){
						//1. 获取当前行数据
						var countDataObj = dsBranchPaymentStatistics.getRecord();
						
						//2. 如果订单数据为0，就不查询明细数据
						if(countDataObj.postVotes === 0){
							return;
						}
						//3. 设置查询条件
					    var senderCustomerId = countDataObj.senderBranch;
						criteriaByOrderObj.senderCustomerId= senderCustomerId;
						criteriaByOrderObj.createTime = criteriaObj.orderTime;
						criteriaByOrderObj.payMethod = 3;
						//4. 查询订单明细
						branchPostVotesOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
						branchPostVotesOrderDetailWin.show(); 
					});
					break;
			}
		}
		
		

		//三 1,加载日期业务  现金票数订单明细
		var DatePostVotesOrderDetailDialog = require('orderdetaildialog');
		var datePostVotesOrderDetailDialog = new DatePostVotesOrderDetailDialog({root: "#datePostVotesOrderDetailWin"});
		
		// 2.加载日期业务   现金票数订单明细
		var dateCashVotesOrderDetailWin = Clui.createDialog({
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
		window.showDateCashVotesOrderDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =dateBranchPaymentStatisticsCriteria.getRecord();
			
			switch(stateStr){
				case 'ORDER': 
					window.setTimeout(function(){
						//1. 获取当前行数据
						var countDataObj = dsDateBranchPaymentStatistics.getRecord();
						
						//2. 如果订单数据为0，就不查询明细数据
						if(countDataObj.cashVotes === 0){
							return;
						}
						//3. 设置查询条件
						 var senderCustomerId = countDataObj.senderBranch;
							criteriaByOrderObj.senderCustomerId= senderCustomerId;
							criteriaByOrderObj.createTime = criteriaObj.orderTime;
							criteriaByOrderObj.payMethod = 1;
						//4. 查询订单明细
						datePostVotesOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
						dateCashVotesOrderDetailWin.show(); 
					});
					break;
			}
		}
		
		
		//四1,加载日期业务  pos票数订单明细
		var DateCashVotesOrderDetailDialog = require('orderdetaildialog');
		var dateCashVotesOrderDetailDialog = new DateCashVotesOrderDetailDialog({root: "#dateCashVotesOrderDetailWin"});
		
		// 2.加载日期业务   pos票数订单明细
		var datePostVotesOrderDetailWin = Clui.createDialog({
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
		window.showDatePostVotesOrderDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =dateBranchPaymentStatisticsCriteria.getRecord();
			
			switch(stateStr){
				case 'ORDER': 
					window.setTimeout(function(){
						//1. 获取当前行数据
						var countDataObj = dsDateBranchPaymentStatistics.getRecord();
						
						//2. 如果订单数据为0，就不查询明细数据
						if(countDataObj.postVotes === 0){
							return;
						}
						//3. 设置查询条件
						 var senderCustomerId = countDataObj.senderBranch;
							criteriaByOrderObj.senderCustomerId= senderCustomerId;
							criteriaByOrderObj.createTime = criteriaObj.orderTime;
							criteriaByOrderObj.payMethod = 3;
						//4. 查询订单明细
						dateCashVotesOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
						dateCashVotesOrderDetailWin.show(); 
					});
					break;
			}
		}
		
		
		 var events = {
					// 网点
				    btnCustomerQuery:function(){
				    	if(branchPaymentStatisticsCriteria.getFieldValue('receiverBranch') != null){
				    		dsBranchPaymentStatistics.query({receiverBranch: branchPaymentStatisticsCriteria.getFieldValue('receiverBranch')});
						//2. 如果编号为空，就按其它条件查询，时间必须要填写
						}else if(branchPaymentStatisticsCriteria.confirm()) {
							var timeStart = branchPaymentStatisticsCriteria.getFieldValue('orderTime',0).getTime();
							var timeEnd = branchPaymentStatisticsCriteria.getFieldValue('orderTime',1).getTime();
							if((timeEnd - timeStart)/(1000*60*60*24) > 31){
								Clui.show('订单时间查询跨度不能超过一个月！');
								return false;
							}else{
								dsBranchPaymentStatistics.query(branchPaymentStatisticsCriteria.getRecord());
							}
						}else {
							var timeStart = branchPaymentStatisticsCriteria.getFieldValue('orderTime',0).getTime();
							var timeEnd = branchPaymentStatisticsCriteria.getFieldValue('orderTime',1).getTime();
							if(timeEnd < timeStart){
								Clui.show('查询的开始时间不能大于结束时间');
								return false;
							}
						}
					},
					
					// 日期
					btnDateQuery:function(){
						if(dateBranchPaymentStatisticsCriteria.getFieldValue('receiverBranch') != null){
							dsDateBranchPaymentStatistics.query({receiverBranch: dateBranchPaymentStatisticsCriteria.getFieldValue('receiverBranch')});
						//2. 如果编号为空，就按其它条件查询，时间必须要填写
						}else if(branchPaymentStatisticsCriteria.confirm()) {
							var timeStart = dateBranchPaymentStatisticsCriteria.getFieldValue('orderTime',0).getTime();
							var timeEnd = dateBranchPaymentStatisticsCriteria.getFieldValue('orderTime',1).getTime();
							if((timeEnd - timeStart)/(1000*60*60*24) > 31){
								Clui.show('订单时间查询跨度不能超过一个月！');
								return false;
							}else{
								dsDateBranchPaymentStatistics.query(dateBranchPaymentStatisticsCriteria.getRecord());
							}
						}else {
							var timeStart = dateBranchPaymentStatisticsCriteria.getFieldValue('orderTime',0).getTime();
							var timeEnd = dateBranchPaymentStatisticsCriteria.getFieldValue('orderTime',1).getTime();
							if(timeEnd < timeStart){
								Clui.show('查询的开始时间不能大于结束时间');
								return false;
							}
						}
						
					},
					// 网点
					btnCustomerClear:function(){
						branchPaymentStatisticsCriteria.cancel();
						branchPaymentStatisticsCriteria.insertRecord();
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
						branchPaymentStatisticsCriteria.setFieldValue('orderTime', datestart, 0);
						branchPaymentStatisticsCriteria.setFieldValue('orderTime',dateend, 1);
					},
					
					//日期
					btnDateClear:function(){
						dateBranchPaymentStatisticsCriteria.cancel();
						dateBranchPaymentStatisticsCriteria.insertRecord();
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
						dateBranchPaymentStatisticsCriteria.setFieldValue('orderTime', datestart, 0);
						dateBranchPaymentStatisticsCriteria.setFieldValue('orderTime',dateend, 1);
					},
					//网点
					btnCustomerExport: function(e){
						var fileName = '网点货款统计.csv', data = dsBranchPaymentStatistics.exportCsv(true, true);
						Utils.exportsGbkCSV(data, fileName);	
					},
					//日期
					btnDateExport: function(e){
						var fileName = '网点货款统计.csv', data = dsDateBranchPaymentStatistics.exportCsv(true, true);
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
		Utils.autoPageSize(100); 
		jslet.ui.install(null, parent.globalModule.pageDone);
});