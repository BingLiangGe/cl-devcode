/**
 * Title: goodspayment  
 * Author: arvin.yang
 * Date: 2015-08-21
 * 客户货款结算
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$");
	var jslet = require("jslet-ui");
	var Utils = require("common").utils;
	var Clui = require("clui");
	var Cache = require("bizcommon").bizcache;
	var DataSet = require("./goodspayment-ds");
	var AreaDs =require("area-common-ds");
	var CommonDs =require("order-common-ds");
	var ENI = require('common').ENI;

	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	
	var orderDs = DataSet.dsGoodsPayment;
	var criteriaDs  = DataSet.dsQueryCriteria;
	//初始化表格
	orderDs.recordClass('com.chenlai.cloud.dms.order.entity.Order');
	orderDs.submitUrl('/cl-restapi/finance/savegoodspayment.do');
	orderDs.queryUrl('/cl-restapi/finance/queryorder.do');
	
	//初始化查询条件
	var initCriteria = function(){
		var datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		var dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		criteriaDs.setFieldValue('queryTimes', datestart, 0);
		criteriaDs.setFieldValue('queryTimes', dateend, 1);
		criteriaDs.setFieldValue('timeType', 1);
	}
	initCriteria();
					
	//日期验证
	criteriaDs.onFieldChange(function(fieldName, fieldValue) {
		if( fieldName == "orderNos") {
			BizCommonUtils.limitTextAreaLines(criteriaDs,fieldName,false,function(){
	   			   Clui.show('单号最多输入1000行数');
	   		  },1000);
	   	 };
		 if ( fieldName == "queryTimes" && fieldValue != null) {
			 window.setTimeout(function(){
	    		   verificationTime();
	    	   }, 300);
		 }
	});
	//日期验证
	function verificationTime(){
		var etd = criteriaDs.getFieldValue('queryTimes',0).getTime();
		var eta = criteriaDs.getFieldValue('queryTimes',1).getTime();
		if((eta - etd)/(1000*60*60*24) > 31){
			Clui.show('订单日期查询跨度不能超过一个月！');
			return false;
		}
	}
	
	var events = {
		/**
		 * 查询
		 */
		doQuery: function(){
			//判断查询条件是否合法
			if(criteriaDs.confirm()) {	
				//日期验证
				verificationTime();
				//查询
				$('body').showLoading();
				orderDs.query(criteriaDs.getRecord()).done(function(data){
					if(data){
						orderDs.iterate(function(){
							//货款状态 ，未登记情况下可以编辑货款，其他状态不可以编辑货款
							var collectState = this.getFieldValue("collectState");
							if(collectState){
								this.getField("paymentGoods").readOnly(true);
								this.getField("paymentCurrencyId").readOnly(true);
								this.getField("payMethod").readOnly(true);
							}else{
								this.getField("paymentGoods").readOnly(false);
								this.getField("paymentCurrencyId").readOnly(false);
								this.getField("payMethod").readOnly(false);
							}
						});
					}
					$('body').hideLoading();
				});
			}
		},
		/**
		 * 清除
		 */
		doCancel: function(){
			criteriaDs.dataList(null);			
			initCriteria();
			
		},
		/**
		 *保存
		 */
		doSubmit: function(){
			$('body').showLoading();
			orderDs.submit().done(function(data){
				if(data){
					Clui.alert("保存数据成功.");
				}
				$('body').hideLoading();
			})
		},
		/**
		 * 导出
		 */
		dataExport: function(){
			var rows = orderDs.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
		    var fileName = '客户货款结算.xlsx', data = orderDs.exportCsv(true, true);
		    ENI.exports(data, fileName);
		},
		/**
		 * 已返客户
		 */
		doBack : function(){
			orderDs.iterate(function(){
				var isSelected = this.selected();
				if(isSelected){
					orderDs.setFieldValue("paymentGoodsState",1); // 设置甲方货款状态 已返客户
				}
				this.confirm();
			});
		}
	};
	
	var actions =  [
		{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: 'query'},
		{selector: '#btnClear', evt:'click', func:events.doCancel, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.dataExport, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:events.doSubmit, actionCode: 'edit'},
		{selector: '#btnBack', evt:'click', func:events.doBack, actionCode: 'edit'}
	];
	Utils.autoPageSize(130);
	BizCommonUtils.createAction('d_goodspayment', actions);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});
