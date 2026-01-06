/**
 * Title: Dispose TroublePackage
 * Author: Lance.Lin
 * Date: 2015-03-12
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./troublepackagedispose-ds'),
		Cache = require("bizcommon").bizcache;//引入缓存包
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	// 取得各个数据集
	var dsTroublePackage = DataSet.dsTroublePackage,
		dsCriteria = DataSet.dsCriteria,
		dsTrouble = DataSet.dsTrouble,
		dsBranch = DataSet.dsBranch,
		dsTroubleTypeId = DataSet.dsTroubleTypeId,
		userds = DataSet.userds,
		dsReply = DataSet.dsReply,
		dsReplyWindow = DataSet.dsReplyWindow,
		dsReplyer = DataSet.dsReplyer,
		dsDispose = DataSet.dsDispose;
	
	var user = Utils.getUser();
	
	//得到当前处理人编号
	var userId = user.userId;
	//得到当前处理网点编号
	var branchCode = user.branchCode;
	
		// 问题件登记数据集
	 	dsTroublePackage.queryUrl('/cl-restapi/troublepackage/querytrouble.do');
	 	dsTroublePackage.submitUrl('/cl-restapi/troublepackage/save.do');
		dsTroublePackage.recordClass('com.chenlai.cloud.tms.waybill.TroublePackage');
		
		
		//接收网点数据集   登记网点数据集   处理网点数据集  回复网点数据集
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
		dsCriteria.setFieldValue('state', '0');
		
		var skipTextareaChange = false;
		dsCriteria.onFieldChange(function(fieldName, fieldValue){
	   	   if(!skipTextareaChange && fieldName == "wayBillNo") {
	   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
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
					dsCriteria.setFieldValue("queryType","1");//问题件处理的查询状态为1
					$('body').showLoading();
					dsTroublePackage.query(dsCriteria.getRecord());
					$('body').hideLoading();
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
			dsCriteria.setFieldValue('state', '0');
		},
		
		saveTroublePackage : function(){
			//获取当前行的处理状态
			var state = DataSet.dsTroublePackage.getFieldValue('state');
			var handleResult = DataSet.dsTroublePackage.getFieldValue('handleResult');
			var wayBillNo = DataSet.dsTroublePackage.getFieldValue('wayBillNo');
			if(state == 0 || state == 1 || state == 2 && handleResult != null){
				dsTroublePackage.submit().done(function(data) {
					   if(!data) { 
					        return;
					    }
					Clui.alert(data.errorMessage);
					if (data && data.main) {
						// 处理运单
					    var rule = {
					        condition: '1==1',
					        rules:[
					        {field: 'handleResult', meta: {readOnly: true}},
					        {field: 'state', meta: {readOnly: true}}
					        ]
					    };
					    dsTroublePackage.contextRules([rule]);
					    dsTroublePackage.enableContextRule();
					}
				});
			}else if(wayBillNo != null){
				Clui.alert("请输入处理结果！");
			}else{
				Clui.alert("无数据可提交！");
			}
		},
		
		CancelDispose : function() {
			dsTroublePackage.cancel();
		}
	};
	
	//点击事件
//	var eventMap = {
//		'#btnSearch click' : events.queryTroublePackage,
//		'#btnCancel click' : events.criteriaCancel,
//		'#btnSave click' : events.saveTroublePackage,
//		'#btnDispose click' : events.CancelDispose,
//	}
//	
//	
//	
//	//启用事件
//	Utils.fireEvent(eventMap);
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.queryTroublePackage, actionCode: 'query'},
	            	{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
	            	{selector: '#btnSave', evt:'click', func:events.saveTroublePackage, actionCode: 'query'},	
	            	{selector: '#btnDispose', evt:'click', func:events.CancelDispose, actionCode: 'query'},
	            ];

	BizCommonUtils.createAction('wb_troublepackage_dispose', actions);

	//创建回复信息弹出窗
	var dialog = Clui.createDialog({
		title : '回复信息',
		contentId : 'dialogContent',
		width: 850,
        height: 460,
		buttons:[]
	});

	//弹出框
	DataSet.showPage = function(wayBillNo,state,troubleTypeId,troublePackageId,action){
		if(action == 1){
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
			//设置默认值
			dsTroublePackage.setFieldValue('handleBranchCode', branchCode);
			dsTroublePackage.setFieldValue('handler',userId);
			dsTroublePackage.setFieldValue('reduce',1);//让后台做判断是否是处理页面
			date = new Date();
			dsTroublePackage.setFieldValue('handleTime', date);	
			if(state != 2){
				window.setTimeout(function(){
					// 处理运单
				    var rule = {
					        condition: '1==1',
					        rules:[
					        {field: 'handleResult', meta: {readOnly: false}},
					        {field: 'state', meta: {readOnly: false}}
					        ]
					  	};
					    dsTroublePackage.contextRules([rule]);
					    dsTroublePackage.enableContextRule();}, 100);
			}else{
				Clui.alert("此记录不可以再处理！");
			}
		}
	}
	

	// 表格行选中时间
  	var func = jslet.debounce(doRowSelect, 10);
  	DataSet.dsTroublePackage.datasetListener(function(eventType, dataset) {
  		 if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
  			func.call();
  		 }
  	});
	
  	function doRowSelect(){
  		// 处理运单
	    var rule = {
	        condition: '1==1',
	        rules:[
	        {field: 'handleResult', meta: {readOnly: true}},
	        {field: 'state', meta: {readOnly: true}}
	        ]
	    };
	    dsTroublePackage.contextRules([rule]);
	    dsTroublePackage.enableContextRule();
  	}
  	
  	//根据处理状态变色  
  	window.doDisposeState = function(otr, dataset) {
		var state = dataset.getFieldValue('state');
		var jqTr = $(otr);
		if(state == 0){
			jqTr.addClass("pro-undeal");
			jqTr.removeClass("pro-dealing");
			jqTr.removeClass("pro-dealed");
		}else if(state == 1){
			jqTr.addClass("pro-dealing");
			jqTr.removeClass("pro-undeal");
			jqTr.removeClass("pro-dealed");
		}else if(state == 2){
			jqTr.addClass("pro-dealed");
			jqTr.removeClass("pro-dealing");
			jqTr.removeClass("pro-undeal");
		}
    }
  	
	window.previewImage = function(obj){
		var url = obj.getAttribute('data-href');
		
		//判断url是否为文件名称
		if (!Utils.isUrl(url)) {
			url = Utils.getImageURL(Utils.getUser(), url);
		}
			Clui.previewImage(url);
	}
	
  	Utils.autoPageSize(245);

	// 展示jslet控件效果
  	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
