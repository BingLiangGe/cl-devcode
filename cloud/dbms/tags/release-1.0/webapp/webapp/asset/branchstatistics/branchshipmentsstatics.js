/**
 * Author: abin.ge
 * Date: 2015-08-20
 * 网点货量统计 -js
 * */
define(function(require){
	
	//引入jslet公共文件类
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Cache = require('bizcommon').bizcache,
	Clui = require('clui'),
	tabFldCfg=[],
	data=[],
	Utils = require('common').utils,
	DataSet = require('./branchshipmentsstatics-ds'),
	ENI = require('common').ENI;
	var BizCommonUtils = require("bizcommon").bizutils;
	// 构建Tab控件
	var tabPanel = Clui.createTabPanel();
	var menuId = Utils.request('menuId');
	//取得各个数据集
	var dsBranchShipmentsStatics = DataSet.dsBranchShipmentsStatics;
	var branchShipmentsStaticsCriteria = DataSet.branchShipmentsStaticsCriteria;
	
	var dsDateBranchShipmentsStatics = DataSet.dsDateBranchShipmentsStatics;
	var dateBranchShipmentsStaticsCriteria = DataSet.dateBranchShipmentsStaticsCriteria;
	
	//获取网点货量统计订单明细数据集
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
		branchShipmentsStaticsCriteria.insertRecord();
		branchShipmentsStaticsCriteria.setFieldValue('orderTime', startOrderTime, 0);
		branchShipmentsStaticsCriteria.setFieldValue('orderTime',endOrderTime, 1);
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
		dateBranchShipmentsStaticsCriteria.insertRecord();
		dateBranchShipmentsStaticsCriteria.setFieldValue('orderTime', startOrderTimeDate, 0);
		dateBranchShipmentsStaticsCriteria.setFieldValue('orderTime',endOrderTimeDate, 1);
	}
	
	dsBranchShipmentsStatics.recordClass('com.chenlai.cloud.dms.accountsheet.entity.BranchShipmentsStatics');
	dsBranchShipmentsStatics.queryUrl('/cl-restapi/accountsheet/branchshipmentsstatics/branch.do');
	branchShipmentsStaticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	//设置网点默认时间
	setDefaultValueByBranch();
	
	dsDateBranchShipmentsStatics.recordClass('com.chenlai.cloud.dms.accountsheet.entity.BranchShipmentsStatics');
	dsDateBranchShipmentsStatics.queryUrl('/cl-restapi/accountsheet/branchshipmentsstatics/date.do');
	dateBranchShipmentsStaticsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	setDefaultValueByDate();
	
	//加载订单明细
	dsOrderDetail.queryUrl('/cl-restapi/order/detail/branch/orderdetail.do');

	// 2. 加载网点业务  总票数订单明细
	var branchOrderDetailWin = Clui.createDialog({
		title: '订单明细',
		contentId: 'customerOrderDetailDialog',
		width: '80%',
        height: '80%',
        buttons:[]
	});
	
	/**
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
					//3. 设置查询条件(当前记录当中的网点)
					criteriaByOrderObj.receiverBranch =countDataObj.receiverBranch;  
					criteriaByOrderObj.createTime = criteriaObj.orderTime;
					//4. 查询订单明细
					dsOrderDetail.query(criteriaByOrderObj);
					branchOrderDetailWin.show(); 
				});
				break;
		}
	}

	// 2. 加载日期业务  总票数订单明细
	var dateOrderDetailWin = Clui.createDialog({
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
					criteriaByOrderObj.createTime = orderTime ;
					//查询条件当中的派件网点
					criteriaByOrderObj.receiverBranch = countDataObj.receiverBranch;
					//4. 查询订单明细
					dsOrderDetail.query(criteriaByOrderObj);
					dateOrderDetailWin.show(); 
				});
				break;
		}
	}
	
 var events = {
			// 客户
		    btnCustomerQuery:function(){
		    	if(branchShipmentsStaticsCriteria.confirm()) {
					var timeStart = branchShipmentsStaticsCriteria.getFieldValue('orderTime',0).getTime();
					var timeEnd = branchShipmentsStaticsCriteria.getFieldValue('orderTime',1).getTime();
					if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('订单时间查询跨度不能超过一个月！');
						return false;
					}else{
						$('body').showLoading();
						dsBranchShipmentsStatics.query(branchShipmentsStaticsCriteria.getRecord()).done(function(result){
							$('body').hideLoading();
						});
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
				if(dateBranchShipmentsStaticsCriteria.confirm()) {
					var timeStart = dateBranchShipmentsStaticsCriteria.getFieldValue('orderTime',0).getTime();
					var timeEnd = dateBranchShipmentsStaticsCriteria.getFieldValue('orderTime',1).getTime();
					if((timeEnd - timeStart)/(1000*60*60*24) > 31){
						Clui.show('订单时间查询跨度不能超过一个月！');
						return false;
					}else{
						$('body').showLoading();
						dsDateBranchShipmentsStatics.query(dateBranchShipmentsStaticsCriteria.getRecord()).done(function(result){
							$('body').hideLoading();
						});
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
				setDefaultValueByBranch();
			},
			
			//日期
			btnDateClear:function(){
				dateBranchShipmentsStaticsCriteria.cancel();
				setDefaultValueByDate();
			},
			//客户
			btnCustomerExport: function(e){
				var fileName = '网点货量统计.xlsx', data = dsBranchShipmentsStatics.exportCsv(true, true);
				ENI.exports(data, fileName);
				
			},
			
			//日期
			btnDateExport: function(e){
				var fileName = '网点货量统计.xlsx', data = dsDateBranchShipmentsStatics.exportCsv(true, true);
				ENI.exports(data, fileName);
			},
			//订单明细按网点导出
			btnBranchExport:function(e){
				//1. 打开模板选择窗口
				var fileName = '订单明细数据.xlsx', data = dsOrderDetail.exportCsv(true, true);
				ENI.exports(data, fileName);
			},
			
			//订单明细按日期导出
			btnDateExport:function(e){
				//1. 打开模板选择窗口
				var fileName = '订单明细数据.xlsx', data = dsOrderDetail.exportCsv(true, true);
				ENI.exports(data, fileName);
			}
	};

	var actions =  [
		{selector: '#btnCustomerQuery', evt:'click', func:events.btnCustomerQuery, actionCode: 'query'},
		{selector: '#btnCustomerClear', evt:'click', func:events.btnCustomerClear, actionCode: 'query'},
		{selector: '#btnCustomerExport', evt:'click', func:events.btnCustomerExport, actionCode: 'query'},
		
		{selector: '#btnDateQuery', evt:'click', func:events.btnDateQuery, actionCode: 'query'},
		{selector: '#btnDateClear', evt:'click', func:events.btnDateClear, actionCode: 'query'},
		{selector: '#btnDateExport', evt:'click', func:events.btnDateExport, actionCode: 'query'},
		
	    //导出
		{selector: '#btnBranchExport', evt:'click', func:events.btnBranchExport, actionCode: 'query'},
		{selector: '#btnDateExport', evt:'click', func:events.btnDateExport, actionCode: 'query'},
	];
	
	BizCommonUtils.createAction('d_branchshipmentsstatics', actions);
	
	
	Utils.autoPageSize(100); 
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});