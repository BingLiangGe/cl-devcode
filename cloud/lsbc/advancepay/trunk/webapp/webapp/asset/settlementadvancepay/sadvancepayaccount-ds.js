define(function(require,exports,module){
	//引入jslet包
	var jslet = require("jslet-ui"),
		fldCfg=[],
		Cache = require("bizcommon").bizcache;
	
	var Utils = require('common').utils;
	
	var user = Utils.getUser();
	
	var branchCode = user.branchCode, 
		innerCode = user.innerCode,
		settlementCenter = user.settlementCenter;
	
	// 加载同步器
    var DataSet = {};
	//下拉数据
	DataSet.accountState = jslet.data.createEnumDataset('accountState','0:停用,1:启用');
	
	DataSet.accountType = jslet.data.createEnumDataset('accountType','0:常用费用,1:代收货款');
	// 使用网点
	rebranchfldCfg = [
	                  { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : true},
	                  { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
	                  { name: 'branchName ', type: 'S', length: 12, label: '网点名称',visible : true}         
	                ];
	DataSet.rebranchDs = jslet.data.createDataset('rebranchDs', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});
	DataSet.operatorbranchDs = jslet.data.createDataset('operatorbranchDs', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});         
	DataSet.branchDsNoDisabled = jslet.data.createDataset('branchDsNoDisabled', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});      
	Cache.queryData("pub_branch").done(
	       	function(data){
	       		if(data){							
	           		DataSet.rebranchDs.dataList(data);   	
//	           		DataSet.operatorbranchDs.dataList(data);   	
//	           		DataSet.operatorbranchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
//	           		DataSet.operatorbranchDs.filtered(true);
	           		
	           		//DataSet.branchDsNoDisabled.dataList(data);
	        	//	DataSet.branchDsNoDisabled.fixedFilter('[isEnabled] == "1"' );
	        	//	DataSet.branchDsNoDisabled.filtered(true);
	           	}
	       	});

	//定义查询列的表头属性
	fldCfg = [
		 { name: 'branchCode', type: 'S', length: 10,label: '网点名称',displayWidth: 15,lookup: {dataset:"operatorbranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
	     { name: 'accountState', type: 'N', length: 4,label: '账户状态',lookup: {dataset:"accountState"}, nullText:'(全部)',displayWidth: 6},
	     { name: 'alertBalance', type: 'B', length: 1, label: '余额小于警戒金额' ,trueValue:1,falseValue:0},
	     { name: 'closeSysAmount', type: 'B', length: 1, label: '余额小于系统关闭金额' ,trueValue:1,falseValue:0},
	     { name: 'advancepayType', type: 'S', length: 15, label: '货款预付款(1:货款预付款；2：结算预付款)',defauleValue: 2, visible : false},
	];
	// 创建表的数据集
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', fldCfg);
	
	//定义表头属性
	fldCfg = [
	     { name: 'accountId', type: 'S', length: 15, label: '账户编号', displayWidth: 8,aggraded:true,require:true,readOnly:true},
	     { name: 'center', type: 'S', length: 10,label: '中心名称',displayWidth: 10,lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}, required: true},
		 { name: 'branchCode', type: 'S', length: 10,label: '网点名称',displayWidth: 10,lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}, readOnly:true},
		 { name: 'accountName', type: 'S', length: 10,label: '账户名称',displayWidth: 10,require:true},
		 { name: 'accountType', type: 'S', length: 10,label: '账户类型',lookup: {dataset:"accountType"},displayWidth: 10,required:true},
		 { name: 'currentBalance', type: 'N',length : 10,displayWidth : 10,aggraded:true,scale:2,length:10,label: '当前余额'},
	     { name: 'alertBalance', type: 'N',length : 10,displayWidth : 10,label: '警戒金额',scale:2,required:true},
	     { name: 'closeSysAmount', type: 'N',length : 10,displayWidth : 10,label: '关闭系统金额',scale:2,required:true},
	     { name: 'startTime',type : 'D',length : 15,displayFormat:'yyyy-MM-dd hh:mm:ss',label : '启用时间',readOnly:true},
	     { name: 'accountState', type: 'S', length: 4,label: '账户状态',lookup: {dataset:"accountState"},required:true,defaultValue:'1',displayWidth: 6},
	     { name: 'remark', type: 'S', length: 50, label: '备注', displayWidth: 10},
	     { name: 'advancepayType', type: 'S', length: 15, label: '货款预付款(1:货款预付款；2：结算预付款)',defauleValue: 2, visible : false},
	];
	
	DataSet.dsMainList = jslet.data.createDataset('dsMainList', fldCfg);
	//添加数据集
	fldCfg = [
	 	     { name: 'accountId', type: 'S', length: 15, label: '序号', displayWidth: 15,aggraded:true,readOnly:true},
	 	     { name: 'center', type: 'S', length: 10,label: '中心名称',displayWidth: 15,lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}, required: true},
	 	 	 { name: 'branchCode', type: 'S', length: 8,label: '网点名称',displayWidth: 8,lookup:{dataset:"branchDsNoDisabled"}, tabIndex:"2"},
	 	 	 { name: 'accountName', type: 'S', length: 10,label: '账户名称',displayWidth: 10,require:true},
	 	 	 { name: 'accountType', type: 'S', length: 10,label: '账户类型',lookup: {dataset:"accountType"},required:true,defaultValue:'0',displayWidth: 10},
	 	     { name: 'currentBalance', type: 'N',length : 10,displayWidth : 10,scale:2,label: '当前余额'},
	 	     { name: 'alertBalance', type: 'N',length : 10,displayWidth : 10,label: '警戒金额',scale:2,required:true},
	 	     { name: 'closeSysAmount', type: 'N',length : 10,displayWidth : 10,label: '关闭系统金额',scale:2,required:true},
	 	     { name: 'startTime',type : 'D',length : 15,displayFormat:'yyyy-MM-dd hh:mm:ss',label : '启用时间',readOnly:true},
	 	     { name: 'accountState', type: 'S', length: 4,label: '账户状态',lookup: {dataset:"accountState"},required:true,defaultValue:'1',displayWidth: 6},
	 	     { name: 'remark', type: 'S', length: 50, label: '备注', displayWidth: 10},
	 	     { name: 'advancepayType', type: 'S', length: 15, label: '货款预付款(1:货款预付款；2：结算预付款)',defauleValue: 2, visible : false},
	 	];
	DataSet.dsAddList = jslet.data.createDataset('dsAddList', fldCfg);
	module.exports = DataSet;
			
});
