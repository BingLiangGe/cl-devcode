/**
 * Title: 单据设置
 * Author: wolf.lang
 * Date: 2015-07-08
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		Synchronizer = require("common").synchronizer,	
		Cache = require("bizcommon").bizcache,//引入缓存包
		DataSet = require("./billsset-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	var dsFields = DataSet.dsFields,
		dsModule = DataSet.dsModule,
		dsCriteria = DataSet.dsCriteria;
	
    // 加载同步器
    var synchronizer = new Synchronizer(9);
    
	synchronizer.done(function(){
		dsModule.queryUrl("/cl-restapi/billsset/query.do");
		dsModule.query(dsCriteria.getRecord());
	});
	
	var tenantDs = DataSet.tenantDs;
	tenantDs.recordClass('com.chenlai.cloud.paas.tenant.entity.Tenant');
	tenantDs.queryUrl("/cl-restapi/tenant/query.do");
	tenantDs.query().done(function(){
		if(user.tenantId != 0){	//非辰来管理员，不能看到其他租户的信息
			dsCriteria.readOnly(true);
		}
		dsCriteria.setFieldValue("tenantId", user.tenantId);
		synchronizer.endTask();
	});
	
	// 收货方式下拉框数据集
	var pickupmethodFldCfg =[
       { name: 'pickupMethodId', type: 'S', displayWidth: 10, length: 30,visible:false},
       { name: 'pickupMethodCode', type: 'S', displayWidth: 10, length: 30,visible:false},
       { name: 'pickupMethodName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsPickupmethod = jslet.data.createDataset('dsPickupmethod', pickupmethodFldCfg, 
			{keyField: 'pickupMethodId', codeField: 'pickupMethodCode', nameField: 'pickupMethodName', autoRefreshHostDataset:true});
	//去缓存中查询网点数据
	Cache.queryData("pub_pickupmethod").done(function(data){
		if(data){
			DataSet.dsPickupmethod.dataList(data);
			synchronizer.endTask();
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
			synchronizer.endTask();
		}
	});
	
	//结算类型下拉框数据集
	var settlementTypeFldCfg =[
         { name: 'settlementTypeId', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'settlementTypeCode', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'settlementTypeName', type: 'S', displayWidth: 10, length: 30}];
  	DataSet.dsSettlementType = jslet.data.createDataset('dsSettlementType', settlementTypeFldCfg, 
  			{keyField: 'settlementTypeId', codeField: 'settlementTypeCode', nameField: 'settlementTypeName', autoRefreshHostDataset:true});
  	//去缓存中查询网点数据
  	Cache.queryData("pub_settlementtype").done(function(data){
  		if(data){
  			DataSet.dsSettlementType.dataList(data);
  			synchronizer.endTask();
  		}
  	});
  	
	//送货方式下拉框数据集
	var shippingMethodFldCfg =[
         { name: 'shippingMethodId', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'shippingMethodCode', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'shippingMethodName', type: 'S', displayWidth: 10, length: 30}];
  	DataSet.dsShippingMethod = jslet.data.createDataset('dsShippingMethod', shippingMethodFldCfg, 
  			{keyField: 'shippingMethodId', codeField: 'shippingMethodCode', nameField: 'shippingMethodName', autoRefreshHostDataset:true});
  	//去缓存中查询网点数据
  	Cache.queryData("pub_shippingmethod").done(function(data){
  		if(data){
  			DataSet.dsShippingMethod.dataList(data);
  			synchronizer.endTask();
  		}
  	});
  	
	//运输类型下拉框数据集
	var transportTypeFldCfg =[
         { name: 'transportTypeId', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'transportTypeCode', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'transportTypeName', type: 'S', displayWidth: 10, length: 30}];
  	DataSet.dsTransportType = jslet.data.createDataset('dsTransportType', transportTypeFldCfg, 
  			{keyField: 'transportTypeId', codeField: 'transportTypeCode', nameField: 'transportTypeName', autoRefreshHostDataset:true});
  	//去缓存中查询网点数据
  	Cache.queryData("pub_transporttype").done(function(data){
  		if(data){
  			DataSet.dsTransportType.dataList(data);
  			synchronizer.endTask();
  		}
  	});
  	
	//计费方式下拉框数据集
	var calFeeModeFldCfg =[
         { name: 'weighingMethodId', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'weighingMethodCode', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'weighingMethodName', type: 'S', displayWidth: 10, length: 30}];
  	DataSet.dsCalFeeMode = jslet.data.createDataset('dsCalFeeMode', calFeeModeFldCfg, 
  			{keyField: 'weighingMethodId', codeField: 'weighingMethodCode', nameField: 'weighingMethodName', autoRefreshHostDataset:true});
  	//去缓存中查询网点数据
  	Cache.queryData("pub_weighingmethod").done(function(data){
  		if(data){
  			DataSet.dsCalFeeMode.dataList(data);
  			synchronizer.endTask();
  		}
  	});
  
  //货物类型下拉框数据集
	var goodsTypeFldCfg =[
         { name: 'goodsTypeId', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'goodsTypeCode', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'goodsTypeName', type: 'S', displayWidth: 10, length: 30}];
  	DataSet.dsGoodsType = jslet.data.createDataset('dsGoodsType', goodsTypeFldCfg, 
  			{keyField: 'goodsTypeId', codeField: 'goodsTypeCode', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
  	//去缓存中查询网点数据
  	Cache.queryData("pub_goodstype").done(function(data){
  		if(data){
  			DataSet.dsGoodsType.dataList(data);
  			synchronizer.endTask();
  		}
  	});
	
  	//包装类型下拉框数据集
	var packageTypeFldCfg =[
         { name: 'packageTypeId', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'packageTypeCode', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'packageTypeName', type: 'S', displayWidth: 10, length: 30}];
  	DataSet.dsPackageType = jslet.data.createDataset('dsPackageType', packageTypeFldCfg, 
  			{keyField: 'packageTypeId', codeField: 'packageTypeCode', nameField: 'packageTypeName', autoRefreshHostDataset:true});
  	//去缓存中查询网点数据
  	Cache.queryData("pub_packagetype").done(function(data){
  		if(data){
  			DataSet.dsPackageType.dataList(data);
  			synchronizer.endTask();
  		}
  	});
	
  	dsModule.submitUrl("/cl-restapi/billsset/save.do");
	/**
	 * 事件组
	 */
	var events = {
		doSave : function(){
			dsModule.submit({"tenantId":dsCriteria.getFieldValue("tenantId")}).done(function(data){
			    if(!data) { 
			        return;
			    }
			    $('body').showLoading();
			    // 刷新缓存
			    Cache.deleteDB('cl-tms-cache-' + user.tenantId, function(result) {
		    	//刷新网点缓存
			    	Cache.refresh(true, false, function(){
			    		$('body').hideLoading();
			    		Clui.show("保存成功","success");
			    	});
					
			    	
				
				});
			});
		},
		doQuery : function(){
			dsModule.query(dsCriteria.getRecord());	
		}
	};
	
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.doSave, actionCode: 'billsset_edit'},
		{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: 'billsset_query'}
	];
	BizCommonUtils.createAction('billsset_menu', actions);
	
	dsCriteria.onFieldChange(function(fldName,fldValue){
		if(fldName == 'tenantId'){
			Utils.ajax({
				url:"/cl-restapi/billsset/queryfields.do",
				data:{"tenantId":dsCriteria.getFieldValue("tenantId")},
				success:function(data){
					DataSet.dsPickupmethod.dataList(data.pub_pickupmethod);
					DataSet.dsPrepaidPayMethod.dataList(data.pub_paymethod);
					DataSet.dsSettlementType.dataList(data.pub_settlementtype);
					DataSet.dsShippingMethod.dataList(data.pub_shippingmethod);
					DataSet.dsTransportType.dataList(data.pub_transporttype);
					DataSet.dsCalFeeMode.dataList(data.pub_weighingmethod);
					DataSet.dsGoodsType.dataList(data.pub_goodstype);
					DataSet.dsPackageType.dataList(data.pub_packagetype);
					
					dsModule.query(dsCriteria.getRecord());
				}	
			});
		}
	});
	
	// 客户按编码及名称搜索
	window.doTenantField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'tenantId';
		else return 'tenantName';
	};
	
	Utils.autoPageSize(60);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});