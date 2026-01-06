/**
 * Title: shortline
 * Author: Summer.Wu 
 * Date: 2015-05-21
 */

define(function(require) {
	// 引入所需要的第三方包
	var $ = require("$"), 
		Clui = require("clui"), 
		jslet = require("jslet-ui"), 
		DataSet = require("./prestowage-ds"), 
		Utils = require("common").utils;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();

	// 可预配载运单查询数据集
	var dsQuery = DataSet.dsQuery, 
		dsPreStowageDetail = DataSet.dsPreStowageDetail, 
		dsCount = DataSet.dsCount, 
		dsVehicletype = DataSet.dsVehicletype;

	var fldObj = dsQuery.getField('receiverBranch');
	fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
	fldObj = dsQuery.getField('destinationName');
	fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
	fldObj = dsQuery.getField('senderBranch');
	fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);

	dsPreStowageDetail.recordClass("com.chenlai.cloud.tms.stowage.StowageDetail");
	dsPreStowageDetail.queryUrl("/cl-restapi/prestowage/billdetail/find.do");
	dsCount.insertRecord();

	// 创建弹出窗
	var dialog = Clui.createDialog({
		title : '预配载',
		contentId : 'dialogpreStowage',
		width : 450,
		height : 300,
		buttons:[]
	});

	// 获取预配载单号
	function getPreStowageNo() {
		dsCount.setFieldValue('preStowageNo', "系统自动生成");
	}
	
	//查询可预配载运单信息
	function query() {
	if (dsQuery.confirm()) {
		$("#preStowageTable").showLoading();
		var doneEvent = dsPreStowageDetail.query(dsQuery.getRecord());
		if (doneEvent) {
			doneEvent.done(function(result) {
				$("#preStowageTable").hideLoading();
				if (result && result.main) {
					dsPreStowageDetail.dataList(result.main);
				}
			});
		}
	  }
	};
	//隐藏复选框--------------	add by wolf 2015-05-11 bug 740
	dsPreStowageDetail.onCheckSelectable(function(){
		var loginBranchCode = user.branchCode;
		
		var curObj = this.getRecord();
		var flag=1;	//判断是否相同运单的库存在不同的网点
		
		for(var i=1; ;i++){ //向前找
			var preObj = this.getRelativeRecord(parseInt(i)*(-1));
			if(preObj){
				if(preObj.waybillNo != curObj.waybillNo ){	//运单不相同，直接跳出循环
					break;
				}
				if(curObj.stockBranchCode != preObj.stockBranchCode){	//运单相同库存网点不同，修改标记，推出循环
					flag=0;
					break;
				}
			}else{
				break;
			}
		}
		if(flag){
			for(var i=1; ;i++){	//向后找
				var nextObj = this.getRelativeRecord(parseInt(i));
				if(nextObj){
					if(nextObj.waybillNo != curObj.waybillNo ){	//运单不相同，直接跳出循环
						break;
					}
					if(curObj.stockBranchCode != nextObj.stockBranchCode){	//运单相同库存网点不同，修改标记，推出循环
						flag=0;
						break;
					}
				}else{
					break;
				}
			}
		}
		if(flag){
			return true; 
		}else{	//库存在不同的网点
			if(curObj.stockBranchCode == loginBranchCode){
				return true;
			}else{
				return false;
			}
		}
	});
	//隐藏复选框--------------	add by wolf 2015-05-11 bug 740
	synchronizer.done(function(){
		//查询
		query();		
	});
	
	/**
	 * 事件组
	 */
	var events = {
		queryBillDetails : function() {
			query();
		},

		queryCriteriaCancel : function() {
			if (dsQuery) {
				dsQuery.deleteRecord();
				dsQuery.cancel();
			}
		},

		showDialog : function() {
			if(!dsPreStowageDetail.confirm()){
				return false;
			}
			
			var selectedData = dsPreStowageDetail.selectedRecords();
			if(selectedData.length >0){
				$("#info").html(null);
				//比较预配载与车辆信息,
				var weightCapacity = dsVehicletype.getFieldValue("weightCapacity"),
					volumeCapacity = dsVehicletype.getFieldValue("volumeCapacity"),
					volumetotal = dsCount.getFieldValue("volumeTotal"),
					weighttotal = dsCount.getFieldValue("weightTotal");
				if(weightCapacity != null){
					if(Utils.accMul(weightCapacity,1000) < weighttotal){
						$("#info").html("车辆的吨位小于预配载单的总重量！");
						//return;		//------update by wolf 2015-05-06 (bug 664)，车辆吨位小于货物体积，只提示,还是能进行配载
					}
				}
				if(volumeCapacity != null){
					if(volumeCapacity < volumetotal){
						$("#info").append("车辆的体积小于预配载单的总体积！");
						//return;		//------update by wolf 2015-05-06 (bug 664)，车辆的体积小于货物体积，只提示,还是能进行配载
					}
				}
				//如果拆件数大于库存就不能保存
//				for(var i = selectedData.length - 1; i >=0; i--){
//					if(selectedData[i].currStock < selectedData[i].quantity){
//						Clui.show("拆分件数不能大于库存件数！");
//						return;
//					}
//				}
				getPreStowageNo();
				dialog.show();
			}else{
				Clui.show("请先勾选要预配载的运单！");
			}
		},
		
		save: function(){
			var settings = {
					prestowageno : dsCount.getFieldValue("preStowageNo"),
					quantitytotal : dsCount.getFieldValue("quantityTotal"),
					volumetotal : dsCount.getFieldValue("volumeTotal"),
					weighttotal : dsCount.getFieldValue("weightTotal"),
					waybilltotal : dsCount.getFieldValue("waybillQuantityTotal"),
					remark : dsCount.getFieldValue("remark"),
			};
				var doneEvent = dsPreStowageDetail.submitSelected('/cl-restapi/prestowage/billdetail/save.do',false, settings);
			   
			if (doneEvent) {
				doneEvent.fail(function(errorCode, errorMsg){
//						Clui.alert(errorCode.errorMessage,null,"error");
				});
				doneEvent.done(function(result) {
					if(!result) {  
				        return; 
				    }
					if (result.extraInfo) {
						if (result.extraInfo.result) {
							// 关闭窗口，清除备注，清空合计数据，刷新查询部
							query();
							dialog.close();
							dsCount.insertRecord();
							dsVehicletype.deleteRecord();//清除车辆信息
							Clui.alert("预配载单号：" + result.extraInfo.preStowageNo +" 预配载成功!",null,"success");
						} else {
							Clui.alert("预配载保存失败！"+result.extraInfo.errMsg,null,"error");
						}
					} else {
						Clui.alert(result.errorMessage,null,"error");
					}
				})
			}
		},
		
		cancle : function(){
			dialog.close();
		}
	};

	/**
	 * 动态给按钮加事件
	 */
	var actions =  [
	        		{selector: '#btnSearch', evt:'click', func:events.queryBillDetails, actionCode: 'prestowage_query'},
	        		{selector: '#btnCancel', evt:'click', func: events.queryCriteriaCancel, actionCode: 'prestowage_query'},
	        		{selector: '#btnSuccess', evt:'click', func:events.showDialog, actionCode: 'prestowage_edit'},
	        		{selector: '#save', evt:'click', func:events.save, actionCode: 'prestowage_edit'},
	        		{selector: '#cancle', evt:'click', func:events.cancle, actionCode: 'prestowage_query'},
	        	];
	BizCommonUtils.createAction('prestowage_menu', actions); 

	// 查询条件寄件网点模糊查询
	window.doGetFilterByQuery = function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9')
			return 'branchCode';
		else
			return 'branchName';
	};
	
	// 车辆信息模糊查询
	window.doGetFilterByVehicletype = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9')
			return 'vehicleTypeCode';
		else
			return 'vehicleTypeName';
	};

	// 初始化合计数据
	var wayBillNo = null, 
		obj = {}, 
		volumeTotal = 0, 
		quantityTotal = 0, 
		weightTotal = 0, 
		wayBillQuantity = 0;

	// 合计数据
	function countStowageData() {
		var preStowageSelectData = dsPreStowageDetail.selectedRecords(),
		obj = {},
		volumeTotal = 0,
		quantityTotal = 0,
		weightTotal = 0,
		wayBillQuantity = 0;
		if (preStowageSelectData && preStowageSelectData.length > 0) {
			$.each(preStowageSelectData, function(key, value) {
//---------------update start by wolf 2015-05-06-------------------------------------------------
				quantityTotal = quantityTotal+value.quantity;
				weightTotal =  weightTotal+value.weight;
				volumeTotal = volumeTotal+value.volume;
				if (!obj[value.waybillNo]) {
					obj[value.waybillNo] = 1;
					wayBillQuantity = wayBillQuantity+1;
				}
//---------------update end by wolf 2015-05-06--------------------------------------------------				
			});
		}
		dsCount.setFieldValue("quantityTotal", quantityTotal);
		dsCount.setFieldValue("volumeTotal", volumeTotal.toFixed(2));
		dsCount.setFieldValue("weightTotal", weightTotal.toFixed(2));
		dsCount.setFieldValue("waybillQuantityTotal", wayBillQuantity);
	}

	//验证拆分数量
	DataSet.dsPreStowageDetail.getField('quantity').customValidator(function(fldObj, fldValue){
		   var currStock = DataSet.dsPreStowageDetail.getFieldValue('currStock');
		   var quantity = fldValue;
		   if(currStock < quantity){
			   DataSet.dsPreStowageDetail.focusEditControl('quantity');
			   return '拆分件数不能大于件数！';
		   }
		   return null;
	});
	
	// field的值改变时调用函数
	DataSet.dsPreStowageDetail.onFieldChange(function(fieldName, fieldValue) {
		
		if(fieldName=='quantity'){
	   //拆分体积重量跟着一起改变
			var quantity = dsPreStowageDetail.getFieldValue("quantity");
			var currStock = dsPreStowageDetail.getFieldValue("currStock");
			var totalVolume = dsPreStowageDetail.getFieldValue("totalVolume");
			var totalWeight = dsPreStowageDetail.getFieldValue("totalWeight");
			if(totalVolume > 0){
				var volume = parseFloat((quantity*totalVolume/currStock).toFixed(2));
				dsPreStowageDetail.setFieldValue("volume",volume);
			}
			if(totalWeight > 0){
				var weight = parseFloat((quantity*totalWeight/currStock).toFixed(2));
				dsPreStowageDetail.setFieldValue("weight",weight);
			}
			
		//合计数据
			countStowageData();
		}
	});

	// 监听
	dsPreStowageDetail.datasetListener(doDatasetEvent);

	// 选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
			if (this.selected()) {
				countStowageData();
			} else {
				countStowageData();
			}
		}
	}
	
	// 目的地的值改变时改变网点编号的值-调用函数
	DataSet.dsQuery.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName=='destinationName'){
			var destinationCode=dsQuery.getFieldValue("destinationName");
			var data = {destinationCode:destinationCode};
			Utils.ajax({
				url : "/cl-restapi/destination/findBranchCode.do",
				data:data,
				dataType:'json',
				async : false,
				successHandler : function(data) {
					if (data) {
						dsQuery.setFieldValue('receiverBranch',data.result);
					} else {
					}
				},
			});
		}
	});
	
	Utils.autoPageSize(230);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});