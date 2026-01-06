/**
 * Title: backpaidcash
 * Author: Lance.Lin
 * Date: 2015-04-21
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('utils'),
		Clui = require('clui'),
		Filesystem = require('filesystem'),
		DataSet = require('./backpaidcash-ds'),
		Cache = require("bizcache");//引入缓存包
	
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
	
	// 回付现金收入信息数据集
	dsBackPaidCash.queryUrl('/cl-restapi/cashinoutconfirm/querybackpaidcash.do');
	dsCollectOrder.submitUrl('/cl-restapi/cashinoutconfirm/submit.do');
	var queryUrl = '/cl-restapi/cashinoutconfirm/querycollectorder.do';
	var getUrl = "/cl-restapi/cashinoutconfirm/get.do";
	
	//寄件网点
	dsCustomerName.queryUrl('/cl-restapi/cashinoutconfirm/querycustomername.do');
	dsCustomerName.query();
	
	//回付清单号
	dsBackPaidListNo.queryUrl('/cl-restapi/cashinoutconfirm/querybackpaidlistno.do');
	dsBackPaidListNo.query();
	
	//目的网点数据集
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			DataSet.dsReceiverBranch.dataList(data);
			DataSet.dsReceiverBranch.filtered(true);
		}
	});
	
	//目的地数据集	
	Cache.queryData('pub_destination').done(function(data){
		if(data){
			DataSet.dsDestination.dataList(data);
			DataSet.dsDestination.filtered(true);
		}
	});
	
	//员工信息数据集
	Cache.queryData('pub_staff').done(function(data){
		if(data){
			DataSet.dsStaff.dataList(data);
		}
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
	dsCollectOrder.onCheckSelectable(function(){ return this.changedStatus()});
	
	//创建运单明细弹出窗
	var dialog = Clui.createDialog({
		title : '运单明细',
		contentId : 'dialogContent',
		width: 850,
        height: 400,
		buttons:[]
	});
	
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
			// 参数键值对
			var params = {
				backPaidListNo : backPaidListNo,
			};
			dsCollectOrder.queryUrl(queryUrl);
			dsCollectOrder.query(params);
			DataSet.dsCollect.setFieldValue('backPaidListNo',backPaidListNo);
			DataSet.dsCollect.setFieldValue('backPaidAmount',backPaidAmount);
			DataSet.dsCollect.setFieldValue('collectAmount',collectAmount);
			dialogs.show();
		}	
	};
	
	var amount = 0;
	var uncollectedAmount = 0;
	var collectAmount = 0;
    dsCollectOrder.onFieldChange(function(fieldName, fieldValue){
    	uncollectedAmount = dsBackPaidCash.getFieldValue('uncollectedAmount');
    	   if(fieldName == "collectAmount" && fieldValue > uncollectedAmount && fieldValue > amount) {
    		   Clui.show('输入的收款不能大于未付金额！');
    		   collectAmount = fieldValue;
    	   }else if(fieldName == "collectAmount" && fieldValue < uncollectedAmount){
    		   amount += fieldValue;
    		   collectAmount = 0;
    	   }else{
    		   amount = 0;
    	   }
     });
	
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
					Clui.show('下单时间查询跨度不能超过一个月！');
					return false;
				}else{
					dsBackPaidCash.query(dsCriteria.getRecord());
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
			//生成收款编号
			getCollectOrderNo();
		},
		
		//提交收款单
		saveCollectOrder : function(){
			if(amount < uncollectedAmount && collectAmount < uncollectedAmount){
				// 遍历收款列表，填充客户名称、单号
				for(var index in dsCollectOrder.dataList()) {
					dsCollectOrder.dataList()[index].customerName = customerName;
					dsCollectOrder.dataList()[index].billNo = backPaidListNo;
				};
				
				dsCollectOrder.submit().done(function(data){
					dialogs.close();
				});
			}else{
				Clui.show('输入的收款不能大于未付金额！');
			}
		},
		//删除
		deleteCollectOrder : function() {
			//判断为新增时可删除
			if(dsCollectOrder.changedStatus()){
				dsCollectOrder.deleteRecord();
			}; 
		},
		
		//取消
		cancelCollectOrder : function() {
			dsCollectOrder.cancel();
			dialogs.close();
		}
	}
	
	//点击事件
	var eventMap = {
		'#btnSearch click':events.queryWayBill,
		'#btnCancle click':events.criteriaCancel,
		'#btnNew click' : events.newCollectOrder,
		'#btnSubmit click' : events.saveCollectOrder,
		'#btnDelete click' : events.deleteCollectOrder,
		'#btnCancel click' : events.cancelCollectOrder
	}
	//启用事件
	Utils.fireEvent(eventMap);
	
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
    		          { field: "uncollectedAmount" },{ field: "createTime" }, { field: "customerName" }
    		         ]
    };
	
    var skipTextareaChange = false;
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "wayBillNo") {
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
	Utils.autoPageSize(160);
    
	// 展示jslet控件效果
	jslet.ui.install(null, parent.globalModule.pageDone);
	
	// 经手人按编码及名称搜索
	window.doGetStaffFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'staffId';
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
});
