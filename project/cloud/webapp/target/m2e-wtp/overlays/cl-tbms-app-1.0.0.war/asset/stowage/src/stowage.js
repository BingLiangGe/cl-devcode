/**
 * Title: tenant Author: Lance.Lin Date: 2015-01-20
 */
define(function(require) {
	require('./stowage.css');
	
	var jslet = require('jslet-ui');// 引入jslet包
	var Cache = require("bizcache");//引入缓存包
	var Clui = require('clui');// 引入公共包
	var DataSet = require('./stowage-ds');// 引入事后配载dataset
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
	var userCode = sessionStorage.getItem('userCode'),
		tenantCode = sessionStorage.getItem('tenantCode'),
		branchCode = sessionStorage.getItem('branchCode');
	
	

	// 配载单编号
	var stowageNo='';
	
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
				Clui.alert('发车网点、途径网点、目的网点有重复数据。');
			}else if(branArray && branArray.length > 0){
				addBranchObj(branArray);
			}
		}else if(fieldName == 'jobType'){
			var jobTypeId = dsStowage.getFieldValue('jobType');
			
			filterBranchByJobType(jobTypeId);
			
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
			dsFeeType.fixedFilter('[stage] == 5');//干线
			dsFeeType.filtered(true);
		}else if(jobTypeId === 2){
			dsFeeType.fixedFilter('[stage] == 4');//短驳
			dsFeeType.filtered(true);
		}
	}
	/*--------==添加配载线路end------------------------------------------------------------------------------------------------------------------------------------------------------------------------==*/
	
	/*----------1. 根据作业类型过滤目的网点start------------------------------------------------------------------------------------------------------------------------------------------------------*/

	function filterBranchByJobType(jobType){
		Cache.queryData("pub_branch").done(function(data){
	    	if(data){
	    		var currentBranch;
	    		$.each(data, function(key, value){
	    			if(value.branchCode === branchCode){
	    				currentBranch = value;
	    			}
	    		})
	    		
	    		//1. 获取用户所在中心网点
	    		var centerBranch = recursionQueryCenterBranch(data, currentBranch);
	    		
	    		//2. 本网点的配载权限，决定了配载类型（短驳、干线）
	    		if(jobType === 1){
	    			//3. 干线目的网点
	    			filterDestinationBranchByArtery(data, centerBranch);
	    		}else {
	    			//4. 短驳目的网点
	    			filterDestinationBranchByHaul(data, centerBranch);
	    		}
	    	}else{
	    	}
	    }).fail(function(jqXHR, textStatus, errorThrown) {
		});
	}
	
	// 递归查找用户所在网点的中心网点
	function recursionQueryCenterBranch(data, currentBranch){
		//1. 如果当前网点为空就跳出递归，返回空
		if(!currentBranch){
			return null;
		}
		//2. 如果当前网点就是中心，就返回本身
		if(currentBranch.branchType === 2
		   || currentBranch.branchType === 1){
			return currentBranch;
		}else{
		//2. 当前网点不是中心就递归查询父级网点，直到父级网点是中心网点，就返回
			var parentBranch;
			$.each(data, function(key, value){
				if(value.branchCode === currentBranch.parentBranch){
					parentBranch = value;
				}
			})
			return recursionQueryCenterBranch(data, parentBranch)
		}
	}
	/*----------根据作业类型过滤目的网点end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	/*----------4.目的网点信息过滤（干线目的网点：其它中心网点所属网点）start------------------------------------------------------------------------------------------------------------------------------------------------------*/
	//干线：过滤目的网点
	function filterDestinationBranchByArtery(data, centerBranch){
    	if(data){
    		var centerInnerCode = centerBranch.innerCode;
    		var destData = new Array();
    		$.each(data, function(key, value){
    			if(!value.innerCode){
    				destData.push(value);
    			}else if(value.innerCode.substr(0,centerInnerCode.length) !== centerInnerCode){
    				destData.push(value);
    			}
    		})
    		DataSet.dsDestinationBranch.dataList(destData);
    		dsStowage.setFieldValue('targetBranch', null);
    	}else{
    	}
	}
	//短驳：过滤目的网点
	function filterDestinationBranchByHaul(data, centerBranch){
		var centerInnerCode = centerBranch.innerCode;
    	if(data){
    		var destData = new Array();
    		$.each(data, function(key, value){
    			if(value.innerCode
    					&& value.innerCode.substr(0,centerInnerCode.length) === centerInnerCode){
    				destData.push(value);
    			}
    		})
    		DataSet.dsDestinationBranch.dataList(destData);
    		dsStowage.setFieldValue('targetBranch', null);
    	}else{
    	}
	}
	/*----------目的网点信息过滤（干线目的网点：其它中心网点所属网点）end------------------------------------------------------------------------------------------------------------------------------------------------------*/
	
	initialize();//初始化
	
	/**
	 * 事件组
	 */
	var events = {
		appendRecord : function() {
			dsStowageFee.appendRecord();
		},
		//保存并确认
		sumitAndContinue:function(){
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
					doneEvent.done(function(result){
						Clui.show('事后配载保存成功');
						continueAfterSave();
					})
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
					doneEvent.done(function(result){
						if(result&&result.main){
							dsStowageDetailQuery.dataList(result.main);
							countWayBillData();
							console.log('查询成功');
						}
					})
				}
			}
		},
		
		queryCriteriaCancel: function(){
			if(dsBillQuery){
				dsBillQuery.deleteRecord();
				//不给定默认值，和产品确认过寄件网点默认为当前网点
				//dsBillQuery.setFieldValue('senderBranch', branchCode);
			}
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
		'#btnClear click': events.queryCriteriaCancel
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
		//dsStowageDetailQuery.query({'senderBranch': branchCode});
		dsStowageDetailQuery.query();//默认查询全部，不添加查询条件
		
		//设置默认值
		setDefaultValue();
	}
	//设置页面默认值
	function setDefaultValue(){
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
	}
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

	// 数据验证（提交保存前对数据有效性做验证）
	function validationData(){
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
//				if(!value.feeId || !value.amount || value.amount === 0){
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
				Clui.alert('配载费用信息中费用类型不能为空。');
				return false;
			}else if(isEmpty === 2){
				Clui.alert('配载费用信息中费用类型不能重复。');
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
//				if(!value.routeBranch || !value.amount || value.amount === 0){
				if(!value.routeBranch){
					isEmpty = 1;
					return;
				}
				totalRoute += value.amount ? value.amount : 0;
			})
			if(isEmpty === 1){
				Clui.alert('配送线路明细中网点不能为空，金额不能为0。');
				return false;
			}
		}
		
		//7. 费用总额和配送线路费用总和必须相等
		if(totalRoute !== 0 && totalFee !== totalRoute){
			Clui.alert('配载费用总额和配送线路费用总额不相等。');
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
				Clui.alert('拆件数不能大于库存数量。');
				return false;
			}
		}else{
			Clui.alert('请选择货物。');
			return false;
		}
		
		//9. 配载明细不能为空
		var stowageDetails = stowageData[stowageSize - 1].stowageDetails;
		if(!stowageDetails || stowageDetails.length == 0){
			Clui.alert('配载明细不能为空。');
			return false;
		}
		
		//10. 配载货物明细不能为空
		var stowageSubDetails = stowageData[stowageSize - 1].stowageSubDetails;
		if(!stowageSubDetails || stowageSubDetails.length == 0){
			Clui.alert('配载货物明细不能为空。');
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
		dsStowage.insertRecord();
		dsStowage.setFieldValue('depatureBranch', branchCode);//设置发车网点的默认值
		dsStowage.setFieldValue('drivingLicenseAttach', null);
		dsStowage.setFieldValue('vehicleLicenseAttach', null);
		
		//作业类型默认值
		//1. 如果用户所属网点的作业操作权限是干线，就默认为干线，否则默认为短驳
		if(DataSet.currentBranch && DataSet.currentBranch.stowageRights === 1){
			dsStowage.setFieldValue('jobType', 1);
		}else{
			dsStowage.setFieldValue('jobType', 2);
		}
		dsStowageFee.dataList(null);
		getStowageNo();
		events.queryBillDetails();
		
		//清除上传图片的连接内容
		$('#filelist1').remove();
		$('#filelist2').remove();
		$('#filelist3').remove();
		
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
		
		//在运定单位里输入的运单编号，则该运单编号所对应的记录被选中
		if(fieldName == 'wayBillUnit'){
			var cacheData =[];
			dsStowageDetailQuery.selectAll(false);
			var wayBillUnit = dsBillQuery.getFieldValue("wayBillUnit");
			var data = dsStowageDetailQuery.dataList();
			$.each(data, function(key, value){
				if(value.waybillNo == fieldValue){
					cacheData.push(value);
				}
			});
			$.each(cacheData, function(key, value){
				if(dsStowageDetailQuery.findByField('billDetailId', value.billDetailId)){
					dsStowageDetailQuery.select(true);
				}
			});
		}
	});

	/*----------10.配载合计 start------------------------------------------------------------------------------------------------------------------------------------------------------------------------==*/
	//修改货物明细数量、体积、重量的时候统计配载合计
	dsStowageDetailQuery.onFieldChange(function(fieldName,fieldValue){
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
	/*----------配载合计 end------------------------------------------------------------------------------------------------------------------------------------------------------------------------==*/
	
	jslet.ui.install(null,parent.globalModule.pageDone);
	// Utils.autoPageSize();
});
