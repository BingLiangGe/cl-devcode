define(function(require,exports,module){
	//引入jslet包
	var jslet = require("jslet-ui"),
		  fldCfg=[],
		  tabFldCfg=[],
		  Utils = require('common').utils,
		  Cache = require("bizcommon").bizcache;
	
	var user = Utils.getUser();
	
	//当前登录的用户信息
	var branchCode = user.branchCode,
		innerCode = user.innerCode;
	
	// 加载同步器
    var DataSet = {};
	// 使用网点
	rebranchfldCfg = [
	                  { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : true},
	                  { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
	                  { name: 'branchName ', type: 'S', length: 12, label: '网点名称',visible : true}         
	                ];
	//车辆目的网点
	DataSet.rebranchDs = jslet.data.createDataset('rebranchDs', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});
	//发车网点
	DataSet.monitorbranchDs = jslet.data.createDataset('monitorbranchDs', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});         
	Cache.queryData("pub_branch").done(
	       	function(data){
	       		if(data){							
	           		DataSet.rebranchDs.dataList(data);   	
	           		DataSet.monitorbranchDs.dataList(data);   	
	           		DataSet.monitorbranchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
	           		DataSet.monitorbranchDs.filtered(true);
	           		DataSet.dsStowageCriteria.setFieldValue("targetBranch",branchCode);
	           	}
	       	});
	// 客户资料DBAutoComplete数据集
	fldCfg = [
	          { name: 'customerId',  type: 'N', length: 60, label: '客户ID', displayWidth: 10, visible:false},
	          { name: 'customerCode',  type: 'S', length: 60, label: '客户编码', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 60, label: '客户名称', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '客户网点', displayWidth: 10,visible:false}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField  : 'customerCode',codeField : 'customerCode',nameField : 'customerName'});  
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		DataSet.customerDs.dataList(data);
    	}
    });
	//配载单明细(查询数据集)
	tabFldCfg = [ 
				  { name: 'depatureBranch', type: 'S', length: 10,label: '发车网点',
						editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}, lookup:{dataset: "rebranchDs"}},	
	              { name: 'stowageNo', type: 'S', length: 5000, displayWidth: 10 ,label: '配载单号', editControl:'DBTextArea'},
				  //车牌号，可以选择也可以修改
				  { name: 'vehicleNo', type: 'S', length: 10,label: '车牌号', displayWidth: 8},
				  { name: 'truckNo', type: 'S', length: 10,label: '车辆编号', displayWidth: 8},
	              { name: 'targetBranch', type: 'S', length: 30,displayWidth: 8,label: '到货网点',
					  	editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}, lookup:{dataset: "monitorbranchDs"}},
	              { name: 'etd', type: 'D', length: 19,displayWidth: 19, label: '发车时间', displayFormat:'yyyy-MM-dd hh:mm:ss', validChars:'0123456789- :', valueStyle: 1},
		          ]; 
	DataSet.dsStowageCriteria = jslet.data.createDataset('dsStowageCriteria', tabFldCfg);
	
	//主列表数据集
	tabFldCfg = [
				{ name: 'targetBranch', type: 'S', length: 30,displayWidth: 8,label: '到货网点',
				  	editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByBranch"}, lookup:{dataset: "rebranchDs"}},
				{ name: 'depatureBranch', type: 'S', length: 10,label: '发车网点',
					editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByBranch"}, lookup:{dataset: "monitorbranchDs"}},	
				{ name: 'stowageNo', type: 'S', length: 500, displayWidth: 10 ,label: '配载单号'},
				{ name: 'vehicleNo', type: 'S', length: 10,label: '车牌号', displayWidth: 15},
				{ name: 'truckNo', type: 'S', length: 10,label: '车辆编号', displayWidth: 15},
				{ name: 'stowageAmount', type: 'N', length: 15, label: '配载运单数量', displayWidth: 8,urlExpr: '"javascript:rowDetailAction(\'" +[stowageNo]+"_"+ [depatureBranch]+ "\')"', urlTarget:'_self',alignment:'center',aggraded:true},
				{ name: 'transitAmount', type: 'N', length: 15, label: '卸车扫描数量', displayWidth: 8,urlExpr: '"javascript:rowTransitAction(\'" +[targetBranch]+"_"+[truckNo] + "\')"', urlTarget:'_self',alignment:'center',aggraded:true},
				{ name: 'stowageNotTransit', type: 'N', length: 15, label: '已配载未扫描', displayWidth: 8,urlExpr: '"javascript:stowageNotTDetailAction(\'" +[stowageNo]+"_" +[targetBranch]+"_"+[truckNo]+ "\')"', urlTarget:'_self',alignment:'center',aggraded:true},
				{ name: 'transitNotStowage', type: 'N', length: 15, label: '已扫描未配载', displayWidth: 8,urlExpr: '"javascript:transitNotStowageAction(\'" +[stowageNo]+"_" +[targetBranch]+"_"+[truckNo]+ "\')"', urlTarget:'_self',alignment:'center',aggraded:true}
	             ];
	DataSet.dsMainList = jslet.data.createDataset('dsMainList', tabFldCfg);
	
	 window.rowDetailAction=function(data){
		 if(data){	//有数据的时候才需要进行查询
			 DataSet.showDetailPage(data);
		 }else{
			 Clui.show("无数据记录");
		 }
	 };
	 
	 window.rowTransitAction=function(data){
		 if(data){	//有数据的时候才需要进行查询
			 DataSet.showTransitPage(data);
		 }else{
			 Clui.show("无数据记录");
		 }
	 };
	 window.stowageNotTDetailAction=function(data){
		 if(data){	//有数据的时候才需要进行查询
			 DataSet.showStowageNotTransitPage(data);
		 }else{
			 Clui.show("无数据记录");
		 }
	 };
	 window.transitNotStowageAction=function(data){
		 if(data){	//有数据的时候才需要进行查询
			 DataSet.showTransitNotStowagePage(data);
		 }else{
			 Clui.show("无数据记录");
		 }
	 };
	/*-----------10.配载数据集start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	var tabFldCfg = [
					{ name: 'tenantId ', type: 'N', length: 12, label: '公司ID',visible : false},
					{ name: 'depatureBranch', type: 'S', length: 10,label: '发车网点',
						editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetFilterByBranch"}, lookup:{dataset: "monitorbranchDs"}},	
			       { name: 'etd', type: 'D', length: 19,displayWidth: 19, label: '发车时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
			       { name: 'wayBillNo', type: 'S', length: 12,label: '运单号',displayWidth: 12,visible : true},
			       { name: 'stowageNo', type: 'S', length: 12,label: '配载单号', displayWidth: 12,readOnly:true},//unique: true,
			       { name: 'truckNo', type: 'S', length: 60,label: '车辆编号', displayWidth: 12},
			       { name: 'vehicleNo', type: 'S', length: 10,label: '车牌号', displayWidth: 8,required: true},
		            { name: 'receiverCustomer', type: 'S', length: 12, label: '收件客户', displayWidth: 9, readOnly:true},
		            { name: 'goodsName', type: 'S', length: 12, label: '货物', displayWidth: 8, readOnly:true},
		            { name: 'totalQuantity', type: 'N', length: 12, label: '件数', displayWidth: 8, readOnly:true},
		            { name: 'totalVolume', type: 'N', length: 10, label: '体积', displayWidth: 8, readOnly:true},
		            { name: 'totalWeight', type: 'N', length: 10, label: '重量', displayWidth: 8, scale: 2, readOnly:true},
		            { name: 'senderBranch', type: 'S', length: 12, label: '寄件网点', readOnly:true, displayWidth: 8,  lookupSource : "rebranchDs"},
		            { name: 'destinationName', type: 'S', length: 12, label: '目的地', displayWidth: 8,   readOnly:true},
		            { name: 'receiverBranch', type: 'S', length: 12, label: '目的网点', readOnly:true, displayWidth: 8,  lookupSource : "rebranchDs"},
		            { name: 'transPortTypeId', type: 'S', length: 12, label: '运输类型',visible : false,readOnly:true},
		            { name: 'transPortTypeName', type: 'S', length: 12, label: '运输类型', displayWidth: 8, readOnly:true},
		            { name: 'pickupMethodId', type: 'S', length: 12, label: '收货方式',visible :false,readOnly:true},
		            { name: 'pickupMethodName', type: 'S', length: 12, label: '收货方式', displayWidth: 8, readOnly:true},
		            { name: 'shippingMethodId', type: 'S', length: 12, label: '送货方式',visible : false,readOnly:true},
		            { name: 'shippingMethodName', type: 'S', length: 12, label: '送货方式', displayWidth: 8, readOnly:true},

				]; 
	DataSet.dsStowageDetail = jslet.data.createDataset('dsStowageDetail',tabFldCfg);
	/*-----------配载表定义end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	// 定义表格列属性 
	DataSet.scanTypeDs = jslet.data.createEnumDataset('scanTypeDs', {'02':'接货扫描','03':'收货扫描','04':'卸车扫描','05':'装车扫描','06':'送货登记','20':'自提扫描',
		'08':'问题件扫描','09':'库存扫描','10':'回单到件扫描','11':'回单发件扫描','12':'回单返件扫描','13':'回单收件扫描'});
	// 客户资料DBAutoComplete数据集
	fldCfg = [
	          { name: 'userCode',  type: 'S', length: 60, label: '员工编码', displayWidth: 10},
	          { name: 'userName',  type: 'S', length: 60, label: '员工名称', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '员工网点', displayWidth: 10,visible:false}];
	DataSet.userDs = jslet.data.createDataset('userDs', fldCfg,{keyField  : 'userCode',codeField : 'userCode',nameField : 'userName'});  
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		DataSet.userDs.dataList(data);
    	}
    });
	fldCfg = [
	     {name: 'operateTime', type: 'D',label:'扫描时间', length: 19,displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	     {name: 'orderNo',  type: 'S', length: 30, label: '单号', displayWidth: 15,readOnly:true,mergeSame:true ,aggraded: true},
	     {name: 'scanType',  type: 'N', length: 30, label: '扫描类型', displayWidth: 10, lookup: {dataset: "scanTypeDs"}},
  		{name: 'branchCode', type: 'S', length: 30, label: '扫描网点', displayWidth: 10, lookup: {dataset: "rebranchDs"}},
  		{name: 'staffCode', type: 'S', length: 60, label: '扫描人', displayWidth: 10, lookup: {dataset: "userDs"}},		
  	//	{name: 'customerId',  type: 'N', length: 30, label: '客户名称', displayWidth: 10, visible:false,lookup:{dataset:"customerDs"}},
  		{name: 'truckNo', type: 'S', length: 60, label: '车辆编号', displayWidth: 10},
  	];
	
	// 库存表格定义
	DataSet.billScanDs = jslet.data.createDataset('billScanDs', fldCfg);
	
	module.exports = DataSet;
			
});
