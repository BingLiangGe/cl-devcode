/**
 * Title: 货款监控
 * Author: vincent.deng
 * Date: 2015-5-27
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui")
	Cache=require("bizcommon").bizcache,	
	Clui = require("clui"),
	// 定义数据集对象
	DataSet = {};
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
		
	//支付方式	
	fldCfg = [{name : 'payMethodId',  type : 'S',length : 12,label : '支付方式编码'},
	          {name : 'payMethodName',  type : 'S',length : 12,label : '支付方式名称'}];
	DataSet.paymentPaymethodDs = jslet.data.createDataset('paymentPaymethodDs',fldCfg, {keyField: 'payMethodId',codeField: 'payMethodId', nameField: 'payMethodName', autoRefreshHostDataset: true});
	Cache.queryData("pub_paymethod").done(function(data){
    	if(data){
    		DataSet.paymentPaymethodDs.dataList(data);
    		DataSet.paymentPaymethodDs.fixedFilter('[payMethodId] == 1 || [payMethodId]==3');
			DataSet.paymentPaymethodDs.filtered(true);
    	}
    });	
	
	//货款状态
	DataSet.paymentStateDs = jslet.data.createEnumDataset('paymentStateDs','1:派件已收, 2:应返');
		 
	//网点下拉框
	var operateBranchFldCfg =[{ name: 'branchCode', type: 'S', length: 30},
	                          { name: 'branchName', type: 'S', length: 30}];
	DataSet.pub_branch = jslet.data.createDataset('pub_branch', operateBranchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(
			function(data){
				if(data){
		    		DataSet.pub_branch.dataList(data);
		    	}
			});
	
	//用户
	var operateBranchFldCfg =[{ name: 'userId', type: 'N', length: 30,visible:false},
	                          { name: 'userCode', type: 'S', length: 30,visible:false},
	                          { name: 'userName', type: 'S', length: 30}];
	DataSet.pub_user = jslet.data.createDataset('pub_user', operateBranchFldCfg, {keyField: 'userId', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(
			function(data){
				if(data){
		    		DataSet.pub_user.dataList(data);
		    	}
			});
	
	// 网点资料DBAutoComplete数据集 查缓存
	branchfldCfg = [
           { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : true},
           { name: 'branchName ', type: 'S', length: 12, label: '网点名称',visible : true},
           { name: 'innerCode ', type: 'S', length: 12, label: '网点内码',visible : false}
         ];
	DataSet.branchDs = jslet.data.createDataset('branchDs', branchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_branch").done(
	function(data){
		if(data){							
    		DataSet.branchDs.dataList(data);
    		var innerCode = DataSet.branchDs.lookup('branchCode', user.branchCode, 'innerCode');
  			DataSet.branchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
			DataSet.branchDs.filtered(true);
			DataSet.dsCriteria.setFieldValue('monitorBranch', user.branchCode);		
    	}
	});
	
	// 网点资料DBAutoComplete数据集 查缓存
	rebranchfldCfg = [
           { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : true},
           { name: 'branchName ', type: 'S', length: 12, label: '网点名称',visible : true},
           { name: 'innerCode ', type: 'S', length: 12, label: '网点内码',visible : false}
         ];
	DataSet.rebranchDs = jslet.data.createDataset('rebranchDs', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_branch").done(
	function(data){
		if(data){							
    		DataSet.rebranchDs.dataList(data);   		
    	}
	});
	
	//用户
	var operateBranchFldCfg =[{ name: 'userId', type: 'N', length: 30,visible:false},
	                          { name: 'userCode', type: 'S', length: 30,visible:false},
	                          { name: 'userName', type: 'S', length: 30}];
	DataSet.pub_user = jslet.data.createDataset('pub_user', operateBranchFldCfg, {keyField: 'userId', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(
			function(data){
				if(data){
		    		DataSet.pub_user.dataList(data);
		    	}
			});
	
	// 客户资料DBAutoComplete数据集（查缓存）
	customerfldCfg = [
           { name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},           
           { name: 'customerCode ',  type: 'S', length: 12, label: '客户编码',visible : true},
           { name: 'customerName ', type: 'S', length: 12, label: '客户名称',visible : true},
           { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : false}                 
         ];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerfldCfg,{keyField  : 'customerId',codeField : 'customerName',nameField : 'customerName',autoRefreshHostDataset: true});  
	
	// 网点 
	fldCfg = [
	          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
	          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10},
	          { name: 'settlementCenter',  type: 'S', length: 30, label: '网点中心', displayWidth: 10},];
	DataSet.branchCenterDs = jslet.data.createDataset('branchCenterDs', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchCenterDs.dataList(data);
    	}
    });
	
	
	
	//查询数据集
	var CriteriafldCfg = [	 
       { name: 'waybillNo', type: 'S', length: 10000, label: '运单号', displayWidth: 10, editControl:'DBTextArea'},
       { name: 'monitorBranch', type: 'S', length: 50, lookup: {dataset:"branchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},label: '监控网点', displayWidth: 10},
	   { name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},label: '寄件网点', displayWidth: 10},                   
	   { name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},label: '目的网点', displayWidth: 10},   
	   { name: 'createTime', type: 'D',length: 19, label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 19,valueStyle:1},
	   { name: 'innerCode', type: 'S',length: 50, label: '',displayWidth: 12,visible:false}
	   
	   ];
	DataSet.dsCriteria = new jslet.data.createDataset('dsCriteria', CriteriafldCfg);   
	
	
	function findRecord(dataList,branchCode){
		var returnObj;
		$.each(dataList, function(key, obj) {
			if(obj.branchCode == branchCode) {
				returnObj = obj;
				return false;
			}
		});
		return returnObj;
	}
	 
	var skipChange = false;
	window.doDisposeState = function(otr, dataset,fldName) {
		if(!skipChange && fldName == 'route') {
			skipChange = true;
			try{
				var curRecord = "<font color=red><b>[curRecord]</b></font>";//	加红
				var afterRecord = "<font color=grey>[afterRecord]</font>";// 加灰
				var routeStr ="";//路由
				var route = dataset.getFieldValue('route');
				
				if(route != null && route != ""){
					var routeArr = splitStr(route);
					if(routeArr[0] == "<font color=grey"){
						return;
					}
					if(routeArr.length == 2){// 代收货款登记
						var routeArrSecond = findRecord(DataSet.branchCenterDs.dataList(),routeArr[1]).branchName;
						var routeArrFirst = routeArr[0]; 
						routeStr = afterRecord.replace('[afterRecord]',routeArrFirst);
						routeStr += curRecord.replace('[curRecord]', "→" + routeArrSecond); 
						dataset.setFieldValue("route",routeStr); 
					}else if(routeArr.length > 2){
						// 判断最后一个路由是否是客户 
						var lastRouteIsCustomer = false;
						var senderCustomer = dataset.getFieldValue('senderCustomer'); 
						var length = routeArr.length - 1; 
						var lastStr = routeArr[length];
						if(lastStr == senderCustomer){
							lastRouteIsCustomer = true;
						}
						
						// 判断是否处于未收状态
						var key = false; 
						if( route.substring(route.length -1,route.length) == "-"){
							key = true;
						}
						
						for (var int = 0; int < routeArr.length; int++) {
							var routeArrStr  = routeArr[int];
							var branchName = '';
							if(int == 0){// 第一个为客户
							    	routeStr +=  afterRecord.replace('[afterRecord]',routeArrStr) + "→";
							    	continue;
						    }
					    	if(key){ // 已收 
								if(int == routeArr.length-1 ){ // 最后一个 标红
									//routeArrStr = routeArrStr.substring(0,routeArrStr.length - 1);
									branchName = findRecord(DataSet.branchCenterDs.dataList(),routeArrStr).branchName;
									routeStr += curRecord.replace('[curRecord]',branchName);
								}else{ // 其他标灰 
									branchName = findRecord(DataSet.branchCenterDs.dataList(),routeArrStr).branchName;
									routeStr +=  afterRecord.replace('[afterRecord]',branchName) + "→";
								}  
						    }else{ // 未收
						    	 if(int == routeArr.length-2 && !lastRouteIsCustomer){// 倒数第二个路由  且 最后一个路由不是客户  标红
						    		 branchName = findRecord(DataSet.branchCenterDs.dataList(),routeArrStr).branchName;
										routeStr += curRecord.replace('[curRecord]',branchName)+ "→";
									}else if(int == routeArr.length-1){ // 倒数第一个
										if(lastRouteIsCustomer){ // 如果为客户，则加上客户
											routeStr +=  curRecord.replace('[curRecord]',"客户");
										}else{ // 标记为网点
											branchName = findRecord(DataSet.branchCenterDs.dataList(),routeArrStr).branchName;
											routeStr +=  afterRecord.replace('[afterRecord]',branchName);
										}
									}else{
										 branchName = findRecord(DataSet.branchCenterDs.dataList(),routeArrStr).branchName;
										 routeStr +=  afterRecord.replace('[afterRecord]',branchName) + "→";
									}
							} 
							dataset.setFieldValue("route",routeStr); 
						}
						}
					}
				}finally{ 
					skipChange = false;
				}
			}				
    };	
    
    function splitStr(str){
		var arr=new Array();
		var tmp ="";
		for (var i=0;i<str.length;i++){
			var d = str.charAt(i);
			
			if(-1 == d.indexOf("-") && -1 == d.indexOf(">")){
				 tmp = tmp+d;
			}else{
				if(tmp!=""){
					var last = arr.length -1 ;
					if(arr[last] != tmp){
						arr.push(tmp);
					}
					tmp="";
				}
				
			}
		}
		if(tmp!=""){
			var last = arr.length -1 ;
			if(arr[last] != tmp){
				arr.push(tmp);
			}
			tmp="";
		}
		return arr;
	}
	
	//定义派件收款登记表头属性(主表格)
	fldCfg = [        
       { name: 'waybillNo', type: 'S', length: 50, label: '运单号', displayWidth: 10,readOnly:true},
       { name: 'goodsPayment', type: 'N', length: 50, label: '货款',  displayWidth: 12,readOnly:true},
//       { name: 'goodsPaymentRoute', type: 'S', length: 100,label: '货款路由',displayWidth: 20,readOnly:true},
       { name: 'route', type: 'S', length: 100,label: '货款路由',displayWidth: 20,readOnly:true},
       { name: 'paymentState', type: 'S', length: 50,label: '货款状态', displayWidth: 10,readOnly:true},
       { name: 'collectAmount', type: 'N',length: 50, label: '实收货款',displayWidth: 12,readOnly:true},      
       { name: 'createTime', type: 'D', label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},   
       { name: 'senderCustomer', type: 'S', length: 50,label: '寄件客户',displayWidth: 10,readOnly:true},	 
       { name: 'receiverCustomer', type: 'S', length: 100, label: '收件客户', displayWidth: 12, readOnly:true},
       { name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"pub_branch"},label: '寄件网点', displayWidth: 10,readOnly:true}, 	
       { name: 'sendsettlementcenter', type: 'S', length: 50,label: '寄件财务中心',lookup: {dataset:"branchCenterDs"},displayWidth: 10,readOnly:true},
       { name: 'receiverBranch', type: 'S', length: 50,label: '目的网点',lookup: {dataset:"pub_branch"},displayWidth: 10,readOnly:true},	 
       { name: 'receiversettlementcenter', type: 'S', length: 50,label: '目的财务中心',lookup: {dataset:"branchCenterDs"},displayWidth: 10,readOnly:true},	
       { name: 'goodsName', type: 'S', length: 50,label: '货物', displayWidth: 15,readOnly:true}, 
	   { name: 'collectDifference', type: 'S', length: 50,label: '差异原因', displayWidth: 15,readOnly:true},
	   { name: 'businessMan', type: 'S', length: 50,label: '业务员', displayWidth: 15,lookup: {dataset:"pub_user"},readOnly:true}, 
	   { name: 'nowbranchcode', type: 'S', length: 50,label: '所在网点', lookup: {dataset:"pub_branch"},displayWidth: 15,readOnly:true},
       ];
	// 创建表的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', fldCfg);
	 
	tblCfg = { type: "DBTable", dataset: "dsTable",readOnly:false,onFillCell: doDisposeState, onlySpecifiedCol: true,selectBy:"waybillNo", rowHeight:28,
            columns: [{ field: "waybillNo" },{ field: "goodsPayment" },{ field: "route" },{ field: "paymentState" },{ field: "collectAmount" },
                      { field: "createTime" },{ field: "senderCustomer" },{ field: "receiverCustomer" },{ field: "senderBranch" },
                      { field: "sendsettlementcenter" },
                      { field: "receiverBranch" },{ field: "receiversettlementcenter" },{ field: "goodsName" },
                      { field: "collectDifference" },{ field: "businessMan" },
                      ]
    };
	
	//定义表头属性(主表格)
	fldCfg = [
	     { name: 'monitorBranch', type: 'S', label: '监控网点', displayWidth: 8, lookup:{dataset:"pub_branch"}},	   
	     { name: 'uncollectedTitle', type: 'G', label: '未收',displayWidth: 32,children:[
	                                                                                   	                                                                                   
	            { name: 'uncollectedBillNo', type: 'N', label: '票数', aggraded:true,scale:2,displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[uncollectedwaybillNos]+"\')"', urlTarget:'_self',alignment:'center'},
	            { name: 'uncollectedwaybillNos', type: 'S', visible:false},
	            { name: 'uncollectedgoodsPay', type: 'N', label: '货款',aggraded:true,scale:2, displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[uncollectedwaybillNos]+"\')"', urlTarget:'_self',alignment:'center'},
	            { name: 'uncollectedwaybillNos', type: 'S', visible:false},	        
	     ]},
	     { name: 'collectedUnGivenTitle', type: 'G', label: '已收未付', displayWidth: 32,children:[
			    { name: 'collectedUnGivenBillNo', type: 'N', label: '票数', aggraded:true,scale:2,displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[collectedUnGivenwaybillNos]+"\')"', urlTarget:'_self',alignment:'center'},
			    { name: 'collectedUnGivenwaybillNos', type: 'S', visible:false},
			    { name: 'collectedUnGivengoodsPay', type: 'N', label: '货款', aggraded:true,scale:2,displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[collectedUnGivenwaybillNos]+"\')"', urlTarget:'_self',alignment:'center'},
			    { name: 'collectedUnGivenwaybillNos', type: 'S', visible:false},
			   
		]},
		 { name: 'collectedGivenTitle', type: 'G', label: '已收已付', displayWidth: 32,children:[
		        { name: 'collectedGivenBillNo', type: 'N', label: '票数', aggraded:true,scale:2,displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[collectedGivenwaybillNos]+"\')"', urlTarget:'_self',alignment:'center'},
		        { name: 'collectedGivenwaybillNos', type: 'S', visible:false},
		        { name: 'collectedGivengoodsPay', type: 'N', label: '货款',aggraded:true, scale:2,displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[collectedGivenwaybillNos]+"\')"', urlTarget:'_self',alignment:'center'},
                { name: 'collectedGivenwaybillNos', type: 'S', visible:false},		                                                        			   
		]},
		 { name: 'TotalTitle', type: 'G', label: '总数', displayWidth: 32,children:[
                { name: 'TotalbillNos', type: 'N', label: '票数',aggraded:true,scale:2, displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[totalwaybillNos]+"\')"', urlTarget:'_self',alignment:'center'},
		        { name: 'totalwaybillNos', type: 'S', visible:false},
		        { name: 'goodsPay', type: 'N', label: '货款', aggraded:true,scale:2,displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[totalwaybillNos]+"\')"', urlTarget:'_self',alignment:'center'},
		        { name: 'totalwaybillNos', type: 'S', visible:false},		                                                        			   
		]},
	];
	
	// 创建表的数据集
	DataSet.dstotalTable = jslet.data.createDataset('dstotalTable', fldCfg);	
	
	 window.rowDetailAction=function(data){
		 if(data){	//有数据的时候才需要进行查询
			 DataSet.showDetailPage(data);
		 }else{
			 Clui.show("无数据记录");
		 }
	 }
	
    module.exports = DataSet;
});