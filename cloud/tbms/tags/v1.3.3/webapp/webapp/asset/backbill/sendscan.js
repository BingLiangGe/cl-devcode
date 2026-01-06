/**
 * Title: 回单发件扫描
 * Author: wolf.lang
 * Date: 2015-03-18
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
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
				if(!data) { 
			        return;
			    }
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
	
	var flag = 1;//结束回车循环标示
	var keyMap = {
			//绑定回车键的时间
	    	'13': function(){
	    		window.setTimeout(function(){
	    		if(flag == 0){
	    			flag = 1;
	    			return;
	    		}
	    		dsField.autoShowError(false);
	    		//选择框出错返回
				if(!dsField.confirm()) {
					return;
				}
				var backBillNo = dsField.getFieldValue('backBillNo');
				var preOrNextBranch = dsField.getFieldValue('preOrNextBranch');
				
				if(!preOrNextBranch){
					Clui.alert("请选择下一站网点",function(){
						dsField.focusEditControl("preOrNextBranch");
    					flag = 0;
					},"warning");
					return;
				}
				
				if(!backBillNo){
					dsField.focusEditControl("backBillNo");
					return;
				}
					var data={"backBillNo":backBillNo,"scanType":"2","preOrNextBranch":preOrNextBranch};
					DataSet.saveRecord(data);
	    		}, 10);
	    	}
	 };
	//保存回单
	DataSet.saveRecord = function(data){
			dsQuery.query(data).done(function(data){
				if(data.main[0].error == "1"){
					Clui.alert("输入的回单号无对应的运单信息，请重新输入",function(){
						dsField.focusEditControl("backBillNo");
						flag = 0;
					},"warning");
				}else{
					dsSendScan.batchAppendRecords(data.main);
					
					//下一站网点还是要保留
					var preOrNextBranch = dsField.getFieldValue("preOrNextBranch");
					dsField.cancel();//清空输入栏，方便下一次扫描
					dsField.setFieldValue("preOrNextBranch",preOrNextBranch);
					dsField.focusEditControl("backBillNo");
				}
			});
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
	
	window.previewImage = function(obj){
		var url = obj.getAttribute('data-href');
		
		var extension = ['jpg','gif','png','bmp','BMP','JPG','JPEG','PNG','GIF'];
        var ext = Utils.parseURL(url).file.split('.')[1];
        if($.inArray(ext,extension) !== -1){
			Clui.previewImage(url);
		}else{
			obj.setAttribute('href',url);
			obj.setAttribute('download','download');
		}
	}
	
	Utils.autoPageSize(60);
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
	//光标
	dsField.focusEditControl("preOrNextBranch");
});