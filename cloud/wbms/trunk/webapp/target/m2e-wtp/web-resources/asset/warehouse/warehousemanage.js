/**
 * Title: warehouse
 * Author: gavin.Zhou
 * Date: 2015-05-13
 * */
define(function(require) {
	// 引入所需要的第三方包
	var common = require("common");
	var $ = require('$'), 
	jslet = require('jslet-ui'),
	Utils = common.utils,
	Clui = require("clui"),
	DataSet = require("./warehousemanage-ds.js");
	
	var BizCommonUtils = require("bizcommon").bizutils;
	
	var menuId = Utils.request('menuId');
	var warehouseTreeDs =DataSet.warehouseTreeDs,
	    warehouseTypeDs=DataSet.warehouseTypeDs;
	warehouseTreeDs.recordClass("com.chenlai.cloud.wms.warehouse.entity.WarehouseInfo");
	//库位类型数据集
	warehouseTypeDs.queryUrl("/cl-wms/warehousetype/query.do");
	warehouseTypeDs.query().done(function(result){
		warehouseTypeDs.dataList(BizCommonUtils.sortTreeData(result.main,'warehouseTypeId','parentId'));
	});
	warehouseTreeDs.submitUrl("/cl-wms/warehouse/save.do");
	warehouseTreeDs.queryUrl("/cl-wms/warehouse/query.do");
	
	//封装数据
	var packageTreeDS=function(resultData,dataDS){
		var treeData = [];
		recursiveGetChildNode(treeData,resultData);
		dataDS.dataList(treeData);
	 }
	//是否为英语大写字母,返回： 如果通过验证返回true,否则返回false 
	var checkUppercase=function(obj)   
	{          
	   if (/^[A-Z]+$/.test(obj))    
	   {   
	      return true;   
	   }    
	   return false;   
	}  
	//是否为数字,返回： 如果通过验证返回true,否则返回false 
	var checkNumber=function(obj)   
	{          
	   if (/^\d+$/.test(obj))   
	   {   
	      return true;   
	   }    
	   else    
	   {  
	      return false;   
	   }   
	} 
	 //判断是否是大写字母或数字,返回： 如果通过验证返回true,否则返回false 
	var checkZhOrNumOrLett=function(obj){          
		   if (checkUppercase(obj)) {   
		     return true;   
		   } 
		   if(checkNumber(obj)){
			   return true;    
		   }
		   return false;   
		}                             
   warehouseTreeDs.getField('warehouseCode').customValidator(function(fldObj, fldValue){
		warehouseTypeDs.findByKey(warehouseTreeDs.getFieldValue('warehouseType'));
		var length=warehouseTypeDs.getFieldValue('length');
		var validchars=warehouseTypeDs.getFieldValue('validchars');
		var flag=true;
		var errorMsg=null;
		if(fldValue.length>length){
			flag=false;
			errorMsg= "库位中代码"+fldValue+'不能超过'+length+'！';
		}else{
			if(validchars==1)
			   {
					 var resultMark=checkUppercase(fldValue);
					 if(!resultMark){
						 flag=false;
						 errorMsg= '该编号不能有特殊字符,只能输入大写英文字母！';
					 }
			   }else if(validchars==2){
					 var resultMark=checkNumber(fldValue);
					 if(!resultMark){
						 flag=false;
						 errorMsg= '该编号不能有特殊字符,只能输入数字！';
					 }  
			   }else if(validchars==3){
					 var resultMark=checkZhOrNumOrLett(fldValue);
					 if(!resultMark){
						 flag=false;
						 errorMsg= '该编号不能有特殊字符,只能输入大写英文字母或数字！';
					 }  
			   }
		}
		if(!flag){
			 $("#btnReset").show();
		}
		return errorMsg
	});
	var doneEvent=warehouseTreeDs.query().done(function(result){
		var rootNodes = result.main;
		packageTreeDS(rootNodes,warehouseTreeDs);
		if(rootNodes.length>0)
		{
			$("#btnAdd").attr("disabled",false);
		}else{
			$("#btnAdd").attr("disabled",true);
		}
	});
	//递归封装节点
	function recursiveGetChildNode(arrayTree,nodes){
		for ( var j in nodes) {
			rec = {
				warehouseId:nodes[j].warehouseId,
				warehouseCode : nodes[j].warehouseCode,
				warehouseName : nodes[j].warehouseName,
				warehouseType:nodes[j].warehouseType,
				parentId : nodes[j].parentId,
				parentName:nodes[j].parentName,
				sortOrder:nodes[j].sortOrder,
				length:nodes[j].length,
				width:nodes[j].width,
				height:nodes[j].height,
				rows:nodes[j].rows,
				columns:nodes[j].columns,
				layers:nodes[j].layers,
				isRoot:nodes[j].root,
				wholeCode:nodes[j].wholeCode
			};
			arrayTree.push(rec);
			if(nodes[j].childNodes!=null)
			{
				recursiveGetChildNode(arrayTree,nodes[j].childNodes);
			}
		}
	}
	var buttonIsDisabled=function(isDisabled){
		$("#btnAdd").attr("disabled",isDisabled);
		$("#btnAddChild").attr("disabled",isDisabled);
	}
	var operation;
	//结果集监听事件
	warehouseTreeDs.datasetListener(function(eventType, dataset) {
			 if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
				   if(warehouseTreeDs.getFieldValue('isRoot'))
				   {
					 //如果是根节点
					$("#btnAdd").hide();
					$("#btnSave").hide();
					$("#btnDelete").hide();
					$("#btnAddChild").html('<i class="fa fa-plus-o"></i> 新增仓库');
					$("#btnAddChild").attr("disabled",false);
					$("#btnAddChild").show();
					warehouseTreeDs.getField('parentName').label('所属公司'); 
					warehouseTreeDs.getField('warehouseName').label('公司名称');
				 }else{
					$("#btnAdd").show();
					$("#btnSave").show();
					$("#btnDelete").show();
				 } 
				if(warehouseTypeDs.findByKey(warehouseTreeDs.getFieldValue('warehouseType'))){
					$("#btnAdd").html('<i class="fa fa-plus-o"></i> 新增'+warehouseTypeDs.getFieldValue('warehouseTypeName')+'');
					warehouseTreeDs.getField('warehouseName').label(warehouseTypeDs.getFieldValue('warehouseTypeName') + '名称');
					warehouseTreeDs.getField('rows').disabled(warehouseTypeDs.hasChildren());
					warehouseTreeDs.getField('columns').disabled(warehouseTypeDs.hasChildren());
					warehouseTreeDs.getField('layers').disabled(warehouseTypeDs.hasChildren());
					warehouseTreeDs.getField('length').disabled(warehouseTypeDs.hasChildren());
					warehouseTreeDs.getField('width').disabled(warehouseTypeDs.hasChildren());
					warehouseTreeDs.getField('height').disabled(warehouseTypeDs.hasChildren());
					//label显示 ‘所属XX’
					if(warehouseTypeDs.getFieldValue('parentId')==null)
					{
						warehouseTreeDs.getField('parentName').label('所属公司'); 
					}else{
						warehouseTypeDs.findByKey(warehouseTypeDs.getFieldValue('parentId'));
						warehouseTreeDs.getField('parentName').label('所属'+warehouseTypeDs.getFieldValue('warehouseTypeName')); 
					}
					if(warehouseTypeDs.findByField('parentId',warehouseTreeDs.getFieldValue('warehouseType'))){
						//定位到子级节点
						$("#btnAddChild").html('<i class="fa fa-plus-o"></i> 新增'+warehouseTypeDs.getFieldValue('warehouseTypeName')+'');
						$("#btnAddChild").show();
					}else{
						warehouseTypeDs.findByKey(warehouseTreeDs.getFieldValue('warehouseType'))
						$("#btnAddChild").html('<i class="fa fa-plus-o"></i> 新增'+warehouseTypeDs.getFieldValue('warehouseTypeName')+'');
						$("#btnAddChild").hide();
					}
				  }
			   }	 
	       });
	var parentCodes="";
	//递归获取所有上级节点的编码
	var getParentCodes=function(parentId){
		var array=warehouseTreeDs.dataList();
		for(var i in array){
			if(parentId==array[i].warehouseId)
			{
				//过滤根节点
				if(array[i].parentId)
				{
					var warehouseCode=array[i].warehouseCode;
					parentCodes=parentCodes+warehouseCode.substring(0,1);	
					getParentCodes(array[i].parentId);	
				}
			}
		}
	}
	var events = {
		addNode:function(){
			//添加平级节点
			operation="addSibling";
			var warehouseTypeId = warehouseTreeDs.getFieldValue('warehouseType');
			var parentId = warehouseTreeDs.getFieldValue('parentId');
			warehouseTreeDs.insertChild(parentId);
			warehouseTreeDs.setFieldValue('warehouseType',warehouseTypeId);
		},
		addChildNode:function(){
			operation="addChild";
			 //增加子节点
			warehouseTypeDs.findByField('parentId',warehouseTreeDs.getFieldValue('warehouseType')); 
			var parentId=warehouseTreeDs.getFieldValue('warehouseId');
	     	warehouseTreeDs.insertChild(parentId); 
	     	warehouseTreeDs.setFieldValue('warehouseType',warehouseTypeDs.getFieldValue('warehouseTypeId'));
			warehouseTreeDs.getField('warehouseName').label(warehouseTypeDs.getFieldValue('warehouseTypeName') + '名称');
		},
		saveNode:function(){
			var parentId = warehouseTreeDs.getFieldValue('parentId');
            parentCodes="";
			getParentCodes(parentId);//拼接所有上级节点的编码
			parentCodes=parentCodes.split("").reverse().join("");//倒序拼结的编码
			//当前新增的节点编码
			var addWarehousCode=warehouseTreeDs.getFieldValue('warehouseCode');
			warehouseTypeDs.findByKey(warehouseTreeDs.getFieldValue('warehouseType'))
			var oldWholeCode=warehouseTreeDs.getFieldValue('wholeCode');
			if(!warehouseTypeDs.hasChildren())
			{
				var wholeCode=parentCodes+addWarehousCode.substring(0,2);
				if(oldWholeCode!==wholeCode)
				{
					//巷道截取2位
					warehouseTreeDs.setFieldValue('wholeCode',wholeCode);
				}
			}else if(parentId){
				var wholeCode=parentCodes+addWarehousCode.substring(0,1);
				if(oldWholeCode!==wholeCode)
				{
					//公司、仓库、区域、库区截取编码一位
					warehouseTreeDs.setFieldValue('wholeCode',wholeCode);
				}
			}
			var doneEvent = warehouseTreeDs.submit();
			doneEvent.done(function(result){
				if(result){
					Clui.alert("保存成功!");
				}
			}).fail(function(result){
				if(!result) { 
    		        return;
    		    }
				var extraInfo = result.extraInfo;
				$("#btnReset").show();
				if(extraInfo){
					var msg = "";
					/*if(extraInfo.code){
						msg += extraInfo.code;
					}*/
					if(extraInfo.name){
						msg += extraInfo.name;
					}
					if(msg){
						Clui.alert(msg);
					}
					return;
				}
		  });
		},
		deleteNode:function(){
			var deleteName = warehouseTreeDs.getFieldValue("warehouseName");
			Clui.confirm('确定删除节点： '+deleteName+'?',function(){
                if(warehouseTreeDs.hasChildren())
			    {
                	Clui.alert("该节点存在子节点，不允许删除！");
			    	return false;
			    }else{
			    	warehouseTreeDs.deleteRecord();
					var doneEvent = warehouseTreeDs.submit();
					doneEvent.done(function(result){
						Clui.show("删除成功!");
					}).fail(function(result){
						$("#btnReset").show();
					});
			    }
			});	
		},
		btnResetCancel:function(){
			warehouseTreeDs.cancel();	
		}
	};
	
	/**
	 * 动态为按钮绑定事件
	 */
	var eventMap = {
			"#btnAdd click": events.addNode,
			"#btnSave click":events.saveNode,
			"#btnDelete click":events.deleteNode,
			"#btnAddChild click": events.addChildNode,
			"#btnReset click": events.btnResetCancel
	};
	Utils.fireEvent(eventMap);
	// 生成树
	function initialize() {
		treeCfg = {
			type : 'DBTreeView',
			dataset : 'warehouseTree',
			displayFields : '[warehouseName]',
			hasCheckBox : false,
			expandLevel : 0
		};
	}
	initialize();
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
});