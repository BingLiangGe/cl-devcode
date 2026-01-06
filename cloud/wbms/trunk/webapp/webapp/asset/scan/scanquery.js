/**
 * Title: 扫描查询
 * Author: Lance.Lin
 * Date: 2015-06-10
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./scanquery-ds'),
        Cache = require("bizcommon").bizcache;//引入缓存包;
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
	
	var BizCommonUtils = require("bizcommon").bizutils;
	
	var cutTab = 0;
	Clui.createTabPanel({
		tabs : '.btn-tab-item',
	}).done(function(tabPanel){
		tabPanel.changeTab = function(n){
			cutTab = n;
		}
	});//引入菜单切换
	
	// 取得各个数据集
	var dsScan = DataSet.dsScan,
		dsCriteria  = DataSet.dsCriteria,
		dsPreStockInScan = DataSet.dsPreStockInScan,
		dsNgScan = DataSet.dsNgScan,
		dsStockinScan = DataSet.dsStockinScan,
		dsPickUpScan = DataSet.dsPickUpScan,
		dsPackScan = DataSet.dsPackScan,
		dsCustomer = DataSet.dsCustomer;
	
	//扫描共用查询的数据集
	dsScan.queryUrl('/cl-wms/scan/query.do');

	//货主名称数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.dsCustomer.dataList(data);
		}
	});
	
	//包装类型
	Cache.queryData('w_pub_packagetype').done(function(data){
		if(data){
			DataSet.dsPackageType.dataList(data);
		}
	})

	// 查询条件
	dsCriteria.insertRecord();
	dsCriteria.getField('operateTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	
	//设置默认时间为当天00：00:00；
	var etd = new Date();
	etd.setHours(0);
	etd.setMinutes(0);
	etd.setSeconds(0);
	dsCriteria.setFieldValue('operateTime', etd, 0);
	//设置默认时间为当天23：59:59；
	var eta = new Date();
	eta.setHours(23);
	eta.setMinutes(59);
	eta.setSeconds(59);
	dsCriteria.setFieldValue('operateTime', eta, 1);
	
//*******************************************************************************************************************************************************	

	/**
	 * 删除扫描信息
	 */
	DataSet.showPage = function(action){
		Clui.confirm("是否确认删除？",function(){
			if(action == 1){
			    var _url = '/cl-wms/scan/deleteprestockin.do';
				deletePost(_url,DataSet.dsPreStockInScan);
			}else if(action == 2){
			    var _url = '/cl-wms/scan/deleteng.do';
				deletePost(_url,DataSet.dsNgScan);
			}else if(action == 3){
			    var _url = '/cl-wms/scan/deletestockin.do';
				deletePost(_url,DataSet.dsStockinScan);
			}else if(action == 4){
			    var _url = '/cl-wms/scan/deletepickup.do';
				deletePost(_url,DataSet.dsPickUpScan);
			}else{
				var _url = '/cl-wms/scan/deletepack.do';
				deletePost(_url,DataSet.dsPackScan);
			}
		});
	};
	//公共的删除
	var deletePost = function(_URL,dataset){
		//获取点击的当前行的条码
		var goodsNo = dataset.getFieldValue('goodsNo');
		var orderId = dataset.getFieldValue('orderId');		
		var params = {goodsNo: goodsNo,orderId:orderId};
		
		var settiongs = {
			url: _URL,
			data:params,
			successHandler: function(data){
				if(data.errorCode){
		    		Clui.alert(data.errorMessage || "删除失败，系统异常。" ,null,"error");
		    	}else{
			    	// 删除列表记录
			    	dataset.deleteRecord();
		    	}
			}
		}
		Utils.ajax(settiongs);
	}
	
//*******************************************************************************************************************************************************	
	/**
	 * 事件组
	 */
	var events = {
		//扫描查询
		doQueryScan : function() {
			if(dsCriteria.getFieldValue('goodsNo') != null || dsCriteria.getFieldValue('orderCode') != null){
				dsScan.query(dsCriteria.getRecord()).done(function(data){
					dsPreStockInScan.dataList(data.extraInfo.preStockInScan);
					dsNgScan.dataList(data.extraInfo.ngScan);
					dsStockinScan.dataList(data.extraInfo.stockInScan);
					dsPickUpScan.dataList(data.extraInfo.pickUpScan);
					dsPackScan.dataList(data.extraInfo.packScan);
				});
			}else if(dsCriteria.confirm()) {
				etd = dsCriteria.getFieldValue('operateTime',0).getTime();
				eta = dsCriteria.getFieldValue('operateTime',1).getTime();
				if((eta - etd)/(1000*60*60*24) > 31){
					Clui.show('扫描时间查询跨度不能超过一个月！');
					return false;
				}else{
					dsScan.query(dsCriteria.getRecord()).done(function(data){
						dsPreStockInScan.dataList(data.extraInfo.preStockInScan);
						dsNgScan.dataList(data.extraInfo.ngScan);
						dsStockinScan.dataList(data.extraInfo.stockInScan);
						dsPickUpScan.dataList(data.extraInfo.pickUpScan);
						dsPackScan.dataList(data.extraInfo.packScan);
					});
				}
			}
		},
		
		//查询条件清空
		doCriteriaCancel : function() {
			dsCriteria.dataList(null);
			//设置默认时间为当天00：00:00；
			var etd = new Date();
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			dsCriteria.setFieldValue('operateTime', etd, 0);
			//设置默认时间为当天23：59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('operateTime', eta, 1);
		},
		// 导出
		doTableExports: function(e){
			var preStockInRows = dsPreStockInScan.dataList();
			var ngRows = dsNgScan.dataList();
			var stockInRows = dsStockinScan.dataList();
			var pickUpRows = dsPickUpScan.dataList();
			var packRows = dsPackScan.dataList();
			if(cutTab == 0){
				if(!preStockInRows || preStockInRows.length < 1){
					Clui.alert("没有数据可以导出。。",null,"error");
					return;
				}
				var fileName = '收货扫描.csv', data = '收货扫描\n' + dsPreStockInScan.exportCsv(true, true);
			}else if(cutTab == 1){
				if(!ngRows || ngRows.length < 1){
					Clui.alert("没有数据可以导出。。",null,"error");
					return;
				}
				var fileName = '不合格扫描.csv', data = '不合格扫描\n' + dsNgScan.exportCsv(true, true);
			}else if(cutTab == 2){
				if(!stockInRows || stockInRows.length < 1){
					Clui.alert("没有数据可以导出。。",null,"error");
					return;
				}
				var fileName = '上架扫描.csv', data = '上架扫描\n' + dsStockinScan.exportCsv(true, true);
			}else if(cutTab == 3){
				if(!pickUpRows || pickUpRows.length < 1){
					Clui.alert("没有数据可以导出。。",null,"error");
					return;
				}
				var fileName = '拣货扫描.csv', data = '拣货扫描\n' + dsPickUpScan.exportCsv(true, true);
			}else{
				if(!packRows || packRows.length < 1){
					Clui.alert("没有数据可以导出。。",null,"error");
					return;
				}
				var fileName = '装箱扫描.csv', data = '装箱扫描\n' + dsPackScan.exportCsv(true, true);
		    };
		   // var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
		    //filesaver(blob, fileName);
		    ENI.exports(data, fileName);
		}
	}

	/**
	 * 按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.doQueryScan, actionCode: 'query'},
		{selector: '#btnCancle', evt:'click', func:events.doCriteriaCancel, actionCode: 'query'},
		{selector: '#btnOutOrderExport', evt:'click', func:events.doTableExports, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('w_scanquery', actions);
	
	// 收货扫描操作
	var preStockInScanCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var Delete = document.createElement("a");
				Delete.innerHTML = '删除';
				Delete.href = 'javascript:void(0);';
				Delete.onclick=function(){
	            	window.setTimeout(function(){DataSet.showPage(1);}, 1);
	            }
	           
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(Delete);
			},
		};
	preStockInScanFldCfg = { type: "DBTable", dataset: "dsPreStockInScan",onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: preStockInScanCellRender,width:60,label:'操作'},
    		          { field: "orderId" },{ field: "goodsNo" },{ field: "orderCode" }, 
    		          { field: "customerId" },{ field: "goodsName" }, { field: "barCode" }, 
    		          { field: "properties" },{ field: "brand" },{field:"packageTypeId"},
    		          { field: "supplierName" },{ field: "operateTime" }]
    };
	
	// 不合格扫描操作
	var ngScanCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var Delete = document.createElement("a");
				Delete.innerHTML = '删除';
				Delete.href = 'javascript:void(0);';
				Delete.onclick=function(){
	            	window.setTimeout(function(){DataSet.showPage(2);}, 1);
	            }
	           
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(Delete);
			},
		};
	ngScanFldCfg = { type: "DBTable", dataset: "dsNgScan",onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: ngScanCellRender,width:60,label:'操作'},
    		          { field: "orderId" },{ field: "goodsNo" },{ field: "orderCode" }, 
    		          { field: "customerId" },{ field: "goodsName" }, { field: "barCode" }, 
    		          { field: "properties" },{ field: "brand" },{field:"packageTypeId"},
    		          { field: "supplierName" },{ field: "issueDesc" },{ field: "operateTime" }]
    };
    
	//上架扫描操作
	var stockinScanCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var Delete = document.createElement("a");
				Delete.innerHTML = '删除';
				Delete.href = 'javascript:void(0);';
				Delete.onclick=function(){
	            	window.setTimeout(function(){DataSet.showPage(3);}, 1);
	            }
	           
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(Delete);
			},
		};
    stockinScanFldCfg = { type: "DBTable", dataset: "dsStockinScan",onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: stockinScanCellRender,width:60,label:'操作'},
    		          { field: "orderId" },{ field: "goodsNo" },{ field: "orderCode" }, 
    		          { field: "customerId" },{ field: "goodsName" }, { field: "barCode" }, 
    		          { field: "properties" },{ field: "brand" },{field:"packageTypeId"},
    		          { field: "supplierName" },{ field: "operateTime" }]
    };
    
    // 拣货扫描操作
	var pickUpScanCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var Delete = document.createElement("a");
				Delete.innerHTML = '删除';
				Delete.href = 'javascript:void(0);';
				Delete.onclick=function(){
	            	window.setTimeout(function(){DataSet.showPage(4);}, 1);
	            }
	           
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(Delete);
			},
		};
    pickUpScanFldCfg = { type: "DBTable", dataset: "dsPickUpScan",onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: pickUpScanCellRender,width:60,label:'操作'},
    		          { field: "orderId" },{ field: "goodsNo" },{ field: "orderCode" }, 
    		          { field: "customerId" },{ field: "goodsName" }, { field: "barCode" }, 
    		          { field: "properties" },{ field: "brand" },{field:"packageTypeId"},
    		          { field: "supplierName" },{ field: "operateTime" }]
    };
    
    // 装箱扫描操作
	var packScanCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var Delete = document.createElement("a");
				Delete.innerHTML = '删除';
				Delete.href = 'javascript:void(0);';
				Delete.onclick=function(){
	            	window.setTimeout(function(){DataSet.showPage(5);}, 1);
	            }
	           
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(Delete);
			},
		};
    packScanFldCfg = { type: "DBTable", dataset: "dsPackScan",onlySpecifiedCol: true, rowHeight:28,
    		columns: [{cellRender: packScanCellRender,width:60,label:'操作'},
    		          { field: "orderId" },{ field: "goodsNo" },{ field: "orderCode" },
    		          { field: "cartonNo" },{ field: "customerId" },{ field: "goodsName" },
    		          { field: "barCode" }, { field: "properties" },{ field: "brand" },
    		          {field:"packageTypeId"},{ field: "supplierName" },{ field: "operateTime" }]
    };
	
    var skipTextareaChange = false;
    dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "goodsNo") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   };
   	   // 判断时间跨度是否超过一个月
       if(fieldName == "operateTime" && fieldValue != null) {
    	   window.setTimeout(function(){
    		   etd = dsCriteria.getFieldValue('operateTime',0).getTime();
        	   eta = dsCriteria.getFieldValue('operateTime',1).getTime();
        	   if((eta - etd)/(1000*60*60*24) > 31){
    				Clui.show('订单时间查询跨度不能超过一个月！');
    				return false;
    			}
    	   }, 300);
   	   }
    });
    
    //适应全屏
	Utils.autoPageSize(107);
    
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
	
	//获取焦点
	dsCriteria.focusEditControl('goodsNo');

	// 客户按编码及名称搜索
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
});
