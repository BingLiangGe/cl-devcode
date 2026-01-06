/**
 * Title: 运单打印JS
 * Author: Terry.Zhong 
 * Date: 2015-05-07
 */
define(function(require){
	// 引入所需要的第三方包
	var jslet = require("jslet-ui"),
	    Utils = require("common").utils,
	    Clui = require("clui"),
	    BizCache = require('bizcommon').bizcache;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	// 创建文件上传框
	var dialog = Clui.createDialog({title:'上传文件',contentId:'queUploadDialog',height:400,buttons:[]});
	
	// 引入数据集
	var DataSet = require("./waybill-print-ds"),
	    dsCriteria = DataSet.dsCriteria;
	
	// 这是一个动态的数据集，由下面动态的创建.这里只是定义
	var dsPrintWayBill=null;
	
	// 定义动态表格html
	var printHtml ='<div class="result" data-jslet=\'type:"DBTable",dataset:"dsPrintWayBill", readOnly:false\'></div>';
	
	// 判断导入的模版是否有数据
	var existRow = false;
	
	//当用户发生改变时，ajax到后台去进行查询
	dsCriteria.insertRecord();
	dsCriteria.onFieldChange(fieldChange);
	
	var errMsg="";
	//事件集
	var events = {
		//提交模版
		printTemplate : function(){
			var templateId = dsCriteria.getFieldValue('templateId');
			if(!templateId){
				Clui.alert("请选择打印模板再进行打印。");
				return false;
			}
			
			var customerId = dsCriteria.getFieldValue('customerId');
			if(!customerId){
				Clui.alert("请选择客户再进行打印。");
				return false;
			}
			
			var tableData = dsPrintWayBill.dataList();
			if(!tableData || tableData.length == 0){
				Clui.alert("请导入数据再进行打印。");
				return false;
			}
			
			// 拼接运单明细
			var records = [];
			var flag = false;
			for(var i in tableData) {
				var waybillno = tableData[i].waybillNo;
				for(var j in records) {
					var no = records[j].waybillNo;
					if(waybillno == no) {
						flag = true;
						// 汇总数据
						records[j].goodsName = records[j].goodsName + "," + tableData[i].goodsName;
						records[j].packageTypeId = records[j].packageTypeId + "," + tableData[i].packageTypeId;
						records[j].goodsTypeId = records[j].goodsTypeId + "," + tableData[i].goodsTypeId;
						records[j].quantity = Utils.accAdd(records[j].quantity, tableData[i].quantity);
						if(tableData[i].calFeeMode){
							records[j].calFeeMode = tableData[i].calFeeMode;
						}
						if(!records[j].childBill){
							if(!tableData[i].childBill){
								records[j].childBill = "";
							}else{
								records[j].childBill = tableData[i].childBill;
							}
						}else{
							if(tableData[i].childBill){
								records[j].childBill = records[j].childBill + "," + tableData[i].childBill;
							}
						}
						records[j].weight = Utils.accAdd(records[j].weight, tableData[i].weight);
						records[j].volume = Utils.accAdd(records[j].volume, tableData[i].volume);
						records[j].goodsValue = Utils.accAdd(records[j].goodsValue, tableData[i].goodsValue);
						records[j].freight = Utils.accAdd(records[j].freight, tableData[i].freight);
						records[j].insurance = Utils.accAdd(records[j].insurance, tableData[i].insurance);
						
						break;
					}
				}
				
				// 不存在结果结果中，则加入
				if(flag == false) {
					records.push(tableData[i]);
				}
				flag = false;
			}
			
			// 添加统计值			
			for(var j in records) {
				// 合计赋值
				records[j].totalCalFeeMode = records[j].calFeeMode;
				records[j].totalChildBillNo = records[j].childBill;
				records[j].totalGoodsName = records[j].goodsName;
				records[j].totalGoodsType = records[j].goodsTypeId;
				records[j].totalPackageType = records[j].packageTypeId;
				
				// 其它汇总信息
				var temp = Utils.accAdd(records[j].collectAmount, records[j].prepaidAmount);
				temp = Utils.accAdd(temp, records[j].backPaidAmount);
				records[j].totalAmount = temp == "NaN" ? "":temp;
				records[j].totalQuantity = records[j].quantity;
				records[j].totalWeight = records[j].weight == "NaN" ? "":records[j].weight;
				records[j].totalVolume = records[j].volume == "NaN" ? "":records[j].volume;
				records[j].totalGoodsValue = records[j].goodsValue == "NaN" ? "":records[j].goodsValue;
				records[j].totalFreight = records[j].freight == "NaN" ? "":records[j].freight;
				records[j].otherFee = 0.0;
				records[j].totalInsurance = 0.0;
				if(records[j].insurance && records[j].insurance !="NaN"){
					records[j].otherFee = records[j].insurance;
					records[j].totalInsurance=records[j].insurance;
				}
				
				//过滤掉<font>标签------------- update by wolf 2015-08-28
				var reg = /^<.*>$/; 
				for(var record in records[j]){
					if(reg.test(records[j][record])){
						records[j][record] = removeHTMLTag(records[j][record]);
					}
				}
				//过滤掉<font>标签------------- update by wolf 2015-08-28
			}
			
			BizCommonUtils.printVoucher(records, 1, templateId);
		}
	};

	//点击事件
	var actions =  [
		{selector: '#btnSubmit', evt:'click', func:events.printTemplate, actionCode: 'waybillprint'}
	];
	BizCommonUtils.createAction('wb_waybill_print', actions);
	
	Clui.createCusUpload({
		url:'/cl-restapi/waybill/import/excel.do',
		filters : [{title : 'Excel files', extensions : 'xls,xlsx,csv'}],
		chunk_size: '11mb',
		limits: 100,
		isImportFile: true,
		init:{
			FilesAdded: function (up, files) {
				var customerId = dsCriteria.getFieldValue('customerId');
				if(!customerId) {	
					//客户为空，不能进行导入
					Clui.alert("请选择客户后再进行导入操作");
					return false;
				}
				if(!existRow){
					Clui.alert("请先为客户导入模版后再进行导入数据操作");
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
				if (data.main) {
					dsPrintWayBill.dataList(null);	
					//清空原页面的数据
					var colErrMsg = data.main[0].colErrMsg;
					if(colErrMsg){	
						//缺少列，是不会传过来数据的
						Clui.alert(colErrMsg);
					}else{	
						//不缺少列，才填充数据
						errMsg=data.errorMessage;
						dataConverter(data.main);
						dsPrintWayBill.dataList(data.main);
					}
				}
			}
		}
	});
	
	// hack： 数据类型转换器 只转换此功能
	function dataConverter(datas) {
		for (var i = datas.length - 1; i >= 0; i--) {
			datas[i].quantity = parseFloat(datas[i].quantity) || 0;
		}
	}
	
	//当用户发生改变时，ajax到后台去进行查询模版
	function fieldChange(fldName, fldValue) {
		if(fldName == "templateId") {
			return false;
		}
		
		if(fldName == "defaultTemplate") {
			// 判断是否勾选默认模板
			var defaultTemplate = dsCriteria.getFieldValue("defaultTemplate");
			if(defaultTemplate == '1'){
				dsCriteria.setFieldValue("customerId", "-1");
				//客户选择框不能再进行操作
				dsCriteria.getField("customerId").readOnly(true);
			}else{
				if(dsPrintWayBill) {
					dsPrintWayBill.dataList(null);
				}
				dsCriteria.getField("customerId").readOnly(false);
				return false;//如果是选择默认客户，就不进行查询
			}
		}
		
		var customerId = dsCriteria.getFieldValue('customerId');
		//客户不为空才进行查询
		Utils.ajax({
			url : "/cl-restapi/waybill/import/find-template.do",
			data : {"customerId" : customerId, "showErrorMsg" : "0"},
			successHandler : function(data){
				   // 展现界面
				   dsPrintWayBill = jslet.data.createDataset('dsPrintWayBill', data.extraEntities.waybillImport,{
				   		keyField : 'waybillNo',
				   		codeField : 'waybillNo',
				   		nameField : 'waybillNo',
				   		autoRefreshHostDataset:true
				   	});
				   
				   $('#detail').empty();
		           $('#detail').append(printHtml);
		           
		           //适应全屏
		           Utils.autoPageSize(70);
		           if(data.extraEntities.waybillImport.length > 0){
		        	   existRow = true;
		           }else{
		        	   existRow = false;
		           }
		           
			       // 安装展示数据
		           jslet.ui.install($('#detail'), parent.globalModule.pageDone);
			},
			error : function() {
				Clui.alert('获取运单导入模版失败，请联系管理员！');
			}
		});
	};
	
	function removeHTMLTag(str) {  
        str = str.replace(/<\/?[^>]*>/g,''); //去除HTML tag  
        str = str.replace(/[ | ]* /g,' '); //去除行尾空白  
        str=str.replace(/ /ig,'');//去掉   
        return str;  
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