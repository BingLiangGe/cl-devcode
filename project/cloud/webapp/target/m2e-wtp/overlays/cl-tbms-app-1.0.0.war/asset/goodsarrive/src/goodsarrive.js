/**
 * Title: goodsarrive
 * Author: henry.liu
 * Date: 2015-02-02
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("utils"),
		Clui = require("clui"),
		Filesystem = require('filesystem'),
		DataSet = require("./goodsarrive-ds");
    
    var dsCriteria = DataSet.dsDataCriteria;
    var dsGoodsArriveDetail = DataSet.dsGoodsArriveDetail;
    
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
   		   skipTextareaChange = Utils.limitTextAreaLines(dsCriteria,fieldName,skipTextareaChange,function(){
   			   Clui.show('单号最多输入1000行数');
   		   });
   	   }
   	   if(fieldName == "wayBillNoQuery") {
 		   console.log('定位运单号');
 		   events.doLocation();
 	   }
    });
	
	
	/**
	 * 事件组
	 */
	var events = {
			
			// 查询到货确认数据
			queryForm : function() {
				dsGoodsArriveDetail.query(dsCriteria.getRecord()).done(function(result){
					dsGoodsArriveDetail.selectAll(true);
					var stowageNo = dsGoodsArriveDetail.getFieldValue('stowageNo');
					if(stowageNo == null || stowageNo == ''){
						dsGoodsArriveDetail.indexFields('stowageNo');
					}
					if(result.main.length==0){	//说明没有查询到数据，给出提示信息
						Clui.show('无查询记录，请重新输入查询条件');
					}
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
				
				if(wayBillDs.confirm() && wayBillDetailDs.confirm()) {
					
					var wayBillGoods = wayBillDetailDs.dataList();
					var stowageNo = wayBillDs.getFieldValue('stowageNo');
					var wayBillNo = wayBillDs.getFieldValue('txtWaybillNo');
					
					// 根据配载单号查询该配载单号是否做过到车确认
					stowageDs.query({stowageNo:stowageNo,wayBillNo:wayBillNo}).done(function(){
						
						$.each(wayBillGoods,function(key,obj) {
							
							if(obj.arrivalCount != null && obj.arrivalCount != '' 
								&& obj.arrivalCount != 0  && obj.arrivalCount != '0'){
								// 新增一行
								dsGoodsArriveDetail.appendRecord();
								// 拷贝数据
								dsGoodsArriveDetail.setFieldValue('wayBillNo',obj.waybillNo);
								dsGoodsArriveDetail.setFieldValue('billDetailId',obj.billDetailId);
								dsGoodsArriveDetail.setFieldValue('goodsName',obj.goodsName);
								dsGoodsArriveDetail.setFieldValue('totalQuantity',0);
								dsGoodsArriveDetail.setFieldValue('arrivalCount',obj.arrivalCount);
								dsGoodsArriveDetail.setFieldValue('totalWeight',obj.weight);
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
								dsGoodsArriveDetail.setFieldValue('packageTypeName',obj.packageType);
								dsGoodsArriveDetail.setFieldValue('operator','');
								dsGoodsArriveDetail.setFieldValue('confirmTime',null);
								dsGoodsArriveDetail.setFieldValue('isAdditional',1);
								console.log(obj);
							}
						});
						
						dsGoodsArriveDetail.indexFields('stowageNo');
						//关闭追加窗口
						dialogStockQuery.close();
						
						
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
			},
			
			confirm : function() {
				 if(dsGoodsArriveDetail.selectedRecords() == null || dsGoodsArriveDetail.selectedRecords().length==0){
					 Clui.show('请选择货物');
					 return;
				 }
				 
				 Clui.confirm('货物将入库存,是否确认？',function() {
					 dsGoodsArriveDetail.submitSelected('/cl-restapi/goodsarrive/confirm.do').done(function(model){
						dsGoodsArriveDetail.query(dsCriteria.getRecord());
						Clui.alert(model.extraInfo.success);
					 });
				 });
			},
			
			exportData : function(){
				Filesystem.init();
			    Filesystem.done = function(root){
			    	var fileName = '到货确认信息.csv', data = dsGoodsArriveDetail.exportCsv(true, true);
			    	this.writeFile(fileName,data,'text/csv');
			    	var downUrl = root+'/'+fileName;
			    	Clui.exports(downUrl);
			    };
			},
			
			// 定位数据
			doLocation:function(){
				var wayBillNo = dsCriteria.getFieldValue('wayBillNoQuery');
				dsGoodsArriveDetail.cancel();
				dsGoodsArriveDetail.find('[wayBillNo] == "'+ wayBillNo +'"');
			},
			
			// 定位数据
			update:function(){
				var fldObj = dsGoodsArriveDetail.getField('arrivalCount');
				fldObj.disabled(false);
				dsGoodsArriveDetail.focusEditControl('arrivalCount');
			},
	};
	var eventMap = {
		"#btnSearch click" : events.queryForm,
		"#btnCancel click" : events.criteriaCancel,
		"#btnConfirm click" :events.confirm,
		"#btnAppend click" : events.appendRecord,
		"#btnSaveAppend click" : events.saveAppendRecord,
		"#btnExport click" : events.exportData,
		"#btnUpdate click" : events.update,
	};
	
	//启用事件
	Utils.fireEvent(eventMap);
	
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
	Utils.autoPageSize();
});