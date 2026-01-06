/**
 * Title: 派件收款登记
 * Author: vincent.deng
 * Date: 2015-5-18
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui")
	Cache=require("bizcommon").bizcache,
	// 定义数据集对象
	DataSet = {};
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
		
	//支付方式	
	fldCfg = [{name : 'payMethodId',  type : 'S',length : 12,label : '支付方式编码'},
	          {name : 'payMethodName',  type : 'S',length : 12,label : '支付方式名称'}];
	DataSet.paymentPaymethodDs = jslet.data.createDataset('paymentPaymethodDs',fldCfg, {keyField: 'payMethodId',codeField: 'payMethodId', nameField: 'payMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_paymethod").done(function(data){
    	if(data){
    		DataSet.paymentPaymethodDs.dataList(data);
    		DataSet.paymentPaymethodDs.fixedFilter('[payMethodId] == 1 || [payMethodId]==3');
			DataSet.paymentPaymethodDs.filtered(true);
    	}
    });
	
	//货款状态
	DataSet.paymentStateDs = jslet.data.createEnumDataset('paymentStateDs','1:派件已收, 2:应返');
	
	//网点下拉框
	var operateBranchFldCfg =[{ name: 'branchCode', type: 'S', length: 30},
	                          { name: 'branchName', type: 'S', length: 30}];
	DataSet.pub_branch = jslet.data.createDataset('pub_branch', operateBranchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(
			function(data){
				if(data){
		    		DataSet.pub_branch.dataList(data);
		    	}
			});
	
	
	var fldCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10},
	          { name: 'settlementCenter',  type: 'S', length: 30, label: '网点中心', displayWidth: 10},];
	DataSet.branchCenterDs = jslet.data.createDataset('branchCenterDs', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchCenterDs.dataList(data);
    		console.log(data);
    	}
	 });
	
	// 费用明细数据集
	fldCfg = [
	      {name : 'feeId', type: 'S', label: '费用名称',required: true, lookup:{dataset: "feeNameDs"}},
	      {name : 'amount', type: 'N', scale:2, label: '金额（元）', required: true},
	];
	DataSet.feesDs = jslet.data.createDataset('feesDs', fldCfg);
	    
    //客户信息
    fld = [
                 {name : 'userName',type : 'S',length : 60,label : '用户名称'},
                 {name : 'userId',type : 'N',length : 60,label : '用户id',visible:false},                
                 {name : 'branchCode',type : 'S',length : 15,label : '网点编号',visible:false},
                 {name: 'tenantId', type: 'S', length: 60, label: "租户", visible:false}
    ];
    DataSet.pub_user = new jslet.data.createDataset('pub_user', fld,
             {keyField: 'userId',codeField: 'userName', nameField: 'userName', autoRefreshHostDataset: true}
    );
    Cache.queryData("pub_user").done(function(data){
        if(data){
        	DataSet.pub_user.dataList(data);
        	DataSet.pub_user.fixedFilter('([branchCode]=="' + user.branchCode + '")');			
			DataSet.pub_user.filtered(true);
        }
    DataSet.dsTable.setFieldValue("collector", user.userId);
    });
	
	
	 
	//定义派件收款登记表头属性(主表格)
	copyfldCfg = [      
       { name: 'waybillNo', type: 'S', length: 50, label: '运单号', displayWidth: 10,readOnly:false,required: true},      
	   { name: 'receiverBranch', type: 'S', length: 50, label: '目的网点', displayWidth: 12, readOnly:true,visable:false,lookup: {dataset:"pub_branch"}},
   ];
   DataSet.dsTablecopy = jslet.data.createDataset('dsTablecopy', copyfldCfg);
	
  //定义派件收款登记表头属性(主表格)
	fldCfg = [      
       { name: 'waybillNo', type: 'S', length: 50, label: '运单号', displayWidth: 10,readOnly:false,required: true, aggraded:true,scale:2},
       { name: 'collectId', type: 'N', length: 50, label: '货款主键', displayWidth: 10,visable:false},
       { name: 'goodsName', type: 'S', length: 50,label: '货物名称',displayWidth: 10,readOnly:true},
       { name: 'quantity', type: 'N', length: 50,label: '件数', displayWidth: 10,readOnly:true},
       { name: 'goodsPayment', type: 'N', length: 50, label: '代收货款', displayWidth: 12, aggraded:true,scale:2,readOnly:true},
       { name: 'collectAmount', type: 'N',length: 50, label: '实收货款',displayWidth: 12, aggraded:true,scale:2,readOnly:false,required: true},
       { name: 'payMethod', type: 'S', length: 50, lookup: {dataset:"paymentPaymethodDs"},label: '支付方式', defaultValue:'1',displayWidth: 10,readOnly:false,required: true},	   	  	  
	   { name: 'collectDate', type: 'D',length : 19,label: '收款日期',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 19,required: true},
	   { name: 'collectDifference', type: 'S', length: 50,label: '差异原因', displayWidth: 15,readOnly:false},
	   { name: 'paymentState', type: 'S', length: 50, lookup: {dataset:"paymentStateDs"},label: '货款状态', displayWidth: 10,readOnly:true},
	   { name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"pub_branch"},label: '寄件网点', displayWidth: 10,readOnly:true}, 
	   { name: 'collector', type: 'S', length: 100, label: '收款人', lookup: {dataset:"pub_user"}, displayWidth: 10, readOnly:false},
	   { name: 'payTarget', type: 'S', length: 50, label: '应付对象', displayWidth: 10,readOnly:true,lookup: {dataset:"pub_branch"}},
	   { name: 'branchCode', type: 'S', length: 50,lookup: {dataset:"pub_branch"},label: '操作网点', displayWidth: 10,visable:false},
	   { name: 'branchCodeCollect', type: 'S', length: 50,lookup: {dataset:"pub_branch"},label: '收款网点', displayWidth: 10,visable:false},
	   { name: 'receiverBranch', type: 'S', length: 50, label: '目的网点', displayWidth: 12, readOnly:true,visable:false,lookup: {dataset:"pub_branch"}},
   ];
	
	// 创建表的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', fldCfg, {keyField : 'waybillNo',codeField : 'waybillNo',nameField : 'waybillNo',autoRefreshHostDataset:true} );
	 
		
	tblCfg = { type: "DBTable", dataset: "dsTable", readOnly:false, onlySpecifiedCol: true, rowHeight:28,
            columns: [
                     { field: "waybillNo" }, { field: "goodsName" },{ field: "quantity" },{ field: "goodsPayment" },
                     { field: "collectAmount" },{ field: "payMethod" },{ field: "collectDate" },{ field: "collectDifference" },
                     { field: "paymentState" },{ field: "senderBranch" },{ field: "collector" }
            ]
    };
	
	wayfldCfg = [      
	    { name: 'waybillNo', type: 'S', length: 50, label: '运单号', displayWidth: 10,readOnly:true},
	    { name: 'deliveryNo', type: 'S', length: 50,label: '送货编号',displayWidth: 10,readOnly:true},
	    { name: 'vehicleSupplier', type: 'S', length: 50,label: '车辆供应商', displayWidth: 10,readOnly:true},
	    { name: 'vehicleNo', type: 'S', length: 50, label: '车牌号', displayWidth: 10,readOnly:true},
	    { name: 'deliveryTime', type: 'D', label: '送货时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},
	    { name: 'senderCustomer', type: 'S', length: 50,label: '寄件客户',displayWidth: 10,readOnly:true},	   	  	   	
	    { name: 'senderTel', type: 'S', length: 50,label: '寄件客户电话', displayWidth: 50,readOnly:true},
	    { name: 'pickupAddress', type: 'S', length: 50,label: '寄件地址', displayWidth: 10,readOnly:true},
	    { name: 'createTime', type: 'D', label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},
	   	{ name: 'branchCode', type: 'S', length: 50, lookup: {dataset:"pub_branch"},label: '发货网点', displayWidth: 10,readOnly:true}, 	   
	   	{ name: 'backBillTime', type: 'D', label: '到货时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},
	   	{ name: 'driver', type: 'S', length: 50, label: '司机', displayWidth: 12, readOnly:true},
	    { name: 'driverTel', type: 'S', length: 50,label: '司机电话', displayWidth: 12,readOnly:true},
		{ name: 'receiverCustomer', type: 'S', length: 100, label: '收件客户', displayWidth: 12, readOnly:true},
	    { name: 'receiverTel', type: 'S', length: 50,label: '收件客户电话', displayWidth: 12,readOnly:true},
	    { name: 'receiverAddress', type: 'S', length: 50,label: '收件地址', displayWidth: 12,readOnly:true},
	    { name: 'vehiclefee', type: 'N', length: 50, label: '车辆费用', displayWidth: 10,readOnly:true, scale:2},
	    { name: 'totalAmount', type: 'N', length: 50, label: '送货费用', displayWidth: 10,readOnly:true, scale:2},
	    { name: 'goodsPayment', type: 'N', length: 50, label: '代收费用', displayWidth: 10,readOnly:true, scale:2},
      ];
	   	// 创建表的数据集
	   	DataSet.dsWayBillTable = jslet.data.createDataset('dsWayBillTable', wayfldCfg);
	   	
	   	goodfldCfg = [      
	   	 { name: 'goodsName', type: 'S', length: 50, label: '货物名称', displayWidth: 10,readOnly:true},
	   	 { name: 'weight', type: 'N', length: 50,label: '重量',displayWidth: 10,readOnly:true,scale:2},
	   	 { name: 'volume', type: 'N', length: 50,label: '体积', displayWidth: 10,readOnly:true,scale:2},
	   	 { name: 'quantity', type: 'N', length: 50, label: '件数', displayWidth: 10,readOnly:true},
	     { name: 'packagetypename', type: 'S', label: '包装类型',displayWidth: 12,readOnly:true}	   
	   	  	   ];
	   	// 创建表的数据集
	   	DataSet.dsGoodTable = jslet.data.createDataset('dsGoodTable', goodfldCfg);
	   	
	    module.exports = DataSet;
});