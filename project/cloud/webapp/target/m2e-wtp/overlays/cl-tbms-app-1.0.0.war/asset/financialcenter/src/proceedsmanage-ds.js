define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var Cache = require("bizcache");//引入缓存包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	
	//用户信息
	var userCode = sessionStorage.getItem('userCode'),
		tenantCode = sessionStorage.getItem('tenantCode'),
		branchCode = sessionStorage.getItem('branchCode'),
		innerCode = sessionStorage.getItem('innerCode'),
		staffId = sessionStorage.getItem('staffId');
	
	/*-----------1.网点信息start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, displayWidth: 5, label: '网点编码'},
	           { name: 'innerCode',  type: 'S', length: 30, displayWidth: 5, label: '网点内部编码', visible: false},
	           { name: 'branchName', type: 'S', length: 10, displayWidth: 8, label: '网点名称'}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',tabFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.dsBranch.dataList(data);
    		DataSet.dsBranch.fixedFilter('like([innerCode], "' + innerCode + '%")');
    		DataSet.dsBranch.filtered(true);
    		DataSet.dsCollectCriteria.setFieldValue('branchCode', branchCode);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*-----------网点信息end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------2. 收入种类start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'collectTypeID', type: 'N', length: 3, label: '编码', visible: false},
	           { name: 'collectTypeName', type: 'S', length: 10, label: '名称'}];
	DataSet.dsCollectType = jslet.data.createDataset('dsCollectType',tabFldCfg, 
			{keyField: 'collectTypeID',codeField: 'collectTypeName', nameField: 'collectTypeName', 
			 autoRefreshHostDataset: true});
	data=[{collectTypeID: 1, collectTypeName: '网点业务收入'},
	      {collectTypeID: 2, collectTypeName: '客户月结转账'},
	      {collectTypeID: 3, collectTypeName: '客户回付转账'}];
	DataSet.dsCollectType.dataList(data);
	
	/*-----------收入种类end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------3. 收款方式start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//'payMethod#收款方式#基础资料表支付方式中的现金、转账、POS、支票',
	tabFldCfg=[{ name: 'payMethodID', type: 'S', length: 3, label: '编码'},
	           { name: 'payMethodName', type: 'S', length: 10, label: '名称'}];
	DataSet.dsPayMethod = jslet.data.createDataset('dsPayMethod',tabFldCfg, 
			{keyField: 'payMethodID',codeField: 'payMethodName', nameField: 'payMethodName', 
			 autoRefreshHostDataset: true});
	data = [{payMethodID: 1, payMethodName: '现金'},
	        {payMethodID: 2, payMethodName: '转账'},
	        {payMethodID: 3, payMethodName: 'POS'},
	        {payMethodID: 4, payMethodName: '支票'}];
	DataSet.dsPayMethod.dataList(data);
	
	/*-----------收款方式end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------4. 客户月结表中的客户名称集合start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'customerName', type: 'S', length: 10, displayWidth: 5, label: '客户名称'}];
	DataSet.dsCustomerName = jslet.data.createDataset('dsCustomerName',tabFldCfg, 
			{keyField: 'customerName',codeField: 'customerName', nameField: 'customerName', 
			 autoRefreshHostDataset: true});
	/*-----------客户月结表中的客户名称集合end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------5. 用户dataset start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'staffId', type: 'N', length: 10, displayWidth: 5, label: '用户ID'},
	           { name: 'staffName', type: 'S', length: 10, displayWidth: 5, label: '用户名称'}];
	DataSet.dsStaff = jslet.data.createDataset('dsStaff',tabFldCfg, 
			{keyField: 'staffId',codeField: 'staffName', nameField: 'staffName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_staff").done(function(data){
    	if(data){
    		DataSet.dsStaff.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*-----------用户dataset end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------5. 客户数据集（月结单和回付单中的） start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, displayWidth: 5, label: '网点编号'},
	           { name: 'customerName', type: 'S', length: 10, displayWidth: 5, label: '客户名称'},
	           { name: 'billtype', type: 'S', length: 10, displayWidth: 5, label: '客户类型'}];
	DataSet.dsCustomerForMonthlyBill = jslet.data.createDataset('dsCustomerForMonthlyBill',tabFldCfg);
	/*-----------客户数据集（月结单和回付单中的） end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------5. 月结单数据集  start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'monthlyBillNo', type: 'S', length: 10, displayWidth: 5, label: '月结单编号'},
	           { name: 'branchCode', type: 'S', length: 10, displayWidth: 5, label: '网点编号'},
	           { name: 'customerName', type: 'S', length: 10, displayWidth: 5, label: '客户名称'},
	           { name: 'createTime', type: 'D', length: 10, displayWidth: 5, label: '创建时间'},
	           { name: 'monthlyaMount', type: 'S', length: 10, displayWidth: 5, label: '月结金额'},
	           { name: 'paidAmount', type: 'N', length: 10, displayWidth: 5, label: '已收款金额'},
	           { name: 'cashAmount', type: 'N', length: 10, displayWidth: 5, label: '现金收款金额'},
	           { name: 'receivableAmount', type: 'N', length: 10, displayWidth: 5, label: '应收金额'}];
	DataSet.dsMonthlyBill = jslet.data.createDataset('dsMonthlyBill', tabFldCfg, {keyField: 'monthlyBillNo',codeField: 'monthlyBillNo', nameField: 'monthlyBillNo', 
		 autoRefreshHostDataset: true});
	/*-----------客户数据（月结单和回付单中的） end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------5. 回付单数据集  start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'backPaidListNo', type: 'S', length: 10, displayWidth: 5, label: '月结单编号'},
	           { name: 'branchCode', type: 'S', length: 10, displayWidth: 5, label: '网点编号'},
	           { name: 'customerName', type: 'S', length: 10, displayWidth: 5, label: '客户名称'},
	           { name: 'createTime', type: 'D', length: 10, displayWidth: 5, label: '创建时间'},
	           { name: 'backpaidAmount', type: 'S', length: 10, displayWidth: 5, label: '回付金额'},
	           { name: 'paidAmount', type: 'N', length: 10, displayWidth: 5, label: '已收款金额'},
	           { name: 'cashAmount', type: 'N', length: 10, displayWidth: 5, label: '现金收款金额'},
	           { name: 'receivableAmount', type: 'N', length: 10, displayWidth: 5, label: '应收金额'}];
	DataSet.dsBackPaidList = jslet.data.createDataset('dsBackPaidList', tabFldCfg, {keyField: 'backPaidListNo',codeField: 'backPaidListNo', nameField: 'backPaidListNo', 
		 autoRefreshHostDataset: true});
	/*-----------客户数据（月结单和回付单中的） end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	
	
	/*-----------6.中心收款单 start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	/*中心收款：财务中心网点收取它的所属网点（子网点）的钱。*/
	
	
//	center	财务中心',
//	collecttype	收入种类#可选值：1 网点业务收入；2 客户月结转账； 3 客户回付转账',
//	branchcode	网点#即一级网点',
//	customername	客户名称',
//	billno	单号#包括凭证编号、月结单号或回付清单号。依次对应三种收入种类',
//		
//	collectamount	收款金额',
//	paymethod	收款方式#基础资料表支付方式中的现金、转账、POS、支票',
//	collector	收款人',
//	collecttime	收款时间',
//	remark	备注',

	
	tabFldCfg =[
	            { name: 'rowIndex', type: 'N', length: 5, label: '序号', displayWidth: 8},
	            { name: 'collectOrderId', type: 'N', length: 12, label: '收款ID', visible: false},
	            { name: 'tenantId', type: 'N', length: 12, label: '租户ID', visible: false},
	            { name: 'collectOrderNo', type: 'S', length: 12, label: '收款编号', displayWidth: 12},
	            { name: 'center', type: 'S', length: 5, label: '财务中心', visible: false},
	            
	            { name: 'branchCode', type: 'S', length: 5, scale: 2, label: '网点名称', lookupSource: 'dsBranch', displayWidth: 12, required: true},
	            { name: 'receivableAmount', type: 'N', length: 12, displayWidth: 10, scale: 2, label: '应收金额(元)', visible: false},
	            { name: 'collectAmount', type: 'N', length: 12, displayWidth: 10, scale: 2, label: '收款金额(元)'},
	            { name: 'customerName', type: 'S', length: 12, label: '客户名称', displayWidth: 12, lookupSource: 'dsCustomerName'},
	            { name: 'billNo', type: 'S', length: 12, label: '单号', displayWidth: 10},
	            
	            { name: 'collectType', type: 'N', length: 5, scale: 2, label: '收入种类', lookupSource : 'dsCollectType', displayWidth: 12,defaultValue: 1, required: true},
	            { name: 'payMethod', type: 'N', length: 12, label: '收款方式', lookupSource: 'dsPayMethod', displayWidth: 8, defaultValue: 3},
	            
	            { name: 'collector', type: 'N', length: 12, label: '收款人', displayWidth: 8, lookupSource: 'dsStaff', defaultValue: staffId},
	            { name: 'collectTime', type: 'D', length: 12, displayFormat: 'yyyy-MM-dd hh:mm:ss', label: '收款时间', displayWidth: 12, defaultValue: new Date()},
	            { name: 'remark', type: 'S', length: 12, label: '备注', displayWidth: 12}
	            ];
	DataSet.dsCollectOrder = jslet.data.createDataset('dsCollectOrder', tabFldCfg);
	
	tabFldCfg =[{ name: 'branchCode', type: 'S', length: 5, scale: 2, label: '网点', lookupSource : 'dsBranch', required: true},
	            { name: 'collectType', type: 'N', length: 5, scale: 2, label: '收入种类', lookupSource : "dsCollectType", displayWidth: 12},
	            { name: 'collectTime', type: 'D', length: 12, displayFormat: 'yyyy-MM-dd hh:mm:ss', label: '查询时间'},
	            ];
	DataSet.dsCollectCriteria = jslet.data.createDataset('dsCollectCriteria', tabFldCfg);
	/*-----------中心收款单 end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------7. 中心收款单新增操作集合 start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg =[
	            { name: 'center', type: 'S', length: 5, label: '财务中心', visible: false},
	            
	            { name: 'branchCode', type: 'S', length: 5, scale: 2, label: '网点名称', lookupSource: 'dsBranch', displayWidth: 12, required: true},
	            { name: 'receivableAmount', type: 'N', length: 12, displayWidth: 10, scale: 2, label: '应收金额(元)', required: true},
	            { name: 'collectAmount', type: 'N', length: 12, displayWidth: 10, scale: 2, label: '收款金额(元)', required: true},
	            { name: 'customerName', type: 'S', length: 12, label: '客户名称', displayWidth: 12, lookupSource: 'dsCustomerForMonthlyBill', required: true},
	            
	            { name: 'monthlyBillNo', type: 'S', length: 12, label: '月结单号', displayWidth: 10, required: true, lookupSource: 'dsMonthlyBill'},
	            { name: 'backPaidNo', type: 'S', length: 12, label: '回付清单号', displayWidth: 10, required: true, lookupSource: 'dsBackPaidList'},
	            
	            { name: 'collectType', type: 'N', length: 5, scale: 2, label: '收入种类', lookupSource : 'dsCollectType', displayWidth: 12,defaultValue: 1, required: true},
	            { name: 'payMethod', type: 'N', length: 12, label: '收款方式', lookupSource: 'dsPayMethod', displayWidth: 8, defaultValue: 3, required: true},
	            { name: 'certificateNo', type: 'S', length: 12, label: '凭证编号', displayWidth: 10, required: true},
	            
	            { name: 'collector', type: 'N', length: 12, label: '收款人', displayWidth: 8, lookupSource: 'dsStaff', defaultValue: staffId, readOnly: true, required: true},
	            { name: 'collectTime', type: 'D', length: 12, displayFormat: 'yyyy-MM-dd hh:mm:ss', label: '收款时间', displayWidth: 12, defaultValue: new Date()},
	            { name: 'remark', type: 'S', length: 12, label: '备注', displayWidth: 12}
	            ];
	DataSet.dsCollectOrderForAdd = jslet.data.createDataset('dsCollectOrderForAdd', tabFldCfg);
	
	/*-----------中心收款单新增操作集合 end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	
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