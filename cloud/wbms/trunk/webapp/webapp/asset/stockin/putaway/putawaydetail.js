/**
 * Title: 上架明细
 * Author: Infi.Wang
 * Date: 2015-06-12
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./putawaydetail-ds'),
        Cache = require("bizcommon").bizcache;
	var user = Utils.getUser();
	var BizCommonUtils = require("bizcommon").bizutils;
	var tenantId = user.tenantId;
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
	
	var dsPubawayAffirm = DataSet.dsPubawayAffirm,
		dsCriteria  = DataSet.dsCriteria,
		dsCustomer = DataSet.dsCustomer,
		dsGoods = DataSet.dsGoods;
	
	dsCriteria.getField('orderDate').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsCriteria.insertRecord();
	dsCriteria.autoShowError(false);
	
	dsPubawayAffirm.queryUrl('/cl-wms/putaway/affirm/find.do');
	
	dsGoods.queryUrl('/cl-wms/putaway/affirm/goods/find.do');
	
	setDefaultValue();

	//货物保证类型
	Cache.queryData('w_pub_packagetype').done(function(data){
		if(data){
			DataSet.packageTypeDs.dataList(data);
		}
	});
	
	/**
	 * 事件组
	 */
	var events = {
		//订单查询
		queryOrder : function() {
			if(dsCriteria.getFieldValue('orderCode') != null){
				dsPubawayAffirm.query({orderCode: dsCriteria.getFieldValue('orderCode'), state: dsCriteria.getFieldValue('state')}).done(function(result){
					if(result){
						dsPubawayAffirm.dataList(result.main);
					}
				});
			}else {
				var timeStart = dsCriteria.getFieldValue('orderDate',0).getTime();
				var timeEnd = dsCriteria.getFieldValue('orderDate',1).getTime();
				if(timeEnd < timeStart){
					Clui.show('查询的开始时间不能大于结束时间');
					return false;
				}
				if((timeEnd - timeStart)/(1000*60*60*24) > 31){
					Clui.show('订单时间查询跨度不能超过一个月！');
					return false;
				}else{
					dsPubawayAffirm.query(dsCriteria).done(function(result){
						if(result){
							dsPubawayAffirm.dataList(result.main);
						}
					});
				}
			}
		},
		//查询条件清空
		criteriaCancel : function() {
			dsCriteria.deleteRecord();
			setDefaultValue();
		},
		//打印
		doPrint: function(){
			var mainList = dsGoods.dataList();
			var orderCode = dsPubawayAffirm.getFieldValue('orderCode');
			var customerId = dsPubawayAffirm.getFieldValue('customerId');
			var totalQuantity = dsPubawayAffirm.getFieldValue('totalQuantity');
			if(!mainList){
				Clui.alert("没有数据可以打印。。",null,"error");
				return false;
			}
			// 从本地缓存中读取数据
			var tenantName = user.tenantName;
			var dtl = [];
			Utils.clone(dtl, mainList);
            for(var k = dtl.length - 1; k >= 0; k--){
                var value = dtl[k];
                for(var p in value){
                    if(value.hasOwnProperty(p)){
                        var low = p.toLowerCase();
                        if(!value[low]){
                            value[low] = value[p];
                            delete value[p];    
                        }
                    } 
                }
                value.seqno = k + 1;
                value.tenantname = tenantName;
                value.ordercode = orderCode;
                value.totalquantity = totalQuantity;
                
                //获取客户名称
                if(customerId != null){
                	value.customername = 	DataSet.dsCustomer.lookup('customerId',customerId,'customerName');
                }
                //操作人
                if(value.operatorid != null){
                	value.operatorname = 	DataSet.dsStaff.lookup('staffId',value.operatorid,'staffName');
                }
            }  
            BizCommonUtils.printReport({'w_view_instockdetail': dtl},tenantId,'上架清单报表打印');
		},
		//14. 导出
		dsTableExports: function(e){
			var fileName = '上架清单.csv', data = dsGoods.exportCsv(true, true);
			//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
		   // filesaver(blob, fileName);
			ENI.exports(data, fileName);
		},
	}
	
	/**
	 * 按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryOrder, actionCode: 'query'},
		{selector: '#btnCancle', evt:'click', func:events.criteriaCancel, actionCode: 'query'},
		{selector: '#btnPrint', evt:'click', func:events.doPrint, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.dsTableExports, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('w_putawaydetai', actions);
	
	
	// 库位分配按钮，打开货物明细窗口
	var goodsDialog = Clui.createDialog({
		title: '上架清单',
		contentId: 'goodsDialog',
		width: '80%',
        height: 550,
        buttons:[]
	});
	
	//查询货物信息动作
	//订单ID
	var orderId;
	window.findGoodsAction = function() {
		dsGoods.dataList(null);
		window.setTimeout(function(){
				orderId = dsPubawayAffirm.getFieldValue('orderId');
				dsGoods.query({'orderId': orderId}).done(function(result){
					if(result){
						dsGoods.dataList(result.main);
					}
				})
				goodsDialog.show();
			}, 1);
	};
	

	/**
	 * 设置查询条件的默认值
	 */
	function setDefaultValue(){
		//设置默认时间为当天00：00:00；
		var orderDateStart = new Date();
		orderDateStart.setHours(0);
		orderDateStart.setMinutes(0);
		orderDateStart.setSeconds(0);
		dsCriteria.setFieldValue('orderDate', orderDateStart, 0);
		//设置默认时间为当天23：59:59；
		var orderDateEnd = new Date();
		orderDateEnd.setHours(23);
		orderDateEnd.setMinutes(59);
		orderDateEnd.setSeconds(59);
		dsCriteria.setFieldValue('orderDate', orderDateEnd, 1);
		//查询入库中的订单
		dsCriteria.setFieldValue('state', 7);
	}
	/**
	 * 客户按编码及名称搜索.TODO.还没有Reviewer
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
	
    //适应全屏
	Utils.autoPageSize(100);
    
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
	});
});
