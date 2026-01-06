/**
 * Title: add waybill dataset
 * Author: Terry.Zhong
 * Date: 2015-05-05
 * */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	var Cache = require("common").bizcache;
	// 定义数据集对象
	var DataSet = {};	
//	boCode: "od_order"
//		configId: 3001
//		fieldCode: "orderNo"
//		fieldName: "订单编号"

	// 面单属性设置数据集
	var SetFldCfg =[{ name: 'configId', type: 'N', length: 30, displayWidth: 10,label: '项目设置id',visible:false},
	                { name: 'navigateId', type: 'N', length: 30, displayWidth: 10,label: '项目id',visible:false},
	                { name: 'fieldName', type: 'S', length: 30, displayWidth: 10,label: '项目名称'},
	                { name: 'trackable', type: 'B', length: 30, displayWidth: 10,label: '可跟踪属性',trueValue:1,falseValue:0},
	                { name: 'navigational', type: 'B', length: 30, displayWidth: 10,label: '可导航属性',trueValue:1,falseValue:0}
	];
	DataSet.doSet = jslet.data.createDataset('doSet', SetFldCfg);
	
	//手续费 
	var feeFldCfg =[{ name: 'feeid', type: 'N', length: 30, displayWidth: 10,label: '手续费id',visible:false},
	                { name: 'tenantid', type: 'N', length: 30, displayWidth: 10,label: '租户id',visible:false},
	                { name: 'branchcode', type: 'S', length: 30, displayWidth: 10,label: '财务中心',visible:false},
	                { name: 'feecode', type: 'S', length: 30, displayWidth: 10,label: '手续费编码',visible:false},
	                { name: 'rate', type: 'N', length: 30, displayWidth: 10,label: '费率'},
	                { name: 'feename', type: 'S', length: 30, displayWidth: 10,label: '手续费名称',visible:false}
	];
	DataSet.feeDs = jslet.data.createDataset('feeDs', feeFldCfg);
	
	
	// 回单备注的下拉数据集
	var backBillRemarkFldCfg =[{ name: 'name', type: 'S', length: 30, displayWidth: 10}];
	DataSet.dsBackBillRemark = jslet.data.createDataset('dsBackBillRemark', backBillRemarkFldCfg, {keyField: 'name', codeField: 'name', nameField: 'name', autoRefreshHostDataset:true});
	var data = [{name: '无需回单'},{name: '传真清单'},{name: '随货清单'},{name: '签收运单'}];
	DataSet.dsBackBillRemark.dataList(data);
	
	//付款方式
	DataSet.settlementTypeDs = jslet.data.createEnumDataset('settlementTypeDs','1:到付, 2:寄付');
	
	
	// 普通
	DataSet.headerHtml = 'fields:[{field:"orderNo"}]';
	
	// 普通--two
	DataSet.headertwoHtml = 'fields:[{field:"customerOrderNo"},{field:"receiverDestination"},{field:"dispatchBranch"},{field:"createTime"}]';
	
	// 寄件客户
	DataSet.senderCustomHtml = 'fields:[{field:"senderCustomer"},{field:"senderTel"},{field:"senderAddress"}]';
	
	// 收件客户--第一行
	DataSet.receiverCustomHtml = 'fields:[{field:"receiverCustomer"},{field:"receiverTel"}]';
	
	// 收件客户--第二行
	DataSet.receiverCustomtwoHtml = 'fields:[{field:"receiverProvince"},{field:"receiverCity"},{field:"receiverDistrict"},{field:"receiverStreet"}]';
	
	// 收件客户--第二行
	DataSet.receiverCustomthreeHtml = 'fields:[{field:"receiverAddress"}]';
	
	//货物
	DataSet.goodHtml = 'fields:[{field:"goodsName"},{field:"goodsTypeId"},{field:"totalWeight"},{field:"totalQuantity"},{field:"transportTypeId"},{field:"orderDetailNo"},{field:"backBillNo"},{field:"backBillRemark"}]';
			
	// 费用
	DataSet.feeHtml = 'fields:[{field:"totalFreight"},{field:"freightCurrencyId"},{field:"paymentGoods"},{field:"paymentCurrencyId"},{field:"payMethod"},{field:"totalGoodsValue"},{field:"totalPremium"}]';
				
	// 备注
	DataSet.remarkHtml = 'fields:[{field:"comments"}]';
		
	module.exports = DataSet;
});