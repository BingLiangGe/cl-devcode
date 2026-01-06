define(function(require,exports,module){
	//引入jslet包
	var jslet = require("jslet-ui"),
		  fldCfg=[],// 定义dataset结构对象
		  Cache = require("bizcommon").bizcache;//引入缓存包
	
	var Utils = require('common').utils;
	
	var user = Utils.getUser();
	
	//当前登录的用户信息
	var branchCode = user.branchCode,
		innerCode = user.innerCode;
	
	var DataSet = {};
	
	// 使用网点
	rebranchfldCfg = [
              { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : true},
              { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
              { name: 'branchName ', type: 'S', length: 12, label: '网点名称',visible : true}         
     ];
	DataSet.rebranchDs = jslet.data.createDataset('rebranchDs', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});  
   	Cache.queryData("pub_branch").done(
   	function(data){
   		if(data){							
       		DataSet.rebranchDs.dataList(data);  
       		DataSet.rebranchDs.fixedFilter('like([innerCode], "' + innerCode + '%") && [branchCode] != "' + branchCode + '"');
       		DataSet.rebranchDs.filtered(true);
       	}
   	});
   	// pub_material 物料名称
	var materialFldCfg=[
	      { name: 'materialId', type: 'N', length: 11, label: '物料ID',visible:false},
	      { name: 'materialCode', type: 'S', length: 10, label: '物料编号'},
          { name: 'materialName', type: 'S', length: 10, label: '物料名称'},
          { name: 'state', type: 'N', length: 10, label: '物料名称',visible:false}
	];
	DataSet.dsMaterial = jslet.data.createDataset('dsMaterial',materialFldCfg, {keyField: 'materialId',codeField: 'materialName', nameField: 'materialName',  autoRefreshHostDataset: true});
	
	Cache.queryData("pub_material").done(function(data){
		DataSet.dsMaterial.dataList(data);
		DataSet.dsMaterial.fixedFilter('[state]=="'+1+'"');
		DataSet.dsMaterial.filtered(true);
	});
	
	//定义表头属性
	fldCfg = [
	     { name: 'releaseNo',type : 'S',length : 10,displayWidth : 10,label : '序号', readOnly:true, required: true},
	     { name: 'releaseDate',type : 'D',length : 15,displayFormat:'yyyy-MM-dd',label : '发放日期',required:true}, 	    
	     { name: 'materialId', type : 'S',label : '物料名称',displayWidth : 15,length : 10,lookup:{dataset:"dsMaterial"}, editControl:' {"type": "DBAutoComplete"}', required: true},
		 { name: 'useofBranch', type: 'S', length: 10,label: '使用网点',displayWidth: 15,lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}, required: true},
	     { name: 'packs', type: 'S',length : 10,displayWidth : 10,label: '包装数'},
	     { name: 'quantity', type: 'S', length: 15, label: '实际数量', displayWidth: 15, required: true},
	     { name: 'needReceive', type: 'S', length: 15, label: '应收款', displayWidth: 15},
	     { name: 'receiveState', type: 'B', length: 15, label: '收款状态', displayWidth: 5,trueValue:1,falseValue:0},
	     { name: 'startNo', type: 'S', length: 50, label: '起始单号', displayWidth: 10, regularExpr:/^\D*\d+$/, regularMessage:'起始单号只能是字母开头数字结尾或者纯数字'},
	     { name: 'endNo', type: 'S', length: 50, label: '终止单号', displayWidth: 10, regularExpr:/^\D*\d+$/, regularMessage:'终止单号只能是字母开头数字结尾或者纯数字'},
	     { name: 'remark', type: 'S', length: 50, label: '备注', displayWidth: 10},
	     { name: 'checkExisting', type: 'B', length: 15, label: '检查是否入库', displayWidth: 10,trueValue:1,falseValue:0},
	     { name: 'operator', type: 'S', length: 50, label: '操作人', displayWidth: 10},
	     { name: 'operateBranch', type: 'S', length: 50, label: '操作网点', displayWidth: 10},
	     { name: 'operateTime', type: 'S', length: 50, label: '操作时间', displayWidth: 10}
	];
	// 创建表的数据集
	DataSet.dsMaterialRelease = jslet.data.createDataset('dsMaterialRelease', fldCfg);
	
	module.exports = DataSet;
			
});
