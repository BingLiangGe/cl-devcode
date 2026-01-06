/**
 * Title: PickupMaintain
 * Author: Lance.Lin
 * Date: 2015-03-03
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./pickupmaintain-ds');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	// 取得各个数据集
	var dsPickupMaintain = DataSet.dsPickupMaintain,
		dsCriteria = DataSet.dsCriteria,
		dsWayBill = DataSet.dsWayBill;
	
	// 定义查询地址
	var queryUrl = '/cl-restapi/pickupdispatch/querydispatchno.do';
	
	// 初始化控件 
	dsPickupMaintain.queryUrl('/cl-restapi/pickupdispatch/querydispatch.do');
	
	//设置默认时间为当天00：00:00；
	date = new Date();
	date.setHours(0);
	date.setMinutes(0);
	date.setSeconds(0);
	//出车时间
	dsCriteria.setFieldValue('departureTime', date, 0);
	dsCriteria.setFieldValue('departureTime', new Date(), 1);
	//返回时间
	dsCriteria.setFieldValue('returnTime', date, 0);
	dsCriteria.setFieldValue('returnTime', new Date(), 1);
	//设置默认状态：0-未绑定
	dsCriteria.setFieldValue('bindOrderState', '0');
	
	/**
	 * 事件组
	 */
	var events = {
		querypickupmaintain : function() {
			dsPickupMaintain.query(dsCriteria.getRecord());
		},
		
		criteriaCancel : function() {
			dsCriteria.cancel();
		}
	};
	
	//点击事件
	var eventMap = {
		'#btnSearch click' : events.querypickupmaintain,
		'#btnCancle click' : events.criteriaCancel,
	}
	//启用事件
	Utils.fireEvent(eventMap);
	
	 //根据运单号查询数据
	function doQueryData(dispatchNo) {
		// 参数键值对
		var params = {
			dispatchNo : dispatchNo
		};
		
		// 发起查询
	    Utils.ajax({
	    	url: queryUrl,
			data: params,
			successHandler: function(data,textStatus,jqXHR){
				// 运单数据
		    	dsWayBill.dataList(data.main);
			},
			error: function(jqXHR,textStatus,errorThrown){
				console.error("请求异常，请稍后重试！");
			}
	    });
	}
	
	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '派车绑定运单',
		contentId : 'dialogContent',
		width: 1400,
        height: 830,
		buttons:[]
	});
	
	//派车绑定运单
	DataSet.showPage = function(){
		//获取点击的当前行的出车编号
		var dispatchNo = DataSet.dsPickupMaintain.getFieldValue('dispatchNo');
	
		//打开对话框
		dialog.show();
		// 加载数据
		doQueryData(dispatchNo);
	}
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
