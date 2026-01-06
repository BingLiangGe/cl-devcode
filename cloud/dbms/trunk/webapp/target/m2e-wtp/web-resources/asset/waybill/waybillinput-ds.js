/**
 * Title: goodspayment-ds  
 * Author: arvin.yang
 * Date: 2015-08-21
 * 客户货款结算功能   页面数据模型
 * */
define(function(require,exports,module){
	// 引入jslet包
	var Cache = require("bizcommon").bizcache,
		Utils = require("common").utils,
		BizCommonUtils = require("bizcommon").bizutils,
		Synchronizer = require("common").synchronizer;
	
	
	var DataSet = {};
	
	// 所属网点下拉框
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 11, displayWidth:10},
	                   { name: 'branchName', type: 'S', length: 60, displayWidth:10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', branchFldCfg, {keyField: 'branchCode', codeField: 'branchCode', nameField: 'branchName', autoRefreshHostDataset:true});
	
	// 子级网点
	var innerBranchFldCfg =[{ name: 'branchCode', type: 'S', length: 11, displayWidth:10},
	                   { name: 'branchName', type: 'S', length: 60, displayWidth:10}];
	DataSet.innerBranchDs = jslet.data.createDataset('innerBranchDs', branchFldCfg, {keyField: 'branchCode', codeField: 'branchCode', nameField: 'branchName', autoRefreshHostDataset:true});
	
	//派件人数据
	fldCfg = [{ name: 'userCode',  type: 'S', length: 60, label: '员工编码', displayWidth: 10},
	          { name: 'userName',  type: 'S', length: 60, label: '员工名称', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '员工网点',lookupSource: "pub_branch",displayWidth: 10,visible:false}];
	DataSet.userDs = jslet.data.createDataset('userDs', fldCfg,{keyField  : 'userCode',codeField : 'userCode',nameField : 'userName'}); 

	
	// 定义目的地数据集 
	var destinationfldCfg = [
           { name: 'destinationCode ',  type: 'S', length: 5, label: '目的地编码',visible : true, displayWidth:10},
           { name: 'destinationName ', type: 'S', length: 5, label: '目的地名称',visible : true, displayWidth:10},
           { name: 'branchCode',  type: 'S', length: 60, label: '员工网点',visible:false}
         ];
	DataSet.destinationDs = jslet.data.createDataset('destinationDs', destinationfldCfg,{keyField  : 'destinationCode',codeField : 'destinationCode',nameField : 'destinationName',autoRefreshHostDataset: true});

	// 客户下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 12, label: '所属网点',visible : false},
	                     { name: 'tel', type: 'S', length: 60, displayWidth:10,visible : false},
	                     { name: 'contactor', type: 'S', length: 60, displayWidth:10,visible : false},
	                     { name: 'address', type: 'S', length: 200, displayWidth:10,visible : false}
	                     ];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});

	
	// 运输类型
	fldCfg = [
          {name : 'transportTypeId',  type : 'N',length : 12,label : '运输类型'},
          {name : 'transportTypeName',  type : 'S',length : 12,label : '运输类型名称'}
    ];
	DataSet.transportTypeDs = jslet.data.createDataset('transportTypeDs',fldCfg, {keyField: 'transportTypeId',codeField: 'transportTypeName', nameField: 'transportTypeName', autoRefreshHostDataset: true});
	
	// 支付方式基础资料
	var currencyfldCfg = [
      { name: 'payMethodId', type: 'N', length: 15, label: '支付方式ID',visible : false},
      { name: 'payMethodCode', type: 'S', length: 15, label: '支付方式编码',visible : true},
      { name: 'payMethodName',  type: 'S', length: 15, label: '支付方式名称',visible : true}
    ];
	DataSet.payMethodDs = jslet.data.createDataset('payMethodDs', currencyfldCfg,{keyField  : 'payMethodId',codeField : 'payMethodCode',nameField : 'payMethodName',autoRefreshHostDataset: true});
  
	//付款方式
	var settlementTypefldCfg = [
          { name: 'settlementTypeId', type: 'N', length: 15, label: '结算类型ID',visible : false},
          { name: 'settlementTypeCode', type: 'S', length: 15, label: '付款方式编号',visible : true},
          { name: 'settlementTypeName',  type: 'S', length: 15, label: '付款方式名称 ',visible : true}
        ];
	DataSet.settlementTypeDs =  jslet.data.createDataset('settlementTypeDs', settlementTypefldCfg,{keyField  : 'settlementTypeId',codeField : 'settlementTypeCode',nameField : 'settlementTypeName',autoRefreshHostDataset: true});
		
	//送货方式
	var shippingMethodfldCfg = [
          { name: 'shippingMethodId', type: 'N', length: 15, label: '送货方式ID',visible : false},
          { name: 'shippingMethodCode', type: 'S', length: 15, label: '送货方式编码',visible : true},
          { name: 'shippingMethodName',  type: 'S', length: 15, label: '送货方式名称 ',visible : true}
        ];
	DataSet.shippingMethodDs =  jslet.data.createDataset('shippingMethodDs', shippingMethodfldCfg,{keyField  : 'shippingMethodId',codeField : 'shippingMethodCode',nameField : 'shippingMethodName',autoRefreshHostDataset: true});
	  
	//取货方式
	var pickupMethodfldCfg = [
          { name: 'pickupMethodId', type: 'N', length: 15, label: '取货方式ID',visible : false},
          { name: 'pickupMethodCode', type: 'S', length: 15, label: '取货方式编码',visible : true},
          { name: 'pickupMethodName',  type: 'S', length: 15, label: '取货方式名称 ',visible : true}
        ];
	DataSet.pickupMethodDs =  jslet.data.createDataset('pickupMethodDs', pickupMethodfldCfg,{keyField  : 'pickupMethodId',codeField : 'pickupMethodCode',nameField : 'pickupMethodName',autoRefreshHostDataset: true});
	
	// 货物
	var goodsfldCfg = [
          { name: 'goodsId', type: 'N', length: 15, label: '货物ID',visible : false},
          { name: 'goodsCode', type: 'S', length: 15, label: '货物编号',visible : true,displayWidth:10},
          { name: 'goodsName',  type: 'S', length: 15, label: '货物名称 ',visible : true,displayWidth:10},
          { name: 'goodsTypeId',  type: 'N', length: 15, label: '货物类型 ',visible : false}
        ];
	DataSet.goodsDs =  jslet.data.createDataset('goodsDs', goodsfldCfg,{keyField  : 'goodsName',codeField : 'goodsCode',nameField : 'goodsName',autoRefreshHostDataset: true});
	
	// 货物类型
	var goodsTypefldCfg = [
          { name: 'goodsTypeId', type: 'N', length: 15, label: '货物类型ID',visible : false},
          { name: 'goodsTypeCode', type: 'S', length: 30, label: '货物类型编号',visible : true,displayWidth:10},
          { name: 'goodsTypeName',  type: 'S', length: 30, label: '货物类型名称 ',visible : true,displayWidth:10}
        ];
	DataSet.goodsTypeDs =  jslet.data.createDataset('goodsTypeDs', goodsTypefldCfg,{keyField  : 'goodsTypeCode',codeField : 'goodsTypeCode',nameField : 'goodsTypeName',autoRefreshHostDataset: true});
      
	// 班次
	var goodsTypefldCfg = [
	       { name: 'routeId', type: 'N', length: 15, label: '班次id',visible : false},
	       { name: 'routeNo', type: 'S', length: 30, label: '班次编号',visible : true,displayWidth:10},
	       { name: 'routeName',  type: 'S', length: 30, label: '班次名称 ',visible : true,displayWidth:10}
	     ];
	DataSet.routeDs =  jslet.data.createDataset('routeDs', goodsTypefldCfg,{keyField  : 'routeNo',codeField : 'routeNo',nameField : 'routeName',autoRefreshHostDataset: true});
	
	
	// 货物
	Cache.queryData("d_pub_route").done(function(data){
		if(data){
			DataSet.routeDs.dataList(data);
    	}
	});
	
	// 货物
	Cache.queryData("d_pub_goods").done(function(data){
		if(data){
			DataSet.goodsDs.dataList(data);
    	}
	});
	
	// 送货方式
	Cache.queryData("d_pub_pickupmethod").done(function(data){
		if(data){
			DataSet.pickupMethodDs.dataList(data);
    	}
	});
	
	// 送货方式
	Cache.queryData("pub_shippingmethod").done(function(data){
		if(data){
			DataSet.shippingMethodDs.dataList(data);
    	}
	});
	
	// 支付方式
	Cache.queryData("pub_settlementtype").done(function(data){
		if(data){
			DataSet.settlementTypeDs.dataList(data);
    	}
	});
	
	// 支付方式
	Cache.queryData("pub_paymethod").done(function(data){
		if(data){
			DataSet.payMethodDs.dataList(data);
    	}
	});
	
	//目的地
	Cache.queryData("pub_destination").done(function(data){
		if(data){
    		DataSet.destinationDs.dataList(data);
    	}
	});

	//客户缓存
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.customerDs.dataList(data);
		}
	});
	
	
	//运输类型
	Cache.queryData("pub_transporttype").done(function(data){
		DataSet.transportTypeDs.dataList(data);
    });
	
	// 网点搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var reg=/^[0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'branchCode';
        }  else{
        	return 'branchName';
        }
	}
	
	//目的地搜索
	window.doGetDestFilterField = function(lkds, inputValue) {
		var reg=/^[0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'destinationCode';
        }  else{
        	return 'destinationName';
        }
	}
	//用户搜索
	window.doGetUserFilterField = function(lkds, inputValue) {
		var reg=/^[0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'userCode';
        }  else{
        	return 'userName';
        }
	}
	
	//客户搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var reg=/^[0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'customerCode';
        }  else{
        	return 'customerName';
        }
	}
	
	// 货物搜索
	window.doGetGoodsFilterField = function(lkds, inputValue) {
		var reg=/^[0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'goodsCode';
        }  else{
        	return 'goodsName';
        }
	}
	
	// 货物搜索
	window.doGetGoodsTypeFilterField = function(lkds, inputValue) {
		var reg=/^[0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'goodsTypeCode';
        }  else{
        	return 'goodsTypeName';
        }
	}
	
	var presetFldCfg = [
	       { name:'routeNo', type:'S', lenght:30, label:'班次', displayWidth:10,lookupSource: "routeDs",editControl:{"type": "DBSelect"}},
	       { name:'senderBranch', type:'S', label:'寄件网点', displayWidth:10,lookupSource: "innerBranchDs",editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
	       { name:'sendTime', type:'D', label:'寄件时间', displayWidth:12 ,displayFormat:'yyyy-MM-dd hh:mm:ss',defaultValue:new Date()}
		];
	
	DataSet.presetDs = jslet.data.createDataset('presetDs',presetFldCfg);
	
	var dsFldCfg = [
		{ name:'waybillNo', type:'S', label:'运单编号', displayWidth:10,unique:true,required: true, regularExpr:/^[0-9a-zA-Z]{0,30}$/, regularMessage:'运单编号格式不正确'},
		{ name:'routeNo', type:'S', label:'班次', displayWidth:10,lookupSource: "routeDs",editControl:{"type": "DBSelect"}},
		{ name:'receiverDestination', type:'S', label:'目的地', displayWidth:10,required: true,lookup:{ dataset: "destinationDs",returnFieldMap:{ "receiverBranch":"branchCode"}},editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetDestFilterField"}},
		{ name: 'apDeliveryFee',  type: 'N', length: 10, label: '派件费', displayWidth: 6, scale:2, aggraded: true ,visible:false},
		{ name:'receiverBranch', type:'S', label:'目的网点', displayWidth:10,required: true,lookupSource: "branchDs",editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
		{ name:'totalWeight', type:'N', label:'重量',lenght:11, displayWidth:10,defaultValue: 1,required: true},
		{ name:'calWeight', type:'N', label:'计费重量',lenght:11, displayWidth:10},
		{ name:'totalQuantity', type:'N', label:'件数',lenght:11, displayWidth:10,defaultValue: 1,required: true},
		{ name:'collectAmount', type:'N', label:'到付金额', displayWidth:10},
		{ name: 'arCollectFee',  type: 'N', length: 10, label: '到付款手续费', displayWidth: 8, scale:2, aggraded: true ,visible:false},
		{ name:'goodsPayment', type:'N', label:'代收货款', displayWidth:10},
		{ name: 'arGoodsPaymentFee',  type: 'N', length: 10, label: '货款手续费', displayWidth: 8, scale:2, aggraded: true ,visible:false},
		{ name:'subBackBillNo', type:'S', length:5000, label:'子单号', displayWidth:10},
		{ name:'pickupUserCode', type:'S', label:'取件人', displayWidth:10,lookupSource: "userDs",editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetUserFilterField"}},
		{ name:'totalFreight', type:'N', label:'运费', displayWidth:10},
		// 寄件人信息
		{ name:'senderCustomerId', type:'N', label:'寄件客户ID', displayWidth:10,visible : false},
		{ name:'senderCustomer', type:'S', label:'寄件客户名称', displayWidth:10,
				lookup:{ dataset: "customerDs",
				returnFieldMap:{ "senderCustomerId":"customerId","sender":"contactor","senderTel":"tel","pickupAddress":"address"}},
				editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
		{ name:'sender', type:'S', label:'寄件联系人', displayWidth:10},
		{ name:'senderTel', type:'S', label:'寄件联系人电话', displayWidth:10},
		{ name:'pickupAddress', type:'S', label:'取件地址', displayWidth:10},
		// 收件人信息
		{ name:'receiverCustomerId', type:'N', label:'收件客户ID', displayWidth:10,visible : false},
		{ name:'receiverCustomer', type:'S', label:'收件客户名称', displayWidth:10,
			lookup:{ dataset: "customerDs",
			returnFieldMap:{ "receiverCustomerId":"customerId","receiver":"contactor","receiverTel":"tel","receiverAddress":"address"}},
			editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
		{ name:'receiver', type:'S', label:'收件联系人', displayWidth:10},
		{ name:'receiverTel', type:'S', label:'收件联系人电话',displayWidth:10},
		{ name:'receiverAddress', type:'S', label:'收件地址', displayWidth:10},
		// 货物名称可输可选
        { name: 'goodsId', type: 'S', length: 50, lookupSource: "goodsDs", editControl: "DBSelect",label: '货物名称', visible:false,lookupParam: {"returnFieldMap":{"goodsName":"goodsName"}}},
 	   	{ name: 'goodsName', type: 'S', length: 50,label: '货物名称', displayWidth: 12, editControl: {"type": "DBAutoComplete","lookupField": "goodsId","onGetFilterField":"doGetGoodsFilterField"}},
		{ name:'goodsType', type:'S', label:'货物类型', displayWidth:10,lookupSource: "goodsTypeDs",editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetGoodsTypeFilterField"}},
		{ name:'transportTypeId', type:'N', label:'运输类型',required: true, displayWidth:10,lookupSource: "transportTypeDs",editControl:{"type": "DBSelect"}},
		{ name:'shippingMethodId', type:'N', label:'送货方式',required: true, displayWidth:10,lookupSource: "shippingMethodDs",editControl:{"type": "DBSelect"}},
		{ name:'pickupMethodId', type:'N', label:'取货方式',required: true, displayWidth:10,lookupSource: "pickupMethodDs",editControl:{"type": "DBSelect"}},
		{ name:'freightPaymethod', type:'S', label:'运费付款方式',required: true, displayWidth:10,lookupSource: "settlementTypeDs",editControl:{"type": "DBSelect"}},
		{ name:'prepaidPayMethod', type:'N', label:'运费支付方式',required: true, displayWidth:10,lookupSource: "payMethodDs",editControl:{"type": "DBSelect"}},
		{ name:'goodsPaymethod', type:'S', label:'代收货款支付方式',required: true, displayWidth:10,lookupSource: "payMethodDs",editControl:{"type": "DBSelect"}},
		{ name:'remark', type:'S', label:'备注', displayWidth:10},
		{ name:'insureMoney', type:'N', label:'保价金额', displayWidth:10},
		{ name:'premium', type:'N', label:'保费', displayWidth:10},
		{ name:'senderBranch', type:'S', label:'寄件网点', displayWidth:10,lookupSource: "innerBranchDs",editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
		{ name: 'arTransferFee',  type: 'N', length: 10, label: '中转费', displayWidth: 6, scale:2, aggraded: true ,visible:false},
		{ name:'createTime', type:'D', label:'录入时间', displayWidth:12 ,displayFormat:'yyyy-MM-dd hh:mm:ss',readOnly:true},
		{ name:'sendTime', type:'D', label:'寄件时间', displayWidth:12 ,displayFormat:'yyyy-MM-dd hh:mm:ss'},
		{ name:'creatorCode', type:'S', label:'录入人', displayWidth:10,lookupSource: "userDs",editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetUserFilterField"}},
		{ name:'createBranch', type:'S', label:'创建网点', displayWidth:10,lookupSource: "innerBranchDs",editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}}
	];
	DataSet.waybillDs = jslet.data.createDataset('waybillDs',dsFldCfg);
	DataSet.waybillDs.recordClass(' com.chenlai.cloud.dms.waybill.entity.Waybill');
	DataSet.waybillDs.submitUrl('/cl-restapi/waybill/savelist.do');
	
	//表格配置
	waybillTblCfg = {type:'DBTable',dataset:'waybillDs',hasSelectCol:true,readOnly:false,rowHeight:26, hasSeqCol: true,hasSelectCol:true, onlySpecifiedCol: false};
	
	// 面单属性设置数据集
	var SetFldCfg =[{ name: 'configId', type: 'N', length: 30, displayWidth: 10,label: '项目设置id',visible:false},
	                { name: 'navigateId', type: 'N', length: 30, displayWidth: 10,label: '项目id',visible:false},
	                { name: 'fieldName', type: 'S', length: 30, displayWidth: 10,label: '项目名称'},
	                { name: 'trackable', type: 'B', length: 30, displayWidth: 10,label: '可跟踪属性',trueValue:1,falseValue:0,visible:false},
	                { name: 'navigational', type: 'B', length: 30, displayWidth: 10,label: '可导航属性',trueValue:1,falseValue:0}
	];
	DataSet.doSetDs = jslet.data.createDataset('doSetDs', SetFldCfg);
	
	module.exports = DataSet;
});