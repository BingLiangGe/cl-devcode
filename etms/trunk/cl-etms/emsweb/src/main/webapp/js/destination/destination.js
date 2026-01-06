//Define Dataset Object
var tenantFldCfg =[
   	{ name: 'tenantId', type: 'N', length: 2, label: '机构ID'},
	{ name: 'tenantName', type: 'S', length: 30, label: '机构名称'}
];


dsTenant = jslet.data.createDataset('Tenant', tenantFldCfg, {keyField: 'tenantId', codeField: 'tenantId', nameField: 'tenantName', autoRefreshHostDataset:true});

dsTenant.queryUrl('../../tenant/getAllTenant.do');
dsTenant.query();

