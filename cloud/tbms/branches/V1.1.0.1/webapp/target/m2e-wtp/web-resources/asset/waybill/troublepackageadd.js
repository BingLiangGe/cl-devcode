/**
 * Title: add troublePackage
 * Author: Lance.Lin
 * Date: 2015-03-18
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
	    jslet = require('jslet-ui'),
	    Utils = require('common').utils,
	    Clui = require('clui'),
	    Synchronizer = require("common").synchronizer,
	    Cache = require("bizcommon").bizcache;//引入缓存包;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	// 定义查询地址
	var queryUrl = '/cl-restapi/troublepackage/querywaybill.do';
	var selectUrl = '/cl-restapi/dynamicentity/query.do';
	
	// 数据集
	var DataSet = require('./troublepackageadd-ds');

	// 问题件登记主数据集
	var dsTroublePackage = DataSet.dsTroublePackage;
	var dsTroublePackageCopy = DataSet.dsTroublePackageCopy;
	//问题件类型数据集
	var dsTroubleTypeId = DataSet.dsTroubleTypeId;
	dsTroubleTypeId.queryUrl(selectUrl);
	
	// 运单数据集
	var dsWayBill = DataSet.dsWayBill;
	
	//运单货物信息
	var dsWayBillGoods = DataSet.dsWayBillGoods;
	
	//得到当前网点的code
	var branchCode = user.branchCode;
	//得到当前租户ID
	var tenantId = user.tenantId;
	//得到当前登记人的编号
	var userId = user.userId;
	var innerCode = user.innerCode;
	
	//获取返回的标签ID
	var itemId = Utils.request("itemId");
	var returnId = Utils.request("returnId");
	
	//返回按键的显示，清除按键的隐藏
	if(returnId &&　returnId == 1){
 	 	$("#btnReturn").show("fast");
 	 	$("#btnCancel").hide();
	}
	    
	//获取参数
	var wbn = Utils.request('wayBillNo'),
	    tpi = Utils.request('troublePackageId');

	// 加载同步器
    var synchronizer = new Synchronizer(8);
    synchronizer.done(function(){
    	if(wbn != "") {
    		doQueryData(wbn,tpi);
    	}
    });
    
	//登录网点
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			DataSet.dsSubBranch.dataList(data);
			DataSet.dsSubBranch.fixedFilter('like([innerCode], "' + innerCode + '%")');
			DataSet.dsSubBranch.filtered(true);

			DataSet.dsTroublePackage.setFieldValue('bookBranchCode', branchCode);//设置登录网点的默认值
			DataSet.dsTroublePackage.setFieldValue('tenantId', tenantId);//设置租户ID的默认值			
			DataSet.dsTroublePackage.setFieldValue('booker',userId);//设置租户ID的默认值
			date = new Date();
			DataSet.dsTroublePackage.setFieldValue('bookTime', date);//设置当前登记时间的默认值
		}
		
		// 计数器减1
		synchronizer.endTask();
	});
	
	//接收网点/目的地网点/寄件网点
	Cache.queryData('pub_branch').done(function(data){
		DataSet.dsBranch.dataList(data);					
		
		// 计数器减1
		synchronizer.endTask();
	});
	
	var isDeliveryTrouble;
	dsTroubleTypeId.query({bocode:'pub_troubletype'}).done(function(){
		// 设置问题件的ID
		dsTroublePackage.setFieldValue('troublePackageId',dsTroubleTypeId.dataList()[0].troubleTypeId);
		
		// 判断是否是送货登记的问题件 add by Jerry.chen
		isDeliveryTrouble = window.parent && window.parent.getDeliveryWayBillNo;
		if(isDeliveryTrouble) {
			$("#wayBillDiv").hide();
			var deliveryWayBillNo = window.parent.getDeliveryWayBillNo();
			DataSet.dsTroublePackage.setFieldValue('wayBillNo',deliveryWayBillNo);
		}
	});
	
	//运输类型
	Cache.queryData('pub_transporttype').done(function(data){
		if(data){
			DataSet.dsTransportTypeId.dataList(data);
		}
		
		// 计数器减1
		synchronizer.endTask();
	});
	
	//送货方式
	Cache.queryData('pub_shippingmethod').done(function(data){
		if(data){
			DataSet.dsShippingMethodId.dataList(data);
		}
		
		// 计数器减1
		synchronizer.endTask();
	});
	
	//收货方式
	Cache.queryData('pub_pickupmethod').done(function(data){
		if(data){
			DataSet.dsPickupMethodId.dataList(data);
		}
		
		// 计数器减1
		synchronizer.endTask();
	});
	
	//包装
	Cache.queryData('pub_packagetype').done(function(data){
		if(data){
			DataSet.dsPackageTypeId.dataList(data);
		}
		
		// 计数器减1
		synchronizer.endTask();
	});
	
	//货物类型
	Cache.queryData('pub_goodstype').done(function(data){
		if(data){
			DataSet.dsGoodsTypeId.dataList(data);
		}
		
		// 计数器减1
		synchronizer.endTask();
	});
	
	//计费方式
	Cache.queryData('pub_weighingmethod').done(function(data){
		if(data){
			DataSet.dsCalfeeMode.dataList(data);
		}
		
		// 计数器减1
		synchronizer.endTask();
	});
	
	//文件上传
	Clui.createCusUpload({
		resize: false,
		max_file_size: '1mb',
		fileUploaded:function(url, fileName) {
			dsTroublePackage.setFieldValue("attachUrl",url);
			dsTroublePackage.setFieldValue("attachName",fileName);
			// 上传完成图片之后要可以提交数据
			dsTroublePackage.editRecord();
		},
		
		deletes: function(url,fileName){
			dsTroublePackage.setFieldValue("attachUrl",null);
		}
	});

	//运单号失去焦点时查询
	dsTroublePackage.onFieldChange(function(fieldName, fieldValue) {
   	   // 通过运单号查询运单信息
       if(fieldName == "wayBillNo" && fieldValue != null) {
    	   doQueryData(fieldValue,'',1);
   	   }
	});
	
	/**
	 * 事件组
	 */
	var events = {
		doSave:function() {
			var state = dsWayBill.getFieldValue("state");
			if(state==50){
				Clui.show("此运单已签收！","info");
				return false;
			}
			
			dsTroublePackage.submitUrl("/cl-restapi/troublepackage/save.do");
			dsTroublePackage.recordClass('com.chenlai.cloud.tms.waybill.TroublePackage');																	
			dsTroublePackage.submit().done(function(data){
				   if(!data) { 
				        return;
				    }
					//t5001=问题件保存失败！
					if(data.errorCode == "t5001"){
						Clui.alert(data.errorMessage);
						return false;
					}
					
					if(!isDeliveryTrouble) {
						Clui.alert(data.errorMessage);
					}
					
					// 送货登记，派送失败的问题件处理
					if(isDeliveryTrouble) {
						window.parent.restoreStock();
					}
					
					// 单独的问题件登记时，保存成功后需要清空界面
					if(!returnId) {
						// 清除界面数据
						dsTroublePackage.dataList(null);
						dsWayBill.dataList(null);
						dsWayBillGoods.dataList(null);
						$('#filelist').html("");
						
						//重新获取默认信息
						DataSet.dsTroublePackage.setFieldValue('bookBranchCode', branchCode);//设置登录网点的默认值
						DataSet.dsTroublePackage.setFieldValue('tenantId', tenantId);//设置租户ID的默认值
						DataSet.dsTroublePackage.setFieldValue('booker',userId);//设置租户ID的默认值
						date = new Date();
						DataSet.dsTroublePackage.setFieldValue('bookTime', date);//设置当前登记时间的默认值
					}
				});													
		},
		doCancel:function() {
			// 清除界面数据
			if(!returnId){
				dsTroublePackage.cancel();									
				dsWayBill.dataList(null);
				dsWayBillGoods.dataList(null);
				$('#filelist').html("");
			}
			if(returnId){
				dsTroublePackage.setFieldValue("receiveBranchCode",null);	
				dsTroublePackage.setFieldValue("troubleTypeId",1);	
				dsTroublePackage.setFieldValue("remark",null);	
				$('#filelist').html("");
			}
			
			//重新获取默认信息
			DataSet.dsTroublePackage.setFieldValue('bookBranchCode', branchCode);//设置登录网点的默认值
			DataSet.dsTroublePackage.setFieldValue('tenantId', tenantId);//设置租户ID的默认值
			DataSet.dsTroublePackage.setFieldValue('booker',userId);//设置租户ID的默认值
			date = new Date();
			DataSet.dsTroublePackage.setFieldValue('bookTime', date);//设置当前登记时间的默认值
			
			//文件上传
			Clui.createCusUpload({
				resize: false,
				max_file_size: '5mb',
				fileUploaded:function(url, fileName) {
					dsTroublePackage.setFieldValue("attachUrl",url);
					dsTroublePackage.setFieldValue("attachName",fileName);
					// 上传完成图片之后要可以提交数据
					dsTroublePackage.editRecord();
				},
				
				deletes: function(url,fileName){
					dsTroublePackage.setFieldValue("attachUrl",null);
				}
			});
		},
		//返回接货查询页面
		doReturn:function() {
			var tabNav = parent.globalModule.tabNav;
			var curItem = tabNav.getActivedItem();
			tabNav.setActived(itemId);
			curItem.close();
		}
	};
	
	/**
	 * [F1:112],[F2:113],[F3:114],[F4:115],[F5:116],[F6:117]
	 * [F7:118],[F8:119],[F9:120],[F10:121],[F11:122],[F12:123]
	 */
    var keyMap = {'118': function(){events.doSave;}};
    Utils.fireKeyEvent(keyMap);
    
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [{selector: '#btnSave', evt:'click', func:events.doSave, actionCode: 'troublepackageadd_add'},
	            	{selector: '#btnCancel', evt:'click', func:events.doCancel, actionCode: 'troublepackageadd_add'}	
	];
	BizCommonUtils.createAction('wb_troublepackage_add', actions);
	
	$('#btnReturn').click(function() {
		events.doReturn();
	});
	
	// 根据运单号查询数据
	function doQueryData(wbn,tpi,action) {
		// 参数键值对
		var params = {
			wayBillNo : wbn,
			troublePackageId : tpi
		};
		
		// 发起查询
		Utils.ajax({
	    	url: queryUrl,
			data: params,
			successHandler: function(data,textStatus,jqXHR){
				// 确认标识位还原
				confirm = 0;
		    	if(data.errorCode == "t1017") {
					Clui.confirm(data.errorMessage ,function(){
						//确定操作
						confirm = 1;
						events.doSaveSenderCustomer();
					});
				}else {
					if(!isDeliveryTrouble){
						//Clui.alert(data.errorMessage);
					}
				}
			},
			error: function(jqXHR,textStatus,errorThrown){
				console.error("请求异常，请稍后重试！");
			}
	    });
		
		// 保存客户信息
		Utils.ajax({
	    	url: queryUrl,
			data: params,
			successHandler: function(data,textStatus,jqXHR){
				// 运单数据
		    	dsWayBill.dataList(data.extraEntities.waybill);
			   //判断是否有数据，没数据就清除界面
			   if(data.extraEntities.waybill == ""){
				   dsWayBill.dataList(null);
				   dsWayBillGoods.dataList(null);
				   DataSet.dsTroublePackage.setFieldValue('receiveBranchCode',null);
				   Clui.alert("运单号不存在！",null,"error");
				   DataSet.dsTroublePackage.setFieldValue('wayBillNo',null);
				   return false;
			   };
			   
			   if(action != 1){
				   //问题件登记数据
				   dsTroublePackage.queryUrl('/cl-restapi/troublepackage/querytrouble.do');
				   dsTroublePackage.query(params);
			   };
			   
			   //给接收网点设置默认值
			   if(data.extraEntities.waybill[0].senderBranch != null){
				   DataSet.dsTroublePackage.setFieldValue('receiveBranchCode', data.extraEntities.waybill[0].senderBranch);
			   }
			},
			error: function(jqXHR,textStatus,errorThrown){
				console.error("请求异常，请稍后重试！");
			}
	    });
	}
	
	// 得到焦点
	$("#wayBillNo").focus();
	
	// 网点按编码及名称搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	// 渲染页面展示
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

});