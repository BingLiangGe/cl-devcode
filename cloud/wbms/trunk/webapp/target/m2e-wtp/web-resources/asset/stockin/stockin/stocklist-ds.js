define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var Cache = require("bizcommon").bizcache;
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象

	//客户名称下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.dsCustomer.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	// 业务员名称下拉框架数据集
	var salesFldCfg =[
	                 { name:"staffId",type: 'N', length: 60, displayWidth:10, visible:false},
	                 { name:"staffCode",type: 'S', length: 60, displayWidth:10},
	                 { name:"staffName",type: 'S', length: 60, displayWidth:10},
	                 ];
	DataSet.dsSales = jslet.data.createDataset('dsSales', salesFldCfg, {keyField: 'staffId', codeField: 'staffCode', nameField: 'staffName', autoRefreshHostDataset:true});
	Cache.queryData("pub_staff").done(function(data){
    	if(data){
    		DataSet.dsSales.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//计费方式下拉框数据集
	DataSet.dsFeeType = jslet.data.createEnumDataset('dsFeeType', {'0':'标准计费','1':'指定计费'});
	
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'orderCode', type: 'S', length: 5000, label: '订单号', displayWidth: 10, editControl:'DBTextArea'},
	   	{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 50,  lookupSource: "dsCustomer",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	   	{ name: 'sales', type: 'N', length: 4,label: '业务员',displayWidth: 20,editControl: {"type": "DBAutoComplete"},lookupSource: "dsSales"},
	   	{ name: 'orderDate', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:25, readOnly:false,required: true},
		
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
	
	//定义列的表头属性
    var dsOrderDetail = [
        { name: 'orderId', type: 'N', length: 11, label: '订单Id',visible:false,readOnly:true},
 	   	{ name: 'orderCode', type: 'S', length: 2000, label: '订单号', displayWidth: 23,aggraded: true,readOnly:true},
 		{ name: 'customerId', type: 'S', length: 50, label: '货主名称', displayWidth: 15, lookupSource: "dsCustomer", readOnly:true},
	   	{ name: 'totalQuantity', type: 'N', length: 4,label: '总件数',displayWidth: 8,aggraded:true,readOnly:true},
	   	{ name: 'totalVolume', type: 'N', length: 4,label: '总体积(CM³)',displayWidth: 8,aggraded:true,readOnly:true},
	    { name: 'amount', type: 'N', length: 30, label: '入库费用(元)', displayWidth: 11,aggraded:true,readOnly:true}, 
	   	{ name: 'chargeMode', type: 'N', length: 4,label: '计费方式',displayWidth: 13 ,lookupSource: "dsFeeType",readOnly:true},
	   	{ name: 'orderDate', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 21, displayWidth:15, readOnly:true,required: true},
	   	{ name: 'goodsId', type: 'N', length: 5000, label: '商品编号', displayWidth: 50,visible:false},
	   	{ name: 'length' ,type:'N',length:2000, label:'长度', displayWidth: 50,visible:false}
	]; 
  
	DataSet.dsOrderDetail = jslet.data.createDataset('dsOrderDetail',dsOrderDetail, {autoRefreshHostDataset : false});
	
	//货物数据集
	var goodsTblFldCfg = [
//		{ name:'tenantId', type:'N', label:'租户ID', displayWidth:10, visible:false },
	    { name:'goodsId', type:'N', label:'商品ID', displayWidth:10, visible: true},
	    
	    { name:'goodsCode', type:'S', label:'货物编码', displayWidth:10, aggraded: true, aggradedBy: 'goodsId'},
	    { name:'goodsName', type:'S', label:'商品名称', displayWidth:10},
	    { name:'supplierName', type:'S', label:'供应商名称', displayWidth:10},
	    { name:'quantity', type:'N', label:'数量', displayWidth:10, aggraded: true},/*查询缺少字段*/
	    { name:'warehouseCodes', type:'S', label:'库位号', displayWidth:10},
	    
	    { name:'goodsTypeId', type:'N', label:'货物类型', displayWidth:10},
	    { name:'packageTypeId', type:'N', label:'包装类型', displayWidth:10},
	    { name:'unitWeight', type:'N', label:'重量(kg)', displayWidth:10, scale: 2, aggraded: true},
	    { name:'length', type:'N', label:'长(cm)', displayWidth:10, scale: 2, aggraded: true},
	    { name:'width', type:'N', label:'宽(cm)', displayWidth:10, scale: 2, aggraded: true},
	    { name:'height', type:'N', label:'高(cm)', displayWidth:10, scale: 2, aggraded: true},
	    
	    //{ name: 'properties', type:'S',label:'货物属性',required:false,displayWidth:16,readOnly: true},
	    { name: 'size', type: 'N', label: '货物属性', displayWidth: 10 ,readOnly: true, visible:false},
	    { name: 'color', type: 'S', label: '颜色', displayWidth: 10 ,readOnly: true, visible:false},
	    { name:'lotNo', type:'S', label:'批次号', displayWidth:10},
	    
	    { name:'remark', type:'S', label:'备注', displayWidth:10, visible: false},
	    { name:'unitVolume', type:'N', label:'单件体积(m³)', displayWidth:10, visible: false},
	    { name:'packLength', type:'N', label:'包装长(cm)', displayWidth:10, scale: 2, visible: false},
	    { name:'packWidth', type:'N', label:'包装宽(cm)', displayWidth:10, scale: 2, visible: false},
	    { name:'packHeight', type:'N', label:'包装高(cm)', displayWidth:10, scale: 2, visible: false},
	    
	    { name:'totalPackageVolume', type:'N', label:'包装总体积', displayWidth:10, scale: 2, visible: false},
	    { name:'quantityIn', type:'N', label:'剩余数量', displayWidth:10, visible: false},
	    { name:'volumeIn', type:'N', label:'剩余体积', displayWidth:10, scale: 2, visible: false}
  	]; 
	DataSet.dsGoods = jslet.data.createDataset('dsGoods', goodsTblFldCfg);
	
	//仓位详情
	var commandCellRender = {createCell: function (otd, colCfg) {
		var oDiv = document.createElement("div");
		var a = document.createElement("a");
		a.innerHTML = '仓位详情';
		a.href = 'javascript:void(0);';
        a.onclick=function(){
        	setTimeout(function(){
        		queryWarehouseAction();
        	}, 1);
        }
        oDiv.style.textAlign = 'center';
        $(oDiv).addClass('tbl-cell-event')
        otd.appendChild(oDiv);
        oDiv.appendChild(a);
	}};
	
	// 带有特殊列表格，如编辑图标等
	goodsFldCfg = { type: "DBTable", dataset: "dsGoods", onlySpecifiedCol: true, rowHeight:28,
		columns: [{cellRender: commandCellRender,width:80,label:'操作'},
		          { field: "goodsId" }, { field: "goodsCode" },
		          { field: "goodsName" }, { field: "supplierName" }, { field: "quantity" }, 
		          { field: "warehouseCodes" }, { field: "goodsTypeId" }, { field: "packageTypeId" },
		          { field: "unitWeight" }, { field: "length" }, { field: "width" },
		          { field: "height" }, { field: "color" }, { field: "size" },
		          { field: "lotNo" }, { field: "remark" }, { field: "unitVolume" },
		          { field: "totalPackageVolume" }, { field: "quantityIn" }, { field: "volumeIn" }
		          ]
	};
	
	module.exports = DataSet;
});

