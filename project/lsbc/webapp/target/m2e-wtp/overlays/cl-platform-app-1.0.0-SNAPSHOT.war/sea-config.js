/**
 * Title: 各个库的关联信息、版本信息
 * Author: honger.zheng
 * Date: 2015-01-14
 * */
seajs.config({
    alias: {
        //源码库配置
        'login': '/paas/asset/login/login',
        'index': '/paas/asset/index/index',
        'bizobjectmeta': '/paas/asset/bizobject/bizobjectmeta',
        'cacheconfig': '/paas/asset/bizobject/cacheconfig',
        'template': '/paas/asset/bizobject/template',
        'branch': '/paas/asset/bizobject/branch',
        'masterplate': '/paas/asset/bizobject/masterplate',
        'masterplatetree': '/paas/asset/bizobject/masterplatetree',
        'tenant': '/paas/asset/tenant/tenant',
        'tenantlogo': '/paas/asset/tenant/tenantlogo',
        'tenantstatistics': '/paas/asset/tenant/tenantstatistics',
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
