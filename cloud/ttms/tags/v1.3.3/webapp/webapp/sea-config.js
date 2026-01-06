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
        
        //PDA设备管理
        'device': '/ttms/asset/device/device',
        'deviceget': '/ttms/asset/device/deviceget',
        'devicefix': '/ttms/asset/device/devicefix',
        'devicemonitor': '/ttms/asset/device/devicemonitor',
        
         //异常监控
        'exportscan':'/ttms/asset/exceptionmonitor/exportscan',
        //PAD主菜单权限
        'pdaprivilege': '/ttms/asset/pdaprivilege/pdaprivilege',
        'pdatenantprivilege': '/ttms/asset/pdaprivilege/pdatenantprivilege',
        'pdarole': '/ttms/asset/pdaprivilege/pdarole',
        'pdastaffrole': '/ttms/asset/pdaprivilege/pdastaffrole',
        'pdascan': '/ttms/asset/pdascan/pdascan'
    }
});

