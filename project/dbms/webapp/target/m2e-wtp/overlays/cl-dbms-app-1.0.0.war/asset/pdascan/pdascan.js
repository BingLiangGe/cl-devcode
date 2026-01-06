/**
 * Title: PdaScan
 * Author: Lance.Lin
 * Date: 2015-08-13
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$");
	var jslet = require("jslet-ui");
	var Utils = require("common").utils;
	var Filesystem = require('common').filesystem;
	var Clui = require("clui");
	var DataSet = require("./pdascan-ds");
	
	var scanCriteria = DataSet.scanCriteria;
	scanCriteria.insertRecord();
	setScanDate();
	
	var billScanDs = DataSet.billScanDs;
	billScanDs.queryUrl('/cl-restapi/pdascan/querybillscan.do');
	billScanDs.recordClass('com.chenlai.cloud.dms.transitbill.entity.TransitBill');
	
	//类型切换更换字段名称
    var value ='01';
    var skipChange = false;
    scanCriteria.onFieldChange(function(fieldName, fieldValue) {
		if (!skipChange && fieldName == "scanType") {
			
			//每选择一次清除数据
			billScanDs.dataList(null);
			
			value = fieldValue;
			skipChange = true;
			try{
//				scanCriteria.cancel();
//				scanCriteria.insertRecord();
//				setScanDate();
//				scanCriteria.setFieldValue('branchCode', sessionStorage.branchCode);
				scanCriteria.setFieldValue('scanType', value);
   			}finally{
   				skipChange = false;
   			}
   			
			//'01':'收件扫描','02':'发件扫描','03':'到件扫描','04':'派件扫描','07':'问题件扫描','08':'签收扫描','09':'留仓件扫描'
			if(fieldValue == '01') {
				setCriteriaVisible('preOrNextStation');
				setTableColVisible(['preOrNextStation']);
				scanCriteria.getField('preOrNextStation').label('客户名称');
				billScanDs.getField('preOrNextStation').label('客户名称');
				scanCriteria.getField("preOrNextStation").readOnly(false);
				scanCriteria.getField("preOrNextStation").lookup().dataset("customerDs");
				billScanDs.getField("preOrNextStation").lookup().dataset("customerDs");
			} 
			else if(fieldValue == '02') {
				setCriteriaVisible('preOrNextStation');
				setTableColVisible(['preOrNextStation']);
				scanCriteria.getField('preOrNextStation').label('下一站');
				billScanDs.getField('preOrNextStation').label('下一站');
				scanCriteria.getField("preOrNextStation").readOnly(false);
			} 
			else if(fieldValue == '03') {
					setCriteriaVisible('preOrNextStation');
					setTableColVisible(['preOrNextStation']);
					scanCriteria.getField('preOrNextStation').label('上一站');
					billScanDs.getField('preOrNextStation').label('上一站');
					scanCriteria.getField("preOrNextStation").readOnly(false);
				} 
			else if(fieldValue == '04') {
				setCriteriaVisible('preOrNextStation');
				setTableColVisible(['preOrNextStation']);
				scanCriteria.getField('preOrNextStation').label('派件员');
				billScanDs.getField('preOrNextStation').label('派件员');
				scanCriteria.getField("preOrNextStation").readOnly(false);
				scanCriteria.getField("preOrNextStation").lookup().dataset("userDs");
				billScanDs.getField("preOrNextStation").lookup().dataset("userDs");
			} 
			else {
				setCriteriaVisible('preOrNextStation');
				setTableColVisible(['preOrNextStation']);
				scanCriteria.getField('preOrNextStation').label('上一站');
				billScanDs.getField('preOrNextStation').label('上一站');
				//让输入重量框不可编辑
				scanCriteria.getField("preOrNextStation").readOnly(true);
			}
			jslet('#billScanTbl').renderAll();
		}else if(fieldName == "scanDate" && fieldValue != null) {
	    	   window.setTimeout(function(){
	    		   datestart = scanCriteria.getFieldValue('scanDate',0).getTime();
				   dateend = scanCriteria.getFieldValue('scanDate',1).getTime();
				   if((dateend - datestart)/(1000*60*60*24) > 31){
						Clui.show('扫描时间查询跨度不能超过一个月！');
						return false;
	    		   }
	    	   }, 300);
	   	   }
    });

	function setTableColVisible(visibleFieldArr){
		var arr = ['preOrNextStation'];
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
		var arr = ['preOrNextStation'];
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
	
	function setScanDate() {
		var datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		var dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		scanCriteria.getField('scanDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		scanCriteria.setFieldValue('scanDate', datestart, 0);
		scanCriteria.setFieldValue('scanDate', dateend, 1);
	}
	
	var events = {
			doQuery:function(){
				var isok = scanCriteria.confirm();
				if(isok) {
					datestart = scanCriteria.getFieldValue('scanDate',0).getTime();
					dateend = scanCriteria.getFieldValue('scanDate',1).getTime();
					if((dateend - datestart)/(1000*60*60*24) > 31){
						Clui.show('扫描时间查询跨度不能超过一个月！');
						return false;
					}else{
						billScanDs.query(scanCriteria.getRecord());
					}
				}
			},
			doCancel:function(){
				scanCriteria.cancel();
				scanCriteria.insertRecord();
				setScanDate();
				scanCriteria.setFieldValue('siteCode', sessionStorage.branchCode);
			},
			
			dataExport: function(e){
			    var fileName = '扫描记录信息.csv', data = billScanDs.exportCsv(true, true);
				Utils.exportsGbkCSV(data, fileName);
			},
	};
	
	var actions =  [
		{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: ''},//signbill_query
		{selector: '#btnClear', evt:'click', func:events.doCancel, actionCode: ''},
		{selector: '#btnExport', evt:'click', func:events.dataExport, actionCode: ''},//signbill_edit
	];
	Utils.createAction('pda_signbill', actions);
	
	//查询搜索网点/派件员/客户名称
	window.doGetFilterByBranch=function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9'){
			if(value == '01'){
				return 'customerCode';
			}else if(value == '04'){
				return 'userCode';
			}else{
				return 'branchCode';
			}
		} 
		else {
			if(value == '01'){
				return 'customerName';
			}else if(value == '04'){
				return 'userName';
			}else{
				return 'branchName'
			}
		};
	};
	
	//查询搜索扫描网点
	window.doGetFilterByScanBranch=function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9')return 'branchCode';
		else return 'branchName';
	};
	
	Utils.autoPageSize(113);
	jslet.ui.install(null,parent.globalModule.pageDone);
	
});
