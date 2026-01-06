/**
 * Title: 回单监控（网点）
 * Author: wolf.lang
 * Date: 2015-03-19
 */
define(function(require,exports,module){
	var jslet = require("jslet-ui"),
	Clui = require("clui"),
    Cache = require("bizcommon").bizcache,//引入缓存包
	fldCfg=[] ,// 定义dataset结构对象
	DataSet = {} ;// 定义数据集对象

	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	//得到当前网点的code
	var branchCode = user.branchCode;
	
	//所有网点
	fldCfg = [ 
	         {name : 'branchCode',type : 'S',length : 25,label : '网点编号'},
	         {name : 'branchName',type : 'S',length : 25,label : '网点名称'}
	         
	];
	
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',fldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset: true}
	);
	
	//去缓存中查询网点数据
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
		}else{
		}
	}).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//子网点
	fldCfg = [ 
	         {name : 'branchCode',type : 'S',length : 10,label : '网点编号'},
	         {name : 'branchName',type : 'S',length : 10,label : '网点名称'}
	];
		
	DataSet.dsSubBranch = new jslet.data.createDataset('dsSubBranch', fldCfg,
			     {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset: true}
	);
	
	DataSet.dsSubBranch.recordClass('com.chenlai.cloud.paas.branch.Branch');
	DataSet.dsSubBranch.queryUrl("/cl-restapi/branch/getsubbranch.do");
	var doneEvent = DataSet.dsSubBranch.query();
	if (doneEvent) {
		doneEvent.done(function(result) {
			if (result && result.main) {
				DataSet.dsSubBranch.dataList(result.main);
//				DataSet.dsCriteria.setFieldValue('branchCode',branchCode);//设置操作网点的默认值
			}
		})
	}
	
	//定义目的地数据集 
	destinationfldCfg = [
           { name: 'destinationCode ',  type: 'S', length: 5, label: '目的地编码',visible : true},
           { name: 'destinationName ', type: 'S', length: 5, label: '目的地名称',visible : true},
         ];
	DataSet.dsDestination = jslet.data.createDataset('pub_destination', destinationfldCfg,{keyField  : 'destinationCode',codeField : 'destinationName',nameField : 'destinationName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_destination").done(
	function(data){
		if(data){
    		DataSet.dsDestination.dataList(data);
    	}
	});
	//需要添加的字段的数据集
	fldCfg = [
	   { name: 'branchCode', type: 'S', length: 10, label: '操作网点', lookup:{dataset:'dsSubBranch'}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
	   { name: 'senderTime', type: 'D', label: '寄件时间', displayFormat:'yyyy-MM-dd hh:mm:ss',valueStyle:1}
	];
	DataSet.dsCriteria = new jslet.data.createDataset('dsCriteria', fldCfg);
	
  //定义表头属性(主表格)
	fldCfg = [
		     { name: 'branchCode', type: 'S', label: '操作网点', displayWidth: 8, lookup:{dataset:"dsSubBranch"}},
		     { name: 'senderTitle', type: 'G', label: '寄件', displayWidth: 32,children:[
		        { name: 'senderTotal', type: 'S', label: '总件数', displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchCode]+"_s1" + "\')"', urlTarget:'_self',alignment:'center'},
	            { name: 'senderTotalBackBillNos', type: 'S', visible:false},
	            { name: 'arrival', type: 'S', label: '已到未返', displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchCode]+"_s2" + "\')"', urlTarget:'_self',alignment:'center'},
	            { name: 'arrivalBackBillNos', type: 'S', visible:false},
	            { name: 'notArrival', type: 'S', label: '未到', displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchCode]+"_s3" + "\')"', urlTarget:'_self',alignment:'center'},
	            { name: 'notArrivalBackBillNos', type: 'S', visible:false},
	            { name: 'back', type: 'S', label: '已返', displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchCode]+"_s4" + "\')"', urlTarget:'_self',alignment:'center'},
	            { name: 'backBillNos', type: 'S', visible:false}
	     ]},
	     { name: 'delivery', type: 'G', label: '派件', displayWidth: 32,children:[
			    { name: 'deliveryTotal', type: 'S', label: '总件数', displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchCode]+"_d1" + "\')"', urlTarget:'_self',alignment:'center'},
			    { name: 'deliveryTotalBillNos', type: 'S', visible:false},
			    { name: 'pickUp', type: 'S', label: '已收未发', displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchCode]+"_d2" + "\')"', urlTarget:'_self',alignment:'center'},
			    { name: 'pickUpBillNos', type: 'S', visible:false},
			    { name: 'notPickUp', type: 'S', label: '未收', displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchCode]+"_d3" + "\')"', urlTarget:'_self',alignment:'center'},
			    { name: 'notPickUpBillNos', type: 'S', visible:false},
			    { name: 'sender', type: 'S', label: '已发', displayWidth: 7,urlExpr: '"javascript:rowDetailAction(\'" +[branchCode]+"_d4" + "\')"', urlTarget:'_self',alignment:'center'},
			    { name: 'senderBillNos', type: 'S', visible:false}
		]}
	];
	
	// 创建表的数据集
	DataSet.dsTable = jslet.data.createDataset('dsTable', fldCfg);
	
	//寄件网点下拉框
	var senderBranchFldCfg =[{ name: 'branchName', type: 'S', length: 30},{ name: 'branchCode', type: 'S', length: 30}];
	DataSet.dsBackBillSb = jslet.data.createDataset('fieldSenderBranch', senderBranchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	
	//目的网点下拉框
	var receiverBranchFldCfg =[{ name: 'branchName', type: 'S', length: 30},{ name: 'branchCode', type: 'S', length: 30}];
	DataSet.dsBackBillRb = jslet.data.createDataset('fieldReceiverBranch', receiverBranchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	
	//操作人下拉框
	var operatorFldCfg =[{ name: 'userId', type: 'S', length: 30},{ name: 'userName', type: 'S', length: 30}];
	DataSet.dsBackBillOp = jslet.data.createDataset('pub_user', operatorFldCfg, {keyField: 'userId', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(
		function(data){
		if(data){
    		DataSet.dsBackBillOp.dataList(data);
    	}
	});
	
	// 数据类型下拉框数据集 0-无需回单；1-未回单；2-回单中；3-已回单
	DataSet.dsstatus = jslet.data.createEnumDataset('status','0:无需回单,1:未回单,2:回单中,3:配送中,4:已回单');
	//定义回单查询结果表头属性(弹出框)
	fldCfg = [
       { name: 'backbillNo', type: 'S', length: 30, label: '回单号', displayWidth: 10, editControl:'DBTextArea'},  
       { name: 'waybillNo', type: 'S', length: 30, label: '运单号', displayWidth: 10, editControl:'DBTextArea'},
       { name: 'status', type: 'S', length: 30,label: '回单状态',displayWidth: 13},
       { name: 'branchCode', type: 'S', length: 50, lookup: {dataset:"dsBranch"},label: '操作网点', displayWidth: 7},
       { name: 'operator', type: 'S', length: 50, lookup: {dataset:"pub_user"},label: '操作人', displayWidth: 5},
       { name: 'operateTime', type: 'D', label: '操作时间',displayFormat:'yyyy-MM-dd hh:mm:ss' },
       { name: 'senderBranch', type: 'S', length: 50, lookup: {dataset:"dsBranch"},label: '寄件网点', displayWidth: 7},	   
	   { name: 'senderCustomer', type: 'S', length: 50, label: '寄件客户', displayWidth: 5},
	   { name: 'sendTime', type: 'D', label: '寄件时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	   { name: 'receiverDestination', type: 'S', length: 50, lookup: {dataset:"pub_destination"},label: '目的地', displayWidth: 6},
	   { name: 'receiverBranch', type: 'S', length: 50, lookup: {dataset:"dsBranch"},label: '目的网点', displayWidth: 7},
	   { name: 'receiverCustomer', type: 'S', length: 50,label: '收件客户', displayWidth: 5},	   
	   { name: 'attachUrl', type: 'S', length: 100, label: '回单附件url', editControl:'DBTextArea',visible:false},
	   { name: 'attachName', type: 'S', length: 100, label: '回单附件', visible:false},
	   { name: 'attachNameShow', type: 'S', length: 100, label: '回单附件', displayWidth: 8, formula: '[attachName]==null?"":"<a target=\'_self\'  style=\'color:blue!important\' data-href=\'" +[attachUrl]+ "\' onclick=\'previewImage(this)\'>" +[attachName]+ "</a>"'},
	   { name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 12}
       ];
	// 创建表的数据集
	DataSet.dsBackBillDetail = jslet.data.createDataset('dsBackBillDetail', fldCfg);
			
		var commandCellRender = {
	  			createCell: function (otd, colCfg) {
	  				var oDiv = document.createElement("div");
	  				var a = document.createElement("a");
	  				a.innerHTML = '详情';
	  				a.href = 'javascript:void(0);';
	  	            a.onclick=function(){
	  	            	setTimeout(function(){
	  	            		DataSet.showPage();
	  	            	}, 1);
	  	            }
	  	            oDiv.style.textAlign = 'center';
	  	            $(oDiv).addClass('tbl-cell-event')
	  	            otd.appendChild(oDiv);
	  	            oDiv.appendChild(a);
	  			}
	  	    };	
		// 带有特殊列表格，如编辑图标等
	 backbillTblCfg = { type: "DBTable", dataset: "dsBackBillDetail", hasSeqCol: true,onlySpecifiedCol: false, rowHeight:28,
	            columns: [
	                  {cellRender: commandCellRender,width:40,label:'操作'}
	           ]
	 };
	
	 window.rowDetailAction=function(data){
		 if(data){	//有数据的时候才需要进行查询
			 DataSet.showDetailPage(data);
		 }else{
			 Clui.show("无数据记录");
		 }
	 }
	 
	module.exports = DataSet;
});