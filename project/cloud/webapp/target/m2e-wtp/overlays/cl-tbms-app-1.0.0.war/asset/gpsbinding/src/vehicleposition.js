/**
 * Title: 车辆位置信息录入
 * Author: wolf.lang
 * Date: 2015-03-03
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("utils"),
		Clui = require("clui"),
		DataSet = require("./vehicleposition-ds");
	
	//取得数据集
	var dsVehiclePosition = DataSet.dsVehiclePosition;
	dsVehiclePosition.insertRecord();
	dsVehiclePosition.submitUrl('/cl-restapi/vehicleposition/save.do');
	dsVehiclePosition.recordClass("com.chenlai.cloud.paas.common.entity.DynamicEntity");
		
	/**
	 * 事件组
	 */
	var events = {
	    //取消保存数据(当取消保存数据时,跟踪人会清空,再选择任何下拉框时,会提示出来)
		cleanData : function(){
			//dsVehiclePosition.cancel();
			dsVehiclePosition.deleteRecord();
		},
	
		//保存数据
		saveData :function(){
			var callBack = dsVehiclePosition.submit();
			if(callBack) {
				callBack.done(function(result) {
					Clui.alert('保存成功!');
					//保存成功之后,自动清除当条数据
					dsVehiclePosition.deleteRecord();
				});
				callBack.fail(function(){
					Clui.alert('保存失败,请联系管理员!');
				});
			}
		}
	};
	
	
	var eventMap = {
		//保存
		"#btnSave click" : events.saveData,
		//取消
		"#btnCancel click" : events.cleanData
	};
	//启用事件
	Utils.fireEvent(eventMap);

	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});