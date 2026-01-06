/**
 * Title: gpsbinding
 * Author: henry.liu
 * Date: 2015-02-10
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./gpsbinding-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');	
	var dialog = Clui.createDialog({
		title: '新增车辆GPS绑定',
		contentId: 'gpsBinding',
		width: '92%',
        height: 280
	});
	
	DataSet.showEditDialog=function(){
		dialog.saveHandler = function(){
			var	doneEvent = dsGps.submit();
			if(doneEvent){
				doneEvent.done(function(result){
					if(!result) { 
				        return;
				    }
					if(result.extraInfo.exist){
						Clui.alert(result.extraInfo);
					}else{
						Clui.show("修改成功");
						dialog.close();
						dsGps.query();
					}
				});
			}
		};
		dialog.closeHandler = function(){
			dsGps.cancel();
		};
		dialog.show();
	};

	//取得数据集
	var dsGps = DataSet.dsGps,
		dsCriteria = DataSet.dsCriteria,
		dsVehicles = DataSet.dsVehicles;	
	// 初始化控件
	dsGps.dataList(null);
	dsGps.submitUrl('/cl-restapi/gps/save.do');
	dsGps.queryUrl('/cl-restapi/gps/query.do');
	dsGps.recordClass('com.chenlai.cloud.tms.transit.gps.GpsBinding');
	
	//新增时输入车牌号自动带出车辆类型、联系人、联系电话
	dsGps.onFieldChange(function(fieldName, fieldValue){
		if(fieldName == "vehicleId" && fieldValue != null) {
			var count = dsVehicles._dataList.length;
			for(var i =0; i<count;i++){
				if(dsVehicles._dataList[i].vehicleId == fieldValue){
					dsGps.setFieldValue("contactor",dsVehicles._dataList[i].contactor);
					dsGps.setFieldValue("tel",dsVehicles._dataList[i].tel);
					dsGps.setFieldValue("vehicleTypeId",dsVehicles._dataList[i].vehicleTypeId);
					return;
				}
			}
 	    }
	});
	
	/**
	 * 事件组
	 */
	var events = {
		queryForm : function() {
			dsGps.query(dsCriteria.getRecord()).done(function(result){
				if(result.main.length==0){	//说明没有查询到数据，给出提示信息
					Clui.show('无查询记录，请重新输入查询条件');
				}
			});
		},
		
		appendRecord : function() {
			dsGps.appendRecord();
			dialog.saveHandler = function(){
				var	doneEvent = dsGps.submit();
				if(doneEvent){
					doneEvent.done(function(result){
						if(!result) { 
					        return;
					    }
						var backData = result.extraInfo;
						if(backData){
							if(backData.msg){
								Clui.alert(result.extraInfo.msg);
							}
							if(backData.status=="success"){	//成功才关闭
								dialog.close();
							}
						}
					});
					doneEvent.fail(function(result){
						dsGps.deleteRecord();  
					});
				}
			};
			dialog.closeHandler = function(){
				dsGps.cancel();
				//删除当条记录
				dsGps.deleteRecord(); 
			};
	        dialog.show();
	        
	        // 自动定位到输入框
			dsGps.focusEditControl('vehicleNo');
		},
		
		criteriaCancel : function() {
			dsCriteria.cancel();
		},
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryForm, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
		{selector: '#btnNew', evt:'click', func:events.appendRecord, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('st_gpsbinding', actions);
	
	DataSet.deleteRecord = function(){
		Clui.confirm('您确认删除吗?',function(){
			dsGps.deleteRecord();
			var	doneEvent = dsGps.submit();
			if(doneEvent){
				doneEvent.done(function(result){
					if(!result) { 
				        return;
				    }
					Clui.show("删除成功");
				});
				doneEvent.fail(function(result){
					if(!result) { 
				        return;
				    }
					Clui.show("删除失败，请联系管理员");
				});
			}
		});
	};
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});