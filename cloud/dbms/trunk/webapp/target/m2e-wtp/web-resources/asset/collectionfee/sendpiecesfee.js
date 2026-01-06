/**
 * Title: 网点收款
 * Author: vincent.deng
 * Date: 2015-5-18
 */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./sendpiecesfee-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	
	//取得数据集
	var dsTable = DataSet.dsTable,
		dsTableQuery = DataSet.dsTableQuery;
	
	// 初始化控件
	dsTable.appendRecord();

	//记录不存在的订单
	var notOrderNo = [];
	
	dsTable.onFieldChange(function(fieldName, fieldValue){	  
								
	   	   // 判断输入运单号
	       if(fieldName == "orderNo" && fieldValue != null) {
	    	   var orderNo = fieldValue;   	    			
	    	   dsTableQuery.queryUrl('/cl-restapi/collectionfee/findOrderdetails.do');
	    	   dsTableQuery.query({"orderNo" : orderNo}).done(function(data){
	    		   if(data.main.length) {
	    			   dsTable.cloneRecord(dsTableQuery.getRecord(), dsTable.getRecord());
	    			   dsTable.setFieldValue('collector', user.userId);
	    			   dsTable.setFieldValue('collectDate', new Date());
	    		   }else{
	    			   notOrderNo.push(orderNo);
	    			   dsTable.focusEditControl("orderNo");
	    			   Clui.show(orderNo+"订单不存在！","error");
	    		   }
	    	   });	    	 			   
	         }	   
	 });
		
	 jslet.ui.rootFocusManager.onChangingFocus(function(ele, reverse, dataset, fieldName) {
		 if(dataset.name() === "dsTable" &&  fieldName == "dispatcher"){
			 if(dsTable.confirm()){
				 dsTable.appendRecord();
			 }else{
				 return false;
			 }
		 }
         return true;
     });
	
	 
	 /**
	  * 效验存在的订单编号
	  */
	 var checkOrderNo = function(orderNo){
		 var size = notOrderNo.length;
		 if(size < 1 ){
			 return true;
		 }
		 for(var i = 0 ; i < size ; i++ ){
			var notOrder = notOrderNo[i];
			if(orderNo == notOrder){
				return false;
			}
		 }
		 return true;
	 }
	 
	/**
	 * 事件组
	 */
	var events = {
		//新增
		newOne : function() {
			var records = dsTable.dataList();
			for(var i = 0,len = records.length ; i < len ; i++ ){
				var orderNo = records[i].orderNo;
				if(!checkOrderNo(orderNo)){
					Clui.show(orderNo+"订单不存在！","error");		 
					return;
				}
				if(orderNo === undefined){
					Clui.show("订单不能为空！","error");		 
					return;
				}
			}
			dsTable.appendRecord();
		},
		
		//删除
		deleteOne : function() {
			Clui.confirm("确认删除正在登记的记录？",function(){
				dsTable.deleteRecord();		
			});
				
		},
		
		//保存操作（新增，修改，删除）
		save : function() {
			// 订单保存，效验id是否存在
			 var size = notOrderNo.length;
			 if(size > 0 ){
				var records = dsTable.dataList();
				for(var i = 0,len = records.length ; i < len ; i++ ){
					var orderNo = records[i].orderNo;
					if(!checkOrderNo(orderNo)){
						Clui.alert("["+orderNo+"]订单不存在！");		 
						return;
					}
				}
			}
				
			dsTable.submitUrl('/cl-restapi/collectionfee/sendpiecesfeeupdate.do');
			if(dsTable.confirm()){
				dsTable.submit().done(function(data){
					if(!data) { 
						return;
					}
					var saveOk = data.extraInfo.success;
					if(saveOk=="操作成功"){
						Clui.alert("保存成功！");
						dsTable.dataList(null);				
						dsTable.appendRecord();
					}else{
						Clui.alert('保存失败！');
					}
				});
			}
		},
	    	
	};

	var actions =  [
	            	{selector: '#btnNew', evt:'click', func:events.newOne, actionCode: ''},
	            	{selector: '#btnDel', evt:'click', func:events.deleteOne, actionCode: ''},
	            	{selector: '#btnSave', evt:'click', func:events.save, actionCode: ''},	            	
	            ];

	BizCommonUtils.createAction('d_fin_goodspaymentcollect_br', actions);
	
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
	
	 //适应全屏
	Utils.autoPageSize(80);    
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});