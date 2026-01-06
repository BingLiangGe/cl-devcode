/**
 * Title: bizobject
 * Author: Terry.Zhong
 * Date: 2015-01-20
 * */
define(function(require){
	// 引入所需要的第三方包
	var jslet = require("jslet-ui");
	var BizUtils = require('bizcommon').bizutils;
	var Clui = require("clui");
	var DataSet = require("./cacheconfig-ds");
	var Utils = require('common').utils;
	
	var menuId = Utils.request('menuId');
	
	// 取得各个数据集
	var dsBizObject = DataSet.dsBizObject;
	var dsCacheConfig = DataSet.dsCacheConfig;
	var dsProduct = DataSet.dsProduct;
	var dsCriteria = DataSet.dsCriteria;
	
	// 初始化控件
	dsCacheConfig.dataList(null);
	dsCacheConfig.queryUrl('/cl-restapi/cacheconfig/query.do');
	dsCacheConfig.submitUrl('/cl-restapi/cacheconfig/save.do');
	
	// 业务对象的下拉选择
	dsBizObject.recordClass('com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta');
	dsBizObject.queryUrl('/cl-restapi/bizobjectmeta/list.do');
	dsBizObject.query({tenantId: 0});
	
	// 产品
	dsProduct.recordClass('com.chenlai.cloud.paas.product.entity.Product');
	dsProduct.queryUrl('/cl-restapi/product/query.do');
	dsProduct.query();
	
    /**
	 * 事件组
	 */
	var events = {
		doQueryCacheConfigData:function(){
			dsCacheConfig.query(dsCriteria.getRecord()); 
		},
		
		doInsertCacheConfigData:function(){
			dsCacheConfig.insertRecord();
			dsCacheConfig.setFieldValue("tenantId", dsCriteria.getFieldValue('tenantId'));
			
			// 自动定位到第一个可输入框
			dsCacheConfig.focusEditControl("boCode");
		},
		
		doDeleteCacheConfigData:function(){
			dsCacheConfig.deleteRecord();
		},
		
		doApplyCacheConfigData:function(){
			dsCacheConfig.submit().done(function(result){
				Clui.alert(result.errorMessage);
			});
		}
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnQueryCacheConfig', evt:'click', func:events.doQueryCacheConfigData, actionCode: 'query'},
		{selector: '#btnInsertCacheConfig', evt:'click', func:events.doInsertCacheConfigData, actionCode: 'edit'},
		{selector: '#btnDeleteCacheConfig', evt:'click', func:events.doDeleteCacheConfigData, actionCode: 'edit'},
		{selector: '#btnApplyCacheConfig', evt:'click', func:events.doApplyCacheConfigData, actionCode: 'edit'}
	];
	BizUtils.createAction('bo_cacheconfig', actions);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function() {
		parent.globalModule.pageDone(menuId);
	});
	
	// 业务对象按编码及名称搜索
	window.doGetBoCodeFilterField = function(lkds, inputValue) {
		var reg=/^[a-zA-Z0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'boCode';
        } else{
        	return 'boName';
        }
	};
	
	// 产品按编码及名称搜索
	window.doGetProductFilterField = function(lkds, inputValue) {
		var reg=/^[a-zA-Z]+$/;    
        if(reg.test(inputValue)){    
        	return 'productCode';
        } else{
        	return 'productName';
        }
	};
});