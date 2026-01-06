/**
 * Title: 订单导入设置JS 
 * Author: abin.ge
 * Date: 2015-09-17
 */
define(function(require){
	// 引入所需要的第三方包
	var jslet = require("jslet-ui"),
		Clui = require("clui"),
		DataSet = require("./importtemplate-ds");//引入缓存包;
	
	var Utils = require("common").utils;
	
	var Cache = require("bizcommon").bizcache;
	var BizUtils = require('bizcommon').bizutils;
	
	var user = Utils.getUser();
	
	var menuId = Utils.request('menuId');
	
	var dsImportTemplate;
	var skipFireQuery = false;
	
	// 从会话中读取当前网点编码、内部网点编码、租户编码
	var tenantId = user.tenantId;
	var innerCode = user.innerCode;
	
	DataSet.onTemplateCreated = function() {
		dsImportTemplate = DataSet.dsImportTemplate;
		//插入空的目标，并查询缺省模板
		dsImportTemplate.insertRecord();
		queryTemplate();
		
		//当用户发生改变时，到后台去进行查询
		dsImportTemplate.onFieldChange(function(fldName, fldValue) {
			if(!skipFireQuery) { 
				queryTemplate(fldValue);
			}
		});
		
		// 过滤货物客户,显示本网点和其子网点的客户信息
		var dsCustomer = jslet.data.getDataset('pub_customer');
        Cache.queryData("pub_customer").done(function(custoemrs){
    		Cache.queryData("pub_branch").done(function(branchs){
    			// 填充数据    所有货物/所有网点/当前网点内部网点编号
    			dsCustomer.dataList(BizUtils.filterByInnerCode(custoemrs, branchs, innerCode));
    		});
    	});
        
		// 展示jslet控件效果
		Utils.autoPageSize(45);
		jslet.ui.install(null, function() {
			parent.globalModule.pageDone(menuId);
		});		
	}
	
	var mainBoCode = DataSet.mainBoCode,
		mainBoMeta = DataSet.mainBoMeta,
		importFields = DataSet.importFields
		allHeaderFields = DataSet.allHeaderFields;
	
	// 取得各个数据集
	var dsImportMapper = DataSet.dsImportMapper,
		dsImportHeader = DataSet.dsImportHeader;
	
	var submitTemplateUrl = '/cl-restapi/dataimport/save.do'; 
	var findImportHeaderUrl = '/cl-restapi/dataimport/findimportheader.do'; 
	
	// 查询模板字段
	dsImportHeader.queryUrl('/cl-restapi/dataimport/fieldcodes/find.do');
	dsImportHeader.query({'boCode': mainBoCode}).done(function(result){
	});
	
	/**
	 * 查询模板
	 */
	function queryTemplate(fldValue) {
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
		dsImportTemplate.query(critera).done(function(result){
			// 1. 如果查询结果为空，就跳出
			if(!result || !result.main){
				return;
			}
			
			// 2. 设置表头数据集(默认是所有字段)
			dsImportHeader.dataList(null);
			dsImportHeader.dataList(allHeaderFields);
			
			
			//3.根据系统原始项目进行重新排序
			var templateData = result.main[0].importMapper;
			var allImportFields = DataSet.allImportFields;
			var templateDatas = [];
			var controlLackLine = true;//控制系统原始项目缺少行
			
			for(var i=0;i<allImportFields.length;i++){
				for(var j=0;j<templateData.length;j++){
					if(allImportFields[i].fieldCode ==  templateData[j].fieldCode){
						templateDatas.push(templateData[j]);
						controlLackLine = false;
					}
				}
				if(templateData.length > 0 && controlLackLine){
					templateDatas.push(allImportFields[i]);
				}
				controlLackLine = true;
			}
			
			// 4. 重新给数据集赋值
			dsImportMapper.dataList(null);
			dsImportMapper.dataList(templateDatas);
			
			//**************************************lance.lin2015-10-19
			//当用户发生改变时显示为以前保存模板的字段名称（这里显示不是业务对象所配置的值）
			if(fldValue){
				var arrHeaders = [];
				var headerName = null;
				for(var i = 0, len = templateData.length; i < len; i++) {
					headerName = templateData[i].importHeader
					if(headerName){
						arrHeaders.push({headerName: headerName});
					}
				}
				dsImportHeader.dataList(arrHeaders);
			}
			//**************************************
			
			jslet('#importTemplateDiv').renderAll();//刷新页面的列表
			
			// 5. 记录为空就重新创建template
			if(dsImportMapper.recordCount() === 0) {
				createNewTemplate(critera);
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
	// TODO.这个获取所有字段的列名需要修改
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
	
	//要提交的模板
	var submitTemplateData = [];
	
	//文件上传
	Clui.createCusUpload({
		url: findImportHeaderUrl,
		filters : [
			{title : 'Excel files', extensions : 'xls,xlsx,csv'}
		],
		chunk_size: '11mb',
		isImportFile: true,
		limits: 100,
		//初始化的时候，绑定事件
		init:{
			FileUploaded: function(up,file,result){
				//上传成功回调函数
				// 1. 获得excel文件中的列数据
				var data = $.parseJSON(result.response);
				// 2. 列头转换为数组
				if(!data || data.length <= 0){
					Clui.show('文件内容为空，请确认后再上传。');
					return;
				}
				var excelColumns = [];
				data.forEach(function(item, index){
					excelColumns.push(item.headerName);
				})
				
				dsImportMapper.dataList(DataSet.allImportFields);//重新给模板数据集赋值
				
				// 3. 如果列没有出现在导入文件中，就将dsImportMapper数据集的importHeader设置为空
				dsImportMapper.iterate(function(){
					var fieldCode = this.getFieldValue('fieldCode');
					var fieldName = DataSet.dsImportFields.lookup('fieldCode',fieldCode,'fieldName');//转换系统原始项目中文名
					// 4. 字段能匹配就设置字段名称，不能匹配就设置为空
					if($.inArray(fieldName, excelColumns) < 0){
						this.setFieldValue('importHeader', '');
					}else{
						this.setFieldValue('importHeader', fieldName);
					}
				});
				dsImportHeader.dataList(data);//客户模版导入项目的下拉框为导入模版的列头lance.lin2015-10-19
				jslet('#importTemplateDiv').renderAll();//刷新页面的列表
			}
			
		}
	});
	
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
			dsImportMapper.confirm();//为了防止清空最后一行时出现错误
			var importMapperData = dsImportMapper.dataList();
			// 1. 如果模板字段为空，就提示用户
			if(!importMapperData || importMapperData.length <= 0){
				Clui.show('模板配置异常，请联系管理员。');
				return;
			}
			// 2. 将要提交的模板对象清空
			submitTemplateData = [];
			var repeatColumn = {};//标记重复列
			var isRepeatColumn = false;//标记重复列
			// 3. 获得匹配的列
			for (var i = 0, count = importMapperData.length; i < count; i++) {
				var templateItem = importMapperData[i];
				if(templateItem.importHeader && templateItem.importHeader !== ''){
					var rowdata = {'tenantId': tenantId, 'importHeader': templateItem.importHeader, 'fieldCode': templateItem.fieldCode, 'boCode': mainBoCode};
					submitTemplateData.push(rowdata);
				}
				// 4. 如果repeatColumn没有改字段就添加，如果有就表示重复列
				if(!repeatColumn[templateItem.importHeader]){
					repeatColumn[templateItem.importHeader] = templateItem.importHeader;
				}else{
					isRepeatColumn = true;
				}
			}
			if(isRepeatColumn){
				Clui.show('存在重复的列。');
				return false;
			}
			
			// 4. 设置excel中的列，有可能只有五列
			dsImportTemplate.setFieldValue('importMapper',submitTemplateData);
			//光标回位到第一行为了防止清空最后一行时出现错误
			if(dsImportMapper.recno() >= submitTemplateData.length) {
				dsImportMapper.last();	
			}
			if(dsImportTemplate.confirm()){
				dsImportTemplate.selectAll(true);
				dsImportTemplate.submitSelected(submitTemplateUrl).done(function(){
					jslet('#importTemplateDiv').renderAll();//刷新页面的列表
					Clui.show('保存成功!');
				});
			}
		}
		
		if(errMsg){
			Clui.confirm(errMsg,function(){
				innerSubmit();
			});
		}else{
			innerSubmit();
		}			
		
	}
	
	
	//事件组
	var events = {
		//提交模版
		submitTemplate :submitTemplate,
		 
	}
	
	var actions =  [
	        		{selector: '#btnSubmit', evt:'click', func:events.submitTemplate, actionCode: 'import'},
	        		{selector: '#btnQueUplDialog', evt:'click', func:events.showQueUplDialg, actionCode: 'import'},
	        	];
	 BizUtils.createAction('order_import', actions);
});