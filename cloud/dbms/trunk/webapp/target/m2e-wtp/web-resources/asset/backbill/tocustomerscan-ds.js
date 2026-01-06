/**
 * Title: 回单返件扫描
 * Author: 
 * Date: 2015-03-18
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Cache = require("bizcommon").bizcache;//引入缓存包
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	// 定义数据集对象
	var DataSet = {};

	// 客户资料DBAutoComplete数据集（查缓存）
	customerfldCfg = [
           { name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},           
           { name: 'customerCode ',  type: 'S', length: 12, label: '客户编码',visible : true},
           { name: 'customerName ', type: 'S', length: 12, label: '客户名称',visible : true},
           { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : false}                 
         ];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerfldCfg,{keyField  : 'customerId',codeField : 'customerName',nameField : 'customerName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_customer").done(
	function(data){
		if(data){		
    		DataSet.customerDs.dataList(data);     		
  			DataSet.customerDs.fixedFilter('like([branchCode], "' + user.branchCode + '%")');
			DataSet.customerDs.filtered(true);
    	}
	});
	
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
	
	//定义目的地数据集 
	var destinationFldCfg = [
	  {name : 'destinationCode',type : 'S',length : 25,label : '目的地编号'},
      {name : 'destinationName',type : 'S',length : 25,label : '目的地名称'}];
	DataSet.dsDestination = jslet.data.createDataset('pub_destination', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	//去缓存中查询目的地数据
	Cache.queryData("pub_destination").done(function(data){
		if(data){
			DataSet.dsDestination.dataList(data);
		}else{
		}
	}).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	//需要添加的字段的数据集
	var queryFldCfg = [
       { name: 'preOrNextBranch', type: 'S', length: 10, label: '客户名称', lookup: {dataset:"customerDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetCustomerFilterField"}},
       { name: 'backBillNo', type: 'S', length: 30, label: '回单号', required:true}
   	];
	DataSet.dsField = new jslet.data.createDataset('dsField', queryFldCfg);
	
	//增加操作列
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
	
	//扫描类型数据集
	DataSet.dsScantype = jslet.data.createEnumDataset('dsScantype','1:收件扫描, 2:发件扫描,3:到件扫描,4:返件扫描');
	
  //定义表头属性(主表格)
	var tableFldCfg = [
	     { name: 'backBillNo', type: 'S', label: '回单号', displayWidth: 10},
	     { name: 'orderNo', type: 'S', label: '订单编号', displayWidth: 10},
	     { name: 'status', type: 'S', label: '回单状态', displayWidth: 12, formula: '[branchCode.branchName]+"已 " +[scanType.name].substring(0,2)'},
	     { name: 'scanType', type: 'S', label: '扫描类型', displayWidth: 5,lookup:{dataset:'dsScantype'}},
	     { name: 'branchCode', type: 'S', label: '操作网点', displayWidth: 7,lookup: {dataset:"pub_branch"}},
	     { name: 'operator', type: 'S', label: '操作人', displayWidth: 5},
	     { name: 'operateTime', type: 'D', label: '操作时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	     { name: 'preOrNextBranch', type: 'S', label: '客户名称', displayWidth: 12, lookup: {dataset:"customerDs"}},
	     { name: 'orderTime', type: 'D', label: '订单时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	     { name: 'receiverDestination', type: 'S', label: '目的地', displayWidth: 10,lookup: {dataset:"pub_destination"}},
	     { name: 'dispatchBranch', type: 'S', label: '派件网点', displayWidth: 7,lookup: {dataset:"pub_branch"}},
	     { name: 'receiverCustomer', type: 'S', label: '收件人', displayWidth: 7},
	     { name: 'attachUrl', type: 'S', label: '附件', displayWidth: 12,visible:true},
	     { name: 'attachName', type: 'S', label: '附件', displayWidth: 12,visible:true},
	     { name: 'attachNameShow', type: 'S', label: '附件', displayWidth: 12,formula: '"<a target=\'_blank\'  style=\'color:blue!important\' data-href=\'" +[attachUrl]+ "\' onclick=\'previewImage(this)\'>" +([attachName] || "")+ "</a>"'}
	];
	// 创建表的数据集
	DataSet.dsToCustomerScan = jslet.data.createDataset('dsToCustomerScan', tableFldCfg,{keyField: 'backBillNo', codeField: 'backBillNo', nameField: 'backBillNo', autoRefreshHostDataset:true});
	
	tableCfg = { type: "DBTable", dataset: "dsToCustomerScan", onlySpecifiedCol: true, rowHeight:28,
            columns: [{cellRender: commandCellRender,width:40,label:"操作"}, { field: "backBillNo" }, { field: "orderNo" },{field:"status"},
                      { field: "scanType" }, { field: "branchCode" }, { field: "operator" }, { field: "operateTime" },
                      { field: "preOrNextBranch" }, {field: "orderTime"}, { field: "receiverDestination" }, { field: "dispatchBranch" }, 
                      { field: "receiverCustomer" },{ field: "attachNameShow" }
                      ]
    };
	
	module.exports = DataSet;
});