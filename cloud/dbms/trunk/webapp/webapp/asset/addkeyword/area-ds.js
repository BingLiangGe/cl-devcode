define(function(require,exports,module){
	var $ = require("$");
	var Cache = require("bizcommon").bizcache;
	
	var DataSet = {};
	
	/**
	 * 省份字段
	 */
	var provinceFldCfg = [{ name:'areaCode', type:'S', label:'省份编号', displayWidth:8},
					 { name:'areaName', type:'S', label:'省份', displayWidth:10},
					 { name:'parentAreaCode', type:'S', label:'国家编号', displayWidth:10,visible:false},
					 { name:'tenantId', type:'N', label:'租户Id', displayWidth:10,visible:false}];
	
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
	// 查询条件专用
	DataSet.criteriaProvinceDs = jslet.data.createDataset('criteriaProvinceDs', provinceFldCfg, areaSetting);
	DataSet.criteriaCityDs = jslet.data.createDataset('criteriaCityDs', cityFldCfg, areaSetting);
	DataSet.criteriaDistrictDs = jslet.data.createDataset('criteriaDistrictDs', districtFldCfg, areaSetting);
	
	//省市区
	Cache.queryData('view_province').done(function(data){
		if(data){
			DataSet.provinceDs.dataList(data);
			//查询条件专用
			DataSet.criteriaProvinceDs.dataList(data);
		}
	});
	//市
	Cache.queryData('view_city').done(function(data){
		if(data){
			DataSet.cityDs.autoRefreshHostDataset(false)
			DataSet.cityDs.dataList(data);
			DataSet.cityDs.fixedFilter('false');
			DataSet.cityDs.filtered(true)
			//查询条件专用
			DataSet.criteriaCityDs.dataList(data);
		}
	});
	//区
	Cache.queryData('view_district').done(function(data){
		if(data){
			DataSet.districtDs.autoRefreshHostDataset(false);
			DataSet.districtDs.dataList(data);
			DataSet.districtDs.fixedFilter('false');
			DataSet.districtDs.filtered(true);

			//查询条件专用
			DataSet.criteriaDistrictDs.dataList(data);
		}
	});
	module.exports = DataSet;
});