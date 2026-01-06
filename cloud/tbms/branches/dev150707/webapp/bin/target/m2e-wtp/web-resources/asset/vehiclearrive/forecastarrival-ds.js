/**
 * Title: 车辆到达预报查询
 * Author: wolf.lang
 * Date: 2015-03-10
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
		Cache=require("bizcommon").bizcache;
	
	// 定义数据集对象
	var DataSet = {};
	
	// 网点下拉框数据集
	var branchFldCfg =[{ name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
	                   { name: 'branchName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsBranch = jslet.data.createDataset('pub_branch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.dsBranch.dataList(data);
    	}
    });
	
	// 基础资料信息 - 车牌号，从缓存中取
	var fldCfg = [{ name: 'vehicleNo', type: 'S', length: 10, label: '车牌号'},{ name: 'branchCode', type: 'S', length: 30, label: '网点编号',visible : false},];
	DataSet.vehiclesDs = jslet.data.createDataset('vehiclesDs',fldCfg,{keyField: 'vehicleNo',codeField: 'vehicleNo', nameField: 'vehicleNo', autoRefreshHostDataset: true});
	Cache.queryData("pub_vehicle").done(function(data){
    	if(data){
    		DataSet.vehiclesDs.dataList(data);
    	}
    });
	
	//查询数据集
	fldCfg = [
	   {name: 'stowageNo',type: 'S', length: 300, label: '配载单号',editControl:'DBTextArea'},
	   {name: 'vehicle', type: 'S', length: 10, label: '车牌号', lookup: {dataset: 'vehiclesDs', returnFieldMap:{vehicleNo: 'vehicleNo'}}},
	   {name: 'vehicleNo',  type : 'S',length : 10, label : '车牌号', displayWidth : 10, editControl:{"type": "DBAutoComplete","lookupField": "vehicle"}},
	   {name: 'depatureBranch', type: 'S', lookup: {dataset:"pub_branch"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}, label: '发车网点'},
	   {name: 'etd',type : 'D',label : '发车时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 40,length : 20, valueStyle: 1}
   	];
	DataSet.dsCriteria = new jslet.data.createDataset('dsCriteria', fldCfg);
	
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
			a.innerHTML = '明细';
			a.href = 'javascript:void(0);';
	        a.onclick=function(){
	        	 window.setTimeout( DataSet.showEditDialog, 1);
	        }
	        oDiv.style.textAlign = "center";
	        $(oDiv).addClass("tbl-cell-event");
	        oDiv.appendChild(a);
	        otd.appendChild(oDiv);
		}
	};
	
  //定义表头属性(主表格)
	fldCfg = [
	     { name: 'stowageNo', type: 'S', length: 30, label: '配载单号', displayWidth: 10, aggraded:true},     
	     { name : 'vehicleSupplier', type: 'S', length: 60, label: '车辆供应商', displayWidth: 12},
	     { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号', displayWidth: 7},
	     { name: 'contactor', type: 'S', length: 30, label: '联系人', displayWidth: 5},
	     { name: 'tel', type: 'S', length: 13, label: '联系电话', displayWidth: 9},
	     { name : 'etd', type: 'D', label: '发车时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	     { name: 'depatureBranch', type: 'S', length: 30, label: '发车网点', displayWidth: 7, lookup: {dataset:"pub_branch"}},
	     { name: 'targetBranch', type: 'S', length: 30, label: '车辆目的网点', displayWidth: 7, lookup: {dataset:"pub_branch"}},
	     { name: 'viaBranch', type: 'S', length: 200, label: '途经网点', displayWidth: 12, lookup: {dataset:"pub_branch"}, valueStyle: 2},
	     { name: 'needPay', type: 'N', length: 12, label: '应付金额', displayWidth: 8, aggraded:true, scale:2},
	     { name : 'eta', type: 'D', label: '预到时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	     { name: 'driver', type: 'S', length: 30, label: '司机', displayWidth: 5},
	     { name: 'drivingLicense', type: 'S', length: 30, label: '驾照号', displayWidth: 12},
	     { name: 'vehicleLicense', type: 'S', length: 30, label: '行驶证号', displayWidth: 12}
	];
	// 创建表的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', fldCfg);
	
	// 包装类型下拉框数据集
	var packageTypeFldCfg =[
        { name: 'packageTypeCode', type: 'S', displayWidth: 10, length: 14},
        { name: 'packageTypeId', type: 'N', displayWidth: 10, length: 11},
        { name: 'packageTypeName', type: 'S', displayWidth: 10, length: 60}
    ];
	DataSet.dsPackageType = jslet.data.createDataset('pub_packagetype', packageTypeFldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeId', nameField: 'packageTypeName', autoRefreshHostDataset:true});
	Cache.queryData("pub_packagetype").done(function(data){
    	if(data){
    		DataSet.dsPackageType.dataList(data);
    	}
    });
	
	// 货物类型下拉框数据集
	var goodsTypeFldCfg =[
      { name: 'goodsTypeId', type: 'N', displayWidth: 10, length: 14},
      { name: 'goodsTypeCode', type: 'S', displayWidth: 10, length: 11},
      { name: 'goodsTypeName', type: 'S', displayWidth: 10, length: 60}
    ];
	DataSet.dsGoodsType = jslet.data.createDataset('pub_goodstype', goodsTypeFldCfg, {keyField: 'goodsTypeId', codeField: 'goodsTypeId', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
	Cache.queryData("pub_goodstype").done(function(data){
    	if(data){
    		DataSet.dsGoodsType.dataList(data);
    	}
    });
	
	//定义表头属性(弹出框)
	fldCfg = [{ name: 'waybillNo', type: 'S', length: 30, label: '运单号', displayWidth: 10, aggraded:true, mergeSame:true, aggradedBy:'waybillNo'},
	          { name: 'goodsName', type: 'S', length: 200, label: '货物名称', displayWidth: 8},
	          { name: 'quantity', type: 'N', length: 11, label: '件数', displayWidth: 4, aggraded:true},
	          { name: 'weight', type: 'N', length: 12, label: '重量（kg）', displayWidth: 7, aggraded:true, scale:2},
	          { name: 'length', type: 'N', length: 12, label: '长(M)', displayWidth: 5, aggraded:true, scale:2},
	          { name: 'width', type: 'N', length: 12, label: '宽(M)', displayWidth: 5, aggraded:true, scale:2},
	          { name: 'height', type: 'N', length: 12, label: '高(M)', displayWidth: 5, aggraded:true, scale:2},
	          { name: 'volume', type: 'N', length: 12, label: '体积(M3)', displayWidth: 5, aggraded:true, scale:2},
	          { name: 'calFeeMode', type: 'N', length: 11, label: '计费方式', displayWidth: 5,lookup: {dataset: "weighingMethodDs"}},
	          { name: 'goodsValue', type: 'N', length: 12, label: '货物价值', displayWidth: 5, aggraded:true, scale:2},
	          { name: 'freight', type: 'N', length: 12, label: '运费（元）', displayWidth: 6, aggraded:true, scale:2},
	          { name: 'insurance', type: 'N', length: 12, label: '保费（元）', displayWidth: 6, aggraded:true, scale:2},
	          { name: 'transferFee', type: 'N', length: 12, label: '中转费（元）', displayWidth: 7, aggraded:true, scale:2},
	          { name: 'deliveryFee', type: 'N', length: 12, label: '派件费（元）', displayWidth: 7, aggraded:true, scale:2},
	          { name: 'packageTypeId', type: 'S', length: 60, label: '包装类型', displayWidth: 5, lookup: {dataset:"pub_packagetype"}},
	          { name: 'goodsTypeId', type: 'S', length: 60, label: '货物类型', displayWidth: 5, lookup: {dataset:"pub_goodstype"}}];
	// 创建表的数据集
	DataSet.dsDialog = jslet.data.createDataset('dsDialog', fldCfg);
	
	tableCfg = { type: "DBTable", dataset: "dsTable", onlySpecifiedCol: true, rowHeight:28,
            columns: [{cellRender: commandCellRender,width:40,label:"操作"}, { field: "stowageNo" }, { field: "vehicleSupplier" },{field:"vehicleNo"},
                      { field: "contactor" }, { field: "tel" }, { field: "etd" }, { field: "depatureBranch" }, { field: "targetBranch" }, 
                      { field: "viaBranch" }, {field: "needPay"}, { field: "eta" }, { field: "driver" }, { field: "drivingLicense" },{field:"vehicleLicense"}]
    };
	
	module.exports = DataSet;
});