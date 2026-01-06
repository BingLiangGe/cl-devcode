/**
 * Title: add waybill dataset
 * Author: Terry.Zhong
 * Date: 2015-05-05
 * */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	var Cache = require("bizcommon").bizcache;
	// 定义数据集对象
	var DataSet = {};
	
	// 回单备注的下拉数据集
	var backBillRemarkFldCfg =[{ name: 'name', type: 'S', length: 30, displayWidth: 10}];
	DataSet.dsBackBillRemark = jslet.data.createDataset('dsBackBillRemark', backBillRemarkFldCfg, {keyField: 'name', codeField: 'name', nameField: 'name', autoRefreshHostDataset:true});
	var data = [{name: '无需回单'},{name: '传真清单'},{name: '随货清单'},{name: '签收运单'}];
	DataSet.dsBackBillRemark.dataList(data);

	// 面单属性设置数据集
	var waybillSetFldCfg =[{ name: 'configId', type: 'N', length: 30, displayWidth: 10,label: '项目设置id',visible:false},	                       
	                       { name: 'fieldName', type: 'S', length: 30, displayWidth: 10,label: '项目名称'},
	                       { name: 'trackable', type: 'B', length: 30, displayWidth: 10,label: '可跟踪属性',trueValue:1,falseValue:0},
	                       { name: 'navigational', type: 'B', length: 30, displayWidth: 10,label: '可导航属性',trueValue:1,falseValue:0}
	];
	DataSet.doSet = jslet.data.createDataset('doSet', waybillSetFldCfg);
	
	// 普通
	DataSet.headerHtml = 'fields:[{field:"waybillNo"},{field:"senderBranch"},{field:"receiverDestination"},{field:"receiverBranch"}]';
	
	// 寄件客户
	DataSet.senderCustomHtml = 'fields:[{field:"senderCustomer"},{field:"senderProvince"},{field:"sender"},{field:"senderCity"},{field:"senderTel"},{field:"pickupAddress"}]';
	
	// 收件客户
	DataSet.receiverCustomHtml = 'fields:[{field:"receiverCustomer"},{field:"receiverProvince"},{field:"receiver"},{field:"receiverCity"},{field:"receiverTel"},{field:"receiverAddress"}]';
	
	// 费用
	DataSet.feeHtml = 'fields:[{field:"prepaidAmount"},{field:"prepaidPayMethod"},{field:"collectAmount"},{field:"backPaidAmount"},{field:"totalAmount"}]';
	
	// 运输方式
	DataSet.transHtml = 'fields:[{field:"transportTypeId"},{field:"shippingMethodId"},{field:"pickupMethodId"},{field:"goodsPayment"}]';
	
	// 放货条件
	DataSet.conditionHtml = 'fields:[{field:"pickupUserId"},{field:"releaseCondition"},{field:"backBillNo"},{field:"backBillRemark"}]';
	
	// 电话号码
	DataSet.phoneHtml = 'fields:[{field:"smsMobileNo"}]';

	// 备注
	DataSet.remarkHtml = 'fields:[{field:"remark"}]';
	
	// 网点参数设置
	var fldCfg = [{ name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
			      { name: 'isFreightCollect',  type: 'N', length: 3, label: '是否到付', displayWidth: 10},
			      { name: 'isPaymentCollect',  type: 'N', length: 3, label: '代收货款', displayWidth: 10},
			      { name: 'paymentCollectLimit',  type: 'N', length: 10, label: '代收额度', displayWidth: 10}
	];
	DataSet.dsBranchSetting = jslet.data.createDataset('dsBranchSetting', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchCode'});
	Cache.queryData("pub_branchsetting").done(function(data){
		DataSet.dsBranchSetting.dataList(data);
    });
	
	// 租户参数设置
	fldCfg = [{ name: 'asChildBill',  type: 'N', length: 3, label: '主单是否作为子单', displayWidth: 10}];
	DataSet.dsTenantSetting = jslet.data.createDataset('dsTenantSetting', fldCfg, {keyField : 'asChildBill',codeField : 'asChildBill',nameField : 'asChildBill'});
	Cache.queryData("pub_tenantsetting").done(function(data){
		DataSet.dsTenantSetting.dataList(data);
    });
	
	// 结算类型
	fldCfg = [{ name: 'settlementTypeId',  type: 'N', length: 11, label: '结算类型ID', displayWidth: 10},
		      { name: 'settlementTypeCode',  type: 'S', length: 30, label: '结算类型Code', displayWidth: 10},
		      { name: 'settlementTypeName',  type: 'S', length: 60, label: '结算类型Name', displayWidth: 10}
	];
	DataSet.dsSettlementType = jslet.data.createDataset('dsSettlementType', fldCfg, {keyField : 'settlementTypeId',codeField : 'settlementTypeCode',nameField : 'settlementTypeName'});
	Cache.queryData("pub_settlementtype").done(function(data){
		DataSet.dsSettlementType.dataList(data);
    });
	
	
	module.exports = DataSet;
});