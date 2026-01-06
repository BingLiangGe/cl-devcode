/**
 * Title: add troublePackage
 * Author: Lance.Lin
 * Date: 2015-03-18
 * */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$');
	var jslet = require('jslet-ui');
	var Utils = require('utils');
	var Clui = require('clui');
	
	// 数据集
	var DataSet = require('./troublepackageadd-ds');

	//得到当前网点的code
	var branchCode = sessionStorage.getItem('branchCode');
	//得到当前租户ID
	var tenantId = sessionStorage.getItem('tenantId');
	//得到当前登记人的编号
	var staffId = sessionStorage.getItem('staffId');
	
	// 定义查询地址
	var selectUrl = "/cl-restapi/dynamicentity/query.do";
	
	//目的地网点
	var dsReceiverBranch = DataSet.dsReceiverBranch;
	dsReceiverBranch.queryUrl(selectUrl);
	dsReceiverBranch.query({bocode:'pub_branch'});
	
	DataSet.dsSubBranch.recordClass('com.chenlai.cloud.paas.branch.Branch');
	DataSet.dsSubBranch.queryUrl("/cl-restapi/branch/getsubbranch.do");
	var doneEvent = DataSet.dsSubBranch.query();
	if (doneEvent) {
		doneEvent.done(function(result) {
			if (result && result.main) {
				DataSet.dsSubBranch.dataList(result.main);
				DataSet.dsTroublePackage.setFieldValue('bookBranchCode', branchCode);//设置登录网点的默认值
				DataSet.dsTroublePackage.setFieldValue('tenantId', tenantId);//设置租户ID的默认值
				DataSet.dsTroublePackage.setFieldValue('booker',staffId);//设置租户ID的默认值
				date = new Date();
				DataSet.dsTroublePackage.setFieldValue('bookTime', date);//设置当前登记时间的默认值
			}
		});
	}
	
	// 定义查询地址
	var queryUrl = '/cl-restapi/troublepackage/querywaybill.do';
	var selectUrl = '/cl-restapi/dynamicentity/query.do';

	// 问题件登记主数据集
	var dsTroublePackage = DataSet.dsTroublePackage;
	
	//接收网点数据集
	var dsReceiveBranchCode = DataSet.dsReceiveBranchCode;
	dsReceiveBranchCode.queryUrl(selectUrl);
	dsReceiveBranchCode.query({bocode:'pub_branch'});
	
	//问题件类型数据集
	var dsTroubleTypeId = DataSet.dsTroubleTypeId;
	dsTroubleTypeId.queryUrl(selectUrl);
	
	var isDeliveryTrouble;
	dsTroubleTypeId.query({bocode:'pub_troubletype'}).done(function(){
		
		dsTroublePackage.setFieldValue('troubleTypeId',dsTroubleTypeId.dataList()[0].troubleTypeId);
		
		// 判断是否是送货登记的问题件 add by Jerry.chen
		isDeliveryTrouble = window.parent && window.parent.getDeliveryWayBillNo;
		if(isDeliveryTrouble) {
			$("#wayBillDiv").hide();
			var deliveryWayBillNo = window.parent.getDeliveryWayBillNo();
			DataSet.dsTroublePackage.setFieldValue('wayBillNo',deliveryWayBillNo);
		}
		
	});
	
	// 运单数据集
	var dsWayBill = DataSet.dsWayBill;
	//运单货物信息
	var dsWayBillGoods = DataSet.dsWayBillGoods;
	
	//运输类型
	var dsTransportTypeId = DataSet.dsTransportTypeId;
	dsTransportTypeId.queryUrl(selectUrl);
	dsTransportTypeId.query({bocode:'pub_transporttype'});
	
	//送货方式
	var dsShippingMethodId = DataSet.dsShippingMethodId;
	dsShippingMethodId.queryUrl(selectUrl);
	dsShippingMethodId.query({bocode:'pub_shippingmethod'});
	
	//收货方式
	var dsPickupMethodId = DataSet.dsPickupMethodId;
	dsPickupMethodId.queryUrl(selectUrl);
	dsPickupMethodId.query({bocode:'pub_pickupmethod'});
	
	//包装
	var dsPackageTypeId = DataSet.dsPackageTypeId;
	dsPackageTypeId.queryUrl(selectUrl);
	dsPackageTypeId.query({bocode:'pub_packagetype'});
	
	//货物类型
	var dsGoodsTypeId = DataSet.dsGoodsTypeId;
	dsGoodsTypeId.queryUrl(selectUrl);
	dsGoodsTypeId.query({bocode:'pub_goodstype'});
	
	//计费方式
	var dsCalfeeMode = DataSet.dsCalfeeMode;
	dsCalfeeMode.queryUrl(selectUrl);
	dsCalfeeMode.query({bocode:'pub_weighingmethod'});
	
	//获取返回的标签ID
	var itemId = Utils.request("itemId");
	    returnId = Utils.request("returnId");
	//返回按键的显示，清除按键的隐藏
	if(returnId == 1){
 	 	$("#btnReturn").show("fast");
 	 	$("#btnCancel").hide();
	}
	
	//文件上传
	Clui.createCusUpload({
		resize: false,
		init:{
			FileUploaded:function(up,file,result){
				var url=result.response.replace(/\"/g,'');
				dsTroublePackage.setFieldValue("attachUrl",url);
			}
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
			dsTroublePackage.submitUrl("/cl-restapi/troublepackage/save.do");
			dsTroublePackage.recordClass('com.chenlai.cloud.tms.waybill.TroublePackage');
			var doneEvent = dsTroublePackage.submit();
			if (doneEvent) {
				doneEvent.done(function(result) {
					if (result.extraInfo) {
						if (result.extraInfo.result == 'success') {
							// 清除界面数据
							dsTroublePackage.dataList(null);
							dsWayBill.dataList(null);
							dsWayBillGoods.dataList(null);
							$('#btnPreview').html('<i class="fa fa-file-image-o"></i> 预览附件');
							$('#filelist').html("");
							
							if(!isDeliveryTrouble) {
								Clui.alert("问题件保存成功！");
							}
							
							//重新获取默认信息
							DataSet.dsSubBranch.recordClass('com.chenlai.cloud.paas.branch.Branch');
							DataSet.dsSubBranch.queryUrl("/cl-restapi/branch/getsubbranch.do");
							var doneEvent = DataSet.dsSubBranch.query();
							if (doneEvent) {
								doneEvent.done(function(result) {
									if (result && result.main) {
										DataSet.dsSubBranch.dataList(result.main);
										DataSet.dsTroublePackage.setFieldValue('bookBranchCode', branchCode);//设置登录网点的默认值
										DataSet.dsTroublePackage.setFieldValue('tenantId', tenantId);//设置租户ID的默认值
										DataSet.dsTroublePackage.setFieldValue('booker',staffId);//设置租户ID的默认值
										date = new Date();
										DataSet.dsTroublePackage.setFieldValue('bookTime', date);//设置当前登记时间的默认值
										
										// 送货登记，派送失败的问题件处理
										if(isDeliveryTrouble) {
											window.parent.restoreStock();
										}
									}
								})
							}
						}
						
						if(result.extraInfo.result == "fail"){
							Clui.alert("问题件保存失败！");
						}
					} else {
						console.log(result.errorMessage);
						Clui.alert(result.errorMessage);
					}
				})
			}
		},
		doCancel:function() {
			// 清除界面数据
			dsTroublePackage.cancel();
			dsWayBill.dataList(null);
			dsWayBillGoods.dataList(null);
			$('#btnPreview').html('<i class="fa fa-file-image-o"></i> 预览附件');
			$('#filelist').html("");
			
			//重新获取默认信息
			DataSet.dsSubBranch.recordClass('com.chenlai.cloud.paas.branch.Branch');
			DataSet.dsSubBranch.queryUrl("/cl-restapi/branch/getsubbranch.do");
			var doneEvent = DataSet.dsSubBranch.query();
			if (doneEvent) {
				doneEvent.done(function(result) {
					if (result && result.main) {
						DataSet.dsSubBranch.dataList(result.main);
						DataSet.dsTroublePackage.setFieldValue('bookBranchCode', branchCode);//设置登录网点的默认值
						DataSet.dsTroublePackage.setFieldValue('tenantId', tenantId);//设置租户ID的默认值
						DataSet.dsTroublePackage.setFieldValue('booker',staffId);//设置租户ID的默认值
						date = new Date();
						DataSet.dsTroublePackage.setFieldValue('bookTime', date);//设置当前登记时间的默认值
					}
				});
			}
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
	var eventMap = {
		"#btnSave click": events.doSave,
		"#btnCancel click": events.doCancel,
		"#btnReturn click": events.doReturn
	};
	
	Utils.fireEvent(eventMap);
	
	//获取参数
	var wbn = Utils.request('wayBillNo');
	    tpi = Utils.request('troublePackageId');
	if(wbn != ""){
		doQueryData(wbn,tpi);
	}
	
	// 根据运单号查询数据
	function doQueryData(wbn,tpi,action) {
		// 参数键值对
		var params = {
			wayBillNo : wbn,
			troublePackageId : tpi
		};
		
		// 发起查询
	    $.post(queryUrl, params, action).done(function(data, textStatus, jqXHR) {
	    	
	    	// 运单数据
	    	dsWayBill.dataList(data.extraEntities.waybill);
		   //判断是否有数据，没数据就清除界面
		   if(data.extraEntities.waybill == ""){
			   dsWayBill.dataList(null);
			   dsWayBillGoods.dataList(null);
			   DataSet.dsTroublePackage.setFieldValue('receiveBranchCode',null);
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
	    });
	}
	//得到焦点
	$("#wayBillNo").focus();
	
	jslet.ui.install(null, top.parent.globalModule.pageDone);
});