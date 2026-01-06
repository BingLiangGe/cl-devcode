define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
	    Cache = require("bizcommon").bizcache;//引入缓存包
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 定义数据集对象
	var DataSet = {};
	var _innerCode = user.innerCode;
	
	// 数据类型下拉框数据集处理状态#可选值：0-未处理，1-处理中，2-已处理
	DataSet.dsState = jslet.data.createEnumDataset('state','0:未处理,1:处理中,2:已处理');
	
	// 本网点及下属网点
	branchfldCfg = [
           { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : true},
           { name: 'branchName ', type: 'S', length: 12, label: '网点名称',visible : true},
           { name: 'innerCode ', type: 'S', length: 12, label: '网点内码',visible : false}
         ];
	DataSet.branchDs = jslet.data.createDataset('branchDs', branchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});  
	
	//登记网点下拉框
	var bookBranchCodeFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
			          { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
			          { name: 'branchName', type: 'S', length: 15, label: '网点名称',visible : true}
			          ];
	DataSet.dsBookBranchCode = jslet.data.createDataset('dsBookBranchCode',bookBranchCodeFldCfg,{keyField: 'branchCode',codeField: 'branchCode', nameField: 'branchName',  autoRefreshHostDataset: true});

	//网点
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 30, displayWidth:10},{ name: 'branchName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchCode', nameField: 'branchName', autoRefreshHostDataset:true});
	
	//问题件类型
	var troubleTypeIdFldCfg =[{ name: 'troubleTypeId', type: 'N', length: 30, displayWidth:10},
	                          { name: 'troubleTypeName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsTroubleTypeId = jslet.data.createDataset('dsTroubleTypeId', troubleTypeIdFldCfg, 
			{keyField: 'troubleTypeId', codeField: 'troubleTypeId', nameField: 'troubleTypeName', autoRefreshHostDataset:true});
		
	// 客户资料DBAutoComplete数据集（查缓存）
	senderCustomerFldCfg = [
           { name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},           
           { name: 'customerCode ',  type: 'S', length: 12, label: '客户编码',visible : true},
           { name: 'customerName ', type: 'S', length: 12, label: '客户名称',visible : true},
           { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : false}                 
         ];
	DataSet.customerDs = jslet.data.createDataset('customerDs', senderCustomerFldCfg,{keyField  : 'customerId',codeField : 'customerCode',nameField : 'customerName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_customer").done(function(customers){
		Cache.queryData("pub_branch").done(function(branchs){
			// 过滤本网点及其自网点的客户数据
			var datas = BizCommonUtils.filterByInnerCode(customers, branchs, _innerCode);
			DataSet.customerDs.dataList(datas); 
		});
	});
	
	//登记人  处理人
	var staffFldCfg =[{ name: 'userId', type: 'S', length: 30, displayWidth:10, visible : false},
	                  { name: 'userCode', type: 'S', length: 30, displayWidth:10},
	                  { name: 'userName', type: 'S', length: 30, displayWidth:10}];
	DataSet.userds = jslet.data.createDataset('userds', staffFldCfg, {keyField: 'userId', codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset:true});
	
	//回复人下拉框
	var ReplyerFldCfg =[{ name: 'userId', type: 'S', length: 30, displayWidth:10, visible : false},
	                    { name: 'userCode', type: 'S', length: 30, displayWidth:10},
	                    { name: 'userName', type: 'N', length: 30, displayWidth:10}
	                    ];
	DataSet.dsReplyer = jslet.data.createDataset('fieldReplyer', ReplyerFldCfg, {keyField: 'userId', codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset:true});
	
	//查询条件doGetBranchFilterField
	var troublePackageFldCfg = [
		{ name: 'orderNo', type: 'S', length: 100000, label: '订单编号', displayWidth: 12,editControl:'DBTextArea'},
		{ name: 'state',type: 'S',length: 4, label: '处理状态', displayWidth: 6,lookup: {dataset:"state"}, nullText:'全部'},
 	   	{ name: 'senderCustomer', type: 'S', length: 60, lookupSource: "customerDs", editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"},
			label: '寄件客户', displayWidth: 12},
 	   	{ name: 'troubleTypeId', type: 'S', length: 14, label: '问题件类型', displayWidth: 10,lookupSource: "dsTroubleTypeId"},
 	   	{ name: 'bookTime', type: 'D', label: '登记时间',length : 19,displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,valueStyle: 1,readOnly:false,required: true},
 	   	{ name: 'bookBranchCode', type: 'S', length: 30, lookupSource: "dsBookBranchCode",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"},label: '登记网点', displayWidth: 10},
 	    { name: 'booker', type: 'S', length: 11, label: '登记人', lookupSource: "userds", editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetUserFilterField"}, displayWidth: 8},
 	   	{ name: 'replyBranchCode', type: 'S', length: 30, lookupSource: "dsBranch", editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"},
 	    	label: '回复网点', displayWidth: 10},
 	   	{ name: 'replyer', type: 'S', length: 11, label: '回复人', lookupSource: "fieldReplyer", editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetUserFilterField"}, displayWidth: 8},
	];
	DataSet.dsCriteria = jslet.data.createDataset('criteria',troublePackageFldCfg)
	
	//列的表头属性 
	troublePackageFldCfg = [
        { name: 'wayBillEditAction',  type: 'S', length: 30, label: '回复', fixedValue: '<span class="tbl-cell-event">回复</span>', displayWidth: 5, readOnly:true, urlExpr: '"javascript:rowEditAction(\'" +[troublePackageId] + "\')"', urlTarget:'_self',alignment:'center'},
        { name: 'wayBillDetailAction',  type: 'S', length: 30, label: '回复内容', fixedValue: '<span class="tbl-cell-event">详细</span>', displayWidth: 5, readOnly:true, urlExpr: '"javascript:rowDetailAction(\'" + [orderNo] + "\',\'" + [state] + "\',\'" + [troubleTypeId] + "\',\'" + [troublePackageId] + "\')"', urlTarget:'_self',alignment:'center'},
    	{ name: 'troublePackageId', type: 'N', length: 11,label: '问题件ID',displayWidth: 6,visible : false},
        { name: 'orderNo', type: 'S', length: 30, label: '订单号', displayWidth: 10, editControl:'DBTextArea'},
 	   	{ name: 'state', type: 'N', length: 4,label: '处理状态',lookup: {dataset:"state"},displayWidth: 6},
 	   	{ name: 'receiveBranchCode', type: 'S', length: 30, lookup: {dataset:"dsBranch"},label: '接收网点', displayWidth: 10},
 	   	{ name: 'troubleTypeId', type: 'N', length: 14, label: '问题件类型', lookup: {dataset:"dsTroubleTypeId"},displayWidth: 10},
 	   	{ name: 'remark', type: 'S', length: 500, label: '问题描述', displayWidth: 20},
 	   	{ name: 'handleResult', type: 'S', length: 500, label: '处理结果', displayWidth: 20},
 	   	{ name: 'attachUrl', type: 'S', length: 200, label: '附件', displayWidth: 20,visible:false},
 	   	{ name: 'attachName', type: 'S', length: 100, label: '附件名称', displayWidth: 20,visible:false},
	   	{ name: 'attachNameShow', type: 'S', length: 200, label: '附件', displayWidth: 6, formula: '"<a target=\'_blank\'  style=\'color:blue!important\' data-href=\'" +[attachUrl]+ "\' onclick=\'previewImage(this)\'>" +[attachName]+ "</a>"'},
	   	{ name: 'senderCustomer', type: 'S', length: 60, label: '客户名称', displayWidth: 12, lookupSource: 'customerDs'},
	   	
 	    { name: 'booker', type: 'N', length: 11, label: '登记人',lookup: {dataset:"userds"},editControl:'DBAutoComplete', displayWidth: 8},
 	   	{ name: 'bookBranchCode', type: 'S', length: 30, lookup: {dataset:"dsBranch"},editControl:'DBAutoComplete',label: '登记网点', displayWidth: 10},
 	   	{ name: 'bookTime', type: 'D', label: '登记时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12},
 	   	{ name: 'handleBranchCode', type: 'S', length: 30, lookup: {dataset:"dsBranch"},editControl:'DBAutoComplete',label: '处理网点', displayWidth: 10},
 	   	{ name: 'handleTime', type: 'D', label: '处理时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12},
 	   	{ name: 'handler', type: 'N', length: 11, label: '处理人',lookup: {dataset:"userds"}, displayWidth: 8},
 	]; 
	DataSet.dsTroublePackage = jslet.data.createDataset('troublepackage',troublePackageFldCfg, {autoRefreshHostDataset : false});
	
	troublePackageFldCfg = [
        { name: 'orderNo', type: 'S', length: 30, label: '订单号', displayWidth: 10,readOnly:true},
 	   	{ name: 'state', type: 'N', length: 4,label: '处理状态',lookup: {dataset:"state"},displayWidth: 6,readOnly:true},
 	   	{ name: 'troubleTypeId', type: 'N', length: 14, label: '问题件类型', lookup: {dataset:"dsTroubleTypeId"},displayWidth: 10,readOnly:true},
 	]; 
	DataSet.dsTrouble = jslet.data.createDataset('trouble',troublePackageFldCfg, {autoRefreshHostDataset : false});

	troublePackageFldCfg = [
	    { name: 'replyBranchCode', type: 'S', length: 30,label: '回复网点',lookup: {dataset:"dsBranch"}, displayWidth: 10},
 	   	{ name: 'replyer', type: 'N', length: 11, label: '回复人',lookup: {dataset:"fieldReplyer"}, displayWidth: 8},
 	   	{ name: 'replyTime', type: 'D', label: '回复时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12},
 	   	{ name: 'replyContent', type: 'S', length: 500, label: '回复内容', displayWidth: 10}
 	]; 
	DataSet.dsReply = jslet.data.createDataset('reply',troublePackageFldCfg, {autoRefreshHostDataset : false});
	
	troublePackageFldCfg = [
        { name: 'troublePackageId', type: 'N', length: 11,label: '问题件ID',displayWidth: 6,visible : false},
        { name: 'replyBranchCode', type: 'S', length: 30, label: '回复网点', lookup: {dataset:"dsBranch"},editControl:'DBAutoComplete',displayWidth: 10,readOnly:true},
 	   	{ name: 'replyer', type: 'N', length: 4,label: '回复人',lookup: {dataset:"fieldReplyer"},editControl:'DBAutoComplete',displayWidth: 6,readOnly:true},
 	   	{ name: 'replyTime', type: 'D', label: '回复时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},
        { name: 'replyContent', type: 'S', length: 30, label: '回复内容', displayWidth: 10, editControl:'DBTextArea'},
        { name: 'replyInfo', type: 'S', length: 30,label: ' ', displayWidth: 10, editControl:'DBTextArea',readOnly:true},
 	]; 
	DataSet.dsReplyWindow = jslet.data.createDataset('criteriareply',troublePackageFldCfg, {autoRefreshHostDataset : false});
	
	// 明细列
	window.rowDetailAction = function(orderNo, state, troubleTypeId,troublePackageId) {
		DataSet.showPage(orderNo,state,troubleTypeId,troublePackageId,3);
	};
	
	// 回复
	window.rowEditAction = function(troublePackageId) {
		DataSet.showPage('','','',troublePackageId);
	};
	
	module.exports = DataSet;
});