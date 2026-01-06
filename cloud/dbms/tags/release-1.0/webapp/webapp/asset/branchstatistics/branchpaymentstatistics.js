/**
 * Author: abin.ge
 * Date: 2015-08-20
 * 网点货款统计js
 * */
define(function(require){
		//引入jslet公共文件类
		var $ = require("$"),
		jslet = require("jslet-ui"),
		Clui = require('clui'),
		tabFldCfg=[],
		data=[],
		Utils = require('common').utils,
		DataSet = require('./branchpaymentstatistics-ds');
		var ENI = require('common').ENI;
		var BizCommonUtils = require("bizcommon").bizutils;
		// 构建Tab控件
		var tabPanel = Clui.createTabPanel();
		var menuId = Utils.request('menuId');
		//取得各个数据集
		var dsBranchPaymentStatistics = DataSet.dsBranchPaymentStatistics;
		var branchPaymentStatisticsCriteria = DataSet.branchPaymentStatisticsCriteria;
		
		var dsDateBranchPaymentStatistics = DataSet.dsDateBranchPaymentStatistics;
		var dateBranchPaymentStatisticsCriteria = DataSet.dateBranchPaymentStatisticsCriteria;
		
		//获取订单明细数据集
		var dsOrderDetail =DataSet.dsOrderDetail;
		
		
		/**
		 * 设置按网点查询条件的默认值
		 */
		function setDefaultValueByBranch(){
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
			branchPaymentStatisticsCriteria.insertRecord();
			branchPaymentStatisticsCriteria.setFieldValue('orderTime', startOrderTime, 0);
			branchPaymentStatisticsCriteria.setFieldValue('orderTime',endOrderTime, 1);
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
			dateBranchPaymentStatisticsCriteria.insertRecord();
			dateBranchPaymentStatisticsCriteria.setFieldValue('orderTime', startOrderTimeDate, 0);
			dateBranchPaymentStatisticsCriteria.setFieldValue('orderTime',endOrderTimeDate, 1);
		}
		
		/*网点业务*/
		dsBranchPaymentStatistics.recordClass('com.chenlai.cloud.dms.accountsheet.entity.BranchPaymentStatistics');
		dsBranchPaymentStatistics.queryUrl('/cl-restapi/collectionfee/branchpaymentstatistics/query.do');
		branchPaymentStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		//设置网点默认日期
		setDefaultValueByBranch();
		
		/*日期业务*/
		dsDateBranchPaymentStatistics.recordClass('com.chenlai.cloud.dms.accountsheet.entity.BranchPaymentStatistics');
		dsDateBranchPaymentStatistics.queryUrl('/cl-restapi/collectionfee/branchpaymentstatistics/query.do');
		dateBranchPaymentStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		//设置日期业务默认时间
		setDefaultValueByDate();
		

		//加载订单明细
		dsOrderDetail.queryUrl('/cl-restapi/order/detail/goodspaymentconllect/orderdetail.do');
		
		// 2.加载网点业   现金与POS订单明细
		var banchCashAndPosOrderDetailWin = Clui.createDialog({
			title: '订单明细',
			contentId: 'banchCashAndPosOrderDetailDialog',
			width: '80%',
	        height: '80%',
	        buttons:[]
		});
		
		/**
		 * 
		 * @obj 查询条件对象
		 */
		var dateTime = null;
		window.showBranchCashAndPosOrderDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =branchPaymentStatisticsCriteria.getRecord();
			//1. 获取当前行数据
			var countDataObj = dsBranchPaymentStatistics.getRecord();
			
			//2. 如果订单数据为0，就不查询明细数据
			if(countDataObj.cashVotes === 0){
				return;
			}
			//3. 设置查询条件
			//当前所属网点
			criteriaByOrderObj.dispatchBranch = countDataObj.dispatchBranch;
			criteriaByOrderObj.orderTime = dateTime;
			
			switch(stateStr){
				case 'TOTAL': 
					window.setTimeout(function(){
						//如果订单数据为0，就不查询明细数据
						if(countDataObj.totalVotes === 0){
							return;
						}
						branchCashAndPos(criteriaByOrderObj);
					});
				break;
				case 'CASH': 
					window.setTimeout(function(){
						//如果订单数据为0，就不查询明细数据
						if(countDataObj.cashVotes === 0){
							return;
						}
						//支付方式
						criteriaByOrderObj.payMethod = 1;
						branchCashAndPos(criteriaByOrderObj);
					});
				break;
				case 'POS': 
					window.setTimeout(function(){
						//如果订单数据为0，就不查询明细数据
						if(countDataObj.posVotes === 0){
							return;
						}
						//支付方式
						criteriaByOrderObj.payMethod = 3;
						branchCashAndPos(criteriaByOrderObj);
					});
				break;
			}
		};
		//按网点查询明细
		function branchCashAndPos(criteriaByOrderObj){
			$('body').showLoading();
			//4. 查询订单明细
			dsOrderDetail.query(criteriaByOrderObj).done(function(result){
				banchCashAndPosOrderDetailWin.show(); 
				$('body').hideLoading();
			}); 
		};
		
		// 2.加载日期业务   现金票数订单明细
		var dateCashAndPosOrderDetailWin = Clui.createDialog({
			title: '订单明细',
			contentId: 'dateCashAndPosOrderDetailDialog',
			width: '80%',
	        height: '80%',
	        buttons:[]
		});
		
		/**
		 * 
		 * @obj 查询条件对象
		 */
		var dateDispatchBranch = null;
		window.showDateCashAndPosOrderDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =dateBranchPaymentStatisticsCriteria.getRecord();
			//1. 获取当前行数据
			var countDataObj = dsDateBranchPaymentStatistics.getRecord();
			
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
			//订单时间
			criteriaByOrderObj.orderTime = orderTime;
			//获取查询条件当中的网点查询类型
			criteriaByOrderObj.dispatchBranch = dateDispatchBranch;
			criteriaByOrderObj.queryType = criteriaObj.queryType;;
			switch(stateStr){
				case 'TOTAL': 
					window.setTimeout(function(){
						//如果订单数据为0，就不查询明细数据
						if(countDataObj.totalVotes === 0){
							return;
						}
						dateCashAndPos(criteriaByOrderObj);
					});
				break;
				case 'CASH': 
					window.setTimeout(function(){
						//如果订单数据为0，就不查询明细数据
						if(countDataObj.cashVotes === 0){
							return;
						}
						//支付方式
						criteriaByOrderObj.payMethod = 1;
						dateCashAndPos(criteriaByOrderObj);
						
					});
				break;
				case 'POS': 
					window.setTimeout(function(){
						//如果订单数据为0，就不查询明细数据
						if(countDataObj.posVotes === 0){
							return;
						}
						//支付方式
						criteriaByOrderObj.payMethod = 3;
						dateCashAndPos(criteriaByOrderObj);
						
					});
				break;
			}
		}
		//按日期查询明细
		function dateCashAndPos(criteriaByOrderObj){
			$('body').showLoading();
			//4. 查询订单明细
			dsOrderDetail.query(criteriaByOrderObj).done(function(result){
				dateCashAndPosOrderDetailWin.show(); 
				$('body').hideLoading();
			});
		};
		
	 var events = {
			// 网点
		    btnCustomerQuery:function(){
		    	if(branchPaymentStatisticsCriteria.confirm()) {
		    		var queryData = branchPaymentStatisticsCriteria.getRecord();
		    		//获得查询条件日期
					dateTime = queryData.orderTime;
		    		var timeStart = branchPaymentStatisticsCriteria.getFieldValue('orderTime',0).getTime();
					var timeEnd = branchPaymentStatisticsCriteria.getFieldValue('orderTime',1).getTime();
					if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('订单时间查询跨度不能超过一个月！');
						return false;
					}else if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('订单时间查询跨度不能超过一个月！');
						return false;
					}else{
						$('body').showLoading();
						dsBranchPaymentStatistics.query(branchPaymentStatisticsCriteria.getRecord()).done(function(result){
							$('body').hideLoading();
						});
					}
				}
			},
			
			// 日期
			btnDateQuery:function(){
				
		    	if(dateBranchPaymentStatisticsCriteria.confirm()) {
		    		var queryDispatchBranch = dateBranchPaymentStatisticsCriteria.getRecord();
		    		dateDispatchBranch = queryDispatchBranch.dispatchBranch;
		    		var timeStart = dateBranchPaymentStatisticsCriteria.getFieldValue('orderTime',0).getTime();
					var timeEnd = dateBranchPaymentStatisticsCriteria.getFieldValue('orderTime',1).getTime();
					if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('订单时间查询跨度不能超过一个月！');
						return false;
					}else if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('订单时间查询跨度不能超过一个月！');
						return false;
					}else{
						$('body').showLoading();
						dsDateBranchPaymentStatistics.query(dateBranchPaymentStatisticsCriteria.getRecord()).done(function(result){
							$('body').hideLoading();
						});
					}
				}
			},
			
			// 网点
			btnCustomerClear:function(){
				branchPaymentStatisticsCriteria.cancel();
				//设置网点业务默认时间
				setDefaultValueByBranch();
			},
			
			//日期
			btnDateClear:function(){
				dateBranchPaymentStatisticsCriteria.cancel();
				//设置日期业务默认时间
				setDefaultValueByDate();
			},
			//网点
			btnCustomerExport: function(e){
				var fileName = '网点货款统计(按网点).xlsx', data = dsBranchPaymentStatistics.exportCsv(true, true);
				ENI.exports(data, fileName);	
			},
			//日期
			btnDateExport: function(e){
				var fileName = '网点货款统计(按日期).xlsx', data = dsDateBranchPaymentStatistics.exportCsv(true, true);
				ENI.exports(data, fileName);
			},
			//订单明细按网点现金与POS
			btnBranchCashOrPosExport:function(e){
				//1. 打开模板选择窗口
				var fileName = '订单明细数据.xlsx', data = dsOrderDetail.exportCsv(true, true);
				ENI.exports(data, fileName);
			},
			
			//订单明细 日期业务 现金与POS
			btnDateCashOrPostExport:function(e){
				//1. 打开模板选择窗口
				var fileName = '订单明细数据.xlsx', data = dsOrderDetail.exportCsv(true, true);
				ENI.exports(data, fileName);
			},
		};
		

		var actions =  [
			{selector: '#btnCustomerQuery', evt:'click', func:events.btnCustomerQuery, actionCode: 'query'},
			{selector: '#btnCustomerClear', evt:'click', func:events.btnCustomerClear, actionCode: 'query'},
			{selector: '#btnCustomerExport', evt:'click', func:events.btnCustomerExport, actionCode: 'query'},
			
			{selector: '#btnDateQuery', evt:'click', func:events.btnDateQuery, actionCode: 'query'},
			{selector: '#btnDateClear', evt:'click', func:events.btnDateClear, actionCode: 'query'},
			{selector: '#btnDateExport', evt:'click', func:events.btnDateExport, actionCode: 'query'},
			//订单明细导出
			 //导出 网点业务
			{selector: '#btnBranchCashOrPosExport', evt:'click', func:events.btnBranchCashOrPosExport, actionCode: 'query'},
			
			//导出 日期业务
			{selector: '#btnDateCashOrPostExport', evt:'click', func:events.btnDateCashOrPostExport, actionCode: 'query'},
		];
		
		BizCommonUtils.createAction('d_branchpaymentstatistics', actions);
		Utils.autoPageSize(100); 
		
		// 同步区，等待基础资料加载完才执行
		DataSet.synchronizer.done(function(){
			jslet.ui.install(null,function(){
				parent.globalModule.pageDone(menuId);
			});
		});
});