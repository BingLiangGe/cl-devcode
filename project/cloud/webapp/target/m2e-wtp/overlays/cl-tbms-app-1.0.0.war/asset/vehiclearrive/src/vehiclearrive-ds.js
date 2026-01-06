/**
 * Title: 车辆到达确认 
 * Author: henry.liu
 * Date: 2015-01-28
 */
define(function(require,exports,module){
	
	// 引入jslet包
	var jslet = require('jslet-ui'),
	Clui = require("clui"),
	Cache=require("bizcache"),
	// 定义数据集对象
	DataSet = {};
	
	// 数据类型下拉框数据集
	DataSet.dsState = jslet.data.createEnumDataset('status','0:未到达, 1:已到达');
	//下拉框数据集 查询时间选择
	DataSet.dsTime = jslet.data.createEnumDataset('timeTypeDs','1:发车时间, 2:预到时间');
	
	
	//车辆信息
	fldCfg = [
           { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号',visible : true},
           { name: 'branchCode', type: 'S', length: 30, label: '网点编号',visible : false},
      ];
	DataSet.vehiclesDs = jslet.data.createDataset('vehiclesDs',fldCfg, 
			{keyField: 'vehicleNo',codeField: 'vehicleNo', nameField: 'vehicleNo', autoRefreshHostDataset: true});
	//获取缓存
	Cache.queryData("pub_vehicle").done(function(data){
    	if(data){
    		DataSet.vehiclesDs.dataList(data);
    		var branchCode = sessionStorage.getItem('branchCode');
    		DataSet.vehiclesDs.fixedFilter('[branchCode] == "'+branchCode+'"');
			DataSet.vehiclesDs.filtered(true);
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
	
	fldCfg = [
		{name: 'stowageNo', type : 'S',length : 500, displayWidth : 10,label : '配载单号'}, 
        {name: 'vehicle', type: 'S', length: 12, label: '车牌号', lookup: {dataset: 'vehiclesDs', returnFieldMap:{vehicleNo: 'vehicleNo'}}},
		{name: 'vehicleNo',  type : 'S',length : 20, label : '车牌号', displayWidth : 10},
		{name: 'arrivalState', type : 'S',label : '到达状态',displayWidth : 15,length : 20,lookup: {dataset:"status"},defaultValue:'0'},
		{name: 'timeQueryType', type : 'S',label : ' ',displayWidth : 15,defaultValue:'1', length : 20,lookup:{dataset:"timeTypeDs"}, editControl:'DBRadioGroup'},
		{name: 'timeQuery', length: 19, type: 'D', label: ' ',displayFormat:'yyyy-MM-dd hh:mm:ss'},
		{ name: 'arrivalTime', type: 'D', length: 19, label: '到达时间', displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	];
	DataSet.dsDataCriteria = new jslet.data.createDataset('dataCriteria', fldCfg);
	
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '到达确认';
			a.href = 'javascript:void(0);';
            a.onclick=function(){
        		setTimeout(function() {
        			var arrivalState = DataSet.dsVehicleArrive.getFieldValue('arrivalState');
                	if(arrivalState == '0'){
                		DataSet.showConfirmPage();
                	}else {
                		Clui.show('该车已作到达确认，不可重复操作');
                	}
            	}, 1);
            }
	        oDiv.style.textAlign = "center";
	        $(oDiv).addClass("tbl-cell-event");
	        oDiv.appendChild(a);
	        otd.appendChild(oDiv);
		}
    };

	// 定义表的表头属性
	fldCfg = [
	    { name: 'vehicleArrivalId', type: 'N', length: 12, label: '到达确认ID', displayWidth: 12, visible:false},
		{ name: 'stowageNo', type: 'S', length: 12, label: '配载单号', displayWidth: 10, aggraded: true},
		{ name: 'vehicleNo', type: 'S', length: 12, label: '车牌号', displayWidth: 8},
		{ name: 'etd', type: 'D', length: 19, label: '发车时间', displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss' },
		{ name: 'eta', type: 'D', length: 19, label: '预到时间', displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
		{ name: 'arrivalTime', type: 'D', length: 19, label: '到达时间', displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
		{ name: 'arrivalState', type: 'S', length: 10, label: '到达状态',lookup: {dataset:"status"}, displayWidth: 5},
		{ name: 'depatureBranch', type: 'S', length: 12, label: '发车网点', displayWidth: 12,lookup: {dataset:"branchDs"}},
		{ name: 'targetBranch', type: 'S', length: 12, label: '目的网点', displayWidth: 12,lookup: {dataset:"branchDs"}},
		{ name: 'viaBranch', type: 'S', length: 12, label: '途经网点', displayWidth: 12,lookup: {dataset:"branchDs"}}
	];

	// 创建表的数据集
	DataSet.dsVehicleArrive = jslet.data.createDataset('vehicleArrive', fldCfg);
	tblCfg = { type: "DBTable", dataset: "vehicleArrive", onlySpecifiedCol: true, rowHeight:28,
            columns: [
                      {cellRender: commandCellRender,width:100,label:'操作'},
                      { field: "stowageNo" }, { field: "vehicleNo" },{ field: "arrivalState" },{ field: "arrivalTime" },
                      { field: "depatureBranch" },
                      { field: "targetBranch" }, { field: "viaBranch" }, 
                      { field: "etd" }, { field: "eta" }
                   ]
    };
	
	module.exports = DataSet;
});