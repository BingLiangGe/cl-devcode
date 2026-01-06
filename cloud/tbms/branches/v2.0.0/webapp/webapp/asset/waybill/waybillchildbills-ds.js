define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
	    BizCache = require('common').bizcache;
	
	// 定义数据集对象
	var DataSet = {};
	
	//删除
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var dlt = document.createElement("a");
			dlt.innerHTML = '删除';
			dlt.href = 'javascript:void(0);';
			dlt.onclick=function(){
        		DataSet.showConfirmDelete();
            }
			oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            oDiv.appendChild(dlt);
            otd.appendChild(oDiv);
		}
	};
	
	// 模板列表定义
	var fldCfg = [{name : 'templateId',type : 'N',length : 30,label : '模板ID', displayWidth:10},
	              {name : 'orderType',type : 'N',length : 30,label : '模板类型', visible: false}, 
	              {name : 'templateName',type : 'S',length : 30,label : '模板名称', displayWidth:10} 
	]; 
	// 定义模板数据集
   	DataSet.dsPrintTemplate = jslet.data.createDataset('dsPrintTemplate', fldCfg, {keyField : 'templateId', codeField : 'templateId', nameField : 'templateName', autoRefreshHostDataset:true });
   	BizCache.queryData("pub_printtemplate").done(function(data){
    	DataSet.dsPrintTemplate.dataList(data);
    	DataSet.dsPrintTemplate.fixedFilter('([orderType] == "4")');
    	DataSet.dsPrintTemplate.filtered(true);
    });
	
	//目的地
	var receiverBranchFldCfg =[{ name: 'destinationName', type: 'S', length: 30},{ name: 'destinationCode', type: 'S', length: 30}];
	DataSet.dsWayBillRd = jslet.data.createDataset('fieldReceiverDestination', receiverBranchFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	BizCache.queryData("pub_destination").done(function(data){
		DataSet.dsWayBillRd.dataList(data);
    });
	
	//目的网点
	var receiverBranchFldCfg =[{ name: 'branchName', type: 'S', length: 30},{ name: 'branchCode', type: 'S', length: 30}];
	DataSet.dsWayBillRb = jslet.data.createDataset('fieldReceiverBranch', receiverBranchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	BizCache.queryData("pub_branch").done(function(data){
		DataSet.dsWayBillRb.dataList(data);
    });
	
	//查询
	childbillsFldCfg = [
	            		{ name: 'wayBillNo', type: 'S', length: 5000, label: '运单号', displayWidth: 12,editControl:'DBTextArea'},
	            		{ name: 'childBillNo', type: 'S', length: 500, label: '模板选择', displayWidth: 12,lookup: {dataset:"dsPrintTemplate"},required: true},
	            	 	{ name: 'branchCode', type: 'S', length: 50,label: '操作网点', displayWidth: 10,visible:false},
	            	 	{name : 'createTime',type : 'D',label : '发布时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',length : 19, valueStyle: 1}
	            	];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',childbillsFldCfg);
	
	//定义列的表头属性
	var childbillsFldCfg = [
		{ name: 'wayBillNo', type: 'S', length: 30, label: '运单号', displayWidth: 10},
		{ name: 'goodsName', type: 'S', length: 60, label: '货物名称', displayWidth: 10},
		{ name: 'childBillNo', type: 'S', length: 30, label: '子单号', displayWidth: 10},
		{ name: 'totalQuantity', type: 'N', length: 11,label: '总件数',displayWidth: 6},
		{ name: 'receiverDestination', type: 'S', length: 30, label: '目的地',lookup: {dataset:"fieldReceiverDestination"}, displayWidth: 6},
		{ name: 'receiverBranch', type: 'S', length: 30,label: '目的网点', lookup: {dataset:"fieldReceiverBranch"}, displayWidth: 10},
		{ name: 'receiver', type: 'S', length: 30, label: '收件人', displayWidth: 8},
		{ name: 'receiverTel', type: 'S', length: 13, label: '收件人电话', displayWidth: 10},
		{ name: 'receiverAddress', type: 'S', length: 200, label: '收件人地址', displayWidth: 15}
	]; 
	DataSet.dswaybillchildbills = jslet.data.createDataset('waybillchildbills',childbillsFldCfg, {autoRefreshHostDataset : false});
	
	// 带有特殊列表格，如编辑图标等
	childFldCfg = { type: "DBTable", dataset: "waybillchildbills", onlySpecifiedCol: true, rowHeight:28,
			columns: [{cellRender: commandCellRender,width:80,label:'操作'},{ field: "wayBillNo" }, { field: "goodsName" },{ field: "childBillNo" }, 
			          { field: "totalQuantity" },{ field: "receiverDestination" }, { field: "receiverBranch" }, 
			          { field: "receiver" }, { field: "receiverTel" }, { field: "receiverAddress" }]
	};
	module.exports = DataSet;
});