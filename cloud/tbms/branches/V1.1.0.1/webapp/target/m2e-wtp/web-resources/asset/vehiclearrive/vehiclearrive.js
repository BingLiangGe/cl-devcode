/**
 * Title: vehiclearrive
 * Author: henry.liu
 * Date: 2015-01-28
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./vehiclearrive-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
	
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
	
    var dsVheicleArrive = DataSet.dsVehicleArrive;
    var dsCriteria = DataSet.dsDataCriteria;
    
    // 初始化控件
    dsVheicleArrive.dataList(null);
    dsVheicleArrive.queryUrl('/cl-restapi/vehiclearrive/query.do');
    dsVheicleArrive.submitUrl('/cl-restapi/vehiclearrive/confirm.do');
	dsVheicleArrive.recordClass('com.chenlai.cloud.tms.arrive.vehiclearrive.VehicleArriveDetail');
	
	dsCriteria.getField('timeQuery').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsCriteria.insertRecord();
	dsCriteria.setFieldValue('timeQuery', datestart, 0);
	dsCriteria.setFieldValue('timeQuery', dateend, 1);
	
	//到车时间确认
	DataSet.showConfirmPage = function(){
		dsCriteria.getField('arrivalTime').dataRange({'min':dsVheicleArrive.getFieldValue('etd')});
		dsCriteria.setFieldValue('arrivalTime',new Date());
        dialog.show();
	}
	
	var skipTextareaChange = false;
	dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "stowageNo") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('配载单最多输入500行');
   		   });
   	   }
    });
	
	/**
	 * 事件组
	 */
	var events = {
			
		queryForm: function() {
			$('body').showLoading();
			dsVheicleArrive.query(dsCriteria.getRecord()).done(function(result){
				$('body').hideLoading();
			}); 
		},
		
		criteriaCancel: function() {
			dsCriteria.cancel();
			dsCriteria.insertRecord();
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
			dsCriteria.setFieldValue('timeQuery', datestart, 0);
			dsCriteria.setFieldValue('timeQuery', dateend, 1);
		},
		
		arrivalConfirm: function() {
			var arrTime = dsCriteria.getFieldValue('arrivalTime');
			dsVheicleArrive.getRecord().arrivalTime = arrTime;
			dsVheicleArrive.setFieldValue('stowageNo',dsVheicleArrive.getFieldValue('stowageNo'));
			
			$('body').showLoading();
			dsVheicleArrive.submit().done(function(model){
				$('body').hideLoading();
				if(!model) { 
			        return;
			    }
				dialog.close();
				Clui.show(model.extraInfo.success);
				events.queryForm();
			}).fail(function(){
				$('body').hideLoading();
			});
		},
		
		closeDialog: function() {
			dialog.close();
		},
		
		exportData: function(){
			var fileName = '车辆到达信息.xlsx', data = dsVheicleArrive.exportCsv(true, true);
			ENI.exports(data, fileName);
		}
	};
	
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryForm, actionCode: 'query'},
		{selector: '#btnClear',  evt:'click', func:events.criteriaCancel, actionCode: 'query'},
		{selector: '#btnArrivalConfirm',  evt:'click', func:events.arrivalConfirm, actionCode: 'query'},
		{selector: '#btnConfirm', evt:'click', func:events.arrivalConfirm, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.closeDialog, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.exportData, actionCode: 'query'},
	];
	
	BizCommonUtils.createAction('st_vehiclearrival', actions);
	        	
	var dialog = Clui.createDialog({
		title: '到达时间确认',
		contentId: 'dialogTime',
		width: 310,
        height: 100,
        buttons:[]
	});
	
	
	Utils.autoPageSize(80);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});