define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	var Clui = require('clui'),
		Cache = require("bizcommon").bizcache;
	var Utils  = require("common").utils;
	var user = Utils.getUser();
	var tabFldCfg;
	// 定义数据集对象
	var DataSet = {};
	//用户信息
	var tenantId = user.tenantId;
	
	// 数据类型下拉框数据集 1-已下单，2-已拣货，3-已确认，4-已出库，5-已发货
	DataSet.dsState = jslet.data.createEnumDataset('state','0:已下单,1:已拣货,2:已确认,3:已出库,4:已发货');
	
	//委托客户与收货客户下拉框
	tabFldCfg =[{ name: 'tenantId', label: '租户ID', type: 'N', length: 11, displayWidth:10, visible:false},
	            { name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
                { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
                { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
                { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', tabFldCfg, {keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	//委托客户与收货客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.dsCustomer.dataList(data);
			DataSet.dsCustomer.fixedFilter('[tenantId]=="' + tenantId + '"');
			DataSet.dsCustomer.filtered(true);
		}
	});
	
	//员工
	tabFldCfg =[{ name: 'tenantId', label: '租户ID', type: 'N', length: 11, displayWidth:10, visible:false},
	            { name: 'staffId', label: '员工ID', type: 'N', length: 11, displayWidth:10, visible:false},
                { name: 'staffName', label: '员工名称', type: 'S', length: 10, displayWidth:10},];
	DataSet.dsStaff = jslet.data.createDataset('dsStaff', tabFldCfg, {keyField: 'staffId', codeField: 'staffName', nameField: 'staffName', autoRefreshHostDataset:true});
	
	Cache.queryData('pub_staff').done(function(data){
		if(data){
			DataSet.dsStaff.dataList(data);
			DataSet.dsStaff.fixedFilter('[tenantId]=="' + tenantId + '"');
			DataSet.dsStaff.filtered(true);
		}
	});
	
	//所属仓库下拉框
	tabFldCfg =[{ name: 'branchCode', type: 'S', length: 11, displayWidth:10, visible:false},
	                     { name: 'branchName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', tabFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	
	//包装类型数据源
	tabFldCfg =[{ name: 'packageTypeId', type: 'N', visible:false},
	         { name: 'packageTypeCode', type: 'S'},
	         { name: 'packageTypeName', type: 'S'}];
	DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs', tabFldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeCode', nameField: 'packageTypeName', autoRefreshHostDataset:true});

	
	
	//上架确认主表
    tabFldCfg = [
        { name: 'orderId', label: '订单Id', type: 'N', length: 11,visible:false},
	   	{ name: 'orderCode', label: '订单号', type: 'S', length: 2000, displayWidth: 15, editControl:'DBTextArea', aggraded: true},
	   	{ name: 'customerId', label: '货主名称', type: 'N', length: 50, displayWidth: 12,  lookupSource: "dsCustomer",
	   		editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	   	{ name: 'totalQuantity', label: '总数量', type: 'N', length: 50, displayWidth: 12, aggraded: true},
	   	{ name: 'totalVolume', label: '总体积（m³）', type: 'N', length: 50, displayWidth: 12, scale: 2, aggraded: true},
	   	
	   	{ name: 'orderDate', label: '下单时间', type: 'D', displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false,required: true},
	   	{ name: 'remark', label: '备注', type: 'S', length: 50, displayWidth: 12},
	   	{ name: 'state', label: '状态', type: 'S', length: 50, displayWidth: 12, visible: false},
	]; 
  
	DataSet.dsPubawayAffirm = jslet.data.createDataset('dsPubawayAffirm', tabFldCfg, {autoRefreshHostDataset : false});
	//查询条件
	DataSet.dsCriteria = DataSet.dsPubawayAffirm.clone('dsCriteria', ['orderCode', 'customerId', 'orderDate', 'state']);
	
	//操作列 （明细按钮）
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '明细';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
	            	window.setTimeout(function(){
	            		findGoodsAction();
	            		}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
			}
	};
	
	tblPutawayAffirmCfg = { type: "DBTable", dataset: "dsPubawayAffirm", onlySpecifiedCol: true, rowHeight:28,
        columns: [{cellRender: commandCellRender, width: 50, label: '操作'},
                  { field: "orderId" }, { field: "orderCode" }, { field: "customerId" },
                  { field: "totalQuantity" }, { field: "totalVolume" }, { field: "orderDate" },
                  { field: "remark" }]
    };
	
	//上架确认货物明细表
    tabFldCfg = [
		{ name: 'orderId', label: '订单Id', type: 'N', length: 11, visible: false},
		
		{ name: 'warehouseCode', label: '库位号', type: 'S', length: 11, aggraded: true, aggradedBy: 'warehouseCode', mergeSame: true},
		{ name: 'goodsNo', label: '货物条码', type: 'S', length: 50, displayWidth: 8, aggraded: true},
		{ name: 'goodsCode', label: '货物编码', type: 'S', length: 50, displayWidth: 12},
		{ name: 'goodsName', label: '货物名称', type: 'S', length: 50, displayWidth: 12},
		{ name: 'properties', label: '货物属性', type: 'S', length: 50, displayWidth: 15},
		{ name: 'packageTypeName', label: '包装', type: 'S', length: 50, displayWidth: 10},
		
		{ name: 'brand', label: '品牌', type: 'S', length: 50, displayWidth: 10},
		{ name: 'supplierName', label: '供应商', type: 'S', length: 50, displayWidth: 10},
		{ name: 'stockinTime', label: '上架时间', type: 'D', displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12},
		{ name: 'operatorId', label: '操作人', type: 'N', length: 50, displayWidth: 5, lookupSource: "dsStaff"},
	]; 
	DataSet.dsGoods = jslet.data.createDataset('dsGoods', tabFldCfg, {autoRefreshHostDataset : false});

	module.exports = DataSet;
});