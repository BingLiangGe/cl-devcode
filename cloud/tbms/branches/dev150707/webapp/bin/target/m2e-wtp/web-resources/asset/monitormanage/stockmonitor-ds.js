define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache,
	BizCache = require("bizcommon").bizcache,
	branchCode = sessionStorage.getItem('branchCode'),
	DataSet = {};
	
	var allBranchCfg = [
   	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
   	          { name: 'innerCode',  type: 'S', length: 30, label: '网点编码', displayWidth: 10,visible:false},
   	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
   	DataSet.allBranchDs = jslet.data.createDataset('allBranchDs', allBranchCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.allBranchDs.dataList(data);
    	}
    });

	// 寄件、收件客户
	var customerFldCfg = [
              {name : 'customerId',type : 'N',length : 11,label : '客户ID', visible: false}, 
              {name : 'customerCode',type : 'N',length : 30,label : '客户编码', displayWidth:10}, 
              {name : 'customerName',type : 'S',length : 30,label : '客户名称', displayWidth:10},
              {name : 'branchCode',type : 'S',length : 30,label : '所属网点', visible: false}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, 
			{keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.dsCustomer.dataList(data);
    	}
    });
	
	//目的地下拉框
	var destinationFldCfg =[{ name: 'destinationCode', type: 'S', length: 30, displayWidth:10},
	                        { name: 'branchCode', type: 'S', length: 30, displayWidth:10, visible:false},
	                        { name: 'destinationName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsDestination = jslet.data.createDataset('dsDestination', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	//目的地数据集
	Cache.queryData('pub_destination').done(function(data){
		if(data){
			DataSet.dsDestination.dataList(data);
		}
	});
	
	// 查询数据集
	var queryFldCfg = [
 	      {name: 'scanTime', type: 'D',label:'扫描时间', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss', valueStyle:1},
 	];
 	DataSet.queryDs = jslet.data.createDataset('queryDs', queryFldCfg);
 		
	// 送货方式
	var shippingMethodFldCfg=[{ name: 'shippingMethodId', type: 'N', length: 10},
	                          { name: 'shippingMethodCode', type: 'S', length: 30},
			                  { name: 'shippingMethodName', type: 'S', length: 60}];
	DataSet.dsShippingMethod = jslet.data.createDataset('dsShippingMethod', shippingMethodFldCfg, {keyField: 'shippingMethodId',codeField: 'shippingMethodCode', nameField: 'shippingMethodName',  autoRefreshHostDataset: true});
	Cache.queryData('pub_shippingmethod').done(function(data){
		DataSet.dsShippingMethod.dataList(data);
	});
	
	
	//员工下拉框
	var staffFldCfg=[{ name: 'staffId', type: 'S', length: 10, label: '网点编码',visible : false},
	                  { name: 'staffCode', type: 'S', length: 15, label: '员工名称',visible : true},
			          { name: 'staffName', type: 'S', length: 15, label: '网点名称',visible : true},
			          { name: 'branchCode', type: 'S', label: '员工网点编号', visible: false}
			          ];
	DataSet.dsStaff = jslet.data.createDataset('dsStaff',staffFldCfg,{keyField: 'staffCode',codeField: 'staffName', nameField: 'staffName',  autoRefreshHostDataset: true});
	
	//员工信息数据集
	BizCache.queryData("pub_staff").done(function(staffs){
		DataSet.dsStaff.dataList(staffs);
		DataSet.dsStaff.fixedFilter('([branchCode]=="' + branchCode + '")');
		DataSet.dsStaff.filtered(true);
	});
	
	//库存数据
	var stockFldCfg = [
	           	    { name: 'wayBillNo', type: 'S', length: 50, label: '运单号', displayWidth: 10, aggraded: true, mergeSame:true, aggradedBy:'wayBillNo'},
	        	    { name: 'billDetailId', type: 'N', label: '货物明细id', length: 50, lookupSource: "dsCustomer", displayWidth: 10},
	           	    { name: 'currStock', type: 'N', length: 10, label: '件数', displayWidth: 6, aggraded: true},
	    ];
	DataSet.stockDs = jslet.data.createDataset('stockDs',stockFldCfg, {autoRefreshHostDataset : false});
	
	 //PDA扫描数据表格
	 var pdaScanFldCfg = [
	    { name: 'wayBillNo', type: 'S', length: 50, label: '运单号', displayWidth: 10, aggraded: true, mergeSame:true, aggradedBy:'wayBillNo'},
	    { name: 'goodsName', type: 'S', length: 50, label: '货物名称', displayWidth: 10},
	    { name: 'quantity', type: 'N', length: 10, label: '件数', displayWidth: 6, aggraded: true},
	    { name: 'billDetailId', type: 'N', label: '货物明细id', length: 50, displayWidth: 10, visible:false},
	    { name: 'senderCustomerId', type: 'N', label: '寄件客户', length: 50, lookupSource: "dsCustomer", displayWidth: 10},
	   	{ name: 'senderTel', type: 'S', length: 30, label: '寄件人电话', displayWidth: 10},
	   	{ name: 'pickupAddress', type: 'S', length: 30, label: '寄件地址', displayWidth: 10},
	    { name: 'receiverCustomerId', type: 'N', label: '收件客户', length: 50, lookupSource: "dsCustomer", displayWidth: 10},
	   	{ name: 'receiverTel', type: 'S', length: 30, label: '收件人电话', displayWidth: 10},
	   	{ name: 'receiverAddress', type: 'S', length: 30, label: '收件地址', displayWidth: 10},
	   	{ name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"allBranchDs"},label: '寄件网点', displayWidth: 10},
  	   	{ name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"dsDestination"},label: '目的地', displayWidth: 10},
  	   	{ name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"allBranchDs"},label: '目的网点', displayWidth: 10},
  	   	{ name: 'weight', type: 'N', length: 10, label: '重量', displayWidth: 6, scale:2, aggraded: true},
  	   	{ name: 'goodsValue', type: 'N', length: 10, label: '货物价值', displayWidth: 6, scale:2, aggraded: true},
  	   	{ name: 'arrivalTime', type: 'D', label: '到货时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false},
  	   	{ name: 'shippingMethodId', type: 'N', length: 10, label: '送货方式', lookup: {dataset:"dsShippingMethod"}, displayWidth: 6},
  	   	{ name: 'operateTimeConvert', type: 'D', label: '扫描时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false},
  	   	{ name: 'staffCode', type: 'S', length: 50, label: '扫描人', displayWidth: 6,lookupSource: "dsStaff"},
 		{ name: 'sizeState', type: 'S', length: 30, label: '正数或负数', displayWidth: 10,visible:false},
 		{ name: 'currStock', type: 'N', length: 10, label: '件数', displayWidth: 6, aggraded: true},
 		{ name: 'diffQuantity', type: 'N', length: 10, label: '差异件数', displayWidth: 6, aggraded: true},
 		{ name: 'isPda', type: 'S', length: 30, label: '是否为PDA数据', displayWidth: 10,visible:false}
  	]; 
  	DataSet.pdaScanDs = jslet.data.createDataset('pdaScanDs',pdaScanFldCfg, {autoRefreshHostDataset : false});

  	 //多件货物明细
	 var multiGoodsDetailFldCfg = [
	    { name: 'wayBillNo', type: 'S', length: 50, label: '运单号', displayWidth: 10, aggraded: true, mergeSame:true, aggradedBy:'wayBillNo'},
	    { name: 'billDetailId', type: 'N', label: '货物明细id', length: 50, displayWidth: 10, visible:false},
	    { name: 'goodsName', type: 'S', length: 50, label: '货物名称', displayWidth: 10},
	    { name: 'currStock', type: 'N', length: 10, label: '件数', displayWidth: 6, aggraded: true},
	    { name: 'quantity', type: 'N', length: 10, label: '实际件数', displayWidth: 6, aggraded: true},
	    { name: 'diffQuantity', type: 'N', length: 10, label: '差异件数', displayWidth: 6, aggraded: true},
	    { name: 'senderCustomerId', type: 'S', label: '寄件客户', length: 50, displayWidth: 6,lookupSource: "dsCustomer"},
	   	{ name: 'senderTel', type: 'S', length: 30, label: '寄件人电话', displayWidth: 10},
	   	{ name: 'pickupAddress', type: 'S', length: 30, label: '寄件地址', displayWidth: 10},
	    { name: 'receiverCustomerId', type: 'S', label: '收件客户', length: 50, displayWidth: 6,lookupSource: "dsCustomer"},
	   	{ name: 'receiverTel', type: 'S', length: 30, label: '收件人电话', displayWidth: 10},
	   	{ name: 'receiverAddress', type: 'S', length: 30, label: '收件地址', displayWidth: 10},
	   	{ name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"allBranchDs"},label: '寄件网点', displayWidth: 10},
 	   	{ name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"dsDestination"},label: '目的地', displayWidth: 10},
 	   	{ name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"allBranchDs"},label: '目的网点', displayWidth: 10},
 	   	{ name: 'weight', type: 'N', length: 10, label: '重量', displayWidth: 6, scale:2, aggraded: true},
 	   	{ name: 'goodsValue', type: 'N', length: 10, label: '货物价值', displayWidth: 6, scale:2, aggraded: true},
 	   	{ name: 'arrivalTime', type: 'D', label: '到货时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false},
 	   	{ name: 'shippingMethodId', type: 'N', length: 10, label: '送货方式', lookup: {dataset:"dsShippingMethod"}, displayWidth: 6},
 		{ name: 'sizeState', type: 'S', length: 30, label: '正数或负数', displayWidth: 10,visible:false},
 		{ name: 'isPda', type: 'S', length: 30, label: '是否为PDA数据', displayWidth: 10,visible:false}
 	]; 
 	DataSet.multiGoodsDetailDs = jslet.data.createDataset('multiGoodsDetailDs',multiGoodsDetailFldCfg, {autoRefreshHostDataset : false});
 	
 	//缺件货物明细
	var lackGoodsDetailFldCfg = [
		{ name: 'wayBillNo', type: 'S', length: 500, label: '运单号', displayWidth: 10, aggraded: true, mergeSame:true, aggradedBy:'wayBillNo'},
		 { name: 'billDetailId', type: 'N', label: '货物明细id', length: 50, displayWidth: 10, visible:false},
		{ name: 'goodsName', type: 'S', length: 50, label: '货物名称', displayWidth: 10},
		{ name: 'currStock', type: 'N', length: 10, label: '件数', displayWidth: 6, aggraded: true},
		{ name: 'quantity', type: 'N', length: 10, label: '实际件数', displayWidth: 6, aggraded: true},
		{ name: 'diffQuantity', type: 'N', length: 10, label: '差异件数', displayWidth: 6, aggraded: true},
		{ name: 'senderCustomerId', type: 'S', label: '寄件客户', length: 50, displayWidth: 6,lookupSource: "dsCustomer"},
		{ name: 'senderTel', type: 'S', length: 30, label: '寄件人电话', displayWidth: 10},
		{ name: 'pickupAddress', type: 'S', length: 30, label: '寄件地址', displayWidth: 10},
		{ name: 'receiverCustomerId', type: 'S', label: '收件客户', length: 50,displayWidth: 6, lookupSource: "dsCustomer"},
		{ name: 'receiverTel', type: 'S', length: 30, label: '收件人电话', displayWidth: 10},
		{ name: 'receiverAddress', type: 'S', length: 30, label: '收件地址', displayWidth: 10},
		{ name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"allBranchDs"},label: '寄件网点', displayWidth: 10},
		{ name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"dsDestination"},label: '目的地', displayWidth: 10},
		{ name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"allBranchDs"},label: '目的网点', displayWidth: 10},
		{ name: 'weight', type: 'N', length: 10, label: '重量', displayWidth: 6, scale:2, aggraded: true},
		{ name: 'goodsValue', type: 'N', length: 10, label: '货物价值', displayWidth: 6, scale:2, aggraded: true},
		{ name: 'arrivalTime', type: 'D', label: '到货时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false},
		{ name: 'shippingMethodId', type: 'N', length: 10, label: '送货方式', lookup: {dataset:"dsShippingMethod"}, displayWidth: 6},
		{ name: 'sizeState', type: 'S', length: 30, label: '正数或负数', displayWidth: 10,visible:false},
 		{ name: 'isPda', type: 'S', length: 30, label: '是否为PDA数据', displayWidth: 10,visible:false}
 	]; 
 	DataSet.lackGoodsDetailDs = jslet.data.createDataset('lackGoodsDetailDs',lackGoodsDetailFldCfg, {autoRefreshHostDataset : false});
 	
 	//库存存在，库存查询不存在的数据
	var stockNoInPda = [
		{ name: 'wayBillNo', type: 'S', length: 500, label: '运单号', displayWidth: 10, aggraded: true, mergeSame:true, aggradedBy:'wayBillNo'},
		 { name: 'billDetailId', type: 'N', label: '货物明细id', length: 50, displayWidth: 10, visible:false},
		{ name: 'goodsName', type: 'S', length: 50, label: '货物名称', displayWidth: 10},
		{ name: 'currStock', type: 'N', length: 10, label: '件数', displayWidth: 6, aggraded: true},
		{ name: 'quantity', type: 'N', length: 10, label: '实际件数', displayWidth: 6, aggraded: true},
		{ name: 'diffQuantity', type: 'N', length: 10, label: '差异件数', displayWidth: 6, aggraded: true},
		{ name: 'senderCustomerId', type: 'S', label: '寄件客户', length: 50, displayWidth: 6,lookupSource: "dsCustomer"},
		{ name: 'senderTel', type: 'S', length: 30, label: '寄件人电话', displayWidth: 10},
		{ name: 'pickupAddress', type: 'S', length: 30, label: '寄件地址', displayWidth: 10},
		{ name: 'receiverCustomerId', type: 'S', label: '收件客户', length: 50,displayWidth: 6, lookupSource: "dsCustomer"},
		{ name: 'receiverTel', type: 'S', length: 30, label: '收件人电话', displayWidth: 10},
		{ name: 'receiverAddress', type: 'S', length: 30, label: '收件地址', displayWidth: 10},
		{ name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"allBranchDs"},label: '寄件网点', displayWidth: 10},
		{ name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"dsDestination"},label: '目的地', displayWidth: 10},
		{ name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"allBranchDs"},label: '目的网点', displayWidth: 10},
		{ name: 'weight', type: 'N', length: 10, label: '重量', displayWidth: 6, scale:2, aggraded: true},
		{ name: 'goodsValue', type: 'N', length: 10, label: '货物价值', displayWidth: 6, scale:2, aggraded: true},
		{ name: 'arrivalTime', type: 'D', label: '到货时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false},
		{ name: 'shippingMethodId', type: 'N', length: 10, label: '送货方式', lookup: {dataset:"dsShippingMethod"}, displayWidth: 6},
		{ name: 'sizeState', type: 'S', length: 30, label: '正数或负数', displayWidth: 10,visible:false},
 		{ name: 'isPda', type: 'S', length: 30, label: '是否为PDA数据', displayWidth: 10,visible:false}
 	]; 
 	DataSet.noInPdaDetailDs = jslet.data.createDataset('noInPdaDetailDs',stockNoInPda, {autoRefreshHostDataset : false});
 	
 	
 	//货物明细
 	var goodsDetailFldCfg = [
		{ name: 'wayBillNo', type: 'S', length: 20, label: '运单号', displayWidth: 15, aggraded: true, mergeSame:true, aggradedBy:'wayBillNo'},
		{ name: 'goodsName', type: 'S', length: 20, label: '货物名称', displayWidth: 10},
		{ name: 'childWayBillNo', type: 'S', length: 20, label: '运单号', displayWidth: 15, aggraded: true, mergeSame:true}
	];
 	
 	DataSet.goodsDetailDs = jslet.data.createDataset('goodsDetailDs',goodsDetailFldCfg, {autoRefreshHostDataset : false});
 	
  	module.exports = DataSet;
});