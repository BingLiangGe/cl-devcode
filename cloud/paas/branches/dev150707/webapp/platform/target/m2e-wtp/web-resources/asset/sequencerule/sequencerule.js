
define(function(require,exports,module){
	
	var $ = require("$");
	var Clui = require("clui");
	var DataSet = require("./sequencerule-ds");
	var Utils 	= require("common").utils;
	
	var BizUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	// 租户查询条件集
	var dsCriteria = DataSet.dsCriteria;
	dsCriteria.insertRecord();
	
	// 加载所有的租户信息
	var tenantDs = DataSet.tenantDs;
	tenantDs.recordClass('com.chenlai.cloud.paas.tenant.entity.Tenant');
	tenantDs.queryUrl("/cl-restapi/tenant/query.do");
	tenantDs.query().done(function() {
		if(tenantDs.dataList() != null && tenantDs.dataList().length > 0){
			// 默认为第一个租户
			var tenantId = tenantDs.dataList()[0].tenantId;
			dsCriteria.setFieldValue('tenant', tenantId);

		}
	});
	//加载所有的产品信息
	var productDs = DataSet.productDs;
	productDs.recordClass('com.chenlai.cloud.paas.product.entity.Product');
	productDs.queryUrl("/cl-restapi/product/query.do");
	productDs.query().done(function() {
		if(productDs.dataList() != null && productDs.dataList().length > 0){
			// 默认为第一个产品
			var productCode = productDs.dataList()[0].productCode;
			dsCriteria.setFieldValue('productCode', productCode);
		}
	});
	
	// 单号规则数据集
	var dsSeqRule = DataSet.dsSeqRule;
	dsSeqRule.recordClass('com.chenlai.cloud.paas.sequencerule.entity.SequenceRuleItem');
	dsSeqRule.submitUrl("/cl-restapi/sequencerule/save.do");
	dsSeqRule.queryUrl("/cl-restapi/sequencerule/findall.do");
	
	$('.fieldType').hide();

	var boDs = DataSet.boDs;
	
	var bizobjectmetaDs = DataSet.bizobjectmetaDs;
	bizobjectmetaDs.recordClass('com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta');
	bizobjectmetaDs.queryUrl("/cl-restapi/bizobjectmeta/query.do");
	
	var bizFieldMetaDs = DataSet.bizFieldMetaDs;
	bizFieldMetaDs.recordClass('com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta');
	bizFieldMetaDs.queryUrl("/cl-restapi/bizfieldmeta/query.do");
	
	// 添加事件规则，由boCode过滤fieldCode
    var rule = {
    	condition: '[boCode]',
    	rules: [{field: "fieldCode", lookup: {fixedFilter: "[boCode] == '${boCode}'"}}]
    };
    
    var rule1 = {
    	condition: '![boCode]',
		rules:[
			{field: "fieldCode",lookup: {fixedFilter: "1"}}
		]
	};
    boDs.contextRules([rule,rule1]);
    boDs.enableContextRule();
    
    
    dsSeqRule.readOnly(true);
	boDs.readOnly(true);
	
    // 选择boCode带出boName，选择fieldCode，带出fieldName
	var skipChange = false;
	boDs.onFieldChange(function(fieldName, fieldValue){
		
   	   	if(!skipChange && fieldName == "boCode") {
   	   		var boName = bizobjectmetaDs.lookup('boCode', fieldValue, 'boName');
	   	   	skipChange = true;
			try{
				boDs.setFieldValue('boName',boName);
				if(dsSeqRule.dataList() != null && dsSeqRule.dataList().length > 0){
					dsSeqRule.setFieldValue('boCode',fieldValue);
					dsSeqRule.setFieldValue('boName',boName);
				}
			}finally{
				skipChange = false;
			}
   	   	}
   	   	
   	   	if(!skipChange && fieldName == "fieldCode") {
	   		var fieldName = bizFieldMetaDs.lookup('fieldCode', fieldValue, 'fieldName');
	   	   	skipChange = true;
			try{
				boDs.setFieldValue('fieldName',fieldName);
				if(dsSeqRule.dataList() != null && dsSeqRule.dataList().length > 0){
					dsSeqRule.setFieldValue('fieldCode',fieldValue);
					dsSeqRule.setFieldValue('fieldName',fieldName);
				}
			}finally{
				skipChange = false;
			}
	   	}
    });
	
	// 选择租户清空表格数据
	dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(fieldName == "tenant") {
   		   if(null != dsCriteria.getFieldValue('productCode')){
	   		   dsSeqRule.dataList(null);
	   		   boDs.dataList(null);
	   		   // 根据选择的租户加载不同业务数据
	   		   objMetaQuery(fieldValue, dsCriteria.getFieldValue('productCode'));
	   		   fieldMetaQuery(fieldValue, dsCriteria.getFieldValue('productCode'));
   		   }
   	   }else if(fieldName == "productCode") {
   		  if(null != dsCriteria.getFieldValue('tenant')){
   			   dsSeqRule.dataList(null);
   			   boDs.dataList(null);
   			   // 根据选择的租户加载不同业务数据
   			   objMetaQuery(dsCriteria.getFieldValue('tenant'), fieldValue);
   			   fieldMetaQuery(dsCriteria.getFieldValue('tenant'), fieldValue);
   		  }
   	   }
    });
	
	dsSeqRule.onFieldChange(function(fieldName, fieldValue){
		
   	   if(fieldName == 'ruleItem') {
   		   if(fieldValue == 'F'){
   			   $('.fieldType').show();
   		   }else{
   			   $('.fieldType').hide();
   		   }
   	   }
   	   
   	   if(!skipChange && fieldName == 'ruleDateFormat') {
	   		try {
	   			var ruleDateFormat = dsSeqRule.getFieldValue('ruleDateFormat');
	   			skipChange = true;
	   			if (ruleDateFormat == null || ruleDateFormat == undefined || ruleDateFormat == '') {
					dsSeqRule.setFieldValue("ruleFieldType",0);
				} else {
					dsSeqRule.setFieldValue("ruleFieldType",1);
				}
			} finally {
				skipChange = false;
			}
   	   }
    });
	
	function objMetaQuery(tennatid, productCode){
		bizobjectmetaDs.query({tenantid:parseInt(tennatid), productCode:productCode});
	}
	
	function fieldMetaQuery(tennatid, productCode){
		 bizFieldMetaDs.query({tenantid:parseInt(tennatid), productCode:productCode}).done(function(){
	   		var datas = bizFieldMetaDs.dataList();
	   		for(var i=0;i<datas.length;i++){
	   			datas[i].fieldCode = datas[i].fieldCode.toLowerCase();
	   		}
	   		bizFieldMetaDs.dataList(datas);
		});
	}
	
	// 表格行选中事件
	var funcAfterRowSelect = jslet.debounce(doRowAfterSelect, 500);

	dsSeqRule.datasetListener(function(eventType, dataset) {
		if (eventType == jslet.data.DatasetEvent.AFTERSCROLL) {
			funcAfterRowSelect.call();
		}
	});
	
	function doRowAfterSelect() {
		var boCode = dsSeqRule.getFieldValue('boCode');
		var fieldCode = dsSeqRule.getFieldValue('fieldCode');
		var ruleItemId = dsSeqRule.getFieldValue('ruleItemId');
		var boName = dsSeqRule.getFieldValue('boName');
		var fieldName = dsSeqRule.getFieldValue('fieldName');
		
		boDs.setFieldValue('boCode',boCode);
		boDs.setFieldValue('fieldCode',fieldCode);
		boDs.setFieldValue('boName',boName);
		boDs.setFieldValue('fieldName',fieldName);
		
		if(ruleItemId != null && ruleItemId > 0) {
			dsSeqRule.readOnly(true);
			boDs.readOnly(true);
		}
	}
	
	var event = {
			
		saveRecord: function() {
			
			var tenantId = dsCriteria.getFieldValue('tenant');
			if(tenantId === null || tenantId === ''){
				Clui.show('请选择租户!');
				return;
			}
			var productCode = dsCriteria.getFieldValue('productCode');
			if(productCode === null || productCode === ''){
				Clui.show('请选择产品!');
				return;
			}
			boDs.setFieldValue('tenantId',tenantId);
			boDs.setFieldValue('productCode',productCode);
		
			dsSeqRule.submit(boDs.getRecord()).done(function(model){
				if(!model) { 
			        return;
			    }
				Clui.show(model.extraInfo.success);
				event.query();
			});
		},
		
		query: function(){
			
//			Utils.checkRuleNo(0,'st_delivery','deliveryno','120456').done(function(result){
//				console.log('result = '+result)
//			}).fail(function(){
//				
//			});
			
			if(dsCriteria.confirm()){
				var tenant = dsCriteria.getFieldValue('tenant');
				var productCode = dsCriteria.getFieldValue('productCode');
				dsSeqRule.query({tenant:tenant, productCode:productCode}).done(function(model){
					if(dsSeqRule.dataList() == null || dsSeqRule.dataList()==0){
						dsSeqRule.readOnly(true);
						boDs.readOnly(true);
					}
				});
			}
		},
		
		appendRecord: function(){
			dsSeqRule.appendRecord();
			dsSeqRule.readOnly(false);
			boDs.readOnly(false);
			
			// 自动定位到输入框
			boDs.focusEditControl('boCode');
		},
		
		deleteRecord: function(){
			dsSeqRule.deleteRecord();
		}
	}
	//点击事件
	var actions =  [
		{selector: '#btnInsert', evt:'click', func:event.appendRecord, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:event.deleteRecord, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:event.saveRecord, actionCode: 'edit'},
		{selector: '#btnQuery', evt:'click', func:event.query, actionCode: 'query'}
	];
	BizUtils.createAction('bo_sequence', actions);
 	
	
	window.filterBoCode = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= 'a' && c <= 'z') return 'boCode';
		else return 'boName';
	};	
	
	Utils.autoPageSize(160);
	
 	jslet.ui.install(null,function() {
		parent.globalModule.pageDone(menuId);
	});
});
