/**
 * Title: WayBillAudit
 * Author: Lance.Lin
 * Date: 2015-02-05
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('utils'),
		Clui = require('clui'),
		DataSet = require('./waybillaudit-ds'),
		DetailView = require('./waybilldetail'),
		Cache = require("bizcache");//引入缓存包
	
	// 取得各个数据集
	var dsWayBill = DataSet.dsWayBill,
		dsReceiverBranch = DataSet.dsReceiverBranch,
		dsSenderBranch = DataSet.dsSenderBranch,
		dsDestination = DataSet.dsDestination,
		dsCustomer = DataSet.dsCustomer,
		dsCriteria  = DataSet.dsCriteria;
	
	//用户信息
	var branchCode = sessionStorage.getItem('branchCode'),
		innerCode = sessionStorage.getItem('innerCode');
	
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	var updateaudit = '/cl-restapi/waybill/audit.do';
	var deleteUrl = '/cl-restapi/waybill/delete.do';
	
	// 运单信息数据集
	dsWayBill.queryUrl('/cl-restapi/waybill/queryaudit.do');
	dsWayBill.recordClass('com.chenlai.cloud.tms.waybill.WayBill');
	
	//目的网点数据集
	dsReceiverBranch.queryUrl(selectUrl);
	dsReceiverBranch.query({bocode:'pub_branch'});
	
	//寄件网点数据集
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			DataSet.dsSenderBranch.dataList(data);
			DataSet.dsSenderBranch.fixedFilter('like([innerCode], "' + innerCode + '%")');
			DataSet.dsSenderBranch.filtered(true);
			//查询条件，寄件网点默认是用户所在网点
			DataSet.dsCriteria.setFieldValue('senderBranch', branchCode);
		}
	});
	
	//目的地数据集
	dsDestination.queryUrl(selectUrl);
	dsDestination.query({bocode:'pub_destination'});
	
	///寄件客户数据集
	dsCustomer.queryUrl(selectUrl);
	dsCustomer.query({bocode:'pub_customer'});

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
	
	//运单编辑界面
	DataSet.showPage = function(wayBillNo){
		var wayBillNo = DataSet.dsWayBill.getFieldValue('wayBillNo');
		DetailView.showPage(wayBillNo, 2);
	};
	
	// 删除运单
	DataSet.deletePage = function(wayBillNo){
		//获取参数
		var wayBillNo = DataSet.dsWayBill.getFieldValue('wayBillNo');
		var state = DataSet.dsWayBill.getFieldValue('state');
		var pickupState = DataSet.dsWayBill.getFieldValue('pickupState');
		if(state != 10) {
			Clui.alert('运单已经进行配置,不允许删除！');
			return;
		}
		if(pickupState == 1) {
			Clui.alert('运单已经进行派车绑定,不允许删除！');
			return;
		}
		
		Clui.confirm('您确认要删除选中的运单吗?',function(){
			var params = {waybillno: wayBillNo};
			// 发起删除请求
		    $.post(deleteUrl, params).done(function(data, textStatus, jqXHR) {
		    	Clui.alert(data.errorMessage);
		    	// 删除列表记录
		    	dsWayBill.deleteRecord();
		    });
		});
	};
	
	//合计数据
	function countAuditData(){
	    var data = dsWayBill.selectedRecords();
	    var billnoCount = 0,
	    	totalFreightSum = 0,
	    	otherFeeSum = 0;
	    var wayBillNo = {};
	    if(data && data.length > 0){
	    	$.each(data, function(key,value){
	    		if(value.totalFreight != null){
	    			totalFreightSum = Utils.accAdd(totalFreightSum,value.totalFreight);
	    		}
	    		if(value.otherFee != null){
	    			otherFeeSum = Utils.accAdd(otherFeeSum,value.otherFee);
	    		}
	    		if(!wayBillNo[value.waybillNo]){
	    			wayBillNo[value.waybillNo] = value.waybillNo;
	    			billnoCount++;
	    		}
	    	})
	    }
	    $('#wayNoCountLab').text(billnoCount);
    	$('#totalFreightSumLab').text(totalFreightSum);
    	$('#otherFeeSumLab').text(otherFeeSum);
	}
	
	// 监听
	dsWayBill.datasetListener(doDatasetEvent);
	
	// 选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
			countAuditData();
		}
	}
	
	/**
	 * 事件组
	 */
	var events = {
		queryAudit : function() {
			//清空合计
			$('#wayNoCountLab').text(0);
	    	$('#totalFreightSumLab').text(0);
	    	$('#otherFeeSumLab').text(0);
			if(dsCriteria.confirm()) {
				etd = dsCriteria.getFieldValue('createTime',0).getTime();
				eta = dsCriteria.getFieldValue('createTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('下单时间查询跨度不能超过一个月！');
					return false;
				}else{
					dsWayBill.query(dsCriteria.getRecord());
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
			dsCriteria.setFieldValue('senderBranch', branchCode);
		},
		
		wayBillAudit : function(){
			//判断是否选择了数据
			if(dsWayBill.selectedRecords() == null){
				Clui.alert('没有可审核的数据！');
			}else if(dsWayBill.selectedRecords() == 0){
				Clui.alert('请选择审核数据！');
			}else{
				DataSet.showConfirmAudit();
			}
		}
	};
	
	//点击事件
	var eventMap = {
		'#btnSearch click' : events.queryAudit,
		'#btnCancle click' : events.criteriaCancel,
		'#btnAudit click' : events.wayBillAudit	
	}
	//启用事件
	Utils.fireEvent(eventMap);
	
	//审核确认
	DataSet.showConfirmAudit = function(){
		Clui.confirm('您确认审核通过吗?',function(){
			dsWayBill.submitSelected(updateaudit).done(function(){
				dsWayBill.query(dsCriteria.getRecord());}).done(function(){
					Clui.alert('审核成功！');
				});
		});
	};
	
	//操作
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("a");
				detail.innerHTML = '详细';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					window.setTimeout(function(){DataSet.showPage();}, 1);
				}
				var dlt = document.createElement("a");
				dlt.innerHTML = '删除';
				dlt.href = 'javascript:void(0);';
				dlt.onclick=function(){
	            	window.setTimeout(function(){DataSet.deletePage();}, 1);
	            }
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(dlt);
			}
		};
	
	// 带有特殊列表格，如编辑图标等
    childFldCfg = { type: "DBTable", dataset: "dsWayBill",hasSeqCol:true, hasSelectCol:true,onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: commandCellRender,width:80,label:'操作'},
    		          { field: "wayBillNo" },{ field: "orderNo" },{ field: "senderBranch" },{ field: "senderCustomer" }, 
    		          { field: "senderTel" },{ field: "createTime" }, { field: "receiverDestination" }, 
    		          { field: "receiverBranch" },{ field: "branchCodes" }, { field: "state" }, { field: "receiverCustomer" }, 
    		          { field: "receiver" },{ field: "receiverTel" },{ field: "auditState" },{ field: "totalFreight" }, 
    		          { field: "otherFee" }, { field: "remark" }]
    };
	
    var skipTextareaChange = false;
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "wayBillNo") {
   		   skipTextareaChange = Utils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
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
    
	dsCriteria.focusEditControl('wayBillNo');
    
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
	
	//适应全屏
	Utils.autoPageSize(160);
	
	// 展示jslet控件效果
	jslet.ui.install(null, parent.globalModule.pageDone);
});
