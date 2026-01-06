/**
 * Title: add waybill
 * Author: Terry.Zhong
 * Date: 2015-01-30
 * */
define(function(require){
	// 运单、运单明细及运单费用的数据集定义
	var dsWayBill = null,
	    dsWayBillDetail = null,
	    dsWayBillFee = null;
	
	// 引入所需要的第三方包
	var $ = require("$"),
	    jslet = require("jslet-ui"),
	    Utils = require("utils"),
	    Clui = require("clui"),
	    Synchronizer = require("synchronizer"),	    
	    Handlebars = require('handlebars'),
	    Cache = require("bizcache");
	
	// 获取参数
	var waybillbocode = Utils.request("waybill");
	var detailbocode = Utils.request("waybillgoods");
	var waybillfee = Utils.request("waybillfee");
	var feebocode = Utils.request("fee");
	
	// 0 不生成提货密码 1生成提货密码
	var sendsms = 0;
	// 0不保存寄件客户 1保存寄件客户
	var savesender = 0;
	// 0不保存收件客户 1保存收件客户
	var savereceiver = 0;
	
	// 回单备注的下拉数据集
	var backBillRemarkFldCfg =[{ name: 'name', type: 'S', length: 30, displayWidth: 10}];
	var dsBackBillRemark = jslet.data.createDataset('dsBackBillRemark', backBillRemarkFldCfg, {keyField: 'name', codeField: 'name', nameField: 'name', autoRefreshHostDataset:true});
	var data = [{name: '无需回单'},{name: '传真清单'},{name: '随货清单'},{name: '签收运单'}];
	dsBackBillRemark.dataList(data);
	
	// 面单属性设置数据集
	var waybillSetFldCfg =[
	                       { name: 'configId', type: 'N', length: 30, displayWidth: 10,label: '项目设置id',visible:false},	                       
	                       { name: 'fieldName', type: 'S', length: 30, displayWidth: 10,label: '项目名称'},
	                       { name: 'trackable', type: 'B', length: 30, displayWidth: 10,label: '可跟踪属性',trueValue:1,falseValue:0},
	                       { name: 'navigational', type: 'B', length: 30, displayWidth: 10,label: '可导航属性',trueValue:1,falseValue:0}
	];
		
	var doSet = jslet.data.createDataset('doSet', waybillSetFldCfg);
	doSet.queryUrl("/cl-restapi/waybill/queryset.do");
	doSet.query();
	
	// 定义查询地址
	var submitUrl = "/cl-restapi/waybill/save.do";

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
	
	var data = {
		waybillbocode: waybillbocode,
		detailbocode: detailbocode,
		waybillfee: waybillfee,
		columnCount: 4,
		cusColumnCount: 2,
		headerHtml: headerHtml,
		senderCustomHtml: senderCustomHtml,
		receiverCustomHtml: receiverCustomHtml,
		feeHtml: feeHtml,
		transHtml: transHtml,
		conditionHtml: conditionHtml,
		phoneHtml: phoneHtml,
		remarkHtml: remarkHtml
    }
    var source = $('#tplWaybill').html();
    var template = Handlebars.compile(source);
    
	// 展示运单界面
    $('#waybill').append(template(data));
	
    var inputSet;
	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '',
		contentId : 'setwaybill',
		width : "40%",
		height : 330,
		buttons:[]
	});
	/**
	 * 事件组
	 */
	var events = {
		doInsertWayBillDetail:function(){
			dsWayBillDetail.appendRecord();
			dsWayBillDetail.focusEditControl('goodsName');
		},
		
		doDeleteWayBillDetail:function(){
			dsWayBillDetail.deleteRecord();
		},
	
		doSet:function(){
				doSet.queryUrl("/cl-restapi/waybill/queryset.do");
				doSet.query().done(function(data){
					dialog.show();	
				});
		},
		
		SaveSet:function(){
			doSet.submitUrl("/cl-restapi/waybill/saveset.do");
			doSet.submit().done(function(){
				dialog.close();
				Clui.show("设置成功");				
			});
		},
		
		CancelSet:function(){
			dialog.close();
		},
		
		doGenerateDeliveryPwd:function(){
			// 取得手机号码 
			var telephone = dsWayBill.getFieldValue('smsMobileNo');
			if(Utils.isMobile(telephone)) {
				sendsms = 1;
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
			Clui.alert('收件客户保存成功。');
		},
		
		doSaveWayBill:function() {
			// 验证表单
			if(!checkForm()) {
				return ;
			}
			var inputValues = {};
			var inputSet = {};
		
			inputSet = doSet.dataList();
			var fieldName;
			for( var i=0; i<inputSet.length;i++){
				if(inputSet[i]["trackable"]){
					fieldCode = inputSet[i]["fieldCode"];
					var fldValue = dsWayBill.getFieldValue(fieldCode);
					inputValues[fieldCode] = fldValue;
				}
				
			};
			var params = {
				'sendsms': sendsms,
				'savesender': savesender,
				'savereceiver': savereceiver
			};
			dsWayBill.submit(params).done(function(data){
				// 清除界面数据以防重复提交
				dsWayBill.insertRecord();
				dsWayBillDetail.dataList(null);
				dsWayBillFee.dataList(null);
				
				// 填充运单费用列表的数据
		        loadPubFeeData();
		        for(var fieldName in inputValues){		        	
		        	fldValue = inputValues[fieldName];
		        	dsWayBill.setFieldValue(fieldName, fldValue);
		        }
		        // 还原各标识位
				sendsms = 0;
				savesender = 0;
				savereceiver = 0;
			});
		},
		
		doResetWayBill:function() {
			dsWayBill.cancel();
			
			// 清空货物明细列表
			dsWayBillDetail.dataList(null);
			dsWayBillFee.dataList(null);
			
			// 填充运单费用列表的数据
	        loadPubFeeData();
	        
	        // 还原各标识位
			sendsms = 0;
			savesender = 0;
			savereceiver = 0;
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
	Utils.fireKeyEvent(keyMap);
	
	/**
	 * 动态为按钮绑定事件
	 */
	var eventMap = {
		"#btnInsertWayBillDetail click": events.doInsertWayBillDetail,
		"#btnDeleteWayBillDetail click": events.doDeleteWayBillDetail,
		"#btnGenerateDeliveryPwd click": events.doGenerateDeliveryPwd,
		"#btnPrintWayBill click": events.doPrintWayBill,
		"#btnPrintWayBillDetail click": events.doPrintWayBillDetail,
		"#btnSaveSenderCustomer click": events.doSaveSenderCustomer,
		"#btnSaveReceiverCustomer click": events.doSaveReceiverCustomer,
		"#btnSaveWayBill click": events.doSaveWayBill,
		"#btnResetWayBill click": events.doResetWayBill,
		"#btnSet click": events.doSet,
		"#btnSaveSet click":events.SaveSet,
		"#btnCancelSet click":events.CancelSet
		
	};
	Utils.fireEvent(eventMap);
    
    // 加载同步器
    var synchronizer = new Synchronizer(2);
    synchronizer.done(function(){
    	// 取得运单数据集
        dsWayBill = jslet.data.getDataset(waybillbocode);
        dsWayBill.submitUrl(submitUrl);
        
        // 取得货物明细数据集
        dsWayBillDetail = jslet.data.getDataset(detailbocode);
        
		// 取得运单费用数据集
        dsWayBillFee = jslet.data.getDataset(waybillfee);
        
        jslet.ui.install(null, parent.globalModule.pageDone);

        // 新增一条记录
        dsWayBill.insertRecord();
        
        // 填充运单费用列表的数据
        loadPubFeeData();
        
        // 绑定费用的自动计算
        bindingFee();
        
        //寄件网点数据集
    	Cache.queryData('pub_branch').done(function(data){
    		if(data){
    			// 设置当前默认的寄件网点
    			var branchCode = sessionStorage.getItem('branchCode');
    			dsWayBill.setFieldValue('senderBranch', branchCode);
    			
    			// 过滤当前的网点
    			var innerCode = sessionStorage.getItem('innerCode');
    			var pub_senderbranch = jslet.data.getDataset("pub_senderbranch");
    			pub_senderbranch.dataList(data);
    			pub_senderbranch.fixedFilter('like([innerCode], "' + innerCode + '%")');
    			pub_senderbranch.filtered(true);
    			
    		}
    	});
    });
	
	// 动态创建数据集
	var dsfactory = require('datasetfactory');
	dsfactory.createDataset(waybillbocode);
	dsfactory.onAllDatasetCreated = function(){
		synchronizer.endTask();
	};
	dsfactory.onDatasetLoaded = function(boCode) {
		if(boCode == feebocode) {
	        synchronizer.endTask();
		}
	};
	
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
	
	// 填充运单费用列表的数据
	function loadPubFeeData() {
		// 取得配置费用的数据集
        var dsPubFee = jslet.data.getDataset(feebocode);
        var fees = dsPubFee.dataList();
        if(fees && fees.length > 0){
        	// 拷贝数据
        	var records = [];
			Utils.clone(records, fees);
			
	        // 费用数据
	        var data = [];
        	for(var index in records) {
        		// 1-订单 2-接货 3-运单 4-短驳 5-干线 6-中转 7-送货 8-自提
        		if(records[index].stage == 3) {
        			data.push(records[index]);
        		}
        	}
        	dsWayBillFee.dataList(data);
        }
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
   	   var totalAmount = 0;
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
	window.doGetStaffFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'staffCode';
		else return 'staffName';
	};
	// 货物按编码及名称搜索
	window.doGetGoodsFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'goodsCode';
		else return 'goodsName';
	};
});