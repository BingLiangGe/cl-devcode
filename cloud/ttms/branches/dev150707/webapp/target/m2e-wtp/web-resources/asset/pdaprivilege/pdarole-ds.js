define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};

	
	
	var privilegeFldCfg = [
  		            { name: 'privilegeId', type: 'N', length: 12, label: '角色ID'},
  				    { name: 'privilegeCode', type: 'N', length: 2, label: '权限编号'},
  				    { name: 'privilegeName', type: 'S', length: 20, label: '权限名称'}];
	DataSet.privilegeDs = jslet.data.createDataset('privilegeDs', privilegeFldCfg, 
	    		{keyField: 'privilegeId',codeField: 'privilegeId', nameField: 'privilegeName', autoRefreshHostDataset: true});
	
	
	
	
	//定义列的表头属性
	var tblFldCfg = [
        { name: 'roleId', type: 'N', length: 12, label: '角色ID',visible:false},
	    { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false},
	    { name: 'roleName', type: 'S', length: 20, label: '角色名称',required: true, unique: true,displayWidth: 20},
	    { name: 'privilegeIds', type: 'S', label: '权限',displayWidth: 40,lookup: {dataset:"privilegeDs"}}
	]; 
	DataSet.dataDs = jslet.data.createDataset('dataDs',tblFldCfg);
	
	tblCfg = { type: "DBTable", dataset: "dataDs", hasSeqCol: false,onlySpecifiedCol: false, rowHeight:28};
	module.exports = DataSet;
});