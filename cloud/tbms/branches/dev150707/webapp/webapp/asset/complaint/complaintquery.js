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
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var ENI = require('common').ENI;
	
	var dsComplaints = DataSet.dsComplaints,
		dsComplaintsDetail = DataSet.dsComplaintsDetail,
		dsCriteria = DataSet.dsCriteria;
	
	dsComplaints.queryUrl("/cl-restapi/complaint/query.do");
	dsComplaints.recordClass("com.chenlai.cloud.tms.complaint.Complaint");
	
	dsComplaintsDetail.recordClass("com.chenlai.cloud.tms.complaint.ComplaintReply");
	dsComplaintsDetail.submitUrl('/cl-restapi/complaint/savereply.do');
	dsComplaintsDetail.queryUrl('/cl-restapi/complaint/getreplyinfo.do');
	
	// 添加事件规则,只显示被投诉网点的被投诉人 
    var rule = {
    	condition: '[complaintedBranch]',
    	rules: [{field: "complainted", lookup: {fixedFilter: "[branchCode] == '${complaintedBranch}'"}}]
    };
    
    var rule1 = {
    	condition: '![complaintedBranch]',
		rules:[
			{field: "complainted",lookup: {fixedFilter: "1"}}
		]
	};
     
    dsCriteria.contextRules([rule,rule1]);
    dsCriteria.enableContextRule(); 
    dsComplaintsDetail.contextRules([rule,rule1]);  
    dsComplaintsDetail.enableContextRule();  
	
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
		//设置投诉状态为未处理
		dsCriteria.setFieldValue('auditState',0);  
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
				//设置默认值 
				setDefaultValue();
			},
			
			//导出
			exports: function(e){
				var exportData = dsComplaints.dataList();
				
				for(var i=0;i<exportData.length;i++){
					var obj = exportData[i];
					if(!obj.replyInfo){
						
					}
				}
				
				DataSet.dsExportData = dsComplaints.clone("dsExportData");//深度克隆  
				
				DataSet.dsExportData.removeField("replyAction");
				DataSet.dsExportData.removeField("checkAction");
				DataSet.dsExportData.removeField("replyContent");
				
				DataSet.dsExportData.dataList(exportData);
				var fileName = '投诉表信息.xlsx', data = DataSet.dsExportData.exportCsv(true, true);  
				ENI.exports(data, fileName);
			},
	}
	
	var actions =  [
	        		{selector: '#btnSearch', evt:'click', func:events.query, actionCode: 'complaints_query'},
	        		{selector: '#btnCancel', evt:'click', func:events.cancle, actionCode: 'complaints_query'},
	        		{selector: '#btnExports', evt:'click', func:events.exports, actionCode: 'complaints_query'},
	        	];
	        	
	BizCommonUtils.createAction('wb_complaints_query', actions);
	
	//----------------------------Dialog----------------------------//
	// 创建弹出窗
	var dialogToUpdate = Clui.createDialog({
		title : '投诉修改',
		contentId : 'dialogToUpdate',
		width : "50%",
		height : 401,
        cancel : function(){
        }
	});
	 
	// 创建回复的弹出窗
	var dialogToDispose = Clui.createDialog({
		title : '投诉处理',
		contentId : 'dialogToDispose',
		width : "80%",
		height : 500,
	});
	
	// 创建详情的弹出窗
	var dialogToDetail = Clui.createDialog({
		title : '投诉详情',
		contentId : 'dialogToDetail',
		width : "80%",
		height : 420,
	    buttons:[]
	});
	//-------------------------Dialog---------------------------//
	
	//弹出窗设置
	dialogToUpdate.saveHandler = function() {
		dsComplaintsDetail.autoShowError(false);
		dsComplaintsDetail.recordClass("com.chenlai.cloud.tms.complaint.Complaint");
		dsComplaintsDetail.submitUrl('/cl-restapi/complaint/update.do');
		var doneEvent = dsComplaintsDetail.submit();
		doneEvent.done(function(result) {
		  if(!result) { //由于数据校验有错误时，data的值为undefined，不加此判断，则代码会报错。
		        return;
		    }
			Clui.show("修改成功！");
			dataChange();
			dialogToUpdate.close();
		}).fail(function(result){
		  if(!result) { //由于数据校验有错误时，data的值为undefined，不加此判断，则代码会报错。
		        return;
		    }
			Clui.show(result.errorCode,null,"warning");
		});
	};
	
	dialogToDispose.saveHandler = function() {
		var replyContent = dsComplaintsDetail.getFieldValue("replyContent");
		if(replyContent == null){
			Clui.alert("请先填写内容再保存！",null,"warning");
			return;
		}
		
		dsComplaintsDetail.autoShowError(false);
		var doneEvent = dsComplaintsDetail.submit();
		doneEvent.done(function(result) {
		  if(!result) { //由于数据校验有错误时，data的值为undefined，不加此判断，则代码会报错。
		        return;
		    }
			Clui.show("回复成功！");
			dsComplaintsDetail.setFieldValue("replyContent",null);//清除回复框内容
			var complaintId = dsComplaintsDetail.getFieldValue("complaintId");//更新网点回复内容
			dsComplaintsDetail.queryUrl('/cl-restapi/complaint/getreplyinfo.do');
			var doneEvent = dsComplaintsDetail.query({complaintId:complaintId});
			doneEvent.done(function(result) {
				if(result){
					dsComplaintsDetail.setFieldValue("replyInfo",result);//重置网点回复内容
				}
			});
		}).fail(function(result){
		  if(!result) { //由于数据校验有错误时，data的值为undefined，不加此判断，则代码会报错。
		        return;
		    }
			Clui.show(result.errorCode,null,"warning");
		});
	};
	
	//修改投诉管理数据
	function update(){
		
		var complaintBranch = dsComplaints.getFieldValue('complaintBranch');
		var branch = user.branchCode;
		if(complaintBranch != branch){
			Clui.show('本网点非此投诉件登记网点，不能修改！',null,"warning");
			return;
		}
		
		var auditState = dsComplaints.getFieldValue('auditState');//中心已处理不能修改
		if(auditState == 1 || auditState ==2){
			return;
		}
		clone();//复制数据
		setUpdateFieldDefault();//设置修改弹出窗字段的可编辑属性
		DataSet.dsUser.filtered(false);//打开弹出窗之前把user的过滤条件去掉
		dialogToUpdate.show();
	} 
	
	//复制数据
	function clone(){
		var data = [],destination = [];
		data.push(dsComplaints.getRecord());
		Utils.clone(destination,data);//深度克隆
		dsComplaintsDetail.dataList(null);//初始化数据
		dsComplaintsDetail.dataList(destination);//将明细数据赋值给投诉明细数据集
	}
	
	//删除投诉管理数据
	function del(){
		
		var complaintBranch = dsComplaints.getFieldValue('complaintBranch');
		var branch = user.branchCode;
		if(complaintBranch != branch){
			Clui.show('本网点非此投诉件登记网点，不能删除！',null,"warning");
			return;
		}
		
		var complaintId = dsComplaints.getFieldValue('complaintId');
		var auditState = dsComplaints.getFieldValue('auditState');//中心已处理不能删除
		if(auditState == 1 || auditState ==2){
			return;
		}
		var complaintNo = dsComplaints.getFieldValue('complaintNo');
		Clui.confirm('确定删除投诉流水号为： '+complaintNo+' 的记录?',function(){
			var delData = {complaintId :complaintId};
			Utils.ajax({ 
				url : '/cl-restapi/complaint/delete.do',
				data : delData,
				success : function(data) {
					if(data){
						Clui.show("删除成功！");
						dsComplaints.query(dsCriteria.getRecord());
					}
				},
				error:function(){
					Clui.show("删除失败！",null,"warning");
				}
			});
		});
	}
	
	//将数据再返回给主数据集
	var dataChange = function(){
		var  dsComplaintsDetailData = dsComplaintsDetail.dataList();
		var complaintsData = dsComplaints.dataList();
		for (var i = 0; i < complaintsData.length; i++) {
			if(complaintsData[i].complaintId == dsComplaintsDetailData[0].complaintId){
				complaintsData[i] = dsComplaintsDetailData[0];
				break;
			}
		}
		dsComplaints.dataList(complaintsData);
		jslet('#complaintsTable').renderAll();//刷新表格
	};
	
	dsComplaintsDetail.onFieldChange(function(fieldName, fieldValue) {
		if (fieldName == "complaintedBranch") {
			var complaintedBranch = dsComplaintsDetail.getFieldValue("complaintedBranch");
			DataSet.dsUser.fixedFilter('[branchCode] == "'+complaintedBranch+'"');//根据网点过滤
			DataSet.dsUser.filtered(true);
		}
	});
	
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
	
	//员工模糊查询
	window.doGetFilterByStaffId=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'staffId';
		else return 'staffName';
	};
	
	//详情
	window.showDetailAction = function() {
		var ReplyData = [];
		ReplyData.push(dsComplaints.getRecord());
		dsComplaintsDetail.dataList(null);//初始化数据
		dsComplaintsDetail.dataList(ReplyData);//将明细数据赋值给投诉明细数据集
		var auditState = dsComplaintsDetail.getFieldValue("auditState");
		setReplyFieldDefault(auditState);
		DataSet.dsUser.filtered(false);//打开弹出窗之前把user的过滤条件去掉
		dialogToDetail.show();
	};
	
	// 回复
	window.showReplyAction = function() {
		var ReplyData = [];
		ReplyData.push(dsComplaints.getRecord());
		dsComplaintsDetail.dataList(null);//初始化数据
		dsComplaintsDetail.dataList(ReplyData);//将明细数据赋值给投诉明细数据集
		var auditState = dsComplaintsDetail.getFieldValue("auditState");
		setReplyFieldDefault(auditState);//取得状态，中心已处理的无法回复
		var complaintId = dsComplaintsDetail.getFieldValue("complaintId");
		if(complaintId == null){
			Clui.show("获取数值失败,请重试！",null,"warning");
			return; 
		}
		dsComplaintsDetail.queryUrl('/cl-restapi/complaint/getreplyinfo.do');
		var doneEvent = dsComplaintsDetail.query({complaintId:complaintId});
		doneEvent.done(function(result) {
			if(result){
				dsComplaintsDetail.setFieldValue("replyInfo",result);
			}
			DataSet.dsUser.filtered(false);//打开弹出窗之前把user的过滤条件去掉
			dialogToDispose.show();
		});
	};
	
	//设置回复弹出窗字段的属性
	var setReplyFieldDefault = function(auditState){
		if(auditState == 0 || auditState == null){
			dsComplaintsDetail.setFieldValue("tongyichuli",0);
			dsComplaintsDetail.setFieldValue("shenpitongguo",0);
			dsComplaintsDetail.getField("replyContent").readOnly(false);
		}
		if(auditState == 1){
			dsComplaintsDetail.setFieldValue("tongyichuli",1);
			dsComplaintsDetail.setFieldValue("shenpitongguo",0);
			dsComplaintsDetail.getField("replyContent").readOnly(true);//中心已处理的无法回复
		}
		if(auditState == 2){
			dsComplaintsDetail.setFieldValue("tongyichuli",1);
			dsComplaintsDetail.setFieldValue("shenpitongguo",1); 
			dsComplaintsDetail.getField("replyContent").readOnly(true);//中心已处理的无法回复
		}
		dsComplaintsDetail.getField("tongyichuli").readOnly(true);
		dsComplaintsDetail.getField("shenpitongguo").readOnly(true);
		dsComplaintsDetail.getField("complaintNo").readOnly(true);
		dsComplaintsDetail.getField("complaintBranch").readOnly(true);
		dsComplaintsDetail.getField("complaintTime").readOnly(true);
		dsComplaintsDetail.getField("complainter").readOnly(true);
		dsComplaintsDetail.getField("contactsPhone").readOnly(true);
		dsComplaintsDetail.getField("wayBillNo").readOnly(true);
		dsComplaintsDetail.getField("complaintType").readOnly(true);
		dsComplaintsDetail.getField("complaintedBranch").readOnly(true);
		dsComplaintsDetail.getField("complaintedPeople").readOnly(true);
		dsComplaintsDetail.getField("claimAmount").readOnly(true);
		dsComplaintsDetail.getField("payforAmount").readOnly(true);
		dsComplaintsDetail.getField("complaintContent").readOnly(true);
		dsComplaintsDetail.getField("replyInfo").readOnly(true);
		dsComplaintsDetail.getField("handleResult").readOnly(true);
		dsComplaintsDetail.getField("handler").readOnly(true);
		dsComplaintsDetail.getField("handleTime").readOnly(true);
		dsComplaintsDetail.getField("handleBranch").readOnly(true);
		dsComplaintsDetail.getField("auditor").readOnly(true);
		dsComplaintsDetail.getField("auditTime").readOnly(true);
		dsComplaintsDetail.getField("auditBranch").readOnly(true);
	}
	
	//设置修改弹出窗字段的可编辑属性
	var setUpdateFieldDefault = function(){
		dsComplaintsDetail.getField("complaintNo").readOnly(true);
		dsComplaintsDetail.getField("complaintBranch").readOnly(true);
		dsComplaintsDetail.getField("complainter").readOnly(true);
		dsComplaintsDetail.getField("wayBillNo").readOnly(true);
		dsComplaintsDetail.getField("contactsPhone").readOnly(false);
		dsComplaintsDetail.getField("complaintType").readOnly(false);
		dsComplaintsDetail.getField("complaintedBranch").readOnly(false);
		dsComplaintsDetail.getField("complaintedPeople").readOnly(false);
		dsComplaintsDetail.getField("claimAmount").readOnly(false);
		dsComplaintsDetail.getField("complaintContent").readOnly(false);
	}
	
	//根据处理状态变色  
  	window.doDisposeState = function(otr, dataset) {
		var state = dataset.getFieldValue('auditState');
		var jqTr = $(otr);
		if(state == 0 || state == null){ 
			//未处理处理结果不显示内容
			jqTr.addClass("pro-undeal");
			jqTr.removeClass("pro-dealing");
			jqTr.removeClass("pro-dealed");
		}else if(state == 1){
			//处理中
			jqTr.addClass("pro-dealing");
			jqTr.removeClass("pro-undeal");
			jqTr.removeClass("pro-dealed");
		}else if(state == 2){
			//已处理
			jqTr.addClass("pro-dealed");
			jqTr.removeClass("pro-dealing");
			jqTr.removeClass("pro-undeal");
		}
    }
  	
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '修改';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					setTimeout(function(){update()}, 1);
	            }
				
	            var dlt = document.createElement("a");
	            dlt.innerHTML = '删除';
	            dlt.href = 'javascript:void(0);';
	            dlt.onclick=function(){
	            	setTimeout(function(){del();}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(dlt);
			},
			
		//改记录为差异记录时，改变操作列里面的样式。
		refreshCell: function(cellPanel, colCfg, recNo){
			var auditState = dsComplaints.getFieldValue('auditState');
			$(cellPanel.firstChild).removeClass('tbl-cell-disable');
			if(auditState == 1 || auditState ==2){
				$(cellPanel.firstChild).addClass('tbl-cell-disable');
			}
		}
	    };
	
	// 带有特殊列表格，如编辑图标等
	tblCfg = { type: "DBTable", dataset: "dsComplaints", rowHeight:28,onFillRow: doDisposeState,readOnly:true,onlySpecifiedCol: true, 
            columns: [
				  { field: "replyAction"}, { field: "checkAction"},
				  {cellRender: commandCellRender,width:70,label:'操作'}, { field: "complaintNo"},{ field: "replyInfo"},
	              { field: "complaintTime"}, { field: "complaintBranch"}, { field: "complainter"}, { field: "contactsPhone"},{ field: "wayBillNo"},
	              { field: "complaintType"}, { field: "complaintedBranch"}, { field: "complaintedPeople"}, { field: "claimAmount"},
	              { field: "complaintContent"}, { field: "auditState"}, { field: "handler"}, { field: "handleBranch"}, { field: "handleTime"},
	              { field: "auditor"}, { field: "auditBranch"}, { field: "auditTime"},
           ]
    }; 
	
	Utils.autoPageSize(100);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
