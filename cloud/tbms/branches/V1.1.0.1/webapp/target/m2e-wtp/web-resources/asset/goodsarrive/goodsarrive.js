/**
 * Title: goodsarrive
 * Author: henry.liu
 * Date: 2015-02-02
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./goodsarrive-ds");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;
	
    var dsCriteria = DataSet.dsDataCriteria;
    var dsGoodsArriveDetail = DataSet.dsGoodsArriveDetail;
    var truckNoPda = '';
    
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
	
    // 初始化控件
    dsGoodsArriveDetail.dataList(null);
    dsGoodsArriveDetail.queryUrl('/cl-restapi/goodsarrive/query.do');
    dsGoodsArriveDetail.recordClass('com.chenlai.cloud.tms.arrive.goodsarrive.GoodsArriveDetail');
    
    
    var stowageDs = dsGoodsArriveDetail.clone('stowageDs',['vehicleNo','depatureBranch','targetBranch','viaBranch','etd','arrivalTime']);
    stowageDs.dataList(null);
    stowageDs.queryUrl('/cl-restapi/goodsarrive/findstowage.do');
    stowageDs.recordClass('com.chenlai.cloud.tms.arrive.vehiclearrive.VehicleArriveDetail');
    
	dsCriteria.getField('timeQuery').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
	dsCriteria.insertRecord();
	dsCriteria.setFieldValue('timeQuery', datestart, 0);
	dsCriteria.setFieldValue('timeQuery', dateend, 1);
	
	var rule = {condition: '[confirmState] == "1"',
		rules:[
			{field: 'arrivalCount', meta: {disabled: true}}
		]
	};
	
	var rule1 = {condition: '[confirmState] == "0"',
			rules:[
				{field: 'arrivalCount', meta: {disabled: false}}
			]
		};
	dsGoodsArriveDetail.contextRules([rule,rule1]);
	dsGoodsArriveDetail.enableContextRule();
		
	
	var wayBillDs = DataSet.wayBillDs;
	var wayBillDetailDs = DataSet.wayBillDetailDs;
	wayBillDs.queryUrl('/cl-restapi/goodsarrive/findappend.do');
	
	
	// 追加 - 运单信息弹出框
	var dialogStockQuery = Clui.createDialog({
		title: '运单详情',
		contentId: 'dialogStockQuery',
		width: '80%',
        height: 470,
        buttons:[]
	});
	
	// 运单信息弹出框
	DataSet.showDialogStockQuery = function(){
		wayBillDs.dataList(null);
		wayBillDetailDs.dataList(null);
		dialogStockQuery.show();
	};
	
	var skipQuery = false;
	
	wayBillDs.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipQuery && fieldName == "txtWaybillNo") {
   		   console.log('enter:查询追加运单信息');
   		   events.queryWayBill();
   	   }
    });
	
	
	var skipTextareaChange = false;
	dsCriteria.onFieldChange(function(fieldName, fieldValue){
   	   if(!skipTextareaChange && fieldName == "stowageNo") {
   		   skipTextareaChange = BizCommonUtils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入500行数');
   		   });
   	   }
   	   if(fieldName == "wayBillNoQuery") {
 		   console.log('定位运单号');
 		   events.doLocation();
 	   }
    });
	
	dsGoodsArriveDetail.getField('arrivalCount').customValidator(function(fldObj, fldValue){
		   var quantity = dsGoodsArriveDetail.getFieldValue('quantity');
		   var arrivalCount = fldValue;
		   if(arrivalCount > quantity){
			   dsGoodsArriveDetail.focusEditControl('arrivalCount');
			   return '已到件数不能大于运单件数！';
		   }
		   return null;
	});
	
	
	/**
	 * 事件组
	 */
	var events = {
			
			// 查询到货确认数据
			queryForm : function() {
				$('body').showLoading();
				dsGoodsArriveDetail.query(dsCriteria.getRecord()).done(function(result){
					$('body').hideLoading();
				});
			},
			
			// 查询追加运单信息
			queryWayBill : function(){
				var wayBillNo = wayBillDs.getFieldValue('txtWaybillNo');
				wayBillDs.query({wayBillNo:wayBillNo}).done(function(data){
					if(data.extraEntities.waybill == null || data.extraEntities.waybill.length==0){
						Clui.show('无此运单号信息');
						return;
					}
					wayBillDs.dataList(data.extraEntities.waybill);
					skipQuery = true;
					try {
						wayBillDs.setFieldValue('txtWaybillNo',wayBillNo);
					}finally{
						skipQuery = false;
					}
				});
			},
		
		
			// 保存追加信息 
			saveAppendRecord : function(){
				
				var wayBillGoods = wayBillDetailDs.dataList();
				var stowageNo = wayBillDs.getFieldValue('stowageNo');
				var wayBillNo = wayBillDs.getFieldValue('txtWaybillNo');
				var state = wayBillDs.getFieldValue('state');
				
				if(stowageNo == null || stowageNo == '' || wayBillNo == null || wayBillNo==''){
					Clui.show('请输入必填项!');
					return;
				}
				
				if(wayBillDs.confirm() && wayBillDetailDs.confirm()) {
					
					// 根据配载单号查询该配载单号是否做过到车确认
					$('body').showLoading();
					
					stowageDs.query({stowageNo:stowageNo,wayBillNo:wayBillNo}).done(function(){
						
						$('body').hideLoading();
						
						if (wayBillGoods.length == 1) {
							var arrivalCount =  wayBillGoods[0].arrivalCount;
							if(arrivalCount == null || arrivalCount == 0  || arrivalCount == '0'){
								Clui.show('请输入已到件数!');
								wayBillDetailDs.focusEditControl('arrivalCount');
								return;
							}
						}
						
						var count = 0;
						$.each(wayBillGoods,function(key,obj) {
							
							if(obj.arrivalCount != null && obj.arrivalCount != '' 
								&& obj.arrivalCount != 0  && obj.arrivalCount != '0'){
								
								
								
								//如果同一张配载单同一运单同一货物已存在，则不在追加
								var isExist = false;
								var newKey = stowageNo + wayBillNo + obj.billDetailId;
								dsGoodsArriveDetail.iterate(function(){
									var srcStowageNo = this.getFieldValue('stowageNo');
									var srcWayBillNo = this.getFieldValue('wayBillNo');
									var srcBillDetailId = this.getFieldValue('billDetailId');
									
									if(stowageNo.toLowerCase() === srcStowageNo.toLowerCase()){
										stowageNo = srcStowageNo;
									}
									
									var srcKey = srcStowageNo + srcWayBillNo + srcBillDetailId;
									if(newKey === srcKey){
										isExist = true;
									}
								});
								
								if(!isExist){
									count += 1;
									// 新增一行
									dsGoodsArriveDetail.appendRecord();
									// 拷贝数据
									dsGoodsArriveDetail.setFieldValue('wayBillNo',obj.waybillNo);
									dsGoodsArriveDetail.setFieldValue('billDetailId',obj.billDetailId);
									dsGoodsArriveDetail.setFieldValue('goodsName',obj.goodsName);
									dsGoodsArriveDetail.setFieldValue('totalQuantity','0');
									dsGoodsArriveDetail.setFieldValue('quantity',obj.quantity);
									dsGoodsArriveDetail.setFieldValue('arrivalCount',obj.arrivalCount);
									dsGoodsArriveDetail.setFieldValue('weight',obj.weight);
									dsGoodsArriveDetail.setFieldValue('stowageNo',stowageNo);
									dsGoodsArriveDetail.setFieldValue('vehicleNo',stowageDs.getFieldValue('vehicleNo'));// 通过配载信息获取
									dsGoodsArriveDetail.setFieldValue('confirmState','0');// 未确认
									dsGoodsArriveDetail.setFieldValue('depatureBranch',stowageDs.getFieldValue('depatureBranch'));
									dsGoodsArriveDetail.setFieldValue('senderCustomer',wayBillDs.getFieldValue('senderCustomer'));
									dsGoodsArriveDetail.setFieldValue('pickupAddress',wayBillDs.getFieldValue('pickupAddress'));
									dsGoodsArriveDetail.setFieldValue('receiverCustomer',wayBillDs.getFieldValue('receiverCustomer'));
									dsGoodsArriveDetail.setFieldValue('receiverAddress',wayBillDs.getFieldValue('receiverAddress'));
									dsGoodsArriveDetail.setFieldValue('targetBranch',stowageDs.getFieldValue('targetBranch'));//车辆目的网点 配载信息
									dsGoodsArriveDetail.setFieldValue('viaBranch',stowageDs.getFieldValue('viaBranch'));// 配载信息
									dsGoodsArriveDetail.setFieldValue('etd',stowageDs.getFieldValue('etd'));// 配载信息
									dsGoodsArriveDetail.setFieldValue('arrivalTime',stowageDs.getFieldValue('arrivalTime'));// 配载信息
									dsGoodsArriveDetail.setFieldValue('length',obj.length);
									dsGoodsArriveDetail.setFieldValue('weight',obj.weight);
									dsGoodsArriveDetail.setFieldValue('height',obj.height);
									dsGoodsArriveDetail.setFieldValue('volume',obj.volume);
									
									dsGoodsArriveDetail.setFieldValue('packageTypeId',obj.packageTypeId);
									dsGoodsArriveDetail.setFieldValue('goodsTypeId',obj.goodsTypeId);
									
									dsGoodsArriveDetail.setFieldValue('operator','');
									dsGoodsArriveDetail.setFieldValue('confirmTime',null);
									dsGoodsArriveDetail.setFieldValue('isAdditional',1);
									dsGoodsArriveDetail.setFieldValue('state',state);
									dsGoodsArriveDetail.selected(true);
									console.log(obj);
								}
							}
						});
						
						if(wayBillGoods.length > 1 && count == 0) {
							Clui.show('请至少输入一个已到件数！');
							wayBillDetailDs.focusEditControl('arrivalCount');
							return;
						}
						
						dsGoodsArriveDetail.indexFields('stowageNo');
						//关闭追加窗口
						dialogStockQuery.close();
					}).fail(function(data){
						$('body').hideLoading();
					});
				}
			},
			
			appendRecord : function() {
				DataSet.showDialogStockQuery();
			},
			
			criteriaCancel : function() {
				dsCriteria.cancel();
				dsCriteria.insertRecord();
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
				dsCriteria.setFieldValue('timeQuery', datestart, 0);
				dsCriteria.setFieldValue('timeQuery', dateend, 1);
				dsGoodsArriveDetail.dataList(null);
			},
			
			confirm : function() {
				
				
				 if(!dsGoodsArriveDetail.confirm()){
					 return;
				 }
				
				 if(dsGoodsArriveDetail.selectedRecords() == null || dsGoodsArriveDetail.selectedRecords().length==0){
					 Clui.show('请选择货物');
					 return;
				 }
				 
				 var selectGoods = dsGoodsArriveDetail.selectedRecords();
				 var goodsName = '';
				 for(var i=0,len=selectGoods.length;i<len;i++){
					 var goods = selectGoods[i];
					 if((goods.state == 50 || goods.state == '50') || (goods.state == 40 || goods.state == '40')) {
						 goodsName += goods.goodsName + ' ';
					 }
				 }
				 
				 if(goodsName != ''){
					 
					 Clui.confirm('货物 [' + goodsName + '] 所属的运单已经配送或者签收，不允许再做到货确认，是否继续？',function() {
						 
						 $('body').showLoading();
						 
						 dsGoodsArriveDetail.submitSelected('/cl-restapi/goodsarrive/confirm.do').done(function(model){
							 $('body').hideLoading();
							 if(!model) {  return;}
							 dsGoodsArriveDetail.query(dsCriteria.getRecord());
							 Clui.alert(model.extraInfo.success);
						 }).fail(function(){
							 dsGoodsArriveDetail.query(dsCriteria.getRecord());
							 $('body').hideLoading();
						 });
					 });
					 
				 } else{
					 Clui.confirm('货物将入库存,是否确认？',function() {
						 $('body').showLoading();
						 dsGoodsArriveDetail.submitSelected('/cl-restapi/goodsarrive/confirm.do').done(function(model){
							 $('body').hideLoading();
							 if(!model) { 
							        return;
							    }
							 dsGoodsArriveDetail.query(dsCriteria.getRecord());
							Clui.alert(model.extraInfo.success);
						 }).fail(function(){
							 dsGoodsArriveDetail.query(dsCriteria.getRecord());
							 $('body').hideLoading();
						 });
					 });
				 }
			},
			
			exportData : function(){
				var fileName = '到货确认信息.xlsx', data = dsGoodsArriveDetail.exportCsv(true, true);
				ENI.exports(data, fileName);
			},
			
			// 定位数据
			doLocation:function(){
				var wayBillNo = dsCriteria.getFieldValue('wayBillNoQuery');
				dsGoodsArriveDetail.cancel();
				dsGoodsArriveDetail.find('[wayBillNo] == "'+ wayBillNo +'"');
			},
			
			// 修改数据
			update:function(){
				var fldObj = dsGoodsArriveDetail.getField('arrivalCount');
				fldObj.disabled(false);
				dsGoodsArriveDetail.focusEditControl('arrivalCount');
			},
			
			// 导入PDA数据
			importPdaData: function(){
				if(dsGoodsArriveDetail == null || dsGoodsArriveDetail.dataList() == null || dsGoodsArriveDetail.dataList().length == 0){
					Clui.show('数据结果为空，无法完成PDA数据匹配！',null,'warning');
					return;
				}
				var truckNo = dsCriteria.getFieldValue('truckNo');
				if(!truckNo){
					dialog.show();
					return;
				}
				getPdaData(truckNo);
			},
			
			dialogConfirm: function() {
				truckNoPda = $('#getTruckNo').val();
				if(truckNoPda.length == 0){
					return;
				}
				dialog.close();
				$('#getTruckNo').val('');
				
				getPdaData(truckNoPda);
				truckNoPda='';
			},
			
			closeDialog: function() {
				dialog.close();
				$('#getTruckNo').val('');
			},
	};
	
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.queryForm, actionCode: 'query'},
		{selector: '#btnCancel',  evt:'click', func:events.criteriaCancel, actionCode: 'query'},
		{selector: '#btnConfirm',  evt:'click', func:events.confirm, actionCode: 'edit'},
		{selector: '#btnAppend', evt:'click', func:events.appendRecord, actionCode: 'edit'},
		{selector: '#btnSaveAppend', evt:'click', func:events.saveAppendRecord, actionCode: 'edit'},
		{selector: '#btnExport', evt:'click', func:events.exportData, actionCode: 'query'},
		{selector: '#btnUpdate', evt:'click', func:events.update, actionCode: 'edit'},
		{selector: '#btnImport', evt:'click', func:events.importPdaData, actionCode: 'query'},
		{selector: '#DialogConfirm', evt:'click', func:events.dialogConfirm, actionCode: 'query'},
		{selector: '#DialogCancle', evt:'click', func:events.closeDialog, actionCode: 'query'},
	];
	
	BizCommonUtils.createAction('st_goodsarrival', actions);
	        	
	var dialog = Clui.createDialog({
		title: '请输入车辆编号：',
		contentId: 'dialog',
		width: 310,
        height: 100,
        buttons:[]
	});
	
	var getPdaData = function(truckNo){
		var setting  = {'truckNo':truckNo};
		
		$('body').showLoading();
		
		Utils.ajax({
			url: '/cl-restapi/goodsarrive/pdaimport.do',
			dataJson:setting,
			successHandler : function(data) {
				
				$('body').hideLoading();
				
				if(data){
					if(data.main != null){
						var wayBillGoodsData = data.main[0];
						var type  = wayBillGoodsData['^type^'];
						delete wayBillGoodsData['^type^'];
						
						var checkData = [];
						var uncheckData = [];
						
						//不扫描子单
						if(type == 0){
							dsGoodsArriveDetail.iterate(function(){
							 	var waybillNo = this.getFieldValue('wayBillNo');
							 	var isWayBillNoIn = false;
								$.each(wayBillGoodsData, function (key, value) {
									if(waybillNo == key){
										isWayBillNoIn = true;
									}
								});
								if(isWayBillNoIn) {
							 		this.selected(true);
							 		checkData.push(this.getRecord());
							 	} else {
							 		this.selected(false);
							 		uncheckData.push(this.getRecord());
							 	}
							})
						}
						//扫描子单
						if(type == 1){
							dsGoodsArriveDetail.iterate(function(){
							 	var billDetailId = this.getFieldValue('billDetailId');
							 	var isWayBillNoIn = false;
							 	var quantity = 0;
								$.each(wayBillGoodsData, function (key, value) {
									if(billDetailId == key){
										isWayBillNoIn = true;
										quantity = value;
									}
								});
								if(isWayBillNoIn) {
							 		this.selected(true);
							 		this.setFieldValue("arrivalCount",quantity);//设置已到件数
							 		checkData.push(this.getRecord());
							 	} else {
							 		this.selected(false);
							 		uncheckData.push(this.getRecord());
							 	}
							})
						}
						var allData = checkData.concat(uncheckData);
						dsGoodsArriveDetail.dataList(null);
						dsGoodsArriveDetail.dataList(allData);
						jslet('#arrTable').renderAll();
	  				}else{
						Clui.show('没有找到对应的PDA数据导入！',null,'warning');
					}
				}
			}
		})
	}
	
	
	Utils.autoPageSize(99);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});