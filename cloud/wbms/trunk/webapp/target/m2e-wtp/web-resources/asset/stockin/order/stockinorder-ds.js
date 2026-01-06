/**
 * Title: 入库订单模板导入 数据模板js文件
 * Author: arvin.yang 
 * Date: 2015-05-08
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	
	// 定义数据集对象
	var DataSet = {};
	
	var goodstypeFldCfg =[{ name: 'goodsTypeId', type: 'N', visible:false},
					      { name: 'goodsTypeCode', type: 'S'},
					      { name: 'goodsTypeName', type: 'S'}];
	DataSet.goodstypeDs = jslet.data.createDataset('goodstypeDs', goodstypeFldCfg, {keyField: 'goodsTypeId', codeField: 'goodsTypeCode', nameField: 'goodsTypeName', autoRefreshHostDataset:true});
	
	//包装类型数据源
	var packageTypeFldCfg =[{ name: 'packageTypeId', type: 'N', visible:false},
					        { name: 'packageTypeCode', type: 'S'},
					        { name: 'packageTypeName', type: 'S'},
					        { name: 'length', type: 'N'},
					        { name: 'width', type: 'N'},
					        { name: 'height', type: 'N'}];
	DataSet.packageTypeDs = jslet.data.createDataset('packageTypeDs', packageTypeFldCfg, {keyField: 'packageTypeId', codeField: 'packageTypeCode', nameField: 'packageTypeName', autoRefreshHostDataset:true});

	//货主信息
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:5 },
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10},
	                     { name: 'tenantId', type: 'N' , visible:false},
	                     { name: 'branchCode', type: 'N' , visible:false},
	                     { name: 'receiptPlace', type: 'S' , visible:false},
	                     { name: 'contactTel', type: 'S' , visible:false},
	                     { name: 'contactor', type: 'S' , visible:false},
	                     { name: 'customerShortName', type: 'S', length: 60, displayWidth:10,visible:false}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	
	
	//业务员
	var salesFldCfg =[{ name: 'staffId', type: 'N', length: 11, displayWidth:10, visible:false},
	                  { name: 'staffCode', type: 'S', length: 30, displayWidth:5 },
	                  { name: 'staffName', type: 'S', length: 60, displayWidth:10},
	                  { name: 'tenantId', type: 'N' , visible:false},
	                  { name: 'state', type: 'N' , visible:false},
	                  { name: 'branchCode', type: 'N' , visible:false}];
	DataSet.dsSales = jslet.data.createDataset('dsSales', salesFldCfg, {keyField: 'staffId', codeField: 'staffCode', nameField: 'staffName', autoRefreshHostDataset:true});
	
	//用户信息
	var userFldCfg =[{ name: 'userId', type: 'N', length: 30, displayWidth:10},
	                 { name: 'staffId', type: 'N', length: 30, displayWidth:5 ,visible:false},
	                 { name: 'userId', type: 'N', length: 30, displayWidth:5 },
	                 { name: 'userName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsUser = jslet.data.createDataset('dsUser', userFldCfg, {keyField: 'userId', codeField: 'userId', nameField: 'userName', autoRefreshHostDataset:true});
	
	//计费方式
	DataSet.dsChargeMode = jslet.data.createEnumDataset('dsChargeMode',{'1':'标准计费','2':'指定计费'});
	
	
	var imgFldCfg =[{ name: 'img', type: 'S', length: 30, displayWidth:10}];
	DataSet.imgDs= jslet.data.createDataset('imgDs',imgFldCfg);
	                 
	                 
	//订单主页下面的表格配置  货物信息列表（按类别）
	var goodsClassFldCfg = [
	    { name: 'detailAction',  type: 'S', length: 15, label: '操作', fixedValue: '<span class ="tbl-cell-event" >明细</span>', displayWidth: 4, alignment:"center", readOnly: true,  urlExpr: '"javascript:rowDetailAction(\'" +[barCode] + "\')"',urlTarget:'_self'},
	    { name: 'imgUrl', type: 'S', length: 12, label: '图片链接',visible:false , aggraded: true, readOnly: true},
	    { name: 'img',  type: 'S', length: 15, label: '图片', displayWidth: 5, alignment:"center", readOnly: true},
	    { name: 'barCode', type: 'S', length: 12, label: '货号',visible:true , aggraded: true, readOnly: true},
	    { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false ,readOnly: true},
	    { name: 'orderId',  type: 'N',  length: 2, label: '出货订单id',visible:false ,readOnly: true},
	    { name: 'goodsId',  type: 'N',  length: 40, label: '货物id',visible:false,readOnly: true},
	    { name: 'goodsCode', type: 'S', label: '货物编码', displayWidth: 10,readOnly: true ,readOnly: true},
	    { name: 'goodsName', type: 'S', label: '货物名称', displayWidth: 15, readOnly: true},
	    { name: 'packageTypeId', type: 'N', label:'包装', displayWidth: 10 ,readOnly: true ,lookup: {dataset: 'packageTypeDs'}},
	    { name: 'unitWeight', type: 'N', label: '重量(kg)', displayWidth: 10 ,readOnly: true, visible: false,scale: 2},
	    { name: 'brand', type: 'S', label: '品牌', displayWidth:10 , readOnly: true},
	    { name: 'supplierName', type: 'S', label: '供应商', displayWidth:15 , readOnly: true},
	    { name: 'totalQuantity', type: 'N', length: 40, label: '数量', displayWidth: 10,defaultValue:1 ,aggraded: true, readOnly: true},
	    { name: 'goodsTypeId', type: 'N', label: '类型', displayWidth: 10 ,readOnly: true ,lookup: {dataset: 'goodstypeDs'}},
	    { name: 'goodsCode', type: 'S', label: '条码', displayWidth: 10,readOnly: true,visible : false},
	    { name: 'branchCode', type: 'S', label: '所属仓库', displayWidth:10, visible: false},
	    { name: 'unitVolume', type: 'S', label: '单件体积(m³)', displayWidth: 10, visible: false,scale: 2},
	    { name: 'customerId', type: 'S', label:'所属客户', displayWidth: 10, visible: false},
	    { name: 'remark', type: 'S', label: '备注', displayWidth: 10, visible: false}
	]; 
	DataSet.dsGoodsList= jslet.data.createDataset('dsGoodsList',goodsClassFldCfg);
	
	var commandCellRenderForImg = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("img");
				detail.onclick=function(){
					window.setTimeout(function(){
						previewImage(0); //0 指代货物信息列表
					},1)
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
			},
			refreshCell: function(cellPanel, colCfg, recNo){
				var imgUrl = DataSet.dsGoodsList.getFieldValue('imgUrl');
				if(imgUrl){
					$(cellPanel.firstChild).find("img:last").css({"visibility": "visible", "width": "35px", "height": "35px"}).attr('src', imgUrl);
					
				}else{
					$(cellPanel.firstChild).find("img:last").css({"visibility": "hidden"});
				}
			}
	};
	
	orderGoodsCfgForStockIn = { type: "DBTable", dataset: "dsGoodsList", onlySpecifiedCol: true, rowHeight: 40,readOnly: false,
		columns: [

		    { field: 'detailAction'},
			{ field: 'img', cellRender: commandCellRenderForImg, width: 80, label: '图片'},

			{ field: 'barCode'},
	    	{ field: 'goodsCode'},
	    	{ field: 'goodsName'},
	    	{ field: 'packageTypeId'},
	    	{ field: 'brand'},
	    	{ field: 'supplierName'},

	    	{ field: 'totalQuantity'},
	    	{ field: 'goodsTypeId'},
          ]
		};
	
	//展开功能的货物明细信息
	var goodsDetailFidCfg = [
	    { name: 'packageTypeId', type: 'N', label:'包装', displayWidth: 10 ,readOnly: false ,lookup: {dataset: 'packageTypeDs'}, visible: false},
	    { name: 'goodsCode', type: 'S', label: '货物编码', displayWidth: 10,readOnly: true , aggraded: true},
	    { name: 'barCode', type: 'S', length: 12, label: '货号',visible:false , aggraded: true, readOnly: true},
	    { name: 'ext1', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext2', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext3', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext4', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext5', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext6', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext7', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext8', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext9', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext10', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'quantity', type: 'N', length: 40, label: '数量', displayWidth: 10 , readOnly: false, aggraded: true , displayOrder : 100},
	];
	DataSet.dsGoodsDetail = jslet.data.createDataset('dsGoodsDetail',goodsDetailFidCfg);
	
	//订单入库前的的提示清单显示配置
	var goodsTblFldCfg = [
  	    { name: 'imgUrl', type: 'S', length: 12, label: '图片链接',visible:false , aggraded: true, readOnly: true, defaultValue:'viewsonic.jpg'},
//	    { name: 'img',  type: 'S', length: 15, label: '图片', formula: '"<img style=\'width:35px;height:35px\' src=\'" +[imgUrl]+ "\'></img>"', displayWidth: 5, alignment:"center", readOnly: true},
  	    { name: 'img', type: 'S', length: 12, label: '图片', readOnly: true},
  	    
  	    { name: 'barCode', type: 'S', length: 12, label: '货号',visible:true ,readOnly: true},
  	    { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false ,readOnly: true},
  	    { name: 'orderId',  type: 'N',  length: 2, label: '出货订单id',visible:false ,readOnly: true},
  	    { name: 'goodsId',  type: 'N',  length: 40, label: '货物id',visible:false,readOnly: true},
  	    { name: 'goodsCode', type: 'S', label: '货物编码', displayWidth: 10,readOnly: true ,readOnly: true},
  	    { name: 'goodsName', type: 'S', label: '货物名称', displayWidth: 10, readOnly: true},
  	    { name: 'ext1', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext2', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext3', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext4', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext5', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext6', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext7', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext8', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext9', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
	    { name: 'ext10', type: 'S', label: '属性', displayWidth: 10,readOnly: true ,visible: false},
  	    { name: 'packageTypeId', type: 'N', label:'包装', displayWidth: 10 ,readOnly: true ,lookup: {dataset: 'packageTypeDs'}},
  	    { name: 'unitWeight', type: 'N', label: '重量(kg)', displayWidth: 10 ,readOnly: true, visible: false,scale: 2},
  	    { name: 'brand', type: 'S', label: '品牌', displayWidth:10 , readOnly: true},
  	    { name: 'supplierName', type: 'S', label: '供应商', displayWidth:10 , readOnly: true},
  	    { name: 'quantity', type: 'N',length: 11, label: '数量', displayWidth: 10,defaultValue:1 , aggraded: true,  readOnly: false},
  	    { name: 'goodsTypeId', type: 'N', label: '类型', displayWidth: 10 ,readOnly: true ,lookup: {dataset: 'goodstypeDs'}, visible:false},
  	    { name: 'goodsTypeName', type: 'S', label: '类型', displayWidth: 10 ,readOnly: true,visible:false},
  	    { name: 'properties', type:'S',label:'货物属性',required:false,displayWidth:16,readOnly: true,visible:false},
  	    { name: 'goodsCode', type: 'S', label: '条码', displayWidth: 10,readOnly: true,visible : false},
  	    { name: 'branchCode', type: 'S', label: '所属仓库', displayWidth:10, visible: false},
  	    { name: 'unitVolume', type: 'S', label: '单件体积(m³)', displayWidth: 10, visible: false},
  	    { name: 'customerId', type: 'S', label:'所属客户', displayWidth: 10, visible: false},
  	    { name: 'remark', type: 'S', label: '备注', displayWidth: 10, visible: false},
  	    { name: 'deleteAction',  type: 'S', displayOrder : 100 , length: 15, label: '操作', fixedValue: '<span class ="tbl-cell-event" >删除</span>', displayWidth: 4, alignment:"center", readOnly: true,  urlExpr: '"javascript:rowDeleteAction(\'" +[goodsId] + "\')"',urlTarget:'_self'}
	];
	DataSet.dsStockInOrderList = jslet.data.createDataset('dsStockInOrderList',goodsTblFldCfg);
	var commandCellRenderForImgByStockInOrder = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("img");
				detail.onclick=function(){
					window.setTimeout(function(){
						previewImage(1);//1 指代提交订单的清单列表
					},1)
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
			},
			refreshCell: function(cellPanel, colCfg, recNo){
				var imgUrl = DataSet.dsStockInOrderList.getFieldValue('imgUrl');
				if(imgUrl){
					$(cellPanel.firstChild).find("img:last").css({"visibility": "visible", "width": "35px", "height": "35px"}).attr('src', imgUrl);
					
				}else{
					$(cellPanel.firstChild).find("img:last").css({"visibility": "hidden"});
				}
			}
	};
	    
	orderGoodsCfgForStockInOrderList = { type: "DBTable", dataset: "dsStockInOrderList", onlySpecifiedCol: true, rowHeight: 40, readOnly: false,
		columns: [

			{ field: 'img', cellRender: commandCellRenderForImgByStockInOrder, width: 80, label: '图片'},

			{ field: 'barCode'},
	    	{ field: 'goodsCode'},
	    	{ field: 'goodsName'},
	    	{ field: 'packageTypeId'},
	    	{ field: 'brand'},
	    	{ field: 'supplierName'},
	    	
	    	{ field: 'ext1'},
	    	{ field: 'ext2'},
	    	{ field: 'ext3'},
	    	{ field: 'ext4'},
	    	{ field: 'ext5'},
	    	{ field: 'ext6'},
	    	{ field: 'ext7'},
	    	{ field: 'ext8'},
	    	{ field: 'ext9'},
	    	{ field: 'ext10'},
	    	
	    	{ field: 'quantity'},
	    	{ field: 'deleteAction'},
          ]
		};
	
	//订单主表信息 订单主页头部展示的货主，地址，预计到达时间的信息配置
	var stockInOrderFldCfg = [
	    { name: 'orderId', type: 'N', length: 11, label: '订单', displayWidth: 12},
	    { name: 'barCode', type: 'S', length: 12, label: '货号',visible:false ,readOnly: false},
	    { name: 'goodsName', type: 'S', label: '货物名称', displayWidth: 10},
	    { name: 'tenantId', type: 'N', length: 11, label: '租户ID', displayWidth: 12, visible: false},
	    { name: 'orderCode', type: 'S', length: 50, label: '订单编号', displayWidth: 12 , readOnly:true },
	    { name: 'branchCode', type: 'S', length: 30, label: '所属仓库', displayWidth: 12},
	    { name: 'contactor', type: 'S', length: 50, label: '联系人', displayWidth: 12},
	    { name: 'contactTel', type: 'S', length: 20, label: '联系电话', displayWidth: 12, regularExpr:/^[0-9\(\),/|\-]{0,30}$/, regularMessage:'电话号码格式不正确'},
	    { name: 'arrivingTime', type: 'D', length: 36, label: '预到时间',required: true , displayWidth: 12 ,displayFormat:'yyyy-MM-dd hh:mm:ss',},
	    { name: 'remark', type: 'S', length: 100, label: '备注', displayWidth: 12},
	    { name: 'customerId', type: 'S', length: 11, label: '货主名称', required: true, displayWidth: 12,
	    	lookupParam:{ returnFieldMap:{customerName: 'customerName'}},
			lookupSource : "dsCustomer",
			editControl:  {"type": "DBAutoComplete","onGetFilterField":"doGetCustomerFilterField"}
	    },
	    
	    
	    
	    { name: 'customerName', type: 'S', length: 30, label: '货主名称', required: false, displayWidth: 12},
	    { name: 'orderDate', type: 'D', length: 50, label: '下单时间', required: true ,displayFormat:'yyyy-MM-dd hh:mm:ss',displayWidth: 30},
		{ name: 'chargeMode', type: 'S', length: 11, required: true, label: '计费方式', displayWidth: 12, lookup: {dataset:"dsChargeMode"}, defaultValue:'1'},
		{ name: 'pickUp', type: 'N', length: 1, label: '上门取货', displayWidth: 12 , trueValue:1, falseValue:0},
		{ name: 'totalVolume', type: 'N', length: 8, label: '总体积(M3)', displayWidth: 12 , trueValue:1, falseValue:0 , visible: false,scale: 2},
		{ name: 'totalQuantity', type: 'N', length: 11, label: '总数量', displayWidth: 12 , trueValue:1, falseValue:0 , visible: false},
		{ name: 'pickUpAddress', type: 'S', length: 50, label: '取货地址', displayWidth: 12, readOnly:false},
		{ name: 'sales', type: 'S', length: 45, label: '业务员',required: false, displayWidth: 12 , lookup: {dataset:"dsSales"}, editControl: "DBAutoComplete"},
		{ name: 'goods', type: 'V', label: '货物信息列表', subDataset: DataSet.dsStockInOrderList,readOnly:true}
	];
	DataSet.dsStockInOrder = jslet.data.createDataset('dsStockInOrder',stockInOrderFldCfg);
	
	//展开功能
	window.rowDetailAction = function(barCode) {
		DataSet.showPage(barCode);
	};
	//删除功能
	window.rowDeleteAction = function(goodsId) {
		DataSet.deleteRow(goodsId);
	};
	//图片预览
	window.previewImage = function(flag) {
		DataSet.previewImage(flag);
	};
	//定位功能
	fldCfg = [
  	    { name: 'barCode', type: 'S', length: 12, label: '货号',visible:false ,readOnly: false},
  	    { name: 'goodsName', type: 'S', label: '货物名称', displayWidth: 10}
	];
	DataSet.dsStockInOrderLocal = jslet.data.createDataset('dsStockInOrderLocal',fldCfg);
	
	module.exports = DataSet;
});