/*
 * Title:群发消息查询
 * Author: abin.ge
 * Date: 2015-10-21
 */
define(function(require) {
	var $ = require("$"), 
		jslet = require("jslet-ui"), 
		Clui = require("clui"),
		CKEDITOR = require('ckeditor'),
		Utils = require("common").utils;
	    DataSet = require("./msgpublishquery-ds")
	    
	    dsInfoMsgpublishCriteria =DataSet.infoMsgpublishCriteria,
	    dsInfoMsgpublish = DataSet.dsInfoMsgpublish;
	    dsInfoMsgpublish.recordClass('com.chenlai.cloud.boss.onlinemessage.entity.InfoMsgpublish');
	    dsInfoMsgpublish.queryUrl("/cl-restapi/bulkmessaging/getmsgpublish.do"); 
		
	    
	    var BizCommonUtils = require("bizcommon").bizutils;
	    var menuId = Utils.request('menuId'); 
	    

	  //事件组
		var events = {
				//查询
				btnQuery:function(){
			    	if(dsInfoMsgpublishCriteria.confirm()) {
			    		var queryData = dsInfoMsgpublishCriteria.getRecord();
			    		var timeStart = dsInfoMsgpublishCriteria.getFieldValue('publishTime',0).getTime();
						var timeEnd = dsInfoMsgpublishCriteria.getFieldValue('publishTime',1).getTime();
						if((timeEnd - timeStart)/(1000*60*60*24) > 31){
							Clui.show('发布时间查询跨度不能超过一个月！');
							return false;
						}else if((timeEnd - timeStart)/(1000*60*60*24) > 31){
							Clui.show('发布时间查询跨度不能超过一个月！');
							return false;
						}else{
							dsInfoMsgpublish.query(dsInfoMsgpublishCriteria.getRecord());
						}
					}
				},
				//取消
				btnCancel:function(){
					dsInfoMsgpublishCriteria.dataList(null);
					//设置默认时间为当天00：00:00；
					var etd = new Date();
					etd.setHours(0);
					etd.setMinutes(0);
					etd.setSeconds(0);
					dsInfoMsgpublishCriteria.setFieldValue('publishTime', etd, 0);
					//设置默认时间为当天23：59:59；
					var eta = new Date();
					eta.setHours(23);
					eta.setMinutes(59);
					eta.setSeconds(59);
					dsInfoMsgpublishCriteria.setFieldValue('publishTime', eta, 1);
				}
			}
	                  
	    
	    
	   // 设置默认值
		datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		datestart.setDate(datestart.getDate());
		// 设置默认时间为当天23:59:59；
		dateend = new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		
		dsInfoMsgpublishCriteria.setFieldValue('publishTime', datestart, 0);
		dsInfoMsgpublishCriteria.setFieldValue('publishTime', dateend, 1);
		
		//创建弹出窗
		var dialog = Clui.createDialog({
			title : '消息内容',
			contentId : 'dialogmsgContent',
			width : 750,
			height : 500,
			buttons:[]
		});

		DataSet.showConfirmPage = function() {
		var msgContent = dsInfoMsgpublish.getFieldValue('msgContent');
		$("#html").html(msgContent);
		dialog.show();
		};
        
		
		//-----------------消息明细信息Start
		
		var MsgPublishDetailInfo = require('msgpublishdetaildialog');
		
		var msgPublishDetail = new MsgPublishDetailInfo({root:"#publishDetailWin"});
		//消息发布明细
		function showMsgPublishDetailWin(){
			var msgId = dsInfoMsgpublish.getFieldValue('msgId');
			msgPublishDetail.queryPublishDetail(msgId);
			msgPublishDetailDialog.show();
		} 
		 
		//消息明细
		var msgPublishDetailDialog = Clui.createDialog({
			title: '消息明细',
			contentId: 'dialogPublishDetail',
			width: '95%',
	        height: 470,
	        buttons:[]
		});
		//----------消息明细信息END
		
		//内容详情页面
		var commandCellRender = {
				createCell: function (otd, colCfg) {
					var oDiv = document.createElement("div");
					var a = document.createElement("a");
					a.innerHTML = '详细';
					a.href = 'javascript:void(0);';
		            a.onclick=function(){
		            	window.setTimeout(DataSet.showConfirmPage, 1);
		        		DataSet.showConfirmPage();
		            }
		            oDiv.style.textAlign = 'center';
		            $(oDiv).addClass('tbl-cell-event')
		            otd.appendChild(oDiv);
		            oDiv.appendChild(a);
				}
		    };
		
		
		//消息发布明细
		var commandPublishCellRender = {createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '明细';
			a.href = 'javascript:void(0);';
	        a.onclick=function(){
	        	setTimeout(function(){
	        		showMsgPublishDetailWin();
	        	}, 1);
	        }
	        oDiv.style.textAlign = 'center';
	        $(oDiv).addClass('tbl-cell-event')
	        otd.appendChild(oDiv);
	        oDiv.appendChild(a);
		}};
		
		
		
		
		
		tblCfg = {type: "DBTable" ,  dataset: "dsInfoMsgpublish" ,  onlySpecifiedCol: true ,  rowHeight:28 ,
		          columns: [ 
		                    
		                     { field: "msgTitle" },
		                     {cellRender:  
		                     commandPublishCellRender, width:100, label:'操作'},
		                     {cellRender: commandCellRender , width:80 ,length : 5 , displayWidth : 8 , label:'消息内容'} , 
		                     { field: "msgId" } , 
		                     { field: "tenantId"} , 
		                     { field: "msgType"} ,
		                     { field: "publisher"}, 
		                     { field: "publishTime"}, 
		                   ]
					}; 
		
		var actions =  [
			{selector: '#btnSearch', evt:'click', func:events.btnQuery, actionCode: 'query'},
			{selector: '#btnCancel', evt:'click', func:events.btnCancel, actionCode: 'query'},
		];
		
		BizCommonUtils.createAction('b_onlinemessage_query', actions); 
	 
		
	   Utils.autoPageSize();
	   jslet.ui.install(null,function(){
			parent.globalModule.pageDone(menuId);
		});
});
	
