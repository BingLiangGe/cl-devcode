/*
 * Title: dataset 
 * Author: summer.wu 
 * Date: 2015-03-06
 */
define(function(require,exports,module){
	
	var jslet = require("jslet-ui"),
		Utils = require('utils'),
	    fldCfg=[],// 定义dataset结构对象
	    DataSet = {};// 定义数据集对象
	
		//子网点
		fldCfg = [ 
			         {name : 'branchName',type : 'S',length : 10,label : '网点名称'}, 
			         {name : 'branchCode',type : 'S',length : 25,label : '网点编号'},
			         {name : 'parentBranch',type : 'S',length : 25,label : '上级网点'}, 
		];
			
		DataSet.dsSubBranch = new jslet.data.createDataset('dsSubBranch', fldCfg,
				     {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', parentField: 'parentBranch',autoRefreshHostDataset: true}
		);
		
		DataSet.dsSubBranch.recordClass('com.chenlai.cloud.paas.branch.Branch');
		DataSet.dsSubBranch.queryUrl("/cl-restapi/branch/getsubbranch.do");
		var doneEvent = DataSet.dsSubBranch.query();
		if (doneEvent) {
			doneEvent.done(function(result) {
				if (result && result.main) {
					var data =  result.main;
					DataSet.dsSubBranch.dataList(Utils.sortTreeData(data, "branchCode", "parentBranch"));
//					function buildTree(parentBranch){
//						for(var i=0;i<data.length;i++){
//							var obj = data[i];
//							var branchCode = obj.branchCode;
//							var pBranch = obj.parentBranch;
//							if(parentBranch == pBranch){
//								DataSet.dsSubBranch.insertRecord();
//								DataSet.dsSubBranch.setFieldValue('branchCode',obj.branchCode);
//								DataSet.dsSubBranch.setFieldValue('parentBranch',obj.parentBranch);
//								DataSet.dsSubBranch.setFieldValue('branchName',obj.branchName);
//								buildTree(branchCode);
//							}
//						}
//					};
//					buildTree("");
				}
			})
		}
		
	   //公告
       fldCfg = [ 
		         {name : 'bulletinName' , type : 'S' , length : 200 , displayWidth : 10 , label : '公告名称' , required: true}, 
		         {name : 'bulletinContent',type : 'S' , length : 500 , displayWidth : 30 , label : '公告内容'}, 
		         {name : 'attachUrl' , type : 'S' , length : 100 , displayWidth : 10 , label : '附件'}, 
		         {name : 'attachName' , type : 'S' , length : 100 , displayWidth : 10 , label : '附件名称'}, 
		  	     {name : 'receiveBranchCode' , type : 'S' , length : 300 , displayWidth : 10 , label : '接收网点' ,   lookup: {dataset:"dsSubBranch", onlyLeafLevel:false} ,  valueStyle: 2 }, 
		         {name : 'creator' , type : 'N' , length : 10 , label : '创建人ID' , displayWidth : 10 , length : 10 , visible : false}, 
		         {name : 'publishBranchCode' , type : 'S',length : 10,label : '发布网点' , displayWidth : 10 , length : 10 , lookup: {dataset:"dsSubBranch"} , visible : false}, 
		  	     {name : 'creatorName' , type : 'S' , length : 10 ,	label : '发布人' ,	displayWidth : 10 , length : 10 , visible : false},
		  	     {name : 'createTime' , type : 'D' , label : '发布时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 15 , length : 20 , visible : false} 
		];
			
		DataSet.dsBulletin = new jslet.data.createDataset('dsBulletin' , fldCfg);
		
	module.exports = DataSet;
	
});