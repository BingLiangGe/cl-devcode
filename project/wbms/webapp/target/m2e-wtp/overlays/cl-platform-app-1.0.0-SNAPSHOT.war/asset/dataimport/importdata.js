/**
 * Title: 出库订单导入数据脚本JS 
 * Author: lance.lin 
 * Date: 2015-05-11
 */
define(function(require){
	// 引入所需要的第三方包
	var jslet = require("jslet-ui"),
		Clui = require("clui"),
		DataSet = require("./importdata-ds");//引入缓存包;
		
	var Utils = require("common").utils;
	
	var Cache = require("bizcommon").bizcache;
	var BizUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	
	var menuId = Utils.request('menuId');
	
	var submitImportedDataUrl =Utils.request('importdataurl');
	var uploadFileUrl = Utils.request("uploadfileurl"); //导入文件的url
	// 判断主键重复的bocode infi.wang修改2015-09-02
	var keyBoCode = Utils.request('keybocode');
	var boCode = Utils.request('bocode');
	
	// 从会话中读取当前网点编码、内部网点编码、租户编码
	var innerCode = user.innerCode;
	var initProduct = user.initProduct;
	
	
	var dsImportTemplate,
		dsImportedData,
		mainBoMeta;
	var skipFireQuery = false;
	var datas = null;// 过滤货物客户,显示本网点和其子网点的客户信息
	DataSet.onTemplateCreated = function() {
		dsImportTemplate = DataSet.dsImportTemplate;
		dsImportedData = DataSet.dsImportedData;
		mainBoMeta = DataSet.mainBoMeta;
		queryTemplate();
		//当用户发生改变时，到后台去进行查询
		dsImportTemplate.onFieldChange(function(fldName, fldValue) {
			
			if(!skipFireQuery) { 
				queryTemplate();
			}
		});		
		
		// 过滤货物客户,显示本网点和其子网点的客户信息
		var dsCustomer = jslet.data.getDataset('pub_customer');
        Cache.queryData("pub_customer").done(function(custoemrs){
    		Cache.queryData("pub_branch").done(function(branchs){
    			// 填充数据    所有货物/所有网点/当前网点内部网点编号
    			datas = BizUtils.filterByInnerCode(custoemrs, branchs, innerCode)
    			dsCustomer.dataList(datas);
    		});
    	});
        
        
		// 展示jslet控件效果
		Utils.autoPageSize(45);
		jslet.ui.install(null, function() {
			parent.globalModule.pageDone(menuId);
		});		
		
//		$('body').showLoading();
//		reqData = {bocode : boCode};
//		Utils.ajax({
//			url : '/cl-restapi/order/importdata/cache.do',
//			data : reqData,
//			success : function(data) {
//				$('body').hideLoading();
//				if (!data.errorCode) {
//				} else {
//					Clui.alert(data.errorMessage);
//				}
//			},
//			error:function(){
//				Clui.alert("导入模板信息缓存出错，请联系管理员。");
//			}
//		});
	}
	
	var mainBoCode = DataSet.mainBoCode;
	
	/**
	 * 查询模板
	 */
	function queryTemplate() {
		var addFields = DataSet.arrAdditionalFields,
			fldName,
			critera = {boCode: mainBoCode},
			addValue,
			oldValues = {};
		if(addFields) {
			for(var i = 0, len = addFields.length; i < len; i++) {
				fldName = 'addField' + i ;
				addValue = dsImportTemplate.getFieldValue(fldName);
				critera[fldName] = addValue;
				oldValues[fldName] = addValue;
			}
		}
		createImportedDataDataset();

		dsImportTemplate.query(critera).done(function(){
			skipFireQuery = true;
			try {
				for(var fldName in oldValues) {
					dsImportTemplate.setFieldValue(fldName, oldValues[fldName]);
				}
			} finally {
				skipFireQuery = false;
			}
			var fieldMappers = dsImportTemplate.getFieldValue('importMapper');
			var hasTemplate = fieldMappers && fieldMappers.length > 0;
			createImportedDataDataset(fieldMappers);
		});
	}
	
	/**
	 * 创建用来存放导入的临时数据的数据集
	 */
	function createImportedDataDataset(fieldMappers) {
		var importedDataFldCfg = [
		                            {name: 'errorMessage', type: 'S', label: '导入错误信息', length: 20 },
		                            {name: 'importId', type: 'N', length: 11, visible:false},
		                	        {name: 'tenantId', type: 'N', length: 11, visible:false},
		                	        {name: 'boCode', type: 'S', length: 30, visible:false}
		                	       ];
		if(fieldMappers) {
			var fldMetas = mainBoMeta.fields,
				fldLen = fldMetas.length, 
				fldCode, 
				fldMeta,
				fldMapper,
				fldCfg;
			for(var j = 0; j < fldLen; j++) {
				fldMeta = fldMetas[j];
				for(var i = 0, len = fieldMappers.length; i < len; i++) {
					fldMapper = fieldMappers[i];
					fldCode = fldMapper.fieldCode;
					if(!fldMapper.importHeader) {
						continue;
					}
					if(fldCode == fldMeta.fieldCode) {
						var dataType = fldMeta.dataType || 'S';
						fldCfg = {name: fldCode, type:  dataType ,dataType : dataType, label: fldMapper.importHeader}//显示为保存的模版中文名称fldMeta.fieldName lance.lin2015-10-19
						if(dataType == 'S') {
							fldCfg.length = fldMeta.length;
							fldCfg.displayWidth = fldMeta.displayWidth;
						} else {
							fldCfg.length = 10;
							fldCfg.displayWidth = 10;
						}
						
						if(fldMeta.displayOrder) {
							fldCfg.displayOrder = fldMeta.displayOrder;
						} else {
							fldCfg.displayOrder = 0;
						}
						if(fldMeta.scale){
							fldCfg.scale = fldMeta.scale;
						}
						if(fldMeta.displayFormat){
							fldCfg.displayFormat = fldMeta.displayFormat;
						}
						importedDataFldCfg.push(fldCfg);
						break;
					}
				}
			}
		}
		DataSet.dsImportedData = jslet.data.createDataset('importedData', importedDataFldCfg);
		var tblEl = document.getElementById('tblImportedData');
		jslet.ui.rebindControl(tblEl);
	}

	function getFieldMapper() {
		var mappers = dsImportTemplate.getFieldValue('importMapper'), 
			mapperObj;
		if(!mappers || mappers.length === 0) {
			return null;
		}
		var result = {};
		for(var i = 0, len = mappers.length; i < len; i++) {
			mapperObj = mappers[i];
			result[mapperObj.fieldCode] = mapperObj.importHeader;
		}
		return result;
	}
	
	function setAdditionalFieldValue(dataList) {
		if(!dataList || dataList.length === 0) {
			return;
		}
		var fields = DataSet.arrAdditionalFields;
		if(!fields || fields.length === 0) {
			return;
		}
		var additionalValues = {}, fldName;
		for(var i = 0, len = fields.length; i < len; i++) {
			fldName = 'addField' + i;
			additionalValues[fields[fldName]] = dsImportTemplate.getFieldValue(fldName);
		}

		var fldName, rec;
		for(var k = 0, recCnt = dataList.length; k < recCnt; k++) {
			rec = dataList[k];
			for(var fldName in additionalValues) {
				rec[fldName] = additionalValues[fldName];
			}
		}
	}
	
//dataset.readOnly(true);
	// 文件数据上传
	//1. 引用ENI框架
	var ENI = require('common').ENI;
	//2. 方法一，如果html界面的导入按钮ID叫“pickfiles”,就用下面的方式
	ENI.import(function(exceldata) {
		$('body').showLoading();
		// 获取参数
		var importId = dsImportTemplate.getFieldValue('importId') ? dsImportTemplate.getFieldValue('importId') : -1;
		var bocode = dsImportTemplate.getFieldValue('boCode');
		var keybocode = keyBoCode;
		var addfield0 = dsImportTemplate.getFieldValue('addField0') ? dsImportTemplate.getFieldValue('addField0') : "";
		//keybocode是判断主键重复时用到的业务对象，infi.wang修改2015-09-02 TODO 这个主键验证的方式不用在数据上传的时候检查了
		var data_params = {"importId": importId, "bocode": bocode, "keybocode": keybocode, "addfield0": addfield0,
				"excelHeader": exceldata['0_header'], "excelData": exceldata[0]};
			  
		Utils.ajax({
			url : uploadFileUrl,
			dataJson : data_params,
			successHandler : function(data) {
				$('body').hideLoading();
				
				if(data && data.errorCode && data.errorCode !== ''){
					Clui.error(data.errorMessage);
					return false;
				}
				
				//上传成功回调函数
				setAdditionalFieldValue(data);
				
				//校验导入的文件中客户名称是否属下当前登录网点以及下属网点
				if(datas){
					var error = "";
					var errorMessage = null;
					var number = 0,bool = 0;
					for(var i = 0, filecustomer = data.length; i < filecustomer; i++){
						errorMessage = data[i].errorMessage;
						bool = data[i].customerId.indexOf("输入有误");//如果客户名称有误就不查询是否是所属网点
						if(bool<0){
							for(var k = 0, customers = datas.length; k < customers; k++){
								if(data[i].customerId == datas[k].customerName){
									number = 1;
								}
							}
							if(number == 0){
								if(errorMessage){
									error = errorMessage+",";
								}
								data[i].errorMessage =  "<font color='red'>" + error + "客户："+data[i].customerId + "不属于当前登录网点以及下属网点" + "</font>";
							}
						}
						number = 0;
					}
				}
				
				// 将查询出来的数据放入数据集中
				DataSet.dsImportedData.dataList(data);
			},
			error:function(){
				$('body').hideLoading();
				Clui.error("导入模板信息缓存出错，请联系管理员。");
			}
		});
	});
	
	
	// 1. 文件上传
	/*Clui.createCusUpload({
		url: uploadFileUrl,
		filters : [
			{title : 'Excel files', extensions : 'xls,xlsx,csv'}
		],
		chunk_size: '11mb',
		multipart_params: {importId: undefined, bocode: undefined, keybocode: keyBoCode, 
						   addfield0: undefined},//keybocode是判断主键重复时用到的业务对象，infi.wang修改2015-09-02
		isImportFile: true,
		//初始化的时候，绑定事件
		init:{
			FileUploaded:function(up,file,result){	
				//上传成功回调函数
				var dataList = $.parseJSON(result.response);
				setAdditionalFieldValue(dataList);
				//错误信息
				if(!dataList.errorCode){
					// 将查询出来的数据放入数据集中
					DataSet.dsImportedData.dataList(dataList);
				}
				up.files = [];
				$('body').hideLoading();
			},
			FilesAdded: function (up, files) {	
				$('body').showLoading();
				// 赋值，查询条件
				up.settings.multipart_params.importId = dsImportTemplate.getFieldValue('importId') ? dsImportTemplate.getFieldValue('importId') : -1;
				up.settings.multipart_params.bocode = dsImportTemplate.getFieldValue('boCode');
				up.settings.multipart_params.keybocode = keyBoCode;
				up.settings.multipart_params.addfield0 = dsImportTemplate.getFieldValue('addField0') ? dsImportTemplate.getFieldValue('addField0') : "";
			},
			Error: function() {
				$('body').hideLoading();
			}
		}
	});*/
	
	function submitImportedData() {
		$('body').showLoading();
		// 货款支付方式
		var payMethodId = PaymethodData ? PaymethodData[0].payMethodId : undefined;
		var importedData = DataSet.dsImportedData.dataList();
		var errMsg,
			rec, fldCode,
			dsImportFields = jslet.data.getDataset('importFields'),
			importHeader;
		for(var i=0; i< importedData.length; i++){	
			rec = importedData[i];
			errMsg = rec.errorMessage;
			if(errMsg) {
				Clui.alert("导入的数据有错误，无法保存。请先修改数据文件再重新导入！");
				$('body').hideLoading();
				return;
			}
		}
		var extraInfo = {importId: dsImportTemplate.getFieldValue('importId'), 'payMethodId': payMethodId};
		console.log(extraInfo);
		DataSet.dsImportedData.selectAll(true);
		
		DataSet.dsImportedData.submitSelected(submitImportedDataUrl, false, extraInfo).done(function(){
			Clui.show('保存成功!');
			DataSet.dsImportedData.dataList(null);
			$('body').hideLoading();
		}).fail(function(data){
			$('body').hideLoading();
		});
		
	}
	
	//创建文件上传框数据集（contentId 是HTML页面的一个div id='queUploadDialog'）
	var dialog = Clui.createDialog({title:'上传文件',contentId:'queUploadDialog',height:400,buttons:[]});
	
	//事件组
	var events = {
		//提交模版
		submitImportedData :submitImportedData,
	}
	
	//modify by abin
	//点击事件
	var actions =  [
		{selector: '#btnSubmit', evt:'click', func:events.submitImportedData, actionCode: 'import'},
	];
	BizUtils.createAction('order_import_data', actions);
	
	// 货款支付方式
	var PaymethodData;
	Cache.queryData('pub_paymethod').done(function(data){
		if(data){
			PaymethodData = data;
		}
	});
	
});