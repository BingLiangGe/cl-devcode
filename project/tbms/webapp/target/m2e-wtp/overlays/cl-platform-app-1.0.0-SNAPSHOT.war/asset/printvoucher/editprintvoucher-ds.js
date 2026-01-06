/**
 * Title: 打印创建
 * Author: vincent.deng
 * Date: 2015-03-31
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui");
	var Cache=require("bizcommon").bizcache;
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	// 定义数据集对象
	var DataSet = {};
	
	var fldCfg=[
            { name: 'printSheetId', type: 'N', length: 11, label: 'ID',visible : false},
            { name: 'productCode', type: 'S', length: 12, label: '产品代码',visible : false},
            { name: 'printSheetName', type: 'S', length: 12, label: '打印类型'},
            { name: 'businessType', type: 'N', length: 5, label: '编号',visible : false}
          ];
 	
 	DataSet.dsPrintSetting = jslet.data.createDataset('dsPrintSetting',fldCfg, 
 			{keyField: 'businessType',codeField: 'printSheetName', nameField: 'printSheetName', 
 			 autoRefreshHostDataset: true});
 	
 	Cache.queryData("bo_printsheet").done(function(data){
     	if(data){
     		DataSet.dsPrintSetting.dataList(data);
     		//DataSet.dsPrintSetting.fixedFilter('[productCode]=="' + user.productCode + '"');
     		DataSet.dsPrintSetting.filtered(true);
     	}else{
     	}
     });
	
	fldCfg = [
  		{ name: 'tenantId', type: 'N', length: 50, label: '租户ID', displayWidth: 5,visible: false},
  		{ name: 'tenantCode', type: 'S', length: 50, label: '租户代号', displayWidth: 5},
  		{ name: 'tenantName', type: 'S', length: 50, label: '租户', displayWidth: 15},
  	];
  	DataSet.tenantDs = jslet.data.createDataset('tenantDs', fldCfg, {keyField: 'tenantId', codeField: 'tenantName', nameField: 'tenantName', autoRefreshHostDataset:true});
	
	//定义表头属性(主表格)
	fldCfg = [
	     { name: 'fieldCode', type: 'S'},
	     { name: 'boCode', type: 'S'},
	     { name: 'width', type: 'N'},
	     { name: 'height', type: 'N'},
	     { name: 'coordinateX', type: 'N'},
	     { name: 'coordinateY', type: 'N'},
	     { name: 'type', type: 'N', defaultValue:1}
	];
	// 创建表的数据集
	DataSet.dsTempalteDetail = new jslet.data.createDataset('templateDetail', fldCfg);
	
    //定义表头属性(主表格)
	var fldCfg = [
	     { name: 'tenantId', type: 'N', length: 50, label: '租户', displayWidth: 20, lookup: {dataset:"tenantDs"},required:true},
	     { name: 'branchCode', type: 'S', label: '所属网点', displayWidth: 7,lookup: {dataset:"pub_branch"}},
	     { name: 'branchType', type: 'N', label: '所属网点类型', displayWidth: 7},
	     { name: 'orderType', type: 'S', label: '面单类型', displayWidth: 5, lookup:{dataset:"dsPrintSetting"},required:true,disabled:true},//defaultValue: '2',
	     { name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 12, editControl:'DBTextArea'},
	     { name: 'templetFieldsList', type: 'V', subDataset: 'templateDetail'},
	     { name: 'templateName', type: 'S', label: '模板名称', displayWidth: 10},
	     { name: 'pageHeight', type: 'N', label: '页宽', length: 10,required:true},
	     { name: 'pageWidth', type: 'N', label: '页高', length: 10,required:true},
	     { name: 'rows', type: 'N', label: '行数', length: 10,required:true,defaultValue:1},
	     { name: 'columns', type: 'N', label: '列数', length: 10,required:true,defaultValue:1},
	     { name: 'rowSpace', type: 'N', label: '行间距', length: 10,required:true,defaultValue:1},
	     { name: 'columnSpace', type: 'N', label: '列间距', length: 10,required:true,defaultValue:1},
	     { name: 'topMargin', type: 'N', label: '上边距', length: 10,required:true,defaultValue:1},
	     { name: 'leftMargin', type: 'N', label: '左边距', length: 10,required:true,defaultValue:1},
	     { name: 'bWidth', type: 'N', label: '子单宽', length: 10,required:true,defaultValue:300},
	     { name: 'bHeight', type: 'N', label: '子单高', length: 10,required:true,defaultValue:200},
	     { name: 'isLabel', type: 'N', label: '是否标签打印', length: 10,required:true,defaultValue:0},
	     { name: 'isdefault', type: 'B', label: '默认模板', displayWidth: 5, trueValue:1, falseValue:0,defaultValue:0},
	     { name: 'backimageNameUrl', type: 'S', length: 100, label: '模板url', displayWidth: 10}
	];
	// 创建表的数据集
	DataSet.dsTempalte = new jslet.data.createDataset('dsTempalte', fldCfg);
	
	fldCfg = [
			  { name: 'businessType', type: 'N', label: '属性'},
			  { name: 'boCode', type: 'S', label: ''},//defaultValue: '2',
			  { name: 'fieldcode', type: 'S', length: 10},
			  { name: 'fieldName', type: 'S', length: 10},			
			  {name: 'tabindex', type: 'N', length: 10},
			  {name: 'lookupsource', type: 'S', length: 10}			  
	];
	DataSet.dsTemplateInfo = new jslet.data.createDataset('templateInfo', fldCfg);
	
	DataSet.dsTempalte.recordClass('com.chenlai.cloud.paas.printvoucher.Templet');
	DataSet.dsTempalteDetail.recordClass('com.chenlai.cloud.paas.printvoucher.TempletFields');
	
	var tplnameFldCfg = [
	      { name: 'templateName', type: 'S', label: '模板名称', lookup:{dataset: 'tplnameClone'},required:true}
	];
	
	DataSet.dsTplname = jslet.data.createDataset('tplname',tplnameFldCfg,{keyField: 'templateName', codeField: 'templateName', nameField: 'templateName'});
	DataSet.dsTplname.autoRefreshHostDataset(true);

	DataSet.dsTplnameClone = DataSet.dsTplname.clone('tplnameClone');
	DataSet.dsTplnameClone.autoRefreshHostDataset(true);
	
	module.exports = DataSet;
});