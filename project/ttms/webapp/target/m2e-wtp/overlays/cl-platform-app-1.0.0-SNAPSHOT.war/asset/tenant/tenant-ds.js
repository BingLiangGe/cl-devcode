define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
	// 定义数据集对象
	var DataSet = {};
	
	// 租户状态下拉框数据集
	DataSet.dsStatus = jslet.data.createEnumDataset('dsStatus','0:正常,1:欠费,9:注销');
	
	// 租户 购买 产品 状态 数据集
	DataSet.dsproductStatus = jslet.data.createEnumDataset('dsproductStatus','0:停用,1:开启');
	
	// 省份下拉框数据集
	var provinceFldCfg =[{ name: 'areaCode', type: 'S', length: 30},{ name: 'areaName', type: 'S', length: 60}];
	DataSet.dsProvince = jslet.data.createDataset('dsProvince', provinceFldCfg, {keyField: 'areaCode', codeField: 'areaCode', nameField: 'areaName', autoRefreshHostDataset:true});
	
	// 城市下拉框数据集
	var cityFldCfg =[{ name: 'areaCode', type: 'S', length: 30},
	                 { name: 'parentAreaCode', type: 'S', length: 30},
	                 { name: 'areaName', type: 'S', length: 60}];
	DataSet.dsCity = jslet.data.createDataset('dsCity', cityFldCfg, {keyField: 'areaCode', codeField: 'areaCode', nameField: 'areaName', autoRefreshHostDataset:true});
	
	//定义列的表头属性
	var tenantFldCfg = [
		{ name: 'tenantId', type: 'N', length: 6, label: '公司ID', visible:false},
	   	{ name: 'tenantCode', type: 'S', length: 50,required: true, unique: true, label: '公司编号',displayWidth: 8},
	   	{ name: 'tenantShortCode', type: 'S', length: 10,required: true, unique: true, label: '租户代号', displayWidth: 10,regularExpr:/^[A-Za-z0-9]+$/, regularMessage:'租户代号仅字母或数字组成！', tip:'租户代号为10位以内，仅字母或数字组成'},
	   	{ name: 'tenantName', type: 'S', length: 200,required: true, unique: true, label: '公司名称', displayWidth: 10},
	   	{ name: 'shortName', type: 'S', length: 50,required: true, unique: true, label: '公司简称', displayWidth: 8},
	   	{ name: 'startDate', type: 'D', length: 19, label: '开始时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	   	{ name: 'endDate', type: 'D', length: 19, label: '结束时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	   	{ name: 'status', type: 'N', length: 4,label: '状态',lookup: {dataset:"dsStatus"}, required:true, displayWidth: 6},
	   	{ name: 'contactman', type: 'S', length: 100, label: '联系人', displayWidth: 6},
	   	{ name: 'legalPerson', type: 'S', length: 60, label: '法人代表', displayWidth: 6},
	   	{ name: 'officePhone', type: 'S', length: 45, label: '办公电话', displayWidth: 10, required: true,regularExpr:/^[0-9\(\),/|\-]{0,45}$/, regularMessage:'办公电话格式不正确'},
	   	{ name: 'email', type: 'S', length: 45, label: 'Email',required: true, displayWidth: 12, regularExpr:/^[A-Z_a-z0-9-\.]+@([A-Z_a-z0-9-]+\.)+[a-z0-9A-Z]{2,4}$/, regularMessage:'Email格式不正确'},
	   	{ name: 'province', type: 'S', length: 30, label: '省份', displayWidth: 6, lookup: {dataset:"dsProvince"}},
	   	{ name: 'city', type: 'S', length: 30, label: '城市', displayWidth: 6, lookup: {dataset:"dsCity"}},
	   	{ name: 'registedAddress', type: 'S', length: 200, label: '注册地址',displayWidth: 10},
	   	{ name: 'officeAddress', type: 'S', length: 200, label: '办公地址', displayWidth: 10},
	   	{ name: 'address', type: 'S', length: 200, label: '地址', displayWidth: 12},
	   	{ name: 'remark', type: 'S', length: 200, label: '备注信息', displayWidth: 12},
	   	{ name: 'tenantProductList', type: 'V', subDataset: 'dsProduct', visible:false}
	]; 
	DataSet.dsTenant = jslet.data.createDataset('dsTenant',tenantFldCfg);
	
	//定义租户购买产品
	var productFldCfg = [		
        { name: 'tenantId', type: 'N', length: 50, label: '租户ID', displayWidth: 12, visible:false},
	   	{ name: 'productCode', type: 'S', length: 50, label: '产品编号', displayWidth: 12, readOnly:true},
	   	{ name: 'productName', type: 'S', length: 50, label: '产品名称', displayWidth: 12, readOnly:true},
	   	{ name: 'remark', type: 'S', length: 50, label: '产品备注', displayWidth: 12, readOnly:true, visible:false},
	   	{ name: 'state', type: 'N', length: 50, label: '产 品状态', displayWidth: 12, lookup: {dataset:"dsproductStatus"}, required:true, readOnly:false},	 
	   	{ name: 'startDate', type: 'D', length: 19, label: '产品开始时间', displayWidth: 19, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	   	{ name: 'endDate', type: 'D', length: 19, label: '产品结束时间', displayWidth: 19, displayFormat:'yyyy-MM-dd hh:mm:ss'}
	    //	{ name: 'selectedState', type: 'N', length: 50, label: '选择状态', displayWidth: 12} 
	]; 
	DataSet.dsProduct = jslet.data.createDataset('dsProduct',productFldCfg);	
	        		
	module.exports = DataSet;
});