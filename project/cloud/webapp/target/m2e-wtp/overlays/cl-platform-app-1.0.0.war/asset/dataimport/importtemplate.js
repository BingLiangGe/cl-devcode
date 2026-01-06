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
		DataSet = require("./importtemplate-ds"),
		Cache = require("common").bizcache;//引入缓存包;
	
	var dsImportTemplate;
	var skipFireQuery = false;
	DataSet.onTemplateCreated = function() {
		dsImportTemplate = DataSet.dsImportTemplate;
		//插入空的目标，并查询缺省模板
		dsImportTemplate.insertRecord();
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
	
	var mainBoCode = DataSet.mainBoCode,
		mainBoMeta = DataSet.mainBoMeta,
		importFields = DataSet.importFields;
	
	// 取得各个数据集
	var dsImportMapper = DataSet.dsImportMapper,
		dsImportHeader = DataSet.dsImportHeader;
	
	var submitTemplateUrl = '/cl-restapi/dataimport/save.do'; 
	var findImportHeaderUrl = '/cl-restapi/dataimport/findimportheader.do'; 
	
	/**
	 * 查询模板
	 */
	function queryTemplate() {
		var addFields = DataSet.arrAdditionalFields,
			addFldName, fldName;
		var critera = {boCode: mainBoCode};
		var oldValue = {boCode: mainBoCode}, 
			addValue;
		if(addFields) {
			for(var i = 0, len = addFields.length; i < len; i++) {
				fldName = 'addField' + i ;
				addValue = dsImportTemplate.getFieldValue(fldName);
				critera[fldName] = addValue;
				oldValue[fldName] = addValue;
			}
		}
		dsImportTemplate.query(critera).done(function(){
			if(dsImportMapper.recordCount() === 0) { //如果
				createNewTemplate(critera);
			} else {
				getImportHeads(dsImportTemplate.getRecord()['importMapper']);
			}
			skipFireQuery = true;
			try {
				var fldObj;
				for(var propName in oldValue) {
					fldObj = dsImportTemplate.getField(propName);
					if(fldObj) {
						fldObj.setValue(oldValue[propName]);
					}
				}
			}finally {
				skipFireQuery = false;
			}
		});
	}
	
	function getImportHeads(arrIportMapper) {
		var dsImportHeader = jslet.data.getDataset('importHeader');
		var arrHeaders = [];
		for(var i = 0, len = arrIportMapper.length; i < len; i++) {
			arrHeaders.push({headerName: arrIportMapper[i].importHeader});
		}
		dsImportHeader.dataList(arrHeaders);
		dsImportMapper.refreshField('importHeader');
	}
	
	/**
	 * 创建空的模板
	 */
	function createNewTemplate(critera) {
		var newRecord = critera;
		var mapper = [];
		newRecord.importMapper = mapper;
		var allImportFields = DataSet.allImportFields, fldObj, recObj;
		for(var i = 0, len = allImportFields.length; i < len; i++) {
			fldObj = allImportFields[i];
			mapper.push({fieldCode: fldObj.fieldCode});
		}
		dsImportTemplate.dataList([newRecord]);
	}
	
	function matchFieldNameAndHeader() {
		dsImportMapper.iterate(function(){
			var fldName = this.getFieldValue('fieldCode.fieldName');
			if(dsImportHeader.findByField('headerName', fldName)) {
				this.setFieldValue('importHeader', fldName);
				this.confirm();
			}
		});
		dsImportMapper.refreshField('importHeader');
	}
	
	//导入文件的对话框
	function showQueUplDialg(){

		dialog.show();
		
		//文件上传
		Clui.createQueUpload({
			browse_button:'uploader',
			url: findImportHeaderUrl,
			filters : [
    			{title : 'Excel files', extensions : 'xls,xlsx,csv'}
			],
			chunk_size: '11mb',
			multipart_params: {},
			//初始化的时候，绑定事件
			init:{
				FileUploaded:function(up,file,result){	
					//上传成功回调函数
					dialog.close();
					var data = $.parseJSON(result.response);
					//data = [{headerName: 'xxx'},{headerName:1122}]
					// 将查询出来的数据放入数据集中
					dsImportHeader.dataList(data);
					matchFieldNameAndHeader();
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
	
	function submitTemplate() {
		var mapperData = dsImportMapper.dataList();
		var errMsg,
			mapperObj, fldCode,
			dsImportFields = jslet.data.getDataset('importFields'),
			importHeader;
		for(var i=0; i<mapperData.length; i++){	
			mapperObj = mapperData[i];
			fldCode = mapperObj.fieldCode,
			importHeader = mapperObj["importHeader"];
			
			//存在未匹配的项目，弹出提示信息
			if(!importHeader){
				dsImportFields.findByField('fieldCode', fldCode);
				
				if(dsImportFields.getFieldValue('required')) {
					Clui.alert("还有必填字段（带*）需要匹配！");
					return;
				} else {
					errMsg = "存在未匹配的项目，是否还要进行保存？";
				}
			}
		}
		
		function innerSubmit() {
			dsImportTemplate.confirm();
			dsImportTemplate.selectAll(true);
			dsImportTemplate.submitSelected(submitTemplateUrl).done(function(){
				Clui.show('保存成功!');
			});
		}
		
		if(errMsg){
			Clui.confirm(errMsg,function(){
				innerSubmit();
			});
		}else{
			innerSubmit();
		}			
		
	}
	
	//创建文件上传框数据集（contentId 是HTML页面的一个div id='queUploadDialog'）
	var dialog = Clui.createDialog({title:'上传文件',contentId:'queUploadDialog',height:400,buttons:[]});
	
	//事件组
	var events = {
		//提交模版
		submitTemplate :submitTemplate,
		
		//导入文件的对话框
		showQueUplDialg: showQueUplDialg
	}
	
	var actions =  [
	        		{selector: '#btnSubmit', evt:'click', func:events.submitTemplate, actionCode: 'import'},
	        		{selector: '#btnQueUplDialog', evt:'click', func:events.showQueUplDialg, actionCode: 'import'},
	        	];
	 Utils.createAction('order_import', actions);
});