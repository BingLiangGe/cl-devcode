define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
	    Cache = require("bizcache");//引入缓存包
		Clui = require('clui');
		
	// 定义数据集对象
	var DataSet = {};
	
	// 数据类型下拉框数据集
	DataSet.dsPrepaidAuditState = jslet.data.createEnumDataset('dsPrepaidAuditState',{'2':'全部','0':'未确认','1':'已确认'});
		
	//员工下拉框
	var staffFldCfg=[ { name: 'staffId', type: 'N', length: 10, label: '网点id',visible : false},	                 
			          { name: 'staffName', type: 'S', length: 15, label: '网点名称',visible : true}
			          ];
	
	DataSet.dsStaff = jslet.data.createDataset('dsStaff',staffFldCfg,{keyField: 'staffId',codeField: 'staffName', nameField: 'staffName',  autoRefreshHostDataset: true});
			
	//定义查询列的表头属性{"returnFieldMap":{"goodsId":"goodsId","goodsName":"goodsName","goodsTypeId":"goodsTypeId","packageTypeId":"packageTypeId","calFeeMode":"weighingMethodId"}}
    var criteriaFldCfg = [
        { name: 'createTime', type: 'D', label: '送货时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,valueStyle:1},
        { name: 'prepaidAuditState', type: 'S', label: '确认状态', displayWidth: 5, defaultValue:"2" , lookup:{dataset:"dsPrepaidAuditState"},required:true},
	   	{ name: 'prepaidPaymethod', type: 'N', length: 11,label: '现金支付方式',displayWidth: 6,visible : false},
	   	{ name: 'staffId', type: 'N', length: 11,label: '经手人',displayWidth: 6,lookupSource: "dsStaff",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}}
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', criteriaFldCfg, {autoRefreshHostDataset : false});
     
	//定义费用明细
	feeFldCfg = [{ name: 'feeId', type: 'N', length: 11,label: '费用ID',displayWidth: 6,visible : false,readOnly:true},
	             { name: 'feeName', type: 'S', length: 30, label: '费用名称', displayWidth: 10,readOnly:true,aggraded: true},
	             { name: 'feeAmount', type: 'N', label: '金额', displayWidth: 10,aggraded: true},	             
	             ];
	DataSet.dsFeeDetail = jslet.data.createDataset('dsFeeDetail',feeFldCfg,{autoRefreshHostDataset : false});
	
	//定义列的表头属性 
	var fldCfg = [
 	    { name: 'tenantId', type: 'N', length: 11,label: '租户ID',displayWidth: 6,visible : false,readOnly:true},
       	{ name: 'branchCode', type: 'S', length: 30, label: '操作网点', displayWidth: 10,visible : false,readOnly:true},
	    { name: 'confirmType', type: 'N', length: 11,label: '确认类型',displayWidth: 6,visible : false,readOnly:true},
	    { name: 'prepaidAuditState', type: 'S', label: '确认状态', displayWidth: 5, lookup:{dataset:"dsPrepaidAuditState"}},  
	    { name: 'createTime', type: 'D', label: '送货时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,valueStyle:1},	    	    
	    { name: 'outBillNo', type: 'S', length: 30, label: '单号', displayWidth: 10, editControl:'DBTextArea',readOnly:true,aggraded: true},
	    { name: 'amount', type: 'N', label: '送货支出', displayWidth: 10,aggraded: true},
	    { name: 'dispatchNo', type: 'S', label: '出车编号', displayWidth: 10},
	    { name: 'vehicleSupplier', type: 'S', label: '车辆供应商', displayWidth: 10},
	    { name: 'vehicleNo', type: 'S', label: '车牌号', displayWidth: 10},
	    { name: 'driver', type: 'S', label: '司机', displayWidth: 10},
	   	{ name: 'staffId', type: 'N', length: 11,label: '经手人',displayWidth: 6,lookup: {dataset:"dsStaff"},},
	   	{ name: 'showFee',  type: 'S', length: 15,displayWidth: 4, label: '费用', fixedValue: '<span class="tbl-cell-event" >明细</span>', alignment:'center',  displayWidth: 4, readOnly: true, 
	 		   urlExpr: '"javascript:showFee(\'" +[outBillNo]+ "\')"', urlTarget:'_self'},
	  
	];
	DataSet.dsTable = jslet.data.createDataset('dsTable',fldCfg, {autoRefreshHostDataset : false});
	
	module.exports = DataSet;
});