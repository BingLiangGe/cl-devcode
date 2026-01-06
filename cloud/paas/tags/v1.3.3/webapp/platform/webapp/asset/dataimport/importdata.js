/**
 * Title: 出库订单导入设置JS 
 * Author: lance.lin 
 * Date: 2015-05-11
 */
define(function(require){
	// 引入所需要的第三方包
	var jslet = require("jslet-ui"),
		Utils = require("common").utils,
		Clui = require("clui"),
		DataSet = require("./importdata-ds"),
		Cache = require("common").bizcache;//引入缓存包;
	
	var submitImportedDataUrl ='/cl-restapi/order/importdata/import.do'
	var uploadFileUrl = Utils.request("uploadfileurl"); //导入文件的url
	// 判断主键重复的bocode infi.wang修改2015-09-02
	var keyBoCode = Utils.request('keybocode');
	
	var dsImportTemplate,
		dsImportedData,
		mainBoMeta;
	var skipFireQuery = false;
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
		
		// 展示jslet控件效果
		Utils.autoPageSize(45);
		jslet.ui.install(null, parent.globalModule.pageDone);		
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
			$('#btnQueUplDialog').attr('disabled', !hasTemplate);
			createImportedDataDataset(fieldMappers);
		});
	}
	
	/**
	 * 创建用来存放导入的临时数据的数据集
	 */
	function createImportedDataDataset(fieldMappers) {
		var importedDataFldCfg = [{name: 'importId', type: 'N', length: 11, visible:false},
		                	        {name: 'tenantId', type: 'N', length: 11, visible:false},
		                	        {name: 'boCode', type: 'S', length: 30, visible:false},
		                	        {name: 'errorMessage', type: 'S', label: '导入错误信息', length: 20 }];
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
						fldCfg = {name: fldCode, type: 'S', label: fldMeta.fieldName}
						if(fldMeta.dataType == 'S') {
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
	//导入文件的对话框
	function showQueUplDialg(){

		dialog.show();
		//文件上传
		Clui.createQueUpload({
			browse_button:'uploader',
			url: uploadFileUrl,
			filters : [
    			{title : 'Excel files', extensions : 'xls,xlsx,csv'}
			],
			chunk_size: '11mb',
			multipart_params: {importId: dsImportTemplate.getFieldValue('importId'), bocode: dsImportTemplate.getFieldValue('boCode'), keybocode: keyBoCode},//keybocode是判断主键重复时用到的业务对象，infi.wang修改2015-09-02
			//初始化的时候，绑定事件
			init:{
				FileUploaded:function(up,file,result){	
					//上传成功回调函数
					dialog.close();
					var dataList = $.parseJSON(result.response);
					setAdditionalFieldValue(dataList);
					//错误信息
					if(dataList.errorCode){
						Clui.alert(dataList.errorMessage,null,"error");
					}else{
						// 将查询出来的数据放入数据集中
						DataSet.dsImportedData.dataList(dataList);
					}
				},
				FilesAdded: function (up, files) {	
					//限制文件上传的个数
				    $.each(up.files, function (i, file) {
				        if (up.files.length <= 1) {	
				            return;
				        }
				        up.removeFile(file);
				    });
				},
			}
		});
	};
	
	function submitImportedData() {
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
				return;
			}
		}
		var extraInfo = {importId: dsImportTemplate.getFieldValue('importId')};
		console.log(extraInfo);
		DataSet.dsImportedData.selectAll(true);
		DataSet.dsImportedData.submitSelected(submitImportedDataUrl, false, 
				extraInfo).done(function(){
			Clui.show('保存成功!');
		});
		
	}
	
	//创建文件上传框数据集（contentId 是HTML页面的一个div id='queUploadDialog'）
	var dialog = Clui.createDialog({title:'上传文件',contentId:'queUploadDialog',height:400,buttons:[]});
	
	//事件组
	var events = {
			
		//提交模版
			submitImportedData :submitImportedData,
		
		//导入文件的对话框
		showQueUplDialg: showQueUplDialg
	}
	
	//modify by abin
	//点击事件
	var actions =  [
		{selector: '#btnSubmit', evt:'click', func:events.submitImportedData, actionCode: 'import'},
		{selector: '#btnQueUplDialog', evt:'click', func:events.showQueUplDialg, actionCode: 'import'},
	];
	Utils.createAction('order_import', actions);
	
});