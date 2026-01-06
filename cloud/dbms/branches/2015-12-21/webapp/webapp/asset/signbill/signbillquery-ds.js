/*
 * Title: 签收件
 * Author: infi.wang
 * Date: 2015-08-14
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui');
	// 定义数据集对象
	var DataSet = {};
	// 数据集字段对象
	var tabFldCfg = [];
	
	var Utils = require("common").utils;
	// 1. 签收说明数据集配置
	tabFldCfg = [{ name: 'explanationId', type: 'N', length: 11, displayWidth:10, visible:false},
	             { name: 'tenantId', label: '租户ID', type: 'N', length: 10, displayWidth: 10, visible: false},
	             { name: 'explanation', type: 'S', length: 100, displayWidth:15 }];
	DataSet.dsSignExplanation = jslet.data.createDataset('dsSignExplanation', tabFldCfg, {keyField: 'explanationId', codeField: 'explanation', nameField: 'explanation', 
		autoRefreshHostDataset:true});
	
	// 2. 网点数据集
	tabFldCfg =[{ name: 'branchCode', type: 'S', length: 11, displayWidth:10},
	            { name: 'tenantId', label: '租户ID', type: 'N', length: 10, displayWidth: 10, visible: false},
                { name: 'branchName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', tabFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});


	// 3. 委托客户与收货客户下拉框
	tabFldCfg =[{ name: 'tenantId', label: '租户ID', type: 'N', length: 11, displayWidth:10, visible:false},
	            { name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
                { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
                { name: 'branchCode', type: 'S', length: 10, label: '所属仓库',visible : false},
                { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', tabFldCfg, {keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	
	// 1. 签收人关键字数据集配置
	tabFldCfg = [{ name: 'userId', type: '用户id', length: 11, displayWidth:10, visible:false},
	             { name: 'userCode',  type: 'S', length: 60, label: '用户编码', displayWidth: 10},
	             { name: 'userName', label: '用户名称', type: 'N', length: 10, displayWidth: 10}];
	DataSet.dsUser = jslet.data.createDataset('dsUser', tabFldCfg, {keyField: 'userCode', codeField: 'userName', nameField: 'userName', 
		autoRefreshHostDataset:true});
	
	// 4. 签收件数据集配置
	tabFldCfg = [{ name: 'signBillId', label: '签收扫描表主键', type: 'N', length: 10, displayWidth: 10, visible: false},
	             { name: 'tenantId', label: '租户ID', type: 'N', length: 10, displayWidth: 10, visible: false},
	             { name: 'orderNo', label: '订单编号', type: 'S', length: 100000, displayWidth: 10, editControl:'DBTextArea', },
	             { name: 'customerId', label: '客户名称', type: 'N', length: 11, displayWidth: 10, lookupSource: 'dsCustomer',editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}},
	             { name: 'siteCode', label: '签收网点', type: 'S', length: 30, displayWidth: 10, lookupSource: 'dsBranch',editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
	             { name: 'photograph', label: '图片签收（图片地址）', type: 'S', length: 1000, displayWidth: 20, visible: false},
	             { name: 'signName', label: '签收人', type: 'S', length: 20, displayWidth: 10, visible: false},
	             { name: 'signNameShow', label: '签收人', type: 'S', length: 20, displayWidth: 10, formula: '"<a target=\'_blank\'  style=\'color:blue!important\' data-href=\'" +[photograph]+ "\' onclick=\'previewImage(this)\'>" +[signName]+ "</a>"'},
	             { name: 'createDate', label: '签收日期', type: 'D', length : 19, displayFormat:'yyyy-MM-dd hh:mm:ss' , displayWidth: 12, required: true},
	             { name: 'signExplanationId', label: '签收说明', type: 'N', length: 15, displayWidth: 15, lookupSource: 'dsSignExplanation', editControl: {"type": "DBAutoComplete","onGetFilterField":"doGetExplanationFilterField"}},
	             { name: 'signExplanation', label: '签收说明内容', type: 'S', length: 100, displayWidth: 20, visible: false},
	             { name: 'comments', label: '备注', type: 'S', length: 100, displayWidth: 20},
	             { name: 'staffCode', label: '操作人', type: 'N', length: 30, displayWidth: 10, lookupSource: 'dsUser'},
	             { name: 'operationDate', label: '操作时间', type: 'D', length: 19, displayWidth: 12, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	             ];
	DataSet.dsSignBill = new jslet.data.createDataset('dsSignBill', tabFldCfg);
	//操作列 （明细按钮）
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '删除';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
	            	window.setTimeout(function(){
	            		deleteSignBillAction();
	            		}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
			}
	};

	signTableCfg = { type: "DBTable", dataset: "dsSignBill",onlySpecifiedCol: false, rowHeight:28,
	            columns: [
	                  { cellRender: commandCellRender, width: 100, label: '操作'}
	           ]
	    };
	// 5. 查询条件
	DataSet.dsCriteria = DataSet.dsSignBill.clone('dsCriteria', ['orderNo', 'customerId', 'siteCode', 'signExplanationId', 'createDate']);
	
	
	module.exports = DataSet;
});