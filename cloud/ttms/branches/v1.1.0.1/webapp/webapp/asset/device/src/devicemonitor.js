/**
 * Title: devicemonitor
 * Author: Lance.Lin
 * Date: 2015-04-10
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('utils'),
		Clui = require('clui'),
		DataSet = require('./devicemonitor-ds'),
		Cache = require("bizcache");//引入缓存包
	
	// 取得各个数据集
	var dsDeviceMonitor = DataSet.dsDeviceMonitor,
		dsCriteria = DataSet.dsCriteria,
		dsBranch = DataSet.dsBranch;
	
		// 设备数据集
	 	dsDeviceMonitor.queryUrl('/cl-restapi/device/finddevicemonitor.do');
		dsDeviceMonitor.recordClass('com.chenlai.cloud.ttms.device.Device');
		
		//所属网点
		Cache.queryData('pub_branch').done(function(data){
			if(data){
				DataSet.dsBranch.dataList(data);
			}
		});
		
	/**
	 * 事件组
	 */
	var events = {
		queryDevice : function() {
		   	dsDeviceMonitor.query(dsCriteria.getRecord());
		},
		
		criteriaCancel : function() {
			dsCriteria.cancel();
		}
	};
	
	//点击事件
	var eventMap = {
		'#btnSearch click' : events.queryDevice,
		'#btnCancel click' : events.criteriaCancel,
	}
	//启用事件
	Utils.fireEvent(eventMap);

	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
	
	// 所属网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if ((c >= '0' && c <= '9')) return 'branchCode';
		else return 'branchName';
	};
	//初始化查询
	dsDeviceMonitor.query()
});
