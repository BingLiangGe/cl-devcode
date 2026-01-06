/**
 * Title: order
 * Author: Vincent.deng
 * Date: 2015-08-19
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./order-ds'),
		Filesystem = require('common').filesystem,
		moment = require('moment'),
		DetailView = require('./orderdetail'),
        Cache = require("common").bizcache;//引入缓存包;
	


	
			
	// 取得各个数据集
	var dsOrder = DataSet.dsOrder,
	    dsCriteria = DataSet.dsCriteria;
				
	// 从本地缓存中读取数据
	var branchCode = sessionStorage.branchCode;
	
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('createTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	//编写查找路径
	dsOrder.queryUrl('/cl-restapi/order/findorder.do');
	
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
	

	DataSet.showPage = function(action){
		//获取参数
		var orderNo = DataSet.dsOrder.getFieldValue('orderNo');
		var state = DataSet.dsOrder.getFieldValue('state');		
		
		// 当前所在位置
		if(action == 1){
			DetailView.showPage(orderNo, action);
		}else{
//			if(state != 10) {
//				Clui.alert("运单状态不允许修改!");
//				return ;
//			}
//			if(auditState == 1) {
//				Clui.alert("运单已经完成审核，不允许修改!");
//				return ;
//			}
						
			DetailView.showPage(orderNo, 2, function(result){
				if(result) {
					orderNo.query(dsCriteria.getRecord());
				}
			});
		}
	};

	/**
	 * 事件组
	 */
	var events = {
		//订单查询
		queryOrder : function() {
				dsOrder.query(dsCriteria.getRecord()).done(function(data) {
					dsOrder.dataList(data.main);
					
				}).fail(function(data){
					
				});			
		},
		
		//运单信息导出
		exports: function(){
			//1. 打开模板选择窗口
			var data = dsOrder.dataList();
			if(data != null){
				openExportTemplateWin();
			}else{
				Clui.alert("没有需要导出的数据。");
			}
			/*TODO.以下是数据导出逻辑，先不能删除
		    	var fileName = '运单信息.csv', data = dsWayBill.exportCsv(true, true);
			 *Utils.exportsGbkCSV(data, fileName);;*/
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
			DataSet.dsCriteria.setFieldValue('dispatchBranch', branchCode);
		},
	
		//提交保存
		saveConfirm : function(){
					
		},
		//导出数据
		exportOrder : function(){
		}
		
			
	};

	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryOrder, actionCode: ''},		
		{selector: '#btnCancle', evt:'click', func:events.criteriaCancel, actionCode: ''},		
		{selector: '#btnSaveConfirm', evt:'click', func:events.saveConfirm, actionCode: ''},
		{selector: '#btnExport', evt:'click', func:events.exportWaybill, actionCode: ''}
	];
	Utils.createAction('od_order', actions);
	
//	//操作
//	var commandCellRender = {
//			createCell: function (otd, colCfg) {
//				var oDiv = document.createElement("div");
//				var detail = document.createElement("a");
//				detail.innerHTML = '详细';
//				detail.href = 'javascript:void(0);';
//				detail.onclick=function(){
//					window.setTimeout(function(){DataSet.showPage(1);}, 1);
//				}
//				var update = document.createElement("a");
//				update.innerHTML = '修改';
//				update.href = 'javascript:void(0);';
//				update.onclick=function(){
//	            	window.setTimeout(function(){DataSet.showPage();}, 1);
//	            }
//	            var empty = document.createElement("span");
//	            empty.innerHTML = ' ';
//	            oDiv.style.textAlign = 'center';
//	            $(oDiv).addClass('tbl-cell-event')
//	            otd.appendChild(oDiv);
//	            oDiv.appendChild(detail);
//	            oDiv.appendChild(empty);
//	            oDiv.appendChild(update);
//			}
//		};
//	
//	// 带有特殊列表格，如编辑图标等
//    childFldCfg = { type: "DBTable", dataset: "dsWayBill",onlySpecifiedCol: true, rowHeight:28,
//    		columns: [{cellRender: commandCellRender,width:80,label:'操作'},
//    		          { field: "wayBillNo" },{ field: "orderNo" },{ field: "senderBranch" },{ field: "senderCustomer" }, 
//    		          { field: "senderTel" },{ field: "createTime" }, { field: "receiverDestination" }, 
//    		          { field: "receiverBranch" }, { field: "branchCode" }, { field: "state" }, { field: "receiverCustomer" }, 
//    		          { field: "receiver" },{ field: "receiverTel" },{ field: "auditState" },{ field: "totalFreight" }, 
//    		          { field: "otherFee" }, { field: "remark" }, { field: "prepaidAmount" },{ field: "prepaidPayMethod" },{ field: "collectAmount" },
//    		          { field: "backPaidAmount" },{ field: "totalAmount" },{ field: "transportTypeId" },{ field: "shippingMethodId" },{ field: "pickupMethodId" },
//    		          { field: "goodsPayment" },{ field: "pickupUserId" },{ field: "releaseCondition" },{ field: "backBillNo" },{ field: "backBillRemark" }]
//    };
	
    var skipTextareaChange = false;
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "orderNo") {
   		   skipTextareaChange = Utils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   };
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
    
    //适应全屏
	Utils.autoPageSize(170);
    
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
	
	dsCriteria.focusEditControl('orderNo');
	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	// 目的地按编码及名称搜索
	window.doGetDestinationFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	
});
