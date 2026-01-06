/**
 * Title: 回付单核销
 * Author: wolf.lang
 * Date: 2015-04-13
 */
define(function(require,exports,module){
	// 引入jslet包
	var jslet = require("jslet-ui")
	Cache=require("bizcommon").bizcache,
	// 定义数据集对象
	DataSet = {};
	
	var Utils = require('common').utils;
	var user = Utils.getUser();
	
	//得到当前网点的code
	var branchCode = user.branchCode;
	
	//所有网点
	var branchCfg = [ 
	         {name : 'branchCode',type : 'S',length : 25,label : '网点编号'},
	         {name : 'branchName',type : 'S',length : 25,label : '网点名称'}
	         
	];
	
	DataSet.dsBranch = jslet.data.createDataset('pub_branch',branchCfg, 
			{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset: true}
	);
	
	//去缓存中查询网点数据
	Cache.queryData("pub_branch").done(function(data){
		if(data){
			DataSet.dsBranch.dataList(data);
		}else{
		}
	}).fail(function(jqXHR, textStatus, errorThrown) {
	});
	
	  //用户信息
	//员工下拉框
	var staffFldCfg=[{ name: 'staffId', type: 'S', length: 10, label: '网点编码',visible : true},
			          { name: 'staffName', type: 'S', length: 15, label: '网点名称',visible : true},
			          { name: 'branchCode', type: 'S', label: '员工网点编号', visible: false}
			          ];
	DataSet.dsStaff = jslet.data.createDataset('dsStaff',staffFldCfg,{keyField: 'staffId',codeField: 'staffName', nameField: 'staffName',  autoRefreshHostDataset: true});
	Cache.queryData("pub_staff").done(function(staffs){
		DataSet.dsStaff.dataList(staffs);
		DataSet.dsStaff.fixedFilter('([branchCode]=="' + branchCode + '")');
		DataSet.dsStaff.filtered(true);
	});
	
	//定义目的地数据集 
	var destinationfldCfg = [
           { name: 'destinationCode ',  type: 'S', length: 5, label: '目的地编码',visible : true},
           { name: 'destinationName ', type: 'S', length: 5, label: '目的地名称',visible : true},
         ];
	DataSet.dsDestination = jslet.data.createDataset('pub_destination', destinationfldCfg,{keyField  : 'destinationCode',codeField : 'destinationName',nameField : 'destinationName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_destination").done(
	function(data){
		if(data){
    		DataSet.dsDestination.dataList(data);
    	}
	});
	
	//子网点
	fldCfg = [ 
	         {name : 'branchCode',type : 'S',length : 10,label : '网点编号'},
	         {name : 'branchName',type : 'S',length : 10,label : '网点名称'}
	];
	DataSet.dsSubBranch = new jslet.data.createDataset('dsSubBranch', fldCfg,
			     {keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset: true}
	);
	
	DataSet.dsSubBranch.recordClass('com.chenlai.cloud.paas.branch.Branch');
	DataSet.dsSubBranch.queryUrl("/cl-restapi/branch/getsubbranch.do");
	
	// 客户资料DBAutoComplete数据集（查缓存）
	var customerfldCfg = [
           { name: 'customerCode ',  type: 'S', length: 12, label: '客户编码'},
           { name: 'customerName ', type: 'S', length: 12, label: '客户名称'},
           { name: 'branchCode ', type: 'S', length: 12, label: '网点编码',visible : false},
         ];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerfldCfg,{keyField  : 'customerName',codeField : 'customerName',nameField : 'customerName',autoRefreshHostDataset: true});  
	Cache.queryData("pub_customer").done(function(data){
    	if(data){
    		var doneEvent = DataSet.dsSubBranch.query();
    		if (doneEvent) {
    			doneEvent.done(function(result) {
    				if (result && result.main) {
    					DataSet.dsSubBranch.dataList(result.main);
    					var subBranchData = DataSet.dsSubBranch.dataList();
    		    		var customer = new Array();
    		    		$.each(data, function(key, customerData){
    		    			$.each(subBranchData, function(key, subBranchData){
    			    			if(customerData.branchCode ===subBranchData.branchCode){
    			    				customer.push(customerData);
    			    			}
    		    			})
    					})
    		    		DataSet.customerDs.dataList(customer);
    				}
    			})
    		}
    	}
    });
	
	//核销状态 
	DataSet.verifyStateDs = jslet.data.createEnumDataset('verifyStateDs','0:未核销, 1:已核销');
	//下拉框数据集 查询时间选择
	DataSet.dsTime = jslet.data.createEnumDataset('timeTypeDs','1:核销时间, 2:清单生成时间');
	
	//回单查询数据集
	var fldCfg = [
	   { name: 'customerName', type: 'S', length: 50, lookup: {dataset:"customerDs"},editControl:{"type": "DBAutoComplete","onGetFilterField": "doGetCustomerFilterField"},label: '客户名称', displayWidth: 12},
	   { name: 'verifyState', type : 'N', label : '核销状态', displayWidth : 15, length : 20, defaultValue:'0', lookup:{dataset:"verifyStateDs"}},
	   
	   {name: 'timeQueryType', type : 'N',label : ' ',displayWidth : 15,defaultValue:'2', length : 20,lookup:{dataset:"timeTypeDs"}, editControl:'DBRadioGroup'},
	   {name: 'timeQuery', length: 19, type: 'D', label: ' ',displayFormat:'yyyy-MM-dd hh:mm:ss', displayWidth: 12,valueStyle:1},
	   ];
	DataSet.dsCriteria = new jslet.data.createDataset('dsCriteria', fldCfg);
	
	//定义回单查询结果表头属性(主表格)
	fldCfg = [
	   { name: 'backPaidListId', type: 'N', length: 11, label: '回付清单ID', visible:false},
	   { name: 'tenantId', type: 'N', length: 11, label: '租户ID', visible:false},
	   { name: 'waybillNos', type: 'S', length: 200, label: '运单号集合', visible:false},
	   { name: 'backPaidListNo', type: 'S', length: 30, label: '回付清单号', displayWidth: 10, aggraded:true},
	   { name: 'customerName', type: 'S', length: 11, label: '客户名称', displayWidth: 6},
	   { name: 'backPaidAmount', type: 'N', length: 10, label: '回付金额（元）', displayWidth: 8, scale:2, aggraded:true},
	   { name: 'paidAmount', type: 'N', length: 10, label: '实收金额（元）', displayWidth: 8, scale:2, aggraded:true},
	   { name: 'createTime', type: 'D', label: '回付清单生成时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
//	   { name: 'collector', type: 'N', length: 11, label: '收款人', displayWidth: 6, lookup:{dataset:"dsStaff"}},
//	   { name: 'collectTime', type: 'D', label: '收款时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	   { name: 'verifyState', type: 'S', length: 4, label: '核销状态', displayWidth: 6, lookup:{dataset:"verifyStateDs"}},
	   { name: 'verifyTime', type: 'D', label: '核销时间',displayFormat:'yyyy-MM-dd hh:mm:ss'},
	   { name: 'differenceStatus', type: 'S', length: 11, label: '是否差异记录', visible:false},
	   { name: 'remark', type: 'S', length: 200, label: '备注', displayWidth: 10}
       ];

	// 创建表的数据集
	DataSet.dsBackPaidCancel = jslet.data.createDataset('dsBackPaidCancel', fldCfg);
		var commandCellRender = {
	  		 createCell: function (otd, colCfg) {
  				var oDiv = document.createElement("div");
  				var a = document.createElement("a");
  				a.innerHTML = '运单明细';
  				a.href = 'javascript:void(0);';
  	            a.onclick=function(){
  	            	setTimeout(function(){
  	            		DataSet.showPage();
  	            	}, 1);
  	            }
  	            
  	            var collection = document.createElement("a");
  	            collection.innerHTML = '收款明细';
  	            collection.href = 'javascript:void(0);';
  	            collection.onclick=function(){
  	            	setTimeout(function(){
  	            		DataSet.showCollection();
  	            	}, 1);
  	            }
  	            
  	            var empty = document.createElement("span");
	            empty.innerHTML = ' ';
  	            oDiv.style.textAlign = 'center';
  	            $(oDiv).addClass('tbl-cell-event')
  	            otd.appendChild(oDiv);
  	            oDiv.appendChild(a);
  	            oDiv.appendChild(empty);
  	            oDiv.appendChild(collection);
  			},
			//改记录为差异记录时，改变操作列里面的样式。
			refreshCell: function(cellPanel, colCfg, recNo){
				$(cellPanel.firstChild).removeClass('tbl-cell-disable');
				var state = DataSet.dsBackPaidCancel.getFieldValue('differenceStatus');
				if(state == 1){
					//$(cellPanel.firstChild).addClass('tbl-cell-disable');
				}
			}
		};
		// 带有特殊列表格，如编辑图标等
	backpaidCancelTblCfg = { type: "DBTable", dataset: "dsBackPaidCancel", hasSelectCol:true, hasSeqCol: false,onlySpecifiedCol: false, rowHeight:28,
            columns: [
                  {cellRender: commandCellRender,width:120,label:'操作'}
           ]
    };
	
	//弹出框Ds
	fldCfg = [
   	   { name: 'wayBillNo', type: 'S', length: 30, label: '运单号', displayWidth:10, aggraded:true},
   	 {name : 'senderBranch',type : 'S',length : 12, displayWidth: 8, label : '寄件网点', lookup: {dataset:"pub_branch"}},
   	   { name: 'senderCustomer', type: 'N', length: 11, label: '寄件客户', displayWidth: 6, lookup:{dataset:"customerDs"}},
   	   { name: 'createTime', type: 'D', label: '寄件日期',displayFormat:'yyyy-MM-dd hh:mm:ss' ,displayWidth: 11},
   	   { name: 'receiverCustomer', type: 'N', length: 11, label: '收件客户', displayWidth: 6, lookup:{dataset:"customerDs"}},
   	   { name: 'receiverDestination', type: 'S', length: 11, label: '目的地', displayWidth: 10, lookup:{dataset:"pub_destination"}},
   	   { name: 'receiverBranch', type: 'S', length: 11, label: '目的网点', displayWidth: 8, lookup:{dataset:"pub_branch"}},
   	   { name: 'backpaidAmount', type: 'N', length: 10, label: '回付金额（元）', displayWidth: 8, scale:2, aggraded:true},
	];
	DataSet.waybillDs = jslet.data.createDataset('waybillDs', fldCfg);
	
	//收款信息
	fldCfg = [ 
				 {name : 'collectOrderNo',type : 'S',length : 30, displayWidth: 10, label : '收款编号', aggraded:true}, 
			     {name : 'collectAmount',type : 'N',length : 10, displayWidth: 10,scale: 2, label : '收款金额', aggraded:true}, 
			     {name : 'collector',type : 'N',length : 11, displayWidth: 10, label : '收款人', lookup:{dataset:"dsStaff"}}, 
			     {name : 'collectTime',type : 'D', displayFormat : 'yyyy-MM-dd hh:mm:ss' , displayWidth : 12 , length : 20, label : '收款时间'},
     ];
 	DataSet.dsCollectorder = new jslet.data.createDataset('dsCollectorder', fldCfg);
	
	module.exports = DataSet;
});