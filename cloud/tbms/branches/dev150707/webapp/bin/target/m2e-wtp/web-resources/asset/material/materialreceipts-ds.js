/*
 * Date 2015-8-6
 * Author: abin.ge
 * Title: 物料入库查询-ds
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
	
	//付款状态枚举数据集1-已付款； 0-未付款
	DataSet.dspayState = jslet.data.createEnumDataset('dspayState',{'1':'已付款','0':'未付款'});
	//付款状态枚举数据集1-已付款； 0-未付款 
	DataSet.dspayState1 = jslet.data.createEnumDataset('dspayState1','false:未付款,true:已付款');
	
	var user = Utils.getUser();
	
	//当前登录的用户信息
	var userCode = user.userCode,
		tenantId = user.tenantId,
		branchCode = user.branchCode,
		innerCode = user.innerCode;
		settlementCenter = user.settlementCenter;
	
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
    		DataSet.branchDs.fixedFilter('[branchCode] =="' + settlementCenter + '"');
			DataSet.branchDs.filtered(true);
    	}
    });
	
	//用户数据集
	var userFldCfg=[
	          { name: 'userId', type: 'N', length: 11, label: '用户ID',visible : false},        
	          { name: 'userCode', type: 'S', length: 30, label: '用户编码',visible : true},
	          { name: 'userName', type: 'S', length: 60, label: '用户名称',visible : true}
	       ];
	DataSet.userDs = jslet.data.createDataset('userDs',userFldCfg, 
			{keyField: 'userId',codeField: 'userCode', nameField: 'userName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		DataSet.userDs.dataList(data);
    	}
    });
	
	 //物料名称数据集
	var materialReceiptsFldCfg =[
	         { name: 'materialId', type: 'N', length: 11, label: '物料ID', displayWidth:10, visible:false},
	         { name: 'materialCode', type: 'S', length: 30, label: '物料编码',displayWidth:10},
	         { name: 'materialName', type: 'S', length: 60, label: '物料名称',displayWidth:10},
	      ];
	DataSet.dsMaterial = jslet.data.createDataset('dsMaterial', materialReceiptsFldCfg, {keyField: 'materialId', codeField: 'materialName', nameField: 'materialName', autoRefreshHostDataset:true});
	
	var materialReceiptsFldCfg =[
	         { name: 'materialId', type: 'N', length: 11, label: '物料ID', displayWidth:10, visible:false},
	         { name: 'supplier', type: 'S', length: 60, label: '供应商',displayWidth:10},
	      ];
	DataSet.dsSupplier = jslet.data.createDataset('dsSupplier', materialReceiptsFldCfg, {keyField: 'supplier', codeField: 'supplier', nameField: 'supplier', autoRefreshHostDataset:true});
	
	Cache.queryData("pub_material").done(function(data){
    	if(data){
    		DataSet.dsMaterial.dataList(data);
    		
    		DataSet.dsSupplier.dataList(data);
    	} 
    }).fail(function(jqXHR, textStatus, errorThrown) {
    	console.log("缓存加载异常");
    });
	
	//物料库存查询查询条件数据集
	var materialReceiptsCriteria = [
	   	{ name: 'receiptsNo', type: 'S', length: 5000, label: '单号', displayWidth: 10, editControl:'DBTextArea'},
	   	{ name: 'materialId', type: 'S', length: 50, label: '物料名称', displayWidth: 15,  lookupSource: "dsMaterial",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetMaterialFilterField"}},
	   	{ name: 'supplier', type: 'S', length: 5000, label: '供应商', displayWidth:20, lookup:"dsSupplier", editControl:'DBAutoComplete'},
	   	{ name: 'payState', type: 'N',label:'付款状态',displayWidth: 10,  lookupSource: "dspayState",nullText:'全部'},
	    { name: 'operateBranch', type: 'S', length: 50, label: '操作网点', displayWidth: 25,  lookupSource: "branchDs",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
	    { name: 'operateTime', type: 'D', label: '操作日期',displayFormat:'yyyy-MM-dd hh:mm:ss',length : 19, displayWidth:30, readOnly:false,required:true}
	]; 
	DataSet.dsmaterialReceiptsCriteria = jslet.data.createDataset('dsmaterialReceiptsCriteria', materialReceiptsCriteria, {autoRefreshHostDataset: false});
	 
	//库存查询表格数据集
	var materialReceiptsCfg = [
	    { name: 'receiptsNo', type: 'S', length: 12, displayWidth:8, label: '序号',readOnly:true ,required:true},
	    { name: 'receiptDate', type: 'D', length: 20, displayWidth:6, label: '进货时期',readOnly:false,required:true},
	    { name: 'supplier', type: 'S', length: 10, displayWidth:12, label: '供应商' ,readOnly:false},
	    { name: 'materialId', type: 'S', length: 15, displayWidth:12, label: '物料名称' , lookup:{dataset:'dsMaterial'}, readOnly:true,required:true},
	    { name: 'packQuantity', type: 'N', length: 10, displayWidth:5, label: '包装数' ,readOnly:false ,aggraded: true},
	    { name: 'quantity', type: 'N', length: 10, displayWidth:6, label: '实际数量' ,readOnly:false ,aggraded: true},
	    { name: 'startNo', type: 'S', length: 20, displayWidth:8, label: '起始单号' ,readOnly:false, regularExpr:/^\D*\d+$/, regularMessage:'起始单号只能是字母开头数字结尾或者纯数字'},
	    { name: 'endNo', type: 'S', length: 20, displayWidth:8, label: '终止单号' ,readOnly:false, regularExpr:/^\D*\d+$/, regularMessage:'终止单号只能是字母开头数字结尾或者纯数字'},
	    { name: 'needPay', type: 'N', length: 10, displayWidth:6, label: '应付款' ,readOnly:false ,aggraded: true},
	    { name: 'payState', type: 'B', length: 6, displayWidth:6, label: '付款状态' ,readOnly:false, lookup:"dspayState1"},
	    { name: 'remark', type: 'S', length: 25, displayWidth:12, label: '备注' ,readOnly:false},
	    { name: 'operator', type: 'S', length: 10, displayWidth:6, label: '操作人', lookup:{dataset:"userDs"}, readOnly:false},
	    { name: 'branchCode', type: 'S', length: 25, displayWidth:8, label: '入库网点' ,readOnly:false , lookup:{dataset:'branchDs'},visible:false},
	    { name: 'operateBranch', type: 'S', length: 25, displayWidth:8, label: '操作网点' ,readOnly:false , lookup:{dataset:'branchDs'}},
	    { name: 'operateTime', type: 'D', length: 11, label: '操作日期' ,displayFormat:'yyyy-MM-dd hh:mm:ss',length : 19, displayWidth:12, readOnly:false, required: true},
   	]
	 DataSet.dsMaterialReceipts = jslet.data.createDataset('dsMaterialReceipts',materialReceiptsCfg); 
	 module.exports = DataSet;
});
