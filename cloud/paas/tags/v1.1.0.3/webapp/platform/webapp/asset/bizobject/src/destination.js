/**
 * Title: destination
 * Author: Summer.Wu
 * Date: 2015-04-22
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
	    jslet = require("jslet-ui"),
	    Utils = require("utils"),
	    Clui = require("clui"),
	    DataSet = require("./destination-ds"),
	    Synchronizer = require("synchronizer"),
	    Filesystem = require('filesystem'),
	    Cache = require("bizcache");
	
	// 定义数据集对象
	var dsDestination = DataSet.dsDestination;
	
	//用户信息
	var userCode = sessionStorage.getItem('userCode'),
		tenantId = sessionStorage.getItem('tenantId'),
		branchCode = sessionStorage.getItem('branchCode'),
		innerCode = sessionStorage.getItem('innerCode');
	DataSet.synchronizer = new Synchronizer(4);
	
	//查询条件
	var dsCriteria = DataSet.dsCriteria;
	//取消必选框
	
	dsDestination.submitUrl("/cl-restapi/destination/save.do");
	dsDestination.queryUrl("/cl-restapi/destination/find.do");
	
	Cache.queryData("view_province").done(function(data){
    	if(data){
    		DataSet.dsProvince.dataList(data);
			DataSet.synchronizer.endTask();
    	}
    });
	
	var cityData;
	Cache.queryData("view_city").done(function(data){
    	if(data){
    		cityData = data;
    		DataSet.dsCity.dataList(data);
    		DataSet.dsCityTable.dataList(data);
			DataSet.synchronizer.endTask();
    	}
    });
	
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.dsBranch.dataList(data);
    		DataSet.dsBranch.fixedFilter('like([innerCode], "' + innerCode + '%")');
			DataSet.dsBranch.filtered(true);
			DataSet.synchronizer.endTask();
    	}
    });
	
	Cache.queryData("pub_destination").done(function(data){
    	if(data){
    		DataSet.destinationQuery.dataList(data);
    		DataSet.destinationQuery.fixedFilter('[tenantId] == "' + tenantId + '"&[branchCode] == "'+ branchCode +'"');
			DataSet.destinationQuery.filtered(true);
			DataSet.synchronizer.endTask();
    	}
    });
	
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
	
//	DataSet.synchronizer.done(function(){
//		var doneEvent = dsDestination.query(dsCriteria.getRecord());
//		doneEvent.done(function(data){
//			if(data.main){ 
//				dsDestination.dataList(Utils.sortTreeData(data.main, "areaCode", "parentArea"));
//			}
//		});
//	});
	
	//生成树
	function buildTree() {
		treeCfg = { 
	        type: 'DBTreeView', 
			dataset: 'dsDestination', 
			displayFields: '[destinationCode]==null ? ([destinationName] || ""): [destinationName] + "("+[destinationCode] +")"',
	        hasCheckBox: false, 
	        expandLevel: 0
		};
	};
	//生成树
	buildTree();
	
	//按钮和文本修改为可操作
	var addAndUpdateIsDisable = true;//新增的时候光标移到插入行上，进入表格选中事件触发enableBtnAndTxt()函数的判断参数
	var enAbleTxt = function(isDisable){
		if(!isDisable){
			dsDestination.readOnly(false);
			$("#btnSubmit").removeAttr("disabled");
			$("#btnDelete").removeAttr("disabled");
		}
		if(isDisable){
			dsDestination.readOnly(true);
			$("#btnSubmit").attr("disabled",true);
			$("#btnDelete").attr("disabled",true);
		}
	};
	
	enAbleTxt(true);
	/**
	 * 事件组
	 */
	var events = {
			query: function(){
				var doneEvent = dsDestination.query(dsCriteria.getRecord());
				doneEvent.done(function(data){
					if(data.main){ 
						dsDestination.dataList(Utils.sortTreeData(data.main, "areaCode", "parentArea"));
					
						var destinationName = DataSet.dsCriteria.getFieldValue("destinationName");
						var queryStr = '';
						if(destinationName){
							queryStr  = queryStr + '[destinationName] == "'+ destinationName+'"';
						}
						if(queryStr){
							dsDestination.find(queryStr);
						}
					}
				});
			},
			
			cancel : function(){
				dsCriteria.deleteRecord();
			},
			
			add : function(){
				dsDestination.insertChild();
				enAbleTxt(false);
				addAndUpdateIsDisable = false;
				dsDestination.getField("destinationCode").readOnly(false);
				dsDestination.focusEditControl('destinationCode');
				DataSet.dsCityTable.dataList(null);
			},
			
			update : function(){
				enAbleTxt(false);
				dsDestination.getField("destinationCode").readOnly(true);
			},
			
			cancelEdit : function(){
				enAbleTxt(true);
			},
			
			del : function(){
				var deleteName = dsDestination.getFieldValue("destinationName");
				Clui.confirm('确定删除目的地： '+deleteName+'?',function(){
					dsDestination.deleteRecord();
					var doneEvent = dsDestination.submit();
					doneEvent.done(function(result){
						Clui.show("删除成功!");
						var doneEvent = dsDestination.query(dsCriteria.getRecord());
						doneEvent.done(function(data){
							if(data.main){
								dsDestination.dataList(Utils.sortTreeData(data.main, "areaCode", "parentArea"));
							}
							enAbleTxt(true);
						});
					});
				});
			},
			
			submit : function (){
				dsDestination.autoShowError(false);
				var doneEvent = dsDestination.submit();
				doneEvent.done(function(result){
					Clui.show("保存成功!");
					var doneEvent = dsDestination.query(dsCriteria.getRecord());
					doneEvent.done(function(data){
						if(data.main){
							dsDestination.dataList(Utils.sortTreeData(data.main, "areaCode", "parentArea"));
						}
						enAbleTxt(true);
					});
				}).fail(function(result){
					if(result.errorCode == "d0001") {
						var extraInfo = result.extraInfo;
						if(extraInfo){
							var msg = "";
							if(extraInfo.code){
								msg += extraInfo.code;
							}
							if(extraInfo.name){
								msg += extraInfo.name;
							}
							if(msg){
								Clui.alert(msg);
							}
							return;
						}
					}
				});
			},
			
			dsTableExports : function(e){
				Filesystem.init();
			    Filesystem.done = function(root){
			    	var fileName = '目的地.csv', data = dsDestination.exportCsv(true, true);
			    	console.log(data);
			    	this.writeFile(fileName,data,'text/csv');
			    	var downUrl = root+'/'+fileName;
			    	Clui.exports(downUrl);
			    };
			},
	};
	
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
//		"#btnCancelEdit click": events.cancelEdit,
//		"#btnUpdate click": events.update
//	};
//	Utils.fireEvent(eventMap);
	var actions =  [
	        		{selector: '#btnCancle', evt:'click', func:events.cancel, actionCode: 'destination_query'},
	        		{selector: '#btnSearch', evt:'click', func: events.query, actionCode: 'destination_query'},
	        		{selector: '#btnAdd', evt:'click', func:events.add, actionCode: 'destination_edit'},
	        		
	        		{selector: '#btnDelete', evt:'click', func:events.del, actionCode: 'destination_edit'},
	        		{selector: '#btnSubmit', evt:'click', func: events.submit, actionCode: 'destination_edit'},
	        		{selector: '#btnexport', evt:'click', func:events.dsTableExports, actionCode: 'destination_query'},
	        		
	        		{selector: '#btnCancelEdit', evt:'click', func:events.cancelEdit, actionCode: 'destination_edit'},
	        		{selector: '#btnUpdate', evt:'click', func: events.update, actionCode: 'destination_edit'},
	        	];
    Utils.createAction('pub_destination', actions);
	
	// 表格行选中事件，让按钮文本恢复不可操作
    DataSet.dsDestination.datasetListener(function(eventType, dataset) {
         if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
	       	 if(!addAndUpdateIsDisable){
	       		 //新增触发此事件可以按钮文本可以编辑
	       		enAbleTxt(false);
	       		addAndUpdateIsDisable = true;
	       	 }else{
	       		enAbleTxt(true);
	       	 }
         }
    });
    
    updateAction = function(){
    	enAbleTxt(false);
		addAndUpdateIsDisable = false;
    };

	
	var commandCellRender = {
			createCell: function (otd, colCfg) {
	        	var oDiv = document.createElement("div");
				var wayBillDetail = document.createElement("a");
				wayBillDetail.innerHTML = '修改';
				wayBillDetail.href = 'javascript:void(0);';
				wayBillDetail.onclick=function(){
					setTimeout(function(){updateAction();}, 1);
	            };
				
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(wayBillDetail);
			}
		};
	
	// 特殊列表格
	childFldCfg = { type: "DBTable", dataset: "dsDestination",onlySpecifiedCol: true, rowHeight:28,
		columns: [
		          {cellRender: commandCellRender,width:80,label:'操作'}, { field: "destinationCode" }, { field: "destinationName" },
		          { field: "branchCode" }, { field: "province" }, { field: "city" }, { field: "remark" }
		        ]
	};
	
	//模拟省，市级联下拉
	DataSet.dsCriteria.onFieldChange(function(fldName, fldValue) {
		if(fldName == "province"){
    		DataSet.dsCity.dataList(cityData);
    		var provinceData = DataSet.dsCriteria.getFieldValue("province");
    		if(provinceData){
    			DataSet.dsCity.fixedFilter('[parentAreaCode] == "'+provinceData+'"');
    			DataSet.dsCity.filtered(true);    			
    		}
		}
	});
	DataSet.dsDestination.onFieldChange(function(fldName, fldValue) {
		if(fldName == "province"){
    		DataSet.dsCityTable.dataList(cityData);
    		var provinceData = DataSet.dsDestination.getFieldValue("province");
    		if(provinceData){
    			DataSet.dsCityTable.fixedFilter('[parentAreaCode] == "'+provinceData+'"');
    			DataSet.dsCityTable.filtered(true);    			
    		}
		}
	});
	//网点模糊查询
	window.doGetFilterByBranch = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	//公司区域模糊查询
	window.doGetFilterByCompanyArea = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'areaCode';
		else return 'areaName';
	};
	
	//目的地
	window.doGetFilterByDestination = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};
	
	// 监听
	dsDestination.datasetListener(doDatasetEvent);

	// 选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSCROLL) {// 当用户选择一条记录时
			if(this.hasChildren()){	//只有子节点才能进行修改
				$("#btnCancelEdit").attr("disabled",true);
				$("#btnUpdate").attr("disabled",true);	
			}else{
				$("#btnCancelEdit").attr("disabled",false);
				$("#btnUpdate").attr("disabled",false);
			}
		}
	}
	Utils.autoPageSize();
	jslet.ui.install(null, parent.globalModule.pageDone);

});