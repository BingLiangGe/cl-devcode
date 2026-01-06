/**
 * Title: devicefix
 * Author: Lance.Lin
 * Date: 2015-04-10
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('utils'),
		Clui = require('clui'),
		DataSet = require('./devicefix-ds'),
		Cache = require("bizcache");//引入缓存包
	
	// 取得各个数据集
	var dsDevicefix = DataSet.dsDevicefix,
		dsCriteria = DataSet.dsCriteria,
		dsBranch = DataSet.dsBranch,
		dsTenant = DataSet.dsTenant;

	//得到当前租户ID
	var tenantId = sessionStorage.getItem('tenantId');
	
	// 定义查询地址
	var queryUrl = '/cl-restapi/tenant/query.do';
	
		// 设备数据集
	 	dsDevicefix.queryUrl('/cl-restapi/device/query.do');
		dsDevicefix.submitUrl('/cl-restapi/device/save.do');
		dsDevicefix.recordClass('com.chenlai.cloud.ttms.device.Device');
		
		//所属机构数据集   
		dsTenant.queryUrl(queryUrl);
		dsTenant.query();
		
		//所属网点
		Cache.queryData('pub_branch').done(function(data){
			if(data){
				DataSet.dsBranch.dataList(data);
			}
		});
		
		//使取消按键不可用
		$("#btnDelete").attr("disabled","true");
		
		dsCriteria.onFieldChange(function(fldName, value){
			 //查询条件前后时间的比较
			 if(fldName == "fixedDate" && dsCriteria.getFieldValue('fixedDate',0) != null && dsCriteria.getFieldValue('fixedDate',1) != null) {	    	   
		    	   var ptd = dsCriteria.getFieldValue('fixedDate',0).getTime();
		    	   var pta = dsCriteria.getFieldValue('fixedDate',1).getTime();
		    	   if(pta < ptd){
						Clui.show('开始时间不能大于结束时间！');
						return false;
					}
		   	   }
		});
		
	/**
	 * 事件组
	 */
	var events = {
		queryDevice : function() {
			//设置默认值
			dsCriteria.setFieldValue('tenantId',tenantId);
			if(dsCriteria.getFieldValue('fixedDate',0) != null && dsCriteria.getFieldValue('fixedDate',1) != null) {	    	   
		    	   var ptd = dsCriteria.getFieldValue('fixedDate',0).getTime();
		    	   var pta = dsCriteria.getFieldValue('fixedDate',1).getTime();
		    	   if(pta < ptd){
						Clui.show('开始时间不能大于结束时间！');
						return false;
					}
		   	   };
		   	dsDevicefix.query(dsCriteria.getRecord());
		},
		
		criteriaCancel : function() {
			dsCriteria.cancel();
		},
		
		saveDevice : function(){
			dsDevicefix.setFieldValue('tenantId',tenantId);
			var doneEvent = dsDevicefix.submit();
			if (doneEvent) {
				doneEvent.done(function(result) {
					if (result.extraInfo) {
						if (result.extraInfo.result == 'success') {
							Clui.alert("提交成功！");
							//使取消按键不可用
							$("#btnDelete").attr("disabled","true");
						}else{
							Clui.alert("提交失败！");
						}
					} else {
						console.log(result.errorMessage);
						Clui.alert(result.errorMessage);
					}
				})
			}
		},
		
		newDevice : function() {
			//设置默认值
			dsDevicefix.setFieldValue('tenantId',tenantId);
			dsDevicefix.appendRecord();
			//新增时取消按键可用
			$("#btnDelete").removeAttr("disabled");
		},
		deleteDevice : function() {
			dsDevicefix.cancel();
			//使取消按键不可用
			$("#btnDelete").attr("disabled","true");
		}
	};
	
	//点击事件
	var eventMap = {
		'#btnSearch click' : events.queryDevice,
		'#btnCancel click' : events.criteriaCancel,
		'#btnSubmit click' : events.saveDevice,
		'#btnNew click' : events.newDevice,
		'#btnDelete click' : events.deleteDevice
	}
	//启用事件
	Utils.fireEvent(eventMap);

	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
	
	// 所属网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if ((c >= '0' && c <= '9')) return 'branchCode';
		else return 'branchName';
	};
	//初始化查询
	dsDevicefix.query()
});
