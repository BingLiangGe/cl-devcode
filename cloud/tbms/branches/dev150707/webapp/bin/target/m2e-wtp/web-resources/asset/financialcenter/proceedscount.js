/**
 * Title: wayBill
 * Author: Infi.wang
 * Date: 2015-04-10
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./proceedscount-ds');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
    var dsCollectOrder = DataSet.dsCollectOrder,
    	dsCollectCriteria = DataSet.dsCollectCriteria,
    	dsCollectOrderCount = DataSet.dsCollectOrderCount;
    
    //用户信息
	var userCode = user.userCode,
		tenantCode = user.tenantCode,
		branchCode = user.branchCode;
	
    // 查询条件
    dsCollectCriteria.getField('collectTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
    dsCollectCriteria.insertRecord();
	
	dsCollectOrderCount.queryUrl('/cl-restapi/collectorder/count/find.do');
    dsCollectOrder.queryUrl('/cl-restapi/collectorder/find.do');

    function setDefualtValue(){
    	//设置默认时间为上月当天00:00:00；
    	var datestart = new Date();
    	datestart.setMonth(datestart.getMonth() - 1);
    	datestart.setHours(0);
    	datestart.setMinutes(0);
    	datestart.setSeconds(0);
    	dsCollectCriteria.setFieldValue('collectTime', datestart, 0);
    	//设置默认时间为当天23:59:59；
    	var dateend = new Date();
    	dateend.setHours(23);
    	dateend.setMinutes(59);
    	dateend.setSeconds(59);
    	dsCollectCriteria.setFieldValue('collectTime', dateend, 1);
    	
    	DataSet.dsCollectCriteria.setFieldValue("collectType",null);
    	DataSet.dsCollectCriteria.setFieldValue("payMethod",null);
    }
    setDefualtValue();
    /**
	 * 事件组
	 */
	var events = {
		queryOrder: function(){
			if (dsCollectCriteria.confirm()) {
				$("body").showLoading();
				var doneEvent = dsCollectOrderCount.query(dsCollectCriteria.getRecord());
				if(doneEvent){
					doneEvent.done(function(result){
						$("body").hideLoading();
						if(result && result.main){
							dsCollectOrderCount.dataList(result.main);
						}
					});
					doneEvent.fail(function(){
						$("body").hideLoading();
					});
				}else{
					$("body").hideLoading();
				}
			}
		},
		
		queryCriteriaClear: function(){
			// 清空查询条件
			dsCollectCriteria.dataList(null);
			
			// 设置默认网点
			//dsCollectCriteria.setFieldValue('branchCode', branchCode);
			
			//设置默认时间为上月当天00:00:00；
			var datestart = new Date();
			datestart.setMonth(datestart.getMonth() - 1);
			datestart.setHours(0);
			datestart.setMinutes(0);
			datestart.setSeconds(0);
			dsCollectCriteria.setFieldValue('collectTime', datestart, 0);
			
			//设置默认时间为当天23:59:59；
			var dateend = new Date();
			dateend.setHours(23);
			dateend.setMinutes(59);
			dateend.setSeconds(59);
			dsCollectCriteria.setFieldValue('collectTime', dateend, 1);
			setDefualtValue();
		},
		
		doExport:function(){
			dsCollectOrderCount.iterate(function(){
			 	this.getField('orderAction').visible(false);
			}); 
			
			var fileName = '中心收款统计数据.xlsx', data = dsCollectOrderCount.exportCsv(true, true);
			ENI.exports(data, fileName);
			
			dsCollectOrderCount.iterate(function(){
			 	this.getField('orderAction').visible(true);
			}); 
		},
		
		detailExports: function(){
			var fileName = '中心收款统计明细数据.xlsx', data = dsCollectOrder.exportCsv(true, true);
			ENI.exports(data, fileName);
		}
	};
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryOrder, actionCode: 'proceedscount_query'},
		{selector: '#btnClear', evt:'click', func:events.queryCriteriaClear, actionCode: 'proceedscount_query'},
		{selector: '#btnExport', evt:'click', func:events.doExport, actionCode: 'proceedscount_query'},
		{selector: '#btnDetailExports', evt:'click', func:events.detailExports, actionCode: 'proceedscount_query'}
	];
	BizCommonUtils.createAction('proceedscount_menu', actions);
	
	/*-----------1. 中心收款单浮窗 start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//修改按钮，打开配载主数据页面
	var dialogStowage = Clui.createDialog({
		title: '收款明细',
		contentId: 'dialogOrder',
		width: '92%',
        height: 375,
        buttons:[]
	});
	/*-----------中心收款单浮窗end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	/*-----------2.查看某一网点的收款明细 start---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	DataSet.showPage = function(currBranchCode){
		dialogStowage.show();
		// 给当前明细网点编码赋值
		dsCollectCriteria.setFieldValue('detailBranchCode', currBranchCode);
		var doneEvent = dsCollectOrder.query(dsCollectCriteria.getRecord());
		if(doneEvent){
			doneEvent.done(function(result){
				if(result && result.main){
					dsCollectOrder.dataList(result.main);
				}
			});
		}
	};
	/*-----------修改中心收款单 end---------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	Utils.autoPageSize(95);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
