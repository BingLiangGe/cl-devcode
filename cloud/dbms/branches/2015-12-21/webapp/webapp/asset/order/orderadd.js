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
	    Clui = require("clui"),
	    Synchronizer = require("common").synchronizer,	    
	    Handlebars = require('handlebars'),
	    BizUtils = require("bizUtils"),
	    Cache = require("bizcommon").bizcache;//引入缓存包;
	    
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	// 获取参数
	var orderbocode = "d_odr_order";	
	
	// 数据集
	var DataSet = require("./orderadd-ds");
	
	var doSet = DataSet.doSet,
	    feeDs = DataSet.feeDs,
	    billNoDs = DataSet.billNoDs,
	    dsSenderCustomer = DataSet.dsSenderCustomer,
	    dsGoodsName = DataSet.dsGoodsName;
	
	// 从会话中读取当前网点编码、内部网点编码、租户编码
	var _branchCode = user.branchCode;
	var _innerCode = user.innerCode;
	var _tenantId = user.tenantId;
	var _settlementCenter = user.settlementCenter;
	var _asChildBill = 0;
	
	// 0需要警戒校验， !0 不需要警戒校验
	var warnstatus = 0;
	// 0未确认 1已确认
	var confirm = 0;
	//送货方式与取货方式
	var shippingMethodId,pickupMethodId;
	
	//回写
	var reroad = 0;
	
	//设置导航循环数组
	var navigation = [];
	
	var fields = [];
	var fieldsva = [];
	var feeIds = [];
	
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
				if(inputSet!=null && inputSet!=""){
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
				
				
				dsOrder.setFieldValue("otherFee",fields);
				
				dsOrder.submitUrl('/cl-restapi/order/save.do');
				if(dsOrder.confirm()){
					$('body').showLoading();
					dsOrder.submit().done(function(data){
						if(!data){
							$('body').hideLoading();
							return;
						}
						 var saveOk = data.extraInfo.success;
						 if(saveOk=="操作成功"){						
							// 清除界面数据以防重复提交
							dsOrder.dataList(null);																	
							 //	dsOrderFee.dataList(null);						
						     // 填充运单费用列表的数据
							 loadPubFeeData();
							 for(var fieldName in inputValues){		       
								 
								 if(fieldName === "orderNo"){
									 reroad = 1;
								 }							 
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
							
							 Clui.show("保存成功！");	
							 //设置下单时间
						        var eta = new Date();
						        eta.setHours(eta.getHours());
						        eta.setMinutes(eta.getMinutes());
								eta.setSeconds(eta.getSeconds());
						        dsOrder.setFieldValue("createTime",eta);
						        dsOrder.setFieldValue("totalWeight",1);
						        dsOrder.setFieldValue("totalQuantity",1);
						        dsOrder.setFieldValue('shippingMethodId',shippingMethodId);//设置默认值
						        dsOrder.setFieldValue('pickupMethodId',pickupMethodId);//设置默认值
						        setOrderDefaultValue();
													
							    dsOrder.focusEditControl("orderNo");												
						 }else{
							 Clui.alert('保存失败！');
						 }
						 $('body').hideLoading();
				 });
			 }
		},	
		
		//打印
		doPrintOrder:function(){
			var datas = dsOrder.dataList();
			if(!datas || datas.length == 0) {
				Clui.alert('请先录入订单信息！', null, 'warning');
				return false;
			}
			// 拷贝数据
        	var records = [];
			Utils.clone(records, datas);
			//将编码转换为名称
			dsOrder.iterate(function(){
				records[0].dispatchBranch = this.getFieldText("dispatchBranch");//派送网点
				
//				records[0].goodsName = this.getFieldText("goodsName");//货物名称
				records[0].goodsTypeId = this.getFieldText("goodsTypeId");//货物类型
				records[0].transportTypeId = this.getFieldText("transportTypeId");//运输类型
				
				records[0].receiverProvince = this.getFieldText("receiverProvince");//收件人省份
				records[0].receiverCity = this.getFieldText("receiverCity");//收件人城市
				records[0].receiverDistrict = this.getFieldText("receiverDistrict");//收件人区县
				
				records[0].freightCurrencyId = this.getFieldText("freightCurrencyId");//运费币别
				records[0].settlementType = this.getFieldText("settlementType");//付款方式
				records[0].paymentCurrencyId = this.getFieldText("paymentCurrencyId");//货款币别
				records[0].payMethod = this.getFieldText("payMethod");//货款支付方式
			});
			
			BizCommonUtils.printReport({'d_odr_order': records},user.tenantId, '订单打印');
		},
		//订单子单打印
		doPrintOrderDetail:function(){
			var datas = dsOrder.dataList();
			if(!datas || datas.length == 0) {
				Clui.alert('请先录入订单信息！', null, 'warning');
				return false;
			}
			// 拷贝数据
        	var records = [];
			Utils.clone(records, datas);
			//将编码转换为名称
			dsOrder.iterate(function(){
				records[0].goodsName = this.getFieldText("goodsName");//货物名称
				records[0].goodsTypeId = this.getFieldText("goodsTypeId");//货物类型
				records[0].transportTypeId = this.getFieldText("transportTypeId");//运输类型
			});
			
			BizCommonUtils.printReport({'d_odr_order': records},user.tenantId, '订单子单打印');
		},
		
		doResetOrder:function() {
			dsOrder.cancel();
			
			  // 新增一条记录
	        dsOrder.insertRecord();
	        dsOrder.setFieldValue("totalWeight",1);
	        dsOrder.setFieldValue("totalQuantity",1);
	        setOrderDefaultValue();
	        
	        dsOrder.focusEditControl("orderNo");
	        
	        //设置下单时间
	        var eta = new Date();
	        eta.setHours(eta.getHours());
	        eta.setMinutes(eta.getMinutes());
			eta.setSeconds(eta.getSeconds());
	        dsOrder.setFieldValue("createTime",eta);
			// 填充运单费用列表的数据
	        loadPubFeeData();
	        
	        // 还原标识位		
			warnstatus = 0;
		}
	}
	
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
	BizCommonUtils.createAction('d_odr_order', actions);
	
	
	//计算费用
	function calcFees(totalWeight, totalQuantity){
		
		var dispatchBranch = dsOrder.getFieldValue("dispatchBranch");
		var receiverDestination = dsOrder.getFieldValue("receiverDestination");
		var customer = dsOrder.getFieldValue("senderCustomerId");
		var transportTypeId = dsOrder.getFieldValue("transportTypeId");
		var branchCode = user.branchCode;
		// 计算派件费
			var params3 = {
			   "branchCode" : branchCode,			 //网点编号(必填)
			   "calFeeMode" : "1",					 //计费方式(必填)重量算
			   "quoteType" : "1",					 //报价类型（必填） 可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价；7-货款手续费			  
			   "weight" : totalWeight,				 //重量（重量、体积、件数三者必选其一）			
			   "counts" : totalQuantity,			 //件数
			   "customer": customer,		         //客户
			   "destination": receiverDestination,	 //目的地(必填)
			   "senderBranch": branchCode,		     //寄件网点编号(必填)
			   "showAlert": false,				     //不弹框提示
			   "transportTypeId" : transportTypeId	 //运输方式
	   	   };
			
			BizUtils.calFee(params3,function(result,errMsg){
							
				if(errMsg){					
					dsOrder.setFieldValue("totalFreight", null);
				} else {
					dsOrder.setFieldValue("totalFreight", result);
				}
			});
		
	}
	
    
    // 加载同步器
    var synchronizer = new Synchronizer(11);
    synchronizer.done(function(){

    	// 取得运单数据集
        dsOrder = jslet.data.getDataset(orderbocode);
        dsOrder.submitUrl(submitUrl);
        
        jslet.ui.install(null,function(){
    		parent.globalModule.pageDone(menuId);
    	});

        // 新增一条记录
        dsOrder.insertRecord();
        dsOrder.setFieldValue("totalWeight",1);
        dsOrder.setFieldValue("totalQuantity",1); 
        dsOrder.setFieldValue('shippingMethodId',shippingMethodId);//设置默认值
        dsOrder.setFieldValue('pickupMethodId',pickupMethodId);//设置默认值
        setOrderDefaultValue();
                
        dsOrder.focusEditControl("orderNo");
    	             
        dsOrder.onFieldChange(function(fieldName, fieldValue){	  
        	        	      		
        	//判断订单号是否存在
        	if(fieldName == "orderNo" && fieldValue != null){
        		if(reroad == 0){
        			var orderNo = fieldValue;
            		billNoDs.queryUrl("/cl-restapi/order/findOrderNo.do");
            		billNoDs.query({"orderNo":orderNo}).done(function(data){
            			if(data.main.length > 0){
            			   
            			   Clui.show('该订单号已存在，请勿重复录入！');
            			   dsOrder.setFieldValue("orderNo", null);
            			   dsOrder.focusEditControl('orderNo');
            			}
            		})  
        		}      	       		
        	}
        	
        	//判断回单号是否存在
        	if(fieldName == "backBillNo" && fieldValue != null && fieldValue != ""){
        		var backBillNo = fieldValue;       		
        		billNoDs.queryUrl("/cl-restapi/order/findOrderBackBillNo.do");
        		billNoDs.query({"backBillNo":backBillNo}).done(function(data){
        			if(data.main.length > 0){
        			   dsOrder.focusEditControl('backBillNo');
        			   Clui.show('该回单号已存在，请勿重复录入！');
        			   dsOrder.setFieldValue("backBillNo", null);
        			   dsOrder.focusEditControl('backBillNo');		   
        			} else{
        				dsOrder.setFieldValue('backBillRemark','签收订单');
        			}
        		})       		
        	}
        	
        	if(fieldName == "backBillNo" && fieldValue == ""){       		  		
        		dsOrder.setFieldValue('backBillRemark','无需回单');        		       		        		
        	}
        	        	       	
    		if(fieldName == "totalGoodsValue" && fieldValue > 0){
    			
    			feeDs.queryUrl("/cl-restapi/order/queryfee.do");
    			feeDs.query().done(function(data){
    				if(data.main && data.main.length > 0){
    					var da = data.main,rate = da[0].rate;
        				var totalPremium = rate*fieldValue;
        				dsOrder.setFieldValue("totalPremium",totalPremium.toFixed(2));
    				}    					
    			});			
    		}	
    		
    	   	//计算一个默认运费(当目的地不为空时计算运费)
        	if((fieldName == "receiverDestination" ||  fieldName == "totalWeight" || fieldName == "senderCustomerId")){
        		//计算一个默认运费
        		var receiverDestination = dsOrder.getFieldValue("receiverDestination");
        		var totalWeight = dsOrder.getFieldValue("totalWeight");
        		var totalQuantity = dsOrder.getFieldValue("totalQuantity");
        		if(receiverDestination  && totalWeight ){        			
            		calcFees(totalWeight, totalQuantity);
        		} else{
        			// 清空运费字段
        			dsOrder.setFieldValue("totalFreight", null);
        		}
        	}
        	// 选择省份后过滤城市
        	if(fieldName === 'receiverProvince'){
        		// 过滤城市
                var dsCity = jslet.data.getDataset('pub_receivercity');
                dsCity.fixedFilter('[parentAreaCode]=="' + fieldValue + '"');
                dsCity.filtered(true);
                dsOrder.setFieldValue('receiverCity', undefined);
                
                // 设置默认的城市
                var provinceCode =  dsOrder.getFieldValue('receiverProvince');
                if(provinceCode){
                	var data = dsCity.dataList();
                	var NowCityData = data.filter(function(item){
                		return item.parentAreaCode === provinceCode;
                	});
                	dsOrder.setFieldValue('receiverCity', NowCityData[0].areaCode);
                }
        	}
        	// 选择城市后过滤区县
        	if(fieldName === 'receiverCity'){
        		// 过滤区县
        		var dsDistrict = jslet.data.getDataset('pub_district');
        		dsDistrict.fixedFilter('[parentAreaCode]=="' + fieldValue + '"');
        		dsDistrict.filtered(true);
        		dsOrder.setFieldValue('receiverDistrict', undefined);
        		
        		// 设置默认的区县
        		var cityCode =  dsOrder.getFieldValue('receiverCity');
        		if(cityCode){
        			var data = dsDistrict.dataList();
        			var NowDistrictData = data.filter(function(item){
        				return item.parentAreaCode === cityCode;
        			});
        			// 区县
        			dsOrder.setFieldValue('receiverDistrict', NowDistrictData[0].areaCode);
        		}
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
				    //dsOrder.getField(navigationalfieldCode).tabIndex(i+1);
				    navigation.push(navigationalfieldCode);																																										
				}
			}
			
		});
					
	    jslet.ui.rootFocusManager.onChangingFocus(function(ele, reverse, dataset, fieldName) {
	    	
//            if((dataset.name() === "d_odr_order"  && fieldName == navigation[navigation.length-1])) { //最后一个字段时
//                
//            	dsOrder.focusEditControl(navigation[0]); //切换焦点到第一个字段
//                return false;
//            }
            return true;
        });
    });
        
    
	
    /**
	 * 获得费用类型缓存
	 */
	Cache.queryData("d_pub_fee").done(function(data){
	
		// 动态创建数据集
		var dsfactory = require('bizcommon').datasetfactory;
		dsfactory.createDataset(orderbocode);
		
		var columns = [	                   	   
		                  { field: "totalFreight" }, { field: "freightCurrencyId" }, { field: "settlementType" }, { field: "paymentGoods" }, { field: "paymentCurrencyId" },{ field: "payMethod" },
		                  { field: "totalGoodsValue" },{ field: "totalPremium" }         
		           ];
		
		dsfactory.onAllDatasetCreated = function(){
			orderTblCfg1 = { type: "DBTable", dataset: orderbocode,onlySpecifiedCol: true,readOnly:false, rowHeight:28,
		            columns: columns
		    }; 
			var dsOrder = jslet.data.getDataset(orderbocode);
			
			if(data){
	    		// 2. 添加其他费用
	    		for (var i = 0, count = data.length; i < count; i++) {
					var feeObj = data[i];
					//目标为启用并且业环节为订单时
					if(feeObj.isEnabled ===1 && feeObj.stage === 1){
						var fieldName = 'feeId' + feeObj.feeId;
						var fieldLabel = feeObj.feeName;
						var cloumnObj = {name: fieldName, label: fieldLabel, type: 'N', length: 11, displayWidth: 8, alignment:"center", scale:2};
						dsOrder.addField(jslet.data.createField(cloumnObj));

		    			var column = {field: fieldName};
						columns.push(column);
						
						fields.push(fieldName);
					}				
				}
	    	}
			
			//添加送货方式与取货方式
			var cloumnShippingMethodObj = { name:'shippingMethodId', type:'N', label:'送货方式',required: true, displayWidth:10,visible : false};
			var cloumnPickupMethodObj = { name:'pickupMethodId', type:'N', label:'取货方式',required: true, displayWidth:10,visible : false};
			dsOrder.addField(jslet.data.createField(cloumnShippingMethodObj));
			dsOrder.addField(jslet.data.createField(cloumnPickupMethodObj));
			
			orderTblCfg = { type: "DBTable", dataset: orderbocode,onlySpecifiedCol: true,readOnly:false, rowHeight:28,
		            columns: columns
		    }; 
			synchronizer.endTask();
		};
    });
	
	// 获得省份
	var ProvinceData;
	Cache.queryData('view_province').done(function(data){
		if(data){
			ProvinceData = data;
		}
		synchronizer.endTask();
	});
	// 获得城市
	var CityData;
	Cache.queryData('view_city').done(function(data){
		if(data){
			CityData = data.filter(function(item){
				return item.parentAreaCode === ProvinceData[0].areaCode;
			});
		}
		synchronizer.endTask();
	});
	// 获得区县
	var DistrictData;
	Cache.queryData('view_district').done(function(data){
		if(data){
			DistrictData = data.filter(function(item){
				return item.parentAreaCode ===  CityData[0].areaCode;
			});
		}
		synchronizer.endTask();
	});
	// 获得运输类型
	var TransportTypeData;
	Cache.queryData('pub_transporttype').done(function(data){
		if(data){
			TransportTypeData = data;
		}
		synchronizer.endTask();
	});
	// 获得币别 
	var CurrencyData;
	Cache.queryData('pub_currency').done(function(data){
		if(data){
			CurrencyData = data;
		}
		synchronizer.endTask();
	});
	
	// 付款方式
	var SettlementTypeData;
	Cache.queryData('pub_settlementtype').done(function(data){
		if(data){
			SettlementTypeData = data;
		}
		synchronizer.endTask();
	});
	
	// 货款支付方式
	var PaymethodData;
	Cache.queryData('pub_paymethod').done(function(data){
		if(data){
			PaymethodData = data;
		}
		synchronizer.endTask();
	});
	
	// 货物类型
	var GoodsTypeData;
	Cache.queryData('d_pub_goodstype').done(function(data){
		if(data){
			GoodsTypeData = data;
		}
		synchronizer.endTask();
	});
	
	// 送货方式
	Cache.queryData("pub_shippingmethod").done(function(data){
		if(data && data.length > 0){
			shippingMethodId = data[0].shippingMethodId;//默认获取第一个
    	}else{
    		 Clui.alert('缓存中查找不送货方式的数据，请添加！');
    	}
		synchronizer.endTask();
	});
	
	// 取货方式
	Cache.queryData("d_pub_pickupmethod").done(function(data){
		if(data && data.length > 0){
			pickupMethodId = data[0].pickupMethodId;//默认获取第一个
    	}else{
    		 Clui.alert('缓存中查找不取货方式的数据，请添加！');
    	}
		synchronizer.endTask();
	});
	
	
	// 设置订单下了框默认值
	function setOrderDefaultValue(){
		 // 省份
        dsOrder.setFieldValue('receiverProvince', ProvinceData[0].areaCode);
        // 城市
        dsOrder.setFieldValue('receiverCity', CityData[0].areaCode);
        // 过滤城市
        var dsCity = jslet.data.getDataset('pub_receivercity');
        dsCity.fixedFilter('[parentAreaCode]=="' + ProvinceData[0].areaCode + '"');
        dsCity.filtered(true);
		
        // 区县
        dsOrder.setFieldValue('receiverDistrict', DistrictData[0].areaCode);
        // 过滤城市
        var dsDistrict = jslet.data.getDataset('pub_district');
        dsDistrict.fixedFilter('[parentAreaCode]=="' + CityData[0].areaCode + '"');
        dsDistrict.filtered(true);
        
        // 运输类型
        dsOrder.setFieldValue('transportTypeId', TransportTypeData[0] ? TransportTypeData[0].transportTypeId : undefined);
        // 运费币别
        dsOrder.setFieldValue('freightCurrencyId', CurrencyData[0] ? CurrencyData[0].currencyId : undefined);
        // 货款币别
        dsOrder.setFieldValue('paymentCurrencyId', CurrencyData[0] ? CurrencyData[0].currencyId : undefined);
        // 付款方式
        dsOrder.setFieldValue('settlementType', SettlementTypeData[0] ? SettlementTypeData[0].settlementTypeId : undefined);
        // 货款支付方式
        dsOrder.setFieldValue('payMethod', PaymethodData[0] ? PaymethodData[0].payMethodId : undefined);
        // 货物类型、这里当缓存中没有货物类型的时候会出错要修改
        dsOrder.setFieldValue('goodsTypeId', GoodsTypeData[0] ? GoodsTypeData[0].goodsTypeId : undefined);
        
        // 过滤寄件客户
        Cache.queryData("pub_customer").done(function(customers){
    		Cache.queryData("pub_branch").done(function(branchs){
    			// 填充数据
    			dsSenderCustomer.dataList(BizCommonUtils.filterByInnerCode(customers, branchs, _innerCode));
    		});
    	});
        
        // 过滤货物客户
        Cache.queryData("d_pub_goods").done(function(goods){
    		Cache.queryData("pub_branch").done(function(branchs){
    			// 填充数据    所有货物/所有网点/当前网点内部网点编号
    			dsGoodsName.dataList(BizCommonUtils.filterByInnerCode(goods, branchs, _innerCode));
    		});
    	});
	}
	
		
	// 填充运单费用列表的数据
	function loadPubFeeData() {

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