/**
 * Title: GPS绑定设置
 * Author: henry.liu
 * Date: 2015-02-09
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache=require("common").bizcache;
	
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
	
	fldCfg = [{name : 'branchCode',type : 'S',length : 11,label : '区域编号' ,displayWidth: 10,visible : false},
	          {name : 'vehicleTypeId',type : 'N',length : 11,label : '车辆类型ID' ,displayWidth: 10, visible : false},
	          {name : 'vehicleTypeCode',type : 'S',length : 11,label : '车辆类型编号' ,displayWidth: 10}, 	          
	          {name : 'vehicleTypeName',type : 'S',length : 60,label : '车辆类型名称',displayWidth: 10} 
		   	];

   	DataSet.dsVehicletype = jslet.data.createDataset('dsVehicletype', fldCfg, {
   		keyField : 'vehicleTypeId',
   		codeField : 'vehicleTypecCode',
   		nameField : 'vehicleTypeName',
   		autoRefreshHostDataset: true
   	});
  //过滤车辆类型为本财务中心下的类型
	Cache.queryData("pub_vehicletype").done(function(data){
    	if(data){
    		DataSet.dsVehicletype.dataList(data);
    		DataSet.dsVehicletype.fixedFilter('[branchCode]=="' + sessionStorage.settlementCenter + '"');
    		DataSet.dsVehicletype.filtered(true);
    	}
    });
	
	/*----------车辆信息start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[
	           { name: 'vehicleId', type: 'N', length: 10, label: '车辆ID',visible : false},
	           { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号'},
	           { name: 'tenantId', type: 'N', length: 12, label: '租户ID',visible : false},
	           { name: 'branchCode', type: 'S', length: 12, label: '区域编号',visible : false},
	           { name: 'vehicleTypeId', type: 'N', length: 12, label: '车辆类型',visible : false}];
	
	DataSet.dsVehicles = jslet.data.createDataset('vehicleidDs',tabFldCfg, 
			{keyField: 'vehicleId',codeField: 'vehicleNo', nameField: 'vehicleNo', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_vehicle").done(function(data){
	    	if(data){
	    		DataSet.dsVehicles.dataList(data);
	    		DataSet.dsVehicles.fixedFilter('[branchCode]=="' + sessionStorage.settlementCenter + '"');
	    		DataSet.dsVehicles.filtered(true);
	    	}else{
	    	}
	    }).fail(function(jqXHR, textStatus, errorThrown) {
		});
	
	/*----------车辆信息end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	
	//定义表头属性
	fldCfg = [
	     { name: 'gpsBindingId',type : 'N', label : 'gps绑定ID',visible : false},
	     {name: 'tenantId',type : 'N', label : '租户ID',visible : false},
	     { name: 'vehicleNo', type: 'S', length: 15,label: '车牌号', displayWidth: 15,required: true},
 		 { name: 'vehicleId', type: 'S', length: 10,label: '车牌号',displayWidth: 15,
 				lookupParam:{ returnFieldMap:{vehicleNo: 'vehicleNo'}},
 				lookupSource : "vehicleidDs", visible :false,
 				editControl: "DBSelect"},
	     { name: 'vehicleTypeId', type: 'S', length: 60, label: '车辆类型', displayWidth: 10,lookup: {dataset:"dsVehicletype"},required: true},
	     { name: 'contactor', type: 'S', length: 4, label: '联系人', displayWidth: 5,required: true},
	     { name: 'tel', type: 'S', length: 11, label: '联系电话', displayWidth: 8,required: true},
	     { name: 'gpsNo', type: 'S', length: 15, label: 'GPS编号', displayWidth: 9,required: true},
	     { name: 'getInterval', type: 'N', length: 15, label: '读取间隔（分钟）', displayWidth: 10},
	     { name: 'gpsInterface', type: 'S', length: 35, label: '接口地址', displayWidth: 18}
	];
	// 创建表的数据集
	DataSet.dsGps = jslet.data.createDataset('dsGps', fldCfg);
	
	gpsTblCfg = { type: "DBTable", dataset: "dsGps", onlySpecifiedCol: true, rowHeight:28,
            columns: [{cellRender: commandCellRender,width:80,label:"操作"},{ field: "vehicleNo" }, { field: "vehicleTypeId" }, { field: "contactor" },
                      { field: "tel" }, { field: "gpsNo" }, { field: "getInterval" },{ field: "gpsInterface" }]
    };
	
	module.exports = DataSet;
});