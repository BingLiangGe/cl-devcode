define(function(require,exports,module){
	
	//引入jslet包
	var jslet = require("jslet-ui"),
		fldCfg=[],
		Synchronizer = require("common").synchronizer,
		Cache = require("bizcommon").bizcache;
	var Utils = require('common').utils;
	
	var DataSet = {};
	DataSet.synchronizer = new Synchronizer(1);
	
	// 网点数据集
	var fldCfg = [
          { name: 'branchCode',  type: 'S', length: 30, label: '网点编号', displayWidth: 10},
          { name: 'branchName',  type: 'S', length: 30, label: '网点名称', displayWidth: 10}
    ];
	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField : 'branchCode',codeField : 'branchCode',nameField : 'branchName',autoRefreshHostDataset:true});
	
	
	//费用类型
	fldCfg=[
       { name: 'feeId', type: 'S', length: 5, label: '费用ID',visible : false},
       { name: 'feeName', type: 'S', length: 5, label: '费用名称',visible : true},
       { name: 'feeCode', type: 'S', length: 5, label: '费用名称',visible : false}
    ]
	//全部费用类型
	DataSet.feeDs = jslet.data.createDataset('feeDs',fldCfg, {keyField:'feeCode',codeField:'feeName',nameField:'feeName',autoRefreshHostDataset: true});
	Cache.queryData('d_pub_fee').done(function(data){
    	if(data){
    		DataSet.feeDs.dataList(data);
    		DataSet.synchronizer.endTask();
    	}
    });
	
	DataSet.accountTypeDs = jslet.data.createEnumDataset('accountTypeDs', {0:'常用费用账户',1:'代收货款账户'});
	
	fldCfg = [
	      {name: 'branchCode',  type : 'S',length : 30,label : '网点名称',lookup: {dataset: "branchDs"},editControl:{"onGetFilterField":"filterBranch"}},
	      {name: 'advancepayType', type: 'S', length: 30, label: '预付款类型',required: true, defaultValue:1,},
  	]; 
		
	DataSet.queryCriteria = jslet.data.createDataset('queryCriteria', fldCfg);
	
	fldCfg = [
	      {name: 'action', type: 'N', label: '操作', displayWidth:12}, 
	      {name: 'accountId', type: 'N', length: 30,  label : '账户ID', visible:false},
	      {name: 'advancepayType', type: 'N', length: 30,  label : '账户类型', visible:false},
	      {name: 'branchCode', type: 'S', length: 30, displayWidth:15, label : '网点名称',  lookup: {dataset: "branchDs"}},
	      {name: 'accountType', type: 'N', length: 30, displayWidth:15, label : '账户名称',  lookup: {dataset: "accountTypeDs"}},
	];
			
	DataSet.accountDs = jslet.data.createDataset('accountDs', fldCfg);
	DataSet.accountDs.readOnly(true);
	
	var commandCellRender = {
		createCell: function (otd, colCfg) {
			var oDiv = document.createElement("div");
			var a = document.createElement("a");
			a.innerHTML = '明细';
			a.href = 'javascript:void(0);';
			a.onclick=function(){setTimeout(function(){
				
			}, 1);}
            oDiv.style.textAlign = 'center';
            $(oDiv).addClass('tbl-cell-event')
            otd.appendChild(oDiv);
            oDiv.appendChild(a);
		}
    };
	
	// 带有特殊列表格，如编辑图标等
	tblCfg = { type: "DBTable", dataset: "accountDs", onlySpecifiedCol: true, rowHeight:28,
            columns: [
                  {cellRender: commandCellRender,width:100,label:'操作'},
	              { field: "branchCode"},
	              { field: "accountType"},
           ]
    };
	
	fldCfg = [
	      {name: 'feeCode',  type : 'S',length : 30,label : '费用名称',  displayWidth: 12, lookup:{dataset:"feeDs"},editControl:'DBText'},
	      {name: 'isAdvance', type: 'B', length: 200, label: '设为预付款', displayWidth: 12,trueValue:'1', falseValue:'0',defaultValue:'0'},
	];
				
	DataSet.feeTypeDs = jslet.data.createDataset('feeTypeDs', fldCfg);
	
	// 带有特殊列表格，如编辑图标等
	feeTypetblCfg = { type: "DBTable", dataset: "feeTypeDs", readOnly:false, onlySpecifiedCol: false, rowHeight:28,
            columns: []
    };
	
	module.exports = DataSet;
			
});
