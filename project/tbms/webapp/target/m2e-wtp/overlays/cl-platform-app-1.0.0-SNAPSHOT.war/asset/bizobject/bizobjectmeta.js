/**
 * Title: bizobject
 * Author: Terry.Zhong
 * Date: 2015-01-20
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require("$");
	var jslet = require("jslet-ui");
	var Utils = require("common").utils;
	var Clui = require("clui");
	var DataSet = require("./bizobjectmeta-ds");
	var BizUtils = require('bizcommon').bizutils;
	
	var menuId = Utils.request('menuId');
	
	var tabPanel = Clui.createTabPanel();
	
	// 取得各个数据集
	var dsModule = DataSet.dsModule;
	
	// 创建列的数据集
	var dsBizFieldCfg = DataSet.dsBizFieldCfg;
	
	// 创建列的数据集
	var dsQueryFieldCfg = DataSet.dsQueryFieldCfg;
		
	// 创建表的数据集
	var dsObjectCfg = DataSet.dsObjectCfg;
	
	//创建租户的数据集
	var dsTenant = DataSet.dsTenant;
	
	//创建产品的数据集
	var dsProduct = DataSet.dsProduct;
	
	//创建业务对象的数据集
	var dsBizObject = DataSet.dsBizObject;
	
	//创建查询的数据集
	var dsCriteria = DataSet.dsCriteria;
	
	// 初始化控件
	dsObjectCfg.dataList(null);
	dsObjectCfg.recordClass('com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta');
	dsObjectCfg.queryUrl('/cl-restapi/bizobjectmeta/query.do');
	dsObjectCfg.submitUrl('/cl-restapi/bizobjectmeta/save.do');
	
	dsBizFieldCfg.recordClass('com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta');
	dsBizFieldCfg.queryUrl('/cl-restapi/bizfieldmeta/query.do');
	dsBizFieldCfg.submitUrl('/cl-restapi/bizfieldmeta/save.do');
	
	dsQueryFieldCfg.recordClass('com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta');
	dsQueryFieldCfg.queryUrl('/cl-restapi/bizfieldmeta/query.do');
	dsQueryFieldCfg.submitUrl('/cl-restapi/bizfieldmeta/save.do');
	
	// 模块
	dsModule.queryUrl('/cl-restapi/bizmodule/query.do');
	dsModule.query();
	
	// 产品
	dsProduct.recordClass('com.chenlai.cloud.paas.product.entity.Product');
	dsProduct.queryUrl('/cl-restapi/product/query.do');
	dsProduct.query().done(function(data){
		if(data && data.main) {
			// 保存后台返回的数据
			dsProduct.dataList(data.main);
			
			// 添加合计列
			var record = {productCode:'PAAS', productName:'PAAS平台'};
			var records = [];
			records[0] = record;
			dsProduct.batchAppendRecords(records);
		}
	});
	
	//租户名称下拉框
	dsTenant.queryUrl('/cl-restapi/tenant/query.do');
	dsTenant.query().done(function(data) {
		if(data && data.main && data.main.length > 0) {
			// 默认为第一个租户
			var tenantId = data.main[0].tenantId;
			dsCriteria.setFieldValue('tenantId', tenantId);
		}
	});
	
	// 业务对象的下拉选择
	dsBizObject.recordClass('com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta');
	dsBizObject.queryUrl('/cl-restapi/bizobjectmeta/list.do');
	dsBizObject.query();
	
	// 添加事件规则
	var rule1 = {
    	condition: '[valueStyle] != 2',
    	rules:[{field: 'valueCountLimit', meta: {readOnly: true}, value: 0}]
    };
    var rule2 = {
    	condition: '[valueStyle] == 2',
    	rules:[{field: 'valueCountLimit', meta: {readOnly: false}, value: 0}]
    };
    var rule3 = {
    	condition: '[mergeSame] == 1',
    	rules:[{field: 'mergeSameBy', meta: {readOnly: false}, value: ''}]
    };
    var rule4 = {
    	condition: '![mergeSame]',
    	rules:[{field: 'mergeSameBy', meta: {readOnly: true}, value: ''}]
    };
    var rule5 = {
    	condition: '[aggraded] == 1',
    	rules:[{field: 'aggradedBy', meta: {readOnly: false}, value: ''}]
    };
    var rule6 = {
    	condition: '![aggraded]',
    	rules:[{field: 'aggradedBy', meta: {readOnly: true}, value: ''}]
    };
    var rule7 = {
    	condition: '[sysdefined] == 1',
    	rules:[{field: 'sysdefined', meta: {readOnly: true}}]
    };
    var rule8 = {
    	condition: '![sysdefined]',
    	rules:[{field: 'sysdefined', meta: {readOnly: false}}]
    };
    
    // 业务字段列表生效
    dsBizFieldCfg.contextRules([rule1, rule2, rule3, rule4, rule5, rule6, rule7, rule8]);
    dsBizFieldCfg.enableContextRule();
	
    // 查询字段列表生效
    dsQueryFieldCfg.contextRules([rule1, rule2]);
    dsQueryFieldCfg.enableContextRule();
    
    /**
	 * 事件组
	 */
	var events = {
		doQueryBizObjectMetaData:function(){
			dsObjectCfg.query(dsCriteria.getRecord()); 
		},
		
		doInsertBizObjectMetaData:function(){
			dsObjectCfg.insertRecord();
			dsObjectCfg.setFieldValue('tenantId', dsCriteria.getFieldValue('tenantId'));
		},
		
		doDeleteBizObjectMetaData:function(){
			dsObjectCfg.deleteRecord();
		},
		
		doApplyBizObjectMetaData:function(){
			dsObjectCfg.submit().done(function(data){
				if(!data) {
					return;
				}
				Clui.alert(data.errorMessage);
			});
		},
		
		doQueryBizFieldMetaData:function(){
			// 取得选中业务对象记录
			var currRec = dsObjectCfg.getRecord();
			if(!currRec) {
				Clui.alert("请选择业务对象！");
				return false;
			}
			
			// 取得租户ID及业务对象编码
			var tenantid = currRec.tenantId;
	    	var bocode = currRec.boCode;
	    	var productCode = currRec.productCode;
	    	dsBizFieldCfg.query({tenantid : tenantid, bocode : bocode, fieldtype : 0, productcode : productCode}); 
		},
		
		doInsertBizFieldMetaData:function(){
			dsBizFieldCfg.insertRecord();
		},
		
		doDeleteBizFieldMetaData:function(){
			dsBizFieldCfg.deleteRecord();
		},
		
		doApplyBizFieldMetaData:function(){
			// 取得选中业务对象记录
			var currRec = dsObjectCfg.getRecord();
			if(!currRec) {
				Clui.alert("请选择业务对象！");
				return false;
			}
			
			// 取得租户ID及业务对象编码
			var tenantid = currRec.tenantId;
	    	var bocode = currRec.boCode;
	    	var productCode = currRec.productCode;
	    	
			// 给列表中的租户ID及业务对象编码赋值
			var records = dsBizFieldCfg.dataList();
			if(records && records.length > 0) {
				for(var i in records) {
					records[i].tenantId = tenantid;
					records[i].boCode = bocode;
					records[i].productCode = productCode;
					records[i].fieldType = 0;
				}
			}
			
			dsBizFieldCfg.submit().done(function(data){
				 if(!data) {
				        return;
				    }
				Clui.alert(data.errorMessage);
			});
		},
		
		doCopyBizFieldMetaData:function() {
			// 把当前业务对象字段复制到列表中
			var arrays = dsBizFieldCfg.selectedRecords();
			if(!arrays || arrays.length == 0) {
				Clui.alert("请勾选需要复制为查询字段的业务字段!");
				return false;
			}
			
			var records = [];
			Utils.clone(records, arrays);
			// 字段类型修改为查询字段
			for(var index in records) {
				records[index].fieldType = '1';
			}
			
			dsQueryFieldCfg.batchAppendRecords(records);
			Clui.alert("业务字段成功复制到查询字段列表中,请查看!");
		},
		
		doQueryFieldMetaData:function(){
			// 取得选中业务对象记录
			var currRec = dsObjectCfg.getRecord();
			if(!currRec) {
				Clui.alert("请选择业务对象！");
				return false;
			}
			
			// 取得租户ID及业务对象编码
			var tenantid = currRec.tenantId;
	    	var bocode = currRec.boCode;
	    	var productCode = currRec.productCode;
	    	dsQueryFieldCfg.query({tenantid : tenantid, bocode : bocode, fieldtype : 1, productcode : productCode}); 
		},
		
		doInsertQueryFieldMetaData:function() {
			dsQueryFieldCfg.insertRecord();
		},
		
		doDeleteQueryFieldMetaData:function() {
			dsQueryFieldCfg.deleteRecord();
		},
		
		doApplyQueryFieldMetaData:function() {
			// 取得选中业务对象记录
			var currRec = dsObjectCfg.getRecord();
			if(!currRec) {
				Clui.alert("请选择业务对象！");
				return false;
			}
			
			// 取得租户ID及业务对象编码
			var tenantid = currRec.tenantId;
	    	var bocode = currRec.boCode;
	    	var productCode = currRec.productCode;
	    	
			// 给列表中的租户ID及业务对象编码赋值
			var records = dsQueryFieldCfg.dataList();
			if(records && records.length > 0) {
				for(var i in records) {
					records[i].tenantId = tenantid;
					records[i].boCode = bocode;
					records[i].productCode = productCode;
					records[i].fieldType = 1;
				}
			}
			
			dsQueryFieldCfg.submit().done(function(data){
				if(!data) {
			        return;
			    }
				Clui.alert(data.errorMessage);
			});
		}
	};
	
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnQueryBizObjectMeta', evt:'click', func:events.doQueryBizObjectMetaData, actionCode: 'query'},
		{selector: '#btnInsertBizObjectMeta', evt:'click', func:events.doInsertBizObjectMetaData, actionCode: 'edit'},
		{selector: '#btnDeleteBizObjectMeta', evt:'click', func:events.doDeleteBizObjectMetaData, actionCode: 'edit'},
		{selector: '#btnApplyBizObjectMeta', evt:'click', func:events.doApplyBizObjectMetaData, actionCode: 'edit'},
		{selector: '#btnQueryBizFieldMeta', evt:'click', func:events.doQueryBizFieldMetaData, actionCode: 'query'},
		{selector: '#btnInsertBizFieldMeta', evt:'click', func:events.doInsertBizFieldMetaData, actionCode: 'edit'},
		{selector: '#btnDeleteBizFieldMeta', evt:'click', func:events.doDeleteBizFieldMetaData, actionCode: 'edit'},
		{selector: '#btnApplyBizFieldMeta', evt:'click', func:events.doApplyBizFieldMetaData, actionCode: 'edit'},
		{selector: '#btnCopyBizFieldMeta', evt:'click', func:events.doCopyBizFieldMetaData, actionCode: 'edit'},
		{selector: '#btnQueryFieldMeta', evt:'click', func:events.doQueryFieldMetaData, actionCode: 'query'},
		{selector: '#btnInsertQueryFieldMeta', evt:'click', func:events.doInsertQueryFieldMetaData, actionCode: 'edit'},
		{selector: '#btnDeleteQueryFieldMeta', evt:'click', func:events.doDeleteQueryFieldMetaData, actionCode: 'edit'},
		{selector: '#btnApplyQueryFieldMeta', evt:'click', func:events.doApplyQueryFieldMetaData, actionCode: 'edit'}
	];
	
	BizUtils.createAction('bo_bizobjectmeta', actions);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function() {
		parent.globalModule.pageDone(menuId);
	});
	
	// 查询条件的触发事件
	dsCriteria.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'tenantId') {
			dsObjectCfg.dataList(null);
		}
	});
	
	// 租户按编码及名称搜索
	window.doGetTenantFilterField = function(lkds, inputValue) {
		var reg=/^[a-zA-Z0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'tenantCode';
        }  else{
        	return 'tenantName';
        }
	};
	
	// 业务对象按编码及名称搜索
	window.doGetBoCodeFilterField = function(lkds, inputValue) {
		var reg=/^[a-zA-Z0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'boCode';
        } else{
        	return 'boName';
        }
	};
});