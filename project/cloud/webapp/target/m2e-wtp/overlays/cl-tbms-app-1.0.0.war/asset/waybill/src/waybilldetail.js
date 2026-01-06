/**
 * Title: wayBillDetail
 * Author: Terry.Zhong
 * Date: 2015-03-10
 * */
define(function(require,exports,module){
	// 运单、运单明细及运单费用的数据集定义
	var dsWayBill = null;
	var dsWayBillDetail = null;
	var dsWayBillFee = null;
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('utils'),
		Clui = require('clui'),
		DetailView = {},
		Synchronizer = require("synchronizer");
	
	// 获取参数
	var waybillbocode = 'wb_waybill';
	var detailbocode = 'wb_waybillgoods';
	var feebocode = 'pub_fee';
	var waybillfee = 'wb_waybillfee';
	
	// 定义查询地址
	var loadUrl = "/cl-restapi/waybill/load.do";
	var submitUrl = "/cl-restapi/waybill/save.do";
	
	// 0 不生成提货密码 1生成提货密码
	var sendsms = 0;
	// 0不保存寄件客户 1保存寄件客户
	var savesender = 0;
	// 0不保存收件客户 1保存收件客户
	var savereceiver = 0;
	var times = 0;
	
	// 回单备注的下拉数据集
	var backBillRemarkFldCfg =[{ name: 'name', type: 'S', length: 30, displayWidth: 10}];
	var dsBackBillRemark = jslet.data.createDataset('dsBackBillRemark', backBillRemarkFldCfg, {keyField: 'name', codeField: 'name', nameField: 'name', autoRefreshHostDataset:true});
	var data = [{name: '无需回单'},{name: '传真清单'},{name: '随货清单'},{name: '签收运单'}];
	dsBackBillRemark.dataList(data);
	
	// 普通
	var headerHtml = 'fields:[{field:"waybillNo"},{field:"senderBranch"},{field:"receiverDestination"},{field:"receiverBranch"}]';
	
	// 寄件客户
	var senderCustomHtml = 'fields:[{field:"senderCustomer"},{field:"sender"},{field:"senderProvince"},{field:"senderTel"},{field:"senderCity"},{field:"pickupAddress"}]';
	
	// 收件客户
	var receiverCustomHtml = 'fields:[{field:"receiverCustomer"},{field:"receiver"},{field:"receiverProvince"},{field:"receiverTel"},{field:"receiverCity"},{field:"receiverAddress"}]';
	
	// 费用
	var feeHtml = 'fields:[{field:"prepaidAmount"},{field:"prepaidPayMethod"},{field:"collectAmount"},{field:"backPaidAmount"},{field:"totalAmount"}]';
	
	// 运输方式
	var transHtml = 'fields:[{field:"transportTypeId"},{field:"shippingMethodId"},{field:"pickupMethodId"},{field:"goodsPayment"},{field:"pickupUserId"}]';
	
	// 放货条件
	var conditionHtml = 'fields:[{field:"releaseCondition"},{field:"backBillNo"},{field:"backBillRemark"}]';
	
	// 电话号码
	var phoneHtml = 'fields:[{field:"smsMobileNo"}]';

	// 备注
	var remarkHtml = 'fields:[{field:"remark"}]';
	
	// 配置各列展示的数量
	var columnCount = 4;
	var cusColumnCount = 2;
	
	// 对话框展示内容的html代码
	var content = '<div class="panel panel-default">';
	content += '<div class="panel-heading"><i class="fa"></i>';
	content += '<div class="btn-group btn-group-sm fn-abs-right">';
	content += '<button class="btn btn-default" id="btnSaveSenderCustomer"><i class="fa fa-floppy-o"></i> 保存寄件客户F7</button>';
	content += '<button class="btn btn-default" id="btnSaveReceiverCustomer"><i class="fa fa-floppy-o"></i> 保存收件客户F8</button>';
	content += '<button class="btn btn-default" id="btnSaveWayBill"><i class="fa fa-floppy-o"></i> 保存继续F9</button>';
	content += '<button class="btn btn-default" id="btnPrintWayBill"><i class="fa fa-print"></i> 运单打印F3</button>';
	content += '<button class="btn btn-default" id="btnPrintWayBillDetail"><i class="fa fa-print"></i> 子单打印F4</button>';
	//content += '<button class="btn btn-default" id="btnResetWayBill"><i class="fa fa-undo"></i> 取消</button>';
	content += '</div>';
	content += '</div>';
	content += '<div class="panel-body">';
	content += '<div class="form-horizontal" id="waybill">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"' + columnCount + '",onlySpecifiedFields: true,' + headerHtml + '\' style="margin-top:1px"></div>';

	content += '<div class="form-group form-group-sm">';
	content += '<div class="col-sm-6">';
	content += '<div class="panel-horizontal panel-default body-yellow">';
	content += '<div class="panel-heading"><i class="fa fa-send"></i>寄件人</div>';
	content += '<div class="panel-body body-yellow col-xxs">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"' + cusColumnCount + '",onlySpecifiedFields: true,' + senderCustomHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';

	content += '<div class="col-sm-6">';
	content += '<div class="panel-horizontal panel-default body-blue">';
	content += '<div class="panel-heading"><i class="fa  fa-suitcase"></i>收件人</div>';
	content += '<div class="panel-body body-blue col-xxs">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"' + cusColumnCount + '",onlySpecifiedFields: true,' + receiverCustomHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
                 
	content += '<div class="panel panel-default">';
	content += '<div class="panel-heading"><i class="fa fa-glass"></i> 货物及费用信息';
	content += '<div class="btn-group btn-group-sm fn-abs-right">';
	content += '<button class="btn btn-default" id="btnInsertWayBillDetail"><i class="fa fa-plus"></i> 新增</button>';
	content += '<button class="btn btn-default" id="btnDeleteWayBillDetail"><i class="fa fa-trash-o"></i> 删除</button>';
	content += '</div>';
	content += '</div>';
	content += '<div class="panel-body form-group-sm">';
	content += '<div data-jslet=\'type:"DBTable",dataset:"' + detailbocode + '", readOnly:false\' style="height:130px!important"></div>';
	content += '<div class="clui-display-modify form-horizontal">';
	content += '<div class="form-group form-group-sm">';
	content += '<div class="col-sm-4">';
	content += '<div data-jslet=\'type:"DBTable",dataset:"' + waybillfee + '", readOnly:false\' style="height:130px!important"></div>';
	content += '</div>';
	content += '<div class="col-sm-2 col-billno-fee">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"1",onlySpecifiedFields: true,' + feeHtml + '\'></div>';
	content += '</div>';
	content += '<div class="col-sm-3 col-billno-trans">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"1",onlySpecifiedFields: true,' + transHtml + '\'></div>';
	content += '</div>';
	content += '<div class="col-sm-3 col-billno-trans">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"1",onlySpecifiedFields: true,' + conditionHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
				
	content += '<div class="form-group form-group-sm">';
	content += '<div class="col-sm-3 col-billno">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"1",onlySpecifiedFields: true,' + phoneHtml + '\'></div>';
	content += '</div>';
	content += '<div class="col-sm-2">';
	content += '<div class="btn-group btn-group-sm">';
	content += '<button class="btn btn-default" id="btnGenerateDeliveryPwd"><i class="fa fa-envelope-o"></i> 生成提货密码</button>';
	content += '</div>';
	content += '</div>';
	content += '<div class="col-sm-7 col-billno-strict">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"1",onlySpecifiedFields: true,' + remarkHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	
	// 为按钮绑定事件
	var $content = $(content);
	$content.find('#btnGenerateDeliveryPwd').on('click',function(){
		events.doGenerateDeliveryPwd();
	});
	$content.find('#btnPrintWayBill').on('click',function(){
		events.doPrintWayBill();
	});
	$content.find('#btnPrintWayBillDetail').on('click',function(){
		events.doPrintWayBillDetail();
	});
	$content.find('#btnSaveSenderCustomer').on('click',function(){
		events.doSaveSenderCustomer();
	});
	$content.find('#btnSaveReceiverCustomer').on('click',function(){
		events.doSaveReceiverCustomer();
	});
	$content.find('#btnSaveWayBill').on('click',function(){
		events.doSaveWayBill();
	});
	$content.find('#btnInsertWayBillDetail').on('click',function(){
 	   events.doInsertWayBillDetail();
    });
	$content.find('#btnDeleteWayBillDetail').on('click',function(){
 	   events.doDeleteWayBillDetail();
    });
    
	/**
	 * 事件组
	 */
	var events = {		
		doInsertWayBillDetail:function(){
			dsWayBillDetail.insertRecord();
		},
		
		doDeleteWayBillDetail:function(){
			dsWayBillDetail.deleteRecord();
		},
		
		doGenerateDeliveryPwd:function(){
			// 取得手机号码 
			var telephone = dsWayBill.getFieldValue('smsMobileNo');
			if(Utils.isMobile(telephone)) {
				sendsms = 1;
				dsWayBill.editRecord();
				
				Clui.alert('客户提货密码登记成功。');
			} else {
				Clui.alert('请输入合法手机号码。');
			}
		},
		
		doPrintWayBill:function(){
			Clui.alert('dddd');
		},
		
		doPrintWayBillDetail:function(){
			Clui.alert('dddd');
		},
		
		doSaveSenderCustomer:function() {
			// 检验寄件客户必填项信息
			var senderCustomer = dsWayBill.getFieldValue('senderCustomer');
			if(!senderCustomer) {
				Clui.alert('请输入寄件客户的名称！');
				return false;
			}
			
			var senderTel = dsWayBill.getFieldValue('senderTel');
			if(!senderTel) {
				Clui.alert('请输入寄件联系电话！');
				return false;
			}
			
			savesender = 1;
			dsWayBill.editRecord();
			
			Clui.alert('寄件客户保存成功。');
		},
		
		doSaveReceiverCustomer:function() {
			// 检验收件客户必填项信息
			var receiverCustomer = dsWayBill.getFieldValue('receiverCustomer');
			if(!receiverCustomer) {
				Clui.alert('请输入收件客户的名称！');
				return false;
			}
			
			var receiverTel = dsWayBill.getFieldValue('receiverTel');
			if(!receiverTel) {
				Clui.alert('请输入收件联系电话！');
				return false;
			}
			
			savereceiver = 1;
			dsWayBill.editRecord();
			
			Clui.alert('收件客户保存成功。');
		},
		
		doSaveWayBill:function() {
			// 验证表单
			if(!checkForm()) {
				return ;
			}
			
			var params = {
				'sendsms': sendsms,
				'savesender': savesender,
				'savereceiver': savereceiver
			};
			var doneEvent = dsWayBill.submit(params).done(function(data){
				Clui.alert(data.errorMessage);
				
				// 还原标识位
				sendsms = 0;
				savesender = 0;
				savereceiver = 0;
			});
		},
		
		doCalculateFreight:function() {
			// 自动计算运费
			
		},
		
		doCalculateInsurance:function() {
			// 自动计算保费
			
		},
		
		doCalculateTransferFee:function() {
			// 自动计算中转费
			
		},
		
		doCalculateDeliveryFee:function() {
			// 自动计算派件费
			
		}
	}

	/**
	 * [F1:112],[F2:113],[F3:114],[F4:115],[F5:116],[F6:117]
	 * [F7:118],[F8:119],[F9:120],[F10:121],[F11:122],[F12:123]
	 */
    var keyMap = {
		'114': function(){
    		events.doPrintWayBill();
    	},
    	
    	'115': function(){
    		events.doPrintWayBillDetail();
    	},
    	
    	'118': function(){
    		events.doSaveSenderCustomer();
    	},
    	
    	'119': function(){
    		events.doSaveReceiverCustomer();
    	},
    	
    	'120': function(){
    		events.doSaveWayBill();
    	}
    };
    // 启用键盘按键事件
    Utils.fireKeyEvent(keyMap);
    
    var dialog;
	DetailView.showPage = function(wayBillNo, action ,cancelCallback){
		// 打开对话框
		// 弹出框
		dialog = dialog==undefined ? Clui.createDialog({
			title: '运单信息',
			bodyContent : $content,
			width: '90%',
	        height: '100%',
	        buttons:[],
	        cancel:function(){
	        	cancelCallback && cancelCallback();
	        }
		}) : dialog;
		
		dialog.show();
		
		// 还原标识位
		sendsms = 0;
		savesender = 0;
		savereceiver = 0;
		
		if(action == 1) {
			// 明细
			$content.find('button.btn-default').hide();
		} else {
			// 编辑
			$content.find('button.btn-default').show();
		}
		
		// 第一次调用需要加载数据集
		if(times == 0) {
			// 加载同步器
		    var synchronizer = new Synchronizer(2);
		    synchronizer.done(function(){
		    	synchronizerDone(wayBillNo, action);
		    });
		    
			// 动态创建数据集
			var dsfactory = require('datasetfactory');
			dsfactory.createDataset(waybillbocode);
			dsfactory.onAllDatasetCreated = function() {
				synchronizer.endTask();
			};
			dsfactory.onDatasetLoaded = function(boCode) {
				if(boCode == feebocode) {
			       synchronizer.endTask();
				}
			};
		} else {
			// 直接请求运单数据
			doQueryData(wayBillNo, action);
		}
		times++ ;
	};
	
	// 同步器完成之后执行的方法
	function synchronizerDone(wayBillNo, action){
		// 取得运单数据集
        dsWayBill = jslet.data.getDataset(waybillbocode);
        dsWayBill.submitUrl(submitUrl);
        
        // 取得货物明细数据集
        dsWayBillDetail = jslet.data.getDataset(detailbocode);
        
		// 取得运单费用数据集
        dsWayBillFee = jslet.data.getDataset(waybillfee);
        
        // 查询数据
		doQueryData(wayBillNo, action);
		
		// 绑定费用的自动计算
        bindingFee();
        
		// 展示画面
	    jslet.ui.install($content[0], parent.globalModule.pageDone);
	}
	
	// 根据运单号查询数据
	function doQueryData(wayBillNo, action) {
		// 参数键值对
		var params = {
			waybillbocode: waybillbocode,
			detailbocode: detailbocode,
			feebocode: waybillfee,
			waybillno : wayBillNo
		};
		
		// 发起查询
	    $.post(loadUrl, params).done(function(data, textStatus, jqXHR) {
	    	if(!data.extraEntities.waybill || data.extraEntities.waybill.length == 0) {
	    		dsWayBill.dataList(null);
	    		Clui.alert("数据不存在！");
				return false;
	    	}
	    	
	    	// 运单数据
	    	dsWayBill.dataList(data.extraEntities.waybill);
            
            if(action == 1) {
            	// 让运单不可编辑
            	dsWayBill.readOnly(true);
                dsWayBillDetail.readOnly(true);
                dsWayBillFee.readOnly(true);
    		} else {
    			// 让运单编号不可编辑
    			dsWayBill.readOnly(false);
                dsWayBillDetail.readOnly(false);
                dsWayBillFee.readOnly(false);
                
                // 添加事件规则
                var rule1 = {
                	condition: '1==1',
                    rules:[{field: 'waybillNo', meta: {disabled: true}}]
                };
                dsWayBill.contextRules([rule1]);
                dsWayBill.enableContextRule();
    		}
	    });
	}
	
	// 提交表单前验证
	function checkForm() {
		// 校验子单号的数量
		var records = dsWayBillDetail.dataList();
		if(records && records.length > 0) {
			for(var i in records) {
				var quantity = records[i].quantity;
				if(!quantity) {
					Clui.alert("请输入货物的件数！");
					return false;
				}
				
				quantity = parseInt(quantity);
				if(quantity == 0) {
					Clui.alert("货物的件数必须大于0！");
					return false;
				}
				var childbills = records[i].childBill;
				if(childbills) {
					if(childbills.indexOf(',') > 0) {
						var arrays = childbills.split(',');
						if(arrays.length != quantity) {
							Clui.alert("子单号的数量与货物的件数不相等！");
							return false;
						}
					} else if(childbills.indexOf('-') > 0) {
						var arrays = childbills.split('-');
						var length = parseInt(arrays[1]) - parseInt(arrays[0]) + 1;
						if(length != quantity) {
							Clui.alert("子单号的数量与货物的件数不相等！");
							return false;
						}
					}
				}
			}
		} else {
			Clui.alert("请录入货物信息！");
			return false;
		}
		
		return true;
	}
	
	// 绑定费用自动计算的触发条件
	function bindingFee() {
		dsWayBillDetail.onFieldChange(function(fieldName, fieldValue) {
	   	   if(fieldName == "freight" || fieldName == "insurance") {
	   		   calculateFee();
	   	   }
        });
		
		dsWayBillFee.onFieldChange(function(fieldName, fieldValue) {
	   	   if(fieldName == "amount") {
	   		   calculateFee();
	   	   }
	    });
		
	    dsWayBill.onFieldChange(function(fieldName, fieldValue) {
	       // 到付金额
	       if(fieldName == "collectAmount") {
	    	   if(fieldValue < 0) {
	    		   Clui.alert("到付金额不允许为负数,请重新调整！");
		   		   return;
	    	   }
	    	   calculateAmount(1);
	   	   } else if(fieldName == "backPaidAmount") {// 回付金额
	   		   if(fieldValue < 0) {
	    		   Clui.alert("回付金额不允许为负数,请重新调整！");
		   		   return;
	    	   }
	   		
	   		   calculateAmount(2);
	   	   }
	    });
	}
	
	// 计算回付/到付金额
	function calculateAmount(type) {
	   var currRec = dsWayBill.getRecord();
 	   // 寄付
 	   var prepaidAmount = parseFloat(currRec.prepaidAmount);
 	   // 到付
   	   var collectAmount = 0;
   	   if(currRec.collectAmount) {
   		   collectAmount = parseFloat(currRec.collectAmount);
   	   }
   	   // 回付
   	   var backPaidAmount = 0;
   	   if(currRec.backPaidAmount) {
   		   backPaidAmount = parseFloat(currRec.backPaidAmount);
   	   }
   	   // 合计
   	   var totalAmount =0;
   	   if(currRec.totalAmount) {
		   totalAmount = parseFloat(currRec.totalAmount);
	   }
   	
   	   if(type == 1) {
   		   // 原到付原金额
   	   	   var oldCollectAmount = totalAmount - prepaidAmount - backPaidAmount;
   	   	   // 到付金额差值
   	   	   var subCollectAmount = collectAmount - oldCollectAmount;
   	   	   
   	   	   // 先减寄付金额
   	   	   var newPrepaidAmount = prepaidAmount - subCollectAmount;
   	   	   if(newPrepaidAmount < 0) {
   	   		   var temp = backPaidAmount + newPrepaidAmount;
   	   		   if(temp < 0) {
   	   			   Clui.alert("到付金额调整后回付金额小于0,请重新调整！");
   		   		   return;
   	   		   }
   	   		   
   	   		   dsWayBill.setFieldValue('prepaidAmount', 0);
   	   		   dsWayBill.setFieldValue('backPaidAmount', temp);
   	   	   } else {
   	   		   dsWayBill.setFieldValue('prepaidAmount', newPrepaidAmount);
   	   	   }
   	   } else {
   		   // 原回付原金额
	   	   var oldBackPaidAmount = totalAmount - prepaidAmount - collectAmount;
	   	   // 回付金额差值
	   	   var subBackPaidAmount = backPaidAmount - oldBackPaidAmount;
	   	   
	   	   // 先减寄付金额
	   	   var newPrepaidAmount = prepaidAmount - subBackPaidAmount;
	   	   if(newPrepaidAmount < 0) {
	   		   var temp = collectAmount + newPrepaidAmount;
	   		   if(temp < 0) {
	   			   Clui.alert("回付金额调整后到付金额小于0,请重新调整！");
		   		   return;
	   		   }
	   		   
	   		   dsWayBill.setFieldValue('prepaidAmount', 0);
	   		   dsWayBill.setFieldValue('collectAmount', temp);
	   	   } else {
	   		   dsWayBill.setFieldValue('prepaidAmount', newPrepaidAmount);
	   	   }
   	   }
	}
	
	// 重新计算费用总额
	function calculateFee() {
		var total = 0;
		
		// 货物明细中的金额
		var records = dsWayBillDetail.dataList();
		if(records && records.length > 0) {
			for(var i in records) {
				var freight = records[i].freight;
				if(freight) {
					total += parseFloat(freight);
				}
				var insurance = records[i].insurance;
				if(insurance) {
					total += parseFloat(insurance);
				}
			}
		}
		
		// 费用列表中的金额
		records = dsWayBillFee.dataList();
		if(records && records.length > 0) {
			for(var i in records) {
				var amount = records[i].amount;
				if(amount) {
					total += parseFloat(amount);
				}
			}
		}
		
		// 填充合计金额
		dsWayBill.setFieldValue('totalAmount', total);
		// 填充寄付金额
		dsWayBill.setFieldValue('prepaidAmount', total);
		// 填充到付金额
		dsWayBill.setFieldValue('collectAmount', 0);
		// 填充回付金额
		dsWayBill.setFieldValue('backPaidAmount', 0);
	}
	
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
	// 货物按编码及名称搜索
	window.doGetGoodsFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'goodsCode';
		else return 'goodsName';
	};

	module.exports = DetailView;
});
