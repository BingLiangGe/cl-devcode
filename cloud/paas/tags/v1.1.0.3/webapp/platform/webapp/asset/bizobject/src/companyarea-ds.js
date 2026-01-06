/**
 * Title: companyarea
 * Author: Summer.Wu
 * Date: 2015-04-22
 * */
define(function(require,exports,module){
	var jslet = require("jslet-ui"),
	    fldCfg=[],// 定义dataset结构对象
	    DataSet = {};// 定义数据集对象
	
	var Cache = require("bizcache");
	var tenantId = sessionStorage.getItem('tenantId');
	
	Synchronizer = require("synchronizer");//引入同步器
	
	  // 加载同步器
	synchronizer = new Synchronizer(1);
	
	DataSet.dsAreaLevel = jslet.data.createEnumDataset('dsAreaLevel','10:国家,15:大区,20:省\\直辖市\\自治区\\州(国外),25:片区,30:地级市\\自治州,40:区\\县,50:乡\\镇\\街道');
	
	//公司区域缓存数据
	fldCfg =[  { name: 'areaCode', type: 'S', length: 30,displayWidth:10, required:true, label: '区域编码'},
	           { name: 'areaName', type: 'S', length: 60,displayWidth:12,required : true, label: '区域名称'},
	           { name: 'areaLevel', type: 'S', length: 2, displayWidth:8,label: '区域等级',visible:false},
	           { name: 'tenantId', type: 'N', length: 10, label: '租户ID', visible:false},
	];
	DataSet.dsCompanyAreaCache = jslet.data.createDataset('dsCompanyAreaCache',fldCfg,
			{keyField: 'areaCode',codeField: 'areaCode', nameField: 'areaName', 
	     autoRefreshHostDataset: true});
	Cache.queryData("pub_companyarea").done(function(data){
		if(data){
			DataSet.dsCompanyAreaCache.dataList(data);
			DataSet.dsCompanyAreaCache.fixedFilter('[tenantId] == "'+tenantId+'"');
			DataSet.dsCompanyAreaCache.filtered(true);
			synchronizer.endTask();
		}
	});

	
	//公司区域
	fldCfg =[  { name: 'areaCode', type: 'S', length: 30,displayWidth:10, required:true, label: '区域编码'},
	           { name: 'areaName', type: 'S', length: 60,displayWidth:12,required : true, label: '区域名称'},
	           { name: 'tenantId', type: 'N', length: 10, label: '租户ID', visible:false},
	           { name: 'areaLevel', type: 'S', length: 2, displayWidth:8,label: '区域等级',  required:true, lookup: {dataset:"dsAreaLevel"},editControl: {"type": "DBAutoComplete"}},
	           { name: 'parentArea', type: 'S', length: 30,displayWidth:10, label: '上级区域', lookup: {dataset:"dsCompanyAreaCache"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetCompanyAreaFilterField"}},
	           { name: 'remark', type: 'S', length: 200,displayWidth:15, label: '备注'}
	];
	DataSet.dsCompanyArea = jslet.data.createDataset('dsCompanyArea',fldCfg,
			{keyField: 'areaCode',codeField: 'areaCode', nameField: 'areaName',parentField:'parentArea', 
	     autoRefreshHostDataset: true});
	
//	//公司区域下载模板
//	fldCfg =[  { name: 'areaCode', type: 'S', length: 30,displayWidth:10, label: '区域编码'},
//	           { name: 'areaName', type: 'S', length: 60,displayWidth:12,label: '区域名称'},
//	           { name: 'areaLevel', type: 'S', length: 2, displayWidth:8,label: '区域等级'},
//	           { name: 'parentArea', type: 'S', length: 30,displayWidth:10, label: '上级区域'},
//	           { name: 'remark', type: 'S', length: 200,displayWidth:15, label: '备注'}
//	];
//	DataSet.dsCompanyAreaTemplate = jslet.data.createDataset('dsCompanyAreaTemplate',fldCfg,
//			{keyField: 'areaCode',codeField: 'areaCode', nameField: 'areaName',parentField:'parentArea', 
//	     autoRefreshHostDataset: true});
//	var data = [{areaCode: '86',areaName :'中国' , areaLevel : '10' , parentArea : '' , remark : '区域编号(数字)'},
//	            {areaCode: '8601',areaName :'华东' , areaLevel : '15' , parentArea : '86' , remark : '上级区域（上级区域的编号)'},
//				{areaCode: '860101',areaName :'上海直辖市' , areaLevel : '20' , parentArea : '8601' , remark : '区域名称(同一父级区域下的区域名称禁止重复)'},
//				{areaCode: '86010101',areaName :'上海片区' , areaLevel : '25' , parentArea : '8601' , remark : '区域等级(可选值：10-国家； 15-大区； 20-省\直辖市\自治区\州（国外）； 25-片区； 30-地级市\自治州；  40-区\县； 50-乡\镇\街道)'},
//	];
//	DataSet.dsCompanyAreaTemplate.dataList(data);
	
	module.exports = DataSet;
});