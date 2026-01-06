/**
 * Title: 派件收款登记
 * Author: vincent.deng
 * Date: 2015-05-18
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		Filesystem = require('common').filesystem,
		moment = require('moment'),
		DataSet = require("./sendpiecesfee-ds");
	    
	//取得数据集
	var dsTable = DataSet.dsTable,		
	    dsWayBillTable = DataSet.dsWayBillTable,
	    dsTablecopy = DataSet.dsTablecopy,
	    dsGoodTable = DataSet.dsGoodTable,
	    feesDs = DataSet.feesDs;
		    		
	// 初始化控件
	dsTable.appendRecord();
	
	
   
	// 表格行选 事件
  	var func = jslet.debounce(doRowSelect, 10);
  	DataSet.dsTable.datasetListener(function(eventType, dataset) {
  		 if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
  			func.call();
  		 } 		  
  	});
  	
  	function doRowSelect(){
  		var waybillNo = dsTable.getFieldValue("waybillNo"); 		
	    dsGoodTable.queryUrl('/cl-restapi/collectionfee/findwaybillgoods.do');
	    dsGoodTable.query({"waybillNo" : waybillNo}).done(function(data){			
		   });
	    dsWayBillTable.queryUrl('/cl-restapi/collectionfee/findwaybill.do');
	    dsWayBillTable.query({"waybillNo" : waybillNo}).done(function(waybilldata){	
	    	 // 送货车辆费用总和
	    	var  datas = waybilldata.main;
	    	if(datas.length>0){
	    		var deliveryNo = datas[0].deliveryNo;
				feesDs.recordClass('com.chenlai.cloud.tms.delivery.fee.DeliveryFee');
				feesDs.queryUrl('/cl-restapi/delivery/findtotalfee.do');		
			    feesDs.query({'deliveryNo':deliveryNo}).done(function(model){
			    	dsWayBillTable.setFieldValue('vehiclefee',model.extraInfo.totalFees);
			    });
	    	}	    	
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
					
	   	   // 判断输入运单号
	       if(fieldName == "waybillNo" && fieldValue != null) {
	    	   var waybillNo = fieldValue;
	    	   
	    	   var records = [];
	    	   var datas = dsTable.dataList();
	    	   if(datas &&　datas.length > 1) {
	    		   for(var i = 0; i< datas.length - 1; i++) {
	    			   records.push(datas[i]);
	    		   }
	    	   }
  
	    	   dsTablecopy.queryUrl('/cl-restapi/collectionfee/findSendGoodsPayId.do');
	    	   dsTablecopy.query({"waybillNo" : waybillNo}).done(function(data){
	    		   var d = data.main;
	    		   if(d.length>0){
	    			   Clui.alert("该运单号已登记，请重新输入！",null,"warning");
    	    		   dsTable.setFieldValue("waybillNo",null);    				   
    				   return;
	    		   }

	    	   dsTablecopy.queryUrl('/cl-restapi/collectionfee/findwaybilldetails.do');
	    	   dsTablecopy.query({"waybillNo" : waybillNo}).done(function(data){
	    		   
	    		   var datat = data.main;
	    		   var flag = 1;
	    		   if(datat.length == 0 || typeof(datat)=='undefined'){
    	    		   Clui.alert("该运单号不存在，请重新输入！",null,"warning");
    	    		   dsTable.setFieldValue("waybillNo",null); 			   
    				   
    				   flag1 = 0;
    	    		   return;
    	    	   }
	    		   
	    		   if(datat[0].goodsPayment == null || datat[0].goodsPayment == "" || datat[0].goodsPayment == 0){
	    			   Clui.alert("该运单无代收货款信息，请重新输入！",null,"warning");
	    			   dsTable.setFieldValue("waybillNo",null); 
    				   return;
	    		   }
	    		   var flag2 = 1;
	    		   for(var i in data.main){
	    			   if(sessionStorage.branchCode!=data.main[i]["receiverBranch"]){
	    				   Clui.alert("本网点不是此运单目的网点，不能登记！");	 
	    				   dsTable.setFieldValue("waybillNo",null);     				   
	    				   flag2 = 0;
	    				   break;
	    			   }
	    		   }
	    		   	    		  
	    	   if(flag != 0 && flag2 != 0){
	    			
	    	   dsTable.queryUrl('/cl-restapi/collectionfee/findwaybilldetails.do');
	    	   dsTable.query({"waybillNo" : waybillNo}).done(function(data){
	    		   if(data && data.main) {
	    			   for(var i in data.main) {
	    				   records.push(data.main[i]);
	    			   }
	    		   }
	    		   dsTable.dataList(records);
	    		   setDefaultValue();
	    		      		  
	    		   dsTable.iterate(function(){
	    				var receiverBranch = dsTable.getFieldValue('receiverBranch');
	    				var senderBranch = dsTable.getFieldValue('senderBranch');
	    				var branch = dsTable.getFieldValue('branchCode');
	    				
	    				if(receiverBranch !=null && senderBranch !=null && branch!=null ){
	    					var curReceiverBranch = findRecord(DataSet.branchCenterDs.dataList(),receiverBranch);
	    					var curSenderBranch = findRecord(DataSet.branchCenterDs.dataList(),senderBranch);
	    					
	    					var receiverRoute = getRoute(curReceiverBranch);
	    					var senderRoute = getRoute(curSenderBranch);
	    					senderRoute.reverse();
	    					var allRoutes = receiverRoute.concat(senderRoute);
	    					
	    					var  allRoute = [];	    					
	    					for(var i=0;i<allRoutes.length;i++) {
	    						if(allRoutes[i]!=allRoutes[i+1]){
	    							allRoute.push(allRoutes[i]);
	    						}
	    					}
	    					console.log(allRoute);
	    					
	    					var branchIndex = allRoute.indexOf(branch);
	    					if(branchIndex > -1) {
	    						var payTarget = allRoute[branchIndex+1];
	    						var payMethod = dsTable.getFieldValue("payMethod");
	    						if(payMethod==3){
	    							dsTable.setFieldValue('payTarget',curReceiverBranch.settlementCenter);
	    						}else{
	    							dsTable.setFieldValue('payTarget',payTarget);
	    						}
    							
	    					}
	    				}			
	    		   });
	    		   
	    		   dsGoodTable.queryUrl('/cl-restapi/collectionfee/findwaybillgoods.do');
	    		   dsGoodTable.query({"waybillNo" : waybillNo}).done(function(data){
	    			   dsWayBillTable.queryUrl('/cl-restapi/collectionfee/findwaybill.do');
		    		   dsWayBillTable.query({"waybillNo" : waybillNo}).done(function(data){	    			   
		    		   });
	    		   });	    		
	    	   });
	    	   //return false;	    			   
	         }
	    	   
	    	});
	    	   
	    	   });
	   	   }
	       
	  	 if(fieldName == "payMethod" && fieldValue != null) {
			 var payMethod = fieldValue;
			
 				var receiverBranch = dsTable.getFieldValue('receiverBranch');
 				var senderBranch = dsTable.getFieldValue('senderBranch');
 				var branch = receiverBranch;
 				
 				if(receiverBranch !=null && senderBranch !=null && branch!=null ){
 					var curReceiverBranch = findRecord(DataSet.branchCenterDs.dataList(),receiverBranch);
 					var curSenderBranch = findRecord(DataSet.branchCenterDs.dataList(),senderBranch);
 					
 					var receiverRoute = getRoute(curReceiverBranch);
 					var senderRoute = getRoute(curSenderBranch);
 					senderRoute.reverse();
 					var allRoute = receiverRoute.concat(senderRoute);
 					
 					console.log(allRoute);
 					
 					var branchIndex = allRoute.indexOf(branch);
 					if(branchIndex > -1) {
 						var payTarget = allRoute[branchIndex+1];					
 						if(payMethod==3){
 							dsTable.setFieldValue('payTarget',curSenderBranch.settlementCenter);
 							dsTable.setFieldValue('branchCode',curReceiverBranch.settlementCenter);
 						}else{
 							dsTable.setFieldValue('payTarget',payTarget);
 							dsTable.setFieldValue('branchCode',branch);
 						}
							
 					}
 				}			
 		   
		 }
	 });
	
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
	/**
	 * 事件组
	 */
	var events = {
		//新增
		newOne : function() {
		    dsTable.appendRecord();
		    
		},
		
		//删除
		deleteOne : function() {
			Clui.confirm("确认删除正在登记的记录？",function(){
				dsTable.deleteRecord();		
			});
				
		},
		
		//保存
		save : function() {
						
			dsTable.submitUrl('/cl-restapi/collectionfee/sendpiecesfeesave.do');
			dsTable.submit().done(function(data){
				 var saveOk = data.extraInfo.success;
				 if(saveOk=="操作成功"){
					 Clui.alert("保存成功！");
					 dsTable.dataList(null);
					 dsWayBillTable.dataList(null);
					 dsGoodTable.dataList(null);
					 dsTable.appendRecord();
				 }else{
					 Clui.alert('保存失败！');
				 }				
			});
		},
	    	
	};
	
//	var eventMap = {
//		"#btnNew click" : events.newOne,       
//		"#btnDel click" : events.deleteOne,
//		'#btnSave click':events.save
//	}
//	
//	//启用事件
//	Utils.fireEvent(eventMap);
	
	var actions =  [
	            	{selector: '#btnNew', evt:'click', func:events.newOne, actionCode: 'goodspaymentcollect_edit'},
	            	{selector: '#btnDel', evt:'click', func:events.deleteOne, actionCode: 'goodspaymentcollect_edit'},
	            	{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'goodspaymentcollect_edit'},	            	
	            ];

	Utils.createAction('fin_goodspaymentcollect_sendpiecesfee', actions);
	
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
	
	//设置页面默认值
	function setDefaultValue(){		
		dateStart = new Date();				
		dsTable.setFieldValue('collectDate', dateStart);	
	}
	 //适应全屏
	Utils.autoPageSize(500);
    
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});