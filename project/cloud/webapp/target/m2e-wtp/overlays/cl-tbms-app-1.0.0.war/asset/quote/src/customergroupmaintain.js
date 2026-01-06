/**
 * Title:客户组维护
 * Author: wolf.lang
 * Date: 2015-04-08
 */
define(function(require){
	
	// 引入所需要的第三方包
	var Clui = require("clui"), 
		jslet = require("jslet-ui"), 
		Utils = require("utils"),
		DataSet = require("./customergroupmaintain-ds");
	
	var customerDs = DataSet.customerDs,
		groupDs = DataSet.groupDs;
	
	groupDs.queryUrl("/cl-restapi/groupmanage/query.do");
	groupDs.submitUrl("/cl-restapi/groupmanage/save.do");
	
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
			if (groupDs.confirm()) {
				var doneEvent = groupDs.query(customerDs.getRecord());
				enableBtnAndTxt(true);
			  }
		},
		
		addGroup : function(){
			groupDs.insertRecord();
			enableBtnAndTxt(false);
		},
		
		submit : function(){
			var doneEvent = groupDs.submit();
			doneEvent.done(function() {
				enableBtnAndTxt(true);
				Clui.alert("更新成功！");
			});
		},
		
		deleteRecord : function(){
			var groupName = groupDs.getFieldValue("groupName");
			Clui.confirm('确定删除客户组： '+groupName+'?',function(){
				groupDs.deleteRecord();
				var doneEvent = groupDs.submit();
				doneEvent.done(function() {
					Clui.alert("删除成功！");
					enableBtnAndTxt(true);
				});
			});
		},
		
	}
	
	/**
	 * 动态给按钮加事件
	 */
	var eventMap = {
		'#btnSearch click' : events.queryGroup,
		'#btnAdd click' : events.addGroup,
		'#btnSubmit click' : events.submit,
		'#btnDelete click' : events.deleteRecord,
		
	};
	Utils.fireEvent(eventMap);
	
	//操作
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var a = document.createElement("a");
				a.innerHTML = '修改';
				a.href = 'javascript:void(0);';
				a.onclick=function(){
					enableBtnAndTxt(false);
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
		          {cellRender: commandCellRender,width: 50, label:'操作'}, { field: "groupName" }, { field: "customers" }
		        ]
	};
	
	groupDs.onFieldChange(function(fieldName, fieldValue) {
		// 多选值改变时把值赋给客户
		if(fieldName=='customerName'){
			var output = groupDs.getFieldValue("customerName");
			var customers = groupDs.getFieldValue("customers");
			var input = output;
			if(input == customers){
				return;
			}
			groupDs.setFieldValue("customers",input);
		}
		
		//客户值改变把值赋给多选
		if(fieldName=='customers'){
			var data = groupDs.getFieldValue("customers");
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
	
	jslet.ui.install(null, parent.globalModule.pageDone);
	
});