/**
 * Title:目的区域维护
 * Author: Summer.Wu
 * Date: 2015-04-02
 */
define(function(require,exports,module){
	
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Cache = require("bizcache"),
		DataSet = {},
		fld = [];//定义dataset结构对象;
	
	//目的地树结构信息
	fld = [
	       {name: 'destinationCode', type: 'S', length: 12, label: "目的地编号"},
	       {name: 'destinationName', type: 'S', length: 60, label: "目的地名称"},
	       {name : 'parentCode', type: 'S', length: 20, label: "父节点"}
	];
	DataSet.destinationTreeDs = new jslet.data.createDataset('destinationTreeDs', fld, 
			{keyField: 'destinationCode',codeField: 'destinationCode', nameField: 'destinationName', parentField: 'parentCode',autoRefreshHostDataset: true});
	
	//目的地信息
	fld = [
	       {name: 'destinationCode', type: 'S', length: 18, label: "目的地编号"},
	       {name: 'destinationName', type: 'S', length: 60, label: "目的地名称"},
	       {name: 'province', type: 'S', length: 30, label: "省"},
	       {name: 'city', type: 'S', length: 30, label: "市"},
	];
	DataSet.destinationDs = new jslet.data.createDataset('destinationDs', fld, 
		{	keyField: 'destinationCode', 
			codeField: 'destinationName', 
			nameField: 'destinationName', 
			autoRefreshHostDataset: true});
	Cache.queryData("pub_destination").done(function(data){
    	if(data){
    		DataSet.destinationDs.dataList(data);
    		var destinations = DataSet.destinationDs.dataList();
    		for(var i=0; i<destinations.length; i++){
    			var main = destinations[i];
    			DataSet.destinationTreeDs.insertRecord();
    			if(main.city != null){
    			DataSet.destinationTreeDs.setFieldValue("destinationCode",main.destinationCode);
    			DataSet.destinationTreeDs.setFieldValue("destinationName",main.destinationName);
    			DataSet.destinationTreeDs.setFieldValue("parentCode",main.city);
    			}else{
    				if(main.province != null){
    					DataSet.destinationTreeDs.setFieldValue("destinationCode",main.destinationCode);
    	    			DataSet.destinationTreeDs.setFieldValue("destinationName",main.destinationName);
    	    			DataSet.destinationTreeDs.setFieldValue("parentCode",main.province);
    				}
    			}
    		}
    	}
    });
	
	//目的地查询
	fld = [
	       { name: 'destination', type: 'S', length: 10,label: '目的地', lookup: {dataset:"destinationTreeDs"}, editControl: {"type": "DBAutoComplete", "onGetFilterField":"doGetFilterBydestination"}},
	];
	DataSet.destinationQueryDs = new jslet.data.createDataset('destinationQueryDs', fld);
	
	// 将目的区域中的目的地转为NAME或者Code
	    window.destinationRegionValueConverter = {
	        textToValue: function(fldObj, inputText) {
	            var names = inputText.split(','), name, code, codes = [];
	            for(var i = 0, len = names.length; i < len; i++) {
	                var name = names[i];
	                if(DataSet.destinationTreeDs.findByField('destinationName', name)) {
	                    code = DataSet.destinationTreeDs.getFieldValue('destinationCode');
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
	                if(DataSet.destinationTreeDs.findByField('destinationCode', name)) {
	                    code = DataSet.destinationTreeDs.getFieldValue('destinationName');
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
	       {name: 'regionName', type: 'S', diplayWidth: 8,  label: "区域组", required : true},
	       {name: 'tenantId', type: 'S', label: "租户ID", diplayWidth: 5, visible: false},
	       {name: 'destinationCode', type: 'S',label: "成员名称", diplayWidth: 30, length: 68, lookup: {dataset:"destinationTreeDs", onlyLeafLevel:false} , valueStyle: 2 },
	       {name: 'destination', type: 'S',label: "成员名称", diplayWidth: 30, length: 68, customValueConverter: destinationRegionValueConverter},
	];
	DataSet.regionDs = new jslet.data.createDataset('regionDs', fld);
	
	module.exports = DataSet;
});