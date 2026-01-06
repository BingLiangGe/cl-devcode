/**
 * Title: 货款修改
 * Author: vincent.deng
 * Date: 2015-5-22
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui")
	Cache=require("bizcache"),	
	Clui = require("clui"),
    Utils = require('utils');//引入公共资源包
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
	
	//货款状态
	DataSet.paymentStateDs = jslet.data.createEnumDataset('paymentStateDs','1:派件已收, 2:应返');
	
	//运单状态
	DataSet.stateDs = jslet.data.createEnumDataset('stateDs','1:已签收, 2:未签收');
	 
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
    		var innerCode = DataSet.branchDs.lookup('branchCode', sessionStorage.branchCode, 'innerCode');
  			DataSet.branchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
			DataSet.branchDs.filtered(true);	
    	}
	});
	
	// 寄件网点资料DBAutoComplete数据集 查缓存
	branchfldCfg = [
           { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : true},
           { name: 'branchName ', type: 'S', length: 12, label: '网点名称',visible : true},
           { name: 'innerCode ', type: 'S', length: 12, label: '网点内码',visible : false}
         ];
	DataSet.sbranchDs = jslet.data.createDataset('sbranchDs', branchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_branch").done(
	function(data){
		if(data){							
    		DataSet.sbranchDs.dataList(data);    		
    	}
	});
	
	//客户信息
    fld = [
                 {name : 'staffName',type : 'S',length : 60,label : '客户名称'},
                 {name : 'staffId',type : 'N',length : 60,label : '客户id'},                
                 {name : 'branchCode',type : 'S',length : 15,label : '网点编号'},
                 {name: 'tenantId', type: 'S', length: 60, label: "租户", visible:false}
    ];
    DataSet.pub_staff = new jslet.data.createDataset('pub_staff', fld,
             {keyField: 'staffId',codeField: 'staffId', nameField: 'staffName', autoRefreshHostDataset: true}
    );
    Cache.queryData("pub_staff").done(function(data){
        if(data){
        	DataSet.pub_staff.dataList(data);
        	DataSet.pub_staff.fixedFilter('([branchCode]=="' + sessionStorage.branchCode + '")');			
			DataSet.pub_staff.filtered(true);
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
       { name: 'waybillNo', type: 'S', length: 10000, label: '运单号', displayWidth: 10, editControl:'DBTextArea'},
	   { name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"sbranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},label: '寄件网点', displayWidth: 10},                   
	   { name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"branchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"},label: '目的网点', displayWidth: 10},   
	   { name: 'paymentState', type: 'S', length: 50, lookup: {dataset:"paymentStateDs"},label: '货款状态',nullText:'全部', displayWidth: 10,readOnly:false},
	   { name: 'state ', type: 'S', length: 50, lookup: {dataset:"stateDs"}, nullText:'全部' ,label: '运单状态', displayWidth: 10,readOnly:false},
	   { name: 'createTime', type: 'D',length: 19, label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 19,valueStyle:1},
	   { name: 'innerCode', type: 'S',length: 50, label: '',displayWidth: 10,visable:false}
	   
	   ];
	DataSet.dsCriteria = new jslet.data.createDataset('dsCriteria', CriteriafldCfg);   
		
	
	function findRecord(dataList,branchCode) {
		var returnObj;
		$.each(dataList, function(key, obj) {
			if(obj.branchCode == branchCode) {
				returnObj = obj;
				return false;
			}
		});
		return returnObj;
	}
	
	function getRoute(curBranch) {
		var route = [];
		
		console.log(DataSet.branchCenterDs.dataList());
		
		//表示一级网点
		if(curBranch.branchType == 3){
			console.log('当前为一级网点：BranchCode : '+curBranch.branchCode);
			route.push(curBranch.branchCode);
			var centerBranch = findRecord(DataSet.branchCenterDs.dataList(),curBranch.parentBranch);
			console.log('财务中心网点编号：BranchCode : '+centerBranch.branchCode);
			route.push(centerBranch.branchCode);
		}
		
		//表示二级网点
		else if(curBranch.branchType == 4){
			console.log('当前为二级网点：BranchCode : '+curBranch.branchCode);
			route.push(curBranch.branchCode);
			
			var parentBranch = findRecord(DataSet.branchCenterDs.dataList(),curBranch.parentBranch);
			console.log('一级网点编号 : '+parentBranch.branchCode);
			route.push(parentBranch.branchCode);
			
			var centerBranch = findRecord(DataSet.branchCenterDs.dataList(),parentBranch.parentBranch);
			console.log('财务中心网点编号：BranchCode : '+centerBranch.branchCode);
			route.push(centerBranch.branchCode);
		}
		//表示财务中心
		else if(curBranch.branchType == 2){
			console.log('当前为财务中心网点：BranchCode : '+curBranch.branchCode);
			route.push(curBranch.branchCode);
		}
		return route;
	}
	
	
	var skipChange = false;
	window.doDisposeState = function(otr, dataset,fldName) {
		
		if(!skipChange && fldName == 'senderBranch') {
			var receiverBranch = dataset.getFieldValue('receiverBranch');
			var senderBranch = dataset.getFieldValue('senderBranch');
			var branch = receiverBranch;
			var payMethod = dataset.getFieldValue('payMethod');
			
			if(receiverBranch !=null && senderBranch !=null && branch!=null ){
				var curReceiverBranch = findRecord(DataSet.branchCenterDs.dataList(),receiverBranch);
				var curSenderBranch = findRecord(DataSet.branchCenterDs.dataList(),senderBranch);
				
				var receiverRoute = getRoute(curReceiverBranch);
				var senderRoute = getRoute(curSenderBranch);
				senderRoute.reverse();
				var allRoute = receiverRoute.concat(senderRoute);
				
				console.log(allRoute);
				
				var branchIndex = allRoute.indexOf(branch);
				if(branchIndex > -1) {
					var payTarget = allRoute[branchIndex+1];		
					skipChange = true;
					try{
						if(payMethod==3){
							dataset.setFieldValue('payTarget',curSenderBranch.settlementCenter);
							dataset.setFieldValue('branchCode',curReceiverBranch.settlementCenter);
						}else{
							dataset.setFieldValue('payTarget',payTarget);
							dataset.setFieldValue('branchCode',branch);
						}
		   			}finally{
		   				skipChange = false;
		   			}
				}
			}			
		 
		}
		
    }
  //定义派件收款登记表头属性(主表格)
	fldCfg = [ 
       { name: 'collectId', type: 'N', length: 5, label: '登记ID', displayWidth: 10,readOnly:true,visable:false},
       { name: 'waybillNo', type: 'S', length: 50, label: '运单号', displayWidth: 10, aggraded:true,scale:2,readOnly:true},
       { name: 'createTime', type: 'D', label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},           
       { name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"pub_branch"},label: '寄件网点', displayWidth: 10,readOnly:true}, 	              
       { name: 'receiverBranch', type: 'S', length: 50,lookup: {dataset:"pub_branch"},label: '目的网点',displayWidth: 10,readOnly:true},	                    
       { name: 'goodsPayment', type: 'N', length: 50, label: '代收货款', displayWidth: 12, aggraded:true,scale:2,readOnly:true},
       { name: 'collectAmount', type: 'N',length: 50, label: '实收货款',displayWidth: 12, aggraded:true,scale:2,required: true},
       { name: 'payMethod', type: 'S', length: 50, lookup: {dataset:"paymentPaymethodDs"},label: '支付方式',displayWidth: 10,required: true},	   	  	   	   
	   { name: 'paymentState', type: 'S', length: 50, lookup: {dataset:"paymentStateDs"},label: '货款状态', displayWidth: 10,readOnly:true},
	   { name: 'collectDifference', type: 'S', length: 50,label: '差异原因', displayWidth: 15,required: true},
	   { name: 'collector', type: 'S', length: 100, label: '收款人', lookup: {dataset:"pub_staff"}, displayWidth: 10, readOnly:true},
	   { name: 'collectDate', type: 'D', label: '收款日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},
	   { name: 'num', type: 'N', length: 5, label: '行数',displayWidth: 12,readOnly:true,visable:false},
	   { name: 'payTarget',  type: 'S', length: 60, label: '应付网点', displayWidth: 8 ,readOnly:true, lookup: {dataset: "pub_branch"},visible:false},
	   { name: 'branchCode', type: 'S', length: 50,lookup: {dataset:"pub_branch"},label: '本网点', displayWidth: 10,visable:false},
	   
	   
       ];
	// 创建表的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', fldCfg,{keyField : 'collectId',codeField : 'collectId',nameField : 'collectId',autoRefreshHostDataset:true});
	DataSet.dsTableCopy = jslet.data.createDataset('dsTableCopy', fldCfg,{keyField : 'collectId',codeField : 'collectId',nameField : 'collectId',autoRefreshHostDataset:true});
	
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '修改';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
	            	window.setTimeout(function(){
	            		var waybillNo = DataSet.dsTable.getFieldValue("waybillNo");
	            		DataSet.dsTableCopy.queryUrl('/cl-restapi/collectionfee/findcount.do');
	            		DataSet.dsTableCopy.query({'waybillNo':waybillNo}).done(function(data){
	            			var count = DataSet.dsTableCopy.getFieldValue("num");
	            			if(count > 0){
	            				Clui.alert('货款已进入流程，不能修改!');
	            			}else{	            				
	            				DataSet.dsTable.getField('collectAmount').disabled(false);
			            		DataSet.dsTable.getField('payMethod').disabled(false);
			            		DataSet.dsTable.getField('collectDifference').disabled(false);
	            			}	            			
	            		});
	            		
	            	}, 1);
	            }
	            var deleteBtn = document.createElement("a");
	            deleteBtn.innerHTML = '删除';
	            deleteBtn.href = 'javascript:void(0);';
	            deleteBtn.onclick=function(){
	            	window.setTimeout(function(){
	            		var waybillNo = DataSet.dsTable.getFieldValue("waybillNo");
	            		DataSet.dsTableCopy.queryUrl('/cl-restapi/collectionfee/findcount.do');
	            		DataSet.dsTableCopy.query({'waybillNo':waybillNo}).done(function(data){
	            			var count = DataSet.dsTableCopy.getFieldValue("num");
	            			if(count > 0){
	            				Clui.alert('货款已进入流程，不能删除!',null,'warn');
	            			}else{
	            				
	            				Clui.confirm("确认删除？",function(){
	            					Utils.ajax({
	            						url : "/cl-restapi/collectionfee/deletegoodspaymentcollect.do?waybillNo="+waybillNo,
	            						async : false,
	            						successHandler : function(data) {
	            							if (data) {
	            								if(data.result == 'success'){
	            								Clui.alert('删除成功！');
	            								console.log("删除成功！");
	            								
	            								var receiverBranch = DataSet.dsCriteria.getFieldValue("receiverBranch");
	            								var senderBranch = DataSet.dsCriteria.getFieldValue("senderBranch");
	            								if(receiverBranch==null && senderBranch == null){
	            									 var innerCode = sessionStorage.innerCode;
	            									 DataSet.dsCriteria.setFieldValue('innerCode', innerCode);				 
	            								 }
	            								DataSet.dsTable.queryUrl('/cl-restapi/collectionfee/findsendGoodsPayInfo.do');
	            								DataSet.dsTable.query(DataSet.dsCriteria.getRecord()).done(function(data){	    		 
	            						    	 });	
	            								}
	            							}else{
	            								console.log("删除失败！");
	            							} 
	            						},
	            					});
	            				});            				
	            			}	            			
	            		});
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
	
		// 带有特殊列表格，如编辑图标等
     goodspayTblCfg = { type: "DBTable", dataset: "dsTable",onlySpecifiedCol: true,readOnly:false,onFillCell: doDisposeState, rowHeight:28,
	            columns: [
	                  {cellRender: commandCellRender,width:100,label:'操作'}, 
	                  { field: "waybillNo" }, { field: "createTime" }, { field: "senderBranch" }, { field: "receiverBranch" },
	                  { field: "goodsPayment" }, { field: "collectAmount" }, { field: "payMethod" }, { field: "paymentState" },
	                  { field: "collectDifference" }, { field: "collector" }, { field: "collectDate" }            	                  
	           ]
	    };    
    module.exports = DataSet;
});