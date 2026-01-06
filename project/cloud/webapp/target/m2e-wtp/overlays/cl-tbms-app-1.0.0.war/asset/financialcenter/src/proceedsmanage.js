/**
 * Title: wayBill
 * Author: Infi.wang
 * Date: 2015-04-10
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('utils'),
		Clui = require('clui'),
		DataSet = require('./proceedsmanage-ds');

    var dsCollectOrder = DataSet.dsCollectOrder,
    	dsCollectCriteria = DataSet.dsCollectCriteria,
    	dsCollectOrderForAdd = DataSet.dsCollectOrderForAdd,
    	dsCustomerForMonthlyBill = DataSet.dsCustomerForMonthlyBill,
    	dsMonthlyBill = DataSet.dsMonthlyBill,
    	dsBackPaidList = DataSet.dsBackPaidList;
    
    //用户信息
	var userCode = sessionStorage.getItem('userCode'),
		tenantCode = sessionStorage.getItem('tenantCode'),
		branchCode = sessionStorage.getItem('branchCode');
	
    // 查询条件
    dsCollectCriteria.getField('collectTime').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
    dsCollectCriteria.insertRecord();
	
	//设置默认时间为当天00：00:00；
	var datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	dsCollectCriteria.setFieldValue('collectTime', datestart, 0);
	//设置默认时间为当天23：59:59；
	var dateend = new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);
	dsCollectCriteria.setFieldValue('collectTime', dateend, 1);
	//查询条件收入种类
	dsCollectCriteria.setFieldValue('collectType', 1);
	
	
    dsCollectOrder.queryUrl('/cl-restapi/collectorder/find.do');
    dsCustomerForMonthlyBill.queryUrl('/cl-restapi/collectorder/customer/find.do');
    dsCustomerForMonthlyBill.query().done(function(result){
    	if(result){
    		dsCustomerForMonthlyBill.dataList(result.main);
    	}
    });
    dsMonthlyBill.queryUrl('/cl-restapi/collectorder/monthlybill/find.do');
    dsMonthlyBill.query().done(function(result){
    	if(result){
    		dsMonthlyBill.dataList(result.main);
    	}
    });
    dsBackPaidList.queryUrl('/cl-restapi/collectorder/backpaid/find.do');
    dsBackPaidList.query().done(function(result){
    	if(result){
    		dsBackPaidList.dataList(result.main);
    	}
    });
    

    
    /**
	 * 事件组
	 */
	var events = {
		queryOrder: function(){
			if (dsCollectCriteria.confirm()) {
				var doneEvent = dsCollectOrder.query(dsCollectCriteria.getRecord());
				if(doneEvent){
					doneEvent.done(function(result){
						if(result && result.main){
							dsCollectOrder.dataList(result.main);
							console.log('查询成功');
						}
					})
				}
			}
		},
		
		queryCriteriaCancel: function(){
			if(dsCollectCriteria){
				dsCollectCriteria.deleteRecord();
			}
		},
		
		addCollectOrder: function(){
			dsCollectOrderForAdd.appendRecord();
		}
	};
	
	/**
	 * 动态给按钮加事件
	 */
	var eventMap = {
		'#btnSearch click' : events.queryOrder,
		'#btnCancle click': events.queryCriteriaCancel,
		'#btnAdd click': events.addCollectOrder,
		
	};
	Utils.fireEvent(eventMap);
    
    
	//dsCollectOrderForAdd内容改变后触发事件
	dsCollectOrderForAdd.onFieldChange(function(fieldName, fieldValue){
		if(fieldName == 'collectType'){
			changeCollectType(fieldValue);
		}
	})
	
	//收入种类选择后触发事件
	function changeCollectType(collectType){
		if(collectType === 1){
			//display: block;
			//monthlybill		backpaid
			$('.monthlybill').css('display', 'none');
			$('.backpaid').css('display', 'none');
			$('.business').css('display', 'block');
		}else if(collectType === 2){
			
			$('.backpaid').css('display', 'none');
			$('.business').css('display', 'none');
			$('.monthlybill').css('display', 'block');
		}else if(collectType === 3){
			$('.monthlybill').css('display', 'none');
			$('.business').css('display', 'none');
			$('.backpaid').css('display', 'block');
		}
	}
    
    
	// 展示jslet控件效果
	jslet.ui.install(null, parent.globalModule.pageDone);
	//适应全屏
	Utils.autoPageSize();
});
