/**
 * Title:客户组维护
 * Author: wolf.lang
 * Date: 2015-04-08
 */
define(function(require,exports,module){
	
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Cache = require("bizcommon").bizcache;
		var BizCommonUtils = require("bizcommon").bizutils;
		DataSet = {},
		fld = [];//定义dataset结构对象;
		var Utils = require('common').utils;
		var user = Utils.getUser();
	// 登录网点所定义的客户
	var customerFldCfg = [{name : 'customerId',type : 'N',length : 11,label : '客户ID', visible: false}, 
	 	                {name : 'customerCode',type : 'S',length : 30,label : '客户编码', displayWidth:10}, 
		                {name : 'customerName',type : 'S',length : 30,label : '客户名称', displayWidth:10},
		                {name : 'branchCode',type : 'S',length : 30,label : '所属网点', visible: false}
	];
	DataSet.dsCustomer = jslet.data.createDataset('pub_customer', customerFldCfg, 
			{keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	// 客户数据过滤 获得本网点及下属网点客户
	Cache.queryData("pub_customer").done(function(customers){
		Cache.queryData("pub_branch").done(function(branchs){
			DataSet.dsCustomer.dataList(BizCommonUtils.filterByInnerCode(customers, branchs,user.innerCode));
		});
    });	
	//客户查询
	fld = [
	       { name: 'customerName', type: 'S', label: '客户名称', displayWidth: 10,lookup:{"dataset":"pub_customer"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetCustomerFilterField"}}
	];
	DataSet.customerDs = new jslet.data.createDataset('customerDs', fld);

	// 将客户组中的成员变量转为NAME或者Code
    window.customersValueConverter = {
		textToValue: function(fldObj, inputText) {
			var names = inputText.split(','), name, code, codes = [];
			for(var i = 0, len = names.length; i < len; i++) {
				var name = names[i];
				if(DataSet.dsCustomer.findByField('customerName', name)) {
					code = DataSet.dsCustomer.getFieldValue('customerId');
					codes.push(code);
				}
			}
			var value = codes.join(',');
			return value;
		},
		
		valueToText: function(fldObj, value, isEditing) {
			if(value.indexOf(",") == -1){
				value += ",";
			}
			var names = value.split(','), name, code, codes = [];
			for(var i = 0, len = names.length; i < len; i++) {
				var name = names[i];
				if(DataSet.dsCustomer.findByField('customerId', name)) {
					code = DataSet.dsCustomer.getFieldValue('customerName');
					codes.push(code);
				}
			}
			var values = codes.join(',');
			return values;
		}
	};
	
	//客户组信息
	fld = [
	       {name: 'groupId', type: 'N', visible:false},
	       {name: 'groupName', type: 'S', diplayWidth: 5,  label: "客户组名", required : true, unique: true},
	       {name: 'customerName', type: 'S',label: "成员名称", diplayWidth: 30, length: 68, lookup: {dataset:"pub_customer"} , valueStyle: 2 },
	       {name: 'customer', type: 'S',label: "成员名称", diplayWidth: 30, length: 68, customValueConverter: customersValueConverter},
	];
	DataSet.groupDs = new jslet.data.createDataset('groupDs', fld);
	
	module.exports = DataSet;
});