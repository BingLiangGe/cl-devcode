/**
 * Title:核销月结单
 * Author: Summer.Wu
 * Date: 2015-04-16
 */
define(function(require,exports,module){
	
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Cache = require("bizcache"),
		DataSet = {},
		fld = [];//定义dataset结构对象;
	
	//得到当前网点的code
	var branchCode = sessionStorage.getItem('branchCode');
	
	//客户信息
	fld = [
		         {name : 'customerName',type : 'S',length : 60,label : '客户名称'}, 
		         {name : 'branchCode',type : 'S',length : 15,label : '网点编号'},
    ];
	DataSet.dsCustomer = new jslet.data.createDataset('dsCustomer', fld,
		     {keyField: 'customerName',codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset: true}
	);
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.dsCustomer.dataList(data);
    		DataSet.dsCustomer.fixedFilter('[branchCode] == "'+branchCode+'"');
			DataSet.dsCustomer.filtered(true);
    	}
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
	
	//核消状态 
	DataSet.dsVerifyState = jslet.data.createEnumDataset('dsVerifyState',' 0:未核消, 1:已核消');
	
	
	//查询信息
	fld = [
	       { name: 'customerName', type: 'S', length: 50, lookup: {dataset:"dsCustomer"},editControl:{"type": "DBAutoComplete"},label: '客户名称', displayWidth: 12},
		   { name: 'verifyState', type : 'S', label : '核消状态', displayWidth : 15, length : 20, defaultValue:'1', lookup:{dataset:"dsVerifyState"}},
		   { name: 'cancelTime', type: 'D', label: '核消时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,valueStyle:1},
		   { name: 'createTime', type: 'D', label: '月结时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,valueStyle:1}
    ];
	DataSet.dsDataCriteria = new jslet.data.createDataset('dsDataCriteria', fld);
	
	//月结单信息
	fld = [ 
	       		 {name : 'monthlyBillNo',type : 'S',displayWidth : 6,label : '月结单号', aggraded:true},
	        	 {name : 'customerName',type : 'S',length : 60, displayWidth: 10, label : '客户名称'},
		         {name : 'monthlyAmount',type : 'N',length : 20,scale: 2, displayWidth: 8, label : '月结金额（元）'}, 
		         {name: 'paidAmount', type: 'N', length: 10, label: '实收金额（元）', displayWidth: 8, scale:2, aggraded:true},
		         {name: 'collector', type: 'N', length: 11, label: '收款人', displayWidth: 6, lookup:{dataset:"dsUser"}},
		         {name : 'createTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '月结时间'},
		         {name: 'collectTime', type: 'D', label: '收款时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12},
		         {name: 'verifyState', type: 'S', length: 4, label: '核消状态', displayWidth: 6, lookup:{dataset:"dsVerifyState"}},
		  	     {name: 'verifyTime', type: 'D', label: '核消时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
		  	     {name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 10},
		         {name : 'wayBillNos',type : 'S',length : 60, displayWidth: 12, label : '运单编号集合'},
		         {name : 'differenceStatus',type : 'N',length : 60, displayWidth: 12, label : '是否为差异记录'},
	];
	DataSet.dsMonthlyBill = new jslet.data.createDataset('dsMonthlyBill', fld);
	
	//运单信息
	fld = [ 
	        	 {name : 'wayBillNo',type : 'S',length : 12, displayWidth: 8, label : '运单号', aggraded:true},
		         {name : 'senderCustomer',type : 'S',length : 60, displayWidth: 10, label : '寄件客户'}, 
		         {name : 'createTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '寄件日期'}, 
		         {name : 'receiverCustomer',type : 'S',length : 60, displayWidth: 10, label : '收件客户'}, 
		         {name : 'receiverDestination',type : 'S',length : 60, displayWidth: 8, label : '目的地', lookup: {dataset:"destinationDs"}}, 
		         {name : 'receiverBranch',type : 'S',length : 25, displayWidth: 8, label : '目的网点', lookup: {dataset:"dsBranch"}}, 
		         {name : 'prepaidAmount',type : 'N',length : 25, displayWidth: 6, label : '月结金额', aggraded:true},
	];
	DataSet.dsWayBill = new jslet.data.createDataset('dsWayBill', fld);
	
	//收款信息
	fld = [ 
				 {name : 'collectOrderNo',type : 'S',length : 30, displayWidth: 10, label : '收款编号', aggraded:true}, 
			     {name : 'collectAmount',type : 'N',length : 30, displayWidth: 10,scale: 2, label : '收款金额', aggraded:true}, 
			     {name : 'collector',type : 'N',length : 11, displayWidth: 10, label : '收款人'}, 
			     {name : 'collectTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '收款时间'},
     ];
 	DataSet.dsCollectorder = new jslet.data.createDataset('dsCollectorder', fld);
	module.exports = DataSet;
});