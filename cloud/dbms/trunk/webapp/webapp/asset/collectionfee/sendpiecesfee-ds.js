/**
 * Title: 网点收款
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
		
    //客户信息
    fld = [
                 {name : 'userName',type : 'S',length : 60,label : '用户名称'},
                 {name : 'userId',type : 'N',length : 60,label : '用户id',visible:false},                
                 {name : 'branchCode',type : 'S',length : 15,label : '网点编号',visible:false},
                 {name : 'userCode',type : 'S',length : 30,label : '用户编号',visible:false},
                 {name: 'tenantId', type: 'S', length: 60, label: "租户", visible:false}
    ];
    DataSet.pub_user = new jslet.data.createDataset('pub_user', fld,
             {keyField: 'userCode',codeField: 'userName', nameField: 'userName', autoRefreshHostDataset: true}
    );
    //订单状态
    DataSet.dsState = jslet.data.createEnumDataset('dsState','1:下单,2:已分捡,3:已收货,4:已到件,5:配送中,6:派件中,7:问题件,8:留仓件,9:已签收,10:已取消 ');
    Cache.queryData("pub_user").done(function(data){
        if(data){
        	DataSet.pub_user.dataList(data);
        	DataSet.pub_user.fixedFilter('([branchCode]=="' + user.branchCode + '")');			
			DataSet.pub_user.filtered(true);
        }
    DataSet.dsTable.setFieldValue("collector",user.userId);
    });
    
    //目的地
	var destinationFldCfg =[{ name: 'destinationCode', type: 'S', length: 30, displayWidth:10},
	                        { name: 'branchCode', type: 'S', length: 30, displayWidth:10, visible:false},
	                        { name: 'destinationName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsDestination = jslet.data.createDataset('dsDestination', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	Cache.queryData("pub_destination").done(
			function(data){
				if(data){
		    		DataSet.dsDestination.dataList(data);
		    	}
			});
	
	//员工表
	var staffFldCfg =[{ name: 'staffId', type: 'N', length: 30, displayWidth:10,visible:false},
	                        { name: 'staffCode', type: 'S', length: 30, displayWidth:10,visible:false},
	                        { name: 'branchCode', type: 'S', length: 30, displayWidth:10, visible:false},
	                        { name: 'staffName', type: 'S', length: 30, displayWidth:10}];
	DataSet.Dsstaff = jslet.data.createDataset('Dsstaff', staffFldCfg, {keyField: 'staffId', codeField: 'staffCode', nameField: 'staffName', autoRefreshHostDataset:true});
	Cache.queryData("pub_staff").done(
			function(data){
				if(data){
		    		DataSet.Dsstaff.dataList(data);		    			
		    		DataSet.pub_user.fixedFilter('like([branchCode], "' + user.branchCode + '%")');
					DataSet.pub_user.filtered(true);
		    	}
			});
	
	 
	//定义派件收款登记表头属性(主表格)
	copyfldCfg = [      
       { name: 'waybillNo', type: 'S', length: 50, label: '运单号', displayWidth: 10,readOnly:false,required: true},      
	   { name: 'receiverBranch', type: 'S', length: 50, label: '目的网点', displayWidth: 12, readOnly:true,visable:false,lookup: {dataset:"pub_branch"}},
   ];
   DataSet.dsTablecopy = jslet.data.createDataset('dsTablecopy', copyfldCfg);
	
  //定义派件收款登记表头属性(主表格)
	fldCfg = [      
       { name: 'orderNo', type: 'S', length: 50, label: '订单编号', displayWidth: 10,readOnly:false,required: true, aggraded:true,scale:2},
       { name: 'paymentGoods', type: 'N', length: 50, label: '货款金额', displayWidth: 12, aggraded:true,scale:2,readOnly:true},
       { name: 'payMethod', type: 'S', length: 50, lookup: {dataset:"paymentPaymethodDs"},label: '支付方式', defaultValue:'1',displayWidth: 10,readOnly:false,required: true},
       { name: 'senderCustomer', type: 'S', length: 100, label: '客户名称', displayWidth: 10, readOnly:true},
       { name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"dsDestination"},label: '目的地', displayWidth: 6,readOnly:true},
       { name: 'dispatchBranch', type: 'S', length: 50, lookupSource: "pub_branch",label: '派件网点', displayWidth: 10,readOnly:true},
       { name: 'orderTime', type: 'D', label: '订单日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 19,readOnly:true,readOnly:true},
       { name: 'dispatcher', type: 'S', length: 100, label: '派件员', displayWidth: 10, readOnly:false,lookup: {dataset:"pub_user"}}, 
       { name: 'goodsName', type: 'S', length: 50,label: '货物名称',displayWidth: 10,readOnly:true},
       { name: 'totalQuantity', type: 'N', length: 50,label: '件数', displayWidth: 10,readOnly:true},
       { name: 'collector', type: 'S', length: 100, label: '收款人', lookup: {dataset:"pub_user"}, displayWidth: 10, readOnly:true},  
	   { name: 'collectDate', type: 'D',length : 19,label: '收款日期',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 19,readOnly:true},
	   { name: 'state', type: 'S', length: 10, label: '订单状态', lookup: {dataset: "dsState"}, displayWidth: 10, readOnly:true},  
	   { name: 'signTime', type: 'D',length : 19,label: '签收日期',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 19,readOnly:true},
	   	   	   
   ];
	
	// 创建表的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', fldCfg, {keyField : 'orderNo',codeField : 'orderNo',nameField : 'orderNo',autoRefreshHostDataset:true} );
	DataSet.dsTableQuery =  DataSet.dsTable.clone('dsTableQuery');
	
		
	ordertblCfg = { type: "DBTable", dataset: "dsTable", readOnly:false, onlySpecifiedCol: true, rowHeight:28,
            columns: [
                     { field: "orderNo" },{ field: "paymentGoods" },{ field: "payMethod" },{ field: "senderCustomer" },{ field: "receiverDestination" },
                     { field: "dispatchBranch" },{ field: "orderTime" },{ field: "dispatcher" },{ field: "goodsName" },
                     { field: "totalQuantity" },{ field: "collector" },{ field: "collectDate" },{ field: "state" },{ field: "signTime" }
            ]
    };
		   	
	    module.exports = DataSet;
});