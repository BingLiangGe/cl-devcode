/*
 * Title: 收件监控
 * Author: infi.wang
 * Date: 2015-08-14
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	// 定义数据集对象
	var DataSet = {};
	// 数据集字段对象
	var tabFldCfg = [];
	
	// 1. 客户数据集
	tabFldCfg =[{ name: 'tenantId', label: '租户ID', type: 'N', length: 11, displayWidth:10, visible:false},
	            { name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
                { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
                { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
                { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', tabFldCfg, {keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	// 1. 克隆客户数据集，以客户编号作为主键
	DataSet.dsCustomerKeyCode = DataSet.dsCustomer.clone('dsCustomerKeyCode', ['tenantId','customerId','customerCode','branchCode','customerName']);
	DataSet.dsCustomerKeyCode.keyField('customerCode');//设置code为主键
	
	// 2. 用户数据集
	tabFldCfg = [
		     {name : 'userName',type : 'S',displayWidth : 12,label : '用户名称'}, 
		     {name : 'userCode',type : 'S',displayWidth : 12,label : '用户编号'}, 
		     {name : 'userId',type : 'N',displayWidth : 15,label : '用户ID'},
		     {name : 'tenantId',type : 'N',displayWidth : 15,label : '租户ID'}
	    ];
	DataSet.dsUser = new jslet.data.createDataset('dsUser', tabFldCfg,
		     {keyField: 'userId',codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset: true}
	);
	
	
	
	
	// 3. 收件监控统计数据集配置
	tabFldCfg = [{ name: 'receiverCustomerId', label: '客户名称', type: 'N', length: 15, displayWidth: 15,
	            	 lookupSource: 'dsCustomer', lookupParam: {returnFieldMap: {receiverCustomer: 'customerName', customerCode: 'customerCode'}}
	             },
	             { name: 'receiverCustomer', label: '收件客户名称', type: 'S', length: 60, visible: false},
	             { name: 'customerCode', label: '客户编号', type: 'S', length: 60, visible: false},
	             { name: 'orderTime', label: '订单时间', type: 'D', length: 15, displayWidth: 15, required: true, displayFormat:'yyyy-MM-dd hh:mm:ss', visible: false},
	             { name: 'scanDate', label: '扫描时间', type: 'D', length: 15, displayWidth: 15, required: true, displayFormat:'yyyy-MM-dd hh:mm:ss', visible: false},
	             { name: 'orderQuantity', label: '订单数量', type: 'N', length: 10, displayWidth: 10, aggraded: true, alignment:"center",
	            	 urlExpr: '"javascript:showOrderDetailWin(\'ORDER\')"', urlTarget:'clk'},
	             
	             { name: 'transitQuantity', label: '收件扫描数量', type: 'N', length: 10, displayWidth: 10, aggraded: true, alignment:"center",
	            	 urlExpr: '"javascript:showReceiverDetail(\'TRANSIT\')"', urlTarget:'clk'},
	             
	             { name: 'onlyOrderQuantity', label: '有订单无扫描', type: 'N', length: 10, displayWidth: 10, aggraded: true, alignment:"center",
	                 urlExpr: '"javascript:showOrderDetailWin(\'ONLYORDER\')"', urlTarget:'clk'},
	             
	             { name: 'onlyTransitQuantity', label: '有扫描无订单', type: 'N', length: 10, displayWidth: 10, aggraded: true, alignment:"center",
	            	 urlExpr: '"javascript:showReceiverDetail(\'ONLYTRANSIT\')"', urlTarget:'clk'},
	             ];
	DataSet.dsReceiverCount = new jslet.data.createDataset('dsReceiverCount', tabFldCfg, {autoRefreshHostDataset: false});
	receiverCountTableCfg = { type: "DBTable", dataset: "dsReceiverCount", onlySpecifiedCol: true, rowHeight: 40,readOnly: true, seqColHeader: '序号',
		columns: [
	    	{ field: 'receiverCustomerId'},
	    	{ field: 'orderQuantity'},
	    	{ field: 'transitQuantity'},
	    	{ field: 'onlyOrderQuantity'},
	    	{ field: 'onlyTransitQuantity'}]
		};
	
	// 4. 查询条件
	DataSet.dsCriteria = DataSet.dsReceiverCount.clone('dsCriteria', ['receiverCustomerId', 'receiverCustomer', 'customerCode', 'orderTime', 'scanDate']);
	
	// 5. 扫描单明细
    tabFldCfg =[{ name: 'orderNo', label: '订单编号', type: 'S', length: 11, displayWidth:10},
	            { name: 'preOrNextStation', label:'客户名称', type: 'S', length: 11, displayWidth:15, lookupSource: 'dsCustomerKeyCode'},
                { name: 'siteOperator', label:'扫描员', type: 'N', length: 30, displayWidth:10, lookupSource: 'dsUser'},
                { name: 'scanDate', label:'扫描时间', type: 'D', length: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
                { name: 'scanType', label:'扫描类型', type: 'S', length: 60, displayWidth:10, lookupSource: 'dsScanType'}];
	DataSet.dsTransitBillDetail = jslet.data.createDataset('dsTransitBillDetail', 
			tabFldCfg, {keyField: 'orderNo', codeField: 'orderNo', nameField: 'orderNo', autoRefreshHostDataset:true});
	// 6. 扫描类型枚举
	DataSet.dsScanType = jslet.data.createEnumDataset('dsScanType',
	    		'01:收件扫描,02:发件扫描,03:到件扫描,04:派件扫描,05:装袋扫描,06:拆袋扫描,' + 
	    		'07:问题件扫描,08:签收扫描,09:货件留仓扫描,10:一票多件扫描,11:到件确认扫描 ,12:发件确认扫描,'+
	            '13:退件发件扫描,14:退件到件扫描,15:货单发件扫描,16:货件到件扫描');
	
	// 7. 订单编号列表数据集
	DataSet.dsOrderNos = DataSet.dsTransitBillDetail.clone('dsOrderNos', ['orderNo']);
	module.exports = DataSet;
});