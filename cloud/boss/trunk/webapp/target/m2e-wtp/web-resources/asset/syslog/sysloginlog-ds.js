/*
 * Title: 系统登录日志-ds
 * Author: abin.ge
 * Date: 2015-12-11
 */
define(function(require,exports,module){
	
	var jslet = require("jslet-ui"),
		fldCfg=[] ,// 定义dataset结构对象
		DataSet = {} ;// 定义数据集对象
	
	//租户信息
	var tenantFldCfg =[{ name: 'tenantId', type: 'N', length: 11,displayWidth:8},
	                   { name: 'tenantCode', type: 'S', length: 10,displayWidth:8},
	                   { name: 'tenantName', type: 'S', length: 10,displayWidth:8},
	                   ];
	DataSet.dsTenant = jslet.data.createDataset('dsTenant', tenantFldCfg,
			{keyField: 'tenantId',codeField: 'tenantCode', 
		nameField: 'tenantName',parentField: 'tenantId',autoRefreshHostDataset: true});
    DataSet.dsTenant.recordClass('com.chenlai.cloud.paas.tenant.entity.Tenant');
	DataSet.dsTenant.queryUrl("/cl-restapi/tenant/query.do");
	DataSet.dsTenant.query();
	
	
	// 所有产品数据集
	var productFldCfg =[{ name: 'productCode', type: 'S', length: 30},
	                    { name: 'productName', type: 'S', length: 60}
	];
	DataSet.dsProduct = jslet.data.createDataset('dsProduct', productFldCfg, {keyField: 'productCode', codeField: 'productCode', nameField: 'productCode', autoRefreshHostDataset:true});
	DataSet.dsProduct.queryUrl('/cl-restapi/product/query.do');
	DataSet.dsProduct.query();
	
	//查询条件
	fldCfg = [ 
	         {name : 'userName',type : 'S',length : 20,displayWidth : 10,label : '用户名' }, 
	         {name: 'tenantId',type: 'N', length: 11, label: '租户名称',lookup: {dataset:"dsTenant"}},  
	         {name : 'productCode',type : 'S',length : 20,displayWidth : 10,label : '产品编码',lookup: {dataset:"dsProduct"}},
	         {name : 'loginTime',type : 'D',label : '登录时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15,length : 20, valueStyle: 1}, 
	];
	
	DataSet.dsDataCriteria = new jslet.data.createDataset('dsDataCriteria', fldCfg);
	
	fldCfg = [ 
	         {name : 'logId' , type : 'N' , length : 20 , displayWidth : 10,label : '日志ID' , visible: false}, 
	         {name : 'userName' , type : 'S' , length : 15 , displayWidth : 10 , label : '用户名'}, 
	         {name : 'productCode' , type : 'S' , length : 15 , displayWidth : 10 , label : '产品编码',lookup: {dataset:"dsProduct"}}, 
	         {name: 'tenantId',type: 'N', length: 11, label: '租户名称',lookup: {dataset:"dsTenant"}},  
	         {name : 'loginTime' , type : 'D' ,label : '登录时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 15 , length : 20},
	  	     {name : 'logoutTime' , type : 'D' ,label : '退出时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 15 , length : 20},
	  	     {name : 'clientIp' , type : 'S' , length : 15 , displayWidth : 10 , label : '客户端IP'}, 
	];
		
	DataSet.dsLoginlog = new jslet.data.createDataset('dsLoginlog', fldCfg);
	module.exports = DataSet;
});