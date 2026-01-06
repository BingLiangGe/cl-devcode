/**
 * Title: WayBillAudit
 * Author: Lance.Lin
 * Date: 2015-02-05
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./waybillaudit-ds'),
		DetailView = require('./waybilldetail'),
		BizCache = require("bizcommon").bizcache;//引入缓存包
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	// 取得各个数据集
	var dsWayBill = DataSet.dsWayBill,
		dsBranch = DataSet.dsBranch,
		dsSenderBranch = DataSet.dsSenderBranch,
		dsDestination = DataSet.dsDestination,
		dsCustomer = DataSet.dsCustomer,
		dsCriteria  = DataSet.dsCriteria;
	
	// 从本地缓存中读取数据
	var branchCode = user.branchCode;
	
	// 全局变量，是否有权限
	var hasRight = false;
	
	// 定义查询地址
	var updateaudit = '/cl-restapi/waybill/audit.do';
	var deleteUrl = '/cl-restapi/waybill/delete.do';
	
	// 运单信息数据集
	dsWayBill.queryUrl('/cl-restapi/waybill/queryaudit.do');
	dsWayBill.recordClass('com.chenlai.cloud.tms.waybill.WayBill');

	//寄件网点数据集
	BizCache.queryData('pub_branch').done(function(data){
		if(data){
			DataSet.dsSenderBranch.dataList(data);
    		DataSet.dsSenderBranch.fixedFilter('like([innerCode], "' + user.innerCode + '%")');
    		DataSet.dsSenderBranch.filtered(true);
			//查询条件，寄件网点默认是用户所在网点
			DataSet.dsCriteria.setFieldValue('senderBranch', branchCode);
		}
	});
	
	//当前位置网点/目的网点数据集
	BizCache.queryData('pub_branch').done(function(data){
		dsBranch.dataList(data);
	});
	
	//目的地数据集
	BizCache.queryData('pub_destination').done(function(data){
		dsDestination.dataList(data);
	});
	
	
	///寄件客户数据集
	BizCache.queryData('pub_customer').done(function(data){
		dsCustomer.dataList(data);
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
	
	//运单编辑界面
	DataSet.showPage = function(action){
		//获取参数
		var wayBillNo = DataSet.dsWayBill.getFieldValue('wayBillNo');
		var state = DataSet.dsWayBill.getFieldValue('state');
		var senderBranch = DataSet.dsWayBill.getFieldValue('senderBranch');
		
		// 录单网点
		var createBranch = DataSet.dsWayBill.getFieldValue('createBranch');
		
		// 当前所在位置
		var currentPosition = DataSet.dsWayBill.getFieldValue('branchCode');
		var auditState = DataSet.dsWayBill.getFieldValue('auditState');
		if(action == 1){
			DetailView.showPage(wayBillNo, action);
		}else{
//			if(state != 10) {
//				Clui.alert("运单状态不允许修改!", null, 'warning');
//				return ;
//			}
//			if(auditState == 1) {
//				Clui.alert("运单已经完成审核，不允许修改!", null, 'warning');
//				return ;
//			}
			
			checkState(wayBillNo).done(function(){
				// 当前登录人网点
				var currentBranchCode = user.branchCode;
				if(currentPosition == senderBranch || currentPosition == currentBranchCode 
						|| currentBranchCode == createBranch
						|| checkSettlementCenter(senderBranch)) {
					DetailView.showPage(wayBillNo, 2, function(result){
						if(result) {
							dsWayBill.query(dsCriteria.getRecord());
						}
					});
				} else {
					Clui.alert("运单寄件网点与操作网点不一致，不允许修改!");
				}
			}).fail(function(msg, type){
				Clui.alert(msg, null, 'warning');
			});
		}
	};
	
	// 提交表单前验证
	function checkState(wayBillNo) {
		return $.Deferred(function(dfd){
			var reqData =  {'tenantId':tenantId, "wayBillNo":wayBillNo};
			Utils.ajax({
				url : "/cl-restapi/waybill/verifystate.do", 
				async : false,
				data: reqData,
				successHandler : function(data) {
					if (data) {//已登记的给出提示
						if(data.isRegister&&!data.isSigned){
							dfd.reject("代收货款已经登记的运单不能修改!");
						}else if(!data.isRegister&&data.isSigned){
							dfd.reject("已经被签收的运单不能修改!");
						}else if(data.isRegister&&data.isSigned){
							dfd.reject("已经被签收或者代收货款已登记的运单不能再修改！");
						}
					}
				},
			});
			dfd.resolve();
		})}
	
	// 判断当前登录用户是否是寄件网点的上级财务中心
	function checkSettlementCenter(branchcode) {
		// 当前登录用户是否属于财务中心
		var isSettlementCenter = user.isSettlementCenter;
		if(isSettlementCenter == 0){
			return false;
		}
		
		// 当前网点的内部编码
		var innerCode = user.innerCode;
		
		// 寄件网点或者操作网点的内部编码
		var branchInnerCode = '';
		var arrays = DataSet.dsBranch.dataList();
		for(var index in arrays) {
			if(arrays[index].branchCode == branchcode) {
				branchInnerCode = arrays[index].innerCode;
				break;
			}
		}
		
		// 判断当前登录用户是否是寄件网点的上级财务中心
		if(branchInnerCode.indexOf(innerCode) == 0) {
			return true;
		}
		
		return false;
	}
	
	// 删除运单
	DataSet.deletePage = function(wayBillNo){
		//获取参数
		var wayBillNo = DataSet.dsWayBill.getFieldValue('wayBillNo');
		var state = DataSet.dsWayBill.getFieldValue('state');
		var pickupState = DataSet.dsWayBill.getFieldValue('pickupState');
		var senderBranch = DataSet.dsWayBill.getFieldValue('senderBranch');
		var branchCodes = DataSet.dsWayBill.getFieldValue('branchCode');
		if(state != 10) {
			Clui.alert('运单已经进行配载,不允许删除！', null, 'warning');
			return;
		}
		if(pickupState == 1) {
			Clui.alert('运单已经进行派车绑定,不允许删除！', null, 'warning');
			return;
		}
		if(branchCodes != senderBranch) {
			Clui.alert('运单寄件网点与操作网点不一致，不允许删除!', null, 'warning');
			return;
		}
		Clui.confirm('您确认要删除选中的运单吗?',function(){
			var params = {waybillno: wayBillNo};
			// 发起删除请求
			Utils.ajax({
		    	url: deleteUrl,
				data: params,
				successHandler: function(data,textStatus,jqXHR){
					Clui.alert(data.errorMessage,null,"success");
			    	// 删除列表记录
			    	dsWayBill.deleteRecord();
			    	events.queryAudit();
				},
    			error: function(jqXHR,textStatus,errorThrown){
    				console.error("请求异常，请稍后重试！");
    			}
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
	    	var callBack;
	    	if(dsCriteria.getFieldValue('wayBillNo') != null){
	    		$("body").showLoading();
				callBack = dsWayBill.query(dsCriteria.getRecord());
				if(callBack){
					callBack.done(function(){
						$("body").hideLoading();
					});
					callBack.fail(function(){
						$("body").hideLoading();
					});
				}else{
					$("body").hideLoading();
				}
			}else if(dsCriteria.confirm()) {
				etd = dsCriteria.getFieldValue('createTime',0).getTime();
				eta = dsCriteria.getFieldValue('createTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('下单时间查询跨度不能超过一个月！');
					return false;
				}else{
					$("body").showLoading();
					callBack = dsWayBill.query(dsCriteria.getRecord());
					if(callBack){
						callBack.done(function(){
							$("body").hideLoading();
						});
						callBack.fail(function(){
							$("body").hideLoading();
						});
					}else{
						$("body").hideLoading();
					}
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
				Clui.alert('没有可审核的数据！', null, 'warning');
			}else if(dsWayBill.selectedRecords() == 0){
				Clui.alert('请选择审核数据！', null, 'warning');
			}else{
				DataSet.showConfirmAudit();
			}
		}
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryAudit, actionCode: 'query'},
		{selector: '#btnCancle', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
		{selector: '#btnAudit', evt:'click', func:events.wayBillAudit, actionCode: 'audit'}
	];
	BizCommonUtils.createAction('wb_waybill_audit', actions);
	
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
					window.setTimeout(function(){DataSet.showPage(1);}, 1);
				}
				
				var update = document.createElement("a");
				update.innerHTML = '修改';
				update.href = 'javascript:void(0);';
				update.onclick=function(){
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
	            var emptys = document.createElement("span");
	            emptys.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(update);
	            oDiv.appendChild(emptys);
	            if(hasRight) {
	            	oDiv.appendChild(dlt);
	            }
			}
		};
	
	// 带有特殊列表格，如编辑图标等
    childFldCfg = { type: "DBTable", dataset: "dsWayBill",hasSeqCol:true, hasSelectCol:true,onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: commandCellRender,width:90,label:'操作'},
    		          { field: "wayBillNo" },{ field: "orderNo" },{ field: "senderBranch" },{ field: "senderCustomer" }, 
    		          { field: "senderTel" },{ field: "createTime" }, { field: "receiverDestination" }, 
    		          { field: "receiverBranch" },{ field: "branchCode" }, { field: "state" }, { field: "receiverCustomer" }, 
    		          { field: "receiver" },{ field: "receiverTel" },{ field: "auditState" },{ field: "totalQuantity"},{ field: "totalFreight" },{ field: "totalInsurance"},
    		          { field: "otherFee" }, { field: "remark" }, { field: "prepaidAmount" },{ field: "prepaidPayMethod" },{ field: "collectAmount" },
    		          { field: "backpaidAmount" },{ field: "totalAmount" },{ field: "transportTypeId" },{ field: "shippingMethodId" },{ field: "pickupMethodId" },
    		          { field: "goodsPayment" },{ field: "pickupUserId" },{ field: "releaseCondition" },{ field: "backBillNo" },{ field: "backBillRemark" },
    		          { field: "paymentState"}]
    };
	
    var skipTextareaChange = false;
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "wayBillNo") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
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
	Utils.autoPageSize(190);
	
	// 查询权限
	BizCache.queryData('auth_permission').done(function(data){
		for(var index in data) {
    		if(data[index].boCode == 'wb_waybill_audit' && data[index].actionCode == 'audit') {
    			hasRight = true;
    			break;
    		}
    	}
		
		// 展示jslet控件效果
		jslet.ui.install(null,function(){
			parent.globalModule.pageDone(menuId);
		});
	});
});
