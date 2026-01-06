/**
 * Title: 送货现金支出确认
 * Author: vincent.deng
 * Date: 2015-04-14
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./expendshipping-ds'),
		BizCache = require("bizcommon").bizcache;//引入缓存包
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 取得各个数据集
	var dsTable = DataSet.dsTable,		
		dsCriteria  = DataSet.dsCriteria,
		dsStaff = DataSet.dsStaff;
	
	var innerCode = user.innerCode;
	var branchCode = user.branchCode;
	
	//员工信息数据集
	BizCache.queryData("pub_staff").done(function(staffs){
		DataSet.dsStaff.dataList(staffs);
		DataSet.dsStaff.fixedFilter('([branchCode]=="' + branchCode + '")');
		DataSet.dsStaff.filtered(true);
	});

	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);

	//设置默认时间为当天00:00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsCriteria.setFieldValue('createTime', etd, 0);
	//设置默认时间为当天23:59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsCriteria.setFieldValue('createTime', eta, 1);
	//dsCriteria.setFieldValue('prepaidAuditState', '0');
	
	  var staffId = null;
	  var skipTextareaChange = false;
	    dsCriteria.onFieldChange(function(fieldName, fieldValue){
	    	//经手人名字
	       if(fieldValue != null && fieldValue != "" && fieldName == "staffId") {
	    	   staffId = fieldValue;
		   }else{
			   staffId = null;
		   }
	    	   	 	   	   
	   	   // 判断时间跨度是否超过一个月
	       if(fieldName == "createTime" && fieldValue != null) {
	    	   window.setTimeout(function(){
	    		   etd = dsCriteria.getFieldValue('createTime',0).getTime();
	        	   eta = dsCriteria.getFieldValue('createTime',1).getTime();
	        	   if((eta - etd)/(1000*60*60*24) > 31){
	    				Clui.show('下单时间查询跨度不能超过一个月！');
	    				return false;
	    			}
	    	   }, 300);
	   	   }
	    });
	
	//合计数据
	function countData(){
		
	    var data = dsTable.selectedRecords();
	    var billnoCount = 0,
	        prepaidAmount = 0;
	    var outBillNo = {};
	    if(data && data.length > 0){
	    	$.each(data, function(key,value){
	    		if(value.amount != null){
	    			prepaidAmount += value.amount;
	    		}
	    		if(!outBillNo[value.outBillNo]){
	    			outBillNo[value.outBillNo] = value.outBillNo;
	    			billnoCount++;
	    		}
	    		// 遍历运单列表，填充确认类型类型、运单号、金额
	    		for(var index in data) {
	    			data[index].confirmType = 7;	    			
	    			data[index].billNo = data[index].outBillNo;
	    			data[index].amount = data[index].amount;
	    		};
	    		
	    	});
	    }
	    $('#CountLab').text(billnoCount);
    	$('#sum').text(prepaidAmount);
	 }
	
	// 监听
	dsTable.datasetListener(doDatasetEvent);
	
	DataSet.showPage = function(action){
		//获取参数
		var wayBillNo = DataSet.dsWayBill.getFieldValue('wayBillNo');
		var state = DataSet.dsWayBill.getFieldValue('state');
		var senderBranch = DataSet.dsWayBill.getFieldValue('senderBranch');
		var branchCode = DataSet.dsWayBill.getFieldValue('branchCode');
		var auditState = DataSet.dsWayBill.getFieldValue('auditState');
		if(action == 1){
			DetailView.showPage(wayBillNo, action);
		}			
	};
	
	// 选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
			countData();
			if(this.selected()) {
				this.setFieldValue('staffId', staffId);
			} else {
				this.setFieldValue('staffId', null);
			}
		}
	}
	
	//隐藏已确认的复选框
	dsTable.onCheckSelectable(function(){
		return this.getFieldValue('prepaidAuditState') == '1'; 
	});
			
	//调用查询
	window.showFee = function(outBillNo){
		DataSet.dsFeeDetail.dataList(null);
		DataSet.dsFeeDetail.queryUrl('/cl-restapi/cashinoutconfirm/findfee.do');
		DataSet.dsFeeDetail.query({"outBillNo" : outBillNo,"outfeeType" : 7}).done(function(data){		
			dialogDetail.show();			
	 });
	};
	
	//创费用明细弹出窗
	var dialogDetail = Clui.createDialog({
		title : '费用明细',
		contentId : 'feeDetailShow',
		width : 363,
		height : 300,
		buttons:[]
	});
		
	
	/**
	 * 事件组
	 */
	var events = {
		queryBill : function() {
			//给当前网点设默认值						
			if(dsCriteria.confirm()) {
				etd = dsCriteria.getFieldValue('createTime',0).getTime();
				eta = dsCriteria.getFieldValue('createTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('下单时间查询跨度不能超过一个月！');
					return false;
				}else{
					dsCriteria.setFieldValue('prepaidPaymethod',7);
					dsTable.queryUrl('/cl-restapi/cashinoutconfirm/findexpenddelivery.do');
					$('body').showLoading();
					dsTable.query(dsCriteria.getRecord()).done(function(data){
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
			dsCriteria.setFieldValue('createTime', etd, 0);
			//设置默认时间为当天23:59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('createTime', eta, 1);
			dsCriteria.setFieldValue('prepaidAuditState', '0');
		},
		
		saveBill : function(){
			//判断是否选择了数据
			if(dsTable.selectedRecords() == null){
				Clui.alert('没有可保存的数据！');
			}else if(dsTable.selectedRecords() == 0){
				Clui.alert('请选择保存的数据！');
			}else{
				dsTable.setFieldValue('confirmType',7);
				dsTable.submitSelected('/cl-restapi/cashinoutconfirm/saveexpenddelivery.do').done(function(data){
					 if(!data) { 
					        return;
					    }
					var saveOk = data.extraInfo.success;
					 if(saveOk=="操作成功"){
						 Clui.alert("保存成功！");
					 }
					dsTable.queryUrl('/cl-restapi/cashinoutconfirm/findexpenddelivery.do');
					dsCriteria.setFieldValue('prepaidPaymethod',7);
					dsTable.query(dsCriteria.getRecord()).done(function(data){						
						
				      });
																		
				     });			
			}
		}
	};
	
//	//点击事件
//	var eventMap = {
//		'#btnSearch click' : events.queryBill,
//		'#btnCancle click' : events.criteriaCancel,
//		'#btnSave click' : events.saveBill,
//		'#btnWayBillGoodsExports click':events.dsDialogExports
//	}
//	//启用事件
//	Utils.fireEvent(eventMap);   
	
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.queryBill, actionCode: 'expendshipping_query'},
	            	{selector: '#btnCancle', evt:'click', func:events.criteriaCancel, actionCode: 'expendshipping_query'},
	            	{selector: '#btnSave', evt:'click', func:events.saveBill, actionCode: 'expendshipping_edit'},
	            	{selector: '#btnWayBillGoodsExports', evt:'click', func:events.dsDialogExports, actionCode: 'expendshipping_query'}
	            ];

	BizCommonUtils.createAction('fin_cashinoutconfirm_expendshipping', actions);
	
    //适应全屏
    Utils.autoPageSize(160);
    
	// 展示jslet控件效果
    jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
	// 经手人按编码及名称搜索
	window.doGetStaffFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'staffId';
		else return 'staffName';
	};
});
