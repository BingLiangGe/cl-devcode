define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
		Cache = require("bizcommon").bizcache,
		DataSet = {};
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	//当前登录的用户信息
	var branchCode = user.branchCode,
		innerCode = user.innerCode;
	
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
	
	fldCfg =[
         { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
         { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
         { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false},
         { name: 'branchType', type: 'S', displayWidth: 10, length: 30,visible:false}
    ];
  	DataSet.branchOneDs = jslet.data.createDataset('branchOneDs', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	DataSet.stockbranchDs = jslet.data.createDataset('stockbranchDs', fldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});         
  	Cache.queryData("pub_branch").done(function(data){
  		if(data){
  			DataSet.branchOneDs.dataList(data);
  			var innerCode = DataSet.branchOneDs.lookup('branchCode', user.branchCode, 'innerCode');
  			DataSet.branchOneDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
			DataSet.branchOneDs.filtered(true);
			//库存网点
			DataSet.stockbranchDs.dataList(data);   	
       		DataSet.stockbranchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
       		DataSet.stockbranchDs.filtered(true);
       		//默认本网点
       		DataSet.senderBranchCriteria.setFieldValue("branchCode",branchCode);
       		DataSet.receiverBranchCriteria.setFieldValue("branchCode",branchCode);
  		}
  	});
	  	
	
	// 客户资料数据集
	fldCfg = [
	      { name: 'branchCode', type: 'S', displayWidth: 10, length: 30, visible : false},
          { name: 'customerCode',  type: 'S', length: 60, label: '寄件客户编号', displayWidth: 10},
          { name: 'customerName',  type: 'S', length: 60, label: '寄件客户', displayWidth: 10}
	];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerName',codeField : 'customerName',nameField : 'customerName'});  
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.customerDs.dataList(data);
    	}
    });
	
	// 寄货库存-送货方式下拉框数据集
	fldCfg = [
          {name : 'shippingMethodId',  type : 'S',length : 12,label : '送货方式ID'},
          {name : 'shippingMethodName',  type : 'S',length : 12,label : '送货方式名称'}
	];
	DataSet.shippingMethodDs = jslet.data.createDataset('shippingMethodDs',fldCfg, 
					{keyField: 'shippingMethodId',codeField: 'shippingMethodId', nameField: 'shippingMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_shippingmethod").done(function(data){
    	if(data){
    		DataSet.shippingMethodDs.dataList(data);
    	}
    });
	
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
	
	
	// 计费方式
	fldCfg = [
          {name : 'weighingMethodId',  type : 'N',length : 12,label : '计费方式'},
          {name : 'weighingMethodName',  type : 'S',length : 12,label : '计费方式名称'}
    ];
	DataSet.weighingMethodDs = jslet.data.createDataset('weighingMethodDs',fldCfg,{keyField: 'weighingMethodId',codeField: 'weighingMethodName', nameField: 'weighingMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_weighingmethod").done(function(data){
		DataSet.weighingMethodDs.dataList(data);
    });
	
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '详细';
			a.href = 'javascript:void(0);';
            a.onclick=function(){
            	setTimeout(function(){
            		var waybillNo = DataSet.dsSenderBranchStock.getFieldValue('wayBillNo');
            		DataSet.showPage(waybillNo);
            	}, 1);
            }
            oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            otd.appendChild(oDiv);
            oDiv.appendChild(a);
		}
    };
	
	
	// 定义表格列属性
	fldCfg = [
  		{ name: 'wayBillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 10,mergeSame:true, aggraded: true, aggradedBy:'wayBillNo'},
  		{ name: 'goodsName',  type: 'S', length: 200, label: '货物名称', displayWidth: 10 },
  		{ name: 'currStock',  type: 'N', length: 50, label: '件数',   displayWidth: 6, aggraded: true, scale:2},
  		{ name: 'senderCustomer',  type: 'S', length: 60, label: '寄件客户', displayWidth: 10 },
  		{ name: 'senderTel', type: 'S', length: 13, label: '寄件人电话', displayWidth: 10 },
  		{ name: 'pickupAddress', type: 'S', length: 200, label: '寄件地址', displayWidth: 14 },
  		{ name: 'receiverCustomer', type: 'S', length: 60, label: '收件客户', displayWidth: 10 },
  		{ name: 'receiverTel', type: 'S', length: 13, label: '收件人电话', displayWidth: 10 },
  		{ name: 'receiverAddress', type: 'S', length: 200, label: '收件地址', displayWidth: 14 },
  		{ name: 'senderBranch', type: 'S', length: 30, label: '寄件网点', displayWidth: 10, lookup: {dataset: "branchDs"}},
  		{name : 'branchCode',  type : 'S',length : 30,label : '库存网点',displayWidth: 10,lookup: {dataset: "stockbranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
  		{ name: 'receiverDestination', type: 'S', length: 30, label: '目的地', displayWidth: 10,lookup: {dataset: "destinationDs"} },
  		{ name: 'receiverBranch', type: 'S', length: 30, label: '目的网点', displayWidth: 10,lookup: {dataset: "branchDs"} },
  		{ name: 'weight', type: 'N', length: 200, label: '重量(kg)', displayWidth: 6, aggraded: true, scale:2},
  		{ name: 'length', type: 'N', length: 200, label: '长(M)', displayWidth: 6, aggraded: true, scale:2},
  		{ name: 'width', type: 'N', length: 200, label: '宽(M)', displayWidth: 6, aggraded: true, scale:2},
  		{ name: 'height', type: 'N', length: 200, label: '高(M)', displayWidth: 6, aggraded: true, scale:2},
  		{ name: 'volume', type: 'N', length: 200, label: '体积(M3)', displayWidth: 6, aggraded: true, scale:2},
  		{ name: 'calFeeMode', type: 'N', length: 200, label: '计费方式', displayWidth: 6,lookup: {dataset: "weighingMethodDs"}},
  		{ name: 'goodsValue', type: 'N', length: 200, label: '货物价值', displayWidth: 10, aggraded: true, scale:2 },
  		{ name: 'freight', type: 'N', length: 200, label: '运费（元）', displayWidth: 10 , aggraded: true, scale:2},
  		{ name: 'insurance', type: 'N', length: 200, label: '保费（元）', displayWidth: 10 , aggraded: true, scale:2},
  		{ name: 'transferFee', type: 'N', length: 200, label: '中转费（元）', displayWidth: 10 , aggraded: true, scale:2, visible:false},
  		{ name: 'deliveryFee', type: 'N', length: 200, label: '派件费（元）', displayWidth: 10, aggraded: true, scale:2, visible:false},
  		{ name: 'packageType', type: 'S', length: 60, label: '包装', displayWidth: 10 },
  		{ name: 'goodsType', type: 'S', length: 60, label: '货物类型', displayWidth: 10 },
  		{ name: 'goodsArrivalDate', type: 'D', length: 200, label: '到货时间', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
  		{ name: 'shippingMethodId', type: 'N', length: 60, label: '送货方式', displayWidth: 10,lookup: {dataset: "shippingMethodDs"}}
  	];
	
	// 表格定义，寄货、到货共用一个表格属性
	DataSet.dsSenderBranchStock = jslet.data.createDataset('stockSenderBranchDataSet', fldCfg);
	DataSet.dsReceiverBranchStock = jslet.data.createDataset('stockReceiverBranchDataSet', fldCfg);
	
	// 寄货库存-带有特殊列表格，如编辑图标等
	senderBranchStockTblCfg = { type: "DBTable", dataset: "stockSenderBranchDataSet", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28,
            columns: [{ cellRender: commandCellRender,displayWidth:5,width:100,label:'操作', mergeSame:true}]
    };
	
	
	commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '详细';
			a.href = 'javascript:void(0);';
            a.onclick=function(){
            	setTimeout(function(){
            		var waybillNo = DataSet.dsReceiverBranchStock.getFieldValue('wayBillNo');
            		DataSet.showPage(waybillNo);
            	}, 1);
            }
            oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            otd.appendChild(oDiv);
            oDiv.appendChild(a);
		}
    };
	// 到货库存-带有特殊列表格，如编辑图标等
	receiverBranchStockTblCfg = { type: "DBTable", dataset: "stockReceiverBranchDataSet", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28,
            columns: [{ cellRender: commandCellRender,width:100,displayWidth:5,label:'操作', mergeSame:true}]
    };
	
	/***********寄货货库存申明************/
	
	// 寄货库存-查询数据集
	fldCfg = [
	      {name : 'senderBranch',  type : 'S',length : 30,label : '寄件网点',lookup: {dataset: "branchOneDs"}},
	      {name : 'branchCode',  type : 'S',length : 30,label : '库存网点',lookup: {dataset: "stockbranchDs"},required:true, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
	      {name : 'receiverDestination',type : 'S',length : 30,label : '目的地',lookup: {dataset: "destinationDs",returnFieldMap:{receiverBranch:'branchCode'}}},
	      {name : 'receiverBranch',type : 'S',length : 30,label : '目的网点',lookup: {dataset: "branchDs"}},
	      {name : 'senderCustomer',type : 'S',length : 60,label : '寄件客户',lookup: {dataset: "customerDs"}},
	      {name : 'shippingMethodId',type : 'N',length : 11,label : '送货方式',lookup: {dataset: "shippingMethodDs"}},
	      {name : 'etd', type: 'D', length: 20, label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'S'},
	];
	
	DataSet.senderBranchCriteria = jslet.data.createDataset('senderBranchCriteria', fldCfg);
	
	
	/***********到货库存申明************/
	
	
	// 到货库存查询数据集
	fldCfg = [
	      {name : 'senderBranch',  type : 'S',length : 30,label : '寄件网点',lookup: {dataset: "branchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
	      {name : 'branchCode',  type : 'S',length : 30,label : '库存网点', required:true, lookup: {dataset: "stockbranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
	      {name : 'senderCustomer',type : 'S',length : 30,label : '寄件客户',lookup: {dataset: "customerDs"},editControl:'DBAutoComplete'},
	      {name : 'etd', type: 'D', length: 20, label: '到货时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	      {name : 'shippingMethodId',type : 'N',length :11, label : '送货方式',lookup: {dataset: "shippingMethodDs"},editControl:'DBSelect'},
	      {name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'R'},
	];
	
	DataSet.receiverBranchCriteria = jslet.data.createDataset('receiverBranchCriteria', fldCfg);
	
	module.exports = DataSet;
});