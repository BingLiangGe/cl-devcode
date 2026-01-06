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
	
	var BizCache = require("bizcommon").bizcache;//引入缓存包
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	
	//取得数据集
	var dsPickUpScan = DataSet.dsPickUpScan,
		dsField = DataSet.dsField;
	
	//克隆一个数据集用于查询数据
	// 查询条件
	var dsQuery = dsPickUpScan.clone('dsQuery', ['backBillNo','waybillNo','status','scanType','branchCode','operator','operateTime',
	                                      'senderBranch','senderCustomer','senderTime','receiverDestination'
	                       	           		,'receiverBranch','receiver','attachUrl']);
	dsQuery.queryUrl('/cl-restapi/backbillscan/findscaninfo.do');
	
	// 初始化控件
	dsPickUpScan.dataList(null);
	dsPickUpScan.submitUrl('/cl-restapi/backbillscan/save.do');
	
	//加载缓存数据
	restoreCache();
	function restoreCache(){
		BizCache.restoreSnapshot(dsPickUpScan);
	}
	/**
	 * 事件组
	 */
	var events = {
		save : function(){
			$("body").showLoading();
			var callBack = dsPickUpScan.submit();
			if(callBack){
				callBack.done(function(data){
					$("body").hideLoading();
					if(!data) { 
				        return;
				    }
					if(data.extraInfo.backBillNos){
						Clui.alert("回单号: " + data.extraInfo.backBillNos + " 已进行过收件扫描",null,"warning");
						return;
					}
					
					if(data.extraInfo.msg="success"){
						Clui.show("保存成功");
						dsPickUpScan.dataList(null);
						BizCache.deleteSnapshot(dsPickUpScan);//删除缓存中的数据信息
	    				$("#pickfiles").attr("disabled",true);
	    				$("#uploadfiles").attr("disabled",true);
	    				dsField.focusEditControl("backBillNo");
					}else{
						Clui.show("保存失败");
					}
				});
				callBack.fail(function(){
					$("body").hideLoading();
				});
			}else{
				$("body").hideLoading();
			}
		}
	};
	
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'backbill_edit'}
	];
	BizCommonUtils.createAction('pickupscan_menu', actions);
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
				var receiver = dsField.getFieldValue('receiver');
				if(!backBillNo){
					Clui.alert("请输入回单号",function(){
						dsField.focusEditControl("backBillNo");
						flag =0;
					},"warning");
					return;
				}
				var data={"backBillNo":backBillNo,"receiverName":receiver,"scanType":"13"};
				if(dsQuery.confirm()) {
		    		dsQuery.query(data).done(function(data){
		    			if(data.extraInfo){
			    			var backBillNos = data.extraInfo.backBillNos;
			    			if(data.extraInfo.backBillNos){
			    				Clui.alert("回单："+backBillNos + " 已做过收件扫描！",null,"warnning");
			    				dsField.cancel();//清空输入栏，方便下一次扫描
			    				dsField.focusEditControl("backBillNo");
			    				return;
			    			}
		    			}
		    			if(data.main[0].error == "1"){
		    				Clui.alert("输入的回单号或者收件客户无对应的运单信息，请重新输入",function() {
		    					//光标
		    					dsField.focusEditControl("backBillNo")
		    					flag = 0;
		    				},"warning");
		    			}else{
		    				dsPickUpScan.batchAppendRecords(data.main);
		    				BizCache.saveSnapshot(dsPickUpScan);//缓存未提交的数据
		    				$("#pickfiles").attr("disabled",false);
		    				$("#uploadfiles").attr("disabled",false);
		    				dsField.cancel();//清空输入栏，方便下一次扫描
		    				dsField.focusEditControl("backBillNo");
		    			}
		    		});
				}
	    		}, 50);
	    	}
	 };
	
	//当回单号发生改变时，ajax到后台去查询对应的收件客户
	dsField.onFieldChange(fieldChange);
	
	//当用户发生改变时，ajax到后台去进行查询模版
	function fieldChange(fieldName, fldValue) {
		if(fieldName == "backBillNo") {
			var receiver = dsField.getFieldValue('receiver');
			if(!receiver){	//收件客户为空才进行查询
				Utils.ajax({
					 url : "/cl-restapi/backbillscan/findreceiver.do",
		   			 data : {"backBillNo":dsField.getFieldValue('backBillNo')},
					successHandler : function(data){
						 dsField.setFieldValue('receiver',data);
					},
				});
			}
		}
	};
	
	//删除记录
	DataSet.deleteRecord = function(){
		Clui.confirm('您确认删除吗?',function(){
			BizCache.deleteSnapshot(dsPickUpScan);//删除缓存中的数据信息
			dsPickUpScan.deleteRecord();
			BizCache.saveSnapshot(dsPickUpScan);//缓存未提交的数据
			Clui.show("删除成功");
			if(dsPickUpScan.dataList().length === 0){
				$("#pickfiles").attr("disabled",true);
				$("#uploadfiles").attr("disabled",true);
			}
		});
	};
	$("#pickfiles").attr("disabled",true);
	//文件上传
	Clui.createCusUpload({
		browse_button:'pickfiles',filelist:'filelist',container:'container',
		resize: false,
		limits: 1,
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
	});
	
	dsField.focusEditControl("backBillNo");
});