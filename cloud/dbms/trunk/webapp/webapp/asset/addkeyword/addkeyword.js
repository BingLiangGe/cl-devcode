/**
 * Title: goodspayment  
 * Author: arvin.yang
 * Date: 2015-08-21
 * 客户货款结算
 * */
define(function(require){
	
	// 引入所需要的第三方包
	var $ = require("$");
	var jslet = require("jslet-ui");
	var Clui = require("clui");
	var AreaDs =require("./area-ds");
	var DataSet = require("./addkeyword-ds");
	
	var ENI = require('common').ENI;
	var Utils = require("common").utils;
	
	var Cache = require("bizcommon").bizcache;
	var BizCommonUtils = require("bizcommon").bizutils;
	
	var addKeywordDs = DataSet.addKeywordDs;
	var criteriaDs  = DataSet.criteriaDs;
	var templateDs = DataSet.templateDs;
	var menuId = Utils.request('menuId');
	//默认查询条件
	criteriaDs.insertRecord();

	var events = {
		/**
		 * 查询
		 */
		doQuery: function(){
			//判断查询条件是否合法
			if(criteriaDs.confirm()) {	
				//查询
				addKeywordDs.query(criteriaDs.getRecord());
			}
		},
		/**
		 * 清除
		 */
		doCancel: function(){
			criteriaDs.cancel();
			//默认查询条件
			criteriaDs.insertRecord();
		},
		doNew: function(){
			addKeywordDs.appendRecord();
		},
		
		doDelete: function(){
			var records = addKeywordDs.selectedRecords();
			if(!records || records.length < 1 ){
				Clui.alert("请选择需要删除的记录",null,"error");
				return false;
			}
			Clui.confirm("确认删除选择的记录？",function(){
				addKeywordDs.deleteSelected();	
			});
		},
		/**
		 *保存
		 */
		doSubmit: function(){
			addKeywordDs.submit().done(function(data){
				if(data){
					Clui.alert("保存数据成功.");
				}
			})
		},
		doImport: function(){
			showQueUplDialg();
		},
		doDown: function(){
			var fileName = '地址分拣模板.xlsx' ,data = templateDs.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		/**
		 * 导出
		 */
		dataExport: function(){
			var rows = addKeywordDs.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '地址分拣.xlsx' ,data = addKeywordDs.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		doReplace: function(){
			var records = addKeywordDs.selectedRecords();
			if(!records || records.length < 1 ){
				Clui.alert("请选择需要替换的记录.",null,"error");
				return false;
			}
			var branchCode = DataSet.editDs.getFieldValue('branchCode');
			var destinationCode = DataSet.editDs.getFieldValue('destinationCode');
			if(branchCode || destinationCode){
				//循环替换网点
				addKeywordDs.iterate(function(){
					var isSelected = this.selected();
					if(isSelected){
						if(branchCode){
							this.setFieldValue("branchCode",branchCode);
						}
						if(destinationCode){
							this.setFieldValue("destinationCode",destinationCode);
						}
						this.confirm();
					}
				});
			}else{
				Clui.alert("请选择目的地或网点.",null,"error");
			}
		}
	};
	
	
	/**
	 * 用户导入关键字，省、市、区、网点、目的地 通过名称找到编号
	 */
	var MatcheFun = function(dataSet){
		var dataList = dataSet.dataList();
		var codeField = dataSet.codeField();
		var nameField = dataSet.nameField();
		//已匹配的数据，不用重复去dataList中获取,提高效率
		var store = {};
		for(var i = 0, len = dataList.length ; i < len ; i++){
			var row = dataList[i];
			var name = row[nameField];
			var code = row[codeField];
			store[name] = code;
		}
		this.mache = function(matcheValue){
			if(matcheValue == null || matcheValue == ""){
				return null;
			}
			return store[matcheValue];
		}
		return this;
	}  
	
	
	var ProvinceMatch, CityMatch,DistrictMatch,BranchMatch,DestMatch;
	
	//文件上传
	Clui.createCusUpload({
		browse_button:'uploader',
		url: '/cl-restapi/addkeyword/importfile.do?bocode=d_add_keyword',
		filters : [
			{title : 'Excel files', extensions : 'xls,xlsx,csv'}
		],
		browse_button: 'btnImport',
		isImportFile: true,
		limits: 100,
		multipart_params: {},
		//初始化的时候，绑定事件
		init: {
			FilesAdded:function(){
				$('body').showLoading();
			},
			Error: function() {
				$('body').hideLoading();
			},
			FileUploaded:function(up, file, result){
				$('body').hideLoading();
				//上传成功回调函数
				var data = $.parseJSON(result.response);
				 
				if(ProvinceMatch == null){
					ProvinceMatch  = new MatcheFun(AreaDs.provinceDs);
				}
				if(CityMatch == null){
					CityMatch  = new MatcheFun(AreaDs.cityDs);
				}
				if(DistrictMatch == null){
					DistrictMatch  = new MatcheFun(AreaDs.districtDs);
				}
				
				if(BranchMatch == null){
					BranchMatch  = new MatcheFun(DataSet.branchDs);
				}
				if(DestMatch == null){
					DestMatch  = new MatcheFun(DataSet.destinationDs );
				}
				//1. 如果上传有异常就提示用户
				if(data && data.errorCode){
					Clui.alert(data.errorMessage, null, "error");
					//2. 如果没异常就添加在dataset中
				}else if(data.length > 0){
					var results = [];
					for (var i = 0, count = data.length; i < count; i++) {
						var row = data[i];
						var result = {};
						result.provinceCode = ProvinceMatch.mache(row.provinceCode);
						result.cityCode = CityMatch.mache(row.cityCode);
						result.districtCode = DistrictMatch.mache(row.districtCode);
						result.branchCode = BranchMatch.mache(row.branchCode);
						result.destinationCode = DestMatch.mache(row.destinationCode);
						result.keyword1 = row.keyword1;
						result.keyword2 = row.keyword2;
						result.keyword3 = row.keyword3;
						result.keyword4 = row.keyword4;
						results.push(result);
					}
					addKeywordDs.batchAppendRecords(results,false);
				}
			}
		}
	});
	
	
	// 添加事件规则
    var rule = {
    	condition: '[provinceCode]',
    	rules: [
    	    {field: "cityCode", lookup: {fixedFilter: "[parentAreaCode] == '${provinceCode}'"}}
    	]
    };
    
    var rule1 = {
    	condition: '![provinceCode]',
		rules:[
			{field: "cityCode",lookup: {fixedFilter: "1"}}
		]
	};
    
    var rule2 = {
    	condition: '[cityCode]',
    	rules: [
    	    {field: "districtCode", lookup: {fixedFilter: "[parentAreaCode] == '${cityCode}'"}}
    	]
    };
    
    var rule3 = {
    	condition: '![cityCode]',
		rules:[
			{field: "districtCode",lookup: {fixedFilter: "1"}}
		]
	};
    addKeywordDs.contextRules([rule,rule1,rule2,rule3]);
    addKeywordDs.enableContextRule();

    /**
	 * 省市联动处理
	 */
	var fieldChange= function(dataDs,fldName, fldValue) {
		if(fldName == "provinceCode"){
			if(fldValue){
    			AreaDs.criteriaCityDs.fixedFilter('[parentAreaCode] == "'+fldValue+'"');
    			AreaDs.criteriaCityDs.filtered(true);
    		}else{
    			AreaDs.criteriaCityDs.fixedFilter('0');
    			AreaDs.criteriaCityDs.filtered(true);    	
    		}
			dataDs.setFieldValue("cityCode",null);
			dataDs.setFieldValue("districtCode",null);
		}else if(fldName == "cityCode"){
    		if(fldValue){
    			AreaDs.criteriaDistrictDs.fixedFilter('[parentAreaCode] == "'+fldValue+'"');
    			AreaDs.criteriaDistrictDs.filtered(true);		
    		}else{
    			AreaDs.criteriaDistrictDs.fixedFilter('0');
    			AreaDs.criteriaDistrictDs.filtered(true);
    		}
    		dataDs.setFieldValue("districtCode",null);
		}
	}
	
	//省市区级联
	criteriaDs.onFieldChange( function(fldName, fldValue){
		fieldChange(criteriaDs,fldName, fldValue);
	});
	
  
	
	var actions =  [
		{selector: '#btnQuery', evt:'click', func:events.doQuery, actionCode: 'query'},
		{selector: '#btnClear', evt:'click', func:events.doCancel, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.dataExport, actionCode: 'query'},
		{selector: '#btnImport', evt:'click', func: null, actionCode: 'edit'},
		{selector: '#btnDown', evt:'click', func:events.doDown, actionCode: 'edit'},
		
		{selector: '#btnNew', evt:'click', func:events.doNew, actionCode: 'edit'},
		{selector: '#btnUpdate', evt:'click', func:events.doUpate, actionCode: 'edit'},
		{selector: '#btnDelete', evt:'click', func:events.doDelete, actionCode: 'edit'},
		{selector: '#btnSave', evt:'click', func:events.doSubmit, actionCode: 'edit'},
		{selector: '#btnReplace', evt:'click', func:events.doReplace, actionCode: 'edit'}
		
	];
	Utils.autoPageSize(110);
	BizCommonUtils.createAction('d_add_keyword', actions);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});
