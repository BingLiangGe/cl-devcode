/**
 * 
 * Title: 生成入库单列表
 * Auto:abin.ge
 * Date:2015-5-22
 */

define(function(require,exports,module){
	var jslet = require("jslet-ui");
	var Cache = require("bizcommon").bizcache;
	var Clui = require('clui');
	var DataSet = {};
	var tabFldCfg=[];
	var data=[];
	var ENI = require('common').ENI;
	
	//货主名称与客户名称数据集
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:5 },
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10},
	                     ];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	Cache.queryData("pub_customer").done(function(data){
		DataSet.customerDs.dataList(data);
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
	
	
	//商品类型数据集
	var fldCfg =[{ name: 'goodsTypeId', type: 'N', visible:false},
		         { name: 'goodsTypeCode', type: 'S'},
		         { name: 'goodsTypeName', type: 'S'}];
	DataSet.goodstypeDs = jslet.data.createDataset('goodstypeDs', fldCfg, {keyField: 'goodsTypeId', codeField: 'goodsTypeCode', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
	
	//包装类型数据源
	fldCfg =[{ name: 'packageTypeId', type: 'N', visible:false},
	         { name: 'packageTypeCode', type: 'S'},
	         { name: 'packageTypeName', type: 'S'}];
	DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs', fldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeCode', nameField: 'packageTypeName', autoRefreshHostDataset:true});
	
	//定义列的表头属性
	var goodsTblFldCfg = [
            { name:'warehouseCode', type:'S', label:'库位号', displayWidth:10,readOnly:true},
            { name: 'goodsCode', type:'S',label:'货物编码',displayWidth:10,readOnly:true}, 
            { name: 'seqNo',type:'N',label:'排序',displayWidth:10,readOnly:true},
            { name:'goodsName', type:'S', label:'货物名称', displayWidth:10,readOnly:true},
            { name: 'quantity', type: 'N', length: 40, label: '数量',required: true,displayWidth: 10,defaultValue:1 , aggraded: true,readOnly:true},
            { name:'supplierName', type:'S', label:'供应商',readOnly:true, displayWidth:10},
            { name:'goodsTypeId', type:'N', label:'类型', displayWidth:10,readOnly:true},
		    { name:'packageTypeId', type:'N', label:'包装', displayWidth:10,readOnly:true,lookupSource: "goodstypeDs"},
		    { name:'color', type:'N', label:'货物属性',readOnly:true, displayWidth:10},
		    { name:'unitWeight', type:'N', label:'重量(kg)', displayWidth:10,readOnly:true, aggraded: true},
		    { name:'length', type:'N', label:'长', displayWidth:10,readOnly:true, aggraded: true},
		    { name:'width', type:'N', label:'宽', displayWidth:10,readOnly:true, aggraded: true},
		    { name:'height', type:'N', label:'高', displayWidth:10,readOnly:true, aggraded: true},
		    { name: 'goodsCode', type:'S',label:'条码',displayWidth:10,readOnly:true}, 
		    { name: 'lotNo', type: 'S', length: 40, label: '批次号',displayWidth: 10,readOnly:true},
		    {name:"orderDate",label:"订单日期",required:false,type:"D",displayFormat:'yyyy-MM-dd hh:mm:ss',readOnly:false,visible:false},
		    {name:"customerId",label:"货主名称",required:false,type:"N",lookupSource:"customerDs", visible:false},
		    {name:"orderCode",label:"订单编号",required:false,type:"S",visible:false}
	]; 
	DataSet.packingListGoodsDs  = jslet.data.createDataset('packingListGoodsDs',goodsTblFldCfg);
	DataSet.packingListGoodsDs.recordClass('com.chenlai.cloud.wms.goods.entity.OrderGoods');
	//定义列的表头属性(显示头部数据)
	var orderTblFldCfg = [
	     {label:"入库单号",name:"stockupCode",required:false,type:"S",readOnly:false,displayWidth:15},
	     {label:"订单编号",name:"orderCode",required:false,type:"S",readOnly:false,displayWidth:25},
	     {label:"订单Id",name:"orderId",required:false,type:"N",readOnly:false, visible: false, displayWidth:25},
	     {label:"货主名称",name:"customerId",required:false,type:"N",displayWidth:15 ,lookupSource:"customerDs",required:true},
	     {label:"业务员",name:"sales",required:false,type:"S",readOnly:false,displayWidth:15,lookupSource:"dsSales",required:true},
	     {label:"订单日期",name:"orderDate",required:false,type:"D",displayFormat:'yyyy-MM-dd hh:mm:ss',readOnly:true,displayWidth:15},
	     {label:"货物明细Id",name:"stockDetailId",required:false,type:"N",readOnly:false, visible: false, displayWidth:25},
	     {label:'长',name:'length', type:'N', displayWidth:10,readOnly:true, aggraded: true,visible:false},
	     {label: '货物信息列表',name:'goods', type: 'V', subDataset: DataSet.packingListGoodsDs ,readOnly:true, visible: false}
	]; 
	var orderDs = jslet.data.createDataset('packingListOrderDs',orderTblFldCfg);
	orderDs.queryUrl('/cl-wms/stockinconfirm/builder.do');
	
	//保存入库单数据
	orderDs.recordClass('com.chenlai.cloud.wms.stockin.stockin.entity.StockUpSave');
	orderDs.submitUrl('/cl-wms/stockinconfirm/stockup/save.do');
	
	DataSet.packingListOrderDs = orderDs; 
	// 生成入库单弹出框
	var dialog = Clui.createDialog({
		title: '',
		contentId: 'dialogPackingList',
		width: '85%',
        height: 650,
        buttons:[]
	});
	
	/**
	 * 生成入库单,通过orderId去查询
	 */
	DataSet.builderList = function(orderObj){
		DataSet.packingListGoodsDs.queryUrl('/cl-wms/stockinconfirm/builder.do');
		DataSet.packingListGoodsDs.query({'orderId' : orderObj.orderId}).done(function(data){
			if(data && data.main.length>0){
				orderDs.setFieldValue('stockupCode', data.extraInfo.stockupCode);
				orderDs.setFieldValue('orderCode', orderObj.orderCode);
				orderDs.setFieldValue('orderId', orderObj.orderId);
				orderDs.setFieldValue('customerId', orderObj.customerid);
				orderDs.setFieldValue('sales', orderObj.sales);
				orderDs.setFieldValue('orderDate',orderObj.orderDate);
				orderDs.setFieldValue('stockDetailId',orderObj.stockDetailId);
			}
		});
		dialog.show();
	}
	
	//导出生成的入库单数据
	DataSet.exports = function(){
		var rows = DataSet.packingListGoodsDs.dataList();
		if(!rows || rows.length < 1){
			Clui.alert("没有数据可以导出。。",null,"error");
			return;
		}
		var fileName = '生成入库单明细数据.csv', data = DataSet.packingListGoodsDs.exportCsv(true, true);
		//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
	    //filesaver(blob, fileName);
	    ENI.exports(data, fileName);
	}
	module.exports = DataSet;
});