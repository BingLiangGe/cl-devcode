/**
 * Title: add order
 * Author: Vincent.Deng
 * Date: 2015-8-15
 * */
define(function(require){
	var dsOrder = null,  
	    dsOrderFee = null;
	
	// 引入所需要的第三方包
	var $ = require("$"),
	    jslet = require("jslet-ui"),
	    Utils = require("common").utils,
	    Clui = require("clui"),
	    Synchronizer = require("common").synchronizer,	    
	    Handlebars = require('handlebars'),
	    BizCache = require("common").bizcache;
	    
	
	// 获取参数
	var orderbocode = "d_odr_order";	
	
	// 数据集
	var DataSet = require("./orderadd-ds");
	
	var doSet = DataSet.doSet,
	    feeDs = DataSet.feeDs;
	
	// 从会话中读取当前网点编码、内部网点编码、租户编码
	var _branchCode = sessionStorage.getItem('branchCode');
	var _innerCode = sessionStorage.getItem('innerCode');
	var _tenantId = sessionStorage.getItem('tenantId');
	var _settlementCenter = sessionStorage.getItem('settlementCenter');
	var _asChildBill = 0;
	
	// 0需要警戒校验， !0 不需要警戒校验
	var warnstatus = 0;
	// 0未确认 1已确认
	var confirm = 0;
	
	//设置导航循环数组
	var navigation = [];
	
	// 面单属性设置数据集			
//	doSet.queryUrl("/cl-restapi/order/queryset.do");
//	doSet.query();
	
	// 定义查询地址
	var submitUrl = "/cl-restapi/order/save.do";
	
	var data = {
		orderbocode: orderbocode,				
		columnCount: 4,
		cusColumnCount: 2,
		headerHtml: DataSet.headerHtml,
		headertwoHtml: DataSet.headertwoHtml,
		senderCustomHtml: DataSet.senderCustomHtml,
		receiverCustomHtml: DataSet.receiverCustomHtml,
		receiverCustomtwoHtml: DataSet.receiverCustomtwoHtml,
		receiverCustomthreeHtml: DataSet.receiverCustomthreeHtml,
		goodHtml: DataSet.goodHtml,
		feeHtml: DataSet.feeHtml,		
		remarkHtml: DataSet.remarkHtml
    };
    var source = $('#tplOrder').html();
    var template = Handlebars.compile(source);
    
	// 展示运单界面
    $('#order').append(template(data));
	
    var inputSet;
	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '',
		contentId : 'setorder',
		width : "50%",
		height : 330,
		buttons:[]
	});
		
	/**
	 * 事件组
	 */
	var events = {			
		doSet:function(){
			doSet.queryUrl("/cl-restapi/order/queryset.do");
			doSet.query().done(function(data){
				doSet.dataList(data.main);
				dialog.show();			
			});
		},
		
		SaveSet:function(){
			doSet.submitUrl("/cl-restapi/order/saveset.do");
			doSet.submit().done(function(){
				dialog.close();
				Clui.show("设置成功");	
				doSet.queryUrl("/cl-restapi/order/queryset.do");
				doSet.query().done(function(data){			
					//设置导航
					var navigational = {};					
					var setnavigational = 0;
					navigational = data.main;				
					for( var i=0; i<navigational.length;i++){			
						//设置导航
						if(navigational[i]["navigational"]){
							   setnavigational++;
								var navigationalfieldCode = navigational[i].fieldCode;																	
								dsOrder.getField(navigationalfieldCode).tabIndex(i+1);
								navigation.push(navigationalfieldCode);																														
						}								
					}
					if(setnavigational > 0){
					for( var i=0; i<navigational.length;i++){			
						//设置导航					
		                if(navigational[i]["navigational"]==0 || navigational[i]["navigational"] =="" || navigational[i]["navigational"]==null){
							var navigationalfieldCodes = navigational[i].fieldCode;																
							dsOrder.getField(navigationalfieldCodes).tabIndex(-1);
						}					
					}	
					}
											
					//如果没有设置导航，则按照顺序执行
					if(setnavigational==0){
						for( var i=0; i<navigational.length;i++){			
							//设置导航										   
						    var navigationalfieldCode = navigational[i].fieldCode;																	
						    dsOrder.getField(navigationalfieldCode).tabIndex(i+1);
							navigation.push(navigationalfieldCode);																																											
						}
					}
					dsOrder.focusEditControl("orderNo");
				});						
			});
			
		},
		
		CancelSet:function(){
			dialog.close();	
			dsOrder.focusEditControl("orderNo");
		},
				
		//保存订单信息
		doSaveOrder : function() {
					    			    						
				var goodsinputValues = {};
				var inputValues = {};
				var inputSet = {};
			
				inputSet = doSet.dataList();
				var fieldName;
				if(inputSet!=null || inputSet != ""){
					for( var i=0; i<inputSet.length;i++){
						//设置跟踪
						if(inputSet[i]["trackable"]){
							fieldCode = inputSet[i]["fieldCode"];
								var fldValue = dsOrder.getFieldValue(fieldCode);
								inputValues[fieldCode] = fldValue;
						}	
					}
				}
													
				var params = {					
					'warnstatus' : warnstatus  
				};
			    
				dsOrder.submitUrl('/cl-restapi/order/save.do');
				dsOrder.submit().done(function(data){
					 var saveOk = data.extraInfo.success;
					 if(saveOk=="操作成功"){
						
						// 清除界面数据以防重复提交
						dsOrder.dataList(null);																	
						 //	dsOrderFee.dataList(null);						
					     // 填充运单费用列表的数据
						 loadPubFeeData();
						 for(var fieldName in inputValues){		        	
								var fldValue = inputValues[fieldName];
								dsOrder.setFieldValue(fieldName, fldValue);
						}
													
						// 还原标识位				
						warnstatus = 0;
							
						// 设置寄件网点
						var fldValue = dsOrder.getFieldValue("senderBranch");
						if(!fldValue) {
						dsOrder.setFieldValue("senderBranch", _branchCode);
						}
						
						 Clui.alert("保存成功！");	
						 //设置下单时间
					        var eta = new Date();
					        eta.setHours(eta.getHours());
					        eta.setMinutes(eta.getMinutes());
							eta.setSeconds(eta.getSeconds());
					        dsOrder.setFieldValue("createTime",eta);
												
						dsOrder.focusEditControl("orderNo");												
					 }else{
						 Clui.alert('保存失败！');
					 }				
				 });									
		},															
		    doResetOrder:function() {
			dsOrder.cancel();
			
			// 清空费用明细列表			
		    //dsOrderFee.dataList(null);
			
		    //dsOrderFee.appendRecord();			
		 		
			// 填充运单费用列表的数据
	        loadPubFeeData();
	        
	        // 还原标识位		
			warnstatus = 0;
		}
	}
	
	/**
	 * [F1:112],[F2:113],[F3:114],[F4:115],[F5:116],[F6:117]
	 * [F7:118],[F8:119],[F9:120],[F10:121],[F11:122],[F12:123]
	 */
//    var keyMap = {
//    	'114': function(){
//    		events.doPrintWayBill();
//    	},
//    	
//    	'115': function(){
//    		events.doPrintWayBillDetail();
//    	},
//    	
//    	'118': function(){
//    		events.doSaveSenderCustomer();
//    	},
//    	
//    	'119': function(){
//    		events.doSaveReceiverCustomer();
//    	},
//    	
//    	'120': function(){
//    		events.doSaveWayBill();
//    	}
//    };
//	Utils.fireKeyEvent(keyMap);
	
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
        {selector: '#btnSet', evt:'click', func:events.doSet, actionCode: ''},
        {selector: '#btnSaveSet', evt:'click', func:events.SaveSet, actionCode: ''},
        {selector: '#btnCancelSet', evt:'click', func:events.CancelSet, actionCode: ''},	
        
        {selector: '#btnSaveOrder', evt:'click', func:events.doSaveOrder, actionCode: ''},				
		{selector: '#btnPrintOrder', evt:'click', func:events.doPrintOrder, actionCode: ''},
		{selector: '#btnPrintOrderDetail', evt:'click', func:events.doPrintOrderDetail, actionCode: ''},				
		{selector: '#btnResetOrder', evt:'click', func:events.doResetOrder, actionCode: ''},
		
	];
	Utils.createAction('d_odr_order', actions);
    
    // 加载同步器
    var synchronizer = new Synchronizer(1);
    synchronizer.done(function(){

    	// 取得运单数据集
        dsOrder = jslet.data.getDataset(orderbocode);
        dsOrder.submitUrl(submitUrl);
      		             
		// 取得运单费用数据集
      //  dsOrderFee = jslet.data.getDataset(dsOrderFee);
        
        jslet.ui.install(null, parent.globalModule.pageDone);

        // 新增一条记录
        dsOrder.insertRecord();
        dsOrder.setFieldValue("totalWeight",1);
        dsOrder.setFieldValue("totalQuantity",1);
        
        dsOrder.focusEditControl("orderNo");
                        
        dsOrder.onFieldChange(function(fieldName, fieldValue){	  
    		
    		if(fieldName == "totalGoodsValue" && fieldValue > 0){
    			
    			feeDs.queryUrl("/cl-restapi/order/queryfee.do");
    			feeDs.query().done(function(data){
    				if(data){
    					var da = data.main;
        				var rate = da[0].rate;
        				dsOrder.setFieldValue("totalPremium",rate*fieldValue);
    				}    					
    			});			
    		}		   
        });
        
        //设置下单时间
        var eta = new Date();
        eta.setHours(eta.getHours());
        eta.setMinutes(eta.getMinutes());
		eta.setSeconds(eta.getSeconds());
        dsOrder.setFieldValue("createTime",eta);
        
        //导航设置
        
    	doSet.queryUrl("/cl-restapi/order/queryset.do");
		doSet.query().done(function(data){			
			//设置导航
			var navigational = {};
			
			var setnavigational = 0;
			navigational = data.main;				
			for( var i=0; i<navigational.length;i++){			
				//设置导航
				if(navigational[i]["navigational"]){
					   setnavigational++;
						var navigationalfieldCode = navigational[i].fieldCode;															
						dsOrder.getField(navigationalfieldCode).tabIndex(i+1);
						navigation.push(navigationalfieldCode);																												
				}								
			}
			if(setnavigational > 0){
			for( var i=0; i<navigational.length;i++){			
				//设置导航					
                if(navigational[i]["navigational"]==0 || navigational[i]["navigational"] =="" || navigational[i]["navigational"]==null){
					var navigationalfieldCodes = navigational[i].fieldCode;															
					dsOrder.getField(navigationalfieldCodes).tabIndex(-1);				
				}					
			}
			}
			//如果没有设置导航，则按照顺序执行
			if(setnavigational==0){
				for( var i=0; i<navigational.length;i++){			
					//设置导航										   
				    var navigationalfieldCode = navigational[i].fieldCode;															
				    dsOrder.getField(navigationalfieldCode).tabIndex(i+1);
				    navigation.push(navigationalfieldCode);																																										
				}
			}
			
		});
					
	    jslet.ui.rootFocusManager.onChangingFocus(function(ele, reverse, dataset, fieldName) {
	    	
            if((dataset.name() === 'd_odr_order'  && fieldName == navigation[navigation.length-1])) { //最后一个字段时
                
            	dsOrder.focusEditControl(navigation[0]); //切换焦点到第一个字段
                return false;
            }
            return true;
        });
    });
    
   
	// 动态创建数据集
	var dsfactory = require('datasetfactory');
	dsfactory.createDataset(orderbocode);
	dsfactory.onAllDatasetCreated = function(){
		synchronizer.endTask();
	};
//	dsfactory.onDatasetLoaded = function(boCode) {
//		if(boCode == feebocode) {
//	        synchronizer.endTask();
//		}
//	};
		
	// 填充运单费用列表的数据
	function loadPubFeeData() {
		// 取得配置费用的数据集
//        var dsPubFee = jslet.data.getDataset(feebocode);
//        var fees = dsPubFee.dataList();
//        if(fees && fees.length > 0){
//        	// 拷贝数据
//        	var records = [];
//			Utils.clone(records, fees);
//			
//	        // 费用数据
//	        var data = [];
//        	for(var index in records) {
//        		// 1-订单 2-接货 3-运单 4-短驳 5-干线 6-中转 7-送货 8-自提
//        		if(records[index].stage == 3 && records[index].isEnabled == 1) {
//                	dsWayBillFee.appendRecord();
//                	dsWayBillFee.last();
//                	dsWayBillFee.cloneRecord(records[index], dsWayBillFee.getRecord());
//                	dsWayBillFee.confirm();
//        		}
//        	}
//        	
//        	// 让最后一条费用项可见
//        	dsWayBillFee.appendRecord();
//        	dsWayBillFee.last();
//        	dsWayBillFee.deleteRecord();
//        	dsWayBillFee.first();
//        }
	}
		
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	// 目的地按编码及名称搜索
	window.doGetDestinationFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'destinationCode';
		else return 'destinationName';
	};
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
	// 货物按编码及名称搜索
	window.doGetStaffFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'staffCode';
		else return 'staffName';
	};
	// 货物按编码及名称搜索
	window.doGetGoodsFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'goodsCode';
		else return 'goodsName';
	};
});