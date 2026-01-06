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


if(location.href.indexOf('?online') != -1){
	
	seajs.config({
		alias: {
			'clui': 'cl-ued/dist/1.0.1/clui',
			'login': 'paas/login/1.0.0/login',
			'index': 'paas/index/1.0.0/index',
			'welcome': 'paas/index/1.0.0/welcome',
		}
	});
	
}else{
	
	seajs.config({
	    alias: {
	        //源码库配置
	        'login': '/paas/asset/login/login',
	        'index': '/paas/asset/index/index',
	        'welcome': '/paas/asset/index/welcome',
	        'bizobjectmeta': '/paas/asset/bizobject/bizobjectmeta',
	        'cacheconfig': '/paas/asset/bizobject/cacheconfig',
	        'template': '/paas/asset/bizobject/template',
	        'branch': '/paas/asset/bizobject/branch',
	        'masterplate': '/paas/asset/bizobject/masterplate',
	        'masterplatetree': '/paas/asset/bizobject/masterplatetree',
	        'tenant': '/paas/asset/tenant/tenant',
	        'tenantlogo': '/paas/asset/tenant/tenantlogo',
	        'sequencerule': '/paas/asset/sequencerule/sequencerule',
	        'menu': '/paas/asset/ui/menu',
	        'userpwd': '/paas/asset/user/userpwd',
	        'resetpwd': '/paas/asset/user/resetpwd',


	        'destination': '/paas/asset/bizobject/destination',
	        'companyarea':'/paas/asset/bizobject/companyarea',
	        'department':'/paas/asset/bizobject/department',
	        'bulletin': '/paas/asset/bulletin/bulletin',
	        'branchquery': '/paas/asset/bizobject/branchquery',
        
	        'tenantset': '/paas/asset/bizobject/tenantset',

	        //公告管理
	        'bulletinadd': '/paas/asset/bulletin/bulletinadd',
	        'bulletinquery': '/paas/asset/bulletin/bulletinquery',
	        'bulletinupdate': '/paas/asset/bulletin/bulletinupdate',
	        
	        //权限配置
	        'branchauth': '/paas/asset/permission/branchauth',
	        'role': '/paas/asset/permission/role',
	        'userauth': '/paas/asset/permission/userauth',
	        	
	        //打印设置
	        'printvoucher':'/paas/asset/printvoucher/printvoucher',
	        'editprintvoucher':'/paas/asset/printvoucher/editprintvoucher',
	        'printreport':'/paas/asset/printvoucher/printreport',
	        
	        //导入配置
	        'importtemplate':'/paas/asset/dataimport/importtemplate',
	        'importdata':'/paas/asset/dataimport/importdata',
	        //消息推送

	        'pushmanage':'/paas/asset/pushmessage/pushmanage',
	        
	        //日志
	        'loginlog':'/paas/asset/log/loginlog',
	       //操作日志 	       	
		    'bizlog':'/paas/asset/bizlog/bizlog',	
           //任务调度
		    'jobdefination':'/paas/asset/schedule/jobdefination',
		    'jobschedule':'/paas/asset/schedule/jobschedule',
	    }
	});
	
}

seajs.use('filter');
