/**
 * Title: TroublePackage
 * Author: Lance.Lin
 * Date: 2015-03-12
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		DataSet = require('./troublepackage-ds'),
		Cache = require("bizcommon").bizcache;//引入缓存包
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var isWelcome = Utils.request("isWelcome");
	var accordion = parent.globalModule;
	var itemId = accordion.tabNav.getActivedItem().get('id');
	
	var BizCommonUtils = require("bizcommon").bizutils;
	
	// 取得各个数据集
	var dsTroublePackage = DataSet.dsTroublePackage,
		dsCriteria = DataSet.dsCriteria,
		dsTrouble = DataSet.dsTrouble,
		dsBranch = DataSet.dsBranch,
		dsTroubleTypeId = DataSet.dsTroubleTypeId,
		dsSenderCustomer = DataSet.dsSenderCustomer,
		userds = DataSet.userds,
		dsReply = DataSet.dsReply,
		dsReplyWindow = DataSet.dsReplyWindow,
		dsReplyer = DataSet.dsReplyer,
		dsDispose = DataSet.dsDispose,
		branchDs = DataSet.branchDs,
		dsBookBranchCode = DataSet.dsBookBranchCode;
	
	//用户信息
	var branchCode = user.branchCode,
		innerCode = user.innerCode;
	
		// 问题件登记数据集
	 	dsTroublePackage.queryUrl('/cl-restapi/troublepackage/querytrouble.do');
	 	dsTroublePackage.submitUrl('/cl-restapi/troublepackage/save.do');
		dsTroublePackage.recordClass('com.chenlai.cloud.dms.troublebill.entity.TroublePackage');
		
		//接收网点数据集   处理网点数据集  回复网点数据集
		Cache.queryData('pub_branch').done(function(data){
			if(data){
				DataSet.dsBranch.dataList(data);
			}
		});
		
		//问题件类型数据集
		Cache.queryData('pub_troubletype').done(function(data){
			if(data){
				DataSet.dsTroubleTypeId.dataList(data);
			}
		});
				
		//登记人数据集   处理人数据集
		Cache.queryData('pub_user').done(function(data){
			if(data){
				DataSet.userds.dataList(data);
			}
		});
		
		var branchs = [];
		//本网点及下属网点
		Cache.queryData("pub_branch").done(
				function(data){
					if(data){							
			    		DataSet.branchDs.dataList(data);
			    		var innerCode = DataSet.branchDs.lookup('branchCode', user.branchCode, 'innerCode');
			    		DataSet.branchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
			    		DataSet.branchDs.filtered(true);
			    		branchs = branchDs.filteredDataList();
			    	}
				});
		
		//登记网点数据集
		Cache.queryData('pub_branch').done(function(data){
			if(data){
				DataSet.dsBookBranchCode.dataList(data);
				DataSet.dsBookBranchCode.fixedFilter('like([innerCode], "' + innerCode + '%")');
				DataSet.dsBookBranchCode.filtered(true);
				//查询条件，寄件网点默认是用户所在网点
				//DataSet.dsCriteria.setFieldValue('bookBranchCode', branchCode);
			}
		});
		
		//回复人数据集
		Cache.queryData('pub_user').done(function(data){
			if(data){
				DataSet.dsReplyer.dataList(data);
			}
		});
		
		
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
   	   if(!skipTextareaChange && fieldName == "orderNo") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入1000行数');
   		   }, 1000);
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
	
	//欢迎页查询
	function queryWelcomeDetail(){
		if(isWelcome == 'true'){
			
			dsCriteria.dataList(null);
			//设置为当前时间的前一个月；
			var etm = new Date();
			etm.setHours(0);
			etm.setMinutes(0);
			etm.setSeconds(0);
			etm.setMonth(etm.getMonth()-1);
			
			dsCriteria.setFieldValue('bookTime',etm,0);
			dsCriteria.setFieldValue('bookTime',eta,1);
			//dsCriteria.setFieldValue('receiveBranchCode',user.branchCode);
			dsCriteria.setFieldValue('state','0');
			dsTroublePackage.query(dsCriteria.getRecord());
			dsCriteria.dataList(null);
			dsCriteria.setFieldValue('bookTime', etd, 0);
			dsCriteria.setFieldValue('bookTime', eta, 1);
		}
	}
	queryWelcomeDetail();
	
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
					$('body').showLoading();
					dsTroublePackage.query(dsCriteria.getRecord()).done(function(result){
						console.log(result);
						$('body').hideLoading();
					});
					//未处理处理结果不显示内容
					if(dsTroublePackage.dataList()!= null){ 
						var dataList = dsTroublePackage.dataList();
						for (var int = 0; int < dataList.length; int++) {
							if(dataList[int].state == 1 || dataList[int].state == 0){
								dataList[int].handleResult = null;
							}
						}
						dsTroublePackage.dataList(dataList); 
					}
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
			//dsCriteria.setFieldValue('bookBranchCode', branchCode);
		},
		
		deleteTroublePackage : function(){
			DataSet.showPage();
		},
		
		//save
		saveTroublePackageReply : function() {
			dsReplyWindow.submitUrl("/cl-restapi/troublepackage/insertreply.do");
			dsReplyWindow.recordClass('com.chenlai.cloud.dms.troublebill.entity.TroublePackageReply');
			dsReplyWindow.submit().done(function(data){
				   if(!data) { 
				        return;
				    }
				//t5000=回复保存失败！
				if(data.errorCode == "t5000"){
					Clui.alert(data.errorMessage);
				}else{
					var troublePackageId = DataSet.dsTroublePackage.getFieldValue('troublePackageId');
					dsReplyWindow.queryUrl('/cl-restapi/troublepackage/query.do?troublepackageid='+troublePackageId);
					dsReplyWindow.query();
				}
			});
		},
		
		TroublePackageReplyCancel : function() {
			dialogs.close();
		}
	};
		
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
	DataSet.showPage = function(orderNo,state,troubleTypeId,troublePackageId,action){
		if(action == 1){
			var orderNo = dsTroublePackage.getFieldValue('orderNo');
				troublePackageId = dsTroublePackage.getFieldValue('troublePackageId');
				//已处理的问题件不能修改
				var state = dsTroublePackage.getFieldValue('state');
				var bookBranchCode = dsTroublePackage.getFieldValue('bookBranchCode');
				//接收网点是本网点的不能删除
				var isModifly = 0
				for(var i in branchs){
					if(bookBranchCode===branchs[i].branchCode){
						isModifly++;
						break;
					}
				}
				if(isModifly == 0){
					Clui.show("本网点非此问题件登记网点，不能修改！","error");
					return false;
				}
				if(state == 2){
					Clui.alert("已处理，不能修改！");
					return false;
				}
			// 问题件登记
			accordion.openMenu({
				menuid: 100200,
				name: '问题件修改',
				url: '/dbms/view/troublebill/troublepackageadd.html?orderNo=' + orderNo +'&troublePackageId='+troublePackageId+'&itemId='+itemId+'&returnId='+1
			});
		}else if(action == 2){
			Clui.confirm('您确认删除吗?',function(){
				var state = dsTroublePackage.getFieldValue('state');
				var bookBranchCode = dsTroublePackage.getFieldValue('bookBranchCode');
				//接收网点是本网点的不能删除
				
				var isDelete = 0
				for(var i in branchs){
					if(bookBranchCode===branchs[i].branchCode){
						isDelete++;
						break;
					}
				}
				if(isDelete == 0){
					Clui.show("本网点非此问题件登记网点，不能删除！","error");
					return false;
				}
				//已处理的问题件不能删除
				if(state == 2){
					Clui.show("已处理，不能删除！","error");
					return false;
				}
				dsTroublePackage.deleteRecord();
				dsTroublePackage.submit().done(function(){
					Clui.alert("删除成功！",null,"success");
				});
			});
		}else if(action == 3){
			var data = [{
				orderNo: orderNo,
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
	
	var actions =  [{selector: '#btnSearch', evt:'click', func:events.queryTroublePackage, actionCode: 'query'},
	            	{selector: '#btnCancle', evt:'click', func:events.criteriaCancel, actionCode: 'query'},	  
	            	{selector: '#btnSave', evt:'click', func:events.saveTroublePackageReply, actionCode: 'edit'},
	            	{selector: '#btnCancles', evt:'click', func:events.TroublePackageReplyCancel, actionCode: 'query'},	  
	            	
	];
	BizCommonUtils.createAction('d_odr_troublepackage', actions);

	//根据处理状态变色  
  	window.doDisposeState = function(otr, dataset) {
		var state = dataset.getFieldValue('state');
		var jqTr = $(otr);
		if(state == 0){
			//未处理处理结果不显示内容
//			dsTroublePackage.setFieldValue('handleResult',null);
			jqTr.addClass("pro-undeal");
			jqTr.removeClass("pro-dealing");
			jqTr.removeClass("pro-dealed");
		}else if(state == 1){
			//处理中处理结果不显示内容
//			dsTroublePackage.setFieldValue('handleResult',null);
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
	            	window.setTimeout(function(){
	            		DataSet.showPage('','','','',1);}, 1);
	            }
	            var dlt = document.createElement("a");
	            dlt.innerHTML = '删除';
	            dlt.href = 'javascript:void(0);';
	            dlt.onclick=function(){
	            	window.setTimeout(function(){
	            		DataSet.showPage('','','','',2);}, 1);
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
		          { field: "orderNo" },{ field: "state" }, { field: "receiveBranchCode" },
		          { field: "troubleTypeId" }, { field: "remark" }, { field: "handleResult" }, { field: "attachNameShow" }, 
		          { field: "senderCustomer" }, { field: "booker" }, { field: "bookBranchCode" }, 
		          { field: "bookTime" },{ field: "handleBranchCode" },{ field: "handleTime" },
		          { field: "handler" }]
	};
	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	/**
	 * 客户按编码及名称搜索.
	 * 
	 * @param lkds 客户数据集
	 * @param inputValue 输入的字符
	 */
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerCode && 
					data[i].customerCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'customerCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerName && 
					data[i].customerName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'customerName';
		}
	};
	
	/**
	 * 用户按编码及名称搜索. 
	 * 
	 * @param lkds 客户数据集
	 * @param inputValue 输入的字符
	 */
	window.doGetUserFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].userCode && 
					data[i].userCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'userCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].userName && 
					data[i].userName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'userName';
		}
	};
	//显示图片
	window.previewImage = function(obj){
		var url = obj.getAttribute('data-href');
		//判断url是否为文件名称
		if (!Utils.isUrl(url)) {
			url = Utils.getImageURL(Utils.getUser(), url);
		}
			Clui.previewImage(url);
	}
	
	//适应全屏
	Utils.autoPageSize(125);
	window.setTimeout(function(){
		// 展示jslet控件效果
		jslet.ui.install(null,function(){
			parent.globalModule.pageDone(menuId);
		});	
	}, 50);
});
