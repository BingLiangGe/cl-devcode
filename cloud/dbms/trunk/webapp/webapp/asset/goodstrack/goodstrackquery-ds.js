/*
 * Title: 到件监控
 * Author: hardy.cui
 * Date: 2015-08-25
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	var Cache = require("bizcommon").bizcache,
		AreaDs =require("area-common-ds");
	
	var provinceDs = AreaDs.provinceDs,
		cityDs = AreaDs.cityDs,
		districtDs = AreaDs.districtDs;
	// 定义数据集对象
	var DataSet = {};
	// 数据集字段对象
	var tabFldCfg = [];
	//缓存中的数据
	var fldCfg = [];
	//客户数据集
	fldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10},
	         { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', fldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
	Cache.queryData("pub_customer").done(function(data){
		if(data){
    		DataSet.dsCustomer.dataList(data);
    	}
	});
	//网点信息数据集
	fldCfg = [{ name: 'branchCode', type: 'S', displayWidth: 10,length: 30},
	          { name: 'branchName', type: 'S', displayWidth: 10, length: 30}];
	DataSet.dsBranch = jslet.data.createDataset('dsBranch', fldCfg, {keyField : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset:true});
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
		}
	});
	//目的地
	fldCfg =[{ name: 'destinationCode', type: 'S', length: 30, displayWidth:10},
	         { name: 'destinationName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsDestination = jslet.data.createDataset('dsDestination', fldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
	Cache.queryData("view_destination").done(function(data){
		if(data){
    		DataSet.dsDestination.dataList(data);
    	}
	});
	//货物名称数据集
	fldCfg = [{name: 'goodsId',type: 'N', displayWidth: 10,length: 10},
	          {name: 'goodsName',type: 'S', displayWidth: 10,length: 30}];
	DataSet.dsGoods = jslet.data.createDataset('dsGoods', fldCfg, {keyField : 'goodsId',codeField : 'goodsName',nameField : 'goodsName',autoRefreshHostDataset:true});
	Cache.queryData("d_pub_goods").done(function(data){
		if(data){
			DataSet.dsGoods.dataList(data);
		}
	});
	//货物类型数据集
	fldCfg = [{name: 'goodsTypeId',type: 'N', displayWidth: 10,length: 10},
	          {name: 'goodsTypeName',type: 'S', displayWidth: 10,length: 30}];
	DataSet.dsGoodsType = jslet.data.createDataset('dsGoodsType', fldCfg, {keyField : 'goodsTypeId',codeField : 'goodsTypeName',nameField : 'goodsTypeName',autoRefreshHostDataset:true});
	Cache.queryData("d_pub_goodstype").done(function(data){
		if(data){
			DataSet.dsGoodsType.dataList(data);
		}
	});
	//运输类型数据集
	fldCfg = [{name: 'transportTypeId',type: 'N', displayWidth: 10,length: 10},
	          {name: 'transportTypeName',type: 'S', displayWidth: 10,length: 30}];
	DataSet.dsTransportType = jslet.data.createDataset('dsTransportType', fldCfg, {keyField : 'transportTypeId',codeField : 'transportTypeName',nameField : 'transportTypeName',autoRefreshHostDataset:true});
	Cache.queryData("pub_transporttype").done(function(data){
		if(data){
			DataSet.dsTransportType.dataList(data);
		}
	});
	//订单状态
	DataSet.dsState = jslet.data.createEnumDataset('dsState',
				'1:下单,2:已分捡,3:已收货,4:已到件,5:配送中,6:派件中,7:问题件,8:留仓件,9:已签收,10:已取消,11:退件');
	//  扫描类型枚举
	DataSet.dsScanType = jslet.data.createEnumDataset('dsScanType',
	    		'01:收件扫描,02:发件扫描,03:到件扫描,04:派件扫描,05:装袋扫描,06:拆袋扫描,' + 
	    		'07:问题件扫描,08:签收扫描,09:货件留仓扫描,10:一票多件扫描,11:到件确认扫描 ,12:发件确认扫描,'+
	            '13:退件发件扫描,14:退件到件扫描,15:货单发件扫描,16:货件到件扫描');

	// 1. 跟踪信息查询数据集配置
	tabFldCfg = [{name: 'orderNo',label: '订单编号',type: 'S',length: 20,displayWidth: 15},
	             {name: 'senderCustomerId', label: '客户名称', type: 'S', length: 10, displayWidth: 15,lookup:{dataset:'dsCustomer'}},
	             {name: 'senderTel', label: '寄件人电话', type: 'S', length: 20, displayWidth: 10},
	             {name: 'senderAddress', label: '寄件人详细地址', type: 'S', length: 50, displayWidth: 20},
	             {name: 'receiverDestination', label: '目的地', type: 'S', length: 20, displayWidth: 10,lookup: {dataset:'dsDestination'}},
	             {name: 'dispatchBranch', label: '派件网点', type: 'S', length: 10, displayWidth: 10,lookup: {dataset:'dsBranch'}},
	             {name: 'receiverCustomerId', label: '收件人', type: 'S', length: 10, displayWidth: 10,lookup:{dataset:'dsCustomer'}},
	             {name: 'receiverTel', label: '收件人电话', type: 'S', length: 20, displayWidth: 10},
	             {name: 'receiverProvince', label: '收件人省份', type: 'S', length: 10, displayWidth: 10,lookup: {dataset:'provinceDs'}},
	             {name: 'receiverCity', label: '收件人城市', type: 'S', length: 10, displayWidth: 10,lookup: {dataset:'cityDs'}},
	             {name: 'receiverDistrict', label: '收件人区县', type: 'S', length: 10, displayWidth: 10,lookup: {dataset:'districtDs'}},
	             {name: 'receiverStreet', label: '收件人街道', type: 'S', length: 10, displayWidth: 10},
	             {name: 'receiverAddress', label: '收件人详细地址', type: 'S', length: 50, displayWidth: 20},
	             {name: 'goodsId', label: '货物名称', type: 'S', length: 10, displayWidth: 10,lookup: {dataset:'dsGoods'}},
	             {name: 'goodsTypeId', label: '货物类型', type: 'S', length: 10, displayWidth: 10,lookup: {dataset:'dsGoodsType'}},
	             {name: 'totalWeight', label: '重量', type: 'S', length: 10, displayWidth: 10},
	             {name: 'totalQuantity', label: '件数', type: 'S', length: 10, displayWidth: 10},
	             {name: 'transportTypeId', label: '运输类型', type: 'S', length: 10, displayWidth: 10,lookup: {dataset:'dsTransportType'}},
	             {name: 'state', label: '订单状态', type: 'S', length: 10, displayWidth: 10,lookup: {dataset:'dsState'}},
	             {name: 'customerOrderNo', label: '客户订单号', type: 'S', length: 10, displayWidth: 10},
	             {name: 'orderTime', label: '订单时间', type: 'D', length: 10, displayWidth: 15,displayFormat:'yyyy-MM-dd hh:mm:ss'},
	             {name: 'comments', label: '备注', type: 'S', length: 50, displayWidth: 15}
				];
	DataSet.dsGoodStrackQuery = jslet.data.createDataset('dsGoodStrackQuery', tabFldCfg, {autoRefreshHostDataset: false});
	
	//订单状态数据集
	tabFldCfg = [{name: 'orderNo', label: '订单编号',type: 'S', length: 20, displayWidth: 15},
	             {name: 'scanDate', label: '扫描日期',type: 'D', length: 10, displayWidth: 15,displayFormat:'yyyy-MM-dd hh:mm:ss'},
	             {name: 'state', label: '当前状态',type: 'S', length: 50, displayWidth: 20}];
	DataSet.dsOrderState = jslet.data.createDataset('dsOrderState',tabFldCfg, {autoRefreshHostDataset: false});
	
	//订单状态操作列
	var commandCellRender = {
			createCell: function(otd, colCfg){
				var oDiv = document.createElement('div');
				var detail = document.createElement('a');
				detail.innerHTML='详情';
				detail.href = 'javascript:void(0);';
				detail.onclick=function(){
					window.setTimeout(function(){window.showDialog()},1);
				}
				oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
			} 
	};
	orderStateTblCfg = { type: "DBTable", dataset: "dsOrderState",onlySpecifiedCol: true,readOnly:true,seqColHeader:'序号',
			columns: [
			          {field: "orderNo"},
			          {field: "scanDate"},
			          {field: "state"},
			          {cellRender: commandCellRender,width:100,label:'操作',displayOrder:'4'},
			]
	};
	tabFldCfg = [{name: 'scanDate', label: '扫描时间',type: 'D', length: 20, displayWidth: 15,displayFormat:'yyyy-MM-dd hh:mm:ss'},
	             {name: 'state', label: '订单状态',type: 'S', length: 50, displayWidth: 30}];
	DataSet.dsOrderStateDetail = jslet.data.createDataset('dsOrderStateDetail', tabFldCfg, {autoRefreshHostDataset: false});
	// 查询条件
	tabFldCfg = [{ name: 'orderNo', type: 'S', length: 100, label: '订单编号',rows: 5, displayWidth: 10, editControl:'DBTextArea'}];
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', tabFldCfg, {autoRefreshHostDataset: false});
	
	module.exports = DataSet;
});