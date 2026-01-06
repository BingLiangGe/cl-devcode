/**
 * Title: companyarea
 * Author: Summer.Wu
 * Date: 2015-04-24
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
	    jslet = require("jslet-ui"),
	    Utils = require("common").utils,
	    filesaver = require('common').filesaver,
	    Clui = require("clui"),
	    Cache = require("common").bizcache,
	    DataSet = require("./companyarea-ds");	
	
	// 定义数据集对象
	var dsCompanyArea = DataSet.dsCompanyArea;
	var dsCompanyAreaTemplate = DataSet.dsCompanyAreaTemplate;
	var tenantId = sessionStorage.getItem('tenantId');
	
	//查询条件
	var dsCriteria = dsCompanyArea.clone('dsCriteria', ['areaCode', 'areaName','areaLevel']);
	
	//取消必选框
	dsCriteria.getField('areaCode').required(false);
	dsCriteria.getField('areaName').required(false);
	dsCriteria.getField('areaLevel').required(false);
	
	dsCompanyArea.submitUrl("/cl-restapi/companyarea/save.do");
	dsCompanyArea.queryUrl("/cl-restapi/companyarea/query.do");
	
	synchronizer.done(function(){
		enAbleTxt(true);
	});
	
	//生成树
	function buildTree() {
	 treeCfg = { 
	        type: 'DBTreeView', 
			dataset: 'dsCompanyArea', 
			displayFields: '[areaName]+"("+[areaCode]+")"',
	        hasCheckBox: false, 
	        expandLevel: 0
	 	};
	};
	buildTree();
	
	//按钮和文本修改为可操作
	var addAndUpdateIsDisable = true;//新增的时候光标移到插入行上，进入表格选中事件触发enableBtnAndTxt()函数的判断参数
	var enAbleTxt = function(isDisable){
		if(!isDisable){
			dsCompanyArea.readOnly(false);
			$("#btnSubmit").removeAttr("disabled");
			$("#btnDelete").removeAttr("disabled");
		}
		if(isDisable){
			dsCompanyArea.readOnly(true);
			$("#btnSubmit").attr("disabled",true);
			$("#btnDelete").attr("disabled",true);
			$("#btnAddChildren").attr("disabled",true);
		}
	};

	//查询
	var query = function(areaCode){
		var doneEvent = dsCompanyArea.query(dsCriteria.getRecord());
		doneEvent.done(function(result){
			dsCompanyArea.dataList(Utils.sortTreeData(result.main,'areaCode','parentArea'));
			//定位到保存前的位置（结构树的位置）
			if(areaCode){
				dsCompanyArea.find('[areaCode] == "'+ areaCode +'"');
			}
		});
	};
	
	/**
	 * 事件组
	 */
	var events = {
			query: function(){
				query();
			},
			
			cancel : function(){
				dsCriteria.deleteRecord();
			},
			
			//新增同级
			addEqual : function(){
				var parentArea = dsCompanyArea.getFieldValue('parentArea');
				dsCompanyArea.insertRecord();
				enAbleTxt(false);
				addAndUpdateIsDisable = false;
				dsCompanyArea.focusEditControl('areaCode');
				dsCompanyArea.setFieldValue('parentArea',parentArea);
			},
			
			//新增下级
			addChildren : function(){
				//获取当前区域编码
				var areaCode = dsCompanyArea.getFieldValue('areaCode');
				dsCompanyArea.insertRecord();
				enAbleTxt(false);
				addAndUpdateIsDisable = false;
				dsCompanyArea.focusEditControl('areaCode');
				dsCompanyArea.setFieldValue('parentArea',areaCode);
			},
			
			del : function(){
				var deleteName = dsCompanyArea.getFieldValue("areaName");
				Clui.confirm('确定删除区域： '+deleteName+'?',function(){
					dsCompanyArea.deleteRecord();
					var doneEvent = dsCompanyArea.submit();
					doneEvent.done(function(result){
						if(!result) {
					        return;
					    }
						Clui.show("删除成功!");
						query();
					});
				});
			},
			
			submit : function (){
				var areaCode = dsCompanyArea.getFieldValue('areaCode');
				var doneEvent = dsCompanyArea.submit();
				if(doneEvent) {
					doneEvent.done(function(result){
						if(!result) {
					        return;
					    }
						Clui.show(result.errorMessage);
						//@@check 严重：不能写死产品代码 - Tony
						// 刷新缓存
						Cache.deleteDB('cl-tms-cache-' + tenantId, function(result) {
							//刷新网点缓存
							Cache.refresh(true, false, function(){
								query(areaCode);
							});
						});
					});
				}
			},
			
			dsTableExports : function(e){
				var fileName = '地址信息.csv', data = dsCompanyArea.exportCsv(true, true);
				var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
			    filesaver(blob, fileName);
			},
	};	
	
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
	        		{selector: '#btnCancle', evt:'click', func:events.cancel, actionCode: ''},
	        		{selector: '#btnSearch', evt:'click', func:events.query, actionCode: 'companyarea_query'},
	        		{selector: '#btnAddEqual', evt:'click', func:events.addEqual, actionCode: 'companyarea_edit'},
	        		{selector: '#btnAddChildren', evt:'click', func:events.addChildren, actionCode: 'companyarea_edit'},
	        		{selector: '#btnDelete', evt:'click', func: events.del, actionCode: 'companyarea_edit'},
	        		{selector: '#btnSubmit', evt:'click', func:events.submit, actionCode: 'companyarea_edit'},
	        		{selector: '#btnexport', evt:'click', func:events.dsTableExports, actionCode: 'companyarea_query'}
	];
    Utils.createAction('pub_companyarea', actions);
	
	// 表格行选中事件，让按钮文本恢复不可操作
    DataSet.dsCompanyArea.datasetListener(function(eventType, dataset) {
         if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
	       	 if(!addAndUpdateIsDisable){
	       		 //新增触发此事件可以按钮文本可以编辑
	       		enAbleTxt(false);
	       		addAndUpdateIsDisable = true;
	       	 }else{
	       		enAbleTxt(true);
	       		$("#btnAddChildren").removeAttr("disabled");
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
	childFldCfg = { type: "DBTable", dataset: "dsCompanyArea",onlySpecifiedCol: true, rowHeight:28,
		columns: [
		          {cellRender: commandCellRender,width:60,label:'操作'}, { field: "areaCode" }, { field: "areaName" },
		           { field: "areaLevel" }, { field: "parentArea" }, { field: "remark" }
		        ]
	};
	
	DataSet.dsCompanyArea.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'areaLevel'){
//			dsCompanyArea.setFieldValue('parentArea',null);//清空上级区域的内容
			//上级区域内容与区域等级联动
			var areaLevel = dsCompanyArea.getFieldValue("areaLevel");
			if(areaLevel == "10"){
				DataSet.dsCompanyAreaCache.dataList(null);
			}else if(areaLevel == "15"){
				Cache.queryData("pub_companyarea").done(function(data){
					if(data){
						DataSet.dsCompanyAreaCache.dataList(data);
						DataSet.dsCompanyAreaCache.fixedFilter('[tenantId] == "'+tenantId+'"&& [areaLevel] == "10"');
						DataSet.dsCompanyAreaCache.filtered(true);
					}
				});
			}else if(areaLevel == "20"){
				Cache.queryData("pub_companyarea").done(function(data){
					if(data){
						DataSet.dsCompanyAreaCache.dataList(data);
						DataSet.dsCompanyAreaCache.fixedFilter('[tenantId] == "'+tenantId+'"&& [areaLevel] == "15"||[areaLevel] == "10"');
						DataSet.dsCompanyAreaCache.filtered(true);
					}
				});
			}else if(areaLevel == "25"){
				Cache.queryData("pub_companyarea").done(function(data){
					if(data){
						DataSet.dsCompanyAreaCache.dataList(data);
						DataSet.dsCompanyAreaCache.fixedFilter('[tenantId] == "'+tenantId+'"&& [areaLevel] == "20"|| [areaLevel] == "15"|| [areaLevel] == "10"');
						DataSet.dsCompanyAreaCache.filtered(true);
					}
				});
			}else if(areaLevel == "30"){
				Cache.queryData("pub_companyarea").done(function(data){
					if(data){
						DataSet.dsCompanyAreaCache.dataList(data);
						DataSet.dsCompanyAreaCache.fixedFilter('[tenantId] == "'+tenantId+'"&& [areaLevel] == "25"|| [areaLevel] == "20"|| [areaLevel] == "15"|| [areaLevel] == "10"');
						DataSet.dsCompanyAreaCache.filtered(true);
					}
				});
			}else if(areaLevel == "40"){
				Cache.queryData("pub_companyarea").done(function(data){
					if(data){
						DataSet.dsCompanyAreaCache.dataList(data);
						DataSet.dsCompanyAreaCache.fixedFilter('[tenantId] == "'+tenantId+'"&& [areaLevel] == "30"|| [areaLevel] == "25"|| [areaLevel] == "20"|| [areaLevel] == "15"|| [areaLevel] == "10"');
						DataSet.dsCompanyAreaCache.filtered(true);
					}
				});
			}else if(areaLevel == "50"){
				Cache.queryData("pub_companyarea").done(function(data){
					if(data){
						DataSet.dsCompanyAreaCache.dataList(data);
						DataSet.dsCompanyAreaCache.fixedFilter('[tenantId] == "'+tenantId+'"&& [areaLevel] == "40"|| [areaLevel] == "30"|| [areaLevel] == "25"|| [areaLevel] == "20"|| [areaLevel] == "15"|| [areaLevel] == "10"');
						DataSet.dsCompanyAreaCache.filtered(true);
					}
				});
			}
		}
		
	});
	
	 // 地址信息按编码及名称搜索
	window.doGetCompanyAreaFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'areaCode';
		else return 'areaName';
	};

	jslet.ui.install(null, parent.globalModule.pageDone);
});