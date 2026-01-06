/**
 * Title: add troublePackage
 * Author: Lance.Lin
 * Date: 2015-03-18
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
	    jslet = require('jslet-ui'),
	    Clui = require('clui'),
	    Synchronizer = require("common").synchronizer,
	    Cache = require("bizcommon").bizcache;//引入缓存包;
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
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
	var dsOrder = DataSet.dsOrder;
	dsOrder.readOnly(true);
	
	//设置查询地址
	var orderDetailQueryUrl = '/cl-restapi/order/load.do';
	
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
	if(returnId && returnId == 1){
 	 	$("#btnReturn").show("fast");
 	 	$("#btnCancel").hide();
	}
	    
	//获取参数
	var orderno = Utils.request('orderNo'),
	    tpi = Utils.request('troublePackageId');

	// 加载同步器
    var synchronizer = new Synchronizer(8);
    synchronizer.done(function(){
    	if(orderno != "") {
    		doQueryData(orderno,tpi);
    		dsTroublePackage.setFieldValue('orderNo', orderno);
    	}
    });
    
	
	
	//文件上传
	var upPromiss = Clui.createCusUpload({
		resize: false,
		max_file_size: '1mb',
		fileUploaded:function(url,fileName) {
			dsTroublePackage.setFieldValue("attachUrl",url);
			dsTroublePackage.setFieldValue("attachName",fileName);
			// 上传完成图片之后要可以提交数据
			dsTroublePackage.editRecord();
		},
		
		deletes: function(url,fileName){
			dsTroublePackage.setFieldValue("attachUrl",null);
		}
	});

	//订单号失去焦点时查询
	dsTroublePackage.onFieldChange(function(fieldName, fieldValue) {
   	   // 通过订单号查询运单信息
       if(fieldName == "orderNo" && fieldValue != null) {
    	   doQueryData(fieldValue,'',1);
    	   
   	   }
	});
	
	/**
	 * 事件组
	 */
	var events = {
		doSave:function() {
			var state = dsOrder.getFieldValue("state");
			if(state==50){
				Clui.show("此运单已签收！","info");
				return false;
			}
			dsTroublePackage.submitUrl("/cl-restapi/troublepackage/save.do");
			dsTroublePackage.recordClass('com.chenlai.cloud.dms.troublebill.entity.TroublePackage');																	
			$('body').showLoading();
			dsTroublePackage.submit().done(function(data){
				   if(!data) { 
				        return;
				    }
					//t5001=问题件保存失败！
					if(data.errorCode == "t5001"){
						Clui.alert(data.errorMessage);
						return false;
					}
					Clui.show('保存成功。');
					
					// 这里的业务没搞明白
//					if(!isDeliveryTrouble) {
//						Clui.alert(data.errorMessage);
//					}
//					
//					// 送货登记，派送失败的问题件处理
//					if(isDeliveryTrouble) {
//						window.parent.restoreStock();
//					}
					dsTroublePackage.dataList(null);
					dsOrder.dataList(null);
					//重新获取默认信息
					DataSet.dsTroublePackage.setFieldValue('bookBranchCode', branchCode);//设置登录网点的默认值
					DataSet.dsTroublePackage.setFieldValue('tenantId', tenantId);//设置租户ID的默认值
					DataSet.dsTroublePackage.setFieldValue('booker',userId);//设置租户ID的默认值
					date = new Date();
					DataSet.dsTroublePackage.setFieldValue('bookTime', date);//设置当前登记时间的默认值
					
					upPromiss.done(function(upload) {
						upload.files = [];
					});
					
					$('#filelist').html('');
					$('body').hideLoading();
				});													
		},
		doCancel:function() {
			// 清除界面数据
			if(!returnId){
				debugger;
				dsTroublePackage.cancel();									
				dsOrder.dataList(null);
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
				fileUploaded:function(url,fileName) {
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
	var actions =  [{selector: '#btnSave', evt:'click', func:events.doSave, actionCode: 'edit'},
	            	{selector: '#btnCancel', evt:'click', func:events.doCancel, actionCode: 'query'}	
	];
	BizCommonUtils.createAction('d_odr_troublepackage_add', actions);
	
	$('#btnReturn').click(function() {
		events.doReturn();
	});
	
	// 根据运单号查询数据
	function doQueryData(orderno,tpi,action) {
		// 参数键值对
		var params = {
			orderNo : orderno,
			troublePackageId : tpi
		};
		
		// 发起查询
	    Utils.ajax({
			url : orderDetailQueryUrl,
			dataJson : params,
			successHandler : function(data) {
				// 订单数据
		    	dsOrder.dataList(data.main);
			   //判断是否有数据，没数据就清除界面
			   if(!data.main && data.main.length <= 0){
				   dsOrder.dataList(null);
				   DataSet.dsTroublePackage.setFieldValue('receiveBranchCode',null);
				   Clui.alert("订单号不存在！",null,"error");
				   DataSet.dsTroublePackage.setFieldValue('orderNo',null);
				   return false;
			   };
			   
			   if(action != 1){
				   //问题件登记数据
				   dsTroublePackage.queryUrl('/cl-restapi/troublepackage/querytrouble.do');
				   dsTroublePackage.query(params);
			   };
			   
			   //给接收网点设置默认值
			   if(data.main && data.main.length > 0 &&
					   data.main[0].senderBranch != null){
				   DataSet.dsTroublePackage.setFieldValue('receiveBranchCode', data.extraEntities.waybill[0].senderBranch);
			   }
			},
			error:function(){
			}
		});
	}
	
	var isDeliveryTrouble;
	dsTroubleTypeId.query({bocode:'pub_troubletype'}).done(function(){
		// 设置问题件的ID
		if(dsTroubleTypeId.dataList() && dsTroubleTypeId.dataList().length > 0){
			dsTroublePackage.setFieldValue('troublePackageId',dsTroubleTypeId.dataList()[0].troubleTypeId);
		}
		
		// 判断是否是送货登记的问题件 add by Jerry.chen
		isDeliveryTrouble = window.parent && window.parent.getDeliveryWayBillNo;
		if(isDeliveryTrouble) {
			$("#wayBillDiv").hide();
			var deliveryWayBillNo = window.parent.getDeliveryWayBillNo();
			DataSet.dsTroublePackage.setFieldValue('orderNo',deliveryWayBillNo);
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
	Cache.queryData("pub_destination").done(
		function(data){
			if(data){
				DataSet.dsDestination.dataList(data);
			}
			// 计数器减2
			synchronizer.endTask();
		});
	Cache.queryData("pub_customer").done(
		function(data){
			if(data){
				DataSet.dsCustomer.dataList(data);
			}
			// 计数器减3
			synchronizer.endTask();
		});
	Cache.queryData("pub_goodtype").done(function(data){
		if(data){
		    DataSet.dsGoodType.dataList(data);
		  }
		// 计数器减7
		synchronizer.endTask();
	});	
	Cache.queryData("pub_transporttype").done(
			function(data){
				if(data){
					DataSet.dsTransportType.dataList(data);
				}
				// 计数器减8
				synchronizer.endTask();
			});	
	Cache.queryData("pub_currency").done(function(data){
		DataSet.dsCurrency.dataList(data);
		// 计数器减9
		synchronizer.endTask();
	});
	Cache.queryData("pub_paymethod").done(function(data){
		if(data){
			DataSet.dsPrepaidPayMethod.dataList(data);
		}
		// 计数器减10
		synchronizer.endTask();
	});
	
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