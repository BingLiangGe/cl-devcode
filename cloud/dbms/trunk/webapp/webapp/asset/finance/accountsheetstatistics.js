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
		DataSet = require('./accountsheetstatistics-ds');
		var ENI = require('common').ENI;
		var BizCommonUtils = require("bizcommon").bizutils;
		// 构建Tab控件
		var tabPanel = Clui.createTabPanel();
		var menuId = Utils.request('menuId');
		//取得各个数据集
		var dsAccountSheetStatistics = DataSet.dsAccountSheetStatistics;     
		var accountSheetStatisticsCriteria = DataSet.accountSheetStatisticsCriteria;  
		
		var dsDateAccountSheetStatistics = DataSet.dsDateAccountSheetStatistics;  
		var dateAccountSheetStatisticsCriteria = DataSet.dateAccountSheetStatisticsCriteria;  
		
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
			accountSheetStatisticsCriteria.insertRecord();
			accountSheetStatisticsCriteria.setFieldValue('orderTime', startOrderTime, 0);
			accountSheetStatisticsCriteria.setFieldValue('orderTime',endOrderTime, 1);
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
			dateAccountSheetStatisticsCriteria.insertRecord();
			dateAccountSheetStatisticsCriteria.setFieldValue('orderTime', startOrderTimeDate, 0);
			dateAccountSheetStatisticsCriteria.setFieldValue('orderTime',endOrderTimeDate, 1);
		}
		
		/*网点业务*/
		dsAccountSheetStatistics.recordClass('com.chenlai.cloud.dms.accountsheet.entity.AccountSheetObj');
		dsAccountSheetStatistics.queryUrl('/cl-restapi/accountsheet/accountsheetstatistics/query.do');
		accountSheetStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		//设置网点默认日期
		setDefaultValueByBranch();
		
		/*日期业务*/
		dsDateAccountSheetStatistics.recordClass('com.chenlai.cloud.dms.accountsheet.entity.AccountSheetObj');
		dsDateAccountSheetStatistics.queryUrl('/cl-restapi/accountsheet/accountsheetstatistics/query.do');
		dateAccountSheetStatisticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		//设置日期业务默认时间
		setDefaultValueByDate();
		

		//加载订单明细
		dsOrderDetail.queryUrl('/cl-restapi/accountsheet/accountsheetstatistics/detailquery.do');
		
		// 2.加载网点时间账单明细
		var accountsheetDetailWin = Clui.createDialog({
			title: '账单明细',
			contentId: 'dateAccountSheetDialog',
			width: '80%',
	        height: '80%',
	        buttons:[]
		});
		
		/**
		 * 
		 * @obj 查询条件对象
		 */
		var dateTime = null;
		window.showAccountSheetDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =accountSheetStatisticsCriteria.getRecord();
			//1. 获取当前行数据
			var countDataObj = dsAccountSheetStatistics.getRecord();
			
			//2. 如果订单数据为0，就不查询明细数据
			if(countDataObj.cashVotes === 0){
				return;
			}
			//3. 设置查询条件
			//当前所属网点
			criteriaByOrderObj.dispatchBranch = countDataObj.branchCode;
			criteriaByOrderObj.createTimeStart = countDataObj.ordertTmeStart;
			criteriaByOrderObj.createTimeEnd=countDataObj.ordertTmeEnd;
			criteriaByOrderObj.queryType=countDataObj.queryType;
			criteriaByOrderObj.queryState=stateStr;
			branchAccountSheetDetail(criteriaByOrderObj);
		};
		
		/**
		 * 
		 * @obj 日期查询条件对象
		 */
		var dateTime = null;
		window.dateShowAccountSheetDetailWin = function(stateStr){
			var criteriaByOrderObj = {};
			var criteriaObj =dateAccountSheetStatisticsCriteria.getRecord();
			//1. 获取当前行数据
			var countDataObj = dsDateAccountSheetStatistics.getRecord();
			
			//2. 如果订单数据为0，就不查询明细数据
			if(countDataObj.cashVotes === 0){
				return;
			}
			//3. 设置查询条件
			criteriaByOrderObj.dispatchBranch = criteriaObj.dispatchBranch;
			criteriaByOrderObj.queryType=countDataObj.queryType;
			criteriaByOrderObj.queryState=stateStr;
			//获得年月日
			var dateTime = countDataObj.time;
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
			criteriaByOrderObj.createTimeStart = startOrderTime;
			criteriaByOrderObj.createTimeEnd=endOrderTime;
			branchAccountSheetDetail(criteriaByOrderObj);
		};
		
		
		//按网点查询明细
		function branchAccountSheetDetail(criteriaByOrderObj){
			$('body').showLoading();
			//4. 查询订单明细
			dsOrderDetail.query(criteriaByOrderObj).done(function(result){
				accountsheetDetailWin.show(); 
				$('body').hideLoading();
			}); 
		};
		
		
		
	 var events = {
			// 网点
		    btnCustomerQuery:function(){
		    	if(accountSheetStatisticsCriteria.confirm()) {
		    		var queryData = accountSheetStatisticsCriteria.getRecord();
		    		//获得查询条件日期
					dateTime = queryData.orderTime;
		    		var timeStart = accountSheetStatisticsCriteria.getFieldValue('orderTime',0).getTime();
					var timeEnd = accountSheetStatisticsCriteria.getFieldValue('orderTime',1).getTime();
					if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('账单时间查询跨度不能超过一个月！');
						return false;
					}else if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('账单时间查询跨度不能超过一个月！');
						return false;
					}else{
						$('body').showLoading();
						dsAccountSheetStatistics.query(accountSheetStatisticsCriteria.getRecord()).done(function(result){
							$('body').hideLoading();
						});
					}
				}
			},
			
			// 日期
			btnDateQuery:function(){
				
		    	if(dateAccountSheetStatisticsCriteria.confirm()) {
		    		var queryDispatchBranch = dateAccountSheetStatisticsCriteria.getRecord();
		    		dateDispatchBranch = queryDispatchBranch.dispatchBranch;
		    		var timeStart = dateAccountSheetStatisticsCriteria.getFieldValue('orderTime',0).getTime();
					var timeEnd = dateAccountSheetStatisticsCriteria.getFieldValue('orderTime',1).getTime();
					if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('账单时间查询跨度不能超过一个月！');
						return false;
					}else if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('账单时间查询跨度不能超过一个月！');
						return false;
					}else{
						$('body').showLoading();
						dsDateAccountSheetStatistics.query(dateAccountSheetStatisticsCriteria.getRecord()).done(function(result){
							$('body').hideLoading();
						});
					}
				}
			},
			
			// 网点
			btnCustomerClear:function(){
				accountSheetStatisticsCriteria.cancel();
				//设置网点业务默认时间
				setDefaultValueByBranch();
			},
			
			//日期
			btnDateClear:function(){
				dateAccountSheetStatisticsCriteria.cancel();
				//设置日期业务默认时间
				setDefaultValueByDate();
			},
			//网点
			btnCustomerExport: function(e){
				var fileName = '网点账单统计(按网点).xlsx', data = dsAccountSheetStatistics.exportCsv(true, true);
				ENI.exports(data, fileName);	
			},
			//日期
			btnDateExport: function(e){
				var fileName = '网点账单统计(按日期).xlsx', data = dsDateAccountSheetStatistics.exportCsv(true, true);
				ENI.exports(data, fileName);
			},
			//账单单明细按网点与时间
			btnBranchCashOrPosExport:function(e){
				//1. 打开模板选择窗口
				var fileName = '账单明细数据.xlsx', data = dsOrderDetail.exportCsv(true, true);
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
			//账单明细导出
			 //导出 网点账单明细业务
			{selector: '#btnAccountSheetExport', evt:'click', func:events.btnBranchCashOrPosExport, actionCode: 'query'},
			
		];
		
		BizCommonUtils.createAction('d_accountsheetstatistics', actions);
		
		Utils.autoPageSize(100);
		// 同步区，等待基础资料加载完才执行
		DataSet.synchronizer.done(function(){
			jslet.ui.install(null,function(){
				parent.globalModule.pageDone(menuId);
			});
		});
});