define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var Cache = require("bizcache");//引入缓存包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	
	//用户信息
	var userCode = sessionStorage.getItem('userCode'),
		tenantCode = sessionStorage.getItem('tenantCode'),
		branchCode = sessionStorage.getItem('branchCode');
	/*----------4.目的网点信息（干线目的网点：其它中心网点所属网点）start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
	           { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : true, visible: false},
	           { name: 'branchName', type: 'S', length: 10, label: '网点名称',visible : true}];
	DataSet.dsDestinationBranch = jslet.data.createDataset('dsDestinationBranch',tabFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	/*----------目的网点信息（干线目的网点：其它中心网点所属网点）end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------6.作业类型start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg = [{ name: 'jobTypeId', type: 'N', length: 1, label: '作业类型ID',visible:false},
	             { name: 'jobTypeName', type: 'S', length: 12, label: '作业类型名称', displayWidth: 12}]; 
	DataSet.dsJobType = jslet.data.createDataset('jobtypeDs',tabFldCfg,
			{keyField:'jobTypeId',codeField:'jobTypeName',nameField:'jobTypeName',autoRefreshHostDataset: true});
	data=[{jobTypeId:1, jobTypeName:'干线'},
	      {jobTypeId:2, jobTypeName:'短驳'}];
	DataSet.dsJobType.dataList(data);
	/*-----------作业类型end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*----------1. 根据用户所属网点确定作业类型start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		var currentBranch;
    		$.each(data, function(key, value){
    			if(value.branchCode === branchCode){
    				currentBranch = value;
    			}
    		})
    		DataSet.currentBranch = currentBranch;
    		//1. 本网点的配载权限，决定了配载类型（短驳、干线）
    		if(currentBranch.stowageRights === 1){
    			DataSet.dsJobType.fixedFilter('[jobTypeId] == 2');//显示短驳
    			DataSet.dsJobType.filtered(true);
    			//给定作业类型默认值
    			DataSet.dsStowage.setFieldValue('jobType', 2);
    		}else {
    			//给定作业类型默认值
    			DataSet.dsStowage.setFieldValue('jobType', 1);
    		}
    	}else{
    	}
    })
    .fail(function(jqXHR, textStatus, errorThrown) {
    	
	});
	/*----------根据用户所属网点确定作业类型end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	
	/*-----------1.供应商start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'supplierId', type: 'N', length: 12, label: '供应商ID',visible : false},
	           { name: 'tenantId', type: 'S', length: 12, label: '租户ID',visible : false},
	           { name: 'branchCode', type: 'S', length: 12, label: '网点编号',visible : false},
	           { name: 'supplierCode', type: 'S', length: 5, label: '编号',visible : true},
	           { name: 'supplierName', type: 'S', length: 15, label: '供应商名称',visible : true},
	           { name: 'tel', type: 'S', length: 12, label: '联系电话',visible : false},
	           { name: 'chief', type: 'S', length: 12, label: '联系人',visible : false},
	           { name: 'settlementPeriod', type: 'S', length: 12, label: '大区',visible : false}];
	DataSet.dsVehiclesSupplier = jslet.data.createDataset('vehiclesupplierDs',tabFldCfg, 
			{keyField: 'supplierId',codeField: 'supplierName', nameField: 'supplierName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_vehiclesupplier").done(function(data){
    	if(data){
    		DataSet.dsVehiclesSupplier.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*-----------供应商end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------2.车辆信息start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'vehicleId', type: 'N', length: 10, label: '车辆ID',visible : false},
	           { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号',visible : true},
	           { name: 'tenantId', type: 'N', length: 12, label: '租户ID',visible : false},
	           { name: 'branchCode', type: 'S', length: 12, label: '区域编号',visible : false},
	           { name: 'supplierId', type: 'N', length: 12, label: '供应商编号',visible : false,lookup: {dataset: 'vehiclesupplierDs'}},
	           { name: 'tel', type: 'S', length: 12, label: '联系电话',visible : false},
	           { name: 'contactor', type: 'S', length: 12, label: '联系人',visible : false},
	           { name: 'vehicleTypeId', type: 'N', length: 12, label: '车辆类型',visible : false}];
	
	DataSet.dsVehicles = jslet.data.createDataset('vehicleidDs',tabFldCfg, 
			{keyField: 'vehicleId',codeField: 'vehicleNo', nameField: 'vehicleNo', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_vehicle").done(function(data){
    	if(data){
    		DataSet.dsVehicles.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*-----------车辆信息end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------3.网点信息start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
	           { name: 'branchName', type: 'S', length: 10, label: '网点名称'}];
	DataSet.dsBranch = jslet.data.createDataset('branchDs',tabFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.dsBranch.dataList(data);
    		DataSet.dsStowage.setFieldValue('depatureBranch',branchCode);//设置发车网点的默认值
    		//寄件网点不指定默认值，和产品确定过DataSet.dsBillQuery.setFieldValue('senderBranch', branchCode);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*-----------网点信息end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------3.目的地信息start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'destinationCode', type: 'S', length: 10, label: '目的地编码',visible : true},
	           { name: 'destinationName', type: 'S', length: 10, label: '目的地名称',visible : true}];
	DataSet.dsDestination = jslet.data.createDataset('destinationDs',tabFldCfg, 
			{keyField: 'destinationCode',codeField: 'destinationName', nameField: 'destinationName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_destination").done(function(data){
    	if(data){
    		DataSet.dsDestination.dataList(data);
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*-----------目的地信息end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------4.配送线路费用start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg = [{ name: 'routeBranch', type: 'S', length: 8, label: '网点', displayWidth:8, lookup:{dataset:"branchDs"}, readOnly:true},
	             { name: 'amount', type: 'N', length: 8, label: '金额', displayWidth: 10, scale: 2, readOnly:false, aggraded: true}]; 
	DataSet.dsRoute = jslet.data.createDataset('routeDs',tabFldCfg, {keyField: 'routeBranch', codeField: 'routeBranch', nameField: 'routeBranch'});
	/*-----------配送线路费用end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------5.配载费用start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//费用类型
	tabFldCfg=[{ name: 'feeId', type: 'N', length: 5, label: '费用类型',visible : true},
	           { name: 'feeName', type: 'S', length: 5, label: '费用名称',visible : true},
	           { name: 'stage', type: 'N', length: 5, label: '业务环节',visible : false}]
	//全部费用类型
	DataSet.dsFeeAllType = jslet.data.createDataset('feetypeAllDs',tabFldCfg,
			{keyField:'feeId',codeField:'feeName',nameField:'feeName',autoRefreshHostDataset: true});
	//干线或短驳费用类型
	DataSet.dsFeeType = jslet.data.createDataset('feetypeDs',tabFldCfg,
			{keyField:'feeId',codeField:'feeName',nameField:'feeName',autoRefreshHostDataset: true});
	
	Cache.queryData('pub_fee').done(function(data){
    	if(data){
    		var dsdata=$.grep(data,function(value, key){
    		    return value.isEnabled === 1 && value.feeType === 2
    		    && (value.stage === 4 || value.stage === 5);
    		});
    		DataSet.dsFeeType.dataList(dsdata);
    		console.log(dsdata);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//配载费用明细
	tabFldCfg = [{ name: 'feeId', type: 'S', length: 12, label: '费用名称', displayWidth:8,lookup:{dataset:"feetypeDs"}},
	             { name: 'amount', type: 'N', length: 12, label: '金额', displayWidth: 10, scale: 2, aggraded: true},
	             { name: 'feeAction',  type: 'S', length: 15, label: '操作', fixedValue: '<span class="tbl-cell-event">删除</span>', alignment: 'center', displayWidth: 4, readOnly: true, urlExpr: '"javascript:deleFeeAction()"'}
	            ]; 
	DataSet.dsStowageFee = jslet.data.createDataset('stowageFeeDs',tabFldCfg);
	// 预配载明细列
	window.deleFeeAction = function() {
		DataSet.dsStowageFee.deleteRecord();
	};
	/*-----------配载费用end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	
	/*-----------7.事后配载 运单明细+运单货物明细 +明细查询条件start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//查询条件
	tabFldCfg =[{ name: 'senderBranch', type: 'S', length: 12, label: '寄件网点',lookup:{dataset:"branchDs"}, readOnly:false},
	            { name: 'receiverDestination', type: 'S', length: 12, label: '目的网点',lookup:{dataset:"destinationDs"}, readOnly:false},
	            { name: 'receiverBranch', type: 'S', length: 12, label: '目的网点',lookup:{dataset:"branchDs"}, readOnly:false},
	            { name: 'wayBillUnit', type: 'S', length: 60, label: '运单定位', visible: false},
	            ];
	DataSet.dsBillQuery = jslet.data.createDataset('billQueryDs',tabFldCfg);
	
	//配载单明细(查询数据集)
	tabFldCfg =[{ name: 'waybillNo', type: 'S', length: 12, label: '运单号', mergeSame: true, readOnly:true},
	            { name: 'tenantId', type: 'N', length: 5, label: '租户ID',visible : false,readOnly:true},//mergeSame: true,合并行
	            { name: 'receiveRcustomerId', type: 'S', length: 12, label: '收件客户ID',visible : false, mergeSame: true, mergeSameBy: 'waybillNo', readOnly:true},
	            { name: 'receiveRcustomer', type: 'S', length: 12, label: '收件客户', displayWidth: 9, mergeSame: true, mergeSameBy: 'waybillNo', readOnly:true},
	            { name: 'senderBranch', type: 'S', length: 12, label: '寄件网点', readOnly:true, displayWidth: 8,  mergeSame: true, mergeSameBy: 'waybillNo', lookupSource : "branchDs"},
	            /*{ name: 'senderBranchName', type: 'S', length: 12, label: '寄件网点ID',readOnly:true},*/
	            { name: 'senderBranch', type: 'S', length: 12, label: '寄件网点编号',visible : false,readOnly:true},
	            
	            { name: 'receiverDestination', type: 'S', length: 12, label: '目的地编号',visible : false,readOnly:true},
	            { name: 'destinationName', type: 'S', length: 12, label: '目的地', displayWidth: 8,  mergeSame: true, mergeSameBy: 'waybillNo', readOnly:true},
	            
	            { name: 'receiverBranch', type: 'S', length: 12, label: '目的网点', readOnly:true, displayWidth: 8,  mergeSame: true, mergeSameBy: 'waybillNo', lookupSource : "branchDs"},
	            /*{ name: 'receiverBranchName', type: 'S', length: 12, label: '目的网点',readOnly:true},*/
	            { name: 'createTime', type: 'D', length: 12, label: '运单日期', displayWidth: 11, displayFormat : 'yyyy-MM-dd hh:mm:ss', mergeSame: true,  mergeSameBy: 'waybillNo', readOnly:true},
	            
	            { name: 'billDetailId', type: 'N', length: 5, label: '配载明细编号',visible : false,readOnly:true},
	            
	            { name: 'goodsId', type: 'S', length: 12, label: '货物ID',visible : false,readOnly:true},
	            { name: 'goodsName', type: 'S', length: 12, label: '货物', displayWidth: 8, readOnly:true},
	            { name: 'stockBranchCode', type: 'S', length: 12, label: '库存中货物所在网点',visible : false},
	            
	            { name: 'totalQuantity', type: 'N', length: 12, label: '运单中的件数',visible : false,readOnly:false},
	            { name: 'currStock', type: 'N', length: 12, label: '件数', displayWidth: 8, readOnly:true},
	            { name: 'totalVolume', type: 'N', length: 12, label: '体积', displayWidth: 8, readOnly:true},
	            { name: 'totalWeight', type: 'N', length: 12, label: '重量', displayWidth: 8, scale: 2, readOnly:true},
	            { name: 'quantity', type: 'N', length: 12, label: '拆分件数', displayWidth: 8, readOnly:false},
	            
	            { name: 'volume', type: 'N', length: 12, label: '拆分体积', displayWidth: 8, scale: 2, readOnly:false},
	            { name: 'weight', type: 'N', length: 12, label: '拆分重量', displayWidth: 8, scale: 2, readOnly:false},
	            
	            { name: 'unitOfVolume', type: 'N', length: 12, scale: 2, label: '单位体积', visible: false, displayWidth:8, readOnly: false},
	            { name: 'unitOfWeight', type: 'N', length: 12, scale: 2, label: '单位重量', visible: false, displayWidth:8, readOnly: false},
	            
	            { name: 'transPortTypeId', type: 'S', length: 12, label: '运输类型',visible : false,readOnly:true},
	            { name: 'transPortTypeName', type: 'S', length: 12, label: '运输类型', displayWidth: 8, readOnly:true},
	            { name: 'shippingMethodId', type: 'S', length: 12, label: '送货方式',visible : false,readOnly:true},
	            
	            { name: 'shippingMethodName', type: 'S', length: 12, label: '送货方式', displayWidth: 8, readOnly:true},
	            { name: 'pickupMethodId', type: 'S', length: 12, label: '收货方式',visible :false,readOnly:true},
	            { name: 'pickupMethodName', type: 'S', length: 12, label: '收货方式', displayWidth: 8, readOnly:true},
	            { name: 'remark', type: 'S', length: 30, label: '备注', displayWidth: 10, readOnly:false}
	            ];
	DataSet.dsStowageDetailQuery = jslet.data.createDataset('stowageDetailQueryDs',tabFldCfg);
	
	/*-----------事后配载 运单明细+运单货物明细 +明细查询条件start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------8.配载明细表数据集(需要保存)start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg =[
	            { name: 'tenantid', type: 'N', length: 5, label: '租户ID'},
	            { name: 'stowageno', type: 'S', length: 12, label: '配载单号'},
	            { name: 'waybillno', type: 'S', length: 12, label: '运单号'},
	            { name: 'subquantity', type: 'N', length: 5, label: '拆件数'},
	            { name: 'subvolume', type: 'N', length: 5, scale: 2, label: '拆件体积'},
	            
	            { name: 'subweight', type: 'N', length: 5, scale: 2, label: '拆件重量'}
	            ];
	DataSet.dsStowageDetail = jslet.data.createDataset('stowageDetailDs',tabFldCfg);
	/*-----------配载明细表数据集(需要保存)end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------9.配载货物明细表数据集(需要保存)start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg =[
	            { name: 'tenantid', type: 'N', length: 5, label: '租户ID'},
	            { name: 'stowageno', type: 'S', length: 12, label: '配载单号'},
	            { name: 'waybillno', type: 'S', length: 12, label: '运单号'},
	            { name: 'billdetailid', type: 'N', length: 12, label: '货物编号'},
	            { name: 'quantity', type: 'N', length: 5, label: '拆件数'},
	            { name: 'volume', type: 'N', length: 5, scale: 2, label: '拆件体积'},
	            
	            { name: 'weight', type: 'N', length: 5, scale: 2, label: '拆件重量'},
	            { name: 'stockBranchCode', type: 'S', length: 12, label: '库存中货物所在网点', visible : false}
	            ];
	DataSet.dsStowageSubDetail = jslet.data.createDataset('stowageSubDetailDs',tabFldCfg);
	/*-----------配载货物明细表数据集(需要保存)end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------10.配载表定义start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	var tabFldCfg = [
				    { name: 'transPortjobNo', type: 'N', length: 12, label: '运输作业编号', displayWidth: 12,visible : false},
					{ name: 'tenantId ', type: 'N', length: 12, label: '公司ID',visible : false},
				   	{ name: 'stowageNo', type: 'S', length: 12,label: '配载单号', displayWidth: 12,readOnly:true},//unique: true,
				   	{ name: 'jobType', type: 'S', length: 12,label: '作业类型', displayWidth: 12,lookup:{dataset:"jobtypeDs"}, required: true},
				   	{ name: 'transPortjobBo', type: 'S', length: 12,label: '运输作业编号',displayWidth: 12,visible : false},
				 	
				   	{ name: 'stowageType', type: 'N', length: 12,label: '配载单类型',displayWidth: 12,visible : false},
				   	{ name: 'ETD', type: 'D',length : 20,label: '发车时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15},
				   	{ name: 'ETA', type: 'D',length : 20,label: '预到时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15},
				   	{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
			        { name: 'branchName', type: 'S', length: 10, label: '网点名称'},
				   	
			        { name: 'depatureBranch', type: 'S', length: 8,label: '发车网点',displayWidth: 8,lookup:{dataset:"branchDs"},required: true, readOnly: true},
				   	{ name: 'viaBranch', type: 'S', length: 8,label: '途经网点',displayWidth: 8,lookup:{dataset:"branchDs"}},
				    { name: 'targetBranch', type: 'S', length: 8,label: '车目的网点', displayWidth: 8,lookup:{dataset:"dsDestinationBranch"},required: true},
				    { name: 'vehicleSupplier', type: 'S', length: 12, label: '车辆供应商', displayWidth: 8,required: true, },
				    { name: 'vehicleSupplierId', type: 'S', length: 12, label: '车辆供应商', displayWidth: 8,
						lookup: {dataset: 'vehiclesupplierDs', returnFieldMap:{vehicleSupplier: 'supplierName'}}, visible :false},
					
					/*车牌号。这里只能选择不能修改
					 * { name: 'vehicle', type: 'S', length: 12,label: '车牌号',required: true,
						lookup: {dataset: 'vehicleidDs',returnFieldMap:{vehicleNo: 'vehicleNo',vehicleSupplierId:'supplierId',vehicleSupplierId:'supplierId',tel:'tel',contactor:'contactor',vehicleSupplier:'supplierId.supplierName'}}},*/

					//车牌号，可以选择也可以修改
					{ name: 'vehicleNo', type: 'S', length: 12,label: '车牌号', displayWidth: 8,required: true},
					{ name: 'vehicleId', type: 'S', length: 12,label: '车牌号',
						lookupParam:{ returnFieldMap:{vehicleNo: 'vehicleNo',vehicleSupplierId:'supplierId',vehicleSupplierId:'supplierId',tel:'tel',contactor:'contactor',vehicleSupplier:'supplierId.supplierName'}},
						lookupSource : "vehicleidDs", visible :false,
						editControl: "DBSelect"},

					{ name: 'contactor', type: 'S', length: 12, label: '联系人', displayWidth: 8,required: true},
					{ name: 'tel', type: 'S', length: 12,label: '联系人电话', displayWidth: 8,required: true},
					
					{ name: 'vehicleLicense', type: 'S', length: 12, label: '行驶证号', displayWidth: 8},
					{ name: 'vehicleLicenseAttach', type: 'S', length: 12, label: '行驶证附件', displayWidth: 8},
					{ name: 'driver', type: 'S', length: 12, label: '司机', displayWidth: 8},
					
					{ name: 'drivingLicense', type: 'S', length: 12, label: '驾照号', displayWidth: 8},
					{ name: 'drivingLicenseAttach', type: 'S', length: 12, label: '驾照附件', displayWidth:8},
					{ name: 'loadingMapAttach', type: 'S', length: 12, label: '装车图案', displayWidth:8},
					{ name: 'creator', type: 'S', length: 12,label: '操作人',displayWidth: 8},
					{ name: 'createTime', type: 'D', length : 20,label: '操作时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15},
					{ name: 'remark', type: 'S', length: 12, label: '备注', displayWidth: 12},
					{ name: 'feeDetails', type: 'V', label: '费用明细', subDataset: DataSet.dsStowageFee},
					{ name: 'routeDetails', type: 'V', label: '配送线路', subDataset: DataSet.dsRoute},
					{ name: 'stowageDetails', type: 'V', label: '配载明细列表', subDataset:DataSet.dsStowageDetail},
					{ name: 'stowageSubDetails', type: 'V', label: '配载货物明细列表', subDataset:DataSet.dsStowageSubDetail}
					
				]; 
	DataSet.dsStowage = jslet.data.createDataset('stowageDs',tabFldCfg);
	/*-----------配载表定义end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	module.exports = DataSet;
});