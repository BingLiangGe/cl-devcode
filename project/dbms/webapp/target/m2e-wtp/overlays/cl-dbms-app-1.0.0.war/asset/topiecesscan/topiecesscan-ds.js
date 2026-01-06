define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Cache=require("common").bizcache,
		Clui = require('clui');
		
	// 定义数据集对象
	var DataSet = {};
	
	// 从本地缓存中读取数据
	var tenantId = sessionStorage.tenantId;
	
	// 数据类型下拉框数据集 订单状态:1:下单、2:已分捡、3:已收货、4:已到件、5:配送中、6:派件中、7:问题件、8:留仓件、9:已签收、10:已取消  
	DataSet.dsState = jslet.data.createEnumDataset('dsState','1:下单,2:已分拣,3:已收货,4:已到件,5:配送中,6:派件中,7:问题件,8:留仓件,9:已签收,10:已取消 ');
	
	//分拣网点 与派件网点下拉框
	var senderBranchFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true, displayWidth:10},
	                        { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false, displayWidth:10},
				            { name: 'branchName', type: 'S', length: 15, label: '网点名称',visible : true, displayWidth:10}
				           ];
	DataSet.dsSenderBranch = jslet.data.createDataset('dsSenderBranch',senderBranchFldCfg,{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',  autoRefreshHostDataset: true});
	
	//运输类型下拉框
	var transportTypeFldCfg =[{ name: 'transportTypeId', type: 'N', length: 11, displayWidth:10, visible:false},
		                      { name: 'transportTypeCode', type: 'S', length: 30, displayWidth:10},
		                      { name: 'transportTypeName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsTransportType = jslet.data.createDataset('dsTransportType', transportTypeFldCfg, {keyField: 'transportTypeId', codeField: 'transportTypeName', nameField: 'transportTypeName', autoRefreshHostDataset:true});
	
	//收件人数据
	fldCfg = [{ name: 'userCode',  type: 'S', length: 60, label: '员工编码', displayWidth: 10},
	          { name: 'userName',  type: 'S', length: 60, label: '员工名称', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '员工网点', displayWidth: 10,visible:false}];
	DataSet.dsUser = jslet.data.createDataset('dsUser', fldCfg,{keyField  : 'userCode',codeField : 'userCode',nameField : 'userName'});  
	
	//目的地下拉框
	var destinationFldCfg =[{ name: 'destinationCode', type: 'S', length: 30, displayWidth:10},
	                        { name: 'branchCode', type: 'S', length: 30, displayWidth:10, visible:false},
	                        { name: 'destinationName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsDestination = jslet.data.createDataset('dsDestination', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});

	//当前位置网点/目的网点下拉框   
	var branchFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
			          { name: 'branchName', type: 'S', length: 15, label: '网点名称',visible : true}
			          ];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',branchFldCfg,{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',  autoRefreshHostDataset: true});
	
	//客户名称下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
		                      { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
		                      { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	
	//定义订单查询列的表头属性
    var orderCriteriaFldCfg = [
 	    { name: 'senderCustomerId', type: 'S', length: 60,label: '客户名称ID',  lookup: {dataset: 'dsCustomer', returnFieldMap:{senderCustomer: 'customerName'}}, visible:false},
 	    { name: 'senderCustomer', type: 'S', length: 10,label: '客户名称',editControl: {"type": "DBAutoComplete","lookupField": "senderCustomerId","onGetFilterField":"doGetCustomerFilterField"}, displayWidth: 10},	
 	    { name: 'sortingBranch', type: 'S', length: 50, lookup: {dataset:"dsSenderBranch"},label: '分拣网点', displayWidth: 12,editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
 	    { name: 'sortedTime', type: 'D', label: '分拣日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12, length : 19}
	]; 
	DataSet.dsOrderCriteria = jslet.data.createDataset('dsOrderCriteria', orderCriteriaFldCfg, {autoRefreshHostDataset : false});
	
	//定义到件扫描列的表头属性
    var transitBillFldCfg = [
        { name: 'weight', type: 'N', length: 13, scale:2, label: '输入重量', displayWidth: 6,readOnly: true},
        { name: 'isElect', type: 'N', length: 13, scale:2, label: '是否为电子称扫描，1：是，0：否 ', displayWidth: 6,readOnly: true, visible:false},
    	{ name: 'orderNo', type: 'S', length: 30, label: '订单编号', displayWidth: 10},
    	{ name: 'state', type: 'N', length: 13, scale:2, label: '订单状态 ', displayWidth: 6,readOnly: true, visible:false},
    	{name: 'inputWeight', type: 'B', length: 200, label: '', displayWidth: 5,trueValue:1, falseValue:0, defaultValue:0}
	]; 
	DataSet.dsTransitBill = jslet.data.createDataset('dsTransitBill', transitBillFldCfg, {autoRefreshHostDataset : false});
	
	//定义订单列的表头属性 
	var orderFldCfg = [
	   	{ name: 'orderNo', type: 'S', length: 30, label: '订单编号', displayWidth: 10, editControl:'DBTextArea',aggraded: true},
	   	{ name: 'senderCustomer', type: 'S', length: 60, label: '客户名称', displayWidth: 12},
		{ name: 'senderCustomerId', type: 'N', length: 60, label: '客户ID', displayWidth: 12, visible:false},
	   	{ name: 'sortingBranch', type: 'S', length: 50, lookup: {dataset:"dsSenderBranch"},editControl:'DBAutoComplete',label: '分拣网点', displayWidth: 10},
	   	{ name: 'receiverDestination', type: 'S', length: 30, lookup: {dataset:"dsDestination"},editControl:'DBAutoComplete',label: '目的地', displayWidth: 10},
		{ name: 'dispatchBranch', type: 'S', length: 30, lookup: {dataset:"dsSenderBranch"},editControl:'DBAutoComplete',label: '派件网点', displayWidth: 10},
		{ name: 'state', type: 'N', length: 4,label: '订单状态',lookup: {dataset:"dsState"}, nullText:'(空)',displayWidth: 6},
		{ name: 'receiver', type: 'N', length: 11, label: '收件人', displayWidth: 8,lookup: {dataset:"dsUser"}},
		{ name: 'receiverProvince', type: 'S', length: 30, label: '收件人省份', displayWidth: 8, readOnly:true, lookup: {dataset: "provinceDs"}},
	   	{ name: 'receiverCity', type: 'S', length: 30, label: '收件人城市', displayWidth: 10, readOnly:true, lookup: {dataset: "cityDs"}},
	   	{ name: 'receiverDistrict', type: 'S', length: 100, label: '收件人区县', displayWidth: 10, readOnly:true, lookup: {dataset: "districtDs"}},
	   	{ name: 'receiverStreet', type: 'S', length: 100,label: '收件人街道', displayWidth: 12},
	   	{ name: 'receiverAddress', type: 'S', length: 150, label: '收件人详细地址', displayWidth: 12},
	   	{ name: 'senderTel', type: 'S', length: 60, label: '寄件人电话', displayWidth: 10},
	   	{ name: 'senderAddress', type: 'S', length: 150, label: '寄件人详细地址', displayWidth: 10},
		{ name: 'totalWeight', type: 'N', length: 13, scale:2, label: '重量', displayWidth: 6,aggraded: true},
	   	{ name: 'totalFreight', type: 'N', length: 13, scale:2, label: '运费', displayWidth: 6,aggraded: true},
	   	{ name: 'otherFee', type: 'N', length: 13, scale:2, label: '其他费用', displayWidth: 6,aggraded: true},
	   	{ name: 'transportTypeId', type: 'N', length: 4,label: '运输类型',lookup: {dataset:"dsTransportType"},displayWidth: 6},
	   	{ name: 'createTime', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12, length : 19},
		{ name: 'comments', type: 'S', length: 200, label: '备注', displayWidth: 10},
		{ name: 'realWeight', type: 'N', length: 13, scale:2, label: '称重重量', displayWidth: 6, visible:false},
		{ name: 'totalQuantity', type: 'N', length: 13, label: '件数', displayWidth: 6, visible:false},
		{ name: 'senderBranch', type: 'N', length: 13, label: '寄件网点（对账里面对就是中心）', displayWidth: 6, visible:false}
	]; 
	DataSet.dsOrder = jslet.data.createDataset('dsOrder',orderFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});