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
        'emqttws': 'gallery/emqttd/1.0.0/mqttws',
        'xlsx': 'gallery/xlsx/1.3.2/xlsx',
        'ckeditor': 'gallery/ckeditor/ckeditor',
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
        'bizcommon': 'cl-commonjs/src/bizcommon',
        'filter': 'cl-commonjs/src/filter',
     }
});

seajs.config({
    alias: {
    	//业务公用库
    	//xxx管理
        //'xxx': '/boss/asset/xxx/xxx'
    	//群发消息/    
       'bulkmessaging': '/boss/asset/onlinemessage/bulkmessaging',
       //群发消息查询:
       'bulkmessagingquery':'/boss/asset/onlinemessage/bulkmessagingquery',
       //消息查询
       'msgpublishquery': '/boss/asset/onlinemessage/msgpublishquery',
       //问题反馈
	   'problemadd': '/boss/asset/problemfeedback/problemadd',
	   'problemquery': '/boss/asset/problemfeedback/problemquery',
	   'problemhandle': '/boss/asset/problemfeedback/problemhandle',
	   //版本更新
	   'versionupdate':'/boss/asset/versionmanagement/versionupdate',
	   //重置用户密码
	   'resetpwd': '/boss/asset/resetpwd/resetpwd',
	    //系统登录日志
	   'sysloginlog': '/boss/asset/syslog/sysloginlog',
	   //消息发布明细dialog
	   'msgpublishdetaildialog':'/boss/asset/onlinemessage/msgpublishdetaildialog',
    }
});


if(!~location.href.indexOf('?ondevelop')){
	
	seajs.config({
		alias: {
	        'clui': 'cl-ued/dist/1.0.3/clui-debug',
	        'common': 'cl-commonjs/dist/1.1.3/common-debug',
	        'bizcommon': 'cl-commonjs/dist/1.1.3/bizcommon-debug',
	        'filter': 'cl-commonjs/dist/1.1.3/filter-debug'
		}
	});
	
}

seajs.use('filter');

