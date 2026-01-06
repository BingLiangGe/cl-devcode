/**
 * Title: monthlybill
 * Author: Lance.Lin
 * Date: 2015-04-27
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./monthlybill-ds'),
		Cache = require("bizcommon").bizcache;//引入缓存包
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var branchCode = user.branchCode;
	var innerCode = user.innerCode;
	
	// 取得各个数据集
	var dsMonthlyBill = DataSet.dsMonthlyBill,
		dsWayBill = DataSet.dsWayBill,
		dsCustomerName = DataSet.dsCustomerName,
		dsMonthlyBillNo = DataSet.dsMonthlyBillNo,
		dsReceiverBranch = DataSet.dsReceiverBranch,
		dsDestination = DataSet.dsDestination,
		dsCriteria  = DataSet.dsCriteria,
		dsCollect = DataSet.dsCollect,
		dsCollectOrder = DataSet.dsCollectOrder;
	
	// 回付现金收入信息数据集
	dsMonthlyBill.queryUrl('/cl-restapi/cashinoutconfirm/querymonthlybillcash.do');
	dsCollectOrder.submitUrl('/cl-restapi/cashinoutconfirm/submit.do');
	var queryUrl = '/cl-restapi/cashinoutconfirm/querycollectorder.do';
	var getUrl = '/cl-restapi/cashinoutconfirm/get.do';
	var getMonthBillVerifyStateUrl = '/cl-restapi/cashinoutconfirm/getmonthbillunverifyinfo.do';
	
	//寄件名称
	dsCustomerName.queryUrl('/cl-restapi/cashinoutconfirm/querymonthlybillname.do');
	dsCustomerName.query();
	
	//月结单号
	dsMonthlyBillNo.queryUrl('/cl-restapi/cashinoutconfirm/querymonthlybillno.do');
	dsMonthlyBillNo.query();
	
	//目的网点数据集
	Cache.queryData('pub_branch').done(function(data){
		DataSet.dsReceiverBranch.dataList(data);
		DataSet.dsReceiverBranch.filtered(true);
	});
	
	//目的地数据集	
	Cache.queryData('pub_destination').done(function(data){
		DataSet.dsDestination.dataList(data);
		DataSet.dsDestination.filtered(true);
	});
	
	//员工信息数据集
	Cache.queryData('pub_staff').done(function(data){
		DataSet.dsStaff.dataList(data);
		DataSet.dsStaff.fixedFilter('[branchCode]=="' + branchCode + '"');
		DataSet.dsStaff.filtered(true);
	});
	
	Cache.queryData('pub_customer').done(function(data){
		dsCustomerName.dataList(data);
		dsCustomerName.fixedFilter('like([branchCode.innerCode], "' + innerCode + '%")');
		dsCustomerName.filtered(true);
	});
	
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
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
	dsCriteria.setFieldValue('verifyState', '0');
	
	//隐藏复选框
	dsCollectOrder.onCheckSelectable(function(){ 
		return this.changedStatus() == 1;
	});
	
	//创建运单明细弹出窗
	var dialog = Clui.createDialog({
		title : '运单明细',
		contentId : 'dialogContent',
		width: 850,
        height: 400,
		buttons:[]
	});
	
	//不可修改时间，在该时间之前的收款单都不可修改
	var unUpdateTime = null;
	
	//创建收款明细弹出窗
	var dialogs = Clui.createDialog({
		title : '收款明细',
		contentId : 'dialogContents',
		width: 850,
        height: 500,
		buttons:[]
	});
	
	var monthlyBillNo = null;
	var customerName = null;
	DataSet.showPage = function(action){
		var monthlyAmount = DataSet.dsMonthlyBill.getFieldValue('monthlyAmount');
		var collectAmount = DataSet.dsMonthlyBill.getFieldValue('collectAmount');
		monthlyBillNo = DataSet.dsMonthlyBill.getFieldValue('monthlyBillNo');
		customerName = DataSet.dsMonthlyBill.getFieldValue('customerName');
		if(action == 1){
			// 参数键值对
			var params = {
				monthlyBillNo : monthlyBillNo,
			};
			
			dsWayBill.queryUrl('/cl-restapi/cashinoutconfirm/querywaybill.do');
			dsWayBill.query(params);
			
			//打开运单明细对话框
			dialog.show();
		}else{
			// 1中心收款管理  2月结现金收入确认
			Utils.ajax({
				 url : getMonthBillVerifyStateUrl,
	   			 data : {"monthlyBillNo": monthlyBillNo, "queryType" : 2},
				successHandler : function(data){
					//不可修改时间，在该时间之前的收款单都不可修改
					unUpdateTime = data.extraInfo.createTime;
					
					// 收款单的状态
					var verifyState = dsMonthlyBill.getRecord().verifyState;
					
					//已核销
					if(!unUpdateTime || verifyState == 1) {
						$("#btnNew").attr('disabled',true);
						$("#btnSubmit").attr('disabled',true);
						$("#btnDelete").attr('disabled',true);
					} else {
						$("#btnNew").attr('disabled',false);
						$("#btnSubmit").attr('disabled',false);
						$("#btnDelete").attr('disabled',false);
					}
					
					//先禁用输入框
					dsCollectOrder.getField('collectAmount').readOnly(true);
					dsCollectOrder.getField('collector').readOnly(true);
					
					// 参数键值对
					var params = {
						monthlyBillNo : monthlyBillNo
					};
					
					dsCollectOrder.queryUrl(queryUrl);
					dsCollectOrder.query(params);
					DataSet.dsCollect.setFieldValue('monthlyBillNo',monthlyBillNo);
					DataSet.dsCollect.setFieldValue('monthlyAmount',monthlyAmount);
					DataSet.dsCollect.setFieldValue('collectAmount',collectAmount);
					dialogs.show();
				},
			});
		}	
	};
	
	/**
	 * 事件组
	 */
	var events = {
		//月结现金收入查询
		queryMonthlyBill : function() {
			if(dsCriteria.confirm()) {
				etd = dsCriteria.getFieldValue('createTime',0).getTime();
				eta = dsCriteria.getFieldValue('createTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('月结时间查询跨度不能超过一个月！');
					return false;
				}else{
					$('body').showLoading();
					dsMonthlyBill.query(dsCriteria.getRecord()).done(function(){
						$('body').hideLoading();
					});
				}
			}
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
			dsCriteria.setFieldValue('verifyState', '0');
		},
		
		//新增收款
		newCollectOrder : function() {
			dsCollectOrder.appendRecord();
		},
		
		//提交收款单
		saveCollectOrder : function(){
			dsCollectOrder.iterate(function(){
				this.setFieldValue('customerName', customerName);
				this.setFieldValue('billNo', monthlyBillNo);
				
				//收入种类为客户月结现金
				this.setFieldValue('collectType', 4);
			});
			
			dsCollectOrder.submit().done(function(data){
				 if(!data) { 
				        return;
				    }
				dialogs.close();
				dsMonthlyBill.query(dsCriteria.getRecord());
			});
		},
		
		//删除
		deleteCollectOrder : function() {
			// 获取当前收款单的核销状态
			var verifyState = dsMonthlyBill.getRecord().verifyState;
			
			if(!dsCollectOrder.changedStatus() && verifyState == 1){
				// 已核销的收款明细不能编辑与不能删除
				Clui.show('已核销的收款明细不允许删除！');
				return false;
			}
			
			//判断为新增时可删除
			dsCollectOrder.deleteRecord();
		},
		
		//取消
		cancelCollectOrder : function() {
			dsCollectOrder.cancel();
			dialogs.close();
		}
	}
	
	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryMonthlyBill, actionCode: 'monthlybillquery'},
		{selector: '#btnCancle', evt:'click', func: events.criteriaCancel, actionCode: 'monthlybillquery'},
		{selector: '#btnNew', evt:'click', func:events.newCollectOrder, actionCode: 'monthlybillsave'},
		{selector: '#btnSubmit', evt:'click', func:events.saveCollectOrder, actionCode: 'monthlybillsave'},
		{selector: '#btnDelete', evt:'click', func:events.deleteCollectOrder, actionCode: 'monthlybillsave'},
		{selector: '#btnCancel', evt:'click', func:events.cancelCollectOrder, actionCode: 'monthlybillsave'}
	];
	BizCommonUtils.createAction('fin_cashinoutconfirm_monthlybill', actions);
	
	//主页面操作
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var waybill = document.createElement("a");
				waybill.innerHTML = '运单';
				waybill.href = 'javascript:void(0);';
				waybill.onclick=function(){
					window.setTimeout(function(){DataSet.showPage(1);}, 1);
				}
				var collect = document.createElement("a");
				collect.innerHTML = '收款';
				collect.href = 'javascript:void(0);';
				collect.onclick=function(){
	            	window.setTimeout(function(){DataSet.showPage();}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(waybill);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(collect);
			}
		};
	
	//主页面 带有特殊列表格，如编辑图标等
    childFldCfg = { type: "DBTable", dataset: "dsMonthlyBill",onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: commandCellRender,width:80,label:'操作'},
    		          { field: "verifyState" },{ field: "monthlyBillNo" },{ field: "monthlyAmount" },{ field: "collectAmount" }, 
    		          { field: "uncollectedAmount" },{ field: "createTime" }, { field: "customerName" }
    		         ]
    };
	
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "createTime" && fieldValue != null) {
    	   window.setTimeout(function(){
    		   etd = dsCriteria.getFieldValue('createTime',0).getTime();
        	   eta = dsCriteria.getFieldValue('createTime',1).getTime();
        	   if((eta - etd)/(1000*60*60*24) > 31){
    				Clui.show('月结时间查询跨度不能超过一个月！');
    				return false;
    			}
    	   }, 300);
   	   }
    });
    
    //适应全屏
	Utils.autoPageSize(160);
    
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
	
	// 月结单号编号搜索
	window.doGetMonthlyBillNoFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'monthlyBillNo';
		else return 'monthlyBillNo';
	};
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerName';
		else return 'customerName';
	};
	
	//获取收款编号
	function getCollectOrderNo(){
		$.post(getUrl, function(data){
			if(data){
				dsCollectOrder.setFieldValue('collectOrderNo',data);
			}else{
				dsCollectOrder.setFieldValue('collectOrderNo','未生成');
			}
		});
	}
	
	// 添加监听事件
	dsCollectOrder.datasetListener(function(eventType, dataset) {
		if(eventType==jslet.data.DatasetEvent.AFTERSCROLL && dsCollectOrder.status() == 0) {
			//数据变更
			var collectAmount = dsCollectOrder.getFieldValue('collectAmount');
			var collectTime = dsCollectOrder.getFieldValue('collectTime');
			//判断是否可以修改
			if(collectTime) {
				var unUpdateDate = new Date(3000, 1, 1);
				if(unUpdateTime) {
					unUpdateDate = jslet.convertISODate(unUpdateTime);
				}
				var collectTimeDate = new Date(Date.parse(collectTime));
				if(!unUpdateTime || (unUpdateDate > collectTimeDate)) {
					dsCollectOrder.getField('collectAmount').readOnly(true);
					dsCollectOrder.getField('collector').readOnly(true);
				} else {
					dsCollectOrder.getField('collectAmount').readOnly(false);
					dsCollectOrder.getField('collector').readOnly(false);
				}
			} else {
				//如果输入框没有数据
				dsCollectOrder.getField('collectAmount').readOnly(false);
				dsCollectOrder.getField('collector').readOnly(false);
			}
 		} else if(eventType==jslet.data.DatasetEvent.AFTERINSERT && dsCollectOrder.status() == 1) {
			dsCollectOrder.getField('collectAmount').readOnly(false);
			dsCollectOrder.getField('collector').readOnly(false);
 		}
 	});
});
