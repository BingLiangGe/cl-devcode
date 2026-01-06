/**
 * Title:客户组维护
 * Author: wolf.lang
 * Date: 2015-04-08
 */
define(function(require){
	
	// 引入所需要的第三方包
	var Clui = require("clui"), 
		jslet = require("jslet-ui"), 
		Utils = require("common").utils,
		DataSet = require("./customergroupmaintain-ds"),
		BizCache = require('bizcommon').bizcache;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var customerDs = DataSet.customerDs,
		groupDs = DataSet.groupDs;
	
	groupDs.queryUrl("/cl-restapi/groupmanage/query.do");
	groupDs.submitUrl("/cl-restapi/groupmanage/save.do");
	
	var addAndUpdateIsDisable = true;//新增的时候光标移到插入行上，进入表格选中事件触发enableBtnAndTxt()函数的判断参数
  //按钮和文本修改为可操作
	var enableBtnAndTxt = function(isDisable){
		if(isDisable){
			$("#btnSubmit").attr("disabled",true);
			$("#btnDelete").attr("disabled",true);
			DataSet.groupDs.readOnly(true);
		}else{
			$("#btnSubmit").removeAttr("disabled");
			$("#btnDelete").removeAttr("disabled");
			DataSet.groupDs.readOnly(false);
			
		}
	}
	enableBtnAndTxt(true);
	
	/**
	 * 事件组
	 */
	var events = {
		queryGroup : function() {
			$("body").showLoading();
			var callBack = groupDs.query(customerDs);
			if(callBack){
				callBack.done(function(){
					$("body").hideLoading();
				});
				callBack.fail(function(){
					$("body").hideLoading();
				});
			}else{
				$("body").hideLoading();
			}
			enableBtnAndTxt(true);
		},
		
		addGroup : function(){
			groupDs.insertRecord();
			groupDs.focusEditControl('groupName');
			enableBtnAndTxt(false);
			addAndUpdateIsDisable = false;//可编辑
		},
		
		submit : function(){
			var doneEvent = groupDs.submit();
			doneEvent.done(function() {
				// 刷新缓存
				BizCache.deleteDB('cl-tms-cache-' + user.tenantId, function(result) {
					BizCache.refresh(true, false);
				});
				enableBtnAndTxt(true);
				Clui.show("更新成功！");
			});
		},
		
		deleteRecord : function(){
			var groupName = groupDs.getFieldValue("groupName");
			Clui.confirm('确定删除客户组： '+groupName+'?',function(){
				groupDs.deleteRecord();
				var doneEvent = groupDs.submit();
				doneEvent.done(function() {
					Clui.show("删除成功！");
					enableBtnAndTxt(true);
				});
			});
		},
		cancel : function(){
			customerDs.dataList(null);
		}
		
	}
	
	/**
	 * 动态给按钮加事件
	 */
	var actions =  [
        	{selector: '#btnSearch', evt:'click', func:events.queryGroup, actionCode: 'customergroupmaintain_query'},
        	{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'customergroupmaintain_query'},
        	{selector: '#btnAdd', evt:'click', func:events.addGroup, actionCode: 'customergroupmaintain_edit'},
        	{selector: '#btnSubmit', evt:'click', func:events.submit, actionCode: 'customergroupmaintain_edit'},
        	{selector: '#btnDelete', evt:'click', func:events.deleteRecord, actionCode: 'customergroupmaintain_edit'}
        ];
	BizCommonUtils.createAction('customergroupmaintain_menu', actions);
	      
	//操作
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var a = document.createElement("a");
				a.innerHTML = '修改';
				a.href = 'javascript:void(0);';
				a.onclick=function(){
					enableBtnAndTxt(false);
					addAndUpdateIsDisable = false;
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(a);
			}
		};
	
	// 带有特殊列表格
	childFldCfg = { type: "DBTable", dataset: "groupDs",onlySpecifiedCol: true, rowHeight:28,
		columns: [
		          {cellRender: commandCellRender,width: 50, label:'操作'}, { field: "groupName" }, { field: "customer" }
		        ]
	};
	
	groupDs.onFieldChange(function(fieldName, fieldValue) {
		// 多选值改变时把值赋给客户
		if(fieldName=='customerName'){
			var output = groupDs.getFieldValue("customerName");
			var customers = groupDs.getFieldValue("customer");
			var input = output;
			if(input == customers){
				return;
			}
			groupDs.setFieldValue("customer",input);
		}
		
		//客户值改变把值赋给多选
		if(fieldName=='customer'){
			var data = groupDs.getFieldValue("customer");
			var customerName = groupDs.getFieldValue("customerName");
			if(data == customerName){
				return;
			}
			groupDs.setFieldValue("customerName",data);
		}
	});
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	
	// 表格行选中事件，让按钮文本恢复不可操作
    DataSet.groupDs.datasetListener(function(eventType, dataset) {
         if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
       	  if(!addAndUpdateIsDisable){
       		//新增触发此事件可以按钮文本可以编辑
       		  enableBtnAndTxt(false);
       		  addAndUpdateIsDisable = true;
       	  }else{
   			  enableBtnAndTxt(true);
       	  }
	       	var data = groupDs.getFieldValue("customer");
			var customerName = groupDs.getFieldValue("customerName");
			if(data == customerName){
				return;
			}
			groupDs.setFieldValue("customerName",data);
         }
    });
	
	Utils.autoPageSize(200);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});