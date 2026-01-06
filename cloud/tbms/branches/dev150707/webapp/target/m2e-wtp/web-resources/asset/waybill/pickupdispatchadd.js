/**
 * Title: add pickupdispatch
 * Author: Terry.Zhong
 * Date: 2015-03-03
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require("$"),
	    jslet = require("jslet-ui"),
	    Utils = require("common").utils,
	    Clui = require("clui"),
	    Cache = require("bizcommon").bizcache;//引入缓存包
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var accordion = parent.globalModule;
	var itemId = accordion.tabNav.getActivedItem().get('id');
	
	// 数据集
	var DataSet = require("./pickupdispatchadd-ds");
	
	// 定义查询地址
	var submitUrl = "/cl-restapi/pickupdispatch/save.do";
	var getUrl = "/cl-restapi/pickupdispatch/get.do";

	// 派车主数据集
	var dsPickupDispatch = DataSet.dsPickupDispatch;
	dsPickupDispatch.submitUrl(submitUrl);
	
	// 派车费用数据
	var dsPickupDispatchFee = DataSet.dsPickupDispatchFee;
	
	// 生成出车编号 
	getDispatchNo();
	
	//设置默认时间为当前时间
	dsPickupDispatch.setFieldValue('departureTime', new Date());
	dsPickupDispatch.setFieldValue('returnTime', new Date());
	
	/**
	 * 事件组
	 */
	var events = {
		doSave:function() {
			events.doHandle(1);
		},
		
		doCancel:function() {
			// 清除界面数据以防重复提交
			dsPickupDispatch.cancel();
			dsPickupDispatchFee.cancel();
			
			// 生成出车编号 
			getDispatchNo();
			
			//设置默认时间为当前时间
			dsPickupDispatch.setFieldValue('departureTime', new Date());
			dsPickupDispatch.setFieldValue('returnTime', new Date());
		},
		
		doBinding:function() {
			events.doHandle(2);
		},
		
		doHandle:function(action) {
			// 验证出车时间必须小于等于返回时间
			var departureTime = dsPickupDispatch.getFieldValue('departureTime');
			var returnTime = dsPickupDispatch.getFieldValue('returnTime');
			
			if(departureTime && returnTime) {
				if(departureTime.getTime() > returnTime.getTime()) {
					Clui.alert('出车时间不能早于返回时间!');
					return false;
				}
			}
			
			var doneEvent = dsPickupDispatch.submit();
			if(doneEvent) {
				doneEvent.done(function(data){
				   if(!data) { 
				        return;
				    }
					// 清除前取得上次的出车编号
					var dispatchNo = dsPickupDispatch.getFieldValue('dispatchNo');
					
					// 清除界面数据以防重复提交
					dsPickupDispatch.insertRecord();
					
					// 查询配置费用数据
			    	Cache.queryData("pub_fee").done(
	    			function(data) {
	    				dsPickupDispatchFee.dataList(data);
    					DataSet.dsPickupDispatchFee.fixedFilter('([stage]==2)');								
    					DataSet.dsPickupDispatchFee.filtered(true);
	    			});
			    	
			    	// 重新生成出车编号
			    	getDispatchNo();
			    	
					if(action == 1) {
						Clui.alert(data.errorMessage);
						
						//设置默认时间为当前时间
						dsPickupDispatch.setFieldValue('departureTime', new Date());
						dsPickupDispatch.setFieldValue('returnTime', new Date());
					} else {
						var accordion = parent.globalModule;
						// 打开派车绑定运单页面
						accordion.openMenu({
							menuid: 100100,
							name: '派车绑定运单',
							url: '/tbms/view/waybill/pickupdispatchbinding.html?dispatchno=' + dispatchNo +'&itemId='+itemId
						});
					}
				});
			}
		}
	};
    
	/**
	 * [F1:112],[F2:113],[F3:114],[F4:115],[F5:116],[F6:117]
	 * [F7:118],[F8:119],[F9:120],[F10:121],[F11:122],[F12:123]
	 */
    var keyMap = {
    	'119': function(){
    		events.doSave();
    	},
    	
    	'118': function(){
    		events.doBinding();
    	}
    };
    Utils.fireKeyEvent(keyMap);
    
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.doSave, actionCode: 'pickupdispatchedit'},
		{selector: '#btnCancel', evt:'click', func:events.doCancel, actionCode: 'pickupdispatchedit'},
		{selector: '#btnBinding', evt:'click', func:events.doBinding, actionCode: 'pickupdispatchedit'}
	];
	BizCommonUtils.createAction('wb_pickupdispatch_menu', actions);
	
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
	//供应商模糊查询
	window.doGetSupplierFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'supplierCode';
		else return 'supplierName';
	};
	
	//获取出车编号
	function getDispatchNo(){
		Utils.ajax({
	    	url: getUrl,
			data: {},
			successHandler: function(data,textStatus,jqXHR){
				if(data){
					dsPickupDispatch.setFieldValue('dispatchNo',data);
				}else{
					dsPickupDispatch.setFieldValue('dispatchNo','未生成');
				}
			},
			error: function(jqXHR,textStatus,errorThrown){
				console.error("请求异常，请稍后重试！");
			}
	    });
	}
	dsPickupDispatch.focusEditControl("vehicleNo");
});