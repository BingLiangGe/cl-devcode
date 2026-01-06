/**
 * Title: 车辆位置信息录入
 * Author: wolf.lang
 * Autor: abin.ge     title:将跟踪方式由人工改为电话或短信
 * Date: 2015-03-03
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	
	// 定义数据集对象
	var DataSet = {};
	
	// 定义跟踪方式数据集(下拉框)
	/*fldCfg = [{name : 'trackTypeId',type : 'N',length : 11,label : '追踪方式ID' ,displayWidth: 10}, 
	          {name : 'trackTypeName',type : 'S',length : 10,label : '追踪方式名称',displayWidth: 10} 
		   	];

   	DataSet.dsTrackType = jslet.data.createDataset('dsTrackType', fldCfg, {
   		keyField : 'trackTypeId',
   		codeField : 'trackTypeName',
   		nameField : 'trackTypeName'
   	});*/
   	
	//jslet.data.createEnumDataset('trackType','1:GPS,2:人工'); 1-GPS ；2-电话；3-短信
	//jslet.data.createEnumDataset('trackType','1:GPS,2:电话,3:短信')
	 jslet.data.createEnumDataset('trackType','1:电话,2:短信');
	// 定义行车状态数据集(下拉框)
	/*fldCfg = [{name : 'driveStatusId',type : 'N',length : 11,label : '行车状态ID' ,displayWidth: 10}, 
	          {name : 'driveStatusName',type : 'S',length : 10,label : '行车状态名称',displayWidth: 10} 
		   	];

   	DataSet.dsTrackType = jslet.data.createDataset('dsDriveStatus', fldCfg, {
   		keyField : 'driveStatusId',
   		codeField : 'driveStatusName',
   		nameField : 'driveStatusName'
   	});*/
	
	jslet.data.createEnumDataset('driveStatus','1:正常,0:异常');
	
   	// 定义车辆状态数据集(下拉框)
	/*fldCfg = [{name : 'vehicleStatusId',type : 'N',length : 11,label : '车辆状态ID' ,displayWidth: 10}, 
	          {name : 'vehicleStatusName',type : 'S',length : 10,label : '车辆状态名称',displayWidth: 10} 
		   	];

   	DataSet.dsTrackType = jslet.data.createDataset('dsVehicleStatus', fldCfg, {
   		keyField : 'vehicleStatusId',
   		codeField : 'vehicleStatusName',
   		nameField : 'vehicleStatusName'
   	});*/
   	
	jslet.data.createEnumDataset('vehicleStatus','1:正常,0:异常');
	
	//定义表头属性
	fldCfg = [
	     { name: 'tracker',type : 'S',length : 10,displayWidth : 10,label : '跟踪人',defaultValue:sessionStorage.getItem("userName"), readOnly:true, required: true},
	     { name: 'trackmode',type : 'S',length : 10,displayWidth : 10,label : '跟踪方式',lookup: {dataset:"trackType"},defaultValue:"2"}, //跟踪方式:1为电话,2为短信,默认为短信
	     { name: 'vehicleno', type : 'S',length : 10, label : '车牌号', displayWidth : 10, required: true},
	     { name: 'tracktime', type: 'D', label: '跟踪时间',displayFormat:'yyyy-MM-dd hh:mm:ss', defaultValue: new Date(),required: true},
	     { name: 'drivingstate', type: 'S', length: 15, label: '行车状态', displayWidth: 15,lookup: {dataset:"driveStatus"},defaultValue:"1",required: true},
	     { name: 'vehiclestate', type: 'S', length: 15, label: '车辆状态', displayWidth: 15,lookup: {dataset:"vehicleStatus"},defaultValue:"1",required: true},
	     { name: 'location', type: 'S', length: 50, label: '当前位置', displayWidth: 10,required: true},
	     { name: 'remark', type: 'S', length: 50, label: '备注', displayWidth: 10}
	];
	// 创建表的数据集
	DataSet.dsVehiclePosition = jslet.data.createDataset('dsVehiclePosition', fldCfg);
	
	module.exports = DataSet;
});