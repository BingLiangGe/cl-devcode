/**
 * Title: orderDetail
 * Author: Vincent.deng	
 * Date: 2015-08-21
 * */
define(function(require,exports,module){
	// 运单、运单明细及运单费用的数据集定义
//	var dsWayBill = null;
//	var dsWayBillDetail = null;
//	var dsWayBillFee = null;
	var dsOrder = null;
	
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DetailView = {},
		Synchronizer = require("common").synchronizer,
		BizCache = require("common").bizcache,
		BizUtils = require("bizutils");
	
	// 获取参数
	var orderbocode = 'd_odr_order';
	
	
	// 定义查询地址
	var loadUrl = "/cl-restapi/order/load.do";
	var submitUrl = "/cl-restapi/order/save.do";
	var saveCustomerUrl = "/cl-restapi/order/savecustomer.do";
	
	// 从会话中读取当前网点编码、内部网点编码、租户编码
	var _branchCode = sessionStorage.getItem('branchCode');
	var _innerCode = sessionStorage.getItem('innerCode');
	var _tenantId = sessionStorage.getItem('tenantId');
	var _settlementCenter = sessionStorage.getItem('settlementCenter');
	var _asChildBill = 0;
	
	var confirm = 0;
	
	// 对话框弹出的数据
	var dialogOpenTime = 0;
	
	// 保存按钮的点击次数
	var btnClickTime = 0;
	
	// 回单备注的下拉数据集
	var backBillRemarkFldCfg =[{ name: 'name', type: 'S', length: 30, displayWidth: 10}];
	var dsBackBillRemark = jslet.data.createDataset('dsBackBillRemark', backBillRemarkFldCfg, {keyField: 'name', codeField: 'name', nameField: 'name', autoRefreshHostDataset:true});
	var data = [{name: '无需回单'},{name: '传真清单'},{name: '随货清单'},{name: '签收运单'}];
	dsBackBillRemark.dataList(data);
	
	//手续费 
	var feeFldCfg =[{ name: 'feeid', type: 'N', length: 30, displayWidth: 10,label: '手续费id',visible:false},
	                { name: 'tenantid', type: 'N', length: 30, displayWidth: 10,label: '租户id',visible:false},
	                { name: 'branchcode', type: 'S', length: 30, displayWidth: 10,label: '财务中心',visible:false},
	                { name: 'feecode', type: 'S', length: 30, displayWidth: 10,label: '手续费编码',visible:false},
	                { name: 'rate', type: 'N', length: 30, displayWidth: 10,label: '费率'},
	                { name: 'feename', type: 'S', length: 30, displayWidth: 10,label: '手续费名称',visible:false}
	];
		
	var feeDs = jslet.data.createDataset('feeDs', feeFldCfg);
	
	//付款方式
	var settlementTypeDs = jslet.data.createEnumDataset('settlementTypeDs','1:到付, 2:寄付');
	
	// 普通
	var headerHtml = 'fields:[{field:"orderNo"}]';
	
	// 普通--two
	var headertwoHtml = 'fields:[{field:"customerOrderNo"},{field:"receiverDestination"},{field:"dispatchBranch"},{field:"createTime"}]';
	
	// 寄件客户
	var senderCustomHtml = 'fields:[{field:"senderCustomer"},{field:"senderTel"},{field:"senderAddress"}]';
	
	// 收件客户--第一行
	var receiverCustomHtml = 'fields:[{field:"receiverCustomer"},{field:"receiverTel"}]';
	
	// 收件客户--第二行
	var receiverCustomtwoHtml = 'fields:[{field:"receiverProvince"},{field:"receiverCity"},{field:"receiverDistrict"},{field:"receiverStreet"}]';
	
	// 收件客户--第二行
	var receiverCustomthreeHtml = 'fields:[{field:"receiverAddress"}]';
	
	//货物
	var goodHtml = 'fields:[{field:"goodsName"},{field:"goodsTypeId"},{field:"totalWeight"},{field:"totalQuantity"},{field:"transportTypeId"},{field:"orderDetailNo"},{field:"backBillNo"},{field:"backBillRemark"}]';
			
	// 费用
	var feeHtml = 'fields:[{field:"totalFreight"},{field:"freightCurrencyId"},{field:"paymentGoods"},{field:"paymentCurrencyId"},{field:"payMethod"},{field:"totalGoodsValue"},{field:"totalPremium"}]';
				
	// 备注
	var remarkHtml = 'fields:[{field:"comments"}]';
	
	// 配置各列展示的数量
	var columnCount = 4;
	var sendColumnCount = 1;
	var cusColumnCount = 2;
		
	// 对话框展示内容的html代码
	var content = '<div class="panel panel-default">';
	content += '<div class="panel-heading"><i class="fa"></i>';
	content += '<div id="permision-group" class="btn-group btn-group-sm fn-abs-right">';
	content += '<button class="button button-default" id="btnSaveOrder"><i class="fa fa-floppy-o"></i> 保存继续F9</button>';
	content += '<button class="button button-default" id="btnPrintOrder"><i class="fa fa-print"></i> 运单打印F3</button>';
	content += '<button class="button button-default" id="btnPrintOrderDetail"><i class="fa fa-print"></i> 子单打印F4</button>';
	//content += '<button class="button button-default" id="btnResetOrder"><i class="fa fa-undo"></i> 取消</button>';	
	
	content += '</div>';
	content += '</div>';
	content += '<div class="panel-body">';
	content += '<div class="form-horizontal" id="order">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"' + columnCount + '",onlySpecifiedFields: true,' + headerHtml + '\' style="margin-top:1px"></div>';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"' + columnCount + '",onlySpecifiedFields: true,' + headertwoHtml + '\' style="margin-top:1px"></div>';
	
	content += '<div class="form-group form-group-sm">';
	content += '<div class="col-xs-4">';
	content += '<div class="panel-horizontal panel-default body-yellow">';
	content += '<div class="panel-heading"><i class="fa fa-send"></i>寄件人</div>';
	content += '<div class="panel-body body-yellow">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"' + sendColumnCount + '",onlySpecifiedFields: true,' + senderCustomHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';

	content += '<div class="col-xs-8">';
	content += '<div class="panel-horizontal panel-default body-blue">';
	content += '<div class="panel-heading"><i class="fa  fa-suitcase"></i>收件人</div>';
	content += '<div class="panel-body body-blue">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"2", onlySpecifiedFields: true,' + receiverCustomHtml + '\'></div>';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"4", onlySpecifiedFields: true,' + receiverCustomtwoHtml + '\'></div>';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"4", onlySpecifiedFields: true,' + receiverCustomthreeHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
                 
	content += '<div class="panel panel-default">';
	content += '<div class="panel-heading"><i class="fa fa-glass"></i> 货物信息';
	content += '</div>';
	content += '<div class="panel-body form-group-sm">';	
	content += '<div class="clui-display-modify form-horizontal">';
	content += '<div class="form-group form-group-sm">';
	content += '<div class="col-xs-12">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"4",onlySpecifiedFields: true,' + goodHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	
	content += '<div class="panel panel-default">';
	content += '<div class="panel-heading"><i class="fa fa-glass"></i> 费用信息';
	content += '</div>';
	content += '<div class="panel-body form-group-sm">';	
	content += '<div class="clui-display-modify form-horizontal">';
	content += '<div class="form-group form-group-sm">';
	content += '<div class="col-xs-12">';
	content += '<div data-jslet=\'type:"DBTable",dataset:"' + orderbocode + '", readOnly:false\' style="height:130px!important"></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	
				
	content += '<div class="form-group form-group-sm">';
	content += '<div class="col-xs-6 col-billno-strict">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"1",onlySpecifiedFields: true,' + remarkHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	
	// 为按钮绑定事件
	var $content = $(content);
	var actions =  [		  	
		{selector: '#btnPrintOrder', evt:'click', func:function(){events.doPrintOrder();}, actionCode: ''},
		{selector: '#btnPrintOrderDetail', evt:'click', func:function(){events.doPrintOrderDetail();}, actionCode: ''},	
		{selector: '#btnSaveOrder', evt:'click', func:function(){events.doSaveOrder();}, actionCode: ''},
	];
    
	/**
	 * 事件组
	 */
	var events = {		
					
//			doPrintOrder:function(){
//			var datas = dsOrder.dataList();
//			if(!datas || datas.length == 0) {
//				Clui.alert('请先录入订单信息！', null, 'warning');
//				return false;
//			}
//			
//			// 拷贝数据
//        	var records = [];
//			Utils.clone(records, datas);
//			
//			// 添加统计值
//			var totalCalFeeMode = ''; // 计费方式（合）
//			var totalChildBillNo = ''; // 子单号（合）
//			var totalGoodsName = ''; // 货物名称（合）
//			var totalGoodsType = ''; // 货物类型（合）
//			var totalPackageType = ''; // 包装类型（合）
//			
//			// 添加汇总信息
//			var totalQuantity = 0;// 运单明细表的货物件数总和
//			var totalWeight = 0;// 运单明细表的货物重量总和
//			var totalVolume = 0;// 运单明细表的货物体积总和
//			var totalGoodsValue = 0;// 运单明细表的货物价值总和
//			var totalFreight = 0;// 运单明细表的运费总和
//			var otherFee = 0;// 运单其他费用明细总和
//			var totalInsurance = 0;// 运单明细表中保费总和
//			
//			// 将运单中的编号与名称进行转换
//			dsWayBill.iterate(function(){
//				// 寄件网点
//				records[0].senderBranch = this.getFieldText('senderBranch');
//				// 目的地
//				records[0].receiverDestination = this.getFieldText('receiverDestination');
//				// 目的网点
//				records[0].receiverBranch = this.getFieldText('receiverBranch');
//				// 寄件省份与城市
//				records[0].senderProvince = this.getFieldText('senderProvince');
//				records[0].senderCity = this.getFieldText('senderCity');
//				// 收件省份与城市
//				records[0].receiverProvince = this.getFieldText('receiverProvince');
//				records[0].receiverCity = this.getFieldText('receiverCity');
//				// 支付方式
//				records[0].prepaidPayMethod = this.getFieldText('prepaidPayMethod');
//				// 运输类型
//				records[0].transportTypeId = this.getFieldText('transportTypeId');
//				// 送货方式
//				records[0].shippingMethodId = this.getFieldText('shippingMethodId');
//				// 收货方式
//				records[0].pickupMethodId = this.getFieldText('pickupMethodId');
//				// 取件人
//				records[0].pickupUserId = this.getFieldText('pickupUserId');
//			});
//			
//			// 取得货物的信息
//			dsWayBillDetail.iterate(function(){
//				var fldValue = this.getFieldText('calFeeMode');
//				if(fldValue) {totalCalFeeMode += fldValue + ",";}
//				
//				fldValue = this.getFieldValue('childBill');
//				if(fldValue) {totalChildBillNo += fldValue + ",";}
//				
//				fldValue = this.getFieldValue('goodsName');
//				if(fldValue) {totalGoodsName += fldValue + ",";}
//				
//				fldValue = this.getFieldText('goodsTypeId');
//				if(fldValue) {totalGoodsType += fldValue + ",";}
//				
//				fldValue = this.getFieldText('packageTypeId');
//				if(fldValue) {totalPackageType += fldValue + ",";} 
//				
//				fldValue = this.getFieldValue('quantity');
//				if(fldValue) {totalQuantity = Utils.accAdd(totalQuantity, fldValue);}
//				
//				fldValue = this.getFieldValue('weight');
//				if(fldValue) {totalWeight = Utils.accAdd(totalWeight, fldValue);}
//				
//				fldValue = this.getFieldValue('volume');
//				if(fldValue) {totalVolume = Utils.accAdd(totalVolume, fldValue);}
//				
//				fldValue = this.getFieldValue('goodsValue');
//				if(fldValue) {totalGoodsValue = Utils.accAdd(totalGoodsValue, fldValue);}
//				
//				fldValue = this.getFieldValue('freight');
//				if(fldValue) {totalFreight = Utils.accAdd(totalFreight, fldValue);}
//				
//				fldValue = this.getFieldValue('insurance');
//				if(fldValue) {totalInsurance = Utils.accAdd(totalInsurance, fldValue);}
//			});
//			
//			// 取得货物的信息
//			dsWayBillFee.iterate(function(){
//				var fldValue = this.getFieldValue('amount');
//				if(fldValue) {otherFee = Utils.accAdd(otherFee, fldValue);}
//			});
//			
//			// 移除最后一个逗号
//			if(totalCalFeeMode) {totalCalFeeMode = totalCalFeeMode.substring(0, totalCalFeeMode.length - 1);}
//			if(totalChildBillNo) {totalChildBillNo = totalChildBillNo.substring(0, totalChildBillNo.length - 1);}
//			if(totalGoodsName) {totalGoodsName = totalGoodsName.substring(0, totalGoodsName.length - 1);}
//			if(totalGoodsType) {totalGoodsType = totalGoodsType.substring(0, totalGoodsType.length - 1);}
//			if(totalPackageType) {totalPackageType = totalPackageType.substring(0, totalPackageType.length - 1);}
//			
//			// 赋值
//			records[0].totalCalFeeMode = totalCalFeeMode;
//			records[0].totalChildBillNo = totalChildBillNo;
//			records[0].totalGoodsName = totalGoodsName;
//			records[0].totalGoodsType = totalGoodsType;
//			records[0].totalPackageType = totalPackageType;
//			
//			// 赋值
//			records[0].totalQuantity = totalQuantity;
//			records[0].totalWeight = totalWeight;
//			records[0].totalVolume = totalVolume;
//			records[0].totalGoodsValue = totalGoodsValue;
//			records[0].totalFreight = totalFreight;
//			records[0].otherFee = otherFee;
//			records[0].totalInsurance = totalInsurance;
//			
//			Utils.printVoucher(records, 1);
//		},
		
//		doPrintWayBillDetail:function(){
//			var datas = dsWayBill.dataList();
//			if(!datas || datas.length == 0 || !datas[0].waybillGoods || datas[0].waybillGoods.length == 0) {
//				Clui.alert('请先录入货物明细信息！', null, 'warning');
//				return false;
//			}
//			
//			// 拷贝数据
//        	var records = [];
//			Utils.clone(records, datas[0].waybillGoods);
//			var i = 0;
//			
//			// 取得货物的信息
//			dsWayBillDetail.iterate(function(){
//				records[i].goodsTypeId = this.getFieldText('goodsTypeId');
//				records[i].packageTypeId = this.getFieldText('packageTypeId');
//				records[i].calFeeMode = this.getFieldText('calFeeMode');
//				records[i].childBillNo = this.getFieldValue('childBill');
//				i++;
//			});
//			
//			// 拆分子单号
//			var arrays = [];
//			i = 0;
//			for(var j in records) {
//				if(records[j].childBillNo) {
//					if(records[j].childBillNo.indexOf(',') > -1) {
//						var temp = records[j].childBillNo.split(',');
//						for(var k in temp) {
//							arrays[i] = {};
//							Utils.clone(arrays[i], records[j]);
//							arrays[i].childBillNo = temp[k];
//							i++;
//						}
//					} else if(records[j].childBillNo.indexOf('-') > -1) {
//						var temp = records[j].childBillNo.split('-');
//						var start = parseInt(temp[0]),end = parseInt(temp[1]);
//						for(var k = start; k <= end; k++){
//							arrays[i] = {};
//							Utils.clone(arrays[i], records[j]);
//							arrays[i].childBillNo = k;
//							i++;
//						}
//					} else {
//						arrays[i] = {};
//						Utils.clone(arrays[i], records[j]);
//						i++;
//					}
//				}
//			}
//			
//			if(arrays.length == 0) {
//				Clui.alert('请输入货物子单号！', null, 'warning');
//				return false;
//			}
//			
//			// 调用接口打印数据
//			Utils.printVoucher(arrays, 4);
//		},
//		
		//保存订单信息				
		doSaveOrder:function() {
			
			 dsOrder.submit().done(function(data){
				 var saveOk = data.extraInfo.success;
				 if(saveOk=="操作成功"){
					 Clui.alert("保存成功！");	
					 dialog.close();
				 }else{
					 Clui.alert('保存失败！');
				 }				
			 });
		}
	}

	/**
	 * [F1:112],[F2:113],[F3:114],[F4:115],[F5:116],[F6:117]
	 * [F7:118],[F8:119],[F9:120],[F10:121],[F11:122],[F12:123]
	 */
//    var keyMap = {
//		'114': function(){
//    		events.doPrintWayBill();
//    	},
//    	
//    	'115': function(){
//    		events.doPrintWayBillDetail();
//    	},
//    	
//    	'118': function(){
//    		events.doSaveSenderCustomer();
//    	},
//    	
//    	'119': function(){
//    		events.doSaveReceiverCustomer();
//    	},
//    	
//    	'120': function(){
//    		events.doSaveWayBill();
//    	}
//    };
    // 启用键盘按键事件
//    Utils.fireKeyEvent(keyMap);
    
    var dialog;
	DetailView.showPage = function(orderNo, action ,cancelCallback, reference){
		// 打开对话框
		// 弹出框
		dialog = dialog==undefined ? Clui.createDialog({
			title: '订单信息',
			bodyContent : $content,
			width: '90%',
	        height: '480',
	        buttons:[]
		}) : dialog;
		
		dialog.__attrVals.cancel = function(){
			
			var flag = btnClickTime > 0 ? true : false;
        	
        	cancelCallback && cancelCallback(flag,reference);
        	
        	// 关闭窗口之后保存次数置为0
        	btnClickTime = 0;
		}
		
		dialog.show();
		
		// 还原标识位
		sendsms = 0;
		
		if(action == 1) {
			// 明细
			$content.find('div.fn-abs-right').hide();
		} else {
			// 编辑
			$content.find('div.fn-abs-right').show();
		}
		
		// 第一次调用需要加载数据集
		if(dialogOpenTime == 0) {
			// 加载同步器
		    var synchronizer = new Synchronizer(1);
		    synchronizer.done(function(){
		    	synchronizerDone(orderNo, action);
		    });
		    
			// 动态创建数据集
			var dsfactory = require('datasetfactory');
			dsfactory.createDataset(orderbocode);
			dsfactory.onAllDatasetCreated = function() {
				synchronizer.endTask();
			};		
		} else {
			// 直接请求运单数据
			doQueryData(orderNo, action);
		}
		dialogOpenTime++ ;
	};
	
	// 同步器完成之后执行的方法
	function synchronizerDone(orderNo, action){
		// 取得运单数据集
        dsOrder = jslet.data.getDataset(orderbocode);
        dsOrder.submitUrl(submitUrl);
                
        // 查询数据
		doQueryData(orderNo, action);
		               	
	    // 加载主单是否作为子单的配置
//	    BizCache.queryData("pub_tenantsetting").done(function(data){
//    		if(data && data.length > 0) {
//        		_asChildBill = data[0].asChildBill;
//        	}
//        });
    	
		// 展示画面
	    jslet.ui.install($content[0], function(){
	    	top.globalModule.pageDone();
	    	Utils.createAction('od_order', actions);
	    });
	}
	
	// 根据运单号查询数据
	function doQueryData(orderNo, action) {
		// 参数键值对
		var params = {
				orderbocode: orderbocode,			
				orderNo : orderNo
		};
		
		// 发起查询
	    $.post(loadUrl, params).done(function(data, textStatus, jqXHR) {
	    	if(!data.main || data.main.length == 0) {
	    		dsOrder.dataList(null);
	    		Clui.alert("数据不存在！", null, 'warning');
				return false;
	    	}
	    	
	    	// 运单数据
	    	dsOrder.dataList(data.main);
            
            if(action == 1) {
            	// 让运单不可编辑
            	dsOrder.readOnly(true);             
    		} else {
    			// 让运单编号不可编辑
    			dsOrder.readOnly(false);
         
                
                // 添加事件规则
                var rule1 = {
                	condition: '1',
                    rules:[{field: 'orderNo', meta: {disabled: true}}]
                };
                dsOrder.contextRules([rule1]);
                dsOrder.enableContextRule();
    		}
	    });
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
