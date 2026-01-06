/**
 * Title: PickupDispatch
 * Author: Lance.Lin
 * Date: 2015-03-03
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('utils'),
		Clui = require('clui'),
		DataSet = require('./pickupdispatch-ds'),
		DetailView = require('./waybilldetail');
	
	var accordion = parent.globalModule;
	var itemId = accordion.tabNav.getActivedItem().get('id');
	
	// 取得各个数据集
	var dsPickupDispatch = DataSet.dsPickupDispatch,
		dsCriteria = DataSet.dsCriteria,
		dsTransportType = DataSet.dsTransportType,
		dsWayBill = DataSet.dsWayBill;
	
	//用户信息
	var branchCode = sessionStorage.getItem('branchCode');
	
	// 定义查询地址
	var queryUrl = '/cl-restapi/pickupdispatch/querydispatchno.do';
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	
	// 初始化控件 
	dsPickupDispatch.queryUrl('/cl-restapi/pickupdispatch/querydispatch.do');
	
	// 车牌号信息数据集
	var dsVehicle = DataSet.dsVehicle;
	dsVehicle.queryUrl('/cl-restapi/pickupdispatch/querydispatch.do');
	dsVehicle.query();
	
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
	//返回时间
	dsCriteria.setFieldValue('returnTime', new Date(etd.getTime()), 0);
	dsCriteria.setFieldValue('returnTime', new Date(eta.getTime()), 1);
	//设置默认状态：0-未绑定
	dsCriteria.setFieldValue('bindOrderState', '0');
	
	var skipTextareaChange = false;
	dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "dispatchNo") {
   		   skipTextareaChange = Utils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   }
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "departureTime" || fieldName == "returnTime") {
    	   window.setTimeout(function(){
    		    dtd = dsCriteria.getFieldValue('departureTime',0).getTime();
				dta = dsCriteria.getFieldValue('departureTime',1).getTime();
				rtd = dsCriteria.getFieldValue('returnTime',0).getTime();
				rta = dsCriteria.getFieldValue('returnTime',1).getTime();
				if((dta - dtd)/(1000*60*60*24) > 31 || (rta - rtd)/(1000*60*60*24) > 31){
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
				dtd = dsCriteria.getFieldValue('departureTime',0).getTime();
				dta = dsCriteria.getFieldValue('departureTime',1).getTime();
				rtd = dsCriteria.getFieldValue('returnTime',0).getTime();
				rta = dsCriteria.getFieldValue('returnTime',1).getTime();
				if((dta - dtd)/(1000*60*60*24) > 31 || (rta - rtd)/(1000*60*60*24) > 31){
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
			//返回时间
			dsCriteria.setFieldValue('returnTime', new Date(etd.getTime()), 0);
			dsCriteria.setFieldValue('returnTime', new Date(eta.getTime()), 1);
			//设置默认状态：0-未绑定
			dsCriteria.setFieldValue('bindOrderState', '0');
		}
	};
	
	//点击事件
	var eventMap = {
		'#btnSearch click' : events.querypickupdispatch,
		'#btnCancle click' : events.criteriaCancel
	}
	//启用事件
	Utils.fireEvent(eventMap);
	
	// 根据运单号查询数据
	function doQueryData(dispatchNo) {
		// 参数键值对
		var params = {
			dispatchNo : dispatchNo
		};
		
		// 发起查询
	    $.post(queryUrl, params).done(function(data, textStatus, jqXHR) {
	    	// 运单数据
	    	dsWayBill.dataList(data.main);
	    });
	}
	
	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '详细信息',
		contentId : 'dialogContent',
		width: '80%',
        height: '60%',
		buttons:[]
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
			// 打开派车绑定运单页面
			accordion.openMenu({
				menuid: 100200,
				name: '派车绑定运单',
				url: '../waybill/pickupdispatchbinding.html?dispatchno=' + dispatchNo+'&itemId='+itemId
			});
		}
	};
	
	// 弹出运单明细对话框
	DataSet.showDetailPage = function(wayBillNo, action){
		DetailView.showPage(wayBillNo, action);
	};
	
	//适应全屏
	Utils.autoPageSize(75);
	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
	
});
