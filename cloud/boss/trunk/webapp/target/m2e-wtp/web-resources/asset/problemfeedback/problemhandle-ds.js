/**
 * Title: problemHandle
 * Author: tenny.peng 
 * Date: 2015-10-21
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = require('./problembase-ds');
	
	//问题类型下拉框数据集
	DataSet.dsState = jslet.data.createEnumDataset('dsState', {'1':'已注销', '2':'已提交', '3':'待处理', '4':'处理中', '5':'已处理'});
	
	// 查询条件
	var criteriaFldCfg = [
      { name: 'tenantId', type: 'N', length: 30, label: '租户', displayWidth: 10, editControl:{'type': 'DBAutoComplete'}, lookup:'dsTenant'},
      { name: 'productCode', type: 'S', length: 30, label: '产品', displayWidth: 10, lookup:{dataset:'dsProduct'}, nullText: '--请选择--'},
      { name: 'topMenuCode', type: 'S', length: 30, label: '模块', displayWidth: 10, lookup:{dataset:'dsTopMenu'}, nullText: '--请选择--'},
      { name: 'menuCode', type: 'S', length: 30, label: '菜单项', displayWidth: 10, lookup:{dataset:'dsMenu'}, nullText: '--请选择--'},
      { name: 'questionType', type: 'N', length: 4, label: '问题类型', displayWidth: 10, lookup:{dataset:'dsQuestionType'}, nullText: '--请选择--'},
      { name: 'state', type: 'N', length: 4, label: '状态', displayWidth: 10, lookup:{dataset:'dsState'}, nullText: '--请选择--'},
      { name: 'bookTime', type: 'D', length: 12, label: '登记时间', displayFormat:'yyyy-MM-dd hh:mm:ss', displayWidth: 10, valueStyle: jslet.data.FieldValueStyle.BETWEEN}
	];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', criteriaFldCfg);
	
	// 所有产品数据集
	var productFldCfgEx =[{ name: 'productCode', type: 'S', length: 30},
	                    { name: 'productName', type: 'S', length: 60}
	];
	DataSet.dsProductEx = jslet.data.createDataset('dsProductEx', productFldCfgEx, {keyField: 'productCode', codeField: 'productCode', nameField: 'productName', autoRefreshHostDataset:true});
	
	// 所有顶级菜单数据集
	var topMenuFldCfgEx = [{ name: 'menuCode', type: 'S', length: 30},
	                    { name: 'menuName', type: 'S', lengtg: 30}
	];
	DataSet.dsTopMenuEx = jslet.data.createDataset('dsTopMenuEx', topMenuFldCfgEx, {keyField: 'menuCode', codeField: 'menuCode', nameField: 'menuName', autoRefreshHostDataset:true});
	
	// 所有菜单项数据集
	var menuFldCfgEx = [{ name: 'menuCode', type: 'S', length: 30},
	                  { name: 'menuName', type: 'S', lengtg: 30}
    ];
	DataSet.dsMenuEx = jslet.data.createDataset('dsMenuEx', menuFldCfgEx, {keyField: 'menuCode', codeField: 'menuCode', nameField: 'menuName', autoRefreshHostDataset:true});
	
	// 当前租户下所有用户数据集
	var userFldCfgEx = [{ name: 'userId', type: 'N', length: 11, visible:false},
	                  { name: 'userCode', type: 'S', length: 30},
	                  { name: 'userName', type: 'S', lengtg: 30}
    ];
	DataSet.dsUserEx = jslet.data.createDataset('dsUserEx', userFldCfgEx, {keyField: 'userId', codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset:true});
	
	// 问题对象所有属性
	var problemFldCfg = [
	                    { name: 'questionId', type: 'N', length: 11, label: '问题id', displayWidth: 10, visible: false},
	                    { name: 'tenantId', type: 'N', length: 11, label: '租户', displayWidth: 10, editControl:{'type': 'DBAutoComplete'}, lookup:'dsTenant'},
	                    { name: 'productCode', type: 'S', length: 11, label: '产品', displayWidth: 10, lookup:'dsProductEx'},
	                    { name: 'topMenuCode', type: 'S', length: 11, label: '模块', displayWidth: 10, lookup: 'dsTopMenuEx'},
	                    { name: 'menuCode', type: 'S', length: 11, label: '菜单项', displayWidth: 10, lookup:'dsMenuEx'},
	                    { name: 'questionType', type: 'N', length: 4, label: '问题类型', displayWidth: 10, lookup:'dsQuestionType'},
	                    
	                    { name: 'questionContent', type: 'S', length: 500, label: '问题描述', displayWidth: 30},
	                    { name: 'questioner', type: 'S', length: 11, label: '提出人', displayWidth: 10},
	                    { name: 'proposeTime', type: 'D', length: 18, label: '提出时间', displayFormat:'yyyy-MM-dd hh:mm:ss', displayWidth: 12},
	                    { name: 'questionerTel', type: 'S', length: 11, label: '提出人电话', displayWidth: 10},
	                    
	                    { name: 'booker', type: 'N', length: 11, label: '登记人', displayWidth: 10, lookup:'dsUserEx'},
	                    { name: 'bookTime', type: 'D', length: 19, label: '登记时间', displayFormat:'yyyy-MM-dd hh:mm:ss', displayWidth: 12},
	                    { name: 'state', type: 'N', length: 4, label: '状态', displayWidth: 10, lookup:'dsState'},
	                    { name: 'currHandler', type: 'N', length: 11, label: '当前处理人', displayWidth: 10, lookup:'dsUserEx'}
	];
	DataSet.dsProblem = jslet.data.createDataset('dsProblem', problemFldCfg);
	
	//问题处理下拉框数据集
	DataSet.dsHandleMethod = jslet.data.createEnumDataset('dsHandleMethod', {'1':'处理', '2':'转发', '3':'已解决'});
	//处理问题
	var handleFldCfg = [
        { name: 'questionId', type: 'N', length: 11, label: '问题id', displayWidth: 10, visible: false},
		{ name: 'handleMethod', type: 'N', length: 4, label: '处理方式', displayWidth: 10, lookup:'dsHandleMethod', required:true},
	    { name: 'nextHandler', type: 'N', length: 11, label: '转发对象', displayWidth: 10, lookup:'dsUserEx', readOnly: true},
		{ name: 'handleContent', type: 'S', length: 500, label: '处理内容', displayWidht: 30}
	];
	DataSet.dsHandle = jslet.data.createDataset('dsHandle', handleFldCfg);
	
	//处理详情
	var handleDetailFldCfg = [
	    { name: 'handler', type: 'N', length: 11, label: '处理人', displayWidth: 10, lookup:'dsUserEx'},
	    { name: 'handleTime', type: 'D', length: 18, label: '处理时间', displayFormat:'yyyy-MM-dd hh:mm:ss', displayWidth: 12},
	    { name: 'handleMethod', type: 'N', length: 4, label: '处理方式', displayWidth: 10, lookup:'dsHandleMethod'},
	    { name: 'handleContent', type: 'S', length: 33, label: '处理内容', displayWidht: 30},
	    { name: 'nextHandler', type: 'N', length: 11, label: '转发对象', displayWidth: 10, lookup:'dsUserEx'}
	];
	DataSet.dsHandleDetail = jslet.data.createDataset('dsHandleDetail', handleDetailFldCfg);
	
	module.exports = DataSet;
});