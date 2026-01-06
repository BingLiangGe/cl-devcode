define(function(require,exports,module){
	var $ = require("$");
	var Synchronizer = require("common").synchronizer;
	var Cache = require("bizcommon").bizcache;
	
	var DataSet = {};
	
	//注册同步器(柜台到件扫描所用，防止基础数据还没从缓存取时作查询)
	DataSet.synchronizer = new Synchronizer(7);
	
	/**
	 * 省份字段
	 */
	var provinceFldCfg = [{ name:'areaCode', type:'N', label:'省份编号', displayWidth:10},
					 { name:'areaName', type:'S', label:'省份', displayWidth:10},
					 { name:'parentAreaCode', type:'S', label:'国家编号', displayWidth:10},
					 { name:'tenantId', type:'N', label:'租户Id', displayWidth:10}];
	
	/**
	 * 市字段
	 */
	var cityFldCfg = $.extend(true,[], provinceFldCfg ,[{label:'城市编号'},{ label:'城市'},{ label:'上级编号'},{ label:'租户Id'}]);
	
	/**
	 * 区县字段
	 */
	var districtFldCfg = $.extend(true,[], provinceFldCfg ,[{label:'县区编号'},{ label:'县区'},{ label:'上级编号'},{ label:'租户Id'}]);
	
	
	var areaSetting = {keyField: 'areaCode', codeField: 'areaCode', nameField: 'areaName', autoRefreshHostDataset:true};
	// 省份
	DataSet.provinceDs = jslet.data.createDataset('provinceDs', provinceFldCfg, areaSetting);
	DataSet.cityDs = jslet.data.createDataset('cityDs', cityFldCfg, areaSetting);
	DataSet.districtDs = jslet.data.createDataset('districtDs', districtFldCfg, areaSetting);
	//省市区
	Cache.queryData('view_province').done(function(data){
		if(data){
			DataSet.provinceDs.dataList(data);
		}
		DataSet.synchronizer.endTask();
	});
	//市
	Cache.queryData('view_city').done(function(data){
		if(data){
			DataSet.cityDs.dataList(data);
		}
		DataSet.synchronizer.endTask();
	});
	//区
	Cache.queryData('view_district').done(function(data){
		if(data){
			DataSet.districtDs.dataList(data);
		}
		DataSet.synchronizer.endTask();
	});
	module.exports = DataSet;
});