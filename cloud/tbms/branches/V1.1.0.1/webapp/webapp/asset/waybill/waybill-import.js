/**
 * Title: 运单导入JS 
 * Author: wolf.lang 
 * Date: 2015-02-03
 */
define(function(require){
	// 引入所需要的第三方包
	var jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Cache = require("bizcommon").bizcache;
		$ = require("$"),
		Clui = require("clui");
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	//查询运单导入模版的URL
	var queryUrl = "/cl-restapi/waybill/import/find-template.do";
	
	// 引入数据集
	var DataSet = require("./waybill-import-ds"),
	    dsCustomer = DataSet.dsCustomer,
	    dsCriteria = DataSet.dsCriteria;
	
	// 设置客户数据集
	dsCustomer.recordClass("com.chenlai.cloud.tms.customer.entity.Customer");
	dsCustomer.queryUrl("/cl-restapi/waybill/import/find-customers.do");
	dsCustomer.query();
	
	//这是一个动态的数据集，由下面动态的创建.这里只是定义
	var dsImportWayBill=null;
	
	//定义动态表格html
	var wayBillImportHtml ='<div class="result" data-jslet=\'type:"DBTable",dataset:"dsImportWayBill", onFillCell:doFillCell, readOnly:false\'></div>';
	
	// 判断导入的模版是否有数据
	var existRow = false;
	
	//当用户发生改变时，ajax到后台去进行查询
	dsCriteria.onFieldChange(fieldChange);
	
	// 加载主单是否作为子单的配置
	var _asChildBill = 0;
	
	var tenants = DataSet.dsTenantSetting.dataList();
	if(tenants && tenants.length > 0) {
		_asChildBill = tenants[0].asChildBill;
	}
	
	var rate = 0;
	Cache.queryData("pub_servicefee").done(function(data){
		if(data){
			for(var i=0,len=data.length; i<len; i++){
				if(user.settlementCenter == data[i].branchCode && user.tenantId == data[i].tenantId && 'CL4' == data[i].feeCode){
					rate = data[i].rate;
					break;
				}
			}
		}
	});
	
	var isFreightCollect;//是否支持到付
	var isPaymentCollect;//是否支持回付
	Cache.queryData("pub_branchsetting").done(function(data){
		if(data){
			for(var i=0,len=data.length; i<len; i++){
				if(user.branchCode == data[i].branchCode){
					isFreightCollect = data[i].isFreightCollect;
					isPaymentCollect = data[i].isPaymentCollect;
					break;
				}
			}
		}
	});
	
	var errMsg="";
	//事件集
	var events = {
		//提交模版
		submitTemplate : function(){
			var customerId = dsCriteria.getFieldValue('customer');
			
			if(!customerId){
				Clui.alert("请选择客户后再进行保存",null,"warning");
				return false;
			}
			
			var tableData = dsImportWayBill.dataList();
			if(!tableData){
				Clui.alert("请导入数据后再进行保存",null,"warning");
				return false;
			}
			if(errMsg){
				Clui.alert(errMsg,null,"error");
				return false;
			}
			Clui.confirm("确认进行保存？",function(){
				dsImportWayBill.selectAll(true);
				$('body').showLoading();
				var callBack = dsImportWayBill.submitSelected("/cl-restapi/waybill/import/submit.do");
				if(callBack) {
					callBack.done(function(result) {
					    if(!result) { 
					        return;
					    }
						$('body').hideLoading();
						Clui.alert('保存成功!',null,"success");
						dsImportWayBill.dataList(null);
					});
					callBack.fail(function(){
						$('body').hideLoading();
						Clui.alert('保存失败!',null,"error");
					});
				}else{
					$('body').hideLoading();
				}
			});
		}
	};

	//点击事件
	var actions =  [
		{selector: '#btnSubmit', evt:'click', func:events.submitTemplate, actionCode: 'waybillupload'}
	];
	BizCommonUtils.createAction('wb_waybill_import', actions);
	
	Clui.createCusUpload({
		url:'/cl-restapi/waybill/import/excel.do',
		filters : [
			{title : 'Excel files', extensions : 'xls,xlsx,csv'}
		],
		chunk_size: '11mb',
		isImportFile: true,
		limits: 100,
		//初始化的时候，绑定事件
		init: {
			FilesAdded: function (up, files) {
				var customerId = dsCriteria.getFieldValue('customer');
				if(!customerId){	//客户为空，不能进行导入
					Clui.alert("请选择客户后再进行导入操作",null,"warning");
					return false;
				}
				if(!existRow){
					Clui.alert("请先为客户导入模版后再进行导入数据操作",null,"warning");
					return false;
				}
				$('body').showLoading();
				this.settings.multipart_params.customerId = customerId;
			},
			Error: function() {
				$('body').hideLoading();
			},
			FileUploaded:function(up,file,result){
				$('body').hideLoading();
				var data = $.parseJSON(result.response);
				dsImportWayBill.dataList(null);	//清空原页面的数据
				if(!data.main || data.main.length == 0){
					Clui.alert("上传文件中，无对应数据",null,"error");
					return false;
				}
				var colErrMsg = data.main[0].colErrMsg;
				if(colErrMsg){	//缺少列，是不会传过来数据的
					Clui.alert(colErrMsg,null,"warning");
				}else{	//不缺少列，才填充数据
					errMsg=data.errorMessage;
					//volume height width length
					var importData = data.main;
					
					var waybillTotalAmount = {};
					var validateCalFeeMode = {};
					var waybillTotalTemp = {};
					//自动计算运单的合计，因为一张运单可能有多个货物所以必须遍历来计算
					for(var i=0,len=importData.length; i<len; i++){
						var tempWaybillNo = importData[i].waybillNo;
						//自动算保费
						var goodsValue = importData[i].goodsValue;
						if(goodsValue){	//货物价值不为空，就计算保费
							importData[i].insurance = (goodsValue * rate).toFixed(2);
						}
						//自动算合计
						var totalAmount = 0;
						var freight = importData[i].freight ? importData[i].freight : 0;	//运费
						var insurance = importData[i].insurance ? importData[i].insurance : 0;	//保费
						totalAmount = parseFloat(freight)+parseFloat(insurance);
						if(waybillTotalAmount[tempWaybillNo]){	//存在就累加
							waybillTotalAmount[tempWaybillNo] += totalAmount;
						}else{	// 不存在就新增
							waybillTotalAmount[tempWaybillNo] = totalAmount;
						}
						
						//同一张运单的计费方式只能有一种
						if(validateCalFeeMode[tempWaybillNo]){
							if(validateCalFeeMode[tempWaybillNo].calFeeMode != importData[i].calFeeMode){
								validateCalFeeMode[tempWaybillNo].errMsg = "同一张运单货物计费方式必须相同";
							}
						}else{
							var obj={};
							obj.calFeeMode = importData[i].calFeeMode;
							obj.errMsg = "";
							validateCalFeeMode[tempWaybillNo] = obj;
						}
						
						//校验 保费，运费
						var tempTotal=0;
						var collectAmount = importData[i].collectAmount;	//到付
						var backPaidAmount = importData[i].backPaidAmount;	//回付
						var prepaidAmount = importData[i].prepaidAmount;	//寄付
						if(collectAmount){
							tempTotal += parseFloat(collectAmount);
						}
						if(backPaidAmount){
							tempTotal += parseFloat(backPaidAmount);
						}
						if(prepaidAmount){
							tempTotal += parseFloat(prepaidAmount);
						}
						if(waybillTotalTemp[tempWaybillNo]){	//存在就累加
							waybillTotalTemp[tempWaybillNo] += tempTotal;
						}else{	// 不存在就新增
							waybillTotalTemp[tempWaybillNo] = tempTotal;
						}
					}
					
					for(var i=0,len=importData.length; i<len; i++){
						var tempWaybillNo = importData[i].waybillNo;
						
						if(!importData[i].errMsg){
							importData[i].errMsg = "";
						}
						
						//同一张运单的计费方式只能有一种
						if(validateCalFeeMode[tempWaybillNo].errMsg){
							importData[i].errMsg += validateCalFeeMode[tempWaybillNo].errMsg;
						}
						
						//自动算体积
						var volume = importData[i].volume;
						var height = importData[i].height;
						var width = importData[i].width;
						var length = importData[i].length;
						if(!volume && height && width && length){
							importData[i].volume = Number((height*width*length)).toFixed(2);
						}
						
						importData[i].quantity = parseInt(importData[i].quantity) || 0;
						
						//得到合计
						importData[i].totalAmount = waybillTotalAmount[tempWaybillNo];
						
						// 得到寄到回合计金额
						importData[i].totalTemp = waybillTotalTemp[tempWaybillNo];
						//校验 保费，运费
						var tempTotal=0;
						var collectAmount = importData[i].collectAmount;	//到付
						var backPaidAmount = importData[i].backPaidAmount;	//回付
						var prepaidAmount = importData[i].prepaidAmount;	//寄付
						if(collectAmount){
							tempTotal += parseFloat(collectAmount);
						}
						if(backPaidAmount){
							tempTotal += parseFloat(backPaidAmount);
						}
						if(prepaidAmount){
							tempTotal += parseFloat(prepaidAmount);
							
							if(tempTotal > 0 && !importData[i].prepaidPayMethod){
								importData[i].errMsg += "寄付金额>0，支付方式必须有值, ";
							}
						}
						
						if(importData[i].totalAmount != importData[i].totalTemp){
							importData[i].errMsg += "保费+运费!=寄+到+回的金额, ";
						}
						
						//校验子单号，件数
						var childBill = importData[i].childBill;
						if(childBill){	//有子单号才需要校验件数
							var quantity = importData[i].quantity;
							var childBillNum = 0;
							if(childBill.indexOf(',') > 0) {
								var arrays = childBill.split(',');
								childBillNum = arrays.length;
							} else if(childBill.indexOf('-') > 0) {
								var arrays = childBill.split('-');
								childBillNum = arrays[1] - arrays[0] + 1;
							} else{
								if(childBill){
									childBillNum = 1;
								}
							}
							quantity = quantity ? quantity : 0;
							
							if(_asChildBill == "1"){	//子单号+1 = 件数
								if(childBillNum + 1 != quantity){
									importData[i].errMsg += "子单数+1 不等于 件数, ";
								}
							}else if(_asChildBill == "0"){	//子单号 = 件数
								if(childBillNum != quantity){
									importData[i].errMsg += "子单数不等于件数, ";
								}
							}
						}
						
						//是新用户，同时支付方式为月结
						if(importData[i].idMap.newCustomer && importData[i].prepaidPayMethod == '月结'){	
							importData[i].errMsg += "新用户没有月结权限, ";
						}
						
						if(importData[i].backPaidAmount && !importData[i].backBillNo){
							importData[i].errMsg += "有回单金额,必须有回单号的记录, ";
						}
						if(isFreightCollect == 0 && collectAmount){
							importData[i].errMsg += "当前网点不支持到付, ";
						}
						if(isPaymentCollect == 0 && importData[i].goodsPayment){
							importData[i].errMsg += "当前网点不支持代收货款, ";
						}
						
						if(importData[i].errMsg){//表示有错误
							errMsg ="存在错误信息，请修改excel数据后重新导入!";	
						}
					}
					dsImportWayBill.dataList(importData);
				}
			}
		}
	});
	
	//当用户发生改变时，ajax到后台去进行查询模版
	function fieldChange(fldName, fldValue) {
		if(fldName == "defaultTemplate"){
			var defaultTemplate = dsCriteria.getFieldValue("defaultTemplate");
			if(defaultTemplate == true){
				dsCriteria.setFieldValue("customer","-1");
				dsCriteria.getField("customer").readOnly(true);	//客户选择框不能再进行操作
			}else{
				// 将查询出来的数据放入数据集中
				dsImportWayBill.dataList(null);
				dsCriteria.getField("customer").readOnly(false);
				dsCriteria.setFieldValue("customer",null);
			}
		}
		
		var customerId = dsCriteria.getFieldValue('customer');
		if(customerId){	//客户不为空才进行查询
			Utils.ajax({
				url : "/cl-restapi/waybill/import/find-template.do",
				data : {"customerId" : customerId },
				successHandler : function(data){
					  // 展现运单明细界面
					   dsImportWayBill = jslet.data.createDataset('dsImportWayBill', data.extraEntities.waybillImport,{
					   		keyField : 'waybillno',
					   		codeField : 'waybillno',
					   		nameField : 'waybillno',
					   		autoRefreshHostDataset:true
					   	});
					   $('#detail').empty();
			           $('#detail').append(wayBillImportHtml);
			           
			           // 自适应高度
			           Utils.autoPageSize(87);
			           if(data.extraEntities.waybillImport.length > 0){
			        	   existRow = true;
			           }else{
			        	   existRow = false;
			           }
				       // 运单信息数据集
				       dsImportWayBill.submitUrl("/cl-restapi/waybill/import/submit.do");
			           jslet.ui.install($('#detail'), parent.globalModule.pageDone);
				},
				error : function(){
					Clui.alert('获取运单导入模版失败，请联系管理员！',null,"error");
				}
			});
		}
	};
	
	window.doFillCell = function (otd, dataset, fieldName) {
		if(fieldName != "errMsg"){
			return;
		}
		$(otd).addClass("pro-red");
    }
	
		// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
	
	// 客户按编码及名称搜索
	window.doGetCustomerFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'customerCode';
		else return 'customerName';
	};
});