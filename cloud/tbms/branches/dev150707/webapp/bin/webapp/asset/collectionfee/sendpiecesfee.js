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
		moment = require('moment'),
		DataSet = require("./sendpiecesfee-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');    
	var user = Utils.getUser();
	
	//取得数据集
	var dsTable = DataSet.dsTable,		
	    dsWayBillTable = DataSet.dsWayBillTable,
	    dsTablecopy = DataSet.dsTablecopy,
	    dsGoodTable = DataSet.dsGoodTable,
	    feesDs = DataSet.feesDs;
	
	//初始化    		
	initialize();
	
	//初始化
	function initialize() {
		// 初始化控件
		dsTable.appendRecord();
		dsTable.setFieldValue('collectAmount',0);
		dsTable.setFieldValue('goodsPayment',0); 
	}
   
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
  	
   function changeState(){ 	   	   
	    var collectAmount = dsTable.getFieldValue("collectAmount");;
		var goodspayAmount = dsTable.getFieldValue("goodsPayment");
		if(collectAmount<goodspayAmount){
			dsTable.setFieldValue("paymentState",1);
		}else{
			dsTable.setFieldValue("paymentState",2);
		}	   		
  	}
	
	dsTable.onFieldChange(function(fieldName, fieldValue){	  
				
			if(fieldName == "collectAmount" && fieldValue != null){
				changeState();
			}
					
	   	   // 判断输入运单号
	       if(fieldName == "waybillNo" && fieldValue != null) {
	    	   var waybillNo = fieldValue;
	    	   
	    	   dsTablecopy.queryUrl('/cl-restapi/collectionfee/findSendGoodsPayId.do');
	    	   dsTablecopy.query({"waybillNo" : waybillNo}).done(function(data){
	    		   var d = data.main;
	    		   if(d.length > 0 && d[0].collectState != 0){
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
	    		   	    		  
	    	   if(flag != 0 && flag2 != 0){
	    			
	    		 dsTablecopy.queryUrl('/cl-restapi/collectionfee/findwaybilldetails.do');
	    		 dsTablecopy.query({"waybillNo" : waybillNo}).done(function(data){
	    		   if(dsTablecopy.recordCount() > 0) {
	    	   	    			
	    		       dsTable.setFieldValue('payMethod', data.main[0].payMethod);
	    			   dsTable.setFieldValue('collectId', data.main[0].collectId);
	    			   dsTable.setFieldValue('goodsName', data.main[0].goodsName);
	    			   dsTable.setFieldValue('quantity', data.main[0].quantity);
	    			   dsTable.setFieldValue('goodsPayment', data.main[0].goodsPayment); 
	    			   dsTable.setFieldValue('collectAmount', data.main[0].collectAmount);	    			   
	    			   dsTable.setFieldValue('senderBranch', data.main[0].senderBranch );
	    			   dsTable.setFieldValue('collector', data.main[0].collector);	    			  
	    			   dsTable.setFieldValue('branchCode', data.main[0].branchCode);	    			  
	    			   dsTable.setFieldValue('receiverBranch', data.main[0].receiverBranch);
	    		   }
	    		
	    		   setDefaultValue();
	    		   changeState(); 
	    		    			    		   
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
			if(payMethod==3 && user.isSettlementCenter == 0){// 非财务中心选择POS机支付
				dsTable.setFieldValue('branchCode', user.branchCode);
				dsTable.setFieldValue('branchCodeCollect', user.settlementCenter);
			}else{
				dsTable.setFieldValue('branchCode', user.branchCode);
				dsTable.setFieldValue('branchCodeCollect', user.branchCode);
			}
		 }
	 });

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
			$("#table").showLoading();
			dsTable.submit().done(function(data){
				$("#table").hideLoading();
				 if(!data) { 
				        return;
				    } 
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
	
	var actions =  [
	            	{selector: '#btnNew', evt:'click', func:events.newOne, actionCode: 'goodspaymentcollect_edit'},
	            	{selector: '#btnDel', evt:'click', func:events.deleteOne, actionCode: 'goodspaymentcollect_edit'},
	            	{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'goodspaymentcollect_edit'},	            	
	            ];

	BizCommonUtils.createAction('fin_goodspaymentcollect_sendpiecesfee', actions);
	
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
		var size = dsTable.dataList().size;
	    dsTable.iterate(function(){
	    	this.setFieldValue('collectDate', new Date());
	    	 var payMethod = dsTable.getFieldValue("payMethod");
				if(payMethod==3){
					dsTable.setFieldValue('branchCodeCollect', user.settlementCenter);
					dsTable.setFieldValue('branchCode', user.branchCode);
				}else{
					dsTable.setFieldValue('branchCodeCollect', user.branchCode);
					dsTable.setFieldValue('branchCode', user.branchCode);
				}
	    })
	}
	
	//收款人按回车或者TAB键后新增一行
   jslet.ui.rootFocusManager.onChangingFocus(function(ele, reverse, dataset, fieldName) {
       if ((dataset.name() === 'dsTable'  && fieldName == 'collector')) { 
    	    dsTable.appendRecord(); 
    	    dsTable.setFieldValue('collectDate', new Date());
    	    dsTable.setFieldValue("collector", user.userId);
    	 	var payMethod = dsTable.getFieldValue("payMethod");
			if(payMethod==3){
				dsTable.setFieldValue('branchCodeCollect', user.settlementCenter);
				dsTable.setFieldValue('branchCode', user.branchCode);
			}else{
				dsTable.setFieldValue('branchCodeCollect', user.branchCode);
				dsTable.setFieldValue('branchCode', user.branchCode);
			}
           return false;
       }
       return true;
   });
	
	 //适应全屏
	Utils.autoPageSize(500);
    
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});