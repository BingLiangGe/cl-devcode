/*
 * Date 2015-8-14
 * Author: elvis.cai
 * Title: 物料入库登记-ds
 */

define(function(require,exports,module){
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Cache = require('bizcommon').bizcache,
		tabFldCfg=[],
		data=[],
		Utils = require('common').utils,
		DataSet = {},
		bocode = Utils.request("bocode");
	
	var user = Utils.getUser();
	
	//当前登录的用户信息
	var userCode = user.userCode,
		tenantId = user.tenantId,
		branchCode = user.branchCode,
		innerCode = user.innerCode;
	
	//操作网点数据集
	var branchFldCfg=[
	          { name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
	          { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
	          { name: 'branchName', type: 'S', length: 10, label: '网点名称',visible : true},
	          { name: 'isSettlementCenter', type: 'N', length: 10, label: '是否为中心网点',visible : false}
	    ];
	
	DataSet.branchDs = jslet.data.createDataset('branchDs',branchFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	
	DataSet.branchDsTwo = jslet.data.createDataset('branchDsTwo',branchFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    		DataSet.branchDs.fixedFilter('like([innerCode], "' + innerCode + '%") && [isSettlementCenter]== "' + 1 + '"');
			DataSet.branchDs.filtered(true);
			
			DataSet.branchDsTwo.dataList(data);
			DataSet.branchDsTwo.filtered(true);
			
			DataSet.dsCriteria.setFieldValue("branchCode",branchCode);
			
    	}
    });
	
    // pub_material 物料名称数据集
	var materialFldCfg=[
	      { name: 'materialId', type: 'N', length: 11, label: '物料ID',visible:false},
	      { name: 'materialCode', type: 'S', length: 10, label: '物料编码'},
          { name: 'materialName', type: 'S', length: 10, label: '物料名称'},
          { name: 'supplier', type: 'S', length: 10, label: '供应商',visible:false},
          { name: 'materialUnitId', type: 'N', length: 10, label: '物料单位Id', lookup: {dataset:"dsMaterialUnit"},visible:false},
          { name: 'materialPackUnitId', type: 'N', length: 10, label: '包装单位Id', lookup: {dataset:"dsMaterialPackUnit"},visible:false},
          { name: 'sellPrice', type: 'S', length: 10, label: '采购单价',visible:false},
          { name: 'purchasePrice', type: 'S', length: 10, label: '采购单价',visible:false},
          { name: 'state', type: 'N', length: 10, label: '物料名称',visible:false}
	];
	DataSet.dsMaterial = jslet.data.createDataset('dsMaterial',materialFldCfg, {keyField: 'materialId',codeField: 'materialName', nameField: 'materialName',  autoRefreshHostDataset: true});
	
	Cache.queryData("mat_materialmaintain").done(function(data){
		DataSet.dsMaterial.dataList(data);
		DataSet.dsMaterial.fixedFilter('[state]=="'+1+'"');
		DataSet.dsMaterial.filtered(true);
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
	
	//用户
	var operateBranchFldCfg =[{ name: 'userId', type: 'N', length: 30,visible:false},
	                          { name: 'userCode', type: 'S', length: 30,visible:false},
	                          { name: 'userName', type: 'S', length: 30}];
	DataSet.dsUser = jslet.data.createDataset('dsUser', operateBranchFldCfg, {keyField: 'userId', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(
			function(data){
				if(data){
		    		DataSet.dsUser.dataList(data);
		    		DataSet.dsUser.filtered(true); 		
		    	}
			});
	
	//下拉数据
	DataSet.dspayState = jslet.data.createEnumDataset('dspayState','0:未收款,1:已收款');
	
	DataSet.dspayState1 = jslet.data.createEnumDataset('dspayState1','false:未收款,true:已收款');
	
	//查询数据集
	var queryReceiptsCfg = [
	     { name: 'receiptsNo', type: 'S', length: 5000, label: '单号', displayWidth: 10, editControl:'DBTextArea'}, 
	     { name: 'materialId', type : 'S',label : '物料名称',displayWidth : 15,length : 10,lookup:{dataset:"dsMaterial"}, editControl:' {"type": "DBAutoComplete"}'},
	     { name: 'supplier', type: 'S', length: 10, label: '供应商' },
	     { name: 'payState', type: 'N', length: 4,label: '付款状态',lookup: {dataset:"dspayState"}, nullText:'(全部)',displayWidth: 6},
	     //{ name: 'payState', type: 'B', length: 1, label: '付款状态' ,trueValue:1,falseValue:0},
	     { name: 'branchCode', type: 'S', length: 11, label: '入库网点' ,lookup:"branchDs",editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},readOnly:false,visible:true}, 
	     { name: 'receiptDate', type: 'D', displayFormat:'yyyy-MM-dd hh:mm:ss' ,length: 20, displayWidth: 10,label: '入库日期',readOnly:false,required:true,valueStyle:1}
	     ];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',queryReceiptsCfg);
	
	//库存查询表格数据集
	var materialReceiptsCfg = [
            { name: 'receiptsNo', type: 'S', length: 12, label: '入库单号',readOnly:true ,required:true},
            { name: 'receiptDate', type: 'D', length: 20, displayFormat:'yyyy-MM-dd hh:mm:ss' , label: '入库时间',readOnly:false,required:true},
            { name: 'supplier', type: 'S', length: 10, label: '供应商' ,readOnly:true},
            { name: 'materialId', type : 'S',label : '物料名称',displayWidth : 15,length : 10,lookup:{dataset:"dsMaterial"}, editControl:' {"type": "DBAutoComplete"}', required: true},
            //{ name: 'materialId', type: 'N', length: 10, label: '物料名称' ,readOnly:false},
            { name: 'materialPackUnitId', type: 'N', length: 10, label: '包装单位' ,readOnly:true, formula:"[materialId.materialPackUnitId.materialPackUnitName]"},
            { name: 'packQuantity', type: 'N', length: 10, label: '包装数' ,readOnly:false,required:true},
           
            { name: 'quantity', type: 'N', length: 10, label: '实际数量' ,readOnly:true,required:true},
            { name: 'materialUnitId', type: 'N', length: 10, label: '物料单位' ,readOnly:true, formula:"[materialId.materialUnitId.materialUnitName]",visible:true},
            { name: 'purchasePrice', type: 'N', length: 10, label: '采购单价' , formula:"[materialId.purchasePrice]",readOnly:true,required:true},
            { name: 'startNo', type: 'S', length: 20, label: '起始单号' ,readOnly:false, regularExpr:/^\D*\d+$/, regularMessage:'起始单号只能是字母开头数字结尾或者纯数字'},
            { name: 'endNo', type: 'S', length: 20, label: '终止单号' ,readOnly:false, regularExpr:/^\D*\d+$/, regularMessage:'终止单号只能是字母开头数字结尾或者纯数字'},
            { name: 'needPay', type: 'N', length: 10, label: '应付款' ,readOnly:false},
            { name: 'payState', type: 'B', length: 1, label: '已付款' ,readOnly:false,trueValue:true,falseValue:false},
            { name: 'remark', type: 'S', length: 25, label: '备注' ,readOnly:false},
            { name: 'operator', type: 'S', length: 10,lookup: {dataset:"dsUser"}, label: '操作人' ,readOnly:false},
            { name: 'branchCode', type: 'S', length: 11, label: '入库网点' ,lookup:"branchDsTwo", editControl:' {"type": "DBAutoComplete"}',readOnly:false,visible:true}, 
            { name: 'operateBranch', type: 'S', length: 25, label: '操作网点' ,readOnly:false ,lookupSource: "branchDs",visible:false},
            { name: 'operateTime', type: 'D', length: 11, label: '操作日期' ,displayFormat:'yyyy-MM-dd hh:mm:ss',length : 19, displayWidth:12, visible:false,readOnly:false,},
     	   	]
	 DataSet.dsMaterialReceipts = jslet.data.createDataset('dsMaterialReceipts',materialReceiptsCfg); 
	 module.exports = DataSet;
});
