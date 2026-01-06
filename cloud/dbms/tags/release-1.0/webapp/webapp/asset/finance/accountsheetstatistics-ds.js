
/**
 * Author: nice
 * Date: 2015-12-4
 * Title:账单统计
 * */
define(function(require,exports,module){
	
			// 引入jslet公共文件类
			var jslet = require("jslet-ui");
			var Cache = require('bizcommon').bizcache;
			var Synchronizer = require("common").synchronizer;
			var DataSet = {};
			var data=[];
			
			var Utils = require('common').utils;
			var user = Utils.getUser();
			DataSet.synchronizer = new Synchronizer(1);
			
			fldCfg =[
			         { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
			         { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
			         { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false},
			         { name: 'branchType', type: 'S', displayWidth: 10, length: 30,visible:false}
			    ];
			  	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
			  	Cache.queryData("pub_branch").done(function(data){
			  		if(data){
			  			DataSet.branchDs.dataList(data);
			  			var innerCode = DataSet.branchDs.lookup('branchCode', user.branchCode, 'innerCode');
			  			DataSet.branchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
						DataSet.branchDs.filtered(true);
			  		}
			  		DataSet.synchronizer.endTask();
			  	});
			  	
				// 账单状态下拉框数据集0:未批带 1：已批带 2：批带后修改  
				DataSet.sheetSateDs = jslet.data.createEnumDataset('sheetStateDs', {'0':'未批带','1':'已批带','2':'批带后修改 '});
				
				//确认状态下拉数据集 确认状态 0：未确认 1：已确认 
				DataSet.confirmStateDs = jslet.data.createEnumDataset('confirmStateDs', {'0':'未确认 ','1':'已确认'});
				
				DataSet.wayBillStateDs = jslet.data.createEnumDataset('wayBillStateDs', {'10':'已入库','20':'运输中','30':'短驳中','40':'配送中','50':'已签收'});
				
				    	
				// 客户资料DBAutoComplete数据集
				fldCfg = [{name: 'customerId',  type: 'N', length: 60, label: '客户ID', displayWidth: 10,visible:false},
				          {name: 'customerCode',  type: 'S', length: 60, label: '客户编码', displayWidth: 10},
				          {name: 'customerName',  type: 'S', length: 60, label: '客户名称', displayWidth: 10}];
				DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerId',codeField : 'customerName',nameField : 'customerName'}); 
				Cache.queryData("pub_customer").done(function(data){
			    	if(data){
			    		DataSet.customerDs.dataList(data);
			    	}
			    });
				
				// 基础资料信息 - 目的地下拉框数据集
				fldCfg =[
				        {name: 'destinationCode', type: 'S', displayWidth: 10, length: 30},
			            {name: 'destinationName', type: 'S', displayWidth: 10, length: 60},
			            {name: 'branchCode', type: 'S', displayWidth: 10, length: 30, visible : false},
			            {name: 'province', type: 'S', displayWidth: 10, length: 30, visible : false},
			            {name: 'city', type: 'S', displayWidth: 10, length: 30, visible : false}
				];
				DataSet.destinationDs = jslet.data.createDataset('destinationDs', fldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
				Cache.queryData("pub_destination").done(function(data){
			    	if(data){
			    		DataSet.destinationDs.dataList(data);
			    	}
			    });
				
				// 运输类型
				fldCfg = [
			          {name : 'transportTypeId',  type : 'N',length : 12,label : '运输类型'},
			          {name : 'transportTypeName',  type : 'S',length : 12,label : '运输类型名称'}
			    ];
				DataSet.transportTypeDs = jslet.data.createDataset('transportTypeDs',fldCfg, {keyField: 'transportTypeId',codeField: 'transportTypeName', nameField: 'transportTypeName', autoRefreshHostDataset: true});
				Cache.queryData("pub_transporttype").done(function(data){
					DataSet.transportTypeDs.dataList(data);
			    });
				
				// 送货方式
				fldCfg = [
			          {name : 'shippingMethodId',  type : 'N',length : 12,label : '送货方式'},
			          {name : 'shippingMethodName',  type : 'S',length : 12,label : '送货方式名称'}
			    ];
				DataSet.shippingMethodDs = jslet.data.createDataset('shippingMethodDs',fldCfg, {keyField: 'shippingMethodId',codeField: 'shippingMethodName', nameField: 'shippingMethodName', autoRefreshHostDataset: true});
				Cache.queryData("pub_shippingmethod").done(function(data){
					DataSet.shippingMethodDs.dataList(data);
			    });
				
				// 收货方式
				fldCfg = [
			          {name : 'pickupMethodId',  type : 'N',length : 12,label : '收货方式'},
			          {name : 'pickupMethodName',  type : 'S',length : 12,label : '收货方式名称'}
			    ];
				DataSet.pickupMethodDs = jslet.data.createDataset('pickupMethodDs',fldCfg, {keyField: 'pickupMethodId',codeField: 'pickupMethodName', nameField: 'pickupMethodName', autoRefreshHostDataset: true});
				Cache.queryData("d_pub_pickupmethod").done(function(data){
			    		DataSet.pickupMethodDs.dataList(data);
			    });
				
				// 计费方式
				fldCfg = [
			          {name : 'weighingMethodId',  type : 'N',length : 12,label : '计费方式'},
			          {name : 'weighingMethodName',  type : 'S',length : 12,label : '计费方式名称'}
			    ];
				DataSet.weighingMethodDs = jslet.data.createDataset('weighingMethodDs',fldCfg,{keyField: 'weighingMethodId',codeField: 'weighingMethodName', nameField: 'weighingMethodName', autoRefreshHostDataset: true});
				Cache.queryData("d_pub_weighingmethod").done(function(data){
					DataSet.weighingMethodDs.dataList(data);
			    });
				
				fldCfg =[
			          {name: 'userId', type: 'S', displayWidth: 10, length: 30, visible:false},
			          {name: 'userCode', type: 'S', length: 30,visible:false},
			          {name: 'userName', type: 'S', displayWidth: 10, length: 30},
			          {name: 'branchCode', type: 'S', displayWidth: 10, length: 30,visible:false},
			    ];
			   	DataSet.userDs = jslet.data.createDataset('userDs', fldCfg, {keyField: 'userId', codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset:true});
			   	Cache.queryData("pub_user").done(function(data){
			   		if(data){
			   			DataSet.userDs.dataList(data);
			   		}
			   	});
				
			    //支付方式数据集  
				var fldCfg = [
				          { name: 'payMethodId',  type: 'N', length: 30, label: '支付方式ID', displayWidth: 10},
				          { name: 'payMethodName',  type: 'S', length: 30, label: '支付方式名称', displayWidth: 10}];
				DataSet.payMethodDs = jslet.data.createDataset('payMethodDs', fldCfg, {keyField : 'payMethodId',codeField : 'payMethodId',nameField : 'payMethodName',autoRefreshHostDataset:true});
				Cache.queryData("pub_paymethod").done(function(data){
			    	if(data){
			    		DataSet.payMethodDs.dataList(data);
			    	}
			    });
			
			//网点货款统计订单明细 表头列属性
		   orderFldCfg = [	   	
	                  {name: 'sheetId',  type: 'N', length: 20, label: '主键ID', displayWidth: 10 ,visible:false},
	                  {name: 'waybillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 15,readOnly:true,aggraded: true},
	                  {name: 'createTime', type: 'D', length: 19, label: '账单时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss', readOnly:true},
	                  {name: 'senderBranch', type: 'S', length: 30, label: '客户名称', displayWidth: 10, lookup: {dataset: "customerDs"}, readOnly:true },
	                  {name: 'weight', type: 'N', length: 10, label: '订单重量(kg)', displayWidth: 5, aggraded: true, scale:2 },
	                  {name: 'realWeight', type: 'N', length: 10, label: '称重重量(kg)', displayWidth: 5, aggraded: true, scale:2 },
	            		{name: 'quantity',  type: 'N', length: 9, label: '件数',   displayWidth: 5, aggraded: true},
	            		{name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"}},
	            		{name: 'receiverBranch', type: 'S', length: 30, label: '派件网点', displayWidth: 10, lookup: {dataset: "branchDs"}},
	            		{name: 'apDeliveryFee',  type: 'N', length: 10, label: '派件费', displayWidth: 6, scale:2, aggraded: true},
	            		{name: 'arGoodsPaymentFee',  type: 'N', length: 10, label: '货款手续费', displayWidth: 8, scale:2, aggraded: true},
	            		{name: 'arCollectFee',  type: 'N', length: 10, label: '到付款手续费', displayWidth: 8, scale:2, aggraded: true},
	            		{name: 'arOtherFee',  type: 'N', length: 10, label: '其他应收费', displayWidth: 6, scale:2, aggraded: true},
	            		{name: 'premium',  type: 'N', length: 10, label: '保费', displayWidth: 6, scale:2, aggraded: true},
		          	   	{name: 'scanner', type: 'N', length: 30, label: '扫描人', displayWidth: 10,lookup: {dataset: "userDs"}, readOnly:true },
		          	   	{name: 'collectAmount',  type: 'N', length: 10, label: '到付款', displayWidth: 6, readOnly:true, scale:2, aggraded: true},
		          	   	{name: 'goodsPayment',  type: 'N', length: 10, label: '代收货款', displayWidth: 6, readOnly:true, scale:2, aggraded: true},
		          	   	{name: 'transportTypeId',  type: 'S', length: 11, label: '运输类型', displayWidth: 6,readOnly:true,lookup: {dataset: "transportTypeDs"}},
		          	   	{name: 'payGoodsMethod',  type: 'N', length: 11, label: '货款支付类型', displayWidth: 8,lookup: {dataset: "payMethodDs"}},
		          	   	{name: 'backBillRemark',  type: 'S', length: 30, label: '回单备注', displayWidth: 6, readOnly:true},
		          	   	{name: 'signBranch', type: 'S', length: 30, label: '签收网点', displayWidth: 10,lookup: {dataset: "branchDs"}, readOnly:true},
		          	   	{name: 'signDate', type: 'D', length: 19, label: '签收时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss', readOnly:true},
		          		{name: 'preSiteCode',  type: 'S', length: 30, label: '上一站', displayWidth: 10, lookup: {dataset: "branchDs"}},
		          	   	{name: 'nextSiteCode',  type: 'S', length: 30, label: '下一站', displayWidth: 10, lookup: {dataset: "branchDs"}},
		          	 	{name: 'confirmGroup',label : '下一站确认',type : 'G',children : [
		          	   	{name: 'nextSiteCenter',  type: 'S', length: 30, label: '下一站财务中心', displayWidth: 10, lookup: {dataset: "branchDs"}, readOnly:true},
		          		{name: 'confirmState',  type: 'N', length: 2, label: '确认状态', displayWidth: 6 ,lookup: {dataset: "confirmStateDs"}, readOnly:true},
		          		{name: 'confirmer',  type: 'N', length: 11, label: '确认人', displayWidth: 8 ,lookup: {dataset: "userDs"}, readOnly:true},
		          		{name: 'confirmTime', type: 'D', length: 19, label: '确认时间', readOnly:true, displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},]},
		          		{name: 'center', type: 'S', length: 30, label: '财务中心', displayWidth: 10, lookup: {dataset: "branchDs"}, readOnly:true,visible:false  },
		          		{name: 'pickupMethodId',  type: 'S', length: 30, label: '收货方式', displayWidth: 6,readOnly:true,lookup: {dataset: "pickupMethodDs"},visible:false},
		          		{name: 'shippingMethodId',  type: 'S', length: 30, label: '送货方式', displayWidth: 6,readOnly:true,lookup: {dataset: "shippingMethodDs"},visible:false},
		          		{name: 'volume', type: 'N', length: 200, label: '体积(M3)', displayWidth: 5, aggraded: true, scale:2,visible:false },
		            	{name: 'sheetState', type: 'S', length: 30, label: '账单状态', displayWidth: 10,lookup: {dataset: "sheetStateDs"} , visible:false}
			]; 
			DataSet.dsOrderDetail = jslet.data.createDataset('dsOrderDetail', orderFldCfg, {autoRefreshHostDataset : false});
			var columns = [
					       { field: "sheetId" }, { field: "waybillNo" },{ field: "createTime" }, { field: "senderBranch" },
					       { field: "weight" }, { field: "realWeight" },{ field: "quantity" }, { field: "receiverDestination" },
					       { field: "receiverBranch" },{ field: "apDeliveryFee" }, { field: "arGoodsPaymentFee" },
					       { field: "arCollectFee" }, { field: "arOtherFee" },{ field: "premium" },{ field: "scanner" }, { field: "collectAmount" },
					       { field: "goodsPayment" }, { field: "transportTypeId" },{ field: "payGoodsMethod" }, { field: "backBillRemark" },
					       { field: "signBranch" }, { field: "signDate" },{ field: "preSiteCode" },{ field: "nextSiteCode" }, { field: "confirmGroup" },
					       { field: "center" }, { field: "pickupMethodId" },{ field: "shippingMethodId" }, { field: "volume" },{ field: "sheetState" },
					     ];
			orderTblCfg = { type: "DBTable", dataset: 'dsOrderDetail', onlySpecifiedCol: true, rowHeight:28,
    				columns : columns
		    };
			//展示网点订单明细数据
			dsOrderDetailTblCfg = { type: "DBTable", dataset: "dsOrderDetail", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:25,readOnly: true};
			
			
			  	
			  	
			  	
			
		// 定义网点账单统计(网点业务)表格列属性
		branchfldCfg = [
				{ name: 'branchCode',  type: 'S', length: 30, label: '网点名称', displayWidth: 10,lookupSource: "branchDs"},
				{ name: 'sent',label : '寄件',type : 'G',children : [
         		{ name: 'total',  type: 'N', length: 2, label: '票数', displayWidth: 8 , aggraded: true,urlExpr: '"javascript:showAccountSheetDetailWin(\'1\')"', urlTarget:'clk'},
         		{ name: 'arTransferFee',  type: 'N', length: 11, label: '结算费', displayWidth: 8 , aggraded: true,scale:2},
         		{ name: 'collectAmount', type: 'N', length: 19, label: '应收到付款', displayWidth:8, aggraded: true},
         		{ name: 'premium', type: 'N', length: 19, label: '保费', displayWidth:8, aggraded: true,scale:2}]},
         		{ name: 'delivery',label : '派件',type : 'G',children : [
        		{ name: 'total2',  type: 'N', length: 2, label: '票数', displayWidth: 8 , aggraded: true,urlExpr: '"javascript:showAccountSheetDetailWin(\'2\')"', urlTarget:'clk'},
        		{ name: 'apDeliveryFee',  type: 'N', length: 11, label: '派件费', displayWidth: 8 , aggraded: true,scale:2},
        		{ name: 'collectAmount2', type: 'N', length: 19, label: '应付到付款', displayWidth:8, aggraded: true}]},
        		{ name: 'total3',  type: 'N', length: 30, label: '合计', displayWidth: 10,aggraded: true,scale:2, aggraded: true,urlExpr: '"javascript:showAccountSheetDetailWin(\'3\')"', urlTarget:'clk'}, 
        		{ name: 'ordertTmeStart', type: 'D', length: 30, label: '开始日期', displayWidth:10, displayFormat:'yyyy-MM-dd',visible:false},
        		{ name: 'ordertTmeEnd', type: 'D', length: 30, label: '结束日期', displayWidth:10, displayFormat:'yyyy-MM-dd',visible:false},
        		{ name: 'queryType', type: 'S', length: 30, label: '查询类型', displayWidth:10,visible:false},
			];
		
		//表格定义 网点业务数据(tab)
		DataSet.dsAccountSheetStatistics = jslet.data.createDataset('dsAccountSheetStatistics', branchfldCfg);
		// 定义账单统计(日期业务)表格列属性
		datefldCfg = [
				{ name: 'time', type: 'D', length: 30, label: '日期', displayWidth:10, displayFormat:'yyyy-MM-dd'},
				{ name: 'sent',label : '寄件',type : 'G',children : [
        		{ name: 'total',  type: 'N', length: 2, label: '票数', displayWidth: 8 , aggraded: true,urlExpr: '"javascript:dateShowAccountSheetDetailWin(\'1\')"', urlTarget:'clk'},
        		{ name: 'arTransferFee',  type: 'N', length: 11, label: '结算费', displayWidth: 8 , aggraded: true,scale:2},
        		{ name: 'collectAmount', type: 'N', length: 19, label: '应收到付款', displayWidth:8, aggraded: true},
        		{ name: 'premium', type: 'N', length: 19, label: '保费', displayWidth:8, aggraded: true,scale:2}]},
        		{ name: 'delivery',label : '派件',type : 'G',children : [
	       		{ name: 'total2',  type: 'N', length: 2, label: '票数', displayWidth: 8 , aggraded: true,urlExpr: '"javascript:dateShowAccountSheetDetailWin(\'2\')"', urlTarget:'clk'},
	       		{ name: 'apDeliveryFee',  type: 'N', length: 11, label: '派件费', displayWidth: 8 , aggraded: true,scale:2},
	       		{ name: 'collectAmount2', type: 'N', length: 19, label: '应付到付款', displayWidth:8, aggraded: true}]},
	       		{ name: 'total3',  type: 'N', length: 30, label: '合计', displayWidth: 10,aggraded: true,scale:2, aggraded: true,urlExpr: '"javascript:dateShowAccountSheetDetailWin(\'3\')"', urlTarget:'clk'}, 
	       		{ name: 'ordertTmeStart', type: 'D', length: 30, label: '开始日期', displayWidth:10, displayFormat:'yyyy-MM-dd',visible:false},
        		{ name: 'ordertTmeEnd', type: 'D', length: 30, label: '结束日期', displayWidth:10, displayFormat:'yyyy-MM-dd',visible:false},
        		{ name: 'queryType', type: 'S', length: 30, label: '查询类型', displayWidth:10,visible:false},
			];
		//表格定义 日期业务数据(tab)
		DataSet.dsDateAccountSheetStatistics = jslet.data.createDataset('dsDateAccountSheetStatistics', datefldCfg);
		
		//表格展示数据 网点业务(tab)
		accountSheetStatisticsTblCfg = { type: "DBTable", dataset: "dsAccountSheetStatistics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28};
		//表格展示数据 日期业务(tab)
		dateAccountSheetStatisticsTblCfg = { type: "DBTable", dataset: "dsDateAccountSheetStatistics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28 };
		
		//网点业务 查询条件数据集
		fldCfg = [	  
		     { name: 'dispatchBranch', type: 'S', length: 50, label: '网点', displayWidth: 8,lookupSource: "branchDs"},
		     { name: 'orderTime', type: 'D', label: '账单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
		     {name : 'queryType',type : 'S',length : 60,label : '查询方式', visible:false,defaultValue:'C' },
		    ];
		DataSet.accountSheetStatisticsCriteria = jslet.data.createDataset('accountSheetStatisticsCriteria', fldCfg);
		
		//日期业务查询数据集
		fldCfg = [	  
		     { name: 'dispatchBranch', type: 'S', length: 50, label: '网点', displayWidth: 8,  lookupSource: "branchDs"},
		     { name: 'orderTime', type: 'D', label: '账单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
		     {name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'D'},
	      ];
		DataSet.dateAccountSheetStatisticsCriteria = jslet.data.createDataset('dateAccountSheetStatisticsCriteria', fldCfg);
		module.exports = DataSet;
});