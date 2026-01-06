/**
 * Title: sendepaycashconfirm
 * Author: Terry.Zhong
 * Date: 2015-04-16
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./cashadd-ds'),
		Cache = require("bizcommon").bizcache;//引入缓存包
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	// 取得各个数据集
	var dsUser = DataSet.dsUser,
	    dsStaff = DataSet.dsStaff,
		dsCriteria  = DataSet.dsCriteria,
		dsCashInOut = DataSet.dsCashInOut;
	
	var branchCode = user.branchCode;
	
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	var saveUrl = '/cl-restapi/cashinout/save.do';
	var queryUrl = '/cl-restapi/cashinout/query.do';
	dsCashInOut.queryUrl(queryUrl);
	dsCashInOut.submitUrl(saveUrl);
	dsCashInOut.recordClass('com.chenlai.cloud.tms.cashinoutconfirm.CashInoutConfirm');
	dsCashInOut.readOnly(true);
	
	// 操作员数据集
	dsUser.queryUrl(selectUrl);
	dsUser.query({bocode:'pub_user'});
	
	// 经手人数据集
	//dsStaff.queryUrl(selectUrl);
	//dsStaff.query({bocode:'pub_staff'});
	//员工信息数据集
	Cache.queryData('pub_staff').done(function(data){
		if(data){
			dsStaff.dataList(data);
			dsStaff.fixedFilter('[branchCode]=="' + branchCode + '"');
			dsStaff.filtered(true);
		}
	});
	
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
					
					$('body').showLoading();
					dsCashInOut.query(dsCriteria.getRecord()).done(function(){
						$('body').hideLoading();
					});
					
					dsCashInOut.readOnly(true);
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
		},
		
		addCash : function(){
			//判断有没有记录
			if(dsCashInOut._dataList != null){
				//判断记录里有没有未提交的
				for(key in dsCashInOut._dataList){
					if(typeof(dsCashInOut._dataList[key].tenantId) == 'undefined'){
						Clui.show('请先提交数据再新增！');
						return;
					}
				}
			}
			
			dsCashInOut.insertRecord();
			dsCashInOut.readOnly(false);
			dsCashInOut.focusEditControl('costItem');
			dsCashInOut.setFieldValue('createTime',new Date());
		},
		
		submitCash : function(){
			$('body').showLoading();
			dsCashInOut.submit().done(function(data){
				$('body').hideLoading();
				 if(!data) { 
				        return;
				    }
				events.queryCash();
				Clui.alert(data.errorMessage);
			});
		}
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryCash, actionCode: 'query'},
		{selector: '#btnCancle', evt:'click', func:events.cancelCriteria, actionCode: 'query'},
		{selector: '#btnAdd', evt:'click', func:events.addCash, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:events.submitCash, actionCode: 'edit'},
	];
	
	BizCommonUtils.createAction('fin_pettycashbook_edit', actions);
	        	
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
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

	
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
