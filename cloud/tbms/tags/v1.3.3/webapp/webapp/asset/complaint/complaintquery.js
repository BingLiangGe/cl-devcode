/**
 * Title: complaintquery
 * Author: Summer.Wu
 * Date: 2015-08-05
 */

define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Utils = require("common").utils,
	Clui = require("clui"),
	DataSet = require("./complaintquery-ds");
	
	var dsComplaints = DataSet.dsComplaints,
	dsCriteria = DataSet.dsCriteria;
	
	dsComplaints.queryUrl("/cl-restapi/complaint/query.do");
	
	function setDefaultValue(){
		//设置默认时间为当天00：00:00；
		datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		//设置默认时间为当天23:59:59；
		dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		dsCriteria.insertRecord();
		dsCriteria.setFieldValue('complaintTime', datestart,0);
		dsCriteria.setFieldValue('complaintTime',dateend, 1);
	}
	setDefaultValue();
	
	var events = {
			query: function(){
				var doneEvent = dsComplaints.query(dsCriteria.getRecord());
				if (doneEvent) {
					doneEvent.done(function(result) {
							console.log('查询成功');
					})
				}
			},
			cancle: function(){
			},
			
			exports: function(){
				
			},
	}
	
	var actions =  [
	        		{selector: '#btnSearch', evt:'click', func:events.query, actionCode: 'complaints_query'},
	        		{selector: '#btnCancel', evt:'click', func:events.cancle, actionCode: 'complaints_query'},
	        		{selector: '#btnExports', evt:'click', func:events.exports, actionCode: 'complaints_query'},
	        	];
	        	
	Utils.createAction('wb_complaints', actions);
	
	//出发网点模糊查询
	window.doGetFilterByBranchCode=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	//用户模糊查询
	window.doGetFilterByUserCode=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'userCode';
		else return 'userName';
	};
	
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '修改';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
	            }
				
	            var dlt = document.createElement("a");
	            dlt.innerHTML = '删除';
	            dlt.href = 'javascript:void(0);';
	            dlt.onclick=function(){
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(dlt);
			}
	    };
	
	// 带有特殊列表格，如编辑图标等
	tblCfg = { type: "DBTable", dataset: "dsComplaints", rowHeight:28,	readOnly:true,onlySpecifiedCol: true, 
            columns: [
				  { field: "replyAction"}, { field: "checkAction"},
				  {cellRender: commandCellRender,width:70,label:'操作'}, { field: "complaintNo"},
	              { field: "complaintTime"}, { field: "complaintBranch"}, { field: "complainter"}, { field: "contactsPhone"},{ field: "wayBillNo"},
	              { field: "complaintType"}, { field: "complaintedBranch"}, { field: "complaintedPeople"}, { field: "claimAmount"},
	              { field: "complaintContent"}, { field: "auditState"}, { field: "auditor"}, { field: "auditTime"},
           ]
    };
	
	Utils.autoPageSize(10);
	jslet.ui.install(null,parent.globalModule.pageDone);
});
