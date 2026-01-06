define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	
	// 定义数据集对象
	var DataSet = {};
	
	// 数据类型下拉框数据集
	DataSet.dsFieldDatatype = jslet.data.createEnumDataset('dsFieldDatatype', 'S:String,N:Number,D:Date,B:Boolean,V:Dataset,G:Group'); 
	
	// 字段类别下拉框数据集
	DataSet.dsFieldType = jslet.data.createEnumDataset('dsFieldType', {'0':'业务字段','1':'查询条件字段'});
	
	// 多值类型下拉框数据集
	DataSet.dsValueStyle = jslet.data.createEnumDataset('dsValueStyle', {'0':'正常','1':'Between类型','2':'多值类型'});
	
	// URL目标下拉框数据集
	DataSet.dsFieldUrlTarget = jslet.data.createEnumDataset('dsFieldUrlTarget', '_blank:Blank,_parent:Parent,_self:Self,_top:Top');
	
	// 查询操作符下拉框数据集
	DataSet.dsQueryOperator = jslet.data.createEnumDataset('dsQueryOperator', '=:等于（=）,>:大于（>）,>=:大于等于（>=）,<:小于（<）,<=:小于等于（<=）,like:完全模糊（like）,likefirst:匹配开头（likefirst）,likelast:匹配结束（likelast）,likecode:匹配InnerCode（likecode）');
	
	// 控件类型下拉框数据集
	DataSet.dsFieldEditor = jslet.data.createEnumDataset('dsFieldEditor', 
		'DBText:Text Control,DBDataLabel:Data Label Control,DBPassword:Password Control,DBTextArea:TextArea Control,DBSpinEdit:Spin Edit Control,DBCheckBox:Checkbox Control,'+
		'DBCheckBoxGroup:Checkbox Group Control,DBRadioGroup:Radio Group Control,DBSelect:Select Control,DBRangeSelect:Range Select Control,DBComboSelect:Popup Dropdown Control,' + 
		'DBAutoComplete:AutoComplete Control,DBDatePicker:DatePicker Control,DBImage:Image Control,DBRating:Rating Control,DBHtml:Html Display,DBBetweenEdit:Between style editor'
	);
	
	// 所属模块下拉框数据集
	var moduleFldCfg =[{ name: 'moduleId', type: 'N', length: 11},
	                   { name: 'moduleName', type: 'S', length: 30}];
	DataSet.dsModule = jslet.data.createDataset('dsModule', moduleFldCfg, {keyField: 'moduleId', codeField: 'moduleId', nameField: 'moduleName', autoRefreshHostDataset:true});
	
	// 租户名称模块下拉框数据集
	var tenantFldCfg =[{ name: 'tenantId', type: 'N', length: 11, visible:false},
	                   { name: 'tenantCode', type: 'S', length: 50, label: '租户编码', displayWidth: 10},
	                   { name: 'tenantName', type: 'S', length: 30, displayWidth: 10}];
	DataSet.dsTenant = jslet.data.createDataset('dsTenant', tenantFldCfg, {keyField: 'tenantId', codeField: 'tenantCode', nameField: 'tenantName', autoRefreshHostDataset:true});

	// 产品名称下拉框数据集
	var productFldCfg =[{ name: 'productCode', type: 'S', length: 30},
	                    { name: 'productName', type: 'S', length: 60}];
	DataSet.dsProduct = jslet.data.createDataset('dsProduct', productFldCfg, {keyField: 'productCode', codeField: 'productCode', nameField: 'productName', autoRefreshHostDataset:true});

	// 业务对象下拉框数据集
	var bizObjectFldCfg =[{ name: 'boCode', type: 'S', displayWidth: 15},
	                      { name: 'boName', type: 'S', displayWidth: 15}];
	DataSet.dsBizObject = jslet.data.createDataset('dsBizObject', bizObjectFldCfg, {keyField: 'boCode', codeField: 'boCode', nameField: 'boName', autoRefreshHostDataset:true});
	
	// 查询条件
	var criteriaFldCfg = [{ name: 'tenantId', type: 'N', length: 50, label: '租户', displayWidth: 20, editControl:{'type': 'DBAutoComplete', 'onGetFilterField': 'doGetTenantFilterField'}, lookup: 'dsTenant', required:true},
	                      { name: 'productCode', type: 'S', label: '产品名称', displayWidth: 10, lookup: {dataset:"dsProduct"}, required: true},
	                      { name: 'boCode', type: 'S', length: 50, label: '业务对象编码', displayWidth: 20, editControl:{'type': 'DBAutoComplete', 'onGetFilterField': 'doGetBoCodeFilterField'}, lookup: "dsBizObject", nullText: '--请选择--'}];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', criteriaFldCfg);
	
	// 定义业务字段列的表头属性
	var bizFieldCfg = [
		{ name: 'tenantId', type: 'N', length: 11, label: '租户名称', displayWidth: 10, visible: false },
		{ name: 'boCode', type: 'S', length: 50, label: '业务对象编码', displayWidth: 10, visible: false },
		{ name: 'fieldCode', type: 'S', length: 30, label: '字段属性编码', displayWidth: 10, required: true },
		{ name: 'shortCode', type: 'S', length: 30, label: '字段编码简称', displayWidth: 10 },
		{ name: 'fieldName', type: 'S', length: 30, label: '字段显示名称', displayWidth: 10, required: true  },
		
		{ name: 'displayName', type: 'S', length: 30, label: '字段显示别名', displayWidth: 10 },
		{ name: 'fieldType', type: 'N', label: '字段类别', displayWidth: 10, lookup: {dataset:"dsFieldType"}, defaultValue:'0', visible: false },
		{ name: 'dataType', type: 'S', length: 30, label: '数据类型', displayWidth: 10, lookup: {dataset:"dsFieldDatatype"}, defaultValue:'S', required: true },
		{ name: 'dbColumn', type: 'S', length: 30, label: '表字段名称', displayWidth: 10 },
	    { name: 'length', type: 'N', length: 6, label: '存储长度', displayWidth: 10, diaplayFormat: '##0', editControl: 'DBSpinEdit', defaultValue:'11' },
	    
		{ name: 'scale', type: 'N', length: 4, label: '小数位数', displayWidth: 10, diaplayFormat: '##0', editControl: 'DBSpinEdit', defaultValue:'0' },
		{ name: 'displayOrder', type: 'N', length: 6, label: '展示顺序', displayWidth: 10, diaplayFormat: '##0', editControl:'DBSpinEdit', defaultValue:'1' },
		{ name: 'displayWidth', type: 'S', length: 6, label: '展示宽度', displayWidth: 10, diaplayFormat: '##0', editControl:'DBSpinEdit', defaultValue:'10' },
		{ name: 'displayTip', type: 'S', length: 100, label: '提示信息', displayWidth: 10 },
		{ name: 'uniqued', type: 'B', length: 1, label: '是否唯一', displayWidth: 10, trueValue:1, falseValue:0},
		
		{ name: 'required', type: 'B', length: 1, label: '是否必填', displayWidth: 10, trueValue:1, falseValue:0},
		{ name: 'readonly', type: 'B', length: 1, label: '是否只读', displayWidth: 10, trueValue:1, falseValue:0},
		{ name: 'disabled', type: 'B', length: 1, label: '是否可编辑', displayWidth: 10, trueValue:1, falseValue:0 },
		{ name: 'visible', type: 'B', length: 1, label: '是否可见', displayWidth: 10, trueValue:1, falseValue:0 },
		{ name: 'displayFormat', type: 'S', length: 100, label: '显示格式', displayWidth: 10 },
		
		{ name: 'editMask', type: 'S', length: 100, label: '录入掩码', displayWidth: 10 },
		{ name: 'defaultExpr', type: 'S', length: 100, label: '缺省表达式', displayWidth: 10, tip:'缺省值表达式必须为javascript表达式'},
		{ name: 'defaultValue', type: 'S', length: 100, label: '缺省值', displayWidth: 10 },
		{ name: 'valueStyle', type: 'N', label: '字段值类型', displayWidth: 10, lookup: {dataset:"dsValueStyle"} },
		{ name: 'valueCountLimit', type: 'B', label: '多值限制', displayWidth: 10, trueValue:1, falseValue:0 },
		
		{ name: 'parentFieldCode', type: 'S', length: 30, label: '父字段编码', displayWidth: 10 },
		{ name: 'nullText', type: 'S', length: 50, label: '空值文本', displayWidth: 10 },
		{ name: 'editControl', type: 'S', length: 300, label: '缺省的编辑控件', displayWidth: 10, lookup: {dataset:"dsFieldEditor"}, required:false, nullText:'(auto)' },
		{ name: 'formula', type: 'S', length: 200, label: '公式字段', displayWidth: 10, tip:'如果此字段有值则表示为公式字段。dbcolumn将无需配置，公式语法参考javascript'},
		{ name: 'urlExpr', type: 'S', length: 200, label: 'URL表达式', displayWidth: 10, tip:'点击字段值的跳转URL的表达式'},
		
		{ name: 'urlTarget', type: 'S', length: 200, label: 'URL目标', displayWidth: 10, lookup: {dataset:"dsFieldUrlTarget"}, defaultValue:'_blank', tip:'点击字段值的跳转URL的目标，可选值：_self,_blank'},
		{ name: 'lookupSource', type: 'S', length: 500, label: '字段查找来源', displayWidth: 10, tip:'字段查找来源，此字段应填入bo_bizobjectmeta的bocode值'},
		{ name: 'realSource', type: 'S', length: 45, label: '来源业务对象', displayWidth: 10, tip:'如果设置了此属性，则会以lookupSource作为数据集名字，结构和数据来自realSource'},
		{ name: 'lookupParam', type: 'S', length: 500, label: '查找字段附加参数', displayWidth: 10, tip:'查找字段附加参数,格式为json格式：{属性名: 属性值}'},
		{ name: 'dataRange', type: 'S', length: 100, label: '数据范围', displayWidth: 10, tip:'数据范围,值为json字符串如：{min: xxx, max:yyy}'},
		
		{ name: 'customValidator', type: 'S', length: 100, label: '自定义验证', displayWidth: 10 },
		{ name: 'regularExpr', type: 'S', length: 100, label: '正则表达式规则', displayWidth: 10, tip:'正则表达式校验规则'},
		{ name: 'regularMessage', type: 'S', length: 100, label: '提示信息', displayWidth: 10, tip:'校验错误信息,正则表达式校验不通过时的提示信息'},
		{ name: 'i18nSupport',type:'B',length:10, label:'国际化', trueValue:1, falseValue:0, tip:'是否支持国际化'},
		{ name: 'predefined',type:'B',length:10, label:'预设字段', trueValue:1, falseValue:0, tip:'0-非预设,1-预设字段；预设字段不能删除,在代码里用来作判断的字段都必须为预设,以保证代码能正确运行'},
		
		{ name: 'detailBocode',type:'S',length:10, label:'数据子集', displayWidth: 10},
		{ name: 'sysdefined', type: 'B', length: 1, label: '是否系统字段', displayWidth: 10, trueValue:1, falseValue:0, tip:'系统字段对用户不可见,1-系统字段 0-非系统字段'},
		{ name: 'mergeSame', type: 'B', length: 1, label: '是否合并相同项', displayWidth: 10, trueValue:1, falseValue:0, tip:'0-不合并，1-合并'},
		{ name: 'mergeSameBy', type: 'S', length: 100, label: '合并相同项分组字段', displayWidth: 10, tip:'合并相同项分组字段,只有mergeSame=1时有效,多个字段之间用逗号分隔', readOnly:true},
		{ name: 'aggraded', type: 'B', length: 1, label: '是否汇总', displayWidth: 10, trueValue:1, falseValue:0, tip:'0-不汇总，1-汇总'},
		
		{ name: 'aggradedBy', type: 'S', length: 100, label: '汇总分组字段', displayWidth: 10, tip:'汇总的分组字段,aggradedBy所指定的字段值相同时，只是汇总一次，多个字段之间用逗号分隔', readOnly:true},
		{ name: 'remark', type: 'S', length: 200, label: '说明', displayWidth: 10 },
		{ name: 'tabindex', type: 'N', length: 10, label: '快捷键的序号', displayWidth: 10 },
		{ name: 'productCode', type: 'S', label: '产品名称', displayWidth: 10, visible: false}
	];
	// 创建列的数据集
	DataSet.dsBizFieldCfg = jslet.data.createDataset('dsBizFieldCfg', bizFieldCfg, {keyField: 'fieldCode', codeField: 'fieldCode', nameField: 'fieldName'});
	
	// 定义查询字段列的表头属性
	var queryFieldCfg = [
		{ name: 'tenantId', type: 'N', length: 11, label: '租户名称', displayWidth: 10, visible: false},
		{ name: 'boCode', type: 'S', length: 50, label: '业务对象编码', displayWidth: 10, visible: false},
		{ name: 'fieldCode', type: 'S', length: 30, label: '字段属性编码', displayWidth: 10, required: true},
		{ name: 'shortCode', type: 'S', length: 30, label: '字段编码简称', displayWidth: 10, visible: false},
		{ name: 'fieldName', type: 'S', length: 30, label: '字段显示名称', displayWidth: 10, required: true},
		{ name: 'displayName', type: 'S', length: 30, label: '字段显示别名', displayWidth: 10 },
		
		{ name: 'fieldType', type: 'N', label: '字段类别', displayWidth: 10, lookup: {dataset:"dsFieldType"}, defaultValue:'1', visible: false },
		{ name: 'dataType', type: 'S', length: 30, label: '数据类型', displayWidth: 10, lookup: {dataset:"dsFieldDatatype"}, defaultValue:'S', required: true },
		{ name: 'dbColumn', type: 'S', length: 30, label: '表字段名称', displayWidth: 10 },
	    { name: 'length', type: 'N', length: 6, label: '存储长度', displayWidth: 10, diaplayFormat: '##0', editControl: 'DBSpinEdit', defaultValue:'11' },
		{ name: 'scale', type: 'N', length: 4, label: '小数位数', displayWidth: 10, diaplayFormat: '##0', editControl: 'DBSpinEdit', defaultValue:'0' },
		
		{ name: 'displayOrder', type: 'N', length: 6, label: '展示顺序', displayWidth: 10, diaplayFormat: '##0', editControl:'DBSpinEdit', defaultValue:'1' },
		{ name: 'displayWidth', type: 'S', length: 6, label: '展示宽度', displayWidth: 10, diaplayFormat: '##0', editControl:'DBSpinEdit', defaultValue:'10' },
		{ name: 'displayTip', type: 'S', length: 100, label: '提示信息', displayWidth: 10 },
		{ name: 'uniqued', type: 'B', length: 1, label: '是否唯一', displayWidth: 10, trueValue:1, falseValue:0},
		{ name: 'required', type: 'B', length: 1, label: '是否必填', displayWidth: 10, trueValue:1, falseValue:0},
		
		{ name: 'readonly', type: 'B', length: 1, label: '是否只读', displayWidth: 10, trueValue:1, falseValue:0},
		{ name: 'disabled', type: 'B', length: 1, label: '是否可编辑', displayWidth: 10, trueValue:1, falseValue:0 },
		{ name: 'visible', type: 'B', length: 1, label: '是否可见', displayWidth: 10, trueValue:1, falseValue:0 },
		{ name: 'displayFormat', type: 'S', length: 100, label: '显示格式', displayWidth: 10 },
		{ name: 'editMask', type: 'S', length: 100, label: '录入掩码', displayWidth: 10 },
		
		{ name: 'defaultExpr', type: 'S', length: 100, label: '缺省表达式', displayWidth: 10, tip:'缺省值表达式必须为javascript表达式'},
		{ name: 'defaultValue', type: 'S', length: 100, label: '缺省值', displayWidth: 10 },
		{ name: 'valueStyle', type: 'N', label: '字段值类型', displayWidth: 10, lookup: {dataset:"dsValueStyle"} },
		{ name: 'valueCountLimit', type: 'B', label: '多值限制', displayWidth: 10, trueValue:1, falseValue:0 },
		{ name: 'parentFieldCode', type: 'S', length: 30, label: '父字段编码', displayWidth: 10 },
		
		{ name: 'nullText', type: 'S', length: 50, label: '空值文本', displayWidth: 10 },
		{ name: 'editControl', type: 'S', length: 300, label: '缺省的编辑控件', displayWidth: 10, lookup: {dataset:"dsFieldEditor"}, required:false, nullText:'(auto)' },
		{ name: 'formula', type: 'S', length: 200, label: '公式字段', displayWidth: 10, tip:'如果此字段有值则表示为公式字段。dbcolumn将无需配置，公式语法参考javascript'},
		{ name: 'urlExpr', type: 'S', length: 200, label: 'URL表达式', displayWidth: 10, tip:'点击字段值的跳转URL的表达式'},
		{ name: 'urlTarget', type: 'S', length: 200, label: 'URL目标', displayWidth: 10, lookup: {dataset:"dsFieldUrlTarget"}, defaultValue:'_blank', tip:'点击字段值的跳转URL的目标，可选值：_self,_blank'},
		
		{ name: 'lookupSource', type: 'S', length: 500, label: '字段查找来源', displayWidth: 10, tip:'字段查找来源，此字段应填入bo_bizobjectmeta的bocode值'},
		{ name: 'realSource', type: 'S', length: 45, label: '来源业务对象', displayWidth: 10, tip:'如果设置了此属性，则会以lookupSource作为数据集名字，结构和数据来自realSource'},
		{ name: 'lookupParam', type: 'S', length: 500, label: '查找字段附加参数', displayWidth: 10, tip:'查找字段附加参数,格式为json格式：{属性名: 属性值}'},
		{ name: 'dataRange', type: 'S', length: 100, label: '数据范围', displayWidth: 10, tip:'数据范围,值为json字符串如：{min: xxx, max:yyy}'},
		{ name: 'customValidator', type: 'S', length: 100, label: '自定义验证', displayWidth: 10 },
		
		{ name: 'regularExpr', type: 'S', length: 100, label: '正则表达式规则', displayWidth: 10, tip:'正则表达式校验规则'},
		{ name: 'regularMessage', type: 'S', length: 100, label: '提示信息', displayWidth: 10, tip:'校验错误信息,正则表达式校验不通过时的提示信息'},
		{ name: 'i18nSupport',type:'B',length:10, label:'国际化', trueValue:1, falseValue:0, tip:'是否支持国际化'},
		{ name: 'predefined',type:'B',length:10, label:'预设字段', trueValue:1, falseValue:0, tip:'0-非预设,1-预设字段；预设字段不能删除,在代码里用来作判断的字段都必须为预设,以保证代码能正确运行'},
		{ name: 'remark', type: 'S', length: 200, label: '说明', displayWidth: 10 },
		
		{ name: 'queryOperator', type: 'S', length: 30, label: '查询操作符', displayWidth: 10, lookup: {dataset:"dsQueryOperator"}, nullText:'(auto)', antiXss:false },
		{ name: 'tabindex', type: 'N', length: 10, label: '快捷键的序号', displayWidth: 10 },
		{ name: 'productCode', type: 'S', label: '产品名称', displayWidth: 10, visible: false}
	];
	// 创建列的数据集
	DataSet.dsQueryFieldCfg = jslet.data.createDataset('dsQueryFieldCfg', queryFieldCfg, {keyField: 'fieldCode', codeField: 'fieldCode', nameField: 'fieldName'});
	
	// 定义业务对象的表头属性
	var objectFieldCfg = [
		{ name: 'tenantId', type: 'N', length: 11, label: '租户名称', displayWidth: 10,lookup: {dataset: "dsTenant"}, required: true, readOnly: true},
		{ name: 'productCode', type: 'S', label: '产品名称', displayWidth: 10, lookup: {dataset:"dsProduct"}, required:true},
		{ name: 'boCode', type: 'S', length: 50, label: '业务对象编码', displayWidth: 10, required: true},
		{ name: 'boName', type: 'S', length: 100, label: '业务对象名称', displayWidth: 20, required: true},
		{ name: 'moduleId', type: 'N', length: 11, label: '业务模块名称', displayWidth: 20, lookup: {dataset: "dsModule"}},
		
		{ name: 'keyField', type: 'S', length: 30, label: '业务主键字段', displayWidth: 10,required: true},
		{ name: 'dbtable', type: 'S', length: 50, label: '表名称', displayWidth: 10, required: true},
		{ name: 'dbschema', type: 'S', length: 50, label: '数据库名称', displayWidth: 10, tip:'数据表所对应的schema'},
		{ name: 'codeField', type: 'S', length: 30, label: '编码字段名', displayWidth: 10, tip:'一般基础资料需要配置'},
		{ name: 'nameField', type: 'S', length: 30, label: '显示字段名', displayWidth: 10, tip:'一般基础资料需要配置'},
		
		{ name: 'parentField', type: 'S', length: 30, label: '父字段名称', displayWidth: 10, tip:'用于树形结构的数据'},
		{ name: 'templates', type: 'S', length: 100, label: '模板', displayWidth: 20, tip:'字段可手工增加也可先建立模板,再从模板里导入'},
		{ name: 'dbIndentifyColumn', type: 'S', length: 30, label: '枚举字段', displayWidth: 10, tip:'枚举表的表示字段'},
		{ name: 'contextRule', type: 'S', length: 2000, label: '上下文规则', displayWidth: 10, tip:'字段上下文规则,格式参考相应文档'},
		{ name: 'queryContextRule', type: 'S', length: 2000, label: '查询上下文规则', displayWidth: 20, tip:'查询条件字段上下文规则,格式与contextrule字段相同'},
		
		{ name: 'autoincField', type: 'S', length: 30, label: '自增长字段名', displayWidth: 10},
		{ name: 'dbpk', type: 'S', length: 100, label: '主键字段', displayWidth: 10, required: true, tip:'多个字段用逗号分隔'},
		{ name: 'recordClass', type: 'S', length: 100, label: '实体类名', displayWidth: 10, tip:'实体类名为java的全限定名'},
		{ name: 'fixedIndexFields', type: 'S', length: 100, label: '固定排序字段', displayWidth: 10, tip:'多个排序字段之间用逗号分隔'},
		{ name: 'indexFields', type: 'S', length: 100, label: '排序字段', displayWidth: 10, tip:'多个字段名用逗号分隔'},
		
		{ name: 'filter', type: 'S', length: 100, label: '筛选条件', displayWidth: 10, tip:'筛选条件为一个javascript表达式'},
		{ name: 'readOnly', type: 'B', length: 100, label: '是否只读', displayWidth: 10, trueValue:1, falseValue:0},
		{ name: 'remark', type: 'S', length: 100, label: '备注', displayWidth: 20},
		{ name: 'versionField', type: 'S', length: 30, label: '版本字段', displayWidth: 10},
		{ name: 'dataSource', type: 'S', length: 30, label: '数据源名称', displayWidth: 10, tip:'如paas、tbms、wbms等', required: true}
	];
	// 创建表的数据集
	DataSet.dsObjectCfg = jslet.data.createDataset('dsObjectCfg', objectFieldCfg);
	
	module.exports = DataSet;
});