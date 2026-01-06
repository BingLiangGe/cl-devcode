define(function(require,exports,module){
	var jslet = require("jslet-ui");// 引入jslet包
	var Cache = require("bizcommon").bizcache;//引入缓存包
	var Clui = require('clui');// 引入公共包
	var DataSet = {};// 定义数据集对象
	var tabFldCfg=[];// 定义dataset结构对象
	var data=[];// 定义dataset数据对象
	var Utils = require("utils");
	var filesaver = require('common').filesaver; //引用filesaver
	var DataSet = require("./stocklist-ds");
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
	//生成入库单
	var PackingList = require('./stocklistgenerate');
	
  var StocklistdetailSet = require('./stocklistdetail-ds')
	
  var dsStocklistdetailSet=StocklistdetailSet.dsOrderConfirmDetail;
	
	//查询条件数据集
	var dsCriteria = DataSet.dsCriteria;
	//上架清单数据
	var dsOrderDetail = DataSet.dsOrderDetail;
	var dsGoods = DataSet.dsGoods;

  //初始化数据上架清单数据
  dsOrderDetail.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
  dsOrderDetail.queryUrl('/cl-wms/stockinconfirm/detail/find.do');
  dsGoods.queryUrl('/cl-wms/stockinorder/goods/find.do');
  
  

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
     //事件组
	 var events = {
			 orderDetailQuery : function() {
				 if(dsCriteria.getFieldValue('orderCode') != null){
					 dsOrderDetail.query(dsCriteria.getRecord());
					}else {
						etd = dsCriteria.getFieldValue('orderDate',0).getTime();
						eta = dsCriteria.getFieldValue('orderDate',1).getTime();
						if((eta - etd)/(1000*60*60*24) > 31){
							Clui.show('订单时间查询跨度不能超过一个月！');
							return false;
						}else{
							dsOrderDetail.query(dsCriteria);
						}
					}
		},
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
		
		//生成入库单(以订单号为准)
		orderDetailGenerate: function(){
			var orderObj = dsOrderDetail.getRecord();
			var orderId =orderObj.orderId;
			console.log(orderId);
			if(!orderId){
				Clui.alert("没有可生成的入库单明细",null,"error");
				return;
			}
			PackingList.builderList(orderObj);
		 },
		 
		 //保存入库单数据
		 btnGenerateSave: function(){
			 PackingList.packingListOrderDs.submit().done(function(data){
				   if(!data) { 
				        return;
				    }
					Clui.show("保存成功。","success");
					console.log(data.main);
					PackingList.packingListOrderDs.dataList(data.main[0].goods);
				});
		  },
		 
     //-----------------------------导出数据-------------------------
		  //导出数据
		  btnGenerateExport:function(e){
				var rows = dsOrderDetail.dataList();
				if(!rows || rows.length < 1){
					Clui.alert("没有数据可以导出。。",null,"error");
					return;
				}
				var fileName = '生成入库单.csv', data = dsOrderDetail.exportCsv(true, true);
				//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
			   // filesaver(blob, fileName);
			    ENI.exports(data, fileName); 
		  },
		
		//导出已生成的入库单数据
		dsGenerateListExports: function(e){
			PackingList.exports();
		},
		
		//打印
		btnDetailPrintExports:function(e){
			 //TODO
		},
		btnDetailExports:function(e){
			var rows = dsGoods.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '入库单明细.csv', data = dsGoods.exportCsv(true, true);
			//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
		    //filesaver(blob, fileName);
		    ENI.exports(data, fileName); 
		}
		
	  };
	    //点击事件
		var eventMap = {
			"#btnSearch click" : events.orderDetailQuery,
			"#btnCancle click" : events.orderDetailCancel,
			"#btnGenerate click":events.orderDetailGenerate,
			"#btnGenerateSave click":events.btnGenerateSave,
			"#btnGenerateexport click" :events.dsGenerateListExports,
			"#btnDetailPrint click"  :events.btnDetailPrintExports,
		    "#btnDetailExport click" :events.btnDetailExports,
		};
		
	   //禁用按钮事件
	  function disableSave(){
		  $("#btnGenerateSave").attr("disabled","disabled");
	  }
	  
	  //启用按钮事件
	  function enableSave(){
		  $("#btnGenerateSave").removeAttr("disabled");
	  }
	  
//-----------------------------复选框监听start----------------------------------------
		 // 监听复选框
		dsOrderDetail.datasetListener(doDatasetEvent);
		
		// 复选框选择后调用的函数
		function doDatasetEvent(evtType) {
			if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
				countAuditData();
			}
		}
		
		//复选框单选控制（根据选中的订单编号的数量来判断是否有多选的情况）
		function countAuditData(){
		    var data = dsOrderDetail.selectedRecords();
		    var orderCodeCount = 0;
		    var orderCode = {};
		    if(data && data.length > 0){
		    	$.each(data, function(key,value){
		    		if(!orderCode[value.orderCode]){
		    			orderCode[value.orderCode] = value.orderCode;
		    			orderCodeCount++;
		    		}
		    	})
		    }
		    //判断是否多选
		    if(orderCodeCount > 1){
		    	Clui.show('对不起！您只能勾选一条记录。')
		    }
		}
//-----------------------------复选框监听end-----------------------------------	-------------------
		
		
		//增加明细链接
		var commandCellRender = {createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '明细';
			a.href = 'javascript:void(0);';
	        a.onclick=function(){
	        	setTimeout(function(){
	        		DataSet.showPage();
	        	}, 1);
	        }
	        oDiv.style.textAlign = 'center';
	        $(oDiv).addClass('tbl-cell-event')
	        otd.appendChild(oDiv);
	        oDiv.appendChild(a);
		}};
		
		tableCfg = { type:'DBTable',dataset:'dsOrderDetail',readOnly:false,fixedCols:0, hasSelectCol:true, hasSeqCol:true,
	            columns: [
	                      {cellRender: 
	                      commandCellRender, width:100, label:'操作'},
	                      { field: "orderId" },
	                      { field: "orderCode" },
	                      { field: "customerId" },
	                      { field: "totalQuantity" },
	                      { field: "totalVolume" },
	                      { field: "amount" },
	                      { field: "chargeMode" },
	                      { field: "orderDate" },
	                      ]
	     };
		
		//货物明细
		var goodsDialog = Clui.createDialog({
			title: '库位分配',
			contentId: 'goodsDialog',
			width: '95%',
	        height: 470,
	        buttons:[]
		});
		
		//货物明细
		var orderId;
		DataSet.showPage = function(){
			dsGoods.dataList(null);
			window.setTimeout(function(){
					orderId = dsOrderDetail.getFieldValue('orderId');
					dsGoods.query({'orderId': orderId}).done(function(result){
						dsGoods.dataList(result.main);
					})
					goodsDialog.show();
				}, 1);
		}
		
		//库位详情
		var warehouseDialog = Clui.createDialog({
			title: '库位详情',
			contentId: 'warehouseDialog',
			width: 1000,
	        height: 700,
	        buttons:[]
		});
		//库位详情
		var goods;
		window.queryWarehouseAction = function(){
			window.setTimeout(function(){
				goods = dsGoods.getRecord();
				$('#warehouseIframe').attr('src','/wbms/view/common/warehouse.html');
				warehouseDialog.show();
			}, 1);
		}
		//库位详情传值
		window.getCriteria = function() {
			//queryType: 查询类型，queryCriteria: 查询条件
			return {queryType: 'stockup', queryCriteria: goods, orderId: orderId};
		}
//--------------------------------------------------------
		// 启用事件
		Utils.fireEvent(eventMap);
		jslet.ui.install(null, function(){
			parent.globalModule.pageDone(menuId);
		});
		Utils.autoPageSize();
});