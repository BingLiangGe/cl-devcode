/**
 * Title: 回单发件扫描
 * Author: wolf.lang
 * Date: 2015-03-18
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("utils"),
		Clui = require("clui"),
		DataSet = require("./sendscan-ds");
	
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	
	//取得数据集
	var dsSendScan = DataSet.dsSendScan,
		dsField = DataSet.dsField;
	
	//克隆一个数据集用于查询数据
	// 查询条件
	dsQuery = dsSendScan.clone('dsQuery', ['backBillNo','waybillNo','status','preOrNextBranch','scanType','branchCode','operator','operateTime',
	                                      'senderBranch','senderCustomer','senderTime','receiverDestination'
	                       	           		,'receiverBranch','receiver','attachNameShow']);
	dsQuery.queryUrl('/cl-restapi/backbillscan/findscaninfo.do');
	
	// 初始化控件
	dsSendScan.dataList(null);
	dsSendScan.submitUrl('/cl-restapi/backbillscan/save.do');
	
	/**
	 * 事件组
	 */
	var events = {
		save : function(){
			dsSendScan.submit().done(function(data){
				if(data.extraInfo.msg="success"){
					Clui.show("保存成功");
					dsSendScan.dataList(null);
					//光标
					dsField.focusEditControl("preOrNextBranch");
				}else{
					Clui.show("保存失败");
				}
			});
		}
	};
	
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'backbill_edit'}
	];
	Utils.createAction('sendscan_menu', actions);
	
	var keyMap = {
			//绑定回车键的时间
	    	'13': function(){
	    		window.setTimeout(function(){
				var backBillNo = dsField.getFieldValue('backBillNo');
				var preOrNextBranch = dsField.getFieldValue('preOrNextBranch');
				if(!backBillNo){
					Clui.alert("请输入回单号",null,"warning");
					return;
				}
				if(!preOrNextBranch){
					Clui.alert("请选择下一站网点",null,"warning");
					return;
				}
				var data={"backBillNo":backBillNo,"scanType":"2","preOrNextBranch":preOrNextBranch};
				if(dsQuery.confirm()) {
		    		dsQuery.query(data).done(function(data){
		    			if(data.main[0].error == "1"){
		    				Clui.alert("输入的回单号无对应的运单信息，请重新输入",null,"warning");
		    			}else{
		    				dsSendScan.batchAppendRecords(data.main);
		    				
		    				//下一站网点还是要保留
		    				var preOrNextBranch = dsField.getFieldValue("preOrNextBranch");
		    				dsField.cancel();//清空输入栏，方便下一次扫描
		    				dsField.setFieldValue("preOrNextBranch",preOrNextBranch);
		    			}
		    		});
				}
	    		}, 10);
	    	}
	 };
	
	//删除记录
	DataSet.deleteRecord = function(){
		Clui.confirm('您确认删除吗?',function(){
			dsSendScan.deleteRecord();
			Clui.show("删除成功");
		});
	};
	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	Utils.fireKeyEvent(keyMap);
		
	Utils.autoPageSize(60);
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
	//光标
	dsField.focusEditControl("preOrNextBranch");
});