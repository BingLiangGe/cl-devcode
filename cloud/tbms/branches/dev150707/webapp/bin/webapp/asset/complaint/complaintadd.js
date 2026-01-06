
define(function(require,exports,module){
	
	var $ = require("$");
	var Clui = require("clui");
	var DataSet = require("./complaintadd-ds");
	var Utils 	= require("common").utils;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	var queryUrl = '/cl-restapi/troublepackage/querywaybill.do';
	var getSeqNumUrl = '/cl-restapi/complaint/getcomplaintseqnum.do';
	
	// 租户参数设置
	var complaintDs = DataSet.complaintDs;
	complaintDs.recordClass('com.chenlai.cloud.tms.complaint.Complaint');
	complaintDs.submitUrl("/cl-restapi/complaint/save.do");
	complaintDs.insertRecord();
	
	// 运单数据集
	var dsWayBill = DataSet.dsWayBill;
	var dsWayBillGoods = DataSet.dsWayBillGoods;
	var userDs = DataSet.userDs;
	
	initSeqNum();
	
	DataSet.synchronizer.done(function(){
		complaintDs.setFieldValue('complaintBranch', user.branchCode);
		complaintDs.setFieldValue('complainter', user.userId);
		complaintDs.setFieldValue('contactsPhone',getUserTel());
	});
	
	function getUserTel(){
		var userCode = user.userCode;
		var userList = userDs.dataList();
		for(var i=0;i<userList.length;i++){
			var obj = userList[i];
			if(obj.userCode == userCode){
				if(obj.tel){
					return obj.tel;
				}else{
					return '';
				}
			}
		}
	}
	
	
	var skip = false;
	complaintDs.onFieldChange(function(fieldName, fieldValue) {
       if(!skip && fieldName == 'waybillNo' && fieldValue != null) {
    	   doQueryData(fieldValue,1);
   	   }
	});
	
	
	// 添加事件规则,只显示被投诉网点的被投诉人
    var rule = {
    	condition: '[complaintedBranch]',
    	rules: [{field: "complainted", lookup: {fixedFilter: "[branchCode] == '${complaintedBranch}'"}}]
    };
    
    var rule1 = {
    	condition: '![complaintedBranch]',
		rules:[
			{field: "complainted",lookup: {fixedFilter: "1"}}
		]
	};
    
    complaintDs.contextRules([rule,rule1]);
    complaintDs.enableContextRule();
    
	var event = {
			
		save: function() {
			$('body').showLoading();
			complaintDs.submit().done(function(model){
				$('body').hideLoading();
				if(model.extraInfo.success){
					Clui.alert(model.extraInfo.success);
					event.cancel();
				}
			}).fail(function(){
				$('body').hideLoading();
			});
		},
		
		cancel: function() {
			complaintDs.cancel();
			complaintDs.insertRecord();
			initSeqNum();
			complaintDs.setFieldValue('complaintBranch', user.branchCode);
			complaintDs.setFieldValue('complainter', user.userId);
			complaintDs.setFieldValue('contactsPhone',getUserTel());
			dsWayBill.dataList(null);
		    dsWayBillGoods.dataList(null);
		},
	}
	
	function initSeqNum(){
		$.post(getSeqNumUrl).done(function(data, textStatus, jqXHR) {
	    	if(data.extraInfo.complaintNo != ""){
	    		complaintDs.setFieldValue('complaintNo',data.extraInfo.complaintNo);
	    	}
	    });
	}
	
	function doQueryData(wayBillNo,action) {
		
		var params = {
			wayBillNo : wayBillNo
		};
		
	    $.post(queryUrl, params, action).done(function(data, textStatus, jqXHR) {
	    	dsWayBill.dataList(data.extraEntities.waybill);
	    	if(data.extraEntities.waybill == ""){
			   dsWayBill.dataList(null);
			   dsWayBillGoods.dataList(null);
			   Clui.alert("运单号不存在！",null,"error");
			   skip = true;
	   		   try {
	   			   complaintDs.setFieldValue('waybillNo','');
	   		   } finally{
	   			   skip = false;
	   		   }
			   return false;
	    	}
	    });
	}
	
	window.filterBranch = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};	
	
	//点击事件
	var actions =  [
	    {selector: '#btnSave', evt:'click', func:event.save, actionCode: 'save'},
		{selector: '#btnCancel', evt:'click', func:event.cancel, actionCode: 'save'},
	];
	BizCommonUtils.createAction('wb_complaint_add', actions);
	
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});
