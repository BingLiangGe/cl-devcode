/**
 * Title:修改月结单
 * Author: Summer.Wu
 * Date: 2015-04-14
 */
define(function(require,exports,module){
	
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Cache = require("bizcommon").bizcache,
		Utils = require("common").utils,
		DataSet = {},
		fld = [];//定义dataset结构对象;
	
	//得到当前网点的code
	var branchCode = Utils.getUser().branchCode;
	
	//子网点
	fldCfg = [ 
	         {name : 'branchCode',type : 'S',length : 10,label : '网点编号'},
	         {name : 'branchName',type : 'S',length : 10,label : '网点名称'}
	];
	DataSet.dsSubBranch = new jslet.data.createDataset('dsSubBranch', fldCfg,
			     {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset: true}
	);
	
	DataSet.dsSubBranch.recordClass('com.chenlai.cloud.paas.branch.Branch');
	DataSet.dsSubBranch.queryUrl("/cl-restapi/branch/getsubbranch.do");
	
	//客户信息
	fld = [
		         {name : 'customerName',type : 'S',length : 60,label : '客户名称'}, 
		         {name : 'branchCode',type : 'S',length : 15,label : '网点编号'},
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
	
	//网点
	fld = [ 
		         {name : 'branchCode',type : 'S',length : 12,label : '网点编号'},
		         {name : 'branchName',type : 'S',length : 20,label : '网点名称'}, 
	];
		
	DataSet.dsBranch = new jslet.data.createDataset('dsBranch', fld,
			     {keyField: 'branchCode',codeField: 'branchCode', nameField: 'branchName', autoRefreshHostDataset: true}
	);
	Cache.queryData("pub_branch").done(function(data){
		DataSet.dsBranch.dataList(data);
	});
	
	//目的地信息
	fld = [
	       {name: 'destinationCode', type: 'S', length: 18, label: "目的地编号"},
	       {name: 'destinationName', type: 'S', length: 60, label: "目的地名称"},
	];
	DataSet.destinationDs = new jslet.data.createDataset('destinationDs', fld, 
		{	keyField: 'destinationCode', codeField: 'destinationCode', nameField: 'destinationName', autoRefreshHostDataset: true});
	Cache.queryData("pub_destination").done(function(data){
		DataSet.destinationDs.dataList(data);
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
	
	//查询信息
	fld = [
       			 {name : 'monthlyBillNo',type : 'S', displayWidth : 15,label : '月结单号'},
	       		 {name : 'customer',type : 'S',length : 60,label : '客户名称', lookup: {dataset:"dsCustomer"}, editControl: {"type": "DBAutoComplete"}},
		         {name : 'createTime',type : 'D',length : 60,label : '月结时间', displayFormat : 'yyyy-MM-dd hh:mm:ss', valueStyle: 1,}
    ];
	DataSet.dsDataCriteria = new jslet.data.createDataset('dsDataCriteria', fld);
	
	//查询信息-增加运单
	fld = [
	       		 {name : 'customer',type : 'S',length : 60,label : '客户名称', lookup: {dataset:"dsCustomer"}, editControl: {"type": "DBAutoComplete"},readOnly:true},
		         {name : 'sendDate',type : 'D',length : 60,label : '寄件日期', displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15,length : 20, valueStyle: 1}
    ];
	DataSet.dsAddWayBillDataCriteria = new jslet.data.createDataset('dsAddWayBillDataCriteria', fld);
	
	//月结单信息
	fld = [ 
	       		 {name : 'monthlyBillNo',type : 'S',displayWidth : 8,label : '月结单号', aggraded:true},
	        	 {name : 'customerName',type : 'S',length : 60, displayWidth: 12, label : '客户名称'},
		         {name : 'monthlyAmount',type : 'N',length : 10,scale: 2, displayWidth: 10, label : '月结金额（元）', aggraded:true}, 
		         {name : 'creator',type : 'S',length : 60, displayWidth: 8, label : '月结登记人', lookup: {dataset:"dsUser"}},
		         {name : 'createTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '登记时间'},
		         {name : 'wayBillNos',type : 'S',length : 200, displayWidth: 12, label : '运单编号集合'},
	];
	DataSet.dsMonthlyBill = new jslet.data.createDataset('dsMonthlyBill', fld);

	//月结单运单信息
	fld = [ 
	        	 {name : 'wayBillNo',type : 'S',length : 12, displayWidth: 12, label : '运单号', aggraded:true},
	        	 {name : 'senderBranch',type : 'S',length : 12, displayWidth: 10, label : '寄件网点', lookup: {dataset:"dsBranch"}},
		         {name : 'senderCustomer',type : 'S',length : 60, displayWidth: 10, label : '寄件客户'}, 
		         {name : 'createTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '寄件日期'}, 
		         {name : 'receiverCustomer',type : 'S',length : 60, displayWidth: 10, label : '收件客户'}, 
		         {name : 'receiverDestination',type : 'S',length : 60, displayWidth: 8, label : '目的地', lookup: {dataset:"destinationDs"}}, 
		         {name : 'receiverBranch',type : 'S',length : 25, displayWidth: 8, label : '目的网点', lookup: {dataset:"dsBranch"}}, 
		         {name : 'prepaidAmount',type : 'N',length : 10, scale: 2, displayWidth: 6, label : '月结金额', aggraded:true}
	];
	DataSet.dsWayBill = new jslet.data.createDataset('dsWayBill', fld);
	
	//新增的运单信息集
	fld = [ 
				{name : 'wayBillNo',type : 'S',length : 12, displayWidth: 12, label : '运单号', aggraded:true},
				{name : 'senderBranch',type : 'S',length : 12, displayWidth: 10, label : '寄件网点', lookup: {dataset:"dsBranch"}},
				{name : 'senderCustomer',type : 'S',length : 60, displayWidth: 10, label : '寄件客户'}, 
				{name : 'createTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '寄件日期'}, 
				{name : 'receiverCustomer',type : 'S',length : 60, displayWidth: 10, label : '收件客户'}, 
				{name : 'receiverDestination',type : 'S',length : 60, displayWidth: 8, label : '目的地', lookup: {dataset:"destinationDs"}}, 
				{name : 'receiverBranch',type : 'S',length : 25, displayWidth: 8, label : '目的网点', lookup: {dataset:"dsBranch"}}, 
				{name : 'prepaidAmount',type : 'N',length : 10, scale: 2, displayWidth: 6, label : '月结金额', aggraded:true}
	];
	DataSet.dsAddWayBill = new jslet.data.createDataset('dsAddWayBill', fld);
	
	module.exports = DataSet;
});