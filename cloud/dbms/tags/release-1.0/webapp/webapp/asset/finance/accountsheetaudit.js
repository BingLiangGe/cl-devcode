/**
 * Title: 网点账务对账
 * Author: Lance.Lin
 * Date: 2015-08-25
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Utils = require("common").utils,
	Clui = require("clui"),
	AreaDs =require("area-common-ds"),
	DataSet = require("./accountsheetaudit-ds");

	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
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
	accountSheetCriteria.getField('etd').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	accountSheetCriteria.insertRecord();
	accountSheetCriteria.setFieldValue('etd', datestart, 0);
	accountSheetCriteria.setFieldValue('etd', dateend, 1);
	
	//定义连接地址
	var updateaudit = '/cl-restapi/accountsheet/updatebyorderno.do';
	var accountSheetDs = DataSet.accountSheetDs;
	accountSheetDs.recordClass('com.chenlai.cloud.dms.accountsheet.entity.AccountSheet');
	accountSheetDs.queryUrl('/cl-restapi/accountsheet/query.do');
	
	//单号输入行数
	var skipTextareaChange = false;
	accountSheetCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "orderNos") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(accountSheetCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   }
    });
	
	var events = {
			
		//查询方法
		doAccountQuery:function(){
			if(accountSheetCriteria.confirm() && verificationTime()) {
				$('body').showLoading();
				accountSheetDs.query(accountSheetCriteria.getRecord()).done(function(result){
					$('body').hideLoading();
				});
			}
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
			accountSheetCriteria.setFieldValue('etd', datestart, 0);
			accountSheetCriteria.setFieldValue('etd', dateend, 1);
		},
		
		//确认方法
		doAccountUpdate: function(){
			//判断是否选择了数据
			if(accountSheetDs.selectedRecords() == null){
				Clui.alert('没有可确认的数据！', null, 'warning');
			}else if(accountSheetDs.selectedRecords() == 0){
				Clui.alert('请选择确认的数据！', null, 'warning');
			}else{
				DataSet.showConfirmAudit();
			}
		},
		
		//导出方法
		doTableExports: function(){
			var accountSheet = accountSheetDs.dataList();
			if(!accountSheet || accountSheet.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '派件网点对账查询.csv', data = accountSheetDs.exportCsv(true, true);
		}
	};
	
	//确认
	DataSet.showConfirmAudit = function(){
		Clui.confirm('您确认要通过确认吗?',function(){
			$('body').showLoading();
			accountSheetDs.submitSelected(updateaudit).done(function(){
				//设置已确认状态
				accountSheetCriteria.setFieldValue('confirmState','1');
				Clui.alert('确认成功！');
				$('body').hideLoading();
			});
		});
	};
	
	//客户网点搜索
	window.filterCustomer = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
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
		{selector: '#btnAccountUpdate', evt:'click', func:events.doAccountUpdate, actionCode: 'edit'},
		{selector: '#btnAccountExport', evt:'click', func:events.doTableExports, actionCode: 'edit'},
	];
	
	BizCommonUtils.createAction('d_fin_accountsheetfind', actions);
	
	accountSheetCriteria.onFieldChange(function(fieldName, fieldValue){
		   if(fieldName == "orderNos") {
			   BizCommonUtils.limitTextAreaLines(accountSheetCriteria,fieldName,false,function(){
	   			   Clui.show('单号最多输入1000行数');
	   		  },1000);
		   };
	   	   // 判断时间跨度是否超过一个月
	       if(fieldName == "etd" && fieldValue != null) {
	    	   window.setTimeout(function(){
	    		   verificationTime();
	    	   }, 300);
	   	   }
	  });
	
	//时间验证
	function verificationTime(){
		datestart = accountSheetCriteria.getFieldValue('etd',0).getTime();
		dateend = accountSheetCriteria.getFieldValue('etd',1).getTime();
		if((dateend - datestart)/(1000*60*60*24) > 31){
			Clui.show('日期查询跨度不能超过一个月！');
			return false;
		}
		return true;
	}
	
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
    
    //***********************************************************************************ebms所用的控制功能开始
    //切换更换字段名称
  	if (user.tenantId === 58) {
  		//每选择一次清除数据
  		accountSheetDs.dataList(null);
  		accountSheetDs.getField('senderBranch').visible(true);
  		accountSheetDs.getField('arTransferFee').visible(true);
  		accountSheetDs.getField('premium').visible(true);
  		accountSheetDs.getField('insureMoney').visible(true);
  		accountSheetDs.getField('waybillNo').visible(true);
  		accountSheetDs.getField('orderNo').visible(false); 
  		accountSheetDs.getField('receiverStreet').visible(false);
  		accountSheetDs.getField('receiverDistrict').visible(false);
  		accountSheetDs.getField('weight').label('运单重量(kg)');
  		accountSheetDs.getField('orderTime').label('运单时间');
  		accountSheetCriteria.getField('orderNos').label('运单编号');
  	}
    //***********************************************************************************ebms所用的控制功能结束	
	        	
	Utils.autoPageSize(100);

	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});
