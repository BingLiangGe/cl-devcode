/**
 * Title: 投诉类型
 * Author: Hardy.cui
 * Date: 2015-11-05
 */
 
define(function(require,exports,module){
	
	var jslet = require("jslet-ui");
	DataSet = {};

	var fldCfg = [
	    {name: 'typeId', type: 'N', length: 30, label: '类型ID', visible:false},
  		{name: 'typeCode', type: 'S', length: 30, label: '类型编号', displayWidth: 12, required:true, unique: true},
  		{name: 'typeName', type: 'S', length: 60, label: '类型名称', displayWidth: 12, required:true, unique: true},
  		{name: 'remark',   type: 'S', length: 200, label: '备注', displayWidth: 15},
  	];
	
	DataSet.complaintTypeDs = jslet.data.createDataset('complaintTypeDs', fldCfg);
	
	fldCfg = [
		{name: 'typeName', type: 'S', length: 60, label: '类型名称', displayWidth: 8},
	];
  	DataSet.typeCriteria = jslet.data.createDataset('typeCriteria', fldCfg);
	
	module.exports = DataSet;
});