/**
 * Title: 网点对账查询
 * Author: Lance.Lin
 * Date: 2015-08-25
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Clui = require("clui"),
		DataSet = require("./accountsheetfind-ds");
	
	var ENI = require('common').ENI;
	var Utils = require("common").utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	
	var BizCommonUtils = require("bizcommon").bizutils;
	
	//引入菜单切换
	var cutTab = 0;
	Clui.createTabPanel({
		tabs : '.clui-tab-item',
	}).done(function(tabPanel){
		tabPanel.changeTab = function(n){
			cutTab = n;
			//每选择一次清除数据
			accountSheetDs.dataList(null);
			//cutTab == 0时切换到寄件 cutTab == 1时切换到派件
			if(cutTab == 0){
				setTableColVisible(['preSiteCode','preSiteCenter','arTransferFee','arCollectFee','arGoodsPaymentFee','arOtherFee']);
			}
			else if(cutTab == 1){
				accountSheetCriteria.setFieldValue('senderBranch','');
				setTableColVisible(['nextSiteCode','nextSiteCenter','apDeliveryFee','apOtherFee']);
			}
		}
	});
	
	// 显示visibleField字段，其余全部隐藏
	function setTableColVisible(visibleFieldArr){
		var arr = ['preSiteCode','preSiteCenter','nextSiteCode','nextSiteCenter','arTransferFee','arCollectFee',
		           'arGoodsPaymentFee','arOtherFee','apDeliveryFee','apOtherFee'];
		for(var i=0,len=arr.length;i<len;i++) {
			var key = arr[i];
			var isIn = false;
			for(var j=0,leng=visibleFieldArr.length;j<leng;j++) {
				var target = visibleFieldArr[j];
				if(key == target){
					isIn = true;
				}
			}
			if(isIn){
				accountSheetDs.getField(key).visible(true);
			}else{
				accountSheetDs.getField(key).visible(false);
			}
		}
		 jslet.ui.rebindControl(document.getElementById('accountSheetTbl'));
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
	var accountSheetCriteria = DataSet.accountSheetCriteria;
	accountSheetCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	accountSheetCriteria.insertRecord();
	accountSheetCriteria.setFieldValue('createTime', datestart, 0);
	accountSheetCriteria.setFieldValue('createTime', dateend, 1);
	
	
	
	var accountSheetDs = DataSet.accountSheetDs;
	accountSheetDs.recordClass('com.chenlai.cloud.tms.accountsheet.AccountSheet');
	accountSheetDs.queryUrl('/cl-restapi/accountsheet/query.do');
	
	
	var isSettlementCenter = user.isSettlementCenter;
	if(isSettlementCenter == 1){
		$("#btnSave").attr('disabled',true);
		$("#btnCancel").attr('disabled',true);
	}
	
	
	//单号输入行数
	var skipTextareaChange = false;
	accountSheetCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "waybillNos") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(accountSheetCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   }
    });
	
	var events = {
			
		//查询方法
		doAccountQuery:function(){
			accountSheetCriteria.setFieldValue('branchQuery','1');
			if(cutTab == 0){
				accountSheetCriteria.setFieldValue('senderBranch',user.branchCode);
				accountSheetCriteria.setFieldValue('nextSiteCode','');
			} else if(cutTab == 1){
				accountSheetCriteria.setFieldValue('nextSiteCode',user.branchCode);
			}
			
			$('body').showLoading();
			accountSheetDs.query(accountSheetCriteria.getRecord()).done(function(){
				$('body').hideLoading();
			});
		},
		
		// 查询条件清空方法
		doCriteriaClear:function(){
			accountSheetCriteria.cancel();
			accountSheetCriteria.insertRecord();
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
			accountSheetCriteria.setFieldValue('createTime', datestart, 0);
			accountSheetCriteria.setFieldValue('createTime', dateend, 1);
		},
		
		//确认方法
		doAccountUpdate: function(){
			
			if(accountSheetDs.selectedRecords() == null || accountSheetDs.selectedRecords().length==0){
				 Clui.show('请选择数据!');
				 return;
			 }
			$('body').showLoading();
			accountSheetDs.submitSelected('/cl-restapi/accountsheet/confirm.do').done(function(data){
				$('body').hideLoading();
				if(!data) {return;}
				if(data.extraInfo.success){
					Clui.show(data.extraInfo.success);
				}
			}).fail(function(){
				$('body').hideLoading();
				if(!data) {return;}
			});
		},
		
		//导出方法
		doTableExports: function(){
			var accountSheet = accountSheetDs.dataList();
			if(!accountSheet || accountSheet.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName;
			if(cutTab == 0){
				fileName = '寄件网点对账查询.xlsx';
			}else if(cutTab == 1){
				fileName = '派件网点对账查询.xlsx';
			}
			
			var data = accountSheetDs.exportCsv(true, true);
			data = data.replace(/true/g, '是').replace(/false/g, '否');
			ENI.exports(data, fileName);
		}
	};
	
	//寄件网点搜索
	window.filterBranch = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};	
	
	//目的地搜索
	window.filterDestination = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};
	
	var actions =  [
		{selector: '#btAccountQuery', evt:'click', func:events.doAccountQuery, actionCode: 'query'},
		{selector: '#btnAccountClear', evt:'click', func:events.doCriteriaClear, actionCode: 'query'},
		{selector: '#btnAccountConfirm', evt:'click', func:events.doAccountUpdate, actionCode: 'query'},
		{selector: '#btnAccountExport', evt:'click', func:events.doTableExports, actionCode: 'query'},
	];
	
	BizCommonUtils.createAction('fin_accountsheetfind', actions);
	
	 //根据确认状态变色  确认状态 0：未确认 1：已确认 
	window.doConfirmState = function(otr, dataset) {
		var confirmState = dataset.getFieldValue('confirmState');
		var jqTr = $(otr);
		if(confirmState == 0){
			jqTr.addClass("pro-dealing");
			jqTr.removeClass("pro-undeal");
		}else if(confirmState == 1){
			jqTr.addClass("pro-undeal");
			jqTr.removeClass("pro-dealing");
		}
    };
	        	
	Utils.autoPageSize(140);

	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});
