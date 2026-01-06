define(function(require,exports,module){
	var $ = require("$");
	Cache = require("bizcommon").bizcache;
	
	var DataSet = {};
	// 时间类型
	var timeTypeDs = jslet.data.createEnumDataset('timeTypeDs', '1:下单时间,2:分拣时间');
	
	// 订单状态
	var stateDs = jslet.data.createEnumDataset('stateDs', '01:下单,02:已分捡,03:已收货,04:已到件,05:配送中,06:派件中,07:问题件,08:留仓件,09:已签收,10:已取消,11:退件');
	var stateViewDs = jslet.data.createEnumDataset('stateViewDs', '1:下单,2:已分捡,3:已收货,4:已到件,5:配送中,6:派件中,7:问题件,8:留仓件,9:已签收,10:已取消,11:退件');
	
	// 分拣状态
	var sortStateDs = jslet.data.createEnumDataset('sortStateDs', '0:待分拣,1:已分拣,2:分拣失败');
	// 结算状态
	var settlementStateDS = jslet.data.createEnumDataset('settlementStateDS', '0:未结算,1:已结算');
	// 客户货款状态
	var paymentGoodsStateDs = jslet.data.createEnumDataset('paymentGoodsStateDs', '0:应返客户,1:已返客户');
	//签收状态
	var signStateDs = jslet.data.createEnumDataset('signStateDs', '0:未签收,1:已签收');
	
	//货款状态
	var collectStateDs = jslet.data.createEnumDataset('collectStateDs', '0:未登记,1:派件已收,2:网点已返,3:中心已收');
	// 所属网点下拉框
	var branchFldCfg =[{ name: 'branchCode', type: 'S', length: 11, displayWidth:10},
	                   { name: 'branchName', type: 'S', length: 60, displayWidth:10}];
	DataSet.branchDs = jslet.data.createDataset('branchDs', branchFldCfg, {keyField: 'branchCode', codeField: 'branchName', nameField: 'branchName', autoRefreshHostDataset:true});
	
	// 客户下拉框
	var customerFldCfg =[{ name: 'customerId', type: 'N', length: 11, displayWidth:10, visible:false},
	                     { name: 'customerCode', type: 'S', length: 30, displayWidth:10},
	                     { name: 'branchCode', type: 'S', length: 12, label: '所属网点',visible : false},
	                     { name: 'customerName', type: 'S', length: 60, displayWidth:10}];
	DataSet.customerDs = jslet.data.createDataset('customerDs', customerFldCfg, {keyField: 'customerId', codeField: 'customerName', nameField: 'customerName', autoRefreshHostDataset:true});

	// 定义目的地数据集 
	var destinationfldCfg = [
           { name: 'destinationCode ',  type: 'S', length: 12, label: '目的地编码',visible : true},
           { name: 'destinationName ', type: 'S', length: 12, label: '目的地名称',visible : true},
           { name: 'branchCode ', type: 'S', length: 30, label: '网点编号',visible : false}
         ];
	DataSet.destinationDs = jslet.data.createDataset('destinationDs', destinationfldCfg,{keyField  : 'destinationCode',codeField : 'destinationName',nameField : 'destinationName',autoRefreshHostDataset: true});
	
	// 运输类型
	fldCfg = [
          {name : 'transportTypeId',  type : 'N',length : 12,label : '运输类型'},
          {name : 'transportTypeName',  type : 'S',length : 12,label : '运输类型名称'}
    ];
	DataSet.transportTypeDs = jslet.data.createDataset('transportTypeDs',fldCfg, {keyField: 'transportTypeId',codeField: 'transportTypeName', nameField: 'transportTypeName', autoRefreshHostDataset: true});

	// 用户
	fldCfg =[
	         { name: 'userId', type: 'S', displayWidth: 10, length: 30},
	         { name: 'userName', type: 'S', displayWidth: 10, length: 30},
	    ];
	DataSet.userDs = jslet.data.createDataset('userDs', fldCfg, {keyField: 'userId', codeField: 'userId', nameField: 'userName', autoRefreshHostDataset:true});

	/**
	 * 币别
	 */
	var currencyfldCfg = [
	     { name: 'currencyId', type: 'S', length: 12, label: '币种ID',visible : true},
	     { name: 'currencyCode', type: 'S', length: 12, label: '币种编码',visible : true},
         { name: 'currencyName',  type: 'S', length: 20, label: '币种名称',visible : true}
       ];
	DataSet.currencyDs = jslet.data.createDataset('currencyDs', currencyfldCfg,{keyField  : 'currencyId',codeField : 'currencyCode',nameField : 'currencyName',autoRefreshHostDataset: true});
	
	/**
	 * 支付方式基础资料
	 */
	var currencyfldCfg = [
      { name: 'payMethodId', type: 'S', length: 15, label: '支付方式ID',visible : true},
      { name: 'payMethodCode', type: 'S', length: 15, label: '支付方式编码',visible : true},
      { name: 'payMethodName',  type: 'S', length: 15, label: '支付方式名称',visible : true}
    ];
	DataSet.payMethodDs = jslet.data.createDataset('payMethodDs', currencyfldCfg,{keyField  : 'payMethodId',codeField : 'payMethodCode',nameField : 'payMethodName',autoRefreshHostDataset: true});
	
	

	var currencyfldCfg = [
      { name: 'feeId', type: 'S', length: 12, label: '费用ID',visible : true},
      { name: 'feeCode', type: 'S', length: 12, label: '费用编码',visible : true},
      { name: 'feeName',  type: 'S', length: 30, label: '费用名称',visible : true}
    ];
	DataSet.feeDs = jslet.data.createDataset('feeDs', currencyfldCfg,{keyField  : 'feeId',codeField : 'feeCode',nameField : 'feeName',autoRefreshHostDataset: true});
	
	
	//所属仓库
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			DataSet.branchDs.dataList(data);
		}
	});
	//客户缓存
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.customerDs.dataList(data);
		}
	});
	
	//目的地
	Cache.queryData("pub_destination").done(function(data){
		if(data){
    		DataSet.destinationDs.dataList(data);
    	}
	});
	//运输方式
	Cache.queryData("pub_transporttype").done(function(data){
		DataSet.transportTypeDs.dataList(data);
    });
	
	//用户
	Cache.queryData("pub_user").done(function(data){
		if(data){
    		DataSet.userDs.dataList(data);
    	}
	});
	
	
	// 支付币种
	Cache.queryData("pub_currency").done(function(data){
		if(data){
			DataSet.currencyDs.dataList(data);
    	}
	});
	// 支付方式
	Cache.queryData("pub_paymethod").done(function(data){
		if(data){
			DataSet.payMethodDs.dataList(data);
    	}
	});
	
	// 其他费用
	Cache.queryData("d_pub_fee").done(function(data){
		if(data){
			DataSet.feeDs.dataList(data);
    	}
	});
	
	module.exports = DataSet;
});