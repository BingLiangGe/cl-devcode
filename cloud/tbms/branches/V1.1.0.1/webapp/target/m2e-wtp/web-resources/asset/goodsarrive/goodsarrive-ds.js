/**
 * Title: 到货确认 
 * Author: henry.liu
 * Date: 2015-02-02
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	// 定义数据集对象
	DataSet = {},
	Cache=require("bizcommon").bizcache;
	
	// 数据类型下拉框数据集
	DataSet.dsConfirmState = jslet.data.createEnumDataset('confirmStatus','0:未确认, 1:已确认');
	//下拉框数据集 查询时间选择
	DataSet.dsTime = jslet.data.createEnumDataset('time','1:发车时间, 2:到达时间');
	
	
	//车辆信息,由车牌号带出车辆供应商
	var fldCfg = [
           { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号',visible : true},
           { name: 'branchCode', type: 'S', length: 30, label: '网点编号',visible : false},
      ];
	DataSet.vehiclesDs = jslet.data.createDataset('vehiclesDs',fldCfg, {keyField: 'vehicleNo',codeField: 'vehicleNo', nameField: 'vehicleNo', autoRefreshHostDataset: true});
	Cache.queryData("pub_vehicle").done(function(data){
    	if(data){
    		DataSet.vehiclesDs.dataList(data);
    	}
    });
	
	
	// 寄件网点DBAutoComplete数据集
	fldCfg = [{ name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName'});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    	}
    });
	
	
	// 货物类型
	fldCfg = [
          {name : 'goodsTypeId',  type : 'N',length : 12,label : '货物类型'},
          {name : 'goodsTypeName',  type : 'S',length : 12,label : '货物类型名称'}
    ];
	DataSet.goodsTypeDs = jslet.data.createDataset('goodsTypeDs',fldCfg,{keyField: 'goodsTypeId',codeField: 'goodsTypeName', nameField: 'goodsTypeName', autoRefreshHostDataset: true});
	Cache.queryData("pub_goodstype").done(function(data){
		DataSet.goodsTypeDs.dataList(data);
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
	
	fldCfg = [
	          {name: 'stowageNo', type : 'S',length : 500, displayWidth : 10,label : '配载单号'}, 
	          {name: 'vehicle', type: 'S', length: 10, label: '车牌号', lookup: {dataset: 'vehiclesDs', returnFieldMap:{vehicleNo: 'vehicleNo'}}},
	  		  {name: 'vehicleNo',  type : 'S',length : 10, label : '车牌号', displayWidth : 10},
              {name: 'truckNo', type: 'S', length: 60, displayWidth: 10, label: '车辆编号'},
	          {name: 'confirmState', type : 'S',label : '确认状态', displayWidth : 15, length : 10, lookup: {dataset:"confirmStatus"},defaultValue:'0'},
	          {name: 'timeQueryType', type : 'S',label : ' ',displayWidth : 15,length : 20,defaultValue:'1', lookup:{dataset:"time"}, editControl:'DBRadioGroup'},
	          {name: 'timeQuery', type: 'D', length: 19, label: ' ',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	          {name: 'wayBillNoQuery', type : 'S',length : 30, displayWidth : 10,label : '运单定位'},
	          {name: '车辆编号', type : 'S', lenght: 30, displayWidth: 10, label: '车辆编号'},
	          {name: 'defaultDestBranch', type: 'B', length: 200, label: '目的网点为本网点', displayWidth: 5,trueValue:1, falseValue:0,defaultValue:1},
	   	];
	DataSet.dsDataCriteria = new jslet.data.createDataset('dataCriteria', fldCfg);
	
	// 创建列的数据集
	DataSet.dsFieldCfg = jslet.data.createDataset('fieldCfg', fldCfg, {keyField: 'fieldCode', codeField: 'fieldCode', nameField: 'fieldName'});

	//定义到货明细确认表头属性
	fldCfg = [
         { name: 'goodsArrivalId', type: 'S', length: 30, label: '主键ID', displayWidth: 12, readOnly:true, visible:false},
         { name: 'stowageNo', type: 'S', length: 30, label: '配载单号', displayWidth: 12, readOnly:true, mergeSame:true},
	     { name: 'wayBillNo', type: 'S', length: 30, label: '运单号', displayWidth: 12, readOnly:true,aggraded: true, aggradedBy:'wayBillNo'},
	     { name: 'state', type: 'N', length: 8, label: '运单状态', displayWidth: 8, visible:false},
	     
	     { name: 'billDetailId', type: 'N', length: 8, label: '货物明细ID', displayWidth: 8, visible:false},
	     
	     { name: 'goodsName', type: 'S', length: 12, label: '货物名称', displayWidth: 12, readOnly:true},
	     { name: 'totalQuantity', type: 'N', length: 8, label: '配载件数', displayWidth: 8, readOnly:true ,aggraded: true},
	     { name: 'quantity', type: 'N', length: 8, label: '运单件数', displayWidth: 8, visible:false},
	     
	     { name: 'arrivalCount', type: 'N', length: 8, label: '已到件数', displayWidth: 8 ,aggraded: true,required:true},
	     
	     { name: 'weight', type: 'N', length: 8, label: '重量', displayWidth: 8, readOnly:true ,aggraded: true, scale:2},
	     
	     { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号', displayWidth: 12, readOnly:true},
	     
	     {name: 'truckNo', type: 'S', length: 60, displayWidth: 10, label: '车辆编号', readOnly:true},
	     
	     { name: 'confirmState', type: 'S', length: 10, label: '确认状态',lookup: {dataset:"confirmStatus"}, displayWidth: 10, readOnly:true},
	     { name: 'depatureBranch', type: 'S', length: 12, label: '发车网点', displayWidth: 12, readOnly:true,lookup: {dataset:"branchDs"}},
	     { name: 'senderCustomer', type: 'S', length: 12, label: '寄件客户', displayWidth: 12, readOnly:true},
	     { name: 'pickupAddress', type: 'S', length: 12, label: '寄件地址', displayWidth: 12, readOnly:true},
	     { name: 'receiverCustomer', type: 'S', length: 12, label: '收件客户', displayWidth: 12, readOnly:true},
	     { name: 'receiverAddress', type: 'S', length: 12, label: '收件地址', displayWidth: 12, readOnly:true},
		 { name: 'targetBranch', type: 'S', length: 12, label: '车辆目的网点', displayWidth: 12, readOnly:true,lookup: {dataset:"branchDs"}},
		 { name: 'viaBranch', type: 'S', length: 12, label: '途经网点', displayWidth: 12, readOnly:true,lookup: {dataset:"branchDs"}},
		 { name: 'etd', type: 'D', length: 19, label: '发车时间', displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss' , readOnly:true},
		 { name: 'arrivalTime', type: 'D', length: 19, label: '车辆到达时间', displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss', readOnly:true},
	     { name: 'length', type: 'N', length: 8, label: '长', displayWidth: 5, readOnly:true ,aggraded: true, scale:2},
	     { name: 'width', type: 'N', length: 8, label: '宽', displayWidth: 5, readOnly:true ,aggraded: true, scale:2},
	     { name: 'height', type: 'N', length: 8, label: '高', displayWidth: 5, readOnly:true ,aggraded: true, scale:2},
	     { name: 'volume', type: 'N', length: 8, label: '体积', displayWidth: 5, readOnly:true ,aggraded: true, scale:2},
	     { name: 'packageTypeId', type: 'N', length: 60, label: '包装', displayWidth: 8 ,readOnly:true , lookup: {dataset:"packageTypeDs"}},
		 { name: 'goodsTypeId', type: 'N', length: 60, label: '货物类型', displayWidth: 10,readOnly:true, lookup: {dataset:"goodsTypeDs"}},
	     { name: 'operator', type: 'S', length: 8, label: '操作人', displayWidth: 8, readOnly:true},
	     { name: 'confirmTime', type: 'D', length: 19, label: '确认时间', displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss', readOnly:true},
	     { name: 'isAdditional', type: 'N', length: 8, label: '是否追加', displayWidth: 8, visible:false},
	];

	// 创建表的数据集
	DataSet.dsGoodsArriveDetail = jslet.data.createDataset('goodsArriveDetail', fldCfg);
	
	goodsArriveDetailTblCfg = { type: "DBTable", dataset: "goodsArriveDetail",readOnly:false, hasSeqCol: true,hasSelectCol:true, onlySpecifiedCol: false, rowHeight:28,
            columns: []
    };
	
	fldCfg = [
		 // 运单货物明细
		{ name: 'billDetailId', type: 'N', length: 8, label: '货物明细ID', displayWidth: 8, visible:false},
		{ name: 'goodsName',  type: 'S', length: 200, label: '货物名称', displayWidth: 8 ,readOnly:true},
		{ name: 'weight', type: 'N', length: 200, label: '重量(kg)', displayWidth: 5, aggraded: true,readOnly:true},
		{ name: 'length', type: 'N', length: 200, label: '长(M)', displayWidth: 5, aggraded: true,readOnly:true},
		{ name: 'width', type: 'N', length: 200, label: '宽(M)', displayWidth: 5, aggraded: true,readOnly:true},
		{ name: 'height', type: 'N', length: 200, label: '高(M)', displayWidth: 5, aggraded: true,readOnly:true},
		{ name: 'volume', type: 'N', length: 200, label: '体积(M3)', displayWidth: 5, aggraded: true,readOnly:true},
		{ name: 'quantity', type: 'N', length: 200, label: '件数', displayWidth: 5, aggraded: true,readOnly:true},
		{ name: 'arrivalCount', type: 'N', length: 8, label: '已到件数', displayWidth: 8,required: true},
		{ name: 'calFeeMode', type: 'N', length: 200, label: '计费方式', displayWidth: 10, aggraded: true ,readOnly:true},
		{ name: 'goodsValue', type: 'N', length: 200, label: '货物价值', displayWidth: 10, aggraded: true ,readOnly:true},
		{ name: 'packageTypeId', type: 'N', length: 60, label: '包装', displayWidth: 8 ,readOnly:true , lookup: {dataset:"packageTypeDs"}},
		{ name: 'goodsTypeId', type: 'N', length: 60, label: '货物类型', displayWidth: 10,readOnly:true, lookup: {dataset:"goodsTypeDs"}},
		{ name: 'waybillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 10,readOnly:true,visible:false}
	];
	  	
  	DataSet.wayBillDetailDs = jslet.data.createDataset('wayBillDetailDs', fldCfg);
	
	  	
	// 追加-运单信息
	fldCfg = [
	    //运单主信息
        { name: 'createTime', type: 'D', length: 19, label: '寄件日期', displayWidth:12, displayFormat:'yyyy-MM-dd hh:mm:ss',readOnly:true},
        { name: 'senderBranch', type: 'S', length: 30, label: '发货网点', displayWidth: 10,readOnly:true,lookup: {dataset:"branchDs"} },
  		{ name: 'waybillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 10,readOnly:true},
  		{ name: 'txtWaybillNo',  type: 'S', length: 30, label: '运单编号', displayWidth: 10,required:true},
  		{ name: 'senderCustomer',  type: 'S', length: 60, label: '寄件客户', displayWidth: 10 ,readOnly:true},
  		{ name: 'stowageNo', type: 'S', length: 30, label: '配载单号', displayWidth: 12, readOnly:false,required: true},
  		{ name: 'senderTel', type: 'S', length: 13, label: '寄件客户电话', displayWidth: 10,readOnly:true },
  		{ name: 'pickupAddress', type: 'S', length: 200, label: '寄件地址', displayWidth: 10,readOnly:true },
  		{ name: 'receiverCustomer', type: 'S', length: 60, label: '收件客户', displayWidth: 10,readOnly:true },
  		{ name: 'receiverTel', type: 'S', length: 13, label: '收件客户电话', displayWidth: 10 ,readOnly:true},
  		{ name: 'receiverAddress', type: 'S', length: 200, label: '收件地址', displayWidth: 10,readOnly:true },
  		{ name: 'collectAmount', type: 'S', length: 60, label: '到付', displayWidth: 5 ,readOnly:true},
  		{ name: 'backPaidAmount', type: 'S', length: 60, label: '代收', displayWidth: 5 ,readOnly:true},
  		{ name: 'backBillNo', type: 'S', length: 60, label: '回单号', displayWidth: 8 ,readOnly:true},
  		{ name: 'backBillRemark', type: 'S', length: 60, label: '回单备注', displayWidth: 10 ,readOnly:true},
  		{ name: 'state', type: 'N', length: 8, label: '运单状态', displayWidth: 8, visible:false},
  		{ name: 'waybillGoods', type: 'V', label: '货物信息列表', subDataset:DataSet.wayBillDetailDs,readOnly:true}
  	];
	
	DataSet.wayBillDs = jslet.data.createDataset('wayBillDs', fldCfg);
	
	wayBillTblCfg = { type: "DBTable", dataset: "wayBillDetailDs",readOnly:false, hasSeqCol: false, onlySpecifiedCol: false, rowHeight:28,
            columns: []
    };
	
	module.exports = DataSet;
});