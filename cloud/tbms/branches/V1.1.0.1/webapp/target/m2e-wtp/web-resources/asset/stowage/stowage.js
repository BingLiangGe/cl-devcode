/**
 * Title: tenant Author: Lance.Lin Date: 2015-01-20
 */
define(function(require) {
	require('./stowage.css');
	
	var jslet = require('jslet-ui');// 引入jslet包
		Clui = require('clui'),// 引入公共包
		DataSet = require('./stowage-ds'),// 引入事后配载dataset
		Utils = require('common').utils;//引入公共资源包
		
	var BizCommonUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');	

	// 创建配载数据集
	var dsStowage = DataSet.dsStowage;
	
	// 创建供应商数据集
	var dsVehiclesSupplier = DataSet.dsVehiclesSupplier;
	// 创建车辆数据集
	var dsVehicles = DataSet.dsVehicles;
	// 创建网点数据集
	var dsBranch = DataSet.dsBranch;
	// 创建目的地数据集
	var dsDestination = DataSet.dsDestination;
	// 创建用户数据集
	var dsUser = DataSet.dsUser;
	// 创建运输方式数据集
	var tranSportType = DataSet.tranSportType;
	// 创建送货方式数据集
	var shippingMethod = DataSet.shippingMethod;
	// 创建工作类型数据集
	var dsJobType = DataSet.dsJobType;
	// 可配载运单查询数据集
	var dsBillQuery = DataSet.dsBillQuery;
	// 费用类型
	var dsFeeType = DataSet.dsFeeType;
	// 创建费用数据集（保存）
	var dsStowageFee = DataSet.dsStowageFee;
	// 配载线路费用
	var dsRoute = DataSet.dsRoute;
	// 可配载单数据集(查询)
	var dsStowageDetailQuery = DataSet.dsStowageDetailQuery;
	// 配载明细数据集（保存）
	var dsStowageDetail = DataSet.dsStowageDetail;
	// 配载货物明细数据集（保存）
	var dsStowageSubDetail = DataSet.dsStowageSubDetail;
	
	//用户信息
	var userCode = user.userCode,
		tenantCode = user.tenantCode,
		branchCode = user.branchCode;
	
	
	//设置置灰
	function setStowageDisabled(flag){
		if(flag){
			dsStowage.readOnly(false);
			DataSet.dsStowageFee.readOnly(false);
			DataSet.dsRoute.readOnly(false);
			DataSet.dsStowageDetail.readOnly(false);
			DataSet.dsStowageSubDetail.readOnly(false);
			$("#btnSaveAndContinue").attr("disabled",false);
			$("#pickfiles1").attr("disabled",false);
			$("#pickfiles2").attr("disabled",false);
			$("#pickfiles3").attr("disabled",false);
			$("#btnNew").attr("disabled",false);
		}else{
			dsStowage.readOnly(true);
			DataSet.dsStowageFee.readOnly(true);
			DataSet.dsRoute.readOnly(true);
			DataSet.dsStowageDetail.readOnly(true);
			DataSet.dsStowageSubDetail.readOnly(true);
			$("#btnSaveAndContinue").attr("disabled",true);
			$("#pickfiles1").attr("disabled",true);
			$("#pickfiles2").attr("disabled",true);
			$("#pickfiles3").attr("disabled",true);
			$("#btnNew").attr("disabled",true);
		}
	}
	// 配载单编号
	var stowageNo='';
	var stowageNoForPrint="";
	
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
			if(viabranchs && viabranchs.length > 0){
				$.each(viabranchs, function (key, value) {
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
				Clui.alert('发车网点、途经网点、目的网点有重复数据！',null,"warning");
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
		var branchList = dsRoute.dataList();
		var addBranchs = [];
		
    	$.each(branArray, function(key, value){
    		var routeObj;
    		var isFoundRoute = dsRoute.find('[routeBranch] == "'+ value +'"');
    		if(isFoundRoute){
    			routeObj = dsRoute.getRecord();
    		}
    		if(routeObj){
    			addBranchs.push(routeObj);
    		}else{
    			addBranchs.push({'routeBranch': value, 'amount': null})
    		}
    	})
    	//要修改！会报错
    	dsRoute.dataList(null);
    	if(addBranchs && addBranchs.length > 0){
    		dsRoute.batchAppendRecords(addBranchs);
    	}
	}
	//过滤费用类型
	function filterFeeType(jobTypeId){
		if(jobTypeId === 1){
			dsFeeType.fixedFilter('[stage] == 5');//干线
			dsFeeType.filtered(true);
		}
	}
	/*--------==添加配载线路end------------------------------------------------------------------------------------------------------------------------------------------------------------------------==*/
	
	initialize();//初始化
	
	dsStowageFee.onFieldChange(function(){
		
		dsStowageFee.confirm();
		
		//为发车网点设置默认金额
		DataSet.dsRoute.iterate(function(){
			this.setFieldValue('amount',0);
		});
		
		dsRoute.first();
		dsRoute.setFieldValue("amount",dsStowageFee.aggradedValues().amount.sum);
	});
	dsRoute.onFieldChange(function(){
		try {
			var oldRecno = dsRoute.recno();
			if(oldRecno == 0){
				return;
			}else{
				var oldAmount = dsRoute.getFieldValue('amount');
				dsRoute.recno(0);
				var OldFirstAmount = dsRoute.getFieldValue('amount');
				var amountKey = OldFirstAmount -oldAmount;
				if(amountKey < 0){
					if(dsRoute.aggradedValues().amount.sum > dsStowageFee.aggradedValues().amount.sum){
						Clui.alert("配载费用总额和配送线路费用总额不相等！",null,"warnning");
						dsRoute.confirm();
						return; 
					}else{
						dsRoute.setFieldValue('amount',0);
					}
				}else{
					var newAmount  = (dsStowageFee.aggradedValues().amount.sum - dsRoute.aggradedValues().amount.sum + OldFirstAmount).toFixed(2);
					dsRoute.setFieldValue('amount',newAmount);
					dsRoute.confirm(); 
				}
			}
		} finally {
			dsRoute.recnoSilence(oldRecno);
		}
	});
	
	/**
	 * 事件组
	 */
	var events = {
		appendRecord : function() {
			dsStowageFee.appendRecord();
		},
		//保存并确认
		sumitAndContinue:function(){
			if(!dsStowageDetailQuery.confirm()){
				return false;
			}
			// 保存按钮的异步操作
			// 1. 定义异步变量
			var dtd = $.Deferred()
			// 2. 执行异步操作
			$.when(setStowageSubDetail(dtd))
			.done(function(){
				// 3. 验证数据正确性,如果验证不通过就跳出，不保存
				//为了测试事物回滚，屏蔽数据验证 
				if(!validationData()){
					return;
				}
				// 执行成功
				var doneEvent = dsStowage.submit();
				if(doneEvent){
					$('#table').showLoading(); 
					doneEvent.done(function(result){
						$('#table').hideLoading();
						if(!result){
							return;
						}
						if(result){
							Clui.alert('配载单号：'+result.extraInfo.stowageNo +' 事后配载保存成功',null,"success");
							stowageNoForPrint = result.extraInfo.stowageNo;
						}
						//continueAfterSave();
						events.queryBillDetails();
						setStowageDisabled(false);
					}).fail(function(){
						$('#table').hideLoading(); 
					});
				}
			})
			.fail(function(){ 
				//执行失败
				console.log('事后配载保存操作无法提交');
			});
		},
		
		selFile: function(){
			dialog.show();
			Clui.createQueUpload({browse_button:'uploader',url:'/cl-restapi/stowage/upload.do'});
		},
		
		queryBillDetails:function(){
			if (dsBillQuery.confirm()) {
				var doneEvent =dsStowageDetailQuery.query(dsBillQuery.getRecord());
				if(doneEvent){
					$('#querytable').showLoading();
					doneEvent.done(function(result){
						$('#querytable').hideLoading();
						if(result&&result.main){
							dsStowageDetailQuery.dataList(result.main);
							countWayBillData();
							console.log('查询成功');
						}
					}).fail(function(){
						$('#querytable').hideLoading(); 
					});
				}
			}
		},
		
		queryCriteriaCancel: function(){
			if(dsBillQuery){
				dsBillQuery.deleteRecord();
				//不给定默认值，和产品确认过寄件网点默认为当前网点
				//dsBillQuery.setFieldValue('senderBranch', branchCode);
			}
		},
		
		cancelStowage : function(){
			setStowageDisabled(true);
			continueAfterSave();
			dsStowageDetailQuery.selectAll(false); 
			events.queryBillDetails();//重新查询
		},
		
		print : function(){
			var stowageNo = stowageNoForPrint; 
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
						dtl[int].targetBranch = dsBranch.lookup("branchCode",dtl[int].targetBranch,"branchName");
						dtl[int].depatureBranch = dsBranch.lookup("branchCode",dtl[int].depatureBranch,"branchName");
						dtl[int].createBranch = dsBranch.lookup("branchCode",dtl[int].createBranch,"branchName");
						dtl[int].senderBranch = dsBranch.lookup("branchCode",dtl[int].senderBranch,"branchName");
						dtl[int].receiverBranch = dsBranch.lookup("branchCode",dtl[int].receiverBranch,"branchName");
						dtl[int].creator = dsUser.lookup("userId",dtl[int].creator,"userName");
						dtl[int].receiverDestination = dsDestination.lookup("destinationCode",dtl[int].receiverDestination,"destinationName");
						dtl[int].shippingMethodId = shippingMethod.lookup("shippingMethodId",dtl[int].shippingMethodId,"shippingMethodName");
						dtl[int].tranSportTypeId = tranSportType.lookup("transportTypeId",dtl[int].tranSportTypeId,"transportTypeName"); 
					}
					
//					for(var k = dtl.length - 1; k >= 0; k--){
//						var value = dtl[k];
//						for(var p in value){
//							if(value.hasOwnProperty(p)){
//								var low = p.toLowerCase();
//								if(!value[low]){
//									value[low] = value[p];
//									delete value[p];	
//								}
//							}
//						}
//					}
					BizCommonUtils.printReport({'view_stowagesubdetaillist': dtl},user.tenantId, '配载清单');
				}
			});
		},
		
		pdaDataImport : function(){
			var truckNo = dsStowage.getFieldValue('truckNo');
			var importType = 0;//事后配载
			if(truckNo == null){
				Clui.show('请输入车辆编号!',null,'warning');
				return;
			}
			
			if(dsStowageDetailQuery == null || dsStowageDetailQuery.dataList() == null || dsStowageDetailQuery.dataList().length == 0){
				Clui.show('运单信息为空，无法完成PDA数据匹配！',null,'warning');
				return;
			}
			
			var setting  = {'truckNo':truckNo,'importType':importType};
			Utils.ajax({
				url: '/cl-restapi/stowage/pdaimport.do',
				dataJson:setting,
				successHandler : function(data) {
					if(data){
						if(data.main != null){
							var wayBillGoodsData = data.main[0];
							var type  = wayBillGoodsData['^type^'];
							delete wayBillGoodsData['^type^'];
							
							var checkData = [];
							var uncheckData = [];
							
							//不扫描子单
							if(type == 0){
								dsStowageDetailQuery.iterate(function(){
								 	var waybillNo = this.getFieldValue('waybillNo');
								 	var isWayBillNoIn = false;
									$.each(wayBillGoodsData, function (key, value) {
										if(waybillNo == key){
											isWayBillNoIn = true;
										}
									});
									if(isWayBillNoIn) {
								 		this.selected(true);
								 		checkData.push(this.getRecord());
								 	} else {
								 		this.selected(false);
								 		uncheckData.push(this.getRecord());
								 	}
								})
							}
							//扫描子单
							if(type == 1){
								dsStowageDetailQuery.iterate(function(){
								 	var billDetailId = this.getFieldValue('billDetailId');
								 	var isWayBillNoIn = false;
								 	var quantity = 0;
									$.each(wayBillGoodsData, function (key, value) {
										if(billDetailId == key){
											isWayBillNoIn = true;
											quantity = value;
										}
									});
									if(isWayBillNoIn) {
								 		this.selected(true);
										//修改备注,拆分件数，拆分体积，拆分重量
										var volume = 0,
											weight = 0,
											unitOfVolume = dsStowageDetailQuery.getFieldValue('unitOfVolume') || 0,
											unitOfWeight = dsStowageDetailQuery.getFieldValue('unitOfWeight') || 0,
											goodsName = dsStowageDetailQuery.getFieldValue('goodsName');
										volume = Utils.accMul(quantity, unitOfVolume);
										weight = Utils.accMul(quantity, unitOfWeight);
										this.setFieldValue('remark','配载' + quantity + '件' + goodsName);
										this.setFieldValue('volume', volume);
										this.setFieldValue('weight', weight);
								 		this.setFieldValue("quantity",quantity);//设置拆分件数
								 		checkData.push(this.getRecord());
								 	} else {
								 		this.selected(false);
								 		uncheckData.push(this.getRecord());
								 	}
								})
							}
							var allData = checkData.concat(uncheckData);
							dsStowageDetailQuery.dataList(null);
							dsStowageDetailQuery.dataList(allData);
					 		// 计算合计
							countWayBillData();
							jslet('#stowageDetailQueryTable').renderAll();
		  				}else{
							Clui.show('没有找到对应的PDA数据导入！',null,'warning');
						}
					}else{
						Clui.show('没有找到对应的PDA数据导入！',null,'warning');
					}
				}
			});
		}
	};
	
	/**
	 * 动态给按钮加事件
	 */
	var actions =  [
        	{selector: '#btnCancelStowage', evt:'click', func:events.cancelStowage, actionCode: 'after_stowage_edit'},
        	{selector: '#selFile', evt:'click', func:events.selFile, actionCode: 'after_stowage_edit'},
        	{selector: '#btnSaveAndContinue', evt:'click', func:events.sumitAndContinue, actionCode: 'after_stowage_edit'},
        	
        	{selector: '#btnNew', evt:'click', func:events.appendRecord, actionCode: 'after_stowage_edit'},
        	
        	{selector: '#btnQuer', evt:'click', func:events.queryBillDetails, actionCode: 'after_stowage_query'},
        	{selector: '#btnClear', evt:'click', func:events.queryCriteriaCancel, actionCode: 'after_stowage_query'},
        	{selector: '#btnPrint', evt:'click', func:events.print, actionCode: 'after_stowage_query'},
        	{selector: '#btnImport', evt:'click', func:events.pdaDataImport, actionCode: 'after_stowage_query'},
        ];

	BizCommonUtils.createAction('stowage_menu', actions);
	            
  /**
	 * [F1:112],[F2:113],[F3:114],[F4:115],[F5:116],[F6:117]
	 * [F7:118],[F8:119],[F9:120],[F10:121],[F11:122],[F12:123]
	 */
	var keyMap = {
		'113': function(){
			events.sumitAndContinue(); 
		},
		
		'115': function(){
			events.print();
		}
	};
	Utils.fireKeyEvent(keyMap);
  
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
	
	//初始化
	function initialize() {
		// 这是字段多选
		var fldObj = dsStowage.getField('viaBranch');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		fldObj = dsBillQuery.getField('receiverBranch');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		fldObj = dsBillQuery.getField('receiverDestination');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		fldObj = dsBillQuery.getField('senderBranch');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		
		getStowageNo();//获取配载单号
		dsStowage.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
		dsStowage.submitUrl('/cl-restapi/stowage/save.do');
		dsStowage.autoShowError(true);
		
		dsStowageDetailQuery.queryUrl("/cl-restapi/stowage/billdetail/find.do");
		
		dsBillQuery.insertRecord();
		//查询运单数据
		synchronizer.done(function(){
			DataSet.dsStowage.setFieldValue('depatureBranch',branchCode);//设置发车网点的默认值	
			//设置默认值
			setDefaultValue();
			dsStowageDetailQuery.query();
			dsStowage.focusEditControl("viaBranch");
			DataSet.dsBillQuery.setFieldValue('senderBranch',branchCode);//运单定位，设置寄件网点的默认值
		});
	}
	//设置页面默认值
	function setDefaultValue(){
		//2. 发车时间、到车时间
		dateStart = new Date();
		dateEnd = new Date();
		dateEnd.setDate(dateEnd.getDate() + 1); 
		
		dsStowage.setFieldValue('etd', dateStart);
		dsStowage.setFieldValue('eta', dateEnd);
	}
	//获取配载单编号
	function getStowageNo(){
		dsStowage.setFieldValue("stowageNo","系统自动生成");
	}
	/*-----------2. 上传附件start-----------------------------------------------------------------------------------------------------------------------------------------*/
	var upload1 = Clui.createCusUpload({
		browse_button:'pickfiles1',filelist:'filelist1',container:'container1',
		resize: false,
		max_file_size: '1mb',
		fileUploaded:function(url, fileName){
			dsStowage.setFieldValue("vehicleLicenseAttach", url);
			dsStowage.setFieldValue("vehicleLicenseName", fileName);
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
			dsStowage.setFieldValue("drivingLicenseAttach", url);
			dsStowage.setFieldValue("drivingLicenseName", fileName);
		},
		deletes: function(url, fileName){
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

	
	
	// 数据验证（提交保存前对数据有效性做验证）
	function validationData(){
		var stowageData = dsStowage.dataList();
		
		// 1. 验证配载数据
		if(!stowageData){
			Clui.alert('配载数据不存在，不能保存！',null,"warning");
			return false;
		}
		// 拿到配载数据集条数
		var stowageSize = stowageData.length;
		
		if(stowageSize <= 0){
			Clui.alert('配载数据不存在，不能保存！',null,"warning");
			return false;
		}
		// 2. 验证发车时间和预到时间
		var etd = stowageData[stowageSize - 1].etd ? stowageData[stowageSize - 1].etd.getTime() : undefined;
		var eta = stowageData[stowageSize - 1].eta ? stowageData[stowageSize - 1].eta.getTime() : undefined;
		if(etd && eta && etd >= eta){
			Clui.alert('发车时间不能早于预到时间！',null,"warning");
			return false;
		}
		
		// 3. 发车、途经、目的网点不能重复
		var isRepeat = 0;
		var depatureBranch = stowageData[stowageSize - 1].depatureBranch;//发车网点
		var viaBranch = stowageData[stowageSize - 1].viaBranch;//途经网点
		var targetBranch = stowageData[stowageSize - 1].targetBranch;//目的网点
		if(depatureBranch && targetBranch && depatureBranch == targetBranch){
			Clui.alert('发车网点和目的网点不能相同！',null,"warning");
			return false;
		}
		if(depatureBranch && viaBranch){
			isRepeat = 0;
			$.each(viaBranch, function(key, value){
				if(depatureBranch == value){
					isRepeat = 1;
					return;
				}
			})
			if(isRepeat === 1){
				Clui.alert('途经网点不能包含发车网点！',null,"warning");
				return false;
			}
		}
		if(targetBranch && viaBranch){
			isRepeat = 0;
			$.each(viaBranch, function(key, value){
				if(targetBranch == value){
					isRepeat = 1;
					return;
				}
			})
			if(isRepeat === 1){
				Clui.alert('途经网点不能包含目的网点！',null,"warning");
				return false;
			}
		}
		
		//4. 费用不能为空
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
				Clui.alert('配载费用信息中费用类型不能为空！',null,"warning");
				return false;
			}else if(isEmpty === 2){
				Clui.alert('配载费用信息中费用类型不能重复！',null,"warning");
				return false;
			}
		}
		
		//5. 配送线路不能为空
		var totalRoute = 0;//配送费用合计
		var routeDetails = stowageData[stowageSize - 1].routeDetails;
		if(!routeDetails){
			Clui.alert('配送线路明细不能为空！',null,"warning");
			return false;
		}else{
			isEmpty = 0;
			totalRoute = 0;
			$.each(routeDetails, function(key, value){
//				if(!value.routeBranch || !value.amount || value.amount === 0){
				if(!value.routeBranch){
					isEmpty = 1;
					return;
				}
				totalRoute += value.amount ? value.amount : 0;
			})
			if(isEmpty === 1){
				Clui.alert('配送线路明细中网点不能为空，金额不能为0！',null,"warning");
				return false;
			}
		}

		//7. 费用总额和配送线路费用总和必须相等
		if(totalFee.toFixed(2) !== totalRoute.toFixed(2)){
			Clui.alert('配载费用总额和配送线路费用总额不相等！',null,"warning");
			return false;
		}
		
		//8. 拆件数量是否正确，不能超过库存数量isCorrectQuantity
		var isCorrectQuantity = 0;
		if(stowageSelectData){
			$.each(stowageSelectData, function(key, value){
				if(value.quantity > value.currStock ){
					isCorrectQuantity = 1;
					return;
				}
			})
			if(isCorrectQuantity === 1){
				Clui.alert('拆分件数不能大于库存件数！',null,"warning");
				return false;
			}
		}else{
			Clui.alert('请选择货物！',null,"warning");
			return false;
		}
		
		//9. 配载明细不能为空
		var stowageDetails = stowageData[stowageSize - 1].stowageDetails;
		if(!stowageDetails || stowageDetails.length == 0){
			Clui.alert('请勾选要配载的运单！',null,"warning");
			return false;
		}
		
		//10. 配载货物明细不能为空
		var stowageSubDetails = stowageData[stowageSize - 1].stowageSubDetails;
		if(!stowageSubDetails || stowageSubDetails.length == 0){
			Clui.alert('配载货物明细不能为空！',null,"warning");
			return false;
		}
		//11. 判断用户的配载权限
		if(DataSet.stowageRights === 1 && stowageData[stowageSize - 1].jobType === 1){
			Clui.alert('当前网点无干线配载权限',null,"warning");
			return false;
		}
		return true;
	}
	
	// 选中的货物明细
	var stowageSelectData = [];
	// 给配载明细数据集、配载货物明细数据集赋值
	function setStowageSubDetail(dtd){
		//1. 拿到选中的货物
		stowageSelectData = dsStowageDetailQuery.selectedRecords();
		//2. 把选中的货物明细数据赋值给货物明细数据集
		if(stowageSelectData && stowageSelectData.length > 0){
			var stowageDetails = [];
			var stowageSubDetails = [];
			$.each(stowageSelectData,function(key,value){
				var detail = { tenantid : value.tenantId, stowageno : stowageNo, waybillno : value.waybillNo, billdetailid : value.billDetailId, quantity : value.quantity,
						volume : value.volume, weight:value.weight, stockBranchCode : value.stockBranchCode };
				stowageSubDetails.push(detail);
			})
			//2. 给配载货物明细赋值
			dsStowageSubDetail.dataList(stowageSubDetails);//货物明细
			//3. 调用配载明细赋值方法（配载明细和配载货物明细有区别，特别注意）
			if(stowageSubDetails && stowageSubDetails.length > 0){
				setStowageDetail(stowageSubDetails)
			}
		}
		dtd.resolve(); // 改变deferred对象的执行状态
		return dtd;// 返回异步变量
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
			$.each(wayBillNos,function(billNoKey,billNovalue){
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
						subquantity += dvalue.quantity;
						subvolume += dvalue.volume;
						subweight += dvalue.weight;
					}
				})
				var detail = { tenantid : tenantid, stowageno : stowageno, waybillno : waybillno, subquantity : subquantity,
					subvolume : subvolume, subweight : subweight };
				stowageDetails.push(detail);
			})
		}
		//4. 给运单明细数据集赋值，运单明细是每个运单对应的拆件数量（没有精确到货物）
		dsStowageDetail.dataList(stowageDetails);//货物明细
	}
	
	//保存成功后继续
	function continueAfterSave(){
		dsStowage.deleteRecord();
		dsStowage.setFieldValue('depatureBranch', branchCode);//设置发车网点的默认值
		dsStowage.setFieldValue('drivingLicenseAttach', null);
		dsStowage.setFieldValue('vehicleLicenseAttach', null);
		
		//作业类型默认值
		dsStowage.setFieldValue('jobType', 1);
		dsStowageFee.dataList(null);
		getStowageNo();
		
		//清除上传图片的连接内容
		$('.delupload').trigger('del.upload');
		urls = [];
		//设置默认值
		setDefaultValue();
	}
	
	// 目的地的值改变时改变网点编号的值-调用函数
	dsBillQuery.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName == 'receiverDestination'){
			var destinationCode = dsBillQuery.getFieldValue("receiverDestination");
			var data = {destinationCode:destinationCode};
			Utils.ajax({
				url : "/cl-restapi/destination/findBranchCode.do",
				data:data,
				dataType:'json',
				async : false,
				successHandler : function(data) {
					if (data) {
						dsBillQuery.setFieldValue('receiverBranch',data.result);
					} else {
					}
				},
			});
		}
	});

	//在运定单位里输入的运单编号，则该运单编号所对应的记录被选中
	$('#wayBillUnit').on('keydown', function(event){
		if(event.keyCode == 13){  
			var cacheData =[];
			var wayBillUnit = dsBillQuery.getFieldValue("wayBillUnit");
			var data = dsStowageDetailQuery.dataList();
			$.each(data, function(key, value){
				if(value.waybillNo == $('#wayBillUnit').val()){
					cacheData.push(value);
				}
			});
			$.each(cacheData, function(key, value){
				if(dsStowageDetailQuery.findByField('billDetailId', value.billDetailId)){
						dsStowageDetailQuery.select(true);
				}
			});
			$('#wayBillUnit').select();
			event.preventDefault();
       		event.stopImmediatePropagation();
		  }   
	}); 
	
	//反选
	$('#btnReverseSelect').click(function(){
		dsStowageDetailQuery.iterate(function(){
			if(dsStowageDetailQuery.selected()){
				dsStowageDetailQuery.selected(false);
			}else{
				dsStowageDetailQuery.selected(true);
			}
		});
		jslet('#stowageDetailQueryTable').renderAll();
	})
	
	/*----------10.配载合计 start------------------------------------------------------------------------------------------------------------------------------------------------------------------------==*/
	//验证拆分数量
	dsStowageDetailQuery.getField('quantity').customValidator(function(fldObj, fldValue){
		   var currStock = dsStowageDetailQuery.getFieldValue('currStock');
		   var quantity = fldValue;
		   if(currStock < quantity){
			   dsStowageDetailQuery.focusEditControl('quantity');
			   return '拆分件数不能大于件数！';
		   }
		   return null;
	});
	
	//修改货物明细数量、体积、重量的时候统计配载合计
	dsStowageDetailQuery.onFieldChange(function(fieldName,fieldValue){
		//验证拆分数量
		if(fieldName == 'quantity' || fieldName == 'volume' || fieldName == 'weight'){
			//1. 计算合计
			countWayBillData();
			//2. 修改备注
			var quantity = dsStowageDetailQuery.getFieldValue('quantity') || 0,
				volume = 0,
				weight = 0,
				unitOfVolume = dsStowageDetailQuery.getFieldValue('unitOfVolume') || 0,
				unitOfWeight = dsStowageDetailQuery.getFieldValue('unitOfWeight') || 0,
				goodsName = dsStowageDetailQuery.getFieldValue('goodsName');
			volume = Utils.accMul(quantity, unitOfVolume);
			weight = Utils.accMul(quantity, unitOfWeight);
			if(fieldName=='quantity'){
				dsStowageDetailQuery.setFieldValue('remark','配载' + quantity + '件' + goodsName);
				dsStowageDetailQuery.setFieldValue('volume', volume);
				dsStowageDetailQuery.setFieldValue('weight', weight);
			}
		}
	});
	
	// 监听
	dsStowageDetailQuery.datasetListener(doDatasetEvent);

	// 选择后调用的函数
	function doDatasetEvent(evtType) {
		if (evtType == jslet.data.DatasetEvent.AFTERSELECT) {// 当用户选择一条记录时
			countWayBillData();
		}
	}
	
	//配载合计
	function countWayBillData(){
	    var data = dsStowageDetailQuery.selectedRecords();
	    var billnoCount = 0,
	    	quantitySum = 0,
	    	volumeSum = 0,
	    	weightSum = 0;
	    var wayBillNo = {};
	    if(data && data.length > 0){
	    	$.each(data, function(key,value){
	    		quantitySum =quantitySum + value.quantity;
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
	/*----------配载合计 end------------------------------------------------------------------------------------------------------------------------------------------------------------------------==*/
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
