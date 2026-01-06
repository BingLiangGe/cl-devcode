/**
 * Title: 回单收件扫描
 * Author: wolf.lang
 * Date: 2015-03-16
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui"),
	Synchronizer = require("common").synchronizer,
	Cache = require("bizcommon").bizcache;//引入缓存包
	var BizCommonUtils = require("bizcommon").bizutils;
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 定义数据集对象
	var DataSet = {};
	
	// 网点下拉框数据集
	var branchFldCfg =[
       { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
       { name: 'branchName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsBranch = jslet.data.createDataset('pub_branch', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	
	
	//派件人数据
	fldCfg = [{ name: 'userCode',  type: 'S', length: 60, label: '员工编码', displayWidth: 10},
	          { name: 'userName',  type: 'S', length: 60, label: '员工名称', displayWidth: 10},
	          { name: 'branchCode',  type: 'S', length: 60, label: '员工网点',lookupSource: "pub_branch",displayWidth: 10,visible:false}];
	DataSet.dsUser = jslet.data.createDataset('dsUser', fldCfg,{keyField  : 'userCode',codeField : 'userName',nameField : 'userName'}); 

	
	//注册同步器
	var synchronizer = new Synchronizer(2);
	
	// 当前网点的innerCode
	var innerCode = user.innerCode;
	var userList,branchList = null;
	
	// 获取网点数据
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			branchList = data;
			DataSet.dsBranch.dataList(branchList);
		}
		//结束任务
		synchronizer.endTask();
	});
	// 获取用户
	Cache.queryData("pub_user").done(function(data){
		if(data){
			userList = data;
		}
		//结束任务
		synchronizer.endTask();
	});
	
	// 同步回调方法
	synchronizer.done(function(){
		if(innerCode){
			var datas = BizCommonUtils.filterByInnerCode(userList, branchList, innerCode);
			DataSet.dsUser.dataList(datas); 
		}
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
	          { name: 'preOrNextBranch', type: 'S', length: 10, label: '派件人', lookup: {dataset: "dsUser"}, editControl:{'type':'DBAutoComplete', "onGetFilterField":"doGetUserFilterField"}},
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
			
			var upload = document.createElement("a");
			upload.innerHTML = '附件';
			upload.href = 'javascript:void(0);';
			upload.onclick=function(){
	        	 window.setTimeout( DataSet.uploadRecord(), 1);
	        }
			
		    oDiv.style.textAlign = "center";
		    $(oDiv).addClass("tbl-cell-event");
	        oDiv.appendChild(del);
	        oDiv.appendChild(upload);
	        otd.appendChild(oDiv);
		}
	};
	
	//扫描类型数据集
	DataSet.dsScantype = jslet.data.createEnumDataset('dsScantype','1:收件扫描, 2:发件扫描,3:到件扫描,4:返件扫描');
	
   //定义表头属性(主表格)
	fldCfg = [
	     { name: 'backBillNo', type: 'S', label: '回单号', displayWidth: 10},
	     { name: 'orderNo', type: 'S', label: '订单编号', displayWidth: 10},
	     { name: 'status', type: 'S', label: '回单状态', displayWidth: 12, formula: '[branchCode.branchName]+"已 " +[scanType.name].substring(0,2)'},
	     { name: 'scanType', type: 'S', label: '扫描类型', displayWidth: 5,lookup:{dataset:'dsScantype'}},
	     { name: 'branchCode', type: 'S', label: '操作网点', displayWidth: 7,lookup: {dataset:"pub_branch"}},
	     { name: 'operator', type: 'S', label: '操作人', displayWidth: 5},
	     { name: 'operateTime', type: 'D', label: '操作时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	     { name: 'senderCustomer', type: 'S', label: '客户名称', displayWidth: 7},
	     { name: 'orderTime', type: 'D', label: '订单时间', displayFormat:'yyyy-MM-dd hh:mm:ss'},
	     { name: 'receiverDestination', type: 'S', label: '目的地', displayWidth: 10,lookup: {dataset:"pub_destination"}},
	     { name: 'dispatchBranch', type: 'S', label: '派件网点', displayWidth: 7,lookup: {dataset:"pub_branch"}},
	     { name: 'preOrNextBranch', type: 'S', label: '派件人', displayWidth: 7, lookup: {dataset: "dsUser"}},
	     { name: 'receiverCustomer', type: 'S', label: '收件人', displayWidth: 7},
	     { name: 'attachUrl', type: 'S', label: '附件', displayWidth: 12,visible:true},
	     { name: 'attachName', type: 'S', label: '附件', displayWidth: 12,visible:true},
	     { name: 'attachNameShow', type: 'S', label: '附件', displayWidth: 12,formula: '"<a target=\'_blank\'  style=\'color:blue!important\' data-href=\'" +[attachUrl]+ "\' onclick=\'previewImage(this)\'>" +([attachName] || "") + "</a>"'}
	];
	// 创建表的数据集
	DataSet.dsPickUpScan = jslet.data.createDataset('dsPickUpScan', fldCfg,{keyField: 'backBillNo', codeField: 'backBillNo', nameField: 'backBillNo', autoRefreshHostDataset:true});
	
	tableCfg = { type: "DBTable", dataset: "dsPickUpScan", onlySpecifiedCol: true, rowHeight:28,
            columns: [{cellRender: commandCellRender,width:65,label:"操作"}, { field: "backBillNo" }, { field: "orderNo" },{field:"status"},
                      { field: "scanType" }, { field: "branchCode" }, { field: "operator" }, { field: "operateTime" }, 
                      { field: "senderCustomer" }, {field: "orderTime"}, { field: "receiverDestination" }, { field: "dispatchBranch" }, 
                      { field: "preOrNextBranch" },{field: "receiverCustomer"},{ field: "attachNameShow" }]
    };
	
	module.exports = DataSet;
});