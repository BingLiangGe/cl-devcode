/**
 * Title: 货款监控
 * Author: vincent.deng
 * Date: 2015-05-27
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		Filesystem = require('common').filesystem,
		moment = require('moment'),
		DataSet = require("./paymentsearch-ds");
	var isWelcome =  Utils.request("isWelcome");//欢迎页未收货款
	    
	//取得数据集
	var dsTable = DataSet.dsTable,		
	    dsCriteria = DataSet.dsCriteria,
	   dstotalTable = DataSet.dstotalTable;
	 
			
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	setDefaultTime();
   
	
	dsCriteria.onFieldChange(function(fieldName, fieldValue){
		if(fieldName=="senderBranch" && fieldValue != null){
			var branchCode = fieldValue;
			Cache.queryData("pub_customer").done(
					function(data){
						if(data){		
				    		DataSet.customerDs.dataList(data);  				    		
				    		DataSet.customerDs.filter('([branchCode]=="' + branchCode + '")');								
							DataSet.customerDs.filtered(true);
				    	}
					});
		}
	});	 
	
	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '详细信息',
		contentId : 'backBillDetail',
		width : "90%",
		height : 400,
		buttons:[]
	});

	DataSet.showDetailPage = function(data) {
		DataSet.dsTable.queryUrl("/cl-restapi/collectionfee/findpaymentmonitorInfobyNo.do");
		DataSet.dsTable.query({"waybillNo":data}).done(function(data){
			dialog.show();
		});
	};
	//欢迎页查询
	function queryWelcomeDetail(){
		if(isWelcome == 'true'){
			dsCriteria.dataList(null);
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			//设置为当前时间的前一个月；
			var etm = new Date();
			etm.setHours(0);
			etm.setMinutes(0);
			etm.setSeconds(0);
			etm.setMonth(etm.getMonth()-1);
			
			dsCriteria.setFieldValue('createTime', etm, 0);
			dsCriteria.setFieldValue('createTime', eta, 1);
			 dsCriteria.setFieldValue('monitorBranch', sessionStorage.branchCode);	
			 dstotalTable.queryUrl('/cl-restapi/collectionfee/findpaymentsearch.do');
			 dstotalTable.query(dsCriteria.getRecord()).done(function(data){
				 dsCriteria.dataList(null);
				 setDefaultTime();
			 });
		}
	}
	queryWelcomeDetail();
	/**
	 * 事件组
	 */
	var events = {
		//查询
		Search : function() {
			 var receiverBranch = dsCriteria.getFieldValue("receiverBranch");
			 var senderBranch = dsCriteria.getFieldValue("senderBranch");
			 if(receiverBranch==null && senderBranch == null){
				 var innerCode = sessionStorage.innerCode;
				 dsCriteria.setFieldValue('innerCode', innerCode);				 
			 }
			 dstotalTable.queryUrl('/cl-restapi/collectionfee/findpaymentsearch.do');
			 dstotalTable.query(dsCriteria.getRecord()).done(function(data){	    		 
	    	 });	    			
		},
		
		//清空
		Cancel : function() {
			dsCriteria.dataList(null);
			dsTable.dataList(null);
			//设置默认时间为当天00:00:00；
			var etd = new Date();			
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			dsCriteria.setFieldValue('createTime', etd, 0);
			//设置默认时间为当天23:59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('createTime', eta, 1);	
			
			dsCriteria.setFieldValue('monitorBranch', sessionStorage.branchCode);	
		},	    	
	};
	
//	var eventMap = {
//		"#btnSearch click" : events.Search,       
//		"#btnCancle click" : events.Cancel, 
//		'#btnSave click':events.save,
//	}
//	
//	//启用事件
//	Utils.fireEvent(eventMap);
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.Search, actionCode: 'paymentsearch_query'},
	            	{selector: '#btnCancle', evt:'click', func:events.Cancel, actionCode: 'paymentsearch_query'},	            	            	
	            ];

	Utils.createAction('fin_goodspaymentaccount_paymentsearch', actions);
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	// 目的地按编码及名称搜索
	window.doGetDestinationFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};
	function setDefaultTime(){
		//设置默认时间为当天00：00:00；
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		dsCriteria.setFieldValue('createTime', etd, 0);
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsCriteria.setFieldValue('createTime', eta, 1);
	}	
	 //适应全屏
	Utils.autoPageSize(250);
    
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});