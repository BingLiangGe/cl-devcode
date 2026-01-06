/**
 * Title: 车辆位置信息录入
 * Author: wolf.lang
 * Date: 2015-03-03
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./vehicleposition-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	//取得数据集
	var dsVehiclePosition = DataSet.dsVehiclePosition;
	setDefaultValues(dsVehiclePosition);
	//dsVehiclePosition.insertRecord();
	dsVehiclePosition.submitUrl('/cl-restapi/vehicleposition/save.do');
	dsVehiclePosition.recordClass("com.chenlai.cloud.paas.common.entity.DynamicEntity");
		
	/**
	 * 事件组
	 */
	var events = {
	    //取消保存数据(当取消保存数据时,跟踪人会清空,再选择任何下拉框时,会提示出来)
		cleanData : function(){
			dsVehiclePosition.deleteRecord();
			setDefaultValues(dsVehiclePosition);
		},
	
		//保存数据
		saveData :function(){
			var callBack = dsVehiclePosition.submit();
			if(callBack) {
				callBack.done(function(result) {
					if(!result){
						return;
					}
					Clui.show('保存成功!');
					//保存成功之后,自动清除当条数据
					dsVehiclePosition.deleteRecord();
					setDefaultValues(dsVehiclePosition);
				});
			}
		}
	};
	
	
//	var eventMap = {
//		//保存
//		"#btnSave click" : events.saveData,
//		//取消
//		"#btnCancel click" : events.cleanData
//	};
//	//启用事件
//	Utils.fireEvent(eventMap);
	var actions =  [
	            	{selector: '#btnSave', evt:'click', func:events.saveData, actionCode: 'vehicleposition_save'},
	            	{selector: '#btnCancel', evt:'click', func:events.cleanData, actionCode: 'vehicleposition_save'},	            	            	
	            ];

	BizCommonUtils.createAction('st_gpsbinding_vehicleposition', actions);
	
	

	function setDefaultValues(dsVehiclePosition){
		dsVehiclePosition.setFieldValue("tracker",user.userName);
		dsVehiclePosition.setFieldValue("trackmode","2");
		dsVehiclePosition.setFieldValue("drivingstate","1");
		dsVehiclePosition.setFieldValue("vehiclestate","1");
		dsVehiclePosition.setFieldValue("tracktime",new Date());
		
	}
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});