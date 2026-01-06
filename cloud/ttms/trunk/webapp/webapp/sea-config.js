/**
 * Title: 各个库的关联信息、版本信息
 * Author: honger.zheng
 * Date: 2015-01-14
 * */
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

