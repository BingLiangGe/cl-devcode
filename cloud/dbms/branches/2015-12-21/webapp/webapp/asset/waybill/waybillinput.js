/**
 * Title: waybillinput  
 * Author: swing.luo
 * Date: 2015-08-21
 * 客户货款结算
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Clui = require("clui"),
		DataSet = require("./waybillinput-ds"),
		MemoryBox = require("./waybillinput-memory"),
		ENI = require('common').ENI,
		Utils = require("common").utils,
		Synchronizer = require("common").synchronizer,
		Cache = require("bizcommon").bizcache,
		BizUtils = require("bizUtils"),
		BizCommonUtils = require("bizcommon").bizutils;
	
	var menuId = Utils.request('menuId');
	var waybillDs = DataSet.waybillDs,
		presetDs = DataSet.presetDs,
		doSet = DataSet.doSetDs;
	
	//设置导航循环数组
	var navigation = [];
	var navigationCompare = []; //导航比对数组
	var navigationMark = false; //导航标识 
	
	// 当前网点的innerCode
	var user = Utils.getUser(),
		innerCode = user.innerCode , 
		userCode = user.userCode,
		branchData  = null,
		userList = null,
		settlementCenter = user.settlementCenter;
	
	//注册同步器
	var synchronizer = new Synchronizer(4);
	// 同步回调方法
	synchronizer.done(function(){
		if(innerCode){
			//  设置网点数据（子级网点）
			var innerBranch = BizCommonUtils.filterByInnerCode(branchData, branchData, innerCode);
			DataSet.innerBranchDs.dataList(innerBranch); 
			// 设置用户(子级用户)
			var innerUser = BizCommonUtils.filterByInnerCode(userList, branchData, innerCode);
			DataSet.userDs.dataList(innerUser);
			//默认添加一行记录
			waybillDs.appendRecord();
			//默认添加一行记录
			presetDs.appendRecord();
			presetDs.setFieldValue("senderBranch",innerCode);
		}
		waybillDs.focusEditControl("waybillNo");//光标定位
	});
	
	//所属仓库
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			branchData = data;
			// 设置网点数据（全部）
			DataSet.branchDs.dataList(branchData);
		}
		//结束任务
		synchronizer.endTask();
	});
	
	var firstGoodsType = null;
	// 货物类型
	Cache.queryData("d_pub_goodstype").done(function(data){
		if(data){
			firstGoodsType = data[0].goodsTypeCode;
			DataSet.goodsTypeDs.dataList(data);
    	}
		//结束任务
		synchronizer.endTask();
	});
	
	Cache.queryData("pub_user").done(function(data){
		if(data){
			userList = data;
		}
		//结束任务
		synchronizer.endTask();
	});
	
	var memoryData = {};
	var memoryFields = [];
	
	// 监听事件
	waybillDs.datasetListener(function(eventType, dataset) {
		
		 if(eventType==jslet.data.DatasetEvent.BEFOREINSERT){
			 // 是否启用
			if(!MemoryBox.isEnable()){
				return ;
			} 
			var dataList = this.dataList();
			if(dataList.length < 1 ){
				return;
			}
			// 重新清空
			memoryData = [];
			memoryFields = MemoryBox.getValues();
			for(index in  memoryFields){
				var fieldName = memoryFields[index];
				var fieldValue = this.getFieldValue(fieldName);
				memoryData[fieldName] = fieldValue;
			}
 		 }else if(eventType==jslet.data.DatasetEvent.AFTERINSERT){
 			// 发送时间
 			var sendTime = 	presetDs.getFieldValue("sendTime") || new Date(), 
 				senderBranch = 	presetDs.getFieldValue("senderBranch") || innerCode,
 				routeNo = 	presetDs.getFieldValue("routeNo");
 			this.setFieldValue("sendTime",sendTime);
 			this.setFieldValue("senderBranch",senderBranch);
 			this.setFieldValue("routeNo",routeNo);
 			this.setFieldValue("goodsType",firstGoodsType);
 			this.setFieldValue("createBranch",innerCode);
 			this.setFieldValue("createTime",new Date());
 			
 			// 录入人
 			this.setFieldValue("creatorCode",userCode);
 			this.setFieldValue("prepaidPayMethod",1); // 默认为1=现金
 			this.setFieldValue("goodsPaymethod",1); // 默认为1=现金
 			this.setFieldValue("freightPaymethod",1); // 默认为1=寄付
 			
 			for(index in  memoryFields){
 				var fieldName = memoryFields[index];
 				console.log(fieldName +" -- "+ memoryData[fieldName]);
				this.setFieldValue(fieldName, memoryData[fieldName]);
 			}
 		 }
 	});
	
	
	var events = {
		doCheckAll:function(){
			MemoryBox.checkAll();
		},
		doClear:function(){
			MemoryBox.clearAll();
		},
		doNew: function(){
			waybillDs.appendRecord();
		},
		doDelete: function(){
			var records = waybillDs.selectedRecords();
			if(!records || records.length < 1 ){
				Clui.alert("请选择需要删除的记录",null,"error");
				return false;
			}
			Clui.confirm("确认删除选择的记录？",function(){
				waybillDs.deleteSelected();	
			});
		},
		/**
		 *保存
		 */
		doSubmit: function(){
			waybillDs.submit().done(function(data){
				if(data){
					Clui.alert("保存数据成功.",function(){
						waybillDs.dataList([]);
					});
				}
			})
		},
		/**
		 * 导出
		 */
		dataExport: function(){
			var rows = waybillDs.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '地址分拣.xlsx' ,data = waybillDs.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		/**
		 * 导航设置
		 */
		doSet:function(){
			doSet.queryUrl("/cl-restapi/order/queryset.do");
			doSet.query().done(function(data){
				doSet.dataList(data.main);
				dialog.show();			
			});
		},
		/**
		 * 导航确认
		 */
		SaveSet:function(){
			doSet.submitUrl("/cl-restapi/order/saveset.do");
			doSet.submit().done(function(data){
				if(data){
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
									waybillDs.getField(navigationalfieldCode).tabIndex(i+1);
									navigation.push(navigationalfieldCode);																														
							}								
						}
						if(setnavigational > 0){
							for( var i=0; i<navigational.length;i++){			
								//设置导航					
				                if(navigational[i]["navigational"]==0 || navigational[i]["navigational"] =="" || navigational[i]["navigational"]==null){
									var navigationalfieldCodes = navigational[i].fieldCode;																
									waybillDs.getField(navigationalfieldCodes).tabIndex(-1);
								}					
							}	
						}
												
						//如果没有设置导航，则按照顺序执行
						if(setnavigational==0){
							for( var i=0; i<navigational.length;i++){			
								//设置导航										   
							    var navigationalfieldCode = navigational[i].fieldCode;																	
							    waybillDs.getField(navigationalfieldCode).tabIndex(i+1);
								navigation.push(navigationalfieldCode);																																											
							}
						}
						waybillDs.focusEditControl("waybillNo");
					});	
				}
			});
		},
		/**
		 * 导航取消
		 */
		CancelSet:function(){
			dialog.close();	
			waybillDs.focusEditControl("waybillNo");
		}
	};
	
	
	var actions =  [
		{selector: '#btnCheckAll', evt:'click', func:events.doCheckAll, actionCode: 'edit'},
		{selector: '#btnClear', evt:'click', func:events.doClear, actionCode: 'edit'},         
		{selector: '#btnNew', evt:'click', func:events.doNew, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.doDelete, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:events.doSubmit, actionCode: 'edit'},
		{selector: '#btnSet', evt:'click', func:events.doSet, actionCode: 'edit'},
		{selector: '#btnSaveSet', evt:'click', func:events.SaveSet, actionCode: 'edit'},
	    {selector: '#btnCancelSet', evt:'click', func:events.CancelSet, actionCode: 'edit'}
	];
	
	
	/**
	 * [F1:112],[F2:113],[F3:114],[F4:115],[F5:116],[F6:117]
	 * [F7:118],[F8:119],[F9:120],[F10:121],[F11:122],[F12:123]
	 */
    var keyMap = {
    	'120': function(){
    		events.doSubmit();
    	}
    };
	Utils.fireKeyEvent(keyMap);
	
	// 重量修改是将计费重量修改成一致
	waybillDs.onFieldChange( function(fldName, fldValue){
		if(fldName == "totalWeight"){
			this.setFieldValue("calWeight",fldValue);
		}else if(fldName == 'insureMoney'){
			if(fldValue){
				calBaoFee(fldValue);
			}else{
				waybillDs.setFieldValue("premium",0);
			}
		}
		//派件费  
		if(fldName == 'totalWeight' || fldName == 'receiverDestination' || fldName == 'shippingMethodId' || 
				fldName == 'transportTypeId' || fldName == 'pickupMethodId' || fldName == 'senderCustomerId'){
			if(fldValue){
				apDeliveryFee();
			}else{
				waybillDs.setFieldValue("apDeliveryFee",0);
			}
		}
		//货款手续费
		if(fldName == 'goodsPayment'){
			if(fldValue){
				arGoodsPaymentFee(fldValue);
			}else{
				waybillDs.setFieldValue("arGoodsPaymentFee",0);
			}
		}
		//到付款手续费
		if(fldName == 'collectAmount'){
			if(fldValue){
				arCollectFee(fldValue);
			}else{
				waybillDs.setFieldValue("arGoodsPaymentFee",0);
			}
		}
		
		//中转费
		if(fldName == 'totalWeight' || fldName == 'senderBranch'|| fldName == 'receiverDestination' || 
				fldName == 'shippingMethodId' || fldName == 'transportTypeId' || fldName == 'pickupMethodId'){
			if(fldValue){
				arTransferFee();
			}else{
				waybillDs.setFieldValue("arTransferFee",0);
			}
		}
	});
	
	//计算保费
	var calBaoFee = function(insureMoney){
		BizUtils.calServiceFee(insureMoney,"CL4",function(result,errMsg){
			if(!errMsg){
				waybillDs.setFieldValue("premium",result);
			}
		});
	}
	
	//计算派件费
	var apDeliveryFee = function(){
		var params3 = {
		   "branchCode" : settlementCenter,									//网点编号(必填)
		   "calFeeMode" : "1",											    //计费方式(必填)重量算
		   "quoteType" : "3",						                        //报价类型（必填） 可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价；7-货款手续费
		   "shippingMethodId" : waybillDs.getFieldValue("shippingMethodId"),//送货方式
		   "transportTypeId" : waybillDs.getFieldValue("transportTypeId"),	//运输方式
		   "pickupMethodId" : waybillDs.getFieldValue("pickupMethodId"),	//收货方式
		   "weight" : waybillDs.getFieldValue("totalWeight"),				//重量（重量、体积、件数三者必选其一）
		   "destination": waybillDs.getFieldValue("receiverDestination"),	//目的地(必填)
		   "showAlert": false,						                    	//不弹框提示
		   "customer": waybillDs.getFieldValue("senderCustomerId")          //客户ID(基础的客户组)
		   };
		BizUtils.calFee(params3,function(result,errMsg){
			if(!errMsg){
				waybillDs.setFieldValue("apDeliveryFee",result);
			}else{
				waybillDs.setFieldValue("apDeliveryFee",0);
			}
		});
	}
	
	//计算货款手续费
	var arGoodsPaymentFee = function(goodsPayment){
		BizUtils.calServiceFee(goodsPayment,"CL6",function(result,errMsg){
			if(!errMsg){
				waybillDs.setFieldValue("arGoodsPaymentFee",result);
			} 
		});
	}
	
	//计算到付款手续费
	var arCollectFee = function(collectAmount){
		BizUtils.calServiceFee(collectAmount,"CL5",function(result,errMsg){
			if(!errMsg){
				waybillDs.setFieldValue("arCollectFee",result);
			}
		});
	}
	
	//计算中转费
	var arTransferFee = function(){
		var params2 = {
		   "branchCode" : settlementCenter,									//网点编号(必填)
		   "calFeeMode" : "1",												//计费方式(必填)重量算
		   "quoteType" : "2",						                        //报价类型（必填） 可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价；7-货款手续费
		   "shippingMethodId" : waybillDs.getFieldValue("shippingMethodId"),//送货方式
		   "transportTypeId" : waybillDs.getFieldValue("transportTypeId"),	//运输方式
		   "pickupMethodId" : waybillDs.getFieldValue("pickupMethodId"),	//收货方式
		   "weight" : waybillDs.getFieldValue("totalWeight"),				//重量（重量、体积、件数三者必选其一）
		   "destination": waybillDs.getFieldValue("receiverDestination"),	//目的地(必填)
		   "senderBranch": waybillDs.getFieldValue("senderBranch"),	        //寄件网点编号
		   "showAlert": false						                    	//不弹框提示
		   };
		BizUtils.calFee(params2,function(result,errMsg){
			if(!errMsg){
				waybillDs.setFieldValue("arTransferFee",result);
			}else{
				waybillDs.setFieldValue("arTransferFee",0);
			}
		});
	}
	
	Utils.autoPageSize(150);
	BizCommonUtils.createAction('d_waybill', actions);
	//*******************************************************画面导航设置开始
	//创建弹出窗（导航窗口）
	var dialog = Clui.createDialog({
		title : '',
		contentId : 'setorder',
		width : "30%",
		height : 330,
		buttons:[]
	});
	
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
					waybillDs.getField(navigationalfieldCode).tabIndex(i+1);
					navigation.push(navigationalfieldCode);																												
			}								
		}
		if(setnavigational > 0){
			for( var i=0; i<navigational.length;i++){			
				//设置导航					
	            if(navigational[i]["navigational"]==0 || navigational[i]["navigational"] =="" || navigational[i]["navigational"]==null){
					var navigationalfieldCodes = navigational[i].fieldCode;															
					waybillDs.getField(navigationalfieldCodes).tabIndex(-1);				
				}					
			}
		}
		//如果没有设置导航，则按照顺序执行
		if(setnavigational==0){
			for( var i=0; i<navigational.length;i++){			
				//设置导航										   
			    var navigationalfieldCode = navigational[i].fieldCode;															
			    waybillDs.getField(navigationalfieldCode).tabIndex(i+1);
			    navigation.push(navigationalfieldCode);																																										
			}
		}
		navigationCompare.push(navigation[0]);//存入已经比对过的字段
  });
	
  //光标导航功能 
  var index = 0;
  jslet.ui.rootFocusManager.onChangingFocus(function(ele, reverse, dataset, fieldName) {
	  //找出下标
	  for(var i in navigation){
		  if(navigation[i] == fieldName){
			  index = Number(i)+1;
		  }
	  }
      if(dataset.name() === "waybillDs"  && navigation != null && navigationCompare.length == navigation.length) {
    	  waybillDs.appendRecord();
    	  waybillDs.focusEditControl(navigation[0]); //切换焦点到第一个字段
    	  navigationCompare = [];//清空对比数组
    	  navigationCompare.push(navigation[0]);
    	  navigationMark = false;
    	  return false;
      }
      else if(dataset.name() === "waybillDs" && fieldName != navigation[navigation.length-1]){//执行设置字段焦点
    	  waybillDs.focusEditControl(navigation[index]); //切换焦点
    	  for(var i in navigationCompare){
    		  if(navigation[index] == navigationCompare[i]){
    			  return false;
    		  }
    	  }
    	  navigationCompare.push(navigation[index]);//存入已经比对过的字段
    	  return false;
      }
      else if(dataset.name() === "waybillDs"){//防止未执行完设置字段所用
    	  for(var i in navigation){
    		  for(var j in navigationCompare){
    			  if(navigation[i] == navigationCompare[j]){
    				  navigationMark = true;
    				  break;
    			  }else{
    				  waybillDs.focusEditControl(navigation[i]);
    				  navigationCompare.push(navigation[i]);//存入已经比对过的字段
    				  return false;
    			  }
    		  }
    		  if(navigationMark){
    			  continue;
    		  }
    	  }
      }
      return true;
  });
  //*******************************************************画面导航设置结束
  jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
		//结束任务
		synchronizer.endTask();
	});
});
