/**
 * Title: 子单打印
 * Author: Lance.Lin
 * Date: 2015-02-11
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./waybillchildbills-ds');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	// 取得各个数据集
	var dswaybillchildbills = DataSet.dswaybillchildbills,
	    dsCriteria = DataSet.dsCriteria;
	
	//用户信息
	var branchCode = Utils.getUser().branchCode;
	
	// 运单信息数据集 
	dswaybillchildbills.queryUrl('/cl-restapi/waybills/query.do');
	dswaybillchildbills.recordClass('com.chenlai.cloud.tms.waybill.WayBill');

	//查询条件
	dsCriteria.insertRecord();
	
	var setDefaultTime = function(){
		//设置时间的默认值
		datestart = new Date();
		datestart.setHours(0);
		datestart.setMinutes(0);
		datestart.setSeconds(1);
		//设置默认时间为当天23:59:59；
		dateend= new Date();
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		
		dsCriteria.setFieldValue('createTime', datestart, 0);
		dsCriteria.setFieldValue('createTime',dateend, 1);
	};
	setDefaultTime();//进页面执行一次
	
	 var skipTextareaChange = false;
	    dsCriteria.onFieldChange(function(fieldName, fieldValue){
	   	   if(!skipTextareaChange && fieldName == "wayBillNo") {
	   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
	   			   Clui.show('单号最多输入500行数');
	   		   });
	   	   }
	    });

	/**
	 * 事件组
	 */
	var events = {
		querywaybillchildbills : function() {
			//只能查询当前网点的信息
			dsCriteria.setFieldValue('branchCode', branchCode);
			$('body').showLoading();
			var doneEvent = dswaybillchildbills.query(dsCriteria.getRecord());
			if(doneEvent){
				doneEvent.done(function(){
					$('body').hideLoading();
				});
			}else{
				$('body').hideLoading();
			}
		},
		
		criteriaCancel : function() {
			dsCriteria.cancel();
			dsCriteria.setFieldValue('wayBillNo', '');
			setDefaultTime();//时间恢复默认值
		},
		
		doPrint: function() {
			// 取得模板ID
			var templateId = dsCriteria.getFieldValue('childBillNo');
			var datas = dswaybillchildbills.dataList();
			if(!datas || datas.length == 0) {
				Clui.show('没有数据可以打印。');
				return false;
			}
			
			// 拷贝数据
        	var records = [];
			Utils.clone(records, datas);
			
			// 将运单中的编号与名称进行转换
			var i = 0;
			dswaybillchildbills.iterate(function(){
				// 运单编号
				records[i].waybillNo = this.getFieldText('wayBillNo');
				// 寄件网点
				records[i].senderBranch = this.getFieldText('senderBranch');
				// 目的地
				records[i].receiverDestination = this.getFieldText('receiverDestination');
				// 目的网点
				records[i].receiverBranch = this.getFieldText('receiverBranch');
				// 寄件省份与城市
				records[i].senderProvince = this.getFieldText('senderProvince');
				records[i].senderCity = this.getFieldText('senderCity');
				// 收件省份与城市
				records[i].receiverProvince = this.getFieldText('receiverProvince');
				records[i].receiverCity = this.getFieldText('receiverCity');
				// 支付方式
				records[i].prepaidPayMethod = this.getFieldText('prepaidPayMethod');
				// 运输类型
				records[i].transportTypeId = this.getFieldText('transportTypeId');
				// 送货方式
				records[i].shippingMethodId = this.getFieldText('shippingMethodId');
				// 收货方式
				records[i].pickupMethodId = this.getFieldText('pickupMethodId');
				// 取件人
				records[i].pickupUserId = this.getFieldText('pickupUserId');
				
				// 取得货物的信息
				records[i].goodsTypeId = this.getFieldText('goodsTypeId');
				records[i].packageTypeId = this.getFieldText('packageTypeId');
				records[i].calFeeMode = this.getFieldText('calFeeMode');
				i++;
			});
			
			BizCommonUtils.printVoucher(records, 4, templateId);
		}
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.querywaybillchildbills, actionCode: 'childbillprint'},
		{selector: '#btnCancle', evt:'click', func:events.criteriaCancel, actionCode: 'childbillprint'},
		{selector: '#btnPrint', evt:'click', func:events.doPrint, actionCode: 'childbillprint'}
	];
	BizCommonUtils.createAction('wb_waybill_childbill_print', actions);
	
	//删除确认
	DataSet.showConfirmDelete = function(){
		Clui.confirm('您确认删除吗?',function(){
			dswaybillchildbills.deleteRecord();
		});
	}
	
	//适应全屏
	Utils.autoPageSize(105);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
