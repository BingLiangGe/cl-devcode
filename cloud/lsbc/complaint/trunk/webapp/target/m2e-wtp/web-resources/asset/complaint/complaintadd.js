/**
 * Title: 投诉登记
 * Author: Hardy.cui
 * Date: 2015-11-05
 */
 
define(function(require,exports,module){
	
	var $ = require("$");
	var Clui = require("clui");
	var DataSet = require("./complaintadd-ds");
	var Utils 	= require("common").utils;
	var BizCommonUtils = require('bizcommon').bizutils;
	var Cache=require("bizcommon").bizcache;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var getSeqNumUrl = '/cl-restapi/complaint/getcomplaintseqnum.do';
	
	// 租户参数设置
	var branchDs = DataSet.branchDs,
		userDs = DataSet.userDs,
		staffDs = DataSet.staffDs,
		complaintTypeDs = DataSet.complaintTypeDs,
		complaintWayNoTypeDs = DataSet.complaintWayNoTypeDs,
		complaintDs = DataSet.complaintDs;
	complaintDs.recordClass('com.chenlai.cloud.complaint.complaints.Complaint');
	complaintDs.submitUrl("/cl-restapi/complaint/save.do");
	complaintDs.insertRecord();
	// 当前用户电话
	function getUserTel(){
		var userCode = user.userCode;
		var userList = userDs.dataList();
		for(var i=0;i<userList.length;i++){
			var obj = userList[i];
			if(obj.userCode == userCode){
				if(obj.tel){
					return obj.tel;
				}else{
					return '';
				}
			}
		}
	}
	
	// 投诉流水号
	initSeqNum();
	
	function initSeqNum(){
		Utils.ajax({
			url : getSeqNumUrl,
			successHandler : function(data) {
				if(data.extraInfo.complaintNo != ""){
					complaintDs.setFieldValue('complaintNo',data.extraInfo.complaintNo);
					// 设置投诉单号类型默认为1
					complaintDs.setFieldValue("complaintWayNoTypeId",1);
				}else{
					Clui.alert("投诉流水号规则未设定,请联系管理员!");
				}
			},
			error:function(){
				Clui.alert("投诉流水号规则未设定,请联系管理员!");
			}
		});
	}
	
	// 添加事件规则,只显示被投诉网点的被投诉人
    var rule = {
    	condition: '[complaintedBranch]',
    	rules: [{field: "complaintedPeople", lookup: {fixedFilter: "[branchCode] == '${complaintedBranch}'"}}]
    };
    
    complaintDs.contextRules([rule]);
    complaintDs.enableContextRule();
    
	var event = {
		save: function() {
			$('body').showLoading();
			complaintDs.submit().done(function(model){
				$('body').hideLoading();
				if(model.extraInfo.success){
					Clui.alert(model.extraInfo.success);
					event.cancel();
				}
			}).fail(function(){
				$('body').hideLoading();
			});
		},
		
		cancel: function() {
			uploader.done(function(uploader) {
				complaintDs.cancel();
				complaintDs.insertRecord();
				initSeqNum();
				complaintDs.setFieldValue('complaintBranch', user.branchCode);
				complaintDs.setFieldValue('complainter', user.userId);
				complaintDs.setFieldValue('contactsPhone',getUserTel());
				// 将上传文件数组清空
				uploader.files.length = 0;
				$('#filelist').html('');
			});
		},
	}

	//点击事件
	var actions =  [
	    {selector: '#btnSave', evt:'click', func:event.save, actionCode: 'save'},
		{selector: '#btnCancel', evt:'click', func:event.cancel, actionCode: 'save'},
	];
	BizCommonUtils.createAction('cp_complaint_add', actions);
	
	// 文件上传
	var uploader = Clui.createCusUpload({
		browse_button:'pickfiles',filelist:'filelist',container:'container',
		resize: false,
		limits: 1,
		max_file_size: '1mb',
		fileUploaded:function(url,fileName){
			complaintDs.setFieldValue("attachUrl",url);
			complaintDs.setFieldValue("attachName",fileName);
		},
		deletes: function(url,fileName){
			complaintDs.setFieldValue("attachUrl","");
		}
	});
	
	// 缓存数据
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			branchDs.dataList(data);
		}
	});
	Cache.queryData("pub_staff").done(function(data){
  		if(data){
  			staffDs.dataList(data);
  		}
  	});
	Cache.queryData("pub_user").done(function(data){
 		if(data){
 			userDs.dataList(data);
 			// 设定默认值
 			complaintDs.setFieldValue('complaintBranch', user.branchCode);
 			complaintDs.setFieldValue('complainter', user.userId);
 			complaintDs.setFieldValue('contactsPhone',getUserTel());
 		}
 	});
	Cache.queryData('cp_complainttype').done(function(data){
		if(data){
			complaintTypeDs.dataList(data);
		}
	});
	//投诉单号类型
	Cache.queryData('cp_complaintwaynotype').done(function(data){
		if(data){
			complaintWayNoTypeDs.dataList(data);
		}
	});
	window.doGetFilterByBranchCode = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	window.doGetFilterByStaffCode = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'staffCode';
		else return 'staffName';
	};
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});
