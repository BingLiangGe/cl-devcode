/**
 * Title: tenant Author: Lance.Lin Date: 2015-01-20
 */
define(function(require) {
	require('./affirmstowage.css');
	
	var jslet = require('jslet-ui'),// 引入jslet包
		Clui = require('clui'),// 引入文件上传包
		DataSet = require('./affirmstowage-ds'),// 引入事后配载dataset
	 	Utils = require('common').utils;//引入公共资源包
	
	var user = Utils.getUser();
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	
	// 创建配载数据集
	var dsStowage = DataSet.dsStowage;
	
	// 创建供应商数据集
	var dsVehiclesSupplier = DataSet.dsVehiclesSupplier;
	// 创建车辆数据集
	var dsVehicles = DataSet.dsVehicles;
	// 创建工作类型数据集
	var dsJobType = DataSet.dsJobType;
	// 可配载运单查询数据集
	var dsBillQuery = DataSet.dsBillQuery;
	// 创建费用数据集（保存）
	var dsStowageFee = DataSet.dsStowageFee;
	// 配载线路费用
	var dsRoute = DataSet.dsRoute;
	// 费用类型
	var dsFeeType = DataSet.dsFeeType;
	// 可配载单数据集(查询)
	var dsStowageDetailQuery = DataSet.dsStowageDetailQuery;
	// 配载明细数据集（保存）
	var dsStowageDetail = DataSet.dsStowageDetail;
	// 配载货物明细数据集（保存）
	var dsStowageSubDetail = DataSet.dsStowageSubDetail;
	// 预配载数据
	var dsPreStowage = DataSet.dsPreStowage;
	// 预配载货物数据查询
	var dsPreSubDetailQuery = DataSet.dsPreSubDetailQuery;
	// 预配载临时缓存数据集
	var dsPreSubDetailCache = DataSet.dsPreSubDetailCache;
	// 预配载货物明细
	var dsStowageDetailQuery = DataSet.dsStowageDetailQuery;
	
	// 用户信息
	var userCode = user.userCode,
		tenantCode = user.tenantCode,
		branchCode = user.branchCode;

	// 配载单编号
	var stowageNo = '';
	// 预配载单号
	var preStowageNoWin = '';
	// 运单编号数组
	var wayBillNos = [];
	//配载单编号打印
	var stowageNoForPrint = null;

	//表格金额计算
	dsStowageFee.onFieldChange(function(){
		dsStowageFee.confirm();

		DataSet.dsRoute.iterate(function(){
			this.setFieldValue('amount',0);
		});
		//为发车网点设置默认金额
		dsRoute.first();
		dsRoute.setFieldValue("amount",dsStowageFee.aggradedValues().amount.sum);
	});

	dsRoute.onFieldChange(function(){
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
	});
	
	/*----------1.添加配载线路 (改变配载数据的时候触发)start----------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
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
				Clui.alert('发车网点、途经网点、目的网点有重复数据。',null,"warning");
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
	
	/*------------添加配载线路end----------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	
	
	//初始化方法
	initialize();
	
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
	/**
	 * 事件组
	 */
	var events = {
		appendRecord : function() {
			dsStowageFee.appendRecord();
		},
		
		//保存并确认
		sumitAndContinue:function(){
			//先配置需要保存的数据
			setStowageData();
		},
		
		selFile: function(){
			dialog.show();
			Clui.createQueUpload({browse_button:'uploader',url:'/cl-restapi/stowage/upload.do'});
		},
		
		queryBillDetails:function(){
			if (dsBillQuery.confirm()) {
				queryWayBills()
			}
		},
		
		queryCriteriaCancel: function(){
			if(dsBillQuery){
				dsBillQuery.deleteRecord();
			}
		},
		
		addPreSub: function(){
			if(!dsPreSubDetailQuery.confirm()){
				return;
			}
			showBillDetailsPage();
		},
		
		deletePreSub: function(){
			if(!dsPreSubDetailQuery.confirm()){
				return;
			}
			dsPreSubDetailQuery.deleteSelected();
			countWayBillData();
		},
		
		savePreSub: function(){
			if(!dsPreSubDetailQuery.confirm()){
				return;
			}
			savePreSubDetail();
			//dialogPreStowage.close();
		},
		
		cancelPreSub: function(){
			dialogPreStowage.close();
		},
		
		saveBillSub: function(){
			if(!dsStowageDetailQuery.confirm()){
				return;
			}
			
			addBilltoPrestowageSubDetails('0','0');
			countWayBillData();
			dsStowageDetailQuery.dataList(null);//取消之前选中的记录
		},
		
		cancelBillSub: function(){
			// 打开对话框
			dialogWaybillDetailWin.close();
			dialogPreStowage.show();
			dsStowageDetailQuery.dataList(null);//取消之前选中的记录
		},
		
		cancelStowage : function(){
			setStowageDisabled(true);
			continueAfterSave();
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
		}
	};
	
	/**
	 * 动态给按钮加事件
	 */
	var actions =  [
        	{selector: '#btnNew', evt:'click', func:events.appendRecord, actionCode: 'stowage_confirm_edit'},
        	{selector: '#selFile', evt:'click', func:events.selFile, actionCode: 'stowage_confirm_edit'},
        	{selector: '#btnSaveAndContinue', evt:'click', func:events.sumitAndContinue, actionCode: 'stowage_confirm_edit'},
        	
        	{selector: '#btnQuer', evt:'click', func:events.queryBillDetails, actionCode: 'stowage_confirm_query'},
        	{selector: '#btnClear', evt:'click', func:events.queryCriteriaCancel, actionCode: 'stowage_confirm_query'},
        	
        	{selector: '#btnPreSubAdd', evt:'click', func:events.addPreSub, actionCode: 'stowage_confirm_edit'},
        	{selector: '#btnPreSubDelete', evt:'click', func:events.deletePreSub, actionCode: 'stowage_confirm_edit'},
        	{selector: '#btnPreSubSave', evt:'click', func:events.savePreSub, actionCode: 'stowage_confirm_edit'},
        	{selector: '#btnPreSubCancel', evt:'click', func:events.cancelPreSub, actionCode: 'stowage_confirm_query'},
        	
        	{selector: '#btnBillSubSave', evt:'click', func:events.saveBillSub, actionCode: 'stowage_confirm_edit'},
        	{selector: '#btnBillSubCancel', evt:'click', func:events.cancelBillSub, actionCode: 'stowage_confirm_query'},
        	{selector: '#btnCancelStowage', evt:'click', func:events.cancelStowage, actionCode: 'stowage_confirm_edit'},
        	{selector: '#btnPrint', evt:'click', func:events.print, actionCode: 'stowage_confirm_query'},
        ];

	BizCommonUtils.createAction('affirmstowage_menu', actions);
  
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
		// 设置字段多选
		var fldObj = dsStowage.getField('viaBranch');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		
		fldObj = dsBillQuery.getField('receiverBranch');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		fldObj = dsBillQuery.getField('receiverDestination');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		fldObj = dsBillQuery.getField('senderBranch');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		
		getStowageNo();//获取配载单号
		
		//构建表格
		//1. 配载数据集
		dsStowage.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
		dsStowage.submitUrl('/cl-restapi/stowage/save.do');
		dsStowage.autoShowError(true);
		//2. 预配载数据集
		dsPreStowage.queryUrl("/cl-restapi/stowage/prestowage/find.do");
		
		synchronizer.done(function(){
			DataSet.dsStowage.setFieldValue('depatureBranch',branchCode);//设置发车网点的默认值
			dsPreStowage.query();
			
			dsStowage.focusEditControl("viaBranch");
		});
		
		//3. 预配载明细数据集（可预配载的数据）（第一个弹窗）
		dsPreSubDetailQuery.queryUrl("/cl-restapi/stowage/presubdetail/find.do");
		//4. 配载明细数据集(第二个窗口)
		dsStowageDetailQuery.queryUrl("/cl-restapi/stowage/prestowage/billdetail/find.do");
		
		//5. 设置默认值
		setDefaultValue();

	};
	DataSet.deleteStowageInfo = function(){
		var currStock = DataSet.dsPreStowage.getFieldValue('currStock');
		var billCount = DataSet.dsPreStowage.getFieldValue('billCount');
		var stockFlag = DataSet.dsPreStowage.getFieldValue('stockFlag');
		var preStowageNo = DataSet.dsPreStowage.getFieldValue('preStowageNo');
		if(!billCount || !stockFlag){
			Clui.confirm("确认要删除预配载单: "+preStowageNo +" 吗？",function(){
				Utils.ajax({
					url : '/cl-restapi/stowage/delete-stowage.do',
					data : {"preStowageNo":preStowageNo},
					success : function(data){
						if(data && data.result == "success"){
							dsPreStowage.query();
							Clui.show("预配载单 "+ preStowageNo +" 删除成功！","success");
						}else{
							Clui.show("预配载单"+ preStowageNo +" 删除失败！","error");
						}
					}
				});
			});
		}else{
			Clui.show("只有库存为0或者运单数为0的预配载单才能进行删除！");
		}
	}
	//设置页面默认值
	function setDefaultValue(){
		//1. 作业类型
		dsStowage.setFieldValue('jobType',1);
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
	};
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

	//验证配载填写的途经网点或者目的网点是否和配载的运单上的目的网点相同
	function validateViaOrDestinationBranch(selectData){
		return $.Deferred(function(dfd){
			var viaOrDestinationBranch = selectData.viaOrDestinationBranch;
			//配载数据
			var viaBranch = dsStowage.getFieldValue("viaBranch");
			var targetBranch = dsStowage.getFieldValue("targetBranch");
			
			var map = {};
			if(viaOrDestinationBranch){
				var branchCodes = viaOrDestinationBranch.split(",");
				
				for(var i=0,len=branchCodes.length; i<len; i++){
					map[branchCodes[i]] = branchCodes[i];
				}
			}
			var tempBranchArr;
			if(targetBranch){
				if(!viaBranch){
					tempBranchArr = new Array();
				}else{
					tempBranchArr = viaBranch.slice(0);
				}
				tempBranchArr.push(targetBranch);
			}
			var flag = 1;
			if(tempBranchArr){
				for(var i=0,len=tempBranchArr.length; i<len; i++){
					if(!map[tempBranchArr[i]]){
						flag = 0;
					}
				}
				if(flag == 0){
					Clui.confirm("途经/目的网点与运输作业单中的网点信息不一致？",
					function(){
						dfd.resolve();
					},function(){
						dfd.reject();
					},"warning");
				}else{
					dfd.resolve();
				}
			}else{
				dfd.resolve();
			}
		});
	}
	
	/*---1. 预配载确认、保存逻辑end----------------------------------------------------------------------------------------------------------------*/
	
	// 数据验证（提交保存前对数据有效性做验证）
	function validationData(){
		//是否继续标记，如果为false就表示要跳出方法
		var isContinue = true;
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
		var etd = stowageData[stowageSize - 1].etd ? stowageData[stowageSize - 1].etd.getTime() : undefined;
		var eta = stowageData[stowageSize - 1].eta ? stowageData[stowageSize - 1].eta.getTime() : undefined;
		if(etd && eta && etd >= eta){
			Clui.alert('发车时间不能早于预到时间。',null,"warning");
			return false;
		}
		
		// 3. 发车、途经、目的网点不能重复
		var isRepeat = 0;
		var depatureBranch = stowageData[stowageSize - 1].depatureBranch;//发车网点
		var viaBranch = stowageData[stowageSize - 1].viaBranch;//途经网点
		var targetBranch = stowageData[stowageSize - 1].targetBranch;//目的网点
		if(depatureBranch && targetBranch && depatureBranch == targetBranch){
			Clui.alert('发车网点和目的网点不能相同。',null,"warning");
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
				Clui.alert('途经网点不能包含发车网点。',null,"warning");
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
				Clui.alert('途经网点不能包含目的网点。',null,"warning");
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
				if(!value.feeId ){
					isEmpty = 1;
				}
				//如果费用类型有重复，就跳出循环提示用户
				if(!keyObject[value.feeId]){
					keyObject[value.feeId] = value.feeId;
				}else{
					isEmpty = 2;
				}
				totalFee += value.amount;
			})
			if(isEmpty === 1){
				Clui.alert('费用明细中费用类型不能为空。',null,"warning");
				return false;
			}else if(isEmpty === 2){
				Clui.alert('费用明细中费用类型不能重复。',null,"warning");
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
				if(!value.routeBranch){
					isEmpty = 1;
					return;
				}
				if(value.amount){
					totalRoute += value.amount;
				}
			})
			if(isEmpty === 1){
				Clui.alert('配送线路明细中网点不能为空。',null,"warning");
				return false;
			}
		}
		
		//7. 费用总额和配送线路费用总和必须相等
		if(totalFee.toFixed(2) !== totalRoute.toFixed(2)){
			Clui.alert('配载费用总额和配送线路费用总额不相等。',null,"warning");
			return false;
		}
		
		//8. 拆件数量是否正确，不能超过库存数量isCorrectQuantity
		var isCorrectQuantity = 0;
		$.each(stowageSelectData, function(key, value){
			if(value.quantity > value.permissionQuantity ){
				isCorrectQuantity = 1;
				return;
			}
		})
		if(isCorrectQuantity === 1){
			Clui.alert('拆件数不能大于库存数量。',null,"warning");
			return false;
		}
		
		//9. 配载明细不能为空
		var stowageDetails = stowageData[stowageSize - 1].stowageDetails;
		if(!stowageDetails || stowageDetails.length == 0){
			Clui.alert('配载明细不能为空。',null,"warning");
			return false;
		}else{
			$.each(stowageDetails, function(key, value){
				if(!value.waybillno || value.waybillno === ''){
					isContinue = false;
				}
			})
		}
		if(!isContinue){
			Clui.alert('配载明细运单编号为空，请核实数据',null,"warning");
			return false;
		}
		
		//10. 配载货物明细不能为空
		var flag=0;
		var stowageSubDetails = stowageData[stowageSize - 1].stowageSubDetails;
		if(!stowageSubDetails || stowageSubDetails.length == 0){
			Clui.alert('配载货物明细不能为空。',null,"warning");
			return false;
		}else{
			$.each(stowageSubDetails, function(key, value){
				if(!value.waybillno || value.waybillno === ''){
					flag = 1;
					return;
				}
				if(!value.billdetailid || value.billdetailid === ''){
					flag = value.waybillno;
					return;
				}
			})
		}
		if(flag == 1){
			Clui.alert('配载明细运单编号为空，请核实数据',null,"warning");
			return false;
		}else if(flag != 0){
			Clui.alert('配载明细运单'+ flag +'库存不足，请核实数据',null,"warning");
			return false;
		}
		return true;
	}
	//提交预配载数据
	function sumbitData(){
		// 3. 验证数据正确性,如果验证不通过就跳出，不保存
		if(!validationData()){
			return;
		} 
		// 执行成功
		var doneEvent=dsStowage.submit();
		if(doneEvent){
			   $('#table').showLoading();
			doneEvent.done(function(result){
				$('#table').hideLoading();
				 if(!result) { 
				        return;
				    }
				if(result){
					Clui.alert('配载单号：'+result.extraInfo.stowageNo +' 预配载确认保存成功',null,"success");
					stowageNoForPrint = result.extraInfo.stowageNo;
				}
				//continueAfterSave();
				dsPreStowage.query();
				dsPreStowage.first();
				dsPreSubDetailCache.dataList(null);//清空缓存

				setStowageDisabled(false);
			}).fail(function(){ 
				$('#table').hideLoading();
			});;
		}
	}
	function setStowageData(){
		//1. 获取选中的预配载单（单选）
		var preStowageData = dsPreStowage.getRecord();
		if(!preStowageData || preStowageData.length ==0){
			Clui.alert('请选择预配载单！',null,"warning");
			return false;
		}
		
		//------------验证 当“途经/目的网点”与运输作业单中的网点信息（途经网点、车目的网点）不一致，提示““途经/目的网点”与运输作业单中的网点信息不一致，是否要进行预配载确认？“------------------------
		validateViaOrDestinationBranch(preStowageData).done(function(){
			//2. 获取到预配载编号
			var preStowageNo = preStowageData.preStowageNo;
			dsStowage.setFieldValue('preStowageNo', preStowageNo);
			
			//3. 获取预配载货物明细数据（从缓存中获取）
			var stowageSelectData = getPreStowageDetailByChcheData(preStowageNo);
			//4. 如果缓存中有值，就直接拿缓存数据来赋值
			if(stowageSelectData && stowageSelectData.length > 0){
				setStowageSubDetail(stowageSelectData);
				sumbitData();
			}else{
				//5. 如果缓存无数据，就查询配载货物明细
				dsPreSubDetailQuery.query({'preStowageNo':preStowageNo}).done(function(result){
					var data = result.extraEntities.preSubDetails;
					if($.inArray(null,data) === 0){
						Clui.alert('预配载单没有货物数据，请核查预配载单是否正确。',null,"warning");
						return;
					}
					//6. 如果缓存为空，就直接给预配载明细集合赋值
					dsPreSubDetailQuery.dataList(data);
					//7. 给配载数据集赋值
					setStowageSubDetail(data);
					sumbitData();
				});
			}
		});
	}
	
	// 选中的货物明细
	var stowageSelectData = [];
	// 给配载明细数据集、配载货物明细数据集赋值
	function setStowageSubDetail(stowageSelectData){
		//1. 拿到选中的配载明细数据
		//stowageSelectData = dsStowageDetailQuery.selectedRecords();
		//2. 给配载明细赋值
		if(stowageSelectData && stowageSelectData.length > 0){
			var stowageDetails = [];
			var stowageSubDetails = [];
			$.each(stowageSelectData,function(key,value){
				var detail = { tenantid : value.tenantId, stowageno : stowageNo, waybillno : value.waybillNo, billdetailid : value.billDetailId, quantity : value.quantity,
						volume : value.volume, weight:value.weight , stockBranchCode : value.stockBranchCode };
				stowageSubDetails.push(detail);
			});
			dsStowageSubDetail.dataList(stowageSubDetails);//货物明细
			//配载明细
			if(stowageSubDetails && stowageSubDetails.length > 0){
				setStowageDetail(stowageSubDetails)
			}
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
		dsPreStowage.query();
		dsStowage.deleteRecord();
		dsStowage.setFieldValue('depatureBranch',branchCode);//设置发车网点的默认值
		//dsStowage.setFieldValue('jobType',1);
		dsStowageFee.dataList(null);
		getStowageNo();
		//dsPreStowage.query();
		//清除上传图片的连接内容
		$('.delupload').trigger('del.upload');
		urls = [];
		//设置默认值
		setDefaultValue();
	}
	/*---预配载确认、保存逻辑end----------------------------------------------------------------------------------------------------------------*/

	/*---5.打开预配载货物明细窗口  业务逻辑start----------------------------------------------------------------------------------------------------------------*/
	//DataSet.checkedRow(preStowageNo);
	
	DataSet.checkedRow = function(){
		var data = dsPreStowage.dataList();
		var obj = $('#preDataDiv :checkbox');
	}
	
	
	// 打开预配载货物明细窗口
	var dialogPreStowage = Clui.createDialog({
		title: '预配载单明细',
		contentId: 'dialogPreSubContent',
		width: 800,
        height: 430,
        buttons:[]
	});
	
	DataSet.showPage = function(preStowageNo){
		preStowageNoWin = preStowageNo;
		// 打开对话框
		dialogPreStowage.show();
		
		// 加载数据
		doQueryPreSubDetailData(preStowageNo);
	};
	
	// 查询预配载货物明细数据
	function doQueryPreSubDetailData(preStowageNo){
		// 预配载数据临时变量
		var resultData = [];
		
		//1. 查询缓存中的预配载数据（指定预配载编号）
		var preDetailDataCache = getPreStowageDetailByChcheData(preStowageNo);
		
		//2. 如果缓存中有该预配载的数据就读取缓存
		if(preDetailDataCache && preDetailDataCache.length >0){
			//3. 把缓存赋值给预配载货物明细数据集
			dsPreSubDetailQuery.dataList(preDetailDataCache);
			countWayBillData();
		}else{
			//4. 如果缓存无数据，就查询配载货物明细
			dsPreSubDetailQuery.query({'preStowageNo':preStowageNo}).done(function(result){
				var data = result.extraEntities.preSubDetails;
				//7. 如果缓存为空，就直接给预配载明细集合赋值
				dsPreSubDetailQuery.dataList(data);
				countWayBillData();
			})
		}
	}
	
	//获取指定预配载编号的缓存数据
	function getPreStowageDetailByChcheData(preStowageNo){
		// 预配载缓存数据
		var preCache = dsPreSubDetailCache.dataList();
		// 指定预配载编号的预配载数据
		var resultData = [];
		
		if(preCache && preCache.length > 0){
			$.each(preCache, function(key, value){
				if(value.preStowageNo == preStowageNo){
					resultData.push(value);
				}
			})
		}
		return resultData;
	}
	
	//计算预配载拆件数据
	var splitPreSubDetails = []; //预配载拆分数据
	// 保存预配载明细数据
	function savePreSubDetail(){
		var tempPreStowageNo = dsPreStowage.getFieldValue("preStowageNo");
		
		//1. 获得表格中的的预配载货物明细数据
		var preSubDetails = dsPreSubDetailQuery.dataList();
		
		if(preSubDetails && preSubDetails.length > 0){
			
			//3. 把预配载货物明细数据赋值给数组变量items
			var isQuantityGTRStockQuantity = 0;
			var items = [];
			$.each(preSubDetails, function(key,value){
				var item = {preStowageNo: value.preStowageNo, stockBranchCode: value.stockBranchCode, waybillNo: value.waybillNo,
						billDetailId: value.billDetailId, goodsId: value.goodsId, quantity: value.quantity, volume: value.volume,
						weight: value.weight,currStock: value.permissionQuantity,receiverBranch: value.receiverBranch}
				items.push(item);
				//2. 如果拆件数大于库存数就提示用户，并退出这个方法
				if(!value.quantity || value.quantity === 0 || value.quantity > value.permissionQuantity ){
					isQuantityGTRStockQuantity = 1;
				}
			})
			if(isQuantityGTRStockQuantity === 1){
				Clui.show('拆件数不能为空或0，并且拆件数不能大于库存数。');
				return;
			}
			if(items && items.length > 0){
				//4. 修改预配载数据中的拆件数
				upPreStowageQuantity(items);
			}
			//5. 添加预配载明细数据缓存
			addPreStowageSubDetailCacheData();
			
			dialogPreStowage.close();
			dsPreStowage.find('[preStowageNo] == "'+tempPreStowageNo+'"');
		}else{
			Clui.show('没有添加货物明细，不能保存。');
		}
	}
	
	// 缓存预配载明细信息数据
	function addPreStowageSubDetailCacheData(){
		//预配载明细数据
		var preStowageDetailData = dsPreSubDetailQuery.dataList();
		//预配载缓存数据
		var preCacehData = dsPreSubDetailCache.dataList();
		//缓存变量
		var resultData = [];
		
		//1. 如果预配载缓存没有数据就直接赋值
		if(preCacehData == undefined || preCacehData.length == 0){
			dsPreSubDetailCache.dataList(preStowageDetailData);
		}else{
			//2. 删除指定预配载编号的缓存数据
			deletePreStowageDetailCacheByPNo(preStowageNoWin);
			
			//6. 增量赋值
			if(preStowageDetailData && preStowageDetailData.length > 0){
				dsPreSubDetailCache.batchAppendRecords(preStowageDetailData);
			}
		}
	}
	
	//2. 删除指定预配载编号的缓存数据
	function deletePreStowageDetailCacheByPNo(preStowageNo){
		//预配载缓存数据
		var precacehData = dsPreSubDetailCache.dataList();
		var resultData = [];
		
		if(precacehData && precacehData.length > 0){
			$.each(precacehData, function(key, value){
				if(value.preStowageNo != preStowageNo){
					resultData.push(value);
				}
			})
			//排除本预配载缓存
			if(resultData && resultData.length > 0){
				dsPreSubDetailCache.dataList(resultData);
			}else{
				dsPreSubDetailCache.dataList(null);
			}
		}
	}
	
	//修改预配载数据中的拆件数
	function upPreStowageQuantity(preSubDetails){
		var preStowages = dsPreStowage.dataList();
		$.each(preStowages, function(pkey, pvalue){
			//1. 表示选中的该预配载单是否在选中的预配载货物明细中存在
			var isexist = '0';
			var billCount = 0,
				quantitySum = 0,
				volumeSum = 0,
		    	weightSum = 0,
		    	currStock = 0;
			var billNoObject = {};
			var viaOrDestinationBranch = {};
			var stockFlag=1;
			$.each(preSubDetails, function(skey, svalue){
				if(pvalue.preStowageNo == svalue.preStowageNo){
					isexist = '1';
					quantitySum = Utils.accAdd(quantitySum, svalue.quantity);
					volumeSum = Utils.accAdd(volumeSum, svalue.volume);
					weightSum = Utils.accAdd(weightSum, svalue.weight);
					currStock = currStock + svalue.currStock;
					if(!svalue.currStock){
						stockFlag = 0;
					}
					if(!billNoObject[svalue.waybillNo]){
						billNoObject[svalue.waybillNo] = svalue.waybillNo;
						billCount++;
					}
					if(!viaOrDestinationBranch[svalue.receiverBranch]){
						viaOrDestinationBranch[svalue.receiverBranch] = svalue.receiverBranch;
					}
				}
			});
			if(isexist == '1'){
				pvalue.totalQuantity = quantitySum;
				pvalue.totalVolume = volumeSum;
				pvalue.totalWeight = weightSum;
				pvalue.currStock = currStock;
				pvalue.billCount = billCount;
				pvalue.stockFlag = stockFlag;
				var branchCodes="";
				for(var temp in viaOrDestinationBranch){
					branchCodes += temp + ",";
				}
				branchCodes = branchCodes.substring(0,branchCodes.length-1);
				pvalue.viaOrDestinationBranch = branchCodes;
				pvalue['_cache_'] = {};
			}
		})
		dsPreStowage.dataList(preStowages);
	}
	/*---打开预配载货物明细窗口  业务逻辑end----------------------------------------------------------------------------------------------------------------*/
	
	
	/*---6.新增运单货物明细窗口  业务逻辑start----------------------------------------------------------------------------------------------------------------*/
	// 打开预配载货物明细窗口
	var dialogWaybillDetailWin = Clui.createDialog({
		title: '运单货物数据',
		contentId: 'dialogWaybillDetail',
		width: 800,
        height: 430,
        buttons:[],
        cancel: function(){//取消事件
        	dialogPreStowage.show();
        },
	});
	
	function showBillDetailsPage(){
		// 打开对话框
		dialogWaybillDetailWin.show();
		dialogPreStowage.close();
		
		queryWayBills();
	};
	
	// 查询运单货物明细数据
	function queryWayBills(){
		//1. 获取查询条件
		var queryRecord = dsBillQuery.getRecord() ? dsBillQuery.getRecord() : {};
		
		//2. 获取运单编号列表
		var data = dsPreSubDetailQuery.dataList();//预配载数据集
		var stockIds = getStockIds(data);
		//var preStowageNo = data ? data[0].preStowageNo : '';
		var preStowageNo = preStowageNoWin;
		
		//3. 增加查询条件
		queryRecord.stockIds = stockIds;
		queryRecord.preStowageNo = preStowageNo;
		
		//5. 执行查询
		var doneEvent = dsStowageDetailQuery.query(queryRecord);
		if(doneEvent){
			$('#querytable').showLoading();
			doneEvent.done(function(result){
				$('#querytable').hideLoading();
				if(result && result.main){
					dsStowageDetailQuery.dataList(result.main);
					dsStowageDetailQuery.indexFields('waybillNo');
					//console.log('查询成功');
				} 
			}).fail(function(){ 
				$('#querytable').hideLoading();
			});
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
	
	
	// TODO.暂时不用获取到运单编号列表
	function getWayBillNos(preStowageSubDetails){
		wayBillNos = [];
		var obj = {};
		if(preStowageSubDetails && preStowageSubDetails.length > 0){
			$.each(preStowageSubDetails, function(key, value){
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
	}
	
	// 预配载货物明细数据
	var cachePrestowageSubDetails = [];
	
	//把选择的运单数据转换为预配载数据
	function addBilltoPrestowageSubDetails(){
		var stowageSubDetailSelect = dsStowageDetailQuery.selectedRecords();
		//var stowageSubDetailSelect = dsStowageDetailQuery.dataList();
		var preSubDetails = dsPreSubDetailQuery.dataList();
		var resultData = [];
		
		//1. 把所有选中的运单数据都转换为预配载数据
		if(stowageSubDetailSelect && stowageSubDetailSelect.length > 0){
			$.each(stowageSubDetailSelect, function(key, value){
				var item = {keyStr: value.keyStr, 'preStowageNo': preStowageNoWin, 'stockBranchCode': value.stockBranchCode,
					tenantId: value.tenantId, billDetailId: value.billDetailId, goodsId: value.goodsId,
					subsidiaryQuantity: value.subsidiaryQuantity, isStowed: value.isStowed,
					waybillNo: value.waybillNo, receiveRcustomer: value.receiveRcustomer,
					senderBranch: value.senderBranch, receiverDestination: value.receiverDestination, 
					receiverBranch: value.receiverBranch, createTime: value.createTime, 
					goodsName: value.goodsName, permissionQuantity: value.permissionQuantity,
					permissionVolume: value.permissionVolume, permissionWeight: value.permissionWeight,
					quantity: value.quantity, volume: value.volume, weight: value.weight, 
					unitOfVolume: value.unitOfVolume, unitOfWeight: value.unitOfWeight,
					transPortTypeId: value.transPortTypeId,
					shippingMethodId: value.shippingMethodId, pickupMethodId: value.pickupMethodId,
					remark: value.remark}
				resultData.push(item);
			})
		}
		//2. 如果预配载数据为空，就直接给预配载数据集赋值
		if(!preSubDetails || preSubDetails.length == 0){
			dsPreSubDetailQuery.dataList(resultData);
		}else{
			dsPreSubDetailQuery.batchAppendRecords(resultData);
		}
		dsPreSubDetailQuery.indexFields('waybillNo');
		// 打开对话框
		dialogWaybillDetailWin.close();
		dialogPreStowage.show();
	}
	/*---新增运单货物明细窗口 业务逻辑end----------------------------------------------------------------------------------------------------------------*/
	
	/*---目的地的值改变时改变网点编号的值-调用函数  start----------------------------------------------------------------------------------------------------------------*/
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
	/*---目的地的值改变时改变网点编号的值-调用函数  start----------------------------------------------------------------------------------------------------------------*/
	
	/*------------修改拆件个数改变拆件体积和拆件重量start----------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//配载明细，第二个弹窗
	dsStowageDetailQuery.onFieldChange(function(fieldName, fieldValue){
		if(fieldName === 'quantity'){
			var quantity = fieldValue || 0,
				volume = 0,
				weight = 0,
				unitOfVolume = dsStowageDetailQuery.getFieldValue('unitOfVolume') || 0,
				unitOfWeight = dsStowageDetailQuery.getFieldValue('unitOfWeight') || 0;
			volume = Utils.accMul(quantity, unitOfVolume);
			weight = Utils.accMul(quantity, unitOfWeight);
			dsStowageDetailQuery.setFieldValue('volume', volume);
			dsStowageDetailQuery.setFieldValue('weight', weight);
		}
	})
	
	//验证拆分数量
	dsStowageDetailQuery.getField('quantity').customValidator(function(fldObj, fldValue){
		   var currStock = dsStowageDetailQuery.getFieldValue('permissionQuantity');
		   var quantity = fldValue;
		   if(currStock < quantity){
			   dsStowageDetailQuery.focusEditControl('quantity');
			   return '拆分件数不能大于库存件数！';
		   }
		   return null;
	});
	/*------------修改拆件个数改变拆件体积和拆件重量end----------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	
	/*----------10.配载合计 start----------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//修改货物明细数量、体积、重量的时候统计配载合计
	dsPreSubDetailQuery.onFieldChange(function(fieldName,fieldValue){
		if(fieldName == 'quantity' || fieldName == 'volume' || fieldName == 'weight'){
			//1. 计算合计
			countWayBillData();
			//2. 修改备注信息、修改拆件体积和拆件重量
			var quantity = dsPreSubDetailQuery.getFieldValue('quantity') || 0,
				volume = 0,
				weight = 0,
				unitOfVolume = dsPreSubDetailQuery.getFieldValue('unitOfVolume') || 0,
				unitOfWeight = dsPreSubDetailQuery.getFieldValue('unitOfWeight') || 0,
				goodsName = dsPreSubDetailQuery.getFieldValue('goodsName');
			volume = Utils.accMul(quantity, unitOfVolume);
			weight = Utils.accMul(quantity, unitOfWeight);
			
			if(fieldName=='quantity'){
				dsPreSubDetailQuery.setFieldValue('remark','配载' + quantity + '件' + goodsName);
				dsPreSubDetailQuery.setFieldValue('volume', volume);
				dsPreSubDetailQuery.setFieldValue('weight', weight);
			}
		}
	});
	
	//验证拆分数量
	dsPreSubDetailQuery.getField('quantity').customValidator(function(fldObj, fldValue){
		   var currStock = dsPreSubDetailQuery.getFieldValue('permissionQuantity');
		   var quantity = fldValue;
		   if(currStock < quantity){
			   dsPreSubDetailQuery.focusEditControl('quantity');
			   return '拆分件数不能大于库存件数！';
		   }
		   return null;
	});
	
	//配载合计
	function countWayBillData(){
	    var data = dsPreSubDetailQuery.dataList();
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
	/*----------配载合计 end----------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	Utils.autoPageSize(320);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
