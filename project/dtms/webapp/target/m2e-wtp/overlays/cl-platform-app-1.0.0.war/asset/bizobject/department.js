/**
 * Title: 部门（网点）
 * Author: wolf.lang
 * Date: 2015-04-24
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
	    jslet = require("jslet-ui"),
	    Utils = require("common").utils,
	    Clui = require("clui"),
	    filesaver = require('common').filesaver,
	    Cache = require("common").bizcache,
	    DataSet = require("./department-ds");	
	// 定义数据集对象
	var deptTableDs = DataSet.deptTableDs,
		criteriaDs = DataSet.criteriaDs,
		tenantId = sessionStorage.tenantId;
	
	deptTableDs.submitUrl("/cl-restapi/department/save.do");
	deptTableDs.queryUrl("/cl-restapi/department/querytreedata.do");
	
	//ajax请求后台函数
	var Funs = {
		post : function(_url,_data, _callback){
			 var config = {
		    	url : _url,
		    	data: _data,
		    	dataType: 'json',
		    	successHandler : _callback
		    };
		    Utils.ajax(config);
		}
	};
	var _innerCode = sessionStorage.innerCode;
//    synchronizer.done(function(){
//    	Funs.post("/cl-restapi/department/querytreedata.do", null , function(data){
//    		queryTree(data.main);
//		});
//    });
	
    function queryTree(treeData){
    	Cache.queryData("pub_branch").done(function(branchs){
			// 填充数据
			treeData = Utils.filterByInnerCode(treeData, branchs, _innerCode);
		
			var branchCodes = new Array();	//要添加的网点的数组
    		var branchMap = {};	//不要重复添加一个网点
    		if(treeData){
				for(var i=0,len=treeData.length; i<len; i++){
					var treeNode = treeData[i];
					if(!treeNode.parentId){	//没有parentId 说明这个是根节点，加入网点的信息
						if(!branchMap[treeNode.branchCode]){
							branchMap[treeNode.branchCode] = treeNode.branchCode;
							
							var code = "branchCode_"+treeNode.branchCode;	//加上"branchCode_"避免出现网点编码和部门编码相同，从而导致构建树失败

							treeNode.parentId = code;	//原根节点父节点变为 虚构的网点节点	
							
							var branchCodeNode = {};	//构建网点对象
							branchCodeNode.deptId = code;	//虚构一个网点节点
							if(DataSet.branchDs.findByField('branchCode', treeNode.branchCode)){
								branchCodeNode.deptName = DataSet.branchDs.getRecord().branchName+"部门信息";	
							}
							branchCodes.push(branchCodeNode);
						}else{
							treeNode.parentId = "branchCode_"+treeNode.branchCode;;	//加上"branchCode_"避免出现网点编码和部门编码相同，从而导致构建树失败
						}
					}
				}	
				treeData = treeData.concat(branchCodes);
				deptTableDs.dataList(Utils.sortTreeData(treeData, "deptId", "parentId"));
				
				var deptName = DataSet.criteriaDs.getFieldValue("deptName");
				var branchCode = DataSet.criteriaDs.getFieldValue("branchCode");
				var deptCode =  DataSet.criteriaDs.getFieldValue("deptCode");
				var queryStr = '';
				if(deptCode){
					queryStr  = queryStr + '[deptCode] == "'+ deptCode+'"';
				}
				if(deptName){
					queryStr  = queryStr + '[deptName] == "'+ deptName+'"';
				}
				if(branchCode){
					if(queryStr){
						queryStr = queryStr +  ' && [branchCode] == "'+ branchCode+'"';
					}else{
						queryStr = queryStr +  '[branchCode] == "'+ branchCode+'"';
					}
				}
				if(queryStr){
					deptTableDs.find(queryStr);
				}
			}
		});
    }
    
	//生成树
	function buildTree() {
		treeCfg = { 
	        type: 'DBTreeView', 
			dataset: 'deptTableDs', 
			displayFields: '[deptCode]==null ? ([deptName] || ""): [deptName] + "("+[deptCode] +")"',
	        hasCheckBox: false, 
	        expandLevel: 0
		};
	};
	//生成树
	buildTree();
	
	//按钮和文本修改为可操作
	var addIsDisable = true;//新增的时候光标移到插入行上，进入表格选中事件触发enableBtnAndTxt()函数的判断参数
	var enAbleTxt = function(isDisable){
		if(!isDisable){
			deptTableDs.readOnly(false);
			$("#btnSubmit").removeAttr("disabled");
			$("#btnDelete").removeAttr("disabled");
		}
		if(isDisable){
			deptTableDs.readOnly(true);
			$("#btnSubmit").attr("disabled",true);
			$("#btnDelete").attr("disabled",true);
			$("#btnAddChildren").attr("disabled",true);
		}
	};
	
	enAbleTxt(true);
	
	/**
	 * 事件组
	 */
	var events = {
			query: function(){
				Funs.post("/cl-restapi/department/querytreedata.do", null , function(data){
		    		queryTree(data.main);
				});
			},
			
			cancel : function(){
				criteriaDs.deleteRecord();
				//保持当前的网点
				DataSet.criteriaDs.setFieldValue("branchCode",sessionStorage.branchCode);
			},
			
			//新增同级
			addEqual : function(){
				var parentId = deptTableDs.getFieldValue('parentId');
				deptTableDs.insertRecord();
				enAbleTxt(false);
				addIsDisable = false;
				deptTableDs.focusEditControl('deptCode');
				loadData();
				deptTableDs.setFieldValue('parentId',null);
			},
			
			//新增下级
			addChildren : function(){
				var deptId = deptTableDs.getFieldValue('deptId');
				deptTableDs.insertRecord();
				enAbleTxt(false);
				addIsDisable = false;
				deptTableDs.focusEditControl('deptCode');
//				loadData();
				DataSet.staffDs.dataList(null);
				deptTableDs.setFieldValue('parentId',deptId);
			},
			
			del : function(){
				var deleteName = deptTableDs.getFieldValue("deptName");
				Clui.confirm('确定删除部门： '+deleteName+'?',function(){
					deptTableDs.deleteRecord();
					var doneEvent = deptTableDs.submit();
					doneEvent.done(function(result){
						if(!result) {
					        return;
					    }
						Clui.show("删除成功!");
						var doneEvent = deptTableDs.query();
						doneEvent.done(function(data){
							if(!data) {
						        return;
						    }
							if(data.main){
								queryTree(data.main);
							}
						});
					});
				});
			},
			
			submit : function (){
				var deptCode = deptTableDs.getFieldValue('deptCode');
				var doneEvent = deptTableDs.submit();
				doneEvent.done(function(result){
					Clui.show("保存成功!");
					var doneEvent = deptTableDs.query();
					doneEvent.done(function(data){
						if(!data) {
					        return;
					    }
						if(data.main){
							queryTree(data.main);
						}
						//@@check 严重：不能写死产品代码 - Tony
						// 刷新缓存
						Cache.deleteDB('cl-tms-cache-' + tenantId, function(result) {
							//刷新网点缓存
							Cache.refresh(true, false, function(){
								queryDepartment(deptCode);
							});
						});
					});
				});
			},
			
			dsTableExports : function(e){
				var fileName = '部门.csv', data = deptTableDs.exportCsv(true, true);
				var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
			    filesaver(blob, fileName);
			},
			
			update : function(){
				setTimeout(function(){
					deptTableDs.readOnly(false);
					enAbleTxt(false);
				},1);
				
				loadData();
			},
			
			cancelEdit : function(){
				setTimeout(function(){
					deptTableDs.readOnly(true);
					enAbleTxt(true);
				},1);
			}
	};
	
	function loadData(){
		queryDepartment();
		DataSet.staffDs.dataList(null);
		//获取所属网点的员工下拉
		Cache.queryData("pub_staff").done(function(data){
	    	if(data){
	    		DataSet.staffDs.dataList(data);
	    		DataSet.staffDs.fixedFilter('[tenantId] == "'+ tenantId +'" && [branchCode] == "'+ deptTableDs.getFieldValue("branchCode") +'"');
				DataSet.staffDs.filtered(true);
	    	}
	    });
	}
	
	//获取所属网点的下拉值
	function queryDepartment(deptCode) {
		DataSet.deptDs.dataList(null);
		//获取所属网点的下拉值
		Cache.queryData("pub_department").done(function(data){
	    	if(data){
	    		DataSet.deptDs.dataList(data);
	    		DataSet.deptDs.fixedFilter('[tenantId] == "'+ tenantId +'" && [branchCode] == "'+ deptTableDs.getFieldValue("branchCode") +'"');
				DataSet.deptDs.filtered(true);
	    	}
	    	//定位到保存前的位置（结构树的位置）
	    	if(deptCode){
	    		deptTableDs.find('[deptCode] == "'+ deptCode +'"');
	    	}
	    });
	}
	
	/**
	 * 动态为按钮绑定事件
	 */
//	var eventMap = {
//		"#btnCancle click": events.cancel,
//		"#btnSearch click": events.query,
//		"#btnAdd click": events.add,
//		"#btnDelete click": events.del,
//		"#btnSubmit click": events.submit,
//		"#btnexport click": events.dsTableExports,
//		"#btnUpdate click": events.update,
//		"#btnCancelEdit click": events.cancelEdit
//	};
//	Utils.fireEvent(eventMap);
	var actions =  [
	        		{selector: '#btnCancle', evt:'click', func:events.cancel, actionCode: ''},
	        		{selector: '#btnSearch', evt:'click', func: events.query, actionCode: 'department_query'},
	        		{selector: '#btnAddEqual', evt:'click', func:events.addEqual, actionCode: 'department_edit'},
	        		{selector: '#btnAddChildren', evt:'click', func:events.addChildren, actionCode: 'department_edit'},
	        		{selector: '#btnDelete', evt:'click', func:events.del, actionCode: 'department_edit'},
	        		{selector: '#btnSubmit', evt:'click', func: events.submit, actionCode: 'department_edit'},
	        		{selector: '#btnexport', evt:'click', func:events.dsTableExports, actionCode: 'department_query'},
	        		
	        		{selector: '#btnUpdate', evt:'click', func:events.update, actionCode: 'department_edit'},
	        		{selector: '#btnCancelEdit', evt:'click', func: events.cancelEdit, actionCode: 'department_edit'},
	        	];
    Utils.createAction('pub_department', actions);
    
	
	
	//所属网点和所属部门级联
	deptTableDs.onFieldChange(function(fieldName,fieldValue){
		if(fieldName == 'branchCode'){
			Cache.queryData("pub_department").done(function(data){
		    	if(data){
		    		DataSet.deptDs.dataList(data);
		    		DataSet.deptDs.fixedFilter('[tenantId] == "'+ tenantId +'" && [branchCode] == "'+ fieldValue +'"');
					DataSet.deptDs.filtered(true);
		    	}
		    });
			
			Cache.queryData("pub_staff").done(function(data){
		    	if(data){
		    		DataSet.staffDs.dataList(data);
		    		DataSet.staffDs.fixedFilter('[tenantId] == "'+ tenantId +'" && [branchCode] == "'+ fieldValue +'"');
					DataSet.staffDs.filtered(true);
		    	}
		    });
		}
	});
	
	// 表格行选中事件，让按钮文本恢复不可操作
    DataSet.deptTableDs.datasetListener(function(eventType, dataset) {
	    if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
	       	if(!addIsDisable){
	       		 //新增触发此事件可以按钮文本可以编辑
	       		enAbleTxt(false);
	       		addIsDisable = true;
	       	}else{
	       		enAbleTxt(true);
	       		$("#btnAddChildren").removeAttr("disabled");
	       	}
	    }
         
    });
    
    updateAction = function(){
    	enAbleTxt(false);
    };
    
    criteriaDs.onFieldChange(function(fldName,fldValue){
    	if(fldName === "branchCode"){
    		Cache.queryData("pub_department").done(function(data){
    	    	if(data){
    	    		DataSet.deptQueryDs.dataList(data);
    	    		DataSet.deptQueryDs.fixedFilter('[tenantId] == "'+tenantId+'" && [branchCode] == "'+fldValue+'"');
    				DataSet.deptQueryDs.filtered(true);
    	    	}
    	    });
    	}
    });
    
    // 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	// 按部门编号查询
	window.doGetDeptCodeFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'deptCode';
		else return 'deptName';
	};
    // 部门按编码及名称搜索
	window.doGetDeptFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'deptCode';
		else return 'deptName';
	};
    // 员工按编码及名称搜索
	window.doGetStaffFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'staffCode';
		else return 'staffName';
	};
	
	jslet.ui.install(null, parent.globalModule.pageDone);
});