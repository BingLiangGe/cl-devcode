define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var Cache = require("bizcache");//引入缓存包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	
	//用户信息
	var userCode = sessionStorage.getItem('userCode'),
		tenantCode = sessionStorage.getItem('tenantCode'),
		branchCode = sessionStorage.getItem('branchCode');
	
	/*----------4.目的网点信息（干线目的网点：其它中心网点所属网点）start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
	           { name: 'innerCode', type: 'S', length: 10, label: '内部编码', visible: false},
	           { name: 'branchName', type: 'S', length: 10, label: '网点名称'}];
	DataSet.dsDestinationBranch = jslet.data.createDataset('dsDestinationBranch',tabFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	//过滤目的网点
	function filterDestinationBranch(centerBranch){
		Cache.queryData("pub_branch").done(function(data){
			var centerInnerCode = centerBranch.innerCode;
	    	if(data){
	    		var destData = new Array();
	    		$.each(data, function(key, value){
	    			if(!value.innerCode){
	    				destData.push(value);
	    			}else if(value.innerCode.substr(0,centerInnerCode.length) !== centerInnerCode){
	    				destData.push(value);
	    			}
	    		})
	    		DataSet.dsDestinationBranch.dataList(destData);
	    	}else{
	    	}
	    }).fail(function(jqXHR, textStatus, errorThrown) {
		});
	}
	/*----------目的网点信息（干线目的网点：其它中心网点所属网点）end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	
	/*----------1. 获取用户的中心网点start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//var centerBranch;
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		var currentBranch;
    		$.each(data, function(key, value){
    			if(value.branchCode === branchCode){
    				currentBranch = value;
    			}
    		})
    		//1. 获取用户所在中心网点
    		var centerBranch = recursionQueryCenterBranch(data, currentBranch);
    		//2. 过滤掉本中心网点及其下级网点，因为干线是要选择其它中心的网点作为目的网点
    		filterDestinationBranch(centerBranch);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	// 递归查找用户所在网点的中心网点
	function recursionQueryCenterBranch(data, currentBranch){
		//1. 如果当前网点为空就跳出递归，返回空
		if(!currentBranch){
			return null;
		}
		//2. 如果当前网点就是中心，就返回本身
		if(currentBranch.branchType === 2
		   || currentBranch.branchType === 1){
			return currentBranch;
		}else{
		//2. 当前网点不是中心就递归查询父级网点，直到父级网点是中心网点，就返回
			var parentBranch;
			$.each(data, function(key, value){
				if(value.branchCode === currentBranch.parentBranch){
					parentBranch = value;
				}
			})
			return recursionQueryCenterBranch(data, parentBranch)
		}
	}
	/*----------获取用户的中心网点end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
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
	Cache.queryData("pub_vehiclesupplier").done(function(data){
    	if(data){
    		DataSet.dsVehiclesSupplier.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*----------供应商end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*----------2.车辆信息start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'vehicleId', type: 'N', length: 10, label: '车辆ID',visible : false},
	           { name: 'vehicleNo', type: 'S', length: 10, label: '车牌号'},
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
	/*----------车辆信息end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*----------3.网点信息start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
	           { name: 'branchName', type: 'S', length: 10, label: '网点名称'}];
	DataSet.dsBranch = jslet.data.createDataset('branchDs',tabFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.dsBranch.dataList(data);
    		DataSet.dsStowage.setFieldValue('depatureBranch',branchCode);//设置发车网点的默认值
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	/*----------网点信息end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	
	
	
	/*----------3.目的地信息start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg=[{ name: 'destinationCode', type: 'S', length: 10, label: '目的地编码'},
	           { name: 'destinationName', type: 'S', length: 10, label: '目的地名称'}];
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
	tabFldCfg = [{ name: 'routeBranch', type: 'S', length: 8, label: '网点', displayWidth:8, lookup: {dataset: "branchDs"} , readOnly:true},
	             { name: 'amount', type: 'N', length: 8, scale: 2, label: '金额', displayWidth: 12, readOnly:false, aggraded: true}]; 
	DataSet.dsRoute = jslet.data.createDataset('routeDs', tabFldCfg, {keyField: 'routeBranch', codeField: 'routeBranch', nameField: 'routeBranch'});
	/*----------配送线路费用end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*----------5.配载费用start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//费用类型
	tabFldCfg=[{ name: 'feeId', type: 'N', length: 5, label: '费用类型'},
	           { name: 'feeName', type: 'S', length: 5, label: '费用名称'},
	           { name: 'stage', type: 'N', length: 5, label: '业务环节',visible : false}]
	DataSet.dsFeeType = jslet.data.createDataset('feetypeDs',tabFldCfg,
			{keyField:'feeId',codeField:'feeName',nameField:'feeName',autoRefreshHostDataset: true});
	Cache.queryData('pub_fee').done(function(data){
    	if(data){
    		var dsdata=$.grep(data,function(value, key){
    		    return value.isEnabled === 1 && value.feeType === 2
    		    	&& (value.stage === 4 || value.stage === 5);
    		});
    		DataSet.dsFeeType.dataList(dsdata);
    		//console.log(dsdata);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//配载费用明细
	tabFldCfg = [{ name: 'feeId', type: 'S', length: 12, label: '费用名称', displayWidth:8,lookup:{dataset:"feetypeDs"}},
	             { name: 'amount', type: 'N', length: 12, scale: 2, label: '金额', displayWidth: 12, aggraded: true},
	             { name: 'feeAction',  type: 'S', length: 15, label: '操作', fixedValue: '<span class="tbl-cell-event">删除</span>', alignment: 'center', displayWidth: 5, readOnly: true, urlExpr: '"javascript:deleFeeAction()"'}
	            ]; 
	DataSet.dsStowageFee = jslet.data.createDataset('stowageFeeDs',tabFldCfg);
	// 预配载明细列
	window.deleFeeAction = function() {
		DataSet.dsStowageFee.deleteRecord();
	};
	/*----------配载费用end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------6.作业类型start-----------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg = [{ name: 'jobTypeId', type: 'S', length: 1, label: '作业类型ID',visible:false},
	             { name: 'jobTypeName', type: 'S', length: 12, label: '作业类型名称', displayWidth: 12}]; 
	DataSet.dsJobType = jslet.data.createDataset('jobtypeDs',tabFldCfg,
			{keyField:'jobTypeId',codeField:'jobTypeName',nameField:'jobTypeName',autoRefreshHostDataset: true});
	var data = [{jobTypeId: 1, jobTypeName: '干线'}];
	DataSet.dsJobType.dataList(data);
	/*-----------作业类型end-----------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------7.预配载货物明细查询start-----------------------------------------------------------------------------------------------------------------------------------------*/
	/*第一个弹出窗口的数据集*/
	tabFldCfg =[{ name: 'waybillNo', type: 'S', length: 12, label: '运单号',  displayWidth: 11,  mergeSame: true, readOnly: true},
	            { name: 'billDetailId', type: 'N', length: 5, label: '运单明细ID', visible: false, readOnly: true},
	            
	            { name: 'keyStr', type: 'S', length: 5, label: '预配载联合主键', visible: false, readOnly: true},//联合主键
				{ name: 'preStowageNo', type: 'N', length: 5, label: '预配载编号', visible: false, readOnly: true},//mergeSame:true,合并行
				{ name: 'stockBranchCode', type: 'N', length: 5, label: '货物所在网点编号', visible: false, readOnly: true},
	            { name: 'tenantId', type: 'N', length: 5, label: '租户ID', visible: false, readOnly: true},//mergeSame:true,合并行
	            
	            { name: 'receiver', type: 'S', length: 12,displayWidth: 6, label: '收货客户',  readOnly : true},
	            { name: 'senderBranch', type: 'S', length: 12, displayWidth: 8 , label: '寄件网点', readOnly: true, lookupSource : "branchDs" },
	            /*{ name: 'senderBranchName', type: 'S', length: 12, displayWidth: 6 , label: '寄件网点ID', visible: false, readOnly: true},*/
	            { name: 'receiverDestination', type: 'S', length: 12, displayWidth: 6 , label: '目的地编号', visible: false, readOnly: true},
	            { name: 'destinationName', type: 'S', length: 12, displayWidth: 8 , label: '目的地名称',  readOnly: true},
	            
	            { name: 'receiverBranch', type: 'S', length: 12, label: '目的网点',displayWidth: 8 , readOnly: true, lookupSource : "branchDs"},
	            /*{ name: 'receiverBranchName', type: 'S', length: 12, displayWidth: 8 , label: '目的网点',  readOnly: true},*/
	            { name: 'createTime', type: 'D', length: 12, displayWidth: 11, displayFormat : 'yyyy-MM-dd hh:mm:ss', label: '运单日期',  readOnly: true},
	            
	            
	            { name: 'stockBranchCode', type: 'S', length: 12, label: '库存中货物所在网点', visible : false},
	            
	            { name: 'goodsId', type: 'S', length: 12, label: '货物ID', visible: false, readOnly: true},
	            { name: 'goodsName', type: 'S', length: 12, displayWidth: 6 , label: '货物',  readOnly: true},
	            { name: 'stockQuantity', type: 'N', length: 12, displayWidth: 6 , label: '库存件数',  readOnly: true},
	            { name: 'currStock', type: 'N', length: 12, displayWidth: 6 , label: '可拆件数',  readOnly: true},
	            { name: 'stockVolume', type: 'N', length: 12, scale: 2, displayWidth: 6 , label: '库存体积',  readOnly: true},
	            
	            { name: 'stockWeight', type: 'N', length: 12, scale: 2, displayWidth: 6 , label: '库存重量',  readOnly: true},
	            { name: 'quantity', type: 'N', length: 12, displayWidth: 6 , label: '拆分件数',  readOnly:false},
	            { name: 'volume', type: 'N', length: 12, scale: 2, displayWidth: 6 , label: '拆分体积',  readOnly: false},
	            { name: 'weight', type: 'N', length: 12, scale: 2, displayWidth: 6 , label: '拆分重量',  readOnly: false},
	            
	            { name: 'unitOfVolume', type: 'N', length: 12, scale: 2, label: '单位体积', displayWidth:8, visible: false, readOnly: false},
	            { name: 'unitOfWeight', type: 'N', length: 12, scale: 2, label: '单位重量', displayWidth:8, visible: false, readOnly: false},
	            
	            { name: 'transPortTypeId', type: 'S', length: 12, displayWidth: 6 , label: '运输类型',visible : false,readOnly: true},
	            
	            { name: 'transPortTypeName', type: 'S', length: 12, displayWidth: 6 , label: '运输类型',  readOnly: true},
	            { name: 'shippingMethodId', type: 'S', length: 12, displayWidth: 6 , label: '送货方式',visible : false,readOnly: true},
	            { name: 'shippingMethodName', type: 'S', length: 12, displayWidth: 6 , label: '送货方式',  readOnly: true},
	            { name: 'pickupMethodId', type: 'S', length: 12, displayWidth: 6 , label: '收货方式', visible :false, readOnly: true},
	            { name: 'pickupMethodName', type: 'S', length: 12, displayWidth: 8 , label: '收货方式', readOnly: true},
	            { name: 'remark', type: 'S', length: 30, displayWidth: 15 , label: '备注', readOnly: false}
	            ];
	DataSet.dsPreSubDetailQuery = jslet.data.createDataset('preSubDetailQueryDs', tabFldCfg, 
			{keyField: 'keyStr', codeField: 'keyStr', nameField: 'keyStr', autoRefreshHostDataset: true});
	//预配载临时缓存数据集
	DataSet.dsPreSubDetailCache = jslet.data.createDataset('preSubDetailCacheDs', tabFldCfg,
			{keyField: 'keyStr', codeField: 'keyStr', nameField: 'keyStr', autoRefreshHostDataset: true});
	DataSet.dsPreSubDetailCache.dataList(null);
	/*-----------预配载货物明细查询end-----------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------7.事后配载 运单明细+运单货物明细 +明细查询条件start-----------------------------------------------------------------------------------------------------------------------------------------*/
	//查询条件
	tabFldCfg =[{ name: 'senderBranch', type: 'S', length: 12, label: '寄件网点',lookup:{dataset:"branchDs"}},
	            { name: 'receiverDestination', type: 'S', length: 12, label: '目的地',lookup:{dataset:"destinationDs"}},
	            { name: 'receiverBranch', type: 'S', length: 12, label: '目的网点',lookup:{dataset:"dsDestinationBranch"}}
	            ];
	DataSet.dsBillQuery = jslet.data.createDataset('billQueryDs',tabFldCfg);
	

	//配载单明细(查询数据集)（第二个窗口的数据集）
	tabFldCfg =[{ name: 'waybillNo', type: 'S', length: 12, displayWidth: 11, label: '运单号',  mergeSame: true, readOnly: true},
	            { name: 'tenantId', type: 'N', length: 5, label: '租户ID',visible : false,readOnly: true},//mergeSame:true,合并行
	            { name: 'receiveRcustomerId', type: 'S', length: 12, label: '收件客户ID',visible : false,readOnly: true},
	            { name: 'receiveRcustomer', type: 'S', length: 12, label: '收件客户名称',  readOnly: true},
	            
	            { name: 'receiver', type: 'S', length: 12, label: '收货客户',  readOnly : true},
	            { name: 'senderBranch', type: 'S', length: 12, label: '寄件网点', readOnly: true, lookupSource : "branchDs"},
	            /*{ name: 'senderBranchName', type: 'S', length: 12, label: '寄件网点ID', visible: false, readOnly: true},*/
	            { name: 'receiverDestination', type: 'S', length: 12, label: '目的地编号', visible: false, readOnly: true},
	            { name: 'destinationName', type: 'S', length: 12, label: '目的地名称', displayWidth:8,  readOnly: true},
	            
	            { name: 'receiverBranch', type: 'S', length: 12, label: '目的网点', displayWidth:8, readOnly: true, lookupSource : "branchDs"},
	            /*{ name: 'receiverBranchName', type: 'S', length: 12, label: '目的网点',  readOnly: true},*/
	            { name: 'createTime', type: 'D', length: 12, label: '运单日期', displayWidth: 11, displayFormat : 'yyyy-MM-dd hh:mm:ss',  mergeSame:false,readOnly: true},
	            
	            { name: 'billDetailId', type: 'N', length: 5, label: '配载明细编号',visible : false,readOnly: true},
	            { name: 'goodsId', type: 'S', length: 12, label: '货物ID',visible : false,readOnly: true},
	            { name: 'goodsName', type: 'S', length: 12, label: '货物', displayWidth: 5,  readOnly: true},
	            
	            { name: 'stockBranchCode', type: 'S', length: 12, label: '库存中货物所在网点', visible : false},
	            
	            { name: 'totalQuantity', type: 'N', length: 12, label: '运单中的件数',visible : false,readOnly: false},
	            { name: 'currStock', type: 'N', length: 12, label: '件数', displayWidth:6,   readOnly: true},
	            { name: 'totalVolume', type: 'N', length: 12, scale: 2, label: '体积', displayWidth:6,  readOnly: true},
	            { name: 'totalWeight', type: 'N', length: 12, scale: 2, label: '重量', displayWidth:6,  readOnly: true},
	            { name: 'quantity', type: 'N', length: 12, label: '拆分件数', displayWidth:8,  readOnly: false},
	            
	            { name: 'volume', type: 'N', length: 12, scale: 2, label: '拆分体积', displayWidth:8, visible: false, readOnly: false},
	            { name: 'weight', type: 'N', length: 12, scale: 2, label: '拆分重量', displayWidth:8, visible: false, readOnly: false},
	            
	            { name: 'unitOfVolume', type: 'N', length: 12, scale: 2, label: '单位体积', visible: false, displayWidth:8, readOnly: false},
	            { name: 'unitOfWeight', type: 'N', length: 12, scale: 2, label: '单位重量', visible: false, displayWidth:8, readOnly: false},
	            
	            { name: 'transPortTypeId', type: 'S', length: 12, label: '运输类型', visible : false,readOnly: true},
	            { name: 'transPortTypeName', type: 'S', length: 12, label: '运输类型',displayWidth:8,  readOnly: true},
	            { name: 'shippingMethodId', type: 'S', length: 12, label: '送货方式', visible : false,readOnly: true},
	            
	            { name: 'shippingMethodName', type: 'S', length: 12, label: '送货方式',  readOnly: true},
	            { name: 'pickupMethodId', type: 'S', length: 12, label: '收货方式', visible :false,readOnly: true},
	            { name: 'pickupMethodName', type: 'S', length: 12, label: '收货方式',readOnly: true},
	            { name: 'remark', type: 'S', length: 30, label: '备注',visible :true, readOnly: false}
	            ];
	DataSet.dsStowageDetailQuery = jslet.data.createDataset('stowageDetailQueryDs', tabFldCfg);
	
	//修改备注信息
	DataSet.dsStowageDetailQuery.onFieldChange(function(fieldName,fieldValue){
		var quantity = DataSet.dsStowageDetailQuery.getFieldValue('quantity');
		var goodsName = DataSet.dsStowageDetailQuery.getFieldValue('goodsName');
		if(fieldName=='quantity'){
			DataSet.dsStowageDetailQuery.setFieldValue('remark','配载' + quantity + '件' + goodsName);
		}
	});
	/*-----------事后配载 运单明细+运单货物明细 +明细查询条件start-----------------------------------------------------------------------------------------------------------------------------------------*/
	
	
	/*-----------8.配载明细表数据集(需要保存)start-----------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg =[
	            { name: 'tenantid', type: 'N', length: 5, label: '租户ID'},
	            { name: 'stowageno', type: 'S', length: 12, label: '配载单号'},
	            { name: 'waybillno', type: 'S', length: 12, label: '运单号'},
	            { name: 'subquantity', type: 'N', length: 5, label: '拆件数'},
	            { name: 'subvolume', type: 'N', length: 5, scale: 2, label: '拆件体积'},
	            
	            { name: 'subweight', type: 'N', length: 5, scale: 2, label: '拆件重量'}
	            ];
	DataSet.dsStowageDetail = jslet.data.createDataset('stowageDetailDs',tabFldCfg);
	/*-----------配载明细表数据集(需要保存)end-----------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------9.配载货物明细表数据集(需要保存)start-----------------------------------------------------------------------------------------------------------------------------------------*/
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
	/*-----------配载货物明细表数据集(需要保存)end-----------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------9.预配载数据(查看)start-----------------------------------------------------------------------------------------------------------------------------------------*/
	tabFldCfg =[
	           
	            { name: 'tenantId', type: 'N', length: 5,displayWidth: 4, label: '租户ID', visible: false},
	            { name: 'status', type: 'S', length: 12,displayWidth: 5, label: '状态'},
	            { name: 'preStowageNo', type: 'S', length: 18, displayWidth: 15 ,label: '预配载单号'},
	            { name: 'branchCode', type: 'S', length: 12, displayWidth: 10,label: '目的网点', lookup:{dataset:"branchDs"}},
	            { name: 'billCount', type: 'N', length: 12, displayWidth: 5,label: '运单数'},
	            
	            { name: 'totalQuantity', type: 'N', length: 5,displayWidth: 5, label: '拆件数'},
	            { name: 'totalVolume', type: 'N', length: 5, scale: 2, displayWidth: 5, label: '拆件体积'},
	            { name: 'totalWeight', type: 'N', length: 5, scale: 2, displayWidth: 5, label: '拆件重量'},
	            { name: 'preDetailAction',  type: 'S', length: 15, label: '操作', fixedValue: '明细', displayWidth: 5, readOnly: true, urlExpr: '"javascript:rowDetailAction(\'" +[preStowageNo] + "\')"', urlTarget:'_self'}
	            ];
	DataSet.dsPreStowage = jslet.data.createDataset('preStowageDs',tabFldCfg);
	// 选择行
	window.rowCheckedAction = function(){
		DataSet.checkedRow();
	}
	
	// 预配载明细列
	window.rowDetailAction = function(preStowageNo) {
		DataSet.showPage(preStowageNo);
	};
	/*-----------预配载数据(查看)end-----------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------10.配载表定义start-----------------------------------------------------------------------------------------------------------------------------------------*/
	var tabFldCfg = [
				    { name: 'transPortjobNo', type: 'N', length: 12, label: '运输作业编号', displayWidth: 12,visible : false},
					{ name: 'tenantId ', type: 'N', length: 12, label: '公司ID',visible : false},
				   	{ name: 'stowageNo', type: 'S', length: 12,label: '配载单号', displayWidth: 12,readOnly: true},//unique: true,
				   	{ name: 'preStowageNo', type: 'S', length: 12,label: '预配载单号', visible: false, displayWidth: 12,readOnly: true},
				   	{ name: 'jobType', type: 'S', length: 12,label: '作业类型', displayWidth: 12,lookup:{dataset:"jobtypeDs"},required: true},
				   	{ name: 'transPortjobBo', type: 'S', length: 12,label: '运输作业编号',displayWidth: 12,visible : false},
				 	
				   	{ name: 'stowageType', type: 'N', length: 12,label: '配载单类型',displayWidth: 12,visible : false},
				   	{ name: 'ETD', type: 'D',length : 20,label: '发车时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15},
				   	{ name: 'ETA', type: 'D',length : 20,label: '预到时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15},
				   	{ name: 'branchCode', type: 'S', length: 10, label: '网点编码'},
			        { name: 'branchName', type: 'S', length: 10, label: '网点名称'},
				   	
			        { name: 'depatureBranch', type: 'S', length: 8,label: '发车网点',displayWidth: 8,lookup:{dataset:"branchDs"},required: true,readOnly: true},
				   	{ name: 'viaBranch', type: 'S', length: 8,label: '途经网点',displayWidth: 8,lookup:{dataset:"branchDs"}},
				    { name: 'targetBranch', type: 'S', length: 8,label: '车目的网点', displayWidth: 8,lookup:{dataset:"dsDestinationBranch"}, required: true},
//					{ name: 'vehicleSupplierId', type: 'S', length: 12, label: '车辆供应商', displayWidth: 8,required: true,lookup: {dataset: 'vehiclesupplierDs'}},
//					{ name: 'vehicleSupplier', type: 'S', length: 12, label: '供应商名称', displayWidth: 8,required: true},
//					{ name: 'vehicle', type: 'S', length: 12,label: '车牌号',required: true,
//						lookup: {dataset: 'vehicleidDs',returnFieldMap:{vehicleNo: 'vehicleNo',vehicleSupplierId:'supplierId',vehicleSupplierId:'supplierId',tel:'tel',contactor:'contactor',vehicleSupplier:'supplierId.supplierName'}}},
					
					{ name: 'vehicleSupplier', type: 'S', length: 12, label: '车辆供应商', displayWidth: 8,required: true},
					{ name: 'vehicleSupplierId', type: 'S', length: 12, label: '车辆供应商', displayWidth: 8,
						lookup: {dataset: 'vehiclesupplierDs', returnFieldMap:{vehicleSupplier: 'supplierName'}}, visible :false},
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
					{ name: 'stowageSubDetails', type: 'V', label: '配载货物明细列表', subDataset:DataSet.dsStowageSubDetail},
				]; 
	DataSet.dsStowage = jslet.data.createDataset('stowageDs',tabFldCfg);
	/*-----------配载表定义end-----------------------------------------------------------------------------------------------------------------------------------------*/
	module.exports = DataSet;
});