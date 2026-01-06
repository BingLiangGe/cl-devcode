/**
 * Title: backbillquery
 * Author: vincent.deng
 * Date: 2015-03-17
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		moment = require('moment'),
		DataSet = require("./backbillquery-ds");
	    DetailView = require('../waybill/waybilldetail');
	    
	var ENI = require('common').ENI;
	var menuId = Utils.request('menuId');
	var BizCommonUtils = require('bizcommon').bizutils;
	
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	
	//取得数据集
	var dsTable = DataSet.dsTable,		
		dsCriteria = DataSet.dsCriteria,
		dsBackBillSb = DataSet.dsBackBillSb,
		dsBackBillRb = DataSet.dsBackBillRb,
		dsBackBillSc = DataSet.dsBackBillSc,
		dsBackBillRc = DataSet.dsBackBillRc,
		dsBackBillBc = DataSet.dsBackBillBc,
		dsBackBillOp = DataSet.dsBackBillOp;
	
	
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('sendTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	setDefaultTime();

	
	// 初始化控件
	dsTable.queryUrl('/cl-restapi/backbill/query.do');
	
	//详情
	DataSet.showPage = function(){
		var wayBillNo = dsTable.getFieldValue('waybillNo');
		DetailView.showPage(wayBillNo, 1);
	};
	
	//弹出框绑定事件
	DataSet.showEditDialog=function(){
		var stowageno = dsTable.getFieldValue('stowageno');
		dsDialog.query({'stowageno':stowageno}).done(function(){
			dialog.show();			
		});
	};
	
	var staffId = null;
	var skipTextareaChange = false;
	dsCriteria.onFieldChange(function(fieldName, fieldValue){
		   //输入单号
	   	   if(!skipTextareaChange && fieldName == "billNo") {
	   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
	   			   Clui.show('单号最多输入500行数');
	   		   });
	   	   }
	   	   
	   	   // 判断时间跨度是否超过一个月
	       if(fieldName == "sendTime" && fieldValue != null) {
	    	   window.setTimeout(function(){
	    		   etd = dsCriteria.getFieldValue('sendTime',0).getTime();
	        	   eta = dsCriteria.getFieldValue('sendTime',1).getTime();
	        	   if((eta - etd)/(1000*60*60*24) > 31){
	    				Clui.show('寄件日期查询跨度不能超过一个月！');
	    				return false;
	    			}
	    	   }, 300);
	   	   }
	  });
	
	/**
	 * 事件组
	 */
	var events = {
		queryForm : function() {
			if(dsCriteria.confirm()) {
				$("body").showLoading();
				var callBack = dsTable.query(dsCriteria.getRecord())
				if(callBack){
					callBack.done(function(result){
						$("body").hideLoading();
						if(result.main.length==0){	//说明没有查询到数据，给出提示信息
							Clui.show('无查询记录，请重新输入查询条件');
						}
					});
					callBack.fail(function(){
						$("body").hideLoading();
					});
				}else{
					$("body").hideLoading();
				}
				
			}
		},
	    
		//回单信息导出
		exports: function(){
			dsTable.iterate(function(){
			 	this.getField('attachNameShow').visible(false);
			 	this.getField('attachName').visible(true);
			}); 	
			
			var fileName = '回单信息.xlsx', data = dsTable.exportCsv(true, true);
			
			dsTable.iterate(function(){
			 	this.getField('attachNameShow').visible(true);
			 	this.getField('attachName').visible(false);
			}); 
			ENI.exports(data, fileName);	
		},
		
		//清空
		criteriaCancel : function() {
			//查询条件清空			
				dsCriteria.dataList(null);
				//设置默认时间为当天00：00:00；
				var etd = new Date();
				etd.setHours(0);
				etd.setMinutes(0);
				etd.setSeconds(0);
				dsCriteria.setFieldValue('sendTime', etd, 0);
				//设置默认时间为当天23：59:59；
				var eta = new Date();
				eta.setHours(23);
				eta.setMinutes(59);
				eta.setSeconds(59);
				dsCriteria.setFieldValue('sendTime', eta, 1);
		}		
	};
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryForm, actionCode: 'backbill_query'},
		{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'backbill_query'},
		{selector: '#btnExports', evt:'click', func:events.exports, actionCode: 'backbill_query'},
		{selector: '#btnWayBillGoodsExports', evt:'click', func:events.dsDialogExports, actionCode: 'backbill_query'}
	];
	BizCommonUtils.createAction('backbillquery_menu', actions);
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	// 目的地按编码及名称搜索
	window.doGetDestinationFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};
	function setDefaultTime(){
		//设置默认时间为当天00：00:00；
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		dsCriteria.setFieldValue('sendTime', etd, 0);
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsCriteria.setFieldValue('sendTime', eta, 1);
	}
	
	window.previewImage = function(obj){
		var url = obj.getAttribute('data-href');
		//判断url是否为文件名称
		if (!Utils.isUrl(url)) {
			url = Utils.getImageURL(Utils.getUser(), url);
		}
			Clui.previewImage(url);
	}
	
	 //适应全屏
	Utils.autoPageSize(170);
    
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});