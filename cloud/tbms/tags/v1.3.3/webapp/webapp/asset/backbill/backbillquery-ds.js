/**
 * Title: 回单查询
 * Author: vincent.deng
 * Date: 2015-03-17
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui")
	Cache=require("common").bizcache,
	// 定义数据集对象
	DataSet = {};
		
	
	// 客户资料DBAutoComplete数据集（查缓存）
	customerfldCfg = [
           { name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},           
           { name: 'customerCode ',  type: 'S', length: 12, label: '客户编码',visible : true},
           { name: 'customerName ', type: 'S', length: 12, label: '客户名称',visible : true},
           { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : false}                 
         ];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerfldCfg,{keyField  : 'customerId',codeField : 'customerCode',nameField : 'customerName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_customer").done(
	function(data){
		if(data){		
    		DataSet.customerDs.dataList(data);     		
  			DataSet.customerDs.fixedFilter('like([branchCode], "' + sessionStorage.branchCode + '%")');
			DataSet.customerDs.filtered(true);
    	}
	});
	
	// 网点资料DBAutoComplete数据集 查缓存
	branchfldCfg = [
           { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : true},
           { name: 'branchName ', type: 'S', length: 12, label: '网点名称',visible : true},
           { name: 'innerCode ', type: 'S', length: 12, label: '网点内码',visible : false}
         ];
	DataSet.branchDs = jslet.data.createDataset('branchDs', branchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_branch").done(
	function(data){
		if(data){							
    		DataSet.branchDs.dataList(data);
    		var innerCode = DataSet.branchDs.lookup('branchCode', sessionStorage.branchCode, 'innerCode');
  			DataSet.branchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
			DataSet.branchDs.filtered(true);	
    	}
	});
	
	// 目的地网点资料数据集 查缓存
	rebranchfldCfg = [
           { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : true},
           { name: 'branchName ', type: 'S', length: 12, label: '网点名称',visible : true}         
         ];
	DataSet.rebranchDs = jslet.data.createDataset('rebranchDs', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_branch").done(
	function(data){
		if(data){							
    		DataSet.rebranchDs.dataList(data);   		
    	}
	});
		
	// 目的地DBAutoComplete数据集 查缓存
	destinationfldCfg = [
           { name: 'destinationCode ',  type: 'S', length: 5, label: '目的地编码',visible : true},
           { name: 'destinationName ', type: 'S', length: 5, label: '目的地名称',visible : true},
         ];
	DataSet.destinationDs = jslet.data.createDataset('destinationDs', destinationfldCfg,{keyField  : 'destinationCode',codeField : 'destinationName',nameField : 'destinationName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_destination").done(
	function(data){
		if(data){
    		DataSet.destinationDs.dataList(data);
    	}
	});
		
	//目的网点下拉框
	var receiverBranchFldCfg =[{ name: 'branchName', type: 'S', length: 30},{ name: 'branchCode', type: 'S', length: 30}];
	DataSet.dsBackBillRb = jslet.data.createDataset('fieldReceiverBranch', receiverBranchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	
	//目的地下拉框
	var receiverBranchFldCfg =[{ name: 'destinationCode', type: 'S', length: 30},{ name: 'destinationName', type: 'S', length: 30}];
	DataSet.dsBackBillRd = jslet.data.createDataset('pub_destination', receiverBranchFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});	
	Cache.queryData("pub_destination").done(
			function(data){
				if(data){
		    		DataSet.dsBackBillRd.dataList(data);
		    	}
			});
			
	//操作网点下拉框
	var operateBranchFldCfg =[{ name: 'branchCode', type: 'S', length: 30},
	                          { name: 'branchName', type: 'S', length: 30}];
	DataSet.dsBackBillBc = jslet.data.createDataset('pub_branch', operateBranchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(
			function(data){
				if(data){
		    		DataSet.dsBackBillBc.dataList(data);
		    	}
			});
	
	//操作人下拉框
	var operatorFldCfg =[{ name: 'userId', type: 'S', length: 30},{ name: 'userCode', type: 'S', length: 30},{ name: 'userName', type: 'S', length: 30}];
	DataSet.dsBackBillOp = jslet.data.createDataset('pub_user', operatorFldCfg, {keyField: 'userId', codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(
			function(data){
				if(data){
		    		DataSet.dsBackBillOp.dataList(data);
		    	}
			});
	
	// 数据类型下拉框数据集 0-无需回单；1-未回单；2-回单中；3-已回单
	//DataSet.dsstatus = jslet.data.createEnumDataset('status','0:无需回单,1:未回单,2:回单中,3:配送中,4:已回单');
	
	DataSet.billNoDs = jslet.data.createEnumDataset('billNoDs','1:回单, 2:运单');
	
	//回单查询数据集
	var fldCfg = [
	   //{ name: 'backbillNo', type: 'S', length: 30, label: '回单号', displayWidth: 10, editControl:'DBTextArea'},	   
	   { name: 'billNo', type: 'S', length: 10000, label: ' ', displayWidth: 10, editControl:'DBTextArea'},
	   { name: 'queryType', type : 'S',label : ' ',displayWidth : 15,length : 20,defaultValue:'1',lookup:{dataset:"billNoDs"}, editControl:'DBRadioGroup'},
	   { name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"branchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},label: '寄件网点', displayWidth: 10},
	   
	   { name: 'senderCustomerId', type: 'S', length: 50, lookupSource: "customerDs", editControl: "DBSelect",label: '寄件客户', displayWidth: 12, visible:false,lookupParam: {"returnFieldMap":{"senderCustomer":"customerName"}}},
	   { name: 'senderCustomer', type: 'S', length: 50,label: '寄件客户', displayWidth: 12, editControl: {"type": "DBAutoComplete","lookupField": "senderCustomerId","onGetFilterField":"doGetCustomerFilterField"}},
	   { name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},label: '目的网点', displayWidth: 10},   
	   { name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"destinationDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetDestinationFilterField"},label: '目的地', displayWidth: 6},	   
	   { name: 'receiverCustomerId', type: 'S', length: 50, lookupSource: "customerDs", editControl: "DBSelect",label: '收件客户', displayWidth: 12, visible:false,lookupParam: {"returnFieldMap":{"receiverCustomer":"customerName"}}},
	   { name: 'receiverCustomer', type: 'S', length: 50,label: '收件客户', displayWidth: 12, editControl: {"type": "DBAutoComplete","lookupField": "receiverCustomerId","onGetFilterField":"doGetCustomerFilterField"}},	  
	   { name: 'sendTime', type: 'D', label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,valueStyle:1},
	   ];
	DataSet.dsCriteria = new jslet.data.createDataset('dsCriteria', fldCfg);
		
  //定义回单查询结果表头属性(主表格)
	fldCfg = [
       { name: 'backbillNo', type: 'S', length: 30, label: '回单号', displayWidth: 10, editControl:'DBTextArea'},  
       { name: 'waybillNo', type: 'S', length: 30, label: '运单号', displayWidth: 10, editControl:'DBTextArea'},
       { name: 'status', type: 'S', length: 5,label: '回单状态',displayWidth: 10},
       { name: 'branchCode', type: 'S', length: 50, lookup: {dataset:"pub_branch"},label: '操作网点', displayWidth: 10},
       { name: 'operator', type: 'S', length: 50, lookup: {dataset:"pub_user"},label: '操作人', displayWidth: 12},
       { name: 'operateTime', type: 'D', label: '操作时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12},
       { name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"pub_branch"},label: '寄件网点', displayWidth: 10},	   
	   { name: 'senderCustomer', type: 'S', length: 50, label: '寄件客户', displayWidth: 12},
	   { name: 'sendTime', type: 'D', label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12},
	   { name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"pub_destination"},label: '目的地', displayWidth: 6},
	   { name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"pub_branch"},label: '目的网点', displayWidth: 10},
	   { name: 'receiverCustomer', type: 'S', length: 50,label: '收件客户', displayWidth: 12},	   
	   { name: 'attachUrl', type: 'S', length: 100, label: '回单附件url', displayWidth: 10, editControl:'DBTextArea',visible:false},
	   { name: 'attachName', type: 'S', length: 100, label: '回单附件', displayWidth: 10,visible:false},
	   { name: 'attachNameShow', type: 'S', length: 100, label: '回单附件', displayWidth: 10, formula: '"<a target=\'_blank\'  style=\'color:blue!important\' data-href=\'" +[attachUrl]+ "\' onclick=\'previewImage(this)\'>" +[attachName]+ "</a>"'},
	   	 
	   { name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 12}
       
       ];
	// 创建表的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', fldCfg);
			
		var commandCellRender = {
	  			createCell: function (otd, colCfg) {
	  				var oDiv = document.createElement("div");
	  				var a = document.createElement("a");
	  				a.innerHTML = '详情';
	  				a.href = 'javascript:void(0);';
	  	            a.onclick=function(){
	  	            	setTimeout(function(){
	  	            		DataSet.showPage();
	  	            	}, 1);
	  	            }
	  	            oDiv.style.textAlign = 'center';
	  	            $(oDiv).addClass('tbl-cell-event')
	  	            otd.appendChild(oDiv);
	  	            oDiv.appendChild(a);
	  			}
	  	    };	
		// 带有特殊列表格，如编辑图标等
	 backbillTblCfg = { type: "DBTable", dataset: "dsTable",onlySpecifiedCol: false, rowHeight:28,
	            columns: [
	                  {cellRender: commandCellRender,width:100,label:'操作'}
	           ]
	    };
	 module.exports = DataSet;
});