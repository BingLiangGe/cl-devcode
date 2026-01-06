define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	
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
	
	// 数据类型下拉框数据集
	DataSet.dsState = jslet.data.createEnumDataset('state','10:子单模板1,20:子单模板2,30:子单模板3');
	
	//目的地
	var receiverBranchFldCfg =[{ name: 'destinationName', type: 'S', length: 30},{ name: 'destinationCode', type: 'S', length: 30}];
	DataSet.dsWayBillRd = jslet.data.createDataset('fieldReceiverDestination', receiverBranchFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	
	//目的网点
	var receiverBranchFldCfg =[{ name: 'branchName', type: 'S', length: 30},{ name: 'branchCode', type: 'S', length: 30}];
	DataSet.dsWayBillRb = jslet.data.createDataset('fieldReceiverBranch', receiverBranchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});

	//查询
	childbillsFldCfg = [
	            		{ name: 'wayBillNo', type: 'S', length: 5000, label: '运单号', displayWidth: 12,editControl:'DBTextArea'},
	            		{ name: 'childBillNo', type: 'S', length: 500, label: '模板选择', displayWidth: 12,lookup: {dataset:"state"},required: true},
	            	 	{ name: 'branchCode', type: 'S', length: 50,label: '操作网点', displayWidth: 10,visible:false}
	            	];
	DataSet.dswaybillchildbill = jslet.data.createDataset('waybillchildbill',childbillsFldCfg)
	
	//定义列的表头属性
	var childbillsFldCfg = [
		{ name: 'wayBillNo', type: 'S', length: 30, label: '运单号', displayWidth: 10},
		{ name: 'childBillNo', type: 'S', length: 30, label: '子单号', displayWidth: 10},
		{ name: 'totalQuantity', type: 'N', length: 11,label: '总件数',displayWidth: 6},
		{ name: 'receiverDestination', type: 'S', length: 30, label: '目的地',lookup: {dataset:"fieldReceiverDestination"}, displayWidth: 6},
		{ name: 'receiverBranch', type: 'S', length: 30,label: '目的网点', lookup: {dataset:"fieldReceiverBranch"}, displayWidth: 10},
		{ name: 'receiver', type: 'S', length: 30, label: '收件人', displayWidth: 8},
		{ name: 'receiverTel', type: 'S', length: 13, label: '收件人电话', displayWidth: 10},
		{ name: 'receiverAddress', type: 'S', length: 200, label: '收件人地址', displayWidth: 15},
	]; 
	DataSet.dswaybillchildbills = jslet.data.createDataset('waybillchildbills',childbillsFldCfg, {autoRefreshHostDataset : false});
	
	// 带有特殊列表格，如编辑图标等
	childFldCfg = { type: "DBTable", dataset: "waybillchildbills", onlySpecifiedCol: true, rowHeight:28,
			columns: [{cellRender: commandCellRender,width:80,label:'操作'},{ field: "wayBillNo" },{ field: "childBillNo" }, 
			          { field: "totalQuantity" },{ field: "receiverDestination" }, { field: "receiverBranch" }, 
			          { field: "receiver" }, { field: "receiverTel" }, { field: "receiverAddress" }]
	};
	module.exports = DataSet;
});