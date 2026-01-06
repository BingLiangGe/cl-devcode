define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var Cache = require("common").bizcache;//引入缓存包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	var Utils = require('common').utils;//引入公共资源包
	var Bizutils = require("bizutils");
	
	//用户信息
	var userCode = sessionStorage.getItem('userCode'),
		tenantCode = sessionStorage.getItem('tenantCode'),
		branchCode = sessionStorage.getItem('branchCode'),
		innerCode = sessionStorage.getItem('innerCode');
	
	/*----------1.供应商start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'supplierId', type: 'N', length: 12, label: '供应商ID',visible : false},
	           { name: 'tenantId', type: 'S', length: 12, label: '租户ID',visible : false},
	           { name: 'branchCode', type: 'S', length: 12, label: '网点编号',visible : false},
	           { name: 'supplierCode', type: 'S', length: 5, label: '编号'},
	           { name: 'supplierName', type: 'S', length: 15, label: '供应商名称'},
	           { name: 'tel', type: 'S', length: 12, label: '联系电话',visible : false},
	           { name: 'chief', type: 'S', length: 12, label: '联系人',visible : false},
	           { name: 'settlementPeriod', type: 'S', length: 12, label: '大区',visible : false}];
	DataSet.dsVehiclesSupplier = jslet.data.createDataset('vehiclesupplierDs',tabFldCfg, 
			{keyField: 'supplierId',codeField: 'supplierName', nameField: 'supplierName', 
			 autoRefreshHostDataset: true});
	function findCenterVehicleSupplier(centerCode){
		Cache.queryData("pub_vehiclesupplier").done(function(data){
	    	if(data){
	    		DataSet.dsVehiclesSupplier.dataList(data);
	    		DataSet.dsVehiclesSupplier.fixedFilter('[branchCode]=="' + centerCode + '"');
	    		DataSet.dsVehiclesSupplier.filtered(true);
	    	}else{
	    	}
	    }).fail(function(jqXHR, textStatus, errorThrown) {
		});
	}
	/*----------供应商end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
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
	
	/*----------2.车辆信息start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'vehicleId', type: 'N', length: 10, label: '车辆ID',visible : false},
	           { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号'},
	           { name: 'tenantId', type: 'N', length: 12, label: '租户ID',visible : false},
	           { name: 'branchCode', type: 'S', length: 12, label: '区域编号',visible : false},
	           { name: 'supplierId', type: 'N', length: 12, label: '供应商编号',visible : false, lookup: {dataset: 'vehiclesupplierDs'}},
	           { name: 'tel', type: 'S', length: 12, label: '联系电话',visible : false},
	           { name: 'contactor', type: 'S', length: 12, label: '联系人',visible : false},
	           { name: 'vehicleTypeId', type: 'N', length: 12, label: '车辆类型',visible : false}];
	
	DataSet.dsVehicles = jslet.data.createDataset('vehicleidDs',tabFldCfg, 
			{keyField: 'vehicleId',codeField: 'vehicleNo', nameField: 'vehicleNo', 
			 autoRefreshHostDataset: true});
	function findCenterVehicle(centerCode){
		Cache.queryData("pub_vehicle").done(function(data){
	    	if(data){
	    		DataSet.dsVehicles.dataList(data);
//	    		DataSet.dsVehicles.fixedFilter('[branchCode]=="' + centerCode + '"');
//	    		DataSet.dsVehicles.filtered(true);
	    	}else{
	    	}
	    }).fail(function(jqXHR, textStatus, errorThrown) {
		});
	}
	/*----------车辆信息end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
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
    		if(sessionStorage.getItem('isSettlementCenter') == 1){
    			centernBranchCode = sessionStorage.getItem('branchCode');
    		}else{
    			centernBranchCode = sessionStorage.getItem('settlementCenter');
    		} 
    		//3. 过滤车辆信息
    		findCenterVehicle(centernBranchCode);
    		//4. 过滤车辆供应商信息
    		findCenterVehicleSupplier(centernBranchCode);
    		DataSet.dsStowageCriteria.setFieldValue('depatureBranch', branchCode);
    		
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
	
	/*----------4.配送线路费用start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg = [{ name: 'branchCode', type: 'S', length: 8, label: '网点', displayWidth:8, lookup:{dataset:"branchDs"}, readOnly:true},
	             { name: 'needPay', type: 'N', length: 10, label: '金额', displayWidth: 10, scale: 2, readOnly:false, aggraded: true}]; 
	DataSet.dsRoute = jslet.data.createDataset('routeDs',tabFldCfg, {keyField: 'branchCode', codeField: 'branchCode', nameField: 'branchCode'});
	/*----------配送线路费用end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	
	/*----------5.配载费用start------------------------------------------------------------------------------------------------------------------------------------------------------*/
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
	
	/*-----------6.作业类型start-----------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg = [{ name: 'jobTypeId', type: 'N', length: 5, label: '作业类型ID',visible:false},
	             { name: 'jobTypeName', type: 'S', length: 12, label: '作业类型名称', displayWidth: 12}]; 
	DataSet.dsJobType = jslet.data.createDataset('jobtypeDs',tabFldCfg,
			{keyField:'jobTypeId',codeField:'jobTypeName',nameField:'jobTypeName',autoRefreshHostDataset: true});
	var data = [{jobTypeId: 1, jobTypeName: '干线'},
	            {jobTypeId: 2, jobTypeName: '短驳'}];
	DataSet.dsJobType.dataList(data);
	/*-----------作业类型end-----------------------------------------------------------------------------------------------------------------------------------------*/
	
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
	
	
	/*----------配载数据集start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg = [
//	             { name: 'stowageAction1',  type: 'S', length: 15, label: '操作', fixedValue: '<span class="tbl-cell-event">运输配载</span>', alignment:'center', displayWidth: 4, readOnly: true, 
//				   urlExpr: '"javascript:upStowageAction(\'" +[stowageNo]+ "\')"', urlTarget:'_self'},
//				 { name: 'stowageAction2',  type: 'S', length: 15, label: '操作', fixedValue: '<span class="tbl-cell-event" >删除</span>', alignment:'center',  displayWidth: 4, readOnly: true, 
//       	 		   urlExpr: '"javascript:deleStowageAction(\'" +[stowageNo]+ "\')"', urlTarget:'_self'},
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
	             
	             /*这两个字段暂时用不到,
	             { name: 'creator', type: 'N', length: 12, label: '创建人'},
	             { name: 'createTime', type: 'D', length: 12, label: '创建时间', displayFormat:'yyyy-MM-dd hh:mm:ss'}*/
	            ]; 
	DataSet.dsStowageQuery = jslet.data.createDataset('stowageQueryDs', tabFldCfg);
	// 查询条件
	tabFldCfg = [ 
				  { name: 'depatureBranch', type: 'S', length: 10,label: '发车网点',
						editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByBranch"}, lookup:{dataset: "localBranchDs"}},	
	              
	              { name: 'stowageNo', type: 'S', length: 500, displayWidth: 10 ,label: '配载单号', editControl:'DBTextArea'},
	              { name: 'vehicleSupplierId', type: 'N', length: 11,displayWidth: 11, label: '车辆供应商', 
	            	  	editControl: "DBSelect",lookupSource: "vehiclesupplierDs",
	            	  	visible:false, lookupParam: {"returnFieldMap":{"vehicleSupplier":"supplierName"}}},
	              { name: 'vehicleSupplier', type: 'S', length: 11,label: '车辆供应商', editControl: {"type": "DBAutoComplete","lookupField": "vehicleSupplierId",
					   "onGetFilterField":"doGetFilterFieldBySupplier"}},	
	              { name: 'contactor', type: 'S', length: 60, displayWidth: 6, label: '联系人'},
	              { name: 'viaBranch', type: 'S', length: 30,displayWidth: 12, label: '途经网点', editControl: "DBSelect",lookupSource: "branchDs",
					   visible:false, lookupParam: {"returnFieldMap":{"viaBranchCode":"branchName"}}},
	              { name: 'viaBranchCode', type: 'S', length: 10,label: '途经网点', editControl: {"type": "DBAutoComplete","lookupField": "viaBranch",
					   "onGetFilterField":"doGetFilterByBranch"}},
				  //车牌号，可以选择也可以修改
				  { name: 'vehicleNo', type: 'S', length: 10,label: '车牌号', displayWidth: 8},
				  { name: 'vehicleId', type: 'S', length: 10,label: '车牌号',
					lookupParam:{ returnFieldMap:{vehicleNo: 'vehicleNo',vehicleSupplierId:'supplierId',vehicleSupplierId:'supplierId',tel:'tel',contactor:'contactor',vehicleSupplier:'supplierId.supplierName'}},
					lookupSource : "vehicleidDs", visible :false,
					editControl: "DBSelect"},
	              { name: 'tel', type: 'N', length: 11, displayWidth: 8, label: '联系人电话'},
	              { name: 'targetBranch', type: 'S', length: 30,displayWidth: 8, displayWidth: 8, label: '车目的网点', editControl: "DBSelect",lookupSource: "branchDs",
					   visible:false, lookupParam: {"returnFieldMap":{"targetBranchCode":"branchName"}}},
	              { name: 'targetBranchCode', type: 'S', length: 10,label: '车目的网点', editControl: {"type": "DBAutoComplete","lookupField": "targetBranch",
					   "onGetFilterField":"doGetFilterByBranch"}},
	              { name: 'driver', type: 'S', length: 30, displayWidth: 6,  label: '司机'},
	              { name: 'etd', type: 'D', length: 19,displayWidth: 19, label: '发车时间', displayFormat:'yyyy-MM-dd hh:mm:ss', validChars:'0123456789- :', valueStyle: 1},
	              { name: 'jobType', type: 'N', length: 6,displayWidth: 5, label: '作业类型',defaultValue : 1,visible:false},
	          	  {name: 'arrivalState', type : 'S',label : '到达状态',displayWidth : 15,length : 20,lookup: {dataset:"status"}}
		          ]; 
	DataSet.dsStowageCriteria = jslet.data.createDataset('stowageCriteria', tabFldCfg);
	/*----------配载数据集end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	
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
	/*-----------配载表定义end-----------------------------------------------------------------------------------------------------------------------------------------*/
	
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
	
	/*-----------7.事后配载 运单明细+运单货物明细 +明细查询条件start-----------------------------------------------------------------------------------------------------------------------------------------*/
	//查询条件
	tabFldCfg =[{ name: 'senderBranch', type: 'S', length: 30, label: '寄件网点',lookup:{dataset:"branchDs"}},
	            { name: 'receiverDestination', type: 'S', length: 30, label: '目的地方',lookup:{dataset:"destinationDs"}},
	            { name: 'receiverBranch', type: 'S', length: 30, label: '目的网点',lookup:{dataset:"branchDs"}}
	            ];
	DataSet.dsBillCriteria = jslet.data.createDataset('billCriteriaDs',tabFldCfg);
	

	//配载单明细(查询数据集)
	tabFldCfg =[{ name: 'keyStr', type: 'S', length: 5, label: '预配载联合主键', visible: false, readOnly: true},//库存编号stockid
	            { name: 'stockBranchCode', type: 'S', length: 30, label: '货物所在网点编号', visible: false, readOnly: true},
	            { name: 'tenantId', type: 'N', length: 11, label: '租户ID', visible: false, readOnly: true},//mergeSame:true,合并行
	            { name: 'billDetailId', type: 'N', length: 11, label: '运单明细ID', visible: false, readOnly: true},
	            { name: 'goodsId', type: 'S', length: 11, label: '货物ID', visible: false, readOnly: true},
	            { name: 'subsidiaryQuantity', type: 'N', length: 11, label: '辅助计算的数量，默认等于拆件数', visible: false, readOnly: true},
	            { name: 'stowageNo', type: 'S', displayWidth: 12, length: 11, label: '配载单号', visible: false, readOnly: true},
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
	            { name: 'unitOfVolume', type: 'N', length: 10, scale: 2, label: '单位体积', displayWidth:8, visible:false, readOnly: false},
	            { name: 'unitOfWeight', type: 'N', length: 10, scale: 2, label: '单位重量', displayWidth:8, visible:false, readOnly: false},
	            
	            { name: 'arrivalCount', type: 'N', length: 12, displayWidth: 6 , label: '送达件数', readOnly:true},
	            { name: 'arrivalVolume', type: 'N', length: 12, displayWidth: 6 , label: '送达体积', readOnly: true},
	            { name: 'arrivalWeight', type: 'N', length: 12, displayWidth: 6 , label: '送达重量', readOnly: true},
	            { name: 'transPortTypeId', type: 'N', length: 12, displayWidth: 6 , label: '运输类型', lookup: {dataset: 'dsTransportType'}, readOnly: true},
	            { name: 'shippingMethodId', type: 'N', length: 11, displayWidth: 8 , label: '送货方式', lookup: {dataset: 'dsShippingMethod'}, readOnly: true},
	            
	            { name: 'pickupMethodId', type: 'N', length: 12, displayWidth: 8 , label: '收货方式', lookup: {dataset: 'dsPickupMethod'}, readOnly: true},
	            { name: 'remark', type: 'S', length: 200, displayWidth: 15 , label: '备注', visible :true, readOnly: false}
	            ];
	DataSet.dsBillDetailQuery = jslet.data.createDataset('billDetailQueryDs', tabFldCfg);
	/*-----------事后配载 运单明细+运单货物明细 +明细查询条件start-----------------------------------------------------------------------------------------------------------------------------------------*/
	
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
	
	module.exports = DataSet;
});