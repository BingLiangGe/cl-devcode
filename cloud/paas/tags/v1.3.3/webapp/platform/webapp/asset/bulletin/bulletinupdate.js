/*
 * Title: 公告维护JS 
 * Author: summer.wu 
 * Date: 2015-03-06
 */
define(function(require) {

	var $ = require("$"), 
		Clui = require("clui"), 
		jslet = require("jslet-ui"), 
		DataSet = require("./bulletinupdate-ds"), 
		Utils = require("common").utils;

	var dsDataCriteria=DataSet.dsDataCriteria,
		dsSubBranch=DataSet.dsSubBranch,
	    dsBulletin=DataSet.dsBulletin;
		
		dsBulletin.recordClass('com.chenlai.cloud.paas.bulletin.Bulletin');
		dsBulletin.queryUrl("/cl-restapi/bulletin/getpublishbulletin.do");
		dsBulletin.submitUrl("/cl-restapi/bulletin/deletebulletin.do");
		
		//设置默认值
		datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		datestart.setDate(datestart.getDate()-7);
		//设置默认时间为当天23:59:59；
		dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		
		dsDataCriteria.setFieldValue('createTime', datestart, 0);
		dsDataCriteria.setFieldValue('createTime',dateend, 1);
		
		//得到当前网点的code
		var branchCode = sessionStorage.getItem('branchCode');
		
		//查询
		function query() {
			if (dsDataCriteria.confirm()) {
				var doneEvent = dsBulletin.query(dsDataCriteria.getRecord());
				if (doneEvent) {
					doneEvent.done(function(result) {
						if (result && result.main) {
							//处理附件为null的情况
							var data = result.main;
							for (var i = 0; i < data.length; i++) {
								var  showUrl ="<a target='_blank'  style='color:blue!important' data-href='null' onclick='previewImage(this)'>null</a>";
							if(data[i].attachShow == showUrl){
								data[i].attachShow = "<a target='_blank'  style='color:blue!important' data-href='null' onclick='previewImage(this)'></a>";
								}	
							}
							dsBulletin.dataList(data);
						}
					})
				}
			  }
			}
		
		// 构建事件
		var event = {
			cancel : function() {
				if (dsDataCriteria) {
					dsDataCriteria.deleteRecord();
					dsDataCriteria.cancel();
					//设置默认值
					datestart = new Date();
					datestart.setHours(0);
					datestart.setMinutes(0);
					datestart.setSeconds(1);
					datestart.setDate(datestart.getDate()-7);
					//设置默认时间为当天23:59:59；
					dateend= new Date();
					dateend.setHours(23);
					dateend.setMinutes(59);
					dateend.setSeconds(59);
					
					dsDataCriteria.setFieldValue('createTime', datestart, 0);
					dsDataCriteria.setFieldValue('createTime',dateend, 1);
				}
			},
			
			
			query : function() {
				query();
			},
		};
		
		
		var actions =  [
		        		{selector: '#btnCancel', evt:'click', func:event.cancel, actionCode: ''},
		        		{selector: '#btnSearch', evt:'click', func:event.query, actionCode: 'bulletin_update_query'},
		        	];
		
	    Utils.createAction('pub_bulletin_update', actions);
		
		//创建弹出窗
		var dialog = Clui.createDialog({
			title : '公告内容',
			contentId : 'dialogBulletinContent',
			width : 750,
			height : 500,
			buttons:[]
		});
		
		DataSet.showConfirmPage = function() {
			var bulletinContent = DataSet.dsBulletin.getFieldValue('bulletinContent');
			$("#html").html(bulletinContent);
			dialog.show();
		};
		
		window.deleteAction = function() {
			//删除权限管理
			var branchCode =  DataSet.dsBulletin.getFieldValue('publishBranchCode');
			var key = dsSubBranch.lookup('branchCode', branchCode, 'branchCode');
			if(key == null){
				Clui.show("您没有权限删除此公告！");
				return;
			}
			var bulletinName =  DataSet.dsBulletin.getFieldValue('bulletinName');
			Clui.confirm('确定删除公告： '+bulletinName+' ?',function(){
				DataSet.dsBulletin.deleteRecord();
				var doneEvent=DataSet.dsBulletin.submit();
				if (doneEvent) {
					doneEvent.done(function(result) {
						 if(!result) { 
						        return;
						    }
						if (result) {
							console.log(result.extraInfo.result);
							if (result.extraInfo.result=="删除公告成功！") {
								Clui.alert("删除成功！");
							} else {
								Clui.alert("删除出现错误！");
							}
						} 
					})
				}
			})
		};
		
		//网点
		window.doGetFilterByBranch=function(lkds, inputValue) {
			var c = inputValue.substring(0, 1);
			if (c >= '0' && c <= '9') return 'branchCode';
			else return 'branchName';
		};
		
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
	
	Utils.autoPageSize(100);
	jslet.ui.install(null, parent.globalModule.pageDone);
	

});
	
	