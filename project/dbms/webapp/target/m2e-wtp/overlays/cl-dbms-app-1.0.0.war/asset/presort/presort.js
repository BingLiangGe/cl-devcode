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
	var Cache = require("common").bizcache;
	var DataSet = require("./presort-ds");
	var AreaDs =require("area-common-ds");
	var CommonDs =require("order-common-ds");
	
	
	//初始化表格
	DataSet.preSortDetail.recordClass('com.chenlai.cloud.dms.order.entity.Order');
	DataSet.preSortDetail.submitUrl('/cl-restapi/preorder/updatebranch.do');
	DataSet.preSortDetail.queryUrl('/cl-restapi/preorder/querysortorder.do');
	
	//初始化查询条件
	var initCriteria = function(){
		var datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		var dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		DataSet.preSortCriteria.setFieldValue('queryTimes', datestart, 0);
		DataSet.preSortCriteria.setFieldValue('queryTimes', dateend, 1);
	}
	initCriteria();
	
	
	
	//省市区级联
	DataSet.preSortCriteria.onFieldChange(function(fldName, fldValue) {
		if(fldName == "province"){
    		if(fldValue){
    			AreaDs.cityDs.fixedFilter('[parentAreaCode] == "'+fldValue+'"');
    			AreaDs.cityDs.filtered(true);
    		}else{
    			AreaDs.cityDs.fixedFilter('0');
    			AreaDs.cityDs.filtered(true);    	
    		}
    		DataSet.preSortCriteria.setFieldValue("city",null);
			DataSet.preSortCriteria.setFieldValue("district",null);
		}else if(fldName == "city"){
    		if(fldValue){
    			AreaDs.districtDs.fixedFilter('[parentAreaCode] == "'+fldValue+'"');
    			AreaDs.districtDs.filtered(true);		
    		}else{
    			AreaDs.districtDs.fixedFilter('0');
    			AreaDs.districtDs.filtered(true);
    		}
    		DataSet.preSortCriteria.setFieldValue("district",null);
		}else{
			var etd = DataSet.preSortCriteria.getFieldValue('queryTimes',0).getTime();
			var eta = DataSet.preSortCriteria.getFieldValue('queryTimes',1).getTime();
			if((eta - etd)/(1000*60*60*24) > 31){
				Clui.show('日期查询跨度不能超过一个月！');
				return false;
			}
		}
	});

	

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
		param.orderNo = DataSet.preSortDetail.getFieldValue("orderNo");
		DataSet.otherFeeDs.query(param).done(function(data){
			otherFeeDialog.show();
		})
	}
	
	
	var dsCriteria = DataSet.preSortCriteria;
	var events = {
		doQuery:function(){
			//判断查询条件是否合法
			if(dsCriteria.confirm()) {
				var etd = dsCriteria.getFieldValue('queryTimes',0).getTime();
				var eta = dsCriteria.getFieldValue('queryTimes',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('下单时间查询跨度不能超过一个月！');
					return false;
				}
				//查询
				DataSet.preSortDetail.query(dsCriteria.getRecord()).done(function(data){
					if(data){
						//更新统计信息
						var extraInfo =  data.extraInfo;
						if(extraInfo){
							DataSet.sortNumDs.setFieldValue("countNum",extraInfo.countNum);
							DataSet.sortNumDs.setFieldValue("unsortNum",extraInfo.unsortNum);
							DataSet.sortNumDs.setFieldValue("successNum",extraInfo.successNum);
							DataSet.sortNumDs.setFieldValue("faildNum",extraInfo.faildNum);
							DataSet.sortNumDs.setFieldValue("manualNum",extraInfo.manualNum);
						}
					}
				});
			}
		},
		doCancel:function(){
			DataSet.preSortCriteria.cancel();
			initCriteria();
		},
		doReplace : function(){
			var branchCode = DataSet.sortNumDs.getFieldValue("sortingBranch");
			if(!branchCode){
				Clui.alert("网点编号不能为空",null,"error");
				return false;
			}
			var records = DataSet.preSortDetail.selectedRecords();
			if(!records || records.length < 1 ){
				Clui.alert("请选择需要替换的订单",null,"error");
				return false;
			}
			DataSet.preSortDetail.iterate(function(){
				var isSelected = this.selected();
				if(isSelected){
					this.setFieldValue("sortingBranch",branchCode);
				}
			});
		},
		/** 重新分拣 */
		doReSort : function(){			
			var dsSortDetail = DataSet.preSortDetail;
			var records = dsSortDetail.selectedRecords();
			if(!records || records.length < 1 ){
				Clui.alert("请选择需要替换的订单",null,"error");
				return false;
			}
			var submiturl= "/cl-restapi/preorder/resortbranch.do";
			DataSet.preSortDetail.submitSelected(submiturl).done(function(data){
				Clui.show("分拣完毕","success");
			});
		},
		doSubmit:function(){
			DataSet.preSortDetail.submit().done(function(data){
				Clui.show("保存成功。","success");
			});
		},
		/**
		 * 导出
		 */
		dataExport: function(){
			var rows = DataSet.preSortDetail.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
		    var fileName = '预分拣网点.csv', data = DataSet.preSortDetail.exportCsv(true, true);
		    Utils.exportsGbkCSV(data, fileName);
		}
	};
	
	var actions =  [
		{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: 'query'},
		{selector: '#btnClear', evt:'click', func:events.doCancel, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.dataExport, actionCode: 'edit'},
		{selector: '#btnReSort', evt:'click', func:events.doReSort, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:events.doSubmit, actionCode: 'edit'},
		{selector: '#btnReplace', evt:'click', func:events.doReplace, actionCode: 'edit'}
	];
	Utils.createAction('d_prosort', actions);
	Utils.autoPageSize(250);
	jslet.ui.install(null,parent.globalModule.pageDone);
});
