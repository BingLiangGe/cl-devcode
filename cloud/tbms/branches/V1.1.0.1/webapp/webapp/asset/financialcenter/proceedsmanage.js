/**
 * Title: wayBill
 * Author: Infi.wang
 * Date: 2015-04-10
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		BizCache = require("bizcommon").bizcache,
		DataSet = require('./proceedsmanage-ds');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();

    var dsCollectOrder = DataSet.dsCollectOrder,
    	dsCollectCriteria = DataSet.dsCollectCriteria,
    	dsCollectOrderForAdd = DataSet.dsCollectOrderForAdd,
    	dsCustomerForMonthlyBill = DataSet.dsCustomerForMonthlyBill,
    	dsMonthlyBill = DataSet.dsMonthlyBill,
    	dsBackPaidList = DataSet.dsBackPaidList;
    	fzBranch = DataSet.fzBranch;
    var getMonthBillVerifyStateUrl = '/cl-restapi/cashinoutconfirm/getmonthbillunverifyinfo.do';
    var getBackPaIdVerifyStateUrl = '/cl-restapi/cashinoutconfirm/getbackpaidlistunverifyinfo.do';
    
    //用户信息
	var userCode = user.userCode,
		tenantCode = user.tenantCode,
		settlementCenter = user.settlementCenter,
		branchCode = user.branchCode;
		
	var isSettlementCenter = user.isSettlementCenter;
	//非中心收款人不可新增
	if(isSettlementCenter == 0){
		$("#btnAdd").attr('disabled',true);
	}
	
    // 查询条件
    dsCollectCriteria.getField('collectTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
    dsCollectCriteria.insertRecord();
	
    function setDefualtValue(){
    	//设置默认时间为当天00：00:00；
    	var datestart = new Date();
    	datestart.setHours(0);
    	datestart.setMinutes(0);
    	datestart.setSeconds(0);
    	dsCollectCriteria.setFieldValue('collectTime', datestart, 0);
    	
    	//设置默认时间为当天23：59:59；
    	var dateend = new Date();
    	dateend.setHours(23);
    	dateend.setMinutes(59);
    	dateend.setSeconds(59);
    	dsCollectCriteria.setFieldValue('collectTime', dateend, 1);
    }
    setDefualtValue();
	
    dsCollectOrder.queryUrl('/cl-restapi/collectorder/find.do');
    
    // 客户查询
    BizCache.queryData("pub_customer").done(function(staffs){
    	dsCustomerForMonthlyBill.dataList(staffs);
    	dsCustomerForMonthlyBill.fixedFilter('([branchCode]=="' + branchCode + '")');
    	dsCustomerForMonthlyBill.filtered(true);
	});
    // 网点
    BizCache.queryData('pub_branch').done(function(data){
		DataSet.fzBranch.dataList(data);
	});
    
    //员工信息数据集
	BizCache.queryData("pub_staff").done(function(staffs){
		DataSet.dsStaff.dataList(staffs);
		DataSet.dsStaff.fixedFilter('([branchCode]=="' + branchCode + '")');
		DataSet.dsStaff.filtered(true);
	});
	
    // 月结单查询
	var monthlyBillNoTemp;
    dsMonthlyBill.queryUrl('/cl-restapi/collectorder/monthlybill/find.do');
    monthlyBillFresh();
    
    function monthlyBillFresh(){
    	dsMonthlyBill.query().done(function(result){
	    	if(result){
	    		dsMonthlyBill.dataList(result.main);
	    	}
	    });
    };
    
    // 回单查询
    var backPaidNoTemp;
    dsBackPaidList.queryUrl('/cl-restapi/collectorder/backpaid/find.do');
    dsBackPaidList.query().done(function(result){
    	if(result){
    		dsBackPaidList.dataList(result.main);
    	}
    });
    
    dsCollectOrderForAdd.submitUrl('/cl-restapi/collectorder/save.do');
    
    //保存单号
    monthlyBillNoTemp = dsCollectOrderForAdd.getField('monthlyBillNo').lookup();
	backPaidNoTemp = dsCollectOrderForAdd.getField('backPaidNo').lookup();
	
	
    /**
	 * 事件组
	 */
	var events = {
		queryOrder: function(){
			if (dsCollectCriteria.confirm()) {
				$('body').showLoading();
				var doneEvent = dsCollectOrder.query(dsCollectCriteria.getRecord());
				if(doneEvent){
					doneEvent.done(function(result){
						if(result && result.main){
							dsCollectOrder.dataList(result.main);
						}
						$('body').hideLoading();
					});
				}
			}
		},
		
		queryCriteriaClear: function(){
			// 清空列表
			dsCollectCriteria.dataList(null);
			
			//设置默认时间为当天00：00:00；
			var datestart = new Date();
			datestart.setHours(0);
			datestart.setMinutes(0);
			datestart.setSeconds(0);
			dsCollectCriteria.setFieldValue('collectTime', datestart, 0);
			
			//设置默认时间为当天23：59:59；
			var dateend = new Date();
			dateend.setHours(23);
			dateend.setMinutes(59);
			dateend.setSeconds(59);
			dsCollectCriteria.setFieldValue('collectTime', dateend, 1);
			
			setDefualtValue();
		},
		
		addCollectOrder: function(){
			dialogStowage.show();
			dsCollectOrderForAdd.appendRecord();
			dsCollectOrderForAdd.dataList(null);
			monthlyBillFresh();
			
			//修改时的设置
			dsCollectOrderForAdd.readOnly(false);
			dsCollectOrderForAdd.getField('collectType').readOnly(false);
			dsCollectOrderForAdd.getField('branchCode').readOnly(false);
			dsCollectOrderForAdd.getField('customerName').readOnly(false);
			dsCollectOrderForAdd.getField('backPaidNo').readOnly(false);
			dsCollectOrderForAdd.getField('monthlyBillNo').readOnly(false);
			dsCollectOrderForAdd.setFieldValue('center', settlementCenter);
			dsCollectOrderForAdd.setFieldValue('collectTime', new Date());
			//光标
			dsCollectOrderForAdd.focusEditControl("collectType");
			
			//单号
			dsCollectOrderForAdd.getField('monthlyBillNo').lookup(monthlyBillNoTemp);
			dsCollectOrderForAdd.getField('backPaidNo').lookup(backPaidNoTemp);
		},
		
		save: function(){
			dsCollectOrderForAdd.submit().done(function(result){
				   if(!result) { 
				        return;
				    }
				Clui.alert('保存成功,收款编号为：' + result.extraInfo.collectOrderNo, null, "success");
				dsCollectOrderForAdd.deleteRecord();
				dialogStowage.close();
				events.queryOrder();
				monthlyBillFresh();
			});
		},
		
		cancel: function(){
			dsCollectOrderForAdd.deleteRecord();
			dialogStowage.close();
		}
	};
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryOrder, actionCode: 'query'},
		{selector: '#btnClear', evt:'click', func: events.queryCriteriaClear, actionCode: 'query'},
		{selector: '#btnAdd', evt:'click', func:events.addCollectOrder, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func: events.save, actionCode: 'edit'},
		{selector: '#btnCancel', evt:'click', func: events.cancel, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('fin_collectorder', actions);
	
	//操作
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '修改';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					window.setTimeout(function(){
						DataSet.showPage();
						dsCollectOrderForAdd.focusEditControl("branchCode");
					}, 1);
				}
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
			}
		};
	
	// 带有特殊列表格，如编辑图标等
    childFldCfg = { type: "DBTable", dataset: "dsCollectOrder",onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: commandCellRender,width:80,label:'操作'},
    		          { field: "collectOrderNo" },{ field: "branchCode" },{ field: "collectAmount" },{ field: "customerName" }, 
    		          { field: "billNo" },{ field: "collectType" }, { field: "payMethod" }, 
    		          { field: "collector" },{ field: "collectTime" }, { field: "remark" }]
    };
    
	//dsCollectOrderForAdd内容改变后触发事件
	dsCollectOrderForAdd.onFieldChange(function(fieldName, fieldValue){
		if(fieldName == 'collectType'){
			// 收入种类
			changeCollectType(fieldValue);
		} else if(fieldName == 'branchCode'){
			// 网点编码变化时，需要联动客户信息
			var innerCodeTemp;
			var dsBranch =fzBranch.dataList();
			for(var key in dsBranch){
				if(dsBranch[key].branchCode == fieldValue){
					innerCodeTemp = dsBranch[key].innerCode;
				}
			}
			dsCustomerForMonthlyBill.fixedFilter('like([branchCode.innerCode], "' + innerCodeTemp + '%")');
			dsCustomerForMonthlyBill.filtered(true);
			var _customerName = dsCollectOrderForAdd.getFieldValue('customerName');
			var collectType = dsCollectOrderForAdd.getFieldValue('collectType');
			if(_customerName){
				if(collectType == 2) {
					// 月结单
					dsMonthlyBill.fixedFilter('([customerName] == "' + _customerName + '") && ([branchCode] == "' + fieldValue + '")');
					dsMonthlyBill.filtered(true);
				} else if(collectType == 3) {
					// 回付单
					dsBackPaidList.fixedFilter('([customerName] == "' + _customerName + '") && ([branchCode] == "' + fieldValue + '")');
					dsBackPaidList.filtered(true);
				}
			}
		} else if(fieldName == 'customerName'){
			// 客户变化时，需要联动回单信息
			// 取得收入种类
			var collectType = dsCollectOrderForAdd.getFieldValue('collectType');
			var _branchCode = dsCollectOrderForAdd.getFieldValue('branchCode');
			if(collectType == 2) {
				// 月结单
				if(_branchCode){
					dsMonthlyBill.fixedFilter('([customerName] == "' + fieldValue + '") && ([branchCode] == "' + _branchCode + '")');
				}else{
					dsMonthlyBill.fixedFilter('([customerName] == "' + fieldValue + '")');
				}
				dsMonthlyBill.filtered(true);
			} else if(collectType == 3) {
				// 回付单
				if(_branchCode){
					dsBackPaidList.fixedFilter('([customerName] == "' + fieldValue + '") && ([branchCode] == "' + _branchCode + '")');
				}else{
					dsBackPaidList.fixedFilter('([customerName] == "' + fieldValue + '")');
				}
				dsBackPaidList.filtered(true);
			}
		}
	});
	
	//收入种类选择后触发事件
	function changeCollectType(collectType){
		// 添加事件规则,用来改变dataset列的属性
        var rule1 = {
        	condition: '1==1',
            rules:[{field: 'customerName', meta: {required: false}},
                   {field: 'monthlyBillNo', meta: {required: false}},
                   {field: 'backPaidNo', meta: {required: false}}]
        };
        var rule2 = {
            	condition: '1==1',
                rules:[{field: 'customerName', meta: {required: true}},
                       {field: 'monthlyBillNo', meta: {required: true}},
                       {field: 'backPaidNo', meta: {required: false}}]
        };
        var rule3 = {
            	condition: '1==1',
                rules:[{field: 'customerName', meta: {required: true}},
                       {field: 'monthlyBillNo', meta: {required: false}},
                       {field: 'backPaidNo', meta: {required: true}}]
        };
        
        //过滤现金支付方式
        DataSet.dsPayMethod.fixedFilter('([payMethodID] != "1")');
		if(collectType === 1){
			dsCollectOrderForAdd.contextRules([rule1]);
			dsCollectOrderForAdd.enableContextRule();
	        
			//关闭过滤
			DataSet.dsPayMethod.filtered(false);
			
			$('.monthlybill').css('display', 'none');
			$('.backpaid').css('display', 'none');
			$('.business').css('display', 'block');
		}else if(collectType === 2){
			dsCollectOrderForAdd.contextRules([rule2]);
			dsCollectOrderForAdd.enableContextRule();
			
			//开启过滤
			DataSet.dsPayMethod.filtered(true);
			
			$('.backpaid').css('display', 'none');
			$('.business').css('display', 'none');
			$('.monthlybill').css('display', 'block');
		}else if(collectType === 3){
			dsCollectOrderForAdd.contextRules([rule3]);
			dsCollectOrderForAdd.enableContextRule();
			
			//开启过滤
			DataSet.dsPayMethod.filtered(true);
			
			$('.monthlybill').css('display', 'none');
			$('.business').css('display', 'none');
			$('.backpaid').css('display', 'block');
		}
	}
    
	/*-----------1. 中心收款单浮窗 start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//修改按钮，打开配载主数据页面
	var dialogStowage = Clui.createDialog({
		title: '收款登记',
		contentId: 'dialogOrder',
		width: 420,
        height: 380,
        buttons:[],
        cancel: function(){
        	//取消事件
        	dsCollectOrderForAdd.deleteRecord();
        },
	});
	/*-----------中心收款单浮窗end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------2. 修改中心收款单 start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//不可修改网点
	DataSet.showPage = function(){
		dsCollectOrderForAdd.getField('monthlyBillNo').lookup(null);
		dsCollectOrderForAdd.getField('backPaidNo').lookup(null);
		dialogStowage.show();
		var collectOrder = DataSet.dsCollectOrder.getRecord();
		setUpdateCollectOrderObject(collectOrder);
	};
	
  //不可修改时间，在该时间之前的收款单都不可修改
	var unUpdateTime = null;
	//给中心收款单的修改对象赋值
	function setUpdateCollectOrderObject(collectOrder){
		dsCollectOrderForAdd.appendRecord();
		dsCollectOrderForAdd.dataList(null);
		dsCollectOrderForAdd.setFieldValue('collectOrderNo', collectOrder.collectOrderNo);
		dsCollectOrderForAdd.setFieldValue('center', settlementCenter);
		dsCollectOrderForAdd.setFieldValue('branchCode', collectOrder.branchCode);
		var receivableAmount = 0;
		switch(collectOrder.collectType){
			case 2: 
				if(dsMonthlyBill.findByField('monthlyBillNo', collectOrder.billNo)){
					receivableAmount = dsMonthlyBill.getRecord().receivableAmount;
				}else{
					var params  = {'monthlyBillNo':collectOrder.billNo};
					Utils.ajax({
						url: '/cl-restapi/collectorder/monthlybill/findMonthlyLast.do',
						data : params,
						successHandler : function(data) {
							receivableAmount = data.main[0].receivableAmount;
							dsCollectOrderForAdd.setFieldValue('receivableAmount', receivableAmount);
						}});
				}
				break;
			case 3:
				if(dsBackPaidList.findByField('backPaidListNo', collectOrder.billNo)){
					receivableAmount = dsBackPaidList.getRecord().receivableAmount;
				}else{
					var params  = {'backPaidNo':collectOrder.billNo};
					Utils.ajax({
						url: '/cl-restapi/collectorder/monthlybill/findBackPaidLast.do',
						data : params,
						successHandler : function(data) {
							receivableAmount = data.main[0].receivableAmount;
							dsCollectOrderForAdd.setFieldValue('receivableAmount', receivableAmount);
						}});
				}
				break;
		};
		dsCollectOrderForAdd.setFieldValue('receivableAmount', receivableAmount);
		dsCollectOrderForAdd.setFieldValue('collectAmount', collectOrder.collectAmount);
		dsCollectOrderForAdd.setFieldValue('customerName', collectOrder.customerName);
		dsCollectOrderForAdd.setFieldValue('monthlyBillNo', collectOrder.billNo);
		dsCollectOrderForAdd.setFieldValue('backPaidNo', collectOrder.billNo);
		dsCollectOrderForAdd.setFieldValue('collectType', collectOrder.collectType);
		dsCollectOrderForAdd.setFieldValue('payMethod', collectOrder.payMethod);
		dsCollectOrderForAdd.setFieldValue('certificateNo', collectOrder.billNo);
		dsCollectOrderForAdd.setFieldValue('collector', collectOrder.collector);
		dsCollectOrderForAdd.setFieldValue('collectTime', collectOrder.collectTime);
		dsCollectOrderForAdd.setFieldValue('remark', collectOrder.remark);
		
		//收入种类不可修改
		var collectType = dsCollectOrderForAdd.getFieldValue('collectType');
		//月结单
		if(collectType == 2 || collectType == 3) {
			var ajaxUrl = '';
			var params = {};
			if(collectType == 2) {
				ajaxUrl = getMonthBillVerifyStateUrl;
				params.monthlyBillNo = collectOrder.billNo;
				// 1中心收款管理  2月结现金收入确认
				params.queryType = 1;
			} else {
				ajaxUrl = getBackPaIdVerifyStateUrl;
				params.backPaidListNo = collectOrder.billNo;
				// 1中心收款管理  2回付现金收入确认
				params.queryType = 1;
			}
			Utils.ajax({
				 url : ajaxUrl,
	   			 data : params,
				successHandler : function(data){
					//不可修改时间，在该时间之前的收款单都不可修改
					unUpdateTime = data.extraInfo.createTime;
					var collectTime = collectOrder.collectTime;
					var unUpdateDate = new Date(3000, 1, 1);
					if(unUpdateTime) {
						unUpdateDate = jslet.convertISODate(unUpdateTime);
					}
					var collectTimeDate = new Date(Date.parse(collectTime));
					//不可修改
					if(!unUpdateTime || (unUpdateDate > collectTimeDate)) {
						dsCollectOrderForAdd.readOnly(true);
					} else {
						dsCollectOrderForAdd.readOnly(false);
					}
					
				},
			});
		} else {
			dsCollectOrderForAdd.readOnly(false);
		}
		//修改输入框设置
		dsCollectOrderForAdd.getField('collectType').readOnly(true);
		dsCollectOrderForAdd.getField('branchCode').readOnly(true);
		dsCollectOrderForAdd.getField('customerName').readOnly(true);
		dsCollectOrderForAdd.getField('backPaidNo').readOnly(true);
		dsCollectOrderForAdd.getField('monthlyBillNo').readOnly(true);
		dsCollectOrderForAdd.getField('monthlyBillNo').lookup(null);
	}
	/*-----------修改中心收款单 end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	//适应全屏
	Utils.autoPageSize(115);
	
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
	
});
