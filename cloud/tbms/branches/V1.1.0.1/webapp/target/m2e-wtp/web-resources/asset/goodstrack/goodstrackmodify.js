/**
 * Title: goodstrackmodify
 * Author: wolf.lang
 * Date: 2015-03-03
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./goodstrackmodify-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');	
	//取得数据集
	var dsTable = DataSet.dsTable,
	    dsCriteria = DataSet.dsCriteria,
		dsVehicleNo = DataSet.dsVehicleNo;
	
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
	//将默认时间绑定到field上
	dsCriteria.setFieldValue('trackTime', datestart, 0);
	dsCriteria.setFieldValue('trackTime',dateend, 1);
	
	// 初始化控件
	dsTable.dataList(null);
	dsTable.submitUrl('/cl-restapi/goodstrackmodify/save.do');
	dsTable.queryUrl('/cl-restapi/goodstrackmodify/query.do');
	dsTable.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
	
	//新建一个弹出框
	var dialog = Clui.createDialog({
		title: '货物跟踪信息修改',
		contentId: 'goodstrackmodify',
		width: '92%',
        height: 220
	});
	
	//弹出框绑定事件
	DataSet.showEditDialog=function(){
		dialog.saveHandler = function(){
			var	doneEvent = dsTable.submit();
			if(doneEvent){
				doneEvent.done(function(result){
					if(!result) { 
				        return;
				    }
					if(result.extraInfo.msg){
						Clui.alert(result.extraInfo.msg);
					}
					if(!result.extraInfo.error){	//有错误信息不关闭窗口
						dialog.close();
					}
				})
			}
		};
		dialog.closeHandler = function(){
			dsTable.cancel();
		};
		dialog.show();
	};
	/**
	 * 事件组
	 */
	var events = {
		//判断输入的车牌号是否为空
		 queryVehicleNo : function(){
		 var varVehicleNo =dsTable.getFieldValue('vehicleNo');
		  if(!varVehicleNo){
				Clui.show("请输入车牌号");
				return;
		  }
		},
		queryForm : function() {
			if(dsCriteria.confirm()){  //确认是否查询
				dsTable.query(dsCriteria.getRecord()).done(function(result){
					if(result.main.length==0){	//说明没有查询到数据，给出提示信息
						Clui.show('无查询记录，请重新输入查询条件');
					}
				});
			}
		},
		criteriaCancel : function() {
			dsCriteria.cancel();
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
			//将默认时间绑定到field上
			dsCriteria.setFieldValue('trackTime', datestart, 0);
			dsCriteria.setFieldValue('trackTime',dateend, 1);
		},
		submit : function() {
			dsTable.submit();
		},
	};
	
//	var eventMap = {
//		"#btnSearch click" : events.queryForm,
//		"#btnCancel click" : events.criteriaCancel
//	};
//	
//	//启用事件
//	Utils.fireEvent(eventMap);
	
	
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.queryForm, actionCode: 'goodstrackmodify_edit'},
	            	{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'goodstrackmodify_edit'},	            	            	
	            ];

	BizCommonUtils.createAction('st_goodstracking_goodstrackmodify', actions);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});