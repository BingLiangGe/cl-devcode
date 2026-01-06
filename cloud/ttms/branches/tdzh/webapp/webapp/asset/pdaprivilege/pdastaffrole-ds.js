define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};

	
	
	var roleFldCfg = [
  		            { name: 'roleId', type: 'N', length: 12, label: '角色ID'},
  				    { name: 'roleName', type: 'S', length: 20, label: '角色名称'}];
	DataSet.roleDs = jslet.data.createDataset('roleDs', roleFldCfg,
	    		{keyField: 'roleName',codeField: 'roleName', nameField: 'roleName', autoRefreshHostDataset: true});
	
	
	
	DataSet.criteriaDs = jslet.data.createDataset('criteriaDs',  
									[{name : 'userCode',type : 'S',label : '用户编号/名称'},
									 {name : 'branchCode',type : 'S',label : '网点编号'}/*,
									 {name : 'roleName',type : 'S',label : '网点编号',lookup: {dataset:"roleDs"}}*/
									],
									{autoRefreshHostDataset: true});
	
	
	DataSet.editDs = DataSet.roleDs.clone('editDs', ['roleName']);
	var lkFldObj = new jslet.data.FieldLookup();
	lkFldObj.dataset('roleDs');
	DataSet.editDs.insertRecord();
	DataSet.editDs.getField('roleName').lookup(lkFldObj);
	
	//定义列的表头属性
	var tblFldCfg = [
        { name: 'userId', type: 'N', length: 12, label: '用户ID',visible:false},
        { name: 'staffId', type: 'N', length: 12, label: '员工ID',visible:false},
	    { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false},
	    { name: 'userCode', type: 'S', length: 20, label: '用户编号',displayWidth: 10,readOnly:true},
	    { name: 'userName', type: 'S', label: '用户姓名',displayWidth: 20,readOnly:true},
	    { name: 'staffCode', type: 'S', length: 20, label: '员工编号',displayWidth: 10,readOnly:true},
	    { name: 'staffName', type: 'S', label: '员工姓名',displayWidth: 20,readOnly:true},
	    { name: 'branchCode', type: 'S', label: '网点编号',displayWidth: 10,readOnly:true},
	    { name: 'roleName', type: 'S', label: '角色名称',displayWidth: 20,lookup: {dataset:"roleDs"}}
	]; 
	DataSet.dataDs = jslet.data.createDataset('dataDs',tblFldCfg, {keyField: 'userId', codeField: 'userCode', nameField: 'userName'});
	tblCfg = { type: "DBTable", dataset: "dataDs",hasSelectCol:true, hasSeqCol: false,onlySpecifiedCol: false, rowHeight:35,readOnly:false};
	module.exports = DataSet;
});