/**
 * Title: 各个库的关联信息、版本信息
 * Author: honger.zheng
 * Date: 2015-01-14
 * */
seajs.config({
    paths : {
        bui : 'gallery/bui4'
    },
    alias: {
    	//公用库配置
    	'$': 'jquery/jquery/2.1.0/jquery',
        '$indexeddb': 'jquery/indexeddb/1.0.0/indexeddb',
        '$slimscroll': 'jquery/slimscroll/1.3.3/slimscroll',
        '$imgareaselect': 'jquery/imgareaselect/0.9.10/imgareaselect',
        'underscore':'gallery/underscore/1.8.2/underscore',

        'handlebars': 'gallery/handlebars/1.0.2/handlebars',
        'highcharts': 'gallery/highcharts/2.3.5/highcharts',
        'bootstrap': 'gallery/bootstrap/3.0.0/bootstrap',
        'jslet-data': 'gallery/jslet/3.0.0/jslet-data',
        'jslet-ui': 'gallery/jslet/3.0.0/jslet-ui',
        'plupload': 'gallery/plupload/1.5.6/plupload',
        'queue': 'gallery/plupload/1.5.6/queue',
        'moment': 'gallery/moment/2.0.0/moment',
        'kindeditor': 'gallery/kindeditor/4.1.10/kindeditor',
        //公用库样式配置
        'css-main': 'asset/common/1.0.0/main.css',
        'css-resetui': 'asset/common/1.0.0/resetui.css',
        'css-default': 'asset/theme/default-1.0.1/default.css',
        'css-black': 'asset/theme/black-1.0.1/black.css',
        'css-blue': 'asset/theme/blue-1.0.1/blue.css',
        'css-bui': 'gallery/bui4/css/bs3/bui.css',
        //公用库接口
        'clui': 'cl-ued/src/clui',
        'common': 'cl-commonjs/src/common',
        'filter': 'cl-commonjs/src/filter',
        'datasetfactory': 'cl-commonjs/src/datasetfactory',
     }
});

seajs.use('filter');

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
    	'trycalculation': '/dbms/asset/quote/trycalculation',
    	'quotepricequery': '/dbms/asset/quote/quotepricequery',
    	//目的区域维护
    	'targetregion': '/dbms/asset/quote/targetregion',
    	//客户组维护
    	'customergroupmaintain': '/dbms/asset/quote/customergroupmaintain',
    }
});

