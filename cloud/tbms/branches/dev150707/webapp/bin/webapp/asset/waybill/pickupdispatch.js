/**
 * Title: PickupDispatch
 * Author: Lance.Lin
 * Date: 2015-03-03
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./pickupdispatch-ds'),
		DetailView = require('./waybilldetail');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	// 取得各个数据集
	var dsPickupDispatch = DataSet.dsPickupDispatch,
		dsCriteria = DataSet.dsCriteria,
		dsTransportType = DataSet.dsTransportType,
		dsWayBill = DataSet.dsWayBill;
	
	//用户信息
	var branchCode = user.branchCode;
	
	// 定义查询地址
	var queryUrl = '/cl-restapi/pickupdispatch/querydispatchno.do';
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	
	// 初始化控件 
	dsPickupDispatch.queryUrl('/cl-restapi/pickupdispatch/querydispatch.do');
	
	//设置默认时间为当天00：00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	
	//设置默认时间为当天23：59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	
	//出车时间
	dsCriteria.setFieldValue('departureTime', etd, 0);
	dsCriteria.setFieldValue('departureTime', eta, 1);
	
	//设置默认状态：0-未绑定
	dsCriteria.setFieldValue('bindOrderState', '0');
	
	var skipTextareaChange = false;
	dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "dispatchNo") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   }
   	   
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "departureTime") {
    	   window.setTimeout(function(){
    		    dtd = dsCriteria.getFieldValue('departureTime',0).getTime();
				dta = dsCriteria.getFieldValue('departureTime',1).getTime();
				if((dta - dtd)/(1000*60*60*24) > 31){
					Clui.show('时间查询跨度不能超过一个月！');
					return false;
				}
    	   }, 300);
   	   }
    });
	
	/**
	 * 事件组
	 */
	var events = {
		querypickupdispatch : function() {
			//只能查询当前网点的信息
			dsCriteria.setFieldValue('branchCode', branchCode);
			if(dsCriteria.confirm()) {
				var dtd = dsCriteria.getFieldValue('departureTime',0).getTime();
				var dta = dsCriteria.getFieldValue('departureTime',1).getTime();
				
				if((dta - dtd)/(1000*60*60*24) > 31){
					Clui.show('时间查询跨度不能超过一个月！');
					return false;
				}else{
					dsPickupDispatch.query(dsCriteria.getRecord());
				}
			}
		},
		
		criteriaCancel : function() {
			dsCriteria.dataList(null);
			
			//设置默认时间为当天00：00:00；
			var etd = new Date();
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			
			//设置默认时间为当天23：59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			
			//出车时间
			dsCriteria.setFieldValue('departureTime', etd, 0);
			dsCriteria.setFieldValue('departureTime', eta, 1);
			
			//设置默认状态：0-未绑定
			dsCriteria.setFieldValue('bindOrderState', '0');
		}
	};
	
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.querypickupdispatch, actionCode: 'pickupdispatchquery'},
		{selector: '#btnCancle', evt:'click', func:events.criteriaCancel, actionCode: 'pickupdispatchquery'}
	];
	BizCommonUtils.createAction('wb_pickupdispatch_query', actions);
	
	// 根据运单号查询数据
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
		title : '详细信息',
		contentId : 'dialogContent',
		width: '92%',
        height: '500',
		buttons:[]
	});
	
	window.newDialog = Clui.createDialog({
		title : '绑定派车',
		contentId : 'dialog',
		width: '92%',
        height: '530',
		buttons:[],
		cancel: function(){
			// 绑定页面返回时自动刷新
			events.querypickupdispatch();
        }
	});
	
	/**
	 * 弹出派车明细页面
	 */
	DataSet.showPage = function(action){
		//获取点击的当前行的出车编号
		var dispatchNo = DataSet.dsPickupDispatch.getFieldValue('dispatchNo');
		
		// 明细页面
		if(action == 1) {
			//获取运输类型信息
			dsTransportType.queryUrl(selectUrl);
			dsTransportType.query({bocode:'pub_transporttype'});
			
			//打开对话框
			dialog.show();
			
			// 加载数据
			doQueryData(dispatchNo);
		} else {			
			//创建弹出窗
			$("#iframe").attr('src','/tbms/view/waybill/pickupdispatchbinding.html?dispatchno=' + dispatchNo);
			newDialog.show();
		}
	};
	
	// 弹出运单明细对话框
	DataSet.showDetailPage = function(wayBillNo, action){
		DetailView.showPage(wayBillNo, action);
	};
	
	//适应全屏
	Utils.autoPageSize(135);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});
