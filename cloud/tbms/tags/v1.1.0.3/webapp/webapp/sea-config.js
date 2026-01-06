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
        'class':'arale/class/1.1.0/class',
        'events':'arale/events/1.1.0/events',
        'base':'arale/base/1.1.1/base',
        'dnd':'arale/dnd/1.0.0/dnd',
        'utils': 'cl-commonjs/utils/1.0.0/utils',
        'bizcache': 'cl-commonjs/cache/1.0.0/bizcache',
        'datasetfactory': 'cl-commonjs/datasetfactory/1.0.0/datasetfactory',
        'filter': 'cl-commonjs/filter/1.0.0/filter',
        'synchronizer': 'cl-commonjs/synchronizer/1.0.0/synchronizer',
        'filesystem': 'cl-commonjs/filesystem/0.4.3/filesystem',
        'clui': 'cl-ued/clui/1.0.0/clui',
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
        'css-bootstrap': 'gallery/bootstrap/3.0.0/css/bootstrap.css',
        'css-bootstrap-theme': 'gallery/bootstrap/3.0.0/css/bootstrap-theme.css',
        'css-dpl': 'gallery/bui4/css/dpl.css',
        'css-bui': 'gallery/bui4/css/bs3/bui.css',
        'css-font-awesome': 'gallery/font-awesome/4.0.2/css/font-awesome.min.css',
        'css-default': 'asset/theme/default/default.css',
        'css-black': 'asset/theme/black/black.css',
        'css-blue': 'asset/theme/blue/blue.css',
        'css-resetui': 'asset/common/1.0.0/resetui.css',
        //公用库样式配置debug库
        'css-bootstrap-debug': 'gallery/bootstrap/3.0.0/css/bootstrap-debug.css',
        'css-bootstrap-theme-debug': 'gallery/bootstrap/3.0.0/css/bootstrap-theme-debug.css'
         }
});

seajs.use('filter');

seajs.config({
    alias: {
        
//        //源码库配置
//        'login': '/tbms/asset/login/src/login',
//        'index': '/tbms/asset/index/src/index',
//        'welcome': '/tbms/asset/index/src/welcome',
//        'bizobjectmeta': '/tbms/asset/bizobject/src/bizobjectmeta',
//        'cacheconfig': '/tbms/asset/bizobject/src/cacheconfig',
//        'template': '/tbms/asset/bizobject/src/template',
//        'masterplate': '/tbms/asset/bizobject/src/masterplate',
//        'tenant': '/tbms/asset/tenant/src/tenant',
//        'tenantlogo': '/tbms/asset/tenant/src/tenantlogo',
//        'sequencerule': '/tbms/asset/sequencerule/src/sequencerule',
//        'bulletin': '/tbms/asset/bulletin/src/bulletin',
//        'menu': '/tbms/asset/ui/src/menu',
//        'userpwd': '/tbms/asset/user/src/userpwd',
//        'destination': '/tbms/asset/bizobject/src/destination',
//        'companyarea':'/tbms/asset/bizobject/src/companyarea',
//        'department':'/tbms/asset/bizobject/src/department',
//        'resetpwd': '/tbms/asset/user/src/resetpwd',

    	//业务公用库
    	'bizutils': '/tbms/asset/common/src/bizutils',
    	
        //运单管理
        'waybill': '/tbms/asset/waybill/src/waybill',
        'waybilladd': '/tbms/asset/waybill/src/waybilladd',
        'waybill-print': '/tbms/asset/waybill/src/waybill-print',
        'template-import': '/tbms/asset/waybill/src/template-import',
        'waybill-import': '/tbms/asset/waybill/src/waybill-import',
        'printtms':'/tbms/asset/printtms/src/printtms',
        'waybillaudit': '/tbms/asset/waybill/src/waybillaudit',
        'waybillchildbills': '/tbms/asset/waybill/src/waybillchildbills',
        'pickupdispatch': '/tbms/asset/waybill/src/pickupdispatch',
        'pickupdispatchadd': '/tbms/asset/waybill/src/pickupdispatchadd',
        'pickupmaintain': '/tbms/asset/waybill/src/pickupmaintain',
        'pickupdispatchbinding': '/tbms/asset/waybill/src/pickupdispatchbinding',
        'troublepackage': '/tbms/asset/waybill/src/troublepackage',
        'troublepackageadd': '/tbms/asset/waybill/src/troublepackageadd',
        'troublepackagedispose': '/tbms/asset/waybill/src/troublepackagedispose',
        
        //在途管理
        'gpsbinding':'/tbms/asset/gpsbinding/src/gpsbinding',
        'vehicleposition':'/tbms/asset/gpsbinding/src/vehicleposition',
        'goodstrackmodify':'/tbms/asset/goodstrack/src/goodstrackmodify',
        'goodstrackquery':'/tbms/asset/goodstrack/src/goodstrackquery',
        
        //车辆到达
        'vehiclearrive':'/tbms/asset/vehiclearrive/src/vehiclearrive',
        'goodsarrive':'/tbms/asset/goodsarrive/src/goodsarrive',
        'forecastarrival':'/tbms/asset/vehiclearrive/src/forecastarrival',
        
        //中转仓库管理
        'stock': '/tbms/asset/stock/src/stock',
        'sign': '/tbms/asset/sign/src/sign',
        'delivery': '/tbms/asset/delivery/src/delivery',
        'deliveryquery': '/tbms/asset/delivery/src/deliveryquery',
        'deliveryverify': '/tbms/asset/delivery/src/deliveryverify',
        
        //配载管理
        'affirmstowage': '/tbms/asset/affirmstowage/src/affirmstowage',
        'stowage': '/tbms/asset/stowage/src/stowage',
        'stowagedit': '/tbms/asset/stowagedit/src/stowagedit',
        'topeerorder': '/tbms/asset/topeerorder/src/topeerorder',
        'topeerorderquery': '/tbms/asset/topeerorder/src/topeerorderquery',
        'prestowage': '/tbms/asset/prestowage/src/prestowage',
        'shortline': '/tbms/asset/shortline/src/shortline',
        'shortlinedit': '/tbms/asset/shortlinedit/src/shortlinedit',
        
        
        //回单管理
        'pickupscan':'/tbms/asset/backbill/src/pickupscan',
        'arrivalscan':'/tbms/asset/backbill/src/arrivalscan',
        'sendscan':'/tbms/asset/backbill/src/sendscan',
        'tocustomerscan':'/tbms/asset/backbill/src/tocustomerscan',
        'monitorofbranch':'/tbms/asset/backbill/src/monitorofbranch',
        'monitorofmidbranch':'/tbms/asset/backbill/src/monitorofmidbranch',
        'backbillquery': '/tbms/asset/backbill/src/backbillquery',
        
//        //公告管理
//        'bulletinadd': '/tbms/asset/bulletin/src/bulletinadd',
//        'bulletinquery': '/tbms/asset/bulletin/src/bulletinquery',
//        'bulletinupdate': '/tbms/asset/bulletin/src/bulletinupdate',
//        
//        //权限配置
//        'branchauth': '/tbms/asset/permission/src/branchauth',
//        'role': '/tbms/asset/permission/src/role',
//        'userauth': '/tbms/asset/permission/src/userauth',
//        	
//        //打印设置
//        'printvoucher':'/tbms/asset/printvoucher/src/printvoucher',
//        'editprintvoucher':'/tbms/asset/printvoucher/src/editprintvoucher',
        
        //费用报价
        'targetregion':'/tbms/asset/quote/src/targetregion',	
        'sendregion':'/tbms/asset/quote/src/sendregion',	
        'customergroupmaintain':'/tbms/asset/quote/src/customergroupmaintain',	
        'trycalculation':'/tbms/asset/quote/src/trycalculation',	
        'quoteprice':'/tbms/asset/quote/src/quoteprice',	
        'quotepricetransitfee':'/tbms/asset/quote/src/quotepricetransitfee',
        'quotepricesendfee':'/tbms/asset/quote/src/quotepricesendfee',
        'quotepricequery':'/tbms/asset/quote/src/quotepricequery',
        
        //备用金
        'pettycashbookadd':'/tbms/asset/pettycashbook/src/pettycashbookadd',	
        'pettycashbookquery':'/tbms/asset/pettycashbook/src/pettycashbookquery',	
        'pettycashbookstatistic':'/tbms/asset/pettycashbook/src/pettycashbookstatistic',	

//        //PDA设备管理
//        'device': '/tbms/asset/device/src/device',
//        'deviceget': '/tbms/asset/device/src/deviceget',
//        'devicefix': '/tbms/asset/device/src/devicefix',
//        'devicemonitor': '/tbms/asset/device/src/devicemonitor',
        
         //月结单管理
	    'createmonthlybill': '/tbms/asset/monthlybillmanage/src/createmonthlybill',
	    'updatemonthlybill': '/tbms/asset/monthlybillmanage/src/updatemonthlybill',
	    'verifycancelmonthlybill': '/tbms/asset/monthlybillmanage/src/verifycancelmonthlybill',

        //回付单
        'backpaidcancel' : '/tbms/asset/backpaid/src/backpaidcancel',
        'backpaidlistadd' : '/tbms/asset/backpaid/src/backpaidlistadd',
        'backpaidmodify' : '/tbms/asset/backpaid/src/backpaidmodify',
        
        //中心财务管理
        'proceedsmanage': '/tbms/asset/financialcenter/src/proceedsmanage',
        'proceedscount': '/tbms/asset/financialcenter/src/proceedscount',
        'finroutepayableconfirm': '/tbms/asset/financialcenter/src/finroutepayableconfirm',
        'finRoutepayablestatistics': '/tbms/asset/financialcenter/src/finRoutepayablestatistics',
        'branchincomestatistics': '/tbms/asset/financialcenter/src/branchincomestatistics',
        //现金收支
        'sendepaycashconfirm': '/tbms/asset/cashinoutconfirm/src/sendepaycashconfirm',
        'topaycashconfirm': '/tbms/asset/cashinoutconfirm/src/topaycashconfirm',
        'cashadd': '/tbms/asset/cashinoutconfirm/src/cashadd',
        'backpaidcash': '/tbms/asset/cashinoutconfirm/src/backpaidcash',
        'monthlybill': '/tbms/asset/cashinoutconfirm/src/monthlybill',
        
        'expenddelivery': '/tbms/asset/cashinoutconfirm/src/expenddelivery',    
        'expendstowage': '/tbms/asset/cashinoutconfirm/src/expendstowage',
        'expendshipping': '/tbms/asset/cashinoutconfirm/src/expendshipping',
    
        //代收货款
        'sendpiecesfee': '/tbms/asset/collectionfee/src/sendpiecesfee',
        'sendgoodspayfeeconfirm': '/tbms/asset/collectionfee/src/sendgoodspayfeeconfirm',
        'goodspaymentaccount': '/tbms/asset/collectionfee/src/goodspaymentaccount',
        'goodspaymentreceive': '/tbms/asset/collectionfee/src/goodspaymentreceive',
        'sendgoodspayfeemodify': '/tbms/asset/collectionfee/src/sendgoodspayfeemodify',
        'paymentmonitor': '/tbms/asset/collectionfee/src/paymentmonitor',
        'paymentsearch': '/tbms/asset/collectionfee/src/paymentsearch',
        
//         //异常监控
//        'exportscan':'/tbms/asset/exceptionmonitor/src/exportscan',
//        //PAD主菜单权限
//        'pdaprivilege': '/tbms/asset/padprivilege/src/pdaprivilege',
//        'pdatenantprivilege': '/tbms/asset/padprivilege/src/pdatenantprivilege',
//        'pdarole': '/tbms/asset/padprivilege/src/pdarole',
//        'pdastaffrole': '/tbms/asset/padprivilege/src/pdastaffrole'
    }
});

