
-- V 1.4.2.0----------------------------------------------------------------------------------------------
use `cl_paas`;


-- 统一消息服务的脚本
-- 移除用户表中推送账号字段
ALTER TABLE `cl_paas`.`pub_user` DROP COLUMN `pushaccount`;

-- 登录日志表中新增网点编号、推送账号及登录类型字段
ALTER TABLE `cl_paas`.`log_loginlog` ADD COLUMN `branchcode` varchar(30) NULL COMMENT '网点编号' after `tenantid`;
ALTER TABLE `cl_paas`.`log_loginlog` ADD COLUMN `pushaccount` varchar(45) NULL COMMENT 'APP云推送唯一值' after `clientip`;
ALTER TABLE `cl_paas`.`log_loginlog` ADD COLUMN `clienttype` varchar(10) NULL COMMENT '客户端登录类型，B：浏览器，M.I：IOS手机客户端，M.A：Android手机客户端' after `pushaccount`;
	
-- bug2983 移除客户类型、车辆类型的财务中心字段【需要手工删除线上的数据】 
ALTER TABLE `cl_paas`.`pub_customertype` DROP COLUMN `branchcode`; 

-- 菜单自动打开功能（task id：761）
ALTER TABLE `cl_paas`.`ui_menu` ADD autoopen TINYINT(1) DEFAULT '0' COMMENT 'autoopen#是否打开';

