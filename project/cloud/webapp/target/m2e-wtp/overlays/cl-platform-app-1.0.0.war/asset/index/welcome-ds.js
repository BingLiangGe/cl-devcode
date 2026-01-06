define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
	    Utils = require('common').utils,
	    Cache = require("common").bizcache;//引入缓存包
	
	//定义数据集对象
	var DataSet = {};
	
	//定义运单属性
    var wayBillFldCfg = [
	   	{ name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"dsSenderBranch"},label: '寄件网点', displayWidth: 10},
	   	{ name: 'createTime', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 12, readOnly:false},
	   	{ name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"dsBranch"},label: '目的网点', displayWidth: 10},
	   	{ name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"dsDestination"},label: '目的地', displayWidth: 6},
	   	{ name: 'state', type: 'N', length: 4,label: '运单状态',lookup: {dataset:"state"}, nullText:'(空)',displayWidth: 6}
	 ]; 
	DataSet.dsWayBill = jslet.data.createDataset('dsWayBill',wayBillFldCfg, {autoRefreshHostDataset : false});
	DataSet.dsWayBillcopy = jslet.data.createDataset('dsWayBillcopy',wayBillFldCfg, {autoRefreshHostDataset : false});
	
	DataSet.dsWayBillState = jslet.data.createDataset('dsWayBillState', wayBillFldCfg, {
   		keyField : 'state',
   		autoRefreshHostDataset: true
   	});
	
	//定义查询运单属性
    var criteriaFldCfg = [
	   	{ name: 'senderBranch', type: 'S', length: 50, lookupSource: "dsSenderBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"},label: '寄件网点', displayWidth: 10},
	   	{ name: 'createTime', type: 'D', label: '下单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:false,required: true, valueStyle: 1},
	   	{ name: 'receiverBranch', type: 'S', length: 50,lookupSource: "dsBranch",editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"},label: '目的网点', displayWidth: 10},
	   	{ name: 'receiverDestination', type: 'S', length: 50, lookupSource: "dsDestination", label: '目的地', displayWidth: 6,lookupParam: {"returnFieldMap":{"receiverBranch":"branchCode"}},editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetDestinationFilterField"}},
	   	{ name: 'state', type: 'N', length: 4,label: '运单状态',lookup: {dataset:"state"}, nullText:'(空)',displayWidth: 6}
	]; 
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',criteriaFldCfg, {autoRefreshHostDataset : false});
	DataSet.dsCriteriaCopy = jslet.data.createDataset('dsCriteriaCopy',criteriaFldCfg, {autoRefreshHostDataset : false});
	//定义车辆查询
	fldCfg = [
	  		 { name: 'depatureBranch', type: 'S', length: 10,label: '发车网点',
					editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByBranch"}, lookup:{dataset: "branchDs"}},	
			 { name: 'etd', type: 'D', length: 19,displayWidth: 19, label: '发车时间', displayFormat:'yyyy-MM-dd hh:mm:ss', validChars:'0123456789- :', valueStyle: 1},
			 { name: 'jobType', type: 'N', length: 6,displayWidth: 5, label: '作业类型',defaultValue : 1,visible:false},
			 {name: 'arrivalState', type : 'S',label : '到达状态',displayWidth : 15,length : 20,lookup: {dataset:"status"},defaultValue:'0'}
	  	];
	DataSet.dsVehicleCriteria = new jslet.data.createDataset('dsVehicleCriteria', fldCfg);
	  	
	 // 定义车辆表的表头属性
		fldCfg = [		          
			{ name: 'stowageNo', type: 'S', length: 12, label: '配载单号', displayWidth: 10, aggraded: true}
		];

	// 创建表的数据集
	DataSet.dsVehicleArrive = jslet.data.createDataset('vehicleArrive', fldCfg);
	  	
	 //定义网点回单监控表头属性
		fldCfg = [
		     { name: 'branchCode', type: 'S', label: '操作网点', displayWidth: 8, lookup:{dataset:"dsSubBranch"}},
		     { name: 'senderTitle', type: 'G', label: '寄件', displayWidth: 32,children:[
		            { name: 'arrival', type: 'S', label: '已到未返', displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchCode]+"_s2" + "\')"', urlTarget:'_blank',alignment:'center'},
		            { name: 'arrivalBackBillNos', type: 'S', visible:false},
		            { name: 'notArrival', type: 'S', label: '未到', displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchCode]+"_s3" + "\')"', urlTarget:'_blank',alignment:'center'},
		            { name: 'notArrivalBackBillNos', type: 'S', visible:false},
		            { name: 'back', type: 'S', label: '已返', displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchCode]+"_s4" + "\')"', urlTarget:'_blank',alignment:'center'},
		            { name: 'backBillNos', type: 'S', visible:false}
		     ]}
		];
		
		// 创建表的数据集
		DataSet.dsNotBackBill = jslet.data.createDataset('dsTable', fldCfg);
		
		
		//需要添加的字段的数据集
		fldCfg = [
		   { name: 'branchCode', type: 'S', length: 10, label: '操作网点', lookup:{dataset:'dsSubBranch'}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
		   { name: 'senderTime', type: 'D', label: '寄件时间', displayFormat:'yyyy-MM-dd hh:mm:ss',valueStyle:1}
		];
		DataSet.dsNotBackBillCriteria = new jslet.data.createDataset('dsNotBackBillCriteria', fldCfg);
		
		//未收货款定义表头属性(主表格)
		fldCfg = [
		     { name: 'monitorBranch', type: 'S', label: '监控网点', displayWidth: 8, lookup:{dataset:"pub_branch"}},	   
		     { name: 'uncollectedTitle', type: 'G', label: '未收',displayWidth: 32,children:[
		            { name: 'uncollectedBillNo', type: 'N', label: '票数', aggraded:true,scale:2,displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[uncollectedwaybillNos]+"\')"', urlTarget:'_blank',alignment:'center'},
		            { name: 'uncollectedwaybillNos', type: 'S', visible:false},
		            { name: 'uncollectedgoodsPay', type: 'N', label: '货款',aggraded:true,scale:2, displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[uncollectedwaybillNos]+"\')"', urlTarget:'_blank',alignment:'center'},
		            { name: 'uncollectedwaybillNos', type: 'S', visible:false}]}
		];
		// 创建表的数据集
		DataSet.dsNotPaidGoods = jslet.data.createDataset('dsNotPaidGoods', fldCfg);
		
		//未收货款查询数据集
		var CriteriafldCfg = [	 
		       { name: 'monitorBranch', type: 'S', length: 50, lookup: {dataset:"branchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},label: '监控网点', displayWidth: 10},
			   { name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},label: '寄件网点', displayWidth: 10},                   
			   { name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},label: '目的网点', displayWidth: 10},   
			   { name: 'createTime', type: 'D',length: 19, label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 19,valueStyle:1},
			   { name: 'innerCode', type: 'S',length: 50, label: '',displayWidth: 12,visible:false}
		   ];
		DataSet.dsNotPaidGoodsCriteria = new jslet.data.createDataset('dsNotPaidGoodsCriteria', CriteriafldCfg);
		
		//公告定义表头属性(主表格)
		fldCfg = [ 
		         {name : 'bulletinId' , type : 'N' , length : 20 , displayWidth : 10,label : '公告ID' , visible: false}, 
		         {name : 'receiveBranchCode' , type : 'S' , length : 200 , displayWidth : 15 , label : '接收网点' , lookup: {dataset:"dsBranch"} , valueStyle: 2},
		         {name : 'state' , type : 'S' , length : 20 , displayWidth : 6 , label : '状态' , lookup : {dataset:"dsState"}},
		         {name : 'creator' , type : 'N',	length : 10 , label : '创建人ID' , displayWidth : 10 , length : 10 , visible : false}, 
		  	     {name : 'createTime' , type : 'D' ,label : '发布时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 15 , length : 20} 
		    ];
		DataSet.dsBulletin = new jslet.data.createDataset('dsBulletin', fldCfg);
		
		//公告查询
		fldCfg = [ 
		         {name : 'bulletinName',type : 'S',length : 500,displayWidth : 10,label : '公告名称' }, 
		         {name : 'receiveBranchCode',type : 'S',length : 10,label : '接收网点',displayWidth : 10,length : 10 , lookup: {dataset:"dsSubBranch"} , editControl:{'type':'DBAutoComplete', "onGetFilterField":"doGetFilterByBranch"}}, 
		         {name : 'createTime',type : 'D',label : '发布时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15,length : 19, valueStyle: 1}
		];
		DataSet.dsBulletinCriteria = new jslet.data.createDataset('dsBulletinCriteria', fldCfg);
				
		//问题件列的表头属性 
		troublePackageFldCfg = [
	        { name: 'wayBillNo', type: 'S', length: 30, label: '运单号', displayWidth: 10, editControl:'DBTextArea'},
	 	   	{ name: 'state', type: 'N', length: 4,label: '处理状态',lookup: {dataset:"state"},displayWidth: 6},
	 	   	{ name: 'receiveBranchCode', type: 'S', length: 30, lookup: {dataset:"dsBranch"},label: '接收网点', displayWidth: 10},
		   	{ name: 'senderCustomer', type: 'S', length: 60, lookup: {dataset:"fieldSenderCustomer"},editControl:'DBAutoComplete',label: '寄件客户', displayWidth: 12},
	 	   	{ name: 'bookBranchCode', type: 'S', length: 30, lookup: {dataset:"dsBranch"},editControl:'DBAutoComplete',label: '登记网点', displayWidth: 10},
	 	   	{ name: 'bookTime', type: 'D', label: '登记时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12},
	 	]; 
		DataSet.dsTroublePackage = jslet.data.createDataset('troublepackage',troublePackageFldCfg, {autoRefreshHostDataset : false});
				
		//查询条件
		var troublePackageFldCfg = [
			{ name: 'state',type: 'S',length: 4, label: '处理状态', displayWidth: 6,lookup: {dataset:"state"}, nullText:'未处理'},
	 	   	{ name: 'bookTime', type: 'D', label: '登记时间',length : 19,displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,valueStyle: 1,readOnly:false,required: true},
	 		{ name: 'receiveBranchCode', type: 'S', length: 30, lookup: {dataset:"dsBranch"},label: '接收网点', displayWidth: 10}
		];
		DataSet.dsTroublePackageCriteria = jslet.data.createDataset('dsTroublePackageCriteria',troublePackageFldCfg);
		module.exports = DataSet;
});