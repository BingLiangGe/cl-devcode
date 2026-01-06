define(function(require,exports,module){
	//引入jslet包
	var jslet = require("jslet-ui"),
		  fldCfg=[],
		  Utils = require("common").utils;
		  Cache = require("bizcommon").bizcache;
	
	var Utils = require("common").utils;
	var user = Utils.getUser();
	
	//当前登录的用户信息
	var userCode = user.userCode,
		tenantId = user.tenantId,
		branchCode = user.branchCode,
		innerCode = user.innerCode,
	    settlementCenter = user.settlementCenter;
	// 加载同步器
    var DataSet = {};
	//下拉数据
	DataSet.dsreceiveState = jslet.data.createEnumDataset('receiveState','0:未收款,1:已收款');
	//下拉数据
	DataSet.dsreceiveState1 = jslet.data.createEnumDataset('receiveState1','false:未收款,true:已收款');
	
	//检查是否入库
	DataSet.enterStockState = jslet.data.createEnumDataset('enterStockState','false:未入库,true:已入库');
	// 使用网点
	rebranchfldCfg = [
	                  { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : true},
	                  { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
	                  { name: 'branchName ', type: 'S', length: 12, label: '网点名称',visible : true}         
	                ];
	DataSet.rebranchDs = jslet.data.createDataset('rebranchDs', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});
	DataSet.operatorbranchDs = jslet.data.createDataset('operatorbranchDs', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});         
	Cache.queryData("pub_branch").done(
	       	function(data){
	       		if(data){							
	           		DataSet.rebranchDs.dataList(data);   	
	           		DataSet.operatorbranchDs.dataList(data);   	
	           		DataSet.operatorbranchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
	           		DataSet.rebranchDs.fixedFilter('like([innerCode], "' + innerCode + '%") || [branchCode] =="'+settlementCenter+'"');
	           		DataSet.operatorbranchDs.filtered(true);
	           		DataSet.rebranchDs.filtered(true);
	           		
	           		DataSet.dsCriteria.setFieldValue("releaseBranch",branchCode);
	           	}
	       	});
	
	//物料单位
	var materialUnit=[
	          { name: 'materialUnitId', type: 'N', length: 10, label: '物料单位Id',visible : true},
	          { name: 'materialUnitCode', type: 'S', length: 10, label: '物料单位编码',visible : true},
	          { name: 'materialUnitName', type: 'S', length: 10, label: '物料单位名称',visible : true}
	    ];
	DataSet.dsMaterialUnit = jslet.data.createDataset('dsMaterialUnit',materialUnit, {keyField: 'materialUnitId',codeField: 'materialUnitName', nameField: 'materialUnitName',  autoRefreshHostDataset: true});
	Cache.queryData("mat_materialunit").done(function(data){
		DataSet.dsMaterialUnit.dataList(data);
		DataSet.dsMaterialUnit.filtered(true);
	});
	
	//包装单位
	var materialPackUnit=[
	          { name: 'materialPackUnitId', type: 'N', length: 10, label: '物料单位Id',visible : true},
	          { name: 'materialPackUnitCode', type: 'S', length: 10, label: '物料单位编码',visible : true},
	          { name: 'materialPackUnitName', type: 'S', length: 10, label: '物料单位名称',visible : true}
	    ];
	DataSet.dsMaterialPackUnit = jslet.data.createDataset('dsMaterialPackUnit',materialPackUnit, {keyField: 'materialPackUnitId',codeField: 'materialPackUnitName', nameField: 'materialPackUnitName',  autoRefreshHostDataset: true});
	Cache.queryData("mat_materialpackunit").done(function(data){
		DataSet.dsMaterialPackUnit.dataList(data);
		DataSet.dsMaterialPackUnit.filtered(true);
	});
	
     // pub_material 物料名称
	var materialFldCfg=[ { name: 'materialId', type: 'N', label: '物料ID', length: 30, displayWidth:10, visible : false},
	                     { name: 'materialCode', type: 'S', label: '物料编码', length: 30, displayWidth:10},
	                     { name: 'materialUnitId', type: 'N', length: 10, label: '物料单位Id', lookup: {dataset:"dsMaterialUnit"}, visible : false},
	                     { name: 'materialPackUnitId', type: 'N', length: 10, label: '包装单位Id', lookup: {dataset:"dsMaterialPackUnit"}, visible : false},
	                     { name: 'materialName', type: 'S', label: '物料名称', length: 30, displayWidth:10,visible:true},
	                     { name: 'state', type: 'N', length: 10, label: '物料状态',visible:false}
	];
	DataSet.dsMaterial = jslet.data.createDataset('dsMaterial',materialFldCfg, {keyField: 'materialId',codeField: 'materialName', nameField: 'materialName',  autoRefreshHostDataset: true});
	
	Cache.queryData("mat_materialmaintain").done(function(data){
		DataSet.dsMaterial.dataList(data);
		DataSet.dsMaterial.filtered(true); 
	});
	
	//操作人
	var userFldCfg=[{ name: 'userId', type: 'S', length: 10, label: '网点编码',visible : false},
			          { name: 'userName', type: 'S', length: 15, label: '网点名称',visible : true}
			          ];
	DataSet.dsUser = jslet.data.createDataset('dsUser',userFldCfg,{keyField: 'userId',codeField: 'userName', nameField: 'userName',  autoRefreshHostDataset: true});
    Cache.queryData('pub_user').done(function(data){
	    	if(data){
	    		DataSet.dsUser.dataList(data);
	    		DataSet.dsUser.filtered(true); 
	    	}
	    })
	
	    //物料名称2
	var materialFldCfgtwo =[{ name: 'materialId', type: 'N', label: '物料ID', length: 30, displayWidth:10, visible : false},
		                     { name: 'materialCode', type: 'S', label: '物料编码', length: 30, displayWidth:10},
		                     { name: 'materialUnitId', type: 'N', length: 10, label: '物料单位Id', lookup: {dataset:"dsMaterialUnit"}, visible : false},
		                     { name: 'materialPackUnitId', type: 'N', length: 10, label: '包装单位Id', lookup: {dataset:"dsMaterialPackUnit"}, visible : false},
		                     { name: 'materialName', type: 'S', label: '物料名称', length: 30, displayWidth:10,visible:true},
		                     { name: 'state', type: 'N', length: 10, label: '物料状态',visible:false}
		];	
	DataSet.dsMaterialCode = jslet.data.createDataset('dsMaterialCode', materialFldCfgtwo, {keyField: 'materialId', codeField: 'materialName', nameField: 'materialName', autoRefreshHostDataset:true});
	Cache.queryData("mat_materialmaintain").done(
			function(data){
				if(data){
		    		DataSet.dsMaterialCode.dataList(data);     	
		    		DataSet.dsMaterialCode.filtered(true); 
		    	} 
	});
	
	//申购网点
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 30, displayWidth:10},
	                   { name: 'innerCode ', type: 'S', length: 20, label: '网点内码',visible : false},
	                   { name: 'branchName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(
			function(data){
				if(data){		
		    		DataSet.dsBranch.dataList(data);     		
		  			DataSet.dsBranch.fixedFilter('like([innerCode], "' + user.innerCode + '%")');
					DataSet.dsBranch.filtered(true);
		    	}
			});
	
	//定义查询列的表头属性
	fldCfg = [
	     { name: 'releaseNo', type: 'S', length: 5000, label: '单号', displayWidth: 10, editControl:'DBTextArea'},
	     { name: 'materialId', type : 'S',label : '物料名称',displayWidth : 15,length : 10,lookup:{dataset:"dsMaterial"}, editControl:' {"type": "DBAutoComplete"}'},
		{ name: 'applyBranch', type: 'S', length: 60, lookup: {dataset:"dsBranch"}, label: '申购网点', displayWidth: 12},
	     { name: 'releaseBranch', type: 'S', length: 10,label: '发放网点',displayWidth: 15,lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
		 { name: 'releaseDate', type: 'D', label: '发放时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:false,valueStyle:1,required: true}
	];
	// 创建表的数据集
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', fldCfg);
	
	//定义表头属性
	fldCfg = [
	 	     { name: 'releaseNo', type: 'S', length: 5000, label: '发放单号', displayWidth: 10, readOnly:true,mergeSame:true},
	 	    { name: 'applicationNo', type: 'S', length: 5000, label: '申购单号', displayWidth: 10, readOnly:true,mergeSame:true},    
		{ name: 'applicationId', type: 'N', length: 11,label: '申购ID',displayWidth: 6, readOnly:true,visible:false},
		{ name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false},
		{ name: 'materialId', type: 'N', length: 60, lookup: {dataset:"dsMaterialCode"},editControl:'DBAutoComplete',label: '物料编码', displayWidth: 12, readOnly:true},       
		{ name: 'materialName', type: 'S', length: 60, label: '物料名称', displayWidth: 12, disabled:true, formula:"[materialId.materialName]", readOnly:true},
		{ name: 'applyPacks', type: 'N', length: 60, label: '申购包装数', displayWidth: 12, readOnly:true,aggraded:true},
        { name: 'materialPackUnitId', type: 'S', length: 60, formula:"[materialId.materialPackUnitId.materialPackUnitName]", label: '包装单位', displayWidth: 12, readOnly:true},
		{ name: 'applyQuantity', type: 'N', length: 60, label: '申购数量', displayWidth: 12, readOnly:true},
		{ name: 'quantity', type: 'N', length: 60, label: '实发数量', displayWidth: 12, readOnly:true},
        { name: 'materialUnitId', type: 'S', length: 60, formula:"[materialId.materialUnitId.materialUnitName]", label: '物料单位', displayWidth: 12, readOnly:true},
		{ name: 'applyBranch', type: 'S', length: 60, lookup: {dataset:"dsBranch"}, label: '申购网点', displayWidth: 12, readOnly:true},
		 { name: 'applicant', type: 'N', length: 60, lookup: {dataset:"dsUser"}, label: '申购人', displayWidth: 12, readOnly:true},
		{ name: 'applyTime', type: 'D', label: '申购时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12, readOnly:true},
		{ name: 'startNo', type: 'S', length: 50, label: '起始单号', displayWidth: 10, regularExpr:/^\D*\d+$/, regularMessage:'起始单号只能是字母开头数字结尾或者纯数字', readOnly:false},
		{ name: 'endNo', type: 'S', length: 50, label: '终止单号', displayWidth: 10, regularExpr:/^\D*\d+$/, regularMessage:'终止单号只能是字母开头数字结尾或者纯数字', readOnly:false},
		{ name: 'checkExisting', type: 'B', length: 15, label: '检查是否入库', displayWidth: 10, trueValue:1,falseValue:0, lookup:"enterStockState", readOnly:false},
		{ name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 12},
		{ name: 'operator', type: 'S', length: 50, label: '操作人', displayWidth: 10,lookupSource:"dsUser"},
		{ name: 'operateBranch', type: 'S', length: 10,label: '操作网点',displayWidth: 15,lookup: {dataset:"operatorbranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},visible:false},     
	    
		{ name: 'operateTime',type : 'D',length : 15,displayFormat:'yyyy-MM-dd hh:mm:ss',label : '操作时间',required:true}, 	    
	];
	
	DataSet.dsMaterialRelease = jslet.data.createDataset('dsMaterialRelease', fldCfg);
	
	module.exports = DataSet;
			
});
