/**
 * Title: 货物跟踪查询
 * Author: wolf.lang
 * Author:abing.ge 修改表头属性(追加了序号字段)
 * Date: 2015-03-05
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	var Utils = require('common').utils;
	var Cache = require("bizcommon").bizcache;//引入缓存包
	
	// 定义数据集对象
	var DataSet = {};
	
	var user = Utils.getUser();
	
	//用户信息
	var userCode = user.userCode,
		tenantCode = user.tenantCode,
		branchCode = user.branchCode,
		innerCode = user.innerCode;
	
	//查询数据集
	var fldCfg = [
	   { name: 'wayBillNos', type: 'S', length: 300, label: '运单号'}
   	];
	
	DataSet.goodsTrackCriteria = new jslet.data.createDataset('goodsTrackCriteria', fldCfg);
	
	var stowagenosCellRender= {
			refreshCell: function (otd, colCfg) {
				$(otd).empty();
				var stowagenos = DataSet.dsTable.getFieldValue('stowageno');
				var stowagenoTem = stowagenos.split(",");
				
				var oDiv = document.createElement("div");
				for(var key in stowagenoTem){
					var detail = document.createElement("a");
					detail.innerHTML = stowagenoTem[key];
					detail.href = 'javascript:void(0);';
					detail.onclick=function(){
						var text =$(this).text();
		            	window.setTimeout(function(){
		            		DataSet.showStowagePage(text);
		            	}, 1);
		            }
					
					var empty = document.createElement("span");
					if(key != stowagenoTem.length -1){
			            empty.innerHTML = ',';
					}
		            oDiv.style.textAlign = 'center';
		            $(oDiv).addClass('tbl-cellst-event')
		            otd.appendChild(oDiv);
		            oDiv.appendChild(detail);
		            oDiv.appendChild(empty);
				}
			}
	};
	
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '详情';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
	            	window.setTimeout(function(){
	            		DataSet.showEditDialog();
	            	}, 1);
	            }
	            var deleteBtn = document.createElement("a");
	            deleteBtn.innerHTML = '运单详情';
	            deleteBtn.href = 'javascript:void(0);';
	            deleteBtn.onclick=function(){
	            	window.setTimeout(function(){
	            		DataSet.showPage();
	            	}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(deleteBtn);
			}
	};
	
  //定义表头属性
	fldCfg = [
	     {name: 'goodstrackingid',  type: 'N', length: 200, label: '序号', displayWidth: 5,required:true , visible:false},     
	     {name: 'waybillno', type: 'S', length: 11, label: '运单编号', displayWidth: 12},     
	     {name: 'currenttime', type: 'D', label: '系统登记时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	     {name: 'currentstate', type: 'S', length: 50, label: '当前状态', displayWidth: 30},
	     {name: 'stowageno', type: 'S', label: '配载单号', displayWidth: 20} 
	];
	// 创建表的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', fldCfg);
	
	//定义货物跟踪查询表头属性
	fldCfg = [
	     { name: 'time', type: 'D', label: '系统登记时间',displayFormat:'yyyy-MM-dd hh:mm:ss',readOnly:true},
	     { name: 'scannerTime', type: 'D', label: '扫描时间',valueStyle:jslet.data.FieldValueStyle.BETWEEN,displayFormat:'yyyy-MM-dd hh:mm:ss',readOnly:true},
	     { name: 'waybillnostate', type: 'S', length: 50, label: '运单状态', displayWidth: 15,readOnly:true}
	];
	// 创建表的数据集
	DataSet.dsDialog = jslet.data.createDataset('dsDialog', fldCfg);
	
	//显示列表数据集
	tableCfg = { type: "DBTable", dataset: "dsTable", onlySpecifiedCol: true, rowHeight:28,
            columns: [
                      {cellRender: commandCellRender, width:100,label:"操作"},
                      {field: 'goodstrackingid'},
                      {field: "waybillno" }, 
                      {field: "currenttime" },
                      {field: "currentstate"},
                      {field: "stowageno",cellRender: stowagenosCellRender, displayWidth:30,label:"配载单号"}
                  ]
    };
	
	/*----------3.网点信息start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
	           { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
	           { name: 'isEnabled', type: 'S', length: 10, label: '是否启用',visible:false},
	           { name: 'branchName', type: 'S', length: 10, label: '网点名称',visible : true}];
	DataSet.dsBranch = jslet.data.createDataset('branchDs',tabFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	
	DataSet.branchDsNoDisabled = jslet.data.createDataset('branchDsNoDisabled',tabFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	
	DataSet.localBranchDs = jslet.data.createDataset('localBranchDs',tabFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.dsBranch.dataList(data);
    		//本网点及其子网点
    		DataSet.localBranchDs.dataList(data);
    		DataSet.localBranchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
    		DataSet.localBranchDs.filtered(true);
    		
    		var currentBranch;
    		$.each(data, function(key, value){
    			if(value.branchCode === branchCode){
    				currentBranch = value;
    			}
    		})
    		DataSet.currentBranch = currentBranch;//当前网点
    		//1. 获取用户所在财务中心网点
    		var centernBranchCode ;
    		if(user.isSettlementCenter == 1){
    			centernBranchCode = user.branchCode;
    		}else{
    			centernBranchCode = user.settlementCenter;
    		} 
    		
    		//------过滤掉为启用的网点
    		DataSet.branchDsNoDisabled.dataList(data);
    		DataSet.branchDsNoDisabled.fixedFilter('[isEnabled] == "1"' );
    		DataSet.branchDsNoDisabled.filtered(true);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	/*----------网点信息end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*----------3.目的地信息start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'destinationCode', type: 'S', length: 30, label: '目的地编码',visible : true},
	           { name: 'destinationName', type: 'S', length: 60, label: '目的地名称',visible : true}];
	DataSet.dsDestination = jslet.data.createDataset('destinationDs',tabFldCfg, 
			{keyField: 'destinationCode',codeField: 'destinationName', nameField: 'destinationName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_destination").done(function(data){
    	if(data){
    		DataSet.dsDestination.dataList(data);
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*----------目的地信息end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*----------7.运输类型start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'transportTypeId', type: 'S', length: 30, label: 'ID',visible : true},
	           { name: 'transportTypeName', type: 'S', length: 60, label: '名称',visible : true}];
	DataSet.dsTransportType = jslet.data.createDataset('dsTransportType',tabFldCfg, 
			{keyField: 'transportTypeId',codeField: 'transportTypeName', nameField: 'transportTypeName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_transporttype").done(function(data){
    	if(data){
    		DataSet.dsTransportType.dataList(data);
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*----------运输类型end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*----------8.送货方式start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'shippingMethodId', type: 'S', length: 30, label: 'ID',visible : true},
	           { name: 'shippingMethodName', type: 'S', length: 60, label: '名称',visible : true}];
	DataSet.dsShippingMethod = jslet.data.createDataset('dsShippingMethod',tabFldCfg, 
			{keyField: 'shippingMethodId',codeField: 'shippingMethodName', nameField: 'shippingMethodName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_shippingmethod").done(function(data){
    	if(data){
    		DataSet.dsShippingMethod.dataList(data);
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*----------送货方式end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*----------用户信息----------------------------------------------------------------------------------------*/
	fld = [
	     {name : 'userName',type : 'S',displayWidth : 12,label : '用户名称'}, 
	     {name : 'userCode',type : 'S',displayWidth : 12,label : '用户编号'}, 
	     {name : 'userId',type : 'N',displayWidth : 15,label : '用户ID',visible:false},
	     {name : 'tenantId',type : 'N',displayWidth : 15,label : '租户ID',visible:false}
    ];
	DataSet.dsUser = new jslet.data.createDataset('dsUser', fld,
		     {keyField: 'userId',codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset: true}
	);
	//去缓存中查询用户信息
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		DataSet.dsUser.dataList(data);
    	}
    });
	/*----------用户信息----------------------------------------------------------------------------------------*/
	
	/*-----------6.作业类型start-----------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg = [{ name: 'jobTypeId', type: 'N', length: 5, label: '作业类型ID',visible:false},
	             { name: 'jobTypeName', type: 'S', length: 12, label: '作业类型名称', displayWidth: 12}]; 
	DataSet.dsJobType = jslet.data.createDataset('jobtypeDs',tabFldCfg,
			{keyField:'jobTypeId',codeField:'jobTypeName',nameField:'jobTypeName',autoRefreshHostDataset: true});
	var data = [{jobTypeId: 1, jobTypeName: '干线'},
	            {jobTypeId: 2, jobTypeName: '短驳'}];
	DataSet.dsJobType.dataList(data);
	/*-----------作业类型end-----------------------------------------------------------------------------------------------------------------------------------------*/

	//费用类型
	tabFldCfg=[{ name: 'feeId', type: 'N', length: 11, label: '费用类型',visible : true},
	           { name: 'feeName', type: 'S', length: 60, label: '费用名称',visible : true},
	           { name: 'stage', type: 'N', length: 4, label: '业务环节',visible : false}]
	DataSet.dsFeeType = jslet.data.createDataset('feetypeDs',tabFldCfg,
			{keyField:'feeId',codeField:'feeName',nameField:'feeName',autoRefreshHostDataset: true});
	Cache.queryData('pub_fee').done(function(data){
    	if(data){
    		var dsdata=$.grep(data,function(value, key){
    		    return value.isEnabled === 1 && (value.stage === 4 || value.stage === 5);
    		});
    		DataSet.dsFeeType.dataList(dsdata);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	// 数据集
	var dapFldCfg =[
	    { name: 'deliveryNo', type: 'S', length: 30, displayWidth: 10, label: '配载编号', required: true},		                      
	];
	DataSet.dsDispatchNo = jslet.data.createDataset('dsDispatchNo', dapFldCfg);
	
	 var dispatchcriteriaFldCfg = [	                      	                     
	     	               	      { name: 'deliveryNo', type: 'S', length: 30, displayWidth: 10, label: '出车编号', required: true},
	     	               	      { name: 'confirmType', type: 'N', length: 30, displayWidth: 10, label: '类型', required: true},
	     	               	   	  ]
	DataSet.dsdispatchCriteria = jslet.data.createDataset('dsdispatchCriteria', dispatchcriteriaFldCfg, {autoRefreshHostDataset : false});
	 
	 /*----------4.配送线路费用start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg = [{ name: 'branchCode', type: 'S', length: 8, label: '网点', displayWidth:8, lookup:{dataset:"branchDs"}, readOnly:true},
		             { name: 'needPay', type: 'N', length: 10, label: '金额', displayWidth: 10, scale: 2, readOnly:false, aggraded: true}]; 
	DataSet.dsRoute = jslet.data.createDataset('routeDs',tabFldCfg, {keyField: 'branchCode', codeField: 'branchCode', nameField: 'branchCode'});
	/*----------配送线路费用end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	//配载费用明细
	tabFldCfg = [{ name: 'feeId', type: 'S', length: 60, label: '费用名称', displayWidth:10,lookup:{dataset:"feetypeDs"}},
	             { name: 'amount', type: 'N', length: 10, label: '金额', displayWidth: 6 , scale: 2, aggraded: true},
	             { name: 'feeAction',  type: 'S', length: 15, label: '操作', fixedValue: '<span class="tbl-cell-event feedelete">删除</span>', alignment:'center', displayWidth: 4, readOnly: true, urlExpr: '"javascript:deleFeeAction()"'}
	            ]; 
	DataSet.dsStowageFee = jslet.data.createDataset('stowageFeeDs',tabFldCfg);
	// 预配载明细列
	window.deleFeeAction = function() {
		DataSet.dsStowageFee.deleteRecord();
	};
	/*----------配载费用end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	/*-----------8.配载明细表数据集(需要保存)start-----------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg =[
	            { name: 'tenantid', type: 'N', length: 11, label: '租户ID'},
	            { name: 'stowageno', type: 'S', length: 30, label: '配载单号'},
	            { name: 'waybillno', type: 'S', length: 30, label: '运单号'},
	            { name: 'subquantity', type: 'N', length: 11, label: '拆件数'},
	            { name: 'subvolume', type: 'N', scale: 2, length: 10, label: '拆件体积'},
	            
	            { name: 'subweight', type: 'N', scale: 2, length: 10, label: '拆件重量'}
	            ];
	DataSet.dsStowageDetail = jslet.data.createDataset('stowageDetailDs',tabFldCfg);
	/*-----------配载明细表数据集(需要保存)end-----------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------9.配载货物明细表数据集(需要保存)start-----------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg =[
	            { name: 'tenantid', type: 'N', length: 11, label: '租户ID'},
	            { name: 'stowageno', type: 'S', length: 30, label: '配载单号'},
	            { name: 'waybillno', type: 'S', length: 30, label: '运单号'},
	            { name: 'billdetailid', type: 'N', length: 11, label: '货物编号'},
	            { name: 'quantity', type: 'N', length: 11, label: '拆件数'},
	            { name: 'volume', type: 'N', scale: 2, length: 10, label: '拆件体积'},
	            
	            { name: 'weight', type: 'N', scale: 2, length: 10, label: '拆件重量'},
	            { name: 'stockBranchCode', type: 'S', length: 30, label: '库存中货物所在网点', visible : false},
	            { name: 'permissionQuantity', type: 'N', length: 12, displayWidth: 6 , label: '可用件数', visible: false},
	            { name: 'subsidiaryQuantity', type: 'N', length: 11, label: '辅助计算的数量，表示原来的拆件数', visible: false, readOnly: true},
	            { name: 'isStowed', type: 'N', length: 11, label: '这件货物是否已经配载', visible: false, readOnly: true}
	            ];
	DataSet.dsStowageSubDetail = jslet.data.createDataset('stowageSubDetailDs',tabFldCfg);
	/*-----------配载货物明细表数据集(需要保存)end-----------------------------------------------------------------------------------------------------------------------------------------*/
		
	/*-----------10.配载表定义start-----------------------------------------------------------------------------------------------------------------------------------------*/
	var tabFldCfg = [
			    { name: 'transPortjobNo', type: 'N', length: 30, label: '运输作业编号', displayWidth: 12,visible : false},
				{ name: 'tenantId ', type: 'N', length: 11, label: '公司ID',visible : false},
			   	{ name: 'stowageNo', type: 'S', length: 30,label: '配载单号', displayWidth: 10,readOnly: true},//unique: true,
			   	{ name: 'preStowageNo', type: 'S', length: 30,label: '预配载单号', visible: false, displayWidth: 12,readOnly: true},
			   	{ name: 'jobType', type: 'N', length: 12,label: '作业类型', displayWidth: 12,lookup: {dataset:'jobtypeDs'} , required: true},
			   	{ name: 'transPortjobBo', type: 'S', length: 30,label: '运输作业编号',displayWidth: 12,visible : false},
			 	
			   	{ name: 'stowageType', type: 'N', length: 12,label: '配载单类型',displayWidth: 12,visible : false},
			   	{ name: 'etd', type: 'D',length : 20,label: '发车时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15},
			   	{ name: 'eta', type: 'D',length : 20,label: '预到时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15, validChars:'0123456789- :'},
			   	{ name: 'branchCode', type: 'S', length: 30, label: '网点编码'},
		        { name: 'branchName', type: 'S', length: 60, label: '网点名称'},
			   	
		        { name: 'depatureBranch', type: 'S', length: 30,label: '发车网点',displayWidth: 8, lookup:{dataset:"branchDsNoDisabled"}, readOnly:true},
			   	{ name: 'viaBranch', type: 'S', length: 30,label: '途经网点',displayWidth: 8,lookup:{dataset:"branchDsNoDisabled"}},
			    { name: 'targetBranch', type: 'S', length: 30,label: '车目的网点', displayWidth: 8,lookup:{dataset:"branchDsNoDisabled"},required: true},
				
				{ name: 'vehicleSupplier', type: 'S', length: 60, label: '车辆供应商', displayWidth: 8},
			    { name: 'vehicleSupplierId', type: 'S', length: 11, label: '车辆供应商', displayWidth: 8,
					lookup: {dataset: 'vehiclesupplierDs', returnFieldMap:{vehicleSupplier: 'supplierName'}}, visible :false},
				
				//车牌号，可以选择也可以修改
				{ name: 'vehicleNo', type: 'S', length: 10,label: '车牌号', displayWidth: 8,required: true},
				{ name: 'vehicleId', type: 'S', length: 10,label: '车牌号',
					lookupParam:{ returnFieldMap:{vehicleNo: 'vehicleNo',vehicleSupplierId:'supplierId',vehicleSupplierId:'supplierId',tel:'tel',contactor:'contactor',vehicleSupplier:'supplierId.supplierName'}},
					lookupSource : "vehicleidDs", visible :false,
					editControl: "DBSelect"},
						
				{ name: 'contactor', type: 'S', length: 30, label: '联系人', displayWidth: 8,required: true},
				{ name: 'tel', type: 'S', length: 11,label: '联系人电话', displayWidth: 8,required: true},
				/*{ name: 'vehicleNo2', type: 'S', length: 12,label: '车牌号', displayWidth: 8,required: true},可以不用这个字段*/
				{ name: 'vehicleLicense', type: 'S', length: 30, label: '行驶证号', displayWidth: 8},
				{ name: 'vehicleLicenseName ', type: 'S', length: 100, label: '行驶证附件名称', displayWidth: 8, visible:false},
				{ name: 'vehicleLicenseAttach', type: 'S', length: 200, label: '行驶证附件', displayWidth: 8},
				{ name: 'driver', type: 'S', length: 30, label: '司机', displayWidth: 8},
				
				{ name: 'drivingLicense', type: 'S', length: 30, label: '驾照号', displayWidth: 8},
				{ name: 'drivingLicenseName', type: 'S', length: 100, label: '驾照附件名称', displayWidth: 8, visible:false},
				{ name: 'drivingLicenseAttach', type: 'S', length: 200, label: '驾照附件', displayWidth:8},
				{ name: 'loadingMapAttach', type: 'S', length: 1000, label: '装车图案', displayWidth:8},
				{ name: 'loadingMapName', type: 'S', length: 300, label: '装车附件名称', displayWidth:8, visible:false},
				
				{ name: 'creator', type: 'S', length: 11,label: '操作人',displayWidth: 8},
				{ name: 'createTime', type: 'D', length : 20,label: '操作时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15},
				{ name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 12},
				{ name: 'feeDetails', type: 'V', label: '费用明细', subDataset: DataSet.dsStowageFee ,  scale: 2},
				{ name: 'routeDetails', type: 'V', label: '配送线路', subDataset: DataSet.dsRoute},
				{ name: 'stowageDetails', type: 'V', label: '配载明细列表', subDataset:DataSet.dsStowageDetail},
				{ name: 'stowageSubDetails', type: 'V', label: '配载货物明细列表', subDataset:DataSet.dsStowageSubDetail},
			]; 
	DataSet.dsStowage = jslet.data.createDataset('stowageDs',tabFldCfg);
	
	/*----------配载数据集start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg = [
	             { name: 'tenantId', type: 'N', length: 11, label: '租户ID', displayWidth: 5, visible : false},
	             { name: 'preStowageNo', type: 'S', length: 30,displayWidth: 12 , label: '预配载单号', visible : false},
	             { name: 'stowageType', type: 'N', length: 12,displayWidth: 10, label: '配载类型', visible : false},
	             { name: 'jobType', type: 'S', length: 6,displayWidth: 5, label: '作业类型',lookup:{dataset:"jobtypeDs"}},
	             { name: 'stowageNo', type: 'S', length: 30, displayWidth: 10 ,label: '配载单号'},
	             
	             { name: 'transportJobNo', type: 'S', length: 12, displayWidth: 12,label: '运输作业编号', visible : false},
	             { name: 'etd', type: 'D', length: 12,displayWidth: 12, label: '发车时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	             { name: 'eta', type: 'D', length: 12,displayWidth: 12, label: '预到时间', displayFormat:'yyyy-MM-dd hh:mm:ss', visible : false},
	             { name: 'depatureBranch', type: 'S', length: 30,displayWidth: 8, label: '发车网点', lookup:{dataset:"branchDs"}},
	             { name: 'viaBranch', type: 'S', length: 30,displayWidth: 12, label: '途经网点', lookup:{dataset:"branchDs"}, valueStyle: 2, editControl: 'DBComboSelect'},
	             
	             { name: 'targetBranch', type: 'S', length: 30,displayWidth: 8, displayWidth: 8, label: '车辆目的网点', lookup:{dataset:"branchDs"}},
	             { name: 'vehicleSupplierId', type: 'N', length: 11,displayWidth: 11, label: '车辆供应商ID', 
	            	 lookup: {dataset: 'vehiclesupplierDs', returnFieldMap:{vehicleSupplier: 'supplierName'}}, visible : false},
	             { name: 'vehicleSupplier', type: 'S', length: 60,displayWidth: 12, label: '车辆供应商名称'},
	             { name: 'contactor', type: 'S', length: 30, displayWidth: 6, label: '联系人'},
	             { name: 'tel', type: 'Ns', length: 11, displayWidth: 8, label: '联系电话'},
	             
	             { name: 'vehicleNo', type: 'S', length: 10,label: '车牌号', displayWidth: 8},
	             { name: 'vehicleId', type: 'S', length: 10,label: '车牌号',
					lookupSource : "vehicleidDs", visible :false,
					editControl: "DBSelect"},
//	             { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号', displayWidth: 7, lookup: {dataset: 'vehicleidDs'}},
	             { name: 'vehicleLicense', type: 'S', length: 30, displayWidth: 8, label: '行驶证号'},
	             { name: 'vehicleLicenseName ', type: 'S', length: 100, label: '行驶证附件名称', displayWidth: 8, visible:false},
	             { name: 'vehicleLicenseAttach', type: 'S', length: 200,displayWidth: 6,  label: '行驶证附件', visible : false},
	             { name: 'driver', type: 'S', length: 30, displayWidth: 6,  label: '司机'},
	             { name: 'drivingLicense', type: 'S', length: 30, displayWidth: 8, label: '驾照号'},
	             { name: 'drivingLicenseName', type: 'S', length: 100, label: '驾照附件名称', displayWidth: 8, visible:false},
	             { name: 'drivingLicenseAttach', type: 'S', length: 200, label: '驾照附件',displayWidth: 8,  visible : false},
	             { name: 'branchCode', type: 'S', length: 30, label: '操作网点编号', visible : false},
	             { name: 'remark', type: 'S', length: 200,displayWidth: 15 , label: '备注'},
	             { name: 'arrivalCount', type: 'S', length: 200,displayWidth: 15 , label: '已到货数', visible : false}
	            ]; 
	DataSet.dsStowageQuery = jslet.data.createDataset('stowageQueryDs', tabFldCfg);
	
	/*-----------7. 配载明细start-----------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg =[
	            { name: 'keyStr', type: 'S', length: 5, label: '预配载联合主键', visible: false, readOnly: true},//库存编号stockid
	            { name: 'stockBranchCode', type: 'S', length: 30, label: '货物所在网点编号', visible: false, readOnly: true},
	            { name: 'tenantId', type: 'N', length: 11, label: '租户ID', visible: false, readOnly: true},//mergeSame:true,合并行
	            { name: 'billDetailId', type: 'N', length: 11, label: '运单明细ID', visible: false, readOnly: true},
	            { name: 'goodsId', type: 'S', length: 11, label: '货物ID', visible: false, readOnly: true},
	            { name: 'subsidiaryQuantity', type: 'N', length: 11, label: '辅助计算的数量，默认等于拆件数', visible: false, readOnly: true},
	            { name: 'stowageNo', type: 'S', length: 11, label: '配载单号', visible: false, readOnly: true},
	            { name: 'isStowed', type: 'N', length: 11, label: '这件货物是否已经配载', visible: false, readOnly: true},
	            
	            { name: 'waybillNo', type: 'S', length: 30, label: '运单号',  displayWidth: 11 , readOnly: true, aggrated: true, mergeSame: true},
	            { name: 'receiveRcustomer', type: 'S', length:30, label: '收件客户', displayWidth: 8, readOnly: true},
	            { name: 'senderBranch', type: 'S', length: 30, displayWidth: 8 , label: '寄件网点',  readOnly: true, lookup:{dataset:"branchDs"}},
	            { name: 'receiverDestination', type: 'S', length: 30, displayWidth: 6 , label: '目的地', lookup:{dataset: "destinationDs"}, readOnly: true},
	            { name: 'receiverBranch', type: 'S', length: 30, displayWidth: 10, label: '目的网点', readOnly: true, lookup:{dataset:"branchDs"}},
	            
	            { name: 'createTime', type: 'D', length: 12, displayWidth: 13 , label: '运单日期', displayFormat: 'yyyy-MM-dd hh:mm:ss',  readOnly: true},
	            { name: 'goodsName', type: 'S', length: 30, displayWidth: 6 , label: '货物',  readOnly: true},
	            { name: 'permissionQuantity', type: 'N', length: 12, displayWidth: 6 , label: '件数',  readOnly: true},
	            { name: 'permissionVolume', type: 'N', scale: 2, length: 10, displayWidth: 6 , label: '体积',  readOnly: true},
	            { name: 'permissionWeight', type: 'N', scale: 2, length: 10, displayWidth: 6 , label: '重量',  readOnly: true},
	            
	            { name: 'quantity', type: 'N', length: 12, displayWidth: 6 , label: '拆分件数', required: true,  readOnly:false, aggrated: true, aggratedBy: 'waybillNo'},
	            { name: 'volume', type: 'N', scale: 2, length: 10, displayWidth: 6 , label: '拆分体积', required: true,  readOnly: false, aggrated: true, aggratedBy: 'waybillNo'},
	            { name: 'weight', type: 'N', scale: 2, length: 10, displayWidth: 6 , label: '拆分重量', required: true,  readOnly: false, aggrated: true, aggratedBy: 'waybillNo'},
	            { name: 'unitOfVolume', type: 'N', length: 12, scale: 2, label: '单位体积', displayWidth:8, visible:false, readOnly: false},
	            { name: 'unitOfWeight', type: 'N', length: 12, scale: 2, label: '单位重量', displayWidth:8, visible:false, readOnly: false},
	            
	            { name: 'arrivalCount', type: 'N', length: 12, displayWidth: 6 , label: '送达件数',  readOnly:true},
	            { name: 'arrivalVolume', type: 'N', length: 12, displayWidth: 6 , label: '送达体积',  readOnly: true},
	            { name: 'arrivalWeight', type: 'N', length: 12, displayWidth: 6 , label: '送达重量',  readOnly: true},
	            { name: 'transPortTypeId', type: 'N', length: 12, displayWidth: 6 , label: '运输类型', lookup: {dataset: 'dsTransportType'}, readOnly: true},
	            { name: 'shippingMethodId', type: 'N', length: 11, displayWidth: 8 , label: '送货方式', lookup: {dataset: 'dsShippingMethod'}, readOnly: true},
	            
	            { name: 'pickupMethodId', type: 'N', length: 12, displayWidth: 8 , label: '收货方式', lookup: {dataset: 'dsPickupMethod'}, readOnly: true},
	            { name: 'remark', type: 'S', length: 200, displayWidth: 15 , label: '备注', visible :true, readOnly: false}
	            ];
	DataSet.dsStowageSubDetailForBill = jslet.data.createDataset('stowageSubDetailForBillDs', tabFldCfg, 
			{keyField: 'keyStr', codeField: 'keyStr', nameField: 'keyStr', autoRefreshHostDataset: true});
	//预配载临时缓存数据集
	DataSet.dsStowageSubDetailCache = jslet.data.createDataset('stowageSubDetailCacheDs', tabFldCfg,
			{keyField: 'keyStr', codeField: 'keyStr', nameField: 'keyStr', autoRefreshHostDataset: true});
	DataSet.dsStowageSubDetailCache.dataList(null);
	/*-----------配载明细end-----------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*----------8.收货方式start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'pickupMethodId', type: 'S', length: 30, label: 'ID',visible : true},
	           { name: 'pickupMethodName', type: 'S', length: 60, label: '名称',visible : true}];
	DataSet.dsPickupMethod = jslet.data.createDataset('dsPickupMethod',tabFldCfg, 
			{keyField: 'pickupMethodId',codeField: 'pickupMethodName', nameField: 'pickupMethodName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_pickupmethod").done(function(data){
    	if(data){
    		DataSet.dsPickupMethod.dataList(data);
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*----------收货方式end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	
	module.exports = DataSet;
});