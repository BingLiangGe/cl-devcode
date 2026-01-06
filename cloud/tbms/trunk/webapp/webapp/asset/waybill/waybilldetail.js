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
		Utils = require('common').utils,
		Clui = require('clui'),
		DetailView = {},
		Synchronizer = require("common").synchronizer,
		BizCache = require("bizcommon").bizcache,
		BizUtils = require("bizutils");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	
	// 获取参数
	var waybillbocode = 'wb_waybill';
	var detailbocode = 'wb_waybillgoods';
	var feebocode = 'pub_fee';
	var waybillfee = 'wb_waybillfee';
	
	// 定义查询地址
	var loadUrl = "/cl-restapi/waybill/load.do";
	var submitUrl = "/cl-restapi/waybill/save.do";
	var saveCustomerUrl = "/cl-restapi/waybill/savecustomer.do";
	
	// 从会话中读取当前网点编码、内部网点编码、租户编码
	var _branchCode = user.branchCode;
	var _innerCode = user.innerCode;
	var _tenantId = user.tenantId;
	var _settlementCenter = user.settlementCenter;
	var _asChildBill = 0;
	
	// 0 不生成提货密码 1生成提货密码
	var sendsms = 0;
	// 0需要警戒校验， !0 不需要警戒校验
	var warnstatus = 0;
	// 0未确认 1已确认
	var confirm = 0;
	
	// 对话框弹出的数据
	var dialogOpenTime = 0;
	
	// 保存按钮的点击次数
	var btnClickTime = 0;
	
	//货物明细是否增加或删除
	var goodsAddOrDel = false;
	
	// 回单备注的下拉数据集
	var backBillRemarkFldCfg =[{ name: 'name', type: 'S', length: 30, displayWidth: 10}];
	var dsBackBillRemark = jslet.data.createDataset('dsBackBillRemark', backBillRemarkFldCfg, {keyField: 'name', codeField: 'name', nameField: 'name', autoRefreshHostDataset:true});
	var data = [{name: '无需回单'},{name: '传真清单'},{name: '随货清单'},{name: '签收运单'}];
	dsBackBillRemark.dataList(data);
	
	// 普通
	var headerHtml = 'fields:[{field:"waybillNo"},{field:"senderBranch"},{field:"receiverDestination"},{field:"receiverBranch"}]';
	
	// 寄件客户
	var senderCustomHtml = 'fields:[{field:"senderCustomer"},{field:"senderProvince"},{field:"sender"},{field:"senderCity"},{field:"senderTel"},{field:"pickupAddress"}]';
	
	// 收件客户
	var receiverCustomHtml = 'fields:[{field:"receiverCustomer"},{field:"receiverProvince"},{field:"receiver"},{field:"receiverCity"},{field:"receiverTel"},{field:"receiverAddress"}]';
	
	// 费用
	var feeHtml = 'fields:[{field:"prepaidAmount"},{field:"prepaidPayMethod"},{field:"collectAmount"},{field:"backPaidAmount"},{field:"totalAmount"}]';
	
	// 运输方式
	var transHtml = 'fields:[{field:"transportTypeId"},{field:"shippingMethodId"},{field:"pickupMethodId"},{field:"goodsPayment"}]';
	
	// 放货条件
	var conditionHtml = 'fields:[{field:"pickupUserId"}, {field:"releaseCondition"},{field:"backBillNo"},{field:"backBillRemark"}]';
	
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
	content += '<div id="permision-group" class="btn-group btn-group-sm fn-abs-right">';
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
	content += '<div class="col-xs-6">';
	content += '<div class="panel-horizontal panel-default body-yellow">';
	content += '<div class="panel-heading"><i class="fa fa-send"></i>寄件人</div>';
	content += '<div class="panel-body body-yellow col-xxs">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"' + cusColumnCount + '",onlySpecifiedFields: true,' + senderCustomHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';

	content += '<div class="col-xs-6">';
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
	content += '<div class="col-xs-4">';
	content += '<div data-jslet=\'type:"DBTable",dataset:"' + waybillfee + '", readOnly:false\' style="height:130px!important"></div>';
	content += '</div>';
	content += '<div class="col-xs-2 col-billno-fee">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"1",onlySpecifiedFields: true,' + feeHtml + '\'></div>';
	content += '</div>';
	content += '<div class="col-xs-3 col-billno-trans">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"1",onlySpecifiedFields: true,' + transHtml + '\'></div>';
	content += '</div>';
	content += '<div class="col-xs-3 col-billno-cdt">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"1",onlySpecifiedFields: true,' + conditionHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
				
	content += '<div class="form-group form-group-sm">';
	content += '<div class="col-xs-3 col-billno">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"1",onlySpecifiedFields: true,' + phoneHtml + '\'></div>';
	content += '</div>';
	content += '<div class="col-xs-2">';
	content += '<div class="btn-group btn-group-sm">';
	content += '<button class="btn btn-default" id="btnGenerateDeliveryPwd"><i class="fa fa-envelope-o"></i> 生成提货密码</button>';
	content += '</div>';
	content += '</div>';
	content += '<div class="col-xs-7 col-billno-strict">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + waybillbocode + '",columnCount:"1",onlySpecifiedFields: true,' + remarkHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	
	// 为按钮绑定事件
	var $content = $(content);
	var actions =  [
		{selector: '#btnInsertWayBillDetail', evt:'click', func:function(){events.doInsertWayBillDetail();}, actionCode: 'waybillsave'},
		{selector: '#btnDeleteWayBillDetail', evt:'click', func:function(){events.doDeleteWayBillDetail();}, actionCode: 'waybillsave'},
		{selector: '#btnGenerateDeliveryPwd', evt:'click', func:function(){events.doGenerateDeliveryPwd();}, actionCode: 'waybillsave'},
		{selector: '#btnPrintWayBill', evt:'click', func:function(){events.doPrintWayBill();}, actionCode: 'waybillprint'},
		{selector: '#btnPrintWayBillDetail', evt:'click', func:function(){events.doPrintWayBillDetail();}, actionCode: 'childbillprint'},
		{selector: '#btnSaveSenderCustomer', evt:'click', func:function(){events.doSaveSenderCustomer();}, actionCode: 'customersave'},
		{selector: '#btnSaveReceiverCustomer', evt:'click', func:function(){events.doSaveReceiverCustomer();}, actionCode: 'customersave'},
		{selector: '#btnSaveWayBill', evt:'click', func:function(){events.doSaveWayBill();}, actionCode: 'waybillsave'}
	];
    
	/**
	 * 事件组
	 */
	var events = {		
		doInsertWayBillDetail:function(){
			goodsAddOrDel = true;
			dsWayBillDetail.insertRecord();
		},
		
		doDeleteWayBillDetail:function(){
			goodsAddOrDel = true;
			dsWayBillDetail.deleteRecord();
		},
		
		doGenerateDeliveryPwd:function(){
			// 取得手机号码 
			var telephone = dsWayBill.getFieldValue('smsMobileNo');
			if(Utils.isMobile(telephone)) {
				sendsms = 1;
				dsWayBill.editRecord();
				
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
			
			BizCommonUtils.printVoucher(records, 1);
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
				records[i].childBillNo = this.getFieldValue('childBill');
				i++;
			});
			
			// 拆分子单号
			var arrays = [];
			i = 0;
			for(var j in records) {
				if(records[j].childBillNo) {
					if(records[j].childBillNo.indexOf(',') > -1) {
						var temp = records[j].childBillNo.split(',');
						for(var k in temp) {
							arrays[i] = {};
							Utils.clone(arrays[i], records[j]);
							arrays[i].childBillNo = temp[k];
							i++;
						}
					} else if(records[j].childBillNo.indexOf('-') > -1) {
						var temp = records[j].childBillNo.split('-');
						var start = parseInt(temp[0]),end = parseInt(temp[1]);
						for(var k = start; k <= end; k++){
							arrays[i] = {};
							Utils.clone(arrays[i], records[j]);
							arrays[i].childBillNo = k;
							i++;
						}
					} else {
						arrays[i] = {};
						Utils.clone(arrays[i], records[j]);
						i++;
					}
				}
			}
			
			if(arrays.length == 0) {
				Clui.alert('请输入货物子单号！', null, 'warning');
				return false;
			}
			
			// 添加运单主干信息
			// 拷贝数据
        	var waybills = [];
			Utils.clone(waybills, datas);
			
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
				waybills[0].senderBranch = this.getFieldText('senderBranch');
				// 目的地
				waybills[0].receiverDestination = this.getFieldText('receiverDestination');
				// 目的网点
				waybills[0].receiverBranch = this.getFieldText('receiverBranch');
				// 寄件省份与城市
				waybills[0].senderProvince = this.getFieldText('senderProvince');
				waybills[0].senderCity = this.getFieldText('senderCity');
				// 收件省份与城市
				waybills[0].receiverProvince = this.getFieldText('receiverProvince');
				waybills[0].receiverCity = this.getFieldText('receiverCity');
				// 支付方式
				waybills[0].prepaidPayMethod = this.getFieldText('prepaidPayMethod');
				// 运输类型
				waybills[0].transportTypeId = this.getFieldText('transportTypeId');
				// 送货方式
				waybills[0].shippingMethodId = this.getFieldText('shippingMethodId');
				// 收货方式
				waybills[0].pickupMethodId = this.getFieldText('pickupMethodId');
				// 取件人
				waybills[0].pickupUserId = this.getFieldText('pickupUserId');
			});
			
			// 取得货物的信息
			dsWayBillDetail.iterate(function(){			
				var fldValue = this.getFieldValue('quantity');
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
			
			// 取得其他费用的金额
			dsWayBillFee.iterate(function(){
				var fldValue = this.getFieldValue('amount');
				if(fldValue) {otherFee = Utils.accAdd(otherFee, fldValue);}
			});
			
			// 填充运单信息
			for(var index in arrays) {
				arrays[index].senderBranch = waybills[0].senderBranch;
				arrays[index].senderCustomer = waybills[0].senderCustomer;
				arrays[index].sender = waybills[0].sender;
				arrays[index].senderTel = waybills[0].senderTel;
				arrays[index].senderProvince = waybills[0].senderProvince;
				
				arrays[index].senderCity = waybills[0].senderCity;
				arrays[index].pickupAddress = waybills[0].pickupAddress;
				arrays[index].pickupUserId = waybills[0].pickupUserId;
				arrays[index].receiverCustomer = waybills[0].receiverCustomer;
				arrays[index].receiverProvince = waybills[0].receiverProvince;
				
				arrays[index].receiverCity = waybills[0].receiverCity;
				arrays[index].prepaidAmount = waybills[0].prepaidAmount;
				arrays[index].prepaidPayMethod = waybills[0].prepaidPayMethod;
				arrays[index].collectAmount = waybills[0].collectAmount;
				arrays[index].backpaidAmount = waybills[0].backpaidAmount;
				
				arrays[index].totalAmount = waybills[0].totalAmount;
				arrays[index].transportTypeId = waybills[0].transportTypeId;
				arrays[index].shippingMethodId = waybills[0].shippingMethodId;
				arrays[index].pickupMethodId = waybills[0].pickupMethodId;
				arrays[index].goodsPayment = waybills[0].goodsPayment;
				
				arrays[index].releaseCondition = waybills[0].releaseCondition;
				arrays[index].smsMobileNo = waybills[0].smsMobileNo;
				arrays[index].backBillNo = waybills[0].backBillNo;
				arrays[index].backBillRemark = waybills[0].backBillRemark;
				arrays[index].totalWeight = totalWeight;
				
				arrays[index].totalVolume = totalVolume;
				arrays[index].totalGoodsValue = totalGoodsValue;
				arrays[index].totalFreight = totalFreight;
				arrays[index].otherFee = otherFee;
				arrays[index].remark = waybills[0].remark;
				
				arrays[index].createTime = waybills[0].createTime;;
			}
			
			// 调用接口打印数据
			BizCommonUtils.printVoucher(arrays, 4);
		},
		
		doSaveSenderCustomer:function() {
			// 检验寄件客户必填项信息
			var senderBranch = dsWayBill.getFieldValue('senderBranch');
			if(!senderBranch) {
				Clui.alert('请选择寄件网点！', null, 'warning');
				return false;
			}
			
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
				'receiptPlace': dsWayBill.getFieldValue('pickupAddress'),
				'branchCode': senderBranch
			};
			
			// 保存客户信息
		    Utils.ajax({
		    	url: saveCustomerUrl,
				data: params,
				successHandler: function(data,textStatus,jqXHR){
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
				},
    			error: function(jqXHR,textStatus,errorThrown){
    				console.error("请求异常，请稍后重试！");
    			}
		    });
		},
		
		doSaveReceiverCustomer:function() {
			// 检验收件客户必填项信息
			var senderBranch = dsWayBill.getFieldValue('senderBranch');
			if(!senderBranch) {
				Clui.alert('请选择寄件网点！', null, 'warning');
				return false;
			}
			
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
				'receiptPlace': dsWayBill.getFieldValue('receiverAddress'),
				'branchCode': senderBranch
			};
			
			// 保存客户信息
			Utils.ajax({
		    	url: saveCustomerUrl,
				data: params,
				successHandler: function(data,textStatus,jqXHR){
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
				},
    			error: function(jqXHR,textStatus,errorThrown){
    				console.error("请求异常，请稍后重试！");
    			}
		    });
		},
		
		doSaveWayBill:function() {
			if(!dsWayBill.confirm()){
				return;
			}
			
			var dataList = dsWayBillDetail.dataList();
			var calFeeMode = dataList[0].calFeeMode;
			for(var i=1,len=dataList.length; i<len; i++){
				if(calFeeMode != dataList[i].calFeeMode){
					Clui.alert("同一张运单，货物计费方式必须相同！",null,"warning");
					return;
				}
			}
			
			// 验证表单
//			if(!checkForm()) {
//				return ;
//			}
			
			checkForm().done(function(){
				submitForm();
			}).fail(function(msg, type){
				if (type && (type == 1 || type == 2 )) {
					Clui.confirm(msg, function(){
						submitForm();
					});
				} else {
					Clui.alert(msg, null, 'warning');
				}
			});
		}
	}

	function submitForm(){
		var params = {
			'sendsms': sendsms,
			'warnstatus' : warnstatus 
		};
		dsWayBill.autoShowError(false);
		var doneEvent = dsWayBill.submit(params);
		if(doneEvent) {
			doneEvent.done(function(data){
			   if(!data) { 
			        return;
			    }
				Clui.alert(data.errorMessage);
				// 保存按钮点击次数
				btnClickTime++;
				// 还原标识位
				sendsms = 0;
				warnstatus = 0;
				
			}).fail(function(data){
				if(data.errorCode == "t1006") {
					Clui.confirm(data.errorMessage ,
							function(){
						//确定操作
						dsWayBill.editRecord();
						warnstatus = 1;
						events.doSaveWayBill();
					}
					);
				}else {
					Clui.alert(data.errorMessage, null, 'error');
				}
			});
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
	DetailView.showPage = function(wayBillNo, action ,cancelCallback, reference){
		// 打开对话框
		// 弹出框
		dialog = dialog==undefined ? Clui.createDialog({
			title: '运单信息',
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
		    var synchronizer = new Synchronizer(2);
		    synchronizer.done(function(){
		    	synchronizerDone(wayBillNo, action);
		    });
		    
			// 动态创建数据集
			var dsfactory = require('bizcommon').datasetfactory;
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
		dialogOpenTime++ ;
	};
	
	var dsBranchSetting;
	// 网点参数设置
	var fldCfg = [{ name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
			      { name: 'isFreightCollect',  type: 'N', length: 3, label: '是否到付', displayWidth: 10},
			      { name: 'isPaymentCollect',  type: 'N', length: 3, label: '代收货款', displayWidth: 10},
			      { name: 'paymentCollectLimit',  type: 'N', length: 10, label: '代收额度', displayWidth: 10}
	];
	dsBranchSetting = jslet.data.createDataset('dsBranchSetting', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchCode'});
	BizCache.queryData("pub_branchsetting").done(function(data){
		dsBranchSetting.dataList(data);
    });
	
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
        
        // 寄件网点数据集
	    BizCache.queryData('pub_branch').done(function(data){
		    // 过滤当前的网点
		    var pub_senderbranch = jslet.data.getDataset("pub_senderbranch");
		    pub_senderbranch.dataList(data);
		    pub_senderbranch.fixedFilter('like([innerCode], "' + _innerCode + '%")');
		    pub_senderbranch.filtered(true);
	    });
    	
	    // 加载主单是否作为子单的配置
	    BizCache.queryData("pub_tenantsetting").done(function(data){
    		if(data && data.length > 0) {
        		_asChildBill = data[0].asChildBill;
        	}
        });
    	
		// 展示画面
	    jslet.ui.install($content[0], function(){
	    	top.globalModule.pageDone();
	    	BizCommonUtils.createAction('wb_waybill_add', actions);
	    });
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
	    Utils.ajax({
	    	url: loadUrl,
			data: params,
			successHandler: function(data,textStatus,jqXHR){
				if(!data.extraEntities.waybill || data.extraEntities.waybill.length == 0) {
		    		dsWayBill.dataList(null);
		    		Clui.alert("数据不存在！", null, 'warning');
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
	                	condition: '1',
	                    rules:[{field: 'waybillNo', meta: {disabled: true}}, {field: 'senderBranch', meta: {disabled: true}}]
	                };
	                var oldRules = dsWayBill.contextRules();
	                var newRules = dsWayBill.contextRules([rule1]).contextRules();
	                oldRules.push(newRules[0]);
	                dsWayBill.contextRules(oldRules);
	                dsWayBill.enableContextRule();
	    		}
			},
			error: function(jqXHR,textStatus,errorThrown){
				console.error("请求异常，请稍后重试！");
			}
	    });
	}
	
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
						//Clui.alert("请输入货物的件数！", null, 'warning');
						//return false;
					}
					
					quantity = parseInt(quantity);
					if(quantity <= 0) {
						dfd.reject("货物的件数必须大于0！");
//						Clui.alert("货物的件数必须大于0！", null, 'warning');
//						return false;
					}
					
					// 根据子单号输入，检查子单号数量
					var childbills = records[i].childBill;
					if(childbills) {
						hasChildBill = true;
						
						if(childbills.indexOf(',') > 0) {
							var arrays = childbills.split(',');
							var length = arrays.length;
							if(_asChildBill == 0 && length != quantity) {
//								Clui.alert("子单号的数量与货物的件数不相等！", null, 'warning');
//								return false;
								dfd.reject("子单号的数量与货物的件数不相等！");
							} else if(_asChildBill == 1 && !ret && quantity > (length + 1)) {
//								Clui.alert("子单号的数量与货物的件数不相等！", null, 'warning');
//								return false;
								dfd.reject("子单号的数量与货物的件数不相等！");
							} else if(_asChildBill == 1 && ret && quantity != length) {
//								Clui.alert("子单号的数量与货物的件数不相等！", null, 'warning');
//								return false;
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
//								Clui.alert("子单号的数量与货物的件数不相等！", null, 'warning');
//								return false;
								dfd.reject("子单号的数量与货物的件数不相等！");
							} else if(_asChildBill == 1 && !ret && quantity > (length + 1)) {
//								Clui.alert("子单号的数量与货物的件数不相等！", null, 'warning');
//								return false;
								dfd.reject("子单号的数量与货物的件数不相等！");
							} else if(_asChildBill == 1 && ret && quantity != length) {
//								Clui.alert("子单号的数量与货物的件数不相等！", null, 'warning');
//								return false;
								dfd.reject("子单号的数量与货物的件数不相等！");
							}
							
							// 更改标识位
							if(_asChildBill == 1 && !ret && quantity == (length + 1)) {
								ret = true;
							}
						} else {
							// 子单号数量为1或者2
							if(_asChildBill == 0 && quantity != 1) {
//								Clui.alert("子单号的数量与货物的件数不相等！", null, 'warning');
//								return false;
								dfd.reject("子单号的数量与货物的件数不相等！");
							} else if(_asChildBill == 1 && !ret && quantity > 2) {
//								Clui.alert("子单号的数量与货物的件数不相等！", null, 'warning');
//								return false;
								dfd.reject("子单号的数量与货物的件数不相等！");
							} else if(_asChildBill == 1 && ret && quantity > 1) {
//								Clui.alert("子单号的数量与货物的件数不相等！", null, 'warning');
//								return false;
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
//					Clui.alert("子单号的数量与货物的件数不相等！", null, 'warning');
//					return false;
					dfd.reject("子单号的数量与货物的件数不相等！");
				}
			} else {
//				Clui.alert("请录入货物信息！", null, 'warning');
//				return false;
				dfd.reject("请录入货物信息！");
			}
			
			// 验证短信通知的长度
			var smsMobileNo = dsWayBill.getFieldValue("smsMobileNo");
			if(smsMobileNo && smsMobileNo.length > 11){
//				Clui.alert("短信通知长度大于11位！", null, 'warning');
//				return false;
				dfd.reject("短信通知长度大于11位！");
			}
			
			var prepaidPayMethod = dsWayBill.getFieldValue("prepaidPayMethod");
			var prepaidAmount = dsWayBill.getFieldValue("prepaidAmount");
			//寄付金额大于0时,支付方式不能为空
			if(prepaidAmount > 0 && !prepaidPayMethod) {
//				Clui.alert("寄付金额大于0时支付方式不能为空！", null, 'warning');
//				return false;
				dfd.reject("寄付金额大于0时支付方式不能为空！");
			}
			
			// 验证当前寄件客户是否支持月结
			var senderCustomerId = dsWayBill.getFieldValue("senderCustomerId");
			if(!senderCustomerId && prepaidPayMethod == 2) {
//				Clui.alert("该客户未开通月结，请先维护客户资料！", null, 'warning');
//				return false;
				dfd.reject("该客户未开通月结，请先维护客户资料！");
			}
			
			var receiverBranch = dsWayBill.getFieldValue("receiverBranch");
			var collectAmount = dsWayBill.getFieldValue("collectAmount");
			// 判断目的网点是否支持到付
			var obj = findRecord(dsBranchSetting.dataList(), receiverBranch);
			if(obj && collectAmount > 0 && obj.isFreightCollect == 0) {
				dfd.reject("目的网点不支持到付！");
//				Clui.alert("目的网点不支持到付！", null, 'warning');
//				return false;
			}
			
			// isPaymentCollect#代收货款#可选值：1-是； 0-否
			var goodsPayment = dsWayBill.getFieldValue("goodsPayment");
			if(obj && goodsPayment > 0 && obj.isPaymentCollect == 0) {
				dfd.reject("目的网点不支持代收货款！");
//				Clui.alert("目的网点不支持代收货款！", null, 'warning');
//				return false;
			}
			
			// 验证代收贷款的额度是否超过限制
			if(obj && obj.paymentCollectLimit && obj.paymentCollectLimit < goodsPayment) {
				dfd.reject("代收货款额度超出限制。您确定要继续提交运单吗？", 1);
			}
			dfd.resolve();
		});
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
	
	// 绑定费用自动计算的触发条件
	function bindingFee() {
		var flag = true;	//用于避免设置的时候反复触发onFieldChange函数
		dsWayBillDetail.onFieldChange(function(fieldName, fieldValue) {
			if(!flag){
				flag = true;
				return;
			}
			
			// 运单录入界面增加限制同一运单下的不同货物只允许有同一种计费方式 update by wolf 2015-08-31
//			if(fieldName == 'calFeeMode'){
//				if(goodsAddOrDel == true){	//如果是 点击新增或者删除按钮就不出发此事件
//					goodsAddOrDel = false;
//				}else{
//					dsWayBillDetail.iterate(function(){
//						flag = false;
//						this.setFieldValue("calFeeMode",fieldValue);
//					});
//				}
//			}
			// 运单录入界面增加限制同一运单下的不同货物只允许有同一种计费方式 update by wolf 2015-08-31
			
			// 运费或者保费
	   	   if(fieldName == "freight" || fieldName == "insurance") {
	   		   calculateFee();
	   	   } else if(fieldName == "goodsValue") {
	   		   if(fieldValue) {
	   			    var senderBranch = dsWayBill.getFieldValue("senderBranch");
	   			    // 根据货物价值算保费
		   			BizUtils.calServiceFee(fieldValue, 'CL4',senderBranch,function(result){
		   				if(!result){
		   					result = "";
		   				}
		   				flag=true;
		   				dsWayBillDetail.setFieldValue("insurance" , result);
		   			});
	   		   }else{
	   			    dsWayBillDetail.setFieldValue("insurance" , "");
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
		   	   
		   	 var params1 = {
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
		   	   var params2 = {
	   			   "branchCode" : _branchCode,	//网点编号
	   			   "calFeeMode" : calFeeMode,		//计费方式(必填，否则无法计算)
	   			   "goodsTypeId" : goodsTypeId,		//货物类型
	   			   "pickupMethodId" : pickupMethodId,	//收货方式
	   			   "quoteType" : "2",	//报价类型 可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价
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
		   	   var params3 = {
	   			   "branchCode" : _branchCode,	//网点编号
	   			   "calFeeMode" : calFeeMode,		//计费方式(必填，否则无法计算)
	   			   "goodsTypeId" : goodsTypeId,		//货物类型
	   			   "pickupMethodId" : pickupMethodId,	//收货方式
	   			   "quoteType" : "3",	//报价类型 可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价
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
			   			   //计算运费
				   			BizUtils.calFee(params1,function(result){
				   				flag=false;
				   				dsWayBillDetail.setFieldValue("freight" ,result);
				   			});
				   			
				   			//计算中转费
				   			BizUtils.calFee(params2,function(result){
				   				flag=false;
				   				dsWayBillDetail.setFieldValue("transferFee" ,result);
				   			});

				   			//计算派件费
				   			BizUtils.calFee(params3,function(result){
				   				flag=false;
				   				dsWayBillDetail.setFieldValue("deliveryFee" ,result);
				   			});
				   	   }
			   	   } else if(calFeeMode == 2) {
			   		   // 按体积计费
			   		   if(senderBranch && calFeeMode && goodsTypeId 
				   			   && pickupMethodId && shippingMethodId && transportTypeId 
				   			   && volume) {
			   			    //计算运费
				   			BizUtils.calFee(params1,function(result){
				   				flag=false;
				   				dsWayBillDetail.setFieldValue("freight" ,result);
				   			});
				   			
				   			//计算中转费
				   			BizUtils.calFee(params2,function(result){
				   				flag=false;
				   				dsWayBillDetail.setFieldValue("transferFee" ,result);
				   			});
				   			
				   			//计算派件费
				   			BizUtils.calFee(params3,function(result){
				   				flag=false;
				   				dsWayBillDetail.setFieldValue("deliveryFee" ,result);
				   			});
				   	   }
			   	   } else if(calFeeMode == 3) {
				   		   // 按件数计费
				   		   if(senderBranch && calFeeMode && goodsTypeId 
				   			   && pickupMethodId && shippingMethodId && transportTypeId 
				   			   && counts) {
			   			    //计算运费
				   			BizUtils.calFee(params1,function(result){
				   				flag=false;
				   				dsWayBillDetail.setFieldValue("freight" , result);
				   			});
				   			
				   			//计算中转费
				   			BizUtils.calFee(params2,function(result){
				   				flag=false;
				   				dsWayBillDetail.setFieldValue("transferFee" ,result);
				   			});

				   			//计算派件费
				   			BizUtils.calFee(params3,function(result){
				   				flag=false;
				   				dsWayBillDetail.setFieldValue("deliveryFee" ,result);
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
				BizCache.queryData('pub_branch').done(function(data){
		    		if(data){
		    			// 填充收件省份、城市
		    			for(var i in data) {
		    				if(data[i].branchCode == fieldValue) {
		    					dsWayBill.setFieldValue('receiverProvince', data[i].province);
		    					dsWayBill.setFieldValue('receiverCity', data[i].city);
		    					break;
		    				}
		    			}
		    		}
		    	});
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
   	   var totalAmount =0;
   	   if(currRec.totalAmount) {
		   totalAmount = currRec.totalAmount;
	   }
   	
   	   if(type == 1) {
   		   // 原到付原金额
   	   	   var oldCollectAmount = Utils.accSub(Utils.accSub(totalAmount , prepaidAmount), backPaidAmount);
   	   	   // 到付金额差值
   	   	   var subCollectAmount = Utils.accSub(collectAmount ,oldCollectAmount);
   	   	   
   	   	   // 先减寄付金额
   	   	   var newPrepaidAmount = Utils.accSub(prepaidAmount , subCollectAmount);
   	   	   if(newPrepaidAmount < 0) {
   	   		   var temp = Utils.accAdd(backPaidAmount , newPrepaidAmount);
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
	   	   var oldBackPaidAmount = Utils.accSub(Utils.accSub(totalAmount , prepaidAmount), collectAmount);
	   	   // 回付金额差值
	   	   var subBackPaidAmount = Utils.accSub(backPaidAmount , oldBackPaidAmount);
	   	   
	   	   // 先减寄付金额
	   	   var newPrepaidAmount = Utils.accSub(prepaidAmount, subBackPaidAmount);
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
					total = Utils.accAdd(total,insurance);
				}
			}
		}
		
		// 费用列表中的金额
		records = dsWayBillFee.dataList();
		if(records && records.length > 0) {
			for(var i in records) {
				var amount = records[i].amount;
				if(amount) {
					total = Utils.accAdd(total,amount);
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
