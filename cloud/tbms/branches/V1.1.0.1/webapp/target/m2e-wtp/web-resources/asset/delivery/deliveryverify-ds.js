define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache,
	DataSet = {};
	
	// 网点数据集
	var fldCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    	}
    });
	
	
	// 基础资料信息 - 车辆供应商，从缓存中取
	fldCfg = [{name : 'supplierId',  type : 'N',length : 12,label : '车辆供应商ID'},{name : 'supplierName',  type : 'S',length : 12,label : '车辆供应商'}];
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
    	}
    });

	// 客户资料数据集
	fldCfg = [{ name: 'customerCode',  type: 'S', length: 60, label: '客户编码', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 60, label: '寄件名称', displayWidth: 10}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerCode',codeField : 'customerCode',nameField : 'customerName'});  
	
	// 目的地下拉框数据集
	var destinationFldCfg =[{ name: 'destinationCode', type: 'S', displayWidth: 10, length: 30},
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
	
	// 基础资料信息 - 支付方式下拉框数据集，从缓存中取
	fldCfg = [{name : 'payMethodId',  type : 'S',length : 12,label : '支付方式编码'},
	          {name : 'payMethodName',  type : 'S',length : 12,label : '支付方式名称'}];
	DataSet.paymentPaymethodDs = jslet.data.createDataset('paymentPaymethodDs',fldCfg, {keyField: 'payMethodId',codeField: 'payMethodId', nameField: 'payMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_paymethod").done(function(data){
    	if(data){
    		DataSet.paymentPaymethodDs.dataList(data);
    	}
    });
	
	// 包装类型
	fldCfg = [
          {name : 'packageTypeId',  type : 'N',length : 12,label : '包装类型'},
          {name : 'packageTypeName',  type : 'S',length : 12,label : '包装类型名称'}
    ];
	DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs',fldCfg,{keyField: 'packageTypeId',codeField: 'packageTypeName', nameField: 'packageTypeName', autoRefreshHostDataset: true});
	Cache.queryData("pub_packagetype").done(function(data){
		DataSet.packageTypeDs.dataList(data);
    });
	
	// 费用明细数据集
	fldCfg = [
	      {name : 'feeId', type: 'S', label: '费用名称',required: true, lookup:{dataset: "feeNameDs"}},
	      {name : 'amount', type: 'N', scale:2,length:10, label: '金额（元）', required: true},
	];
	DataSet.feesDs = jslet.data.createDataset('feesDs', fldCfg);
	
	DataSet.wayBillStateDs = jslet.data.createEnumDataset('wayBillStateDs', {'40':'配送中','50':'已签收'});
	
	// 送货信息查询条件字段定义
	fldCfg = [
	      {name: 'wayBillNos', type : 'S',length : 10000, label : '运单号'},
	      {name: 'vehicle', type: 'S', length: 10, label: '车牌号', lookup: {dataset: 'vehiclesDs', returnFieldMap:{vehicleNo: 'vehicleNo'}}},
  		  {name: 'vehicleNo', type : 'S',length : 10, label : '车牌号', displayWidth : 10},
	      {name: 'deliveryNo', type : 'S',length : 30, label : '送货编号'},
	      {name: 'deliveryTime', type : 'D', length : 19, label : '送货时间',displayFormat : 'yyyy-MM-dd hh:mm:ss'}, 
	      {name: 'wayBillState', type: 'S', length: 30, label: '运单状态', lookup: {dataset: "wayBillStateDs"},defaultValue:'40'},
	];
	DataSet.deliveryCriteria = jslet.data.createDataset('deliveryCriteria', fldCfg);
	
	// 送货明细列定义
	fldCfg = [
	    		{ name: 'wayBillNo',  type: 'S', length: 30, label: '运单号', displayWidth: 15,readOnly:false, mergeSame:true, aggraded: true, aggradedBy:'wayBillNo'},
	    		{ name: 'deliveryNo',  type : 'S',length : 30, label : '送货编号',readOnly:true,displayWidth: 15},
	    		{ name: 'vehicleSupplier',  type : 'S',length : 12,label : '车辆供应商',readOnly:true },
	    		{ name: 'vehicleNo',type : 'S',length : 10,label : '车牌号', lookup: {dataset:"vehiclesDs"},readOnly:true },
	    		{ name: 'deliveryTime',type : 'D',label : '送货时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15,length : 19,defaultValue: new Date(),readOnly:true }, 
	    		{ name: 'driver',type : 'S',length : 30,label : '司机',readOnly:true },
	  	        { name: 'driverTel',type : 'S',length : 13,label : '司机电话',readOnly:true },
	  	        
	    		{ name: 'state',  type: 'S', length: 30, label: '运单状态', displayWidth: 7,lookup: {dataset: "wayBillStateDs"},readOnly:true },
	    		{ name: 'goodsName',  type: 'S', length: 200, label: '货物名称', displayWidth: 8,readOnly:true },
	    		
	    		{ name: 'senderTime',type : 'D',label : '寄件时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15,length : 19, readOnly:true },
	    		{ name: 'senderBranch',  type: 'S', length: 60, label: '寄件网点', displayWidth: 10,readOnly:true,lookup: {dataset: "branchDs"} },
	    		{ name: 'senderCustomer',  type: 'S', length: 60, label: '寄件客户', displayWidth: 10,readOnly:true},
	    		{ name: 'senderTel',  type: 'S', length: 200, label: '寄件客户电话', displayWidth: 10,readOnly:true },
	    		{ name: 'pickupAddress',  type: 'S', length: 200, label: '寄件地址', displayWidth: 10,readOnly:true },
	    		
	    		{ name: 'receiverCustomer', type: 'S', length: 60, label: '收件客户', displayWidth: 10,readOnly:true},
	    		{ name: 'receiverDestination',type : 'S',length : 30,displayWidth: 10,label : '目的地', lookup: {dataset: "destinationDs"},readOnly:true  },
	    		{ name: 'receiver', type: 'S', length: 60, label: '收件联系人', displayWidth: 10,readOnly:true },
	    		{ name: 'receiverTel', type: 'S', length: 13, label: '收件人电话', displayWidth: 10,readOnly:true },
	    		{ name: 'receiverAddress', type: 'S', length: 200, label: '收件地址', displayWidth: 10,readOnly:true },
	    		
	    		{ name: 'goodsArrivalDate', type: 'D', length: 19, label: '到货时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss',readOnly:true },
	    		{ name: 'currStock',  type: 'N', length: 50, label: '件数',   displayWidth: 6,readOnly:true, aggraded: true  },
	    		{ name: 'quantity',  type: 'N', length: 50, label: '运单件数',   displayWidth: 6,readOnly:true, aggraded: true, visible:false},
	    		
	    		{ name: 'weight', type: 'N', length: 200, label: '重量(kg)', displayWidth: 6,readOnly:true, aggraded: true,scale:2 },
	    		{ name: 'volume', type: 'N', length: 200, label: '体积(M3)', displayWidth: 6,readOnly:true, aggraded: true,scale:2 },
	    		{ name: 'billDetailId', type: 'N', length: 200, label: '货物明细ID', visible:false, displayWidth: 10,readOnly:true },
	    		{ name: 'packageType', type: 'N', length: 60, label: '包装', displayWidth: 6, lookup: {dataset: "packageTypeDs"}},
	    		{ name: 'collectAmount', type: 'N', length: 60, label: '到付', displayWidth: 10 ,readOnly:true,scale:2},
	      		{ name: 'goodsPayment', type: 'N', length: 60, label: '代收', displayWidth: 10 ,readOnly:true,scale:2},
	      		{ name: 'totalFees', type: 'N', length: 200, label: '车辆费用', displayWidth: 10,readOnly:true,scale:2 },
	      		{ name: 'totalAmount', type: 'N', length: 200, label: '送货费', displayWidth: 10,readOnly:true,scale:2 },
	      		{ name: 'backBillNo', type: 'S', length: 60, label: '回单号', displayWidth: 10 ,readOnly:true},
	      		{ name: 'existBackBill',type : 'B',length : 60,label : '回单', readOnly:true, trueValue:1, falseValue:0, formula: '[backBillNo]?true:false' },
	      		{ name: 'backBillRemark', type: 'S', length: 60, label: '回单备注', displayWidth: 10 ,readOnly:true},
	];
	 
  	// 库存表格定义
  	DataSet.deliveryDs = jslet.data.createDataset('deliveryDs', fldCfg);
  	DataSet.deliveryDs.recordClass('com.chenlai.cloud.tms.delivery.detail.DeliveryDetail');
  	
  	// 表格行选中事件
  	var func = jslet.debounce(doRowSelect, 500);
  	DataSet.deliveryDs.datasetListener(function(eventType, dataset) {
  		 if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
  			func.call();
  		 }
  	});
  	
  	
  	function doRowSelect(){
  			var wayBillNo = DataSet.deliveryDs.getFieldValue('wayBillNo');
			var state = DataSet.deliveryDs.getFieldValue('state');
			var deliveryNo = DataSet.deliveryDs.getFieldValue('deliveryNo');
			DataSet.tempSubDeliveryDetailDs.selectAll(false);
			DataSet.tempSubDeliveryDetailDs.fixedFilter('[wayBillNo] == "'+ wayBillNo +'"');
			DataSet.tempSubDeliveryDetailDs.filtered(true);
			DataSet.tempSubDeliveryDetailDs.selectAll(true);
			
			DataSet.feesDs.query({'deliveryNo':deliveryNo}).done(function(model){
				DataSet.deliveryDs.setFieldValue('totalFees',model.extraInfo.totalFees);
			});
			
			if(state=='50'){
				DataSet.signDs.readOnly(true);
				DataSet.signDs.query({'wayBillNo':wayBillNo});
				$("#btnSign").attr("disabled","true");
				$("#btnSignCancel").attr("disabled","true");
				$("#btnException").attr("disabled","true");
			} else {
				DataSet.signDs.readOnly(false);
				$("#btnSign").removeAttr("disabled");
				$("#btnSignCancel").removeAttr("disabled");
				$("#btnException").removeAttr("disabled");
				DataSet.signDs.cancel();
				DataSet.signDs.insertRecord();
				
				var curTime = new Date();
				DataSet.signDs.setFieldValue('shippingDate',curTime);
				DataSet.signDs.setFieldValue('getCollectDate', curTime);
				DataSet.signDs.setFieldValue('getPaymentDate',curTime);
				DataSet.signDs.setFieldValue('signDate',curTime);
				
				var collectAmount = DataSet.deliveryDs.getFieldValue('collectAmount');//到付金额 
				var goodsPayment =  DataSet.deliveryDs.getFieldValue('goodsPayment');//代收货款 
				
				DataSet.signDs.setFieldValue('realCollectAmount', collectAmount);
				DataSet.signDs.setFieldValue('realGoodsPayment', goodsPayment);
			}
  	}
  	
  	
  	var commandCellRender = {
  			createCell: function (otd, colCfg) {
  				var oDiv = document.createElement("div");
  				var a = document.createElement("a");
  				a.innerHTML = '详细';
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
  	
  	// 带有特殊列表格，如编辑图标等
  	deliveryTblCfg = { type: "DBTable", dataset: "deliveryDs", hasSeqCol: false,onlySpecifiedCol: true, rowHeight:28,
            columns: [
                  {cellRender: commandCellRender,width:100,label:'操作'},
	              { field: "wayBillNo"},{ field: "state"},{ field: "deliveryNo"},{ field: "goodsName"},
	              { field: "currStock"},{ field: "senderCustomer"},
	              { field: "receiverCustomer"},{ field: "receiverDestination"},
	              { field: "receiver"},{ field: "receiverTel"},{ field: "receiverAddress"},{ field: "goodsArrivalDate"},
	              { field: "weight"},{ field: "volume"}
           ]
    };
	
  	
  	DataSet.tempSubDeliveryDetailDs = DataSet.deliveryDs.clone('tempSubDeliveryDetailDs');
  	DataSet.tempSubDeliveryDetailDs.recordClass('com.chenlai.cloud.tms.stock.Stock');
  	
  	stockDetailCfg = { type: "DBTable", dataset: "tempSubDeliveryDetailDs", hasSeqCol: false,onlySpecifiedCol: true, rowHeight:28,
        columns: [
	              { field: "goodsName"},{ field: "weight"},
	              { field: "volume"},{ field: "quantity"},{ field: "currStock"},{ field: "packageType"},
	              { field: "billDetailId"}
           ]
    };
  	
  	
  	// 验证方式下拉框数据集
	DataSet.confirmModeDs = jslet.data.createEnumDataset('confirmModeDs', {'1':'身份证','2':'密码'});
	
	// 显示数据集
	fldCfg = [
	      {name : 'shippingDate',  type : 'D',length : 19,label : '签收日期',displayFormat:'yyyy-MM-dd hh:mm:ss',required: true},
	      {name : 'signedPeople',  type : 'S',length : 30,label : '签收人',required: true},
	      {name : 'idNumber',  type : 'S',length : 18,label : '身份证号'},
	      {name : 'signRemark',type : 'S',length : 200,label : '送货说明'},
	      {name : 'realCollectAmount',type : 'N', scale:2, length : 10,label : '实收金额'},
	      {name : 'getCollectDate',  type : 'D',length : 19,label : '收款日期',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name : 'collectPaymethod',type : 'S',length : 60,label : '支付方式',lookup:{dataset:"paymentPaymethodDs"}},
	      {name : 'collectDifference',type : 'S',length : 200,label : '差异原因'},
	      {name : 'realGoodsPayment',type : 'N', scale:2,length : 10,label : '实收金额'},
	      {name : 'getPaymentDate',type : 'D',length : 19,label : '收款日期',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name : 'paymentPaymethod',type : 'S',length : 60,label : '支付方式',lookup:{dataset:"paymentPaymethodDs"}},
	      {name : 'paymentDifference',type : 'S',length : 60,label : '差异原因'},
	      {name : 'backBillState',type : 'B',length : 60,label : '已结清', trueValue:1, falseValue:0 },
	      {name : 'signDate',type : 'D',length : 19,label : '签收日期',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name : 'wayBillNo',type : 'S',length : 60,label : '运单号'}
	];
	DataSet.signDs = jslet.data.createDataset('signDs', fldCfg);
	
	module.exports = DataSet;
});