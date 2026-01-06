/**
 * Title: PdaScan
 * Author: Jerry.Chen
 * Date: 2015-06-03
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$");
	var jslet = require("jslet-ui");
	var Utils = require("common").utils;
	var Clui = require("clui");
	var DataSet = require("./pdascan-ds");
	var ENI = require('common').ENI;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	
	var scanCriteria = DataSet.scanCriteria;
	scanCriteria.insertRecord();
	setOperateTime();
	
	var signScanDs = DataSet.signScanDs;
	signScanDs.queryUrl('/cl-restapi/pdascan/querysignscan.do');
	signScanDs.recordClass('com.chenlai.cloud.ttms.express.entity.SignBill');
	
	var billScanDs = DataSet.billScanDs;
	billScanDs.queryUrl('/cl-restapi/pdascan/querybillscan.do');
	billScanDs.recordClass('com.chenlai.cloud.ttms.express.entity.TransitBill');
	
	var collectScanDs = DataSet.collectScanDs;
	collectScanDs.queryUrl('/cl-restapi/pdascan/querycollectscan.do');
	collectScanDs.recordClass('com.chenlai.cloud.ttms.express.entity.CollectBill');
	
	// 添加事件规则,由寄件网点过滤寄件客户
    var rule = {
    	condition: '[branchCode]',
    	rules: [{field: "staffCode", lookup: {fixedFilter: "[branchCode] == '${branchCode}'"}}]
    };
    
    var rule1 = {
    	condition: '![branchCode]',
		rules:[
			{field: "staffCode",lookup: {fixedFilter: "1"}}
		]
	};
    
    scanCriteria.contextRules([rule,rule1]);
    scanCriteria.enableContextRule();
    
    var skipChange = false;
	scanCriteria.onFieldChange(function(fieldName, fieldValue) {
		if (!skipChange && fieldName == "scanType") {
			
			//每选择一次清除数据
			billScanDs.dataList(null);
			signScanDs.dataList(null);
			collectScanDs.dataList(null);
			
			var value = fieldValue;
			skipChange = true;
			try{
				scanCriteria.cancel();
				scanCriteria.insertRecord();
				setOperateTime();
				scanCriteria.setFieldValue('branchCode', user.branchCode);
				scanCriteria.setFieldValue('scanType', value);
   			}finally{
   				skipChange = false;
   			}
   			
			if(fieldValue == '20') {
				
				//隐藏扫描、揽件扫描表，显示签收扫描
				showSignScanTbl();
				setCriteriaVisible('signedPeople');
				
			} else if(fieldValue == '99'){
				
				//隐藏扫描、签收扫描表，显示揽件扫描
				showCollectScanTbl();
				setCriteriaVisible('receiverDestination');
				
			} else {
				//隐藏签收扫描，显示扫描表
				showBillScanTbl();
				
				//'02':'接货扫描','03':'收货扫描','04':'卸车扫描','05':'装车扫描','06':'送货扫描','20':'签收扫描',
				//'08':'问题件扫描','09':'库存扫描','10':'回单到件扫描','11':'回单发件扫描','12':'回单返件扫描','13':'回单收件扫描'
				
				if(fieldValue == '02') {
					setCriteriaVisible('truckNo');
					setTableColVisible(['truckNo']);
					scanCriteria.getField('truckNo').label('接货编号');
					billScanDs.getField('truckNo').label('接货编号');
				}
				else if(fieldValue == '03') {
					setCriteriaVisible('customerCode');
					setTableColVisible(['customerCode','weight','volume','truckNo']);
					scanCriteria.getField('customerCode').label('客户名称');
					
					billScanDs.getField('customerCode').label('客户名称');
					billScanDs.getField('truckNo').label('送货方式');
				} 
				else if (fieldValue == '04'){
					setCriteriaVisible('truckNo');
					setTableColVisible(['truckNo','siteCode']);
					
					scanCriteria.getField('truckNo').label('车辆编号');
					
					billScanDs.getField('truckNo').label('车辆编号');
					billScanDs.getField('siteCode').label('发车网点');
				} 
				else if (fieldValue == '05'){
					setCriteriaVisible('truckNo');
					setTableColVisible(['truckNo','siteCode']);
					
					scanCriteria.getField('truckNo').label('车辆编号');
					billScanDs.getField('truckNo').label('车辆编号');
					billScanDs.getField('siteCode').label('目的网点');
				} 
				else if (fieldValue == '06'){
					setCriteriaVisible('truckNo');
					setTableColVisible(['truckNo']);
					scanCriteria.getField('truckNo').label('送货编号');
					billScanDs.getField('truckNo').label('送货编号');
				} 
				else if (fieldValue == '08'){
					setCriteriaVisible('truckNo');
					setTableColVisible(['truckNo']);
					scanCriteria.getField('truckNo').label('问题件类型');
					billScanDs.getField('truckNo').label('问题件类型');
				} 
				else if (fieldValue == '09'){
					setCriteriaVisible('truckNo');
					setTableColVisible(['truckNo']);
					scanCriteria.getField('truckNo').label('库存原因');
					billScanDs.getField('truckNo').label('库存原因');
				}
				else if (fieldValue == '10') {
					setCriteriaVisible('siteCode');
					setTableColVisible(['siteCode']);
					scanCriteria.getField('siteCode').label('上一站');
					billScanDs.getField('siteCode').label('上一站');
				} 
				else if (fieldValue == '11') {
					setCriteriaVisible('siteCode');
					setTableColVisible(['siteCode']);
					scanCriteria.getField('siteCode').label('下一站');
					billScanDs.getField('siteCode').label('下一站');
				} 
				else if (fieldValue == '12') {
					setCriteriaVisible('customerCode');
					setTableColVisible(['customerCode']);
					scanCriteria.getField('siteCode').label('客户名称');
					billScanDs.getField('siteCode').label('客户名称');
				} 
				else if (fieldValue == '13') {
					setCriteriaVisible('customerCode');
					setTableColVisible(['customerCode']);
					scanCriteria.getField('customerCode').label('客户名称');
					billScanDs.getField('customerCode').label('客户名称');
				} 
				else {
					setCriteriaVisible('');
				}
				
				jslet('#billScanTbl').renderAll();
			}
		}
    });

	function setTableColVisible(visibleFieldArr){
		var arr = ['weight','volume','truckNo','siteCode','customerCode'];
		for(var i=0,len=arr.length;i<len;i++) {
			var key = arr[i];
			var isIn = false;
			for(var j=0,leng=visibleFieldArr.length;j<leng;j++) {
				var target = visibleFieldArr[j];
				if(key == target){
					isIn = true;
				}
			}
			if(isIn){
				billScanDs.getField(key).visible(true);
			}else{
				billScanDs.getField(key).visible(false);
			}
		}
		 jslet.ui.rebindControl(document.getElementById('billScanTbl'));
	}
	
	// 显示visibleField字段，其余全部隐藏
	function setCriteriaVisible(visibleField){
		var arr = ['siteCode','truckNo','signedPeople','customerCode','receiverDestination'];
		for(var i=0,len=arr.length;i<len;i++) {
			var key = arr[i];
			if (key == visibleField) {
				scanCriteria.getField(key).visible(true);
			} else {
				scanCriteria.getField(key).visible(false);
			}
		}
		jslet('#criPanel').renderAll();
	}
	
	function showSignScanTbl(){
		$("#billScanTbl").hide();
		$("#collectScanTbl").hide();
		$("#signScanTbl").show();
	}
	
	function showBillScanTbl(){
		$("#signScanTbl").hide();
		$("#collectScanTbl").hide();
		$("#billScanTbl").show();
	}
	
	function showCollectScanTbl(){
		$("#signScanTbl").hide();
		$("#billScanTbl").hide();
		$("#collectScanTbl").show();
	}
	
	function setOperateTime() {
		var datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		var dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		scanCriteria.getField('operateTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		scanCriteria.setFieldValue('operateTime', datestart, 0);
		scanCriteria.setFieldValue('operateTime', dateend, 1);
	}
	
	var events = {
			doQuery:function(){
				var scanType = scanCriteria.getFieldValue('scanType');
				if(scanType==null){
					Clui.show("请选择扫描类型!",null,"warning");
					return;
				}
				if(scanType == '20'){
					$('body').showLoading();
					signScanDs.query(scanCriteria.getRecord()).done(function(){
						$('body').hideLoading();
					});
				} else if(scanType == '99'){
					$('body').showLoading();
					collectScanDs.query(scanCriteria.getRecord()).done(function(){
						$('body').hideLoading();
					});
				} else{
					$('body').showLoading();
					billScanDs.query(scanCriteria.getRecord()).done(function(){
						$('body').hideLoading();
					});;
				}
			},
			doCancel:function(){
				scanCriteria.cancel();
				scanCriteria.insertRecord();
				setOperateTime();
				scanCriteria.setFieldValue('branchCode', user.branchCode);
			},
			
			dataExport: function(e){
				var scanType = scanCriteria.getFieldValue('scanType');
				if(scanType == '20') {
					fileName = '签收扫描记录信息.xlsx', data = signScanDs.exportCsv(true, true);
				} else if(scanType == '99'){
					fileName = '揽件扫描记录信息.xlsx', data = collectScanDs.exportCsv(true, true);
				} else{
					fileName = '扫描记录信息.xlsx', data = billScanDs.exportCsv(true, true);
				}
				ENI.exports(data, fileName);
			}, 
	};
	
	var actions =  [
		{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: ''},//signbill_query
		{selector: '#btnClear', evt:'click', func:events.doCancel, actionCode: ''},
		{selector: '#btnExport', evt:'click', func:events.dataExport, actionCode: ''},//signbill_edit
	];
	BizCommonUtils.createAction('pda_signbill', actions);
	
	//网点
	window.doGetFilterByBranch=function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	        	
	Utils.autoPageSize(113);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});
