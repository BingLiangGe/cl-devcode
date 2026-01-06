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
        'drag': 'cl-commonjs/utils/1.0.0/drag',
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

seajs.config({
    alias: {
    
        //源码库配置
        'login': '/paas/asset/login/src/login',
        'index': '/paas/asset/index/src/index',
        'welcome': '/paas/asset/index/src/welcome',
        'bizobjectmeta': '/paas/asset/bizobject/src/bizobjectmeta',
        'cacheconfig': '/paas/asset/bizobject/src/cacheconfig',
        'template': '/paas/asset/bizobject/src/template',
        'branch': '/paas/asset/bizobject/src/branch',
        'masterplate': '/paas/asset/bizobject/src/masterplate',
        'masterplatetree': '/paas/asset/bizobject/src/masterplatetree',
        'tenant': '/paas/asset/tenant/src/tenant',
        'tenantlogo': '/paas/asset/tenant/src/tenantlogo',
        'sequencerule': '/paas/asset/sequencerule/src/sequencerule',
        'menu': '/paas/asset/ui/src/menu',
        'userpwd': '/paas/asset/user/src/userpwd',
        'resetpwd': '/paas/asset/user/src/resetpwd',

        'destination': '/paas/asset/bizobject/src/destination',
        'companyarea':'/paas/asset/bizobject/src/companyarea',
        'department':'/paas/asset/bizobject/src/department',
        'bulletin': '/paas/asset/bulletin/src/bulletin',
        'branchquery': '/paas/asset/bizobject/src/branchquery',

        //公告管理
        'bulletinadd': '/paas/asset/bulletin/src/bulletinadd',
        'bulletinquery': '/paas/asset/bulletin/src/bulletinquery',
        'bulletinupdate': '/paas/asset/bulletin/src/bulletinupdate',
        
        //权限配置
        'branchauth': '/paas/asset/permission/src/branchauth',
        'role': '/paas/asset/permission/src/role',
        'userauth': '/paas/asset/permission/src/userauth',
        	
        //打印设置
        'printvoucher':'/paas/asset/printvoucher/src/printvoucher',
        'editprintvoucher':'/paas/asset/printvoucher/src/editprintvoucher',
        'printreport':'/paas/asset/printvoucher/src/printreport',
        
        //导入配置
        'importtemplate':'/paas/asset/dataimport/src/importtemplate',
        'importdata':'/paas/asset/dataimport/src/importdata',
        //消息推送
        'pushmanage':'/paas/asset/pushmessage/src/pushmanage' 		
    }
});
seajs.use('filter');
