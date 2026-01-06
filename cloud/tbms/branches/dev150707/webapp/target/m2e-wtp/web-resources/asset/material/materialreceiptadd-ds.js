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
	          { name: 'branchName', type: 'S', length: 10, label: '网点名称',visible : true}
	    ];
	
	DataSet.branchDs = jslet.data.createDataset('branchDs',branchFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    		DataSet.branchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
			DataSet.branchDs.filtered(true);
    	}
    });
	
    // pub_material 物料名称数据集
	var materialFldCfg=[
	      { name: 'materialId', type: 'N', length: 11, label: '物料ID',visible:false},
	      { name: 'materialCode', type: 'S', length: 10, label: '物料编码'},
          { name: 'materialName', type: 'S', length: 10, label: '物料名称'},
          { name: 'supplier', type: 'S', length: 10, label: '供应商',visible:false},
          { name: 'state', type: 'N', length: 10, label: '物料名称',visible:false}
	];
	DataSet.dsMaterial = jslet.data.createDataset('dsMaterial',materialFldCfg, {keyField: 'materialId',codeField: 'materialCode', nameField: 'materialName',  autoRefreshHostDataset: true});
	
	Cache.queryData("pub_material").done(function(data){
		DataSet.dsMaterial.dataList(data);
		DataSet.dsMaterial.fixedFilter('[state]=="'+1+'"');
		DataSet.dsMaterial.filtered(true);
	});
	
	//库存查询表格数据集
	var materialReceiptsCfg = [
            { name: 'receiptsNo', type: 'S', length: 12, label: '序号',readOnly:true ,required:true},
            { name: 'receiptDate', type: 'D', length: 20, label: '进货日期',readOnly:false,required:true},
            { name: 'supplier', type: 'S', length: 10, label: '供应商' ,readOnly:false},
            { name: 'materialId', type : 'S',label : '物料名称',displayWidth : 15,length : 10,lookup:{dataset:"dsMaterial"}, editControl:' {"type": "DBAutoComplete"}', required: true},
            { name: 'packQuantity', type: 'N', length: 10, label: '包装数' ,readOnly:false},
            { name: 'quantity', type: 'N', length: 10, label: '实际数量' ,readOnly:false,required:true},
            { name: 'startNo', type: 'S', length: 20, label: '起始单号' ,readOnly:false, regularExpr:/^\D*\d+$/, regularMessage:'起始单号只能是字母开头数字结尾或者纯数字'},
            { name: 'endNo', type: 'S', length: 20, label: '终止单号' ,readOnly:false, regularExpr:/^\D*\d+$/, regularMessage:'终止单号只能是字母开头数字结尾或者纯数字'},
            { name: 'needPay', type: 'N', length: 10, label: '应付款' ,readOnly:false},
            { name: 'payState', type: 'B', length: 1, label: '付款状态' ,readOnly:false,trueValue:1,falseValue:0},
            { name: 'remark', type: 'S', length: 25, label: '备注' ,readOnly:false},
            { name: 'operator', type: 'S', length: 10, label: '操作人' ,readOnly:false},
            { name: 'branchCode', type: 'S', length: 11, label: '入库网点' ,readOnly:false,visible:true}, 
            { name: 'operateBranch', type: 'S', length: 25, label: '操作网点' ,readOnly:false ,lookupSource: "branchDs",},
            { name: 'operateTime', type: 'D', length: 11, label: '操作日期' ,displayFormat:'yyyy-MM-dd hh:mm:ss',length : 19, displayWidth:12, readOnly:false,},
     	   	]
	 DataSet.dsMaterialReceipts = jslet.data.createDataset('dsMaterialReceipts',materialReceiptsCfg); 
	 module.exports = DataSet;
});
