define(function(require,exports,module){
	//引入jslet包
	var jslet = require("jslet-ui"),
		  fldCfg=[],// 定义dataset结构对象
		  Cache = require("bizcommon").bizcache;//引入缓存包
	
	var Utils = require("common").utils;
	var user = Utils.getUser();
	
	//当前登录的用户信息
	var branchCode = user.branchCode,
		innerCode = user.innerCode;
	
	var DataSet = {};
	
	// 使用网点
	rebranchfldCfg = [
              { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : true},
              { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
              { name: 'branchName ', type: 'S', length: 12, label: '网点名称',visible : true}         
     ];
	DataSet.rebranchDs = jslet.data.createDataset('rebranchDs', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});  
   	Cache.queryData("pub_branch").done(
   	function(data){
   		if(data){							
       		DataSet.rebranchDs.dataList(data);  
       		DataSet.rebranchDs.fixedFilter('like([innerCode], "' + innerCode + '%") && [branchCode] != "' + branchCode + '"');
       		DataSet.rebranchDs.filtered(true);
       	}
   	});
   	// pub_material 物料名称
	var materialFldCfg=[
	      { name: 'materialId', type: 'N', length: 11, label: '物料ID',visible:false},
	      { name: 'materialCode', type: 'S', length: 10, label: '物料编号'},
          { name: 'materialName', type: 'S', length: 10, label: '物料名称'},
          { name: 'materialUnitId', type: 'N', length: 10, label: '物料单位Id',visible:false},
          { name: 'materialPackUnitId', type: 'N', length: 10, label: '包装单位Id',visible:false},
          { name: 'state', type: 'N', length: 10, label: '物料名称',visible:false}
	];
	DataSet.dsMaterial = jslet.data.createDataset('dsMaterial',materialFldCfg, {keyField: 'materialId',codeField: 'materialName', nameField: 'materialName',  autoRefreshHostDataset: true});
	
	Cache.queryData("mat_materialmaintain").done(function(data){
		DataSet.dsMaterial.dataList(data);
		DataSet.dsMaterial.fixedFilter('[state]=="'+1+'"');
		DataSet.dsMaterial.filtered(true);
	});
	
	//定义表头属性
	fldCfg = [
	     { name: 'releaseNo',type : 'S',length : 10,displayWidth : 10,label : '序号', readOnly:true, required: true},
	     { name: 'releaseDate',type : 'D',length : 15,displayFormat:'yyyy-MM-dd',label : '发放日期',required:true}, 	    
	     { name: 'materialId', type : 'S',label : '物料名称',displayWidth : 15,length : 10,lookup:{dataset:"dsMaterial"}, editControl:' {"type": "DBAutoComplete"}', required: true},
		 { name: 'useofBranch', type: 'S', length: 10,label: '使用网点',displayWidth: 15,lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}, required: true},
	     { name: 'packs', type: 'S',length : 10,displayWidth : 10,label: '包装数'},
	     { name: 'quantity', type: 'S', length: 15, label: '实际数量', displayWidth: 15, required: true},
	     { name: 'needReceive', type: 'S', length: 15, label: '应收款', displayWidth: 15},
	     { name: 'receiveState', type: 'B', length: 15, label: '收款状态', displayWidth: 5,trueValue:1,falseValue:0},
	     { name: 'startNo', type: 'S', length: 50, label: '起始单号', displayWidth: 10, regularExpr:/^\D*\d+$/, regularMessage:'起始单号只能是字母开头数字结尾或者纯数字'},
	     { name: 'endNo', type: 'S', length: 50, label: '终止单号', displayWidth: 10, regularExpr:/^\D*\d+$/, regularMessage:'终止单号只能是字母开头数字结尾或者纯数字'},
	     { name: 'remark', type: 'S', length: 50, label: '备注', displayWidth: 10},
	     { name: 'checkExisting', type: 'B', length: 15, label: '检查是否入库', displayWidth: 10,trueValue:1,falseValue:0},
	     { name: 'operator', type: 'S', length: 50, label: '操作人', displayWidth: 10},
	     { name: 'operateBranch', type: 'S', length: 50, label: '操作网点', displayWidth: 10},
	     { name: 'operateTime', type: 'S', length: 50, label: '操作时间', displayWidth: 10},
	     { name: 'applicationNo', type: 'S', length: 11,label: '申购',displayWidth: 6, readOnly:true},
	     { name: 'releaseState', type: 'N', length: 11,label: '发放状态',displayWidth: 6,visible : false}
	];
	// 创建表的数据集
	DataSet.dsMaterialRelease = jslet.data.createDataset('dsMaterialRelease', fldCfg);
	//----------------------------------new---------------------------------------
	//支付方式pub_paymethod
	var paymethodFldCfg =[{ name: 'payMethodId', type: 'N', label: '支付方式ID', length: 30, displayWidth:10},
		                  { name: 'payMethodCode', type: 'S', label: '支付方式编码', length: 30, displayWidth:10, visible : false},
		                  { name: 'payMethodName', type: 'S', label: '支付方式名称', length: 30, displayWidth:10}
			];	
	DataSet.dsPayMethod = jslet.data.createDataset('dsPayMethod', paymethodFldCfg, {keyField: 'payMethodId', codeField: 'payMethodCode', nameField: 'payMethodName', autoRefreshHostDataset:true});
	Cache.queryData("pub_paymethod").done(
			function(data){
				if(data){		
		    		DataSet.dsPayMethod.dataList(data);
		  			DataSet.dsPayMethod.fixedFilter('[payMethodName] != "月结"');
					DataSet.dsPayMethod.filtered(true);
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
	
	//物料名称2
	var materialFldCfgtwo =[{ name: 'materialId', type: 'N', label: '物料ID', length: 30, displayWidth:10, visible : false},
	                     { name: 'materialCode', type: 'S', label: '物料编码', length: 30, displayWidth:10},
	                     { name: 'materialUnitId', type: 'N', length: 10, label: '物料单位Id', lookup: {dataset:"dsMaterialUnit"}, visible : false},
	                     { name: 'materialPackUnitId', type: 'N', length: 10, label: '包装单位Id', lookup: {dataset:"dsMaterialPackUnit"}, visible : false},
	                     { name: 'materialName', type: 'S', label: '物料名称', length: 30, displayWidth:10,visible:false},
	                     { name: 'state', type: 'N', length: 10, label: '物料状态',visible:false}
		];	
	DataSet.dsMaterialCode = jslet.data.createDataset('dsMaterialCode', materialFldCfgtwo, {keyField: 'materialId', codeField: 'materialCode', nameField: 'materialCode', autoRefreshHostDataset:true});
	Cache.queryData("mat_materialmaintain").done(
			function(data){
				if(data){
					DataSet.dsMaterialCode.dataList(data);
					DataSet.dsMaterialCode.fixedFilter('[state]=="'+1+'"');
					DataSet.dsMaterialCode.filtered(true); 				  			
		    	} 
	});
		
	//用户
	var operateBranchFldCfg =[{ name: 'userId', type: 'N', length: 30,visible:false},
	                          { name: 'userCode', type: 'S', length: 30,visible:false},
	                          { name: 'userName', type: 'S', length: 30}];
	DataSet.pub_user = jslet.data.createDataset('pub_user', operateBranchFldCfg, {keyField: 'userId', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(
			function(data){
				if(data){
		    		DataSet.pub_user.dataList(data);
		    		DataSet.pub_user.filtered(true); 		
		    	}
			});
	//查询条件
	var applicationFldCfg = [
	     { name: 'applyNo', type: 'S', length: 5000, label: '申购单号', displayWidth: 10, editControl:'DBTextArea'},
		{ name: 'applyBranch', type: 'S', length: 60, lookup: {dataset:"dsBranch"},editControl:'DBAutoComplete',label: '申购网点', displayWidth: 12},
		{ name: 'materialId', type: 'N', length: 60, lookup: {dataset:"dsMaterial"},editControl:'DBAutoComplete',label: '物料名称', displayWidth: 12},
		{ name: 'payMethod', type: 'N', length: 4, label: '付款方式', displayWidth: 6,lookup: {dataset:"dsPayMethod"}},
 	   	{ name: 'applyTime', type: 'D', label: '申购时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12,valueStyle: 1},
 	   { name: 'releaseState', type: 'N', length: 11,label: '发放状态',displayWidth: 6,visible : false}
	];
	
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',applicationFldCfg)
	
	//列的表头属性 
	var materialapplicationFldCfg = [      
    	{ name: 'applicationId', type: 'N', length: 11,label: '申购ID',displayWidth: 6, readOnly:true,visible:false},
    	{ name: 'applicationNo', type: 'S', length: 11,label: '申购单号',displayWidth: 6, readOnly:true},
    	{ name: 'releaseState', type: 'N', length: 11,label: '发放状态',displayWidth: 6,visible : false},
    	{ name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false},
    	{ name: 'materialId', type: 'N', length: 60, lookup: {dataset:"dsMaterialCode"},editControl:'DBAutoComplete',label: '物料编码', displayWidth: 12, readOnly:true},       
        { name: 'materialName', type: 'S', length: 60, label: '物料名称', displayWidth: 12, disabled:true, formula:"[materialId.materialName]", readOnly:true},
        { name: 'applyPacks', type: 'N', length: 60, label: '申购包装数', displayWidth: 12, readOnly:true,aggraded:true},
        { name: 'materialUnitPackId', type: 'S', length: 60, label: '包装单位', displayWidth: 12, readOnly:true,visible:false},
        { name: 'materialPackUnitName', type: 'S', length: 60, formula:"[materialId.materialPackUnitId.materialPackUnitName]", label: '包装单位', displayWidth: 12, readOnly:true},
        { name: 'applyQuantity', type: 'N', length: 60, label: '申购数量', displayWidth: 12, readOnly:true,aggraded:true},
        { name: 'releaseQuantity', type: 'N', length: 60,formula:"[applyQuantity]", label: '实发数量', displayWidth: 12, readOnly:true},
        { name: 'payMethod', type: 'N', length: 4, label: '付款方式', displayWidth: 6,lookup: {dataset:"dsPayMethod"},editControl:'DBAutoComplete', readOnly:true,visible:false},
        
        { name: 'materialUnitId', type: 'S', length: 60, formula:"[materialId.materialUnitId.materialUnitName]", label: '物料单位', displayWidth: 12, readOnly:true},
        { name: 'applyBranch', type: 'S', length: 60, lookup: {dataset:"dsBranch"}, label: '申购网点', displayWidth: 12, readOnly:true},
        { name: 'applicant', type: 'N', length: 60, lookup: {dataset:"pub_user"}, label: '申购人', displayWidth: 12, readOnly:true},
        { name: 'applyTime', type: 'D', label: '申购时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19,displayWidth: 12, readOnly:true},
        { name: 'startNo', type: 'S', length: 50, label: '起始单号', displayWidth: 10, regularExpr:/^\D*\d+$/, regularMessage:'起始单号只能是字母开头数字结尾或者纯数字', readOnly:false},
	    { name: 'endNo', type: 'S', length: 50, label: '终止单号', displayWidth: 10, regularExpr:/^\D*\d+$/, regularMessage:'终止单号只能是字母开头数字结尾或者纯数字', readOnly:false},
	    { name: 'checkExisting', type: 'B', length: 15, label: '检查是否入库', displayWidth: 10, trueValue:1,falseValue:0, lookup:"enterStockState", readOnly:false},
        { name: 'releaseRemark', type: 'S', length: 200, label: '备注', displayWidth: 12}
 	]; 
	DataSet.materialApplicationDs = jslet.data.createDataset('materialApplicationDs',materialapplicationFldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
			
});
