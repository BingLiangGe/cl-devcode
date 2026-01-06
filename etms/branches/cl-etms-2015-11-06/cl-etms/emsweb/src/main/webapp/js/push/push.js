//Define Dataset Object
var deStatus = jslet.data.createEnumDataset('isRead','0:未读,1:已读');
var fixStatus = jslet.data.createEnumDataset('messageType','0:公告,1:通知');
var isSuccess = jslet.data.createEnumDataset('isSuccess','0:失败,1:成功');

var tenantFldCfg =[
                  	{ name: 'tenantId', type: 'N', length: 2, label: '机构ID'},
                  	{ name: 'tenantName', type: 'S', length: 30, label: '机构名称'}
                  	];

					//DemofixBug，修复bug，调整复选框的自适应宽度
var userFldCfg =[
                { name: 'userCode', type: 'S', length: 9, label: '用户Code'},
                { name: 'userName', type: 'S', length: 12, label: '用户名称'},
                { name: 'siteCode', type: 'S', length: 15, label: '网点编号'}
               ];

var siteFldCfg = [
              	{ name: 'tenantId', type: 'N', length: 2, label: '所属机构'},
              	{ name: 'siteCode', type: 'S', length: 30, label: '网点编号'},
              	{ name: 'siteName', type: 'S', length: 30, label: '网点名称'}
              ];

dsUser = jslet.data.createDataset('user', userFldCfg, {keyField: 'userCode', codeField: 'userCode', nameField: 'userName',rowHeight : 28, autoRefreshHostDataset:true});

dsUser.queryUrl('../../user/getuserpager.do');
dsUser.query().always(function(){
	synchronizer.endTask();
});

dsTenant = jslet.data.createDataset('Tenant', tenantFldCfg, {keyField: 'tenantId', codeField: 'tenantId', nameField: 'tenantName', autoRefreshHostDataset:true});

dsTenant.queryUrl('../../tenant/getAllTenant.do');
dsTenant.query().always(function(){
	synchronizer.endTask();
});

dsSite = jslet.data.createDataset('Site', siteFldCfg, {keyField: 'siteCode', codeField: 'siteCode', nameField: 'siteName', autoRefreshHostDataset:true});

dsSite.queryUrl('../../site/listTenantSite.do');
dsSite.query().always(function(){
	synchronizer.endTask();
});

synchronizer = new Synchronizer(3);

