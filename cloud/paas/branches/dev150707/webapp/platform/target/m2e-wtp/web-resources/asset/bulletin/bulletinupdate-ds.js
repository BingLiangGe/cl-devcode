/*
 * Title: dataset 
 * Author: summer.wu 
 * Date: 2015-03-06
 */
define(function(require,exports,module){
	
	var jslet = require("jslet-ui"),
		Clui = require("clui"), 
        Cache = require("bizcommon").bizcache,//引入缓存包
		fldCfg=[] ,// 定义dataset结构对象
		DataSet = {} ;// 定义数据集对象
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	var branchCode = user.branchCode;
	
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var a = document.createElement("a");
				a.innerHTML = '详细';
				a.href = 'javascript:void(0);';
	            a.onclick=function(){
	            	window.setTimeout(DataSet.showConfirmPage, 1);
	        		DataSet.showConfirmPage();
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(a);
			}
	    };
	
	//所有网点
	fldCfg = [ 
	         {name : 'branchCode',type : 'S',length : 15,label : '网点编号'},
	         {name : 'branchName',type : 'S',length : 15,label : '网点名称'} 
	         
	];
	
	DataSet.dsBranch = jslet.data.createDataset('dsBranch',fldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset: true}
	);
	
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.dsBranch.dataList(data);
    	}else{
    	}
    }).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//子网点
	fldCfg = [ 
	          {name : 'branchCode',type : 'S',length : 15,label : '网点编号'},
	         {name : 'branchName',type : 'S',length : 15,label : '网点名称'} 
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
//				DataSet.dsDataCriteria.setFieldValue('receiveBranchCode',branchCode);//设置目的网点的默认值
			}
		})
	}
	
	//状态
    fldCfg = [ 
		    {name : 'stateId',type : 'S',length : 10,label : '状态ID'}, 
		    {name : 'stateName',type : 'S',length : 10,label : '状态'} 
   	];
   	
   	DataSet.dsState = jslet.data.createDataset('dsState', fldCfg, {
	   		keyField : 'stateId',
	   		codeField : 'stateId',
	   		nameField : 'stateName'
   	});
   	var data = [ 
	 	    {stateId : '0',stateName : '待阅读' }, 
	 	    {stateId : '1',stateName : '已阅读' }
 	];
   	 DataSet.dsState.dataList(data);
	
	//公告查询
	fldCfg = [ 
	         {name : 'bulletinName',type : 'S',length : 500,displayWidth : 10,label : '公告名称' }, 
	         {name : 'receiveBranchCode',type : 'S',length : 10,label : '接收网点',displayWidth : 10,length : 10 , lookup : {dataset:"dsSubBranch"} ,  editControl:{'type':'DBAutoComplete', "onGetFilterField":"doGetFilterByBranch"}}, 
	         {name : 'createTime',type : 'D',label : '发布时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',displayWidth : 15,length : 19, valueStyle: 1}, 
	];
	
	DataSet.dsDataCriteria = new jslet.data.createDataset('dsDataCriteria', fldCfg);

	//公告
	fldCfg = [ 
	         {name : 'bulletinId' , type : 'N' , length : 20 , displayWidth : 10,label : '公告ID' , visible: false}, 
             {name : 'deleteAction',  type: 'S', length: 30, label: '操作', alignment:"center", fixedValue: '<span class ="tbl-cell-event" >删除</span>', displayWidth: 4, readOnly:true, urlExpr: '"javascript:deleteAction()"', urlTarget:'_self'}, 
             {name : 'receiveBranchCode' , type : 'S' , length : 200 , displayWidth : 15 , label : '接收网点' , lookup : {dataset:"dsBranch"} , valueStyle: 2},
	         {name : 'publishBranchCode' , type : 'S' , length : 10 , label : '发布网点' , displayWidth : 10 , lookup : {dataset:"dsBranch"}}, 
	         {name : 'bulletinName' , type : 'S' , length : 15 , displayWidth : 8 , label : '公告名称'}, 
	         {name : 'bulletinContent' , type : 'S' , length : 500 , displayWidth : 30 , label : '公告内容'}, 
	         {name : 'attachUrl' , type : 'S' , length : 20 , displayWidth : 10,label : '附件URL'}, 
	         {name : 'attachName' , type : 'S' , length : 20 , displayWidth : 10,label : '附件名称' ,visible: false}, 
	         {name : 'attachShow' , type : 'S' , length : 20 , displayWidth : 10,label : '附件' , formula: '"<a target=\'_blank\'  style=\'color:blue!important\' data-href=\'" +[attachUrl]+ "\' onclick=\'previewImage(this)\'>" +[attachName]+ "</a>"'}, 
	         {name : 'state' , type : 'S' , length : 20 , displayWidth : 6 , label : '状态' , lookup : {dataset:"dsState"}},
	         {name : 'creator' , type : 'N',	length : 10 , label : '创建人ID' , displayWidth : 10 , length : 10 , visible : false}, 
	  	     {name : 'creatorName' , type : 'S' , length : 10 ,	label : '发布人',	displayWidth : 6 , length : 10},
	  	     {name : 'createTime' , type : 'D' ,label : '发布时间' , displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 15 , length : 20} 
		];
		
		DataSet.dsBulletin = new jslet.data.createDataset('dsBulletin', fldCfg);
		tblCfg = {type: "DBTable" ,  dataset: "dsBulletin" ,  onlySpecifiedCol: true ,  rowHeight:28 ,
	            columns: [  { field: "deleteAction" } , { field: "receiveBranchCode" } , { field: "bulletinName" } , {cellRender: commandCellRender , width:80 ,length : 5 , displayWidth : 8 , label:'公告内容'} , { field: "attachShow" } , { field: "state" } , { field: "creator" } ,  { field: "creatorName" } , { field: "publishBranchCode" } , { field: "createTime" } ]
	    };
	
	module.exports = DataSet;
	
});