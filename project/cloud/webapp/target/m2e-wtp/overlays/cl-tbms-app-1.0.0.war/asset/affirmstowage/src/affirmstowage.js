/**
 * Title: tenant Author: Lance.Lin Date: 2015-01-20
 */
define(function(require) {
	require('./affirmstowage.css');
	
	var jslet = require('jslet-ui');// 引入jslet包
	var Clui = require('clui');// 引入文件上传包
	var DataSet = require('./affirmstowage-ds');// 引入事后配载dataset
	var Utils = require('utils');//引入公共资源包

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
	var userCode = sessionStorage.getItem('userCode'),
		tenantCode = sessionStorage.getItem('tenantCode'),
		branchCode = sessionStorage.getItem('branchCode');

	// 配载单编号
	var stowageNo='';
	var stowageNo = '';
	// 预配载单号
	var preStowageNoWin = '';
	// 运单编号数组
	var wayBillNos = [];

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
				Clui.alert('发车网点、途径网点、目的网点有重复数据。');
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
//			// 保存按钮的异步操作
//			// 1. 定义异步变量
//			var dtd = $.Deferred()
//			// 2. 执行异步操作
//			$.when(setStowageData(dtd))
//			.done(function(){ 
//				// 3. 验证数据正确性,如果验证不通过就跳出，不保存
//				if(!validationData()){
//					return;
//				}
//				// 执行成功
//				var doneEvent = dsStowage.submit();
//				if(doneEvent){
//					doneEvent.done(function(result){
//						Clui.show('预配载确认保存成功');
//						continueAfterSave();
//					})
//				}
//			})
//			.fail(function(){ 
//				//执行失败
//				console.log('预配载确认保存操作无法提交');
//			});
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
			showBillDetailsPage();
		},
		
		deletePreSub: function(){
			dsPreSubDetailQuery.deleteSelected();
			countWayBillData();
		},
		
		savePreSub: function(){
			savePreSubDetail();
			//dialogPreStowage.close();
		},
		
		cancelPreSub: function(){
			dialogPreStowage.close();
		},
		
		saveBillSub: function(){
			addBilltoPrestowageSubDetails('0','0');
			countWayBillData();
		},
		
		cancelBillSub: function(){
			// 打开对话框
			dialogWaybillDetailWin.close();
			dialogPreStowage.show();
		}
	};
	
	/**
	 * 动态给按钮加事件
	 */
	var eventMap = {
		'#btnNew click' : events.appendRecord,
		//'#btnSave click': events.submit,
		'#selFile click': events.selFile,
		'#btnSaveAndContinue click': events.sumitAndContinue,
		
		'#btnQuer click': events.queryBillDetails,
		'#btnClear click': events.queryCriteriaCancel,
		
		'#btnPreSubAdd click': events.addPreSub,
		'#btnPreSubDelete click': events.deletePreSub,
		'#btnPreSubSave click': events.savePreSub,
		'#btnPreSubCancel click': events.cancelPreSub,
		
		'#btnBillSubSave click': events.saveBillSub,
		'#btnBillSubCancel click': events.cancelBillSub
	};
	Utils.fireEvent(eventMap);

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
		dsPreStowage.query();
		
		//3. 预配载明细数据集（可预配载的数据）（第一个弹窗）
		dsPreSubDetailQuery.queryUrl("/cl-restapi/stowage/presubdetail/find.do");
		//4. 配载明细数据集(第二个窗口)
		dsStowageDetailQuery.queryUrl("/cl-restapi/stowage/billdetail/find.do");
		
		//5. 设置默认值
		setDefaultValue();

	};
	//设置页面默认值
	function setDefaultValue(){
		//1. 作业类型
		dsStowage.setFieldValue('jobType',1);
		//2. 发车时间、到车时间
		dateStart = new Date();
		dateEnd = new Date();
		dateEnd.setDate(dateEnd.getDate() + 1); 
		
		dsStowage.setFieldValue('ETD', dateStart);
		dsStowage.setFieldValue('ETA', dateEnd);
	}
	
	//获取配载单编号
	function getStowageNo(){
		$.post('/cl-restapi/stowage/stowageno/get.do',function(data){
			if(data){
				dsStowage.setFieldValue('stowageNo',data);
				stowageNo = data;
			}else{
				dsStowage.setFieldValue('stowageNo','未生成');
			}
		});
	};
	/*-----------2. 上传附件start-----------------------------------------------------------------------------------------------------------------------------------------*/
	// 创建文件上传框数据集
	var dialog = Clui.createDialog({title:'上传文件',contentId:'queUploadDialog',height:400,buttons:[]});
	//文件上传
	Clui.createCusUpload({
		browse_button:'pickfiles1',filelist:'filelist1',container:'container1',
		resize: false,
		init:{
			FileUploaded:function(up,file,result){
				var url=result.response.replace(/\"/g,'');
				dsStowage.setFieldValue("vehicleLicenseAttach",url);
			}
		},
		deletes: function(url,fileName){
			dsStowage.setFieldValue("vehicleLicenseAttach",null);
		}
	});
	Clui.createCusUpload({
		browse_button:'pickfiles2',filelist:'filelist2',container:'container2',
		resize: false,
		init:{
			FileUploaded:function(up,file,result){
				var url=result.response.replace(/\"/g,'');
				dsStowage.setFieldValue("drivingLicenseAttach",url);
			}
		},
		deletes: function(url,fileName){
			dsStowage.setFieldValue("drivingLicenseAttach",null);
		}
	});
	var urls = [];
	Clui.createCusUpload({
		browse_button:'pickfiles3',filelist:'filelist3',container:'container3',
		resize: false,
		limits: 3,
		init:{
			FileUploaded:function(up,file,result){
				var url=result.response.replace(/\"/g,'');
				urls.push(url);
				dsStowage.setFieldValue("loadingMapAttach",urls.join(','));
			}
		},
		deletes: function(url,fileName){
			for(var i in urls){
				if(urls[i] == url){
					urls.splice(i,1);
				}
			}
			dsStowage.setFieldValue("loadingMapAttach",urls.join(','));
		}
	});
	/*-----------上传附件end-----------------------------------------------------------------------------------------------------------------------------------------*/

	
	/*---1. 预配载确认、保存逻辑end----------------------------------------------------------------------------------------------------------------*/
	
	// 数据验证（提交保存前对数据有效性做验证）
	function validationData(){
		//是否继续标记，如果为false就表示要跳出方法
		var isContinue = true;
		var stowageData = dsStowage.dataList();
		
		// 1. 验证配载数据
		if(!stowageData){
			Clui.alert('配载数据不存在，不能保存。');
			return false;
		}
		// 拿到配载数据集条数
		var stowageSize = stowageData.length;
		
		if(stowageSize <= 0){
			Clui.alert('配载数据不存在，不能保存。');
			return false;
		}
		
		// 2. 验证发车时间和预到时间
		var ETD = stowageData[stowageSize - 1].ETD ? stowageData[stowageSize - 1].ETD.getTime() : undefined;
		var ETA = stowageData[stowageSize - 1].ETA ? stowageData[stowageSize - 1].ETA.getTime() : undefined;
		if(ETD && ETA && ETD >= ETA){
			Clui.alert('发车时间不能早于预到时间。');
			return false;
		}
		
		// 3. 发车、途径、目的网点不能重复
		var isRepeat = 0;
		var depatureBranch = stowageData[stowageSize - 1].depatureBranch;//发车网点
		var viaBranch = stowageData[stowageSize - 1].viaBranch;//途径网点
		var targetBranch = stowageData[stowageSize - 1].targetBranch;//目的网点
		if(depatureBranch && targetBranch && depatureBranch == targetBranch){
			Clui.alert('发车网点和目的网点不能相同。');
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
				Clui.alert('途径网点不能包含发车网点。');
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
				Clui.alert('途径网点不能包含目的网点。');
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
				Clui.alert('费用明细中费用类型不能为空。');
				return false;
			}else if(isEmpty === 2){
				Clui.alert('费用明细中费用类型不能重复。');
				return false;
			}
		}
		
		//5. 配送线路不能为空
		var totalRoute = 0;//配送费用合计
		var routeDetails = stowageData[stowageSize - 1].routeDetails;
		if(!routeDetails){
			Clui.alert('配送线路明细不能为空。');
			return false;
		}else{
			isEmpty = 0;
			totalRoute = 0;
			$.each(routeDetails, function(key, value){
				if(!value.routeBranch){
					isEmpty = 1;
					return;
				}
				totalRoute += value.amount;
			})
			if(isEmpty === 1){
				Clui.alert('配送线路明细中网点不能为空。');
				return false;
			}
		}
		
		//7. 费用总额和配送线路费用总和必须相等
		if(totalFee !== totalRoute){
			Clui.alert('配载费用总额和配送线路费用总额不相等。');
			return false;
		}
		
		//8. 拆件数量是否正确，不能超过库存数量isCorrectQuantity
		var isCorrectQuantity = 0;
		$.each(stowageSelectData, function(key, value){
			if(value.quantity > value.currStock ){
				isCorrectQuantity = 1;
				return;
			}
		})
		if(isCorrectQuantity === 1){
			Clui.alert('拆件数不能大于库存数量。');
			return false;
		}
		
		//9. 配载明细不能为空
		var stowageDetails = stowageData[stowageSize - 1].stowageDetails;
		if(!stowageDetails || stowageDetails.length == 0){
			Clui.alert('配载明细不能为空。');
			return false;
		}else{
			$.each(stowageDetails, function(key, value){
				if(!value.waybillno || value.waybillno === ''){
					isContinue = false;
				}
			})
		}
		if(!isContinue){
			Clui.alert('配载明细运单编号为空，请核实数据');
			return false;
		}
		
		//10. 配载货物明细不能为空
		var stowageSubDetails = stowageData[stowageSize - 1].stowageSubDetails;
		if(!stowageSubDetails || stowageSubDetails.length == 0){
			Clui.alert('配载货物明细不能为空。');
			return false;
		}else{
			$.each(stowageSubDetails, function(key, value){
				if(!value.waybillno || value.waybillno === ''
					|| !value.billdetailid || value.billdetailid === ''){
					isContinue = false;
				}
			})
		}
		if(!isContinue){
			Clui.alert('配载明细运单编号为空，请核实数据');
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
			doneEvent.done(function(result){
				Clui.show('预配载确认保存成功');
				continueAfterSave();
				
			})
		}
	}
	function setStowageData(){
		//1. 获取选中的预配载单（单选）
		var preStowageData = dsPreStowage.getRecord();
		if(!preStowageData || preStowageData.length ==0){
			Clui.alert('请选择预配载单！');
			return false;
		}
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
					Clui.alert('预配载单没有货物数据，请核查预配载单是否正确。');
					return;
				}
				//6. 如果缓存为空，就直接给预配载明细集合赋值
				dsPreSubDetailQuery.dataList(data);
				//7. 给配载数据集赋值
				setStowageSubDetail(data);
				sumbitData();
			});
		}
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
			})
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
		dsStowage.insertRecord();
		dsStowage.setFieldValue('depatureBranch',branchCode);//设置发车网点的默认值
		//dsStowage.setFieldValue('jobType',1);
		dsStowageFee.dataList(null);
		getStowageNo();
		dsPreStowage.query();
		//清除上传图片的连接内容
		$('#filelist1').remove();
		$('#filelist2').remove();
		$('#filelist3').remove();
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
		//1. 获得表格中的的预配载货物明细数据
		var preSubDetails = dsPreSubDetailQuery.dataList();
		
		if(preSubDetails && preSubDetails.length > 0){
			
			//3. 把预配载货物明细数据赋值给数组变量items
			var isQuantityGTRStockQuantity = 0;
			var items = [];
			$.each(preSubDetails, function(key,value){
				var item = {preStowageNo: value.preStowageNo, stockBranchCode: value.stockBranchCode, waybillNo: value.waybillNo,
						billDetailId: value.billDetailId, goodsId: value.goodsId, quantity: value.quantity, volume: value.volume,
						weight: value.weight}
				items.push(item);
				//2. 如果拆件数大于库存数就提示用户，并退出这个方法
				if(!value.quantity || value.quantity === 0 || value.quantity > value.stockQuantity ){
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
//				var resultCache = dsPreSubDetailCache.dataList();
//				$.each(preStowageDetailData, function(key, value){
//					resultCache.push(value);
//				})
//				dsPreSubDetailCache.dataList(resultCache);
				//TODO.批量添加方法有问题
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
		    	weightSum = 0;
			var billNoObject = {};
			$.each(preSubDetails, function(skey, svalue){
				if(pvalue.preStowageNo == svalue.preStowageNo){
					isexist = '1';
					quantitySum = Utils.accAdd(quantitySum, svalue.quantity);
					volumeSum = Utils.accAdd(volumeSum, svalue.volume);
					weightSum = Utils.accAdd(weightSum, svalue.weight);
					
					if(!billNoObject[svalue.waybillNo]){
						billNoObject[svalue.waybillNo] = svalue.waybillNo;
						billCount++;
					}
				}
			})
			if(isexist == '1'){
				pvalue.totalQuantity = quantitySum;
				pvalue.totalVolume = volumeSum;
				pvalue.totalWeight = weightSum;
				
				pvalue.billCount = billCount;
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
		getWayBillNos(data);
		
		//3. 如果运单编号列表不为空就把它作为条件传递给后台
		if(wayBillNos){
			//4. 如果查询条件为空，就直接把运单编号列表赋值给查询条件
			queryRecord.wayBillNos = wayBillNos;
		}
		
		//5. 执行查询
		var doneEvent = dsStowageDetailQuery.query(queryRecord);
		if(doneEvent){
			doneEvent.done(function(result){
				if(result && result.main){
					dsStowageDetailQuery.dataList(result.main);
					//console.log('查询成功');
				}
			})
		}
	}
	
	// 获取到运单编号列表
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
				var item = {keyStr: value.billDetailId + '-' + value.goodsId, 'preStowageNo': preStowageNoWin, 'stockBranchCode': value.stockBranchCode, 
						tenantId: value.tenantId, receiver: value.receiver,
						senderBranch: value.senderBranch, receiverDestination: value.receiverDestination, 
						destinationName: value.destinationName, receiverBranch: value.receiverBranch,
						createTime: value.createTime,waybillNo: value.waybillNo, billDetailId: value.billDetailId,
						goodsId: value.goodsId, goodsName: value.goodsName,stockQuantity: value.totalQuantity, 
						currStock: value.currStock, stockVolume: value.totalVolume, stockWeight: value.totalWeight,
						quantity: value.quantity, volume: value.volume, weight: value.weight, 
						transPortTypeId: value.transPortTypeId, transPortTypeName: value.transPortTypeName, shippingMethodId: value.shippingMethodId,
						shippingMethodName: value.shippingMethodName, shippingMethodId: value.shippingMethodId,
						shippingMethodName: value.shippingMethodName, pickupMethodId: value.pickupMethodId, pickupMethodName: value.pickupMethodName,
						remark: value.remark, unitOfVolume: value.unitOfVolume, unitOfWeight: value.unitOfWeight}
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
				goodsName = dsPreSubDetailQuery.getFieldValue('goodsName'),
				stockQuantity = dsPreSubDetailQuery.getFieldValue('stockQuantity') || 0;
			volume = Utils.accMul(quantity, unitOfVolume);
			weight = Utils.accMul(quantity, unitOfWeight);
			
			if(fieldName=='quantity'){
				dsPreSubDetailQuery.setFieldValue('remark','配载' + quantity + '件' + goodsName);
				dsPreSubDetailQuery.setFieldValue('currStock', Utils.accSub(stockQuantity, quantity));
				dsPreSubDetailQuery.setFieldValue('volume', volume);
				dsPreSubDetailQuery.setFieldValue('weight', weight);
			}
		}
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
	    		quantitySum = Utils.accAdd(quantitySum, value.quantity);
				volumeSum = Utils.accAdd(volumeSum, value.volume);
				weightSum = Utils.accAdd(weightSum, value.weight);
	    		if(!wayBillNo[value.waybillNo]){
	    			wayBillNo[value.waybillNo] = value.waybillNo;
	    			billnoCount++;
	    		}
	    	})
	    }
	    $('#wayNoCountLab').text(billnoCount);
    	$('#quantitySumLab').text(quantitySum);
    	$('#volumeSumLab').text(volumeSum);
    	$('#weightSumLab').text(weightSum);
	}
	/*----------配载合计 end----------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	jslet.ui.install(null,parent.globalModule.pageDone);
});
