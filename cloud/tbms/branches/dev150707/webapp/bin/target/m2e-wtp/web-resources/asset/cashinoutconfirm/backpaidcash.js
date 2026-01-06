/**
 * Title: backpaidcash
 * Author: Lance.Lin
 * Date: 2015-04-21
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./backpaidcash-ds'),
		BizCache = require("bizcommon").bizcache;//引入缓存包
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	// 取得各个数据集
	var dsBackPaidCash = DataSet.dsBackPaidCash,
		dsWayBill = DataSet.dsWayBill,
		dsCustomerName = DataSet.dsCustomerName,
		dsBackPaidListNo = DataSet.dsBackPaidListNo,
		dsReceiverBranch = DataSet.dsReceiverBranch,
		dsDestination = DataSet.dsDestination,
		dsCriteria  = DataSet.dsCriteria,
		dsCollect = DataSet.dsCollect,
		dsCollectOrder = DataSet.dsCollectOrder;
	
	//得到当前网点
	var innerCode = user.innerCode;
	var branchCode = user.branchCode;
	
	// 回付现金收入信息数据集
	dsBackPaidCash.queryUrl('/cl-restapi/cashinoutconfirm/querybackpaidcash.do');
	dsCollectOrder.submitUrl('/cl-restapi/cashinoutconfirm/submit.do');
	var queryUrl = '/cl-restapi/cashinoutconfirm/querycollectorder.do';
	var getUrl = "/cl-restapi/cashinoutconfirm/get.do";
	var getMonthBillVerifyStateUrl = '/cl-restapi/cashinoutconfirm/getbackpaidlistunverifyinfo.do';
	
	//目的网点数据集
	BizCache.queryData('pub_branch').done(function(data){
		DataSet.dsReceiverBranch.dataList(data);
	});
	
	BizCache.queryData('pub_customer').done(function(data){
		dsCustomerName.dataList(data);
		dsCustomerName.fixedFilter('like([branchCode.innerCode], "' + innerCode + '%")');
		dsCustomerName.filtered(true);
	});
	
	//回付清单号
	dsBackPaidListNo.queryUrl('/cl-restapi/cashinoutconfirm/querybackpaidlistno.do');
	dsBackPaidListNo.query();
	
	//目的地数据集	
	BizCache.queryData('pub_destination').done(function(data){
		DataSet.dsDestination.dataList(data);
	});
	
	//员工信息数据集
	BizCache.queryData("pub_staff").done(function(staffs){
		DataSet.dsStaff.dataList(staffs);
		DataSet.dsStaff.fixedFilter('([branchCode]=="' + branchCode + '")');
		DataSet.dsStaff.filtered(true);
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
	
	var backPaidListNo = null;
	var customerName = null;
	DataSet.showPage = function(action){
		var backPaidAmount = DataSet.dsBackPaidCash.getFieldValue('backPaidAmount');
		var collectAmount = DataSet.dsBackPaidCash.getFieldValue('collectAmount');
		backPaidListNo = DataSet.dsBackPaidCash.getFieldValue('backPaidListNo');
		customerName = DataSet.dsBackPaidCash.getFieldValue('customerName');
		if(action == 1){
			// 参数键值对
			var params = {
				backPaidListNo : backPaidListNo,
			};
			
			dsWayBill.queryUrl('/cl-restapi/cashinoutconfirm/querywaybill.do');
			dsWayBill.query(params);
			
			//打开运单明细对话框
			dialog.show();
		}else{
			// queryType:1中心收款管理  2回付现金收入确认
			Utils.ajax({
				 url : getMonthBillVerifyStateUrl,
	   			 data : {"backPaidListNo": backPaidListNo, "queryType" : 2}, 
				successHandler : function(data){
					//不可修改时间，在该时间之前的收款单都不可修改
					unUpdateTime = data.extraInfo.createTime;
					
					// 收款单的状态
					var verifyState = dsBackPaidCash.getRecord().verifyState;
					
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
						backPaidListNo : backPaidListNo
					};
					
					dsCollectOrder.queryUrl(queryUrl);
					dsCollectOrder.query(params);
					DataSet.dsCollect.setFieldValue('backPaidListNo',backPaidListNo);
					DataSet.dsCollect.setFieldValue('backPaidAmount',backPaidAmount);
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
		//回付现金收入查询
		queryWayBill : function() {
			if(dsCriteria.confirm()) {
				etd = dsCriteria.getFieldValue('createTime',0).getTime();
				eta = dsCriteria.getFieldValue('createTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('产生时间查询跨度不能超过一个月！');
					return false;
				}else{
					$('body').showLoading();
					dsBackPaidCash.query(dsCriteria.getRecord()).done(function(){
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
			// 遍历收款列表，填充客户名称、单号
			dsCollectOrder.iterate(function(){
				this.setFieldValue('customerName', customerName);
				this.setFieldValue('billNo', backPaidListNo);
			});
			
			dsCollectOrder.submit().done(function(data){
				if(!data) { 
			        return;
			    }
				dialogs.close();
				dsBackPaidCash.query(dsCriteria.getRecord());
			});
		},
		
		//删除
		deleteCollectOrder : function() {
			// 获取当前收款单的核销状态
			var verifyState = dsBackPaidCash.getRecord().verifyState;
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
		{selector: '#btnSearch', evt:'click', func:events.queryWayBill, actionCode: 'backpaidquery'},
		{selector: '#btnCancle', evt:'click', func: events.criteriaCancel, actionCode: 'backpaidquery'},
		{selector: '#btnNew', evt:'click', func:events.newCollectOrder, actionCode: 'backpaidsave'},
		{selector: '#btnSubmit', evt:'click', func:events.saveCollectOrder, actionCode: 'backpaidsave'},
		{selector: '#btnDelete', evt:'click', func:events.deleteCollectOrder, actionCode: 'backpaidsave'},
		{selector: '#btnCancel', evt:'click', func:events.cancelCollectOrder, actionCode: 'backpaidsave'}
	];
	BizCommonUtils.createAction('fin_cashinoutconfirm', actions);
    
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
    childFldCfg = { type: "DBTable", dataset: "dsBackPaidCash",onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: commandCellRender,width:80,label:'操作'},
    		          { field: "verifyState" },{ field: "backPaidListNo" },{ field: "backPaidAmount" },{ field: "collectAmount" }, 
    		          { field: "uncollectedAmount" },{ field: "createTime" }, { field: "customerName" }]
    };
	
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "createTime" && fieldValue != null) {
    	   window.setTimeout(function(){
    		   etd = dsCriteria.getFieldValue('createTime',0).getTime();
        	   eta = dsCriteria.getFieldValue('createTime',1).getTime();
        	   if((eta - etd)/(1000*60*60*24) > 31){
    				Clui.show('产生时间查询跨度不能超过一个月！');
    				return false;
    		   }
    	   }, 300);
   	   }
    });
    
    // 添加监听事件
    dsCollectOrder.datasetListener(function(eventType, dataset) {
 		if(eventType==jslet.data.DatasetEvent.AFTERSCROLL && dsCollectOrder.status() == 1) {
 			var orderNo = dsCollectOrder.getFieldValue('collectOrderNo');
 			if(!orderNo) {
 				getCollectOrderNo();
 			}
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
	
	// 回付清单编号搜索
	window.doGetBackPaidListNoFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'backPaidListNo';
		else return 'backPaidListNo';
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
	
	var d = new Date();
	var imezoneOffsetMill = d.getTimezoneOffset()  * 60000;
	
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
