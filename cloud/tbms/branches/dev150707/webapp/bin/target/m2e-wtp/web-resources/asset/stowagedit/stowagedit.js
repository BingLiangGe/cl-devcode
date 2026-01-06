/**
 * Title: stowagedit Author: Infi.wang Date: 2015-01-20
 */
define(function(require) {
	require('./stowagedit.css');
	
	var jslet = require('jslet-ui');// 引入jslet包
	var Cache = require("bizcommon").bizcache;//引入缓存包
	var Clui = require('clui');// 引入文件上传包
	var DataSet = require('./stowagedit-ds');// 引入事后配载dataset
	var Utils = require('common').utils;//引入公共资源包
	var isWelcome =  Utils.request("isWelcome");//欢迎页运单数
	var ENI = require('common').ENI;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	// 创建配载数据集
	var dsStowage = DataSet.dsStowage;
	// 创建费用数据集（保存）
	var dsStowageFee = DataSet.dsStowageFee;
	// 创建配载线路数据
	var dsRoute = DataSet.dsRoute;
	// 配载明细（保存）
	var dsStowageDetail = DataSet.dsStowageDetail;
	// 配载货物明细（保存）
	var dsStowageSubDetail = DataSet.dsStowageSubDetail;
	
	// 配载货物明细数据集(打开的窗口)
	var dsStowageSubDetailForBill = DataSet.dsStowageSubDetailForBill;
	// 配载临时缓存数据集
	var dsStowageSubDetailCache = DataSet.dsStowageSubDetailCache;
	// 运单查询条件数据集
	var dsBillCriteria = DataSet.dsBillCriteria;
	// 运单明细数据集
	var dsBillDetailQuery = DataSet.dsBillDetailQuery;
	// 配载数据集
	var dsStowageQuery = DataSet.dsStowageQuery;
	// 配载查询数据集
	var dsStowageCriteria = DataSet.dsStowageCriteria;
	// 费用类型
	var dsFeeType = DataSet.dsFeeType;
	
	var dsdispatchCriteria = DataSet.dsdispatchCriteria;
	var dsDispatchNo = DataSet.dsDispatchNo;

//	//用于计算拆分件数与拆分体积重量之间的比例的参考值
//	var OldQuantity = 0;
	
	// 用户信息
	var userCode = user.userCode,
		tenantCode = user.tenantCode,
		branchCode = user.branchCode;
	
	/*----------1.添加配载线路 (改变配载数据值的时候触发) Change事件要先创建start------------------------------------------------------------------------------------------------------------------------------------------------------------------------==*/
	//获取配载线路列表
	dsStowage.onFieldChange(function(fieldName,fieldValue){
		var branArray = [];
		var isRepeat = 0;
		if(fieldName == 'depatureBranch' || fieldName=='viaBranch' || fieldName=='targetBranch'){
			//发车网点
			if(dsStowage.getFieldValue('depatureBranch')){
				var brCode = dsStowage.getFieldValue('depatureBranch');
				if($.inArray(brCode, branArray) === -1){
					branArray.push(brCode);
				}else{
					isRepeat = 1;
				}
			}
			//途经网点
			var viabranchs = dsStowage.getFieldValue('viaBranch');
			if(viabranchs && $.isArray(viabranchs)){
				$.each(viabranchs, function (key, value) {
					if($.inArray(value, branArray) === -1){
						branArray.push(value);
					}else{
						isRepeat = 1;
					}
				});
			}else if(viabranchs){
				var viaBranchArray = viabranchs.split(',');
				$.each(viaBranchArray, function (key, value) {
					if($.inArray(value, branArray) === -1){
						branArray.push(value);
					}else{
						isRepeat = 1;
					}
				});
			}
			//目的网点
			if(dsStowage.getFieldValue('targetBranch')){
				brCode = dsStowage.getFieldValue('targetBranch');
				if($.inArray(brCode, branArray) === -1){
					branArray.push(brCode);
				}else{
					isRepeat = 1;
				}
			}
			if(isRepeat === 1){
				Clui.alert('发车网点、途径网点、目的网点有重复数据。',null,"warning");
			}else if(branArray && branArray.length > 0){
				addBranchObj(branArray);
			}
		}else if(fieldName == 'jobType'){
			var jobTypeId = dsStowage.getFieldValue('jobType');
			filterFeeType(jobTypeId);
		}
	});
	//添加配载线路dataset数据
	function addBranchObj(branArray){
		var addBranchs = [];
		
    	$.each(branArray, function(key, value){
    		var routeObj;
    		var isFoundRoute = dsRoute.find('[branchCode] == "'+ value +'"');
    		if(isFoundRoute){
    			routeObj = dsRoute.getRecord();
    		}
    		if(routeObj){
    			addBranchs.push(routeObj);
    		}else{
    			addBranchs.push({'branchCode': value, 'amount': null})
    		}
    	})
    	//要修改。会报错
    	dsRoute.dataList(null);
    	if(addBranchs && addBranchs.length > 0){
    		dsRoute.batchAppendRecords(addBranchs);
    	}
	}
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
	
	/*--------==添加配载线路end------------------------------------------------------------------------------------------------------------------------------------------------------------------------==*/

	//初始化方法
	initialize();
	//欢迎页明细
	function welQueryDetail (){
		if(isWelcome == 'true'){
			dsStowageCriteria.dataList(null);
			
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			//设置为当前时间的前一个月；
			var etm = new Date();
			etm.setHours(0);
			etm.setMinutes(0);
			etm.setSeconds(0);
			etm.setMonth(etm.getMonth()-1);
			
			dsStowageCriteria.setFieldValue('arrivalState','0');
			dsStowageCriteria.setFieldValue('depatureBranch', user.branchCode);
			dsStowageCriteria.setFieldValue('etd',etm,0);
			dsStowageCriteria.setFieldValue('etd',eta,1);
			dsStowageQuery.query(dsStowageCriteria.getRecord()).done(function(data){
				dsStowageCriteria.dataList(null);
				initialize();
			});
		}
	}
	welQueryDetail();
	/**
	 * 事件组
	 */
	var events = {
		//1. 查询配载数据 
		queryStowage : function(){
			if(dsStowageCriteria.confirm()){
				var doneEvent = dsStowageQuery.query(dsStowageCriteria.getRecord());
				if (doneEvent) {
					$('#table').showLoading();
					doneEvent.done(function(result) {
						$('#table').hideLoading();
					}).fail(function(){
						$('#table').hideLoading(); 
					});
				}
			}
		},
		//2. 清空配载查询条件
		cancleStowage : function(){
			dsStowageCriteria.deleteRecord();
			dsStowageCriteria.insertRecord();
			setDefaultValue();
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
					BizCommonUtils.printReport({'view_stowagesubdetaillist': dtl},user.tenantId, '配载清单');
				}
			});
		},
		//4. 保存配载主数据
		saveStowage : function(){
			if(validationStowageData()){
				dsStowage.submitUrl('/cl-restapi/stowage/update.do');
				var doneEvent=dsStowage.submit();
				if(doneEvent){
					$('#table').showLoading();
					doneEvent.done(function(result){
						$('#table').hideLoading();
					   if(!result) { 
					        return;
					    }
						if(result.errorMessage){
							Clui.show(result.errorMessage,'error');
							return;
						}
						
						//清除上传图片的连接内容
						$('.delupload').trigger('del.upload');
						lmaUrls = [];
						Clui.show('配载数据更新成功。','success');
						
						dialogStowage.close();
						dsStowageQuery.query(dsStowageCriteria.getRecord());	//刷新表格数据
					}).fail(function(){
						$('#table').hideLoading(); 
					});
				}
				/*$('#btnPreview1').html('<i class="fa fa-file-image-o"></i> 预览附件');
				$('#filelist1').html("");
				$('#btnPreview2').html('<i class="fa fa-file-image-o"></i> 预览附件');
				$('#filelist2').html("");*/
			}
		},
		
		//5. 新增费用项目
		appendRecord : function() {
			dsStowageFee.appendRecord();
		},
		
		//6. 新增运单货物明细
		addStowageSubDetail: function(){
			if(!dsStowageSubDetailForBill.confirm()){
				return false;
			}
			
			showBillDetailsPage();
			countWayBillData();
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
		},
		
		//10. 查询运单货物明细
		queryBillSubDetail: function(){
			queryWayBills();
		},
		//11. 清空运单查询条件
		cancelBillCriteria: function(){
			dsBillCriteria.deleteRecord();
		},
		//12. 添加运单货物明细
		addBillSubDetail: function(){
			if(!dsBillDetailQuery.confirm()){
				return false;
			}
			
			addBilltoStowageSubDetails();
			countWayBillData();
		},
		//13. 关闭运单货物明细窗口
		cancelBillSubDetail: function(){
			dialogBillSubDetail.close();
			queryWayBills();
			dialogStowageSubDetail.show();
		},
		
		//14. 导出
		dsTableExports: function(e){
			var fileName = '运输作业单.xlsx', data = dsStowageQuery.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
	};
	
	//表格金额计算
	dsStowageFee.onFieldChange(function(){
		dsStowageFee.confirm();		
	});

	dsRoute.onFieldChange(function(){
		dsRoute.confirm();		
	});
	/**
	 * 动态给按钮加事件
	 */
	var actions =  [
	{selector: '#btnNew', evt:'click', func:events.appendRecord, actionCode: 'stowage_edit'},
	{selector: '#btnExports', evt:'click', func:events.dsTableExports, actionCode: 'stowage_query'},
	
	{selector: '#btnStowageSearch', evt:'click', func:events.queryStowage, actionCode: 'stowage_query'},
	{selector: '#btnStowageCancle', evt:'click', func:events.cancleStowage, actionCode: 'stowage_query'},
	
	{selector: '#btnStowagePrint', evt:'click', func:events.printstowage, actionCode: 'stowage_query'},
	{selector: '#btnStowageSave', evt:'click', func:events.saveStowage, actionCode: 'stowage_edit'},
	
	{selector: '#btnStowageSubAdd', evt:'click', func:events.addStowageSubDetail, actionCode: 'stowage_edit'},
	{selector: '#btnStowageSubDelete', evt:'click', func:events.deleteStowageSubDetail, actionCode: 'stowage_edit'},
	{selector: '#btnStowageSubSave', evt:'click', func:events.saveStowageSubDetail, actionCode: 'stowage_edit'},
	{selector: '#btnStowageSubCancel', evt:'click', func:events.cancelStowageSub, actionCode: 'stowage_query'},
	
	{selector: '#btnBillQuer', evt:'click', func:events.queryBillSubDetail, actionCode: 'stowage_query'},
	{selector: '#btnBillClear', evt:'click', func:events.cancelBillCriteria, actionCode: 'stowage_query'},
	{selector: '#btnBillSubSave', evt:'click', func:events.addBillSubDetail, actionCode: 'stowage_edit'},
	{selector: '#btnBillSubCancel', evt:'click', func:events.cancelBillSubDetail, actionCode: 'stowage_query'}
];

	BizCommonUtils.createAction('stowagedit_menu', actions);
	
	//初始化
	function initialize() {
		// 设置字段多选
		var fldObj = dsStowage.getField('viaBranch');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		
		fldObj = dsBillCriteria.getField('receiverBranch');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		fldObj = dsBillCriteria.getField('receiverDestination');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		fldObj = dsBillCriteria.getField('senderBranch');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		
		//getStowageNo();//获取配载单号
		//构建表格
		//1. 配载数据集
		dsStowageQuery.recordClass('com.chenlai.cloud.tms.stowage.StowageStatic')
		dsStowageQuery.queryUrl('/cl-restapi/stowage/find.do');
		
		//2. 保存操作的配载数据集
		dsStowage.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
		dsStowage.submitUrl('/cl-restapi/stowage/update.do');
		dsStowage.autoShowError(false);
		dsStowage.queryUrl('/cl-restapi/stowage/detail/find.do');
		
		//3. 配载货物明细数据集
		dsStowageSubDetailForBill.recordClass('com.chenlai.cloud.tms.stowage.StowageDetail')
		dsStowageSubDetailForBill.queryUrl('/cl-restapi/stowage/subdetail/findbyno.do');
		
		//4. 运单明细数据集
		dsBillDetailQuery.queryUrl("/cl-restapi/stowage/stowagedit/billdetail/find.do");
		
		//5. 初始化配载数据查询条件
		dsStowageCriteria.insertRecord();
		//dsStowageCriteria.getField('etd').valueStyle(jslet.data.FieldValueStyle.BETWEEN);
		setDefaultValue();
		
	};
	
	//设置默认值
	function setDefaultValue(){
		//5. 设置默认时间为当天00：00:00；
		var date = new Date();
		date.setHours(0);
		date.setMinutes(0);
		date.setSeconds(0);
		var dateend = new Date()
		dateend.setHours(23);
		dateend.setMinutes(59);
		dateend.setSeconds(59);
		dsStowageCriteria.setFieldValue('etd', date, 0);
		dsStowageCriteria.setFieldValue('etd', dateend, 1);
		dsStowageCriteria.setFieldValue('depatureBranch', branchCode);
	}
	/*-----------2. 上传附件start-----------------------------------------------------------------------------------------------------------------------------------------*/
	var upload1 = Clui.createCusUpload({
		browse_button:'pickfiles1',filelist:'filelist1',container:'container1',
		resize: false,
		max_file_size: '1mb',
		fileUploaded:function(url, fileName){
			dsStowage.setFieldValue("vehicleLicenseAttach",url);
			dsStowage.setFieldValue("vehicleLicenseName",fileName);
		},
		deletes: function(url,fileName){
			dsStowage.setFieldValue("vehicleLicenseAttach",null);
			dsStowage.setFieldValue("vehicleLicenseName",null);
		}
	});
	var upload2 = Clui.createCusUpload({
		browse_button:'pickfiles2',filelist:'filelist2',container:'container2',
		resize: false,
		max_file_size: '1mb',
		fileUploaded:function(url, fileName){
			dsStowage.setFieldValue("drivingLicenseAttach",url);
			dsStowage.setFieldValue("drivingLicenseName",fileName);
		},
		deletes: function(url,fileName){
			dsStowage.setFieldValue("drivingLicenseAttach",null);
			dsStowage.setFieldValue("drivingLicenseName",null);
		}
	});
	var lmaUrls = [];
	var lmaFilenames = [];
	var upload3 = Clui.createCusUpload({
		browse_button:'pickfiles3',filelist:'filelist3',container:'container3',
		resize: false,
		limits: 3,
		max_file_size: '1mb',
		fileUploaded:function(url, fileName){
			lmaUrls.push(url);
			lmaFilenames.push(fileName)
			dsStowage.setFieldValue("loadingMapAttach",lmaUrls.join(','));
			dsStowage.setFieldValue("loadingMapName",lmaFilenames.join(','));
		},
		deletes: function(url,fileName){
			for(var i in lmaUrls){
				if(lmaUrls[i] == url){
					lmaUrls.splice(i,1);
				}
				if(lmaFilenames[i] == fileName){
					lmaFilenames.splice(i,1);
				}
			}
			dsStowage.setFieldValue("loadingMapAttach",lmaUrls.join(','));
			dsStowage.setFieldValue("loadingMapName",lmaFilenames.join(','));
		}
	});
	/*-----------上传附件end-----------------------------------------------------------------------------------------------------------------------------------------*/

	/*---1. 修改、删除配载数据按钮操作事件start----------------------------------------------------------------------------------------------------------------*/
	window.upStowageAction = function(stowageNo) {
		DataSet.showStowagePage(stowageNo);
	};
	// 删除配载数据
	window.deleStowageAction = function(stowageNo) {
		//根据stowageNo查询到对应配载单的发车网点
		var depatureBranch = dsStowageQuery.lookup('stowageNo', stowageNo, 'depatureBranch');
		if(depatureBranch !== branchCode){
			Clui.show('该配置单不属于用户当前网点，不能删除。');
			return;
		}
		dsStowageSubDetailForBill.query({'stowageNo': stowageNo}).done(function(result){
			var deleteData = dsStowageSubDetailForBill.dataList();
			if(deleteData.length == 0){
				Clui.confirm("确认删除配载号为： "+stowageNo+"的配载信息？",function(){
					Utils.ajax({
						url : "/cl-restapi/stowage/delete.do?stowageNo="+stowageNo,
						async : false,
						successHandler : function(data) {
							if (data) {
								if(data.result == 'success'){
								Clui.alert('删除成功！',null,"success");
								dsStowageQuery.query(dsStowageCriteria.getRecord());
								}
							}else{
								console.log("删除失败！");
							} 
						},
					});
				});
		  }else{
			  Clui.alert("请先删除货物信息！",null,"warning");
		  }
		});
		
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
	
	//修改按钮，打开配载主数据页面
	var dialogStowage = Clui.createDialog({
		title: '配载信息',
		contentId: 'dialogStowage',
		width: 800,
        height: 450,
        buttons:[]
	});
	
	window.previewImage = function(obj){
		var url = obj.getAttribute('data-href');
		//判断url是否为文件名称
		if (!Utils.isUrl(url)) {
			url = Utils.getImageURL(Utils.getUser(), url);
		}
			Clui.previewImage(url);
	}
	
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
	/*---修改、删除配载数据按钮操作事件end----------------------------------------------------------------------------------------------------------------*/

	/*---7. 打开配载货物明细 start----------------------------------------------------------------------------------------------------------------*/
	//配载货物明细
	var dialogStowageSubDetail = Clui.createDialog({
		title: '配载货物信息',
		contentId: 'dialogStowageSub',
		width: 800,
        height: 440,
        buttons:[]
	});
	var stowageNoWin = '';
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
			dsStowageSubDetailForBill.query({'stowageNo': stowageNo}).done(function(result){
				dialogStowageSubDetail.show();
				countWayBillData();
			});
		});
	};
	/*---打开配载货物明细 end----------------------------------------------------------------------------------------------------------------*/
	
	
	/*---9. 打开运单货物明细窗口 start----------------------------------------------------------------------------------------------------------------*/
	// 1. 打开运单明细窗口
	var dialogBillSubDetail = Clui.createDialog({
		title: '运单货物信息',
		contentId: 'dialogBillSub',
		width: 800,
        height: 440,
        buttons:[],
        cancel: function(){//取消事件
        	dialogStowageSubDetail.show();
        },
	});
	
	function showBillDetailsPage(){
		dialogBillSubDetail.show();
		dialogStowageSubDetail.close();
		// 2. 查询运单货物明细
		queryWayBills();
	}
	
	// 查询运单货物明细数据
	function queryWayBills(){
		//1. 获取查询条件
		var queryRecord = dsBillCriteria.getRecord() ? dsBillCriteria.getRecord() : {};
		
		//2. 获取运单编号列表
		var data = dsStowageSubDetailForBill.dataList();//预配载数据集
		var stockIds = getStockIds(data);
		
		//var stowageNo = data ? data[0].stowageNo : '';
		var stowageNo = stowageNoWin;
		//3. 增加查询条件
		queryRecord.stockIds = stockIds;
		queryRecord.stowageNo = stowageNo;
		
		
		//5. 执行查询
		var doneEvent = dsBillDetailQuery.query(queryRecord);
		if(doneEvent){
			doneEvent.done(function(result){
				if(result && result.main){
					dsBillDetailQuery.dataList(result.main);
				}
			})
		}
	}
	//获取配载明细表格中的主键
	function getStockIds(data){
		var stockIds = [];
		var obj = {};
		if(data && data.length > 0){
			$.each(data, function(key, value){
				if(!obj[value.keyStr]){
					obj[value.keyStr] = value.keyStr;
				}
			})
		}
		if(obj){
			$.each(obj, function(key, vlaue){
				stockIds.push(key);
			})
		}
		return stockIds
	}
	
	// TODO. 以后不用  获取到运单编号列表
	function getWayBillNos(stowageSubDetails){
		wayBillNos = [];
		var obj = {};
		if(stowageSubDetails && stowageSubDetails.length > 0){
			$.each(stowageSubDetails, function(key, value){
				if(!obj[value.waybillNo + '-' + value.billDetailId]){
					obj[value.waybillNo + '-' + value.billDetailId] = value.waybillNo + '-' + value.billDetailId;
				}
			})
		}
		if(obj){
			$.each(obj, function(key, value){
				wayBillNos.push(key);
			})
		}
		return wayBillNos;
	}
	/*---打开运单货物明细窗口end----------------------------------------------------------------------------------------------------------------*/
	
	
	/*---9. 添加运单货物明细 end----------------------------------------------------------------------------------------------------------------*/
	// 预配载货物明细数据
	var cachePrestowageSubDetails = [];
	
	//把选择的运单数据转换为预配载数据
	function addBilltoStowageSubDetails(){
		var stowageSubDetailSelect = dsBillDetailQuery.selectedRecords();
		var stowageSubDetails = dsStowageSubDetailForBill.dataList();
		var resultData = [];
		
		//1. 把所有选中的运单数据都转换为预配载数据
		if(stowageSubDetailSelect && stowageSubDetailSelect.length > 0){
			$.each(stowageSubDetailSelect, function(key, value){
				var item = {keyStr: value.keyStr, 'stowageNo': stowageNoWin, 'stockBranchCode': value.stockBranchCode,
						tenantId: value.tenantId, billDetailId: value.billDetailId, goodsId: value.goodsId,
						subsidiaryQuantity: value.subsidiaryQuantity, isStowed: value.isStowed,
						waybillNo: value.waybillNo, receiveRcustomer: value.receiveRcustomer,
						senderBranch: value.senderBranch, receiverDestination: value.receiverDestination, 
						receiverBranch: value.receiverBranch, createTime: value.createTime, 
						goodsName: value.goodsName, permissionQuantity: value.permissionQuantity,
						permissionVolume: value.permissionVolume, permissionWeight: value.permissionWeight,
						quantity: value.quantity, volume: value.volume, weight: value.weight, 
						unitOfVolume: value.unitOfVolume, unitOfWeight: value.unitOfWeight,
						arrivalCount: value.arrivalCount, arrivalVolume: value.arrivalVolume,
						arrivalWeight: value.arrivalWeight, transPortTypeId: value.transPortTypeId,
						shippingMethodId: value.shippingMethodId, pickupMethodId: value.pickupMethodId,
						remark: value.remark}
				resultData.push(item);
			})
		}
		//2. 如果预配载数据为空，就直接给预配载数据集赋值
		if(!stowageSubDetails || stowageSubDetails.length == 0){
			dsStowageSubDetailForBill.dataList(resultData);
		}else{
			dsStowageSubDetailForBill.batchAppendRecords(resultData);
		}
		dsStowageSubDetailForBill.indexFields('waybillNo');
		// 打开对话框
		dialogBillSubDetail.close();
		queryWayBills();
		dialogStowageSubDetail.show();
		//btnBillSubSave btnBillSubCancel
	}
	/*---添加运单货物明细 end----------------------------------------------------------------------------------------------------------------*/
	
	
	/*--- 7. 配载数据检查 start----------------------------------------------------------------------------------------------------------------*/
	// 1. 验证主数据（提交保存前对数据有效性做验证）
	function validationStowageData(){
		var stowageData = dsStowage.dataList();
		
		// 1. 验证配载数据
		if(!stowageData){
			Clui.alert('配载数据不存在，不能保存。',null,"warning");
			return false;
		}
		// 拿到配载数据集条数
		var stowageSize = stowageData.length;
		
		if(stowageSize <= 0){
			Clui.alert('配载数据不存在，不能保存。',null,"warning");
			return false;
		}
		
		// 2. 验证发车时间和预到时间
		var etd = stowageData[0].etd ? stowageData[0].etd.getTime() : undefined;
		var eta = stowageData[0].eta ? stowageData[0].eta.getTime() : undefined;
		if(etd && eta && etd >= eta){
			Clui.alert('发车时间不能早于预到时间。',null,"warning");
			return false;
		}
		
		// 3. 发车、途径、目的网点不能重复
		var isRepeat = 0;
		var depatureBranch = stowageData[stowageSize - 1].depatureBranch;//发车网点
		var viaBranch = stowageData[stowageSize - 1].viaBranch;//途径网点
		var targetBranch = stowageData[stowageSize - 1].targetBranch;//目的网点
		if(depatureBranch && targetBranch && depatureBranch == targetBranch){
			Clui.alert('发车网点和目的网点不能相同。',null,"warning");
			return false;
		}
		if(depatureBranch && viaBranch){
			isRepeat = 0;
			if($.isArray(viaBranch)){
				$.each(viaBranch, function(key, value){
					if(depatureBranch == value){
						isRepeat = 1;
						return;
					}
				})
			}else{
				if(depatureBranch == viaBranch){
					isRepeat = 1;
					return;
				}
			}
			if(isRepeat === 1){
				Clui.alert('途径网点不能包含发车网点。',null,"warning");
				return false;
			}
		}
		if(targetBranch && viaBranch){
			isRepeat = 0;
			if($.isArray(viaBranch)){
				$.each(viaBranch, function(key, value){
					if(depatureBranch == value){
						isRepeat = 1;
						return;
					}
				})
			}else{
				if(depatureBranch == viaBranch){
					isRepeat = 1;
					return;
				}
			}
			if(isRepeat === 1){
				Clui.alert('途径网点不能包含目的网点。',null,"warning");
				return false;
			}
		}
		
		//4. 费用
		var totalFee = 0;//费用合计
		var isEmpty = 0;
		var keyObject = {};//定义主键对象
		var feeDetails = stowageData[stowageSize - 1].feeDetails;
		if(feeDetails){
			isEmpty = 0;
			totalFee = 0;
			$.each(feeDetails, function(key, value){
				//如果费用类型为空，或金额为0就跳出循环，提示用户
				if(!value.feeId){
					isEmpty = 1;
				}
				//如果费用类型有重复，就跳出循环提示用户
				
				if(!keyObject[value.feeId]){
					keyObject[value.feeId] = value.feeId;
				}else{
					isEmpty = 2;
				}
				totalFee += value.amount ? value.amount : 0;
			})
			if(isEmpty === 1){
				Clui.alert('配载费用信息中费用类型不能为空。',null,"warning");
				return false;
			}else if(isEmpty === 2){
				Clui.alert('配载费用信息中费用类型不能重复。',null,"warning");
				return false;
			}
		}
		
		//5. 配送线路不能为空
		var totalRoute = 0;//配送费用合计
		var routeDetails = stowageData[stowageSize - 1].routeDetails;
		if(!routeDetails){
			Clui.alert('配送线路明细不能为空。',null,"warning");
			return false;
		}else{
			isEmpty = 0;
			totalRoute = 0;
			$.each(routeDetails, function(key, value){
				if(!value.branchCode){
					isEmpty = 1;
					return;
				}
				totalRoute += value.needPay ? value.needPay : 0;
			})
			if(isEmpty === 1){
				Clui.alert('配送线路明细中网点不能为空，金额不能为0。',null,"warning");
				return false;
			}
		}
		
		//7. 费用总额和配送线路费用总和必须相等
		if(totalFee.toFixed(2) !== totalRoute.toFixed(2)){
			Clui.alert('配载费用总额和配送线路费用总额不相等。',null,"warning");
			return false;
		}
		//8. 判断用户的配载权限
		if(DataSet.currentBranch.stowageRights === 1 && stowageData[stowageSize - 1].jobType === 1){
			Clui.alert('该用户不能做干线配载',null,"warning");
			return false;
		}
		return true;
	}
	
	// 2. 验证配载明细数据（提交保存前对数据有效性做验证）
	function validationStowageSubData(){
//		var stowageData = dsStowage.dataList();
		var detailData = dsStowageDetail.dataList();
		var subDetailData = dsStowageSubDetail.dataList();
		//1. 配载货物明细不能为空
//		var stowageSubDetails = stowageData[0].stowageSubDetails;
		if(!subDetailData || subDetailData.length == 0
		   || !detailData || detailData.length == 0){
			Clui.alert('配载货物明细不能为空。',null,"warning");
			return false;
		}
		
		//2. 修改的拆分件数不能多于可用件数，也不能小于0
		var correctData = 0;
		$.each(subDetailData, function(key, value){
			if(value.quantity <= 0 || value.volume < 0 || value.weight < 0){
				correctData = 1;
				return;
			}else if(value.quantity > value.permissionQuantity){
				correctData = 2;
			}
		})
		if(correctData == 1){
			Clui.alert('拆分件数、拆分体积，拆分重量不能小于0!',null,"warning");
			return false;
		}
		if(correctData == 2){
			Clui.alert('增加的拆分件数不能超过库存件数!',null,"warning");
			return false;
		}
		return true;
	}
	/*--- 配载数据检查 end----------------------------------------------------------------------------------------------------------------*/
	
	/*---8. 配载明细、保存逻辑 start----------------------------------------------------------------------------------------------------------------*/
	var oldQuantity = 0;
	//var OldDsStrowageSubDetailData = null;
	function SaveStowageSube(){
		//OldDsStrowageSubDetailData=dsStowageSubDetail.dataList();
		//配载明细数据
		var subDetailData = dsStowageSubDetailForBill.dataList();
		
		//1. 给配载明细和配载货物明细赋值
		setStowageSubDetail(subDetailData);
	}
	
//	// 选中的货物明细
//	var stowageSelectData = [];
	// 给配载明细数据集、配载货物明细数据集赋值
	function setStowageSubDetail(subDetailData){
		//1. 初始化配载货物明细和，配载明细（把数据设置为空）
		var empty = null;
		dsStowageSubDetail.dataList(empty);
		dsStowageDetail.dataList(empty);
		
		//2. 给货物明细赋值
		if(subDetailData && subDetailData.length > 0){
			var stowageSubDetails = [];
			$.each(subDetailData, function(key, value){
				var detail = { tenantid: value.tenantId, stowageno: stowageNoWin, waybillno: value.waybillNo, billdetailid: value.billDetailId, quantity: value.quantity,
						volume: value.volume, weight:value.weight, stockBranchCode: value.stockBranchCode, permissionQuantity: value.permissionQuantity,
						isStowed: value.isStowed, subsidiaryQuantity: value.subsidiaryQuantity};
				stowageSubDetails.push(detail);
			})
			dsStowageSubDetail.dataList(stowageSubDetails);//货物明细
			//3. 给配载明细赋值
			if(stowageSubDetails && stowageSubDetails.length > 0){
				setStowageDetail(stowageSubDetails)
			}
		}else{
			//没有明细就直接提交数据
			updateStowageDetail();
		}
		
	}
	
	// 给配载明细数据集赋值
	function setStowageDetail(stowageSubDetails){
		var wayBillNos={};
		var stowageDetails = [];
		//1. 先拿出所有的运单编号
		$.each(stowageSubDetails,function(key,vlaue){
			if(!wayBillNos[vlaue.waybillno]){
				wayBillNos[vlaue.waybillno] = 1;
			}
		})
		if(wayBillNos){
			//2. 计算每个运单的总拆件数，把同一运单的不同货物拆件数合计
			$.each(wayBillNos,function(billNoKey, billNovalue){
				var tenantid = 0,
					stowageno = '',
					waybillno = '',
					subquantity = 0,
					subvolume = 0,
					subweight = 0;
				//3. 计算同一运单的不同货物拆件数合计数
				$.each(stowageSubDetails,function(dkey,dvalue){
					if(billNoKey == dvalue.waybillno){
						tenantid = dvalue.tenantid;
						stowageno = dvalue.stowageno;
						waybillno = dvalue.waybillno;
						subquantity = Utils.accAdd(subquantity, dvalue.quantity);
						subvolume = Utils.accAdd(subvolume, dvalue.volume);
						subweight = Utils.accAdd(subweight, dvalue.weight);
					}
				})
				var detail = { tenantid : tenantid, stowageno : stowageno, waybillno : waybillno, subquantity : subquantity,
					subvolume : subvolume, subweight : subweight };
				stowageDetails.push(detail);
			})
			//4. 给运单明细数据集赋值，运单明细是每个运单对应的拆件数量（没有精确到货物）
			dsStowageDetail.dataList(stowageDetails);
			
			// 5. 更新配载明细
			if(validationStowageSubData()){
				updateStowageDetail();
			}
		}
	}
	function updateStowageDetail(){
		//2. 保存操作的配载数据集
		dsStowage.submitUrl('/cl-restapi/stowage/detail/update.do');
		dsStowage.submit().done(function(result){
			if(result.errorMessage){
				Clui.show(result.errorMessage,'error');
				return;
			}
			Clui.show('配载数据更新成功。');
		});
		dialogStowageSubDetail.close();
		dsStowageQuery.query(dsStowageCriteria.getRecord());
	}
	/*---配载明细、保存逻辑end----------------------------------------------------------------------------------------------------------------*/
	
	/*---12. 目的地的值改变时改变网点编号的值-调用函数  start----------------------------------------------------------------------------------------------------------------*/
	dsBillCriteria.onFieldChange(function(fieldName, fieldValue) {
			if(fieldName == 'receiverDestination'){
				var destinationCode = dsBillCriteria.getFieldValue("receiverDestination");
				var data = {destinationCode:destinationCode};
				Utils.ajax({
					url : "/cl-restapi/destination/findBranchCode.do",
					data:data,
					dataType:'json',
					async : false,
					successHandler : function(data) {
						if (data) {
							dsBillCriteria.setFieldValue('receiverBranch', data.result);
						} else {
						}
					},
				});
			}
	});
	/*---目的地的值改变时改变网点编号的值-调用函数  start----------------------------------------------------------------------------------------------------------------*/
	//修改货物明细数量、体积、重量的时候统计配载合计
	dsStowageSubDetailForBill.onFieldChange(function(fieldName, fieldValue){
		if(fieldName == 'quantity' || fieldName == 'volume' || fieldName == 'weight'){
			//1. 计算合计
			countWayBillData();
			//2. 修改备注信息、修改拆件体积和拆件重量
			var quantity = dsStowageSubDetailForBill.getFieldValue('quantity') || 0,
				volume = 0,
				weight = 0,
				unitOfVolume = dsStowageSubDetailForBill.getFieldValue('unitOfVolume') || 0,
				unitOfWeight = dsStowageSubDetailForBill.getFieldValue('unitOfWeight') || 0,
				goodsName = dsStowageSubDetailForBill.getFieldValue('goodsName'),
			volume = Utils.accMul(quantity, unitOfVolume);
			weight = Utils.accMul(quantity, unitOfWeight);
			
			if(fieldName=='quantity'){
				dsStowageSubDetailForBill.setFieldValue('remark','配载' + quantity + '件' + goodsName);
				dsStowageSubDetailForBill.setFieldValue('volume', volume);
				dsStowageSubDetailForBill.setFieldValue('weight', weight);
				
			}
		}
	});
	
	//验证拆分数量
	dsStowageSubDetailForBill.getField('quantity').customValidator(function(fldObj, fldValue){
		var permissionQuantity = dsStowageSubDetailForBill.getFieldValue('permissionQuantity');
		if(!permissionQuantity){
			permissionQuantity = 0;
		}
		if(fldValue>permissionQuantity){
			$('#btnStowageSubSave').attr('disabled', true);
			dsStowageSubDetailForBill.focusEditControl('quantity');
			return "拆分件数不能大于件数";
		}else{
			$('#btnStowageSubSave').attr('disabled', false);
			return null;
		}
	});
	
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
	
	//（第二个弹窗）新增运单按钮弹窗。修改备注信息
	dsBillDetailQuery.onFieldChange(function(fieldName,fieldValue){
		if(fieldName=='quantity'){
			var quantity = fieldValue || 0,
				volume = 0,
				weight = 0,
				unitOfVolume = dsBillDetailQuery.getFieldValue('unitOfVolume') || 0,
				unitOfWeight = dsBillDetailQuery.getFieldValue('unitOfWeight') || 0,
				goodsName = dsBillDetailQuery.getFieldValue('goodsName');
			volume = Utils.accMul(quantity, unitOfVolume);
			weight = Utils.accMul(quantity, unitOfWeight);
			dsBillDetailQuery.setFieldValue('volume', volume);
			dsBillDetailQuery.setFieldValue('weight', weight);
			dsBillDetailQuery.setFieldValue('remark','配载' + quantity + '件' + goodsName);
			
		}
	});
	
	//验证拆分数量
	dsBillDetailQuery.getField('quantity').customValidator(function(fldObj, fldValue){
		var currStock = dsBillDetailQuery.getFieldValue('permissionQuantity') || 0;
		if(currStock<fldValue){
			dsBillDetailQuery.focusEditControl('quantity');
			return '拆分件数不能大于件数！';
		}
	    return null;
	});
	/*---11. 下拉列表模糊查询（放在最后）start----------------------------------------------------------------------------------------------------------------*/
	//供应商模糊查询
	window.doGetFilterFieldBySupplier = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'supplierId';
		else return 'supplierName';
	};
	
	//车辆模糊查询
	window.doGetFilterFieldByVehicle=function(lkds1, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'vehicleId';
		else return 'vehicleNo';
	};
	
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
	/*---下拉列表模糊查询end----------------------------------------------------------------------------------------------------------------*/
	
	/*---添加操作按钮Start----------------------------------------------------------------------------------------------------------------*/
	//操作
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var stowage = document.createElement("a");
				stowage.innerHTML = '配载';
				stowage.href = 'javascript:void(0);';
				stowage.onclick=function(){
					window.setTimeout(function(){
						var stowageNo = dsStowageQuery.getFieldValue("stowageNo");
						upStowageAction(stowageNo);
						}, 1);
	            }
				
	            var dlt = document.createElement("a");
	            dlt.innerHTML = '删除';
	            dlt.href = 'javascript:void(0);';
	            dlt.onclick=function(){
	            	window.setTimeout(function(){
	            		var stowageNo = dsStowageQuery.getFieldValue("stowageNo");
						deleStowageAction(stowageNo);
	            	}, 1);
	            }
	            
	            var transport = document.createElement("a");
	            transport.innerHTML = '明细';
	            transport.href = 'javascript:void(0);';
	            transport.onclick=function(){
	            	window.setTimeout(function(){
	            		var stowageNo = dsStowageQuery.getFieldValue("stowageNo");
	            		upStowageDetailAction(stowageNo);
	            	}, 1);
	            }
	            
	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
	            var empty1 = document.createElement("span");
	            empty1.innerHTML = ' ';
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(stowage);
	            oDiv.appendChild(empty);
	            oDiv.appendChild(dlt);
	            oDiv.appendChild(empty1);
	            oDiv.appendChild(transport);
			}
		};
	
	// 带有特殊列表格
	childFldCfg = { type: "DBTable", dataset: "stowageQueryDs",onlySpecifiedCol: true, rowHeight:28,
		columns: [{cellRender: commandCellRender,width:100,label:'操作'},
		          { field: "jobType" },{ field: "stowageNo" },
		          { field: "etd" },{ field: "depatureBranch" }, { field: "viaBranch" },
		          { field: "targetBranch" }, { field: "vehicleSupplier" }, { field: "contactor" }, 
		          { field: "tel" }, { field: "vehicleNo" }, { field: "vehicleLicense" }, 
		          { field: "driver" },{ field: "drivingLicense" },{ field: "remark" },
		        ]
	};
	/*---添加操作按钮End----------------------------------------------------------------------------------------------------------------*/
	
	//网点模糊查询
	window.doGetFilterByBranch = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	//供应商模糊查询
	window.doGetFilterFieldBySupplier = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'supplierCode';
		else return 'supplierName';
	};
	
	//车辆模糊查询
	window.doGetFilterFieldByVehicle=function(lkds1, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'vehicleId';
		else return 'vehicleNo';
	};
	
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
	
	
	Utils.autoPageSize(160);
	
	window.setTimeout(function(){
		jslet.ui.install(null,function(){
			parent.globalModule.pageDone(menuId);
		});
	},50);
	
});
