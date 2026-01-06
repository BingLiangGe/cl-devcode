/**
 * Title: 财务数据输入
 * Author: Lance.Lin
 * Date: 2015-06-18
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		Cache = require("bizcommon").bizcache,//引入缓存包
		DataSet = require('./feelist-ds');
	var Utils = require("common").utils;
	var menuId = Utils.request('menuId');
	
	var BizCommonUtils = require("bizcommon").bizutils;
	
	// 取得各个数据集
	var dsFeeList = DataSet.dsFeeList;
	var dsFee = DataSet.dsFee;
	
	// 初始化控件
	var submitUrl = '/cl-wms/finacial/save.do';
	var selectUrl = '/cl-wms/dynamicentity/query.do';
	dsFeeList.submitUrl(submitUrl);
	
	//动态查询费用表头
	dsFee.queryUrl('/cl-wms/finacial/queryfee.do');
	dsFee.query().done(function(data){
		for(var i = 0;i<data.main.length;i++){
	        var fldObj = jslet.data.createNumberField("feeId"+data.main[i].feeId);
		        fldObj.label(data.main[i].feeName);
		        fldObj.displayWidth(8);
		        fldObj.length(10);
		        fldObj.scale(2);
				dsFeeList.addField(fldObj)
	    }
		var fldObj = jslet.data.createDateField('operatorTime','yyyy-MM-dd hh:mm:ss');
        fldObj.label('费用产生时间'); 
        fldObj.displayWidth(12);
        fldObj.required(true);
        fldObj.displayFormat('yyyy-MM-dd hh:mm:ss');
        fldObj.length(19);
		dsFeeList.addField(fldObj)
		
		var fldObj = jslet.data.createStringField('remark');
        fldObj.label('备注');
        fldObj.displayWidth(10);
		dsFeeList.addField(fldObj)
		
		jslet('#fee_fix').renderAll();//刷新表格
		jslet('#fee_edit_fix').renderAll();//刷新表格
	});
	
	//货主名称缓存数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.customerDs.dataList(data);
		}
	});
	
	//查询条件
	var dsCriteria = dsFee.clone('dsCriteria', ['customerId']);
	
	//查询条件赋值
	var customerId = null;
	dsCriteria.onFieldChange(function(fieldName, fieldValue){
		customerId = dsCriteria.getFieldValue('customerId');
	 });
	
	// 构建事件
	var events = {
		//查询
		doSearch : function() {
			var queryUrl = '/cl-wms/finacial/queryfeelist.do?customerId='+customerId;
	   		dsFeeList.queryUrl(queryUrl);
			dsFeeList.query();
		},
		
		//新增
		doAdd : function() {
			dsFeeList.insertRecord();
			dsFeeList.readOnly(false);
			dsFeeList.setFieldValue('operatorTime', new Date()); //增加当前默认时间
		},
		
		//编辑
		doEdit : function() {
			dsFeeList.readOnly(false);
		},
		
		//保存
		doSave : function() {
			dsFeeList.submit().done(function(data){
				if(data){
					Clui.alert("保存成功！");
				}
			});
		},
		
		//删除
		doDislodge : function() {
			Clui.confirm("是否确认删除？",function(){
				dsFeeList.deleteRecord();
			});
		},
		
		//取消
		doCancle : function() {
			dsFeeList.cancel();
			if(dsFeeList.dataList()){
				var queryUrl = '/cl-wms/finacial/queryfeelist.do?customerId='+customerId;
				dsFeeList.queryUrl(queryUrl);
				dsFeeList.query();
			}
		}
	};
	
	/**
	 * 按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.doSearch, actionCode: 'query'},
		{selector: '#btnNew', evt:'click', func:events.doAdd, actionCode: 'edit'},
		{selector: '#btnEdit', evt:'click', func:events.doEdit, actionCode: 'edit'},
		{selector: '#btnSubmit', evt:'click', func:events.doSave, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.doDislodge, actionCode: 'edit'},
		{selector: '#btnCancle', evt:'click', func:events.doCancle, actionCode: 'query'}
	];
	BizCommonUtils.createAction('w_fin_feelist', actions);
	
	// 添加监听事件（用于不可编辑）
	dsFeeList.datasetListener(function(eventType, dataset) {
 		if(eventType==jslet.data.DatasetEvent.AFTERSCROLL && dsFeeList.status() != 1) {
 			dsFeeList.readOnly(true);
 		}
 	});
	
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
	
	// 货主名称按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerCode && 
					data[i].customerCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'customerCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerName && 
					data[i].customerName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'customerName';
		}
	};
});
