/**
 * Title: 货款修改
 * Author: vincent.deng
 * Date: 2015-05-22
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./sendgoodspayfeemodify-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');    
	var user = Utils.getUser();
	
	//取得数据集
	var dsTable = DataSet.dsTable,		
	    dsCriteria = DataSet.dsCriteria;
	//如果不是中心，按钮置灰
	var isSettlementCenter = user.isSettlementCenter;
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
		
		
	  	 if(fieldName == "payMethod" && fieldValue != null) {
			 var payMethod = fieldValue;

 				if(payMethod==3){
					dsTable.setFieldValue('branchCodeCollect',user.settlementCenter);
					dsTable.setFieldValue('branchCode',user.branchCode);
				}else{
					dsTable.setFieldValue('branchCodeCollect',user.branchCode);
					//dsTable.setFieldValue('branchCode',user.branchCode);
				}
// 				var receiverBranch = dsTable.getFieldValue('receiverBranch');
// 				var senderBranch = dsTable.getFieldValue('senderBranch');
// 				var branch = receiverBranch;
// 				if(receiverBranch !=null && senderBranch !=null && branch!=null ){
// 					var curReceiverBranch = findRecord(DataSet.branchCenterDs.dataList(),receiverBranch);
// 					var curSenderBranch = findRecord(DataSet.branchCenterDs.dataList(),senderBranch);
// 					
// 					var receiverRoute = getRoute(curReceiverBranch);
// 					var senderRoute = getRoute(curSenderBranch);
// 					senderRoute.reverse();
// 					var allRoute = receiverRoute.concat(senderRoute);
// 					
// 					console.log(allRoute);
// 					
// 					var branchIndex = allRoute.indexOf(branch);
// 					if(branchIndex > -1) {
// 						var payTarget = allRoute[branchIndex+1];					
// 						if(payMethod==3){
// 							dsTable.setFieldValue('payTarget',curSenderBranch.settlementCenter);
// 							dsTable.setFieldValue('branchCode',curReceiverBranch.settlementCenter);
// 						}else{
// 							dsTable.setFieldValue('payTarget',payTarget);
// 							dsTable.setFieldValue('branchCode',branch);
// 						}
//							
// 					}
// 				}					 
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
				 var innerCode = user.innerCode;
				 dsCriteria.setFieldValue('innerCode', innerCode);				 
			 }
			 $("#table").showLoading();
			 dsTable.queryUrl('/cl-restapi/collectionfee/findsendgoodspayinfo.do');
	    	 dsTable.query(dsCriteria.getRecord()).done(function(data){	
    		   $("#table").hideLoading();
	    	   var records = [];	 
	  		   if(data && data.main) {
    			   for(var i in data.main) {
    				   records.push(data.main[i]);
    			   }
    		   }
    		   dsTable.dataList(records);
    		   
    		      		  
    		   dsTable.iterate(function(){
    			   var payMethod = dsTable.getFieldValue("payMethod");
    			   if(payMethod==3){
   					dsTable.setFieldValue('branchCodeCollect',user.settlementCenter);
   					dsTable.setFieldValue('branchCode', user.branchCode);
	   				}else{
	   					dsTable.setFieldValue('branchCodeCollect', user.branchCode);
	   					//dsTable.setFieldValue('branchCode', user.branchCode);
	   				}
//    				var receiverBranch = dsTable.getFieldValue('receiverBranch');
//    				var senderBranch = dsTable.getFieldValue('senderBranch');
//    				var branch = receiverBranch;
//    				
//    				if(receiverBranch !=null && senderBranch !=null && branch!=null ){
//    					var curReceiverBranch = findRecord(DataSet.branchCenterDs.dataList(),receiverBranch);
//    					var curSenderBranch = findRecord(DataSet.branchCenterDs.dataList(),senderBranch);
//    					
//    					var receiverRoute = getRoute(curReceiverBranch);
//    					var senderRoute = getRoute(curSenderBranch);
//    					senderRoute.reverse();
//    					var allRoutes = receiverRoute.concat(senderRoute);
//    					
//    					var  allRoute = [];	    					
//    					for(var i=0;i<allRoutes.length;i++) {
//    						if(allRoutes[i]!=allRoutes[i+1]){
//    							allRoute.push(allRoutes[i]);
//    						}
//    					}
//    					console.log(allRoute);
//    					
//    					var branchIndex = allRoute.indexOf(branch);
//    					if(branchIndex > -1) {
//    						var payTarget = allRoute[branchIndex+1];
//    						var payMethod = dsTable.getFieldValue("payMethod");
//    						if(payMethod==3){    							
//    							dsTable.setFieldValue('payTarget',curSenderBranch.settlementCenter);
//    							dsTable.setFieldValue('branchCode',curReceiverBranch.settlementCenter);
//    						}else{
//    							dsTable.setFieldValue('payTarget',payTarget);
//    							dsTable.setFieldValue('branchCode',branch);
//    						}
//							
//    					}
//    				}			
    		   });
	    		 
	    		 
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
			    $("#table").showLoading();
				dsTable.submit().done(function(data){
					$("#table").hideLoading();
					 if(!data) { 
					        return;
					    }
					var saveOk = data.extraInfo.success;
					if(saveOk=="操作成功"){
						 Clui.alert("修改成功！");
						 var receiverBranch = dsCriteria.getFieldValue("receiverBranch");
						 var senderBranch = dsCriteria.getFieldValue("senderBranch");
						 if(receiverBranch==null && senderBranch == null){
							 var innerCode = user.innerCode;
							 dsCriteria.setFieldValue('innerCode', innerCode);				 
						 }
						 dsTable.queryUrl('/cl-restapi/collectionfee/findsendgoodspayinfo.do');
				    	 dsTable.query(dsCriteria.getRecord()).done(function(data){	
				    		 
				    		   var records = [];	 
					  		   if(data && data.main) {
				    			   for(var i in data.main) {
				    				   records.push(data.main[i]);
				    			   }
				    		   }
				    		   dsTable.dataList(records);
				    		   
				    		      		  
				    		   dsTable.iterate(function(){
				    			   var payMethod = dsTable.getFieldValue("payMethod");
				    			   if(payMethod==3){
				   					dsTable.setFieldValue('branchCodeCollect', user.settlementCenter);
				   					dsTable.setFieldValue('branchCode', user.branchCode);
					   				}else{
					   					dsTable.setFieldValue('branchCodeCollect', user.branchCode);
					   					//dsTable.setFieldValue('branchCode', user.branchCode);
					   				}
//				    				var receiverBranch = dsTable.getFieldValue('receiverBranch');
//				    				var senderBranch = dsTable.getFieldValue('senderBranch');
//				    				var branch = receiverBranch;
//				    				
//				    				if(receiverBranch !=null && senderBranch !=null && branch!=null ){
//				    					var curReceiverBranch = findRecord(DataSet.branchCenterDs.dataList(),receiverBranch);
//				    					var curSenderBranch = findRecord(DataSet.branchCenterDs.dataList(),senderBranch);
//				    					
//				    					var receiverRoute = getRoute(curReceiverBranch);
//				    					var senderRoute = getRoute(curSenderBranch);
//				    					senderRoute.reverse();
//				    					var allRoutes = receiverRoute.concat(senderRoute);
//				    					
//				    					var  allRoute = [];	    					
//				    					for(var i=0;i<allRoutes.length;i++) {
//				    						if(allRoutes[i]!=allRoutes[i+1]){
//				    							allRoute.push(allRoutes[i]);
//				    						}
//				    					}
//				    					console.log(allRoute);
//				    					
//				    					var branchIndex = allRoute.indexOf(branch);
//				    					if(branchIndex > -1) {
//				    						var payTarget = allRoute[branchIndex+1];
//				    						var payMethod = dsTable.getFieldValue("payMethod");
//				    						if(payMethod==3){    							
//				    							dsTable.setFieldValue('payTarget',curSenderBranch.settlementCenter);
//				    							dsTable.setFieldValue('branchCode',curReceiverBranch.settlementCenter);
//				    						}else{
//				    							dsTable.setFieldValue('payTarget',payTarget);
//				    							dsTable.setFieldValue('branchCode',branch);
//				    						}
//											
//				    					}
//				    				}			
				    		   });
				    		 
				    	 });										    		 				    	 
					 }else{
						 Clui.alert('修改失败！');
					 }																								
				     });						
		}	    	
	};
	
	function findRecord(dataList,branchCode) {
		var returnObj;
		$.each(dataList, function(key, obj) {
			if(obj.branchCode == branchCode) {
				returnObj = obj;
				return false;
			}
		});
		return returnObj;
	}
	
	function getRoute(curBranch) {
		var route = [];
		
		console.log(DataSet.branchCenterDs.dataList());
		
		//表示一级网点
		if(curBranch.branchType == 3){
			console.log('当前为一级网点：BranchCode : '+curBranch.branchCode);
			route.push(curBranch.branchCode);
			var centerBranch = findRecord(DataSet.branchCenterDs.dataList(),curBranch.parentBranch);
			console.log('财务中心网点编号：BranchCode : '+centerBranch.branchCode);
			route.push(centerBranch.branchCode);
		}
		
		//表示二级网点
		else if(curBranch.branchType == 4){
			console.log('当前为二级网点：BranchCode : '+curBranch.branchCode);
			route.push(curBranch.branchCode);
			
			var parentBranch = findRecord(DataSet.branchCenterDs.dataList(),curBranch.parentBranch);
			console.log('一级网点编号 : '+parentBranch.branchCode);
			route.push(parentBranch.branchCode);
			
			var centerBranch = findRecord(DataSet.branchCenterDs.dataList(),parentBranch.parentBranch);
			console.log('财务中心网点编号：BranchCode : '+centerBranch.branchCode);
			route.push(centerBranch.branchCode);
		}
		//表示财务中心
		else if(curBranch.branchType == 2){
			console.log('当前为财务中心网点：BranchCode : '+curBranch.branchCode);
			route.push(curBranch.branchCode);
		}
		return route;
	}
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.Search, actionCode: 'sendgoodspayfeemodify_query'},
	            	{selector: '#btnCancle', evt:'click', func:events.Cancel, actionCode: 'sendgoodspayfeemodify_query'},
	            	{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'sendgoodspayfeemodify_edit'},	            	
	            ];

	BizCommonUtils.createAction('fin_goodspaymentcollect_sendgoodspayfeemodify', actions);
	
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
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});