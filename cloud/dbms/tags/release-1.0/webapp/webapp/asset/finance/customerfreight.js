/**
 * Title: presort  
 * Author: arvin.yagn
 * Date: 2015-08-13
 * 预分拣管理
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$");
	var jslet = require("jslet-ui");
	var Utils = require("common").utils;
	var Clui = require("clui");
	var Cache = require("bizcommon").bizcache;
	var DataSet = require("./customerfreight-ds");
	var BizUtils = require("bizUtils");
	var AreaDs =require("area-common-ds");
	var CommonDs =require("order-common-ds");
	var ENI = require('common').ENI;
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	
	var orderDs = DataSet.orderDetail;
	var criteriaDs = DataSet.orderCriteria;
	//初始化表格
	orderDs.recordClass('com.chenlai.cloud.dms.order.entity.Order');
	orderDs.submitUrl('/cl-restapi/finance/savesettlement.do');
	orderDs.queryUrl('/cl-restapi/finance/queryorder.do');
	
	//初始化查询条件
	var initCriteria = function(){
		criteriaDs.insertRecord();
		var datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		var dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		DataSet.orderCriteria.setFieldValue('queryTimes', datestart, 0);
		DataSet.orderCriteria.setFieldValue('queryTimes', dateend, 1);
		DataSet.orderCriteria.setFieldValue('timeType', 1);
	}
	initCriteria();	 
	//日期验证
	criteriaDs.onFieldChange(function(fieldName, fieldValue) {
		
		 if( fieldName == "orderNos") {
			 BizCommonUtils.limitTextAreaLines(criteriaDs,fieldName,false,function(){
	   			   Clui.show('单号最多输入1000行数');
	   		  },1000);
	   	 };
		 if ( fieldName == "queryTimes") {
			var etd = criteriaDs.getFieldValue('queryTimes',0);
			var eta = criteriaDs.getFieldValue('queryTimes',1);
			if(etd && eta){
				if((eta.getTime() - etd.getTime())/(1000*60*60*24) > 31){
					Clui.show('订单日期查询跨度不能超过一个月！');
					return false;
				}
			}
		 }
	});
	
	var events = {
		doQuery:function(){
			//判断查询条件是否合法
			if(criteriaDs.confirm()) {
				var etd = criteriaDs.getFieldValue('queryTimes',0);
				var eta = criteriaDs.getFieldValue('queryTimes',1);
				if((eta.getTime() - etd.getTime())/(1000*60*60*24) > 31){
					Clui.show('订单日期查询跨度不能超过一个月！');
					return false;
				}
				
				//清空总计数量
				DataSet.sortNumDs.setFieldValue("totalFreight",0);
				DataSet.sortNumDs.setFieldValue("otherFee",0);
				//查询
				$('body').showLoading();
				orderDs.query(DataSet.orderCriteria.getRecord()).done(function(result){
					$('body').hideLoading();
				});
			}
		},
		doCancel:function(){
			criteriaDs.cancel();
			initCriteria();
		},
		/** 结算 */
		doSettlement : function(){
			var orderDetail = orderDs;
			var records = orderDetail.selectedRecords();
			if(!records || records.length < 1 ){
				Clui.alert("请选择需要结算的订单",null,"error");
				return false;
			}
			//取消的订单号
			var cancelNos = [];
			//将状态修改为已结算
			orderDs.iterate(function(){
				var isSelected = this.selected();
				if(isSelected){
					var state = this.getFieldValue("state");
					// 订单状态是否为取消
					if(state == 10){ 
						var orderNo = this.getFieldValue("orderNo");
						cancelNos.push(orderNo);
					}else{
						this.setFieldValue("settlementState",1);
						this.confirm();
					}	
				}
			});
			
			if(cancelNos.length > 0){
				var orderNos =cancelNos.join(",");
				Clui.alert("订单号【"+orderNos+"】状态为【已取消】，不能进行结算操作.",null,"error");
			}
		},
		/** 替换网点和目地地 */
		doReplaceBrance : function(){
			var records = orderDs.selectedRecords();
			if(!records || records.length < 1 ){
				Clui.alert("请选择需要替换的订单.",null,"error");
				return false;
			}
			var receiverDestination = DataSet.sortEditDs.getFieldValue('receiverDestination');
			var dispatchBranch = DataSet.sortEditDs.getFieldValue('dispatchBranch');
			if(receiverDestination){
				//循环替换网点
				iteraFunc(function(){
					if(receiverDestination){
						this.setFieldValue("receiverDestination",receiverDestination);
					}
					if(dispatchBranch){
						this.setFieldValue("dispatchBranch",dispatchBranch);
					}
					this.confirm();
				})
			}else{
				Clui.alert("请选择目的地或网点.",null,"error");
			}
		},
		/** 计算费用 */
		doCalFee : function(){
			var records = orderDs.selectedRecords();
			if(!records || records.length < 1 ){
				Clui.alert("请选择计算运费的订单.",null,"error");
				return false;
			}
			
			var dataList = [];
			iteraFunc(function(){
				var dataItem = {}; 
				dataItem.recno = orderDs.recno();
				dataItem.destination =  orderDs.getFieldValue("receiverDestination");
				dataItem.dispatchBranch = orderDs.getFieldValue("dispatchBranch");
				dataItem.senderBranch = orderDs.getFieldValue("senderBranch");
				dataItem.customer = orderDs.getFieldValue("senderCustomerId");
				dataItem.counts = orderDs.getFieldValue("totalQuantity");
				dataItem.weight = orderDs.getFieldValue("totalWeight");
				dataItem.transportTypeId = orderDs.getFieldValue("transportTypeId");
				dataItem.backBillNo = orderDs.getFieldValue("backBillNo");
				dataItem.goodsTypeId = orderDs.getFieldValue("goodsTypeid");
				dataList.push(dataItem);
			});
			//计算费用
			callFeeList(dataList);
		},
		doSave : function(){
			$('body').showLoading();
			orderDs.submit().done(function(data){
				if(data){
					Clui.alert("保存数据成功.");
				}
				$('body').hideLoading();
			})
		},
		/**
		 * 导出
		 */
		dataExport: function(){
			var rows = orderDs.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
		    var fileName = '客户运费结算.xlsx', data = orderDs.exportCsv(true, true);
		    ENI.exports(data, fileName);
		},
	};
	
	
	/**
	 * 计费入口
	 */
	var callFeeList = function(dataList){
		if(!dataList || dataList.length < 1){
			return;
		}
		var runNum = 0;
		var size = dataList.length;
		for(var i =0 ; i < size ; i++){
			var dataItem = dataList[i];
			callFee(dataItem,function(){
				runNum++;
				console.log("计算第"+runNum +"条" +"  result:"+dataItem.result );
				if( runNum == size){
					fineCall(dataList);
				}
			});
		}
	}
	
	/**
	 * 费用计算完成后回调处理
	 */
	var fineCall = function(dataList){
		var size = dataList.length;
		for(var i =0 ; i < size ; i++){
			var dataItem = dataList[i];
			orderDs.recno(dataItem.recno);
			if( dataItem.isOk){
				orderDs.setFieldValue("totalFreight",dataItem.totalFreight);
			}
			orderDs.setFieldValue("result",dataItem.result);
			orderDs.confirm();
		}
	}
	
	/**
	 * 调用平台计算费用
	 *  @callback 计算完成后回调方法
	 */
	var callFee = function(dataItem,fineback){
		var destination =  dataItem.destination;
		var dispatchBranch = dataItem.dispatchBranch;
		var senderBranch = dataItem.senderBranch;
		var customer = dataItem.customer;
		var counts = dataItem.counts;
		var weight = dataItem.weight;
		var transportTypeId = dataItem.transportTypeId;
		var backBillNo = dataItem.backBillNo;
		var goodsTypeId = dataItem.goodsTypeId;
		var isBackBill = false;
		if(backBillNo){
			isBackBill = true;
		}
		//计算运费参数
		var params = {
				"branchCode" : dispatchBranch,	//网点编号
	   	   		"calFeeMode" : "1",		//计费方式(必填，否则无法计算)
	   	   		"goodsTypeId" : goodsTypeId,		//货物类型
	   	   		"isPaymentCollect" : 0,	//是否到付	1:是 0：不是 
	   	   		"isBackBill" : isBackBill,		//是否回单	1:是 0：不是
	   	   		"pickupMethodId" : "",	//收货方式
	   	   		"quoteType" : "1",	//报价类型 可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价
	   	   		"shippingMethodId" : "",	//送货方式
	   	   		"transportTypeId" : transportTypeId,	//运输方式
	   	   		"weight" : weight,	//重量(当选择对应的计费方式的时候，对应的计算值不能为空)
	   	   		"volume" : "",	//体积
	   	   		"counts" : counts,	//件数
	   	   		"showAlert" : false,	//是否需要弹框提示，如果不传参数，则默认为true
	   	   		"customer" : customer ,	//运单中寄件客户的id
	   	   		"destination" : destination, //目的地 code
	   	   		"senderBranch" : senderBranch //寄件网点 code
		}
		//计算运费
		BizUtils.calFee(params,function(freightFee,errorMessage){
			if(errorMessage){
				var html = "<span style='color:red'>" + errorMessage +"</span>";
				dataItem.result = html;
			}else{
				dataItem.totalFreight = freightFee;
				dataItem.result = "成功";
				dataItem.isOk = true;
			}
			fineback();
		});
	}
	
	/**
	 * 调用平台计算费用
	 *  @callback 计算完成后回调方法
	 */
	var calFee = function(callback){
		var _this = orderDs;
		var destination =  _this.getFieldValue("receiverDestination");
		var dispatchBranch = _this.getFieldValue("dispatchBranch");
		var senderBranch = _this.getFieldValue("senderBranch");
		var customer = _this.getFieldValue("senderCustomerId");
		var counts = _this.getFieldValue("totalQuantity");
		var weight = _this.getFieldValue("totalWeight");
		var transportTypeId = _this.getFieldValue("transportTypeId");
		var backBillNo = _this.getFieldValue("backBillNo");
		var goodsTypeId = _this.getFieldValue("goodsTypeid");
		var isBackBill = false;
		if(backBillNo){
			isBackBill = true;
		}
		//计算运费参数
		var params = {
				"branchCode" : dispatchBranch,	//网点编号
	   	   		"calFeeMode" : "1",		//计费方式(必填，否则无法计算)
	   	   		"goodsTypeId" : goodsTypeId,		//货物类型
	   	   		"isPaymentCollect" : 0,	//是否到付	1:是 0：不是 
	   	   		"isBackBill" : isBackBill,		//是否回单	1:是 0：不是
	   	   		"pickupMethodId" : "",	//收货方式
	   	   		"quoteType" : "1",	//报价类型 可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价
	   	   		"shippingMethodId" : "",	//送货方式
	   	   		"transportTypeId" : transportTypeId,	//运输方式
	   	   		"weight" : weight,	//重量(当选择对应的计费方式的时候，对应的计算值不能为空)
	   	   		"volume" : "",	//体积
	   	   		"counts" : counts,	//件数
	   	   		"showAlert" : false,	//是否需要弹框提示，如果不传参数，则默认为true
	   	   		"customer" : customer ,	//运单中寄件客户的id
	   	   		"destination" : destination, //目的地 code
	   	   		"senderBranch" : senderBranch //寄件网点 code
		}
		//计算运费
		BizUtils.calFee(params,callback);
	}
	
	
	

	
	/**
	 * 计算选择记录合计触发事件
	 */
	orderDs.onFieldChange(function(fldName, fldValue) {
		var isSelected = this.selected();
		if(isSelected && fldName === 'totalFreight'){
			amountFee();
		}
	});
	
	// 全选标记
	var isSelectAll = false;
	
	/**
	 * 计算选择记录合计触发事件
	 */
	orderDs.datasetListener(function(event) {
		// 判断是否全选
		if(jslet.data.DatasetEvent.BEFORESELECTALL === event){
			isSelectAll =true;
		}
		// 全选结束
		if(jslet.data.DatasetEvent.AFTERSELECTALL === event){
			amountFee();
			isSelectAll =false;
		}
		// 勾选记录
		if(jslet.data.DatasetEvent.AFTERSELECT === event){
			if(!isSelectAll){
				amountFee();
			}
		}
	});

	/**
	 * 对选择记录行的费用继续合计
	 */
	var amountFee  = function(){
		var totalFreight = 0;
		var otherFee = 0;
		
		var records = orderDs.selectedRecords();
		if(records && records.length > 0 ){
			for(var i=0, size = records.length ; i < size ; i++){
				var record = records[i];
				var freightTmp = record.totalFreight;
				var otherfeeTmp = record.otherFee;
				if(freightTmp || !isNaN(freightTmp)){
					totalFreight += freightTmp;
				}
				if(otherfeeTmp || !isNaN(otherfeeTmp)){
					otherFee += otherfeeTmp;
				}
			}
		}
		DataSet.sortNumDs.setFieldValue("totalFreight",totalFreight);
		DataSet.sortNumDs.setFieldValue("otherFee",otherFee);
	}
	
	/**
	 * 循环处理方法
	 */
	var iteraFunc = function(callback){
		orderDs.iterate(function(){
			var isSelected = this.selected();
			if(isSelected){
				callback.call(this);
			}
		});
	}
	
	
	
	
	//查询订单费用明细窗口
	var otherFeeDialog = Clui.createDialog({
		title: '其它费用明细',
		contentId: 'otherFeeDetailDialog',
		width: '350',
        height: 280,
        buttons:[]
	});
	
	window.showOtherFeeDetail = function(){
		var param = {};
		param.orderNo = orderDs.getFieldValue("orderNo");
		DataSet.otherFeeDs.query(param).done(function(data){
			otherFeeDialog.show();
		})
	}
	
	var actions =  [
		{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: 'query'},
		{selector: '#btnClear', evt:'click', func:events.doCancel, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.dataExport, actionCode: 'edit'},
		{selector: '#btnCalFee', evt:'click', func:events.doCalFee, actionCode: 'edit'},
		{selector: '#btnSettlement', evt:'click', func:events.doSettlement, actionCode: 'edit'},
		{selector: '#btnReplace', evt:'click', func:events.doReplaceBrance, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:events.doSave, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('d_customerfreight', actions);
	Utils.autoPageSize(250);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});
