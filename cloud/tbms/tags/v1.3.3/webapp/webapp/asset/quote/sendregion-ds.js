/**
 * Title:寄件区域维护
 * Author: Summer.Wu
 * Date: 2015-04-08
 */
define(function(require,exports,module){
	
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Cache = require("common").bizcache,
		DataSet = {},
		fld = [];//定义dataset结构对象;
	
	//网点
	fld = [ 
		         {name : 'branchCode',type : 'S',length : 10,label : '网点编号'},
		         {name : 'branchName',type : 'S',length : 10,label : '网点名称'}, 
		         {name : 'parentBranch',type : 'S',length : 10,label : '上级网点', visible:false}, 
	];
		
	DataSet.dsBranch = new jslet.data.createDataset('dsBranch', fld,
			     {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', parentField: 'parentBranch',autoRefreshHostDataset: true}
	);
	Cache.queryData("pub_branch").done(function(data){
				function buildTree(parentBranch){
					for(var i=0;i<data.length;i++){
						var obj = data[i];
						if(obj.isEnabled == 1){	//只能选择启用的网点
							var branchCode = obj.branchCode;
							var pBranch = obj.parentBranch;
							if(!pBranch){	//当不设置父节点的时候，pBranch 就为undefined，所以这个判断统一处理成""
								pBranch = "";
							}
							if(parentBranch == pBranch){
								DataSet.dsBranch.insertRecord();
								DataSet.dsBranch.setFieldValue('branchCode',obj.branchCode);
								DataSet.dsBranch.setFieldValue('parentBranch',obj.parentBranch);
								DataSet.dsBranch.setFieldValue('branchName',obj.branchName);
								buildTree(branchCode);
							}
						}
					}
				};
				buildTree("");
    });
	
	//目的地查询
	fld = [
	       { name: 'destination', type: 'S', length: 10,label: '网点名称',lookup: {dataset:"dsBranch"}, editControl: {"type": "DBAutoComplete", "onGetFilterField":"doGetFilterByBranch"}},
	];
	
	DataSet.destinationQueryDs = new jslet.data.createDataset('destinationQueryDs', fld);
	
	// 将寄件区域中的成员变量转为NAME或者Code
    window.destinationRegionValueConverter = {
		textToValue: function(fldObj, inputText) {
			var names = inputText.split(','), name, code, codes = [];
			for(var i = 0, len = names.length; i < len; i++) {
				var name = names[i];
				if(DataSet.dsBranch.findByField('branchName', name)) {
					code = DataSet.dsBranch.getFieldValue('branchCode');
					codes.push(code);
				}
			}
			var value = codes.join(',');
			return value;
		},
		
		valueToText: function(fldObj, value, isEditing) {
			var names = value.split(','), name, code, codes = [];
			for(var i = 0, len = names.length; i < len; i++) {
				var name = names[i];
				if(DataSet.dsBranch.findByField('branchCode', name)) {
					code = DataSet.dsBranch.getFieldValue('branchName');
					codes.push(code);
				}
			}
			var values = codes.join(',');
			return values;
		}
	};
	
	//区域组明细
	fld = [
	       {name: 'regionId', type: 'N', label: "区域组ID", visible :false},
	       {name: 'regionName', type: 'S', diplayWidth: 8, label: "区域组", required : true},
	       {name: 'tenantId', type: 'S', label: "租户ID", diplayWidth: 5, visible: false},
	       {name: 'branchCode', type: 'S', label: "网点", diplayWidth: 5, visible: false, lookup:{dataset:"dsBranch"}},
	       {name: 'destinationCode', type: 'S',label: "成员名称", diplayWidth: 30, length: 68, lookup: {dataset:"dsBranch", onlyLeafLevel:false} , valueStyle: 2 },
	       {name: 'destination', type: 'S',label: "成员名称", diplayWidth: 30, length: 68, customValueConverter: destinationRegionValueConverter},
	];
	DataSet.regionDs = new jslet.data.createDataset('regionDs', fld);
	
	DataSet.regionDs.AFTERSCROLL
	
	module.exports = DataSet;
});