/**
 * Title: problemAdd 
 * Author: tenny.peng 
 * Date: 2015-10-22
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = require('./problembase-ds');
	
	// 定义问题反馈对象属性
	var problemAddFldCfg = [
        { name: 'questionId', type: 'N', length: 11, label: '问题id', displayWidth: 10, visible: false},
		{ name: 'tenantId', type: 'N', length: 30, label: '租户', displayWidth: 10, editControl:{'type': 'DBAutoComplete'}, lookup:'dsTenant', required:true},
		{ name: 'productCode', type: 'S', length: 30, label: '产品', displayWidth: 10, lookup:{dataset:'dsProduct'}, nullText: '--请选择--', required:true},
		{ name: 'topMenuCode', type: 'S', length: 30, label: '模块', displayWidth: 10, lookup:{dataset:'dsTopMenu'}, nullText: '--请选择--'},
		{ name: 'menuCode', type: 'S', length: 30, label: '菜单项', displayWidth: 10, lookup:{dataset:'dsMenu'}, nullText: '--请选择--'},
		{ name: 'questionType', type: 'N', length: 4, label: '问题类型', displayWidth: 10, lookup:{dataset:'dsQuestionType'}, nullText: '--请选择--'},
		{ name: 'questionerId', type: 'S', length: 30, label: '提出人ID', lookupSource: "dsUser", editControl: "DBAutoComplete", displayWidth: 12, visible:false, lookupParam: {"returnFieldMap":{"questioner": "userName"}}},
		{ name: 'questioner', type: 'S', length: 30, label: '提出人', displayWidth: 10, editControl: {"type": "DBAutoComplete","lookupField": "questionerId"}},
		{ name: 'proposeTime', type: 'D', length: 19, label: '提出时间', displayFormat:'yyyy-MM-dd hh:mm:ss', displayWidth: 10, displayHeight: 200},
		{ name: 'questionerTel', type: 'S', length: 11, label: '提出人电话', displayWidth: 10, regularExpr:/^[0-9\(\),/|\-]{0,30}$/, regularMessage:'电话号码格式不正确'},
		{ name: 'questionContent', type: 'S',  length: 500, label: '问题描述', displayWidth: 300,required: true}
	];
	// 创建表的数据集
	DataSet.dsProblemAdd = jslet.data.createDataset('dsProblemAdd', problemAddFldCfg);
	
	module.exports = DataSet;
});