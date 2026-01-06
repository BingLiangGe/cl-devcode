define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
		
	// 定义数据集对象
	var DataSet = {};
	
	// 数据类型下拉框数据集
	DataSet.dsCollectAuditState = jslet.data.createEnumDataset('dsCollectAuditState','0:未确认,1:已确认');
	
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
	var staffFldCfg=[ { name: 'staffId', type: 'S', length: 10, label: '用户编码',visible : false},
	                  { name: 'staffCode', type: 'S', length: 15, label: '用户编码',visible : true},
			          { name: 'staffName', type: 'S', length: 15, label: '用户名称',visible : true},
			          { name: 'branchCode', type: 'S', label: '员工网点编号', visible: false}
			          ];
	DataSet.dsStaff = jslet.data.createDataset('dsStaff',staffFldCfg,{keyField: 'staffId',codeField: 'staffName', nameField: 'staffName',  autoRefreshHostDataset: true});
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'wayBillNo', type: 'S', length: 5000, label: '运单号', displayWidth: 10, editControl:'DBTextArea'},
	   	{ name: 'signDate', type: 'D', label: '签收日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10,required: true},
	   	{ name: 'collectAuditState', type: 'N', length: 4,label: '确认状态',lookup: {dataset:"dsCollectAuditState"}, nullText:'全部',displayWidth: 6},
	   	{ name: 'state', type: 'N', label: '状态', visible : false, defaultValue: 50},
		{ name: 'confirmType', type: 'N', label: '确认类型', visible : false, defaultValue: 2},
	   	{ name: 'staffId', type: 'S', length: 11,label: '经手人',displayWidth: 6,lookupSource: "dsStaff",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetStaffFilterField"}},
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', criteriaFldCfg, {autoRefreshHostDataset : false});

	//定义列的表头属性 
	var topayCashConfirmFldCfg = [
 	   	{ name: 'collectAuditState', type: 'N', length: 4,label: '确认状态',lookup: {dataset:"dsCollectAuditState"},displayWidth: 6},
	   	{ name: 'wayBillNo', type: 'S', length: 5000, label: '运单号', displayWidth: 10, editControl:'DBTextArea',aggraded: true},
	   	{ name: 'amount', type: 'N', length: 500, label: '到付收入', displayWidth: 10,aggraded: true},
	   	{ name: 'collectAmount', type: 'N', length: 500, label: '到付金额', displayWidth: 10,visible : false},
	   	{ name: 'signDate', type: 'D', label: '签收日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12, length : 19},
	   	{ name: 'signedPeople', type: 'S', length: 50, label: '签收人', displayWidth: 8},
	   	{ name: 'senderCustomer', type: 'S', length: 50, label: '寄件客户', displayWidth: 12},
	   	{ name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"dsBranch"},label: '寄件网点', displayWidth: 10},
	   	{ name: 'staffId', type: 'N', length: 11,label: '经手人',displayWidth: 6,lookupSource: "dsStaff"},
	    { name: 'receiverBranch', type: 'S', length: 12, displayWidth: 10, label: '接收网点编号', visible: false}
	]; 
	DataSet.dsTopayCashConfirm = jslet.data.createDataset('dsTopayCashConfirm',topayCashConfirmFldCfg, {autoRefreshHostDataset : false});
	
	//签到列表属性
	var sginFldCfg = [
 	   	{ name: 'wayBillNo', type: 'S', length: 5000, label: '运单号', displayWidth: 10, editControl:'DBTextArea',aggraded: true},
 	   	{ name: 'realCollectAmount', type: 'N', length: 500, label: '到付收入', displayWidth: 10,aggraded: true},
 	   	{ name: 'signDate', type: 'D', label: '签收日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12, length : 19},
 	   	{ name: 'signedPeople', type: 'S', length: 50, label: '签收人', displayWidth: 8},
 	]; 
 	DataSet.dsSign = jslet.data.createDataset('dsSign',sginFldCfg, {autoRefreshHostDataset : false});
	
 	//现金收支列表属性
	var cashInoutConfirmFldCfg = [
 	   	{ name: 'staffId', type: 'N', length: 500, label: '经手人', displayWidth: 10,aggraded: true},
 	]; 
 	DataSet.dsCashInoutConfirm = jslet.data.createDataset('dsCashInoutConfirm',cashInoutConfirmFldCfg, {autoRefreshHostDataset : false});
 	
	module.exports = DataSet;
});