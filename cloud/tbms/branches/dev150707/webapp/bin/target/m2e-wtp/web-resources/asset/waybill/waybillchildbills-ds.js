define(function(require,exports,module){
	// 引入jslet包
	var jslet = require('jslet-ui'),
	    BizCache = require('bizcommon').bizcache;
	
	// 定义数据集对象
	var DataSet = {};
	
	//删除
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var dlt = document.createElement("a");
			dlt.innerHTML = '删除';
			dlt.href = 'javascript:void(0);';
			dlt.onclick=function(){
        		DataSet.showConfirmDelete();
            }
			oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            oDiv.appendChild(dlt);
            otd.appendChild(oDiv);
		}
	};
	
	// 模板列表定义
	var fldCfg = [{name : 'templateId',type : 'N',length : 30,label : '模板ID', displayWidth:10},
	              {name : 'orderType',type : 'N',length : 30,label : '模板类型', visible: false}, 
	              {name : 'templateName',type : 'S',length : 30,label : '模板名称', displayWidth:10} 
	]; 
	// 定义模板数据集
   	DataSet.dsPrintTemplate = jslet.data.createDataset('dsPrintTemplate', fldCfg, {keyField : 'templateId', codeField : 'templateId', nameField : 'templateName', autoRefreshHostDataset:true });
   	BizCache.queryData("pub_printtemplate").done(function(data){
   		if(data){
   			DataSet.dsPrintTemplate.dataList(data);
   	    	DataSet.dsPrintTemplate.fixedFilter('([orderType] == "4")');
   	    	DataSet.dsPrintTemplate.filtered(true);
   	    	
   	    	DataSet.dsCriteria.setFieldValue("childBillNo",DataSet.dsPrintTemplate.getFieldValue("templateId"));
   		}
    });
	
	//目的地
	var destinationFldCfg =[{ name: 'destinationName', type: 'S', length: 30},{ name: 'destinationCode', type: 'S', length: 30}];
	DataSet.dsWayBillRd = jslet.data.createDataset('fieldReceiverDestination', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	BizCache.queryData("pub_destination").done(function(data){
		DataSet.dsWayBillRd.dataList(data);
    });
	
	//目的网点
	var receiverBranchFldCfg =[{ name: 'branchName', type: 'S', length: 30},{ name: 'branchCode', type: 'S', length: 30}];
	DataSet.dsWayBillRb = jslet.data.createDataset('fieldReceiverBranch', receiverBranchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	BizCache.queryData("pub_branch").done(function(data){
		DataSet.dsWayBillRb.dataList(data);
    });
	
	//货物类型
	var goodsTypeFldCfg =[{ name: 'goodsTypeId', type: 'N', length: 11},
	                      { name: 'goodsTypeCode', type: 'S', length: 30},
	                      { name: 'goodsTypeName', type: 'S', length: 60}];
	DataSet.dsGoodsType = jslet.data.createDataset('dsGoodsType', goodsTypeFldCfg, {keyField: 'goodsTypeId', codeField: 'goodsTypeCode', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
	BizCache.queryData("pub_goodstype").done(function(data){
		DataSet.dsGoodsType.dataList(data);
    });
	
	//包装类型
	var packageTypeFldCfg =[{ name: 'packageTypeId', type: 'N', length: 11},
	                        { name: 'packageTypeCode', type: 'S', length: 30},
	                        { name: 'packageTypeName', type: 'S', length: 60}];
	DataSet.dsPackageType = jslet.data.createDataset('dsPackageType', packageTypeFldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeCode', nameField: 'packageTypeName', autoRefreshHostDataset:true});
	BizCache.queryData("pub_packagetype").done(function(data){
		DataSet.dsPackageType.dataList(data);
    });
	
	//计费方式
	var calFeeModeFldCfg =[{ name: 'weighingMethodId', type: 'N', length: 11},
	                       { name: 'weighingMethodCode', type: 'S', length: 30},
	                       { name: 'weighingMethodName', type: 'S', length: 60}];
	DataSet.dsCalFeeMode = jslet.data.createDataset('dsCalFeeMode', calFeeModeFldCfg, {keyField: 'weighingMethodId', codeField: 'weighingMethodCode', nameField: 'weighingMethodName', autoRefreshHostDataset:true});
	BizCache.queryData("pub_weighingmethod").done(function(data){
		DataSet.dsCalFeeMode.dataList(data);
    });
	
	//省份
	var provinceFldCfg =[{ name: 'areaCode', type: 'S', length: 30},
	                     { name: 'areaName', type: 'S', length: 60}];
	DataSet.dsProvince = jslet.data.createDataset('dsProvince', provinceFldCfg, {keyField: 'areaCode', codeField: 'areaCode', nameField: 'areaName', autoRefreshHostDataset:true});
	BizCache.queryData("view_province").done(function(data){
		DataSet.dsProvince.dataList(data);
    });
	
	//城市
	var cityFldCfg =[{ name: 'areaCode', type: 'S', length: 30},
	                 { name: 'areaName', type: 'S', length: 60}];
	DataSet.dsCity = jslet.data.createDataset('dsCity', cityFldCfg, {keyField: 'areaCode', codeField: 'areaCode', nameField: 'areaName', autoRefreshHostDataset:true});
	BizCache.queryData("view_city").done(function(data){
		DataSet.dsCity.dataList(data);
    });
	
	// 员工
	var staffFldCfg=[{ name: 'staffId', type: 'N', length: 10},
	                 { name: 'staffCode', type: 'S', length: 30},
			         { name: 'staffName', type: 'S', length: 60}];
	DataSet.dsStaff = jslet.data.createDataset('dsStaff', staffFldCfg, {keyField: 'staffId',codeField: 'staffCode', nameField: 'staffName',  autoRefreshHostDataset: true});
	BizCache.queryData("pub_staff").done(function(data){
		DataSet.dsStaff.dataList(data);
    });
	
	// 支付方式
	var paymethodFldCfg=[{ name: 'payMethodId', type: 'N', length: 10},
	                     { name: 'payMethodCode', type: 'S', length: 30},
			             { name: 'payMethodName', type: 'S', length: 60}];
	DataSet.dsPaymethod = jslet.data.createDataset('dsPaymethod', paymethodFldCfg, {keyField: 'payMethodId',codeField: 'payMethodCode', nameField: 'payMethodName',  autoRefreshHostDataset: true});
	BizCache.queryData("pub_paymethod").done(function(data){
		DataSet.dsPaymethod.dataList(data);
    });
	
	// 运输类型
	var transportTypeFldCfg=[{ name: 'transportTypeId', type: 'N', length: 10},
	                         { name: 'transportTypeCode', type: 'S', length: 30},
			                 { name: 'transportTypeName', type: 'S', length: 60}];
	DataSet.dsTransportType = jslet.data.createDataset('dsTransportType', transportTypeFldCfg, {keyField: 'transportTypeId',codeField: 'transportTypeCode', nameField: 'transportTypeName',  autoRefreshHostDataset: true});
	BizCache.queryData("pub_transporttype").done(function(data){
		DataSet.dsTransportType.dataList(data);
    });
	
	// 送货方式
	var shippingMethodFldCfg = [{ name: 'shippingMethodId', type: 'N', length: 10},
	                            { name: 'shippingMethodCode', type: 'S', length: 30},
			                    { name: 'shippingMethodName', type: 'S', length: 60}];
	DataSet.dsShippingMethod = jslet.data.createDataset('dsShippingMethod', shippingMethodFldCfg, {keyField: 'shippingMethodId',codeField: 'shippingMethodCode', nameField: 'shippingMethodName',  autoRefreshHostDataset: true});
	BizCache.queryData("pub_shippingmethod").done(function(data){
		DataSet.dsShippingMethod.dataList(data);
    });
	
	// 收货方式
	var pickupMethodFldCfg=[{ name: 'pickupMethodId', type: 'N', length: 10},
	                        { name: 'pickupMethodCode', type: 'S', length: 30},
			                { name: 'pickupMethodName', type: 'S', length: 60}];
	DataSet.dsPickupMethod = jslet.data.createDataset('dsPickupMethod', pickupMethodFldCfg, {keyField: 'pickupMethodId',codeField: 'pickupMethodCode', nameField: 'pickupMethodName',  autoRefreshHostDataset: true});
	BizCache.queryData("pub_pickupmethod").done(function(data){
		DataSet.dsPickupMethod.dataList(data);
    });
	
	//查询
	childbillsFldCfg = [
	            		{ name: 'wayBillNo', type: 'S', length: 5000, label: '运单号', displayWidth: 12,editControl:'DBTextArea'},
	            		{ name: 'childBillNo', type: 'S', length: 500, label: '模板选择', displayWidth: 12,lookup: {dataset:"dsPrintTemplate"},required: true},
	            	 	{ name: 'branchCode', type: 'S', length: 50,label: '操作网点', displayWidth: 10,visible:false},
	            	 	{name : 'createTime',type : 'D',label : '发布时间',displayFormat : 'yyyy-MM-dd hh:mm:ss',length : 19, valueStyle: 1}
	];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria',childbillsFldCfg);
	
	//定义列的表头属性
	var childbillsFldCfg = [
		{ name: 'wayBillNo', type: 'S', length: 30, label: '运单号', displayWidth: 10},
		{ name: 'goodsName', type: 'S', length: 60, label: '货物名称', displayWidth: 10},
		{ name: 'childBillNo', type: 'S', length: 30, label: '子单号', displayWidth: 10},
		{ name: 'totalQuantity', type: 'N', length: 11,label: '总件数',displayWidth: 6},
		{ name: 'receiverDestination', type: 'S', length: 30, label: '目的地',lookup: {dataset:"fieldReceiverDestination"}, displayWidth: 6},
		{ name: 'receiverBranch', type: 'S', length: 30,label: '目的网点', lookup: {dataset:"fieldReceiverBranch"}, displayWidth: 10},
		{ name: 'receiver', type: 'S', length: 30, label: '收件人', displayWidth: 8},
		{ name: 'receiverTel', type: 'S', length: 13, label: '收件人电话', displayWidth: 10},
		{ name: 'receiverAddress', type: 'S', length: 200, label: '收件人地址', displayWidth: 15},
		{ name: 'goodsTypeId', type: 'N', length: 13, label: '货物类型',lookup: {dataset:"dsGoodsType"}, displayWidth: 10, visible:false},
		{ name: 'packageTypeId', type: 'N', length: 13, label: '包装类型',lookup: {dataset:"dsPackageType"}, displayWidth: 10, visible:false},
		{ name: 'quantity', type: 'N', length: 13, scale:2, label: '数量', displayWidth: 10, visible:false},
		{ name: 'weight', type: 'N', length: 13, scale:2, label: '重量', displayWidth: 10, visible:false},
		{ name: 'length', type: 'N', length: 13, scale:2, label: '长', displayWidth: 10, visible:false},
		{ name: 'width', type: 'N', length: 13, scale:2, label: '宽', displayWidth: 10, visible:false},
		{ name: 'height', type: 'N', length: 13, scale:2, label: '高', displayWidth: 10, visible:false},
		{ name: 'volume', type: 'N', length: 13, scale:2, label: '体积', displayWidth: 10, visible:false},
		{ name: 'calFeeMode', type: 'N', length: 13, label: '计费方式', lookup: {dataset:"dsCalFeeMode"}, displayWidth: 10, visible:false},
		{ name: 'goodsValue', type: 'N', length: 13, scale:2, label: '货物价值', displayWidth: 10, visible:false},
		{ name: 'freight', type: 'N', length: 13, scale:2, label: '运费', displayWidth: 10, visible:false},
		{ name: 'insurance', type: 'N', length: 13, scale:2, label: '保费', displayWidth: 10, visible:false},
		{ name: 'transferFee', type: 'N', length: 13, scale:2, label: '中转费', displayWidth: 10, visible:false},
		{ name: 'deliveryFee', type: 'N', length: 13, scale:2, label: '派件费', displayWidth: 10, visible:false},
		{ name: 'senderBranch', type: 'S', length: 30, lookup: {dataset:"fieldReceiverBranch"}, visible:false},
		{ name: 'senderCustomer', type: 'S', length: 60, visible:false},
		{ name: 'sender', type: 'S', length: 30, visible:false},
		{ name: 'senderTel', type: 'S', length: 30, visible:false},
		{ name: 'senderProvince', type: 'S', length: 30, lookup: {dataset:"dsProvince"}, visible:false},
		{ name: 'senderCity', type: 'S', length: 30, lookup: {dataset:"dsCity"}, visible:false},
		{ name: 'pickupAddress', type: 'S', length: 60, visible:false},
		{ name: 'pickupUserId', type: 'N', length: 11, lookup: {dataset:"dsStaff"}, visible:false},
		{ name: 'receiverCustomer', type: 'S', length: 60, visible:false},
		{ name: 'receiverProvince', type: 'S', length: 30, lookup: {dataset:"dsProvince"}, visible:false},
		{ name: 'receiverCity', type: 'S', length: 30, lookup: {dataset:"dsCity"}, visible:false},
		{ name: 'prepaidAmount', type: 'N', length: 10, scale:2, visible:false},
		{ name: 'prepaidPayMethod', type: 'N', length: 11, lookup: {dataset:"dsPaymethod"}, visible:false},
		{ name: 'collectAmount', type: 'N', length: 10, scale:2, visible:false},
		{ name: 'backpaidAmount', type: 'N', length: 10, scale:2, visible:false},
		{ name: 'totalAmount', type: 'N', length: 10, scale:2, visible:false},
		{ name: 'transportTypeId', type: 'N', length: 10, lookup: {dataset:"dsTransportType"}, visible:false},
		{ name: 'shippingMethodId', type: 'N', length: 10, lookup: {dataset:"dsShippingMethod"}, visible:false},
		{ name: 'pickupMethodId', type: 'N', length: 10, lookup: {dataset:"dsPickupMethod"}, visible:false},
		{ name: 'goodsPayment', type: 'N', length: 11, scale:2, visible:false},
		{ name: 'releaseCondition', type: 'S', length: 200, visible:false},
		{ name: 'smsMobileNo', type: 'S', length: 11, visible:false},
		{ name: 'backBillNo', type: 'S', length: 30, visible:false},
		{ name: 'backBillRemark', type: 'S', length: 200, visible:false},
		{ name: 'totalWeight', type: 'N', length: 10, scale:2, visible:false},
		{ name: 'totalVolume', type: 'N', length: 10, scale:2, visible:false},
		{ name: 'totalGoodsValue', type: 'N', length: 10, scale:2, visible:false},
		{ name: 'totalFreight', type: 'N', length: 10, scale:2, visible:false},
		{ name: 'otherFee', type: 'N', length: 10, scale:2, visible:false},
		{ name: 'remark', type: 'S', length: 200, visible:false},
		{ name: 'createTime', type: 'D', length: 20, displayFormat:'yyyy-MM-dd hh:mm:ss', visible:false}
	]; 
	DataSet.dswaybillchildbills = jslet.data.createDataset('waybillchildbills',childbillsFldCfg, {autoRefreshHostDataset : false});
	
	// 带有特殊列表格，如编辑图标等
	childFldCfg = { type: "DBTable", dataset: "waybillchildbills", onlySpecifiedCol: true, rowHeight:28,
			columns: [{cellRender: commandCellRender,width:80,label:'操作'},{ field: "wayBillNo" }, { field: "goodsName" },{ field: "childBillNo" }, 
			          { field: "totalQuantity" },{ field: "receiverDestination" }, { field: "receiverBranch" }, 
			          { field: "receiver" }, { field: "receiverTel" }, { field: "receiverAddress" }]
	};
	module.exports = DataSet;
});