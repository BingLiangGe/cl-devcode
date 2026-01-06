/**
 * Title: 备用金查询
 * Author: wolf.lang
 * Date: 2015-04-10
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("utils"),
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./pettycashbookquery-ds");
	
	//取得数据集
	var queryCriteriaCfgDs = DataSet.queryCriteriaCfgDs,
	pettyCashBookDs = DataSet.pettyCashBookDs;
	pettyCashBookDs.recordClass('com.chenlai.cloud.tms.pettycashbook.PettyCashBook');
	pettyCashBookDs.queryUrl('/cl-restapi/pettycashbook/find.do');
	
	
	//设置默认的查询时间
	startTime = moment().hour(0).minute(0).second(0).format("YYYY-MM-DD HH:mm:ss");
	endTime= moment().hour(23).minute(59).second(59).format("YYYY-MM-DD HH:mm:ss");
	
	//将默认时间绑定到field上
	queryCriteriaCfgDs.setFieldValue('bookTime', new Date(startTime), 0);
	queryCriteriaCfgDs.setFieldValue('bookTime',new Date(endTime), 1);
	
	/**
	 * 事件组
	 */
	var events = {
			
		query:function() {
			pettyCashBookDs.query(queryCriteriaCfgDs.getRecord());
		},
		
		cancel:function() {
			queryCriteriaCfgDs.cancel();
			queryCriteriaCfgDs.insertRecord();
			queryCriteriaCfgDs.setFieldValue('bookTime', new Date(startTime), 0);
			queryCriteriaCfgDs.setFieldValue('bookTime',new Date(endTime), 1);
		}
	};
	
	var eventMap = {
		'#btnSearch click' : events.query,
		'#btnCancel click' : events.cancel,
	};
	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};	
	
	//启用事件
	Utils.fireEvent(eventMap);
	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
	Utils.autoPageSize();
});