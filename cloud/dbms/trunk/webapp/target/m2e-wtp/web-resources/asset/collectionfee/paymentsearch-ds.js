/**
 * Title: 货款查询
 * Author: Vincent.deng
 * Date: 2015-08-31
 * */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache=require("bizcommon").bizcache,
	Synchronizer = require("common").synchronizer,
	DataSet = {};
	//订单状态
	
	DataSet.synchronizer = new Synchronizer(1);
	
	// 订单状态 数据集
	var stateDs = jslet.data.createEnumDataset('stateDs', '1:下单,2:已分捡,3:已收货,4:已到件,5:配送中,6:派件中,7:问题件,8:留仓件,9:已签收,10:已取消,11:退件');
	
	// 网点DBAutoComplete数据集
	var fldCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    	}
    });
	
	
	fldCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10},
	          { name: 'settlementCenter',  type: 'S', length: 30, label: '网点中心', displayWidth: 10},];
	DataSet.branchCenterDs = jslet.data.createDataset('branchCenterDs', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchCenterDs.dataList(data);
    	}
    });
	
	// 客户资料DBAutoComplete数据集
	fldCfg = [
	          { name: 'customerCode',  type: 'S', length: 60, label: '寄件客户编码', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 60, label: '寄件客户', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '寄件客户', displayWidth: 10,visible:false}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerName',codeField : 'customerName',nameField : 'customerName'});  
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.customerDs.dataList(data);
    	}
    });
	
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
	
	
	
	//设置货款状态
	DataSet.dscollectState = jslet.data.createEnumDataset('dscollectState','0:未登记,1:派件已收,2:网点已返,3:中心已收');
	
	//设置时间类型
	DataSet.dsdateType = jslet.data.createEnumDataset('dsdateType','1:订单日期,2:收款日期,3:签收日期');
	
	var operateBranchFldCfg =[{ name: 'userId', type: 'N', length: 30,visible:false},
	                          { name: 'userCode', type: 'S', length: 30,visible:false},
	                          { name: 'userName', type: 'S', length: 30}];
	//  扫描人数据
	DataSet.dsUser = jslet.data.createDataset('dsUser', operateBranchFldCfg, {keyField: 'userCode', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(
			function(data){
				if(data){
		    		DataSet.dsUser.dataList(data);
		    	}
			});
	
	// 查询条件
	fldCfg = [
	      {name: 'orderNos', type : 'S',length : 10000,label : '订单编号', editControl:'DBTextArea'},
	      { name: 'dispatchBranch', type: 'S', length: 50, lookupSource: "branchDs",label: '派件网点',displayWidth: 10},
	      { name: 'senderCustomer', type: 'S', length: 100, label: '客户名称', displayWidth: 10, lookupSource: "customerDs"},	    
	      { name: 'etdType', type: 'N', length: 30,displaywidth:20, label: '费用名称',lookup:{dataset:"dsdateType"},editControl:{"type": "DBSelect"}, defaultValue:1,required: true},	      
	      { name: 'etd', type: 'D', label: '',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:false}, 	      	     
      
	];
	DataSet.queryCriteria = jslet.data.createDataset('queryCriteria', fldCfg);
	
			
	//定义表头属性(主表格)
	totalfldCfg = [ 
	     { name: 'dispatchBranch', type: 'S', label: '派件网点', displayWidth: 8, lookup:{dataset:"branchDs"}},	   
	     { name: 'notregisteredTitle', type: 'G', label: '未登记',displayWidth: 32,children:[
	                                                                                   	                                                                                   
	            { name: 'notregisteredbillNo', type: 'N', label: '票数', aggraded:true,displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[notregisteredbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
	            { name: 'notregisteredbillNos', type: 'S', visible:false},
	            { name: 'notregisteredcashgoodsPay', type: 'N', label: '现金', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[notregisteredcashbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
	            { name: 'notregisteredcashbillNos', type: 'S', visible:false},
	            { name: 'notregisteredposgoodsPay', type: 'N', label: 'pos', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[notregisteredposbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
	            { name: 'notregisteredposbillNos', type: 'S', visible:false},	            
	            { name: 'notregisteredgoodsPay', type: 'N', label: '合计',aggraded:true,scale:2,displayFormat:'####.##', displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[notregisteredbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
	            { name: 'notregisteredbillNos', type: 'S', visible:false},	        
	     ]},
	     { name: 'registeredTitle', type: 'G', label: '派方已收', displayWidth: 32,children:[
	                                                                                          
			    { name: 'registeredbillNo', type: 'N', label: '票数', aggraded:true,displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[registeredbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
			    { name: 'registeredbillNos', type: 'S', visible:false},
			    { name: 'registeredcashgoodsPay', type: 'N', label: '现金', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[registeredcashbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
			    { name: 'registeredcashbillNos', type: 'S', visible:false},
			    { name: 'registeredposgoodsPay', type: 'N', label: 'pos', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[registeredposbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
			    { name: 'registeredposbillNos', type: 'S', visible:false},
			    { name: 'registeredgoodsPay', type: 'N', label: '合计', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[registeredbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
			    { name: 'registeredbillNos', type: 'S', visible:false},
			   
		]},		 
		 { name: 'branchreturnTitle', type: 'G', label: '网点已返', displayWidth: 32,children:[
		                                                                          
                { name: 'branchreturnbillNo', type: 'N', label: '票数',aggraded:true, displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchreturnbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
		        { name: 'branchreturnbillNos', type: 'S', visible:false},	        
		        { name: 'branchreturncashgoodsPay', type: 'N', label: '现金', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchreturncashbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
		        { name: 'branchreturncashbillNos', type: 'S', visible:false},
		        { name: 'branchreturnposgoodsPay', type: 'N', label: 'pos', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchreturnposbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
		        { name: 'branchreturnposbillNos', type: 'S', visible:false},
		        { name: 'branchreturngoodsPay', type: 'N', label: '合计', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchreturnbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
		        { name: 'branchreturnbillNos', type: 'S', visible:false},
		]},
		 { name: 'centerTitle', type: 'G', label: '中心收款', displayWidth: 32,children:[

		        { name: 'centercashbillNo', type: 'N', label: '票数',aggraded:true,displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[centercashbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
		        { name: 'centercashbillNos', type: 'S', visible:false},	        
		        { name: 'centercashcashgoodsPay', type: 'N', label: '现金', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[centercashcashbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
		        { name: 'centercashcashbillNos', type: 'S', visible:false},
		        { name: 'centercashposgoodsPay', type: 'N', label: 'pos', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[centercashposbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
		        { name: 'centercashposbillNos', type: 'S', visible:false},
		        { name: 'centercashgoodsPay', type: 'N', label: '合计', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[centercashbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
		        { name: 'centercashbillNos', type: 'S', visible:false},	                                                        			   
	    ]},
	     { name: 'allTitle', type: 'G', label: '总数', displayWidth: 32,children:[
			                                                                          
	            { name: 'allbillNo', type: 'N', label: '票数',aggraded:true,displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[allbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
	            { name: 'allbillNos', type: 'S', visible:false},	        
	            { name: 'allcashgoodsPay', type: 'N', label: '现金', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[allcashbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
	            { name: 'allcashbillNos', type: 'S', visible:false},
	            { name: 'allposgoodsPay', type: 'N', label: 'pos', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[allposbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
	            { name: 'allposbillNos', type: 'S', visible:false},
	            { name: 'allgoodsPay', type: 'N', label: '合计', aggraded:true,scale:2,displayFormat:'####.##',displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[allbillNos]+"\')"', urlTarget:'clk',alignment:'center'},
	            { name: 'allbillNos', type: 'S', visible:false},
	     ]},
	];
	
	// 创建表的数据集
	DataSet.dstotalTable = jslet.data.createDataset('dstotalTable', totalfldCfg);	
	
	 window.rowDetailAction=function(data){
		 if(data){	//有数据的时候才需要进行查询
			 DataSet.showDetailPage(data);
		 }else{
			 Clui.show("无数据记录");
		 }
	 }
	 
	// 定义详细表格展示
	tbfldCfg = [
		       { name: 'orderNo', type: 'S', length: 50, label: '订单编号', displayWidth: 10,readOnly:true, aggraded:true},
		       { name: 'senderCustomer', type: 'S', length: 100, label: '客户名称', displayWidth: 10, readOnly:true},
		       { name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"dsDestination"},label: '目的地', displayWidth: 6,readOnly:true},
		       { name: 'dispatchBranch', type: 'S', length: 50, lookupSource: "branchDs",label: '派件网点', displayWidth: 10,readOnly:true},	       
		       { name: 'paymentGoods', type: 'N', length: 50, label: '货款金额', displayWidth: 12, aggraded:true,scale:2,readOnly:true},
		       { name: 'payMethod', type: 'S', length: 50, lookup: {dataset:"paymentPaymethodDs"},label: '支付方式', defaultValue:'1',displayWidth: 10,readOnly:true},
		       { name: 'collectState',type : 'N',length : 60,displayWidth: 12,lookup: {dataset:"dscollectState"}, label : '货款状态', readOnly:true},	    
		       { name: 'orderTime', type: 'D', label: '订单日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 19,readOnly:true,readOnly:true},
		       { name: 'dispatcher', type: 'N', length: 100, label: '派件员', displayWidth: 10, readOnly:true,lookup: {dataset:'dsUser'}}, 
		       { name: 'goodsName', type: 'S', length: 50,label: '货物名称',displayWidth: 10,readOnly:true},
		       { name: 'totalQuantity', type: 'N', length: 50,label: '件数', displayWidth: 10,readOnly:true},
		       { name: 'collectDate', type: 'D',length : 19,label: '网点收款日期',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 19,readOnly:true},
		   	   { name: 'state', type: 'S', length: 100, label: '订单状态', lookup: {dataset:"stateDs"}, displayWidth: 10, readOnly:true}, 
		   	   { name: 'signTime', type: 'D',length : 19,label: '签收日期',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 19,readOnly:true},
	  	];
		
	// 创建表的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', tbfldCfg, {keyField : 'orderNo',codeField : 'orderNo',nameField : 'orderNo',autoRefreshHostDataset:true} );
	tblCfg = { type: "DBTable", dataset: "dsTable", readOnly:true, onlySpecifiedCol: false,selectBy:"orderNo", rowHeight:28,
            columns: [
                      { field: "orderNo" },{ field: "senderCustomer" },{ field: "receiverDestination" },{ field: "dispatchBranch" },{ field: "paymentGoods" },
                      { field: "payMethod" },{ field: "collectState" },{ field: "orderTime" },{ field: "dispatcher" },
                      { field: "goodsName" },{ field: "totalQuantity" },{ field: "collectDate" },{ field: "state" },{ field: "signTime" }
                      ]
    };
	 
	
	module.exports = DataSet;
});