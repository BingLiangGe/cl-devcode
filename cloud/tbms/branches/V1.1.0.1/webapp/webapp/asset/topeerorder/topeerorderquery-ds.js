/*
 * Title: 转同行运单信息查询ds 
 * Author: summer.wu 
 * Date: 2015-01-29
 */

define(function(require,exports,module){
	
	var $ = require("$"),
	    Cache = require("bizcommon").bizcache,
	    jslet = require("jslet-ui"),
	    Bizutils = require("bizutils"),
	    Utils = require("common").utils;
	
	var DataSet1 = {},
		fldCfg=[],
	    data=[];

	//创建特殊表格
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var a = document.createElement("a");
				a.innerHTML = '修改';
				a.href = 'javascript:void(0);';
	            a.onclick=function(){
	            	window.setTimeout(function(){DataSet1.showConfirmPage()}, 1);
	            }
				
	            var dlt = document.createElement("a");
	            dlt.innerHTML = '删除';
	            dlt.href = 'javascript:void(0);';
	            dlt.onclick=function(){
	            	window.setTimeout(function(){DataSet1.deleteRecord()}, 1);
	            }
	            
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(a);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(dlt);
			}
	    };
    
	DataSet1.billNoDs = jslet.data.createEnumDataset('billNoDs','1:运单编号, 2:对方单号');
   
    //创建查询数据集
    fldCfg = [ //同行网点，可以选择也可以修改  
               { name: 'peerbranchName', length : 30, type: 'S', label: '同行网点', editControl: {"type": "DBAutoComplete","lookupField": "peerBranchCode",
                 "onGetFilterField":"doGetFilterByPeerBranchCode"}},
			   { name : 'peerBranchCode' , type : 'S',length : 30 , label : '同行网点' , lookupSource: "dsBranch",
				   visible:false, lookupParam: {"returnFieldMap":{"peerbranchName":"branchName"}}},
			   //车辆供应商，可以选择也可以修改
			   { name: 'supplierName', type: 'S', length: 60,label: '车辆供应商', displayWidth: 7, editControl:{"type": "DBAutoComplete","lookupField": "supplierCode",
				   "onGetFilterField":"doGetFilterByVehicleSupplier"}},
			   { name: 'supplierCode', type: 'S', length: 60,label: '车辆供应商',lookupParam:{ returnFieldMap:{supplierName: 'supplierName'}},
				lookupSource : "vehiclesupplierDs", visible :false},
			   {name : 'billNo' , type : 'S' , length : 250 , label : '' , displayWidth : 10, editControl:'DBTextArea'},
			   { name: 'queryType', type : 'S',label : ' ',displayWidth : 15,length : 20,defaultValue:'1',lookup:{dataset:"billNoDs"}, editControl:'DBRadioGroup'},
		       {name : 'etd' , type : 'D' , label : '发车时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 15 , length : 19 ,  valueStyle: 1},
	];
    DataSet1.dsDataCriteria = new jslet.data.createDataset('dsDataCriteria', fldCfg);
    
	//创建转同行信息数据集
    fldCfg = [ 
			   {name : 'toPeerOrderNo' , type : 'S' , length : 30 , displayWidth : 11,  label : '转同行单号'}, 
			   {name : 'tenantid' , type : 'N' , length : 11 , displayWidth : 10 , label : '租户' , visible : false}, 
		       {name : 'peerBranchCode' , type : 'S' , length : 30 , displayWidth : 6 , label : '同行网点' , readOnly:true , lookup : {dataset:"dsBranch"}}, 
		       {name : 'vehicleSupplier' , type : 'S' , length : 60 , label : '车辆供应商名' , displayWidth : 13 , readOnly:true}, 
		       {name : 'vehicleNo' , type : 'S' , length : 10 , label : '车牌号' , displayWidth : 6 , readOnly:true} ,  
		       {name : 'vehiclesupplierid' , type : 'N' , length : 11 , displayWidth : 10 , label : '车辆供应商ID' , visible : false}, 
		       {name : 'contactor' , type : 'S' , length : 30 , label : '联系人' , displayWidth : 6 , length : 10 , readOnly:true}, 
		       {name : 'tel' , type : 'S' , length : 60 , label : '联系电话' , displayWidth : 8 , length : 10 , readOnly:true}, 
		       {name : 'etd' , type : 'D' , label : '发车时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 11 , length : 19 , readOnly:true}, 
		       {name : 'eta' , type : 'D' , label : '到达时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 11 , length : 19 , readOnly:true},
		       {name : 'totalFreight' , type : 'N' , length : 10 , label : '运输费用' ,scale: 2, displayWidth : 6 , length : 5 , readOnly:true},
	];
	
	DataSet1.dsTopeerOrder = new jslet.data.createDataset('dsTopeerOrder1' , fldCfg , {autoRefreshHostDataset : false});
	tblCfg = {type: "DBTable" ,  dataset: "dsTopeerOrder1" ,  onlySpecifiedCol: true ,  rowHeight:28 ,
            columns: [ {cellRender: commandCellRender , width:70, label:'操作'} ,{ field: "toPeerOrderNo" } , { field: "peerBranchCode" } , { field: "vehicleSupplier" } , { field: "vehicleNo" } , { field: "contactor" } ,  { field: "tel" } ,  { field: "etd" } ,  { field: "eta" } ,  { field: "totalFreight" } ]
    };
	
    module.exports = DataSet1;
	
});