/*
 * Title: 签收件
 * Author: infi.wang
 * Date: 2015-08-14
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	// 定义数据集对象
	var DataSet = {};
	// 数据集字段对象
	var tabFldCfg = [];
	
	// 1. 签收人关键字数据集配置
	tabFldCfg = [{ name: 'signerId', type: 'N', length: 11, displayWidth:10, visible:false},
	             { name: 'tenantId', label: '租户ID', type: 'N', length: 10, displayWidth: 10, visible: false},
	             { name: 'signerName', type: 'S', length: 50, displayWidth:15 }];
	DataSet.dsInvalidSigner = jslet.data.createDataset('dsInvalidSigner', tabFldCfg, {keyField: 'signerId', codeField: 'signerName', nameField: 'signerName', 
		autoRefreshHostDataset:true});
	
	// 2. 签收说明数据集配置
	tabFldCfg = [{ name: 'explanationId', type: 'N', length: 11, displayWidth:10, visible:false},
	             { name: 'tenantId', label: '租户ID', type: 'N', length: 10, displayWidth: 10, visible: false},
	             { name: 'explanation', type: 'S', length: 100, displayWidth:15 }];
	DataSet.dsSignExplanation = jslet.data.createDataset('dsSignExplanation', tabFldCfg, {keyField: 'explanationId', codeField: 'explanation', nameField: 'explanation', 
		autoRefreshHostDataset:true});
	
	// 3. 签收件数据集配置
	tabFldCfg = [{ name: 'errorMessage', type:'S', label:'错误信息', displayWidth:10, visible: false},
	             { name: 'signBillId', label: '签收扫描表主键', type: 'N', length: 10, displayWidth: 10, visible: false},
	             { name: 'tenantId', label: '租户ID', type: 'N', length: 10, displayWidth: 10, visible: false},
	             { name: 'siteCode', label: '签收网点', type: 'S', length: 30, displayWidth: 10, visible: false},
	             { name: 'staffCode', label: '业务员编号', type: 'S', length: 30, displayWidth: 10, visible: false},
	             
	             { name: 'orderNo', label: '订单编号', type: 'S', length: 20, displayWidth: 10, required: true, regularExpr: /^[A-Za-z0-9-_./]+$/, regularMessage:'订单编号只能是数字、字母和“_”的组合'},
	             { name: 'signName', label: '签收人', type: 'S', length: 20, displayWidth: 10, required: true, visible: false},
	             { name: 'createDate', label: '签收日期', type: 'D', length: 19, displayWidth: 15, required: true, displayFormat:'yyyy-MM-dd hh:mm:ss'},
	             { name: 'signExplanationId', label: '签收说明', type: 'S', length: 15, displayWidth: 15,
	            	 lookupSource: 'dsSignExplanation', lookupParam: {returnFieldMap: {signExplanation: 'explanation'}}
	             },
	 					
	             { name: 'signExplanation', label: '签收说明内容', type: 'S', length: 100, displayWidth: 20},
	             { name: 'comments', label: '备注', type: 'S', length: 100, displayWidth: 20},
	             
	             { name: 'photograph', label: '图片签收（图片地址）', type: 'S', length: 1000, displayWidth: 20, visible: false},
	             { name: 'photographName', label: '图片签收（图片名称）', type: 'S', length: 500, displayWidth: 20, visible: false},
	             { name: 'signName', type:'S', label:'签收人', displayWidth:10, visible: false},
	             { name: 'signNameshow', type:'S', label:'签收人', displayWidth:10, formula: '"<a target=\'_blank\'  style=\'color:blue!important\' data-href=\'" +[photograph]+ "\' onclick=\'previewImage(this)\'>" +[signName]+ "</a>"'},
	             ];
	DataSet.dsSignBill = new jslet.data.createDataset('dsSignBill', tabFldCfg, {autoRefreshHostDataset: false});
/*	var commandCellRender = {
			//改记录为差异记录时，改变操作列里面的样式。
			refreshCell: function(cellPanel, colCfg, recNo){
				// 先删除单元格里面的内容
				$(cellPanel).empty();
				var photograph = this.dataset().getFieldValue('photograph');
				var signName = this.dataset().getFieldValue('signName');
				if(photograph && photograph !== ''){
					var oDiv = document.createElement("div");
					var detail = document.createElement("a");
					detail.innerHTML = '图片签收';
					detail.href = 'javascript:void(0);';
					detail.onclick=function(){
		            	window.setTimeout(function(){
		            		showSignImg();
		            		}, 1);
		            }
		            var empty = document.createElement("span");
		            empty.innerHTML = ' ';
		            oDiv.style.textAlign = 'center';
		            $(oDiv).addClass('tbl-cell-event')
		            cellPanel.appendChild(oDiv);
		            oDiv.appendChild(detail);
		            oDiv.appendChild(empty);
				}else{
					var oDiv = document.createElement("div");
		            var empty = document.createElement("span");
		            empty.innerHTML = signName;
		            oDiv.style.textAlign = 'center';
		            $(oDiv).addClass('tbl-cell-event')
		            cellPanel.appendChild(oDiv);
		            oDiv.appendChild(empty);
				}
			}
	};*/
	
	signTableCfg = { type: "DBTable", dataset: "dsSignBill", onlySpecifiedCol: true, rowHeight: 28,readOnly: true, seqColHeader: '序号',
		columns: [
		    { field: 'errorMessage'},
		    { field: 'signBillId'},
			{ field: 'tenantId'},
	    	{ field: 'orderNo'},
	    	{ field: 'signNameshow'},
	    	{ field: 'signName'},
	    	{ field: 'createDate'},
	    	{ field: 'signExplanationId'},
	    	{ field: 'comments'}]
		};
	
	// 4. 订单编号查询
	tabFldCfg = [{ name: 'orderNo', label: '签收扫描表主键', type: 'S', length: 30, displayWidth: 10}];
	DataSet.dsOrderNos = jslet.data.createDataset('dsOrderNos', tabFldCfg,{keyField: 'orderNo', codeField: 'orderNo', nameField: 'orderNo'});
	
	// 签收模板导出
	tabFldCfg = [
	             { name: 'orderNo', label: '订单编号', type: 'S', length: 15, displayWidth: 10, required: true},
	             { name: 'signName', label: '签收人', type: 'S', length: 10, displayWidth: 10, required: true},
	             { name: 'signExplanationId', label: '签收说明', type: 'N', length: 15, displayWidth: 15},
	             { name: 'comments', label: '备注', type: 'S', length: 100, displayWidth: 20},
	             ];
	DataSet.dsSignBillTemplate = new jslet.data.createDataset('dsSignBillTemplate', tabFldCfg, {autoRefreshHostDataset: false});
	
	module.exports = DataSet;
});