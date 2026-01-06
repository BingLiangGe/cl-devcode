define(function(require,exports,module){
	var jslet = require('jslet-ui');// 引入jslet包
	var Cache = require("bizcommon").bizcache;//引入缓存包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象

	
	//客户名称下拉框数据集
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
			{ name: 'customerName', type: 'S', length: 11, displayWidth:10, visible:false} ];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerId', nameField: 'customerName', autoRefreshHostDataset:true});
	Cache.queryData('pub_customer').done(function(data){
    	if(data){
    		DataSet.dsCustomer.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//业务员名称下拉框架数据集
	var salesFldCfg =[
	                 { name: 'staffId',type: 'N', length: 60, displayWidth:10},
	                 { name: 'staffCode',type: 'S', length: 60, displayWidth:10},
	                 { name: 'staffName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsSales = jslet.data.createDataset('dsSales', salesFldCfg, {keyField: 'staffId', codeField: 'staffCode', nameField: 'staffName', autoRefreshHostDataset:true});
	Cache.queryData('pub_staff').done(function(data){
    	if(data){
    		DataSet.dsSales.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//计费方式下拉框数据集
	DataSet.feeType = jslet.data.createEnumDataset('feeType', {'0':'标准计费','1':'指定计费'});
	
	//一、订单数据查询
	//定义查询列的表头属性
    var criteriaFldCfg = [
	   	{ name: 'orderCode', type: 'S', length: 5000, label: '订单号', displayWidth: 10, editControl: 'DBTextArea'},
	   	{ name: 'customerId', type: 'N', label: '客户名称',length: 50, displayWidth: 10, lookup:{'dataset': 'dsCustomer'}},
	   	{ name: 'sales', type: 'N', length: 50, label: '业务员', displayWidth: 12, lookup:{'dataset': 'dsSales'}},
	   	{ name: 'orderDate', type : 'D',label : '订单时间',displayFormat : 'yyyy-MM-dd hh:mm:ss', displayWidth: 40, length: 20, valueStyle: 1},
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', criteriaFldCfg, {autoRefreshHostDataset : false});
	
	/*<a href="javascript:allocationAction('104')" target="_self"><span class="tbl-cell-event">库位分配</span></a>*/
	
	//订单数据集
	var fldCfg = [
	    { name: 'allocationAction',  type: 'S', length: 15, label: '操作', alignment:'center', displayWidth: 6, readOnly: true, 
	    	fixedValue: '<a onclick="finGoodsAction()"><span class="tbl-cell-event">库位分配</span></a>' },
		{ name: 'tenantId', label: '租户ID', type: 'N', length: 30, displayWidth: 10, visible: false},
		{ name: 'branchCode', label: '网点编号', type: 'S', length: 30, displayWidth: 10, visible: false},
		{ name: 'orderId', label: '订单ID', type: 'N', length: 30, displayWidth: 10, visible: true},
	   
		{ name: 'orderCode', label: '订单号', type: 'N', length: 30, displayWidth: 14},
		{ name: 'customerId', label: '委托客户', type: 'N', length: 30, displayWidth: 10},
		{ name: 'totalQuantity', label: '总件数', type: 'N', length: 30, displayWidth: 10},
		{ name: 'unStockQty', label: '未分配件数', type: 'N', length: 30, displayWidth: 10},
		{ name: 'totalVolume', label: '总体积（cm3）', type: 'N', length: 30, displayWidth: 10, scale: 2},
	   
		{ name: 'totalAmount', label: '入库费用', type: 'N', length: 30, displayWidth: 10, scale: 2},
		{ name: 'chargeMode', label: '计费方式', type: 'N', length: 30, displayWidth: 10},
	   	{ name: 'orderDate', label: '订单时间', type: 'D', length: 30, displayWidth: 10, displayFormat : 'yyyy-MM-dd hh:mm:ss'}
	  ];
	DataSet.dsOrder = jslet.data.createDataset('dsOrder', fldCfg);
	
	
	
	//二、货物明细
	//操作列（修改和取消按钮）
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '修改';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
	            	window.setTimeout(function(){
	            			allocationAction();
	            		}, 1);
	            }
	            var binding = document.createElement("a");
	            binding.innerHTML = '取消';
	            binding.href = 'javascript:void(0);';
	            binding.onclick=function(){
	            	window.setTimeout(function(){
//	            		Clui.show(DataSet.dsGoods.getFieldValue('goodsId'));
//	            		DataSet.showPage(2);
	            		}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(binding);
			}
	};
	//货物数据集
	var goodsTblFldCfg = [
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
	    
	    /*货号*/
	    /*属性*/
	    { name:'color', type:'S', label:'颜色', displayWidth:10},
	    { name:'size', type:'S', label:'大小', displayWidth:10},
	    /*条码*/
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
	
	// 带有特殊列表格，如编辑图标等
	childFldCfg = { type: "DBTable", dataset: "dsGoods", onlySpecifiedCol: true, rowHeight:28,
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