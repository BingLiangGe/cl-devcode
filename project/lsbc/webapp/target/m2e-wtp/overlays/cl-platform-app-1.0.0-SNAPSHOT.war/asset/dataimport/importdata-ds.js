define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
		cacheManager = require('bizcommon').bizcache,
		datasetfactory = require('bizcommon').datasetfactory,
		Synchronizer = require('common').synchronizer,
		Utils = require("common").utils;
	var DataSet = {};
	// 获取参数
	var boCode = Utils.request("bocode");
	if(!boCode) {
		throw new Error('没有传入参数：bocode');
	}
	DataSet.mainBoCode = boCode;
	
	var importsetFldCfg = [{name: 'boCode', type: 'S', length: 30},
		                   {name: 'additionalFields', type: 'S', length: 100},
		                   {name: 'importFields', type: 'S', length: 200}];
	var dsImportSet = jslet.data.createDataset('importSet', importsetFldCfg);
	DataSet.dsImportSet = dsImportSet;
	
	// 定义导入的字段和文件列头的映射关系数据集
	var importMapperFldCfg = [{ name: 'importId', type: 'N', label: '导入模版ID', length: 10, visible : false},
	          { name: 'tenantId', type: 'N', label: '租户ID', length: 10, visible : false},
	          { name: 'fieldCode', type: 'S', label: '导入字段', length: 30, disabled:true, visible : true, lookup: {dataset: 'importFields', displayFields: '([required]? "<span style=\'color:red\'>*</span>": "") + [fieldName]'}},
	          { name: 'importHeader', type: 'S', label: '文件列头', displayWidth: 15, lookup: {dataset: 'importHeader'}, editControl:'DBAutoComplete'},
	          { name: 'converter', type: 'S', label: '转换方法', length: 30, displayWidth: 20},
	          { name: 'converterArgs', type: 'S', label: '转换参数', length: 30, displayWidth: 20}
	          ];
	DataSet.dsImportMapper = jslet.data.createDataset('importMapper', importMapperFldCfg);
	DataSet.dsImportMapper.recordClass('com.chenlai.cloud.paas.dataimport.entity.ImportMapper'); 
		
	var additionalFields = null, //导入的附加字段列表
		importFields = null, //需要导入的字段列表
		mainBoMeta = null; //需要导入数据的主数据集，如：运单，入库单等
	var synchronizer = new Synchronizer(2);
	cacheManager.queryMeta(boCode).done(function(boMeta){
		mainBoMeta = boMeta;
		DataSet.mainBoMeta = boMeta;
		synchronizer.endTask();
	});
	
	cacheManager.queryData('p_dx_importset').done(function(result){
		dsImportSet.dataList(result);
		synchronizer.endTask();
	});	

	datasetfactory.onAllDatasetCreated = function() {
		if(DataSet.onTemplateCreated) {
			DataSet.onTemplateCreated();
		}		
	}
	
	synchronizer.done(function() {
		createImportTemplate();
	});
	
	function getFieldMeta(fldCode) {
		var fields = mainBoMeta.fields,
			fldMeta;
		for(var i = 0, len = fields.length; i < len; i++) {
			fldMeta = fields[i];
			if(fldCode == fldMeta.fieldCode) {
				return fldMeta;
			}
		}
		return null;
	}

	/**
	 * 创建importTemplate数据集
	 */
	function createImportTemplate() {
		var importTemplateFldCfg = [{name: 'importId', type: 'N', length: 11, visible:false},
		                	        {name: 'tenantId', type: 'N', length: 11, visible:false},
		                	        {name: 'boCode', type: 'S', length: 30, visible:false},
		                	        {name: 'importMapper', type: 'V', subDataset: 'importMapper'}];
		var arrAdditionalFields = [];
		if(dsImportSet.findByField('boCode', boCode)) {
			additionalFields = dsImportSet.getFieldValue('additionalFields');
			importFields = dsImportSet.getFieldValue('importFields');
			if(additionalFields) {
				arrAdditionalFields = additionalFields.split(',');
				var addFldName, addFldMeta, addFldCfg;
				for(var i = 0, len = arrAdditionalFields.length; i < len; i++) {
					addFldName = arrAdditionalFields[i];
					addFldMeta = getFieldMeta(addFldName);
					addFldCfg = {name: 'addField' + i, label: addFldMeta.fieldName, required: false, type: 'S', length: 200, visible: true, 
							displayWidth: 20, nullText: '(默认模板)'};
					addFldCfg.lookupSource = addFldMeta.lookupSource;
					if(addFldMeta.lookupSource) {
						datasetfactory.createDataset(addFldMeta.lookupSource, 1, true);
					}
					if(addFldMeta.lookupParam) {
						addFldCfg.lookupParam = addFldMeta.lookupParam;
					}
					if(addFldMeta.editControl) {
						addFldCfg.editControl = addFldMeta.editControl;
					}
					importTemplateFldCfg.push(addFldCfg);
				}
			}
		} else { 
			console.warn('未找到指定的业务对象：' + boCode + '的导入配置，系统将采用缺省的配置！');
		}
		DataSet.dsImportTemplate = jslet.data.createDataset('importTemplate', importTemplateFldCfg);
		DataSet.dsImportTemplate.recordClass('com.chenlai.cloud.paas.dataimport.entity.ImportTemplate');
		DataSet.dsImportTemplate.queryUrl('/cl-restapi/dataimport/findimporttemplate.do');
		DataSet.arrAdditionalFields = arrAdditionalFields;
	}
	
	DataSet.onTemplateCreated = null;
	
	module.exports = DataSet;
});