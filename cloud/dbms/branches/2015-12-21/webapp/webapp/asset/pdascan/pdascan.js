/**
 * Title: PdaScan
 * Author: Lance.Lin
 * Date: 2015-08-13
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$");
	var jslet = require("jslet-ui");
	var Clui = require("clui");
	var DataSet = require("./pdascan-ds");
	Cache = require("bizcommon").bizcache;
	var ENI = require('common').ENI;
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	/***************** cache handler swing.luo start ************/
	/**
	 * 匹配信息，根据编号匹配名称信息
	 */
	var MatcheFun = function(){
		//已匹配的数据，不用重复去dataList中获取,提高效率
		var store = {},isInit = false;
		this.dataset = function(dataSet){
			var dataList = dataSet.dataList();
			var codeField = dataSet.codeField();
			var nameField = dataSet.nameField();
			for(var i = 0, len = dataList.length ; i < len ; i++){
				var row = dataList[i];
				var name = row[nameField];
				var code = row[codeField];
				store[code] = name;
			}
			isInit = true;
		};
		this.mache = function(matcheValue){
			if(!isInit || matcheValue == null || matcheValue == ""){
				return null;
			}
			return store[matcheValue];
		};
		return this;
	}  
	//定义所需类
	var UserMatche = new MatcheFun(),BarchMatche = new MatcheFun() ,CustomerMatche = new MatcheFun(),TroubleTypeMatche = new MatcheFun(),StaffMatche = new MatcheFun();
	
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		// 设置用户匹配数据
    		DataSet.userDs.dataList(data);
    		UserMatche.dataset(DataSet.userDs);
    	}
    });
	
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    		DataSet.scanCriteria.setFieldValue('siteCode', user.branchCode);
    		// 设置网点匹配数据
    		BarchMatche.dataset(DataSet.branchDs);
    	}
    });
	
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.customerDs.dataList(data);
    		// 设置客户匹配数据
    		CustomerMatche.dataset(DataSet.customerDs);
    	}
    });
	
	Cache.queryData("pub_troubletype").done(function(data){
    	if(data){
    		DataSet.troubleTypeDs.dataList(data);
    		// 设置问题件类型匹配数据
    		TroubleTypeMatche.dataset(DataSet.troubleTypeDs);
    	}
    });
	
	Cache.queryData("pub_staff").done(function(data){
    	if(data){
    		// 设置员工匹配数据
    		DataSet.staffDs.dataList(data);
    		StaffMatche.dataset(DataSet.staffDs);
    	}
    });
	/***************** cache handler swing.luo end ************/
	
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
    	
    	if(fieldName == "wayBillNos") {
    		BizCommonUtils.limitTextAreaLines(scanCriteria,fieldName,false,function(){
   			   Clui.show('单号最多输入1000行数');
   		   },1000);
	    };
		   
		if (!skipChange && fieldName == "scanType") {
			
			//每选择一次清除数据
			billScanDs.dataList(null);
			
			value = fieldValue;
			skipChange = true;
			try{
				scanCriteria.setFieldValue('scanType', value);
   			}finally{
   				skipChange = false;
   			}
   			
			//null : 全部 '01':'收件扫描','02':'发件扫描','03':'到件扫描','04':'派件扫描','07':'问题件扫描','08':'签收扫描','09':'留仓件扫描'
   			if(fieldValue == null){
   				setCriteriaVisible('preOrNextStation');
				setTableColVisible(['preOrNextStation']);
				scanCriteria.getField('preOrNextStation').label('上一站');
				billScanDs.getField('preOrNextStation').label('上/下一站');
				scanCriteria.getField("preOrNextStation").lookup().dataset("branchDs");
				//让上一站不可编辑
				scanCriteria.getField("preOrNextStation").readOnly(true);
   			}
   			else if(fieldValue == '01' || fieldValue == '20') {
				setCriteriaVisible('preOrNextStation');
				setTableColVisible(['preOrNextStation']);
				scanCriteria.getField('preOrNextStation').label('客户名称');
				billScanDs.getField('preOrNextStation').label('客户名称');
				scanCriteria.getField("preOrNextStation").readOnly(false);
				scanCriteria.getField("preOrNextStation").lookup().dataset("customerDs");
			} 
			else if(fieldValue == '02' || fieldValue == '13') {
				setCriteriaVisible('preOrNextStation');
				setTableColVisible(['preOrNextStation']);
				scanCriteria.getField('preOrNextStation').label('下一站');
				billScanDs.getField('preOrNextStation').label('下一站');
				scanCriteria.getField("preOrNextStation").readOnly(false);
				scanCriteria.getField("preOrNextStation").lookup().dataset("branchDs");
			} 
			else if(fieldValue == '03') {
					setCriteriaVisible('preOrNextStation');
					setTableColVisible(['preOrNextStation']);
					scanCriteria.getField('preOrNextStation').label('上一站');
					billScanDs.getField('preOrNextStation').label('上一站');
					scanCriteria.getField("preOrNextStation").readOnly(false);
					scanCriteria.getField("preOrNextStation").lookup().dataset("branchDs");
				} 
			else if(fieldValue == '04') {
				setCriteriaVisible('preOrNextStation');
				setTableColVisible(['preOrNextStation']);
				scanCriteria.getField('preOrNextStation').label('派件员');
				billScanDs.getField('preOrNextStation').label('派件员');
				scanCriteria.getField("preOrNextStation").readOnly(false);
				scanCriteria.getField("preOrNextStation").lookup().dataset("userDs");
			} 
			else if(fieldValue == '07' || fieldValue == '08') {
				setCriteriaVisible('preOrNextStation');
				setTableColVisible(['preOrNextStation']);
				scanCriteria.getField('preOrNextStation').label('上一站');
				billScanDs.getField('preOrNextStation').label('问题件原因');
				scanCriteria.getField("preOrNextStation").lookup().dataset("troubleTypeDs");
				scanCriteria.getField("preOrNextStation").readOnly(true);
			} 
			else if(fieldValue == '21') {
				setCriteriaVisible('preOrNextStation');
				setTableColVisible(['preOrNextStation']);
				scanCriteria.getField('preOrNextStation').label('业务员');
				billScanDs.getField('preOrNextStation').label('业务员');
				scanCriteria.getField("preOrNextStation").readOnly(false);
				scanCriteria.getField("preOrNextStation").lookup().dataset("userDs");
			}
		   else {
				setCriteriaVisible('preOrNextStation');
				setTableColVisible(['preOrNextStation']);
				scanCriteria.getField('preOrNextStation').label('上一站');
				billScanDs.getField('preOrNextStation').label('上一站');
				scanCriteria.getField("preOrNextStation").lookup().dataset("branchDs");
				//让上一站不可编辑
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
	
	/**
	 * 查询完成处理方法 针对上一站下一站字段进行处理。
	 * @auth Swing 
	 */
	var queryDone = function(data){
		if(data){
			var rows = data.main;
			var preOrNextStation = null;
			for(var i in rows){
				preOrNextStation = rows[i].preOrNextStation;
				if(preOrNextStation){
					var scanType = rows[i].scanType;
					var macheName = null;
					if(scanType == '01' || scanType == '20'){ // 收件扫描、 退件收件扫描
						macheName = CustomerMatche.mache(preOrNextStation);
					}else if(scanType == '04' || scanType == '21'){ //派件扫描、退件返件
						macheName = StaffMatche.mache(preOrNextStation);
					}else if(scanType == '07' || scanType == '08'){//问题件、留仓件
						macheName = TroubleTypeMatche.mache(preOrNextStation);
					}else{
						macheName = BarchMatche.mache(preOrNextStation);
					}
					if(macheName){
						rows[i].preOrNextStation = macheName;
					}
				}
			}
			billScanDs.dataList(rows);
		}
		$('body').hideLoading();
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
						$('body').showLoading();
						billScanDs.query(scanCriteria.getRecord()).done(queryDone);
					}
				}
			},
			doCancel:function(){
				scanCriteria.cancel();
				scanCriteria.insertRecord();
				setScanDate();
				scanCriteria.setFieldValue('siteCode', user.branchCode);
			},
			dataExport: function(e){
			    var fileName = '扫描记录信息.xlsx', data = billScanDs.exportCsv(true, true);
			    ENI.exports(data, fileName);
			}
	};
	
	var actions =  [
		{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: 'signbill_query'},//signbill_query
		{selector: '#btnClear', evt:'click', func:events.doCancel, actionCode: 'signbill_query'},
		{selector: '#btnExport', evt:'click', func:events.dataExport, actionCode: 'signbill_edit'},//signbill_edit
	];
	BizCommonUtils.createAction('d_pda_signbill', actions);
	
	//查询搜索网点/派件员/客户名称
	window.doGetFilterByBranch=function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9'){
			if(value == '01'){
				return 'customerCode';
			}else if(value == '04'){
				return 'staffCode';
			}else{
				return 'branchCode';
			}
		} 
		else {
			if(value == '01'){
				return 'customerName';
			}else if(value == '04'){
				return 'staffName';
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
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
	
});
