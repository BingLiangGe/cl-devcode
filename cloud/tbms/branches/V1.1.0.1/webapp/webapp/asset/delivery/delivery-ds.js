define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache=require("bizcommon").bizcache,
	DataSet = {};
	
	// 基础资料信息 - 目的地下拉框数据集
	fldCfg =[
	        { name: 'destinationCode', type: 'S', displayWidth: 10, length: 30},
            { name: 'destinationName', type: 'S', displayWidth: 10, length: 60},
            { name: 'branchCode', type: 'S', displayWidth: 10, length: 30, visible : false},
            { name: 'province', type: 'S', displayWidth: 10, length: 30, visible : false},
            { name: 'city', type: 'S', displayWidth: 10, length: 30, visible : false}
	];
	DataSet.destinationDs = jslet.data.createDataset('destinationDs', fldCfg, {keyField: 'destinationCode', codeField: 'destinationCode', nameField: 'destinationName', autoRefreshHostDataset:true});
	Cache.queryData("pub_destination").done(function(data){
    	if(data){
    		DataSet.destinationDs.dataList(data);
    	}
    });
	
	DataSet.wayBillStateDs = jslet.data.createEnumDataset('wayBillStateDs', {'10':'已入库','20':'运输中','30':'短驳中','40':'配送中','50':'已签收'});
	
	var commandCellRender = {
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
	
	/****************库存信息****************/
	// 定义表格列属性
	var fldCfg = [
  		{ name: 'wayBillNo',  type: 'S', length: 30, label: '运单号', displayWidth: 15,readOnly:true,mergeSame:true ,aggraded: true, aggradedBy:'wayBillNo'},
  		{ name: 'wayBillState',  type: 'S', length: 30, label: '运单状态', displayWidth: 6,readOnly:true,lookup: {dataset: "wayBillStateDs"}},
  		{ name: 'goodsName',  type: 'S', length: 200, label: '货物名称', displayWidth: 10 ,readOnly:true},
  		{ name: 'currStock',  type: 'N', length: 50, label: '件数',   displayWidth: 5 ,readOnly:true, aggraded: true},
  		{ name: 'goodsArrivalDate', type: 'D', length: 19, label: '到货时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{ name: 'senderCustomer',  type: 'S', length: 60, label: '寄件客户', displayWidth: 8 ,readOnly:true},
  		{ name: 'receiverCustomer', type: 'S', length: 60, label: '收件客户', displayWidth: 8,readOnly:true },
  		{ name: 'receiver', type: 'S', length: 60, label: '收件联系人', displayWidth: 8,readOnly:true },
  		{ name: 'receiverTel', type: 'S', length: 13, label: '收件人电话', displayWidth: 10,readOnly:true },
  		{ name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"} },
  		{ name: 'receiverAddress', type: 'S', length: 200, label: '收件地址', displayWidth: 10,readOnly:true },
  		{ name: 'weight', type: 'N', length: 200, label: '重量(kg)', displayWidth: 5,readOnly:true, aggraded: true },
  		{ name: 'volume', type: 'N', length: 200, label: '体积(M3)', displayWidth: 5,readOnly:true, aggraded: true },
  	];
	
	// 库存表格定义
	DataSet.stockDs = jslet.data.createDataset('stockDs', fldCfg);
	DataSet.stockDs.recordClass('com.chenlai.cloud.tms.stock.Stock');
	
	// 寄货库存-带有特殊列表格，如编辑图标等
	stockTblCfg = { type: "DBTable", dataset: "stockDs", hasSeqCol: true,hasSelectCol:true, onlySpecifiedCol: false,selectBy:"wayBillNo", rowHeight:28,
            columns: [
                  { cellRender: commandCellRender,width:100, displayWidth:5, label:'操作'}
           ]
    };
	
	
	// 克隆一个数据集用来作主表的子数据集
	DataSet.subStocks = DataSet.stockDs.
			clone('subStocks',['wayBillNo','goodsName','senderCustomer','receiverCustomer','receiver','receiverTel','receiverAddress','goodsArrivalDate']);
	DataSet.subStocks.recordClass('com.chenlai.cloud.tms.stock.Stock');
	
	// 客户资料DBAutoComplete数据集
	fldCfg = [
	          { name: 'customerCode',  type: 'S', length: 60, label: '客户编码', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 60, label: '寄件名称', displayWidth: 10}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerName',codeField : 'customerCode',nameField : 'customerName'});  
	
	
	// 到货、发货日期下拉框数据集
	DataSet.timeTypeDs = jslet.data.createEnumDataset('timeTypeDs', {'1':'发货时间','2':'到货时间'});
	
	// 库存查询数据集
	fldCfg = [
	      {name: 'wayBillNos',  type : 'S',length : 10000,label : '运单号',editControl:'DBTextArea'},
	      {name: 'senderCustomer',type : 'S',length : 60,label : '寄件客户', lookup: {dataset: "customerDs"},editControl:'DBAutoComplete'},
	      {name: 'receiverCustomer',type : 'S',length : 60,label : '收件客户', lookup: {dataset: "customerDs"},editControl:'DBAutoComplete'},
	      {name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"} },
	      {name: 'timeType',type : 'S',length : 20,label : '时间', defaultValue:'1', lookup: {dataset: "timeTypeDs"}},
	      {name: 'etd', type: 'D', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	];
	
	DataSet.deliveryCriteria = jslet.data.createDataset('deliveryCriteria', fldCfg);
	
	/****************费用信息****************/
	// 费用名称数据集
	fldCfg = [
           { name: 'feeId ',  type: 'N', length: 12, label: '费用ID',visible : false},
           { name: 'feeName ', type: 'S', length: 5, label: '费用名称',visible : true},
           { name: 'stage ', type: 'S', length: 5, label: '步骤',visible : false}
         ];
	DataSet.feeNameDs = jslet.data.createDataset('feeNameDs', fldCfg,
			{keyField  : 'feeId',codeField : 'feeId',nameField : 'feeName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_fee").done(
	function(data){
		if(data){
    		DataSet.feeNameDs.dataList(data);
    		DataSet.feeNameDs.fixedFilter('[stage] == '+ 7);
			DataSet.feeNameDs.filtered(true);
    	}
	});
	
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '删除';
			a.href = 'javascript:void(0);';
			a.onclick=function(){setTimeout(function(){DataSet.feesDs.deleteRecord();}, 1);}
            oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            otd.appendChild(oDiv);
            oDiv.appendChild(a);
		}
    };
	
	// 费用明细数据集
	fldCfg = [
	      {name : 'feeId', type: 'S', label: '费用名称',displayWidth:12, required: true, lookup:{dataset: "feeNameDs"}},
	      {name : 'amount', type: 'N', scale:2, length:10, label: '金额（元）', displayWidth:10, required: true, aggraded: true},
	      {name : 'action', type: 'N', label: '操作',displayWidth:12},
	];
	DataSet.feesDs = jslet.data.createDataset('feesDs', fldCfg);
	DataSet.feesDs.recordClass('com.chenlai.cloud.tms.delivery.fee.DeliveryFee');
	
	// 克隆一个数据集用来作主表的子数据集
	DataSet.subFeesDs = DataSet.feesDs.clone('subFeesDs',['feeId','amount']);
	DataSet.subFeesDs.recordClass('com.chenlai.cloud.tms.delivery.fee.DeliveryFee');
	
	// 带有特殊列表格，如编辑图标等
	tblCfg = { type: "DBTable", dataset: "feesDs", readOnly:false, hasSeqCol: false, onlySpecifiedCol: true, rowHeight:28,
            columns: [
	              { field: "feeId"},
	              { field: "amount"},
	              {cellRender: commandCellRender,width:100,label:'操作', displayOrder: 99}
           ]
    };
	
	
	/****************送货主信息****************/
	
	// 车辆供应商DBAutoComplete数据集
	fldCfg = [
           { name: 'supplierId ',  type: 'N', length: 12, label: '供应商ID',visible : false},
           { name: 'supplierCode ', type: 'S', length: 5, label: '编号',visible : false},
           { name: 'supplierName ', type: 'S', length: 15, label: '供应商名称',visible : true}
          ];
	DataSet.vehicleSupplierDs = jslet.data.createDataset('vehicleSupplierDs', fldCfg,
			{keyField  : 'supplierId',codeField : 'supplierName',nameField : 'supplierName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_vehiclesupplier").done(
	function(data){
		if(data){
    		DataSet.vehicleSupplierDs.dataList(data);
    	}
	});
	
	
	//车辆信息,由车牌号带出车辆供应商
	fldCfg = [
           { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号',visible : true},
           { name: 'supplierId', type: 'N', length: 12, label: '供应商编号',visible : false,lookup: {dataset:"vehicleSupplierDs"}},
           { name: 'tel', type: 'S', length: 18, label: '联系电话',visible : false},
           { name: 'contactor', type: 'S', length: 30, label: '联系人',visible : false},
           { name: 'branchCode', type: 'S', length: 30, label: '网点编号',visible : false},
      ];
	
	DataSet.vehiclesDs = jslet.data.createDataset('vehiclesDs',fldCfg, 
			{keyField: 'vehicleNo',codeField: 'vehicleNo', nameField: 'vehicleNo', autoRefreshHostDataset: true});
	Cache.queryData("pub_vehicle").done(function(data){
    	if(data){
    		DataSet.vehiclesDs.dataList(data);
    	}
    });
	
	
	fldCfg = [
		      {name: 'orderNo',type : 'S',length : 60,label : '运单号'},
		      {name: 'truckNo',type : 'S',length : 60,label : '车辆编号'},
		];
	DataSet.pdaImportDs = jslet.data.createDataset('pdaImportDs', fldCfg);
		
	
	// 送货登记主信息数据集
	fldCfg = [
	      {name : 'deliveryNo',type : 'S',length : 60,label : '送货编号',readOnly:true, defaultValue:'系统自动生成'},
	      
	      {name: 'vehicle', type: 'S', length: 10, label: '车牌号', lookup: {dataset: 'vehiclesDs', returnFieldMap:{vehicleNo: 'vehicleNo',
	    	  vehicleSupplier:'supplierId.supplierName',driverTel:'tel',driver:'contactor'}}},
	      {name: 'vehicleNo',  type : 'S',length : 10, label : '车牌号', displayWidth : 10,required: true},
		
	      {name: 'driver',type : 'S',length : 60,label : '司机'},
	      
	      {name: 'vehicleSupplierId', type: 'S', length: 12, label: '供应商', lookup: {dataset: 'vehicleSupplierDs', returnFieldMap:{vehicleSupplier: 'supplierName'}}},
	      {name: 'vehicleSupplier', type: 'S', length: 30,label: '供应商', required: true},
	      
	      {name: 'truckNo',type : 'S',length : 60,label : '车辆编号'},
	      
	      {name: 'driverTel',type : 'S',length : 60,label : '司机电话'},
	      {name: 'deliveryTime', type: 'D',length: 19, label: '送货时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name: 'remark',type : 'S',length : 60,label : '备注'},
	      {name: 'deliveryDetails',type : 'V', label : '库存子数据集', subDataset:DataSet.subStocks},
	      {name: 'deliveryFees',type : 'V', label : '费用子数据集', subDataset: DataSet.subFeesDs},
	];
	DataSet.deliveryDs = jslet.data.createDataset('deliveryDs', fldCfg);
	module.exports = DataSet;
});