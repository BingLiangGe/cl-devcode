/**
 * Title: 寄件货款确认
 * Author: vincent.deng
 * Date: 2015-5-20
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui")
		Cache=require("bizcommon").bizcache,
		// 定义数据集对象
		DataSet = {};
		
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
	
	// 费用明细数据集
	fldCfg = [
	      {name : 'feeId', type: 'S', label: '费用名称',required: true, lookup:{dataset: "feeNameDs"}},
	      {name : 'amount', type: 'N', scale:2, length : 10,label: '金额（元）', required: true},
	];
	DataSet.feesDs = jslet.data.createDataset('feesDs', fldCfg);
	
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
	
	
	//用户
	var operateBranchFldCfg =[{ name: 'userId', type: 'N', length: 30,visable:false},
	                          { name: 'userCode', type: 'S', length: 30,visable:false},
	                          { name: 'userName', type: 'S', length: 30}];
	DataSet.pub_user = jslet.data.createDataset('pub_user', operateBranchFldCfg, {keyField: 'userId', codeField: 'userCode', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(
			function(data){
				if(data){
		    		DataSet.pub_user.dataList(data);
		    	}
			});
	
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
	   { name: 'createTime', type: 'D',length: 19, label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 19,valueStyle:1}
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
	
//	function getRoute(curBranch) {
//		var route = [];
//		//表示一级网点
//		if(curBranch.branchType == 3){
//			//console.log('当前为一级网点：BranchCode : '+curBranch.branchCode);
//			route.push(curBranch.branchCode);
//			var centerBranch = findRecord(DataSet.branchCenterDs.dataList(),curBranch.parentBranch);
//			//console.log('财务中心网点编号：BranchCode : '+centerBranch.branchCode);
//			route.push(centerBranch.branchCode);
//		}
//		
//		//表示二级网点
//		else if(curBranch.branchType == 4){
//			//console.log('当前为二级网点：BranchCode : '+curBranch.branchCode);
//			route.push(curBranch.branchCode);
//			
//			var parentBranch = findRecord(DataSet.branchCenterDs.dataList(),curBranch.parentBranch);
//			//console.log('一级网点编号 : '+parentBranch.branchCode);
//			route.push(parentBranch.branchCode);
//			
//			var centerBranch = findRecord(DataSet.branchCenterDs.dataList(),parentBranch.parentBranch);
//			//console.log('财务中心网点编号：BranchCode : '+centerBranch.branchCode);
//			route.push(centerBranch.branchCode);
//		}
//		//表示财务中心
//		else if(curBranch.branchType == 2){
//			//console.log('当前为财务中心网点：BranchCode : '+curBranch.branchCode);
//			route.push(curBranch.branchCode);
//		}
//		return route;
//	}
//	
	var skipChange = false;
	window.doDisposeState = function(otr, dataset,fldName) {
		
		if(!skipChange && fldName == 'senderBranch') { 
			skipChange = true; 
			var payMethod = dataset.getFieldValue('payMethod');
			var branch = dataset.getFieldValue('branchCode');
			if(payMethod == 3){//当付款方式为POS机付款的时候，则收款网点为登记网点的财务中心
				var curBranch = findRecord(DataSet.branchCenterDs.dataList(),branch);
				var centerBranch = findRecord(DataSet.branchCenterDs.dataList(),curBranch.parentBranch);
				dataset.setFieldValue('branchCode',centerBranch);
			}
		}		
    }
//			
//			var receiverBranch = dataset.getFieldValue('receiverBranch');
//			var senderBranch = dataset.getFieldValue('senderBranch');
//			var payMethod = dataset.getFieldValue('payMethod');
//			var branch = receiverBranch;
//			
//			var curReceiverBranch = findRecord(DataSet.branchCenterDs.dataList(),receiverBranch);
//			var curSenderBranch = findRecord(DataSet.branchCenterDs.dataList(),senderBranch);
//			
//			var receiverRoute = getRoute(curReceiverBranch);
//			var senderRoute = getRoute(curSenderBranch);
//			senderRoute.reverse();
//			var allRoutes = receiverRoute.concat(senderRoute);
//			
//            var  allRoute = [];
//			
//			for(var i=0;i<allRoutes.length;i++) {
//				if(allRoutes[i]!=allRoutes[i+1]){
//					allRoute.push(allRoutes[i]);
//				}
//			}
//			console.log(allRoute);
//			
//			var branchIndex = allRoute.indexOf(branch);
//			if(branchIndex > -1) {
//				var payTarget = allRoute[branchIndex+1];
//				skipChange = true;
//				try{
//					if(payMethod==1){
//						dataset.setFieldValue('payTarget',payTarget);
//						dataset.setFieldValue('branchCode',branch);
//					}else{						
//						dataset.setFieldValue('payTarget',curSenderBranch.settlementCenter);
//						dataset.setFieldValue('branchCode',curReceiverBranch.settlementCenter);
//					}		
//	   			}finally{
//	   				skipChange = false;
//	   			}
//			}
	
  //定义派件收款登记表头属性(主表格)
	fldCfg = [ 
	   { name: 'version', type: 'N', length: 5, label: '版本号', displayWidth: 10,readOnly:true,visable:false},  
       { name: 'collectId', type: 'N', length: 5, label: '登记ID', displayWidth: 10,readOnly:true,visable:false},       
       { name: 'senderConfirm', type: 'S', length: 50,label: '寄方确认说明', displayWidth: 15,readOnly:false,editControl:'DBTextArea'},       
       { name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"pub_branch"},label: '寄件网点', displayWidth: 10,readOnly:true}, 	        
       { name: 'senderCustomer', type: 'S', length: 50,label: '寄件客户',displayWidth: 10,readOnly:true},	
       { name: 'receiverBranch', type: 'S', length: 50,label: '目的网点', lookup: {dataset:"pub_branch"},displayWidth: 10,readOnly:true},	
       { name: 'waybillNo', type: 'S', length: 50, label: '运单号', displayWidth: 10, aggraded:true,scale:2,readOnly:true},              
       { name: 'goodsPayment', type: 'N', length: 10, label: '代收货款', displayWidth: 12, aggraded:true,scale:2,readOnly:true},
       { name: 'collectAmount', type: 'N',length: 10, label: '实收货款',displayWidth: 12, aggraded:true,scale:2,readOnly:true},
       { name: 'payMethod', type: 'S', length: 50, lookup: {dataset:"paymentPaymethodDs"},label: '支付方式',displayWidth: 10,readOnly:true},	   	  	   	   
	   { name: 'paymentState', type: 'S', length: 50, lookup: {dataset:"paymentStateDs"},label: '货款状态', displayWidth: 10,readOnly:true},
	   { name: 'collectDifference', type: 'S', length: 50,label: '差异原因', displayWidth: 15,readOnly:true,editControl:'DBTextArea'},
	   
	   { name: 'payTarget', type: 'S', length: 50, label: '应付对象', displayWidth: 10,readOnly:true,lookup: {dataset:"pub_branch"}},
	   { name: 'branchCode', type: 'S', length: 50,lookup: {dataset:"pub_branch"},label: '收钱网点', displayWidth: 10,visable:false},
	   
	   ];
	// 创建表的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', fldCfg);

	tblCfg = { type: "DBTable", dataset: "dsTable", hasSeqCol: true,hasSelectCol:true,readOnly:false, onFillCell: doDisposeState, onlySpecifiedCol: true,selectBy:"waybillNo", rowHeight:28,
            columns: [{ field: "senderConfirm" },{ field: "senderBranch" },{ field: "senderCustomer" },{ field: "receiverBranch" },{ field: "waybillNo" },
                      { field: "goodsPayment" },{ field: "collectAmount" },{ field: "payMethod" },{ field: "paymentState" },{ field: "collectDifference" },
                                      
                      ]
    };
				
	wayfldCfg = [      
	    { name: 'waybillNo', type: 'S', length: 50, label: '运单号', displayWidth: 10,readOnly:true},
	    { name: 'deliveryNo', type: 'S', length: 50,label: '送货编号',displayWidth: 10,readOnly:true},
	    { name: 'vehicleSupplier', type: 'N', length: 50,label: '车辆供应商', displayWidth: 10,readOnly:true},
	    { name: 'vehicleNo', type: 'S', length: 50, label: '车牌号', displayWidth: 10,readOnly:true},
	    { name: 'deliveryTime', type: 'D', label: '送货时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},
	    { name: 'senderCustomer', type: 'S', length: 50,label: '寄件客户',displayWidth: 10,readOnly:true},	   	  	   	
	    { name: 'senderTel', type: 'S', length: 50,label: '寄件客户电话', displayWidth: 50,readOnly:true},
	    { name: 'pickupAddress', type: 'S', length: 50,label: '寄件地址', displayWidth: 10,readOnly:true},
	    { name: 'createTime', type: 'D', label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},
	   	{ name: 'branchCode', type: 'S', length: 50, lookup: {dataset:"pub_branch"},label: '发货网点', displayWidth: 10,readOnly:true}, 	   
	   	{ name: 'backBillTime', type: 'D', label: '到货时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},
	   	{ name: 'driver', type: 'S', length: 50, label: '司机', displayWidth: 12, readOnly:true},
	    { name: 'driverTel', type: 'S', length: 50,label: '司机电话', displayWidth: 12,readOnly:true},
		{ name: 'receiverCustomer', type: 'S', length: 100, label: '收件客户', displayWidth: 12, readOnly:true},
	    { name: 'receiverTel', type: 'S', length: 50,label: '收件客户电话', displayWidth: 12,readOnly:true},
	    { name: 'receiverAddress', type: 'S', length: 50,label: '收件地址', displayWidth: 12,readOnly:true},
	    { name: 'vehiclefee', type: 'N', length: 10, label: '车辆费用', displayWidth: 10,readOnly:true,scale:2},
	    { name: 'totalAmount', type: 'N', length: 10, label: '送货费用', displayWidth: 10,readOnly:true,scale:2},
	    { name: 'goodsPayment', type: 'N', length: 10, label: '代收费用', displayWidth: 10,readOnly:true,scale:2},
	    	   	         
	          ];
	   	// 创建表的数据集
	   	DataSet.dsWayBillTable = jslet.data.createDataset('dsWayBillTable', wayfldCfg);
	   	
	   	goodfldCfg = [      
	   	 { name: 'goodsName', type: 'S', length: 50, label: '货物名称', displayWidth: 10,readOnly:true},
	   	 { name: 'weight', type: 'N', length: 10,label: '重量',displayWidth: 10,readOnly:true,scale:2},
	   	 { name: 'volume', type: 'N', length: 10,label: '体积', displayWidth: 10,readOnly:true,scale:2},
	   	 { name: 'quantity', type: 'N', length: 50, label: '件数', displayWidth: 10,readOnly:true},
	     { name: 'packagetypename', type: 'S', label: '包装类型',displayWidth: 12,readOnly:true}	   
	   	  	   ];
	   	// 创建表的数据集
	   	DataSet.dsGoodTable = jslet.data.createDataset('dsGoodTable', goodfldCfg);
	   	
	 // 表格行选中事件
	  	var func = jslet.debounce(doRowSelect, 500);
	  	DataSet.dsTable.datasetListener(function(eventType, dataset) {
	  		 if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
	  			func.call();
	  		 }
	  	});
	  	
	  	function doRowSelect(){
	  		var waybillNo = DataSet.dsTable.getFieldValue('waybillNo');
	  		DataSet.dsGoodTable.queryUrl('/cl-restapi/collectionfee/findwaybillgoods.do');
	  		DataSet.dsGoodTable.query({"waybillNo" : waybillNo}).done(function(data){});
	  		
	  		DataSet.dsWayBillTable.queryUrl('/cl-restapi/collectionfee/findwaybill.do');
	  		DataSet.dsWayBillTable.query({"waybillNo" : waybillNo}).done(function(waybilldata){
	  			
	  			 // 送货车辆费用总和
		    	var  datas = waybilldata.main;
		    	if(datas.length>0){
		    		var deliveryNo = datas[0].deliveryNo;
		    		DataSet.feesDs.recordClass('com.chenlai.cloud.tms.delivery.fee.DeliveryFee');
		    		DataSet.feesDs.queryUrl('/cl-restapi/delivery/findtotalfee.do');		
		    		DataSet.feesDs.query({'deliveryNo':deliveryNo}).done(function(model){
		    			DataSet.dsWayBillTable.setFieldValue('vehiclefee',model.extraInfo.totalFees);
				    });
		    	}
 		   });
	  	};
	   	
	    module.exports = DataSet;
});