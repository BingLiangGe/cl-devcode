/**
 * Title: Waybillchildbills
 * Author: Lance.Lin
 * Date: 2015-02-11
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('utils'),
		Clui = require('clui'),
		DataSet = require('./waybillchildbills-ds');
	
	// 取得各个数据集
	var dswaybillchildbills = DataSet.dswaybillchildbills,
		dsWayBillRd = DataSet.dsWayBillRd,
		dsWayBillRb = DataSet.dsWayBillRb,
		dswaybillchildbill = DataSet.dswaybillchildbill;
	
	//用户信息
	var branchCode = sessionStorage.getItem('branchCode');
	
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	
	// 运单信息数据集 
	dswaybillchildbills.queryUrl('/cl-restapi/waybills/query.do');
	dswaybillchildbills.recordClass('com.chenlai.cloud.tms.waybill.WayBill');
	
	//目的地数据集
	dsWayBillRd.queryUrl(selectUrl);
	dsWayBillRd.query({bocode:'pub_destination'});
	
	//目的网点数据集
	dsWayBillRb.queryUrl(selectUrl);
	dsWayBillRb.query({bocode:'pub_branch'});

	//查询条件
	dsCriteria = dswaybillchildbill.clone('criteria', ['wayBillNo','childBillNo','branchCode']);
	dsCriteria.insertRecord();
	
	 var skipTextareaChange = false;
	    dsCriteria.onFieldChange(function(fieldName, fieldValue){
	   	   if(!skipTextareaChange && fieldName == "wayBillNo") {
	   		   skipTextareaChange = Utils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
	   			   Clui.show('单号最多输入500行数');
	   		   });
	   	   }
	    });

	/**
	 * 事件组
	 */
	var events = {
		querywaybillchildbills : function() {
			//只能查询当前网点的信息
			dsCriteria.setFieldValue('branchCode', branchCode);
			dswaybillchildbills.query(dsCriteria.getRecord());
		},
		
		criteriaCancel : function() {
			dsCriteria.cancel();
		},
	};
	
	//点击事件
	var eventMap = {
		'#btnSearch click' : events.querywaybillchildbills,
		'#btnCancle click' : events.criteriaCancel,
		'#btnwaybillchildbills click' : events.wayBillwaybillchildbills,
	}
	//启用事件
	Utils.fireEvent(eventMap);
	
	//删除确认
	DataSet.showConfirmDelete = function(){
		Clui.confirm('您确认删除吗?',function(){
			dswaybillchildbills.deleteRecord();
		});
	}
	
	//适应全屏
	Utils.autoPageSize(55);
	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});
