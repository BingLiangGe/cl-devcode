/*
 * Title: 进销存报表
 * Author: bruce.li
 * Date: 2015-05-12
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		Cache = require("bizcommon").bizcache,
		GoodsTypeBox = require('./goodstypebox'),
		DataSet = require('./stocktransationreport-ds');
	var ENI = require('common').ENI;
	
	var user = Utils.getUser();
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	
	var tenantId = user.tenantId;
	
	//委托客户与收货客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.customerDs.dataList(data);
		}
	});

	//货物保证类型
	Cache.queryData('w_pub_packagetype').done(function(data){
		if(data){
			DataSet.packageTypeDs.dataList(data);
		}
	});
	// 货物类型控件
	var goodsTypeBox = new  GoodsTypeBox()
	goodsTypeBox.dataset(DataSet.reportDs);
	
	//设置默认时间为当天00：00:00；
	var initCriteriaDate =  function(){
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		DataSet.criteriaDs.setFieldValue('transdate', etd, 0);
		//设置默认时间为当天23：59:59；
		eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		DataSet.criteriaDs.setFieldValue('transdate', eta, 1);
	} 
	initCriteriaDate();
	
	
	//货物列表
	DataSet.reportDs.recordClass('com.chenlai.cloud.wms.stock.stock.entity.StockTransationStatistics');
	DataSet.reportDs.queryUrl('/cl-wms/stocktransation/getstatistics.do');
	DataSet.reportDs.autoShowError(true);
	
	
	// 构建事件
	var events = {
		//查询
		doSearch: function(){
			goodsTypeBox.query(DataSet.criteriaDs.getRecord());
		},
		//清空
		doCancel: function(){
			DataSet.criteriaDs.cancel();
			initCriteriaDate();
		},
		//打印
		doPrint: function(){
			var mainList = DataSet.reportDs.dataList();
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
                value.seqno = k+1;
                //设置租户名称
                value.tenantname = tenantName;
                //获取客户名称
                if(value.customerid != null){
                	value.customername = 	DataSet.customerDs.lookup('customerId',value.customerid,'customerName');
                }
                //获取包装类型
                if(value.packagetypeid != null){
                	value.packagetypename = 	DataSet.packageTypeDs.lookup('packageTypeId',value.packagetypeid,'packageTypeName');
                }
                
                //拼接属性字段
                var properties = "";
                var key = "";
                for(var i=1 ; i <= 10 ; i++){
                	key = "ext"+i;
	            	if(value[key]){
	            		if(properties){ 
	            			properties +=",";
	            		}
	                 	properties += value.ext1;
	                }
                }
                value.properties =  properties;
            }  
            BizCommonUtils.printReport({'w_view_stocktransation': dtl},tenantId,'进销存报表打印');
		},
		//导出
		doExport: function(){
			var rows = DataSet.reportDs.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '进销存报表.csv', data = DataSet.reportDs.exportCsv(true, true);
			//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
		    //filesaver(blob, fileName);
		    ENI.exports(data, fileName);
		}
	};

	/**
	 * 按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.doSearch, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.doCancel, actionCode: 'query'},
		{selector: '#btnSubmit', evt:'click', func:events.doSubmit, actionCode: 'edit'},
		{selector: '#btnPrint', evt:'click', func:events.doPrint, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.doExport, actionCode: 'edit'}
	];
	BizCommonUtils.createAction('w_st_stocktransation', actions);
	
    //适应全屏
	Utils.autoPageSize(100);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});