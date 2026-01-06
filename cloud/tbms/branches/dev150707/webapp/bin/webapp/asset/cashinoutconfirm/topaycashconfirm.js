/**
 * Title: topaycashconfirm
 * Author: Lance.Lin
 * Date: 2015-04-15
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./topaycashconfirm-ds'),
		BizCache = require("bizcommon").bizcache;//引入缓存包
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	var branchCode = user.branchCode;
	
	// 取得各个数据集
	var dsTopayCashConfirm = DataSet.dsTopayCashConfirm,
		dsBranch = DataSet.dsBranch,
		dsDestination = DataSet.dsDestination,
		dsCriteria  = DataSet.dsCriteria,
		dsCollectAuditState = DataSet.dsCollectAuditState,
		dsSign = DataSet.dsSign,
		dsCashInoutConfirm = DataSet.dsCashInoutConfirm;
	
	//得到当前网点
	var innerCode = user.innerCode;
	
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	var saveUrl = '/cl-restapi/cashinoutconfirm/save.do';
	
	dsTopayCashConfirm.recordClass('com.chenlai.cloud.tms.cashinoutconfirm.CashInoutConfirm');
	// 运单信息数据集
	dsTopayCashConfirm.queryUrl('/cl-restapi/cashinoutconfirm/querytopaycash.do');
	//现金收支信息
	dsCashInoutConfirm.queryUrl('/cl-restapi/cashinout/query.do');
	
	//寄件网点/目的网点数据集
	dsBranch.queryUrl(selectUrl);
	dsBranch.query({bocode:'pub_branch'});
	BizCache.queryData("pub_branch").done(
		   	function(data){
		   		if(data){							
		   			dsBranch.dataList(data);  
		   			dsBranch.filtered(true);
		       	}
		   	});
	
	//目的地数据集
	dsDestination.queryUrl(selectUrl);
	dsDestination.query({bocode:'pub_destination'});
	
	//员工信息数据集
	BizCache.queryData("pub_staff").done(function(staffs){
		DataSet.dsStaff.dataList(staffs);
		DataSet.dsStaff.fixedFilter('([branchCode]=="' + branchCode + '")');
		DataSet.dsStaff.filtered(true);
	});

	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('signDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);

	//设置默认时间为当天00:00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsCriteria.setFieldValue('signDate', etd, 0);
	//设置默认时间为当天23:59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsCriteria.setFieldValue('signDate', eta, 1);
	dsCriteria.setFieldValue('collectAuditState', '0');
	
	var staffId = null;
	var skipTextareaChange = false;
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
    	//经手人名字
       if(fieldName == "staffId") {
    	   if(fieldValue != null && fieldValue != "") {
    		   staffId = fieldValue;
    	   } else {
    		   staffId = null;
    	   }
	   }else{
		   staffId = null;
	   }
    	
   	   if(!skipTextareaChange && fieldName == "wayBillNo") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   }
   	   
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "signDate" && fieldValue != null) {
    	   window.setTimeout(function(){
    		   etd = dsCriteria.getFieldValue('signDate',0).getTime();
        	   eta = dsCriteria.getFieldValue('signDate',1).getTime();
        	   if((eta - etd)/(1000*60*60*24) > 31){
    				Clui.show('签收日期查询跨度不能超过一个月！');
    				return false;
    			}
    	   }, 300);
   	   }
    });
	
	//总计数据
	function countWayBillData(){
	    var data = dsTopayCashConfirm.selectedRecords();
	    var billnoCount = 0,
	    	amount = 0;
	    var wayBillNo = {};
	    if(data && data.length > 0){
	    	$.each(data, function(key,value){
	    		if(value.amount != null){
	    			amount = Utils.accAdd(amount,value.amount);
	    		}
	    		if(!wayBillNo[value.waybillNo]){
	    			wayBillNo[value.waybillNo] = value.waybillNo;
	    			billnoCount++;
	    		}
	    		// 遍历运单列表，填充确认类型类型、运单号
	    		for(var index in data) {
	    			data[index].confirmType = 2;
	    			data[index].billNo = data[index].wayBillNo;
	    		};
	    	})
	    }
	    $('#wayNoCountLab').text(billnoCount);
    	$('#amountLab').text(amount);
	}
	
	// 监听
	dsTopayCashConfirm.datasetListener(doDatasetEvent);
	
	// 选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
			countWayBillData();
			if(this.selected()) {
				this.setFieldValue('staffId', staffId);
			} else {
				this.setFieldValue('staffId', null);
			}
		}
	}
	
	//隐藏已确认的复选框
	dsTopayCashConfirm.onCheckSelectable(function(){
		return this.getFieldValue('collectAuditState') == '0'; 
	});
	
	/**
	 * 事件组
	 */
	var events = {
		queryWayBill : function() {
			if(dsCriteria.confirm()) {
				etd = dsCriteria.getFieldValue('signDate',0).getTime();
				eta = dsCriteria.getFieldValue('signDate',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('签收日期查询跨度不能超过一个月！');
					return false;
				}else{
					dsTopayCashConfirm.filtered(false);
					$('body').showLoading();
					dsTopayCashConfirm.query(dsCriteria.getRecord()).done(function(waybilldata){
						console.log(waybilldata);
						$('body').hideLoading();
					});
				}
			}
		},
		
		criteriaCancel : function() {
			dsCriteria.dataList(null);
			//设置默认时间为当天00:00:00；
			var etd = new Date();
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			dsCriteria.setFieldValue('signDate', etd, 0);
			//设置默认时间为当天23:59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('signDate', eta, 1);
			dsCriteria.setFieldValue('collectAuditState', '0');
		},
		
		wayBillSave : function(){
			//判断是否选择了数据
			if(dsTopayCashConfirm.selectedRecords() == null){
				Clui.alert('没有可保存的数据！');
			}else if(dsTopayCashConfirm.selectedRecords() == 0){
				Clui.alert('请选择保存的数据！');
			}else{
				DataSet.showConfirmSave();
			}
		}
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryWayBill, actionCode: 'toppayquery'},
		{selector: '#btnCancle', evt:'click', func: events.criteriaCancel, actionCode: 'toppayquery'},
		{selector: '#btnSave', evt:'click', func:events.wayBillSave, actionCode: 'toppaysave'}
	];
	BizCommonUtils.createAction('fin_cashinoutconfirm_toppay', actions);
	
	//保存确认
	DataSet.showConfirmSave = function(){
		Clui.confirm('您确认要保存所勾选的数据吗?',function(){
			var doneEvent = dsTopayCashConfirm.submitSelected(saveUrl);
			if (doneEvent) {
				doneEvent.done(function(result) {
					 if(!result) { 
					        return;
					    }
					if (result.extraInfo) {
						if (result.extraInfo.result == 'success') {
							dsTopayCashConfirm.query(dsCriteria.getRecord()).done(function(){
								Clui.alert('保存成功！');
								return false;
							});
						}
						
						if(result.extraInfo.result == "fail"){
							Clui.alert("保存失败！");
							return false;
						}
					} 
				});
			}
		});
	};
	
	//适应全屏
	Utils.autoPageSize(160);
	dsCriteria.focusEditControl('wayBillNo');
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
	// 经手人按编码及名称搜索
	window.doGetStaffFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'staffCode';
		else return 'staffName';
	};
});
