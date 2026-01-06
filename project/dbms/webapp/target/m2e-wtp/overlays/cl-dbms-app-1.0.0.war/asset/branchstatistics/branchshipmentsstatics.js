/**
 * Author: abin.ge
 * Date: 2015-08-20
 * 网点货量统计 -js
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
	DataSet = require('./branchshipmentsstatics-ds');
	
	// 构建Tab控件
	var tabPanel = Clui.createTabPanel();
	
	/***********客户业务start************/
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
	
	
	
	
	var dsBranchShipmentsStatics =  DataSet.dsBranchShipmentsStatics;
	dsBranchShipmentsStatics.recordClass('com.chenlai.cloud.dms.accountsheet.entity.BranchShipmentsStatics');
	dsBranchShipmentsStatics.queryUrl('/cl-restapi/accountsheet/branchshipmentsstatics/query.do');
	
	

	var branchShipmentsStaticsCriteria  = DataSet.branchShipmentsStaticsCriteria;
	branchShipmentsStaticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	branchShipmentsStaticsCriteria.insertRecord();
	branchShipmentsStaticsCriteria.setFieldValue('orderTime', datestart, 0);
	branchShipmentsStaticsCriteria.setFieldValue('orderTime',dateend, 1);
	
	
	
	
	
	var dsDateBranchShipmentsStatics  = DataSet.dsDateBranchShipmentsStatics;
	dsDateBranchShipmentsStatics.recordClass('com.chenlai.cloud.dms.accountsheet.entity.BranchShipmentsStatics');
	dsDateBranchShipmentsStatics.queryUrl('/cl-restapi/accountsheet/branchshipmentsstatics/query.do');
	
	
	var dateBranchShipmentsStaticsCriteria  = DataSet.dateBranchShipmentsStaticsCriteria;
	dateBranchShipmentsStaticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dateBranchShipmentsStaticsCriteria.insertRecord();
	dateBranchShipmentsStaticsCriteria.setFieldValue('orderTime', datestart, 0);
	dateBranchShipmentsStaticsCriteria.setFieldValue('orderTime',dateend, 1);
	
	

	// 1,加载客户业务  总票数订单明细
	var DustomerOrderDetailDialog = require('orderdetaildialog');
	var customerOrderDetailDialog = new DustomerOrderDetailDialog({root: "#dateOrderDetailWin"});
	
	// 2. 加载客户业务  总票数订单明细
	var dateOrderDetailWin = Clui.createDialog({
		title: '订单明细',
		contentId: 'customerOrderDetailDialog',
		width: '80%',
        height: '80%',
        buttons:[]
	});
	
	/**
	 * 
	 * @obj 查询条件对象
	 */
	window.showCustomerOrderDetailWin = function(stateStr){
		var criteriaByOrderObj = {};
		var criteriaObj =branchShipmentsStaticsCriteria.getRecord();
		
		switch(stateStr){
			case 'ORDER': 
				window.setTimeout(function(){
					//1. 获取当前行数据
					var countDataObj = dsBranchShipmentsStatics.getRecord();
					
					//2. 如果订单数据为0，就不查询明细数据
					if(countDataObj.totalVotes === 0){
						return;
					}
					//3. 设置查询条件
				    var senderCustomerId = countDataObj.senderBranch;
					criteriaByOrderObj.senderCustomerId= senderCustomerId;
					criteriaByOrderObj.createTime = criteriaObj.orderTime;
					//criteriaByOrderObj.createBranchCode = countDataObj.createBranchCode; 待验证
					//4. 查询订单明细
					customerOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
					dateOrderDetailWin.show(); 
				});
				break;
		}
	}

	// 1,加载日期业务  总票数订单明细
	var DateOrderDetailDialog = require('orderdetaildialog');
	var dateOrderDetailDialog = new DateOrderDetailDialog({root: "#customerOrderDetailWin"});
	
	// 2. 加载日期业务  总票数订单明细
	var customerOrderDetailWin = Clui.createDialog({
		title: '订单明细',
		contentId: 'dateOrderDetailDialog',
		width: '80%',
        height: '80%',
        buttons:[]
	});
	
	/**
	 * 
	 * @obj 查询条件对象
	 */
	window.showDateOrderDetailWin = function(stateStr){
		var criteriaByOrderObj = {};
		var criteriaObj =dateBranchShipmentsStaticsCriteria.getRecord();
		
		switch(stateStr){
			case 'ORDER': 
				window.setTimeout(function(){
					//1. 获取当前行数据
					var countDataObj = dsDateBranchShipmentsStatics.getRecord();
					
					//2. 如果订单数据为0，就不查询明细数据
					if(countDataObj.totalVotes === 0){
						return;
					}
					//3. 设置查询条件
				    var senderCustomerId = countDataObj.senderBranch;
					criteriaByOrderObj.senderCustomerId= senderCustomerId;
					criteriaByOrderObj.createTime = criteriaObj.orderTime;
					//criteriaByOrderObj.createBranchCode = countDataObj.createBranchCode; 待验证
					//4. 查询订单明细
					dateOrderDetailDialog.queryOrderDetail(criteriaByOrderObj, null); 
					customerOrderDetailWin.show(); 
				});
				break;
		}
	}
	
 var events = {
			// 客户
		    btnCustomerQuery:function(){
		    	if(branchShipmentsStaticsCriteria.getFieldValue('receiverBranch') != null){
		    		dsBranchShipmentsStatics.query({receiverBranch: branchShipmentsStaticsCriteria.getFieldValue('receiverBranch')});
				//2. 如果编号为空，就按其它条件查询，时间必须要填写
				}else if(branchShipmentsStaticsCriteria.confirm()) {
					var timeStart = branchShipmentsStaticsCriteria.getFieldValue('orderTime',0).getTime();
					var timeEnd = branchShipmentsStaticsCriteria.getFieldValue('orderTime',1).getTime();
					if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('订单时间查询跨度不能超过一个月！');
						return false;
					}else{
						dsBranchShipmentsStatics.query(branchShipmentsStaticsCriteria.getRecord());
					}
				}else {
					var timeStart = branchShipmentsStaticsCriteria.getFieldValue('orderTime',0).getTime();
					var timeEnd = branchShipmentsStaticsCriteria.getFieldValue('orderTime',1).getTime();
					if(timeEnd < timeStart){
						Clui.show('查询的开始时间不能大于结束时间');
						return false;
					}
				}
			},
			
			
			// 日期
			btnDateQuery:function(){
				if(dateBranchShipmentsStaticsCriteria.getFieldValue('receiverBranch') != null){
					dsDateBranchShipmentsStatics.query({receiverBranch: dateBranchShipmentsStaticsCriteria.getFieldValue('receiverBranch')});
				//2. 如果编号为空，就按其它条件查询，时间必须要填写
				}else if(dateBranchShipmentsStaticsCriteria.confirm()) {
					var timeStart = dateBranchShipmentsStaticsCriteria.getFieldValue('orderTime',0).getTime();
					var timeEnd = dateBranchShipmentsStaticsCriteria.getFieldValue('orderTime',1).getTime();
					if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('订单时间查询跨度不能超过一个月！');
						return false;
					}else{
						dsDateBranchShipmentsStatics.query(dateBranchShipmentsStaticsCriteria.getRecord());
					}
				}else {
					var timeStart = dateBranchShipmentsStaticsCriteria.getFieldValue('orderTime',0).getTime();
					var timeEnd = dateBranchShipmentsStaticsCriteria.getFieldValue('orderTime',1).getTime();
					if(timeEnd < timeStart){
						Clui.show('查询的开始时间不能大于结束时间');
						return false;
					}
				}
				
			},
			
			// 客户
			btnCustomerClear:function(){
				branchShipmentsStaticsCriteria.cancel();
				branchShipmentsStaticsCriteria.insertRecord();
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
				branchShipmentsStaticsCriteria.setFieldValue('orderTime', datestart, 0);
				branchShipmentsStaticsCriteria.setFieldValue('orderTime',dateend, 1);
			},
			
			//日期
			btnDateClear:function(){
				dateBranchShipmentsStaticsCriteria.cancel();
				dateBranchShipmentsStaticsCriteria.insertRecord();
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
				dateBranchShipmentsStaticsCriteria.setFieldValue('orderTime', datestart, 0);
				dateBranchShipmentsStaticsCriteria.setFieldValue('orderTime',dateend, 1);
			},
			//客户
			btnCustomerExport: function(e){
				var fileName = '网点货量统计.csv', data = dsBranchShipmentsStatics.exportCsv(true, true);
				Utils.exportsGbkCSV(data, fileName);
				
			},
			
			//日期
			btnDateExport: function(e){
				var fileName = '网点货量统计.csv', data = dsDateBranchShipmentsStatics.exportCsv(true, true);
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