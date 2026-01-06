
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Cache = require("common").bizcache,
		$ = require("$"), 
		Utils = require("common").utils, 
		Bizutils = require("bizutils"), 
		Synchronizer = require("common").synchronizer,	
		Clui = require("clui");
	var tabFldCfg = [];//定义dataset结构对象
	
	// 定义数据集对象
	var DataSet = {};
	
	// 加载同步器
    synchronizer = new Synchronizer(3);
	
	//用户信息
	var userCode = sessionStorage.getItem('userCode'),
		tenantCode = sessionStorage.getItem('tenantCode'),
		tenantId = sessionStorage.getItem('tenantId'),
		branchCode = sessionStorage.getItem('branchCode'),
		innerCode = sessionStorage.getItem('innerCode');
	
	//网点信息
	tabFldCfg = [
	             { name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
	             { name: 'innerCode', type: 'S', length: 10, label: '内部编码', visible: false},
	             { name: 'branchName', type: 'S', length: 10, label: '网点名称',visible : true}
	             ];
	DataSet.dsBranch = jslet.data.createDataset('branchDs',tabFldCfg, {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',
		autoRefreshHostDataset: true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.dsBranch.dataList(data);
    		
//----------update by wolf 2015-05-06	获得当前登录网点的中心网点----------------------------------
    		//获取当前登录网点的对象
    		var currentBranch;
    		$.each(data, function(key, value){
    			if(value.branchCode === branchCode){
    				currentBranch = value;
    			}
    		})
    		//1. 获取用户所在财务中心网点
    		var centernBranchCode ;
    		if(sessionStorage.getItem('isSettlementCenter') == 1){
    			centernBranchCode = sessionStorage.getItem('branchCode');
    		}else{
    			centernBranchCode = sessionStorage.getItem('settlementCenter');
    		} 
    		
    		findCenterVehicleType(centernBranchCode);	//过滤当前网点所在中心的车辆类型
//----------update by wolf 2015-05-06	获得当前登录网点的中心网点----------------------------------
    		
    		//------------判断用户登录网点是否具有预配载的权限
    		Cache.queryData("pub_branchsetting").done(function(settingData){
    			if(settingData){
    				for(var i=0,len=settingData.length; i<len; i++){
        				if(settingData[i].tenantId == tenantId && settingData[i].branchCode == branchCode){
        					DataSet.stowageRights = settingData[i].stowageRights;//#配载权限#可选值：1- 短驳； 2- 干线 
        				}
        			}
        			if(DataSet.stowageRights === 1){	//短驳无预配载权限
        				$("#btnSuccess").attr("disabled",true);
        				Clui.show("当前网点无干线配载权限！");
        			}
    			}
    		});
    		synchronizer.endTask();
    	}
    });
	
	//寄件网点，本网点+子网点
//	tabFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
//	           { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
//	           { name: 'branchName', type: 'S', length: 15, label: '网点名称',visible : true}
//	           ];
//	DataSet.dsTheirBranch = jslet.data.createDataset('dsTheirBranch',tabFldCfg, 
//			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
//			 autoRefreshHostDataset: true});
//	Cache.queryData("pub_branch").done(function(data){
//    	if(data){
//    		DataSet.dsTheirBranch.dataList(data);
//    		DataSet.dsTheirBranch.fixedFilter('like([innerCode], "' + innerCode + '%")');
//			DataSet.dsTheirBranch.filtered(true);
//			//查询条件，寄件网点默认是用户所在网点
//			DataSet.dsQuery.setFieldValue('senderBranch', branchCode);
//			console.log(DataSet.dsQuery.getFieldValue('senderBranch'));
//			DataSet.dsQuery.refreshControl()
//    	}else{
//    	}
//    }).fail(function(jqXHR, textStatus, errorThrown) {
//	});
	
	//车辆类型信息
	tabFldCfg=[
               { name: 'vehicleTypeCode', type: 'S', label: '车辆类型编号' ,displayWidth: 5, visible : false},
               { name: 'branchCode', type: 'S', label: '所属中心' ,displayWidth: 5, visible : false},
	           { name: 'vehicleTypeName', type: 'S',  label: '车辆类型' ,displayWidth: 5,  visible : true},
	           { name: 'volumeCapacity', type: 'N', label: '容量' , displayWidth: 5, visible : true},
	           { name: 'weightCapacity', type: 'N', label: '吨位' ,displayWidth: 5,  visible : true},
	           { name: 'length', type: 'N', label: '长度',displayWidth: 5, visible : true}
	           ];
	DataSet.vehicletypeDs = jslet.data.createDataset('vehicletypeDs' , tabFldCfg , 
			{keyField: 'vehicleTypeName' , codeField: 'vehicleTypeName' , nameField: 'vehicleTypeName', 
			 autoRefreshHostDataset: true});
//------update by wolf 2015-05-06 	过滤当前网点所在中心的车辆类型----------------------------
	function findCenterVehicleType(centernBranchCode){
		Cache.queryData("pub_vehicletype").done(function(data){
	    	if(data){
	    		DataSet.vehicletypeDs.dataList(data);
	    		DataSet.vehicletypeDs.fixedFilter('[branchCode]=="' + centernBranchCode + '"');
	    		DataSet.vehicletypeDs.filtered(true);
	    	}
	    	synchronizer.endTask();
	    }).fail(function(jqXHR, textStatus, errorThrown) {
		});
	}
//------update by wolf 2015-05-06 	过滤当前网点所在中心的车辆类型----------------------------	
	//目的地息
	tabFldCfg=[
               { name: 'destinationCode', type: 'S', length: 10 , label: '目的地编号' , visible : true},
	           { name: 'destinationName', type: 'S', length: 10 , label: '目的地' , visible : true},
	           { name: 'province', type: 'S', length: 10 , label: '省份' , visible : false},
	           { name: 'city', type: 'S', length: 10 , label: '市' , visible : false},
	           { name: 'branchCode', type: 'S', length: 10, label: '网点编号',visible : false}
	           ];
	DataSet.dsDestination = jslet.data.createDataset('dsDestination' , tabFldCfg , 
			{keyField: 'destinationCode' , codeField: 'destinationName' , nameField: 'destinationName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_destination").done(function(data){
    	if(data){
    		DataSet.dsDestination.dataList(data);
    	}
    	synchronizer.endTask();
    });
	
	//查询条件
	tabFldCfg =[
	            { name: 'senderBranch', type: 'S' , length: 12 , label: '寄件网点', lookup:{dataset:"branchDs"},editControl: {"type": "DBComboSelect"}},
	            { name: 'destinationName', type: 'S' , length: 12 , label: '目的地' ,lookup:{dataset:"dsDestination"}, editControl: {"type": "DBComboSelect"}},
	            { name: 'receiverBranch', type: 'S' , length: 12 , label: '目的网点' , lookup:{dataset:"branchDs"}, editControl: {"type": "DBComboSelect"}},
	            ];
	DataSet.dsQuery = jslet.data.createDataset('dsQuery',tabFldCfg);
	
	//预配置单明细
	tabFldCfg =[
	            { name: 'waybillNo', type: 'S', length: 8, label: '运单号',visible : true,mergeSame:true,readOnly:true},
	            { name: 'receiveRcustomerId', type: 'S', length: 12, label: '收件客户ID',visible : false,readOnly:true},
	            { name: 'receiveRcustomer', type: 'S', length: 9, label: '收件客户名称',visible : true,readOnly:true},
	            { name: 'senderBranch', type: 'S', length: 9, label: '寄件网点', readOnly:true, lookupSource : "branchDs" },
	            { name: 'stockBranchCode', type: 'S', length: 9, label: '库存网点',lookupSource : "branchDs", visible : true,readOnly:true},	//update by wolf 2015-05-11 BUG 740备注
	            { name: 'receiverDestination', type: 'S', length: 9, label: '目的地', readOnly:true, lookupSource : "dsDestination" },
	            /*{ name: 'senderBranchName', type: 'S', length: 9, label: '寄件网点',visible : true,readOnly:true},*/
	            { name: 'receiverBranch', type: 'S', length: 12, label: '目的网点', readOnly:true, lookupSource : "branchDs"},
	            
	            { name: 'createTime', type: 'D', length: 7, label: '运单日期', displayWidth: 11,visible : true,readOnly:true, displayFormat : 'yyyy-MM-dd hh:mm:ss'},
	            /*{ name: 'receiverBranchName', type: 'S', length: 9, label: '目的网点',visible : true,readOnly:true},*/
	            { name: 'goodsId', type: 'S', length: 12, label: '货物ID',visible : false,readOnly:true},
	            { name: 'goodsName', type: 'S', length: 9, label: '货物',visible : true,readOnly:true},
	            
	            { name: 'totalQuantity', type: 'N', length: 12, label: '运单中的件数',visible : false,readOnly:false},
	            { name: 'currStock', type: 'N', length: 10, label: '件数',visible : true,readOnly:true},
	            { name: 'totalVolume', type: 'N', length: 10, label: '体积',visible : true, scale: 2, readOnly:true},
	            { name: 'totalWeight', type: 'N', length: 10, label: '重量',visible : true, scale: 2, readOnly:true},
	            { name: 'quantity', type: 'N', length: 6, label: '拆分件数', required: true,visible : true,readOnly:false},
	            
	            { name: 'volume', type: 'N', length: 10, label: '拆分体积', required: true,visible : true, scale: 2, readOnly:false},
	            { name: 'weight', type: 'N', length: 10, label: '拆分重量', required: true,visible : true, scale: 2, readOnly:false},
	            { name: 'transPortTypeId', type: 'S', length: 4, label: '运输类型',visible : false,readOnly:true},
	            { name: 'transPortTypeName', type: 'S', length: 6, label: '运输类型',visible : true,readOnly:true},
	            { name: 'shippingMethodId', type: 'S', length: 12, label: '送货方式',visible : false,readOnly:true},
	            
	            { name: 'shippingMethodName', type: 'S', length: 7, label: '送货方式',visible : true,readOnly:true},
	            { name: 'pickupMethodId', type: 'S', length: 5, label: '收货方式',visible :false,readOnly:true},
	            { name: 'pickupMethodName', type: 'S', length: 7, label: '收货方式',visible :true,readOnly:true},
	            
	            { name: 'remark', type: 'S', length: 12, label: '备注',visible :true,readOnly:false},
	            { name: 'billDetailId', type: 'N', length: 12, label: '运单明细ID',visible :false,readOnly:true}
	            ];
	DataSet.dsPreStowageDetail = jslet.data.createDataset('dsPreStowageDetail',tabFldCfg);
	DataSet.dsPreStowageDetail.fixedIndexFields('waybillNo');
	
	//车辆信息明细
	tabFldCfg =[
	            { name: 'vehicleTypeName', type: 'S', displayWidth: 8, label: '车辆类型',
	            lookup: {dataset: 'vehicletypeDs',returnFieldMap:{weightCapacity:'weightCapacity',volumeCapacity:'volumeCapacity',length:'length'}}},
	            { name: 'weightCapacity', type: 'N', displayWidth: 8, label: '吨位', scale: 2, readOnly:true},
	            { name: 'length', type: 'N', displayWidth: 8, label: '长度', scale: 2, readOnly:true},
	            { name: 'volumeCapacity', type: 'N', displayWidth: 8, label: '容量', scale: 2, readOnly:true},
		        ];
	DataSet.dsVehicletype= jslet.data.createDataset('dsVehicletype',tabFldCfg);
	
	//合计数据
	tabFldCfg =[
	            { name: 'preStowageNo', type: 'S', length: 12, label: '预配载单号',readOnly:true},
	            { name: 'waybillQuantityTotal', type: 'N', length: 12, label: '总运单数',readOnly:true,defaultValue:0},
	            { name: 'quantityTotal', type: 'N', length: 12, label: '总货物件数',defaultValue:0,readOnly:true},
	            { name: 'volumeTotal', type: 'N', length: 10, label: '总货物体积',defaultValue:0, scale: 2, readOnly:true},
	            { name: 'weightTotal', type: 'N', length: 10, label: '总货物重量',defaultValue:0, scale: 2, readOnly:true},
	            { name: 'remark', type: 'S', length: 200, label: '备注', editControl:'DBTextArea'}
		        ];
	DataSet.dsCount= jslet.data.createDataset('dsCount',tabFldCfg);
	
	module.exports = DataSet;
});