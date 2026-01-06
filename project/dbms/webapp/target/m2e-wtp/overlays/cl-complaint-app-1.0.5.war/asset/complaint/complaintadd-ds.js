/**
 * Title: 投诉登记
 * Author: Hardy.cui
 * Date: 2015-11-05
 */
 
define(function(require,exports,module){
	
	var jslet = require("jslet-ui"),
	DataSet = {};
	
	// 投诉网点/被投诉网点
	var branchCodeFldCfg = [
        { name: 'branchCode', type: 'S', length: 12, label: '网点编号',visible : true},
        { name: 'branchName', type: 'S', length: 10, label: '网点名称',visible : true}
	];
	DataSet.branchDs = jslet.data.createDataset('branchDs', branchCodeFldCfg, {keyField: 'branchCode',codeField: 'branchCode', nameField: 'branchName',autoRefreshHostDataset: true});
	
	// 员工
	var staffCfg =[
         { name: 'staffId', type: 'S', displayWidth: 10, length: 30, visible:false},
         { name: 'staffCode', type: 'S', displayWidth: 10, length: 30},
         { name: 'staffName', type: 'S', displayWidth: 10, length: 30},
         { name: 'branchCode', type: 'S', displayWidth: 10, length: 30,visible:false},
    ];
  	DataSet.staffDs = jslet.data.createDataset('staffDs', staffCfg, {keyField: 'staffId', codeField: 'staffCode', nameField: 'staffName', autoRefreshHostDataset:true});
	  	
  	// 用户
  	var userCfg =[
        { name: 'userId', type: 'S', displayWidth: 10, length: 30, visible:false},
        { name: 'userName', type: 'S', displayWidth: 10, length: 30},
        { name: 'userCode', type: 'S', displayWidth: 10, length: 30,visible:false},
        { name: 'tel', type: 'S', displayWidth: 10, length: 30,visible:false},
        { name: 'branchCode', type: 'S', displayWidth: 10, length: 30,visible:false},
    ];
 	DataSet.userDs = jslet.data.createDataset('userDs', userCfg, {keyField: 'userId', codeField: 'userId', nameField: 'userName', autoRefreshHostDataset:true});

	//投诉类型
	var complaintTypeCfg =[
        { name: 'typeName', type: 'S', length: 30},
        { name: 'typeId', type: 'N', length: 30}
    ];
	DataSet.complaintTypeDs = jslet.data.createDataset('complaintTypeDs', complaintTypeCfg, {keyField: 'typeId', codeField: 'typeName', nameField: 'typeName', autoRefreshHostDataset:true});
	
	//投诉单号类型
	var complaintWayNoTypeCfg =[
        { name: 'complaintWayNoTypeName', type: 'S', length: 30},
        { name: 'complaintWayNoTypeId', type: 'N', length: 30}
    ];
	DataSet.complaintWayNoTypeDs = jslet.data.createDataset('complaintWayNoTypeDs', complaintWayNoTypeCfg, {keyField: 'complaintWayNoTypeId', codeField: 'complaintWayNoTypeName', nameField: 'complaintWayNoTypeName', autoRefreshHostDataset:true});
	
	var fldCfg = [
	    {name: 'complaintNo', type: 'S', length: 30, label: '流水号', readOnly:true},
  		{name: 'complaintBranch', type: 'S', length: 30, label: '投诉网点', displayWidth: 12, lookup: {dataset: "branchDs"}, readOnly:true},
  		{name: 'complainter', type: 'N', length: 10, label: '投诉人', displayWidth: 12, lookup: {dataset: "userDs"}, readOnly:true},
  		{name: 'contactsPhone',   type: 'S', length: 60, label: '联系电话', displayWidth: 12, required:true},
  		{name: 'complaintWayNoTypeId',   type: 'N', length: 10, label: '投诉单号类型', displayWidth: 10, required:true, lookup:{dataset: 'complaintWayNoTypeDs'}},
  		{name: 'waybillNo',   type: 'S', length: 30, label: '投诉单号', displayWidth: 15, required:true},
  		{name: 'complaintType',   type: 'N', length: 10, label: '投诉类型', displayWidth: 10, required:true, lookup:{dataset: 'complaintTypeDs'}},
  		{name: 'complaintedBranch',   type: 'S', length: 30, label: '被投诉网点', displayWidth: 10, required:true, lookup:{dataset:"branchDs"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByBranchCode"}},
  		{name: 'complaintedPeople',   type: 'S', length: 200, label: '被投诉人', displayWidth: 10, lookup:{dataset: 'staffDs'}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByStaffCode"}},
  		{name: 'claimAmount', type: 'N', length: 10, label: '索赔金额', scale:2, displayWidth: 15},
  		{name: 'complaintContent',   type: 'S', length: 500, label: '投诉内容', displayWidth: 15, required:true},
  		{name : 'attachUrl' , type : 'S' , length : 100 , displayWidth : 10 , label : '上传附件'}, 
        {name : 'attachName' , type : 'S' , length : 100 , displayWidth : 10 , label : '附件名称'}, 
  	];
	
	DataSet.complaintDs = jslet.data.createDataset('complaintDs', fldCfg);
	
	module.exports = DataSet;
});