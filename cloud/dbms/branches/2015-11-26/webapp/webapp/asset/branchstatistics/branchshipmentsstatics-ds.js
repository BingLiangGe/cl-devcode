
/**
 * Author: abin.ge
 * Date: 2015-08-20
 * 网点货量-ds
 * */
define(function(require,exports,module){
	
		// 引入jslet公共文件类
		var jslet = require("jslet-ui");
		var Cache = require('bizcommon').bizcache;
		var DataSet = {};
		var data=[];
		var Utils = require('common').utils;
		var user = Utils.getUser();

		// 订单状态数据集
		//#订单状态:1:下单、2:已分捡、3:已收货、4:已到件、5:配送中、6:派件中、7:问题件、8:留仓件、9:已签收、10:已取消  
		DataSet.dsState = jslet.data.createEnumDataset('state','1:下单,2:已分捡,3:已收货,4:已到件,5:配送中,6:派件中,7:问题件,8:留仓件,9:已签收,10:已取消 ');
		
		// 费用类型
		var fldCfg = [
		          { name: 'feeId',  type: 'N', length: 30, label: '费用ID', displayWidth: 10},
		          { name: 'feeCode',  type: 'S', length: 30, label: '费用编号', displayWidth: 10},
		          { name: 'feeName',  type: 'S', length: 30, label: '费用名称', displayWidth: 10},];
		DataSet.dsFee = jslet.data.createDataset('dsFee', fldCfg, {keyField : 'feeId',codeField : 'feeCode',nameField : 'feeName',autoRefreshHostDataset:true});
		
		//客户下拉框
		var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
		                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
		                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
		DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
		Cache.queryData("pub_customer").done(
				function(data){
					if(data){
			    		DataSet.dsCustomer.dataList(data);
			    	}
				});
		
		//派件网点下拉框
		var dispatchBranchFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
		                        { name: 'branchName', type: 'S', length: 15, label: '网点名称',visible : true}
				          	   ];
		DataSet.dsDispatchBranch = jslet.data.createDataset('dsDispatchBranch',dispatchBranchFldCfg,{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',  autoRefreshHostDataset: true});
		Cache.queryData("pub_branch").done(
				function(data){
					if(data){		
			    		DataSet.dsDispatchBranch.dataList(data);     		
			  			DataSet.dsDispatchBranch.fixedFilter('like([branchCode], "' + user.branchCode + '%")');
						DataSet.dsDispatchBranch.filtered(true);
			    	}
				});
		//用户
		var operateBranchFldCfg =[{ name: 'userId', type: 'N', length: 30,visible:false},
		                          { name: 'userCode', type: 'S', length: 30,visible:false},
		                          { name: 'userName', type: 'S', length: 30}];
		DataSet.pub_user = jslet.data.createDataset('pub_user', operateBranchFldCfg, {keyField: 'userCode', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
		Cache.queryData("pub_user").done(
				function(data){
					if(data){
			    		DataSet.pub_user.dataList(data);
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
		
		//省
		var provinceFldCfg =[   { name: 'provinceId', type: 'N', length: 30, displayWidth:10, visible:false},
		                        { name: 'provinceCode', type: 'S', length: 30, displayWidth:10, visible:false},
		                        { name: 'provinceName', type: 'S', length: 30, displayWidth:10}];                       	                 
		DataSet.dsProvince = jslet.data.createDataset('dsProvince', provinceFldCfg, {keyField: 'provinceCode', codeField: 'provinceName', nameField: 'provinceName', autoRefreshHostDataset:true});
		Cache.queryData("pub_province").done(
				function(data){
					if(data){
			    		DataSet.dsProvince.dataList(data);
			    	}
				});
		//城市
		var cityFldCfg =[       
	            { name: 'cityId', type: 'N', length: 30, displayWidth:10, visible:false},
	            { name: 'cityCode', type: 'S', length: 30, displayWidth:10, visible:false},
	            { name: 'cityName', type: 'S', length: 30, displayWidth:10}];                       	                 
		DataSet.dsCity = jslet.data.createDataset('dsCity', cityFldCfg, {keyField: 'cityId', codeField: 'cityCode', nameField: 'cityName', autoRefreshHostDataset:true});
		Cache.queryData("pub_city").done(
				function(data){
					if(data){
			    		DataSet.dsCity.dataList(data);
			    	}
				});
			
		//区
		var districtFldCfg =[       
	             { name: 'districtId', type: 'N', length: 30, displayWidth:10, visible:false},
	             { name: 'districtCode', type: 'S', length: 30, displayWidth:10, visible:false},
	             { name: 'districtName', type: 'S', length: 30, displayWidth:10}];                       	                 
		DataSet.dsDistrict = jslet.data.createDataset('dsDistrict', districtFldCfg, {keyField: 'districtId', codeField: 'districtCode', nameField: 'districtName', autoRefreshHostDataset:true});
		Cache.queryData("pub_district").done(
				function(data){
					if(data){
					    DataSet.dsDistrict.dataList(data);
					  }
				});	
		
		//运输类型
		var transporttypeFldCfg =[       
				                 { name: 'transportTypeId', type: 'N', length: 30, displayWidth:10, visible:false},
				                 { name: 'transportTypeCode', type: 'S', length: 30, displayWidth:10, visible:false},
				                 { name: 'transportTypeName', type: 'S', length: 30, displayWidth:10}];                       	                 
		DataSet.dsTransportType = jslet.data.createDataset('dsTransportType', transporttypeFldCfg, {keyField: 'transportTypeId', codeField: 'transportTypeCode', nameField: 'transportTypeName', autoRefreshHostDataset:true});
		Cache.queryData("pub_transporttype").done(
				function(data){
					if(data){
					    DataSet.dsTransportType.dataList(data);
					  }
				});	
		
		// 支付方式下拉框数据集
		var prepaidPayMethodFldCfg =[
	       { name: 'payMethodId', type: 'S', displayWidth: 10, length: 30,visible:false},
	       { name: 'payMethodCode', type: 'S', displayWidth: 10, length: 30,visible:false},
	       { name: 'payMethodName', type: 'S', displayWidth: 10, length: 30}];
		DataSet.dsPrepaidPayMethod = jslet.data.createDataset('dsPrepaidPayMethod', prepaidPayMethodFldCfg, 
				{keyField: 'payMethodId', codeField: 'payMethodCode', nameField: 'payMethodName', autoRefreshHostDataset:true});
		//去缓存中查询网点数据
		Cache.queryData("pub_paymethod").done(function(data){
			if(data){
				DataSet.dsPrepaidPayMethod.dataList(data);
			}
		});
		// 币种实体对象
		var fldCfg =[
		         { name: 'currencyId', type: 'N', length: 10, label: '币种ID',visible : true}, 
		         { name: 'tenantId', type: 'N', length: 10, label: '租户Id',visible : false},   
		         { name: 'currencyName', type: 'S', length: 10, label: '币种名称',visible : true}, 
		];
		DataSet.dsCurrency = jslet.data.createDataset('dsCurrency',fldCfg, 
				{keyField: 'currencyId',codeField: 'currencyId', nameField: 'currencyName', 
				 autoRefreshHostDataset: true});
		Cache.queryData("pub_currency").done(function(data){
	    	DataSet.dsCurrency.dataList(data);
	    });
		
		//--------------网点货量统计订单明细start--------------------------------------------------
		
		//定义列的表头属性
	    var orderFldCfg = [	   	
			{ name: 'orderNo', label: '订单编号', type: 'S', length: 500,  displayWidth: 12},
			{ name: 'senderCustomerId', label: '客户名称', type: 'N', length: 50, displayWidth: 15, lookup: {dataset: 'dsCustomer'}},	 
			{ name: 'receiverDestination', label: '目的地', type: 'S', length: 50, displayWidth: 6, lookup: {dataset: 'dsDestination'}},
			{ name: 'dispatchBranch',label: '派件网点', type: 'S', displayWidth: 10, length: 50, lookupSource: 'dsDispatchBranch'},
			{ name: 'receiverCustomerId', label: '收件人', type: 'N', length: 50, displayWidth: 12, lookupSource: 'dsCustomer'},
			
			{ name: 'goodsName', label: '货物名称', type: 'S', length: 50, displayWidth: 6},//+	
			{ name: 'totalWeight', label: '重量(kg)', type: 'N', length: 4, displayWidth: 6, scale:2, aggraded: true,},//+
			{ name: 'totalQuantity', label: '件数', type: 'N', length: 4, displayWidth: 6, scale:2, aggraded: true,},//+
			{ name: 'transportTypeId', label: '运输类型', type: 'N', length: 10, displayWidth: 6, lookup: {dataset:"dsTransportType"}},	
			{ name: 'state', label: '订单状态', type: 'N', length: 4, displayWidth: 6, lookup: {dataset:"state"}, nullText:'全部'},
			{ name: 'orderTime', label: '订单时间', type: 'D', displayFormat:'yyyy-MM-dd hh:mm:ss', length: 19, displayWidth: 12},
			{ name: 'apDeliveryFee', label: '派件费', type: 'N', length: 4, displayWidth: 6, scale:2,aggraded: true,visible: false},//+
			{ name: 'comments', label: '备注', type: 'S', length: 200, displayWidth: 12},
			
			{ name: 'receiverProvince', label: '收件人省份', type: 'S', length: 50, displayWidth: 6, lookupSource: 'dsProvince', visible: false},
			{ name: 'receiverCity', label: '收件人城市', type: 'S', length: 50, displayWidth: 6, lookupSource: 'dsCity', visible: false},
			{ name: 'receiverDistrict', label: '收集人区县', type: 'S', length: 50, displayWidth: 6, lookupSource: "dsDistrict", visible: false},		
			{ name: 'receiverStreet', label: '收件人街道', type: 'S', length: 50, displayWidth: 6, visible: false},
			{ name: 'receiverAddress', label: '收件人详细地址', type: 'S', length: 50, displayWidth: 6, visible: false},	
			{ name: 'paymentGoods', label: '代收货款', type: 'N', length: 4, displayWidth: 6, scale:2, visible: false},
			{ name: 'payMethod', label: '货款支付方式', type: 'N', length: 4, displayWidth: 6, lookupSource: 'dsPrepaidPayMethod', visible: false},//+
			{ name: 'paymentCurrencyId', label: '货款币别', type: 'N', length: 4, displayWidth: 6, lookupSource: 'dsCurrency', visible: false},//+
		]; 
		DataSet.dsOrderDetail = jslet.data.createDataset('dsOrderDetail', orderFldCfg, {autoRefreshHostDataset : false});
		//展示网点订单明细数据
		dsOrderDetailTblCfg = { type: "DBTable", dataset: "dsOrderDetail", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:25,readOnly: true, seqColHeader: '序号'};
		
		//--------------网点货量统计订单明细end--------------------------------------------------
		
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
	  	});
		
		//客户资料数据集
		fldCfg = [
		      { name: 'customerId',  type: 'N', length: 60, label: '客户编号', displayWidth: 10, visible: false},
	          { name: 'customerCode',  type: 'S', length: 60, label: '客户编号', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 60, label: '客户名称', displayWidth: 10}
		];
		DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField : 'customerId',codeField : 'customerCode',nameField : 'customerName'});  
		Cache.queryData("pub_customer").done(function(data){
	    	if(data){
	    		DataSet.customerDs.dataList(data);
	    	}
	    });
		
		
	    //支付方式
		fldCfg =[
			        { name: 'settlementTypeId', type: 'S', displayWidth: 10, length: 30},
		            { name: 'settlementTypeCode', type: 'S', displayWidth: 10, length: 30},
		            { name: 'settlementTypeName', type: 'S', displayWidth: 10, length: 30},
			];
		DataSet.settlementTypeDs = jslet.data.createDataset('settlementTypeDs', fldCfg, {keyField: 'settlementTypeCode', codeField: 'settlementTypeCode', nameField: 'settlementTypeName', autoRefreshHostDataset:true});
		Cache.queryData("pub_settlementtype").done(function(data){
	    	if(data){
	    		DataSet.settlementTypeDs.dataList(data);
	    	}
	    });		
			
		//货款币别数据集
		fldCfg =[
			        { name: 'currencyId', type: 'S', displayWidth: 10, length: 30},
		            { name: 'currencyCode', type: 'S', displayWidth: 10, length: 30},
		            { name: 'currencyName', type: 'S', displayWidth: 10, length: 30},
			];
		DataSet.currencyDs = jslet.data.createDataset('currencyDs', fldCfg, {keyField: 'currencyCode', codeField: 'currencyCode', nameField: 'currencyName', autoRefreshHostDataset:true});
		Cache.queryData("pub_currency").done(function(data){
	    	if(data){
	    		DataSet.currencyDs.dataList(data);
	    	}
	    });
		
		//支付方式数据集
		fldCfg =[
			        { name: 'payMethodId', type: 'S', displayWidth: 10, length: 30},
		            { name: 'payMethodCode', type: 'S', displayWidth: 10, length: 30},
		            { name: 'payMethodName', type: 'S', displayWidth: 10, length: 30},
			];
		DataSet.payMethodDs = jslet.data.createDataset('payMethodDs', fldCfg, {keyField: 'payMethodCode', codeField: 'payMethodCode', nameField: 'payMethodName', autoRefreshHostDataset:true});
		Cache.queryData("pub_paymethod").done(function(data){
	    	if(data){
	    		DataSet.payMethodDs.dataList(data);
	    	}
	    });	
		
	// 定义表格列属性
	customerFldCfg = [
  		{ name: 'sheetId',  type: 'N', length: 30, label: '对账ID', displayWidth: 10, aggraded: true,visible:false},
  		{ name: 'orderNo', label: '订单编号', type: 'S', length: 40,  displayWidth: 12,visible:false},
  		{ name: 'senderBranch',  type: 'S', length: 30, label: '寄件客户', displayWidth: 10,lookupSource: "customerDs",visible:false},
  		{ name: 'receiverBranch',  type: 'S', length: 30, label: '网点名称', displayWidth: 10,lookupSource: "branchDs"},
  		{ name: 'totalVotes',  type: 'N', length: 30, label: '总票数', displayWidth: 10, aggraded: true,alignment:"center",
       	 urlExpr: '"javascript:showCustomerOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
  		{ name: 'totalNumberOfGoods',  type: 'N', length: 30, label: '货物件数合计', displayWidth: 10, aggraded: true,},
  		{ name: 'totalWeight',  type: 'N', length: 30, label: '总重量(kg)', displayWidth: 10, scale:2, aggraded: true},
  		{ name: 'totalDeliveryFee',  type: 'N', length: 30, label: '派件费合计', displayWidth: 10, aggraded: true,visible: false},
  	];

	//表格定义 网点业务(tab)数据集
	DataSet.dsBranchShipmentsStatics = jslet.data.createDataset('dsBranchShipmentsStatics', customerFldCfg);
	
	// 定义表格列属性
	dateFldCfg = [
  		{ name: 'sheetId',  type: 'N', length: 30, label: '对账ID', displayWidth: 10, aggraded: true,visible:false},
  		{ name: 'orderNo', label: '订单编号', type: 'S', length: 40,  displayWidth: 12,visible:false},
  		{ name: 'senderBranch',  type: 'S', length: 30, label: '寄件客户', displayWidth: 10,lookupSource: "customerDs",visible:false},
  		{ name: 'receiverBranch',  type: 'S', length: 30, label: '网点名称', displayWidth: 10,lookupSource: "branchDs",visible:false},
  		{ name: 'orderTime', type: 'D', length: 30, label: '订单日期', displayWidth:10, displayFormat:'yyyy-MM-dd'},
  		{ name: 'totalVotes',  type: 'N', length: 30, label: '总票数', displayWidth: 10, aggraded: true,alignment:"center",
       	 urlExpr: '"javascript:showDateOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
  		{ name: 'totalNumberOfGoods',  type: 'N', length: 30, label: '货物件数合计', displayWidth: 10, aggraded: true},
  		{ name: 'totalWeight',  type: 'N', length: 30, label: '总重量(kg)', displayWidth: 10,  scale:2,aggraded: true},
  		{ name: 'totalDeliveryFee',  type: 'N', length: 30, label: '派件费合计', displayWidth: 10, aggraded: true,visible: false},
  	];
	
	//表格定义日期业务(tab)数据集
	DataSet.dsDateBranchShipmentsStatics = jslet.data.createDataset('dsDateBranchShipmentsStatics', dateFldCfg);
	
	//展示表格数据集 网点业务
	branchShipmentsStaticsTblCfg = { type: "DBTable", dataset: "dsBranchShipmentsStatics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28};
	//展示表格数据集 日期业务
	dateBranchShipmentsStaticsTblCfg = { type: "DBTable", dataset: "dsDateBranchShipmentsStatics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28};
	
	//网点业务 查询条件数据集
	branchFldCfg = [	  
	     { name: 'receiverBranch', type: 'S', length: 50, label: '派件网点', displayWidth: 8,  lookupSource: "branchDs"},
	     { name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
	     {name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'C'},
	  ];
	DataSet.branchShipmentsStaticsCriteria = jslet.data.createDataset('branchShipmentsStaticsCriteria', branchFldCfg);
	
	//日期业务查询条件数据集
	dateFldCfg = [
	    { name: 'receiverBranch', type: 'S', length: 50, label: '派件网点', displayWidth: 8,  lookupSource: "branchDs"},
	   	{ name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
	   	{name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'D'},
	];
	DataSet.dateBranchShipmentsStaticsCriteria = jslet.data.createDataset('dateBranchShipmentsStaticsCriteria', dateFldCfg);
	
    module.exports = DataSet;
     
});