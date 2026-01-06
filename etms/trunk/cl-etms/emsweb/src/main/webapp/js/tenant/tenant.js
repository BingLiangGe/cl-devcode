//Define Dataset Object
var tenantFldCfg =[
   	{ name: 'tenantId', type: 'N', length: 2, label: '机构ID'},
	{ name: 'tenantName', type: 'S', length: 30, label: '机构名称'}
];


var siteFldCfg = [
	{ name: 'tenantId', type: 'N', length: 2, label: '所属机构'},
	{ name: 'siteCode', type: 'S', length: 30, label: '网点编号'},
	{ name: 'siteName', type: 'S', length: 30, label: '网点名称'}
];

var statusDs = jslet.data.createEnumDataset('ruleType', '0:运单,1:子单,2:袋号,3:操作员,4:目的地,5:网点,6:客户,7回单');

dsSite = jslet.data.createDataset('Site', siteFldCfg, {keyField: 'siteCode', codeField: 'siteCode', nameField: 'siteName', autoRefreshHostDataset:true});

dsSite.queryUrl('../../site/listAllSite.do');

dsTenant = jslet.data.createDataset('Tenant', tenantFldCfg, {keyField: 'tenantId', codeField: 'tenantId', nameField: 'tenantName', autoRefreshHostDataset:true});

dsTenant.queryUrl('../../tenant/getAllTenant.do');

//定义同步器
synchronizer = new Synchronizer(2);
dsSite.query().always(function(){
	synchronizer.endTask();
});
dsTenant.query().always(function(){
	synchronizer.endTask();
});
//在其它js中可以如下用法：
//synchronizer.done(function(){
//dsSite和dsTenant查询完成后的操作
//});