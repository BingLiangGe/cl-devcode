/**
 * Title: 库存监控
 * Author: wolf.lang
 * Date: 2015-09-16
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
	jslet = require("jslet-ui"),
	Utils = require("common").utils,
	Clui = require("clui"),
	moment = require('moment'),
	Cache=require("bizcommon").bizcache,
	DataSet = require("./stockmonitor-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var ENI = require('common').ENI;
	var menuId = Utils.request('menuId');
	var queryDs = DataSet.queryDs,
		  pdaScanDs = DataSet.pdaScanDs, 
		  multiGoodsDetailDs = DataSet.multiGoodsDetailDs,
		  lackGoodsDetailDs = DataSet.lackGoodsDetailDs,
		  stockDs = DataSet.stockDs,
		  noInPdaDetailDs = DataSet.noInPdaDetailDs;
	pdaScanDs.queryUrl('/cl-restapi/stockMonitor/stockpdaimport.do');
	stockDs.queryUrl('/cl-restapi/stockMonitor/queryStock.do');
	noInPdaDetailDs.queryUrl('/cl-restapi/stockMonitor/queryStockNoInPda.do');
	initQueryCondition();
	
	var _type=2;//是否扫描子单
	var differFlag = false;//differ()加载
	var lackFlag = false;//缺件加载标示
	
	//引入菜单切换
	var cutTab = 0;
	Clui.createTabPanel({
		tabs : '.clui-tab-item',
	}).done(function(tabPanel){
		tabPanel.changeTab = function(n){
			cutTab = n;
			if(cutTab == 0){
				$("#pdaScanTable").show();
				$("#multiGoodsTable").hide();
				$("#lackGoodsTable").hide();
			}else if(cutTab == 1){
				$("#pdaScanTable").hide();
				$("#multiGoodsTable").show();
				$("#lackGoodsTable").hide();
				if(!differFlag){
					differData();
				}
			}else if(cutTab == 2){
				$("#pdaScanTable").hide();
				$("#multiGoodsTable").hide();
				$("#lackGoodsTable").show();
				if(!differFlag){
					differData();
				}
				if(!lackFlag && _type !=2){
					lackData();
				}
			}
		}
	});
	
	//导入差异数据
	function differData(){
		stockDs.query().done(function(data){
			if(_type ==2){
				Clui.alert('请导入PDA数据！',null,'warning');
				return;
			}
			$('body').showLoading();
			differFlag = true;
			var pdaList = pdaScanDs.dataList();//库存扫描
			var stockList = data.main;//库存
			var lackmain = $.extend([],pdaList);
			var mulmain = $.extend([],pdaList);
//			lackGoodsDetailDs.dataList(null);
//			multiGoodsDetailDs.dataList(null);
//			lackGoodsDetailDs.dataList(lackmain);
//			multiGoodsDetailDs.dataList(mulmain);
			multiGoodsDetailDs.filtered(false);
			lackGoodsDetailDs.filtered(false);
//			var pdaQuantity =null;
//			var pdaWayBillNo = null
//			var pdaBillDetailId = null;
			
//			var tempDiffer = null;
			//不扫描子单
				for(var key in pdaList){
					var pdaQuantity =pdaList[key].quantity;
					var pdaWayBillNo = pdaList[key].wayBillNo;
					var pdaBillDetailId = pdaList[key].billDetailId;
					
					var forFlag = false;
					for(var stkey in stockList){
						var stCurrStock =stockList[stkey].currStock;
						var stWayBillNo = stockList[stkey].wayBillNo;
						var stBillDetailId = stockList[stkey].billDetailId;
						
						var tempDiffer = pdaQuantity - stCurrStock;
						
						
						if(pdaWayBillNo == stWayBillNo && pdaBillDetailId == stBillDetailId && tempDiffer < 0){
							lackGoodsDetailDs.iterate(function(){
								var lackWayBillNo = this.getFieldValue('wayBillNo');
								var lackBillDetailId = this.getFieldValue('billDetailId');
								if(pdaWayBillNo == lackWayBillNo && pdaBillDetailId == lackBillDetailId){
									lackGoodsDetailDs.setFieldValue("currStock",stCurrStock);
									lackGoodsDetailDs.setFieldValue("quantity",pdaQuantity);
									lackGoodsDetailDs.setFieldValue("diffQuantity",tempDiffer);
									lackGoodsDetailDs.setFieldValue("sizeState","lack");
								}
							});
						}else if(pdaWayBillNo == stWayBillNo && pdaBillDetailId == stBillDetailId && tempDiffer > 0){
							
							multiGoodsDetailDs.iterate(function(){
								var multiWayBillNo = this.getFieldValue('wayBillNo');
								var multiBillDetailId = this.getFieldValue('billDetailId');
								if(pdaWayBillNo == multiWayBillNo && pdaBillDetailId == multiBillDetailId){
									multiGoodsDetailDs.setFieldValue("currStock",stCurrStock);
									multiGoodsDetailDs.setFieldValue("quantity",pdaQuantity);
									multiGoodsDetailDs.setFieldValue("diffQuantity",tempDiffer);
									multiGoodsDetailDs.setFieldValue("sizeState","mul");
								}
							});
							
						}
						if(pdaWayBillNo == stWayBillNo && pdaBillDetailId == stBillDetailId){
							forFlag = true;
						}
					}
					//库存找不到为多件
					if(!forFlag){
						var mulList = multiGoodsDetailDs.dataList();
						multiGoodsDetailDs.iterate(function(){
							var mulWayBillNo = this.getFieldValue('wayBillNo');
							var mulBillDetailId = this.getFieldValue('billDetailId');
							if(pdaWayBillNo == mulWayBillNo && pdaBillDetailId == mulBillDetailId){
								this.setFieldValue("sizeState","mul");//未过虑前全是多件
								this.setFieldValue("diffQuantity",pdaQuantity);
							}
						});
					}
					//库存找不到为多件end
				}
			//过滤数据	
			var lack = "lack";
			lackGoodsDetailDs.fixedFilter('[sizeState]=="'+lack+'"');		
			lackGoodsDetailDs.filtered(true);
			
			var mul = "mul";
			multiGoodsDetailDs.fixedFilter('[sizeState]=="'+mul+'"');		
			multiGoodsDetailDs.filtered(true);
			//console.log(multiGoodsDetailDs.filteredDataList());
			$('body').hideLoading();
		});
	}
	
	//缺件数据
	function lackData(){
		var lack = "lack";
		$("body").showLoading();
		noInPdaDetailDs.query().done(function(data){
			var pdaList = pdaScanDs.dataList();
			var pdaWayBillNo = null;
			var pdaBillDetailId = null;
			var stWayBillNo = null;
			var stBillDetailId = null;
			var stList = data.main;
			//查询子单要去掉重复
			if(_type == 1){
				for(var key in pdaList){
					pdaWayBillNo = pdaList[key].wayBillNo;
					pdaBillDetailId = pdaList[key].billDetailId;
					for( var stkey in stList){
						stWayBillNo = stList[stkey].wayBillNo;
						stBillDetailId = stList[stkey].billDetailId;
						
						if(pdaWayBillNo == stWayBillNo && pdaBillDetailId == stBillDetailId){
							data.main[stkey].sizeState = 'delete';
						}
					}
				}
			}
			lackGoodsDetailDs.appendDataset(noInPdaDetailDs);
			lackGoodsDetailDs.fixedFilter('[sizeState]=="'+lack+'"');
			lackGoodsDetailDs.filtered(true);
			lackFlag = true;
			$("body").hideLoading();
		});
	}
		
	//初始化
	function initialize() {

		pdaScanDs.queryUrl("/cl-restapi/stowage/billdetail/find.do");
		//查询运单数据
		pdaScanDs.query();//默认查询全部，不添加查询条件
	}
	//initialize();
	var events = {
		//查询方法
		doAccountQuery:function(){
			differFlag = false;
			lackFlag = false;
			pdaScanDs.dataList(null);
			if(queryDs.confirm()) {
				$('body').showLoading();
				pdaScanDs.query(queryDs.getRecord()).done(function(data){
					if(data){
						if(data.main != null && data.main.length >0){
							var wayBillGoodsData = data.main[0];
//							var type  = wayBillGoodsData['^type^'];
//							delete wayBillGoodsData['^type^'];
							_type = data.main[0]._type;
							var isPda = 'isPda';
							var lackmain = $.extend([],data.main);
							pdaScanDs.dataList(data.main[0]._main);
							pdaScanDs.fixedFilter('[isPda]=="'+isPda+'"');		
							pdaScanDs.filtered(true);
							
							lackGoodsDetailDs.dataList(null);
							multiGoodsDetailDs.dataList(null);
							lackGoodsDetailDs.dataList(data.main[0]._main);
							multiGoodsDetailDs.dataList(data.main[0]._main);
							
							$('body').hideLoading();
		  				}else{
		  					$('body').hideLoading();
							Clui.show('没有找到对应的PDA数据导入！',null,'warning');
						}
					}else{
						$('body').hideLoading();
						Clui.show('没有找到对应的PDA数据导入！',null,'warning');
					}
				});
			}
		},
		
		// 查询条件清空方法
		doCriteriaClear:function(){
			//cutTab == 0为寄件 cutTab == 1为派件
			if(cutTab == 0){
				senderQueryDs.cancel(); 
				initQueryCondition();
			}else if(cutTab == 1){
				deliverQueryDs.cancel();
				initQueryCondition();
			}
		},
		
		//导出方法
		doTableExports: function(){
			var fileName; 
			var data;
			
			if(cutTab == 0){
				fileName = 'PDA扫描数据库存监控.xlsx', 
				data = pdaScanDs.exportCsv(true, true);
			}else if(cutTab == 1){
				fileName = '多件货物明细.xlsx', 
				data = multiGoodsDetailDs.exportCsv(true, true);
			}else if(cutTab == 2){
				fileName = '缺件货物明细.xlsx', 
				data = lackGoodsDetailDs.exportCsv(true, true);
			}
			ENI.exports(data, fileName);
		}
	};
	
	function initQueryCondition(){
		//设置默认的查询时间
		var startTime = moment().hour(0).minute(0).second(0).subtract(7, 'day').format("YYYY-MM-DD HH:mm:ss");

		var endTime= moment().hour(23).minute(59).second(59).format("YYYY-MM-DD HH:mm:ss");
		
		//将默认时间绑定到field上
		queryDs.setFieldValue('scanTime', Utils.newDate(startTime), 0);
		queryDs.setFieldValue('scanTime', Utils.newDate(endTime), 1);
	}
	
	//网点搜索
	window.filterBranch = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};	
	//客户网点搜索
	window.filterCustomer = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};	
	
	var actions =  [
		{selector: '#btAccountQuery', evt:'click', func:events.doAccountQuery, actionCode: 'stock_monitor_query'},
		{selector: '#btnAccountClear', evt:'click', func:events.doCriteriaClear, actionCode: 'stock_monitor_query'},
		{selector: '#btnAccountExport', evt:'click', func:events.doTableExports, actionCode: 'stock_monitor_query'},
		{selector: '#btnAccountExportM', evt:'click', func:events.doTableExports, actionCode: 'stock_monitor_query'},
		{selector: '#btnAccountExportL', evt:'click', func:events.doTableExports, actionCode: 'stock_monitor_query'}
	];
	
	

	
	BizCommonUtils.createAction('stock_monitor_menu', actions);
	
	Utils.autoPageSize(150);

	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});



