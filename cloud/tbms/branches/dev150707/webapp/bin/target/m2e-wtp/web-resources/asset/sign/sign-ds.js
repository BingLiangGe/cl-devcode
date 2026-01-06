define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache,
	DataSet = {};
	
	
	// 基础资料信息 - 目的地下拉框数据集
	var fldCfg =[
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
	
	// 货物类型
	fldCfg = [
          {name : 'packageTypeId',  type : 'N',length : 12,label : '包装类型ID'},
          {name : 'packageTypeName',  type : 'S',length : 12,label : '货物类型名称'}
    ];
	DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs',fldCfg,{keyField: 'packageTypeId',codeField: 'packageTypeName', nameField: 'packageTypeName', autoRefreshHostDataset: true});
	Cache.queryData("pub_packagetype").done(function(data){
		DataSet.packageTypeDs.dataList(data);
    });
	
	// 验证方式下拉框数据集
	DataSet.wayBillActionDs = jslet.data.createEnumDataset('wayBillActionDs', {'1':'自提信息','2':'自提登记'});
	// 运单状态下来框数据集
	DataSet.wayBillStateDs = jslet.data.createEnumDataset('wayBillStateDs', {'10':'已入库','50':'已签收'});
	
	// 定义表格列属性
	fldCfg = [
	    { name: 'wayBillAction',  type: 'S', length: 30, label: '操作', alignment:'center',displayWidth: 6,readOnly:true, mergeSame:true, mergeSameBy:'wayBillNo',
	    	lookup:{dataset:"wayBillActionDs"},urlExpr: '"javascript:rowAction()"',urlTarget:'_self'},
     	{ name: 'wayBillState', type: 'S', length: 60, label: '运单状态', displayWidth: 6 ,readOnly:true,lookup:{dataset:"wayBillStateDs"}},
  		{ name: 'wayBillNo',  type: 'S', length: 30, label: '运单号', displayWidth: 15,readOnly:true,mergeSame:true, aggraded: true, aggradedBy:'wayBillNo'},
  		{ name: 'goodsName',  type: 'S', length: 200, label: '货物名称', displayWidth: 10 ,readOnly:true},
  		{ name: 'currStock',  type: 'N', length: 50, label: '件数',   displayWidth: 5 ,readOnly:true, aggraded: true},
  		{ name: 'senderCustomer',  type: 'S', length: 60, label: '寄件客户', displayWidth: 6 ,readOnly:true},
  		{ name: 'senderTel', type: 'S', length: 13, label: '寄件人电话', displayWidth: 8,readOnly:true},
  		{ name: 'pickupAddress', type: 'S', length: 200, label: '寄件地址', displayWidth: 10,readOnly:true },
  		{ name: 'receiverCustomer', type: 'S', length: 60, label: '收件客户', displayWidth: 10,readOnly:true },
  		{ name: 'receiverTel', type: 'S', length: 13, label: '收件人电话', displayWidth: 8,readOnly:true },
  		{ name: 'receiverAddress', type: 'S', length: 200, label: '收件地址', displayWidth: 10,readOnly:true },
  		{ name: 'senderBranch', type: 'S', length: 30, label: '寄件网点', displayWidth: 8,readOnly:true },
  		{ name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"} },
  		{ name: 'receiverBranch', type: 'S', length: 30, label: '目的网点', displayWidth: 8,readOnly:true },
  		{ name: 'weight', type: 'N', length: 200, label: '重量( kg )', displayWidth: 5,readOnly:true, aggraded: true, scale:2 },
  		{ name: 'volume', type: 'N', length: 200, label: '体积(M3)', displayWidth: 5,readOnly:true, aggraded: true, scale:2 },
  		{ name: 'goodsArrivalDate', type: 'D', length: 19, label: '到货时间',readOnly:true, displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{ name: 'packageType', type: 'S', length: 60, label: '包装', displayWidth: 5 ,readOnly:true},
  		{ name: 'collectAmount', type: 'N', length: 60, label: '到付款', displayWidth: 5 ,readOnly:true, scale:2},
  		{ name: 'goodsPayment', type: 'N', length: 60, label: '代收货款', displayWidth: 8 ,readOnly:true, scale:2},
  		{ name: 'backpaidAmount', type: 'N', length: 60, label: '回付金额', displayWidth: 5 ,readOnly:true, scale:2},
  		{ name: 'sendTime', type: 'D', length: 19, label: '寄货日期',readOnly:true, displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{ name: 'backBillNo', type: 'S', length: 60, label: '回单号', displayWidth: 8 ,readOnly:true},
  		{ name: 'existBackBill',type : 'S',length : 60,label : '回单', readOnly:true, trueValue:1, falseValue:0, formula: '[backBillNo]?true:false' },
  		{ name: 'backBillRemark', type: 'S', length: 60, label: '回单备注', displayWidth: 10 ,readOnly:true},
  		{ name: 'deliveryPwd', type: 'S', length: 60, label: '提货密码', displayWidth: 10 ,readOnly:true},
  	];
	
	
	window.rowAction = function() {
		
		var wayBillAction = DataSet.stockDs.getFieldValue('wayBillAction');
		var wayBillNo = DataSet.stockDs.getFieldValue('wayBillNo');
		var deliveryPwd = DataSet.stockDs.getFieldValue('deliveryPwd');
		
		// 查询运单明细信息
		DataSet.stockDetailDs.query({'wayBillNos':wayBillNo});
		// 清空上次操作文本内容
		DataSet.signDs.dataList(null);
		// 自提信息弹出框操作
		if(wayBillAction == '1'){
			// 禁用所有控件
			DataSet.signDs.readOnly(true);
			DataSet.signDs.queryUrl('/cl-restapi/sign/query.do');
			DataSet.signDs.query({'wayBillNo':wayBillNo});
			$("#btnSign").attr('disabled',true);
			DataSet.showEditPage();
		}
		// 自提登记弹出框操作
		else if(wayBillAction == '2') {
			// 启用所有控件
			DataSet.signDs.readOnly(false);
			$("#btnSign").removeAttr("disabled");
			
			// 判断是否需要密码验证
			if (deliveryPwd == null || deliveryPwd == '' || deliveryPwd==undefined || deliveryPwd=='null'){
				DataSet.showEditPage();
			} else {
				// 清空密码框
				DataSet.deliveryPwdDs.setFieldValue('deliveryPwd','');
				DataSet.showPwdConfirmPage(deliveryPwd);
			}
			
			var collectAmount = DataSet.stockDs.getFieldValue('collectAmount');//到付金额 
			var goodsPayment =  DataSet.stockDs.getFieldValue('goodsPayment');//代收货款 
			
			DataSet.signDs.setFieldValue('realCollectAmount', collectAmount);
			DataSet.signDs.setFieldValue('realGoodsPayment', goodsPayment);
		}
	}
	
	
	 function doFillCell(otd, dataset, fieldName) {
			if(fieldName == "wayBillAction"){
				$(otd).addClass("tbl-cell-event");
			}
     }
		
	 
	// 库存表格定义
	DataSet.stockDs = jslet.data.createDataset('stockDataSet', fldCfg);
	
	// 带有特殊列表格，如编辑图标等
	tblCfg = { type: "DBTable", dataset: "stockDataSet", hasSeqCol: true, onlySpecifiedCol: true, rowHeight:28,onFillCell: doFillCell,
            columns: [
                      { field: "wayBillAction"},
                      { field: "wayBillNo"},
                      { field: "wayBillState" },{ field: "goodsName" },
                      { field: "currStock" }, { field: "senderCustomer" },
                      { field: "senderTel" }, { field: "pickupAddress" }, 
                      { field: "receiverCustomer" }, { field: "receiverTel" },
                      { field: "receiverAddress" }, { field: "senderBranch" },{ field: "receiverDestination" },
                      { field: "receiverBranch" }, { field: "weight" },
                      { field: "volume" }, { field: "goodsArrivalDate" }
                      ]
    };
	
	
	fldCfg = [{ name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    	}
    });
	
	// 客户资料DBAutoComplete数据集
	fldCfg = [{ name: 'customerCode',  type: 'S', length: 60, label: '寄件客户编码', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 60, label: '寄件客户', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '寄件客户', displayWidth: 10},
	         ];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerName',codeField : 'customerCode',nameField : 'customerName'});  
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.customerDs.dataList(data);
    	}
    });
	
	// 客户资料DBAutoComplete数据集
	fldCfg = [{ name: 'customerCode',  type: 'S', length: 60, label: '寄件客户编码', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 60, label: '寄件客户', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '寄件客户', displayWidth: 10},
	         ];
	DataSet.receiverCustomerDs = jslet.data.createDataset('receiverCustomerDs', fldCfg,{keyField  : 'customerName',codeField : 'customerCode',nameField : 'customerName'});  
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.receiverCustomerDs.dataList(data);
    	}
    });
	
	
	
	// 库存查询数据集
	fldCfg = [
	      {name: 'wayBillNos',  type : 'S',length : 10000,label : '运单号',editControl:'DBTextArea'},
	      {name: 'senderBranch',  type : 'S',length : 30,label : '寄件网点', lookup: {dataset: "branchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "filterBranch"}},
	      {name: 'customer',type : 'S',length : 60,label : '寄件客户', lookup: {dataset: "customerDs",returnFieldMap:{senderCustomer: 'customerName'}}},
	      {name: 'senderCustomer',type : 'S',length : 60,label : '寄件客户',editControl:{"type": "DBAutoComplete","lookupField": "customer","onGetFilterField": "filterCustomer"}},
	      {name: 'senderTel',type : 'S',length : 30,label : '寄件客户电话'},
	      {name: 'recCustomer',type : 'S',length : 60,label : '收件客户', lookup: {dataset: "customerDs",returnFieldMap:{receiverCustomer: 'customerName'}}},
	      {name: 'receiverCustomer',type : 'S',length : 60,label : '收件客户',editControl:{"type": "DBAutoComplete","lookupField": "recCustomer","onGetFilterField": "filterCustomer"}},
	      {name: 'receiverTel',type : 'S',length : 60,label : '收件客户电话'},
	      {name: 'wayBillState',type : 'S',length : 60,label : '运单状态',lookup:{dataset:"wayBillStateDs"},editControl:'DBSelect', defaultValue:'10'},
	      {name: 'etd', type: 'D',label:'到货时间', length: 19,displayWidth: 12,valueStyle:jslet.data.FieldValueStyle.BETWEEN, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	];
	DataSet.stockCriteria = jslet.data.createDataset('stockCriteria', fldCfg);
	
	fldCfg = [
	    { name: 'wayBillNo',  type: 'S', length: 200, label: '运单号', displayWidth: 15 ,visible:false},
		{ name: 'goodsName',  type: 'S', length: 200, label: '货物名称', displayWidth: 6 },
		{ name: 'weight', type: 'N', length: 200, label: '重量(kg)', displayWidth: 5 },
		{ name: 'volume', type: 'N', length: 200, label: '体积(M3)', displayWidth: 5 },
		{ name: 'currStock',  type: 'N', length: 50, label: '件数',   displayWidth: 5 ,visible:false},
		{ name: 'quantity',  type: 'N', length: 50, label: '件数',   displayWidth: 5, visible:true},
		{ name: 'packageTypeId', type: 'S', length: 60, label: '包装', displayWidth: 6,lookup:{dataset:"packageTypeDs"} },
		{ name: 'billDetailId', type: 'N', length: 200, label: '货物明细ID', visible:false, displayWidth: 10,readOnly:true },
	];
	DataSet.stockDetailDs = jslet.data.createDataset('stockDetailDataSet', fldCfg);
	  	
	// 验证方式下拉框数据集
	DataSet.confirmModeDs = jslet.data.createEnumDataset('confirmModeDs', {'1':'身份证','2':'密码'});
	
	// 基础资料信息 - 支付方式下拉框数据集，从缓存中取
	fldCfg = [{name : 'payMethodId',  type : 'S',length : 12,label : '支付方式编码'},
	          {name : 'payMethodName',  type : 'S',length : 12,label : '支付方式名称'}];
	DataSet.paymentPaymethodDs = jslet.data.createDataset('paymentPaymethodDs',fldCfg, {keyField: 'payMethodId',codeField: 'payMethodId', nameField: 'payMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_paymethod").done(function(data){
    	if(data){
    		DataSet.paymentPaymethodDs.dataList(data);
    	}
    });
	
	// 显示数据集
	fldCfg = [
	      {name : 'shippingDate',  type : 'D',length : 19,label : '提货日期',displayFormat:'yyyy-MM-dd hh:mm:ss', required: true},
	      {name : 'signedPeople',  type : 'S',length : 30,label : '提货人',required: true},
	      {name : 'confirmMode',  type : 'S',length : 30,label : '验证方式',lookup:{dataset:"confirmModeDs"}},
	      {name : 'idNumber',  type : 'S',length : 18,label : '身份证号'},
	      {name : 'signRemark',type : 'S',length : 200,label : '提货说明'},
	      {name : 'realCollectAmount',type : 'N', scale:2, length : 10,label : '实收金额'},
	      {name : 'getCollectDate',  type : 'D',length : 19,label : '收款日期',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name : 'collectPaymethod',type : 'S',length : 60,label : '支付方式',lookup:{dataset:"paymentPaymethodDs"}},
	      {name : 'collectDifference',type : 'S',length : 200,label : '差异原因'},
	      {name : 'realGoodsPayment',type : 'N', scale:2,length : 10,label : '实收金额'},
	      {name : 'getPaymentDate',type : 'D',length : 19,label : '收款日期',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name : 'paymentPaymethod',type : 'S',length : 60,label : '支付方式',lookup:{dataset:"paymentPaymethodDs"}},
	      {name : 'paymentDifference',type : 'S',length : 60,label : '差异原因'},
	      {name : 'backBillState',type : 'S',length : 60,label : '已收', trueValue:1, falseValue:0 },
	      {name : 'signDate',type : 'D',length : 19,label : '签收日期',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name : 'wayBillNo',type : 'S',length : 60,label : '运单号'},
	];
	DataSet.signDs = jslet.data.createDataset('signDs', fldCfg);
	
	
	fldCfg = [
	  		{ name: 'deliveryPwd', type: 'S', length: 200, label: '提货密码', displayWidth: 10},
  	];
  	DataSet.deliveryPwdDs = jslet.data.createDataset('deliveryPwdDs', fldCfg);
	  	
	module.exports = DataSet;
});