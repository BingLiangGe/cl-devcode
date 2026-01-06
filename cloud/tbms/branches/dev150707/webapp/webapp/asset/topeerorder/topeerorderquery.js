/*
 * Title: 转同行运单信息查询JS 
 * Author: summer.wu 
 * Date: 2015-01-29
 */
define(function(require) {

	var $ = require("$"),
		Clui = require("clui"), 
		jslet = require("jslet-ui"), 
		DataSet1 = require("./topeerorderquery-ds"), 
		DataSet = require("./topeerorder-ds"),
		Utils = require("common").utils;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var ENI = require('common').ENI;
	var menuId = Utils.request('menuId');
	var dsTopeerOrderDetail = DataSet.dsTopeerOrderDetail, 
		dsTopeerOrder = DataSet.dsTopeerOrder, 
		dsVehiclesSupplier = DataSet.dsVehiclesSupplier, 
		dsVehicles = DataSet.dsVehicles, 
		dsBranch = DataSet.dsBranch;
	    dsDataCriteria = DataSet1.dsDataCriteria, 
    	dsTopeerOrder1 = DataSet1.dsTopeerOrder;

	dsDataCriteria.insertRecord();
	//设置默认时间为当天00：00:00；
	datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	//设置默认时间为当天23:59:59；
	dateend= new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);

	dsDataCriteria.setFieldValue('etd', datestart, 0);
	dsDataCriteria.setFieldValue('etd',dateend, 1);

	dsBranch.recordClass("com.chenlai.cloud.tms.branch.Branch");
	dsBranch.queryUrl("/cl-restapi/branch/getpeerbranch.do");
	dsTopeerOrder1.recordClass("com.chenlai.cloud.tms.stowage.topeerorder.ToPeerOrder");
	dsTopeerOrder1.queryUrl("/cl-restapi/topeerorder/querytopeerorder.do");
	dsTopeerOrder.recordClass("com.chenlai.cloud.tms.stowage.topeerorder.ToPeerOrder");
	dsTopeerOrder.submitUrl("/cl-restapi/topeerorder/updatetopeerorder.do");
	dsTopeerOrderDetail.recordClass("com.chenlai.cloud.tms.stowage.topeerorderdetail.ToPeerOrderDetail");

	dsBranch.query();
	//查询
	function query() {
		if (dsDataCriteria.confirm()) {
			var doneEvent = dsTopeerOrder1.query(dsDataCriteria.getRecord());
			if (doneEvent) {
				$('#table').showLoading();
				doneEvent.done(function(result) {
					$('#table').hideLoading();
					if (result && result.main) {
						console.log('查询成功');
					} 
				}).fail(function(){ 
					$('#table').hideLoading(); 
				});
			}
		  }
		};
	
	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '修改转同行信息',
		contentId : 'dialogTopeerorderdetail',
		width : 850,
		height : 500,
		buttons:[]
	});
	
	//弹出窗
	DataSet1.showConfirmPage = function() {
		var topeerorderno = topeerorderno = dsTopeerOrder1.getFieldValue('toPeerOrderNo');
		dsTopeerOrder.dataList(null);
		dsTopeerOrderDetail.dataList(null);
		var dataList = new Array();
		dataList[0] = dsTopeerOrder1.getRecord();
		dsTopeerOrder.dataList(dataList);
		var branchCode = dsTopeerOrder1.getFieldValue("peerBranchCode");
		if(DataSet.dsBranch.findByField('branchCode', branchCode)){
			dsTopeerOrder.setFieldValue("peerBranchName",DataSet.dsBranch.getRecord().branchName);
		}
		DataSet.dsTopeerOrderDetail.queryUrl("/cl-restapi/topeerorder/gettopeerorderdetail.do?topeerorderno="+ topeerorderno);
		var doneEvent = DataSet.dsTopeerOrderDetail.query();
		if (doneEvent) {
			doneEvent.done(function(result) {
				if (result && result.main) {
					dsTopeerOrderDetail.dataList(result.main);
					dialog.show();
				}
			})
		}
	};
	
	//删除操作
	DataSet1.deleteRecord = function() {
		var toPeerOrderNo = dsTopeerOrder1.getFieldValue('toPeerOrderNo');
		Clui.confirm("确认删除转同行单号为： "+toPeerOrderNo+"的转同行信息？",function(){
			Utils.ajax({
				url : "/cl-restapi/topeerorder/deletetopeerorder.do?topeerorderno=" + toPeerOrderNo,
				async : false,
				successHandler : function(data) {
					if (data) {
						if(data.result == 'success'){
						Clui.alert('删除成功！');
						query();
						}
					}else{
						console.log("删除失败！");
					} 
				},
			});
		});
	}
	
	window.doGetFilterByPeerBranchCode=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	window.doGetFilterByVehicleSupplier=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'supplierId';
		else return 'supplierName';
	};
	
	//-----------------------------------------------修改页面JS------------------------------//
	
	// 验证参数
	dsTopeerOrderDetail.onFieldChange(function(fieldName , fieldValue) {
		if(fieldName=='wayBillNo'){
		Utils.ajax({
			url : "/cl-restapi/topeerorder/findwaybillno.do?waybillno="
					+ fieldValue,
			async : false,
			successHandler : function(data) {
				if (!data) {
					Clui.alert('此运单编号已经转给同行了!',null,'question');
				} else {
				}
			},
		});
	  }
	});

	var event = {
		//查询
		query : function() {
			query();
		},
		//取消
		criteriaCancel : function() {
			if(dsDataCriteria){
				dsDataCriteria.deleteRecord();
				dsDataCriteria.cancel();
				dsDataCriteria.insertRecord();
				//设置默认时间为当天00：00:00；
				datestart = new Date();
				datestart.setHours(0);
				datestart.setMinutes(0);
				datestart.setSeconds(0);
				//设置默认时间为当天23:59:59；
				dateend= new Date();
				dateend.setHours(23);
				dateend.setMinutes(59);
				dateend.setSeconds(59);

				dsDataCriteria.setFieldValue('etd', datestart, 0);
				dsDataCriteria.setFieldValue('etd',dateend, 1);
			}
		},
		//新增	
		appendRecord : function() {
			dsTopeerOrderDetail.appendRecord();
		},
		//保存
		submit : function() {
			if(!validationData()){
			      return;	
			};
			$('#saveTable').showLoading();
			dsTopeerOrder.submit().done(function(data){
				$('#saveTable').hideLoading(); 
				if(!data) { 
			        return;
			    }
				if(!data.extraInfo.result){
					Clui.alert(data.extraInfo.message,null,'question');
				}
				if(data.extraInfo.result){
					Clui.alert('修改成功！'); 
					dialog.close();
					query();
				}
			}).fail(function(){ 
				$('#saveTable').hideLoading(); 
			});
		},
		//删除
		deleteRecord : function() {
			dsTopeerOrderDetail.deleteRecord();
		},
		//导出
		dsTableExports: function(e){
			var fileName = '转同行信息.xlsx', data = dsTopeerOrder1.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
	};

	var actions =  [
	        		{selector: '#btnSearch', evt:'click', func:event.query, actionCode: 'topeerorderquery_query'},
	        		{selector: '#btnCancel', evt:'click', func: event.criteriaCancel, actionCode: ''},
	        		{selector: '#btnNew', evt:'click', func:event.appendRecord, actionCode: 'topeerorderquery_query'},
	        		{selector: '#btnSubmit', evt:'click', func: event.submit, actionCode: 'topeerorderquery_edit'},
	        		{selector: '#btnDelete', evt:'click', func: event.deleteRecord, actionCode: 'topeerorderquery_edit'},
	        		{selector: '#btnExports', evt:'click', func: event.dsTableExports, actionCode: 'topeerorderquery_edit'},
	        	];
	BizCommonUtils.createAction('sw_topeerorderquery', actions);

	//同行网点
	window.doGetFilterByBranch=function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	// 供应商查询
	window.doGetFilterFieldBySupplier = function(lkds, inputValue) {
		var c = inputValue.substring(0 , 1);
		if (c >= '0' && c <= '9')
			return 'supplierId';
		else
			return 'supplierName';
	};
	
	// 数据验证（提交保存前对数据有效性做验证）
	function validationData(){
		var topeerorderdata = dsTopeerOrder.dataList();
		
		// 1. 验证转同行数据
		if(!topeerorderdata){
			Clui.alert('转同行数据不存在，不能保存。',null,'question');
			return false;
		}
		// 2. 拿到转同行数据集条数
		var topeerordersize = topeerorderdata.length;
		
		if(topeerordersize <= 0){
			Clui.alert('转同行数据不存在，不能保存。',null,'question');
			return false;
		}
		// 3. 验证发车时间和预到时间
		var etd = topeerorderdata[0].etd ? topeerorderdata[0].etd.getTime() : undefined;
		var eta = topeerorderdata[0].eta ? topeerorderdata[0].eta.getTime() : undefined;
		if(etd && eta && etd >= eta){
			Clui.alert('发车时间不能早于预到时间。',null,'question');
			return false;
		}
		return true;
	}
	
	/**
	 * [F7:118]
	 */
    var keyMap = {
    	'118': function(){
    		event.submit();
    	},
    };
    // 启用键盘按键事件
    Utils.fireKeyEvent(keyMap);
    Utils.autoPageSize(150);
    jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});