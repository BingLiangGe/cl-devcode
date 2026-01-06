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
		BizCommonUtils = require("bizcommon").bizutils,
		Clui = require("clui"),
		DataSet = require("./backbillquery-ds"),
		DetailView = require('../order/orderdetail');
	var ENI = require('common').ENI;
	var menuId = Utils.request('menuId');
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
	dsCriteria.getField('orderTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	setDefaultTime();
	
	// 初始化控件
	dsTable.queryUrl('/cl-restapi/backbill/query.do');
	
	//详情
	DataSet.showPage = function(){
	var orderNo = dsTable.getFieldValue('orderNo');
		DetailView.showPage(orderNo, 1);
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
	   			 Clui.show('单号最多输入1000行数');
	   		   },1000);
	   	   }
	   	   
	   	   // 判断时间跨度是否超过一个月
	       if(fieldName == "orderTime" && fieldValue != null) {
	    	   window.setTimeout(function(){
	    		   etd = dsCriteria.getFieldValue('orderTime',0).getTime();
	        	   eta = dsCriteria.getFieldValue('orderTime',1).getTime();
	        	   if((eta - etd)/(1000*60*60*24) > 31){
	    				Clui.show('订单时间查询跨度不能超过一个月！');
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
				etd = dsCriteria.getFieldValue('orderTime',0).getTime();
        	    eta = dsCriteria.getFieldValue('orderTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('订单时间查询跨度不能超过一个月！');
					return false;
				}
				$('body').showLoading();
				dsTable.query(dsCriteria.getRecord()).done(function(result){
					if(result.main.length==0){	//说明没有查询到数据，给出提示信息
						Clui.show('无查询记录，请重新输入查询条件');
					}
					$('body').hideLoading();
				});
			}
		},
	    
		//回单信息导出
		exports: function(){
			var fileName = '回单信息.xlsx', data = dsTable.exportCsv(true, true);
			data = removeHTMLTag(data);//用正则表达式去除a标签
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
			dsCriteria.setFieldValue('orderTime', etd, 0);
			//设置默认时间为当天23：59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('orderTime', eta, 1);
		}		
	};
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryForm, actionCode: 'backbill_query'},
		{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'backbill_query'},
		{selector: '#btnExports', evt:'click', func:events.exports, actionCode: 'backbill_query'},
		{selector: '#btnWayBillGoodsExports', evt:'click', func:events.dsDialogExports, actionCode: 'backbill_query'}
	];
	BizCommonUtils.createAction('d_backbillquery_menu', actions);
	
	//去除回单附件的a标签和相关没用的字符
	function removeHTMLTag(str) {  
        str = str.replace(/<\/?[^>]*>/g,''); //去除HTML tag  
        str = str.replace(/[ | ]* /g,' '); //去除行尾空白  
        str=str.replace(/ /ig,'');//去掉   
        return str;  
	}
	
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
		dsCriteria.setFieldValue('orderTime', etd, 0);
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsCriteria.setFieldValue('orderTime', eta, 1);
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