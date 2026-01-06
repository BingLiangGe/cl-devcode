/**
 * Title: waybillquery
 * Author: Vincent.deng
 * Date: 2015-12-23
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		DataSet = require('./waybillquery-ds'),
		moment = require('moment'),
		DetailView = require('./waybilldetail'),
		AreaDs =require("area-common-ds");
	var ENI = require('common').ENI;
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	// 取得各个数据集
	var dsOrder = DataSet.dsOrder,
	    dsCriteria = DataSet.dsCriteria,
	    dsComment = DataSet.dsComment;
				
	// 从本地缓存中读取数据
	var branchCode = user.branchCode;
	
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	//编写查找路径
	dsOrder.queryUrl('/cl-restapi/waybill/findwaybill.do');
	
	//设置默认时间为当天00：00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsCriteria.setFieldValue('createTime', etd, 0);
	//设置默认时间为当天23：59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsCriteria.setFieldValue('createTime', eta, 1);
	

	DataSet.showPage = function(data){
		//获取参数
		var waybillNo = data.waybillNo;		
		var action = data.action;
		
		// 当前所在位置
		if(action == 3){		
			dialog.show(waybillNo);		        
		}		
		if(action == 1){
			DetailView.showPage(waybillNo, action);
		}
		if(action == 2){						
			DetailView.showPage(waybillNo, 2, function(result){
				if(result) {
					orderNo.query(dsCriteria.getRecord());
				}
			});
		}
	};

   var dialog = Clui.createDialog({
		title: '取消原因',
		contentId: 'Cancel',
		width: 600,
        height: 150,
        buttons:[]
	});
	/**
	 * 事件组
	 */
	var events = {
		//订单查询
		queryOrder : function() {
			if(dsCriteria.confirm() && verificationTime()) {
				$('body').showLoading();
				dsOrder.query(dsCriteria.getRecord()).done(function(data) {
					dsOrder.dataList(data.main);
					$('body').hideLoading();
				});
			}
		},
		
		//运单信息导出
		exports: function(){
			//1. 打开模板选择窗口
			var data = dsOrder.dataList();
			if(data != null){
				openExportTemplateWin();
			}else{
				Clui.alert("没有需要导出的数据。");
			}
			/*TODO.以下是数据导出逻辑，先不能删除
		    	var fileName = '运单信息.xlsx', data = dsWayBill.exportCsv(true, true);
			 *ENI.exports(data, fileName);;*/
		},
		
		//查询条件清空
		criteriaCancel : function() {
			dsCriteria.dataList(null);
			//设置默认时间为当天00：00:00；
			var etd = new Date();
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			dsCriteria.setFieldValue('createTime', etd, 0);
			//设置默认时间为当天23：59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('createTime', eta, 1);
			//DataSet.dsCriteria.setFieldValue('dispatchBranch', branchCode);
		},
	
		//提交保存
		saveConfirm : function(){
					
		},
		
		//标签打印
		printOrderTag : function(){
			var datas = dsOrder.dataList();
			if(!datas || datas.length == 0) {
				Clui.alert('没有数据结果！', null, 'warning');
				return false;
			}
			
			var records = [new Object()];
			records[0].orderNo = dsOrder.getFieldText("orderNo");
			records[0].senderCustomer = dsOrder.getFieldText("senderCustomer");
			records[0].senderTel = dsOrder.getFieldText("senderTel");
			records[0].senderAddress = dsOrder.getFieldText("pickupAddress");
			records[0].receiverCustomer = dsOrder.getFieldText("receiverCustomer");
			records[0].receiverAddress = dsOrder.getFieldText("receiverAddress");
			records[0].totalFreight = dsOrder.getFieldText("totalFreight");
			records[0].paymentGoods = dsOrder.getFieldText("paymentGoods");
			records[0].otherFee = dsOrder.getFieldText("otherFee");
			records[0].createTime = dsOrder.getFieldText("createTime");
			records[0].comments = dsOrder.getFieldText("comments");
			//将编码转换为名称
			records[0].receiverDestination = dsOrder.getFieldText("receiverDestination");//目的地
			records[0].dispatchBranch = dsOrder.getFieldText("dispatchBranch");//派送网点
			records[0].state = dsOrder.getFieldText("state");//订单状态
			records[0].transportTypeId = dsOrder.getFieldText("transportTypeId");//运输类型
			records[0].receiverProvince = dsOrder.getFieldText("receiverProvince");//收件人省份
			records[0].receiverCity = dsOrder.getFieldText("receiverCity");//收件人城市
//			records[0].receiverDistrict = dsOrder.getFieldText("receiverDistrict");//收件人区县
//			records[0].receiverStreet = dsOrder.getFieldText("receiverStreet");//收件人街道
			
			BizCommonUtils.printReport({'d_odr_order': records},user.tenantId, '标签打印');
		},
		
		//导出数据
		exportOrder : function(){
			var rows = dsOrder.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。",null,"error");
				return;
			}
		    var fileName = '订单数据.xlsx', data = dsOrder.exportCsv(true, true);
		    ENI.exports(data, fileName);	
		},
		
		//取消订单
		updateOrder : function(){
			var orderNo = dsOrder.getFieldValue("orderNo");
			
			dsOrder.submitUrl("/cl-restapi/order/updateOrder.do");
			dsOrder.submit({"orderNo" : orderNo}).done(function(data){
				dialog.close();
				if(data.main.lenhth > 0){
					Clui.show("设置成功");	
				}								
			});
			
		},
		
		//取消弹出框
		cancledialog : function(){
			dialog.close();
		},  
		
			
	};

	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryOrder, actionCode: ''},		
		{selector: '#btnCancle', evt:'click', func:events.criteriaCancel, actionCode: ''},		
		{selector: '#btnSaveConfirm', evt:'click', func:events.saveConfirm, actionCode: ''},
		{selector: '#btnPrintOrderTag', evt:'click', func:events.printOrderTag, actionCode: ''},
		{selector: '#btnExports', evt:'click', func:events.exportOrder, actionCode: ''},
		{selector: '#btnUpdateOrder', evt:'click', func:events.updateOrder, actionCode: ''},
		{selector: '#btnCancledialog', evt:'click', func:events.cancledialog, actionCode: ''}
		
		 
	];
	BizCommonUtils.createAction('od_order', actions);
	
    var skipTextareaChange = false;
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "orderNo") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入1000行数');
   		   },1000);
   	   };
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "createTime" && fieldValue != null) {
    	   window.setTimeout(function(){
    		   verificationTime();
    	   }, 300);
   	   }
       
       // 隐藏与显示订单编号字段
       if(fieldName == "queryType" && fieldValue == '2') {
    	   dsOrder.getField("orderNo").visible(true);
   	   }else if(fieldName == "queryType" && fieldValue == '1'){
   		   dsOrder.getField("orderNo").visible(false);
   	   }
       jslet('#order_query').renderAll();
    });
    
    //时间验证
	function verificationTime(){
	   etd = dsCriteria.getFieldValue('createTime',0).getTime();
  	   eta = dsCriteria.getFieldValue('createTime',1).getTime();
  	   if((eta - etd)/(1000*60*60*24) > 31){
  		   Clui.show('下单时间查询跨度不能超过一个月！');
  		   return false;
  	   }
		return true;
	}
    
    //适应全屏
	Utils.autoPageSize(170);
    
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
	
	dsCriteria.focusEditControl('orderNo');
	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	// 目的地按编码及名称搜索
	window.doGetDestinationFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	
});
