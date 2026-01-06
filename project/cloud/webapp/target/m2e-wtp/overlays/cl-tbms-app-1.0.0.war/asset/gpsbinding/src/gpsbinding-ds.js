/**
 * Title: GPS绑定设置
 * Author: henry.liu
 * Date: 2015-02-09
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache=require("bizcache");
	
	// 定义数据集对象
	var DataSet = {};
	
	//查询数据集
	fldCfg = [
	    {name : 'vehicleNo', type : 'S',length : 10, label : '车牌号', displayWidth : 7}
   	];
	DataSet.dsCriteria = new jslet.data.createDataset('criteria', fldCfg);
	
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var modify = document.createElement("a");
			modify.innerHTML = '修改';
			modify.href = 'javascript:void(0);';
			modify.onclick=function(){
	        	 DataSet.showEditDialog();
	        }
	        var del = document.createElement("a");
	        del.innerHTML = '删除';
	        del.href = 'javascript:void(0);';
	        del.onclick=function(){
	        	window.setTimeout(function(){DataSet.deleteRecord(),1});
	        }
	        
            var empty = document.createElement("span");
            empty.innerHTML = ' ';
            
	        oDiv.appendChild(del);
	        oDiv.style.textAlign = "center";
	        $(oDiv).addClass("tbl-cell-event");
	        oDiv.appendChild(modify);
	        oDiv.appendChild(empty);
	        oDiv.appendChild(del);
	        otd.appendChild(oDiv);
		}
	};
	
	fldCfg = [{name : 'vehicleTypeId',type : 'N',length : 11,label : '车辆类型ID' ,displayWidth: 10}, 
	          {name : 'vehicleTypeName',type : 'S',length : 60,label : '车辆类型名称',displayWidth: 10} 
		   	];

   	DataSet.dsVehicletype = jslet.data.createDataset('dsVehicletype', fldCfg, {
   		keyField : 'vehicleTypeId',
   		codeField : 'vehicleTypeName',
   		nameField : 'vehicleTypeName'
   	});
	Cache.queryData("pub_vehicletype").done(function(data){
    	if(data){
    		DataSet.dsVehicletype.dataList(data);
    	}
    });
	//定义表头属性
	fldCfg = [
	     { name: 'gpsBindingId',type : 'N', label : 'gps绑定ID',visible : false},
	      {name: 'tenantId',type : 'N', label : '租户ID',visible : false},
	     { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号', displayWidth: 7,required: true},
	     { name: 'vehicleTypeId', type: 'S', length: 60, label: '车辆类型', displayWidth: 10,lookup: {dataset:"dsVehicletype"},required: true},
	     { name: 'contactor', type: 'S', length: 4, label: '联系人', displayWidth: 5,required: true},
	     { name: 'tel', type: 'S', length: 11, label: '联系电话', displayWidth: 8,required: true},
	     { name: 'gpsNo', type: 'S', length: 15, label: 'GPS编号', displayWidth: 9,required: true},
	     { name: 'gpsInterface', type: 'S', length: 35, label: '接口地址', displayWidth: 18}
	];
	// 创建表的数据集
	DataSet.dsGps = jslet.data.createDataset('dsGps', fldCfg);
	
	gpsTblCfg = { type: "DBTable", dataset: "dsGps", onlySpecifiedCol: true, rowHeight:28,
            columns: [{ field: "vehicleNo" }, { field: "vehicleTypeId" }, { field: "contactor" }, { field: "tel" }, { field: "gpsNo" }, { field: "gpsInterface" },{cellRender: commandCellRender,width:80,label:"操作"}]
    };
	
	module.exports = DataSet;
});