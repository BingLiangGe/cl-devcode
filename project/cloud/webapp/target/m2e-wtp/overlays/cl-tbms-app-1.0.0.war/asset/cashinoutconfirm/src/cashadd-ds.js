define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Clui = require('clui');
		
	// 定义数据集对象
	var DataSet = {};
	
	//定义操作人员的表头属性
    var userFldCfg = [
      	{ name: 'userId', type: 'S', length: 10, label: '操作员ID', displayWidth: 10, visible : false},
      	{ name: 'userCode', type: 'S', length: 30, label: '操作员编码', displayWidth: 10},
      	{ name: 'userName', type: 'S', length: 30, label: '操作员名称', displayWidth: 10}
	]; 
	DataSet.dsUser = jslet.data.createDataset('dsUser', userFldCfg, {keyField: 'userId', codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset : false});
	
	//定义经手人员的表头属性
    var staffFldCfg = [
      	{ name: 'staffId', type: 'S', length: 10, label: '经手人ID', displayWidth: 10, visible : false},
      	{ name: 'staffCode', type: 'S', length: 30, label: '经手人编码', displayWidth: 10},
      	{ name: 'staffName', type: 'S', length: 30, label: '经手人名称', displayWidth: 10}
	]; 
	DataSet.dsStaff = jslet.data.createDataset('dsStaff', staffFldCfg, {keyField: 'staffId', codeField: 'staffCode', nameField: 'staffName', autoRefreshHostDataset : false})
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
      	{ name: 'confirmType', type: 'S', length: 10, label: '确认类型', displayWidth: 10, visible : false},
      	{ name: 'costItem', type: 'S', length: 100, label: '费用名称', displayWidth: 10},
	   	{ name: 'createTime', type: 'D', label: '日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10,required: true},
	   	{ name: 'staffId', type: 'N', length: 4, label: '经手人',lookup: {dataset:"dsStaff"}, editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetStaffFilterField"},displayWidth: 10}
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', criteriaFldCfg, {autoRefreshHostDataset : false});

	//定义列的表头属性 
	var cashInOutFldCfg = [
 	    { name: 'costItem', type: 'S', length: 100, label: '费用名称', displayWidth: 15, required: true},
 	    { name: 'amount', type: 'N', length: 10, scale:2, label: '金额', displayWidth: 10, required: true},
 	    { name: 'staffId', type: 'N', length: 4, label: '经手人',lookup: {dataset:"dsStaff"}, editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetStaffFilterField"}, displayWidth: 12, required: true},
 	    { name: 'creator', type: 'N', length: 4, label: '操作人员',lookup: {dataset:"dsUser"}, editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetUserFilterField"}, displayWidth: 12},
 	    { name: 'createTime', type: 'D', label: '日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, required: true},
 	    { name: 'remark', type: 'S', label: '备注' ,length : 200, displayWidth: 15, editControl: {"type": "DBTextarea"}}
	]; 
	DataSet.dsCashInOut = jslet.data.createDataset('dsCashInOut', cashInOutFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});