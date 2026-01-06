/**
 * Title: goodspayment-ds  
 * Author: arvin.yang
 * Date: 2015-08-21
 * 客户货款结算功能   页面数据模型
 * */
define(function(require,exports,module){
	// 引入jslet包
	var Cache = require("common").bizcache;
	
	var DataSet = {};
	
	// 所属网点下拉框
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 11, displayWidth:10},
	                   { name: 'branchName', type: 'S', length: 60, displayWidth:10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	//所属仓库
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			DataSet.branchDs.dataList(data);
		}
	});
	
	// 定义目的地数据集 
	var destinationfldCfg = [
           { name: 'destinationCode ',  type: 'S', length: 5, label: '目的地编码',visible : true},
           { name: 'destinationName ', type: 'S', length: 5, label: '目的地名称',visible : true},
         ];
	DataSet.destinationDs = jslet.data.createDataset('destinationDs', destinationfldCfg,{keyField  : 'destinationCode',codeField : 'destinationName',nameField : 'destinationName',autoRefreshHostDataset: true});
	//目的地
	Cache.queryData("pub_destination").done(function(data){
		if(data){
    		DataSet.destinationDs.dataList(data);
    	}
	});
	

	
	// 网点搜索
	window.doGetBranchFilterField = function(lkds, inputValue) {
		var reg=/^[0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'destinationCode';
        }  else{
        	return 'destinationName';
        }
	}
	
	window.doGetDestFilterField = function(lkds, inputValue) {
		var reg=/^[0-9]+$/;    
        if(reg.test(inputValue)){    
        	return 'branchCode';
        }  else{
        	return 'branchName';
        }
	}
	
	var dsFldCfg = [
		{ name:'keyId', type:'N', label:'关键字ID', displayWidth:10,visible: false,readOnly:true},
		{ name:'tenantId', type:'N', label:'租户ID', displayWidth:10,visible: false,readOnly:true},
		{ name:'provinceCode', type:'S', label:'省份', displayWidth:10,lookupSource: "provinceDs"},
		{ name:'cityCode', type:'S', label:'城市', displayWidth:10,lookupSource: "cityDs"},
		{ name:'districtCode', type:'S', label:'区县', displayWidth:10,lookupSource: "districtDs"},
		{ name:'keyword1', type:'S', label:'一级关键字', displayWidth:10,required: true},
		{ name:'keyword2', type:'S', label:'二级关键字', displayWidth:10},
		{ name:'keyword3', type:'S', label:'三级关键字', displayWidth:10},
		{ name:'keyword4', type:'S', label:'四级关键字', displayWidth:10},
		{ name:'branchCode', type:'S', label:'网点名称', displayWidth:10,lookupSource: "branchDs",editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetBranchFilterField"}},
		{ name:'destinationCode', type:'S', label:'目的地', displayWidth:10,lookupSource: "destinationDs",editControl:{"type": "DBAutoComplete","onGetFilterField":"doGetDestFilterField"}}
	];
	DataSet.addKeywordDs = jslet.data.createDataset('addKeywordDs',dsFldCfg);
	DataSet.addKeywordDs.recordClass('com.chenlai.cloud.dms.addkeyword.entity.AddKeyword');
	DataSet.addKeywordDs.submitUrl('/cl-restapi/addkeyword/savelist.do');
	DataSet.addKeywordDs.queryUrl('/cl-restapi/addkeyword/querylist.do');
	
	// 查询条件
	DataSet.criteriaDs = DataSet.addKeywordDs.clone('criteriaDs',['provinceCode','cityCode','districtCode','keyword1','branchCode','destinationCode']);
	DataSet.criteriaDs.getField("keyword1").label("关键字").required(false);
	
	// 替换字段
	DataSet.editDs = DataSet.addKeywordDs.clone('editDs',['branchCode','destinationCode']);
	
	// 模板下载
	DataSet.templateDs = DataSet.addKeywordDs.clone('templateDs',['provinceCode','cityCode','districtCode','keyword1','keyword2','keyword3','keyword4','branchCode','destinationCode']);
	
	
	//表格配置
	addKeywordTblCfg = {type:'DBTable',dataset:'addKeywordDs',hasSelectCol:true,readOnly:false, hasSeqCol: true,hasSelectCol:true, onlySpecifiedCol: false};
	
	module.exports = DataSet;
});