define(function(require){
	
	var jslet = require('jslet-ui'),
		BizCache = require('bizcache');
	
	var DataSet = {};
	
//	var fldCfg =[
//         {name : 'reportTemplateId',type : 'N',length : 30,label : '模板ID', displayWidth:10}, 
//         {name : 'templateName',type : 'S',length : 30,label : '报表模板', displayWidth:10} 
//	];  
	
	//DataSet.dsPrintTemplate = jslet.data.createDataset('dsPrintTemplate', fldCfg, {keyField : 'reportTemplateId', codeField : 'reportTemplateId', nameField : 'templateName', autoRefreshHostDataset:true });
	
	var fldCfg = [
	     {name : 'reportTemplateId',type : 'N',length : 30,label : '模板ID', displayWidth:10}, 
	     {name : 'templateName',type : 'S',length : 30,label : '报表模板', displayWidth:10},
	     {name : 'createTime',type : 'S',length : 30,label : '报表模板asa', displayWidth:10}
	]; 

	DataSet.dsPrintTemplate = jslet.data.createDataset('dsPrintTemplate', fldCfg, {keyField : 'reportTemplateId', codeField : 'reportTemplateId', nameField : 'templateName', autoRefreshHostDataset:true });
   	
	var fldCfg = [
		{ name: 'tenantId', type: 'N', length: 50, label: '租户ID', displayWidth: 5},
		{ name: 'tenantName', type: 'S', length: 50, label: '租户', displayWidth: 15},
	];
	DataSet.tenantDs = jslet.data.createDataset('tenantDs', fldCfg, {keyField: 'tenantId', codeField: 'tenantId', nameField: 'tenantName', autoRefreshHostDataset:true});
	
	fldCfg = [
	     { name: 'tenantId', type: 'N', length: 50, label: '租户', displayWidth: 20, lookup: {dataset:"tenantDs"},required:true},
	     {name : 'reportTemplate',type : 'S',length : 30,label : '报表模板', displayWidth:10, lookup:{dataset:"dsPrintTemplate"},required:true}
	]; 
   	
	DataSet.dsReportTemplate = jslet.data.createDataset('dsReportTemplate', fldCfg);
	
	return DataSet;
	
});