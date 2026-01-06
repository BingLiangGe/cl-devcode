/**
 * Title: 投诉查询
 * Author: Hardy.cui
 * Date: 2015-11-05
 */

define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache,
	DataSet = {};
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	//得到当前租户ID
	var tenantId = user.tenantId;
	
	//所有网点
	var branchCfg = [ 
	         {name : 'branchCode',type : 'S',displaywidth:12, label : '网点编号'},
	         {name : 'branchName',type : 'S',displaywidth:12, label : '网点名称'},
	         {name : 'tenantId',type : 'N',displayWidth : 15,label : '租户ID',visible:false}
	];
	
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',branchCfg, 
			{keyField: 'branchCode',codeField: 'branchCode', nameField: 'branchName', autoRefreshHostDataset: true}
	);
	//去缓存中查询网点数据
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
			DataSet.dsBranch.fixedFilter('[tenantId] == "'+tenantId+'"');//根据租户过滤
			DataSet.dsBranch.filtered(true);
		}
	});
	
	//处理状态
	DataSet.complaintStateDs = jslet.data.createEnumDataset('complaintStateDs','0:未处理, 1:已处理,2:已审批');
	
	//投诉类型
	var typeCfg = [
		{name:'typeId', type:'N', length:11, label:'投诉类型ID'},
		{name:'typeName', type:'S', length:60, label:'投诉类型'},
		{name : 'tenantId',type : 'N',displayWidth : 15,label : '租户ID',visible:false}
       ];
	DataSet.complaintTypeDs = jslet.data.createDataset('complaintTypeDs',typeCfg,
			{keyField:'typeId',codeField: 'typeName', nameField: 'typeName', autoRefreshHostDataset: true}
	);	
	//去缓存中查询投诉类型
	Cache.queryData("cp_complainttype").done(function(data){
		if(data){ 
			DataSet.complaintTypeDs.dataList(data);
			DataSet.complaintTypeDs.fixedFilter('[tenantId] == "'+tenantId+'"');//根据租户过滤
			DataSet.complaintTypeDs.filtered(true);
		}
	});
	
    //用户信息
	fld = [
	     {name : 'userName',type : 'S',displayWidth : 12,label : '用户名称'}, 
	     {name : 'userCode',type : 'S',displayWidth : 12,label : '用户编号'}, 
	     {name : 'branchCode',type : 'S',displaywidth:12, label : '网点编号',visible:false},
	     {name : 'userId',type : 'N',displayWidth : 15,label : '用户ID',visible:false},
	     {name : 'tenantId',type : 'N',displayWidth : 15,label : '租户ID',visible:false}
    ];
	DataSet.dsUser = new jslet.data.createDataset('dsUser', fld,
		     {keyField: 'userId',codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset: true}
	);
	//去缓存中查询用户信息
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		DataSet.dsUser.dataList(data);
    	}
    });
	
	//员工信息
	var staffCfg =[
         { name: 'staffId', type: 'S', displayWidth: 10, length: 30, visible:false},
         { name: 'staffCode', type: 'S', displayWidth: 10, length: 30},
         { name: 'staffName', type: 'S', displayWidth: 10, length: 30},
         { name: 'branchCode', type: 'S', displayWidth: 10, length: 30,visible:false},
    ];
  	DataSet.staffDs = jslet.data.createDataset('staffDs', staffCfg, {keyField: 'staffId', codeField: 'staffCode', nameField: 'staffName', autoRefreshHostDataset:true});
  	Cache.queryData("pub_staff").done(function(data){
  		if(data){
  			DataSet.staffDs.dataList(data);
  		}
  	});
	
    //投诉单号类型
	var complaintWayNoTypeCfg =[
        { name: 'complaintWayNoTypeName', type: 'S', length: 30},
        { name: 'complaintWayNoTypeId', type: 'N', length: 30},
        { name: 'complaintWayNoTypeUrl', type: 'S', length: 60, visible: false}
    ];
	DataSet.complaintWayNoTypeDs = jslet.data.createDataset('complaintWayNoTypeDs', complaintWayNoTypeCfg, {keyField: 'complaintWayNoTypeId', codeField: 'complaintWayNoTypeName', nameField: 'complaintWayNoTypeName', autoRefreshHostDataset:true});
	
	Cache.queryData('cp_complaintwaynotype').done(function(data){
		if(data){
			DataSet.complaintWayNoTypeDs.dataList(data);
		}
	});
	//投诉查询数据集
	var fldCfg = [  
	   { name: 'wayBillNo', type: 'S', length: 30,label: '投诉单号',editControl:'DBTextArea'},
	   { name: 'complaintBranch', type : 'S',length: 30, label : '投诉网点',lookup:{dataset:"dsBranch"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByBranchCode"},},
	   { name: 'complainter', type : 'N',length: 30, label : '投诉人',lookup:{dataset:"dsUser"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByUserCode"},},
	   { name: 'complaintType', type : 'N',length: 30, label : '投诉类型',lookup:{dataset:"complaintTypeDs"},nullText:'全部'},
	   { name: 'complaintedBranch', type : 'S',length: 30, label : '被投诉网点',lookup:{dataset:"dsBranch"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByBranchCode"},},
  	   { name: 'complaintedPeople',   type: 'S', length: 200, label: '被投诉人', displayWidth: 10,lookup: {dataset: "staffDs"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByStaffCode"}}, 
	   { name: 'auditState', type : 'N',length: 30, label : '审批状态',lookup:{dataset:"complaintStateDs"},nullText:'全部'},
	   { name: 'complaintTime', length: 19, type: 'D', label: '投诉时间',displayFormat:'yyyy-MM-dd hh:mm:ss', valueStyle:1,}
	   ];
	DataSet.dsCriteria = new jslet.data.createDataset('dsCriteria', fldCfg);
	
	//投诉管理数据集 
	var fldCfg = [
       { name: 'replyAction',  type: 'S', length: 15,displayWidth: 5, label: '处理', fixedValue: '<span class="tbl-cell-event" >回复</span>', alignment:'center',  aggraded:true, displayWidth: 4, readOnly: true, 
 		   urlExpr: '"javascript:showReplyAction()"', urlTarget:'_self'},
	   { name: 'checkAction',  type: 'S', length: 15,displayWidth: 5, label: '查看', fixedValue: '<span class="tbl-cell-event" >详情</span>', alignment:'center',  displayWidth: 4, readOnly: true, 
 		   urlExpr: '"javascript:showDetailAction()"', urlTarget:'_self'},
	   { name: 'complaintId', type: 'N', length: 11, label: '投诉ID', visible:false},
	   { name: 'complaintNo', type: 'S', length: 30, displayWidth : 8, label: '投诉流水号'},
	   { name: 'complaintTime', length: 19, displayWidth : 11, type: 'D', label: '投诉时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	   { name: 'complaintBranch', type : 'S', length: 30, displayWidth : 8, label : '投诉网点', lookup:{dataset:"dsBranch"}},
	   { name: 'complainter', type : 'N',length: 30, displayWidth : 6, label : '投诉人',lookup:{dataset:"dsUser"}},
	   { name: 'contactsPhone', type : 'S',length: 30, displayWidth : 8,label : '投诉人电话'},
	   { name: 'complaintWayNoTypeId', type : 'N',length: 30, displayWidth : 10,label : '投诉单号类型',lookup:{dataset:"complaintWayNoTypeDs"}},
	   { name: 'wayBillNo', type: 'S', length: 30, displayWidth : 8, label: '投诉单号', urlExpr: '"javascript:showWayBillAction()"', urlTarget: 'clk', alignment:'center'},
	   { name: 'complaintType', type : 'N',length: 30, displayWidth : 6,label : '投诉类型',lookup:{dataset:"complaintTypeDs"}},
	   { name: 'complaintedBranch', type : 'S',length: 30, displayWidth : 8, label : '被投诉网点',lookup:{dataset:"dsBranch"}},
	   { name: 'complaintedPeople', type : 'S',length: 30, displayWidth : 6, label : '被投诉人', lookup:{dataset:"staffDs"}}, 
	   { name: 'claimAmount', type : 'N',length: 10, displayWidth : 6, scale:2, aggraded:true, label : '索赔金额'},
	   { name: 'payforAmount', type : 'N',length: 10, displayWidth : 6, scale:2, aggraded:true, label : '赔偿金额'},
	   { name: 'complaintContent', type : 'S',length: 500, displayWidth : 12, label : '投诉内容'},
	   { name: 'auditState', type : 'S',length: 30, displayWidth : 6,label : '投诉状态',lookup:{dataset:"complaintStateDs"}},
	   { name: 'handler', type : 'S',length: 30, displayWidth : 6, label : '中心处理人',lookup:{dataset:"dsUser"}},
	   { name: 'handleBranch', type : 'S', length: 30, displayWidth : 8, label : '中心处理网点', lookup:{dataset:"dsBranch"}},
	   { name: 'handleTime', length: 19, displayWidth : 11, type: 'D', label: '中心处理时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	   { name: 'handleResult', type : 'S',length: 500,label : '中心调查结果'},
	   { name: 'auditor', type : 'S',length: 30, displayWidth : 6, label : '审批人',lookup:{dataset:"dsUser"}},
	   { name: 'auditBranch', type : 'S', length: 30, displayWidth : 8, label : '审批网点', lookup:{dataset:"dsBranch"}},
	   { name: 'auditTime', length: 19, displayWidth : 11, type: 'D', label: '审批时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	   { name: 'replyInfo', type : 'S',length: 500,  displayWidth:20, label : '网点回复内容'},
	   { name: 'tongyichuli', type : 'B',length: 10,label : '同意处理' ,trueValue : 1, falseValue : 0,defaultValue:0, falseText:'未处理', trueText:'已处理' },
	   { name: 'shenpitongguo', type : 'B',length: 10,label : '审批通过' ,trueValue : 1, falseValue : 0,defaultValue:0, falseText:'未审批', trueText:'已审批' },
	   { name: 'attachName', type : 'S',length: 100,  displayWidth:10, label : '附件名称', visible : false},
	   { name: 'attachUrl', type : 'S',length: 100,  displayWidth:10, label : '附件地址', visible : false},
	   { name: 'attachUrlShow', type : 'S',length: 100,  displayWidth:10, label : '附件',
		   formula: '"<a target=\'_blank\'  style=\'color:blue!important\' data-href=\'" +[attachUrl]+ "\' onclick=\'previewImage(this)\'>" +([attachName]==null?\'\':[attachName])+ "</a>"'},
	   ];
	DataSet.dsComplaints = new jslet.data.createDataset('dsComplaints', fldCfg);
	
	//投诉管理数据集 
	var fldCfg = [
	   { name: 'complaintId', type: 'N', length: 11, label: '投诉ID', visible:false},
	   { name: 'complaintNo', type: 'S', length: 30, displayWidth : 8, label: '投诉流水号'},
	   { name: 'complaintBranch', type : 'S', length: 30, displayWidth : 8, label : '投诉网点', lookup:{dataset:"dsBranch"}},
	   { name: 'complaintTime', length: 19, displayWidth : 11, type: 'D', label: '投诉时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	   { name: 'complainter', type : 'N',length: 30, displayWidth : 6, label : '投诉人',lookup:{dataset:"dsUser"}},
	   { name: 'contactsPhone', type : 'S',length: 30, displayWidth : 8,label : '联系电话',required:true},
	   { name: 'complaintWayNoTypeId', type : 'N',length: 30, displayWidth : 4,label : '投诉单号类型',lookup:{dataset:"complaintWayNoTypeDs"}},
	   { name: 'wayBillNo', type: 'S', length: 30, displayWidth : 8, label: '投诉单号'},
	   { name: 'complaintType', type : 'N',length: 30, displayWidth : 4,label : '投诉类型',lookup:{dataset:"complaintTypeDs"},required:true},
	   { name: 'complaintedBranch', type : 'S',length: 30, displayWidth : 8, label : '被投诉网点',required:true,lookup:{dataset:"dsBranch"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByBranchCode"},},
  	   { name: 'complaintedPeople',  type: 'S', length: 200, label: '被投诉人', displayWidth: 10, lookup: {dataset: "staffDs"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByStaffCode"}}, 
	   { name: 'claimAmount', type : 'N',length: 10, displayWidth : 6, scale:2, aggraded:true, label : '索赔金额'},
	   { name: 'payforAmount', type : 'N',length: 10, displayWidth : 6, scale:2, aggraded:true, label : '赔偿金额'}, 
	   { name: 'complaintContent', type : 'S',length: 500, displayWidth : 12, label : '投诉内容', editControl:'DBTextArea',required:true},
	   { name: 'handleResult', type : 'S',length: 500,editControl:'DBTextArea',label : '中心调查结果'},
	   { name: 'handleBranch', type : 'S', length: 30, displayWidth : 8, label : '中心处理网点', lookup:{dataset:"dsBranch"}},
	   { name: 'handleTime', length: 19, displayWidth : 11, type: 'D', label: '中心处理时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	   { name: 'handler', type : 'S',length: 30, displayWidth : 6, label : '中心处理人',lookup:{dataset:"dsUser"}},
	   { name: 'auditor', type : 'S',length: 30, displayWidth : 6, label : '审批人',lookup:{dataset:"dsUser"}},
	   { name: 'auditTime', length: 19, displayWidth : 11, type: 'D', label: '审批时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	   { name: 'auditBranch', type : 'S', length: 30, displayWidth : 8, label : '审批网点', lookup:{dataset:"dsBranch"}},
	   { name: 'auditState', type : 'S',length: 30, displayWidth : 6,label : '投诉状态',lookup:{dataset:"complaintStateDs"}},
	   { name: 'replyInfo', type : 'S',length: 500,  label : '网点回复内容', editControl:'DBTextArea',},
	   { name: 'replyContent', type : 'S',length: 500,  label : '回复', editControl:'DBTextArea',},
	   { name: 'tongyichuli', type : 'B',length: 10,label : '同意处理' ,trueValue : 1, falseValue : 0,defaultValue:0, falseText:'未处理', trueText:'已处理' }, 
	   { name: 'shenpitongguo', type : 'B',length: 10,label : '审批通过' ,trueValue : 1, falseValue : 0 ,defaultValue:0, falseText:'未审批', trueText:'已审批' },
	   { name: 'attachName', type : 'S',length: 100,  displayWidth:10, label : '附件名称', visible: false,},
	   { name: 'attachUrl', type : 'S',length: 100,  displayWidth:10, label : '附件地址', visible: false,},
	   { name: 'attachUrlShow', type : 'S',length: 100,  displayWidth:10, label : '附件',
		   formula: '"<a target=\'_blank\'  style=\'color:blue!important\' data-href=\'" +[attachUrl]+ "\' onclick=\'previewImage(this)\'>" +([attachName]==null?\'\':[attachName])+ "</a>"'},
	   ];
	DataSet.dsComplaintsDetail = new jslet.data.createDataset('dsComplaintsDetail', fldCfg);
	
	module.exports = DataSet;
});