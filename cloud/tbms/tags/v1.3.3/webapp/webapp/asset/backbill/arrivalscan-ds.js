/**
 * Title: 回单到件扫描
 * Author: wolf.lang
 * Date: 2015-03-18
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache = require("common").bizcache;//引入缓存包
	
	// 定义数据集对象
	var DataSet = {};
	
	// 网点下拉框数据集
	var branchFldCfg =[
       { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
       { name: 'branchName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsBranch = jslet.data.createDataset('pub_branch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	//去缓存中查询网点数据
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
		}else{
		}
	}).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	// 网点下拉框数据集（不包括当前网点）
	var branchFldCfg1 =[
       { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
       { name: 'branchName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsBranch1 = jslet.data.createDataset('branchDs', branchFldCfg1, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	//去缓存中查询网点数据
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.dsBranch1.dataList(data);
			DataSet.dsBranch1.fixedFilter('([branchCode] != "'+sessionStorage.getItem("branchCode")+'")');
			DataSet.dsBranch1.filtered(true);
		}else{
		}
	}).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//定义目的地数据集 
	fldCfg = [
	  {name : 'destinationCode',type : 'S',length : 25,label : '目的地编号'},
      {name : 'destinationName',type : 'S',length : 25,label : '目的地名称'}];
	DataSet.dsDestination = jslet.data.createDataset('pub_destination', fldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	//去缓存中查询目的地数据
	Cache.queryData("pub_destination").done(function(data){
		if(data){
			DataSet.dsDestination.dataList(data);
		}else{
		}
	}).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//需要添加的字段的数据集
	fldCfg = [
	   { name: 'preOrNextBranch', type: 'S', label: '上一站', displayWidth: 7,lookup: {dataset:"branchDs"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}, required:true},
	   { name: 'backBillNo', type: 'S', length: 30, label: '回单号', required:true}
	];
	DataSet.dsField = new jslet.data.createDataset('dsField', fldCfg);
	
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var del = document.createElement("a");
			del.innerHTML = '删除';
			del.href = 'javascript:void(0);';
			del.onclick=function(){
	        	 window.setTimeout( DataSet.deleteRecord(), 1);
	        }
		    oDiv.style.textAlign = "center";
		    $(oDiv).addClass("tbl-cell-event");
	        oDiv.appendChild(del);
	        otd.appendChild(oDiv);
		}
	};
	
//	//回单状态数据集
//	DataSet.dsBackbillstate = jslet.data.createEnumDataset('dsBackbillstate','0:无需回单, 1:未回单,2:回单中,3:已回单');
	//扫描类型数据集
	DataSet.dsScantype = jslet.data.createEnumDataset('dsScantype','1:收件扫描, 2:发件扫描,3:到件扫描,4:返件扫描');
	
  //定义表头属性(主表格)
	fldCfg = [
	     { name: 'backBillNo', type: 'S', label: '回单号', displayWidth: 10},
	     { name: 'waybillNo', type: 'S', label: '运单号', displayWidth: 10},
	     { name: 'status', type: 'S', label: '回单状态', displayWidth: 12, formula: '[branchCode.branchName]+"已 " +[scanType.name].substring(0,2)'},
	     { name: 'preOrNextBranch', type: 'S', label: '上一站', displayWidth: 7,lookup: {dataset:"pub_branch"}},
	     { name: 'scanType', type: 'S', label: '扫描类型', displayWidth: 5,lookup:{dataset:'dsScantype'}},
	     { name: 'branchCode', type: 'S', label: '操作网点', displayWidth: 7,lookup: {dataset:"pub_branch"}},
	     { name: 'operator', type: 'S', label: '操作人', displayWidth: 5},
	     { name: 'operateTime', type: 'D', label: '操作时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	     { name: 'senderBranch', type: 'S', label: '寄件网点', displayWidth: 7,lookup: {dataset:"pub_branch"}},
	     { name: 'senderCustomer', type: 'S', label: '寄件客户', displayWidth: 7},
	     { name: 'senderTime', type: 'D', label: '寄件时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	     { name: 'receiverDestination', type: 'S', label: '目的地', displayWidth: 10,lookup: {dataset:"pub_destination"}},
	     { name: 'receiverBranch', type: 'S', label: '目的网点', displayWidth: 7,lookup: {dataset:"pub_branch"}},
	     { name: 'receiver', type: 'S', label: '收件客户', displayWidth: 7},
	     { name: 'attachUrl', type: 'S', label: '附件', displayWidth: 12,visible:true},
	     { name: 'attachName', type: 'S', label: '附件', displayWidth: 12,visible:true},
	     { name: 'attachNameShow', type: 'S', label: '附件', displayWidth: 12,formula: '"<a target=\'_blank\'  style=\'color:blue!important\' data-href=\'" +[attachUrl]+ "\' onclick=\'previewImage(this)\' >" +([attachName] || "")+ "</a>"'}
	];
	// 创建表的数据集
	DataSet.dsArrivalScan = jslet.data.createDataset('dsArrivalScan', fldCfg,{keyField: 'backBillNo', codeField: 'backBillNo', nameField: 'backBillNo', autoRefreshHostDataset:true});
	
	tableCfg = { type: "DBTable", dataset: "dsArrivalScan", onlySpecifiedCol: true, rowHeight:28,
            columns: [{cellRender: commandCellRender,width:40,label:"操作"}, { field: "backBillNo" }, { field: "waybillNo" },{field:"status"},{field:"preOrNextBranch"},
                      { field: "scanType" }, { field: "branchCode" }, { field: "operator" }, { field: "operateTime" }, { field: "senderBranch" }, 
                      { field: "senderCustomer" }, {field: "senderTime"}, { field: "receiverDestination" }, { field: "receiverBranch" }, 
                      { field: "receiver" },{ field: "attachNameShow" }]
    };
	
	module.exports = DataSet;
});