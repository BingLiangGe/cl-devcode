/**
 * Title: tenant Author: summer.wu Date: 2015-05-21
 */
define(function(require) {
	require('./shortline.css');
	
	var jslet = require('jslet-ui');// 引入jslet包
		Cache = require("bizcommon").bizcache,//引入缓存包
		Clui = require('clui'),// 引入公共包
		DataSet = require('./shortline-ds'),// 引入事后配载dataset
		Utils = require('common').utils;//引入公共资源包
		
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
		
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
	
	// 配载单编号
	var stowageNo='';
	// 配载单编号打印
	var stowageNoForPrint = null;
	
	//初始化
	function initialize() {
		// 这是字段多选
		var fldObj = dsBillQuery.getField('receiverBranch');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		fldObj = dsBillQuery.getField('receiverDestination');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		fldObj = dsBillQuery.getField('senderBranch');
		fldObj.valueStyle(jslet.data.FieldValueStyle.MULTIPLE);
		
		dsStowage.setFieldValue("stowageNo","系统自动生成");;//设置短驳单号默认值
		dsStowage.recordClass('com.chenlai.cloud.paas.common.entity.DynamicEntity');
		dsStowage.submitUrl('/cl-restapi/stowage/save.do');
		dsStowage.autoShowError(true);
		dsStowageDetailQuery.queryUrl("/cl-restapi/stowage/billdetail/find.do");
		dsBillQuery.insertRecord();
		//查询运单数据
		synchronizer.done(function(){
			DataSet.dsStowage.setFieldValue('depatureBranch',branchCode);//设置发车网点的默认值			
			dsStowageDetailQuery.query();//默认查询全部，不添加查询条件
			 dsStowage.focusEditControl("targetBranch");
		});
		
		//设置默认值
		setDefaultValue();
	}
	
	initialize();//初始化
	
	//设置置灰
	function setStowageDisabled(flag){
		if(flag){
			dsStowage.readOnly(false);
			DataSet.dsStowageFee.readOnly(false);
			DataSet.dsStowageDetail.readOnly(false);
			DataSet.dsStowageSubDetail.readOnly(false);
			$("#btnSaveAndContinue").attr("disabled",false);
			$("#btnNew").attr("disabled",false);
		}else{
			dsStowage.readOnly(true);
			DataSet.dsStowageFee.readOnly(true);
			DataSet.dsStowageDetail.readOnly(true);
			DataSet.dsStowageSubDetail.readOnly(true);
			$("#btnSaveAndContinue").attr("disabled",true);
			$("#btnNew").attr("disabled",true);
		}
	}
	//设置页面默认值
	function setDefaultValue(){
//		dsStowage.setFieldValue('depatureBranch', branchCode);//设置发车网点的默认值
		//2. 发车时间、到车时间
		dateStart = new Date();
		dateEnd = new Date();
		dateEnd.setDate(dateEnd.getDate() + 1); 
		
		dsStowage.setFieldValue('etd', dateStart);
		dsStowage.setFieldValue('eta', dateEnd);
	}

	dsStowageFee.onFieldChange(function(){
		dsStowageFee.confirm();		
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
			// 保存按钮的异步操作
			// 1. 定义异步变量
			var dtd = $.Deferred()
			// 2. 执行异步操作
			$.when(setStowageSubDetail(dtd)) 
			.done(function(){ 
				// 3. 验证数据正确性,如果验证不通过就跳出，不保存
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
							Clui.alert('配载单号：'+result.extraInfo.stowageNo +' 短驳保存成功',null,"success");
							stowageNoForPrint = result.extraInfo.stowageNo;
						}
						//continueAfterSave();
						events.queryBillDetails();
						setStowageDisabled(false);
					});
				}
			})
			.fail(function(){ 
				$('#table').hideLoading();
				//执行失败
				console.log('短驳保存操作无法提交');
			});
		},
		
		queryBillDetails:function(){
			if (dsBillQuery.confirm()) {
				$('#queryTable').showLoading();
				var doneEvent =dsStowageDetailQuery.query(dsBillQuery.getRecord());
				if(doneEvent){
					doneEvent.done(function(result){
						$('#queryTable').hideLoading();
						if(result&&result.main){
							dsStowageDetailQuery.dataList(result.main);
							countWayBillData();
							console.log('查询成功');  
						}
					}).fail(function(data){
						$('#queryTable').hideLoading();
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
						dtl[int].shippingMethodId = DataSet.shippingMethod.lookup("shippingMethodId",dtl[int].shippingMethodId,"shippingMethodName");
						dtl[int].tranSportTypeId = DataSet.tranSportType.lookup("transportTypeId",dtl[int].tranSportTypeId,"transportTypeName"); 
					}
					BizCommonUtils.printReport({'view_stowagesubdetaillist': dtl},user.tenantId, '配载清单');
				}
			});
		},
		
		pdaDataImport : function(){
			var truckNo = dsStowage.getFieldValue('truckNo');
			var importType = 1;//短驳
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
	        		{selector: '#btnNew', evt:'click', func:events.appendRecord, actionCode: 'shortline_edit'},
	        		{selector: '#btnSaveAndContinue', evt:'click', func: events.sumitAndContinue, actionCode: 'shortline_edit'},
	        		{selector: '#btnQuer', evt:'click', func:events.queryBillDetails, actionCode: 'shortline_query'},
	           		{selector: '#btnClear', evt:'click', func: events.queryCriteriaCancel, actionCode: 'shortline_query'},
	        		{selector: '#btnCancelStowage', evt:'click', func:events.cancelStowage, actionCode: 'shortline_edit'},
	        		{selector: '#btnPrint', evt:'click', func:events.print, actionCode: 'shortline_query'},
	        		{selector: '#btnImport', evt:'click', func:events.pdaDataImport, actionCode: 'shortline_query'},
	        	];
	BizCommonUtils.createAction('sw_shortline', actions);
	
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
	
	// 数据验证（提交保存前对数据有效性做验证）
	function validationData(){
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
		
		// 3. 发车、途径、目的网点不能重复
		var isRepeat = 0;
		var depatureBranch = stowageData[stowageSize - 1].depatureBranch;//发车网点
		var targetBranch = stowageData[stowageSize - 1].targetBranch;//目的网点
		if(targetBranch ==branchCode ){
			Clui.alert('目的网点不能是本网点!',null,"warning");
			return false;
		}
		if(depatureBranch && targetBranch && depatureBranch == targetBranch){
			Clui.alert('发车网点和目的网点不能相同。',null,"warning");
			return false;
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
				Clui.alert('配载费用信息中费用类型不能为空。',null,"warning");
				return false;
			}else if(isEmpty === 2){
				Clui.alert('配载费用信息中费用类型不能重复。',null,"warning");
				return false;
			}
		}
		
		//9. 配载明细不能为空
		var stowageDetails = stowageData[stowageSize - 1].stowageDetails;
		if(!stowageDetails || stowageDetails.length == 0){
			Clui.alert('配载明细不能为空。',null,"warning");
			return false;
		}
		
		//10. 配载货物明细不能为空
		var stowageSubDetails = stowageData[stowageSize - 1].stowageSubDetails;
		if(!stowageSubDetails || stowageSubDetails.length == 0){
			Clui.alert('配载货物明细不能为空。',null,"warning");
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
		dsStowageFee.dataList(null);
		dsStowage.setFieldValue("stowageNo","系统自动生成");;//设置短驳单号默认值
		
		//设置默认值
		setDefaultValue();
	}
//	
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
	Utils.autoPageSize(300);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
