/*
 * Title: 到件监控
 * Author: hardy.cui
 * Date: 2015-08-25
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	var Cache = require("bizcommon").bizcache;
	// 定义数据集对象
	var DataSet = {};
	// 数据集字段对象
	var tabFldCfg = [];
	var Utils = require('common').utils;
	var user = Utils.getUser();
	//用户所在网点
	var branchName = user.branchName;
	//用户
	var operateBranchFldCfg =[{ name: 'userId', type: 'N', length: 30,visible:false},
	                          { name: 'userCode', type: 'S', length: 30,visible:false},
	                          { name: 'userName', type: 'S', length: 30}];
	//  扫描人数据
	DataSet.dsUser = jslet.data.createDataset('dsUser', operateBranchFldCfg, {keyField: 'userCode', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
	Cache.queryData("pub_user").done(
			function(data){
				if(data){
		    		DataSet.dsUser.dataList(data);
		    	}
			});
	//  扫描类型枚举
	DataSet.dsScanType = jslet.data.createEnumDataset('dsScanType',
	    		'01:收件扫描,02:发件扫描,03:到件扫描,04:派件扫描,05:装袋扫描,06:拆袋扫描,' + 
	    		'07:问题件扫描,08:签收扫描,09:货件留仓扫描,10:一票多件扫描,11:到件确认扫描 ,12:发件确认扫描,'+
	            '13:退件发件扫描,14:退件到件扫描,15:货单发件扫描,16:货件到件扫描');

	// 1. 到件监控统计数据集配置
	tabFldCfg = [{name: 'branchName',label: '操作网点',type: 'S',length: 10,displayWidth: 10,alignment:"center",fixedValue: branchName},
	             {name: 'receiverQuantity', label: '收件扫描数', type: 'N', length: 10, displayWidth: 10,alignment:"center",aggraded: true,
						urlExpr: '"javascript:showArriveDetail(\'RECEIVER\')"', urlTarget:'clk'},
	             {name: 'arriveQuantity', label: '到件扫描数', type: 'N', length: 10, displayWidth: 10,alignment:"center",aggraded: true,
						urlExpr: '"javascript:showArriveDetail(\'ARRIVE\')"', urlTarget:'clk'},
	             {name: 'onlyReceiverQuantity', label: '有收未到', type: 'N', length: 10, displayWidth: 10,alignment:"center",aggraded: true,
						urlExpr: '"javascript:showArriveDetail(\'ONLYRECEIVER\')"', urlTarget:'clk'},
	             {name: 'onlyArriveQuantity', label: '有到未收', type: 'N', length: 10, displayWidth: 10,alignment:"center",aggraded: true,
						urlExpr: '"javascript:showArriveDetail(\'ONLYARRIVE\')"', urlTarget:'clk'},
				 {name: 'receiverDate', label: '收件扫描时间', type: 'D', length: 15,displayWidth: 15, required: true, displayFormat: 'yyyy-MM-dd hh:mm:ss', visible: false},
				 {name: 'arriveDate', label: '到件扫描时间', type: 'D', length: 15, displayWidth: 15, required: true, displayFormat:'yyyy-MM-dd hh:mm:ss', visible: false}
				];
	DataSet.dsArriveCount = new jslet.data.createDataset('dsArriveCount', tabFldCfg, {autoRefreshHostDataset: false});
	arriveCountTableCfg = { type: "DBTable",dataset: "dsArriveCount", onlySpecifiedCol: true, rowHeight:40,readOnly: true, seqColHeader: '序号',
			columns: [
			    { field: 'branchName'},
			    { field: 'receiverQuantity'},
			    { field: 'arriveQuantity'},
			    { field: 'onlyReceiverQuantity'},
			    { field: 'onlyArriveQuantity'}]
			};
	
	// 2. 到件监控扫描详情数据集配置
	tabFldCfg = [{name: 'orderNo', label: '订单编号', type: 'S', length: 500, displayWidth: 12},
	             {name: 'siteOperator', label: '扫描员', type: 'S', length: 15, displayWidth: 12, lookupSource: 'dsUser'},
	             {name: 'scanDate', label: '扫描时间', type: 'D', length: 15, displayWidth: 15, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	             {name: 'scanType', label: '扫描类型', type: 'S', length: 15, displayWidth: 12, lookupSource: 'dsScanType'}];
	DataSet.dsArriveDetail = new jslet.data.createDataset('dsArriveDetail', tabFldCfg, {autoRefreshHostDataset: false});
	
	arriveDetailTableCfg = { type: "DBTable",dataset: "dsArriveDetail", onlySpecifiedCol: true, rowHeight:40,readOnly: true, seqColHeader: '序号',
			columns: [
					    { field: 'orderNo'},
					    { field: 'scanDate'},
					    { field: 'siteOperator'},
					    { field: 'scanType'}]
			
			};
	
	// 查询条件
	DataSet.dsCriteria = DataSet.dsArriveCount.clone('dsCriteria',['receiverDate','arriveDate']);
		
	module.exports = DataSet;
});