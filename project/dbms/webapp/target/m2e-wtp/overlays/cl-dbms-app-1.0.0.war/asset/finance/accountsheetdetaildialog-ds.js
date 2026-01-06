/**
 * Title: 账单明细公共页面
 * Author: infi.wang
 * Date: 2015-08-26
 * */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	var Clui = require('clui');
	var BizCache = require("common").bizcache;//引入缓存包;
	var Cache = require("common").bizcache;//引入缓存包;
	// 定义数据集对象
	var DataSet = {};

	
	// 订单状态数据集
	//#订单状态:1:下单、2:已分捡、3:已收货、4:已到件、5:配送中、6:派件中、7:问题件、8:留仓件、9:已签收、10:已取消  
	DataSet.dsState = jslet.data.createEnumDataset('state','1:下单,2:已分捡,3:已收货,4:已到件,5:配送中,6:派件中,7:问题件,8:留仓件,9:已签收,10:已取消 ');
	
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
	
	// 网点数据集，用于字段的lookup
	var tabFieldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
	                        { name: 'branchName', type: 'S', length: 15, label: '网点名称',visible : true}
			          	   ];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', tabFieldCfg, {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',  autoRefreshHostDataset: true});
	Cache.queryData("pub_branch").done(
		function(data){
			if(data){		
	    		DataSet.dsBranch.dataList(data);     		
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
		  			DataSet.dsDispatchBranch.fixedFilter('like([branchCode], "' + sessionStorage.branchCode + '%")');
					DataSet.dsDispatchBranch.filtered(true);
		    	}
			});
	//用户
	var operateBranchFldCfg =[{ name: 'userId', type: 'N', length: 30,visible:false},
	                          { name: 'userCode', type: 'S', length: 30,visible:false},
	                          { name: 'userName', type: 'S', length: 30}];
	DataSet.pub_user = jslet.data.createDataset('pub_user', operateBranchFldCfg, {keyField: 'userId', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
	// 编号为主键的用户信息数据集
	DataSet.dsUserKeyCode = DataSet.pub_user.clone('dsUserKeyCode', ['userCode','userName']);
	DataSet.dsUserKeyCode.keyField('userCode');
	Cache.queryData("pub_user").done(
			function(data){
				if(data){
		    		DataSet.pub_user.dataList(data);
		    		DataSet.dsUserKeyCode.dataList(data);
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
	DataSet.dsCity = jslet.data.createDataset('dsCity', cityFldCfg, {keyField: 'cityCode', codeField: 'cityCode', nameField: 'cityName', autoRefreshHostDataset:true});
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
	DataSet.dsDistrict = jslet.data.createDataset('dsDistrict', districtFldCfg, {keyField: 'districtCode', codeField: 'districtCode', nameField: 'districtName', autoRefreshHostDataset:true});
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
	
	//定义列的表头属性
    var orderFldCfg = [	   	
			{ name: 'orderNo',  type: 'S', length: 30, label: '订单编号', displayWidth: 15, aggradedBy:'orderNo'},
			{ name: 'createTime', type: 'D', length: 19, label: '账单时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
			{ name: 'senderBranch', type: 'S', length: 30, label: '客户名称', displayWidth: 10, lookup: {dataset: "dsCustomer"}},
			{ name: 'weight', type: 'N', length: 200, label: '订单重量', displayWidth: 5, aggraded: true, scale:2 },
			{ name: 'realWeight', type: 'N', length: 200, label: '称重重量', displayWidth: 5, aggraded: true, scale:2},
			
			{ name: 'quantity',  type: 'N', length: 50, label: '件数',   displayWidth: 5, aggraded: true},
			{ name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "dsDestination"}},
			{ name: 'dispatchBranch', type: 'S', length: 30, label: '派件网点', displayWidth: 10, lookup: {dataset: "dsBranch"}},//订单表
			{ name: 'apDeliveryFee', type: 'N', length: 30, label: '派件费', displayWidth: 10, scale:2, aggraded: true},
			{ name: 'arGoodsPaymentFee', type: 'N', length: 30, label: '货款手续费', displayWidth: 6, aggraded: true, scale:2},
			
			{ name: 'arOtherFee', label: '其它应收费',  type: 'N', length: 30, displayWidth: 6, aggraded: true, scale:2},
			{ name: 'receiverProvince', label: '收件人省份', type: 'S', length: 50, displayWidth: 6, lookupSource: 'dsProvince'},//订单
			{ name: 'receiverCity', label: '收件人城市', type: 'S', length: 50, displayWidth: 6, lookupSource: 'dsCity'},//订单
			{ name: 'receiverDistrict', label: '收集人区县', type: 'S', length: 50, displayWidth: 6, lookupSource: "dsDistrict"},//订单		
			{ name: 'receiverStreet', label: '收件人街道', type: 'S', length: 50, displayWidth: 6},//订单
			
			{ name: 'receiverAddress', label: '收件人详细地址', type: 'S', length: 50, displayWidth: 11},	//订单
			{ name: 'siteOperator',  type: 'S', length: 30, label: '扫描人', displayWidth: 6, scale:2, lookupSource: 'dsUserKeyCode'},//扫描表
			{ name: 'totalFreight',  type: 'N', length: 30, label: '运费', displayWidth: 6, scale:2, aggraded: true},//订单
			{ name: 'collectAmount',  type: 'N', length: 30, label: '到付款', displayWidth: 6, scale:2, aggraded: true},
			{ name: 'goodsPayment',  type: 'N', length: 30, label: '代收货款', displayWidth: 6, scale:2, aggraded: true},
			
			{ name: 'transportTypeId',  type: 'S', length: 30, label: '运输方式', displayWidth: 6, lookup: {dataset: "dsTransportType"}},
			{ name: 'payMethod', label: '货款支付类型', type: 'N', length: 4, displayWidth: 6, lookupSource: 'dsPrepaidPayMethod'},//订单
			{ name: 'backBillRemark',  type: 'S', length: 30, label: '回单备注', displayWidth: 6},
			{ name: 'signBranch', type: 'S', length: 30, label: '签收网点', displayWidth: 10,lookup: {dataset: "dsBranch"}},
			{ name: 'signDate', type: 'D', length: 19, label: '签收时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
			
			{ name: 'nextSiteCode',  type: 'S', length: 30, label: '下一站', displayWidth: 10, lookup: {dataset: "dsBranch"}},
			{ name: 'nextSiteCenter',  type: 'S', length: 30, label: '下一站财务中心', displayWidth: 10, lookup: {dataset: "dsBranch"}},
			{ name: 'orderTime', label: '订单时间', type: 'D', displayFormat:'yyyy-MM-dd hh:mm:ss', length: 19, displayWidth: 12},
	]; 
	DataSet.dsAccountSheetDetail = jslet.data.createDataset('dsAccountSheetDetail', orderFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});