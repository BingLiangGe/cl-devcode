/**
 * Title: 操作日志
 * Author: vincent.deng
 * Date: 2015-06-23
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
		Cache = require("bizcommon").bizcache,
		Clui = require('clui'),
		Utils = require('common').utils;//引入公共资源包
		
		
	// 定义数据集对象
	var DataSet = {};
	
	//操作动作
	DataSet.actionDs = jslet.data.createEnumDataset('actionDs','D:删除, U:修改');
	
	//业务
	var boCodeFldCfg = [
       { name: 'boCode', type: 'S', label: '业务对象',length: 10,displayWidth: 12},	   
       { name: 'boName', type: 'S', label: '业务对象名称', length: 10,displayWidth: 12, readOnly:true},	         	                   
	                    ];
	
	DataSet.boCodeDs = jslet.data.createDataset('boCodeDs', boCodeFldCfg,{keyField  : 'boCode',codeField : 'boName',nameField : 'boName',autoRefreshHostDataset: true});  
	Cache.queryData("bo_bizobjectmeta").done(
	function(data){
		if(data){
			var filtereddata = [];			
			for(var i in data){
				if( data[i].boCode == "wb_waybill"|| data[i].boCode == "st_goodsarrival" || data[i].boCode == "st_delivery" 
					|| data[i].boCode == "sw_stowage"
					){
					filtereddata.push(data[i]);
				}
					
			}
    		DataSet.boCodeDs.dataList(filtereddata);
    	}
	});
	
	//网点
	fld = [ 
		     {name : 'branchCode',type : 'S',length : 10,label : '网点编号'},
		     {name : 'branchName',type : 'S',length : 10,label : '网点名称'}
	];
	DataSet.dsSubBranch = new jslet.data.createDataset('dsSubBranch', fld,
    {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset: true});
	DataSet.dsSubBranch.recordClass('com.chenlai.cloud.paas.branch.Branch');
	DataSet.dsSubBranch.queryUrl("/cl-restapi/branch/getsubbranch.do");
	
	
	//操作人
	var operatorFldCfg = [
       { name: 'userId', type: 'N', label: '操作人ID',length: 10,displayWidth: 12, visible:false},
       {name : 'branchCode',type : 'S',length : 15,label : '网点编号'},
       {name: 'tenantId', type: 'S', length: 60, label: "租户", visible:false},
       { name: 'userName', type: 'S', label: '操作人', length: 10,displayWidth: 12, readOnly:true}	         	                   
	                    ];
	
	DataSet.operatorDs = jslet.data.createDataset('operatorDs', operatorFldCfg,{keyField  : 'userId',codeField : 'userName',nameField : 'userName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_user").done(function(data){
    	if(data){
    		var doneEvent = DataSet.dsSubBranch.query();
    		if (doneEvent) {
    			doneEvent.done(function(result) {
    				if (result && result.main) {
    					DataSet.dsSubBranch.dataList(result.main);
    					var subBranchData = DataSet.dsSubBranch.dataList();    					
    		    		var user = new Array(); 
    		    		$.each(subBranchData, function(key, subBranchData){   	
    		    		      $.each(data, function(key, userData){    			
    			    			if(userData.branchCode === subBranchData.branchCode && userData.isEnabled===1){
    			    				if(user.indexOf(userData)==-1){
    			    					user.push(userData);
    			    				}	 
			    				}
    		    			})
    					})    				
    		    		DataSet.operatorDs.dataList(user);
    				}
    			})
    		}
    	}
    });
	
	var criteriaFldCfg = [
	   { name: 'operateTime', type: 'D', label: '操作时间',length: 19,displayFormat:'yyyy-MM-dd hh:mm:ss',displayWidth: 19, valueStyle:1},
	   { name: 'boCode', type: 'S', label: '业务名称', length: 10,lookup: {dataset:"boCodeDs"}},
	   { name: 'operatorId', type: 'S', label: '操作人', length: 10,lookup: {dataset:"operatorDs"}},	   
	   { name: 'action', type: 'S', label: '操作类型', length:10,lookup: {dataset:"actionDs"}},	   
	   ]; 
	   
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', criteriaFldCfg, {autoRefreshHostDataset : false});
     	
	//定义修改日志详情表
	var fldCfg = [
        { name: 'logId', type: 'S', label: '操作日志主键', displayWidth: 10,visible : false},  
        { name: 'operateTime', type: 'D', label: '操作时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},
       
        { name: 'operatorId', type: 'N', label: '操作人id', length:10,visible : false},
        { name: 'operator', type: 'S', label: '操作人', length:10,readOnly:true},	 
        { name: 'action', type: 'S', label: '操作类型', length:10,lookup: {dataset:"actionDs"},readOnly:true},

        { name: 'aaaa', type: 'S', label: '操作内容', length:10,formula:'[action] + [fieldCode]+"值为 "+[fieldValue]',visible : false},
	     	    	                
        { name: 'fieldCode', type: 'S', label: '修改对象编码', length: 10, visible : false},
        { name: 'fieldName', type: 'S', label: '修改对象', length: 10}, 
        { name: 'fieldValue', type: 'S', label: '新值', length: 10},
        { name: 'oldValue', type: 'S', label: '旧值', length: 10},
  
	];
	DataSet.dsbizlogmodifyTable = jslet.data.createDataset('dsbizlogmodifyTable',fldCfg, {autoRefreshHostDataset : false});
	
	//定义删除日志详情表
	var defldCfg = [
        { name: 'logId', type: 'S', label: '操作日志主键', displayWidth: 10,visible : false},  
        { name: 'operateTime', type: 'D', label: '操作时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},
       
        { name: 'operatorId', type: 'N', label: '操作人id', length: 10,visible : false},
        { name: 'operator', type: 'S', label: '操作人', length: 10,readOnly:true},	 
        { name: 'action', type: 'S', label: '操作类型', length: 10,lookup:{dataset:"actionDs"},readOnly:true},
        { name: 'fieldCode', type: 'S', label: '删除对象编码', length: 10, visible : false},
        { name: 'fieldName', type: 'S', label: '删除对象编码', length: 10}, 
        { name: 'fieldValue', type: 'S', label: '对象值', length: 10},       
        
	];
	DataSet.dsbizlogdeleteTable = jslet.data.createDataset('dsbizlogdeleteTable',defldCfg, {autoRefreshHostDataset : false});
	
	
	//定义列的表头属性 
	var fldCfg = [
        { name: 'logId', type: 'S', label: '操作日志主键', displayWidth: 10,visible : true},  
        { name: 'operateTime', type: 'D', label: '操作时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 12,readOnly:true},
        { name: 'boCode', type: 'S', label: '业务名称', length: 10,lookup: {dataset:"boCodeDs"}, readOnly:true},
        { name: 'operatorId', type: 'N', label: '操作人id', length: 10,visible : false},
        { name: 'operator', type: 'S', label: '操作人', length: 10,readOnly:true},	 
        { name: 'action', type: 'S', label: '操作类型', length: 10, lookup: {dataset:"actionDs"},readOnly:true},

        { name: 'aaaa', type: 'S', label: '操作内容', length: 10,formula:'[action] + [fieldCode]+"值为 "+[fieldValue]'},
	     	    	     
        { name: 'keyField', type: 'S', label: '修改模块', length: 10},
        { name: 'keyValue', type: 'S', label: '模块值', length: 10},
        
        { name: 'fieldCode', type: 'S', label: '修改对象', length: 10},
        { name: 'fieldValue', type: 'S', label: '对象修改值', length: 10},
  
	];
	DataSet.dsbizlogTable = jslet.data.createDataset('dsbizlogTable',fldCfg);
	DataSet.dsbizlogTableCopy = jslet.data.createDataset('dsbizlogTableCopy',fldCfg);
	
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '查看';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
	            	window.setTimeout(function(){
	            		var logId = DataSet.dsbizlogTable.getFieldValue("logId");
	            		var action = DataSet.dsbizlogTable.getFieldValue("action");
	            		var operateTime = DataSet.dsbizlogTable.getFieldValue("operateTime");
	            		var boCode = DataSet.dsbizlogTable.getFieldValue("boCode");
	            		
	            		DataSet.showLogDetail({"logId":logId, "action":action, "operateTime":operateTime, "boCode":boCode});	            		
	            	}, 1);
	            }
				
//	            var deleteBtn = document.createElement("a");
//	            deleteBtn.innerHTML = '删除';
//	            deleteBtn.href = 'javascript:void(0);';
//	            deleteBtn.onclick=function(){
//	            	window.setTimeout(function(){
//	            		var logId = DataSet.dsbizlogTable.getFieldValue("logId");	            			            		
//        				Clui.confirm("确认删除？",function(){
//        					DataSet.dsbizlogTable.submitUrl("/cl-restapi/bizlog/deletebizlog.do");
//        					DataSet.dsbizlogTable.deleteRecord();
//        					DataSet.dsbizlogTable.submit({"logId":logId}).done(function(data){
//        						 var saveOk = data.extraInfo.success;
//        						 if(saveOk=="操作成功"){
//        							 Clui.alert("删除成功！",null,"success");
//        						 }else{
//        							 Clui.alert("删除失败！",null,"error");
//        						 }
//        						 DataSet.dsbizlogTable.queryUrl("/cl-restapi/bizlog/findbizlog.do");
//        						 DataSet.dsbizlogTable.query(DataSet.dsCriteria.getRecord()).done(function(data){	    		 
//        							 });
//        					});        			        					            		            			
//        		  });
//	            	
//	            }, 1);
//
//	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            //oDiv.appendChild(deleteBtn);
			}
	};
	
		// 带有特殊列表格，如编辑图标等
     bizLogTblCfg = { type: "DBTable", dataset: "dsbizlogTable",onlySpecifiedCol: true,readOnly:false, rowHeight:28,
	            columns: [
                      {cellRender: commandCellRender,width:100,label:'操作'},
	                  { field: "operateTime" }, { field: "boCode" }, { field: "operator" }, { field: "action" },	                                              	                  
	           ]
	    };   
		
	module.exports = DataSet;
	
	
});