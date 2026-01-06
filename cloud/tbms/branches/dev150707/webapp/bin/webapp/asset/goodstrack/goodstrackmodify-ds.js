/**
 * Title: 货物跟踪修改
 * Author: wolf.lang
 * Date: 2015-03-03
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	// 定义数据集对象
	var DataSet = {},
	//引入clui
	Clui = require("clui"),
	//引入缓存
	Cache=require("bizcommon").bizcache,
   	
    //车牌编号自动DBAutoComplete数据集
	fldCfg = [
		{ name: 'vehicleId', type: 'N', length: 10, label: '车辆ID',visible : false},
		{ name: 'vehicleNo', type: 'S', length: 10, label: '车牌号'},
		{ name: 'tenantId', type: 'N', length: 12, label: '租户ID',visible : false},
		{ name: 'branchCode', type: 'S', length: 12, label: '区域编号',visible : false},
		{ name: 'vehicleTypeId', type: 'N', length: 12, label: '车辆类型',visible : false}
	];
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	DataSet.dsVehicleNo = jslet.data.createDataset('dsVehicleNo', fldCfg, {keyField:'vehicleNo', codeField: 'vehicleNo', nameField: 'vehicleNo', autoRefreshHostDataset: true}); 

	Cache.queryData("pub_vehicle").done(function(data){
    	if(data){
    		DataSet.dsVehicleNo.dataList(data);
    	}
	});
	
	fldCfg = [
	    {name : 'vehicleNo', type : 'S',length : 10, label :'车牌号', required: true, displayWidth : 10, lookup: {dataset:"dsVehicleNo"}, editControl:'DBAutoComplete'},
	    {name : 'trackTime',type : 'D',label : '跟踪时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 40,length : 20, valueStyle: 1}
   	];
	DataSet.dsCriteria = new jslet.data.createDataset('dsCriteria', fldCfg);
	
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '修改';
			a.href = 'javascript:void(0);';
	        a.onclick=function(){
	        	 DataSet.showEditDialog();
	        }
	        oDiv.style.textAlign = "center";
	        $(oDiv).addClass("tbl-cell-event");
	        oDiv.appendChild(a);
	        otd.appendChild(oDiv);
		}
	};
	
	// 定义跟踪方式数据集(下拉框)
	jslet.data.createEnumDataset('trackType','1:GPS,2:人工');
	
	// 定义行车状态数据集(下拉框)
	jslet.data.createEnumDataset('driveStatus','1:正常,0:异常');
	
   	// 定义车辆状态数据集(下拉框)
	jslet.data.createEnumDataset('vehicleStatus','1:正常,0:异常');
	
  //定义表头属性
	fldCfg = [
	     { name: 'goodstrackingid', type: 'N', length: 11, label: '主键id', visible:false},     
         { name: 'vehicleno', type: 'S', length: 12, label: '车牌号', displayWidth: 7,required: true},
	     { name : 'tracktime', type: 'D', label: '跟踪时间',displayFormat:'yyyy-MM-dd hh:mm:ss', defaultValue: new Date(),required: true},
	     { name: 'trackmode ',type : 'S',length : 10,displayWidth : 5,label : '跟踪方式',lookup: {dataset:"trackType"},readOnly:true, defaultValue:"2",required: true},
	     { name: 'tracker',type : 'S',length : 10,displayWidth : 5,label : '跟踪人',defaultValue: user.userName, readOnly:true, required: true},	    
	     { name: 'drivingstate', type: 'S', length: 2, label: '行车状态', displayWidth: 5,lookup: {dataset:"driveStatus"},defaultValue:"1",required: true},
	     { name: 'vehiclestate', type: 'S', length: 2, label: '车辆状态', displayWidth: 5,lookup: {dataset:"vehicleStatus"},defaultValue:"1",required: true},
	     { name: 'location', type: 'S', length: 50, label: '当前位置', displayWidth: 10,required: true},
	     { name: 'remark', type: 'S', length: 50, label: '备注', displayWidth: 10}
	];
	
	// 创建表的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', fldCfg);
	
	tableCfg = { type: "DBTable", dataset: "dsTable", onlySpecifiedCol: true, rowHeight:28,
            columns: [{cellRender: commandCellRender,width:40,label:"操作"},{ field: "goodstrackingid" }, { field: "vehicleno" }, { field: "tracktime" }, { field: "trackmode" }, { field: "tracker" }, 
                      { field: "drivingstate" }, { field: "vehiclestate" }, { field: "location" }, { field: "remark" }]
    };
	module.exports = DataSet;
});