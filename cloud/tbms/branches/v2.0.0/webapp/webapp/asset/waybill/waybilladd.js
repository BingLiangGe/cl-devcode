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
	    Utils = require("common").utils,
	    Clui = require("clui"),
	    Synchronizer = require("common").synchronizer,	    
	    Handlebars = require('handlebars'),
	    BizCache = require("common").bizcache,
	    BizUtils = require("bizutils");
	
	// 获取参数
	var waybillbocode = Utils.request("waybill");
	var detailbocode = Utils.request("waybillgoods");
	var waybillfee = Utils.request("waybillfee");
	var feebocode = Utils.request("fee");
	
	// 数据集
	var DataSet = require("./waybilladd-ds");
	
	// 从会话中读取当前网点编码、内部网点编码、租户编码
	var _branchCode = sessionStorage.getItem('branchCode');
	var _innerCode = sessionStorage.getItem('innerCode');
	var _tenantId = sessionStorage.getItem('tenantId');
	var _settlementCenter = sessionStorage.getItem('settlementCenter');
	var _asChildBill = 0;
	
	// 0 不生成提货密码 1生成提货密码
	var sendsms = 0;
	// 0需要警戒校验， !0 不需要警戒校验
	var warnstatus = 0;
	// 0未确认 1已确认
	var confirm = 0;
	
	//设置导航循环数组
	var navigation = [];
	
	// 面单属性设置数据集		
	var doSet = DataSet.doSet;
	doSet.queryUrl("/cl-restapi/waybill/queryset.do");
	doSet.query();
	
	// 定义查询地址
	var submitUrl = "/cl-restapi/waybill/save.do";
	var saveCustomerUrl = "/cl-restapi/waybill/savecustomer.do";
	
	var data = {
		waybillbocode: waybillbocode,
		detailbocode: detailbocode,
		waybillfee: waybillfee,
		columnCount: 4,
		cusColumnCount: 2,
		headerHtml: DataSet.headerHtml,
		senderCustomHtml: DataSet.senderCustomHtml,
		receiverCustomHtml: DataSet.receiverCustomHtml,
		feeHtml: DataSet.feeHtml,
		transHtml: DataSet.transHtml,
		conditionHtml: DataSet.conditionHtml,
		phoneHtml: DataSet.phoneHtml,
		remarkHtml: DataSet.remarkHtml
    };
    var source = $('#tplWaybill').html();
    var template = Handlebars.compile(source);
    
	// 展示运单界面
    $('#waybill').append(template(data));
	
    var inputSet;
	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '',
		contentId : 'setwaybill',
		width : "50%",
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
				doSet.queryUrl("/cl-restapi/waybill/queryset.do");
				doSet.query().done(function(data){			
					//设置导航
					var navigational = {};					
					var setnavigational = 0;
					navigational = data.main;				
					for( var i=0; i<navigational.length;i++){			
						//设置导航
						if(navigational[i]["navigational"]){
							   setnavigational++;
								var navigationalfieldCode = navigational[i].fieldCode;						
								if(navigationalfieldCode=="goodsName" || navigationalfieldCode=="childBill" || navigationalfieldCode=="packageTypeId" || navigationalfieldCode=="goodsTypeId"
									|| navigationalfieldCode=="quantity" || navigationalfieldCode=="weight" || navigationalfieldCode=="length" || navigationalfieldCode=="width"
										|| navigationalfieldCode=="height" || navigationalfieldCode=="volume" || navigationalfieldCode=="calFeeMode" || navigationalfieldCode=="goodsValue"
											|| navigationalfieldCode=="freight"){
									
									dsWayBillDetail.getField(navigationalfieldCode).tabIndex(i+1);	
									navigation.push(navigationalfieldCode);
								}else{						
								dsWayBill.getField(navigationalfieldCode).tabIndex(i+1);
								navigation.push(navigationalfieldCode);
							}																								
						}								
					}
					if(setnavigational > 0){
					for( var i=0; i<navigational.length;i++){			
						//设置导航					
		                if(navigational[i]["navigational"]==0 || navigational[i]["navigational"] =="" || navigational[i]["navigational"]==null){
							var navigationalfieldCodes = navigational[i].fieldCode;						
							if(navigationalfieldCodes=="goodsName" || navigationalfieldCodes=="childBill" || navigationalfieldCodes=="packageTypeId" || navigationalfieldCodes=="goodsTypeId"
								|| navigationalfieldCodes=="quantity" || navigationalfieldCodes=="weight" || navigationalfieldCodes=="length" || navigationalfieldCodes=="width"
									|| navigationalfieldCodes=="height" || navigationalfieldCodes=="volume" || navigationalfieldCodes=="calFeeMode" || navigationalfieldCodes=="goodsValue"
										|| navigationalfieldCodes=="freight"){
								
								dsWayBillDetail.getField(navigationalfieldCodes).tabIndex(-1);						
							}else{						
							dsWayBill.getField(navigationalfieldCodes).tabIndex(-1);
						}
						}					
					}	
					}
											
					//如果没有设置导航，则按照顺序执行
					if(setnavigational==0){
						for( var i=0; i<navigational.length;i++){			
							//设置导航										   
						    var navigationalfieldCode = navigational[i].fieldCode;						
							if(navigationalfieldCode=="goodsName" || navigationalfieldCode=="childBill" || navigationalfieldCode=="packageTypeId" || navigationalfieldCode=="goodsTypeId"
										|| navigationalfieldCode=="quantity" || navigationalfieldCode=="weight" || navigationalfieldCode=="length" || navigationalfieldCode=="width"
											|| navigationalfieldCode=="height" || navigationalfieldCode=="volume" || navigationalfieldCode=="calFeeMode" || navigationalfieldCode=="goodsValue"
												|| navigationalfieldCode=="freight"){
										
										dsWayBillDetail.getField(navigationalfieldCode).tabIndex(i+1);	
										navigation.push(navigationalfieldCode);
									}else{						
									dsWayBill.getField(navigationalfieldCode).tabIndex(i+1);
									navigation.push(navigationalfieldCode);
								}																																				
						}
					}
					dsWayBill.focusEditControl("waybillNo");
				});						
			});
			
		},
		
		CancelSet:function(){
			dialog.close();	
			dsWayBill.focusEditControl("waybillNo");
		},
		
		doGenerateDeliveryPwd:function(){
			// 取得手机号码 
			var telephone = dsWayBill.getFieldValue('smsMobileNo');
			if(Utils.isMobile(telephone)) {
				sendsms = 1;
				Clui.alert('客户提货密码暂存成功。');
			} else {
				Clui.alert('请输入合法手机号码。', null, 'warning');
			}
		},
		
		doPrintWayBill:function(){
			var datas = dsWayBill.dataList();
			if(!datas || datas.length == 0) {
				Clui.alert('请先录入运单信息！', null, 'warning');
				return false;
			}
			
			// 拷贝数据
        	var records = [];
			Utils.clone(records, datas);
			
			// 添加统计值
			var totalCalFeeMode = ''; // 计费方式（合）
			var totalChildBillNo = ''; // 子单号（合）
			var totalGoodsName = ''; // 货物名称（合）
			var totalGoodsType = ''; // 货物类型（合）
			var totalPackageType = ''; // 包装类型（合）
			
			// 添加汇总信息
			var totalQuantity = 0;// 运单明细表的货物件数总和
			var totalWeight = 0;// 运单明细表的货物重量总和
			var totalVolume = 0;// 运单明细表的货物体积总和
			var totalGoodsValue = 0;// 运单明细表的货物价值总和
			var totalFreight = 0;// 运单明细表的运费总和
			var otherFee = 0;// 运单其他费用明细总和
			var totalInsurance = 0;// 运单明细表中保费总和
			
			// 将运单中的编号与名称进行转换
			dsWayBill.iterate(function(){
				// 寄件网点
				records[0].senderBranch = this.getFieldText('senderBranch');
				// 目的地
				records[0].receiverDestination = this.getFieldText('receiverDestination');
				// 目的网点
				records[0].receiverBranch = this.getFieldText('receiverBranch');
				// 寄件省份与城市
				records[0].senderProvince = this.getFieldText('senderProvince');
				records[0].senderCity = this.getFieldText('senderCity');
				// 收件省份与城市
				records[0].receiverProvince = this.getFieldText('receiverProvince');
				records[0].receiverCity = this.getFieldText('receiverCity');
				// 支付方式
				records[0].prepaidPayMethod = this.getFieldText('prepaidPayMethod');
				// 运输类型
				records[0].transportTypeId = this.getFieldText('transportTypeId');
				// 送货方式
				records[0].shippingMethodId = this.getFieldText('shippingMethodId');
				// 收货方式
				records[0].pickupMethodId = this.getFieldText('pickupMethodId');
				// 取件人
				records[0].pickupUserId = this.getFieldText('pickupUserId');
			});
			
			// 取得货物的信息
			dsWayBillDetail.iterate(function(){
				var fldValue = this.getFieldText('calFeeMode');
				if(fldValue) {totalCalFeeMode += fldValue + ",";}
				
				fldValue = this.getFieldValue('childBill');
				if(fldValue) {totalChildBillNo += fldValue + ",";}
				
				fldValue = this.getFieldValue('goodsName');
				if(fldValue) {totalGoodsName += fldValue + ",";}
				
				fldValue = this.getFieldText('goodsTypeId');
				if(fldValue) {totalGoodsType += fldValue + ",";}
				
				fldValue = this.getFieldText('packageTypeId');
				if(fldValue) {totalPackageType += fldValue + ",";} 
				
				fldValue = this.getFieldValue('quantity');
				if(fldValue) {totalQuantity = Utils.accAdd(totalQuantity, fldValue);}
				
				fldValue = this.getFieldValue('weight');
				if(fldValue) {totalWeight = Utils.accAdd(totalWeight, fldValue);}
				
				fldValue = this.getFieldValue('volume');
				if(fldValue) {totalVolume = Utils.accAdd(totalVolume, fldValue);}
				
				fldValue = this.getFieldValue('goodsValue');
				if(fldValue) {totalGoodsValue = Utils.accAdd(totalGoodsValue, fldValue);}
				
				fldValue = this.getFieldValue('freight');
				if(fldValue) {totalFreight = Utils.accAdd(totalFreight, fldValue);}
				
				fldValue = this.getFieldValue('insurance');
				if(fldValue) {totalInsurance = Utils.accAdd(totalInsurance, fldValue);}
			});
			
			// 取得货物的信息
			dsWayBillFee.iterate(function(){
				var fldValue = this.getFieldValue('amount');
				if(fldValue) {otherFee = Utils.accAdd(otherFee, fldValue);}
			});
			
			// 移除最后一个逗号
			if(totalCalFeeMode) {totalCalFeeMode = totalCalFeeMode.substring(0, totalCalFeeMode.length - 1);}
			if(totalChildBillNo) {totalChildBillNo = totalChildBillNo.substring(0, totalChildBillNo.length - 1);}
			if(totalGoodsName) {totalGoodsName = totalGoodsName.substring(0, totalGoodsName.length - 1);}
			if(totalGoodsType) {totalGoodsType = totalGoodsType.substring(0, totalGoodsType.length - 1);}
			if(totalPackageType) {totalPackageType = totalPackageType.substring(0, totalPackageType.length - 1);}
			
			// 赋值
			records[0].totalCalFeeMode = totalCalFeeMode;
			records[0].totalChildBillNo = totalChildBillNo;
			records[0].totalGoodsName = totalGoodsName;
			records[0].totalGoodsType = totalGoodsType;
			records[0].totalPackageType = totalPackageType;
			
			// 赋值
			records[0].totalQuantity = totalQuantity;
			records[0].totalWeight = totalWeight;
			records[0].totalVolume = totalVolume;
			records[0].totalGoodsValue = totalGoodsValue;
			records[0].totalFreight = totalFreight;
			records[0].otherFee = otherFee;
			records[0].totalInsurance = totalInsurance;
			
			Utils.printVoucher(records, 1);
		},
		
		doPrintWayBillDetail:function(){
			var datas = dsWayBill.dataList();
			if(!datas || datas.length == 0 || !datas[0].waybillGoods || datas[0].waybillGoods.length == 0) {
				Clui.alert('请先录入货物明细信息！', null, 'warning');
				return false;
			}
			
			// 拷贝数据
        	var records = [];
			Utils.clone(records, datas[0].waybillGoods);
			var i = 0;
			
			// 取得货物的信息
			dsWayBillDetail.iterate(function(){
				records[i].goodsTypeId = this.getFieldText('goodsTypeId');
				records[i].packageTypeId = this.getFieldText('packageTypeId');
				records[i].calFeeMode = this.getFieldText('calFeeMode');
				i++;
			});
			
			Utils.printVoucher(records[0].waybillGoods, 2);
		},
		
		doSaveSenderCustomer:function() {
			// 检验寄件客户必填项信息
			var senderCustomer = dsWayBill.getFieldValue('senderCustomer');
			if(!senderCustomer) {
				Clui.alert('请输入寄件客户的名称！', null, 'warning');
				return false;
			}
			
			var senderTel = dsWayBill.getFieldValue('senderTel');
			if(!senderTel) {
				Clui.alert('请输入寄件联系电话！', null, 'warning');
				return false;
			}

			var params = {
				'confirm': confirm,
				'customerName': dsWayBill.getFieldValue('senderCustomer'),
				'contactor': dsWayBill.getFieldValue('sender'),
				'contactTel': dsWayBill.getFieldValue('senderTel'),
				'receiptProvince': dsWayBill.getFieldValue('senderProvince'),
				'receiptCity': dsWayBill.getFieldValue('senderCity'),
				'receiptPlace': dsWayBill.getFieldValue('pickupAddress')
			};
			
			// 保存客户信息
		    $.post(saveCustomerUrl, params).done(function(data, textStatus, jqXHR) {
		    	// 确认标识位还原
				confirm = 0;
		    	if(data.errorCode == "t1017") {
					Clui.confirm(data.errorMessage ,function(){
						//确定操作
						confirm = 1;
						events.doSaveSenderCustomer();
					});
				}else {
					Clui.alert(data.errorMessage);
				}
		    });
		},
		
		doSaveReceiverCustomer:function() {
			// 检验收件客户必填项信息
			var receiverCustomer = dsWayBill.getFieldValue('receiverCustomer');
			if(!receiverCustomer) {
				Clui.alert('请输入收件客户的名称！', null, 'warning');
				return false;
			}
			
			var receiverTel = dsWayBill.getFieldValue('receiverTel');
			if(!receiverTel) {
				Clui.alert('请输入收件联系电话！', null, 'warning');
				return false;
			}
			
			var params = {
				'confirm': confirm,
				'customerName': dsWayBill.getFieldValue('receiverCustomer'),
				'contactor': dsWayBill.getFieldValue('receiver'),
				'contactTel': dsWayBill.getFieldValue('receiverTel'),
				'receiptProvince': dsWayBill.getFieldValue('receiverProvince'),
				'receiptCity': dsWayBill.getFieldValue('receiverCity'),
				'receiptPlace': dsWayBill.getFieldValue('receiverAddress')
			};
			
			// 保存客户信息
		    $.post(saveCustomerUrl, params).done(function(data, textStatus, jqXHR) {
		    	// 确认标识位还原
				confirm = 0;
		    	if(data.errorCode == "t1017") {
					Clui.confirm(data.errorMessage ,function(){
						//确定操作
						confirm = 1;
						events.doSaveReceiverCustomer();
					});
				}else {
					Clui.alert(data.errorMessage);
				}
		    });
		},
		
		doSaveWayBill:function() {
			
			checkForm().done(function(){
				var goodsinputValues = {};
				var inputValues = {};
				var inputSet = {};
			
				inputSet = doSet.dataList();
				var fieldName;
				for( var i=0; i<inputSet.length;i++){
					//设置跟踪
					if(inputSet[i]["trackable"]){
						fieldCode = inputSet[i]["fieldCode"];
						
						if(fieldCode=="goodsName" || fieldCode=="childBill" || fieldCode=="packageTypeId" 
							|| fieldCode=="goodsTypeId" || fieldCode=="quantity" || fieldCode=="weight" 
							|| fieldCode=="length" || fieldCode=="width" || fieldCode=="height" 
							|| fieldCode=="volume" || fieldCode=="calFeeMode" || fieldCode=="goodsValue"
							|| fieldCode=="freight"){
							
							var fldValue = dsWayBillDetail.getFieldValue(fieldCode);
							goodsinputValues[fieldCode] = fldValue;
						}else{
							var fldValue = dsWayBill.getFieldValue(fieldCode);
							inputValues[fieldCode] = fldValue;
						}
					}	
				}									
				var params = {
					'sendsms': sendsms,
					'warnstatus' : warnstatus  
				};
			    
				dsWayBill.autoShowError(false);
				
				$('body').showLoading();
				dsWayBill.submit(params).done(function(data){
					// 清除界面数据以防重复提交
					dsWayBill.insertRecord();
					dsWayBillDetail.dataList(null);
					dsWayBillDetail.insertRecord();
					dsWayBillFee.dataList(null);
						
					// 填充运单费用列表的数据
				    loadPubFeeData();
				    for(var fieldName in inputValues){		        	
				        var fldValue = inputValues[fieldName];
				        dsWayBill.setFieldValue(fieldName, fldValue);
				    }
				    for(var fieldName in goodsinputValues){		        	
				        var fldValue = goodsinputValues[fieldName];
				        dsWayBillDetail.setFieldValue(fieldName, fldValue);
				    }
				    
				    // 还原标识位
				    sendsms = 0;
				    warnstatus = 0;
				    
					// 设置寄件网点
					var fldValue = dsWayBill.getFieldValue("senderBranch");
					if(!fldValue) {
						dsWayBill.setFieldValue("senderBranch", _branchCode);
					}
					
					Clui.alert(data.errorMessage, function(){
						//设置光标
						dsWayBill.focusEditControl("waybillNo");
					});
					$('body').hideLoading();
				}).fail(function(data){
					$('body').hideLoading();
					warnstatus = 0;
					if(data.errorCode == "t1006") {
						Clui.confirm(data.errorMessage , function(){
							//确定操作
							warnstatus = 1;
							events.doSaveWayBill();
						});
					}else {
						Clui.alert(data.errorMessage, null, 'warning');
					}
				});
			}).fail(function(msg){
				Clui.alert(msg, null, 'warning');
			});
		},
		
		doResetWayBill:function() {
			dsWayBill.cancel();
			
			// 清空货物明细列表
			dsWayBillDetail.dataList(null);			
			dsWayBillFee.dataList(null);
			
			dsWayBillDetail.appendRecord();
			dsWayBillDetail.focusEditControl('goodsName');
				
			// 填充运单费用列表的数据
	        loadPubFeeData();
	        
	        // 还原标识位
			sendsms = 0;
			warnstatus = 0;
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
	var actions =  [
		{selector: '#btnInsertWayBillDetail', evt:'click', func:events.doInsertWayBillDetail, actionCode: 'waybillsave'},
		{selector: '#btnDeleteWayBillDetail', evt:'click', func:events.doDeleteWayBillDetail, actionCode: 'waybillsave'},
		{selector: '#btnGenerateDeliveryPwd', evt:'click', func:events.doGenerateDeliveryPwd, actionCode: 'waybillsave'},
		{selector: '#btnPrintWayBill', evt:'click', func:events.doPrintWayBill, actionCode: 'waybillprint'},
		{selector: '#btnPrintWayBillDetail', evt:'click', func:events.doPrintWayBillDetail, actionCode: 'childbillprint'},
		{selector: '#btnSaveSenderCustomer', evt:'click', func:events.doSaveSenderCustomer, actionCode: 'customersave'},
		{selector: '#btnSaveReceiverCustomer', evt:'click', func:events.doSaveReceiverCustomer, actionCode: 'customersave'},
		{selector: '#btnSaveWayBill', evt:'click', func:events.doSaveWayBill, actionCode: 'waybillsave'},
		{selector: '#btnResetWayBill', evt:'click', func:events.doResetWayBill, actionCode: 'waybillsave'},
		{selector: '#btnSet', evt:'click', func:events.doSet, actionCode: 'navigateset'},
		{selector: '#btnSaveSet', evt:'click', func:events.SaveSet, actionCode: 'navigateset'},
		{selector: '#btnCancelSet', evt:'click', func:events.CancelSet, actionCode: 'navigateset'}
	];
	Utils.createAction('wb_waybill_add', actions);
    
    // 加载同步器
    var synchronizer = new Synchronizer(2);
    synchronizer.done(function(){
    	// 加载主单是否作为子单的配置
    	var tenants = DataSet.dsTenantSetting.dataList();
    	if(tenants && tenants.length > 0) {
    		_asChildBill = tenants[0].asChildBill;
    	}
    	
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
        dsWayBillDetail.insertRecord();
        
        //导航设置
        
    	doSet.queryUrl("/cl-restapi/waybill/queryset.do");
		doSet.query().done(function(data){			
			//设置导航
			var navigational = {};
			
			var setnavigational = 0;
			navigational = data.main;				
			for( var i=0; i<navigational.length;i++){			
				//设置导航
				if(navigational[i]["navigational"]){
					   setnavigational++;
						var navigationalfieldCode = navigational[i].fieldCode;						
						if(navigationalfieldCode=="goodsName" || navigationalfieldCode=="childBill" || navigationalfieldCode=="packageTypeId" || navigationalfieldCode=="goodsTypeId"
							|| navigationalfieldCode=="quantity" || navigationalfieldCode=="weight" || navigationalfieldCode=="length" || navigationalfieldCode=="width"
								|| navigationalfieldCode=="height" || navigationalfieldCode=="volume" || navigationalfieldCode=="calFeeMode" || navigationalfieldCode=="goodsValue"
									|| navigationalfieldCode=="freight"){
							
							dsWayBillDetail.getField(navigationalfieldCode).tabIndex(i+1);	
							navigation.push(navigationalfieldCode);
						}else{						
						dsWayBill.getField(navigationalfieldCode).tabIndex(i+1);
						navigation.push(navigationalfieldCode);
					}																								
				}								
			}
			if(setnavigational > 0){
			for( var i=0; i<navigational.length;i++){			
				//设置导航					
                if(navigational[i]["navigational"]==0 || navigational[i]["navigational"] =="" || navigational[i]["navigational"]==null){
					var navigationalfieldCodes = navigational[i].fieldCode;						
					if(navigationalfieldCodes=="goodsName" || navigationalfieldCodes=="childBill" || navigationalfieldCodes=="packageTypeId" || navigationalfieldCodes=="goodsTypeId"
						|| navigationalfieldCodes=="quantity" || navigationalfieldCodes=="weight" || navigationalfieldCodes=="length" || navigationalfieldCodes=="width"
							|| navigationalfieldCodes=="height" || navigationalfieldCodes=="volume" || navigationalfieldCodes=="calFeeMode" || navigationalfieldCodes=="goodsValue"
								|| navigationalfieldCodes=="freight"){
						
						dsWayBillDetail.getField(navigationalfieldCodes).tabIndex(-1);						
					}else{						
					dsWayBill.getField(navigationalfieldCodes).tabIndex(-1);
				}
				}					
			}
			}
			//如果没有设置导航，则按照顺序执行
			if(setnavigational==0){
				for( var i=0; i<navigational.length;i++){			
					//设置导航										   
				    var navigationalfieldCode = navigational[i].fieldCode;						
					if(navigationalfieldCode=="goodsName" || navigationalfieldCode=="childBill" || navigationalfieldCode=="packageTypeId" || navigationalfieldCode=="goodsTypeId"
								|| navigationalfieldCode=="quantity" || navigationalfieldCode=="weight" || navigationalfieldCode=="length" || navigationalfieldCode=="width"
									|| navigationalfieldCode=="height" || navigationalfieldCode=="volume" || navigationalfieldCode=="calFeeMode" || navigationalfieldCode=="goodsValue"
										|| navigationalfieldCode=="freight"){
								
								dsWayBillDetail.getField(navigationalfieldCode).tabIndex(i+1);	
								navigation.push(navigationalfieldCode);
							}else{						
							dsWayBill.getField(navigationalfieldCode).tabIndex(i+1);
							navigation.push(navigationalfieldCode);
						}																																				
				}
			}
			
		});
		
		dsWayBill.focusEditControl("waybillNo");
		
	    jslet.ui.rootFocusManager.onChangingFocus(function(ele, reverse, dataset, fieldName) {
	    	
            if((dataset.name() === 'wb_waybill'  && fieldName == navigation[navigation.length-1]) || (dataset.name() === 'wb_waybillgoods'  && fieldName == navigation[navigation.length-1]) ) { //最后一个字段时
                
            	dsWayBill.focusEditControl(navigation[0]); //切换焦点到第一个字段
                return false;
            }
            return true;
        });
        
        // 填充运单费用列表的数据
        loadPubFeeData();
        
        // 绑定费用的自动计算
        bindingFee();
        
        //寄件网点数据集
    	BizCache.queryData('pub_branch').done(function(data){
    		if(data){
    			// 设置当前默认的寄件网点
    			dsWayBill.setFieldValue('senderBranch', _branchCode);
    			
    			// 填充寄件省份、城市
    			for(var i in data) {
    				if(data[i].branchCode == _branchCode) {
    					dsWayBill.setFieldValue('senderProvince', data[i].province);
    					dsWayBill.setFieldValue('senderCity', data[i].city);
    					break;
    				}
    			}
    			//由于data是同一份，并且pub_senderbranch和pub_receiverBranch都设置排序字段，会导致过滤的数据混乱，所以必须先加入dataList
    			var pub_senderbranch = jslet.data.getDataset("pub_senderbranch");
    			pub_senderbranch.dataList(data);

    			var pub_receiverBranch = jslet.data.getDataset("pub_receiverbranch");
    			pub_receiverBranch.dataList(data);
    			
    			// 过滤当前的网点
    			pub_senderbranch.fixedFilter('like([innerCode], "' + _innerCode + '%") && [isEnabled] == 1');
    			pub_senderbranch.filtered(true);
    			
    			// 过滤目的地网点
    			pub_receiverBranch.fixedFilter('[isEnabled]==1');	    			
    			pub_receiverBranch.filtered(true); 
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
		
		return $.Deferred(function(dfd){
			// 校验子单号的数量
			var records = dsWayBillDetail.dataList();
			if(records && records.length > 0) {
				// 是否已经出现过件数大于子单号的记录
				var ret = false;
				
				// 是否有输入子单号
				var hasChildBill = false;
				
				// 遍历货物明细，检查货物件数
				for(var i in records) {
					// 验证货物数量是否正确
					var quantity = records[i].quantity;
					if(!quantity) {
						dfd.reject("请输入货物的件数！");
					}
					
					quantity = parseInt(quantity);
					if(quantity <= 0) {
						dfd.reject("货物的件数必须大于0！");
					}
					
					// 根据子单号输入，检查子单号数量
					var childbills = records[i].childBill;
					if(childbills) {
						hasChildBill = true;
						
						if(childbills.indexOf(',') > 0) {
							var arrays = childbills.split(',');
							var length = arrays.length;
							if(_asChildBill == 0 && length != quantity) {
								dfd.reject("子单号的数量与货物的件数不相等！");
							} else if(_asChildBill == 1 && !ret && quantity > (length + 1)) {
								dfd.reject("子单号的数量与货物的件数不相等！");
							} else if(_asChildBill == 1 && ret && quantity != length) {
								dfd.reject("子单号的数量与货物的件数不相等！");
							}
							
							// 更改标识位
							if(_asChildBill == 1 && !ret && quantity == (length + 1)) {
								ret = true;
							}
						} else if(childbills.indexOf('-') > 0) {
							var arrays = childbills.split('-');
							var length = parseInt(arrays[1]) - parseInt(arrays[0]) + 1;
							if(_asChildBill == 0 && length != quantity) {
								dfd.reject("子单号的数量与货物的件数不相等！");
							} else if(_asChildBill == 1 && !ret && quantity > (length + 1)) {
								dfd.reject("子单号的数量与货物的件数不相等！");
							} else if(_asChildBill == 1 && ret && quantity != length) {
								dfd.reject("子单号的数量与货物的件数不相等！");
							}
							
							// 更改标识位
							if(_asChildBill == 1 && !ret && quantity == (length + 1)) {
								ret = true;
							}
						} else {
							// 子单号数量为1或者2
							if(_asChildBill == 0 && quantity != 1) {
								dfd.reject("子单号的数量与货物的件数不相等！");
							} else if(_asChildBill == 1 && !ret && quantity > 2) {
								dfd.reject("子单号的数量与货物的件数不相等！");
							} else if(_asChildBill == 1 && ret && quantity > 1) {
								dfd.reject("子单号的数量与货物的件数不相等！");
							}
							
							// 更改标识位
							if(_asChildBill == 1 && !ret && quantity == 2) {
								ret = true;
							}
						}
					}
				}
				
				// 主单作为子单时，必须有一条货物的数量满足要求
				if(_asChildBill == 1 && !ret && hasChildBill) {
					dfd.reject("子单号的数量与货物的件数不相等！");
				}
			} else {
				dfd.reject("请录入货物信息！");
			}
			
			// 验证短信通知的长度
			var smsMobileNo = dsWayBill.getFieldValue("smsMobileNo");
			if(smsMobileNo && smsMobileNo.length > 11){
				dfd.reject("短信通知长度大于11位！");
			}
			
			var prepaidPayMethod = dsWayBill.getFieldValue("prepaidPayMethod");
			var prepaidAmount = dsWayBill.getFieldValue("prepaidAmount");
			//寄付金额大于0时,支付方式不能为空
			if(prepaidAmount > 0 && !prepaidPayMethod) {
				dfd.reject("寄付金额大于0时支付方式不能为空！");
			}
			// 验证当前寄件客户是否支持月结
			var senderCustomerId = dsWayBill.getFieldValue("senderCustomerId");
			if(!senderCustomerId) {
				if(prepaidPayMethod == 2) {
					dfd.reject("该客户未开通月结，请先维护客户资料！");
				}
			}
			
			//校验是否到付，是否代收
			var receiverBranch = dsWayBill.getFieldValue("receiverBranch");
			
			//isFreightCollect#是否到付#可选值：1-支持到付； 0-不支持 
			var prepaidAmount = dsWayBill.getFieldValue("prepaidAmount");
			var collectAmount = dsWayBill.getFieldValue("collectAmount");
			var backPaidAmount = dsWayBill.getFieldValue("backPaidAmount");
			var totalAmount = dsWayBill.getFieldValue("totalAmount");
			if((prepaidAmount + collectAmount + backPaidAmount) != totalAmount) {
				dfd.reject("寄付金额、到付金额和回付金额的总和必须等于合计金额！");
			}
			
			//isPaymentCollect#代收货款#可选值：1-是； 0-否
			var goodsPayment = dsWayBill.getFieldValue("goodsPayment");	
			
			BizCache.queryData('pub_branchsetting').done(function(data){
	    		if(data){
		    		for(var i = 0;i < data.length;i++){
		    			if(collectAmount > 0 && receiverBranch == data[i]["branchCode"]){
		    				if(data[i]["isFreightCollect"]==0){
		    					dfd.reject("目的网点不支持到付！");
		    				}
		    			}
		    		
			    		if(goodsPayment > 0 && receiverBranch == data[i]["branchCode"]){
		    				if(data[i]["isPaymentCollect"]==0){
		    					dfd.reject("目的网点不支持代收货款！");
		    				}
		    			}
		    		}
		    	}
	    		
	    		dfd.resolve();
	    	});
		});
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
        		if(records[index].stage == 3 && records[index].isEnabled == 1) {
                	dsWayBillFee.appendRecord();
                	dsWayBillFee.last();
                	dsWayBillFee.cloneRecord(records[index], dsWayBillFee.getRecord());
                	dsWayBillFee.confirm();
        		}
        	}
        	dsWayBillFee.first();
        }
	}
	
	// 绑定费用自动计算的触发条件
	function bindingFee() {
		dsWayBillDetail.onFieldChange(function(fieldName, fieldValue) {
			// 运费或者保费
	   	   if(fieldName == "freight" || fieldName == "insurance") {
	   		   calculateFee();
	   	   } else if(fieldName == "goodsValue") {
	   		   if(fieldValue) {
   			   // 根据货物价值算保费
	   			BizUtils.calServiceFee(fieldValue, '保费',function(result){
	   				dsWayBillDetail.setFieldValue("insurance" , result);
	   			});
	   		   }
	   	   } else {
	   		   // 进行运费计算
	   		   var senderBranch = dsWayBill.getFieldValue("senderBranch");
	   		   var pickupMethodId = dsWayBill.getFieldValue('pickupMethodId');
	   		   var shippingMethodId = dsWayBill.getFieldValue('shippingMethodId');
	   		   var transportTypeId = dsWayBill.getFieldValue('transportTypeId');
	   		   var senderCustomerId = dsWayBill.getFieldValue('senderCustomerId');
	   		   var receiverDestination = dsWayBill.getFieldValue('receiverDestination');
	   		   
	   		   var calFeeMode = dsWayBillDetail.getFieldValue('calFeeMode');
		   	   var goodsTypeId = dsWayBillDetail.getFieldValue('goodsTypeId');
		   	   var weight = dsWayBillDetail.getFieldValue('weight');
		   	   var volume = dsWayBillDetail.getFieldValue('volume');
		   	   var counts = dsWayBillDetail.getFieldValue('quantity');
		   	   
		   	   var isPaymentCollect = 0;
		   	   var goodsPayment = dsWayBill.getFieldValue('goodsPayment');
		   	   if(goodsPayment) {
		   		   isPaymentCollect = 1;
		   	   }
		   	   
		   	   var isBackBill = 0;
		   	   var backBillNo = dsWayBill.getFieldValue('backBillNo');
		   	   if(backBillNo) {
		   		   isBackBill = 1;
		   	   }
		   	   
		   	   var params = {
	   			   "branchCode" : _branchCode,	//网点编号
	   			   "calFeeMode" : calFeeMode,		//计费方式(必填，否则无法计算)
	   			   "goodsTypeId" : goodsTypeId,		//货物类型
	   			   "pickupMethodId" : pickupMethodId,	//收货方式
	   			   "quoteType" : "1",	//报价类型 可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价
	   			   "shippingMethodId" : shippingMethodId,	//送货方式
	   			   "transportTypeId" : transportTypeId,	//运输方式
	   			   "weight" : weight,	//重量1
	   			   "volume" : volume,	//体积2
	   			   "counts" : counts,   //件数3
	   			   "showAlert": false,	//不弹框提示
	   			   "customer": senderCustomerId,
	   			   "destination": receiverDestination,
	   			   "senderBranch": senderBranch,
	   			   "isPaymentCollect":isPaymentCollect, //是否到付	1:是 0：不是 
	   			   "isBackBill":isBackBill  //是否回单	1:是 0：不是
		   	   };
		   	   
		   	   if(calFeeMode == 1) {
		   		   // 按重量计费
		   		   if(senderBranch && calFeeMode && goodsTypeId 
			   			   && pickupMethodId && shippingMethodId && transportTypeId 
			   			   && weight) {
			   			BizUtils.calFee(params,function(result){
			   				dsWayBillDetail.setFieldValue("freight" ,result);
			   			});
			   	   }
		   	   } else if(calFeeMode == 2) {
		   		   // 按体积计费
		   		   if(senderBranch && calFeeMode && goodsTypeId 
			   			   && pickupMethodId && shippingMethodId && transportTypeId 
			   			   && volume) {
			   			BizUtils.calFee(params,function(result){
			   				dsWayBillDetail.setFieldValue("freight" ,result);
			   				
			   			});
			   	   }
		   	   } else if(calFeeMode == 3) {
		   		   // 按件数计费
		   		   if(senderBranch && calFeeMode && goodsTypeId 
			   			   && pickupMethodId && shippingMethodId && transportTypeId 
			   			   && counts) {
			   			BizUtils.calFee(params,function(result){
			   				dsWayBillDetail.setFieldValue("freight" , result);
			   			});
			   	   }
		   	   }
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
	    		   Clui.alert("到付金额不允许为负数,请重新调整！", null, 'warning');
		   		   return;
	    	   }
	    	   calculateAmount(1);
	   	   } else if(fieldName == "backPaidAmount") {// 回付金额
	   		   if(fieldValue < 0) {
	    		   Clui.alert("回付金额不允许为负数,请重新调整！", null, 'warning');
		   		   return;
	    	   }
	   		
	   		   calculateAmount(2);
	   	   } else if(fieldName == 'senderBranch'){
		   		BizCache.queryData('pub_branch').done(function(data){
		    		if(data){
						// 填充寄件省份、城市
		    			for(var i in data) {
		    				if(data[i].branchCode == _branchCode) {
		    					dsWayBill.setFieldValue('senderProvince', data[i].province);
		    					dsWayBill.setFieldValue('senderCity', data[i].city);
		    					break;
		    				}
		    			}
		    		}
		   		});
    			
    			// 过滤当前的寄件客户列表
    			var dsCustomer = jslet.data.getDataset("pub_customer");
				BizCache.queryData('pub_customer').done(function(data) {
		    		if(data) {
		    			dsCustomer.dataList(data);
		    			dsCustomer.fixedFilter('[branchCode]=="' + fieldValue + '"');
		    			dsCustomer.filtered(true);
		    		}
		    	});
				
				// 过滤当前的货物列表
				var dsGoods = jslet.data.getDataset("pub_goods");
				if(dsGoods) {
					dsGoods.fixedFilter('[branchCode]=="' + fieldValue + '"');
	    			dsGoods.filtered(true);
				}
			} else if(fieldName == 'receiverBranch') {
				// 判断是否支持代收和到付，不支持输入框不可用 add by jerry
				var branchCode = fieldValue;
				var obj = findRecord(DataSet.dsBranchSetting.dataList(),branchCode);
				dsWayBill.getField('collectAmount').readOnly(obj && obj.isFreightCollect == 0 ? true : false);
				dsWayBill.getField('goodsPayment').readOnly(obj && obj.isPaymentCollect == 0 ? true : false);
				
				// 判断是否支持代收和到付，不支持输入框不可用的同时清空输入框  add by wolf
				if(obj && obj.isFreightCollect == 0){
					dsWayBill.setFieldValue('collectAmount','');
				}
				if(obj && obj.isPaymentCollect == 0){
					dsWayBill.setFieldValue('goodsPayment','');
				}
				
				BizCache.queryData('pub_branch').done(function(data){
		    		if(data){
		    			// 填充收件省份、城市
		    			for(var i in data) {
		    				if(data[i].branchCode == fieldValue) {
		    					dsWayBill.setFieldValue('receiverProvince', data[i].province);
		    					dsWayBill.setFieldValue('receiverCity', data[i].city);
		    					if(data[i].isEnabled==0){
		    						dsWayBill.setFieldValue('receiverBranch',null);
		    					}
		    					break;
		    				}
		    			 }
		    		 }		    		
		    	});
			} else if(fieldName == 'backBillNo') {
				//清空回单金额，并重新计算
				if(!$.trim(fieldValue)) {
					dsWayBill.setFieldValue('backPaidAmount', 0);
					calculateAmount(2);
				}
			}
	    });
	}
	
	// 计算回付/到付金额
	function calculateAmount(type) {
	   var currRec = dsWayBill.getRecord();
 	   // 寄付
 	   var prepaidAmount = currRec.prepaidAmount;
 	   // 到付
   	   var collectAmount = 0;
   	   if(currRec.collectAmount) {
   		   collectAmount = currRec.collectAmount;
   	   }
   	   // 回付
   	   var backPaidAmount = 0;
   	   if(currRec.backPaidAmount) {
   		   backPaidAmount = currRec.backPaidAmount;
   	   }
   	   // 合计
   	   var totalAmount = 0;
   	   if(currRec.totalAmount) {
   		   totalAmount =currRec.totalAmount;
	   }
   	   
   	   if(type == 1) {
   		   // 原到付原金额
   	   	   var oldCollectAmount = Utils.accSub(Utils.accSub(totalAmount,prepaidAmount),backPaidAmount);
   	   	   // 到付金额差值
   	   	   var subCollectAmount = Utils.accSub(collectAmount, oldCollectAmount);
   	   	   
   	   	   // 先减寄付金额
   	   	   var newPrepaidAmount = Utils.accSub(prepaidAmount,subCollectAmount);
   	   	   if(newPrepaidAmount < 0) {
   	   		   var temp = Utils.accAdd(backPaidAmount,newPrepaidAmount);
   	   		   if(temp < 0) {
   	   			   Clui.alert("到付金额调整后回付金额小于0,请重新调整！", null, 'warning');
   		   		   return;
   	   		   }
   	   		   
   	   		   dsWayBill.setFieldValue('prepaidAmount', 0);
   	   		   dsWayBill.setFieldValue('backPaidAmount', temp);
   	   	   } else {
   	   		   dsWayBill.setFieldValue('prepaidAmount', newPrepaidAmount);
   	   	   }
   	   } else {
   		   // 原回付原金额
	   	   var oldBackPaidAmount = Utils.accSub(Utils.accSub(totalAmount , prepaidAmount) ,collectAmount);
	   	   // 回付金额差值
	   	   var subBackPaidAmount = Utils.accSub(backPaidAmount , oldBackPaidAmount);
	   	   
	   	   // 先减寄付金额
	   	   var newPrepaidAmount = Utils.accSub(prepaidAmount,subBackPaidAmount);
	   	   if(newPrepaidAmount < 0) {
	   		   var temp = Utils.accAdd(collectAmount , newPrepaidAmount);
	   		   if(temp < 0) {
	   			   Clui.alert("回付金额调整后到付金额小于0,请重新调整！", null, 'warning');
		   		   return;
	   		   }
	   		   
	   		   dsWayBill.setFieldValue('prepaidAmount', 0);
	   		   dsWayBill.setFieldValue('collectAmount', temp);
	   	   } else {
	   		   dsWayBill.setFieldValue('prepaidAmount', newPrepaidAmount);
	   	   }
   	   }
	}
	
	function findRecord(dataList,branchCode){
		var returnObj;
		$.each(dataList, function(key, obj) {
			if(obj.branchCode == branchCode) {
				returnObj = obj;
				return false;
			}
		});
		return returnObj;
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
					total = Utils.accAdd(total,freight);
				}
				var insurance = records[i].insurance;
				if(insurance) {
					total = Utils.accAdd(total, insurance);
				}
			}
		}
		
		// 费用列表中的金额
		records = dsWayBillFee.dataList();
		if(records && records.length > 0) {
			for(var i in records) {
				var amount = records[i].amount;
				if(amount) {
					total =Utils.accAdd(total, amount);
				}
			}
		}
		
		// 填充合计金额
		dsWayBill.setFieldValue('totalAmount', total);
		
		//根据单据设置页面的  结算类型设置，来判断这里的默认值是哪个框  --------------------add by wolf 2015/7/31
		var settlementTypeId = dsWayBill.getFieldValue("settlementTypeId");
		//1.寄付，  2.到付，  3.回付
		if(settlementTypeId === 1){
			// 填充寄付金额
			dsWayBill.setFieldValue('prepaidAmount', total);
			// 填充到付金额
			dsWayBill.setFieldValue('collectAmount', 0);
			// 填充回付金额
			dsWayBill.setFieldValue('backPaidAmount', 0);
		}else if(settlementTypeId === 2){
			// 填充到付金额
			dsWayBill.setFieldValue('collectAmount', total);
			
			// 填充寄付金额
			dsWayBill.setFieldValue('prepaidAmount', 0);
			// 填充回付金额
			dsWayBill.setFieldValue('backPaidAmount', 0);
		}else if(settlementTypeId === 3){
			// 填充回付金额
			dsWayBill.setFieldValue('backPaidAmount', total);
			
			// 填充到付金额
			dsWayBill.setFieldValue('collectAmount', 0);
			// 填充寄付金额
			dsWayBill.setFieldValue('prepaidAmount', 0);
		}
		//根据单据设置页面的  结算类型设置，来判断这里的默认值是哪个框  --------------------add by wolf 2015/7/31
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