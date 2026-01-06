/**
 * Title: 投诉处理
 * Author: Hardy.cui
 * Date: 2015-11-05
 */

define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./complaintdispose-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
	
	var dsComplaints = DataSet.dsComplaints,
		dsComplaintsDetail = DataSet.dsComplaintsDetail,
		dsCriteria = DataSet.dsCriteria;
	
	dsComplaints.queryUrl("/cl-restapi/complaint/query.do");
	dsComplaints.recordClass("com.chenlai.cloud.complaint.complaints.Complaint");
	
	// 添加事件规则,只显示被投诉网点的被投诉人 
	var rule1 = {
    	condition: '[complaintBranch]',
    	rules: [{field: "complainter", lookup: {fixedFilter: "[branchCode] == '${complaintBranch}'"}}]
    };
    var rule2 = {
    	condition: '[complaintedBranch]',
    	rules: [{field: "complaintedPeople", lookup: {fixedFilter: "[branchCode] == '${complaintedBranch}'"}}]
    };
	    
    dsCriteria.contextRules([rule1,rule2]);
    dsCriteria.enableContextRule(); 
	
	function setDefaultValue(){
		//非中心网店不能处理投诉
		var isSettlementCenter = user.isSettlementCenter;
		if(isSettlementCenter != 1){
			dsCriteria.readOnly(true); 
			$("#btnSearch").attr('disabled',true);
			$("#btnCancel").attr('disabled',true);
			$("#btnExports").attr('disabled',true);
		}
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
				var etd = dsCriteria.getFieldValue('complaintTime',0).getTime();
				var eta = dsCriteria.getFieldValue('complaintTime',1).getTime();
				if(etd > eta){
					Clui.show('投诉查询开始时间不能大于结束时间！');
			 		return;
				}
			 	if((eta - etd)/(1000*60*60*24) > 31){
			 		Clui.show('投诉处理查询时间跨度不能超过一个月！');
			 		return;
			 	}
				$('body').showLoading();
				var doneEvent = dsComplaints.query(dsCriteria.getRecord());
				if (doneEvent) {
					doneEvent.done(function(result) {
						if(result.main.length==0){	//说明没有查询到数据，给出提示信息
							Clui.show('无查询记录，请重新输入查询条件','warning');
						}
						$('body').hideLoading();
					}).fail(function(){
						$('body').hideLoading();
					});
				}
			},
			cancle: function(){
				//设置默认值 
				setDefaultValue();
			},
			
			//导出
			exports: function(e){
				var exportData = dsComplaints.dataList();
				DataSet.dsExportData = dsComplaints.clone("dsExportData");//深度克隆  
				DataSet.dsExportData.removeField("replyAction");
				DataSet.dsExportData.removeField("checkAction");
				DataSet.dsExportData.removeField("attachUrlShow");
				DataSet.dsExportData.dataList(exportData);
				var fileName = '投诉表信息.xlsx', data = DataSet.dsExportData.exportCsv(true, true); 
				ENI.exports(data, fileName);
			},
	}
	
	var actions =  [
	        		{selector: '#btnSearch', evt:'click', func:events.query, actionCode: 'query'},
	        		{selector: '#btnCancel', evt:'click', func:events.cancle, actionCode: 'query'},
	        		{selector: '#btnExports', evt:'click', func:events.exports, actionCode: 'query'},
	        	];
	        	
	BizCommonUtils.createAction('cp_complaints_dispose', actions);
	
	//----------------------------Dialog----------------------------//
	// 创建处理的弹出窗
	var dialogToDispose = Clui.createDialog({
		title : '投诉处理',
		contentId : 'dialogToDispose',
		width : "80%",
		height : 450,
	});
	
	// 创建详情的弹出窗
	var dialogToDetail = Clui.createDialog({
		title : '投诉详情',
		contentId : 'dialogToDetail',
		width : "80%",
		height : 450,
	    buttons:[]
	});
	
	//-------------------------Dialog---------------------------//
	// 订单详情
	window.showWayBillAction = function(){
		var wayBillNo = dsComplaints.getFieldValue("wayBillNo");
		// 投诉单号类型数据集
		var complaintWayNoTypeDs = DataSet.complaintWayNoTypeDs;
		var complaintWayNoTypeId = dsComplaints.getFieldValue("complaintWayNoTypeId");
		for(var data in complaintWayNoTypeDs._dataList){
			var complaintObj = complaintWayNoTypeDs._dataList[data];
			if(complaintObj.complaintWayNoTypeId == complaintWayNoTypeId){
				// 投诉单号访问的url
				var url = complaintObj.complaintWayNoTypeUrl;
				require.async(url,function(DetailView){
					DetailView.showPage(wayBillNo, 1);
				});
			}
		}
	}
	
	//打开详情
	window.showDetailAction = function() {
		
		// 投诉流水号
		var complaintNo = dsComplaints.getFieldValue("complaintNo");
		dsComplaintsDetail.queryUrl("/cl-restapi/complaint/query.do");
		dsComplaintsDetail.recordClass("com.chenlai.cloud.complaint.complaints.Complaint");
		dsComplaintsDetail.dataList(null);
		dsComplaintsDetail.query({"complaintNo": complaintNo}).done(function(data){
			var auditState = dsComplaintsDetail.getFieldValue("auditState");
			setDetailFieldDefault(auditState);	//设置处理弹出窗字段的属性
			dialogToDetail.show();
		});
	};

	//设置详情弹出窗字段的可编辑属性
	var setDetailFieldDefault = function(auditState){
		if(auditState == 0){
			dsComplaintsDetail.setFieldValue("tongyichuli",0);
			dsComplaintsDetail.setFieldValue("shenpitongguo",0);
		}
		if(auditState == 1){
			dsComplaintsDetail.setFieldValue("tongyichuli",1);
			dsComplaintsDetail.setFieldValue("shenpitongguo",0);
		} 
		if(auditState == 2){
			dsComplaintsDetail.setFieldValue("tongyichuli",1);
			dsComplaintsDetail.setFieldValue("shenpitongguo",1); 
		}
		dsComplaintsDetail.getField("complaintNo").readOnly(true);
		dsComplaintsDetail.getField("complaintBranch").readOnly(true);
		dsComplaintsDetail.getField("complaintTime").readOnly(true);
		dsComplaintsDetail.getField("complainter").readOnly(true);
		dsComplaintsDetail.getField("contactsPhone").readOnly(true);
		dsComplaintsDetail.getField("complaintWayNoTypeId").readOnly(true);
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
		dsComplaintsDetail.getField("tongyichuli").readOnly(true);
		dsComplaintsDetail.getField("shenpitongguo").readOnly(true);
	};
	
	// 打开处理
	window.showReplyAction = function() {
		// 投诉流水号
		var complaintNo = dsComplaints.getFieldValue("complaintNo");
		dsComplaintsDetail.queryUrl("/cl-restapi/complaint/query.do");
		dsComplaintsDetail.recordClass("com.chenlai.cloud.complaint.complaints.Complaint");
		dsComplaintsDetail.query({"complaintNo": complaintNo}).done(function(data){
			var auditState = dsComplaintsDetail.getFieldValue("auditState");
			if(auditState == 2){
				Clui.show("此投诉已审批无法进行操作！");
				return;
			}
			setDisposeFieldDefaut(auditState);	//设置处理弹出窗字段的属性
			dialogToDispose.show();
		});
	};

	//设置处理弹出窗字段的属性
	var setDisposeFieldDefaut = function(auditState){
		if(auditState == 0 || auditState == null){
			dsComplaintsDetail.setFieldValue("tongyichuli",0);
			dsComplaintsDetail.setFieldValue("shenpitongguo",0);
			dsComplaintsDetail.getField("tongyichuli").readOnly(false);
			dsComplaintsDetail.getField("shenpitongguo").readOnly(false);
			dsComplaintsDetail.getField("handleResult").readOnly(false);
			dsComplaintsDetail.getField("payforAmount").readOnly(false);
		}
		if(auditState == 1){
			dsComplaintsDetail.setFieldValue("tongyichuli",1);
			dsComplaintsDetail.setFieldValue("shenpitongguo",0);
			dsComplaintsDetail.getField("tongyichuli").readOnly(false);
			dsComplaintsDetail.getField("shenpitongguo").readOnly(false);
			dsComplaintsDetail.getField("handleResult").readOnly(false);
			dsComplaintsDetail.getField("payforAmount").readOnly(false);
		} 
		if(auditState == 2){
			dsComplaintsDetail.setFieldValue("tongyichuli",1);
			dsComplaintsDetail.setFieldValue("shenpitongguo",1);
			dsComplaintsDetail.getField("tongyichuli").readOnly(true);
			dsComplaintsDetail.getField("shenpitongguo").readOnly(true);
			dsComplaintsDetail.getField("handleResult").readOnly(true);
			dsComplaintsDetail.getField("payforAmount").readOnly(true);
		}
		dsComplaintsDetail.getField("complaintNo").readOnly(true);
		dsComplaintsDetail.getField("complaintBranch").readOnly(true);
		dsComplaintsDetail.getField("complaintTime").readOnly(true);
		dsComplaintsDetail.getField("complainter").readOnly(true);
		dsComplaintsDetail.getField("contactsPhone").readOnly(true);
		dsComplaintsDetail.getField("complaintWayNoTypeId").readOnly(true);
		dsComplaintsDetail.getField("wayBillNo").readOnly(true);
		dsComplaintsDetail.getField("complaintType").readOnly(true);
		dsComplaintsDetail.getField("complaintedBranch").readOnly(true);
		dsComplaintsDetail.getField("complaintedPeople").readOnly(true);
		dsComplaintsDetail.getField("claimAmount").readOnly(true);
		dsComplaintsDetail.getField("complaintContent").readOnly(true);
		dsComplaintsDetail.getField("replyInfo").readOnly(true);
		dsComplaintsDetail.getField("handler").readOnly(true);
		dsComplaintsDetail.getField("handleTime").readOnly(true);
		dsComplaintsDetail.getField("handleBranch").readOnly(true);
		dsComplaintsDetail.getField("auditor").readOnly(true);
		dsComplaintsDetail.getField("auditTime").readOnly(true);
		dsComplaintsDetail.getField("auditBranch").readOnly(true);
	};
	// 投诉处理保存
	dialogToDispose.saveHandler = function() {
		var chuli = dsComplaintsDetail.getFieldValue("tongyichuli"); 
		var shenpi = dsComplaintsDetail.getFieldValue("shenpitongguo");
		if(chuli == 1 && shenpi ==1){
			dsComplaintsDetail.setFieldValue("auditState",2);
		}else if(chuli == 1 && shenpi != 1){
			dsComplaintsDetail.setFieldValue("auditState",1);
		}else if(chuli != 1 && shenpi == 1){
			Clui.show("未同意处理不可以审批!");
			return;
		}else{
			Clui.show("请选择同意处理或者审批通过!");
			return;
		}
		dsComplaintsDetail.autoShowError(false);
		dsComplaintsDetail.recordClass("com.chenlai.cloud.complaint.complaints.Complaint");
		dsComplaintsDetail.submitUrl('/cl-restapi/complaint/savecomplaint.do');
		var doneEvent = dsComplaintsDetail.submit();
		doneEvent.done(function(result) {
		   if(!result) { //由于数据校验有错误时，data的值为undefined，不加此判断，则代码会报错。
		        return;
		    }
			Clui.show("处理成功！");
			dataChange();//将数据再返回给主数据集并刷新表格
			dialogToDispose.close();
		}).fail(function(result){
		  if(!result) { //由于数据校验有错误时，data的值为undefined，不加此判断，则代码会报错。
		        return;
		    }
			Clui.show(result.errorCode,null,"warning");
		});
	};
	// 将数据再返回给主数据集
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
	
	// checkbox值改变是调用函数
	dsComplaintsDetail.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'tongyichuli'){
			var stateA = dsComplaintsDetail.getFieldValue("tongyichuli");
			var stateB = dsComplaintsDetail.getFieldValue("shenpitongguo");
			if(stateA == 1){//中心同意处理则不可修改赔偿金额和中心调查结果
				dsComplaintsDetail.getField("payforAmount").readOnly(true);
				dsComplaintsDetail.getField("handleResult").readOnly(true);
				// 如果是未处理
				if(dsComplaintsDetail.getFieldValue("auditState") != 2 && 
					dsComplaintsDetail.getFieldValue("handleTime") == null){
					dsComplaintsDetail.setFieldValue("handleBranch",user.branchCode);//自动带出中心处理网点，处理人，处理时间
					dsComplaintsDetail.setFieldValue("handleTime",new Date());
					dsComplaintsDetail.setFieldValue("handler", user.userId);
				}
			} 
			if(stateA == 0){ 
				dsComplaintsDetail.getField("payforAmount").readOnly(false);	
				dsComplaintsDetail.getField("handleResult").readOnly(false);
				dsComplaintsDetail.setFieldValue("handleBranch",null);//自动撤销中心处理网点，处理人，处理时间
				dsComplaintsDetail.setFieldValue("handleTime",null);
				dsComplaintsDetail.setFieldValue("handler",null);
			}
			changeAuditState(stateA,stateB);//改变处理状态值
		};
		if(fieldName == 'shenpitongguo'){
			var stateA = dsComplaintsDetail.getFieldValue("tongyichuli");
			var stateB = dsComplaintsDetail.getFieldValue("shenpitongguo");
			if(stateB == 1){//审批通过 
				if(dsComplaintsDetail.getFieldValue("auditState") != 2){
					dsComplaintsDetail.setFieldValue("auditBranch", user.branchCode);//自动带出中心处理网点，处理人，处理时间
					dsComplaintsDetail.setFieldValue("auditTime",new Date());
					dsComplaintsDetail.setFieldValue("auditor", user.userId);
				}
			}
			if(stateB == 0){//审批不通过 
				dsComplaintsDetail.setFieldValue("auditBranch",null);//自动带出中心处理网点，处理人，处理时间
				dsComplaintsDetail.setFieldValue("auditTime",null);
				dsComplaintsDetail.setFieldValue("auditor",null );
			}
			changeAuditState(stateA,stateB);//改变处理状态值 
			};
	}); 
	
	//根据同意处理和审批通过状态改变投诉状态
	var changeAuditState = function(tongyichuli,shenpitongguo){
		if(tongyichuli ==0 || tongyichuli == null){
			$("#paforAmount").css("background-color","RGB(232,242,254)");//改变可输入框的底色
			$("#handleResult").css("background-color","RGB(232,242,254)");
		}
		if(tongyichuli ==1 && shenpitongguo !=1){
			$("#paforAmount").css("background-color","RGB(238,238,238)");//改变可输入框的底色
			$("#handleResult").css("background-color","RGB(238,238,238)"); 
		}
		if(tongyichuli ==1 && shenpitongguo ==1){
		}
		if(tongyichuli !=1 && shenpitongguo ==1){
			Clui.show("请先同意处理再审批通过！",null,"warning");//得先处理再审批
			dsComplaintsDetail.setFieldValue("shenpitongguo",0);
		}
	};

	//根据处理状态变色  
  	window.doDisposeState = function(otr, dataset) {
		var state = dataset.getFieldValue('auditState');
		var jqTr = $(otr);
		if(state == 0|| state == null){  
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
    };
    
	// 带有特殊列表格，如编辑图标等
	tblCfg = { type: "DBTable", dataset: "dsComplaints", rowHeight:28,onFillRow: doDisposeState,readOnly:true,onlySpecifiedCol: true, 
            columns: [
				  { field: "replyAction"}, { field: "checkAction"},{ field: "complaintNo"},{ field: "complaintTime"},
				  { field: "complaintBranch"}, { field: "complainter"}, { field: "contactsPhone"},
				  { field: "wayBillNo"},{ field: "complaintType"}, { field: "complaintedBranch"}, { field: "complaintedPeople"},
				  { field: "claimAmount"},{ field: "complaintContent"}, { field: "auditState"}, { field: "handler"}, { field: "handleBranch"},
				  { field: "handleTime"},{ field: "auditor"}, { field: "auditBranch"}, { field: "auditTime"},{ field : "replyInfo"},
				  { field: "attachUrlShow"}
           ]
    };
	
	// 图片预览/文件下载
	window.previewImage = function(obj){
		var url = obj.getAttribute("data-href");
		var extension = ['jpg','gif','png','bmp','BMP','JPG','JPEG','PNG','GIF'];
		var ext = Utils.parseURL(url).file.split('.')[1];
		url = Utils.getImageURL(user, url);
		if($.inArray(ext,extension) !== -1){
			Clui.previewImage(url);
		}else{
			obj.setAttribute("href",url);
			obj.setAttribute("download","download");
		}
	}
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
	window.doGetFilterByStaffCode=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'staffCode';
		else return 'staffName';
	};
	
	Utils.autoPageSize(100);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});
