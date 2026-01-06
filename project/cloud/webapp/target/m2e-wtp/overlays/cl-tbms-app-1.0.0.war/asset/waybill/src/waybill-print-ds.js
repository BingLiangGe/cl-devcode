define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	
	// 定义数据集对象
	var DataSet = {};
	
	// 数据类型下拉框数据集
	DataSet.dsTemplateEnum = jslet.data.createEnumDataset('dsTemplateEnum','1:模版1,2:模版2,3:模版3');
	
	DataSet.dsCustomerEnum = jslet.data.createEnumDataset('dsCustomerEnum','1:客户1,2:客户2,3:客户3');
	
	var fldCfg = [{ name: 'template', type: 'S', length: 4,label: '模版',lookup: {dataset:"dsTemplateEnum"}, required:false, nullText:'(空)'},
	              { name: 'customer', type: 'S', length: 4,label: '客户',lookup: {dataset:"dsCustomerEnum"}, required:false, nullText:'(空)'}];
	
	DataSet.dsOption = jslet.data.createDataset('dsOption', fldCfg);
	// 定义列的表头属性
	fldCfg = [
		{ name: 'wayBillNo', type: 'S', label: '运单号', displayWidth: 20, required: false },
		{ name: 'orderNo', type: 'S', label: '订单号', displayWidth: 20, required: false },
		{ name: 'senderBranch', type: 'S', label: '寄件网点', displayWidth: 20, required: false },
		{ name: 'senderCustomerName', type: 'S', label: '寄件客户', displayWidth: 20, required: false },
		{ name: 'pickupUserName', type: 'S', label: '取件人', displayWidth: 20, required: false },
		{ name: 'contactor', type: 'S', label: '寄件联系人', displayWidth: 20, required: false },
		{ name: 'contactTel', type: 'S', label: '寄件联系人电话', displayWidth: 20, required: false },
		{ name: 'pickupAddress', type: 'S', label: '取件地址', displayWidth: 20, required: false },
		{ name: 'createTime', type: 'S', label: '下单时间', displayWidth: 20, required: false },
		{ name: 'receiverBranch', type: 'S', label: '目的网点', displayWidth: 20, required: false },
		{ name: 'currentLoction', type: 'S', label: '当前位置', displayWidth: 20, required: false },
		{ name: 'receiverCustomer', type: 'S', label: '收件客户', displayWidth: 20, required: false },
		{ name: 'receiverCustomerId', type: 'S', label: '收件联系人', displayWidth: 20, required: false },
		{ name: 'receiverTel', type: 'S', label: '收件联系人电话', displayWidth: 20, required: false },
		{ name: 'receiverAddress', type: 'S', label: '收件人地址', displayWidth: 20, required: false },
		{ name: 'goodsPayment', type: 'S', label: '代收货款', displayWidth: 20, required: false },
		{ name: 'receiveFee', type: 'S', label: '接货费', displayWidth: 20, required: false },
		{ name: 'sendFee', type: 'S', label: '送货费', displayWidth: 20, required: false },
		{ name: 'transportType', type: 'S', label: '运输方式', displayWidth: 20, required: false },
		{ name: 'shippingMethodName', type: 'S', label: '送货方式', displayWidth: 20, required: false },
		{ name: 'pickUpMethodName', type: 'S', label: '收货方式', displayWidth: 20, required: false },
		{ name: 'releasEcondItion', type: 'S', label: '放货条件', displayWidth: 20, required: false },
		{ name: 'prepaidAmount', type: 'S', label: '寄付金额', displayWidth: 20, required: false },
		{ name: 'prepaidPaymethod', type: 'S', label: '寄付方式', displayWidth: 20, required: false },
		{ name: 'collectAmount', type: 'S', label: '到付金额', displayWidth: 20, required: false },
		{ name: 'backpaidAmount', type: 'S', label: '回付金额', displayWidth: 20, required: false },
		{ name: 'backBillNo', type: 'S', label: '回单号', displayWidth: 20, required: false },
		{ name: 'backBillRemark', type: 'S', label: '回单备注', displayWidth: 20, required: false },
		{ name: 'smsmobileNo', type: 'S', label: '短信通知', displayWidth: 20, required: false },
		{ name: 'goodsName', type: 'S', label: '货物名称', displayWidth: 20, required: false },
		{ name: 'quanTity', type: 'S', label: '件数', displayWidth: 20, required: false },
		{ name: 'weight', type: 'S', label: '重量（Kg）', displayWidth: 20, required: false },
		{ name: 'volume', type: 'S', label: '体积(M³)', displayWidth: 20, required: false },
		{ name: 'countType', type: 'S', label: '计费方式', displayWidth: 20, required: false },
		{ name: 'packageTypeId', type: 'S', label: '包装类型', displayWidth: 20, required: false },
		{ name: 'goodsValue', type: 'S', label: '货物价值', displayWidth: 20, required: false },
		{ name: 'freight', type: 'S', label: '运费', displayWidth: 20, required: false },
		{ name: 'insurance', type: 'S', label: '保费', displayWidth: 20, required: false },
		{ name: 'transferFee', type: 'S', label: '中转费', displayWidth: 20, required: false },
		{ name: 'remark', type: 'S', label: '备注', displayWidth: 20, required: false },
	];

	// 创建列的数据集
	DataSet.dsWayBillPrint = jslet.data.createDataset('waybill-print', fldCfg);
	
	module.exports = DataSet;
});