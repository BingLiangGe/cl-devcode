/*
 * Title: 转同行运单信息查询ds 
 * Author: summer.wu 
 * Date: 2015-01-29
 */

define(function(require,exports,module){
	
	var $ = require("$"),
	    Cache = require("bizcache"),
	    jslet = require("jslet-ui");
	
	var DataSet = {},
		fldCfg=[],
	    data=[];
	
	var branchCode = sessionStorage.getItem('branchCode');
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var a = document.createElement("a");
				a.innerHTML = '详细';
				a.href = 'javascript:void(0);';
	            a.onclick=function(){
	            	window.setTimeout(DataSet.showConfirmPage, 1);
	        		DataSet.showConfirmPage();
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(a);
			}
	    };
	
	//供应商
	fldCfg=[
	           { name: 'supplierId ' , type: 'N' , length: 11 , label: '供应商ID' , visible : false},
	           { name: 'tenantId ' , type: 'S', length: 11 , label: '租户ID' , visible : false},
	           { name: 'branchCode ' , type: 'S' , length: 30 , label: '网点编号' , visible : false},
	           { name: 'supplierCode ' , type: 'S' , length: 14 , label: '供应商编号' , visible : true},
	           { name: 'supplierName ' , type: 'S' , length: 60 , label: '供应商名称' , visible : true},
	           { name: 'tel', type: 'S' , length: 60 , label: '联系电话' , visible : false},
	           { name: 'chief ', type: 'S' , length: 30 , label: '联系人' , visible : false},
    ];
	
	DataSet.dsvehiclesupplier = jslet.data.createDataset('dsvehiclesupplier' , fldCfg , 
			{keyField: 'supplierName' , codeField: 'supplierName' , nameField: 'supplierName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_vehiclesupplier")
    .done(function(data){
    	if(data){
    		DataSet.dsvehiclesupplier.dataList(data);
    		DataSet.dsvehiclesupplier.fixedFilter('[branchCode] == "'+branchCode+'"');
			DataSet.dsvehiclesupplier.filtered(true);
    	}else{
    	}
    })
    .fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//车辆信息
	fldCfg=[
	           { name: 'vehicleId' , type: 'N', length: 11 , label: '车辆ID' , visible : false},
	           { name: 'vehicleNo' , type: 'S', length: 10 , label: '车牌号' , visible : true},
	           { name: 'tenantId' , type: 'N', length: 12 , label: '租户ID' , visible : false},
	           { name: 'branchCode' , type: 'S', length: 30 , label: '区域编号' , visible : false},
	           { name: 'supplierId' , type: 'N', length: 11 , label: '供应商编号' , visible : false},
	           { name: 'tel' , type: 'S', length: 60, label: '联系电话',visible : false},
	           { name: 'contactor' , type: 'S', length: 30 , label: '联系人' , visible : false},
	           { name: 'vehicleTypeId' , type: 'N', length: 11 , label: '车辆类型' , visible : false}
	];
	
	DataSet.dsvehicles = jslet.data.createDataset('dsvehicles',fldCfg, 
			{keyField: 'vehicleNo' , codeField: 'vehicleNo' , nameField: 'vehicleNo', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_vehicle")
    .done(function(data){
    	if(data){
    		DataSet.dsvehicles.dataList(data);
    		DataSet.dsvehicles.fixedFilter('[branchCode] == "'+branchCode+'"');
			DataSet.dsvehicles.filtered(true);
    	}else{
    	}
    })
    .fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//创建网点数据集
	fldCfg = [ 
		      {name : 'branchCode' , type : 'S' , length : 15 , label : '网点编号'}, 
		      {name : 'branchName' , type : 'S' , length : 15 , label : '网点名称'} 
	];

    DataSet.dsBranch = jslet.data.createDataset('dsBranch' , fldCfg,
	   	      {keyField : 'branchCode',
	   		  codeField : 'branchCode',
	   		  nameField : 'branchName',
	   		  autoRefreshHostDataset: true
	   	});
   
    //创建查询数据集
    fldCfg = [ 
			   {name : 'peerbranchcode' , type : 'S',length : 30 , displayWidth : 10 , label : '同行网点' , editControl: "DBSelect",lookupSource: "dsBranch",
				   visible:false, lookupParam: {"returnFieldMap":{"branchCode":"branchName"}}},
			   { name: 'branchCode', type: 'S', length: 10,label: '同行网点', editControl: {"type": "DBAutoComplete","lookupField": "peerbranchcode",
				   "onGetFilterField":"doGetFilterByPeerBranchCode"}},		
					//车牌号，可以选择也可以修改
			   { name: 'vehicleNo', type: 'S', length: 10,label: '车牌号', displayWidth: 7, editControl:{"type": "DBAutoComplete","lookupField": "vehicleId"}},
			   { name: 'vehicleId', type: 'S', length: 10,label: '车牌号',
				lookupParam:{ returnFieldMap:{vehicleNo: 'vehicleNo'}},
				lookupSource : "dsvehicles", visible :false},
		       {name : 'etd' , type : 'D' , label : '发车时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 15 , length : 19 ,  valueStyle: 1},
		       {name : 'waybillno' , type : 'S' , length : 30 , label : '运单号' , displayWidth : 10}
	];
    DataSet.dsDataCriteria = new jslet.data.createDataset('dsDataCriteria', fldCfg);
    
	//创建转同行信息数据集
    fldCfg = [ 
			   {name : 'toPeerOrderNo' , type : 'S' , length : 30 , displayWidth : 6  ,  label : '转同行单号'}, 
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
	
	DataSet.dsTopeerOrder = new jslet.data.createDataset('dsTopeerOrder' , fldCfg , {autoRefreshHostDataset : false});
	tblCfg = {type: "DBTable" ,  dataset: "dsTopeerOrder" ,  onlySpecifiedCol: true ,  rowHeight:28 ,
            columns: [ {cellRender: commandCellRender , width:40 ,length : 5 ,displayWidth : 3 , label:'操作'} ,{ field: "toPeerOrderNo" } , { field: "peerBranchCode" } , { field: "vehicleSupplier" } , { field: "vehicleNo" } , { field: "contactor" } ,  { field: "tel" } ,  { field: "etd" } ,  { field: "eta" } ,  { field: "totalFreight" } ]
    };
	
	//创建转同行详细信息数据集
	fldCfg = [ 
		       {name : 'tenantId' , type : 'N' , length : 11 , displayWidth : 10 , label : '租户' , visible : false}, 
		       {name : 'toPeerOrderNo' , type : 'S' , length : 30 , displayWidth : 10 , label : '转同行单号' , visible : false},
		       {name : 'wayBillNo' , type : 'S' , length : 30 , label : '运单编号' , displayWidth : 10, aggraded:true}, 
		       {name : 'peerBillNo' , type : 'S' , length : 30 , label : '对方单号' , displayWidth : 10},
		       {name : 'freight' , type : 'N' , length : 10 , label : '金额' , displayWidth : 6 ,sacle: 2, aggraded:true}, 
		       {name : 'remark' , type : 'S' , length : 200 , label : '备注' , displayWidth : 17},
	];
	
	DataSet.dsTopeerOrderDetail = jslet.data.createDataset('dsTopeerOrderDetail', fldCfg, {autoRefreshHostDataset : false});
	
    module.exports = DataSet;
	
});