/**
 * Title: destination
 * Author: Summer.Wu
 * Date: 2015-04-22
 * */
define(function(require,exports,module){
	var jslet = require("jslet-ui"),
	    fldCfg=[],// 定义dataset结构对象
	    DataSet = {};// 定义数据集对象
	
	//省信息
	fldCfg =[  { name: 'areaCode', type: 'S', length: 10, label: '区域编码'},
	           { name: 'areaName', type: 'S', length: 10, label: '区域名称'},
	];
	DataSet.dsProvince = jslet.data.createDataset('dsProvince',fldCfg, 
			{keyField: 'areaCode',codeField: 'areaName', nameField: 'areaName', 
		     autoRefreshHostDataset: true});
	
	//市信息
	fldCfg =[  { name: 'areaCode', type: 'S', length: 10, label: '区域编码'},
	           { name: 'areaName', type: 'S', length: 10, label: '区域名称'},
	           { name: 'parentAreaCode ', type: 'N', length: 10, label: '上级区域',visible : false}
	];
	DataSet.dsCity = jslet.data.createDataset('dsCity',fldCfg, 
			{keyField: 'areaCode',codeField: 'areaName', nameField: 'areaName', 
		     autoRefreshHostDataset: true});
	
	DataSet.dsCityTable = jslet.data.createDataset('dsCityTable',fldCfg, 
			{keyField: 'areaCode',codeField: 'areaName', nameField: 'areaName', 
		     autoRefreshHostDataset: true});
	
	//本网点及子网点信息
	var branchFldCfg =[  { name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
	           { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
	           { name: 'branchName', type: 'S', length: 15, label: '网点名称',visible : true},
	           { name: 'parentBranch', type: 'S', length: 15, label: '上级网点',visible : false}
	];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',branchFldCfg, 
			{keyField: 'branchCode',codeField: 'branchCode', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	
	//创建目的地
	var destinationFldCfg = [
	           { name: 'tenantId', type: 'S', length: 15, label: '租户ID',visible : false},
	           { name: 'destinationCode', type: 'S', length: 10, label: '目的地编号',visible : true},
	           { name: 'destinationName', type: 'S', length: 10, label: '目的地名称',visible : true},
	           { name: 'branchCode', type: 'S', length: 10, label: '网点编号',visible : false}
    ];
	DataSet.destinationQuery = jslet.data.createDataset('destinationQuery',destinationFldCfg, 
			{keyField: 'destinationName',codeField: 'destinationName', nameField: 'destinationName', 
		 autoRefreshHostDataset: true});
	
	//创建查询条件
	fldCfg = [
			{ name: 'destinationName', type: 'S', length: 12, label: '目的地名称', displayWidth: 8, lookup: {dataset: 'destinationQuery'}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByDestination"}},
		]
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',fldCfg);
			
	// 定义列的表头属性
	fldCfg = [
		{ name: 'tenantId', type: 'N', length: 11, label: '租户ID', displayWidth: 8,visible:false},
		{ name: 'destinationCode', type: 'S', length: 30, label: '目的地编号', displayWidth: 8, required : true},
		{ name: 'destinationName', type: 'S', length: 60, label: '目的地名称', displayWidth: 12, required : true},
		{ name: 'branchCode', type: 'S', length: 30,  label: '所属网点', displayWidth: 8 , required : true, lookup: {dataset:"dsBranch"}, 
			editControl:{"type": "DBAutoComplete", "onGetFilterField":"doGetFilterByBranch"}},
		{ name: 'province', type: 'S', length: 30,  label: '省', displayWidth: 8 , required : true,
			lookup: {dataset:"dsProvince"}, editControl: {"type": "DBAutoComplete", "onGetFilterField":"doGetFilterByCompanyArea"}},
		{ name: 'city', type: 'S', length: 30,  label: '市', displayWidth: 8 , required : true,lookup:{dataset:"dsCityTable"},
				editControl: {"type": "DBAutoComplete", "onGetFilterField":"doGetFilterByCompanyArea"}},
		{ name: 'remark', type: 'S', length: 200,  label: '备注', displayWidth: 8 },
		{ name: 'areaCode', type: 'S', length: 30, label: '区域code', displayWidth: 8,visible:false},
		{ name: 'parentArea', type: 'S', length: 30, label: '父区域code', displayWidth: 8,visible:false}
	];
	// 创建列的数据集
	DataSet.dsDestination = jslet.data.createDataset('dsDestination', fldCfg,
			{keyField: 'areaCode',codeField: 'areaCode', nameField: 'destinationName',parentField:'parentArea', 
	     autoRefreshHostDataset: true, recordClass: 'com.chenlai.cloud.paas.destination.Destination'});
	
	module.exports = DataSet;
});