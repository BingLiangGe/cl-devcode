/**
 * Title: goodstrackquery
 * Author: wolf.lang
 * Date: 2015-03-05
 * */
define(function(require){

	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./goodstrackquery-ds"),
		DetailView = require('../waybill/waybilldetail');
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');	
	var user = Utils.getUser();
	
	//取得数据集
	var dsTable = DataSet.dsTable,
		dsDialog = DataSet.dsDialog,
		goodsTrackCriteria = DataSet.goodsTrackCriteria;
	
	// 创建配载数据集
	var dsStowage = DataSet.dsStowage;
	// 费用类型
	var dsFeeType = DataSet.dsFeeType;
	var dsdispatchCriteria = DataSet.dsdispatchCriteria;
	var dsDispatchNo = DataSet.dsDispatchNo;
	var dsRoute = DataSet.dsRoute;
	var dsStowageFee = DataSet.dsStowageFee;
	// 配载数据集
	var dsStowageQuery = DataSet.dsStowageQuery;
	// 配载货物明细数据集(打开的窗口)
	var dsStowageSubDetailForBill = DataSet.dsStowageSubDetailForBill;
	// 用户信息
	var userCode = user.userCode,
		tenantCode = user.tenantCode,
		branchCode = user.branchCode;
	
	// 初始化控件
	dsTable.dataList(null);
	dsTable.queryUrl('/cl-restapi/goodstrackquery/query.do');
	dsTable.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
	
	dsDialog.queryUrl('/cl-restapi/goodstrackquery/querydetail.do');
	dsDialog.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
	
	//新建一个弹出框
	var dialog = Clui.createDialog({
		title: '货物跟踪查询',
		contentId: 'goodstrackquery',
		width: '80%',
        height: 380,
        buttons:[]
	});
	
	DataSet.showPage = function(){
		var wayBillNo = dsTable.getFieldValue('waybillno');
		DetailView.showPage(wayBillNo, 1);
	};
	
	//弹出框绑定事件
	DataSet.showEditDialog=function(){
		var waybillno = dsTable.getFieldValue('waybillno');
		dsDialog.query({'waybillno':waybillno}).done(function(){
			dialog.show();			
		});
	};
	
	//弹出配载单框绑定事件
	//1. 配载数据集
	dsStowageQuery.recordClass('com.chenlai.cloud.tms.stowage.StowageStatic')
	dsStowageQuery.queryUrl('/cl-restapi/stowage/find.do');
	
	//2. 保存操作的配载数据集
	dsStowage.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
	dsStowage.autoShowError(false);
	dsStowage.queryUrl('/cl-restapi/stowage/detail/find.do');

	//3. 配载货物明细数据集
	dsStowageSubDetailForBill.recordClass('com.chenlai.cloud.tms.stowage.StowageDetail')
	dsStowageSubDetailForBill.queryUrl('/cl-restapi/stowage/subdetail/findbyno.do');
	
	// 打开配载主数据
	DataSet.showStowagePage = function(stowageNo){
		// 查询配载数据
		dsStowage.query({'stowageNo': stowageNo})
		.done(function(result){
			if(result){
				var jobTypeId = result.main[0].jobType;
				
				$('.delupload').trigger('del.upload');
				lmaUrls = [];
				
				var url1 = result.main[0].vehicleLicenseAttach;
				var filename1 = result.main[0].vehicleLicenseName;
				
				var url2 = result.main[0].drivingLicenseAttach;
				var filename2 = result.main[0].drivingLicenseName;
				
				var url3 = result.main[0].loadingMapAttach;
				var filename3 = result.main[0].loadingMapName;
				
				if(url1){
					upload1.done(function(up){
						$('#filelist1').find(".describ").hide();
						up.files.push({filename:filename1,url:url1});
						var span = $('<span class="fn-mr5"><a target="_self" data-filename="'+filename1+'" data-href="'+url1+'" onclick=\"previewImage(this)\">' + filename1 + '</a></span>');
						var del = $('<a href="javascript:void(0);" class="delupload" title="删除"><i class="fa fa-times"></i></a>');
						up.del = del;
						up.trigger('moniupload');
						span.append(del);
						$('#filelist1').append(span);
					});
				}else{
					$('#filelist1').find(".describ").show();
				}
				
				if(url2){
					upload2.done(function(up){
						$('#filelist2').find(".describ").hide();
						up.files.push({filename:filename2,url:url2});
						var span = $('<span class="fn-mr5"><a target="_self" data-filename="'+filename2+'" data-href="'+url2+'" onclick=\"previewImage(this)\">' + filename2 + '</a></span>');
						var del = $('<a href="javascript:void(0);" class="delupload" title="删除"><i class="fa fa-times"></i></a>');
						up.del = del;
						up.trigger('moniupload');
						span.append(del);
						$('#filelist2').append(span);
					})
				}else{
					$('#filelist2').find(".describ").show();
				}
				
				if(url3){
					upload3.done(function(up){
						$('#filelist3').find("span,.describ").hide();
						lmaUrls = url3.split(',');
						lmaFilenames = filename3.split(',');
						var url3s = url3.split(',');
						var filename3s = filename3.split(',');
						for(var i = url3s.length -1 ; i >= 0 ; i--){
							up.files.push({filename:filename3s[i],url:url3s[i]});
							var span = $('<span class="fn-mr5"><a target="_self" data-filename="'+filename3s[i]+'" data-href="'+url3s[i]+'" onclick=\"previewImage(this)\">' + filename3s[i] + '</a></span>');
							var del = $('<a href="javascript:void(0);" class="delupload" title="删除"><i class="fa fa-times"></i></a>');
							up.del = del;
							up.trigger('moniupload');
							span.append(del);
							$('#filelist3').append(span);
						}
					})
				}else{
					$('#filelist3').find("span:not(.describ)").empty();
					$('#filelist3').find(".describ").show();
				}
				
				filterFeeType(jobTypeId);
				
				dsdispatchCriteria.setFieldValue('deliveryNo',stowageNo);
				dsdispatchCriteria.setFieldValue('confirmType',6);				
			 	dsDispatchNo.queryUrl('/cl-restapi/cashinoutconfirm/finddeliveryno.do');
		    	dsDispatchNo.query(dsdispatchCriteria.getRecord()).done(function(data){
					var datas = data.main;
					if(datas.length>0){												
					dsRoute.readOnly(true);	
					}
				});	
				
				if(result.extraInfo.arrived == "1"){	//有网点做过车辆到达或者到货确认
					dsStowage.readOnly(true);
					dsRoute.readOnly(true);
					dsStowageFee.readOnly(true);
					$('#btnNew').attr('disabled', true);
					$('#btnStowageSave').attr('disabled', true);
					$('#pickfiles1').attr('disabled', true);
					$('#pickfiles2').attr('disabled', true);
					$('#pickfiles3').attr('disabled', true);
					//隐藏操作列
					var fieldRow = dsStowageFee.getField('feeAction');//得到列对象
					fieldRow.visible(false);//隐藏列
					jslet('#stowageFeeTable').renderAll();//刷新表格
				}else{
					if(result.main[0].depatureBranch == branchCode){
						dsStowage.readOnly(false);
						dsRoute.readOnly(false);
						dsStowageFee.readOnly(false);
						$('#btnNew').attr('disabled', false);
						$('#btnStowageSave').attr('disabled', false);
						$('#pickfiles1').attr('disabled', false);
						$('#pickfiles2').attr('disabled', false);
						$('#pickfiles3').attr('disabled', false);
						//显示操作列
						var fieldRow = dsStowageFee.getField('feeAction');
						fieldRow.visible(true);
						jslet('#stowageFeeTable').renderAll();
					}else{
						dsStowage.readOnly(true);
						dsRoute.readOnly(true);
						dsStowageFee.readOnly(true);
						$('#btnNew').attr('disabled', true);
						$('#btnStowageSave').attr('disabled', true);
						$('#pickfiles1').attr('disabled', true);
						$('#pickfiles2').attr('disabled', true);
						$('#pickfiles3').attr('disabled', true);
						//隐藏操作列
						var fieldRow = dsStowageFee.getField('feeAction');//得到列对象
						fieldRow.visible(false);//隐藏列
						jslet('#stowageFeeTable').renderAll();//刷新表格
					}
				}
				
				//配送线路，查询出来是无序的，在这里进行排序
				//-------得到 发车网点-->途径网点--> 车目的网点
				var branArray = [];
				//发车网点
				if(dsStowage.getFieldValue('depatureBranch')){
					var brCode = dsStowage.getFieldValue('depatureBranch');
					if($.inArray(brCode, branArray) === -1){
						branArray.push(brCode);
					}
				}
				//途经网点
				var viabranchs = dsStowage.getFieldValue('viaBranch');
				if(viabranchs && $.isArray(viabranchs)){
					$.each(viabranchs, function (key, value) {
						if($.inArray(value, branArray) === -1){
							branArray.push(value);
						}
					});
				}else if(viabranchs){
					var viaBranchArray = viabranchs.split(',');
					$.each(viaBranchArray, function (key, value) {
						if($.inArray(value, branArray) === -1){
							branArray.push(value);
						}
					});
				}
				//目的网点
				if(dsStowage.getFieldValue('targetBranch')){
					brCode = dsStowage.getFieldValue('targetBranch');
					if($.inArray(brCode, branArray) === -1){
						branArray.push(brCode);
					}
				}
				//-------得到 发车网点-->途径网点--> 车目的网点

				//进行数据的排序
				var routeDetails = result.main[0].routeDetails;
				var newRouteDetails = [];
				for(var i=0,len=branArray.length; i<len; i++){
					$.each(routeDetails,function(index,obj){
						if(obj.branchCode == branArray[i]){
							newRouteDetails.push(obj);
						}
					});
				}
				result.main[0].routeDetails = newRouteDetails;
				dsRoute.dataList(newRouteDetails);
				//进行数据的排序
			}
		});
		
		// 打开对话框
		dialogStowage.show();
	};
	
	//配载货物明细
	var dialogStowage = Clui.createDialog({
		title: '配载信息',
		contentId: 'dialogStowage',
		width: 800,
        height: 450,
        buttons:[]
	});
	
	//过滤费用类型
	function filterFeeType(jobTypeId){
		if(jobTypeId === 1){
			dsFeeType.fixedFilter('[stage] == 5');
			dsFeeType.filtered(true);
		}else if(jobTypeId === 2){
			dsFeeType.fixedFilter('[stage] == 4');
			dsFeeType.filtered(true);
		}
	}
	
	//出发网点模糊查询
	window.doGetFilterByDepature=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	//配载类型模糊查询
	window.doGetFilterByJobType=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'jobTypeId';
		else return 'jobTypeName';
	};
	
	//目的网点模糊查询
	window.doGetFilterByTarget=function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	//查询条件寄件网点模糊查询
	window.doGetFilterByQuery=function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	/**
	 * 事件组
	 */
	var events = {
		queryForm : function() {
			var query = goodsTrackCriteria.getRecord();
			if(query){
				$('body').showLoading();
				dsTable.query(query).done(function(result){
					if(result.main.length==0){	//说明没有查询到数据，给出提示信息
						Clui.show('无查询记录，请重新输入查询条件');
					}
					$('body').hideLoading();
				});
			}else{
				Clui.show('请输入运单号');
			}
		},
		
		criteriaCancel : function() {
			goodsTrackCriteria.cancel();
			dsTable.dataList(null);
		},
		
		//3. 打印配载数据
		printstowage : function(){
			var stowageNo = dsStowage.getFieldValue('stowageNo');
			var settings={"stowageNo" : stowageNo};
			var url = '/cl-restapi/stowage/printdata.do';
			Utils.ajax({
				url : url,
				dataJson:settings,
				successHandler : function(data) {
					var dtl = data.main;
					for (var int = 0; int < dtl.length; int++) {
						if(dtl[int].viaBranch){
							var viaBranchStr = null;
							var viaBranchs = dtl[int].viaBranch.split(',');
							for (var a = 0; a < viaBranchs.length; a++) {
								var viaBranch = DataSet.dsBranch.lookup("branchCode",viaBranchs[a],"branchName");
								if(!viaBranchStr){
									viaBranchStr = viaBranch;
								}else{ 
									viaBranchStr = viaBranchStr +","+ viaBranch; 
								}
							}
							dtl[int].viaBranch = viaBranchStr;
						}
						dtl[int].tenantId = user.tenantName;
						dtl[int].targetBranch = DataSet.dsBranch.lookup("branchCode",dtl[int].targetBranch,"branchName");
						dtl[int].depatureBranch = DataSet.dsBranch.lookup("branchCode",dtl[int].depatureBranch,"branchName");
						dtl[int].createBranch = DataSet.dsBranch.lookup("branchCode",dtl[int].createBranch,"branchName");
						dtl[int].senderBranch = DataSet.dsBranch.lookup("branchCode",dtl[int].senderBranch,"branchName");
						dtl[int].receiverBranch = DataSet.dsBranch.lookup("branchCode",dtl[int].receiverBranch,"branchName");
						dtl[int].creator = DataSet.dsUser.lookup("userId",dtl[int].creator,"userName");
						dtl[int].receiverDestination = DataSet.dsDestination.lookup("destinationCode",dtl[int].receiverDestination,"destinationName");
						dtl[int].shippingMethodId = DataSet.dsShippingMethod.lookup("shippingMethodId",dtl[int].shippingMethodId,"shippingMethodName");
						dtl[int].tranSportTypeId = DataSet.dsTransportType.lookup("transportTypeId",dtl[int].tranSportTypeId,"transportTypeName");
					} 
					BizCommonUtils.printReport({'view_stowagesubdetaillist': dtl}, user.tenantId, '配载清单');
				}
			});
		},
		
		showWayBillDetail:function(){
			window.setTimeout(function(){
        		var stowageNo = dsStowage.getFieldValue("stowageNo");
        		upStowageDetailAction(stowageNo);
        	}, 1);
		},
		
		//7. 删除货物明细窗口 
		deleteStowageSubDetail: function(){
			if(!dsStowageSubDetailForBill.confirm()){
				return false;
			}
			
			//1.先判断车辆是否到达, 2.如果把预配载对应的所有货物都删除掉，添加的是其他的货物，那么首先删除配载表中预配载编号，这样就让预配载单恢复，可以重新利用。
            var data = dsStowageSubDetailForBill.selectedRecords();
            var isContinue = true;
            $.each(data, function(key, value){
            	if(value.arrivalCount > 0){
            		Clui.show("货物已到达，不能再做删除操作！");
            		isContinue = false;
            		return false;
            	}
            })
            if(isContinue){
            	dsStowageSubDetailForBill.deleteSelected();
            }
		},
		
		//8. 配载货物明细
		saveStowageSubDetail: function(){
			if(!dsStowageSubDetailForBill.confirm()){
				return false;
			}
			
			SaveStowageSube();
			countWayBillData();
		},
		//9. 关闭配载货物明细窗口
		cancelStowageSub: function(){
			dialogStowageSubDetail.close();
		}
	};
	
	// 修改配载明细数据
	window.upStowageDetailAction = function(stowageNo) {
		//根据stowageNo查询到对应配载单的发车网点
		var depatureBranch = dsStowageQuery.lookup('stowageNo', stowageNo, 'depatureBranch');
		if(depatureBranch === branchCode){
			dsStowageSubDetailForBill.readOnly(false);
			$('#btnStowageSubAdd').attr('disabled', false);
			$('#btnStowageSubDelete').attr('disabled', false);
			$('#btnStowageSubSave').attr('disabled', false);
		}else{
			dsStowageSubDetailForBill.readOnly(true);
			$('#btnStowageSubAdd').attr('disabled', true);
			$('#btnStowageSubDelete').attr('disabled', true);
			$('#btnStowageSubSave').attr('disabled', true);
		}
		DataSet.showStowageDetailPage(stowageNo);
	};
	
	/*---7. 打开配载货物明细 start----------------------------------------------------------------------------------------------------------------*/
	//配载货物明细
	var dialogStowageSubDetail = Clui.createDialog({
		title: '配载货物信息',
		contentId: 'dialogStowageSub',
		width: 800,
        height: 440,
        buttons:[]
	});
	// 打开配载货物明细
	DataSet.showStowageDetailPage = function(stowageNo){
		stowageNoWin = stowageNo;
		// 查询配载数据
		dsStowage.query({'stowageNo': stowageNo}).done(function(result){
			if(result.extraInfo.arrived == "1"){	//有网点做过车辆到达或者到货确认
				$('#btnStowageSubAdd').attr('disabled', true);
				$('#btnStowageSubDelete').attr('disabled', true);
			}else{
				$('#btnStowageSubAdd').attr('disabled', false);
				$('#btnStowageSubDelete').attr('disabled', false);
			}
			// 查询配载数据
			dsStowageSubDetailForBill.query({'stowageNo': stowageNo,'stowageFlag':'flowInfo'}).done(function(result){
				dialogStowageSubDetail.show();
				countWayBillData();
			});
		});
	};
	/*---打开配载货物明细 end----------------------------------------------------------------------------------------------------------------*/
	
	//配载合计
	function countWayBillData(){
	    var data = dsStowageSubDetailForBill.dataList();
	    var billnoCount = 0,
	    	quantitySum = 0,
	    	volumeSum = 0,
	    	weightSum = 0;
	    var wayBillNo = {};
	    if(data && data.length > 0){
	    	$.each(data, function(key,value){
	    		quantitySum = quantitySum + value.quantity;
				volumeSum = volumeSum + value.volume;
				weightSum = weightSum + value.weight;
	    		if(!wayBillNo[value.waybillNo]){
	    			wayBillNo[value.waybillNo] = value.waybillNo;
	    			billnoCount++;
	    		}
	    	})
	    }
	    $('#wayNoCountLab').text(billnoCount);
    	$('#quantitySumLab').text(quantitySum);
    	$('#volumeSumLab').text(volumeSum.toFixed(2));
    	$('#weightSumLab').text(weightSum.toFixed(2));
	}
	
	var actions =  [
	            	{selector: '#btnSearch', evt:'click', func:events.queryForm, actionCode: 'goodstrackquery_query'},
	            	{selector: '#btnCancel', evt:'click', func:events.criteriaCancel, actionCode: 'goodstrackquery_query'},	  
	            	{selector: '#btnStowagePrint', evt:'click', func:events.printstowage, actionCode: 'stowage_query'},
	            	{selector: '#btnWayBillDetail', evt:'click', func:events.showWayBillDetail, actionCode: 'stowage_query'},
	            	
	            	{selector: '#btnStowageSubAdd', evt:'click', func:events.addStowageSubDetail, actionCode: 'stowage_edit'},
	            	{selector: '#btnStowageSubDelete', evt:'click', func:events.deleteStowageSubDetail, actionCode: 'stowage_edit'},
	            	{selector: '#btnStowageSubSave', evt:'click', func:events.saveStowageSubDetail, actionCode: 'stowage_edit'},
	            	{selector: '#btnStowageSubCancel', evt:'click', func:events.cancelStowageSub, actionCode: 'stowage_query'}
	            ];
	
	BizCommonUtils.createAction('st_goodstracking_goodstrackquery', actions);
	
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});