/*
 * Title: 签收监控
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
	
	// 1. 网点数据集
	tabFldCfg = [{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
                 { name: 'branchName', type: 'S', length: 15, label: '网点名称'},
                 { name: 'tenantId', type: 'N', length: 15, label: '租户id', visible: false},
                 { name: 'innerCode', type: 'S', length: 15, label: '内部编码', visible: false},
          	   ];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', tabFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',  autoRefreshHostDataset: true});
	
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
	// 扫描员数据集，一usercode作为主键
	DataSet.dsTransitUser = DataSet.dsUser.clone('dsTransitUser', ['userName','userCode','userId','tenantId']);
	DataSet.dsTransitUser.keyField('userCode');//设置code为主键
	
	
	// 3. 扫描监控签收--统计数据集配置
	tabFldCfg = [{ name: 'siteCode', label: '网点名称', type: 'S', length: 15, displayWidth: 15,
	            	 lookupSource: 'dsBranch'},
	             { name: 'transitQuantity', label: '扫描数量', type: 'N', length: 10, displayWidth: 10, aggraded: true, alignment:"center",
	            	 urlExpr: '"javascript:showSignDetailWin(\'TRANSIT\')"', urlTarget:'clk'},
	             
	             { name: 'signedQuantity', label: '已签收数量', type: 'N', length: 10, displayWidth: 10, aggraded: true, alignment:"center",
	                 urlExpr: '"javascript:showSignDetailWin(\'SIGNED\')"', urlTarget:'clk'},
	             
	             { name: 'unsignedQuantity', label: '未签收数量', type: 'N', length: 10, displayWidth: 10, aggraded: true, alignment:"center",
	            	 urlExpr: '"javascript:showSignDetailWin(\'UNSIGNED\')"', urlTarget:'clk'},
	             ];
	DataSet.dsSignCount = new jslet.data.createDataset('dsSignCount', tabFldCfg, {autoRefreshHostDataset: false});
	signCountTableCfg = { type: "DBTable", dataset: "dsSignCount", onlySpecifiedCol: true, rowHeight: 40,readOnly: true, seqColHeader: '序号',
		columns: [
	    	{ field: 'siteCode'},
	    	{ field: 'transitQuantity'},
	    	{ field: 'signedQuantity'},
	    	{ field: 'unsignedQuantity'}]
		};
	
	// 4. 扫描监控签收--查询条件
	tabFldCfg = [{ name: 'scanDate', label:'扫描时间', type: 'D', length: 12, displayFormat:'yyyy-MM-dd hh:mm:ss', required: true}];
	DataSet.dsSignCriteria = new jslet.data.createDataset('dsSignCriteria', tabFldCfg, {autoRefreshHostDataset: false});

	// 5. 扫描监控签收--明细
    tabFldCfg =[{ name: 'orderNo', label: '订单编号', type: 'S', length: 11, displayWidth:10},
	            { name: 'siteOperator', label:'扫描员', type: 'S', length: 11, displayWidth:15, lookupSource: 'dsTransitUser'},
	            { name: 'scanDate', label:'扫描时间', type: 'D', length: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	            { name: 'scanType', label:'扫描类型', type: 'S', length: 60, displayWidth:10, lookupSource: 'dsScanType'},
                { name: 'signName', label:'签收人', type: 'N', length: 30, displayWidth:10},
                { name: 'signDate', label:'签收时间', type: 'D', length: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
                ];
	DataSet.dsSignDetail = jslet.data.createDataset('dsSignDetail', 
			tabFldCfg, {keyField: 'orderNo', codeField: 'orderNo', nameField: 'orderNo', autoRefreshHostDataset:true});
	// 6. 扫描类型枚举
	DataSet.dsScanType = jslet.data.createEnumDataset('dsScanType',
	    		'01:收件扫描,02:发件扫描,03:到件扫描,04:派件扫描,05:装袋扫描,06:拆袋扫描,' + 
	    		'07:问题件扫描,08:签收扫描,09:货件留仓扫描,10:一票多件扫描,11:到件确认扫描 ,12:发件确认扫描,'+
	            '13:退件发件扫描,14:退件到件扫描,15:货单发件扫描,16:货件到件扫描');
	

	// 3. 扫描监控签收--统计数据集配置--- 账单监控签收
	tabFldCfg = [{ name: 'siteCode', label: '网点名称', type: 'S', length: 15, displayWidth: 15,
	            	 lookupSource: 'dsBranch'},
	             { name: 'accountQuantity', label: '账单数量', type: 'N', length: 10, displayWidth: 10, aggraded: true, alignment:"center",
	            	 urlExpr: '"javascript:showAccountSheetDetailWin(\'ACCOUNT\')"', urlTarget:'clk'},
	             
	             { name: 'signedQuantity', label: '已签收数量', type: 'N', length: 10, displayWidth: 10, aggraded: true, alignment:"center",
	                 urlExpr: '"javascript:accountSheetDetailDialog(\'SIGNED\')"', urlTarget:'clk'},
	             
	             { name: 'unsignedQuantity', label: '未签收数量', type: 'N', length: 10, displayWidth: 10, aggraded: true, alignment:"center",
	            	 urlExpr: '"javascript:showAccountSheetDetailWin(\'UNSIGNED\')"', urlTarget:'clk'},
	             ];
	DataSet.dsAccountCount = new jslet.data.createDataset('dsAccountCount', tabFldCfg, {autoRefreshHostDataset: false});
	accountCountTableCfg = { type: "DBTable", dataset: "dsAccountCount", onlySpecifiedCol: true, rowHeight: 40,readOnly: true, seqColHeader: '序号',
		columns: [
	    	{ field: 'siteCode'},
	    	{ field: 'accountQuantity'},
	    	{ field: 'signedQuantity'},
	    	{ field: 'unsignedQuantity'}]
		};
	// 4. 扫描监控签收--查询条件
	tabFldCfg = [{ name: 'nextSiteCode', label: '网点名称', type: 'S', length: 15, displayWidth: 15, lookupSource: 'dsBranch',
						editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
	             { name: 'createTime', label:'账单时间', type: 'D', length: 12, displayFormat:'yyyy-MM-dd hh:mm:ss', required: true}];
	DataSet.dsAccountCriteria = new jslet.data.createDataset('dsAccountCriteria', tabFldCfg, {autoRefreshHostDataset: false});
	
	module.exports = DataSet;
});