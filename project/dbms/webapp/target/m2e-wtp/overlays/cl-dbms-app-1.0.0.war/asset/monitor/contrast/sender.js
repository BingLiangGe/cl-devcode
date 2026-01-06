/*
 * Title: 发件监控
 * Author: hardy.cui
 * Date: 2015-08-28
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		Cache = require("common").bizcache,
		DataSet = require('./sender-ds');
	var dsSenderCount = DataSet.dsSenderCount,
		dsCriteria = DataSet.dsCriteria,
		dsSenderDetail = DataSet.dsSenderDetail;
	
	//  到件监控url
	dsSenderCount.queryUrl('/cl-restapi/monitor/contrast/sender/count/find.do');
	dsSenderDetail.queryUrl('/cl-restapi/monitor/contrast/sender/count/finddetail.do');
	//	用户数据，用作过滤条件
	var tenantId = sessionStorage.getItem("tenantId");
	var branchCode = sessionStorage.getItem('branchCode');
	// 网点类型 1- 总部 2- 中心；3- 一级网点；4- 二级网点；9- 同行
	var branchType = sessionStorage.getItem('branchType');
	// 网点类型 0.不是财务中心 1.是财务中心
	var isSettlementCenter = sessionStorage.getItem('isSettlementCenter');
	// 所属财务中心网点
	var settlementCenter = sessionStorage.getItem('settlementCenter');
	//内部网点编码
	var innerCode = sessionStorage.getItem("innerCode");
	
	// 到件扫描时间
	dsCriteria.getField('senderDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	// 派件扫描时间
	dsCriteria.getField('arriveDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsCriteria.insertRecord();
	dsCriteria.autoShowError(false);
	setDefaultValue();
	function setDefaultValue(){
		//设置默认时间为当天00：00:00；
		var senderStartDate = new Date();
		senderStartDate.setHours(0);
		senderStartDate.setMinutes(0);
		senderStartDate.setSeconds(0);
		dsCriteria.setFieldValue('senderDate',senderStartDate,0);
		//设置默认时间为当天23：59:59；
		var senderEndDate = new Date();
		senderEndDate.setHours(23);
		senderEndDate.setMinutes(59);
		senderEndDate.setSeconds(59);
		dsCriteria.setFieldValue('senderDate', senderEndDate, 1);
		//设置默认时间为当天00：00:00；
		var arriveStartDate = new Date();
		arriveStartDate.setHours(0);
		arriveStartDate.setMinutes(0);
		arriveStartDate.setSeconds(0);
		dsCriteria.setFieldValue('arriveDate',arriveStartDate,0);
		//设置默认时间为当天23：59:59；
		var arriveEndDate = new Date();
		arriveEndDate.setHours(23);
		arriveEndDate.setMinutes(59);
		arriveEndDate.setSeconds(59);
		dsCriteria.setFieldValue('arriveDate', arriveEndDate, 1);
		
		// 设置中心网点和到件网点默认值  
		if( branchType == 3 || branchType == 4){
			// 登录是网点
			Cache.queryData("pub_branch").done(function(data){
				if(data){
					if(settlementCenter){
						settlementCenter = settlementCenter.substr(0,2);
					}
					// 中心数据集(总部、中心)
					DataSet.dsCenterBranch.dataList(data);
					DataSet.dsCenterBranch.fixedFilter('([branchType]==1 || [branchType]==2) && like([innerCode],"' + settlementCenter + '%")');
	  				DataSet.dsCenterBranch.filtered(true);
	  				// 网点数据集(财务中心下所有网点)
	  				DataSet.dsArriveBranch.dataList(data);
	  				DataSet.dsArriveBranch.fixedFilter('([branchType]==3 || [branchType]==4) && like([innerCode],"' + settlementCenter + '%")');
	  				DataSet.dsArriveBranch.filtered(true);
	  				// 到件网点为当前用户
	  				dsCriteria.setFieldValue('arriveBranch', branchCode);
	  				dsCriteria.getField('arriveBranch').readOnly(true);
				}
			});
		}else if(branchType < 3){
			//登录是中心或者财务中心
			Cache.queryData("pub_branch").done(function(data){
				if(data){
					if(settlementCenter){
						settlementCenter = settlementCenter.substr(0,2);
					}
					// 中心数据集(总部、中心)
					DataSet.dsCenterBranch.dataList(data);
					DataSet.dsCenterBranch.fixedFilter('like([innerCode],"' + settlementCenter + '%")');
	  				DataSet.dsCenterBranch.filtered(true);
	  				// 网点数据集(财务中心下所有网点)
	  				DataSet.dsArriveBranch.dataList(data);
	  				DataSet.dsArriveBranch.fixedFilter('([branchType]==3 || [branchType]==4) && like([innerCode],"' + settlementCenter + '%")');
	  				DataSet.dsArriveBranch.filtered(true);
	  				// 发件中心为当前用户
	  				dsCriteria.setFieldValue('centerBranch', branchCode);
				}
			});
		}
	}
	
	// 事件组
	var events = {
		query: function(){
			if(dsCriteria.confirm()){
				// 获取查询时间段值
				var senderStartDate = dsCriteria.getFieldValue("senderDate",0).getTime();
				var senderEndDate = dsCriteria.getFieldValue("senderDate",1).getTime();
				var arriveStartDate = dsCriteria.getFieldValue("arriveDate",0).getTime();
				var arriveEndDate = dsCriteria.getFieldValue("arriveDate",1).getTime();
				if(senderStartDate > senderEndDate || arriveStartDate > arriveEndDate){
					Clui.show("扫描时间开始时间不能大于结束时间！");
					return;
				}
				if((senderEndDate-senderStartDate)/(24*60*60*1000)>31 || (arriveEndDate-arriveStartDate)/(24*60*60*1000)>31){
					Clui.show("扫描时间查询跨度不能超过一个月！");
					return;
				}
				dsSenderCount.query(dsCriteria.getRecord()).done(function(result){
					console.log(result);
				});
			}
		},
		cancel: function(){
			dsSenderCount.dataList(null);
			dsCriteria.deleteRecord();
			setDefaultValue();
		},
		exportExcel: function(){
			var rows = dsSenderCount.dataList();
			if(!rows || rows.length<1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '发件监控扫描统计数据.csv', data = dsSenderCount.exportCsv(true, true);
			Utils.exportsGbkCSV(data, fileName);
		},
		exportDetailExcel: function(){
			var rows = dsSenderDetail.dataList();
			if(!rows || rows.length<1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '发件监控扫描明细数据.csv', data = dsSenderDetail.exportCsv(true, true);
			Utils.exportsGbkCSV(data, fileName);
		}
	};
	
	//	根据权限加载按钮时间
	var actions =  [
	    {selector: '#btnQuery', evt:'click', func:events.query, actionCode: 'query'},
	    {selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'query'},
	    {selector: '#btnExportExcel', evt:'click', func:events.exportExcel, actionCode: 'deit'},
	    {selector: '#btnTransitBillDetailExport', evt:'click', func:events.exportDetailExcel, actionCode: 'deit'}
	];
	Utils.createAction("d_monitororder", actions);
	/**
	 * 到件监控扫描详情
	 */
	window.showSenderDetail = function(type){
		//获得当前行数据
		var rowDataObj = dsSenderCount.getRecord();
		var count=0;
		var scanType;
		switch(type){
			case 'SENDER': 
				scanType='1';
				dsSenderDetail.getField('preOrNextStation').label('下一站');
				count = rowDataObj.senderQuantity;
				break;
			case 'ARRIVE': 
				scanType='2';
				dsSenderDetail.getField('preOrNextStation').label('上一站');
				count = rowDataObj.arriveQuantity;
				break;
			case 'ONLYSENDER': 
				scanType='3';
				dsSenderDetail.getField('preOrNextStation').label('下一站');
				count = rowDataObj.onlySenderQuantity;
				break;
			case 'ONLYARRIVE': 
				scanType='4';
				dsSenderDetail.getField('preOrNextStation').label('上一站');
				count = rowDataObj.onlyArriveQuantity;
			break;
		}
		if(count == 0){
			return;
		}
		dsSenderDetail.query({"centerBranch":dsCriteria.getFieldValue("centerBranch"),"senderDate":dsCriteria.getFieldValue("senderDate"),
							  "arriveBranch":dsCriteria.getFieldValue("arriveBranch"),"arriveDate":dsCriteria.getFieldValue("arriveDate"),
							  "scanType":scanType}).done(function(result){
							transitBillDetailDialog.show();
						});
		
	}
	
	/**
	 * 网点编号或名称搜索
	 * 
	 * @param lkds 网点数据集
	 * @param inputValue 输入的字符
	 */
	window.doGetBranchFilterField = function(lkds,inputValue){
		var data = lkds ? lkds.dataList() : undefined;
		// 先匹配网点编号
		var isCode = false;
		for(var i=0,len=data.length;i<len;i++){
			if(data[i] && data[i].branchCode && data[i].branchCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode=true;
				break;
			}
		}
		if(isCode){
			return 'branchCode';
		}
		// 然后匹配网点名称
		var isName=false;
		for(var i=0,len=data.length;i<len;i++){
			if(data[i] && data[i].branchName && data[i].branchName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName=true;
				break;
			}
		}
		if(isName){
			return 'branchName';
		}
	}

	// 到件扫描详情弹出框
	var transitBillDetailDialog = Clui.createDialog({
		title: '扫描明细',
		contentId: 'transitBillDetailDialog',
		width: '80%',
        height: 400,
        buttons:[]
	});
	
	// 页面表格自适应高度
	Utils.autoPageSize(160);
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});