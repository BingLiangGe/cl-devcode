/*
 * Title: 发件监控
 * Author: hardy.cui
 * Date: 2015-08-28
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
		Cache = require("common").bizcache;
	// 定义数据集对象
	var DataSet = {};
	// 数据集字段对象
	var tabFldCfg = [];
	// 操作网点
	var branchName = sessionStorage.getItem('branchName');
	//内部网点编码
	var innerCode = sessionStorage.getItem("innerCode");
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

	// 网点DBAutoComplete数据集
	var fldCfg = [
	          { name: 'branchCode', type: 'S', displayWidth: 10,length: 30},
	          { name: 'branchName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
		}
	});
	//中心网点数据集
	var fldCfg = [
	          { name: 'branchType', type: 'N', displayWidth: 10,length: 30,visible:false},
	          { name: 'branchCode', type: 'S', displayWidth: 10,length: 30},
	          { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
	          { name: 'isSettlementCenter', type: 'N', displayWidth: 10, length: 30,visible:false},
	          { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false}];
	
	DataSet.dsCenterBranch = jslet.data.createDataset('dsCenterBranch', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	//到件网点数据集
	var fldCfg = [
		          { name: 'branchType', type: 'N', displayWidth: 10,length: 30,visible:false},
		          { name: 'branchCode', type: 'S', displayWidth: 10,length: 30},
		          { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
		          { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false}];
		
	DataSet.dsArriveBranch = jslet.data.createDataset('dsArriveBranch', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	
	// 1. 到件监控统计数据集配置
	tabFldCfg = [{name: 'branchName',label: '操作网点',type: 'S',length: 10,displayWidth: 10,alignment:"center",fixedValue: branchName},
	             {name: 'senderQuantity', label: '中心发件数量', type: 'N', length: 10, displayWidth: 10,alignment:"center",aggraded: true,
						urlExpr: '"javascript:showSenderDetail(\'SENDER\')"', urlTarget:'clk'},
	             {name: 'arriveQuantity', label: '网点到件数量', type: 'N', length: 10, displayWidth: 10,alignment:"center",aggrader: true,
						urlExpr: '"javascript:showSenderDetail(\'ARRIVE\')"', urlTarget:'clk'},
	             {name: 'onlySenderQuantity', label: '有发未到', type: 'N', length: 10, displayWidth: 10,alignment:"center",aggraded: true,
						urlExpr: '"javascript:showSenderDetail(\'ONLYSENDER\')"', urlTarget:'clk'},
	             {name: 'onlyArriveQuantity', label: '有到未发', type: 'N', length: 10, displayWidth: 10,alignment:"center",aggraded: true,
						urlExpr: '"javascript:showSenderDetail(\'ONLYARRIVE\')"', urlTarget:'clk'},
				 {name: 'centerBranch', label: '中心发件', type: 'S', length: 11,displayWidth: 10, required: true,
					 lookupSource: 'dsCenterBranch',editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
				 {name: 'arriveBranch', label: '到件网点', type: 'S', length: 11, displayWidth: 10, required: true,
					 lookupSource: 'dsArriveBranch',editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
				 {name: 'senderDate', label: '中心发件时间', type: 'D', length: 15,displayWidth: 15, required: true, displayFormat: 'yyyy-MM-dd hh:mm:ss', visible: false},
				 {name: 'arriveDate', label: '网点到件时间', type: 'D', length: 15, displayWidth: 15, required: true, displayFormat:'yyyy-MM-dd hh:mm:ss', visible: false}
				];
	DataSet.dsSenderCount = new jslet.data.createDataset('dsSenderCount', tabFldCfg, {autoRefreshHostDataset: false});
	senderCountTableCfg = { type: "DBTable",dataset: "dsSenderCount", onlySpecifiedCol: true, rowHeight:40,readOnly: true, seqColHeader: '序号',
			columns: [
			    { field: 'branchName'},
			    { field: 'senderQuantity'},
			    { field: 'arriveQuantity'},
			    { field: 'onlySenderQuantity'},
			    { field: 'onlyArriveQuantity'}]
			
			};
	
	// 2. 到件监控扫描详情数据集配置
	tabFldCfg = [{name: 'orderNo', label: '订单编号', type: 'S', length: 500, displayWidth: 12},
	             {name: 'siteOperator', label: '扫描员', type: 'S', length: 15, displayWidth: 12, lookupSource: 'dsUser'},
	             {name: 'scanDate', label: '扫描时间', type: 'D', length: 15, displayWidth: 15, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	             {name: 'scanType', label: '扫描类型', type: 'S', length: 15, displayWidth: 12, lookupSource: 'dsScanType'},
	             {name: 'preOrNextStation', label: '下一站', type: 'S', length: 15, displayWidth: 12, lookupSource: 'dsBranch'}];
	DataSet.dsSenderDetail = new jslet.data.createDataset('dsSenderDetail', tabFldCfg, {autoRefreshHostDataset: false});
	
	dispatchDetailTableCfg = { type: "DBTable",dataset: "dsSenderDetail", onlySpecifiedCol: true, rowHeight:40,readOnly: true, seqColHeader: '序号',
			columns: [
					    { field: 'orderNo'},
					    { field: 'scanDate'},
					    { field: 'siteOperator'},
					    { field: 'scanType'},
					    { field: 'preOrNextStation'}]
			
			};
	
	// 查询条件
	DataSet.dsCriteria = DataSet.dsSenderCount.clone('dsCriteria',['centerBranch','senderDate','arriveBranch','arriveDate']);
		
	module.exports = DataSet;
});