/**
 * Title: sendepaycashconfirm
 * Author: Terry.Zhong
 * Date: 2015-04-16
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('utils'),
		Clui = require('clui'),
		DataSet = require('./cashadd-ds');
	
	// 取得各个数据集
	var dsUser = DataSet.dsUser,
	    dsStaff = DataSet.dsStaff,
		dsCriteria  = DataSet.dsCriteria,
		dsCashInOut = DataSet.dsCashInOut;
	
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	var saveUrl = '/cl-restapi/cashinout/save.do';
	var queryUrl = '/cl-restapi/cashinout/query.do';
	dsCashInOut.queryUrl(queryUrl);
	dsCashInOut.submitUrl(saveUrl);
	dsCashInOut.recordClass('com.chenlai.cloud.tms.cashinoutconfirm.CashInoutConfirm');
	
	// 操作员数据集
	dsUser.queryUrl(selectUrl);
	dsUser.query({bocode:'pub_user'});
	
	// 经手人数据集
	dsStaff.queryUrl(selectUrl);
	dsStaff.query({bocode:'pub_staff'});
	
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);

	//设置默认时间为当天00:00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsCriteria.setFieldValue('createTime', etd, 0);
	
	//设置默认时间为当天23:59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsCriteria.setFieldValue('createTime', eta, 1);
	
	/**
	 * 事件组
	 */
	var events = {
		queryCash : function() {
			if(dsCriteria.confirm()) {
				etd = dsCriteria.getFieldValue('createTime',0).getTime();
				eta = dsCriteria.getFieldValue('createTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('下单时间查询跨度不能超过一个月！');
					return false;
				}else{
					dsCriteria.setFieldValue("confirmType", 8);
					dsCashInOut.query(dsCriteria.getRecord());
				}
			}
		},
		
		cancelCriteria : function() {
			dsCriteria.dataList(null);
			
			//设置默认时间为当天00:00:00；
			var etd = new Date();
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			dsCriteria.setFieldValue('createTime', etd, 0);
			
			//设置默认时间为当天23:59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('createTime', eta, 1);
			dsCriteria.setFieldValue('prepaidAuditState', '0');
		},
		
		addCash : function(){
			dsCashInOut.insertRecord();
		},
		
		submitCash : function(){
			dsCashInOut.submit().done(function(data){
				Clui.alert(data.errorMessage);
			});
		}
	};
	
	//点击事件
	var eventMap = {
		'#btnSearch click' : events.queryCash,
		'#btnCancle click' : events.cancelCriteria,
		'#btnAdd click' : events.addCash,
		'#btnSave click' : events.submitCash
	}
	Utils.fireEvent(eventMap);
	
	/**
	 * [F1:112],[F2:113],[F3:114],[F4:115],[F5:116],[F6:117]
	 * [F7:118],[F8:119],[F9:120],[F10:121],[F11:122],[F12:123]
	 */
    var keyMap = {
    	'118': function(){
    		events.submitCash();
    	}
    };
	Utils.fireKeyEvent(keyMap);
	
	// 展示jslet控件效果
	jslet.ui.install(null, parent.globalModule.pageDone);
	
	// 操作员按编码及名称搜索
	window.doGetUserFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'userCode';
		else return 'userName';
	};
	
	// 员工按编码及名称搜索
	window.doGetStaffFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'staffCode';
		else return 'staffName';
	};
});
