define(function(require,exports,module){
	
	var jslet = require("jslet-ui"),
	Cache=require("bizcommon").bizcache,
	DataSet = {};
	
	
	var fldCfg =[
	        { name: 'boCode', type: 'S', displayWidth: 10, length: 30},
            { name: 'boName', type: 'S', displayWidth: 10, length: 60}
	];
	DataSet.bizobjectmetaDs = jslet.data.createDataset('bizobjectmetaDs', fldCfg, {keyField: 'boCode', codeField: 'boCode', nameField: 'boCode', autoRefreshHostDataset:true});
	
	fldCfg =[
	      {name: 'boCode', type: 'S', displayWidth: 10, length: 30,visible:false},
	      {name: 'fieldCode', type: 'S', displayWidth: 10, length: 60},
	      {name: 'fieldName', type: 'S', displayWidth: 10, length: 60}
	];
	DataSet.bizFieldMetaDs = jslet.data.createDataset('bizFieldMetaDs', fldCfg, {keyField: 'fieldCode', codeField: 'fieldCode', nameField: 'fieldCode', autoRefreshHostDataset:true});
	    	
	
	fldCfg = [
  		{ name: 'tenantId', type: 'N', length: 50, label: '租户ID', displayWidth: 5,visible:false},
  		{ name: 'tenantCode', type: 'S', length: 50, label: '租户编码', displayWidth: 5},
  		{ name: 'tenantName', type: 'S', length: 50, label: '租户', displayWidth: 15}
  	];
  	DataSet.tenantDs = jslet.data.createDataset('tenantDs', fldCfg, {keyField: 'tenantId', codeField: 'tenantCode', nameField: 'tenantName', autoRefreshHostDataset:true});
  	
  	fldCfg =[{ name: 'productCode', type: 'S', length: 30},
             { name: 'productName', type: 'S', length: 60}
	];
	DataSet.productDs = jslet.data.createDataset('productDs', fldCfg, {keyField: 'productCode', codeField: 'productCode', nameField: 'productName', autoRefreshHostDataset:true});
	
  	fldCfg = [
  		{ name: 'tenant', type: 'N', length: 50, label: '租户', displayWidth: 20, lookup: {dataset:"tenantDs"}, required:true},
  		{ name: 'productCode', type: 'S', length: 30, label: '产品', displayWidth: 10, lookup: {dataset:'productDs'}, required:true}
  	];
  	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', fldCfg);
  	  	
  	
	 	
	
	//规则选项下拉框值
	DataSet.ruleItemSelect = jslet.data.createEnumDataset('ruleItemSelect', {'T':'常量','P':'连接符','F':'字段','S':'流水号','C':'校验公式'});
	
	//字段下拉框值
	DataSet.fieldSelect = jslet.data.createEnumDataset('fieldSelect', {'customercode':'客户编号','transdate':'运单日期'});
	
	DataSet.dateFormatSelect = jslet.data.createEnumDataset('dateFormatSelect', {'yyyyMMddHHmmss':'yyyyMMddHHmmss','yyyyMMdd':'yyyyMMdd'});
	
	fldCfg = [
        { name: 'ruleItemId', type: 'N', length: 30, label: '主键ID', displayWidth: 5},
  		{ name: 'itemOrder', type: 'N', length: 30, label: '序号', displayWidth: 5, required: true },
  		{ name: 'boCode',   type: 'S', length: 50, label: '业务对象', displayWidth: 15, mergeSame:true, mergeSameBy:'fieldCode'},
  		{ name: 'fieldCode',   type: 'S', length: 50, label: '字段属性', displayWidth: 15, mergeSame:true},
  		{ name: 'boName',   type: 'S', length: 50, label: '业务对象名称', displayWidth: 15, mergeSame:true},
  		{ name: 'fieldName',   type: 'S', length: 50, label: '字段属性名称', displayWidth: 15, mergeSame:true},
  		{ name: 'ruleItem',  type: 'S', length: 11, label: '规则项',   displayWidth: 10, required: true, defaultValue: 'T', lookup: {dataset:"ruleItemSelect"}},
  		{ name: 'itemArg',   type: 'S', length: 50, label: '规则╱参数值', displayWidth: 18, required: false},
  		{ name: 'ruleFieldName', type: 'S', length: 50, label: '字段名',   displayWidth: 10, required: false},
  		{ name: 'ruleFieldType', type: 'N', length: 30, label: '字段类型', displayWidth: 10, required: false,visible:false },
  		{ name: 'ruleDateFormat',   type: 'S', length: 50, label: '日期格式', displayWidth: 10, required: false,lookup: {dataset:"dateFormatSelect"}}
  	];
	
	DataSet.dsSeqRule = jslet.data.createDataset('sequenceRule', fldCfg);
	
	tblCfg = { type: "DBTable", dataset: "sequenceRule", hasSeqCol: false,hasSelectCol:false, onlySpecifiedCol: true, rowHeight:28,
            columns: [
                      { field: "itemOrder"},
                      { field: "boName"},
    	              { field: "boCode"},
    	              { field: "fieldName"},
    	              { field: "fieldCode"},
    	              { field: "ruleItem"},
    	              { field: "itemArg"}
           ]
    };
	
	fldCfg = [
		{name: 'boCode', type: 'S', length: 50, label: '业务对象', displayWidth: 20, required: true , lookup:{dataset:"bizobjectmetaDs"}},
		{name: 'fieldCode',  type: 'S', length: 30, label: '字段属性',   displayWidth: 20, required: true,lookup:{dataset:"bizFieldMetaDs"}},
		{name: 'boName',   type: 'S', length: 50, label: '业务对象名称', displayWidth: 15,},
  		{name: 'fieldName',   type: 'S', length: 50, label: '字段属性名称', displayWidth: 15},
  		{name: 'tenantId', type: 'N', length: 50, label: '租户ID', displayWidth: 28,visible:false},
  		{name: 'productCode', type: 'S', length: 50, label: '产品编码', displayWidth: 28,visible:false}
	];
	DataSet.boDs = jslet.data.createDataset('boDs', fldCfg);
	
	module.exports = DataSet;
});