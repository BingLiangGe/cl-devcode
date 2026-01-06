/**
 * Title: vehiclearrive
 * Author: henry.liu
 * Date: 2015-01-28
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("utils"),
		Clui = require("clui"),
		Filesystem = require('filesystem'),
		DataSet = require("./vehiclearrive-ds");
    
	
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
   		   skipTextareaChange = Utils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('配载单最多输入1000行');
   		   });
   	   }
    });
	
	/**
	 * 事件组
	 */
	var events = {
			
		queryForm: function() {
			dsVheicleArrive.query(dsCriteria.getRecord()).done(function(result){
				if(result.main.length==0){
					Clui.show('无查询记录，请重新输入查询条件');
				}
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
			dsVheicleArrive.submit().done(function(model){
				dialog.close();
				events.queryForm();
				Clui.show(model.extraInfo.success);
			});
		},
		
		closeDialog: function() {
			dialog.close();
		},
		
		exportData: function(){
			Filesystem.init();
		    Filesystem.done = function(root){
		    	var fileName = '车辆到达信息.csv', data = dsVheicleArrive.exportCsv(true, true);
		    	this.writeFile(fileName,data,'text/csv');
		    	var downUrl = root+'/'+fileName;
		    	Clui.exports(downUrl);
		    };
		}
	};
	
	var eventMap = {
		"#btnSearch click" : events.queryForm,
		"#btnClear click" : events.criteriaCancel,
		"#btnArrivalConfirm click" : events.arrivalConfirm,
		"#btnConfirm click" : events.arrivalConfirm,
		"#btnCancel click" : events.closeDialog,
		"#btnExport click" : events.exportData,
	};
	
	//启用事件
	Utils.fireEvent(eventMap);
	
	var dialog = Clui.createDialog({
		title: '到达时间确认',
		contentId: 'dialogTime',
		width: 310,
        height: 100,
        buttons:[]
	});
	
	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
	Utils.autoPageSize();
});