define(function(require,exports,module){
	
	var jslet = require("jslet-ui"),
	Cache=require("bizcommon").bizcache,
	Synchronizer = require("common").synchronizer,
	DataSet = {};
	
	DataSet.synchronizer = new Synchronizer(3);
	
	// 数据类型下拉框数据集 10-已入库，20-运输中，30-短驳中，40-配送中，50-已签收
	DataSet.dsState = jslet.data.createEnumDataset('state','10:已入库,20:运输中,30:短驳中,40:配送中,50:已签收');
	
	//接收网点/目的网点/寄件网点
	var branchCodeFldCfg = [
        { name: 'branchCode', type: 'S', length: 12, label: '网点编号',visible : true},
        { name: 'branchName', type: 'S', length: 10, label: '网点名称',visible : true}
	];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', branchCodeFldCfg, {keyField: 'branchCode',codeField: 'branchCode', nameField: 'branchName',autoRefreshHostDataset: true});
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
			DataSet.synchronizer.endTask();
		}
	});
	
	var staffCfg =[
         { name: 'staffId', type: 'S', displayWidth: 10, length: 30, visible:false},
         { name: 'staffCode', type: 'S', displayWidth: 10, length: 30},
         { name: 'staffName', type: 'S', displayWidth: 10, length: 30},
         { name: 'branchCode', type: 'S', displayWidth: 10, length: 30,visible:false},
    ];
  	DataSet.staffDs = jslet.data.createDataset('staffDs', staffCfg, {keyField: 'staffId', codeField: 'staffCode', nameField: 'staffName', autoRefreshHostDataset:true});
  	Cache.queryData("pub_staff").done(function(data){
  		if(data){
  			DataSet.staffDs.dataList(data);
  			DataSet.synchronizer.endTask();
  		}
  	});
	  	
  	
  	var userCfg =[
        { name: 'userId', type: 'S', displayWidth: 10, length: 30, visible:false},
        { name: 'userName', type: 'S', displayWidth: 10, length: 30},
        { name: 'userCode', type: 'S', displayWidth: 10, length: 30,visible:false},
        { name: 'tel', type: 'S', displayWidth: 10, length: 30,visible:false},
        { name: 'branchCode', type: 'S', displayWidth: 10, length: 30,visible:false},
    ];
 	DataSet.userDs = jslet.data.createDataset('userDs', userCfg, {keyField: 'userId', codeField: 'userId', nameField: 'userName', autoRefreshHostDataset:true});
 	Cache.queryData("pub_user").done(function(data){
 		if(data){
 			DataSet.userDs.dataList(data);
 			DataSet.synchronizer.endTask();
 		}
 	});
	  	
	//运输类型
	var transportTypeIdFldCfg = [
	     {name : 'transportTypeName',type : 'S',length : 25,label : '运输类型名称'}, 
	     {name : 'transportTypeId',type : 'N',length : 25,label : '运输类型ID'}
	];
	DataSet.dsTransportTypeId = new jslet.data.createDataset('dsTransportTypeId', transportTypeIdFldCfg,{keyField: 'transportTypeId',codeField: 'transportTypeId', nameField: 'transportTypeName', autoRefreshHostDataset: true});
	Cache.queryData('pub_transporttype').done(function(data){
		if(data){
			DataSet.dsTransportTypeId.dataList(data);
		}
	});
	
	//送货方式
	var shippingMethodIdFldCfg = [
	     {name : 'shippingMethodName',type : 'S',length : 25,label : '送货方式名称'}, 
	     {name : 'shippingMethodId',type : 'N',length : 25,label : '送货方式ID'}
	];
	DataSet.dsShippingMethodId = new jslet.data.createDataset('dsShippingMethodId', shippingMethodIdFldCfg,{keyField: 'shippingMethodId',codeField: 'shippingMethodId', nameField: 'shippingMethodName', autoRefreshHostDataset: true});
	Cache.queryData('pub_shippingmethod').done(function(data){
		if(data){
			DataSet.dsShippingMethodId.dataList(data);
		}
	});
	
	//收货方式
	var pickupMethodIdFldCfg = [
        {name : 'pickupMethodName',type : 'S',length : 25,label : '收货方式名称'}, 
        {name : 'pickupMethodId',type : 'N',length : 25,label : '收货方式ID'}
	];
	DataSet.dsPickupMethodId = new jslet.data.createDataset('dsPickupMethodId', pickupMethodIdFldCfg, {keyField: 'pickupMethodId',codeField: 'pickupMethodId', nameField: 'pickupMethodName', autoRefreshHostDataset: true});
	Cache.queryData('pub_pickupmethod').done(function(data){
		if(data){
			DataSet.dsPickupMethodId.dataList(data);
		}
	});
	
	//计算方式
	var calfeeModeFldCfg =[
       { name: 'weighingMethodName', type: 'S', length: 30},
       { name: 'weighingMethodId', type: 'N', length: 30}
    ];
	DataSet.dsCalfeeMode = jslet.data.createDataset('dsCalfeeMode', calfeeModeFldCfg, {keyField: 'weighingMethodId', codeField: 'weighingMethodName', nameField: 'weighingMethodName', autoRefreshHostDataset:true});
	Cache.queryData('pub_weighingmethod').done(function(data){
		if(data){
			DataSet.dsCalfeeMode.dataList(data);
		}
	});
	
	//包装
	var packageTypeIdFldCfg =[
          { name: 'packageTypeName', type: 'S', length: 30},
          { name: 'packageTypeId', type: 'N', length: 30}
    ];
	DataSet.dsPackageTypeId = jslet.data.createDataset('dsPackageTypeId', packageTypeIdFldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeName', nameField: 'packageTypeName', autoRefreshHostDataset:true});
	Cache.queryData('pub_packagetype').done(function(data){
		if(data){
			DataSet.dsPackageTypeId.dataList(data);
		}
	});
	
	//货物类型
	var goodsTypeIdFldCfg =[
        { name: 'goodsTypeName', type: 'S', length: 30},
        { name: 'goodsTypeId', type: 'N', length: 30}
    ];
	DataSet.dsGoodsTypeId = jslet.data.createDataset('dsGoodsTypeId', goodsTypeIdFldCfg, {keyField: 'goodsTypeId', codeField: 'goodsTypeName', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
	Cache.queryData('pub_goodstype').done(function(data){
		if(data){
			DataSet.dsGoodsTypeId.dataList(data);
		}
	});
	
	//投诉类型
	var complaintTypeCfg =[
        { name: 'typeName', type: 'S', length: 30},
        { name: 'typeId', type: 'N', length: 30}
    ];
	DataSet.complaintTypeDs = jslet.data.createDataset('complaintTypeDs', complaintTypeCfg, {keyField: 'typeId', codeField: 'typeName', nameField: 'typeName', autoRefreshHostDataset:true});
	Cache.queryData('pub_complainttype').done(function(data){
		if(data){
			DataSet.complaintTypeDs.dataList(data);
		}
	});
	
	var fldCfg = [
	    {name: 'complaintNo', type: 'S', length: 30, label: '流水号', readOnly:true},
  		{name: 'complaintBranch', type: 'S', length: 30, label: '投诉网点', displayWidth: 12, lookup: {dataset: "dsBranch"}, readOnly:true},
  		{name: 'complainter', type: 'N', length: 10, label: '投诉人', displayWidth: 12, lookup: {dataset: "userDs"}, readOnly:true},
  		{name: 'contactsPhone',   type: 'S', length: 60, label: '联系电话', displayWidth: 12, required:true},
  		{name: 'waybillNo',   type: 'S', length: 30, label: '投诉单号', displayWidth: 15, required:true},
  		{name: 'complaintType',   type: 'N', length: 10, label: '投诉类型', displayWidth: 10, required:true, lookup:{dataset: 'complaintTypeDs'}},
  		{name: 'complaintedBranch',   type: 'S', length: 30, label: '被投诉网点', displayWidth: 10, required:true, lookup:{dataset: 'dsBranch'}},
  		
  		{name: 'complainted',type : 'S',length : 60,label : '被投诉人', lookup: {dataset: "staffDs",returnFieldMap:{complaintedPeople: 'staffName'}}},
  		{name: 'complaintedPeople',   type: 'S', length: 200, label: '被投诉人', displayWidth: 10},
  		
  		{name: 'claimAmount', type: 'N', length: 10, label: '索赔金额', scale:2, displayWidth: 15},
  		{name: 'complaintContent',   type: 'S', length: 500, label: '投诉内容', displayWidth: 15, required:true},
  	];
	
	DataSet.complaintDs = jslet.data.createDataset('complaintDs', fldCfg);
	
	
	// 运单货物数据集
	var wayBillGoodsFldCfg =[
         { name: 'billDetailId', type: 'N', displayWidth: 15, length: 11, label: '货物ID', visible : false},
         { name: 'goodsName', type: 'S', displayWidth: 8, length: 60, label: '货物名称', readOnly:true},
         { name: 'quantity', type: 'N', displayWidth: 6, length: 10, label: '件数',readOnly:true, aggraded: true, scale:2},
         { name: 'weight', type: 'N', displayWidth: 6, length: 10, label: '重量(Kg)',readOnly:true, aggraded: true, scale:2},
         { name: 'length', type: 'N', displayWidth: 6, length: 10, label: '长(M)',readOnly:true, aggraded: true, scale:2},
         { name: 'width', type: 'N', displayWidth: 6, length: 10, label: '宽(M)',readOnly:true, aggraded: true, scale:2},
         { name: 'height', type: 'N', displayWidth: 6, length: 10, label: '高(M)',readOnly:true, aggraded: true, scale:2},
         { name: 'volume', type: 'N', displayWidth: 6, length: 10, label: '体积(M3)',readOnly:true, aggraded: true, scale:2},
         { name: 'calFeeMode', type: 'N', displayWidth: 6, length: 11, label: '计费方式',readOnly:true,lookup: {dataset: 'dsCalfeeMode'}},
         { name: 'goodsValue', type: 'N', displayWidth: 6, length: 10, label: '货物价值',readOnly:true, aggraded: true, scale:2},
         { name: 'packageTypeId', type: 'N', displayWidth: 8, length: 11, label: '包装',readOnly:true,lookup: {dataset: 'dsPackageTypeId'}},
         { name: 'goodsTypeId', type: 'N', displayWidth: 8, length: 11, label: '货物类型',readOnly:true,lookup: {dataset:"dsGoodsTypeId"}}
	];
	DataSet.dsWayBillGoods = jslet.data.createDataset('dsWayBillGoods', wayBillGoodsFldCfg, {keyField: 'billdetailid', codeField: 'billdetailid', nameField: 'goodsname', autoRefreshHostDataset:true});
	
	// 运单数据集
	var wayBillFldCfg = [
        { name: 'waybillNo', type: 'S', length: 30, displayWidth: 10, label: '运单号',readOnly:true},
	   	{ name: 'senderBranch', type: 'S', length: 50,label: '寄件网点',lookup: {dataset:"dsBranch"}, editControl:'DBText',displayWidth: 10,readOnly:true},
	   	{ name: 'receiverBranch', type: 'S', length: 50,label: '目的网点', lookup: {dataset:"dsBranch"}, editControl:'DBText', displayWidth: 10,readOnly:true},
	   	{ name: 'orderNo', type: 'S', length: 500, label: '关联订单', displayWidth: 10,readOnly:true,visible : false},
        { name: 'senderCustomer', type: 'S', length: 60, displayWidth: 10, label: '客户名称',readOnly:true},
        { name: 'sender', type: 'S', length: 30, displayWidth: 10, label: '联系人',readOnly:true},
        { name: 'senderTel', type: 'S', length: 13, displayWidth: 10, label: '电话',readOnly:true},
        { name: 'pickupAddress', type: 'S', length: 200, displayWidth: 10, label: '取件地址',readOnly:true},
        { name: 'receiverCustomer', type: 'S', length: 60, displayWidth: 10, label: '客户名称',readOnly:true},
        { name: 'receiver', type: 'S', length: 30, displayWidth: 10, label: '联系人',readOnly:true},
        { name: 'receiverTel', type: 'S', length: 13, displayWidth: 10, label: '电话',readOnly:true},
        { name: 'receiverAddress', type: 'S', length: 200, displayWidth: 10, label: '送达地址',readOnly:true},
	   	{ name: 'transportTypeId', type: 'N', length: 11, label: '运输类型', lookup: {dataset:"dsTransportTypeId"}, editControl:'DBText',displayWidth: 6,readOnly:true},
	   	{ name: 'shippingMethodId', type: 'N', length: 11, label: '送货方式', lookup: {dataset:"dsShippingMethodId"}, editControl:'DBText',displayWidth: 6,readOnly:true},
	   	{ name: 'pickupMethodId', type: 'N', length: 11, label: '收货方式',lookup: {dataset:"dsPickupMethodId"}, editControl:'DBText', displayWidth: 6,readOnly:true},
	   	{ name: 'goodsPayment', type: 'N', length: 11, label: '代收货款', displayWidth: 6,readOnly:true},
	   	{ name: 'releaseCondition', type: 'S', length: 200, label: '放款条件', displayWidth: 12,readOnly:true},
        { name: 'waybillGoods', type: 'V', label: '货物信息列表', subDataset:DataSet.dsWayBillGoods,readOnly:true},
	   	{ name: 'state', type: 'N', length: 4,label: '运单状态',lookup: {dataset:"state"},displayWidth: 6,readOnly:true,visible : false}
	];
	DataSet.dsWayBill = jslet.data.createDataset('dsWayBill', wayBillFldCfg, {keyField: 'waybillNo', codeField: 'waybillNo', nameField: 'waybillNo', autoRefreshHostDataset:true});
	
	module.exports = DataSet;
});