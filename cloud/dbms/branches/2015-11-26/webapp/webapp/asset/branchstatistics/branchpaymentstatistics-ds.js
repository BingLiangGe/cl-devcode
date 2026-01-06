
/**
 * Author: abin.ge
 * Date: 2015-08-20
 * Title:网点货款统计
 * */
define(function(require,exports,module){
	
			// 引入jslet公共文件类
			var jslet = require("jslet-ui");
			var Cache = require('bizcommon').bizcache;
			var Synchronizer = require("common").synchronizer;
			var DataSet = {};
			var data=[];
			
			var Utils = require('common').utils;
			var user = Utils.getUser();
			//注册同步器(柜台到件扫描所用，防止基础数据还没从缓存取时作查询)
			DataSet.synchronizer = new Synchronizer(12);
			
		   //网点货款统计订单明细start
			
			// 订单状态数据集
			//#订单状态:1:下单、2:已分捡、3:已收货、4:已到件、5:配送中、6:派件中、7:问题件、8:留仓件、9:已签收、10:已取消  
			DataSet.dsState = jslet.data.createEnumDataset('state','1:下单,2:已分捡,3:已收货,4:已到件,5:配送中,6:派件中,7:问题件,8:留仓件,9:已签收,10:已取消 ');
			
			//客户下拉框
			var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
			                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
			                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
			DataSet.dsCustomer = jslet.data.createDataset('dsCustomer', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});
			Cache.queryData("pub_customer").done(
					function(data){
						if(data){
				    		DataSet.dsCustomer.dataList(data);
				    	}
						DataSet.synchronizer.endTask();
					});
			
			//派件网点下拉框
			var dispatchBranchFldCfg=[{ name: 'branchCode', type: 'S', length: 10, label: '网点编码',visible : true},
			                        { name: 'branchName', type: 'S', length: 15, label: '网点名称',visible : true}
					          	   ];
			DataSet.dsDispatchBranch = jslet.data.createDataset('dsDispatchBranch',dispatchBranchFldCfg,{keyField: 'branchCode',codeField: 'branchName', nameField: 'branchName',  autoRefreshHostDataset: true});
			Cache.queryData("pub_branch").done(
					function(data){
						if(data){		
				    		DataSet.dsDispatchBranch.dataList(data);     		
				  			DataSet.dsDispatchBranch.fixedFilter('like([branchCode], "' + user.branchCode + '%")');
							DataSet.dsDispatchBranch.filtered(true);
				    	}
						DataSet.synchronizer.endTask();
					});
			//用户
			var operateBranchFldCfg =[{ name: 'userId', type: 'N', length: 30,visible:false},
			                          { name: 'userCode', type: 'S', length: 30,visible:false},
			                          { name: 'userName', type: 'S', length: 30}];
			DataSet.pub_user = jslet.data.createDataset('pub_user', operateBranchFldCfg, {keyField: 'userCode', codeField: 'userName', nameField: 'userName', autoRefreshHostDataset:true});
			Cache.queryData("pub_user").done(
					function(data){
						if(data){
				    		DataSet.pub_user.dataList(data);
				    	}
						DataSet.synchronizer.endTask();
					});
									
			//目的地
			var destinationFldCfg =[{ name: 'destinationCode', type: 'S', length: 30, displayWidth:10},
			                        { name: 'branchCode', type: 'S', length: 30, displayWidth:10, visible:false},
			                        { name: 'destinationName', type: 'S', length: 30, displayWidth:10}];
			DataSet.dsDestination = jslet.data.createDataset('dsDestination', destinationFldCfg, {keyField: 'destinationCode', codeField: 'destinationName', nameField: 'destinationName', autoRefreshHostDataset:true});
			Cache.queryData("pub_destination").done(
					function(data){
						if(data){
				    		DataSet.dsDestination.dataList(data);
				    	}
						DataSet.synchronizer.endTask();
					});
			
			//省
			var provinceFldCfg =[   { name: 'provinceId', type: 'N', length: 30, displayWidth:10, visible:false},
			                        { name: 'provinceCode', type: 'S', length: 30, displayWidth:10, visible:false},
			                        { name: 'provinceName', type: 'S', length: 30, displayWidth:10}];                       	                 
			DataSet.dsProvince = jslet.data.createDataset('dsProvince', provinceFldCfg, {keyField: 'provinceCode', codeField: 'provinceName', nameField: 'provinceName', autoRefreshHostDataset:true});
			Cache.queryData("pub_province").done(
					function(data){
						if(data){
				    		DataSet.dsProvince.dataList(data);
				    	}
					});
			//城市
			var cityFldCfg =[       
		            { name: 'cityId', type: 'N', length: 30, displayWidth:10, visible:false},
		            { name: 'cityCode', type: 'S', length: 30, displayWidth:10, visible:false},
		            { name: 'cityName', type: 'S', length: 30, displayWidth:10}];                       	                 
			DataSet.dsCity = jslet.data.createDataset('dsCity', cityFldCfg, {keyField: 'cityId', codeField: 'cityCode', nameField: 'cityName', autoRefreshHostDataset:true});
			Cache.queryData("pub_city").done(
					function(data){
						if(data){
				    		DataSet.dsCity.dataList(data);
				    	}
					});
				
			//区
			var districtFldCfg =[       
		             { name: 'districtId', type: 'N', length: 30, displayWidth:10, visible:false},
		             { name: 'districtCode', type: 'S', length: 30, displayWidth:10, visible:false},
		             { name: 'districtName', type: 'S', length: 30, displayWidth:10}];                       	                 
			DataSet.dsDistrict = jslet.data.createDataset('dsDistrict', districtFldCfg, {keyField: 'districtId', codeField: 'districtCode', nameField: 'districtName', autoRefreshHostDataset:true});
			Cache.queryData("pub_district").done(
					function(data){
						if(data){
						    DataSet.dsDistrict.dataList(data);
						  }
					});	
			
			//运输类型
			var transporttypeFldCfg =[       
					                 { name: 'transportTypeId', type: 'N', length: 30, displayWidth:10, visible:false},
					                 { name: 'transportTypeCode', type: 'S', length: 30, displayWidth:10, visible:false},
					                 { name: 'transportTypeName', type: 'S', length: 30, displayWidth:10}];                       	                 
			DataSet.dsTransportType = jslet.data.createDataset('dsTransportType', transporttypeFldCfg, {keyField: 'transportTypeId', codeField: 'transportTypeCode', nameField: 'transportTypeName', autoRefreshHostDataset:true});
			Cache.queryData("pub_transporttype").done(
					function(data){
						if(data){
						    DataSet.dsTransportType.dataList(data);
						  }
						DataSet.synchronizer.endTask();
					});	
			
			// 支付方式下拉框数据集
			var prepaidPayMethodFldCfg =[
		       { name: 'payMethodId', type: 'S', displayWidth: 10, length: 30,visible:false},
		       { name: 'payMethodCode', type: 'S', displayWidth: 10, length: 30,visible:false},
		       { name: 'payMethodName', type: 'S', displayWidth: 10, length: 30}];
			DataSet.dsPrepaidPayMethod = jslet.data.createDataset('dsPrepaidPayMethod', prepaidPayMethodFldCfg, 
					{keyField: 'payMethodId', codeField: 'payMethodCode', nameField: 'payMethodName', autoRefreshHostDataset:true});
			//去缓存中查询网点数据
			Cache.queryData("pub_paymethod").done(function(data){
				if(data){
					DataSet.dsPrepaidPayMethod.dataList(data);
				}
				DataSet.synchronizer.endTask();
			});
			// 币种实体对象
			var fldCfg =[
			         { name: 'currencyId', type: 'N', length: 10, label: '币种ID',visible : true}, 
			         { name: 'tenantId', type: 'N', length: 10, label: '租户Id',visible : false},   
			         { name: 'currencyName', type: 'S', length: 10, label: '币种名称',visible : true}, 
			];
			DataSet.dsCurrency = jslet.data.createDataset('dsCurrency',fldCfg, 
					{keyField: 'currencyId',codeField: 'currencyId', nameField: 'currencyName', 
					 autoRefreshHostDataset: true});
			Cache.queryData("pub_currency").done(function(data){
		    	DataSet.dsCurrency.dataList(data);
		    	DataSet.synchronizer.endTask();
		    });
			//付款方式
			var transporttypeFldCfg =[       
					                 { name: 'settlementTypeId', type: 'N', length: 30, displayWidth:10, visible:false},
					                 { name: 'settlementTypeCode', type: 'S', length: 30, displayWidth:10, visible:false},
					                 { name: 'settlementTypeName', type: 'S', length: 30, displayWidth:10}];                       	                 
			DataSet.dsSettlementType = jslet.data.createDataset('dsSettlementType', transporttypeFldCfg, {keyField: 'settlementTypeId', codeField: 'settlementTypeCode', nameField: 'settlementTypeName', autoRefreshHostDataset:true});
			Cache.queryData("pub_settlementtype").done(
					function(data){
						if(data){
						    DataSet.dsSettlementType.dataList(data);
						  }
						DataSet.synchronizer.endTask();
					});
			
			//网点货款统计订单明细 表头列属性
		   orderFldCfg = [	   	
				{ name: 'orderNo', label: '订单编号', type: 'S', length: 500,  displayWidth: 12,aggraded: true},
				{ name: 'senderCustomerId', label: '客户名称', type: 'N', length: 50, displayWidth: 15, lookup: {dataset: 'dsCustomer'}},	 
				{ name: 'receiverDestination', label: '目的地', type: 'S', length: 50, displayWidth: 6, lookup: {dataset: 'dsDestination'}},
				{ name: 'dispatchBranch',label: '派件网点', type: 'S', displayWidth: 10, length: 50, lookupSource: 'dsDispatchBranch'},
				{ name: 'receiverCustomerId', label: '收件人', type: 'N', length: 50, displayWidth: 12, lookupSource: 'dsCustomer'},
				{ name: 'goodsName', label: '货物名称', type: 'S', length: 50, displayWidth: 6},//+	
				{ name: 'totalWeight', label: '重量', type: 'N', length: 4, displayWidth: 6, scale:2, aggraded: true},//+
				{ name: 'totalQuantity', label: '件数', type: 'N', length: 4, displayWidth: 6, scale:2, aggraded: true},//+
				{ name: 'totalFreight', label: '运费', type: 'N', length: 12, displayWidth: 10, scale:2,aggraded: true},
				{ name: 'freightCurrencyId', label: '运费币别', type: 'N', length: 4, displayWidth: 6, lookupSource: 'dsCurrency'},
				{ name: 'settlementType', label: '付款方式', type: 'N', length: 4, displayWidth: 6, lookupSource: 'dsSettlementType'},
				{ name: 'paymentGoods', label: '代收货款', type: 'N', length: 12, displayWidth: 10, scale:2,aggraded: true},//+
				{ name: 'payMethod', label: '货款支付方式', type: 'N', length: 12, displayWidth: 10, lookupSource: 'dsPrepaidPayMethod'},//+
				{ name: 'paymentCurrencyId', label: '货款币别', type: 'N', length: 4, displayWidth: 6, lookupSource: 'dsCurrency'},
				{ name: 'totalGoodsValue', label: '保价金额', type: 'N', length: 12, displayWidth: 8, scale:2,aggraded: true},
				{ name: 'totalPremium', label: '保价费', type: 'N', length: 12, displayWidth: 8, scale:2,aggraded: true},
				{ name: 'transportTypeId', label: '运输类型', type: 'N', length: 10, displayWidth: 6, lookup: {dataset:"dsTransportType"}},	
				{ name: 'state', label: '订单状态', type: 'N', length: 4, displayWidth: 6, lookup: {dataset:"state"}, nullText:'全部'},
				{ name: 'createTime', label: '订单时间', type: 'D', displayFormat:'yyyy-MM-dd hh:mm:ss', length: 19, displayWidth: 12},
				{ name: 'comments', label: '备注', type: 'S', length: 200, displayWidth: 12},
			]; 
			DataSet.dsOrderDetail = jslet.data.createDataset('dsOrderDetail', orderFldCfg, {autoRefreshHostDataset : false});
			
			/**
			 * 获得费用类型缓存
			 */
			var columns = [
					       { field: "orderNo" }, { field: "senderCustomerId" },{ field: "receiverDestination" }, { field: "dispatchBranch" },{ field: "receiverCustomerId" }, { field: "goodsName" },
					       { field: "totalWeight" }, { field: "totalQuantity" },{ field: "totalFreight" }, { field: "freightCurrencyId" },{ field: "settlementType" }, { field: "paymentGoods" },
					       { field: "payMethod" }, { field: "paymentCurrencyId" },{ field: "totalGoodsValue" }, { field: "totalPremium" },{ field: "transportTypeId" }, { field: "state" },
					       { field: "createTime" }, { field: "comments" }
					     ];
			
			Cache.queryData("d_pub_fee").done(function(data){
				if(data){
		    		// 2. 添加其他费用
		    		for (var i = 0, count = data.length; i < count; i++) {
						var feeObj = data[i];
						//目标为启用
						if(feeObj.isEnabled ===1){
							var fieldName = 'feeId' + feeObj.feeId;
							var fieldLabel = feeObj.feeName;
							var cloumnObj = {name: fieldName, label: fieldLabel, type: 'N', length: 11, displayWidth: 8, alignment:"center", scale:2,aggraded: true};
							DataSet.dsOrderDetail.addField(jslet.data.createField(cloumnObj));
			    			var column = {field: fieldName};
			    			
							columns.splice(16, 0, column);  

						}				
					}
		    		orderTblCfg = { type: "DBTable", dataset: 'dsOrderDetail', onlySpecifiedCol: true, rowHeight:28,
		    				columns : columns
				    }; 
		    	}
				DataSet.synchronizer.endTask();
		    });
			
			//展示网点订单明细数据
			dsOrderDetailTblCfg = { type: "DBTable", dataset: "dsOrderDetail", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:25,readOnly: true};
			
			//网点货款统计订单明细end
			
			fldCfg =[
			         { name: 'branchCode', type: 'S', displayWidth: 10, length: 30},
			         { name: 'branchName', type: 'S', displayWidth: 10, length: 30},
			         { name: 'innerCode', type: 'S', displayWidth: 10, length: 30,visible:false},
			         { name: 'branchType', type: 'S', displayWidth: 10, length: 30,visible:false}
			    ];
			  	DataSet.branchDs = jslet.data.createDataset('branchDs', fldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
			  	Cache.queryData("pub_branch").done(function(data){
			  		if(data){
			  			DataSet.branchDs.dataList(data);
			  			var innerCode = DataSet.branchDs.lookup('branchCode', user.branchCode, 'innerCode');
			  			DataSet.branchDs.fixedFilter('like([innerCode], "' + innerCode + '%")');
						DataSet.branchDs.filtered(true);
			  		}
			  		DataSet.synchronizer.endTask();
			  	});
		//支付方式数据集
		fldCfg =[
			        { name: 'payMethodId', type: 'S', displayWidth: 10, length: 30},
		            { name: 'payMethodCode', type: 'S', displayWidth: 10, length: 30},
		            { name: 'payMethodName', type: 'S', displayWidth: 10, length: 30},
			];
		DataSet.payMethodDs = jslet.data.createDataset('payMethodDs', fldCfg, {keyField: 'payMethodCode', codeField: 'payMethodCode', nameField: 'payMethodName', autoRefreshHostDataset:true});
		Cache.queryData("pub_paymethod").done(function(data){
	    	if(data){
	    		DataSet.payMethodDs.dataList(data);
	    	}
	    	DataSet.synchronizer.endTask();
	    });	
		  	
		//客户资料数据集
		fldCfg = [
		      { name: 'customerId',  type: 'N', length: 60, label: '客户编号', displayWidth: 10, visible: false},
	          { name: 'customerCode',  type: 'S', length: 60, label: '客户编号', displayWidth: 10},
	          { name: 'customerName',  type: 'S', length: 60, label: '客户名称', displayWidth: 10}
		];
		DataSet.customerDs = jslet.data.createDataset('customerDs', fldCfg,{keyField : 'customerId',codeField : 'customerCode',nameField : 'customerName'});  
		Cache.queryData("pub_customer").done(function(data){
	    	if(data){
	    		DataSet.customerDs.dataList(data);
	    	}
	    	DataSet.synchronizer.endTask();
	    });
		
		// 定义网点货款统计(网点业务)表格列属性
		branchfldCfg = [
				{ name: 'collectId',  type: 'N', length: 30, label: '货款ID', displayWidth: 10, aggraded: true,visible:false},
				{ name: 'orderNo',  type: 'S', length: 30, label: '订单号', displayWidth: 10,visible:false},
				{ name: 'dispatchBranch',  type: 'S', length: 30, label: '网点名称', displayWidth: 10,lookupSource: "branchDs",mergeSame:true},
				{ name: 'otalGroup',label : '合计',type : 'G',children : [
         		{ name: 'totalNumber',  type: 'N', length: 2, label: '件数', displayWidth: 8 , aggraded: true},
         		{ name: 'totalWeight',  type: 'N', length: 11, label: '重量(kg)', displayWidth: 8 , aggraded: true,scale:2},
         		{ name: 'totalVotes', type: 'N', length: 19, label: '票数', displayWidth:8, aggraded: true,urlExpr: '"javascript:showBranchCashAndPosOrderDetailWin(\'TOTAL\')"', urlTarget:'clk'},
         		{ name: 'totalAmount', type: 'N', length: 19, label: '金额', displayWidth:8, aggraded: true,scale:2,urlExpr: '"javascript:showBranchCashAndPosOrderDetailWin(\'TOTAL\')"', urlTarget:'clk'}]},
         		{ name: 'cashGroup',label : '现金',type : 'G',children : [
        		{ name: 'cashVotes', type: 'N', length: 19, label: '票数', displayWidth:8, aggraded: true,  urlExpr: '"javascript:showBranchCashAndPosOrderDetailWin(\'CASH\')"', urlTarget:'clk'},
        		{ name: 'amount', type: 'N', length: 19, label: '金额', displayWidth:8, aggraded: true,scale:2,  urlExpr: '"javascript:showBranchCashAndPosOrderDetailWin(\'CASH\')"', urlTarget:'clk'}]},
        		{ name: 'posGroup',label : 'POS',type : 'G',children : [
        		{ name: 'posVotes', type: 'N', length: 19, label: '票数', displayWidth:8, aggraded: true, urlExpr: '"javascript:showBranchCashAndPosOrderDetailWin(\'POS\')"', urlTarget:'clk'},
        		{ name: 'pos', type: 'N', length: 19, label: '金额', displayWidth:8, aggraded: true,scale:2,urlExpr: '"javascript:showBranchCashAndPosOrderDetailWin(\'POS\')"', urlTarget:'clk'}]}
			];
		
		//表格定义 网点业务数据(tab)
		DataSet.dsBranchPaymentStatistics = jslet.data.createDataset('dsBranchPaymentStatistics', branchfldCfg);
		// 定义网点货款统计(日期业务)表格列属性
		datefldCfg = [
				{ name: 'collectId',  type: 'N', length: 30, label: '货款ID', displayWidth: 10, aggraded: true,visible:false},
				{ name: 'senderBranch',  type: 'S', length: 30, label: '寄件客户', displayWidth: 10,lookupSource: "customerDs",visible:false},
				{ name: 'dispatchBranch',  type: 'S', length: 30, label: '网点名称', displayWidth: 10,lookupSource: "branchDs",visible:false},
				{ name: 'orderTime', type: 'D', length: 30, label: '订单日期', displayWidth:10, displayFormat:'yyyy-MM-dd'},
				{ name: 'otalGroup',label : '合计',type : 'G',children : [
         		{ name: 'totalNumber',  type: 'N', length: 2, label: '件数', displayWidth: 8, aggraded: true},
         		{ name: 'totalWeight',  type: 'N', length: 11, label: '重量(kg)', displayWidth: 8, aggraded: true,scale:2},
         		{ name: 'totalVotes', type: 'N', length: 19, label: '票数', displayWidth:8, aggraded: true,urlExpr: '"javascript:showDateCashAndPosOrderDetailWin(\'TOTAL\')"', urlTarget:'clk'},
         		{ name: 'totalAmount', type: 'N', length: 19, label: '金额', displayWidth:8, aggraded: true,scale:2,urlExpr: '"javascript:showDateCashAndPosOrderDetailWin(\'TOTAL\')"', urlTarget:'clk'}]},
         		{ name: 'cashGroup',label : '现金',type : 'G',children : [
           		{ name: 'cashVotes', type: 'N', length: 19, label: '票数', displayWidth:8, aggraded: true,urlExpr: '"javascript:showDateCashAndPosOrderDetailWin(\'CASH\')"', urlTarget:'clk'},
           		{ name: 'amount', type: 'N', length: 19, label: '金额', displayWidth:8, aggraded: true,scale:2,urlExpr: '"javascript:showDateCashAndPosOrderDetailWin(\'CASH\')"', urlTarget:'clk'}]},
           		{ name: 'posGroup',label : 'POS',type : 'G',children : [
           		{ name: 'posVotes', type: 'N', length: 19, label: '票数', displayWidth:8, aggraded: true,urlExpr: '"javascript:showDateCashAndPosOrderDetailWin(\'POS\')"', urlTarget:'clk'},
           		{ name: 'pos', type: 'N', length: 19, label: '金额', displayWidth:8, aggraded: true,scale:2,urlExpr: '"javascript:showDateCashAndPosOrderDetailWin(\'POS\')"', urlTarget:'clk'}]},
			];
		//表格定义 日期业务数据(tab)
		DataSet.dsDateBranchPaymentStatistics = jslet.data.createDataset('dsDateBranchPaymentStatistics', datefldCfg);
		
		//表格展示数据 网点业务(tab)
		branchPaymentStatisticsTblCfg = { type: "DBTable", dataset: "dsBranchPaymentStatistics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28};
		//表格展示数据 日期业务(tab)
		dateBranchPaymentStatisticsTblCfg = { type: "DBTable", dataset: "dsDateBranchPaymentStatistics", hasSeqCol: true, onlySpecifiedCol: false, rowHeight:28 };
		
		//网点业务 查询条件数据集
		fldCfg = [	  
		     { name: 'dispatchBranch', type: 'S', length: 50, label: '派件网点', displayWidth: 8,lookupSource: "branchDs"},
		     { name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
		     {name : 'queryType',type : 'S',length : 60,label : '查询方式', visible:false,defaultValue:'C' },
		    ];
		DataSet.branchPaymentStatisticsCriteria = jslet.data.createDataset('branchPaymentStatisticsCriteria', fldCfg);
		
		//日期业务查询数据集
		fldCfg = [	  
		     { name: 'dispatchBranch', type: 'S', length: 50, label: '派件网点', displayWidth: 8,  lookupSource: "branchDs"},
		     { name: 'orderTime', type: 'D', label: '订单时间',displayFormat:'yyyy-MM-dd hh:mm:ss' ,length : 19, displayWidth:12, readOnly:false,required: true},
		     {name : 'queryType',type : 'S',length : 60,label : '查询方式',visible:false,defaultValue:'D'},
	      ];
		DataSet.dateBranchPaymentStatisticsCriteria = jslet.data.createDataset('dateBranchPaymentStatisticsCriteria', fldCfg);
		module.exports = DataSet;
});