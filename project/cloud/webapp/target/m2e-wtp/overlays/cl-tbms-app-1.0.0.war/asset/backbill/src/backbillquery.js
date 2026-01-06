/**
 * Title: backbillquery
 * Author: vincent.deng
 * Date: 2015-03-17
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("utils"),
		Clui = require("clui"),
		Filesystem = require('filesystem'),
		moment = require('moment'),
		DataSet = require("./backbillquery-ds");
	    DetailView = require('../../waybill/src/waybilldetail');
	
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
	
	/**
	 * 事件组
	 */
	var events = {
		queryForm : function() {
			dsTable.query(dsCriteria.getRecord()).done(function(result){
				if(result.main.length==0){	//说明没有查询到数据，给出提示信息
					Clui.show('无查询记录，请重新输入查询条件');
				}
			});
		},
	    
		//回单信息导出
		exports: function(){
			Filesystem.init();
		    Filesystem.done = function(root){
		    	var fileName = '回单信息.csv', data = dsTable.exportCsv(true, true);
		    	console.log(data);
		    	this.writeFile(fileName,data,'text/csv');
		    	var downUrl = root+'/'+fileName;
		    	Clui.exports(downUrl);
		    };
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
	
	var eventMap = {
		"#btnSearch click" : events.queryForm,
		"#btnCancel click" : events.criteriaCancel,
		'#btnExports click':events.exports,
		'#btnWayBillGoodsExports click':events.dsDialogExports
	};
	
	//启用事件
	Utils.fireEvent(eventMap);
	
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
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});