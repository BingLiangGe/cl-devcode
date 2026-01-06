/**
 * Title: devicemonitor
 * Author: Lance.Lin
 * Date: 2015-04-10
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./devicemonitor-ds');
		
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	// 取得各个数据集
	var dsDeviceMonitor = DataSet.dsDeviceMonitor,
		dsCriteria = DataSet.dsCriteria,
		dsBranch = DataSet.dsBranch,
	    dsTenant = DataSet.dsTenant;
	
	// 设备数据集
	dsDeviceMonitor.queryUrl('/cl-restapi/device/finddevicemonitor.do');
	dsDeviceMonitor.recordClass('com.chenlai.cloud.ttms.device.Device');
	
	//租户名称下拉框
	dsTenant.queryUrl('/cl-restapi/tenant/queryname.do');
	dsTenant.query().done(function(data){
		if(data && data.main) {
			// 保存后台返回的数据
			dsTenant.dataList(data.main);
			
			// 添加合计列
			var record = {tenantId:-1, tenantName:'合计'};
			var records = [];
			records[0] = record;
			dsTenant.batchAppendRecords(records);
		}
	});
	
	/**
	 * 事件组
	 */
	var events = {
		queryDevice : function() {

			$('body').showLoading();
		   	dsDeviceMonitor.query(dsCriteria.getRecord()).done(function(){
		   		$('body').hideLoading();
		   	});
		},
		
		criteriaCancel : function() {
			dsCriteria.cancel();
		}
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryDevice, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'query'}
	];
	BizCommonUtils.createAction('pda_device_state', actions);
	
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
});
