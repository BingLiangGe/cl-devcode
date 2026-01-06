/**
 * Title: tenant Author: Elvis.cai Date: 2015-08-28
 */
define(function(require){
	
	var jslet = require('jslet-ui');// 引入jslet包
		Cache = require("bizcommon").bizcache,//引入缓存包
		Clui = require('clui'),// 引入公共包
		moment = require('moment'),
		DataSet = require('./sendmonitor-ds'),// 引入事后配载dataset
		Utils = require('common').utils;//引入公共资源包
		
		var branchCode = Utils.getUser().branchCode;
		
		var BizCommonUtils = require('bizcommon').bizutils;
		var menuId = Utils.request('menuId');
		var ENI = require('common').ENI;
		
		var dsStowageCriteria = DataSet.dsStowageCriteria,
			dsMainList =DataSet.dsMainList,
			dsStowageDetail = DataSet.dsStowageDetail,
			billScanDs = DataSet.billScanDs;
		function defaultTime(){
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			//设置为当前时间的前一个月；
			var etm = new Date();
			etm.setHours(0);
			etm.setMinutes(0);
			etm.setSeconds(0);
			etm.setDate(etm.getDate()-7);
			
			dsStowageCriteria.setFieldValue('etd', etm, 0);
			dsStowageCriteria.setFieldValue('etd', eta, 1);
			dsStowageCriteria.setFieldValue("depatureBranch",branchCode);
		}
		defaultTime();
		// 定义
		dsMainList.queryUrl('/cl-restapi/sendMonitor/query.do');
		var events = {
				searchData:function(){
					if(dsStowageCriteria.confirm()) {
						dsMainList.query(dsStowageCriteria.getRecord()).done(function(){
						});
						
					}
				},
				cancleData:function(){
					dsStowageCriteria.dataList(null);
					defaultTime();
				},
				exportData:function(){
					var time= moment().format("YYYYMMDDHHmmss"); 
					var fileName = time + '发货监控.xlsx', data = dsMainList.exportCsv(true, true);
					ENI.exports(data, fileName);
				},
				sendStExportsData:function(){
					var time= moment().format("YYYYMMDDHHmmss"); 
				    var fileName = time + '发货监控.xlsx', data = DataSet.dsStowageDetail.exportCsv(true, true);
				    ENI.exports(data, fileName);
				},
				sendTrExportsData:function(){
					var time= moment().format("YYYYMMDDHHmmss"); 
				    var fileName = time + '发货监控.xlsx', data = DataSet.billScanDs.exportCsv(true, true);
				    ENI.exports(data, fileName);
				}
		};
		
		var actions =  [
		            	{selector: '#btnSearch', evt:'click', func:events.searchData, actionCode: 'query'},
		            	{selector: '#btnCancle', evt:'click', func:events.cancleData, actionCode: 'query'},
		            	{selector: '#btnExport', evt:'click', func:events.exportData, actionCode: 'query'},
		            	{selector: '#btnSendStExports', evt:'click', func:events.sendStExportsData, actionCode: 'query'},
		            	{selector: '#btnSendTrExports', evt:'click', func:events.sendTrExportsData, actionCode: 'query'}
		            ];
		
		BizCommonUtils.createAction('pub_monitor', actions);
		
		DataSet.showDetailPage = function(data) {
			DataSet.dsStowageDetail.queryUrl("/cl-restapi/sendMonitor/queryStowageDetail.do");
			var params = data.split("_");
			DataSet.dsStowageDetail.query({"stowageNo":params[0],"depatureBranch":params[1]}).done(function(){
				dialog.show();
			});
		};
		
		DataSet.showStowageNotTransitPage = function(data) {
			DataSet.dsStowageDetail.queryUrl("/cl-restapi/sendMonitor/queryStowageNotTransitDetail.do");
			var params = data.split("_");
			DataSet.dsStowageDetail.query({"stowageNo":params[0],"depatureBranch":params[1],"truckNo":params[2]}).done(function(){
				dialog.show();
			});
		};
		
		
		DataSet.showTransitPage = function(data) {
			DataSet.billScanDs.queryUrl("/cl-restapi/sendMonitor/queryTransitDetail.do");
			var params = data.split("_");
			DataSet.billScanDs.query({"depatureBranch":params[0],"truckNo":params[1]}).done(function(){
				transitdialog.show();
			});
		};
		DataSet.showTransitNotStowagePage = function(data) {
			DataSet.billScanDs.queryUrl("/cl-restapi/sendMonitor/queryTransitNotStowageDetail.do");
			var params = data.split("_");
			DataSet.billScanDs.query({"stowageNo":params[0],"depatureBranch":params[1],"truckNo":params[2]}).done(function(){
				transitdialog.show();
			});
		};
		
		//配置弹出窗
		var dialog = Clui.createDialog({
			title : '详细信息',
			contentId : 'stowageDetail',
			width : "90%",
			height : 400,
			buttons:[]
		});
		var transitdialog = Clui.createDialog({
			title : '详细信息',
			contentId : 'transitDetail',
			width : "60%",
			height : 400,
			buttons:[]
		});
		// 网点按编码及名称搜索
		window.doGetBranchFilterField = function(lkds, inputValue) {
			var c = inputValue.substring(0, 1);
			if (c >= '0' && c <= '9') return 'branchCode';
			else return 'branchName';
		};
		
		Utils.autoPageSize(140);
		
		jslet.ui.install(null,function(){
			parent.globalModule.pageDone(menuId);
		});

});