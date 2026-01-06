/**
 * Title: finroutepayableconfirm 干线费应付确认
 * Author: arvin.yang
 * Date: 2015-04-14
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui');
		DataSet = require('./finroutepayableconfirm-ds');
		
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');	
	var ENI = require('common').ENI;	
	
	var user = Utils.getUser();
	
	var dsFinRoutePayableConfirm = DataSet.dsFinRoutePayableConfirm,
		dsFinRoutePayableConfirmCriteria = DataSet.dsFinRoutePayableConfirmCriteria,
		dsFinRoutePayableConfirmDetail = DataSet.dsFinRoutePayableConfirmDetail;
	
	var isSettlementCenter = user.isSettlementCenter;
	//非中心收款人不可确认
//	if(isSettlementCenter == 0){
//		$("#btnConfirm").attr('disabled',true);
//	}
//	
	 // 初始化控件
	dsFinRoutePayableConfirm.dataList(null);
	dsFinRoutePayableConfirm.recordClass('com.chenlai.cloud.tms.financialcenter.FinRoutePayableConfirm');
	dsFinRoutePayableConfirm.queryUrl('/cl-restapi/finroutepayableconfirm/query.do');
	
	dsFinRoutePayableConfirmDetail.recordClass('com.chenlai.cloud.tms.financialcenter.FinRoutePayableDetail');
	// 网点信息集合
	//var dsBranch = DataSet.dsBranch;
	//dsBranch.queryUrl('/cl-restapi/stock/getbranch.do');
	//dsBranch.query();
	
	function setQueryTime(){
		datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(0);
		datestart.setMonth(datestart.getMonth()-1);
		//设置默认时间为当天23:59:59；
		dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		dsFinRoutePayableConfirmCriteria.setFieldValue('queryTime', datestart, 0);
		dsFinRoutePayableConfirmCriteria.setFieldValue('queryTime', dateend, 1);
	}
	
	setQueryTime();
	
    var historyCriteria = null;
		
    
	//隐藏已确认的复选框
    dsFinRoutePayableConfirm.onCheckSelectable(function(){
		return this.getFieldValue('confirmState') == '0'; 
	});
	
	/**
	 * 事件组
	 */
	var events = {
			// 根据条件查询干线费应付数据
			queryFinRoutePayableConfirmData: function() {
				$('body').showLoading();
				dsFinRoutePayableConfirm.query(dsFinRoutePayableConfirmCriteria.getRecord()).done(function(result){
					historyCriteria = dsFinRoutePayableConfirmCriteria.getRecord();
					$('#fieldSet').val("");
					$('body').hideLoading();
				});
			},
			
			criteriaCancel: function() {
				dsFinRoutePayableConfirmCriteria.cancel();
				setQueryTime();
			},
			
			// 干线费应付确认入库
			addFinRoutePayableConfirmData: function() {
				var bool = dsFinRoutePayableConfirm.selected();
				if(!bool) {
					Clui.alert('请选择待确认的数据。');
				} else {
					Clui.confirm('确认修改勾选数据的状态吗？',function(){
						dsFinRoutePayableConfirm.recordClass('com.chenlai.cloud.tms.financialcenter.FinRoutePayableConfirm');
						var doneEvent = dsFinRoutePayableConfirm.submitSelected('/cl-restapi/finroutepayableconfirm/add.do',false,historyCriteria);
						if (doneEvent) {
							doneEvent.done(function(result) {
								 if(!result) { 
								        return;
								    }
								if (result) {
									if (result.extraInfo.result) {
										Clui.alert(result.extraInfo.result);
										dsFinRoutePayableConfirm.query(dsFinRoutePayableConfirmCriteria.getRecord()).done(function(result){
											historyCriteria = dsFinRoutePayableConfirmCriteria.getRecord();
											$('#fieldSet').val("");
										});
									} else {
										Clui.alert(result.extraInfo.result);
									}
								} 
							});
							$('#fieldSet').val("");
						}
					});
				}
			},
			
			exports: function(){
				dsFinRoutePayableConfirm.iterate(function(){
				 	this.getField('detailAction').visible(false);
				}); 
				
				var fileName = '干线费应付确认.xlsx', data = dsFinRoutePayableConfirm.exportCsv(true, true);
				ENI.exports(data, fileName);
				
				dsFinRoutePayableConfirm.iterate(function(){
				 	this.getField('detailAction').visible(true);
				}); 
			},
			
			detailExports: function(){
				var fileName = '干线费应付确认明细.xlsx', data = dsFinRoutePayableConfirmDetail.exportCsv(true, true);
				ENI.exports(data, fileName);
			}
	};
	
//	var eventMap = {
//		"#btnSearch click" : events.queryFinRoutePayableConfirmData,
//		"#btnConfirm click" : events.addFinRoutePayableConfirmData,
//		"#btnExport click" : events.exports, 
//		"#btnDetailExports click" : events.detailExports,
//		"#btnCancel click" : events.criteriaCancel
//	};	
//	//启用事件
//	Utils.fireEvent(eventMap);	
	
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.queryFinRoutePayableConfirmData, actionCode: 'finroutepayableconfirm_query'},
	            	{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'finroutepayableconfirm_query'},
	            	{selector: '#btnConfirm', evt:'click', func:events.addFinRoutePayableConfirmData, actionCode: 'finroutepayableconfirm_edit'},
	            	{selector: '#btnExport', evt:'click', func:events.exports, actionCode: 'finroutepayableconfirm_edit'},
	            	{selector: '#btnDetailExports', evt:'click', func:events.detailExports, actionCode: 'finroutepayableconfirm_edit'}
	            ];

	BizCommonUtils.createAction('fin_Routepayablestatisticsconfirm', actions);
	
	
	
	//=======================================================================================
	//干线费应付确认明细的弹出窗口定义
	var dialogFinRoutePayableConfirmDetailWin = Clui.createDialog({
		title: '干线费应付明细',
		contentId: 'dialogFinRoutePayableConfirmDetail',
		width: 700,
        height: 375,
        buttons:[]
	});
	
	var receiveBranch = '';
	var payableBranch = '';
	DataSet.showPage = function(receiveBranch ,confirmState){
		//receiveBranch = receiveBranch;
		//payableBranch = payableBranch;
		// 打开对话框
		dialogFinRoutePayableConfirmDetailWin.show();
		// 加载数据
		doQueryFinRoutePayableConfirmDetail(receiveBranch ,confirmState);
	};
	
	// 查询运单货物明细数据
	function doQueryFinRoutePayableConfirmDetail(receiveBranch,confirmState){
		//var receiveBranch = '07550303';
		var y = receiveBranch;
		var x = confirmState;
		dsFinRoutePayableConfirmDetail.queryUrl('/cl-restapi/finroutepayableconfirm/querydetail.do?receiveBranch=' + receiveBranch+'&confirmState=' +confirmState);
		var doneEvent = dsFinRoutePayableConfirmDetail.query(historyCriteria);
		if(doneEvent){
			doneEvent.done(function(result){
				if(result&&result.main){
					dsFinRoutePayableConfirmDetail.dataList(result.main);
				}
			})
		}
	}
	
	//===========================================================================勾选几个，就将这几个的值累加赋值给fieldSet
	// 监听
	dsFinRoutePayableConfirm.datasetListener(doDatasetEvent);
	// 选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
			if (this.selected()) {
				count();
			} else {
				count();
			}
		}
	}
	//计算所勾选数据的累加和
	function count(){
		var finRoutePayableData = dsFinRoutePayableConfirm.selectedRecords();
		var totalCount =0;
		$.each(finRoutePayableData, function(key, value) {
		   totalCount += value.needPayTotal;
		});
		if(totalCount != 0){
			$('#fieldSet').text(totalCount);
		}else{
			$('#fieldSet').text("");
		}
	};
	//=============================================================================
		
	//适应全屏
	Utils.autoPageSize(250);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});
