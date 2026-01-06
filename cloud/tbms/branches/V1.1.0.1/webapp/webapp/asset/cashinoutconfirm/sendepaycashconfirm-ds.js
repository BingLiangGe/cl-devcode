define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
		
	// 定义数据集对象
	var DataSet = {};
	
	// 数据类型下拉框数据集
	DataSet.dsPrepaidAuditState = jslet.data.createEnumDataset('dsPrepaidAuditState','0:未确认,1:已确认');
	
	//寄件网点/目的网点下拉框
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 30, displayWidth:10}, 
	                   { name: 'branchName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});

	//目的地下拉框
	var destinationFldCfg =[{ name: 'destinationCode', type: 'S', length: 30, displayWidth:10},
	                        { name: 'branchCode', type: 'S', length: 30, displayWidth:10, visible:false},
	                        { name: 'destinationName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsDestination = jslet.data.createDataset('dsDestination', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});

	//员工下拉框
	var staffFldCfg=[ { name: 'staffId', type: 'S', length: 10, label: '员工ID',visible : false},
	                  { name: 'staffCode', type: 'S', length: 15, label: '员工编号',visible : true},
			          { name: 'staffName', type: 'S', length: 15, label: '员工名称',visible : true},
			          { name: 'branchCode', type: 'S', label: '员工网点编号', visible: false}
			          ];
	DataSet.dsStaff = jslet.data.createDataset('dsStaff',staffFldCfg,{keyField: 'staffId',codeField: 'staffName', nameField: 'staffName',  autoRefreshHostDataset: true});
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'wayBillNo', type: 'S', length: 5000, label: '运单号', displayWidth: 10, editControl:'DBTextArea'},
	   	{ name: 'createTime', type: 'D', label: '寄件日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10,required: true},
	   	{ name: 'prepaidAuditState', type: 'N', length: 4,label: '确认状态',lookup: {dataset:"dsPrepaidAuditState"}, nullText:'全部',displayWidth: 6},
	   	{ name: 'prepaidPaymethod', type: 'N', length: 11,label: '现金支付方式',displayWidth: 6,visible : false, defaultValue: 1},
	   	{ name: 'confirmType', type: 'N', label: '确认类型', visible : false, defaultValue: 1},
	   	{ name: 'staffId', type: 'S', length: 11,label: '经手人',displayWidth: 6,lookupSource: "dsStaff",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetStaffFilterField"}}
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', criteriaFldCfg, {autoRefreshHostDataset : false});

	//定义列的表头属性 
	var sendePayCashConfirmFldCfg = [
 	    { name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false,readOnly:true},
       	{ name: 'branchCode', type: 'S', length: 30, label: '操作网点', displayWidth: 10,visible : false,readOnly:true},
	    { name: 'confirmType', type: 'N', length: 11,label: '确认类型',displayWidth: 6,visible : false,readOnly:true},
	    { name: 'prepaidAuditState', type: 'N', length: 4,label: '确认状态',lookup: {dataset:"dsPrepaidAuditState"}, nullText:'全部',displayWidth: 6,readOnly:true},
	   	{ name: 'billNo', type: 'S', length: 5000, label: '单号', displayWidth: 10, editControl:'DBTextArea',visible : false,readOnly:true},
	   	{ name: 'amount', type: 'N', length: 11, label: '金额', displayWidth: 10,visible : false,readOnly:true},
	   	{ name: 'wayBillNo', type: 'S', length: 5000, label: '运单号', displayWidth: 10, editControl:'DBTextArea',aggraded: true,readOnly:true},
	   	{ name: 'prepaidAmount', type: 'N', length: 11, label: '寄付收入', displayWidth: 10,aggraded: true,readOnly:true},
	   	{ name: 'createTime', type: 'D', label: '寄件日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12, length : 19,readOnly:true},
	   	{ name: 'senderCustomer', type: 'S', length: 50, label: '寄件客户', displayWidth: 12,readOnly:true},
	   	{ name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"dsDestination"},editControl:'DBAutoComplete',label: '目的地', displayWidth: 6,readOnly:true},
	   	{ name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"dsBranch"},editControl:'DBAutoComplete',label: '目的网点', displayWidth: 10,readOnly:true},
	   	{ name: 'staffId', type: 'N', length: 11,label: '经手人',displayWidth: 6,lookupSource: "dsStaff"},
	];
	DataSet.dsSendePayCashConfirm = jslet.data.createDataset('dsSendePayCashConfirm',sendePayCashConfirmFldCfg, {autoRefreshHostDataset : false});
	
	var cashInoutConfirmFldCfg = [
   	   	{ name: 'staffId', type: 'N', length: 500, label: '经手人', displayWidth: 10,aggraded: true},
   	]; 
   	DataSet.dsCashInoutConfirm = jslet.data.createDataset('dsCashInoutConfirm',cashInoutConfirmFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});