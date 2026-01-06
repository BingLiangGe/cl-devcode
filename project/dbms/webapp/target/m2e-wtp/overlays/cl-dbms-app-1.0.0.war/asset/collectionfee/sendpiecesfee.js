/**
 * Title: 网点收款
 * Author: vincent.deng
 * Date: 2015-5-18
 */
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
		dsTableQuery = DataSet.dsTableQuery;	
		
	// 初始化控件
	dsTable.appendRecord();

	dsTable.onFieldChange(function(fieldName, fieldValue){	  
								
	   	   // 判断输入运单号
	       if(fieldName == "orderNo" && fieldValue != null) {
	    	   var orderNo = fieldValue;
	    	   	    	   	    	   	    	   	    	   
	    	   var records = [];
	    	   var datas = dsTable.dataList();
	    	   if(datas.length > 1) {
	    		   for(var i = 0; i< datas.length - 1; i++) {
	    			   records.push(datas[i]);
	    		   }
	    	   }
  	    	    			
	    	   dsTableQuery.queryUrl('/cl-restapi/collectionfee/findOrderdetails.do');
	    	   dsTableQuery.query({"orderNo" : orderNo}).done(function(data){
	    		   if(data.main.length) {
	    			   for(var i in data.main) {
	    				   records.push(data.main[i]);
	    			   }
	    			   dsTable.setFieldValue("collector", sessionStorage.userId);
	    			   dsTable.dataList(records);
	    			   setDefaultValue();	
	    		   }else{
	    			   Clui.alert("订单不存在！");	    			   	    			   
	    			   dsTable.focusEditControl("orderNo");
	    		   }
	    	   });	    	 			   
	         }	   
	 });
		
	 jslet.ui.rootFocusManager.onChangingFocus(function(ele, reverse, dataset, fieldName) {
		 if(dataset.name() === "dsTable" &&  fieldName == "sender"){
			 if(dsTable.confirm()){
				 dsTable.appendRecord();
			 }else{
				 return false;
			 }
		 }
         return true;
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
		
		//保存操作（新增，修改，删除）
		save : function() {						
			dsTable.submitUrl('/cl-restapi/collectionfee/sendpiecesfeeupdate.do');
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
		},
	    	
	};

	var actions =  [
	            	{selector: '#btnNew', evt:'click', func:events.newOne, actionCode: ''},
	            	{selector: '#btnDel', evt:'click', func:events.deleteOne, actionCode: ''},
	            	{selector: '#btnSave', evt:'click', func:events.save, actionCode: ''},	            	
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
		var size = dsTable.dataList().size;
	    dsTable.iterate(function(){
	    	this.setFieldValue('collectDate', new Date());
	    })
	}
	 //适应全屏
	Utils.autoPageSize(80);    
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});