/**
 * Title: preStowage 
 * Author: Summer.Wu 
 * Date: 2015-02-28
 */

define(function(require) {
	// 引入所需要的第三方包
	var $ = require("$"), 
		Clui = require("clui"), 
		jslet = require("jslet-ui"), 
		DataSet = require("./prestowage-ds"), 
		Utils = require("utils");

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
		title : '预配载确认',
		contentId : 'dialogpreStowage',
		width : 450,
		height : 270,
	});

	// 获取预配载单号
	function getPreStowageNo() {
		$.post('/cl-restapi/prestowage/getprestowageno.do', function(data) {
			if (data.Message == 1) {
				dsCount.setFieldValue('preStowageNo', data.prestowageno);
			} else {
				console.log('预配载单号生成失败');
			}
		});
	}
	
	//查询可预配载运单信息
	function query() {
	if (dsQuery.confirm()) {
		var doneEvent = dsPreStowageDetail.query(dsQuery.getRecord());
		if (doneEvent) {
			doneEvent.done(function(result) {
				if (result && result.main) {
					dsPreStowageDetail.dataList(result.main);
				}
			})
		}
	  }
	};
	//查询
	query();
	
	//弹出窗设置
	var dialogSet  = function(){
			dialog.saveHandler = function() {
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
							Clui.alert(errorCode.errorMessage);
					});
					doneEvent.done(function(result) {
						if (result.extraInfo) {
							if (result.extraInfo.result) {
								// 关闭窗口，清除备注，清空合计数据，刷新查询部
								query();
								dialog.close();
								dsCount.insertRecord();
								dsVehicletype.deleteRecord();//清除车辆信息
								Clui.alert("预配载成功!");
							} else {
								Clui.alert("预配载保存失败！");
							}
						} else {
							Clui.alert(result.errorMessage);
						}
					})
				}
			};
			dialog.closeHandler = function() {
			};
			getPreStowageNo();
			dialog.show();
	}
	
	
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
					}
				}
				if(volumeCapacity != null){
					if(volumeCapacity < volumetotal){
						$("#info").append("  车辆的体积小于预配载单的总体积！");
					}
				}
				dialogSet();
			}else{
				Clui.alert("请先勾选要预配载的运单！");
			}
		}
	};

	/**
	 * 动态给按钮加事件
	 */
	var eventMap = {
		'#btnSearch click' : events.queryBillDetails,
		'#btnCancel click' : events.queryCriteriaCancel,
		'#btnSuccess click' : events.showDialog,
	};
	Utils.fireEvent(eventMap);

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
		var preStowageSelectData = dsPreStowageDetail.selectedRecords();
		obj = {};
		volumeTotal = 0;
		quantityTotal = 0;
		weightTotal = 0;
		wayBillQuantity = 0;
		if (preStowageSelectData && preStowageSelectData.length > 0) {
			$.each(preStowageSelectData, function(key, value) {
				quantityTotal = Utils.accAdd(quantityTotal,value.quantity);
				weightTotal =  Utils.accAdd(weightTotal,value.weight);
				volumeTotal = Utils.accAdd(volumeTotal,value.volume);
				if (!obj[value.waybillNo]) {
					obj[value.waybillNo] = 1;
					wayBillQuantity = Utils.accAdd(wayBillQuantity, 1);
				}
			})
		}
		dsCount.setFieldValue("quantityTotal", quantityTotal);
		dsCount.setFieldValue("volumeTotal", volumeTotal);
		dsCount.setFieldValue("weightTotal", weightTotal);
		dsCount.setFieldValue("waybillQuantityTotal", wayBillQuantity);
	}

	// field的值改变时调用函数
	DataSet.dsPreStowageDetail.onFieldChange(function(fieldName, fieldValue) {
		//验证拆分数量
		if(fieldName=='quantity'){
			var currStock=dsPreStowageDetail.getFieldValue("currStock");
			if(currStock<fieldValue){
				Clui.alert("预配载数量超过库存数量了!");
			}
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
	
	jslet.ui.install(null, parent.globalModule.pageDone);

});