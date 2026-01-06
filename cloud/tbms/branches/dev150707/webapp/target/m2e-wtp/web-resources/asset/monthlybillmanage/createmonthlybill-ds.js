/**
 * Title:生成月结单
 * Author: Summer.Wu
 * Date: 2015-04-10
 */
define(function(require,exports,module){
	
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Cache = require("bizcommon").bizcache,
		DataSet = {},
		fld = [];//定义dataset结构对象;
		Synchronizer = require("common").synchronizer;//引入同步器
	
	 // 加载同步器
	synchronizer = new Synchronizer(2);
	
	var Utils = require('common').utils;
	
	var user = Utils.getUser();
	
	//当前登录的用户信息
	var tenantId = user.tenantId,
		branchCode = user.branchCode,
		innerCode = user.innerCode;
	
	
	//子网点
	fld = [ 
		     {name : 'branchCode',type : 'S',length : 10,label : '网点编号'},
		     {name : 'branchName',type : 'S',length : 10,label : '网点名称'}
	];
	DataSet.dsSubBranch = new jslet.data.createDataset('dsSubBranch', fld,
    {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset: true}
	);
	DataSet.dsSubBranch.recordClass('com.chenlai.cloud.paas.branch.Branch');
	DataSet.dsSubBranch.queryUrl("/cl-restapi/branch/getsubbranch.do");
	
	//客户信息
	fld = [
	       	 {name : 'customerName',type : 'S',length : 35,label : '客户名称'}, 
	         {name : 'branchCode',type : 'S',length : 15,label : '网点编号',visible:false},
	         {name: 'tenantId', type: 'S', length: 60, label: "租户", visible:false}
    ];
	DataSet.dsCustomer = new jslet.data.createDataset('dsCustomer', fld,
		     {keyField: 'customerName',codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset: true}
	);
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		var doneEvent = DataSet.dsSubBranch.query();
    		if (doneEvent) {
    			doneEvent.done(function(result) {
    				if (result && result.main) {
    					DataSet.dsSubBranch.dataList(result.main);
    					var subBranchData = DataSet.dsSubBranch.dataList();
    		    		var customer = new Array();
    		    		$.each(data, function(key, customerData){
    		    			$.each(subBranchData, function(key, subBranchData){
    			    			if(customerData.branchCode ===subBranchData.branchCode){
    			    				customer.push(customerData);
    			    			}
    		    			})
    					})
    		    		DataSet.dsCustomer.dataList(customer);
    				}
    			})
    		}
    	}
    });
	
	//目的地信息
	fld = [
		       {name: 'destinationCode', type: 'S', length: 18, label: "目的地编号"},
		       {name: 'destinationName', type: 'S', length: 60, label: "目的地名称"},
		       {name: 'tenantId', type: 'S', length: 60, label: "租户", visible:false},
		       {name: 'innerCode', type: 'S', length: 60, label: "内部编码", visible:false},
	];
	DataSet.destinationDs = new jslet.data.createDataset('destinationDs', fld, 
		{	keyField: 'destinationCode', codeField: 'destinationCode', nameField: 'destinationName', autoRefreshHostDataset: true});
	Cache.queryData("pub_destination").done(function(data){
		if(data){
			DataSet.destinationDs.dataList(data);
			DataSet.destinationDs.fixedFilter('[tenantId] == "'+tenantId+'"');
			DataSet.destinationDs.filtered(true);
		}
		synchronizer.endTask();
	});
	
	//用户信息
	fld = [
		         {name : 'userName',type : 'S',length : 60,label : '用户名称'}, 
		         {name : 'userId',type : 'N',length : 15,label : '用户ID'},
		         {name : 'branchCode',type : 'S',length : 15,label : '网点编号'}
    ];
	DataSet.dsUser = new jslet.data.createDataset('dsUser', fld,
	{keyField: 'userId',codeField: 'userName', nameField: 'userName', autoRefreshHostDataset: true}
	);
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		DataSet.dsUser.dataList(data);
    		DataSet.dsUser.fixedFilter('[branchCode] == "'+branchCode+'"');
			DataSet.dsUser.filtered(true);
    	}
    });
	
	//网点
	fld = [ 
		         {name : 'branchCode',type : 'S',length : 12,label : '网点编号'},
		         {name : 'branchName',type : 'S',length : 20,label : '网点名称'}, 
		         {name: 'tenantId', type: 'S', length: 60, label: "租户", visible:false},
	];
		
	DataSet.dsBranch = new jslet.data.createDataset('dsBranch', fld,
			     {keyField: 'branchCode',codeField: 'branchCode', nameField: 'branchName', autoRefreshHostDataset: true}
	);
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
			DataSet.dsBranch.fixedFilter('[tenantId] == "'+tenantId+'"');
			DataSet.dsBranch.filtered(true);
		}
		synchronizer.endTask();
	});
	
	//查询信息
	fld = [
	       		 {name : 'customer',type : 'S',length : 60,label : '客户名称', lookup: {dataset:"dsCustomer"}, editControl: {"type": "DBAutoComplete"}},
		         {name : 'sendDate',type : 'D',length : 60,label : '寄件日期', displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15,length : 20, valueStyle: 1}
    ];
	DataSet.dsDataCriteria = new jslet.data.createDataset('dsDataCriteria', fld);
	
	//运单信息
	fld = [ 
		         { name: 'showWayBillAction',  type: 'S', length: 15,displayWidth: 5, label: '操作', fixedValue: '<span class="tbl-cell-event" >详细</span>', alignment:'center',  displayWidth: 4, readOnly: true, 
     	 		   urlExpr: '"javascript:showWayBillAction(\'" +[wayBillNo]+ "\')"', urlTarget:'_self'},
	        	 {name : 'wayBillNo',type : 'S',length : 12, displayWidth: 10, label : '运单号', aggraded:true},
	        	 {name : 'senderBranch',type : 'S',length : 12, displayWidth: 10, label : '寄件网点', lookup: {dataset:"dsBranch"}},
	        	  {name : 'senderTel',type : 'S',length : 60, displayWidth: 10, label : '电话号码',visible:false},
		         {name : 'senderCustomer',type : 'S',length : 60, displayWidth: 10, label : '寄件客户'}, 
		         {name : 'createTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '寄件日期'}, 
		         {name : 'receiverCustomer',type : 'S',length : 60, displayWidth: 10, label : '收件客户'}, 
		         {name : 'receiverDestination',type : 'S',length : 60, displayWidth: 8, label : '目的地', lookup: {dataset:"destinationDs"}}, 
		         {name : 'receiverBranch',type : 'S',length : 25, displayWidth: 8, label : '目的网点', lookup: {dataset:"dsBranch"}}, 
		         {name : 'prepaidAmount',type : 'N',length : 10, displayWidth: 6,scale:2, label : '月结金额', aggraded:true},
	];
	DataSet.dsWayBill = new jslet.data.createDataset('dsWayBill', fld);
	
	//打印信息
	fld = [ 
		   		 {name : 'monthlyBillNo',type : 'S',displayWidth : 8,label : '月结单号', aggraded:true},
		    	 {name : 'customerName',type : 'S',length : 60, displayWidth: 12, label : '客户名称'},
		    	 {name : 'branchCode',type : 'S',length : 60, displayWidth: 8, label : '操作网点', lookup: {dataset:"dsBranch"}},
		         {name : 'monthlyAmount',type : 'N',length : 10,scale: 2, displayWidth: 10, label : '月结金额（元）', aggraded:true}, 
		         {name : 'creator',type : 'S',length : 60, displayWidth: 8, label : '月结单登记人', lookup: {dataset:"dsUser"}},
		         {name : 'createTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '月结单生成日期'},
	];
	DataSet.dsPrintInfo = new jslet.data.createDataset('dsPrintInfo', fld);
	
	module.exports = DataSet;
});