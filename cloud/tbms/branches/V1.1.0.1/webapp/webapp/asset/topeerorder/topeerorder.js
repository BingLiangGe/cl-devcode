/*
 * Title: 转同行运单信息JS 
 * Author: summer.wu 
 * Date: 2015-01-29
 */
define(function(require) {

	var $ = require("$"), 
		Clui = require("clui"), 
		jslet = require("jslet-ui"), 
		DataSet = require("./topeerorder-ds"), 
		Utils = require("common").utils;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
    var dsTopeerOrderDetail = DataSet.dsTopeerOrderDetail, 
		dsTopeerOrder = DataSet.dsTopeerOrder, 
		dsVehiclesSupplier = DataSet.dsVehiclesSupplier, 
		dsVehicles = DataSet.dsVehicles, 
		dsBranch = DataSet.dsBranch;

	dsBranch.recordClass("com.chenlai.cloud.tms.branch.Branch");
	dsBranch.queryUrl("/cl-restapi/branch/getpeerbranch.do");
	dsBranch.query();

	dsTopeerOrderDetail.recordClass("com.chenlai.cloud.tms.stowage.topeerorderdetail.ToPeerOrderDetail");

	dsTopeerOrder.recordClass("com.chenlai.cloud.tms.stowage.topeerorder.ToPeerOrder");
	dsTopeerOrder.submitUrl("/cl-restapi/topeerorder/savetopeerorder.do");
	dsTopeerOrder.insertRecord();
	
	//设置置灰
	function setToPeerOrderDisabled(flag){
		if(flag){
			dsTopeerOrder.readOnly(false);
			dsTopeerOrderDetail.readOnly(false);
			$("#btnSubmit").attr("disabled",false);
			$("#btnNew").attr("disabled",false);
			$("#btnDelete").attr("disabled",false);
		}else{
			dsTopeerOrder.readOnly(true);
			dsTopeerOrderDetail.readOnly(true);
			$("#btnSubmit").attr("disabled",true);
			$("#btnNew").attr("disabled",true);
			$("#btnDelete").attr("disabled",true);
		}
	}

	// 验证参数
	dsTopeerOrderDetail.onFieldChange(function(fieldName , fieldValue) {
		if(fieldName=='wayBillNo'){
		Utils.ajax({
			url : "/cl-restapi/topeerorder/findwaybillno.do?waybillno="
					+ fieldValue,
			async : false,
			successHandler : function(data) {
				if (!data) {
					Clui.alert('此运单编号已经转给同行了!',null,'warning');
				} else {
				}
			},
		});
	  }
	});

	var event = {
		appendRecord : function() {
			dsTopeerOrderDetail.appendRecord();
			dsTopeerOrderDetail.focusEditControl('wayBillNo');
		},

		submit : function() {
			if(!validationData()){
			      return;	
			};
			$('#table').showLoading();
			dsTopeerOrder.submit().done(function(data){
				$('#table').hideLoading();
				if(!data) { 
			        return;
			    }
				if(data.extraInfo.result){
					Clui.alert('保存成功!');
					setToPeerOrderDisabled(false);
				}
			}).fail(function(){ 
				$('#table').hideLoading(); 
			});
		},

		deleteRecord : function() {
			dsTopeerOrderDetail.deleteRecord();
			$("#btnNew").focus();
		},
		
		totalAdd : function(){
			dsTopeerOrder.dataList(null);
			dsTopeerOrderDetail.dataList(null);
			setToPeerOrderDisabled(true);
		}
	};

	var actions =  [
		{selector: '#btnNew', evt:'click', func:event.appendRecord, actionCode: 'topeerorder_edit'},
		{selector: '#btnTotalAdd', evt:'click', func: event.totalAdd, actionCode: 'topeerorder_query'},
		{selector: '#btnSubmit', evt:'click', func:event.submit, actionCode: 'topeerorder_edit'},
		{selector: '#btnDelete', evt:'click', func: event.deleteRecord, actionCode: 'topeerorder_edit'}
	];
	BizCommonUtils.createAction('sw_topeerorderadd', actions);
    
	/**
	 * helper
	 */
	// 供应商查询
	window.doGetFilterFieldBySupplier = function(lkds, inputValue) {
		var c = inputValue.substring(0 , 1);
		if (c >= '0' && c <= '9')
			return 'supplierId';
		else
			return 'supplierName';
	};

	// 车辆查询
	window.doGetFilterFieldByVehicleno = function(lkds, inputValue) {
		var c = inputValue.substring(0 , 1);
		if (c >= '0' && c <= '9')
			return 'vehicleId';
		else
			return 'vehicleNo';
	};
	
	//同行网点
	window.doGetFilterByBranch=function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	// 数据验证（提交保存前对数据有效性做验证）
	function validationData(){
		var topeerorderdata = dsTopeerOrder.dataList();
		
		// 1. 验证转同行数据
		if(!topeerorderdata){
			Clui.alert('转同行数据不存在，不能保存。',null,'warning');
			return false;
		}
		// 2. 拿到转同行数据集条数
		var topeerordersize = topeerorderdata.length;
		
		if(topeerordersize <= 0){
			Clui.alert('转同行数据不存在，不能保存。',null,'warning');
			return false;
		}
		// 3. 验证发车时间和预到时间
		var etd = topeerorderdata[0].etd ? topeerorderdata[0].etd.getTime() : undefined;
		var eta = topeerorderdata[0].eta ? topeerorderdata[0].eta.getTime() : undefined;
		if(etd && eta && etd >= eta){
			Clui.alert('发车时间不能早于预到时间。',null,'warning');
			return false;
		}
		return true;
	}
	
	/**
	 * [F7:118]
	 */
    var keyMap = {
    	'118': function(){
    		event.submit();
    	},
    };
    // 启用键盘按键事件
    Utils.fireKeyEvent(keyMap);
	Utils.autoPageSize(440);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});