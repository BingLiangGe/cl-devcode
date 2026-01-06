/**
 * Title: 各个库的关联信息、版本信息
 * Author: honger.zheng
 * Date: 2015-01-14
 * */
seajs.config({
    alias: {
    	
    	//业务公用库
    	'bizutils': '/dbms/asset/common/bizutils',
    	
        //扫描
        'topiecesscan': '/dbms/asset/topiecesscan/topiecesscan',
        'pdascan': '/dbms/asset/pdascan/pdascan',
        
        //签收件管理
        'signbill': '/dbms/asset/signbill/signbill',
        'signbillquery': '/dbms/asset/signbill/signbillquery',
        
        //预分拣管理

        'presort': '/dbms/asset/presort/presort',

        //订单管理---客户费用统计
       'customerfeesstatistics': '/dbms/asset/order/customerfeesstatistics',
        //订单管理--客户货款统计
       'customerpaymentstatistics':'/dbms/asset/order/customerpaymentstatistics',
        //订单管理--签收率统计
        'signratestatistics' : '/dbms/asset/order/signratestatistics',
        //网点货量统计
        'branchshipmentsstatics':'/dbms/asset/branchstatistics/branchshipmentsstatics',
        //网点货款统计
        'branchpaymentstatistics':'/dbms/asset/branchstatistics/branchpaymentstatistics',
        
        'presort': '/dbms/asset/presort/presort',


        'customerfreight': '/dbms/asset/finance/customerfreight',
        'bizUtils': '/dbms/asset/common/bizutils',
        'presort': '/dbms/asset/presort/presort',
        	
        //回单管理
        'arrivalscan': '/dbms/asset/backbill/arrivalscan',
        'backbillquery': '/dbms/asset/backbill/backbillquery',
        'monitorofmidbranch': '/dbms/asset/backbill/monitorofmidbranch',
        'pickupscan': '/dbms/asset/backbill/pickupscan',
        'sendscan': '/dbms/asset/backbill/sendscan',
        'tocustomerscan': '/dbms/asset/backbill/tocustomerscan',
        

    	//订单管理
    	'orderadd': '/dbms/asset/order/orderadd',
    	'order': '/dbms/asset/order/order',

        
        //一、监控管理
    	//0. 订单明细费用相关（公共自定义控件）
        'orderdetailfee': '/dbms/asset/order/detail/orderdetailfee',
    	//0. 订单明细（公共自定义控件）
        'orderdetaildialog': '/dbms/asset/order/orderdetaildialog',
        //0. 账单明细（公共自定义控件）
        'accountsheetdetaildialog': '/dbms/asset/finance/accountsheetdetaildialog',
        //1. 订单监控
        'monitororder': '/dbms/asset/monitor/order/monitororder',
        //2. 收件监控
        'monitorreceiver': '/dbms/asset/monitor/contrast/receiver',
        //3. 到件监控
        'monitorarrive': '/dbms/asset/monitor/contrast/arrive',
        //3. 签收监控
        'monitorsign': '/dbms/asset/monitor/contrast/sign',
        //4. 派件监控
        'monitordispatch': '/dbms/asset/monitor/contrast/dispatch',
        //5. 发件监控
        'monitorsender': '/dbms/asset/monitor/contrast/sender',                
        //财务
        'accountsheet': '/dbms/asset/finance/accountsheet',
        'accountsheetaudit': '/dbms/asset/finance/accountsheetaudit',
        
        //财务
        'accountsheet': '/dbms/asset/finance/accountsheet',
        'accountsheetaudit': '/dbms/asset/finance/accountsheetaudit',
        //客户货款结算
        'goodspayment': '/dbms/asset/finance/goodspayment',
        	
        //货款管理
        'sendpiecesfee': '/dbms/asset/collectionfee/sendpiecesfee', 
        'goodspaymentaccount': '/dbms/asset/collectionfee/goodspaymentaccount',
        'goodspaymentreceive': '/dbms/asset/collectionfee/goodspaymentreceive', 
        'paymentsearch': '/dbms/asset/collectionfee/paymentsearch',
        // 订单功能的ds
        'order-common-ds': '/dbms/asset/common/order-common-ds',
        //省市区公共的ds
        'area-common-ds': '/dbms/asset/common/area-common-ds',
    	'quotepricesendfee': '/dbms/asset/quote/quotepricesendfee',
    	// 分拣地址关键字
    	'addkeyword': '/dbms/asset/addkeyword/addkeyword',
    	//基础资料报价
    	'quoteprice': '/dbms/asset/quote/quoteprice',
    	'quotepricesendfee': '/dbms/asset/quote/quotepricesendfee',
    	
    	//问题件
    	'troublepackage': '/dbms/asset/troublebill/troublepackage',
        'troublepackageadd': '/dbms/asset/troublebill/troublepackageadd',
        'troublepackagedispose': '/dbms/asset/troublebill/troublepackagedispose',
        
    	'quotepricesendfee': '/dbms/asset/quote/quotepricesendfee',
    	'trycalculation': '/dbms/asset/quote/trycalculation',
    	'quotepricequery': '/dbms/asset/quote/quotepricequery',
    	'quotepricetransitfee': '/dbms/asset/quote/quotepricetransitfee',
    	'sendregion': '/dbms/asset/quote/sendregion',
    	
    	 //dbms首页
        'welcome':'/dbms/asset/common/welcome', 
    	//目的区域维护
    	'targetregion': '/dbms/asset/quote/targetregion',
    	//客户组维护
    	'customergroupmaintain': '/dbms/asset/quote/customergroupmaintain',
    	//跟踪信息查询
    	'goodstrackquery': '/dbms/asset/goodstrack/goodstrackquery',
    	'accountsheetstatistics': '/dbms/asset/finance/accountsheetstatistics',	
		//测试
    	'test': '/dbms/asset/test/test'	,
    	//预付款
    	'advancepayaccount' : '/lsbc/asset/advancepay/advancepayaccount',
    	'rechargeadvancepay' : '/lsbc/asset/advancepay/rechargeadvancepay',
    	'advancepaystrikebalance' : '/lsbc/asset/advancepay/advancepaystrikebalance',
    	'advancepayquery' : '/lsbc/asset/advancepay/advancepayquery',
		'accountfeetype' : '/lsbc/asset/advancepay/accountfeetype',
		'sadvancepayaccount' : '/lsbc/asset/settlementadvancepay/sadvancepayaccount',
    	'srechargeadvancepay' : '/lsbc/asset/settlementadvancepay/srechargeadvancepay',
    	'sadvancepaystrikebalance' : '/lsbc/asset/settlementadvancepay/sadvancepaystrikebalance',
    	'sadvancepayquery' : '/lsbc/asset/settlementadvancepay/sadvancepayquery',
		
		//投诉
    	'complainttype' : '/lsbc/asset/complaint/complainttype',
    	'complaintquery' : '/lsbc/asset/complaint/complaintquery',
    	'complaintadd' : '/lsbc/asset/complaint/complaintadd',
    	'complaintdispose' : '/lsbc/asset/complaint/complaintdispose',
    	
        //物料管理
        'materialstockquery':'/lsbc/asset/material/materialstockquery',
        'materialapplicationaudit':'/lsbc/asset/material/materialapplicationaudit',
        'materialreceipts':'/lsbc/asset/material/materialreceipts',
        'materialapplication':'/lsbc/asset/material/materialapplication',
		'materialapplicationaudit':'/lsbc/asset/material/materialapplicationaudit',
		'materialreceipts':'/lsbc/asset/material/materialreceipts',
		'materialapplication':'/lsbc/asset/material/materialapplication',
        'materialrelease':'/lsbc/asset/material/materialrelease' ,
        'materialreleasequery':'/lsbc/asset/material/materialreleasequery' , 
        'materialreceiptadd':'/lsbc/asset/material/materialreceiptadd' , 
        'materialapplicationquery': '/lsbc/asset/material/materialapplicationquery',
        	
        // 运单管理
        'waybill': '/dbms/asset/waybill/waybillinput',
        'waybillquery': '/dbms/asset/waybill/waybillquery',
        //dbms首页
        'welcome':'/dbms/asset/common/welcome' , 
      
    }
});
