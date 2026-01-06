/*
 * Title: 上架确认详情
 * Date 2015-5-25
 * Author: abin.ge
 * 
 */

define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var Cache = require("bizcommon").bizcache;
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	var Utils = require("common").utils;
	var BizCommonUtils = require("bizcommon").bizutils;
	var user = Utils.getUser();
	//下单详情
	var WarehouseTree = require('warehousetree');
	var WarehousePlane = require('warehouseplane');
	var WarehouseGoods = require('warehousegoods');
	var WarehouseHead = require('warehousehead');
	var menuId = Utils.request('menuId');
	
	DataSet = require("./stocklistconfirmdetail-ds")
	
	var warehouseTree = new WarehouseTree({root: "#warehouseTree"});
	
	var warehouseHead = new WarehouseHead({root: "#warehouseHead"});
	
	//获取下架清单查询数据集
	
	var dsCriteria = DataSet.dsCriteria;
	var dsStockInConfirmDetail = DataSet.dsStockInConfirmDetail;
	
	//设置默认时间为当天00：00:00；
	datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	//设置默认时间为当天23:59:59；
	dateend= new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);
	//将默认时间绑定到field上
	dsCriteria.setFieldValue('orderDate', datestart, 0);
	dsCriteria.setFieldValue('orderDate',dateend, 1);
	
    //初始化数据
	dsStockInConfirmDetail.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
    //dsStockInConfirmDetail.queryUrl('/cl-wms/stockoutconfirm/findstockoutconfirmdetail.do');
    dsStockInConfirmDetail.query();
    // 从本地缓存中读取数据
	var branchCode = user.branchCode;
	
	//委托客户与收货客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.dsCustomer.dataList(data);
			DataSet.dsCustomer.fixedFilter('like([branchCode], "' + branchCode + '%")');
			DataSet.dsCustomer.filtered(true);
		}
	})
	
	//初始化库位数据
	var dsWarehousePick = DataSet.dsWarehousePick;
	var dsWarehousePda = DataSet.dsWarehousePda;
	var warehouseData = [{column1: 'S11',column2: 'S12',column3: 'S13'},{column1:'S21',column2: 'S22',column3: 'S23'}];
	var pickMap_1 = new Array();
	var pdaMap_1 = new Array();
	var pickMap = [{goodsCode:'111',goodsName:'111',supplierName:'111',goodsTypeId:1,packageTypeId:1},
	               {goodsCode:'22',goodsName:'22',supplierName:'222',goodsTypeId:1,packageTypeId:1},
	               {goodsCode:'33',goodsName:'33',supplierName:'333',goodsTypeId:1,packageTypeId:1}];
	pickMap_1['S11']=pickMap;
	for(var key in pickMap_1){
		alert(key+":"+pickMap_1[key]);
	}
	var pdaMap = [{goodsCode:'aa',goodsName:'bb',supplierName:'cc',goodsTypeId:1,packageTypeId:1},
	               {goodsCode:'aa',goodsName:'bb',supplierName:'cc',goodsTypeId:1,packageTypeId:1},
	               {goodsCode:'aa',goodsName:'bb',supplierName:'cc',goodsTypeId:1,packageTypeId:1}];
	pdaMap_1['P11']=pdaMap;
	dsWarehousePick.dataList(warehouseData);
	
	warehouseData = [{column3: 'P11',column4: 'P12',column5: 'P13'},{column3:'P21',column4: 'P22',column5: 'P23'}];
	dsWarehousePda.dataList(warehouseData);
	
	
	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('orderDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	//设置默认时间为当天00：00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsCriteria.setFieldValue('orderDate', etd, 0);
	//设置默认时间为当天23：59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsCriteria.setFieldValue('orderDate', eta, 1);
	
	// 入库单确认明细弹出框
	var dialogStockInConfirm = Clui.createDialog({
		title: '库位详情',
		contentId: 'dialogStockInConfirm',
		width: '90%',
        height: '10%',
        buttons: []
	});
	
	dsWarehousePick.selection.onChanged(function(startRecno, endRecno, fields, selected){ 
		if(startRecno==0&&endRecno==0&&fields=='column1'&&selected){
			var a = dsWarehousePick.getFieldValue(fields[0]);
			DataSet.dsOrderGoods.dataList(pickMap_1[a]);
		}
	});
	
	dsWarehousePda.selection.onChanged(function(startRecno, endRecno, fields, selected){ 
		alert("右侧");
	});
	
	
    //增加明细链接
	var commandCellRender = {createCell: function (otd, colCfg) {
		var oDiv = document.createElement("div");
		var a = document.createElement("a");
		a.innerHTML = '详细';
		a.href = 'javascript:void(0);';
        a.onclick=function(){
        	setTimeout(function(){
				var paraCfg = {};
				//显示弹出框
				dialogStockInConfirm.show();
        	},1);
        }
        oDiv.style.textAlign = 'center';
        $(oDiv).addClass('tbl-cell-event')
        otd.appendChild(oDiv);
        oDiv.appendChild(a);
	}};
	
	//定义显示列表数据集
	tableCfg = { type:'DBTable',dataset:'dsStockInConfirmDetail',readOnly:false,fixedCols:0, hasSelectCol:true, hasSeqCol:true,
            columns: [
                      {cellRender: 
                      commandCellRender, width:100, label:'操作'},
                      { field: "orderCode" },
                      { field: "customerId" },
                      {field:"receiverName"},
                      { field: "contactor" },
                      { field: "contactorPhone" },
                      { field: "totalVolume" },
                      { field: "totalQuantity" },
                      { field: "quantity" },
                      { field: "sendAddress" },
                      { field: "orderDate" },
                      ]
     };
	
	var skipTextareaChange = false;
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "orderCode") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   };
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "orderDate" && fieldValue != null) {
    	   window.setTimeout(function(){
    		   etd = dsCriteria.getFieldValue('orderDate',0).getTime();
        	   eta = dsCriteria.getFieldValue('orderDate',1).getTime();
        	   if((eta - etd)/(1000*60*60*24) > 31){
    				Clui.show('订单时间查询跨度不能超过一个月！');
    				return false;
    			}
    	   }, 300);
   	   }
    });
	   //事件组
		 var events = {
	     //查询		
				 orderDetailQuery : function() {
						if(dsCriteria.getFieldValue('orderCode') != null){
							dsStockInConfirmDetail.query(dsCriteria.getRecord());
						}else {
							etd = dsCriteria.getFieldValue('orderDate',0).getTime();
							eta = dsCriteria.getFieldValue('orderDate',1).getTime();
							if((eta - etd)/(1000*60*60*24) > 31){
								Clui.show('订单时间查询跨度不能超过一个月！');
								return false;
							}else{
								dsStockInConfirmDetail.query(dsCriteria);
							}
						}
			},
			
			//查询条件清空
			orderDetailCancel:function(){
				dsCriteria.dataList(null);
				//设置默认时间为当天00：00:00；
				var etd = new Date();
				etd.setHours(0);
				etd.setMinutes(0);
				etd.setSeconds(0);
				dsCriteria.setFieldValue('orderDate', etd, 0);
				//设置默认时间为当天23：59:59；
				var eta = new Date();
				eta.setHours(23);
				eta.setMinutes(59);
				eta.setSeconds(59);
				dsCriteria.setFieldValue('orderDate', eta, 1);
				},
		};
		 // 点击事件
			var eventMap = {
				"#btnSearch click" : events.orderDetailQuery,
				"#btnCancle click" : events.orderDetailCancel,
			};
			
			
			//获取焦点
			dsCriteria.focusEditControl('orderCode');
			//下架清单合计start,订单号,总件数,已拣货总件数,总体积
			function stockoutConfirmDetail(){
			    var data = dsStockInConfirmDetail.dataList();
			    var orderCodeNoCount = 0,  //订单号
			    	quantitySum = 0,  //总件数
			    	volumeSum = 0, //总体积 
			    	quantity = 0;//已拣货总件数
			    var orderCodeNo = {};
			    if(data && data.length > 0){
			    	$.each(data, function(key,value){
			    		quantitySum = quantitySum + value.totalQuantity;
			    		quantity = quantity + value.quantity;
			    		volumeSum = volumeSum + value.totalVolume;
			    		if(!or[value.ordercode]){
			    			orderCodeNo[value.ordercode] = value.ordercode;
			    			orderCodeNoCount++;
			    		}
			    	})
			    }
			    $('#orderCodeCountLab').text(orderCodeNoCount);
		    	$('#quantitySumLab').text(quantitySum);
		    	$('#volumeSumLab').text(volumeSum);
		    	$('#pickSumLab"').text(quantity);
			}
			
			// 启用事件
			Utils.fireEvent(eventMap);
			jslet.ui.install(null, function(){
				top.globalModule.pageDone(menuId);
			});
			Utils.autoPageSize();
});