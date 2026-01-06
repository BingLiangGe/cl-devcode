define(function(require,exports,module){
	var jslet = require("jslet-ui"),// 引入jslet包
		Cache = require("common").bizcache,//引入缓存包
		Clui = require('clui'),// 引入公共包
		DataSet = {},// 定义数据集对象
		tabFldCfg=[],// 定义dataset结构对象
		Utils = require("common").utils, 
		Bizutils = require("bizutils"), 
		data=[];// 定义dataset数据对象
	
	//用户信息
	var userCode = sessionStorage.getItem('userCode'),
		tenantCode = sessionStorage.getItem('tenantCode'),
		branchCode = sessionStorage.getItem('branchCode'),
		innerCode = sessionStorage.getItem('innerCode'),
		userId = sessionStorage.getItem('userId');
	
	/*-----------1.网点信息start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, displayWidth: 5, label: '网点编码'},
	           { name: 'innerCode',  type: 'S', length: 30, displayWidth: 5, label: '网点内部编码', visible: false},
	           { name: 'branchName', type: 'S', length: 10, displayWidth: 8, label: '网点名称'}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',tabFldCfg, {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset: true});
	Cache.queryData("pub_branch").done(function(data){
		DataSet.dsBranch.dataList(data);
		DataSet.dsBranch.fixedFilter('like([innerCode], "' + innerCode + '%")');
		DataSet.dsBranch.filtered(true);
		
		// 填充查询条件的默认当前网点
		//DataSet.dsCollectCriteria.setFieldValue('branchCode', branchCode);
    });
	/*-----------网点信息end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------2. 收入种类start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'collectTypeID', type: 'N', length: 3, label: '编码', visible: false},
	           { name: 'collectTypeName', type: 'S', length: 10, label: '名称'}];
	DataSet.dsCollectType = jslet.data.createDataset('dsCollectType',tabFldCfg, {keyField: 'collectTypeID',codeField: 'collectTypeName', nameField: 'collectTypeName', autoRefreshHostDataset: true});
	data=[
	      {collectTypeID: 1, collectTypeName: '网点业务收入'},
	      {collectTypeID: 2, collectTypeName: '客户月结转账'},
	      {collectTypeID: 3, collectTypeName: '客户回付转账'}];
	DataSet.dsCollectType.dataList(data);
	
	/*-----------收入种类end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------3. 收款方式start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//'payMethod#收款方式#基础资料表支付方式中的现金、转账、POS、支票',
	tabFldCfg=[{ name: 'payMethodID', type: 'S', length: 3, label: '编码'},
	           { name: 'payMethodName', type: 'S', length: 10, label: '名称'}];
	DataSet.dsPayMethod = jslet.data.createDataset('dsPayMethod',tabFldCfg, {keyField: 'payMethodID',codeField: 'payMethodName', nameField: 'payMethodName', autoRefreshHostDataset: true});
	data = [
	        {payMethodID: 1, payMethodName: '现金'},
	        {payMethodID: 2, payMethodName: '转账'},
	        {payMethodID: 3, payMethodName: 'POS'},
	        {payMethodID: 4, payMethodName: '支票'}];
	DataSet.dsPayMethod.dataList(data);
	/*-----------收款方式end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------5. 用户dataset start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'userId', type: 'N', length: 10, displayWidth: 5, label: '用户ID'},
	           { name: 'userName', type: 'S', length: 10, displayWidth: 5, label: '用户名称'}];
	DataSet.dsUser = jslet.data.createDataset('dsUser',tabFldCfg, {keyField: 'userId',codeField: 'userName', nameField: 'userName', autoRefreshHostDataset: true});
	Cache.queryData("pub_user").done(function(data){
    	DataSet.dsUser.dataList(data);
    	DataSet.dsUser.fixedFilter('([userId]=="' + userId + '")');								
    	DataSet.dsUser.filtered(true);
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*-----------用户dataset end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------5. 中心收款单统计表格 start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg =[
	            { name: 'orderAction',  type: 'S', length: 15, label: '操作', fixedValue: '<span class="tbl-cell-event">明细</span>', displayWidth: 4, alignment:"center", readOnly: true, urlExpr: '"javascript:editAction(\'" +[branchCode] + "\')"', urlTarget:'_self'},
	            { name: 'tenantId', type: 'N', length: 12, label: '租户ID', visible: false},
	            { name: 'branchCode', type: 'S', length: 5, label: '网点', lookupSource: 'dsBranch', displayWidth: 12, },
	            { name: 'collectAmount', type: 'N', length: 12, displayWidth: 10, scale: 2, label: '收款金额(元)', aggraded: true},
	            { name: 'collectType', type: 'N', length: 5, label: '收入种类', lookupSource : 'dsCollectType',nullText:'全部', displayWidth: 12}
	];
	DataSet.dsCollectOrderCount = jslet.data.createDataset('dsCollectOrderCount', tabFldCfg);
	// 查看某一网点的收款明细
	window.editAction = function(currBranchCode) {
    	DataSet.showPage(currBranchCode);
	};
	/*-----------中心收款单统计表格 end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------6.中心收款单 start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg =[
	            { name: 'rowIndex', type: 'N', length: 4, label: '序号', displayWidth: 4},
	            { name: 'collectOrderId', type: 'N', length: 12, label: '收款ID', visible: false},
	            { name: 'tenantId', type: 'N', length: 12, label: '租户ID', visible: false},
	            { name: 'collectOrderNo', type: 'S', length: 12, label: '收款编号', displayWidth: 12, aggraded: true, aggradedBy: 'collectOrderNo'},
	            { name: 'center', type: 'S', length: 5, label: '财务中心', visible: false},
	            
	            { name: 'branchCode', type: 'S', length: 5, label: '网点', lookupSource: 'dsBranch', displayWidth: 12, required: true},
	            { name: 'receivableAmount', type: 'N', length: 12, displayWidth: 10, scale: 2, label: '应收金额(元)', visible: false},
	            { name: 'collectAmount', type: 'N', length: 12, displayWidth: 10, scale: 2, label: '收款金额(元)', aggraded: true},
	            { name: 'customerName', type: 'S', length: 12, label: '客户名称', displayWidth: 12},
	            { name: 'billNo', type: 'S', length: 12, label: '单号', displayWidth: 10},
	            
	            { name: 'collectType', type: 'N', length: 5, label: '收入种类', lookupSource : 'dsCollectType',nullText:'全部', displayWidth: 12,defaultValue: 1, required: true},
	            { name: 'payMethod', type: 'N', length: 12, label: '收款方式', lookupSource: 'dsPayMethod', displayWidth: 8, defaultValue: 3},
	            
	            { name: 'collector', type: 'N', length: 12, label: '收款人', displayWidth: 8, lookupSource: 'dsUser', defaultValue: userId},
	            { name: 'collectTime', type: 'D', length: 12, displayFormat: 'yyyy-MM-dd hh:mm:ss', label: '收款时间', displayWidth: 12, defaultValue: new Date()},
	            { name: 'remark', type: 'S', length: 12, label: '备注', displayWidth: 12}
	            ];
	DataSet.dsCollectOrder = jslet.data.createDataset('dsCollectOrder', tabFldCfg);
	
	tabFldCfg =[{ name: 'branchCode', type: 'S', length: 30, label: '网点', lookupSource : 'dsBranch', editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetFilterByBranch"}},
	            { name: 'collectType', type: 'N', length: 5, label: '收入种类', lookupSource : "dsCollectType", defaultValue: null,nullText:'全部', displayWidth: 5},
	            { name: 'payMethod', type: 'N', length: 5, label: '收款方式', lookupSource : "dsPayMethod", defaultValue: null,nullText:'全部', displayWidth: 5},
	            { name: 'detailBranchCode', type: 'S', length: 30, label: '明细网点编码', visible: false},
	            { name: 'collectTime', type: 'D', length: 12, displayFormat: 'yyyy-MM-dd hh:mm:ss', label: '查询时间'}
	];
	DataSet.dsCollectCriteria = jslet.data.createDataset('dsCollectCriteria', tabFldCfg);
	/*-----------中心收款单 end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------下拉框模糊查询start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//配载类型模糊查询
	window.doGetFilterBycollectType=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'collectTypeID';
		else return 'collectTypeName';
	};
	
	//网点模糊查询
	window.doGetFilterByBranch=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	/*-----------下拉框模糊查询end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	module.exports = DataSet;
});