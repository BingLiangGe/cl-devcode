/**
 * Title: 回单收件扫描
 * Author: wolf.lang
 * Date: 2015-03-16
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./pickupscan-ds");
	var BizCommonUtils = require("bizcommon").bizutils;
	
	var menuId = Utils.request('menuId');
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	
	//取得数据集
	var dsPickUpScan = DataSet.dsPickUpScan,
		dsField = DataSet.dsField;
	
	//克隆一个数据集用于查询数据
	// 查询条件
	var dsQuery = dsPickUpScan.clone('dsQuery', ['backBillNo','orderNo','status','scanType','branchCode','operator','operateTime',
	                                      'senderCustomer','orderTime','receiverDestination'
	                       	           		,'dispatchBranch','preOrNextBranch','receiverCustomer','attachUrl']);
	dsQuery.queryUrl('/cl-restapi/backbillscan/findscaninfo.do');
	
	// 初始化控件
	dsPickUpScan.dataList(null);
	dsPickUpScan.submitUrl('/cl-restapi/backbillscan/save.do');
	
	/**
	 * 事件组
	 */
	var events = {
		save : function(){
			$('body').showLoading();
			dsPickUpScan.submit({"validate":"1"}).done(function(data){
				if(!data) {
					$('body').hideLoading();
			        return;
			    }
				if(data.extraInfo.backBillNos){
					Clui.alert("回单号: " + data.extraInfo.backBillNos + " 已进行过收件扫描",null,"warning");
					$('body').hideLoading();
					return;
				}
				
				if(data.extraInfo.msg="success"){
					Clui.show("保存成功");
					dsPickUpScan.dataList(null);
    				$("#pickfiles").attr("disabled",true);
    				$("#uploadfiles").attr("disabled",true);
    				dsField.focusEditControl("backBillNo");
				}else{
					Clui.show("保存失败");
				}
				$('body').hideLoading();
			});
		}
	};
	
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'backbill_edit'}
	];
	BizCommonUtils.createAction('d_pickupscan_menu', actions);
	
	//给派件人赋值
	var preOrNextBranch = null;
	dsField.onFieldChange(function(fieldName, fieldValue){
    	//派件人名字
    	if(fieldName == "preOrNextBranch") {
     	   if(fieldValue != null && fieldValue != "") {
     		  preOrNextBranch = fieldValue;
     	   } else {
     		  preOrNextBranch = null;
     	   }
 	   }
    });
	
	var flag = 1; //结束点击回车循环标示
	var keyMap = {
			//绑定回车键的时间
	    	'13': function(){
	    		window.setTimeout(function(){
	    			if(flag == 0){
	    				flag =1;
	    				return;
	    			}
				var backBillNo = dsField.getFieldValue('backBillNo');
				if(!backBillNo){
					Clui.alert("请输入回单号",function(){
						dsField.focusEditControl("backBillNo");
						flag =0;
					},"warning");
					return;
				}
				var data={"backBillNo":backBillNo,"scanType":"1","validate":"1"};
				if(dsQuery.confirm()) {
					$('body').showLoading();
		    		dsQuery.query(data).done(function(data){
		    			if(data.extraInfo){
			    			var backBillNos = data.extraInfo.backBillNos;
			    			if(data.extraInfo.backBillNos){
			    				Clui.alert("回单："+backBillNos + " 已做过收件扫描！",null,"warnning");
			    				dsField.setFieldValue('backBillNo',null);//清空输入栏，方便下一次扫描
			    				dsField.focusEditControl("backBillNo");
			    				$('body').hideLoading();
			    				return;
			    			}
		    			}
		    			if(data.main[0].error == "1"){
		    				Clui.alert("输入的回单号无对应的订单信息，请重新输入",function() {
		    					//光标
		    					dsField.focusEditControl("backBillNo")
		    					flag = 0;
		    				},"warning");
		    			}else{
		    				dsPickUpScan.batchAppendRecords(data.main);
		    				dsPickUpScan.setFieldValue('preOrNextBranch', preOrNextBranch);//添加派件人
		    				$("#pickfiles").attr("disabled",false);
		    				$("#uploadfiles").attr("disabled",false);
		    				dsField.setFieldValue('backBillNo',null);//清空输入栏，方便下一次扫描
		    				dsField.focusEditControl("backBillNo");
		    			}
		    			$('body').hideLoading();
		    		});
				}
	    		}, 50);
	    	}
	 };
	
	//删除记录
	DataSet.deleteRecord = function(){
		Clui.confirm('您确认删除吗?',function(){
			dsPickUpScan.deleteRecord();
			Clui.show("删除成功");
			if(dsPickUpScan.dataList().length === 0){
				$("#pickfiles").attr("disabled",true);
				$("#uploadfiles").attr("disabled",true);
			}
		});
	};
	$("#pickfiles").attr("disabled",true);
	
	//文件上传
	DataSet.uploadRecord = function(){
		$('#pickfiles').click();
	};
	Clui.createCusUpload({
		browse_button:'pickfiles',filelist:'filelist',container:'container',
		resize: false,
		limits: 1000,
		max_file_size: '1mb',
		fileUploaded:function(url, fileName){ 
			dsPickUpScan.setFieldValue("attachUrl",url);	 
			url = "<a target='_blank' style='color:blue!important' href='"+url+"'>"+fileName+"</a>";
			dsPickUpScan.setFieldValue("attachNameShow",url);
			dsPickUpScan.setFieldValue("attachName",fileName);
			$("#filelist").html("");
		}
	});
	
	Utils.fireKeyEvent(keyMap);
	
	window.previewImage = function(obj){
		var url = obj.getAttribute('data-href');
		
		//判断url是否为文件名称
		if (!Utils.isUrl(url)) {
			url = Utils.getImageURL(Utils.getUser(), url);
		}
			Clui.previewImage(url);
	}
	
	Utils.autoPageSize(60);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	} );
	
	// 经手人按编码及名称搜索
	window.doGetUserFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'userCode';
		else return 'userName';
	};
	
	dsField.focusEditControl("backBillNo");
});