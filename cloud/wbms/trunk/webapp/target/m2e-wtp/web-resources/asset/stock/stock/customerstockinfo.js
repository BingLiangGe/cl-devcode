/*
 * Title: 客户库存查询
 * Author: bruce.li
 * Date: 2015-05-12
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		DataSet = require('./customerstockinfo-ds');
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
	var BizCommonUtils = require("bizcommon").bizutils;
	// 初始化控件
	DataSet.dataDs.queryUrl('/cl-wms/stock/detail/count/bygoodsname/find.do');
	
	// 构建事件
	var events = {
		//查询
		doSearch: function(){
			DataSet.dataDs.query(DataSet.criteriaDs.getRecord());
		},
		//清空
		doCancel: function(){
			DataSet.criteriaDs.cancel();
			DataSet.criteriaDs.insertRecord();
		},
		//打印 TODO.需求中没有该功能的详细介绍，所以去掉打印功能
		doPrint: function(){
			
		},
		//导出
		doExport: function(){
			var fileName = '客户库存信息.csv', data = DataSet.dataDs.exportCsv(true, true);
			//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
		    //filesaver(blob, fileName);
		    ENI.exports(data, fileName);
		}
	};
	
	/**
	 * 按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.doSearch, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.doCancel, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.doExport, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('w_customerstockinfo', actions);

	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});