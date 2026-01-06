define(function(require,exports,module){
	//引入jslet包
	var jslet = require("jslet-ui"),
		  fldCfg=[],
		  Utils = require("common").utils;
		  Cache = require("bizcommon").bizcache;
	
	
	var user = Utils.getUser();
	
	//当前登录的用户信息
	var userCode = user.userCode,
		tenantId = user.tenantId,
		branchCode = user.branchCode,
		innerCode = user.innerCode;
	
	// 加载同步器
    var DataSet = {};
	//下拉数据
	DataSet.dsreceiveState = jslet.data.createEnumDataset('receiveState','0:未收款,1:已收款');
	//下拉数据
	DataSet.dsreceiveState1 = jslet.data.createEnumDataset('receiveState1','false:未收款,true:已收款');
	
	//检查是否入库
	DataSet.enterStockState = jslet.data.createEnumDataset('enterStockState','false:未入库,true:已入库');
	// 使用网点
	rebranchfldCfg = [
	                  { name: 'branchCode ',  type: 'S', length: 12, label: '网点编码',visible : true},
	                  { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
	                  { name: 'branchName ', type: 'S', length: 12, label: '网点名称',visible : true}         
	                ];
	DataSet.rebranchDs = jslet.data.createDataset('rebranchDs', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});
	DataSet.operatorbranchDs = jslet.data.createDataset('operatorbranchDs', rebranchfldCfg,{keyField  : 'branchCode',codeField : 'branchName',nameField : 'branchName',autoRefreshHostDataset: true});         
	Cache.queryData("pub_branch").done(
	       	function(data){
	       		if(data){							
	           		DataSet.rebranchDs.dataList(data);   	
	           		DataSet.operatorbranchDs.dataList(data);   	
	           		DataSet.operatorbranchDs.fixedFilter('[branchCode] =="' + settlementCenter + '"');
	           		DataSet.rebranchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
	           		DataSet.operatorbranchDs.filtered(true);
	           		DataSet.rebranchDs.filtered(true);
	           	}
	       	});
     // pub_material 物料名称
	var materialFldCfg=[
	      { name: 'materialId', type: 'N', length: 11, label: '物料ID',visible:false},
          { name: 'materialName', type: 'S', length: 10, label: '物料名称'},
	];
	DataSet.dsMaterial = jslet.data.createDataset('dsMaterial',materialFldCfg, {keyField: 'materialId',codeField: 'materialName', nameField: 'materialName',  autoRefreshHostDataset: true});
	
	Cache.queryData("pub_material").done(function(data){
		DataSet.dsMaterial.dataList(data);
	});
	
	//操作人
	var userFldCfg=[{ name: 'userId', type: 'S', length: 10, label: '网点编码',visible : false},
			          { name: 'userName', type: 'S', length: 15, label: '网点名称',visible : true}
			          ];
	DataSet.dsUser = jslet.data.createDataset('dsUser',userFldCfg,{keyField: 'userId',codeField: 'userName', nameField: 'userName',  autoRefreshHostDataset: true});
    Cache.queryData('pub_user').done(function(data){
	    	if(data){
	    		DataSet.dsUser.dataList(data);
	    	}
	    })
	
	//定义查询列的表头属性
	fldCfg = [
	     { name: 'releaseNo', type: 'S', length: 5000, label: '单号', displayWidth: 10, editControl:'DBTextArea'},
	     { name: 'materialId', type : 'S',label : '物料名称',displayWidth : 15,length : 10,lookup:{dataset:"dsMaterial"}, editControl:' {"type": "DBAutoComplete"}'},
		 { name: 'useofBranch', type: 'S', length: 10,label: '使用网点',displayWidth: 15,lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
	     { name: 'receiveState', type: 'N', length: 4,label: '收款状态',lookup: {dataset:"receiveState"}, nullText:'(空)',displayWidth: 6},
		 { name: 'operateBranch', type: 'S', length: 10,label: '操作网点',displayWidth: 15,lookup: {dataset:"operatorbranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
		 { name: 'operateTime', type: 'D', label: '操作时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth: 10, readOnly:false,valueStyle:1,required: true}
	];
	// 创建表的数据集
	DataSet.dsCriteria = jslet.data.createDataset('dsCriteria', fldCfg);
	
	//定义表头属性
	fldCfg = [
	     { name: 'releaseNo', type: 'S', length: 5000, label: '序号', displayWidth: 10, readOnly:true ,editControl:'DBTextArea',aggraded:true},
	     { name: 'releaseDate',type : 'D',length : 15,displayFormat:'yyyy-MM-dd hh:mm:ss',label : '发放日期',required:true}, 	    
	     { name: 'materialId', type : 'S',label : '物料名称',displayWidth : 15,length : 10,lookup:{dataset:"dsMaterial"}, editControl:' {"type": "DBAutoComplete"}', readOnly:true ,required: true},
		 { name: 'useofBranch', type: 'S', length: 10,label: '使用网点',readOnly:true ,displayWidth: 15,lookup: {dataset:"rebranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}, required: true},
	     { name: 'packs', type: 'N',length : 10,displayWidth : 10,label: '包装数',aggraded:true},
	     { name: 'quantity', type: 'N', length: 15, label: '实际数量', displayWidth: 15, required: true,aggraded:true},
	     { name: 'oldQuantity', type: 'S', length: 15, label: '实际数量', displayWidth: 15, visible:true},
	     { name: 'needReceive', type: 'N', length: 15, label: '应收款', displayWidth: 15,aggraded:true},
	     { name: 'receiveState', type: 'B', length: 15, label: '收款状态', displayWidth: 5,trueValue:1,falseValue:0, lookup:"receiveState1"},
	     { name: 'startNo', type: 'S', length: 50, label: '起始单号', displayWidth: 10, regularExpr:/^\D*\d+$/, regularMessage:'起始单号只能是字母开头数字结尾或者纯数字'},
	     { name: 'endNo', type: 'S', length: 50, label: '终止单号', displayWidth: 10, regularExpr:/^\D*\d+$/, regularMessage:'终止单号只能是字母开头数字结尾或者纯数字'},
	     { name: 'remark', type: 'S', length: 50, label: '备注', displayWidth: 10},
	     { name: 'checkExisting', type: 'B', length: 15, label: '检查是否入库', displayWidth: 10, trueValue:1,falseValue:0, lookup:"enterStockState"},
	     { name: 'operator', type: 'S', length: 50, label: '操作人', displayWidth: 10,lookupSource:"dsUser"},
		 { name: 'operateBranch', type: 'S', length: 10,label: '操作网点',displayWidth: 15,lookup: {dataset:"operatorbranchDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
	     { name: 'operateTime', type: 'D', length: 50, label: '操作时间', displayFormat:'yyyy-MM-dd hh:mm:ss',displayWidth: 20}
	];
	
	DataSet.dsMaterialRelease = jslet.data.createDataset('dsMaterialRelease', fldCfg);
	module.exports = DataSet;
			
});
