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
        
        //PDA设备管理
        'device': '/ttms/asset/device/src/device',
        'deviceget': '/ttms/asset/device/src/deviceget',
        'devicefix': '/ttms/asset/device/src/devicefix',
        'devicemonitor': '/ttms/asset/device/src/devicemonitor',
        
         //异常监控
        'exportscan':'/ttms/asset/exceptionmonitor/src/exportscan',
        //PAD主菜单权限
        'pdaprivilege': '/ttms/asset/pdaprivilege/src/pdaprivilege',
        'pdatenantprivilege': '/ttms/asset/pdaprivilege/src/pdatenantprivilege',
        'pdarole': '/ttms/asset/pdaprivilege/src/pdarole',
        'pdastaffrole': '/ttms/asset/pdaprivilege/src/pdastaffrole',
        'pdascan': '/ttms/asset/pdascan/src/pdascan'
    }
});

