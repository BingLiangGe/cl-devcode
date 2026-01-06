/**
 * Title: 货款修改
 * Author: vincent.deng
 * Date: 2015-05-22
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("utils"),
		Clui = require("clui"),
		Filesystem = require('filesystem'),
		moment = require('moment'),
		DataSet = require("./sendgoodspayfeemodify-ds");
	    
	//取得数据集
	var dsTable = DataSet.dsTable,		
	    dsCriteria = DataSet.dsCriteria;
	//如果不是中心，按钮置灰
	var isSettlementCenter = sessionStorage.getItem("isSettlementCenter");
	if(isSettlementCenter == 0){
		dsCriteria.readOnly(true);
		$("#btnSearch").attr('disabled',true);
		$("#btnCancle").attr('disabled',true);
		$("#btnSave").attr('disabled',true);
	}
	
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	setDefaultTime();

	var rule = {condition: '[waybillNo] != ""',
		rules:[
			{field: 'collectAmount', meta: {disabled: true}},
			{field: 'payMethod', meta: {disabled: true}},
			{field: 'collectDifference', meta: {disabled: true}},
		]
	};
	
	dsTable.contextRules([rule]);
	dsTable.enableContextRule();
		
	function doRowSelect(){
  		var waybillNo = dsTable.getFieldValue("waybillNo"); 		
	    dsGoodTable.queryUrl('/cl-restapi/collectionfee/findwaybillgoods.do');
	    dsGoodTable.query({"waybillNo" : waybillNo}).done(function(data){			
		   });
	    dsWayBillTable.queryUrl('/cl-restapi/collectionfee/findwaybill.do');
	    dsWayBillTable.query({"waybillNo" : waybillNo}).done(function(data){	    			   
	   });
  	}
	
	
	dsTable.onFieldChange(function(fieldName, fieldValue){	  				
		if(fieldName == "collectAmount" && fieldValue != null){
				var collectAmount = fieldValue;
				var goodspayAmount = dsTable.getFieldValue("goodsPayment");
				if(collectAmount<goodspayAmount){
					dsTable.setFieldValue("paymentState",1);
				}else{
					dsTable.setFieldValue("paymentState",2);
				}
				
			}			
	 });
	
	
	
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
			 dsTable.queryUrl('/cl-restapi/collectionfee/findsendGoodsPayInfo.do');
	    	 dsTable.query(dsCriteria.getRecord()).done(function(data){	    		 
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
		},
		
		//保存
		save : function(){
			//判断是否选择了数据	
			    dsTable.submitUrl('/cl-restapi/collectionfee/modiflysendgoodspay.do');
				dsTable.submit().done(function(data){
					var saveOk = data.extraInfo.success;
					if(saveOk=="操作成功"){
						 Clui.alert("修改成功！");
						 var receiverBranch = dsCriteria.getFieldValue("receiverBranch");
						 var senderBranch = dsCriteria.getFieldValue("senderBranch");
						 if(receiverBranch==null && senderBranch == null){
							 var innerCode = sessionStorage.innerCode;
							 dsCriteria.setFieldValue('innerCode', innerCode);				 
						 }
						 dsTable.queryUrl('/cl-restapi/collectionfee/findsendGoodsPayInfo.do');
				    	 dsTable.query(dsCriteria.getRecord()).done(function(data){	    		 				    		 
				    	 });										    		 				    	 
					 }else{
						 Clui.alert('修改失败！');
					 }																								
				     });						
		}	    	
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
	            	{selector: '#btnSearch', evt:'click', func:events.Search, actionCode: 'sendgoodspayfeemodify_query'},
	            	{selector: '#btnCancle', evt:'click', func:events.Cancel, actionCode: 'sendgoodspayfeemodify_query'},
	            	{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'sendgoodspayfeemodify_edit'},	            	
	            ];

	Utils.createAction('fin_goodspaymentcollect_sendgoodspayfeemodify', actions);
	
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
	Utils.autoPageSize(100);
    
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});