/*
 * Title:版本更新ds-js 
 * Author: abin.ge
 * Date: 2015-10-21
 */
define(function(require,exports,module) {
	
	//引入js公共包
	var jslet = require("jslet-ui"),
    fldCfg=[],
    Cache = require("bizcommon").bizcache,
    DataSet = {};
	var BizCommonUtils = require("bizcommon").bizutils;
	
	//版本号发布者
	var userCfg =[{ name: 'userId', type: 'N', length: 15},
	                  { name: 'userCode', type: 'S', length: 12,visible:false},
	                  { name: 'userName', type: 'S', length: 12},
	                  ];
	 
	DataSet.dsUser = jslet.data.createDataset('dsUser', userCfg, 
				{keyField: 'userCode', codeField: 'userCode', nameField: 'userName',autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		DataSet.dsUser.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	// 租户名称模块下拉框数据集
	var tenantFldCfg =[{ name: 'tenantId', type: 'N', length: 11},
	                   { name: 'tenantCode', type: 'S', length:12, label: '租户编码', displayWidth: 15},
	                   { name: 'tenantName', type: 'S', length:12, label: '租户名称',displayWidth: 15}
    ];
	DataSet.dsTenant = jslet.data.createDataset('dsTenant', tenantFldCfg, {keyField: 'tenantId', codeField: 'tenantCode', nameField: 'tenantName', autoRefreshHostDataset:true});
	DataSet.dsTenant.queryUrl('/cl-restapi/tenant/query.do');
	DataSet.dsTenant.query();
	// 产品名称下拉框数据集
	var productFldCfg =[{ name: 'productCode', type: 'S', length:12},
	                    { name: 'productName', type: 'S', length:12}
	];
	DataSet.dsProduct = jslet.data.createDataset('dsProduct', productFldCfg, {keyField: 'productCode', codeField: 'productCode', nameField: 'productName', autoRefreshHostDataset:true});
	DataSet.dsProduct.queryUrl('/cl-restapi/product/query.do');
	DataSet.dsProduct.query();
	
	/**
	 * 版本显示数据
	 */
	var fldCfg = [
	    {name: 'versionId', type: 'N', length: 30, label: '版本ID', visible:false},
  		{name: 'tenantId', type: 'S', length: 30, label: '租户名称',  displayWidth: 12, lookup: {dataset:"dsTenant", onlyLeafLevel:false },valueStyle: 2,visible:false},
  		{name: 'tenantName', type: 'S', length: 30, label: '租户名称',  displayWidth: 12, lookup: {dataset:"dsTenant", onlyLeafLevel:false },valueStyle: 2,visible:false},
  		
  		{name: 'productName', type: 'S', length: 60, label: '产品名称', displayWidth: 12,lookup: {dataset:"dsProduct"}},
  		
  		{name: 'publishTime', type: 'D', label: '发布时间',displayFormat:'yyyy-MM-dd hh:mm:ss',length : 19, displayWidth: 12},
  		{name: 'publiser', type: 'S', length: 60, label: '发布者', displayWidth: 12 },
  		{name: 'attachName', type: 'S', length: 30, label: '文件名称', displayWidth: 12},
  		{name: 'versionNo', type: 'S', length: 60, label: '版本号', displayWidth: 12,},
  		{name: 'versionContent', type: 'S', length: 60, label: '版本内容', displayWidth: 12,required:true},
  		{name: 'attachUrl', type: 'S', length: 30, label: '文件URL', displayWidth: 12,visible:false},
  		{name: 'uploder', type: 'S', length: 60, label: '上传者', displayWidth: 12 },
  		{name: 'uploadTime', type: 'D', label: '上传时间',displayFormat:'yyyy-MM-dd hh:mm:ss',length : 19, displayWidth: 12},
  		{name: 'remark',   type: 'S', length: 200, label: '备注', displayWidth: 15},
  	];
	DataSet.dsVersionUpdate = jslet.data.createDataset('dsVersionUpdate', fldCfg);
	
	/**
	 * 查询条件数据集
	 */
	fldCfg = [
		{name: 'productName', type: 'S', length: 15, label: '产品名称', displayWidth: 8,lookup: {dataset:"dsProduct"}},
		{name: 'versionNo', type: 'S', length: 15, label: '版本号', displayWidth: 8},
		{name: 'publishTime', type: 'D',label: '发布时间',displayFormat:'yyyy-MM-dd hh:mm:ss',length : 19, displayWidth: 12, required: true},
		{name: 'versionContent', type: 'S', length: 60, label: '版本内容', displayWidth: 12, required:true},
	];
  	DataSet.dsVersionUpdateCriteria = jslet.data.createDataset('dsVersionUpdateCriteria', fldCfg);
	
  	module.exports = DataSet;
  	
});
	
