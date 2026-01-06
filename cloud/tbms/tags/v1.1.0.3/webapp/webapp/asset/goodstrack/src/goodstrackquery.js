/**
 * Title: goodstrackquery
 * Author: wolf.lang
 * Date: 2015-03-05
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("utils"),
		Clui = require("clui"),
		DataSet = require("./goodstrackquery-ds"),
		DetailView = require('../../waybill/src/waybilldetail');
		
	//取得数据集
	var dsTable = DataSet.dsTable,
		dsDialog = DataSet.dsDialog,
		goodsTrackCriteria = DataSet.goodsTrackCriteria;
	
	// 初始化控件
	dsTable.dataList(null);
	dsTable.queryUrl('/cl-restapi/goodstrackquery/query.do');
	dsTable.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
	
	dsDialog.queryUrl('/cl-restapi/goodstrackquery/querydetail.do');
	dsDialog.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
	
	//新建一个弹出框
	var dialog = Clui.createDialog({
		title: '货物跟踪查询',
		contentId: 'goodstrackquery',
		width: '80%',
        height: 380,
        buttons:[]
	});
	
	DataSet.showPage = function(){
		var wayBillNo = dsTable.getFieldValue('waybillno');
		DetailView.showPage(wayBillNo, 1);
	};
	
	//弹出框绑定事件
	DataSet.showEditDialog=function(){
		var waybillno = dsTable.getFieldValue('waybillno');
		dsDialog.query({'waybillno':waybillno}).done(function(){
			dialog.show();			
		});
	};
	
	/**
	 * 事件组
	 */
	var events = {
		queryForm : function() {
			var query = goodsTrackCriteria.getRecord();
			if(query){
				dsTable.query(query).done(function(result){
					if(result.main.length==0){	//说明没有查询到数据，给出提示信息
						Clui.show('无查询记录，请重新输入查询条件');
					}
				});
			}else{
				Clui.show('请输入运单号');
			}
		},
		
		criteriaCancel : function() {
			goodsTrackCriteria.cancel();
		}
	};
	
//	var eventMap = {
//		"#btnSearch click" : events.queryForm,
//		"#btnCancel click" : events.criteriaCancel
//	};
//	
//	//启用事件
//	Utils.fireEvent(eventMap);
	
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.queryForm, actionCode: 'goodstrackquery_query'},
	            	{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'goodstrackquery_query'},	            	            	
	            ];

	Utils.createAction('st_goodstracking_goodstrackquery', actions);
	
	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});