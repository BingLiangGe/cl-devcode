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
        
    	//单据设置
    	'billsset': '/tbms/asset/billsset/billsset',
    	
    	//业务公用库
    	'bizutils': '/tbms/asset/common/bizutils',
    	
        //运单管理
        'waybill': '/tbms/asset/waybill/waybill',
        'waybilladd': '/tbms/asset/waybill/waybilladd',
        'waybill-print': '/tbms/asset/waybill/waybill-print',
        'template-import': '/tbms/asset/waybill/template-import',
        'waybill-import': '/tbms/asset/waybill/waybill-import',
        'printtms':'/tbms/asset/printtms/printtms',
        'waybillaudit': '/tbms/asset/waybill/waybillaudit',
        'waybillchildbills': '/tbms/asset/waybill/waybillchildbills',
        'pickupdispatch': '/tbms/asset/waybill/pickupdispatch',
        'pickupdispatchadd': '/tbms/asset/waybill/pickupdispatchadd',
        'pickupmaintain': '/tbms/asset/waybill/pickupmaintain',
        'pickupdispatchbinding': '/tbms/asset/waybill/pickupdispatchbinding',
        'troublepackage': '/tbms/asset/waybill/troublepackage',
        'troublepackageadd': '/tbms/asset/waybill/troublepackageadd',
        'troublepackagedispose': '/tbms/asset/waybill/troublepackagedispose',
        
        //在途管理
        'gpsbinding':'/tbms/asset/gpsbinding/gpsbinding',
        'vehicleposition':'/tbms/asset/gpsbinding/vehicleposition',
        'goodstrackmodify':'/tbms/asset/goodstrack/goodstrackmodify',
        'goodstrackquery':'/tbms/asset/goodstrack/goodstrackquery',
        
        //车辆到达
        'vehiclearrive':'/tbms/asset/vehiclearrive/vehiclearrive',
        'goodsarrive':'/tbms/asset/goodsarrive/goodsarrive',
        'forecastarrival':'/tbms/asset/vehiclearrive/forecastarrival',
        
        //中转仓库管理
        'stock': '/tbms/asset/stock/stock',
        'sign': '/tbms/asset/sign/sign',
        'delivery': '/tbms/asset/delivery/delivery',
        'deliveryquery': '/tbms/asset/delivery/deliveryquery',
        'deliveryverify': '/tbms/asset/delivery/deliveryverify',
        
        //配载管理
        'affirmstowage': '/tbms/asset/affirmstowage/affirmstowage',
        'stowage': '/tbms/asset/stowage/stowage',
        'stowagedit': '/tbms/asset/stowagedit/stowagedit',
        'topeerorder': '/tbms/asset/topeerorder/topeerorder',
        'topeerorderquery': '/tbms/asset/topeerorder/topeerorderquery',
        'prestowage': '/tbms/asset/prestowage/prestowage',
        'shortline': '/tbms/asset/shortline/shortline',
        'shortlinedit': '/tbms/asset/shortlinedit/shortlinedit',
        
        
        //回单管理
        'pickupscan':'/tbms/asset/backbill/pickupscan',
        'arrivalscan':'/tbms/asset/backbill/arrivalscan',
        'sendscan':'/tbms/asset/backbill/sendscan',
        'tocustomerscan':'/tbms/asset/backbill/tocustomerscan',
        'monitorofbranch':'/tbms/asset/backbill/monitorofbranch',
        'monitorofmidbranch':'/tbms/asset/backbill/monitorofmidbranch',
        'backbillquery': '/tbms/asset/backbill/backbillquery',
        
        //费用报价
        'targetregion':'/tbms/asset/quote/targetregion',	
        'sendregion':'/tbms/asset/quote/sendregion',	
        'customergroupmaintain':'/tbms/asset/quote/customergroupmaintain',	
        'trycalculation':'/tbms/asset/quote/trycalculation',	
        'quoteprice':'/tbms/asset/quote/quoteprice',	
        'quotepricetransitfee':'/tbms/asset/quote/quotepricetransitfee',
        'quotepricesendfee':'/tbms/asset/quote/quotepricesendfee',
        'quotepricequery':'/tbms/asset/quote/quotepricequery',
        
        //备用金
        'pettycashbookadd':'/tbms/asset/pettycashbook/pettycashbookadd',	
        'pettycashbookquery':'/tbms/asset/pettycashbook/pettycashbookquery',	
        'pettycashbookstatistic':'/tbms/asset/pettycashbook/pettycashbookstatistic',	

         //月结单管理
	    'createmonthlybill': '/tbms/asset/monthlybillmanage/createmonthlybill',
	    'updatemonthlybill': '/tbms/asset/monthlybillmanage/updatemonthlybill',
	    'verifycancelmonthlybill': '/tbms/asset/monthlybillmanage/verifycancelmonthlybill',

        //回付单
        'backpaidcancel' : '/tbms/asset/backpaid/backpaidcancel',
        'backpaidlistadd' : '/tbms/asset/backpaid/backpaidlistadd',
        'backpaidmodify' : '/tbms/asset/backpaid/backpaidmodify',
        
        //中心财务管理
        'proceedsmanage': '/tbms/asset/financialcenter/proceedsmanage',
        'proceedscount': '/tbms/asset/financialcenter/proceedscount',
        'finroutepayableconfirm': '/tbms/asset/financialcenter/finroutepayableconfirm',
        'finRoutepayablestatistics': '/tbms/asset/financialcenter/finRoutepayablestatistics',
        'branchincomestatistics': '/tbms/asset/financialcenter/branchincomestatistics',
        //现金收支
        'sendepaycashconfirm': '/tbms/asset/cashinoutconfirm/sendepaycashconfirm',
        'topaycashconfirm': '/tbms/asset/cashinoutconfirm/topaycashconfirm',
        'cashadd': '/tbms/asset/cashinoutconfirm/cashadd',
        'backpaidcash': '/tbms/asset/cashinoutconfirm/backpaidcash',
        'monthlybill': '/tbms/asset/cashinoutconfirm/monthlybill',
        
        'expenddelivery': '/tbms/asset/cashinoutconfirm/expenddelivery',    
        'expendstowage': '/tbms/asset/cashinoutconfirm/expendstowage',
        'expendshipping': '/tbms/asset/cashinoutconfirm/expendshipping',
    
        //代收货款
        'sendpiecesfee': '/tbms/asset/collectionfee/sendpiecesfee',
        'sendgoodspayfeeconfirm': '/tbms/asset/collectionfee/sendgoodspayfeeconfirm',
        'goodspaymentaccount': '/tbms/asset/collectionfee/goodspaymentaccount',
        'goodspaymentreceive': '/tbms/asset/collectionfee/goodspaymentreceive',
        'sendgoodspayfeemodify': '/tbms/asset/collectionfee/sendgoodspayfeemodify',
        'paymentmonitor': '/tbms/asset/collectionfee/paymentmonitor',
        'paymentsearch': '/tbms/asset/collectionfee/paymentsearch',
        
        'tenantsetting': '/tbms/asset/tenantsetting/tenantsetting',
        
        //投诉管理
        'complaintquery':'/tbms/asset/complaint/complaintquery' , 
        
        //物料管理
        'materialstockquery':'/tbms/asset/material/materialstockquery',
    }
});

