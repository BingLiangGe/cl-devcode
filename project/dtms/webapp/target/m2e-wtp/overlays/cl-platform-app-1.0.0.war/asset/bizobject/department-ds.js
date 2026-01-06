/**
 * Title: 部门（网点）
 * Author: wolf.lang
 * Date: 2015-04-24
 * */
define(function(require,exports,module){
	var jslet = require("jslet-ui"),
	    fldCfg=[],// 定义dataset结构对象
	    DataSet = {};// 定义数据集对象
	
	var Cache = require("common").bizcache,
	Synchronizer = require("common").synchronizer;
	
	// 加载同步器
    synchronizer = new Synchronizer(2);
    
	//当前登录的用户信息
	var userCode = sessionStorage.getItem('userCode'),
		tenantId = sessionStorage.getItem('tenantId'),
		branchCode = sessionStorage.getItem('branchCode'),
		innerCode = sessionStorage.getItem('innerCode');
	
	//定义网点数据集
	var branchFldCfg=[
	          { name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
	          { name: 'innerCode', type: 'S', length: 10, label: '内部编码',visible : false},
	          { name: 'branchName', type: 'S', length: 10, label: '网点名称',visible : true}
	    ];
	DataSet.branchDs = jslet.data.createDataset('branchDs',branchFldCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', 
			 autoRefreshHostDataset: true});
	Cache.queryData("pub_branch").done(function(data){
    	if(data){
    		DataSet.branchDs.dataList(data);
    		DataSet.branchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
			DataSet.branchDs.filtered(true);
			//查询条件，所属网点默认为当前登陆网点
			DataSet.criteriaDs.setFieldValue("branchCode",branchCode);
    	}
    	synchronizer.endTask();
    });
	
	//定义部门数据集
	var deptFldCfg=[
	          { name: 'deptId', type: 'S', length: 10, label: '部门Id',visible : false},    
	          { name: 'tenantId', type: 'S', length: 10, label: '租户Id',visible : false},    
	          { name: 'parentId', type: 'S', length: 10, label: '父部门Id',visible : false},    
	          { name: 'branchCode', type: 'S', length: 10, label: '所属网点',visible : false},    
	          { name: 'deptCode', type: 'S', length: 10, label: '部门编码',visible : true},
	          { name: 'deptName', type: 'S', length: 10, label: '部门名称',visible : true}
	    ];
	DataSet.deptDs = jslet.data.createDataset('deptDs',deptFldCfg,
			{keyField: 'deptId',codeField: 'deptId', nameField: 'deptName',parentField:'parentId', 
	     autoRefreshHostDataset: true});
	//获取所属网点的下拉值
	Cache.queryData("pub_department").done(function(data){
    	if(data){
    		DataSet.deptDs.dataList(data);
    		DataSet.deptDs.fixedFilter('[tenantId] == "'+ tenantId +'"');
			DataSet.deptDs.filtered(true);
    	}
    	synchronizer.endTask();
    });
	
	//定义部门数据集(用于查询)
	deptFldCfg=[
	          { name: 'deptId', type: 'S', length: 10, label: '部门Id',visible : false},    
	          { name: 'branchCode', type: 'S', length: 30, label: '网点编号',visible : false},  
	          { name: 'tenantId', type: 'S', length: 10, label: '租户Id',visible : false},    
	          { name: 'parentId', type: 'S', length: 10, label: '父部门Id',visible : false},    
	          { name: 'deptCode', type: 'S', length: 10, label: '部门编号',visible : true},
	          { name: 'deptName', type: 'S', length: 10, label: '部门名称',visible : true}
	    ];
	
	DataSet.deptQueryDs = jslet.data.createDataset('deptQueryDs',deptFldCfg,
			{keyField: 'deptName',codeField: 'deptName', nameField: 'deptName',parentField:'parentId', 
	     autoRefreshHostDataset: true});

	//用于查询部门编号
	DataSet.deptCodeQueryDs = jslet.data.createDataset('deptCodeQueryDs',deptFldCfg,
			{keyField: 'deptCode',codeField: 'deptCode', nameField: 'deptCode',parentField:'parentId', 
	     autoRefreshHostDataset: true});
	Cache.queryData("pub_department").done(function(data){
   	if(data){
   		DataSet.deptCodeQueryDs.dataList(data);   		
   		DataSet.deptCodeQueryDs.fixedFilter('[tenantId] == "'+tenantId+'"');
		DataSet.deptCodeQueryDs.filtered(true);
   	}
    	synchronizer.endTask();
    });

	//定义负责人数据集
	var userFldCfg=[
	          { name: 'staffId', type: 'S', length: 10, label: '部门Id',visible : false},    
	          { name: 'tenantId', type: 'S', length: 10, label: '租户Id',visible : false},    
	          { name: 'branchCode', type: 'S', length: 10, label: '所属网点',visible : false},    
	          { name: 'staffCode', type: 'S', length: 10, label: '部门编码',visible : true},
	          { name: 'staffName', type: 'S', length: 10, label: '部门名称',visible : true}
	    ];
	DataSet.staffDs = jslet.data.createDataset('staffDs',userFldCfg,
			{keyField: 'staffName',codeField: 'staffName', nameField: 'staffName',
	     autoRefreshHostDataset: true});
	//获取所属网点的下拉值
	Cache.queryData("pub_staff").done(function(data){
    	if(data){
    		DataSet.staffDs.dataList(data);
    		DataSet.staffDs.fixedFilter('[tenantId] == "'+ tenantId +'"');
			DataSet.staffDs.filtered(true);
    	}
    	synchronizer.endTask();
    });
	//客户查询
	fld = [
	       { name: 'deptCode',type:'S',length: 60,label:'部门编号',lookup:{"dataset":"deptCodeQueryDs"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetDeptCodeFilterField"}},
	       { name: 'deptName',type: 'S',length: 60, label: '部门名称',lookup:{"dataset":"deptQueryDs"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetDeptFilterField"}},
	       { name: 'branchCode', type: 'S', label: '所属网点', displayWidth: 10,lookup:{"dataset":"branchDs"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetBranchFilterField"}},
	];
	DataSet.criteriaDs = new jslet.data.createDataset('criteriaDs', fld);
	//DataSet.dsAreaLevel = jslet.data.createEnumDataset('dsAreaLevel','10:国家,15:大区,20:省\\直辖市\\自治区\\州(国外),25:片区,30:地级市\\自治州,40:区\\县,50:乡\\镇\\街道');
	//部门
	fldCfg =[
	       { name: 'deptId', type: 'N', length: 11, label: '部门ID', visible:false}, 
           { name: 'tenantId', type: 'N', length: 11, label: '租户ID', visible:false},
           { name: 'deptCode', type: 'S', length: 14, label: '部门编号', displayWidth:6, required:true},
           { name: 'deptName', type: 'S', length: 60, label: '部门名称', displayWidth:8, required:true},
           { name: 'branchCode', type: 'S', length: 30, label: '所属网点', lookup: {dataset:"branchDs"}, displayWidth:6, required:true},
           { name: 'tel', type: 'S', length: 60, label: '电话', displayWidth:10},
           { name: 'chief', type: 'S', length: 10, label: '部门负责人', displayWidth:6, lookup: {dataset:"staffDs"}, editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetStaffFilterField"}},
           { name: 'parentId', type: 'S', length: 60, label: '所属部门', lookup:{dataset:"deptDs"},readOnly:true, displayWidth:8},
           { name: 'remark', type: 'S', length: 10, label: '备注', displayWidth:10}
	];
	DataSet.deptTableDs = jslet.data.createDataset('deptTableDs',fldCfg,
			{keyField: 'deptId',codeField: 'deptCode', nameField: 'deptName',parentField:'parentId', 
	     autoRefreshHostDataset: true});
	
	module.exports = DataSet;
});