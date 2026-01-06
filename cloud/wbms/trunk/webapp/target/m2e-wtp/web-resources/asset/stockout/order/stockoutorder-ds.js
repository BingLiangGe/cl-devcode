/**
 * Title: 出库订单 数据模板js文件
 * Author: arvin.yang 
 * Date: 2015-06-13
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	
	// 定义数据集对象
	var DataSet = {};
	
	//货物类型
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
	                     { name: 'branchCode', type: 'N' , visible:false}];
	DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	/**
	 * 客户按编码及名称搜索
	 * 
	 * @param lkds 客户数据集
	 * @param inputValue 输入的字符
	 */
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerCode && 
					data[i].customerCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'customerCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].customerName && 
					data[i].customerName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'customerName';
		}
	};
	window.filterReceiverCustomer = function(lkds, inputValue) {
		var data = lkds ? lkds.dataList() : undefined;
		//1. 首先匹配客户编号
		var isCode = false;
		var count = data.length;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].receiverCode && 
					data[i].receiverCode.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isCode = true;
				break;
			}
		}
		if(isCode){
			return 'receiverCode';
		}
		
		//2. 匹配不到客户编号的情况下，就匹配客户名称
		var isName = false;
		for(var i = 0; i < count; i++){
			if(data[i] && data[i].receiverName && 
					data[i].receiverName.toLowerCase().indexOf(inputValue.toLowerCase()) !== -1){
				isName = true;
				break;
			}
		}
		if(isName){
			return 'receiverName';
		}
	};
	
	//收件客户（客户信息）
	var receiverFldCfg =[{ name: 'receiverId', type: 'N', length: 11 , visible:false},
	                     { name: 'receiverCode', type: 'S', length: 30,displayWidth:5 },
	                     { name: 'receiverName', type: 'S', length: 60 , displayWidth:10 },
	                     { name: 'address', type: 'S' , visible:false},
	                     { name: 'contactorPhone', type: 'S' , visible:false},
	                     { name: 'contactor', type: 'S' , visible:false},
	                     { name: 'customerId', type: 'N', length: 11 , visible:false}];
	DataSet.dsReceiver = jslet.data.createDataset('dsReceiver', receiverFldCfg, {keyField: 'receiverId', codeField: 'receiverCode', nameField: 'receiverName', autoRefreshHostDataset:true});
	
	//用户信息
	var userFldCfg =[{ name: 'userId', type: 'N', length: 30, displayWidth:10},
	                 { name: 'staffId', type: 'N', length: 30, displayWidth:5 ,visible:false},
	                 { name: 'userId', type: 'N', length: 30, displayWidth:5 },
	                 { name: 'userName', type: 'S', length: 30, displayWidth:10}];
	DataSet.dsUser = jslet.data.createDataset('dsUser', userFldCfg, {keyField: 'userId', codeField: 'userId', nameField: 'userName', autoRefreshHostDataset:true});
	
	
	//业务员
	var salesFldCfg =[{ name: 'staffId', type: 'N', length: 11, displayWidth:10, visible:false},
	                  { name: 'staffCode', type: 'S', length: 30, displayWidth:5 },
	                  { name: 'staffName', type: 'S', length: 60, displayWidth:10},
	                  { name: 'tenantId', type: 'N' , visible:false},
	                  { name: 'branchCode', type: 'N' , visible:false}];
	DataSet.dsSales = jslet.data.createDataset('dsSales', salesFldCfg, {keyField: 'staffId', codeField: 'staffCode', nameField: 'staffName', autoRefreshHostDataset:true});
	
	
	//订单主页下面的表格配置  货物信息列表（按类别）
	var goodsClassFldCfg = [
	    { name: 'detailAction',  type: 'S', length: 15, label: '操作', fixedValue: '<span class ="tbl-cell-event" >明细</span>', displayWidth: 4, 
	    	alignment:"center", readOnly: true,  urlExpr: '"javascript:rowDetailAction(\'" +[barCode] + "\',\'" +[goodsCode] + "\')"',urlTarget:'_self'},
	    { name: 'imgUrl', type: 'S', length: 12, label: '图片链接',visible:false , aggraded: true, readOnly: true, defaultValue:'viewsonic.jpg'},
		   
//	    { name: 'img',  type: 'S', length: 15, label: '图片', formula: '"<img  onclick=\'previewImage()\' style=\'width:35px;height:35px\' src=\'" +[imgUrl]+ "\'></img>"', displayWidth: 5, alignment:"center", readOnly: true},
	    { name: 'img', type: 'S', length: 12, label: '图片', readOnly: true},
	    
	    { name: 'barCode', type: 'S', length: 12, label: '货号',visible:true ,readOnly: true},
	    { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false ,readOnly: true},
	    { name: 'orderId',  type: 'N',  length: 2, label: '出货订单id',visible:false ,readOnly: true},
	    { name: 'goodsId',  type: 'N',  length: 40, label: '货物id',visible:false,readOnly: true},
	    { name: 'goodsCode', type: 'S', label: '货物编码', displayWidth: 10,readOnly: true ,readOnly: true},
	    { name: 'goodsName', type: 'S', label: '货物名称', displayWidth: 15, readOnly: true},
	    { name: 'packageTypeId', type: 'N', label:'包装', displayWidth: 10 ,readOnly: true ,lookup: {dataset: 'packageTypeDs'}},
	    { name: 'unitWeight', type: 'N', label: '重量(kg)', displayWidth: 10 ,readOnly: true, visible: false,scale: 2},
	    { name: 'brand', type: 'S', label: '品牌', displayWidth:10 , readOnly: true},
	    { name: 'supplierName', type: 'S', label: '供应商', displayWidth:15 , readOnly: true},
	    { name: 'stockQuantity', type: 'N', length: 40, label: '可用库存', displayWidth: 10,defaultValue:1 ,aggraded: true, readOnly: true},
	    { name: 'totalQuantity', type: 'N', length: 40, label: '下单数量', displayWidth: 10,defaultValue:1 ,aggraded: true, readOnly: true},
	    { name: 'goodsTypeId', type: 'N', label: '类型', displayWidth: 10 ,readOnly: true ,lookup: {dataset: 'goodstypeDs'}},
	    { name: 'goodsCode', type: 'S', label: '条码', displayWidth: 10,readOnly: true,visible : false},
	    { name: 'branchCode', type: 'S', label: '所属仓库', displayWidth:10, visible: false},
	    { name: 'unitVolume', type: 'S', label: '单件体积(M3)', displayWidth: 10, visible: false,scale: 2},
	    { name: 'customerId', type: 'S', label:'所属客户', displayWidth: 10, visible: false},
	    { name: 'remark', type: 'S', label: '备注', displayWidth: 10, visible: false}
	]; 
	DataSet.dsGoodsList= jslet.data.createDataset('dsGoodsList',goodsClassFldCfg);
	// 图片链接列
    var commandCellRenderForImgByGoodsList = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("img");
				detail.onclick=function(){
					window.setTimeout(function(){
						previewImage();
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

    //出库订单
    goodsListTblCfg = { type: "DBTable", dataset: "dsGoodsList", readOnly: false,onlySpecifiedCol: true, rowHeight: 40,
		columns: [
		          	{ field: 'detailAction'},
					{ field: 'img', cellRender: commandCellRenderForImgByGoodsList, width: 80, label: '图片'},

			    	{ field: 'barCode'},
			    	{ field: 'goodsCode'},
			    	{ field: 'goodsName'},
			    	{ field: 'packageTypeId'},
			    	{ field: 'brand'},
			    	{ field: 'supplierName'},

			    	{ field: 'stockQuantity'},
			    	{ field: 'totalQuantity'},
			    	{ field: 'goodsTypeId'},
		          ]
    };
	
	
	//展开功能的货物明细信息
	var goodsDetailFidCfg = [
	    { name: 'goodsCode', type: 'S', label: '货物编码', displayWidth: 10,readOnly: true ,  aggraded: true},
	    { name: 'barCode', type: 'S', length: 12, label: '货号',visible:false ,readOnly: true},
	    { name: 'ext1', type: 'S', label: '属性', displayWidth: 10,readOnly: true , visible: false},
	    { name: 'ext2', type: 'S', label: '属性', displayWidth: 10,readOnly: true , visible: false},
	    { name: 'ext3', type: 'S', label: '属性', displayWidth: 10,readOnly: true , visible: false},
	    { name: 'ext4', type: 'S', label: '属性', displayWidth: 10,readOnly: true , visible: false},
	    { name: 'ext5', type: 'S', label: '属性', displayWidth: 10,readOnly: true , visible: false},
	    { name: 'ext6', type: 'S', label: '属性', displayWidth: 10,readOnly: true , visible: false},
	    { name: 'ext7', type: 'S', label: '属性', displayWidth: 10,readOnly: true , visible: false},
	    { name: 'ext8', type: 'S', label: '属性', displayWidth: 10,readOnly: true , visible: false},
	    { name: 'ext9', type: 'S', label: '属性', displayWidth: 10,readOnly: true , visible: false},
	    { name: 'ext10', type: 'S', label: '属性', displayWidth: 10,readOnly: true , visible: false},
	    { name: 'stockQuantity', type: 'N', length: 40, label: '可用库存', displayWidth: 10,defaultValue:1 ,aggraded: true, readOnly: true , displayOrder : 99},
	    { name: 'quantity', type: 'N', length: 40, label: '下单数量', displayWidth: 10 , readOnly: false, aggraded: true,  displayOrder : 100},
	];
	DataSet.dsGoodsDetail = jslet.data.createDataset('dsGoodsDetail',goodsDetailFidCfg);
	
	//订单入库前的的提示清单显示配置
	var goodsTblFldCfg = [
  	    { name: 'imgUrl', type: 'S', length: 12, label: '图片链接',visible:false , aggraded: true, readOnly: true, defaultValue:'viewsonic.jpg'},
  	    { name: 'img', type: 'S', length: 12, label: '图片', readOnly: true},
  	    { name: 'barCode', type: 'S', length: 12, label: '货号',visible:true ,readOnly: true},
  	    { name: 'tenantId', type: 'N', length: 12, label: '租户id',visible:false ,readOnly: true},
  	    { name: 'orderId',  type: 'N',  length: 2, label: '出货订单id',visible:false ,readOnly: true},
  	    { name: 'goodsId',  type: 'N',  length: 40, label: '货物id',visible:false,readOnly: true},
  	    { name: 'goodsCode', type: 'S', label: '货物编码', displayWidth: 10,readOnly: true ,readOnly: true},
  	    { name: 'goodsName', type: 'S', label: '货物名称', displayWidth: 10, readOnly: true},
  	    { name: 'ext1', type: 'S', label: '属性', displayWidth: 10,readOnly: true, visible: false},
	    { name: 'ext2', type: 'S', label: '属性', displayWidth: 10,readOnly: true, visible: false},
	    { name: 'ext3', type: 'S', label: '属性', displayWidth: 10,readOnly: true, visible: false},
	    { name: 'ext4', type: 'S', label: '属性', displayWidth: 10,readOnly: true, visible: false},
	    { name: 'ext5', type: 'S', label: '属性', displayWidth: 10,readOnly: true, visible: false},
	    { name: 'ext6', type: 'S', label: '属性', displayWidth: 10,readOnly: true, visible: false},
	    { name: 'ext7', type: 'S', label: '属性', displayWidth: 10,readOnly: true, visible: false},
	    { name: 'ext8', type: 'S', label: '属性', displayWidth: 10,readOnly: true, visible: false},
	    { name: 'ext9', type: 'S', label: '属性', displayWidth: 10,readOnly: true, visible: false},
	    { name: 'ext10', type: 'S', label: '属性', displayWidth: 10,readOnly: true, visible: false},
  	    { name: 'packageTypeId', type: 'N', label:'包装', displayWidth: 10 ,readOnly: true ,lookup: {dataset: 'packageTypeDs'}},
  	    { name: 'unitWeight', type: 'N', label: '重量(kg)', displayWidth: 10 ,readOnly: true, visible: false,scale: 2},
  	    { name: 'brand', type: 'S', label: '品牌', displayWidth:10 , readOnly: true},
  	    { name: 'supplierName', type: 'S', label: '供应商', displayWidth:10 , readOnly: true},
  	    { name: 'stockQuantity', type: 'N', length: 40, label: '可用库存', displayWidth: 10,defaultValue:1 ,aggraded: true, readOnly: true},
  	    { name: 'quantity', type: 'N',length: 40, label: '下单数量', displayWidth: 10,defaultValue:1 , readOnly: false},
  	    { name: 'goodsTypeId', type: 'N', label: '类型', displayWidth: 10 ,readOnly: true ,lookup: {dataset: 'goodstypeDs'},visible: false},
  	    { name: 'properties', type:'S',label:'货物属性',required:false,displayWidth:16,readOnly: true,visible:false},
  	    { name: 'goodsCode', type: 'S', label: '条码', displayWidth: 10,readOnly: true,visible : false},
  	    { name: 'branchCode', type: 'S', label: '所属仓库', displayWidth:10, visible: false},
  	    { name: 'unitVolume', type: 'S', label: '单件体积(M3)', displayWidth: 10, visible: false,scale: 2},
  	    { name: 'customerId', type: 'S', label:'所属客户', displayWidth: 10, visible: false},
  	    { name: 'remark', type: 'S', label: '备注', displayWidth: 10, visible: false},
  	    { name: 'deleteAction',  type: 'S', displayOrder : 100 , length: 15, label: '操作', 
  	    	fixedValue: '<span class ="tbl-cell-event" >删除</span>', displayWidth: 4, alignment:"center", readOnly: true,  
  	    	urlExpr: '"javascript:rowDeleteAction(\'" +[goodsId] + "\')"',urlTarget:'_self'}
	];
	DataSet.dsStockOutOrderList = jslet.data.createDataset('dsStockOutOrderList',goodsTblFldCfg);
	
	// 图片链接列
    var commandCellRenderForImg = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var detail = document.createElement("img");
				detail.onclick=function(){
					window.setTimeout(function(){
						previewImage();
					},1)
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(detail);
			},
			refreshCell: function(cellPanel, colCfg, recNo){
				var imgUrl = DataSet.dsStockOutOrderList.getFieldValue('imgUrl');
				if(imgUrl){
					$(cellPanel.firstChild).find("img:last").css({"visibility": "visible", "width": "35px", "height": "35px"}).attr('src', imgUrl);
					
				}else{
					$(cellPanel.firstChild).find("img:last").css({"visibility": "hidden"});
				}
			}
	};

    //出库订单
    stockOutOrderTblCfg = { type: "DBTable", dataset: "dsStockOutOrderList", hasSeqCol: true,readOnly: false,
		 onlySpecifiedCol: false, rowHeight: 40,
		columns: [
					{ field: 'img', cellRender: commandCellRenderForImg, width: 80, label: '图片'},

			    	{ field: 'barCode'},
			    	{ field: 'goodsCode'},
			    	{ field: 'goodsName'},
			    	{ field: 'packageTypeId'},
			    	{ field: 'brand'},
			    	{ field: 'supplierName'},

			    	{ field: 'stockQuantity'},
			    	{ field: 'quantity'},
			    	{ field: 'deleteAction'},
		          ]
    };
    
	
	//订单主表信息 订单主页头部展示的货主，地址等信息配置
	var stockOutOrderFldCfg = [
	    { name: 'orderId', type: 'N', length: 14, label: '订单', displayWidth: 12},
	    { name: 'tenantId', type: 'N', length: 11, label: '租户ID', displayWidth: 12, visible: false},
	    { name: 'orderCode', type: 'S', length: 50, label: '订单号', displayWidth: 12 , readOnly:true },
	    { name: 'branchCode', type: 'S', length: 30, label: '所属仓库', displayWidth: 12},
	    { name: 'customerId', type: 'S', length: 11, label: '货主名称', required: true, displayWidth: 12, 
	    	lookupParam:{ returnFieldMap:{customerName: 'customerName'}},
			lookupSource : "dsCustomer",
			editControl: "DBAutoComplete"
	    },
	    { name: 'customerName', type: 'S', length: 100, label: '货主名称', required: false, displayWidth: 12},
	    { name: 'receiverId', type: 'S', length: 11, label: '客户名称', required: true, displayWidth: 12, 
    		lookupParam:{ returnFieldMap:{receiverName: 'receiverName'}},
			lookupSource : "dsReceiver",
			editControl:  {"type": "DBSelect" ,"onGetFilterField":"filterReceiverCustomer"}
		},
		{ name: 'receiverName', type: 'S', length: 100, label: '客户名称', required: false, displayWidth: 12},
		{ name: 'orderDate', type: 'D', length: 36, label: '下单时间', required: true ,displayFormat:'yyyy-MM-dd hh:mm:ss',displayWidth: 12},
		{ name: 'operatorId', type: 'N', length: 11, label: '操作员', required: false, displayWidth: 12},
		{ name: 'operateTime', type: 'D', length: 36,label: '操作时间', displayFormat:'yyyy-MM-dd hh:mm:ss',displayWidth: 12},
		{ name: 'sendAddress', type: 'S', length: 50, label: '送货地址', displayWidth: 12, readOnly:false ,required: false },
		{ name: 'contactor', type: 'S', length: 30, label: '联系人', displayWidth: 12},
	    { name: 'contactorPhone', type: 'S', length: 20, label: '联系电话', displayWidth: 12, regularExpr:/^[0-9\(\),/|\-]{0,30}$/, regularMessage:'电话号码格式不正确'},
	    { name: 'deliveryTime', type: 'D', length: 36, label: '送货时间', displayWidth: 12 ,displayFormat:'yyyy-MM-dd hh:mm:ss',},
		{ name: 'receiveTime', type: 'D', length: 36, label: '要求到货时间',  required: true,  displayWidth: 12 ,displayFormat:'yyyy-MM-dd hh:mm:ss',},
	    { name: 'barCode', type: 'S', length: 12, label: '货号',visible:false ,readOnly: false},
	    { name: 'goodsName', type: 'S', label: '货物名称', displayWidth: 10},
	    { name: 'remark', type: 'S', length: 100, label: '备注', displayWidth: 12},
	    { name: 'totalVolume', type: 'N', length: 8, label: '总体积(M3)', displayWidth: 12 , trueValue:1, falseValue:0 , visible: false,scale: 2},
		{ name: 'totalQuantity', type: 'N', length: 11, label: '总数量', displayWidth: 12 , trueValue:1, falseValue:0 , visible: false},
		{ name: 'goods', type: 'V', label: '货物信息列表', subDataset: DataSet.dsStockOutOrderList,readOnly:true}
	];
	DataSet.dsStockOutOrder = jslet.data.createDataset('dsStockOutOrder',stockOutOrderFldCfg);
	
	//展开功能
	window.rowDetailAction = function(barCode , confirmState) {
		DataSet.showPage(barCode , confirmState);
	};
	//删除功能
	window.rowDeleteAction = function(goodsId) {
		DataSet.deleteRow(goodsId);
	};
	
	//图片预览
	window.previewImage = function() {
		DataSet.previewImage();
	};
	//定位功能
	fldCfg = [
  	    { name: 'barCode', type: 'S', length: 12, label: '货号',visible:false ,readOnly: false},
  	    { name: 'goodsName', type: 'S', label: '货物名称', displayWidth: 10}
	];
	DataSet.dsStockOutOrderLocal = jslet.data.createDataset('dsStockOutOrderLocal',fldCfg);
	
	module.exports = DataSet;
});