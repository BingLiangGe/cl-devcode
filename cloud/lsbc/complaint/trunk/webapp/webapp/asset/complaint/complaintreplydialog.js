/**
 * Title: 投诉回复弹出框
 * Author: Hardy.cui
 * Date: 2015-11-12
 */

define(function(require,exports,module){
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DetailView = {},
		DataSet = require("./complaintreplydialog-ds"),
		user = Utils.getUser(),
		menuId = Utils.request('menuId'),
		BizCommonUtils = require('bizcommon').bizutils;
	
	var dsComplaintsReply = DataSet.dsComplaintsReply;
	
	dsComplaintsReply.queryUrl("/cl-restapi/complaint/query.do");
	dsComplaintsReply.recordClass("com.chenlai.cloud.complaint.complaints.Complaint");
	
	// 拼接页面
	var content = '<div class="panel panel-default">';
	content += '<div class="panel-body">';
	content += '<div class="form-horizontal" data-jslet=\'dataset:"dsComplaintsReply"\' id="reply">';
	// -----------------第一行
	content += '<div class="form-group form-group-sm">';
	// 投诉流水号
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"complaintNo"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"complaintNo"\'></input></div>';
	// 投诉时间
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"complaintTime"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"complaintTime"\'></input></div>';
	// 投诉网点
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"complaintBranch"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"complaintBranch"\'></input></div>';
	// 投诉人
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"complainter"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"complainter"\'></input></div>';
	content += '</div>';
	
	// -----------------第二行
	content += '<div class="form-group form-group-sm">';
	// 联系电话
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"contactsPhone"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"contactsPhone"\'></input></div>';
//	// 投诉单号类型
//	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"complaintWayNoTypeId"\'></label>';
//	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"complaintWayNoTypeId"\'></input></div>';
	// 投诉单号
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"wayBillNo"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"wayBillNo"\'></input></div>';
	// 投诉类型
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"complaintType"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"complaintType"\'></input></div>';
	content += '</div>';
		
	// -----------------第三行
	content += '<div class="form-group form-group-sm">';
	// 被投诉网点
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"complaintedBranch"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"complaintedBranch"\'></input></div>';
	// 被投诉人
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"complaintedPeople"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"complaintedPeople"\'></input></div>';
	// 索赔金额
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"claimAmount"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"claimAmount"\'></input></div>';
	// 赔偿金额
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"payforAmount"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"payforAmount"\'></input></div>';
	content += '</div>';
	
	// -----------------第四行
	content += '<div class="form-group form-group-sm">';
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"complaintContent"\'></label>';
	content += '<div class="col-sm-11"><textarea data-jslet=\'type:"DBTextArea",field:"complaintContent"\' style="height: 60px "></textarea></div>';
	// -----------------第五行
	content += '<div class="form-group form-group-sm">';
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"attachUrlShow"\'></label>';
	content += '<div class="col-sm-11"><div data-jslet=\'type:"DBHtml",field:"attachUrlShow"\'></div></div>';
	// -----------------第六行
	content += '<div class="form-group form-group-sm">';
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"replyInfo"\'></label>';
	content += '<div class="col-sm-11"><textarea data-jslet=\'type:"DBTextArea",field:"replyInfo"\' style="height: 80px "></textarea></div>';
	// -----------------第七行
	content += '<div class="form-group form-group-sm">';
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"handleResult"\'></label>';
	content += '<div class="col-sm-11"><textarea data-jslet=\'type:"DBTextArea",field:"handleResult"\' style="height: 60px "></textarea></div>';
	
	// -----------------第八行
	content += '<div class="form-group form-group-sm">';
	// 同意处理
	content += '<div class="col-sm-1 fn-tr"><input type="checkbox" data-jslet=\'type:"DBCheckBox",field:"tongyichuli"\'></input></div>';
	content += '<label class="col-sm-2 fn-tl" data-jslet=\'type:"DBLabel",field:"tongyichuli"\'></label>';
	// 中心处理人
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"handler"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"handler"\'></input></div>';
	// 中心处理时间
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"handleTime"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"handleTime"\'></input></div>';
	// 中心处理网点
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"handleBranch"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"handleBranch"\'></input></div>';
	content += '</div>';
	
	// -----------------第九行
	content += '<div class="form-group form-group-sm">';
	// 审批通过
	content += '<div class="col-sm-1 fn-tr"><input type="checkbox" data-jslet=\'type:"DBCheckBox",field:"shenpitongguo"\'></input></div>';
	content += '<label class="col-sm-2 fn-tl" data-jslet=\'type:"DBLabel",field:"shenpitongguo"\'></label>';
	// 审批人
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"auditor"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"auditor"\'></input></div>';
	// 审批时间
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"auditTime"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"auditTime"\'></input></div>';
	// 审批网点
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"auditBranch"\'></label>';
	content += '<div class="col-sm-2"><input type="text" data-jslet=\'type:"DBText",field:"auditBranch"\'></input></div>';
	content += '</div>';
	
	// -----------------第十行
	content += '<div class="form-group form-group-sm">';
	content += '<label class="col-sm-1" data-jslet=\'type:"DBLabel",field:"replyContent"\'></label>';
	content += '<div class="col-sm-11"><textarea data-jslet=\'type:"DBTextArea",field:"replyContent"\' style="height: 80px;background-color: RGB(232,242,254); "></textarea></div>';
	
	content += '</div>';
	content += '</div>';
	content += '</div>';
	var $content = $(content);
	
	var dialog;
	var dialogOpenTime =0;
	// 回复
	DetailView.showPage = function(complaintNo,events) {
		dialog = Clui.createDialog({
			title: '投诉回复',
			bodyContent : $content,
			width: '80%',
	        height: '530'
		});
		dsComplaintsReply.query({"complaintNo":complaintNo}).done(function(data){
			var auditState = dsComplaintsReply.getFieldValue("auditState");
			setReplyFieldDefault(auditState);//取得状态，中心已处理的无法回复
			// 展示画面
			if(dialogOpenTime == 0){
			    jslet.ui.install($content[0], function(){
			    	top.globalModule.pageDone();
			    });
			}
			dialog.show();
			dialogOpenTime++;
		});
		// 回复保存
		dialog.saveHandler = function() {
			var auditState = dsComplaintsReply.getFieldValue('auditState');//中心已处理不能修改
			if(auditState ==2){
				Clui.show('此投诉已审批，不能回复！',null,"warning");
				return;
			}
			var replyContent = dsComplaintsReply.getFieldValue("replyContent");
			var complaintId = dsComplaintsReply.getFieldValue("complaintId");
			if(replyContent == null){
				Clui.alert("请先填写内容再保存！",null,"warning");
				return;
			}
			Utils.ajax({
				url : '/cl-restapi/complaint/savereply.do',
				data : {"complaintId": complaintId, "replyContent" : replyContent},
				successHandler : function(data){
					Clui.show("回复成功！");
					dialog.close();
					// 更新数据
					if(events){
						events.query();
					}
				}
			});
		};
	};
	
	//设置回复弹出窗字段的属性
	var setReplyFieldDefault = function(auditState){
		if(auditState == 0 || auditState == null){
			dsComplaintsReply.setFieldValue("tongyichuli",0);
			dsComplaintsReply.setFieldValue("shenpitongguo",0);
			dsComplaintsReply.getField("replyContent").readOnly(false);
		}
		if(auditState == 1){
			dsComplaintsReply.setFieldValue("tongyichuli",1);
			dsComplaintsReply.setFieldValue("shenpitongguo",0);
			dsComplaintsReply.getField("replyContent").readOnly(false);//中心已处理的无法回复
		}
		if(auditState == 2){
			dsComplaintsReply.setFieldValue("tongyichuli",1);
			dsComplaintsReply.setFieldValue("shenpitongguo",1); 
			dsComplaintsReply.getField("replyContent").readOnly(true);//中心已处理的无法回复
		}
		dsComplaintsReply.getField("tongyichuli").readOnly(true);
		dsComplaintsReply.getField("shenpitongguo").readOnly(true);
		dsComplaintsReply.getField("complaintNo").readOnly(true);
		dsComplaintsReply.getField("complaintBranch").readOnly(true);
		dsComplaintsReply.getField("complaintTime").readOnly(true);
		dsComplaintsReply.getField("complainter").readOnly(true);
		dsComplaintsReply.getField("contactsPhone").readOnly(true);
		dsComplaintsReply.getField("complaintWayNoTypeId").readOnly(true);
		dsComplaintsReply.getField("wayBillNo").readOnly(true);
		dsComplaintsReply.getField("complaintType").readOnly(true);
		dsComplaintsReply.getField("complaintedBranch").readOnly(true);
		dsComplaintsReply.getField("complaintedPeople").readOnly(true);
		dsComplaintsReply.getField("claimAmount").readOnly(true);
		dsComplaintsReply.getField("payforAmount").readOnly(true);
		dsComplaintsReply.getField("complaintContent").readOnly(true);
		dsComplaintsReply.getField("replyInfo").readOnly(true);
		dsComplaintsReply.getField("handleResult").readOnly(true);
		dsComplaintsReply.getField("handler").readOnly(true);
		dsComplaintsReply.getField("handleTime").readOnly(true);
		dsComplaintsReply.getField("handleBranch").readOnly(true);
		dsComplaintsReply.getField("auditor").readOnly(true);
		dsComplaintsReply.getField("auditTime").readOnly(true);
		dsComplaintsReply.getField("auditBranch").readOnly(true);
	}
	
	// 图片预览/文件下载
	window.previewImage = function(obj){
		var url = obj.getAttribute('data-href');
		var filename = url;
		var extension = ['jpg','gif','png','bmp','BMP','JPG','JPEG','PNG','GIF'];
        var ext = Utils.parseURL(url).file.split('.')[1];
        url = Utils.getImageURL(user, url);
        if($.inArray(ext,extension) !== -1){
			Clui.previewImage(url);
		}else{
			obj.setAttribute('href',url);
			obj.setAttribute('download',filename);
		}
	}
	module.exports = DetailView;
});
