/**
 * Title: branchquery
 * Author: Summer.Wu
 * Date: 2015-04-28
 * */
define(function(require,exports,module){
	var jslet = require("jslet-ui"),
	    fldCfg=[],// 定义dataset结构对象
	    DataSet = {};// 定义数据集对象
	
	var Cache = require("bizcache");
	var tenantId = sessionStorage.getItem('tenantId');
	
	// 网点数据集
	var fldCfg = [
		  { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	      { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10},
	      { name: 'tenantId', type: 'N', length: 10, label: '租户ID', visible:false},
	];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName'});
	Cache.queryData("pub_branch").done(function(data){
		DataSet.branchDs.dataList(data);
//		DataSet.branchDs.fixedFilter('[tenantId] == "'+tenantId+'"');
//		DataSet.branchDs.filtered(true);
    });
	
	//公司区域缓存数据
	fldCfg =[  { name: 'areaCode', type: 'S', length: 30,displayWidth:10, required:true, label: '区域编码'},
	           { name: 'areaName', type: 'S', length: 60,displayWidth:12,required : true, label: '区域名称'},
	           { name: 'tenantId', type: 'N', length: 10, label: '租户ID', visible:false},
	];
	DataSet.dsCompanyAreaCache = jslet.data.createDataset('dsCompanyArea',fldCfg,
			{keyField: 'areaCode',codeField: 'areaCode', nameField: 'areaName', 
	     autoRefreshHostDataset: true});
	Cache.queryData("pub_companyarea").done(function(data){
		if(data){
			DataSet.dsCompanyAreaCache.dataList(data);
//			DataSet.dsCompanyAreaCache.fixedFilter('[tenantId] == "'+tenantId+'"');
//			DataSet.dsCompanyAreaCache.filtered(true);
		}
	});
	
	// pub_branch - 网点 - 网点类型下拉框数据集
	DataSet.dsBranchType = jslet.data.createEnumDataset('dsBranchType', {'1':'总部','2':'中心','3':'一级网点','4':'二级网点','9':'同行'});
	
	// pub_branch - 网点 - 管理方式下拉框数据集
	DataSet.dsManageMode = jslet.data.createEnumDataset('dsManageMode', {'1':'直营','2':'加盟'});
	
	// pub_branch - 网点 - 配载权限下拉框数据集
	DataSet.dsStowageRights = jslet.data.createEnumDataset('dsStowageRights', {'1':'短驳','2':'干线'});
	
	// pub_branch - 网点 - 是否到付下拉框数据集
	DataSet.dsIsFreightCollect = jslet.data.createEnumDataset('dsIsFreightCollect', {'1':'支持到付','0':'不支持'});
	
	// pub_branch - 网点 - 是否代收货款下拉框数据集
	DataSet.dsIsPaymentCollect = jslet.data.createEnumDataset('dsIsPaymentCollect', {'1':'是','0':'否'});
	
	// pub_branch - 网点 - 是否财务中心下拉框数据集
	DataSet.dsIsSettlementCenter = jslet.data.createEnumDataset('dsIsSettlementCenter', {'1':'是','0':'否'});
	
	// pub_branch - 网点 - 是否启用
	DataSet.dsIsEnabled = jslet.data.createEnumDataset('dsIsEnabled', {'1':'已启用','0':'未启用'});
	
	fldCfg =[
	         { name: 'currencyId', type: 'N', length: 10, label: '币种ID',visible : true}, 
	         { name: 'tenantId', type: 'N', length: 10, label: '租户Id',visible : false},   
	         { name: 'currencyName', type: 'S', length: 10, label: '币种名称',visible : true}, 
	];
	DataSet.dsCurrency = jslet.data.createDataset('dsCurrency',fldCfg, 
			{keyField: 'currencyId',codeField: 'currencyId', nameField: 'currencyName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_currency").done(function(data){
    	if(data){
    		DataSet.dsCurrency.dataList(data);
//    		DataSet.dsCurrency.fixedFilter('[tenantId] == "'+tenantId+'"');
//			DataSet.dsCurrency.filtered(true);
    	}
    });
	
	//本网点及子网点信息
	fldCfg =[  
	           { name: 'tenantId', type: 'N', length: 10, label: '租户Id',visible : false},    
	           { name: 'branchCode', type: 'S', length: 30, displayWidth:10, label: '网点编码',visible : true},
	           { name: 'parentBranch', type: 'S', length: 30, displayWidth:10, label: '上级网点',visible : true, lookup:{"dataset":"branchDs"}},
	           { name: 'branchName', type: 'S', length: 60, displayWidth:10, label: '网点名称',visible : true},
	           { name: 'branchType', type: 'N', length: 4, displayWidth:6, label: '网点类型',visible : true, lookup:{"dataset":"dsBranchType"}},
	           { name: 'isSettlementCenter', type: 'N', length: 4, displayWidth:4, label: '是否财务中心',visible : true, lookup:{"dataset":"dsIsSettlementCenter"}},
	           { name: 'settlementCenter', type: 'S', length: 30, displayWidth:10, label: '所属财务中心',visible : true, lookup:{"dataset":"branchDs"}},
	           { name: 'largeArea', type: 'S', length: 30, displayWidth:10, label: '大区',visible : true, lookup:{"dataset":"dsCompanyArea"}},
	           { name: 'province', type: 'S', length: 30, displayWidth:10, label: '省',visible : true, lookup:{"dataset":"dsCompanyArea"}},
	           { name: 'area', type: 'S', length: 30, displayWidth:10, label: '片区',visible : true, lookup:{"dataset":"dsCompanyArea"}},
	           { name: 'city', type: 'S', length: 30, displayWidth:10, label: '地级市',visible : true, lookup:{"dataset":"dsCompanyArea"}},
	           { name: 'district', type: 'S', length: 30, displayWidth:10, label: '区县',visible : true, lookup:{"dataset":"dsCompanyArea"}},
	           { name: 'manageMode', type: 'N', length: 4, displayWidth:4, label: '管理方式',visible : true, lookup:{"dataset":"dsManageMode"}},
	           { name: 'stowageRights', type: 'N', length: 4, displayWidth:10, label: '配载权限',visible : true, lookup:{"dataset":"dsStowageRights"}},
	           { name: 'currencyId', type: 'N', length: 11, displayWidth:10, label: '币种id',visible : true, lookup:{"dataset":"dsCurrency"}},
	           { name: 'address', type: 'S', length: 200, displayWidth:15, label: '详细地址',visible : true},
	           { name: 'chief', type: 'S', length: 30, displayWidth:10, label: '负责人',visible : true},
	           { name: 'chiefTel', type: 'S', length: 60, displayWidth:10, label: '负责人电话',visible : true},
	           { name: 'serviceTel', type: 'S', length: 60, displayWidth:10, label: '客服电话',visible : true},
	           { name: 'transferPwd', type: 'S', length: 100, displayWidth:10, label: '转账密码',visible : true},
	           { name: 'isFreightCollect', type: 'N', length: 4, displayWidth:6, label: '是否到付',visible : true, lookup:{"dataset":"dsIsFreightCollect"}},
	           { name: 'isPaymentCollect', type: 'N', length: 4, displayWidth:10, label: '代收货款',visible : true, lookup:{"dataset":"dsIsPaymentCollect"}},
	           { name: 'paymentCollectLimit', type: 'N', scale:2, displayWidth:10, label: '代收金额额度',visible : true},
	           { name: 'dispatchRange', type: 'S', length: 2000, displayWidth:10, label: '送货范围',visible : true},
	           { name: 'remark', type: 'S', length: 200, displayWidth:10, label: '备注',visible : true},
	           { name: 'isEnabled', type: 'N', length: 4, displayWidth:10, label: '是否启用',visible : true, lookup:{"dataset":"dsIsEnabled"}},
	           { name: 'innerCode', type: 'S', length: 20, displayWidth:10, label: '内部编码',visible : true}
	];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',fldCfg, 
			{keyField: 'branchCode',codeField: 'branchCode', nameField: 'branchName', parentField: 'parentBranch',
			 autoRefreshHostDataset: true});
	
	//本网点及子网点信息
	fldCfg =[  
	           { name: 'branchCode', type: 'S', length: 30, displayWidth:10, label: '网点编码',visible : true},
	           { name: 'branchName', type: 'S', length: 60, displayWidth:10, label: '网点名称',visible : true},
	           { name: 'branchType', type: 'N', length: 4, displayWidth:6, label: '网点类型',visible : true, lookup:{"dataset":"dsBranchType"}},
	           { name: 'manageMode', type: 'N', length: 4, displayWidth:4, label: '管理方式',visible : true, lookup:{"dataset":"dsManageMode"}},
	           { name: 'isEnabled', type: 'N', length: 4, displayWidth:10, label: '是否启用',visible : true, lookup:{"dataset":"dsIsEnabled"}}
	];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',fldCfg);
	
	module.exports = DataSet;
});	

