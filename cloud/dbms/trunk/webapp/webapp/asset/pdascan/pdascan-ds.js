define(function(require,exports,module){
	
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache,
	DataSet = {};
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 网点DBAutoComplete数据集
	var fldCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName',autoRefreshHostDataset:true});
	
	fldCfg =[
	         { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
	         { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
	         { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false},
	    ];
  	DataSet.branchOneDs = jslet.data.createDataset('branchOneDs', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
  	Cache.queryData("pub_branch").done(function(data){
  		if(data){
  			DataSet.branchOneDs.dataList(data);
  			var innerCode = DataSet.branchOneDs.lookup('branchCode', user.branchCode, 'innerCode');
  			DataSet.branchOneDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
			DataSet.branchOneDs.filtered(true);
			DataSet.scanCriteria.setFieldValue("siteCode",user.branchCode);//设置扫描网点的默认值
  		}
  	});
	  	
	// 客户资料DBAutoComplete数据集
	fldCfg = [
	          { name: 'customerId',  type: 'N', length: 60, label: '客户ID', displayWidth: 10, visible:false},
	          { name: 'customerCode',  type: 'S', length: 60, label: '客户编码', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 60, label: '客户名称', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '客户网点', displayWidth: 10,visible:false}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerCode',codeField : 'customerCode',nameField : 'customerName'});  

	
	// 用户资料DBAutoComplete数据集
	fldCfg = [
	          { name: 'userId',  type: 'S', length: 60, label: '用户Id', displayWidth: 10,visible:false},
	          { name: 'userCode',  type: 'S', length: 60, label: '用户编码', displayWidth: 10},
	          { name: 'userName',  type: 'S', length: 60, label: '用户名称', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '用户网点', displayWidth: 10,visible:false}];
	DataSet.userDs = jslet.data.createDataset('userDs', fldCfg,{keyField  : 'userCode',codeField : 'userName',nameField : 'userName'});
	
	// 员工资料DBAutoComplete数据集
	fldCfg = [
	          { name: 'staffId',  type: 'S', length: 60, label: '员工Id', displayWidth: 10,visible:false},
	          { name: 'staffCode',  type: 'S', length: 60, label: '员工编码', displayWidth: 10},
	          { name: 'staffName',  type: 'S', length: 60, label: '员工名称', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '员工网点', displayWidth: 10,visible:false}];
	DataSet.staffDs = jslet.data.createDataset('staffDs', fldCfg,{keyField  : 'staffCode',codeField : 'staffName',nameField : 'staffName'});
	
	// 问题件类型
	fldCfg = [
	          { name: 'troubleTypeId',  type: 'N', length: 60, label: '问题件类型ID', displayWidth: 10, visible:false},
	          { name: 'troubleTypeCode',  type: 'S', length: 60, label: '问题件类型编码', displayWidth: 10},
	          { name: 'troubleTypeName',  type: 'S', length: 60, label: '问题件类型名称', displayWidth: 10}];
	DataSet.troubleTypeDs = jslet.data.createDataset('troubleTypeDs', fldCfg,{keyField  : 'troubleTypeId',codeField : 'troubleTypeId',nameField : 'troubleTypeName'});  
	
	//扫描类型数据集  01:收件扫描   02:发件扫描   03:到件扫描  04:派件扫描 *05:装袋扫描 *06:拆袋扫描 07：问题件扫描 08：货件留仓扫描                                                                                                                                                                                                                                                                                                            
    //*10：一票多件扫描  11：到件确认扫描  *12：发件确认扫描13：退件发件扫描 14：退件到件扫描 *15：货单发件扫描 *16：货件到件扫描 20：退件收件扫描，21：退件返件扫描   
	DataSet.scanTypeDs = jslet.data.createEnumDataset('scanTypeDs', {'01':'收件扫描','02':'发件扫描','03':'到件扫描','04':'派件扫描','07':'问题件扫描','08':'留仓件扫描','11':'到件确认扫描','13':'退件发件扫描', '14':'退件到件扫描','20':'退件收件扫描', '21':'退件返件扫描' });
	
	// 库存查询数据集
	fldCfg = [
	      {name: 'wayBillNos',  type : 'S',length : 10000,label : '订单编号',editControl:'DBTextArea',visible:false},
	      {name: 'siteCode', type: 'S', length: 30, label: '扫描网点', displayWidth: 15, lookup: {dataset: "branchOneDs"}, editControl:{'type':'DBAutoComplete', "onGetFilterField":"doGetFilterByScanBranch"}},
	      {name: 'scanType',  type: 'S', length: 30, label: '扫描类型', displayWidth: 10, lookup: {dataset: "scanTypeDs"},nullText:'全部'},
	      {name: 'preOrNextStation', type: 'S', length: 60, label: '上一站', displayWidth: 12,readOnly:true,lookup: {dataset: "branchOneDs"}, editControl:{'type':'DBAutoComplete', "onGetFilterField":"doGetFilterByBranch"}},
	      {name: 'scanDate', type: 'D',label:"扫描时间",displayFormat:'yyyy-MM-dd hh:mm:ss',length: 19, displayWidth: 12 ,readOnly: false, valueStyle: 1}
	];
	DataSet.scanCriteria = jslet.data.createDataset('scanCriteria', fldCfg, {keyField: 'siteCode', codeField: 'siteCode', nameField: 'siteCode', autoRefreshHostDataset:true});
	
	// 定义表格列属性 
	fldCfg = [
        {name: 'orderNo',  type: 'S', length: 30, label: '订单编号', displayWidth: 15,readOnly:true,mergeSame:true ,aggraded: true},
  		{name: 'siteCode', type: 'S', length: 30, label: '扫描网点', displayWidth: 10, lookup: {dataset: "branchDs"}},
  		{name: 'scanType',  type: 'N', length: 30, label: '扫描类型', displayWidth: 10, lookup: {dataset: "scanTypeDs"}},
  		{name: 'preOrNextStation',  type: 'S', length: 60, label: '上/下一站', displayWidth: 12},
  		{name: 'weight', type: 'N',scale:2, length: 30, label: '重量', displayWidth: 8, aggraded: true , visible:false},
  		{name: 'volume', type: 'N',scale:2, length: 30, label: '体积', displayWidth: 8, aggraded: true , visible:false},
  		{name: 'siteOperator', type: 'S', length: 60, label: '扫描人', displayWidth: 10, lookup: {dataset: "userDs"}},
  		{name: 'scanDate', type: 'D',label:'扫描时间', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{name: 'comments', type: 'S', length: 60, label: '备注', displayWidth: 12,visible:false}
  	];
	
	// 库存表格定义
	DataSet.billScanDs = jslet.data.createDataset('billScanDs', fldCfg);
	
	module.exports = DataSet;
});