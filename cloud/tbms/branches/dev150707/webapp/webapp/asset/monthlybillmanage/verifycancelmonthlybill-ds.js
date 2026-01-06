/**
 * Title:核销月结单
 * Author: Summer.Wu
 * Date: 2015-04-16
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
	
	//员工下拉框
	var staffFldCfg=[{ name: 'staffId', type: 'S', length: 10, label: '网点编码',visible : true},
			          { name: 'staffName', type: 'S', length: 15, label: '网点名称',visible : true},
			          { name: 'branchCode', type: 'S', label: '员工网点编号', visible: false}
			          ];
	DataSet.dsStaff = jslet.data.createDataset('dsStaff',staffFldCfg,{keyField: 'staffId',codeField: 'staffName', nameField: 'staffName',  autoRefreshHostDataset: true});
	Cache.queryData("pub_staff").done(function(staffs){
		DataSet.dsStaff.dataList(staffs);
		DataSet.dsStaff.fixedFilter('([branchCode]=="' + branchCode + '")');
		DataSet.dsStaff.filtered(true);
	});
	
	//核消状态 
	DataSet.dsVerifyState = jslet.data.createEnumDataset('dsVerifyState',' 0:未核销, 1:已核销');
	//下拉框数据集 查询时间选择
	DataSet.dsTime = jslet.data.createEnumDataset('timeTypeDs','1:核销时间, 2:月结时间');
	
	//查询信息
	fld = [
	       { name: 'customerName', type: 'S', length: 50, lookup: {dataset:"dsCustomer"},editControl:{"type": "DBAutoComplete"},label: '客户名称', displayWidth: 12},
		   { name: 'verifyState', type : 'N', label : '核销状态', displayWidth : 15, length : 20, defaultValue:'0', nullText:null,lookup:{dataset:"dsVerifyState"}},
		   {name: 'timeQueryType', type : 'N',label : ' ',displayWidth : 15,defaultValue:'2', length : 20,lookup:{dataset:"timeTypeDs"}, editControl:'DBRadioGroup'},
		   {name: 'timeQuery', length: 19, type: 'D', label: ' ',displayFormat:'yyyy-MM-dd hh:mm:ss', displayWidth: 12,valueStyle:1},
    ];
	DataSet.dsDataCriteria = new jslet.data.createDataset('dsDataCriteria', fld);
	
	//月结单信息
	fld = [ 
	       		 {name : 'monthlyBillNo',type : 'S',displayWidth : 6,label : '月结单号', aggraded:true},
	       		 {name : 'monthlyBillId',type : 'N',displayWidth : 6,label : '月结单ID',visible:false, aggraded:true},
	        	 {name : 'customerName',type : 'S',length : 60, displayWidth: 10, label : '客户名称'},
		         {name : 'monthlyAmount',type : 'N',length : 10,scale: 2, displayWidth: 8, label : '月结金额（元）', aggraded:true}, 
		         {name: 'paidAmount', type: 'N', length: 10, label: '实收金额（元）', displayWidth: 8, scale:2, aggraded:true},
		         {name : 'createTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '月结时间'},
		         {name: 'verifyState', type: 'S', length: 4, label: '核销状态', displayWidth: 6, lookup:{dataset:"dsVerifyState"}},
		  	     {name: 'verifyTime', type: 'D', label: '核销时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
		  	     {name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 10},
		         {name : 'wayBillNos',type : 'S',length : 60, displayWidth: 12, label : '运单编号集合'},
		         {name : 'differenceStatus',type : 'N',length : 60, displayWidth: 12, label : '是否为差异记录'},
	];
	DataSet.dsMonthlyBill = new jslet.data.createDataset('dsMonthlyBill', fld);
	
	//运单信息
	fld = [ 
	        	 {name : 'wayBillNo',type : 'S',length : 12, displayWidth: 8, label : '运单号', aggraded:true},
	        	 {name : 'senderBranch',type : 'S',length : 12, displayWidth: 8, label : '寄件网点', lookup: {dataset:"dsBranch"}},
		         {name : 'senderCustomer',type : 'S',length : 60, displayWidth: 10, label : '寄件客户'}, 
		         {name : 'createTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '寄件日期'}, 
		         {name : 'receiverCustomer',type : 'S',length : 60, displayWidth: 10, label : '收件客户'}, 
		         {name : 'receiverDestination',type : 'S',length : 60, displayWidth: 8, label : '目的地', lookup: {dataset:"destinationDs"}}, 
		         {name : 'receiverBranch',type : 'S',length : 25, displayWidth: 8, label : '目的网点', lookup: {dataset:"dsBranch"}}, 
		         {name : 'prepaidAmount',type : 'N',length : 25, displayWidth: 6, label : '月结金额', scale:2,  aggraded:true},
	];
	DataSet.dsWayBill = new jslet.data.createDataset('dsWayBill', fld);
	
	//收款信息
	fld = [ 
				 {name : 'collectOrderNo',type : 'S',length : 30, displayWidth: 10, label : '收款编号', aggraded:true}, 
			     {name : 'collectAmount',type : 'N',length : 10, displayWidth: 10,scale: 2, label : '收款金额', aggraded:true}, 
			     {name : 'collector',type : 'N',length : 11, displayWidth: 10, label : '收款人', lookup:{dataset:"dsStaff"}}, 
			     {name : 'collectTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '收款时间'},
     ];
 	DataSet.dsCollectorder = new jslet.data.createDataset('dsCollectorder', fld);
	module.exports = DataSet;
});