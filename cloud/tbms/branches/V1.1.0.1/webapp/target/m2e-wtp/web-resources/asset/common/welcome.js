/**
 * Title: 欢迎界面入口 
 * Author: honger.zheng 
 * Date: 2015-01-14
 */
define(function(require, exports, module) {

	var $ = require('$'),
	    Utils = require("common").utils,
	    Cache = require("bizcommon").bizcache,
	    Clui = require("clui");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	var accordion = parent.globalModule;
	top.globalModule.pageDone(menuId);
	
	autoImageSize();
	
	// 取得当前网点编码
	var _branchCode = user.branchCode;
	var _branchName = user.branchCode;
	var _innerCode = user.innerCode;
	var _settlementCenter = user.settlementCenter;
	var _userCode = user.userCode;
	var _branchType = user.branchType;
	var _productCodes  = user.productCode;
	DataSet = require('./welcome-ds');
	
	if('TMS' ==  _productCodes){
		// 取得各个数据集
		var dsWayBill = DataSet.dsWayBill,
			 dsWayBillcopy = DataSet.dsWayBillcopy,
			  dsCriteria  = DataSet.dsCriteria,
			  dsCriteriaCopy  = DataSet.dsCriteriaCopy;
		//在途车辆
		var dsVehicleCriteria = DataSet.dsVehicleCriteria,
			  dsVehicleArrive = DataSet.dsVehicleArrive;
		dsVehicleArrive.recordClass('com.chenlai.cloud.tms.stowage.StowageStatic');
		dsVehicleArrive.queryUrl('/cl-restapi/stowage/find.do');
		//未返回单
		var dsNotBackBill =DataSet.dsNotBackBill,
			 dsNotBackBillCriteria = DataSet.dsNotBackBillCriteria;
		dsNotBackBill.dataList(null);
		dsNotBackBill.queryUrl('/cl-restapi/backbillmonitor/branchquery.do');
		//未收货款
		var dsNotPaidGoods = DataSet.dsNotPaidGoods,
			dsNotPaidGoodsCriteria = DataSet.dsNotPaidGoodsCriteria;
			dsNotPaidGoods.queryUrl('/cl-restapi/collectionfee/findpaymentsearch.do');
		//公告
		var dsBulletin = DataSet.dsBulletin,
		dsBulletinCriteria = DataSet.dsBulletinCriteria;
		dsBulletin.recordClass('com.chenlai.cloud.paas.bulletin.Bulletin');
		dsBulletin.queryUrl("/cl-restapi/bulletin/getbulletin.do");
		 
		// 运单信息数据集
		dsWayBill.queryUrl('/cl-restapi/waybill/query.do');
		dsWayBill.recordClass('com.chenlai.cloud.tms.waybill.WayBill');
		dsWayBillcopy.queryUrl('/cl-restapi/waybill/query.do');
		dsWayBillcopy.recordClass('com.chenlai.cloud.tms.waybill.WayBill');
		
		//问题件
		var dsTroublePackage = DataSet.dsTroublePackage,
			  dsTroublePackageCriteria = DataSet.dsTroublePackageCriteria;
		dsTroublePackage.queryUrl('/cl-restapi/troublepackage/querytrouble.do');
		dsTroublePackage.recordClass('com.chenlai.cloud.tms.waybill.TroublePackage');
		
		//设置默认时间为当天00:00:00；
		var etd = new Date();
		etd.setHours(0);
		etd.setMinutes(0);
		etd.setSeconds(0);
		dsCriteria.setFieldValue('createTime', etd, 0);
		//设置默认时间为当天23：59:59；
		var eta = new Date();
		eta.setHours(23);
		eta.setMinutes(59);
		eta.setSeconds(59);
		dsCriteria.setFieldValue('createTime', eta, 1);
		
		//设置为当前时间的前一个月；
		var etm = new Date();
		etm.setHours(0);
		etm.setMinutes(0);
		etm.setSeconds(0);
		etm.setMonth(etm.getMonth()-1);
		
		//预付款账户金额提醒
		var accountUrl = "/cl-restapi/advanceaccount/queryAlert.do";
		var accountReadRecordUrl = "";
		queryAdvanceAccount();
		function queryAdvanceAccount() {
			Utils.ajax({
				url : accountUrl,
				successHandler : function(data) {// 请求成功的回调函数
					if (data && data.extraInfo) {
						var state  = data.extraInfo.state;
						Utils.setStorage('advanceAccountState', state);
						
						if(data.extraInfo.info){
							Clui.alert(data.extraInfo.info, null ,'warnning');
						}
					}
				}
			})
		}
		
		var isComplete = 0;
		//获取当天录单数
		function getWayBillCount(){
				dsCriteria.dataList(null);
				dsCriteria.setFieldValue('createTime', etd, 0);
				dsCriteria.setFieldValue('createTime', eta, 1);
				dsCriteria.setFieldValue('senderBranch', _branchCode);
				dsWayBill.query(dsCriteria.getRecord()).done(function(data){
					//数据的条数
					if(data){
						var count = data.main.length;
						$('#waybillcount').html(count);
					}
					
				});
		}
		
		//获待签收数
		function getNotSign(){
				dsCriteriaCopy.dataList(null);
				dsCriteriaCopy.setFieldValue('createTime', etm, 0);
				dsCriteriaCopy.setFieldValue('createTime', eta, 1);
				dsCriteriaCopy.setFieldValue('receiverBranch', _branchCode);
				dsWayBillcopy.query(dsCriteriaCopy.getRecord()).done(function(data){
					//总数
					var count = 0;
					if(data){
						dsWayBillcopy.fixedFilter('([state]!="' + 50 + '")');		
						dsWayBillcopy.filtered(true);
						count = dsWayBillcopy.filteredDataList().length;
					}
					$('#notsign').html(count);
				});
		}
		//查询条件清空
		function criteriaCancel() {
			dsCriteria.dataList(null);
			//设置默认时间为当天00：00:00；
			var etd = new Date();
			etd.setHours(0);
			etd.setMinutes(0);
			etd.setSeconds(0);
			dsCriteria.setFieldValue('createTime', etd, 0);
			//设置默认时间为当天23：59:59；
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			dsCriteria.setFieldValue('createTime', eta, 1);
		}
		//在途车辆
		function onWayVechile(){
			dsVehicleCriteria.setFieldValue('arrivalState','0');
			dsVehicleCriteria.setFieldValue('depatureBranch',_branchCode);
			dsVehicleCriteria.setFieldValue('etd',etm,0);
			dsVehicleCriteria.setFieldValue('etd',eta,1);
			dsVehicleArrive.query(dsVehicleCriteria.getRecord()).done(function(data){
				var count = 0;
				if(data){
					 count = data.main.length;
				}
				$('#onwayvehicle').html(count);
			});
		}
		//未返回单.
		function getNotBackBill(){
			dsNotBackBillCriteria.setFieldValue('senderTime', etm, 0);
			dsNotBackBillCriteria.setFieldValue('senderTime', eta, 1);
			dsNotBackBillCriteria.setFieldValue('branchCode',_branchCode);
				dsNotBackBill.query(dsNotBackBillCriteria.getRecord()).done(function(data){
					var notBack = 0;
					if(data){
						 notBack = data.main[0].notArrival + data.main[0].arrival;
					}
					$('#notbackbill').html(notBack);
				});
		}
		//未收货款.
		function getNotPaidGoods(){
			dsNotPaidGoodsCriteria.setFieldValue('createTime', etm, 0);
			 dsNotPaidGoodsCriteria.setFieldValue('createTime', eta, 1);
			 dsNotPaidGoodsCriteria.setFieldValue('monitorBranch', _branchCode);	
			 dsNotPaidGoods.query(dsNotPaidGoodsCriteria.getRecord()).done(function(data){
				 var uncollectedgoodsPay = 0;
				 if(data){
					  uncollectedgoodsPay = data.main[0].uncollectedgoodsPay;
				 }
				 $('#notpaidgoods').html(uncollectedgoodsPay);
	   	 });	    
		}
		//未读公告.
		function getBulletin(){
			dsBulletinCriteria.setFieldValue('createTime', etm, 0);
			dsBulletinCriteria.setFieldValue('createTime', eta, 1);
			dsBulletinCriteria.setFieldValue('receiveBranchCode',_branchCode);
			dsBulletin.query(dsBulletinCriteria.getRecord()).done(function(data){
				var notRead = 0;
				if(data){
					dsBulletin.fixedFilter('([state]=="' + 0 + '")');		
					dsBulletin.filtered(true);
					notRead = dsBulletin.filteredDataList().length;
				}
				$('#bulletin').html(notRead);
			});
		}
		//未读问题件.
		function getTroublePackage(){
			dsTroublePackageCriteria.setFieldValue('bookTime',etm,0);
			dsTroublePackageCriteria.setFieldValue('bookTime',eta,1);
			dsTroublePackageCriteria.setFieldValue('receiveBranchCode',_branchCode);
			dsTroublePackageCriteria.setFieldValue('state','0');
			dsTroublePackage.query(dsTroublePackageCriteria.getRecord()).done(function(data){
					var count = 0;
					if(data){
						 count = data.main.length;
					}
					$('#troublepackage').html(count);
				});
		}
		
		
		
		//获取当天录单数
			getWayBillCount();
		//获待签收数
			getNotSign();
		//在途车辆数
			onWayVechile();
		//未返回单
			getNotBackBill();
		//未收款货
			getNotPaidGoods();
		//未读公告数
			getBulletin();
		//未读问题件
			getTroublePackage();
		//权限控制
			var premiss={wb_waybill:false,wb_waybill_add:false,wb_pickupdispatch_menu:false,prestowage_menu:false,affirmstowage_menu:false,sw_shortline:false
					,st_vehiclearrival:false,st_goodsarrival:false,st_delivery:false,st_deliveryverify:false,st_signfor:false,stowage_menu:false
					,st_goodstracking_goodstrackquery:false,stowagedit_menu:false,wb_waybill:false,monitorofbranch_menu:false
					,fin_goodspaymentaccount_paymentsearch:false,pub_bulletin_query:false,wb_troublepackage_query:false};
			welcomeLimit();
			function welcomeLimit(){
				Cache.queryData("auth_permission").done(function(data){
					if(data){
						var flag = false;
						for(var key in premiss){
							for(var j in data){
			        			if( key == data[j].boCode){
			        				premiss[key] = true;
		    	        		}
			        		}
						}
	    	    	}});
			}
		var events = {
				wayBillCount : function(){
					if(!premiss['wb_waybill']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10086',
						name: '运单查询',
						url: '/tbms/view/waybill/waybill.html?waybill=wb_waybill&waybillgoods=wb_waybillgoods&fee=pub_fee&waybillfee=wb_waybillfee&welwaybill='+true
					});
				},
				wayBillAdd : function(){
					if(!premiss['wb_waybill_add']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: "10085",
						name: '运单录入',
						url: '/tbms/view/waybill/waybilladd.html?waybill=wb_waybill&waybillgoods=wb_waybillgoods&fee=pub_fee&waybillfee=wb_waybillfee'
					});
				},
				pickupDispatch : function(){
					if(!premiss['wb_pickupdispatch_menu']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10095',
						name: '接货派车',
						url: '/tbms/view/waybill/pickupdispatchadd.html'
					});
				},
				preStowage : function(){
					if(!premiss['prestowage_menu']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10093',
						name: '预配载',
						url: '/tbms/view/stowage/prestowage.html'
					});
				},
				affirmStowage : function(){
					if(!premiss['affirmstowage_menu']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10094',
						name: '预配载确认',
						url: '/tbms/view/stowage/affirmstowage.html'
					});
				},
				shortLine : function(){
					if(!premiss['sw_shortline']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10092',
						name: '短驳',
						url: '/tbms/view/stowage/shortline.html'
					});
				},
				vehicleArrive : function(){
					if(!premiss['st_vehiclearrival']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10102',
						name: '车辆到达确认',
						url: '/tbms/view/vehiclearrive/vehiclearrive.html'
					});
				},
				goodsArrive : function(){
					if(!premiss['st_goodsarrival']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10103',
						name: '到货确认',
						url: '/tbms/view/goodsarrive/goodsarrive.html'
					});
				},
				deliveryMethod : function(){
					if(!premiss['st_delivery']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10106',
						name: '送货登记',
						url: '/tbms/view/delivery/delivery.html'
					});
				},
				deliveryVerify : function(){
					if(!premiss['st_deliveryverify']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10108',
						name: '送货确认',
						url: '/tbms/view/delivery/delivery-verify.html'
					});
				},
				signMethod : function(){
					if(!premiss['st_signfor']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10105',
						name: '自提管理',
						url: '/tbms/view/sign/sign.html'
					});
				},
				stowageMethod : function(){
					if(!premiss['stowage_menu']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10096',
						name: '事后配载',
						url: '/tbms/view/stowage/stowage.html'
					});
				},
				goodStrackQuery : function(){
					if(!premiss['st_goodstracking_goodstrackquery']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10146',
						name: '跟踪信息查询',
						url: '/tbms/view/goodstrack/goodstrackquery.html'
					});
				},
				onWayVehicle : function(){
					if(!premiss['stowagedit_menu']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10099',
						name: '配载查询',
						url: '/tbms/view/stowage/stowagedit.html?isWelcome=true'
					});
				},
				notSign : function(){
					if(!premiss['wb_waybill']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10086',
						name: '运单查询',
						url: '/tbms/view/waybill/waybill.html?waybill=wb_waybill&waybillgoods=wb_waybillgoods&fee=pub_fee&waybillfee=wb_waybillfee&isWelNotSign=true'
					});
				},
				notBackBill : function(){
					if(!premiss['monitorofbranch_menu']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10114',
						name: '网点回单监控',
						url: '/tbms/view/backbill/monitorofbranch.html?isWelcome=true'
					});
				},
				notPaidGoods: function(){
					if(!premiss['fin_goodspaymentaccount_paymentsearch']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10167',
						name: '货款监控',
						url: '/tbms/view/collectionfee/paymentsearch.html?isWelcome=true'
					});
				},
				bulletinMethod: function(){
					if(!premiss['pub_bulletin_query']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10149',
						name: '公告查询',
						url: '../bulletin/bulletinquery.html?isWelcome=true'
					});
				},
				troublePackage:function(){
					if(!premiss['wb_troublepackage_query']){
						Clui.alert('无权限操作!',null,'warning');
						return;
					}
					accordion.openMenu({
						menuid: '10152',
						name: '问题件查询',
						url: '/tbms/view/waybill/troublepackage.html?isWelcome=true'
					});
				}
		};
		
		/**
		 * 动态为按钮绑定事件
		 */
		var actions =  [
		    {selector: '#waybilladd', evt:'click', func:events.wayBillAdd, actionCode: 'edit'},
		    {selector: '#pickupdispatch', evt:'click', func:events.pickupDispatch, actionCode: 'edit'},
		    {selector: '#prestowage', evt:'click', func:events.preStowage, actionCode: 'edit'},
		    {selector: '#affirmstowage', evt:'click', func:events.affirmStowage, actionCode: 'edit'},
		    {selector: '#shortline', evt:'click', func:events.shortLine, actionCode: 'edit'},
		    {selector: '#vehiclearrive', evt:'click', func:events.vehicleArrive, actionCode: 'edit'},
		    {selector: '#vehiclearrive2', evt:'click', func:events.vehicleArrive, actionCode: 'edit'},
		    {selector: '#goodsarrive', evt:'click', func:events.goodsArrive, actionCode: 'edit'},
		    {selector: '#goodsarrive2', evt:'click', func:events.goodsArrive, actionCode: 'edit'},
		    {selector: '#delivery', evt:'click', func:events.deliveryMethod, actionCode: 'edit'},
		    {selector: '#sign', evt:'click', func:events.signMethod, actionCode: 'edit'},
		    {selector: '#sign2', evt:'click', func:events.signMethod, actionCode: 'edit'},
		    {selector: '#stowage', evt:'click', func:events.stowageMethod, actionCode: 'edit'},
		    {selector: '#goodstrackquery', evt:'click', func:events.goodStrackQuery, actionCode: 'edit'},
		    {selector: '#deliveryverify', evt:'click', func:events.deliveryVerify, actionCode: 'edit'},
		    {selector: '#waybillcount', evt:'click', func:events.wayBillCount, actionCode: 'edit'},
		    {selector:'#onwayvehicle',evt:'click',func:events.onWayVehicle,actionCode:'edit'},
		    {selector:'#notsign',evt:'click',func:events.notSign,actionCode:'edit'},
		    {selector:'#notbackbill',evt:'click',func:events.notBackBill,actionCode:'edit'},
		    {selector:'#notpaidgoods',evt:'click',func:events.notPaidGoods,actionCode:'edit'},
		    {selector:'#bulletin',evt:'click',func:events.bulletinMethod,actionCode:'edit'},
		    {selector:'#troublepackage',evt:'click',func:events.troublePackage,actionCode:'edit'}
		];
		
		BizCommonUtils.createAction('wb_waybill', actions);
	}
	function autoImageSize(){
		var imageArr=document.getElementById("welcome");
		var maxWidth = $(window).width(),maxHeight = $(window).height();
		var offsetWidth = 1800,offsetHeight = 1000;
	    var imageRate = offsetWidth / offsetHeight; 
	    if(offsetWidth > maxWidth){
	    	var h = (maxWidth / imageRate);
	        imageArr.style.width=maxWidth + "px";
	        imageArr.style.height= (h > maxHeight ? maxHeight : h) + "px";
	    }
	}	
	
	window.onresize = autoImageSize;
	
});