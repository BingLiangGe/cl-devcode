define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Clui = require('clui'),
		Utils = require('common').utils;
	var BizCommonUtils = require("bizcommon").bizutils;
	var user = Utils.getUser();
	var ENI = require('common').ENI;
	// 定义数据集对象
	var DataSet = {};
	
	
	//寄件客户/收件客户下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:5 },
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 60, displayWidth:10, visible:false}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});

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
	        { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false},
  		    { name: 'orderId', type: 'N', length: 2, label: '出货订单id',visible:false},
  		    { name: 'goodsId', type: 'N', length: 40, label: '货物id',visible:false},
  		    { name:'branchCode', type:'S', label:'所属仓库',visible:false},
  		    { name:'warehouseCode', type:'S', label:'库位号',displayWidth:8,aggraded: true,aggradedBy:'warehouseCode',mergeSame:true},
  		    { name:'goodsNo', type:'S', label:'条码',displayWidth:8,aggraded: true},
  		    { name:'goodsCode', type:'S', label:'货物编码',displayWidth:8},
  		    { name:'goodsName', type:'S', label:'货物名称', displayWidth:8,readOnly:true},
  		    { name:'properties', type:'S', label:'货物属性',displayWidth:12},
	  		{ name:'brand', type:'S', label:'品牌',displayWidth:8},
	  		{ name:'supplierName', type:'S', label:'供应商',displayWidth:8},
	  		{ name:'goodsTypeName', type:'S', label:'类型',displayWidth:8},
	  		{ name:'packageTypeName', type:'S', label:'包装',displayWidth:8}
	]; 
	DataSet.pickingListGoodsDs  = jslet.data.createDataset('pickingListGoodsDs',goodsTblFldCfg);
	
	
	
	var printTblFldCfg = [
      	        { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false},
    		    { name: 'orderId', type: 'N', length: 2, label: '出货订单id',visible:false},
    		    { name: 'goodsId', type: 'N', length: 40, label: '货物id',visible:false},
    		    { name:'branchCode', type:'S', label:'所属仓库',visible:false},
    		    { name:'warehouseCode', type:'S', label:'库位号',displayWidth:8,aggraded: true,aggradedBy:'warehouseCode',mergeSame:true},
    		    { name:'goodsNo', type:'S', label:'条码',displayWidth:8,aggraded: true},
    		    { name:'goodsCode', type:'S', label:'货物编码',displayWidth:8},
    		    { name:'goodsName', type:'S', label:'货物名称', displayWidth:8,readOnly:true},
    		    { name:'properties', type:'S', label:'货物属性',displayWidth:12},
      	  		{ name:'brand', type:'S', label:'品牌',displayWidth:8},
      	  		{ name:'supplierName', type:'S', label:'供应商',displayWidth:8},
      	  		{ name:'goodsTypeName', type:'S', label:'类型',displayWidth:8},
      	  		{ name:'packageTypeName', type:'S', label:'包装',displayWidth:8}
      	]; 
	DataSet.pickPrintDs  = jslet.data.createDataset('pickPrintDs',printTblFldCfg);
	DataSet.pickPrintDs.recordClass('com.chenlai.cloud.wms.goods.entity.OrderGoods');
	DataSet.pickPrintDs.queryUrl('/cl-wms/picklist/getprintdata.do');
	
	
	
	//定义列的表头属性
	var orderTblFldCfg = [
	     {label:"所属仓库",name:"branchCode",required:false,type:"S",visible:false},
	     {label:"订单号",name:"orderCode",required:false,type:"S",readOnly:true},
	     {label:"出库单号",name:"pickListCodes",required:false,type:"S",readOnly:true},
	     {label:"货主名称",name:"customerId",required:false,type:"N",lookupSource: "customerDs", editControl: "DBAutoComplete",readOnly:true},
	     {label:"订单日期",name:"orderDate",required:false,type:"D",displayFormat:'yyyy-MM-dd hh:mm:ss',readOnly:true},
	     {label:"客户",name:"receiverId",required:false,type:"N",visible:false},
	     {label:"客户名称",name:"receiverName",required:false,type:"S",readOnly:true},
	     {label:"联系人",name:"contactor",required:false,type:"S",readOnly:true},
	     {label:"联系电话",name:"contactorPhone",required:false,type:"S",readOnly:true},
	     {label:"送货地址",name:"sendAddress",required:false,type:"S",readOnly:true},
	     {label: '货物信息列表',name:'goods', type: 'V',  subDataset: DataSet.pickingListGoodsDs ,readOnly:true}
	]; 
	var  orderDs = jslet.data.createDataset('pickingListOrderDs',orderTblFldCfg);
	
	orderDs.recordClass('com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder');
	orderDs.queryUrl('/cl-wms/picklist/builder.do');
	
	DataSet.pickingListOrderDs = orderDs; 
	
	// 拣货清单 弹出框
	var dialog = Clui.createDialog({
		title: '拣货作业单',
		contentId: 'dialogPickingList',
		width: '80%',
        height: 385,
        buttons:[]
	});
	
	
	var waitingbox = null;
	
	var currentOrderId = null;
	
	/**
	 * 生成拣货清单
	 */
	DataSet.builderList = function(orderId,callback){
		currentOrderId = orderId;
		waitingbox  = new jslet.ui.WaitingBox(document.getElementById("body_fix"), "#CCCCCC");
		waitingbox.show("&nbsp;拣货单生成中,请等待。。。");
		orderDs.query({'orderId' : orderId}).done(function(data){
			dialog.show();
			waitingbox.hide();
			//执行完成后回调方法
			if(callback){
				callback.call(this,data);
			}
		}).fail(function(){
			waitingbox.hide();
		})
	}
	
	
	/**
	 * 导出拣货清单明细
	 */
	DataSet.exports = function(){
		var rows = DataSet.pickingListGoodsDs.dataList();
		if(!rows || rows.length < 1){
			Clui.alert("没有数据可以导出。。",null,"error");
			return;
		}
		var fileName = '拣货作业单.csv', data = DataSet.pickingListGoodsDs.exportCsv(true, true);
		//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
	    //filesaver(blob, fileName);
	    ENI.exports(data, fileName);
	}
	
	
	
	DataSet.print = function(){
		// 从本地缓存中读取数据
		var tenantName = user.tenantName;
		DataSet.pickPrintDs.query({orderId: currentOrderId}).done(function(data){
			var dtl = [];
			Utils.clone(dtl, data.main);
            for(var k = dtl.length - 1; k >= 0; k--){
                var value = dtl[k];
                for(var p in value){
                    if(value.hasOwnProperty(p)){
                        var low = p.toLowerCase();
                        if(!value[low]){
                            value[low] = value[p];
                            delete value[p];    
                        }
                    } 
                }
                value.tenantname = tenantName;
                if(value.customerid != null){
                	value.customername = 	DataSet.customerDs.lookup('customerId',value.customerid,'customerName');
                }
            }	            
            BizCommonUtils.printReport({'w_view_pickdetail': dtl},user.tenantId,'拣货作业单打印');
		});
	}
	
	module.exports = DataSet;
});