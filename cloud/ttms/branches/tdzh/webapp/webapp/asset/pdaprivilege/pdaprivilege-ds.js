define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};

	//定义列的表头属性
	var tblFldCfg = [
        { name: 'privilegeId', type: 'N', length: 12, label: '角色ID',visible:false},
	    { name: 'privilegeCode', type: 'N', length: 2, label: '权限编号',required: true, unique: true,displayWidth: 12},
	    { name: 'privilegeName', type: 'S', length: 40, label: '权限名称',required: true, unique: true,displayWidth: 25}
	]; 
	DataSet.dataDs = jslet.data.createDataset('dataDs',tblFldCfg);
	module.exports = DataSet;
});