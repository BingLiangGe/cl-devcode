define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache = require("bizcache"),
	DataSet = {};
	
	
	// 基础资料信息 - 车辆供应商，从缓存中取
	var fldCfg = [{name : 'supplierId',  type : 'N',length : 12,label : '车辆供应商ID'},{name : 'supplierName',  type : 'S',length : 12,label : '车辆供应商'}];
	DataSet.supplierDs = jslet.data.createDataset('supplierDs',fldCfg, {keyField: 'supplierId',codeField: 'supplierName', nameField: 'supplierName', autoRefreshHostDataset: true});
	Cache.queryData("pub_vehiclesupplier").done(function(data){
    	if(data){
    		DataSet.supplierDs.dataList(data);
    	}
    });
	
	// 基础资料信息 - 车牌号，从缓存中取
	fldCfg = [{ name: 'vehicleNo', type: 'S', length: 10, label: '车牌号'},{ name: 'branchCode', type: 'S', length: 30, label: '网点编号',visible : false},];
	DataSet.vehiclesDs = jslet.data.createDataset('vehiclesDs',fldCfg,{keyField: 'vehicleNo',codeField: 'vehicleNo', nameField: 'vehicleNo', autoRefreshHostDataset: true});
	Cache.queryData("pub_vehicle").done(function(data){
    	if(data){
    		DataSet.vehiclesDs.dataList(data);
    		var branchCode = sessionStorage.getItem('branchCode');
    		DataSet.vehiclesDs.fixedFilter('[branchCode] == "'+branchCode+'"');
			DataSet.vehiclesDs.filtered(true);
    	}
    });
	
	// 基础资料信息 - 目的地下拉框数据集
	var destinationFldCfg =[
        { name: 'destinationCode', type: 'S', displayWidth: 10, length: 30},
        { name: 'destinationName', type: 'S', displayWidth: 10, length: 60},
        { name: 'branchCode', type: 'S', displayWidth: 10, length: 30, visible : false},
        { name: 'province', type: 'S', displayWidth: 10, length: 30, visible : false},
        { name: 'city', type: 'S', displayWidth: 10, length: 30, visible : false}
	];
	DataSet.destinationDs = jslet.data.createDataset('destinationDs', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationCode', nameField: 'destinationName', autoRefreshHostDataset:true});
	Cache.queryData("pub_destination").done(function(data){
    	if(data){
    		DataSet.destinationDs.dataList(data);
    	}
    });
	
	// 基础资料信息 - 费用名称数据集
	fldCfg = [
          { name: 'feeId ',  type: 'N', length: 12, label: '费用ID',visible : false},
          { name: 'feeName ', type: 'S', length: 5, label: '费用名称',visible : true}
	];
	DataSet.feeNameDs = jslet.data.createDataset('feeNameDs', fldCfg,{keyField  : 'feeId',codeField : 'feeId',nameField : 'feeName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_fee").done(function(data){
		if(data){
    		DataSet.feeNameDs.dataList(data);
    	}
	});
	
	// 送货信息查询条件字段定义
	fldCfg = [
	      {name : 'deliveryNo',  type : 'S',length : 30, label : '送货编号'},
	      {name : 'vehicleNo',type : 'S',length : 10,label : '车牌号',lookup: {dataset:"vehiclesDs"}, editControl:'DBAutoComplete'},
	      {name : 'deliveryTime',type : 'D',length: 19, label : '送货时间',displayFormat: 'yyyy-MM-dd hh:mm:ss'}, 
	];
	DataSet.deliveryCriteria = jslet.data.createDataset('deliveryCriteria', fldCfg);
	
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '删除';
			a.href = 'javascript:void(0);';
            a.onclick=function(){
            	setTimeout(function(){DataSet.feesDs.deleteRecord();}, 1);
            }
            oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            otd.appendChild(oDiv);
            oDiv.appendChild(a);
		}
    };
			
	// 费用明细数据集
	fldCfg = [
	      {name : 'feeId', type: 'S', label: '费用名称',displayWidth: 10, required: true, lookup:{dataset: "feeNameDs"}},
	      {name : 'amount', type: 'N', scale:2, label: '金额(元)', displayWidth: 7, required: true},
	];
	DataSet.feesDs = jslet.data.createDataset('feesDs', fldCfg);
	DataSet.feesDs.recordClass('com.chenlai.cloud.tms.delivery.fee.DeliveryFee');
	DataSet.feesDs.queryUrl('/cl-restapi/delivery/findfee.do');
	
	// 克隆一个数据集用来作主表的子数据集
	DataSet.subFeesDs = DataSet.feesDs.clone('subFeesDs',['feeId','amount']);
	DataSet.subFeesDs.recordClass('com.chenlai.cloud.tms.delivery.fee.DeliveryFee');
	
	// 带有特殊列表格，如编辑图标等
	feeTblCfg = { type: "DBTable", dataset: "feesDs", readOnly:false, hasSeqCol: false, onlySpecifiedCol: true, rowHeight:28,
            columns: [
	              { field: "feeId"},
	              { field: "amount"},
	              {cellRender: commandCellRender,width:100,label:'操作',displayWidth: 5}
	        ]
    };
	
	
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '详细';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
	            	window.setTimeout(function(){DataSet.showPage();}, 1);
	            }
	            var deleteBtn = document.createElement("a");
	            deleteBtn.innerHTML = '删除';
	            deleteBtn.href = 'javascript:void(0);';
	            deleteBtn.onclick=function(){
	            	window.setTimeout(function(){DataSet.deliveryDetailDs.deleteRecord();}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(deleteBtn);
			}
	};
	
	DataSet.wayBillStateDs = jslet.data.createEnumDataset('wayBillStateDs', {'10':'已入库','20':'运输中','30':'短驳中','40':'配送中','50':'已签收'});
	
	// 送货货物明细列定义
	fldCfg = [
	    		{ name: 'wayBillNo',  type: 'S', length: 30, label: '运单号', displayWidth: 8,readOnly:true,mergeSame:true, aggraded: true},
	    		{ name: 'wayBillState',  type: 'S', length: 30, label: '运单状态', displayWidth: 5,readOnly:true,lookup: {dataset: "wayBillStateDs"}},
	    		{ name: 'goodsName',  type: 'S', length: 200, label: '货物名称', displayWidth: 10 ,readOnly:true},
	    		{ name: 'senderCustomer',  type: 'S', length: 60, label: '寄件客户', displayWidth: 8 ,readOnly:true},
	    		{ name: 'receiverCustomer', type: 'S', length: 60, label: '收件客户', displayWidth: 8,readOnly:true },
	    		{ name: 'receiverDestination',type : 'S',length : 30,displayWidth: 10,label : '目的地', lookup: {dataset: "destinationDs"},readOnly:true },
	    		{ name: 'receiver', type: 'S', length: 60, label: '收件联系人', displayWidth: 10,readOnly:true },
	    		{ name: 'receiverTel', type: 'S', length: 13, label: '收件人电话', displayWidth: 8,readOnly:true },
	    		{ name: 'receiverAddress', type: 'S', length: 200, label: '收件地址', displayWidth: 10,readOnly:true },
	    		{ name: 'goodsArrivalDate', type: 'D', length: 19, label: '到货时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss',readOnly:true},
	    		{ name: 'quantity',  type: 'N', length: 50, label: '件数',   displayWidth: 5 ,readOnly:true, aggraded: true},
	    		{ name: 'currStock',  type: 'N', length: 50, label: '件数',   displayWidth: 5 ,readOnly:true, aggraded: true},
	    		{ name: 'weight', type: 'N', length: 200, label: '重量(kg)', displayWidth: 5,readOnly:true, aggraded: true },
	    		{ name: 'volume', type: 'N', length: 200, label: '体积(M³)', displayWidth: 5,readOnly:true, aggraded: true },
	    		{ name: 'billDetailId', type: 'N', length: 200, label: '货物明细ID', visible:false, displayWidth: 10,readOnly:true },
	];
	 
  	// 库存表格定义
  	DataSet.deliveryDetailDs = jslet.data.createDataset('deliveryDetailDs', fldCfg);
  	DataSet.deliveryDetailDs.recordClass('com.chenlai.cloud.tms.stock.Stock');
  	DataSet.deliveryDetailDs.queryUrl('/cl-restapi/delivery/finddetail.do');
  	
  	// 克隆一个数据集用来作主表的子数据集
	DataSet.subDeliveryDetailDs = DataSet.deliveryDetailDs.clone('subDeliveryDetailDs',
			['wayBillNo','goodsName','senderCustomer','receiverCustomer','receiver','receiverTel',
			 'receiverAddress','receiverDestination','goodsArrivalDate','quantity','weight','volume','billDetailId']);
	DataSet.subDeliveryDetailDs.recordClass('com.chenlai.cloud.tms.stock.Stock');
	
	
  	// 带有特殊列表格，如编辑图标等
	detailTblCfg = { type: "DBTable", dataset: "deliveryDetailDs", readOnly:false, hasSeqCol: false, onlySpecifiedCol: true, rowHeight:28,
            columns: [
                  {cellRender: commandCellRender,width:100,label:'操作'},
	              { field: "wayBillNo"},{ field: "wayBillState"},{ field: "goodsName"},{ field: "receiverDestination"},
	              { field: "senderCustomer"},{ field: "receiverCustomer"},
	              { field: "receiver"},{ field: "receiverTel"},{ field: "receiverAddress"},{ field: "goodsArrivalDate"},
	              { field: "quantity"},{ field: "weight"},{ field: "volume"}
           ]
    };
	
	// 库存列定义：从送货明细列克隆表结构
	DataSet.stockDs = DataSet.deliveryDetailDs.clone('stockDs',['wayBillNo','wayBillState','goodsName','receiverDestination','senderCustomer','receiverCustomer','receiver',
							'receiverTel' ,'receiverAddress','goodsArrivalDate','currStock','weight','volume']);
	DataSet.stockDs.recordClass('com.chenlai.cloud.tms.stock.Stock');
	DataSet.stockDs.dataList(null);
	DataSet.stockDs.queryUrl('/cl-restapi/delivery/getstock.do');
	
	commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '详情';
			a.href = 'javascript:void(0);';
            a.onclick=function(){
            	setTimeout(function(){
            		DataSet.showPage();
            	}, 1);
            }
            oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            otd.appendChild(oDiv);
            oDiv.appendChild(a);
		}
    };
	
	// 库存查询结果显示表格 - 带有特殊列表格，如编辑图标等
	stockTblCfg = { type: "DBTable", dataset: "stockDs", hasSeqCol: false,hasSelectCol:true, onlySpecifiedCol: false, rowHeight:28,
            columns: [
                  {cellRender: commandCellRender,width:100,label:'操作'}
           ]
    };
	
	// 客户资料DBAutoComplete数据集
	fldCfg = [
          { name: 'customerCode',  type: 'S', length: 60, label: '客户编码', displayWidth: 10},
          { name: 'customerName',  type: 'S', length: 60, label: '寄件名称', displayWidth: 10}
	];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerName',codeField : 'customerCode',nameField : 'customerName'});  
	
	// 到货、发货日期下拉框数据集
	DataSet.timeTypeDs = jslet.data.createEnumDataset('timeTypeDs', {'1':'发货时间','2':'到货时间'});
	
	// 库存查询数据集
	fldCfg = [
	      {name : 'wayBillNos',  type : 'S',length : 10000,label : '运单号',editControl:'DBTextArea'},
	      {name : 'senderCustomer',type : 'S',length : 60,label : '寄件客户', lookup: {dataset: "customerDs"},editControl:'DBAutoComplete'},
	      {name : 'receiverCustomer',type : 'S',length : 60,label : '收件客户', lookup: {dataset: "customerDs"},editControl:'DBAutoComplete'},
	      {name : 'timeType',type : 'S',length : 20,label : '时间', lookup: {dataset: "timeTypeDs"},defaultValue:'1'},
	      {name : 'etd',type : 'D',label : '送货时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15,length : 19}, 
	      {name : 'receiverDestination',type : 'S',length : 60,label : '目的地', lookup: {dataset: "destinationDs"},editControl:'DBAutoComplete'},
	];
	
	DataSet.stockCriteria = jslet.data.createDataset('stockCriteria', fldCfg);
	
	
	// 送货信息主表字段定义 tbl-cell-event
	fldCfg = [
	      {name : 'rowAction',  type: 'S', length: 30, label: '操作', displayWidth: 10,alignment:'center', fixedValue:'<span class="tbl-cell-event">明细</span>',urlExpr: '"javascript:rowAction(\'"+[deliveryNo] + "\')"',urlTarget:'_self'},
	      {name : 'deliveryNo',type : 'S',length : 12,label : '送货编号'},
	      {name : 'vehicleNo',type : 'S',length : 12,label : '车牌号', lookup : {dataset:"vehiclesDs"}},
	      {name : 'driver',type : 'S',length : 30,label : '司机'},
	      {name : 'driverTel',type : 'S',length : 13,label : '司机电话'},
	      {name : 'vehicleSupplierId',  type : 'S',displayWidth: 15, length : 12,label : '车辆供应商',lookup : {dataset:"supplierDs"}},
	      {name : 'deliveryTime',type : 'D',label : '送货时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15,length : 19}, 
	      {name : 'remark',type : 'S',length : 200,label : '备注'},
	      {name : 'vehicleSupplierAlias',type : 'S',length : 200,label : '供应商', visible:false},
	      {name : 'deliveryDetails',type : 'V', label : '库存子数据集', subDataset:DataSet.subDeliveryDetailDs},
	      {name : 'deliveryFees',type : 'V', label : '费用子数据集', subDataset: DataSet.subFeesDs},
	];
	
	
	/**
	 * 点击送货明细事件，弹出详情
	 */
	window.rowAction = function(deliveryNo) {
		
		// 查询送货费用明细
		DataSet.feesDs.query({'deliveryNo':deliveryNo});
		// 查询送货货物明细
		DataSet.deliveryDetailDs.query({'deliveryNo':deliveryNo});
		// 禁用控件
		DataSet.deliveryDs.readOnly(true);
		DataSet.feesDs.readOnly(true);
		DataSet.deliveryDetailDs.readOnly(true);
		
		$("#btnSave").attr("disabled","true");
		$("#btnAddFee").attr("disabled","true");
		$("#btnShowStockQuery").attr("disabled","true");
		// 弹出送货明细信息
		DataSet.showDeliveryDetailPage();
	}
	
	DataSet.deliveryDs = jslet.data.createDataset('deliveryDs', fldCfg);
	
	// 带有特殊列表格，如编辑图标等
	tblCfg = { type: "DBTable", dataset: "deliveryDs", onlySpecifiedCol: true, rowHeight:28,
        columns: [
              { field: "rowAction" },
              { field: "deliveryNo"}, { field: "vehicleNo"},
              { field: "vehicleSupplierId" }, { field: "deliveryTime" }
        ]
    };
	
	
	module.exports = DataSet;
});