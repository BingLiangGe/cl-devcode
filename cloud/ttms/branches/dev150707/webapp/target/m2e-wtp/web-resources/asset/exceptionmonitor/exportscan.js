/**
 * Title: exceptionmonitor
 * Author: gavin
 * Date: 2015-4-14
 */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./exportscan-ds');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var dsExportScan=DataSet.dsExportScan;
	dsExportScan.recordClass("com.chenlai.cloud.ttms.express.entity.ExportScanModel");
	initialize();
	function initialize(){
		//构建Tab控件
		tabCfg = {
			type: "TabControl", 
			selectedIndex: 0, 
			newable:false,
			onSelectedChanged: doOnSelectedChanged, 
			items: [
				{header: "未导出",   id:"id-0", closable: false,  divId: "p1"},
				{header: "导出异常", id:"id-1", closable: false,  divId: "p2"},
				{header: "导出重复", id:"id-2", closable: false,  divId: "p3"}
			]
		};
	    statistical();
	}
	/**
	 * 统计各项条数
	 */
	function statistical(){
		$.ajax({
			   type: "POST",
			   url: "/cl-restapi/exportscan/statistical.do",
			   data: {},
			   dataType: "json",
			   success: function(data){
				    if(data.status==1){
				   		$("#st-none").html(data.st0);
				   		$("#st-ept").html(data.st1);
				   		$("#st-repeat").html(data.st2);
				    }
			   }
			 });
		}
	//tab索引值,默认为第一个：0
	var tabIndex = 0;
	/**
	 * 切换tab事件
	 */
	function doOnSelectedChanged(oldIndex, newIndex){
		dsExportScan.selectAll(false);
		tabIndex = newIndex;
		//第一个Tab页的时候，newIndex为0，查询status=0,2的数据
		if(newIndex==0){
			dsExportScan.queryUrl('/cl-restapi/exportscan/query.do');
			dsExportScan.query({status:newIndex});	
		}
		//第三个Tab页的时候，newIndex为2，查询重复的数据
		if(newIndex==2){
			$("#mulSyncBtn").hide();
		    $("#mulAllBtn").hide();
			dsExportScan.queryUrl('/cl-restapi/exportscan/repeat.do');
        	dsExportScan.query();
		}
		
		//第二个Tab页的时候，newIndex为1，查询status=2的数据
		if(newIndex==1){
		    $("#mulSyncBtn").show();
		    $("#mulAllBtn").show();
		    dsExportScan.getField('comments').visible(true);
			jslet('#tblExportScan').renderAll();
			dsExportScan.queryUrl('/cl-restapi/exportscan/queryException.do');
			dsExportScan.query({status:newIndex});	//status=0
		 }
	}
	function requery(){
		var stauts = 0;
   		stauts = tabIndex;
   		//在同步的时候，第一个Tabl页面中的tabIndex为0
   		if(tabIndex==2){
   			dsExportScan.queryUrl('/cl-restapi/exportscan/repeat.do');
   			stauts = 2;
   		}
   		//在同步的时候，第二个Tabl页面中的tabIndex为1,查询status=2的数据
   		if(tabIndex==1){
   			dsExportScan.queryUrl('/cl-restapi/exportscan/queryException.do');
   			stauts = 2;
   		}
   		//当tabIndex为0的时候，查询status=0，2的数据
   		if(tabIndex==0){
   			dsExportScan.queryUrl('/cl-restapi/exportscan/query.do');
   			stauts = 2;
   		}   		
   	    //用于操作后的刷新动作
   		dsExportScan.query({status:stauts});
		statistical();    		
	}
	/**
   	 * 批量提交回调方法
   	 */
	function callback(model){
		requery();
		Clui.alert("同步成功。",null,"success");
	}
	
	/**
	 * 全部导出
	 */
	function submitAll() {
		dsExportScan.selectAll(true);
		submitSelectedData();
	}
	/**
	 * 批量导出
	 */
	function submitSelectedData(){
		 if(dsExportScan.selectedRecords().length==0){
			 alert('请选择导入数据');
			 return;
		 }
		dsExportScan.submitSelected("/cl-restapi/exportscan/export.do", true).done(callback);
	}

	var actions =  [
	        		{selector: '#mulSyncBtn', evt:'click', func:submitSelectedData, actionCode: 'transitbill_edit'},
	        		{selector: '#mulAllBtn', evt:'click', func:submitAll, actionCode: 'transitbill_edit'},
	        	];
	BizCommonUtils.createAction('pda_transitbill', actions);
	
	Utils.autoPageSize(120);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});