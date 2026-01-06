/**
 * Title:生成月结单
 * Author: Summer.Wu
 * Date: 2015-04-10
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
	        	 {name : 'wayBillNo',type : 'S',length : 12, displayWidth: 8, label : '运单号', aggraded:true},
		         {name : 'senderCustomer',type : 'S',length : 60, displayWidth: 10, label : '寄件客户'}, 
		         {name : 'createTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '寄件日期'}, 
		         {name : 'receiverCustomer',type : 'S',length : 60, displayWidth: 10, label : '收件客户'}, 
		         {name : 'receiverDestination',type : 'S',length : 60, displayWidth: 8, label : '目的地', lookup: {dataset:"destinationDs"}}, 
		         {name : 'receiverBranch',type : 'S',length : 25, displayWidth: 8, label : '目的网点', lookup: {dataset:"dsBranch"}}, 
		         {name : 'prepaidAmount',type : 'N',length : 25, displayWidth: 6,scale:2, label : '月结金额'},
	];
	DataSet.dsWayBill = new jslet.data.createDataset('dsWayBill', fld);
	
	module.exports = DataSet;
});