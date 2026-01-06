/**
 * Title: TroublePackage
 * Author: Lance.Lin
 * Date: 2015-03-12
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('utils'),
		Clui = require('clui'),
		DataSet = require('./troublepackage-ds'),
		Cache = require("bizcache");//引入缓存包
	
	var accordion = parent.globalModule;
	var itemId = accordion.tabNav.getActivedItem().get('id');
	
	// 取得各个数据集
	var dsTroublePackage = DataSet.dsTroublePackage,
		dsCriteria = DataSet.dsCriteria,
		dsTrouble = DataSet.dsTrouble,
		dsBranch = DataSet.dsBranch,
		dsTroubleTypeId = DataSet.dsTroubleTypeId,
		dsSenderCustomer = DataSet.dsSenderCustomer,
		dsStaff = DataSet.dsStaff,
		dsReply = DataSet.dsReply,
		dsReplyWindow = DataSet.dsReplyWindow,
		dsReplyer = DataSet.dsReplyer,
		dsDispose = DataSet.dsDispose,
		dsBookBranchCode = DataSet.dsBookBranchCode;
	
	//用户信息
	var branchCode = sessionStorage.getItem('branchCode'),
		innerCode = sessionStorage.getItem('innerCode');
	
	// 定义查询地址
	var selectUrl = '/cl-restapi/dynamicentity/query.do';
	
		// 问题件登记数据集
	 	dsTroublePackage.queryUrl('/cl-restapi/troublepackage/querytrouble.do');
	 	dsTroublePackage.submitUrl('/cl-restapi/troublepackage/save.do');
		dsTroublePackage.recordClass('com.chenlai.cloud.tms.waybill.TroublePackage');
		
		//接收网点数据集   处理网点数据集  回复网点数据集
		dsBranch.queryUrl(selectUrl);
		dsBranch.query({bocode:'pub_branch'});
		
		//问题件类型数据集
		dsTroubleTypeId.queryUrl(selectUrl);
		dsTroubleTypeId.query({bocode:'pub_troubletype'});
		
		//寄件客户数据集
		dsSenderCustomer.queryUrl('/cl-restapi/waybill/query.do');
		dsSenderCustomer.query();
		
		//登记人数据集   处理人数据集
		dsStaff.queryUrl(selectUrl);
		dsStaff.query({bocode:'pub_staff'});
		
		//登记网点数据集
		Cache.queryData('pub_branch').done(function(data){
			if(data){
				DataSet.dsBookBranchCode.dataList(data);
				DataSet.dsBookBranchCode.fixedFilter('like([innerCode], "' + innerCode + '%")');
				DataSet.dsBookBranchCode.filtered(true);
				//查询条件，寄件网点默认是用户所在网点
				DataSet.dsCriteria.setFieldValue('bookBranchCode', branchCode);
			}
		});
		
		//回复人数据集
		dsReplyer.queryUrl(selectUrl);
		dsReplyer.query({bocode:'pub_user'});
		//设置默认时间为当天00：00:00；
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsCriteria.setFieldValue('bookTime', etd, 0);
		dsCriteria.setFieldValue('bookTime', eta, 1);
		
		
	var skipTextareaChange = false;
	dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "wayBillNo") {
   		   skipTextareaChange = Utils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   };
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "bookTime" && fieldValue != null) {
    	   window.setTimeout(function(){
    		   etd = dsCriteria.getFieldValue('bookTime',0).getTime();
        	   eta = dsCriteria.getFieldValue('bookTime',1).getTime();
        	   if((eta - etd)/(1000*60*60*24) > 31){
        		   Clui.show('登记时间查询跨度不能超过一个月！');
    				return false;
    			}
    	   }, 300);
   	   }
    });
		
	/**
	 * 事件组
	 */
	var events = {
		queryTroublePackage : function() {
			if(dsCriteria.confirm()) {
				etd = dsCriteria.getFieldValue('bookTime',0).getTime();
				eta = dsCriteria.getFieldValue('bookTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('登记时间查询跨度不能超过一个月！');
					return false;
				}else{
					dsTroublePackage.query(dsCriteria.getRecord());
				}
			}
		},
		
		criteriaCancel : function() {
			dsCriteria.dataList(null);
			//设置默认时间为当天00：00:00；
			var etd = new Date();
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			//设置默认时间为当天23：59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('bookTime', etd, 0);
			dsCriteria.setFieldValue('bookTime', eta, 1);
			dsCriteria.setFieldValue('bookBranchCode', branchCode);
		},
		
		deleteTroublePackage : function(){
			DataSet.showPage();
		}
	};
	
	//点击事件
	var eventMap = {
		'#btnSearch click' : events.queryTroublePackage,
		'#btnCancle click' : events.criteriaCancel,
		'#btnDelete click' : events.deleteTroublePackage,
	}
	//启用事件
	Utils.fireEvent(eventMap);
	
	//创建回复信息弹出窗
	var dialog = Clui.createDialog({
		title : '回复信息',
		contentId : 'dialogContent',
		width: 850,
        height: 460,
		buttons:[]
	});
	
	//创建回复弹出窗
	var dialogs = Clui.createDialog({
		title : '回复窗口',
		contentId : 'dialogReply',
		width: 700,
        height: 350,
        buttons:[]
	});
	
	//弹出框
	DataSet.showPage = function(wayBillNo,state,troubleTypeId,troublePackageId,action){
		if(action == 1){
			var wayBillNo = dsTroublePackage.getFieldValue('wayBillNo');
				troublePackageId = dsTroublePackage.getFieldValue('troublePackageId');
			// 问题件登记
			accordion.openMenu({
				menuid: 100200,
				name: '问题件登记',
				url: '../waybill/troublepackageadd.html?wayBillNo=' + wayBillNo+'&troublePackageId='+troublePackageId+'&itemId='+itemId+'&returnId='+1
			});
		}else if(action == 2){
			Clui.confirm('您确认删除吗?',function(){
				dsTroublePackage.deleteRecord();
				dsTroublePackage.submit();
			});
		}else if(action == 3){
			var data = [{
				wayBillNo: wayBillNo,
				state: state,
				troubleTypeId: troubleTypeId
			}];
			dsTrouble.dataList(data);
			dsReply.queryUrl('/cl-restapi/troublepackage/queryreply.do?troublepackageid='+troublePackageId);
			dsReply.query();
			
			//打开回复信息对话框
			dialog.show();
		}else{
			dsReplyWindow.queryUrl('/cl-restapi/troublepackage/query.do?troublepackageid='+troublePackageId);
			dsReplyWindow.query();
			//打开回复窗口对话框
			dialogs.show();
		}
	}
	//确认与取消
	var events = {
		saveTroublePackageReply : function() {
			dsReplyWindow.submitUrl("/cl-restapi/troublepackage/insertreply.do");
			dsReplyWindow.recordClass('com.chenlai.cloud.tms.waybill.TroublePackageReply');
			var doneEvent = dsReplyWindow.submit();
			if (doneEvent) {
				doneEvent.done(function(result) {
					if (result.extraInfo) {
						if (result.extraInfo.result == "success") {
							var troublePackageId = DataSet.dsTroublePackage.getFieldValue('troublePackageId');
							dsReplyWindow.queryUrl('/cl-restapi/troublepackage/query.do?troublepackageid='+troublePackageId);
							dsReplyWindow.query();
						} else {
							Clui.alert("回复保存失败！");
						}
					} else {
						console.log(result.errorMessage);
						Clui.alert(result.errorMessage);
					}
				})
			}
		},
		
		TroublePackageReplyCancel : function() {
			dialogs.close();
		}
	};
	
	//点击事件
	var eventMap = {
		'#btnSave click' : events.saveTroublePackageReply,
		'#btnCancles click' : events.TroublePackageReplyCancel,
	}
	
	Utils.fireEvent(eventMap);
	
	//根据处理状态变色  
  	window.doDisposeState = function(otr, dataset) {
		var state = dataset.getFieldValue('state');
		var jqTr = $(otr);
		if(state == 0){
			jqTr.addClass("pro-undeal");
			jqTr.removeClass("pro-dealing");
			jqTr.removeClass("pro-dealed");
		}else if(state == 1){
			//处理中处理结果不显示内容
			dsTroublePackage.setFieldValue('handleResult',null);
			jqTr.addClass("pro-dealing");
			jqTr.removeClass("pro-undeal");
			jqTr.removeClass("pro-dealed");
		}else if(state == 2){
			jqTr.addClass("pro-dealed");
			jqTr.removeClass("pro-dealing");
			jqTr.removeClass("pro-undeal");
		}
    }
	
	//操作
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var update = document.createElement("a");
				update.innerHTML = '修改';
				update.href = 'javascript:void(0);';
				update.onclick=function(){
	            	window.setTimeout(function(){DataSet.showPage('','','','',1);}, 1);
	            }
	            var dlt = document.createElement("a");
	            dlt.innerHTML = '删除';
	            dlt.href = 'javascript:void(0);';
	            dlt.onclick=function(){
	            	window.setTimeout(function(){DataSet.showPage('','','','',2);}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(update);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(dlt);
			}
		};
	
	// 带有特殊列表格，如编辑图标等
	childFldCfg = { type: "DBTable", dataset: "troublepackage",onFillRow: doDisposeState,onlySpecifiedCol: true, rowHeight:28,
		columns: [{ field: "wayBillEditAction" },{ field: "wayBillDetailAction" },
		          {cellRender: commandCellRender,width:80,label:'操作'},
		          { field: "wayBillNo" },{ field: "state" }, { field: "receiveBranchCode" },
		          { field: "troubleTypeId" }, { field: "remark" }, { field: "handleResult" }, { field: "attachNameShow" }, 
		          { field: "senderCustomer" }, { field: "booker" }, { field: "bookBranchCode" }, 
		          { field: "bookTime" },{ field: "handleBranchCode" },{ field: "handleTime" },
		          { field: "handler" }]
	};
	
	//适应全屏
	Utils.autoPageSize(75);
	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});
