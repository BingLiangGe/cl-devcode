define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache=require("common").bizcache,
	DataSet = {};
	
	//得到当前租户ID
	var tenantId = sessionStorage.getItem('tenantId');
	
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
	Cache.queryData("pub_complainttype").done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
			DataSet.dsUser.fixedFilter('[tenantId] == "'+tenantId+'"');//根据租户过滤
			DataSet.dsUser.filtered(true);
		}
	});
	
    //用户信息
	fld = [
	     {name : 'userName',type : 'S',displayWidth : 12,label : '用户名称'}, 
	     {name : 'userCode',type : 'S',displayWidth : 12,label : '用户编号'}, 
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
    		DataSet.dsUser.fixedFilter('[tenantId] == "'+tenantId+'"');//根据租户过滤
			DataSet.dsUser.filtered(true);
    	}
    });
			
	//投诉查询数据集
	var fldCfg = [
	   { name: 'wayBillNo', type: 'S', length: 30,label: '投诉单号'},
	   { name: 'complaintBranch', type : 'S',length: 30, label : '投诉网点',lookup:{dataset:"dsBranch"},},
	   { name: 'complainter', type : 'S',length: 30, label : '投诉人',lookup:{dataset:"dsUser"}},
	   { name: 'complaintType', type : 'S',length: 30, label : '投诉类型',lookup:{dataset:"dsBranch"},nullText:'全部'},
	   { name: 'complaintedBranch', type : 'S',length: 30, label : '被投诉网点',lookup:{dataset:"dsBranch"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByBranchCode"},},
	   { name: 'complaintedPeople', type : 'S',length: 30, label : '被投诉人'},
	   { name: 'auditState', type : 'N',length: 30, label : '审批状态',lookup:{dataset:"complaintStateDs"},nullText:'全部'},
	   {name: 'complaintTime', length: 19, type: 'D', label: '投诉时间',displayFormat:'yyyy-MM-dd hh:mm:ss', valueStyle:1,}
	   ];
	DataSet.dsCriteria = new jslet.data.createDataset('dsCriteria', fldCfg);
	
	//投诉管理数据集
	var fldCfg = [
       { name: 'replyAction',  type: 'S', length: 15,displayWidth: 5, label: '处理', fixedValue: '<span class="tbl-cell-event" >回复</span>', alignment:'center',  displayWidth: 4, readOnly: true, 
 		   urlExpr: "", urlTarget:'_self'},//"javascript:showWayBillAction(\'" +[wayBillNo]+ "\')"
	   { name: 'checkAction',  type: 'S', length: 15,displayWidth: 5, label: '查看', fixedValue: '<span class="tbl-cell-event" >详情</span>', alignment:'center',  displayWidth: 4, readOnly: true, 
 		   urlExpr: '', urlTarget:'_self'},//"javascript:showWayBillAction(\'" +[wayBillNo]+ "\')"
	   { name: 'complaintNo', type: 'S', length: 30, displayWidth : 8, label: '投诉流水号'},
	   { name: 'complaintTime', length: 19, displayWidth : 11, type: 'D', label: '投诉时间', displayFormat:'yyyy-MM-dd hh:mm:ss', valueStyle:1},
	   { name: 'complaintBranch', type : 'S', length: 30, displayWidth : 8, label : '投诉网点', lookup:{dataset:"dsBranch"}},
	   { name: 'complainter', type : 'S',length: 30, displayWidth : 6, label : '投诉人',lookup:{dataset:"dsUser"}},
	   { name: 'contactsPhone', type : 'S',length: 30, displayWidth : 8,label : '投诉人电话'},
	   { name: 'wayBillNo', type: 'S', length: 30, displayWidth : 8, label: '投诉单号'},
	   { name: 'complaintType', type : 'S',length: 30, displayWidth : 4,label : '投诉类型',lookup:{dataset:"dsBranch"}},
	   { name: 'complaintedBranch', type : 'S',length: 30, displayWidth : 8, label : '被投诉网点',lookup:{dataset:"dsBranch"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByBranchCode"},},
	   { name: 'complaintedPeople', type : 'S',length: 30, displayWidth : 6, label : '被投诉人'},
	   { name: 'claimAmount', type : 'N',length: 10, displayWidth : 6, scale:2, aggraded:true, label : '索赔金额'},
	   { name: 'complaintContent', type : 'S',length: 500, displayWidth : 12, label : '投诉内容'},
	   { name: 'auditState', type : 'S',length: 30, displayWidth : 6,label : '投诉状态',lookup:{dataset:"complaintStateDs"}},
	   { name: 'auditor', type : 'S',length: 30, displayWidth : 6, label : '审批人',lookup:{dataset:"dsUser"}},
	   {name: 'auditTime', length: 19, displayWidth : 11, type: 'D', label: '审批时间',displayFormat:'yyyy-MM-dd hh:mm:ss', valueStyle:1}
	   ];
	DataSet.dsComplaints = new jslet.data.createDataset('dsComplaints', fldCfg);
	
	module.exports = DataSet;
});