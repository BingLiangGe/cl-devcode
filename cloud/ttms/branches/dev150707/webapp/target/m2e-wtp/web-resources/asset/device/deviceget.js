/**
 * Title: deviceget
 * Author: Lance.Lin
 * Date: 2015-04-09
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./deviceget-ds');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	// 取得各个数据集
	var dsDeviceget = DataSet.dsDeviceget,
		dsCriteria = DataSet.dsCriteria,
		dsStaff = DataSet.dsStaff,
		dsBranch = DataSet.dsBranch;

	//得到当前租户ID
	var tenantId = user.tenantId;
	
		// 设备数据集
	 	dsDeviceget.queryUrl('/cl-restapi/device/query.do');
		dsDeviceget.submitUrl('/cl-restapi/device/save.do');
		dsDeviceget.recordClass('com.chenlai.cloud.ttms.device.Device');
		
		//使取消按键不可用
		$("#btnDelete").attr("disabled","true");
		
		dsCriteria.onFieldChange(function(fldName, value){
			//查询条件的时间控件隐藏与显示
			if(fldName == 'status'){
				if(value==0||value==3||value==4){
					dsCriteria.getField('purchesDate').visible(true);
					dsCriteria.getField('getDate').visible(false);
				}else{
					dsCriteria.getField('getDate').visible(true);
					dsCriteria.getField('purchesDate').visible(false);
				}
					if(jslet('#criteriaPanel')){
						jslet('#criteriaPanel').renderAll();
					}
			 }
			 //查询条件前后时间的比较
			 if(fldName == "purchesDate" && dsCriteria.getFieldValue('purchesDate',0) != null && dsCriteria.getFieldValue('purchesDate',1) != null) {	    	   
		    	   var ptd = dsCriteria.getFieldValue('purchesDate',0).getTime();
		    	   var pta = dsCriteria.getFieldValue('purchesDate',1).getTime();
		    	   if(pta < ptd){
						Clui.show('开始时间不能大于结束时间！');
						return false;
					}
		   	   };
			 if(fldName == "getDate" && dsCriteria.getFieldValue('getDate',0) != null && dsCriteria.getFieldValue('getDate',1) != null) {	    	   
		    	   var gtd = dsCriteria.getFieldValue('getDate',0).getTime();
		    	   var gta = dsCriteria.getFieldValue('getDate',1).getTime();
		    	   if(gta < gtd){
						Clui.show('开始时间不能大于结束时间！');
						return false;
					}
		   	  }
		});
		
		dsDeviceget.onFieldChange(function(fldName, value){
			//根据设备状态做隐藏与显示
			if(fldName == 'status'){
				if(value==0){
					dsDeviceget.getField('purchesDate').visible(true);
					dsDeviceget.getField('getDate').visible(false);
					dsDeviceget.getField('returnDate').visible(false);
				}else if(value==3||value==4){
					dsDeviceget.getField('purchesDate').visible(false);
					dsDeviceget.getField('getDate').visible(true);
					dsDeviceget.getField('returnDate').visible(false);
				}else{
					dsDeviceget.getField('getDate').visible(true);
					dsDeviceget.getField('returnDate').visible(true);
					dsDeviceget.getField('purchesDate').visible(false);
				}
					if(jslet('#editPanel')){
						jslet('#editPanel').renderAll();
					}
			}
		});
		
		// 根据租户编号查询数据
		function doQueryData(tenantCode) {
			// 参数键值对
			var params = {
				tenantCode : tenantCode
			};
			dsTenantId.queryUrl(queryUrl);
			dsTenantId.query(params);
		}
		
	/**
	 * 事件组
	 */
	var events = {
		queryDevice : function() {
			//设置默认值
			dsCriteria.setFieldValue('tenantId',tenantId);
			if(dsCriteria.getFieldValue('purchesDate',0) != null && dsCriteria.getFieldValue('purchesDate',1) != null) {	    	   
		    	   var ptd = dsCriteria.getFieldValue('purchesDate',0).getTime();
		    	   var pta = dsCriteria.getFieldValue('purchesDate',1).getTime();
		    	   if(pta < ptd){
						Clui.show('开始时间不能大于结束时间！');
						return false;
					}
		   	   };
			if(dsCriteria.getFieldValue('getDate',0) != null && dsCriteria.getFieldValue('getDate',1) != null) {	    	   
		    	   var gtd = dsCriteria.getFieldValue('getDate',0).getTime();
		    	   var gta = dsCriteria.getFieldValue('getDate',1).getTime();
		    	   if(gta < gtd){
						Clui.show('开始时间不能大于结束时间！');
						return false;
					}
		   	   }
			
			
			$('body').showLoading();
		   	dsDeviceget.query(dsCriteria.getRecord()).done(function(){
		   		$('body').hideLoading();
		   	});
		},
		
		criteriaCancel : function() {
			dsCriteria.cancel();
		},
		
		saveDevice : function(){
			dsDeviceget.setFieldValue('tenantId',tenantId);
			$('body').showLoading();
			var doneEvent = dsDeviceget.submit();
			if (doneEvent) {
				doneEvent.done(function(result) {
					$('body').hideLoading();
					if(!result) { 
						return;
					}
					if (result.extraInfo) {
						if (result.extraInfo.result == 'success') {
							Clui.alert("提交成功！");
							//使取消按键不可用
							$("#btnDelete").attr("disabled","true");
						}else{
							Clui.alert("提交失败！");
						}
					} else {
						console.log(result.errorMessage);
						Clui.alert(result.errorMessage);
					}
				})
			}
		},
		
		newDevice : function() {
			//设置默认值
			dsDeviceget.appendRecord();
			dsDeviceget.setFieldValue('tenantId',tenantId);
			//新增时取消按键可用
			$("#btnDelete").removeAttr("disabled");
		},
		deleteDevice : function() {
			dsDeviceget.cancel();
			//使取消按键不可用
			$("#btnDelete").attr("disabled","true");
		}
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryDevice, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
		{selector: '#btnSubmit', evt:'click', func:events.saveDevice, actionCode: 'edit'},
		{selector: '#btnNew', evt:'click', func:events.newDevice, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.deleteDevice, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('pda_device_get', actions);
	        	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
	// 所属网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if ((c >= '0' && c <= '9')) return 'branchCode';
		else return 'branchName';
	};
	
	// 领用人按编码及名称搜索
	window.doGetStaffFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if ((c >= '0' && c <= '9') || (c >= 'a'&& c <= 'z') || (c >= 'A' && c <='Z')) return 'staffCode';
		else return 'staffName';
	};
	
	// 同步区，等待基础资料加载完才执行
	DataSet.synchronizer.done(function(){
	});
	
});
