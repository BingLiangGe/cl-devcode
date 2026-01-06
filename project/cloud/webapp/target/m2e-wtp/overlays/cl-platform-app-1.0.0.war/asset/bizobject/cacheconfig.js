/**
 * Title: bizobject
 * Author: Terry.Zhong
 * Date: 2015-01-20
 * */
define(function(require){
	// 引入所需要的第三方包
	var jslet = require("jslet-ui");
	var Utils = require("common").utils;
	var Clui = require("clui");
	var DataSet = require("./cacheconfig-ds");
	
	// 取得各个数据集
	var dsTenant = DataSet.dsTenant;
	var dsBizObject = DataSet.dsBizObject;
	var dsCacheConfig = DataSet.dsCacheConfig;
	
	// 初始化控件
	dsCacheConfig.dataList(null);
	dsCacheConfig.queryUrl('/cl-restapi/cacheconfig/query.do');
	dsCacheConfig.submitUrl('/cl-restapi/cacheconfig/save.do');
	
	// 业务对象的下拉选择
	dsBizObject.recordClass('com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta');
	dsBizObject.queryUrl('/cl-restapi/bizobjectmeta/query.do');
	dsBizObject.query();
	
    /**
	 * 事件组
	 */
	var events = {
		doQueryCacheConfigData:function(){
			dsCacheConfig.query(); 
		},
		
		doInsertCacheConfigData:function(){
			dsCacheConfig.insertRecord();
			
			// 自动定位到第一个可输入框
			dsCacheConfig.focusEditControl("boCode");
		},
		
		doDeleteCacheConfigData:function(){
			dsCacheConfig.deleteRecord();
		},
		
		doApplyCacheConfigData:function(){
			dsCacheConfig.submit();
		}
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnQueryCacheConfig', evt:'click', func:events.doQueryCacheConfigData, actionCode: 'query'},
		{selector: '#btnInsertCacheConfig', evt:'click', func:events.doInsertCacheConfigData, actionCode: 'edit'},
		{selector: '#btnDeleteCacheConfig', evt:'click', func:events.doDeleteCacheConfigData, actionCode: 'edit'},
		{selector: '#btnApplyCacheConfig', evt:'click', func:events.doApplyCacheConfigData, actionCode: 'edit'}
	];
	Utils.createAction('bo_cacheconfig', actions);
	        	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});