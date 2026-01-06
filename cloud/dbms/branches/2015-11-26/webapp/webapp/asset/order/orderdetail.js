/**
 * Title: orderDetail
 * Author: Vincent.deng	
 * Date: 2015-08-21
 * */
define(function(require,exports,module){
	
	// 运单、运单明细及运单费用的数据集定义
	var dsOrder = null;
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		DetailView = {},
		Synchronizer = require("common").synchronizer,
		BizCache = require("bizcommon").bizcache,
		BizUtils = require("bizutils");
	
	var BizCommonUtils = require("bizcommon").bizutils;	
	var Utils = require('common').utils;
	var user = Utils.getUser();


	
	// 获取参数
	var orderbocode = 'd_odr_order';
	var dsCity, dsDistrict; //城市和区县的数据集
	
	// 定义查询地址
	var loadUrl = "/cl-restapi/order/load.do";
	var submitUrl = "/cl-restapi/order/save.do";
	var saveCustomerUrl = "/cl-restapi/order/savecustomer.do";
	
	// 从会话中读取当前网点编码、内部网点编码、租户编码
	var _branchCode = user.branchCode;
	var _innerCode = user.innerCode;
	var _tenantId = user.tenantId;
	var _settlementCenter = user.settlementCenter;
	var _asChildBill = 0;
	
	var confirm = 0;
	
	// 对话框弹出的数据
	var dialogOpenTime = 0;
	
	// 保存按钮的点击次数
	var btnClickTime = 0;
	
	//定义数组
	var fields = [];
	
	// 回单备注的下拉数据集
	var backBillRemarkFldCfg =[{ name: 'name', type: 'S', length: 30, displayWidth: 10}];
	var dsBackBillRemark = jslet.data.createDataset('dsBackBillRemark', backBillRemarkFldCfg, {keyField: 'name', codeField: 'name', nameField: 'name', autoRefreshHostDataset:true});
	var data = [{name: '无需回单'},{name: '传真清单'},{name: '随货清单'},{name: '签收订单'}];
	dsBackBillRemark.dataList(data);
	
	// 数据集
	var billNoFldCfg =[{ name: 'orderNo', type: 'N', length: 30, displayWidth: 10,label: '订单号',visible:false},
	                { name: 'backBillNo', type: 'N', length: 30, displayWidth: 10,label: '回单号',visible:false},
	               
	];
	var billNoDs = jslet.data.createDataset('billNoDs', billNoFldCfg);
	
	//手续费 
	var feeFldCfg =[{ name: 'feeid', type: 'N', length: 30, displayWidth: 10,label: '手续费id',visible:false},
	                { name: 'tenantid', type: 'N', length: 30, displayWidth: 10,label: '租户id',visible:false},
	                { name: 'branchcode', type: 'S', length: 30, displayWidth: 10,label: '财务中心',visible:false},
	                { name: 'feecode', type: 'S', length: 30, displayWidth: 10,label: '手续费编码',visible:false},
	                { name: 'rate', type: 'N', length: 30, displayWidth: 10,label: '费率'},
	                { name: 'feename', type: 'S', length: 30, displayWidth: 10,label: '手续费名称',visible:false}
	];
		
	var feeDs = jslet.data.createDataset('feeDs', feeFldCfg);
	
	//付款方式
	var settlementTypeDs = jslet.data.createEnumDataset('settlementTypeDs','1:到付, 2:寄付');
	//寄件客户
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 30, displayWidth: 10,label: '客户ID',visible:false},
	                { name: 'customerCode', type: 'S', length: 30, displayWidth: 10,label: '客户编号'},
	                { name: 'customerName', type: 'S', length: 30, displayWidth: 10,label: '客户名称'},
	                { name: 'tel', type: 'S', length: 30, displayWidth: 10,label: '电话',visible:false},
	                { name: 'address', type: 'N', length: 30, displayWidth: 10,label: '地址',visible:false},
	];
	var dsSenderCustomer = jslet.data.createDataset('dsSenderCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerCode', nameField: 'customerName', autoRefreshHostDataset:true});
	//货物名称
	var goodsNameCfg =[{ name: 'goodsId', type: 'N', length: 30, displayWidth: 10,label: '货物ID',visible:false},
	                { name: 'goodsCode', type: 'S', length: 30, displayWidth: 10,label: '货物编号'},
	                { name: 'goodsName', type: 'S', length: 30, displayWidth: 10,label: '货物名称'},
	];
	var dsGoodsName = jslet.data.createDataset('dsGoodsName', goodsNameCfg, {keyField: 'goodsCode', codeField: 'goodsCode', nameField: 'goodsName', autoRefreshHostDataset:true});
	
	// 普通
	var headerHtml = 'fields:[{field:"orderNo"}]';
	
	// 普通--two
	var headertwoHtml = 'fields:[{field:"customerOrderNo"},{field:"receiverDestination"},{field:"dispatchBranch"},{field:"createTime"}]';
	
	// 寄件客户
	var senderCustomHtml = 'fields:[{field:"senderCustomerId"},{field:"senderTel"},{field:"senderAddress"}]';
	
	// 收件客户--第一行
	var receiverCustomHtml = 'fields:[{field:"receiverCustomer"},{field:"receiverTel"}]';
	
	// 收件客户--第二行
	var receiverCustomtwoHtml = 'fields:[{field:"receiverProvince"},{field:"receiverCity"},{field:"receiverDistrict"},{field:"receiverStreet"}]';
	
	// 收件客户--第二行
	var receiverCustomthreeHtml = 'fields:[{field:"receiverAddress"}]';
	
	//货物
	var goodHtml = 'fields:[{field:"goodsName"},{field:"goodsTypeId"},{field:"totalWeight"},{field:"totalQuantity"},{field:"transportTypeId"},{field:"orderDetailNo"},{field:"backBillNo"},{field:"backBillRemark"}]';
			
	// 费用
	var feeHtml = 'fields:[{field:"totalFreight"},{field:"freightCurrencyId"},{field:"paymentGoods"},{field:"paymentCurrencyId"},{field:"payMethod"},{field:"totalGoodsValue"},{field:"totalPremium"}]';
				
	// 备注
	var remarkHtml = 'fields:[{field:"comments"}]';
	
	// 配置各列展示的数量
	var columnCount = 4;
	var sendColumnCount = 1;
	var cusColumnCount = 2;
		
	// 对话框展示内容的html代码
	var content = '<div class="panel panel-default">';
	content += '<div class="panel-heading"><i class="fa"></i>';
	content += '<div id="permision-group" class="btn-group btn-group-sm fn-abs-right">';
	content += '<button class="button button-default" id="btnSaveOrder"><i class="fa fa-check"></i> 保存继续F9</button>';
	content += '<button class="button button-default" id="btnPrintOrder"><i class="fa fa-print"></i> 订单打印F3</button>';
	content += '<button class="button button-default" id="btnPrintOrderDetail"><i class="fa fa-print"></i> 子单打印F4</button>';
	//content += '<button class="button button-default" id="btnResetOrder"><i class="fa fa-undo"></i> 取消</button>';	
	
	content += '</div>';
	content += '</div>';
	content += '<div class="panel-body">';
	content += '<div class="form-horizontal" id="order">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"' + columnCount + '",onlySpecifiedFields: true,' + headerHtml + '\' style="margin-top:1px"></div>';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"' + columnCount + '",onlySpecifiedFields: true,' + headertwoHtml + '\' style="margin-top:1px"></div>';
	
	content += '<div class="form-group form-group-sm">';
	content += '<div class="col-xs-3 col-billno">';
	content += '<div class="panel-horizontal panel-default body-yellow">';
	content += '<div class="panel-heading"><i class="fa fa-send"></i>寄件人</div>';
	content += '<div class="panel-body body-yellow">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"' + sendColumnCount + '",onlySpecifiedFields: true,' + senderCustomHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';

	content += '<div class="col-xs-9">';
	content += '<div class="panel-horizontal panel-default body-blue">';
	content += '<div class="panel-heading"><i class="fa  fa-suitcase"></i>收件人</div>';
	content += '<div class="panel-body body-blue">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"2", onlySpecifiedFields: true,' + receiverCustomHtml + '\'></div>';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"4", onlySpecifiedFields: true,' + receiverCustomtwoHtml + '\'></div>';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"1", onlySpecifiedFields: true,' + receiverCustomthreeHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
                 
	content += '<div class="panel panel-default">';
	content += '<div class="panel-heading"><i class="fa fa-glass"></i> 货物信息';
	content += '</div>';
	content += '<div class="panel-body form-group-sm">';	
	content += '<div class="clui-display-modify form-horizontal">';
	content += '<div class="form-group form-group-sm">';
	content += '<div class="col-xs-12">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"4",onlySpecifiedFields: true,' + goodHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	
	content += '<div class="panel panel-default">';
	content += '<div class="panel-heading"><i class="fa fa-glass"></i> 费用信息';
	content += '</div>';
	content += '<div class="panel-body form-group-sm">';	
	content += '<div class="clui-display-modify form-horizontal">';
	content += '<div class="form-group form-group-sm">';
	content += '<div class="col-xs-12">';
	content += '<div id="order_query" class="result form-horizontal" data-jslet="orderTblCfg"></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	
				
	content += '<div class="form-group form-group-sm">';
	content += '<div class="col-xs-6 col-billno-strict">';
	content += '<div data-jslet=\'type:"DBeditpanel",dataset:"' + orderbocode + '",columnCount:"1",onlySpecifiedFields: true,' + remarkHtml + '\'></div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	content += '</div>';
	
	// 为按钮绑定事件
	var $content = $(content);
	var actions =  [		  	
		{selector: '#btnPrintOrder', evt:'click', func:function(){events.doPrintOrder();}, actionCode: ''},
		{selector: '#btnPrintOrderDetail', evt:'click', func:function(){events.doPrintOrderDetail();}, actionCode: ''},	
		{selector: '#btnSaveOrder', evt:'click', func:function(){events.doSaveOrder();}, actionCode: ''},
	];
    
	/**
	 * 事件组
	 */
	var events = {		
		//保存订单信息				
		doSaveOrder:function() {
			if(dsOrder.confirm()){
				$('body').showLoading();
				dsOrder.setFieldValue("otherFee",fields);
				dsOrder.submit().done(function(data){
					if(!data){
						$('body').hideLoading();
						return;
					}
					var saveOk = data.extraInfo.success;
					if(saveOk=="操作成功"){
						Clui.alert("保存成功！");	
						dialog.close();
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
				
	//			records[0].goodsName = this.getFieldText("goodsName");//货物名称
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
		}
	}
	// 获得城市,区县
	var CityData,DistrictData;
	
    var dialog;
	DetailView.showPage = function(orderNo, action ,cancelCallback, reference){
		// 打开对话框
		// 弹出框
		dialog = dialog==undefined ? Clui.createDialog({
			title: '订单信息',
			bodyContent : $content,
			width: '90%',
	        height: '480',
	        buttons:[]
		}) : dialog;
		
		dialog.__attrVals.cancel = function(){
			
			var flag = btnClickTime > 0 ? true : false;
        	
        	cancelCallback && cancelCallback(flag,reference);
        	
        	// 关闭窗口之后保存次数置为0
        	btnClickTime = 0;
		}
		
		dialog.show();
		
		// 还原标识位
		sendsms = 0;
		
		if(action == 1) {
			// 明细
			$content.find('div.fn-abs-right').hide();
		} else {
			// 编辑
			$content.find('div.fn-abs-right').show();
		}
		
		// 第一次调用需要加载数据集
		if(dialogOpenTime == 0) {
			// 加载同步器
		    var synchronizer = new Synchronizer(6);
		    synchronizer.done(function(){
		    	synchronizerDone(orderNo, action);
		    });
		    
		    
		 // 获得省份
			var ProvinceData;
			BizCache.queryData('view_province').done(function(data){
				if(data){
					ProvinceData = data;
				}
				synchronizer.endTask();
			});
			

			BizCache.queryData('view_city').done(function(data){
				if(data){
					CityData = data
				}
				synchronizer.endTask();
			});
			BizCache.queryData('view_district').done(function(data){
				if(data){
					DistrictData = data;
				}
				synchronizer.endTask();
			});
		
			 /**
			 * 获得费用类型缓存
			 */
		    BizCache.queryData("d_pub_fee").done(function(data){
			
				// 动态创建数据集
		    	var dsfactory = require('bizcommon').datasetfactory;
				dsfactory.createDataset(orderbocode);
				
				var columns = [	                   	   
				                  { field: "totalFreight" }, { field: "freightCurrencyId" }, { field: "settlementType" }, { field: "paymentGoods" }, { field: "paymentCurrencyId" },{ field: "payMethod" },
				                  { field: "totalGoodsValue" },{ field: "totalPremium" },            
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
							
						 if(feeObj.isEnabled ===1){
							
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
					
					orderTblCfg = { type: "DBTable", dataset: orderbocode,onlySpecifiedCol: true,readOnly:false, rowHeight:28,
				            columns: columns
				    }; 
					
					synchronizer.endTask();
				};

		    });
		    
		    // 过滤寄件客户
		    BizCache.queryData("pub_customer").done(function(customers){
		    	BizCache.queryData("pub_branch").done(function(branchs){
					// 填充数据
					dsSenderCustomer.dataList(BizCommonUtils.filterByInnerCode(customers, branchs, _innerCode));
					synchronizer.endTask();
				});
		    
			});
		    // 过滤货物客户
			BizCache.queryData("d_pub_goods").done(function(goods){
				BizCache.queryData("pub_branch").done(function(branchs){
					// 填充数据    所有货物/所有网点/当前网点内部网点编号
					dsGoodsName.dataList(BizCommonUtils.filterByInnerCode(goods, branchs, _innerCode));
					synchronizer.endTask();
				});
			});
		    
		} else {
			// 直接请求运单数据
			doQueryData(orderNo, action);
		}
		dialogOpenTime++ ;
	};
	
	/**
	 *  筛选子集数据,用于城市，县区筛选
	 */
	var filterAreaChildren = function(parentCode,datas){
		var results = [];
		for(var i in datas){
			var data = datas[i];
			if(parentCode == data['parentAreaCode']){
				results.push(data);
			}
		}
		return results;
	} 
	
	// 同步器完成之后执行的方法
	function synchronizerDone(orderNo, action){
		// 取得运单数据集
        dsOrder = jslet.data.getDataset(orderbocode);
        dsOrder.submitUrl(submitUrl);
        dsCity = jslet.data.getDataset('pub_receivercity');
		dsDistrict = jslet.data.getDataset('pub_district');
	
		dsOrder.onFieldChange(function(fieldName, fieldValue){	  
	    			         	
        	//判断回单号是否存在
        	if(fieldName == "backBillNo" && fieldValue != null && fieldValue != ""){
        		var backBillNo = fieldValue;       		
        		billNoDs.queryUrl("/cl-restapi/order/findOrderBackBillNo.do");
        		billNoDs.query({"backBillNo":backBillNo}).done(function(data){
        			if(data.main.length > 0){
        			   dsOrder.setFieldValue('backBillNo',null);
        			   Clui.show('该回单号已存在，请勿重复录入！');
        			   dsOrder.focusEditControl('backBillNo');
        			}else{
        				dsOrder.setFieldValue('backBillRemark','签收订单');
        			}
        		})
        	}
        	
        	if(fieldName == "backBillNo" && fieldValue == ""){
        		dsOrder.setFieldValue('backBillRemark','无需回单');        		       		        		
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
        	if(fieldName === 'receiverProvince' && fieldValue && fieldValue !== ''){
        		var cityData = filterAreaChildren(fieldValue,CityData);
        		dsCity.dataList(cityData);
        		// 设置城市默认值为第一条记录
        		var firstAreaCode = "";
        		if(cityData.length > 0){
        			firstAreaCode= cityData[0].areaCode;
        		}
        		dsOrder.setFieldValue('receiverCity',firstAreaCode);
        	}
        	// 选择城市后过滤区县
        	if(fieldName === 'receiverCity' && fieldValue && fieldValue !== ''){
        		// 过滤区县
        		var districtData = filterAreaChildren(fieldValue,DistrictData);
        		dsDistrict.dataList(districtData);
        		// 设置县区默认值为第一条记录
        		var firstAreaCode = "";
        		if(districtData.length > 0){
        			firstAreaCode= districtData[0].areaCode;
        		}
        		dsOrder.setFieldValue('receiverDistrict',firstAreaCode);
        		
        	}
        });
		// 展示画面
	    jslet.ui.install($content[0], function(){
	    	top.globalModule.pageDone();
	    	BizCommonUtils.createAction('od_order', actions);
	    	setTimeout(function(){
	    		// 查询数据
				doQueryData(orderNo, action);	
	    	},100);
	    });
	}
	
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
		   "showAlert": false,					 //不弹框提示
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
	
	// 根据运单号查询数据
	function doQueryData(orderNo, action) {
		// 参数键值对
		var params = {
				orderbocode: orderbocode,			
				orderNo : orderNo
		};
		Utils.ajax({
			url : loadUrl,
			dataJson : params,
			successHandler : function(data) {
		    	if(!data.main || data.main.length == 0) {
		    		dsOrder.dataList(null);
		    		Clui.alert("数据不存在！", null, 'warning');
					return false;
		    	}
		    	
		    	// 订单数据
		    	dsOrder.dataList(data.main);
		    	
		    	//赋值省市区
		    	if(data.main && data.main[0]){
		    		var orderData = data.main[0];
		    		dsOrder.setFieldValue('receiverProvince', orderData.receiverProvince);
		    		dsOrder.setFieldValue('receiverCity', orderData.receiverCity);
		    		dsOrder.setFieldValue('receiverDistrict', orderData.receiverDistrict);
		    	}
	            
	            if(action == 1) {
	            	// 让订单不可编辑
	            	dsOrder.readOnly(true);             
	    		} else {
	    			// 让订单编号不可编辑
	    			dsOrder.readOnly(false);
	         
	                
	                // 添加事件规则
	                var rule1 = {
	                	condition: '1',
	                    rules:[{field: 'orderNo', meta: {disabled: true}}]
	                };
	                dsOrder.contextRules([rule1]);
	                dsOrder.enableContextRule();
	    		}
			},
			error:function(){
			}
		});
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
	window.doGetGoodsFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'goodsCode';
		else return 'goodsName';
	};

	module.exports = DetailView;
});
