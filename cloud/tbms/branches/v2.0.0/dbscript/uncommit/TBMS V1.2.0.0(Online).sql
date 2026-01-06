/* 
 * Feature ID: 569
 * Bugzilla ID: N/A
 * Author: Lmiky Lin
 * Date: 2015/07/09
 * Description: 添加“用户登录日志”功能 * 
 * ----------lmiky-SQL-start----------
*/


/*创建登录日志表*/
create table `cl_tms`.`log_loginlog`
(
   logid                int not null auto_increment comment 'logId#日志ID',
   tenantid             int not null comment 'tenantId#租户ID',
   userid               int not null comment 'userId#用户ID',
   username             varchar(32) not null comment 'userName#用户名称',
   usercode             varchar(32) not null comment 'userCode#用户编码',
   logintime            datetime not null comment 'logintTime#登录时间',
   logouttime           datetime comment 'logoutTime#退出时间',
   productcode          varchar(32) not null comment 'productCode#产品编码',
   token                varchar(64) not null comment 'token#会话令牌',
   clientip             varchar(32) not null comment 'clientIp#客户端IP地址',
   primary key (logid)
);

alter table `cl_tms`.`log_loginlog` comment '用户登录日志';


/*菜单*/
insert into `cl_tms`.`ui_menu` (`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`) values('PAAS','登录日志','13',NULL,'../log/loginlog.html',NULL,'log_loginlog','query','6','1');
update `cl_tms`.`ui_menu` set menucode = menuid where menuname = '登录日志';


/*插入数据到业务对象表*/
insert into `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('0','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('43','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('46','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('47','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);


/*插入数据到业务字段*/
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('0','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('0','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('0','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('0','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('0','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('0','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('0','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('0','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('0','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('0','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('43','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('43','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('43','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('43','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('43','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('43','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('43','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('43','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('43','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('43','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('46','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('46','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('46','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('46','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('46','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('46','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('46','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('46','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('46','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('46','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('47','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('47','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('47','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('47','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('47','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('47','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('47','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('47','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('47','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('47','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');

/*权限*/
insert into `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) values('0','log_loginlog','query','登录日志','登录日志');

/* ----------lmiky-SQL-end----------*/

/* 
 * Feature ID: 574
 * Bugzilla ID: N/A
 * Author: summer.wu
 * Date: 2015/07/10
 * Description: 装车扫描编写基本完成
 * SQL: 无SQL
*/

/*
Feature ID:574
Author:Summer.Wu
Description: 1,卸车扫描基本完成；2，接货扫描基本完成；
SQL: -----------------------SummerSqlStart---------------------
*/
ALTER TABLE `cl_tms`.`st_delivery` ADD COLUMN `truckno` VARCHAR(60) NULL COMMENT 'truckNo#车辆编号';
ALTER TABLE `cl_tms`.`sw_stowage` ADD COLUMN `truckno` VARCHAR(60) NULL COMMENT 'truckNo#车辆编号';
ALTER TABLE `cl_tms`.`wb_pickupdispatch` ADD COLUMN `truckno` VARCHAR(60) NULL COMMENT 'truckNo#车辆编号';
ALTER TABLE `cl_tms`.`st_goodsarrival` ADD COLUMN `truckno` VARCHAR(60) NULL COMMENT 'truckNo#车辆编号';
-- ---------------------SummerSqlEnd---------------------


/* 
 * Feature ID: 573
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/14
 * Change Description: 新增送货登记、回单（收、发、到、返）扫描业务功能 - 无SQL脚本
*/
-------------------------------------------


/* 
 * Feature ID: ：560
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/14
 * Change Description: 到货是否必须做车辆到达确认的节点控制配置
*/
ALTER TABLE `cl_tms`.`st_vehiclearrival` ADD COLUMN `ignorearrivalstate` TINYINT(4) NULL DEFAULT '0' COMMENT 'ignoreArrivalState#忽略车辆到达状态#可选值：0- 不忽略；1-忽略' AFTER `createtime`;

UPDATE `cl_tms`.`st_vehiclearrival` SET ignorearrivalstate = 0;

INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `remark`) VALUES (0, 'st_vehiclearrival', 'ignoreArrivalState', '忽略到达状态', 'N', 'ignorearrivalstate', 4, 'ignoreArrivalState');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `remark`) VALUES (43, 'st_vehiclearrival', 'ignoreArrivalState', '忽略到达状态', 'N', 'ignorearrivalstate', 4, 'ignoreArrivalState');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `remark`) VALUES (46, 'st_vehiclearrival', 'ignoreArrivalState', '忽略到达状态', 'N', 'ignorearrivalstate', 4, 'ignoreArrivalState');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `remark`) VALUES (47, 'st_vehiclearrival', 'ignoreArrivalState', '忽略到达状态', 'N', 'ignorearrivalstate', 4, 'ignoreArrivalState');

/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/15
 * Change Description: 租户设置Mapper文件中新增goodsArrivalType字段 - 无SQL脚本
*/


/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/15
 * Change Description: 修改到货是否需要先到车设置从数据库中读取 - 无SQL脚本
*/

/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/15
 * Change Description: 优化库存查询SQL - 无SQL脚本
*/

/*
添加 租户设置对象
*/
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `dbpk`) VALUES 
(0, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(43, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(46, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(47, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno');

/*
添加 租户设置编辑权限
*/
INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES 
(0, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(43, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(46, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(47, 'tenantset_menu', 'tenantset_edit', '租户设置编辑');

/*
添加 单据设置业务对象
*/
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `dbpk`) VALUES 
(0, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(43, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(46, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(47, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno');

/*
添加 单号设置编辑权限
*/
INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES 
(0, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(43, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(46, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(47, 'billsset_menu', 'billsset_edit', '单号设置编辑');

/*
添加 单号设置查询权限
*/
INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES 
(0, 'billsset_menu', 'billsset_query', '单号设置查询'),
(43, 'billsset_menu', 'billsset_query', '单号设置查询'),
(46, 'billsset_menu', 'billsset_query', '单号设置查询'),
(47, 'billsset_menu', 'billsset_query', '单号设置查询');

/*
添加 租户设置 菜单
*/
insert into `cl_tms`.`ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`) values('171','TBMS','171','租户设置','15',NULL,'../bizobject/tenantset.html',NULL,'tenantset_menu',NULL,'0','1');

/*
添加 单据设置 菜单
*/
insert into `cl_tms`.`ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`) values('173','TBMS','173','单据设置','15',NULL,'/tbms/view/billsset/billsset.html',NULL,'billsset_menu',NULL,'0','1');

/* 
 * Feature ID: 586
 * Bugzilla ID: N/A
 * Author: Elvis.cai
 * Date: 2015/07/16
 * Change Description: 所属供应商取消必填，联系人、联系电话 改为必填；
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0 WHERE tenantid = 43 AND bocode ='pub_vehicle' AND fieldtype=0 AND fieldcode ='supplierId';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 1 WHERE tenantid = 43 AND bocode ='pub_vehicle' AND fieldtype = 0 AND fieldcode = 'tel';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 1 WHERE tenantid = 43 AND bocode = 'pub_vehicle' AND fieldtype = 0 AND fieldcode = 'contactor';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0 WHERE tenantid = 0 AND bocode ='pub_vehicle' AND fieldtype=0 AND fieldcode ='supplierId';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 1 WHERE tenantid = 0 AND bocode ='pub_vehicle' AND fieldtype = 0 AND fieldcode = 'tel';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 1 WHERE tenantid = 0 AND bocode = 'pub_vehicle' AND fieldtype = 0 AND fieldcode = 'contactor';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0 WHERE tenantid = 46 AND bocode ='pub_vehicle' AND fieldtype=0 AND fieldcode ='supplierId';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 1 WHERE tenantid = 46 AND bocode ='pub_vehicle' AND fieldtype = 0 AND fieldcode = 'tel';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 1 WHERE tenantid = 46 AND bocode = 'pub_vehicle' AND fieldtype = 0 AND fieldcode = 'contactor';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0 WHERE tenantid = 47 AND bocode ='pub_vehicle' AND fieldtype=0 AND fieldcode ='supplierId';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 1 WHERE tenantid = 47 AND bocode ='pub_vehicle' AND fieldtype = 0 AND fieldcode = 'tel';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 1 WHERE tenantid = 47 AND bocode = 'pub_vehicle' AND fieldtype = 0 AND fieldcode = 'contactor';


ALTER TABLE `cl_tms`.`pub_vehicle`   
  CHANGE `supplierid` `supplierid` INT(11) NULL   COMMENT 'supplierId#所属供应商',
  CHANGE `contactor` `contactor` VARCHAR(30) CHARSET utf8 COLLATE utf8_general_ci NOT NULL   COMMENT 'contactor#联系人';
  
   /* 
 * Feature ID: 582
 * Bugzilla ID: N/A
 * Author: Elvis.cai
 * Date: 2015/07/17
 * Change Description: 新增用户和外部用户定义密码、重置用户密码的默认值、设置方式等修改
*/
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0,disabled = 1,visible = 1,editcontrol = 'DBText' WHERE  bocode = 'pub_user' AND fieldcode = 'password' AND tenantid = 0;
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0,disabled = 1,visible = 1,editcontrol = 'DBText' WHERE  bocode = 'pub_user' AND fieldcode = 'password' AND tenantid = 43;
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0,disabled = 1,visible = 1,editcontrol = 'DBText' WHERE  bocode = 'pub_user' AND fieldcode = 'password' AND tenantid = 46;
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0,disabled = 1,visible = 1,editcontrol = 'DBText' WHERE  bocode = 'pub_user' AND fieldcode = 'password' AND tenantid = 47;
  
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0,disabled = 1,visible = 1,editcontrol = 'DBText' WHERE  bocode = 'pub_user_customer' AND fieldcode = 'password' AND tenantid = 0;
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0,disabled = 1,visible = 1,editcontrol = 'DBText' WHERE  bocode = 'pub_user_customer' AND fieldcode = 'password' AND tenantid = 43;
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0,disabled = 1,visible = 1,editcontrol = 'DBText' WHERE  bocode = 'pub_user_customer' AND fieldcode = 'password' AND tenantid = 46;
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0,disabled = 1,visible = 1,editcontrol = 'DBText' WHERE  bocode = 'pub_user_customer' AND fieldcode = 'password' AND tenantid = 47;
  
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0  WHERE bocode = 'pub_user' AND fieldcode = 'tel' AND tenantid = 0;
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0  WHERE bocode = 'pub_user' AND fieldcode = 'tel' AND tenantid = 43;
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0  WHERE bocode = 'pub_user' AND fieldcode = 'tel' AND tenantid = 46;
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0  WHERE bocode = 'pub_user' AND fieldcode = 'tel' AND tenantid = 47;
  
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0  WHERE bocode = 'pub_user_customer' AND fieldcode = 'tel' AND tenantid = 0;
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0  WHERE bocode = 'pub_user_customer' AND fieldcode = 'tel' AND tenantid = 43;
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0  WHERE bocode = 'pub_user_customer' AND fieldcode = 'tel' AND tenantid = 46;
  UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0  WHERE bocode = 'pub_user_customer' AND fieldcode = 'tel' AND tenantid = 47;
  
   /* 
 * Feature ID: 567
 * Bugzilla ID: N/A
 * Author: Elvis.cai
 * Date: 2015/07/20
 * Change Description: 打印：月结清单、回付清单打印模板的设置
*/
CREATE VIEW `cl_tms`.`view_monthlybill` AS 
SELECT monthbill.tenantid,monthbill.customername,monthbill.monthlybillno,monthbill.monthlyamount,monthbill.createtime, 
detail.waybillno,waybill.createtime AS createtimedetail,waybill.prepaidamount,waybill.receivercustomer,waybill.receiverdestination,waybill.receiverbranch,waybill.remark, 
pb.branchname AS receiverbranchname,pd.destinationname AS receiverdestinationname 
FROM cl_tms.fin_monthlybill monthbill 
INNER JOIN cl_tms.fin_monthlybilldetail detail ON monthbill.monthlybillno = detail.monthlybillno AND monthbill.tenantid = detail.tenantid 
INNER JOIN cl_tms.wb_waybill waybill ON detail.waybillno=waybill.waybillno AND detail.tenantid=waybill.tenantid 
INNER JOIN cl_tms.pub_branch pb ON waybill.senderbranch = pb.branchcode AND waybill.tenantid= pb.tenantid 
INNER JOIN cl_tms.pub_destination pd ON waybill.receiverdestination = pd.destinationcode AND waybill.tenantid= pd.tenantid;

CREATE VIEW `cl_tms`.`view_backpaid` AS 
SELECT paid.tenantid,paid.backpaidlistno,paid.backpaidamount backpaidamount,paid.customername,paid.createtime AS createtime, 
detail.waybillno,waybill.createtime AS createtimedetail,waybill.backpaidamount AS backpaidamountdetail,waybill.receivercustomer,waybill.receiverdestination,waybill.receiverbranch,waybill.remark, 
pb.branchname AS receiverbranchname,pd.destinationname AS receiverdestinationname 
FROM cl_tms.fin_backpaidlist paid 
INNER JOIN cl_tms.fin_backpaiddetail detail ON paid.backpaidlistno=detail.backpaidlistno AND paid.tenantid=detail.tenantid 
INNER JOIN cl_tms.wb_waybill waybill ON detail.waybillno=waybill.waybillno AND detail.tenantid=waybill.tenantid 
INNER JOIN cl_tms.pub_branch pb ON waybill.senderbranch = pb.branchcode AND waybill.tenantid= pb.tenantid 
INNER JOIN cl_tms.pub_destination pd ON waybill.receiverdestination = pd.destinationcode AND waybill.tenantid= pd.tenantid; 



INSERT INTO `cl_tms`.`pub_reporttemplate` （`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) 
VALUES('0','回付清单',NULL,NULL,'2015-07-01 16:14:54','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n\r<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42191.4477770023\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\n\r  <Datasets>\n\r    <item DataSetName=\"view_backpaid\"/>\n\r  </Datasets>\n\r  <Variables>\n\r    <item Name=\" 自定义变量\"/>\n\r  </Variables>\n\r  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\n\r  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\n\r    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo1\" Left=\"257.00804\" Top=\"15.11812\" Width=\"230.55133\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"优派信息公司\"/>\n\r      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"75.5906\" Width=\"124.72449\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"回付清单\"/>\n\r      <TfrxMemoView Name=\"Memo3\" Left=\"34.01577\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"客户名称：\"/>\n\r      <TfrxMemoView Name=\"Memo4\" Left=\"408.18924\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付日期：\"/>\n\r      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付清单号：\"/>\n\r      <TfrxMemoView Name=\"Memo6\" Left=\"408.18924\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付金额：\"/>\n\r      <TfrxMemoView Name=\"Memo7\" Left=\"3.77953\" Top=\"230.55133\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\n\r      <TfrxMemoView Name=\"Memo8\" Left=\"60.47248\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\n\r      <TfrxMemoView Name=\"Memo9\" Left=\"154.96073\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\n\r      <TfrxMemoView Name=\"Memo10\" Left=\"249.44898\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\n\r      <TfrxMemoView Name=\"Memo11\" Left=\"343.93723\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\n\r      <TfrxMemoView Name=\"Memo12\" Left=\"438.42548\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\n\r      <TfrxMemoView Name=\"Memo13\" Left=\"532.91373\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\n\r      <TfrxMemoView Name=\"Memo14\" Left=\"627.40198\" Top=\"230.55133\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\n\r      <TfrxMemoView Name=\"Memo25\" Left=\"483.77984\" Top=\"185.19697\" Width=\"200.31509\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo26\" Left=\"483.77984\" Top=\"143.62214\" Width=\"196.53556\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;createtime&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo27\" Left=\"117.16543\" Top=\"139.84261\" Width=\"245.66945\" Height=\"41.57483\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;customername&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo28\" Left=\"124.72449\" Top=\"188.9765\" Width=\"238.11039\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;backpaidlistno&#34;]\"/>\n\r    </TfrxPageHeader>\n\r    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_backpaid\" RowCount=\"20\" Stretched=\"True\">\n\r      <TfrxMemoView Name=\"Memo16\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"createtimedetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;createtimedetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo17\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"waybillno\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;waybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo18\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"backpaidamountdetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamountdetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo19\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receivercustomer\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receivercustomer&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo20\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverdestinationname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverdestinationname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo21\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverbranchname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverbranchname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo29\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;remark&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo15\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line#]\"/>\n\r    </TfrxMasterData>\n\r    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"22.67718\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo22\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"合计\"/>\n\r      <TfrxMemoView Name=\"Memo23\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"[COUNT(MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo24\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_backpaid.&#34;backpaidamountdetail&#34;&#62;,MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo30\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo31\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo32\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo33\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo34\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r    </TfrxReportSummary>\n\r    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"52.91342\" Left=\"0\" Top=\"453.5436\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo35\" Left=\"317.48052\" Top=\"18.89765\" Width=\"207.87415\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页\"/>\n\r    </TfrxPageFooter>\n\r  </TfrxReportPage>\n\r</TfrxReport>\n\r');
INSERT INTO `cl_tms`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) 
VALUES('0','月结清单',NULL,NULL,'2015-07-03 10:25:34','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n\r<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42191.4507726157\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\n\r  <Datasets>\n\r    <item DataSetName=\"view_monthlybill\"/>\n\r  </Datasets>\n\r  <Variables>\n\r    <item Name=\" 自定义变量\"/>\n\r  </Variables>\n\r  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\n\r  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\n\r    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo1\" Left=\"158.74026\" Top=\"18.89765\" Width=\"411.96877\" Height=\"30.23624\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"辰来信息科技有限公司\"/>\n\r      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"83.14966\" Width=\"94.48825\" Height=\"30.23624\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结清单\"/>\n\r      <TfrxMemoView Name=\"Memo3\" Left=\"37.7953\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"客户名称：\"/>\n\r      <TfrxMemoView Name=\"Memo4\" Left=\"411.96877\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结日期：\"/>\n\r      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结单号：\"/>\n\r      <TfrxMemoView Name=\"Memo6\" Left=\"411.96877\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结金额：\"/>\n\r      <TfrxMemoView Name=\"Memo7\" Left=\"117.16543\" Top=\"143.62214\" Width=\"207.87415\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;customername&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo8\" Left=\"506.45702\" Top=\"143.62214\" Width=\"188.9765\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;createtime&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo9\" Left=\"117.16543\" Top=\"188.9765\" Width=\"207.87415\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;monthlybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo10\" Left=\"506.45702\" Top=\"188.9765\" Width=\"188.9765\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;monthlyamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo11\" Left=\"7.55906\" Top=\"230.55133\" Width=\"41.57483\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\n\r      <TfrxMemoView Name=\"Memo12\" Left=\"49.13389\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\n\r      <TfrxMemoView Name=\"Memo13\" Left=\"143.62214\" Top=\"230.55133\" Width=\"124.72449\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\n\r      <TfrxMemoView Name=\"Memo14\" Left=\"268.34663\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\n\r      <TfrxMemoView Name=\"Memo15\" Left=\"362.83488\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\n\r      <TfrxMemoView Name=\"Memo16\" Left=\"457.32313\" Top=\"230.55133\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\n\r      <TfrxMemoView Name=\"Memo17\" Left=\"544.25232\" Top=\"230.55133\" Width=\"79.37013\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\n\r      <TfrxMemoView Name=\"Memo18\" Left=\"623.62245\" Top=\"230.55133\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\n\r    </TfrxPageHeader>\n\r    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_monthlybill\" RowCount=\"20\" Stretched=\"True\">\n\r      <TfrxMemoView Name=\"Memo19\" Left=\"7.55906\" Top=\"0\" Width=\"41.57483\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line]\"/>\n\r      <TfrxMemoView Name=\"Memo20\" Left=\"49.13389\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;createtimedetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo21\" Left=\"143.62214\" Top=\"0\" Width=\"124.72449\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;waybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo22\" Left=\"268.34663\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;prepaidamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo23\" Left=\"362.83488\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receivercustomer&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo24\" Left=\"457.32313\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receiverdestinationname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo25\" Left=\"544.25232\" Top=\"0\" Width=\"79.37013\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receiverbranchname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo26\" Left=\"623.62245\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;remark&#34;]\"/>\n\r    </TfrxMasterData>\n\r    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo27\" Left=\"7.55906\" Top=\"0\" Width=\"41.57483\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"合计\"/>\n\r      <TfrxMemoView Name=\"Memo28\" Left=\"49.13389\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[COUNT(MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo29\" Left=\"143.62214\" Top=\"0\" Width=\"124.72449\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo30\" Left=\"268.34663\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_monthlybill.&#34;prepaidamount&#34;&#62;,MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo31\" Left=\"362.83488\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo32\" Left=\"457.32313\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo33\" Left=\"544.25232\" Top=\"0\" Width=\"79.37013\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo34\" Left=\"623.62245\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r    </TfrxReportSummary>\n\r    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"45.35436\" Left=\"0\" Top=\"449.76407\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo35\" Left=\"302.3624\" Top=\"18.89765\" Width=\"211.65368\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页 \">\n\r        <Formats>\n\r          <item/>\n\r          <item/>\n\r        </Formats>\n\r      </TfrxMemoView>\n\r    </TfrxPageFooter>\n\r  </TfrxReportPage>\n\r</TfrxReport>\n\r');
INSERT INTO `cl_tms`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) 
VALUES('43','回付清单',NULL,NULL,'2015-07-01 16:14:54','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n\r<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42191.4477770023\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\n\r  <Datasets>\n\r    <item DataSetName=\"view_backpaid\"/>\n\r  </Datasets>\n\r  <Variables>\n\r    <item Name=\" 自定义变量\"/>\n\r  </Variables>\n\r  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\n\r  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\n\r    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo1\" Left=\"257.00804\" Top=\"15.11812\" Width=\"230.55133\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"优派信息公司\"/>\n\r      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"75.5906\" Width=\"124.72449\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"回付清单\"/>\n\r      <TfrxMemoView Name=\"Memo3\" Left=\"34.01577\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"客户名称：\"/>\n\r      <TfrxMemoView Name=\"Memo4\" Left=\"408.18924\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付日期：\"/>\n\r      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付清单号：\"/>\n\r      <TfrxMemoView Name=\"Memo6\" Left=\"408.18924\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付金额：\"/>\n\r      <TfrxMemoView Name=\"Memo7\" Left=\"3.77953\" Top=\"230.55133\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\n\r      <TfrxMemoView Name=\"Memo8\" Left=\"60.47248\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\n\r      <TfrxMemoView Name=\"Memo9\" Left=\"154.96073\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\n\r      <TfrxMemoView Name=\"Memo10\" Left=\"249.44898\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\n\r      <TfrxMemoView Name=\"Memo11\" Left=\"343.93723\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\n\r      <TfrxMemoView Name=\"Memo12\" Left=\"438.42548\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\n\r      <TfrxMemoView Name=\"Memo13\" Left=\"532.91373\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\n\r      <TfrxMemoView Name=\"Memo14\" Left=\"627.40198\" Top=\"230.55133\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\n\r      <TfrxMemoView Name=\"Memo25\" Left=\"483.77984\" Top=\"185.19697\" Width=\"200.31509\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo26\" Left=\"483.77984\" Top=\"143.62214\" Width=\"196.53556\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;createtime&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo27\" Left=\"117.16543\" Top=\"139.84261\" Width=\"245.66945\" Height=\"41.57483\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;customername&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo28\" Left=\"124.72449\" Top=\"188.9765\" Width=\"238.11039\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;backpaidlistno&#34;]\"/>\n\r    </TfrxPageHeader>\n\r    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_backpaid\" RowCount=\"20\" Stretched=\"True\">\n\r      <TfrxMemoView Name=\"Memo16\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"createtimedetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;createtimedetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo17\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"waybillno\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;waybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo18\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"backpaidamountdetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamountdetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo19\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receivercustomer\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receivercustomer&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo20\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverdestinationname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverdestinationname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo21\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverbranchname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverbranchname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo29\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;remark&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo15\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line#]\"/>\n\r    </TfrxMasterData>\n\r    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"22.67718\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo22\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"合计\"/>\n\r      <TfrxMemoView Name=\"Memo23\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"[COUNT(MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo24\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_backpaid.&#34;backpaidamountdetail&#34;&#62;,MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo30\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo31\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo32\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo33\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo34\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r    </TfrxReportSummary>\n\r    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"52.91342\" Left=\"0\" Top=\"453.5436\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo35\" Left=\"317.48052\" Top=\"18.89765\" Width=\"207.87415\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页\"/>\n\r    </TfrxPageFooter>\n\r  </TfrxReportPage>\n\r</TfrxReport>\n\r');
INSERT INTO `cl_tms`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) 
VALUES('43','月结清单',NULL,NULL,'2015-07-03 10:25:34','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n\r<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42191.4507726157\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\n\r  <Datasets>\n\r    <item DataSetName=\"view_monthlybill\"/>\n\r  </Datasets>\n\r  <Variables>\n\r    <item Name=\" 自定义变量\"/>\n\r  </Variables>\n\r  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\n\r  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\n\r    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo1\" Left=\"158.74026\" Top=\"18.89765\" Width=\"411.96877\" Height=\"30.23624\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"辰来信息科技有限公司\"/>\n\r      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"83.14966\" Width=\"94.48825\" Height=\"30.23624\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结清单\"/>\n\r      <TfrxMemoView Name=\"Memo3\" Left=\"37.7953\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"客户名称：\"/>\n\r      <TfrxMemoView Name=\"Memo4\" Left=\"411.96877\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结日期：\"/>\n\r      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结单号：\"/>\n\r      <TfrxMemoView Name=\"Memo6\" Left=\"411.96877\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结金额：\"/>\n\r      <TfrxMemoView Name=\"Memo7\" Left=\"117.16543\" Top=\"143.62214\" Width=\"207.87415\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;customername&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo8\" Left=\"506.45702\" Top=\"143.62214\" Width=\"188.9765\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;createtime&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo9\" Left=\"117.16543\" Top=\"188.9765\" Width=\"207.87415\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;monthlybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo10\" Left=\"506.45702\" Top=\"188.9765\" Width=\"188.9765\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;monthlyamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo11\" Left=\"7.55906\" Top=\"230.55133\" Width=\"41.57483\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\n\r      <TfrxMemoView Name=\"Memo12\" Left=\"49.13389\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\n\r      <TfrxMemoView Name=\"Memo13\" Left=\"143.62214\" Top=\"230.55133\" Width=\"124.72449\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\n\r      <TfrxMemoView Name=\"Memo14\" Left=\"268.34663\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\n\r      <TfrxMemoView Name=\"Memo15\" Left=\"362.83488\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\n\r      <TfrxMemoView Name=\"Memo16\" Left=\"457.32313\" Top=\"230.55133\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\n\r      <TfrxMemoView Name=\"Memo17\" Left=\"544.25232\" Top=\"230.55133\" Width=\"79.37013\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\n\r      <TfrxMemoView Name=\"Memo18\" Left=\"623.62245\" Top=\"230.55133\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\n\r    </TfrxPageHeader>\n\r    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_monthlybill\" RowCount=\"20\" Stretched=\"True\">\n\r      <TfrxMemoView Name=\"Memo19\" Left=\"7.55906\" Top=\"0\" Width=\"41.57483\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line]\"/>\n\r      <TfrxMemoView Name=\"Memo20\" Left=\"49.13389\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;createtimedetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo21\" Left=\"143.62214\" Top=\"0\" Width=\"124.72449\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;waybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo22\" Left=\"268.34663\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;prepaidamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo23\" Left=\"362.83488\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receivercustomer&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo24\" Left=\"457.32313\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receiverdestinationname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo25\" Left=\"544.25232\" Top=\"0\" Width=\"79.37013\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receiverbranchname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo26\" Left=\"623.62245\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;remark&#34;]\"/>\n\r    </TfrxMasterData>\n\r    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo27\" Left=\"7.55906\" Top=\"0\" Width=\"41.57483\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"合计\"/>\n\r      <TfrxMemoView Name=\"Memo28\" Left=\"49.13389\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[COUNT(MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo29\" Left=\"143.62214\" Top=\"0\" Width=\"124.72449\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo30\" Left=\"268.34663\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_monthlybill.&#34;prepaidamount&#34;&#62;,MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo31\" Left=\"362.83488\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo32\" Left=\"457.32313\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo33\" Left=\"544.25232\" Top=\"0\" Width=\"79.37013\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo34\" Left=\"623.62245\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r    </TfrxReportSummary>\n\r    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"45.35436\" Left=\"0\" Top=\"449.76407\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo35\" Left=\"302.3624\" Top=\"18.89765\" Width=\"211.65368\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页 \">\n\r        <Formats>\n\r          <item/>\n\r          <item/>\n\r        </Formats>\n\r      </TfrxMemoView>\n\r    </TfrxPageFooter>\n\r  </TfrxReportPage>\n\r</TfrxReport>\n\r');
INSERT INTO `cl_tms`.`pub_reporttemplate` （`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) 
VALUES('46','回付清单',NULL,NULL,'2015-07-01 16:14:54','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n\r<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42191.4477770023\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\n\r  <Datasets>\n\r    <item DataSetName=\"view_backpaid\"/>\n\r  </Datasets>\n\r  <Variables>\n\r    <item Name=\" 自定义变量\"/>\n\r  </Variables>\n\r  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\n\r  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\n\r    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo1\" Left=\"257.00804\" Top=\"15.11812\" Width=\"230.55133\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"优派信息公司\"/>\n\r      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"75.5906\" Width=\"124.72449\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"回付清单\"/>\n\r      <TfrxMemoView Name=\"Memo3\" Left=\"34.01577\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"客户名称：\"/>\n\r      <TfrxMemoView Name=\"Memo4\" Left=\"408.18924\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付日期：\"/>\n\r      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付清单号：\"/>\n\r      <TfrxMemoView Name=\"Memo6\" Left=\"408.18924\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付金额：\"/>\n\r      <TfrxMemoView Name=\"Memo7\" Left=\"3.77953\" Top=\"230.55133\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\n\r      <TfrxMemoView Name=\"Memo8\" Left=\"60.47248\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\n\r      <TfrxMemoView Name=\"Memo9\" Left=\"154.96073\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\n\r      <TfrxMemoView Name=\"Memo10\" Left=\"249.44898\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\n\r      <TfrxMemoView Name=\"Memo11\" Left=\"343.93723\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\n\r      <TfrxMemoView Name=\"Memo12\" Left=\"438.42548\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\n\r      <TfrxMemoView Name=\"Memo13\" Left=\"532.91373\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\n\r      <TfrxMemoView Name=\"Memo14\" Left=\"627.40198\" Top=\"230.55133\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\n\r      <TfrxMemoView Name=\"Memo25\" Left=\"483.77984\" Top=\"185.19697\" Width=\"200.31509\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo26\" Left=\"483.77984\" Top=\"143.62214\" Width=\"196.53556\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;createtime&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo27\" Left=\"117.16543\" Top=\"139.84261\" Width=\"245.66945\" Height=\"41.57483\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;customername&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo28\" Left=\"124.72449\" Top=\"188.9765\" Width=\"238.11039\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;backpaidlistno&#34;]\"/>\n\r    </TfrxPageHeader>\n\r    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_backpaid\" RowCount=\"20\" Stretched=\"True\">\n\r      <TfrxMemoView Name=\"Memo16\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"createtimedetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;createtimedetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo17\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"waybillno\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;waybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo18\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"backpaidamountdetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamountdetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo19\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receivercustomer\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receivercustomer&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo20\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverdestinationname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverdestinationname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo21\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverbranchname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverbranchname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo29\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;remark&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo15\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line#]\"/>\n\r    </TfrxMasterData>\n\r    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"22.67718\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo22\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"合计\"/>\n\r      <TfrxMemoView Name=\"Memo23\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"[COUNT(MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo24\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_backpaid.&#34;backpaidamountdetail&#34;&#62;,MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo30\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo31\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo32\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo33\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo34\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r    </TfrxReportSummary>\n\r    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"52.91342\" Left=\"0\" Top=\"453.5436\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo35\" Left=\"317.48052\" Top=\"18.89765\" Width=\"207.87415\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页\"/>\n\r    </TfrxPageFooter>\n\r  </TfrxReportPage>\n\r</TfrxReport>\n\r');
INSERT INTO `cl_tms`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) 
VALUES('46','月结清单',NULL,NULL,'2015-07-03 10:25:34','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n\r<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42191.4507726157\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\n\r  <Datasets>\n\r    <item DataSetName=\"view_monthlybill\"/>\n\r  </Datasets>\n\r  <Variables>\n\r    <item Name=\" 自定义变量\"/>\n\r  </Variables>\n\r  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\n\r  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\n\r    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo1\" Left=\"158.74026\" Top=\"18.89765\" Width=\"411.96877\" Height=\"30.23624\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"辰来信息科技有限公司\"/>\n\r      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"83.14966\" Width=\"94.48825\" Height=\"30.23624\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结清单\"/>\n\r      <TfrxMemoView Name=\"Memo3\" Left=\"37.7953\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"客户名称：\"/>\n\r      <TfrxMemoView Name=\"Memo4\" Left=\"411.96877\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结日期：\"/>\n\r      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结单号：\"/>\n\r      <TfrxMemoView Name=\"Memo6\" Left=\"411.96877\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结金额：\"/>\n\r      <TfrxMemoView Name=\"Memo7\" Left=\"117.16543\" Top=\"143.62214\" Width=\"207.87415\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;customername&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo8\" Left=\"506.45702\" Top=\"143.62214\" Width=\"188.9765\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;createtime&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo9\" Left=\"117.16543\" Top=\"188.9765\" Width=\"207.87415\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;monthlybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo10\" Left=\"506.45702\" Top=\"188.9765\" Width=\"188.9765\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;monthlyamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo11\" Left=\"7.55906\" Top=\"230.55133\" Width=\"41.57483\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\n\r      <TfrxMemoView Name=\"Memo12\" Left=\"49.13389\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\n\r      <TfrxMemoView Name=\"Memo13\" Left=\"143.62214\" Top=\"230.55133\" Width=\"124.72449\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\n\r      <TfrxMemoView Name=\"Memo14\" Left=\"268.34663\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\n\r      <TfrxMemoView Name=\"Memo15\" Left=\"362.83488\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\n\r      <TfrxMemoView Name=\"Memo16\" Left=\"457.32313\" Top=\"230.55133\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\n\r      <TfrxMemoView Name=\"Memo17\" Left=\"544.25232\" Top=\"230.55133\" Width=\"79.37013\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\n\r      <TfrxMemoView Name=\"Memo18\" Left=\"623.62245\" Top=\"230.55133\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\n\r    </TfrxPageHeader>\n\r    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_monthlybill\" RowCount=\"20\" Stretched=\"True\">\n\r      <TfrxMemoView Name=\"Memo19\" Left=\"7.55906\" Top=\"0\" Width=\"41.57483\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line]\"/>\n\r      <TfrxMemoView Name=\"Memo20\" Left=\"49.13389\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;createtimedetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo21\" Left=\"143.62214\" Top=\"0\" Width=\"124.72449\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;waybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo22\" Left=\"268.34663\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;prepaidamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo23\" Left=\"362.83488\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receivercustomer&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo24\" Left=\"457.32313\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receiverdestinationname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo25\" Left=\"544.25232\" Top=\"0\" Width=\"79.37013\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receiverbranchname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo26\" Left=\"623.62245\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;remark&#34;]\"/>\n\r    </TfrxMasterData>\n\r    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo27\" Left=\"7.55906\" Top=\"0\" Width=\"41.57483\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"合计\"/>\n\r      <TfrxMemoView Name=\"Memo28\" Left=\"49.13389\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[COUNT(MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo29\" Left=\"143.62214\" Top=\"0\" Width=\"124.72449\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo30\" Left=\"268.34663\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_monthlybill.&#34;prepaidamount&#34;&#62;,MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo31\" Left=\"362.83488\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo32\" Left=\"457.32313\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo33\" Left=\"544.25232\" Top=\"0\" Width=\"79.37013\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo34\" Left=\"623.62245\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r    </TfrxReportSummary>\n\r    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"45.35436\" Left=\"0\" Top=\"449.76407\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo35\" Left=\"302.3624\" Top=\"18.89765\" Width=\"211.65368\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页 \">\n\r        <Formats>\n\r          <item/>\n\r          <item/>\n\r        </Formats>\n\r      </TfrxMemoView>\n\r    </TfrxPageFooter>\n\r  </TfrxReportPage>\n\r</TfrxReport>\n\r');
INSERT INTO `cl_tms`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) 
VALUES('47','回付清单',NULL,NULL,'2015-07-01 16:14:54','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n\r<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42191.4477770023\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\n\r  <Datasets>\n\r    <item DataSetName=\"view_backpaid\"/>\n\r  </Datasets>\n\r  <Variables>\n\r    <item Name=\" 自定义变量\"/>\n\r  </Variables>\n\r  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\n\r  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\n\r    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo1\" Left=\"257.00804\" Top=\"15.11812\" Width=\"230.55133\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"优派信息公司\"/>\n\r      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"75.5906\" Width=\"124.72449\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"回付清单\"/>\n\r      <TfrxMemoView Name=\"Memo3\" Left=\"34.01577\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"客户名称：\"/>\n\r      <TfrxMemoView Name=\"Memo4\" Left=\"408.18924\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付日期：\"/>\n\r      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付清单号：\"/>\n\r      <TfrxMemoView Name=\"Memo6\" Left=\"408.18924\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付金额：\"/>\n\r      <TfrxMemoView Name=\"Memo7\" Left=\"3.77953\" Top=\"230.55133\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\n\r      <TfrxMemoView Name=\"Memo8\" Left=\"60.47248\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\n\r      <TfrxMemoView Name=\"Memo9\" Left=\"154.96073\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\n\r      <TfrxMemoView Name=\"Memo10\" Left=\"249.44898\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\n\r      <TfrxMemoView Name=\"Memo11\" Left=\"343.93723\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\n\r      <TfrxMemoView Name=\"Memo12\" Left=\"438.42548\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\n\r      <TfrxMemoView Name=\"Memo13\" Left=\"532.91373\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\n\r      <TfrxMemoView Name=\"Memo14\" Left=\"627.40198\" Top=\"230.55133\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\n\r      <TfrxMemoView Name=\"Memo25\" Left=\"483.77984\" Top=\"185.19697\" Width=\"200.31509\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo26\" Left=\"483.77984\" Top=\"143.62214\" Width=\"196.53556\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;createtime&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo27\" Left=\"117.16543\" Top=\"139.84261\" Width=\"245.66945\" Height=\"41.57483\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;customername&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo28\" Left=\"124.72449\" Top=\"188.9765\" Width=\"238.11039\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;backpaidlistno&#34;]\"/>\n\r    </TfrxPageHeader>\n\r    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_backpaid\" RowCount=\"20\" Stretched=\"True\">\n\r      <TfrxMemoView Name=\"Memo16\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"createtimedetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;createtimedetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo17\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"waybillno\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;waybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo18\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"backpaidamountdetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamountdetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo19\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receivercustomer\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receivercustomer&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo20\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverdestinationname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverdestinationname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo21\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverbranchname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverbranchname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo29\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;remark&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo15\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line#]\"/>\n\r    </TfrxMasterData>\n\r    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"22.67718\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo22\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"合计\"/>\n\r      <TfrxMemoView Name=\"Memo23\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"[COUNT(MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo24\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_backpaid.&#34;backpaidamountdetail&#34;&#62;,MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo30\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo31\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo32\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo33\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo34\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r    </TfrxReportSummary>\n\r    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"52.91342\" Left=\"0\" Top=\"453.5436\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo35\" Left=\"317.48052\" Top=\"18.89765\" Width=\"207.87415\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页\"/>\n\r    </TfrxPageFooter>\n\r  </TfrxReportPage>\n\r</TfrxReport>\n\r');
INSERT INTO `cl_tms`.`pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) 
VALUES('47','月结清单',NULL,NULL,'2015-07-03 10:25:34','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n\r<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42191.4507726157\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\n\r  <Datasets>\n\r    <item DataSetName=\"view_monthlybill\"/>\n\r  </Datasets>\n\r  <Variables>\n\r    <item Name=\" 自定义变量\"/>\n\r  </Variables>\n\r  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\n\r  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\n\r    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo1\" Left=\"158.74026\" Top=\"18.89765\" Width=\"411.96877\" Height=\"30.23624\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"辰来信息科技有限公司\"/>\n\r      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"83.14966\" Width=\"94.48825\" Height=\"30.23624\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结清单\"/>\n\r      <TfrxMemoView Name=\"Memo3\" Left=\"37.7953\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"客户名称：\"/>\n\r      <TfrxMemoView Name=\"Memo4\" Left=\"411.96877\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结日期：\"/>\n\r      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结单号：\"/>\n\r      <TfrxMemoView Name=\"Memo6\" Left=\"411.96877\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结金额：\"/>\n\r      <TfrxMemoView Name=\"Memo7\" Left=\"117.16543\" Top=\"143.62214\" Width=\"207.87415\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;customername&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo8\" Left=\"506.45702\" Top=\"143.62214\" Width=\"188.9765\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;createtime&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo9\" Left=\"117.16543\" Top=\"188.9765\" Width=\"207.87415\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;monthlybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo10\" Left=\"506.45702\" Top=\"188.9765\" Width=\"188.9765\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;monthlyamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo11\" Left=\"7.55906\" Top=\"230.55133\" Width=\"41.57483\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\n\r      <TfrxMemoView Name=\"Memo12\" Left=\"49.13389\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\n\r      <TfrxMemoView Name=\"Memo13\" Left=\"143.62214\" Top=\"230.55133\" Width=\"124.72449\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\n\r      <TfrxMemoView Name=\"Memo14\" Left=\"268.34663\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\n\r      <TfrxMemoView Name=\"Memo15\" Left=\"362.83488\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\n\r      <TfrxMemoView Name=\"Memo16\" Left=\"457.32313\" Top=\"230.55133\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\n\r      <TfrxMemoView Name=\"Memo17\" Left=\"544.25232\" Top=\"230.55133\" Width=\"79.37013\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\n\r      <TfrxMemoView Name=\"Memo18\" Left=\"623.62245\" Top=\"230.55133\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\n\r    </TfrxPageHeader>\n\r    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_monthlybill\" RowCount=\"20\" Stretched=\"True\">\n\r      <TfrxMemoView Name=\"Memo19\" Left=\"7.55906\" Top=\"0\" Width=\"41.57483\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line]\"/>\n\r      <TfrxMemoView Name=\"Memo20\" Left=\"49.13389\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;createtimedetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo21\" Left=\"143.62214\" Top=\"0\" Width=\"124.72449\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;waybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo22\" Left=\"268.34663\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;prepaidamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo23\" Left=\"362.83488\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receivercustomer&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo24\" Left=\"457.32313\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receiverdestinationname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo25\" Left=\"544.25232\" Top=\"0\" Width=\"79.37013\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receiverbranchname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo26\" Left=\"623.62245\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;remark&#34;]\"/>\n\r    </TfrxMasterData>\n\r    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo27\" Left=\"7.55906\" Top=\"0\" Width=\"41.57483\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"合计\"/>\n\r      <TfrxMemoView Name=\"Memo28\" Left=\"49.13389\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[COUNT(MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo29\" Left=\"143.62214\" Top=\"0\" Width=\"124.72449\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo30\" Left=\"268.34663\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_monthlybill.&#34;prepaidamount&#34;&#62;,MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo31\" Left=\"362.83488\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo32\" Left=\"457.32313\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo33\" Left=\"544.25232\" Top=\"0\" Width=\"79.37013\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo34\" Left=\"623.62245\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r    </TfrxReportSummary>\n\r    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"45.35436\" Left=\"0\" Top=\"449.76407\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo35\" Left=\"302.3624\" Top=\"18.89765\" Width=\"211.65368\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页 \">\n\r        <Formats>\n\r          <item/>\n\r          <item/>\n\r        </Formats>\n\r      </TfrxMemoView>\n\r    </TfrxPageFooter>\n\r  </TfrxReportPage>\n\r</TfrxReport>\n\r');


INSERT INTO `cl_tms`.`pub_reporttemplatetable` ( `reporttemplateid`, `tablename`, `talbealias`, `ismaster`) 
SELECT reporttemplateid,'view_backpaid','fee','1'
FROM `pub_reporttemplate` 
WHERE `tempaltename`='回付清单';

INSERT INTO `cl_tms`.`pub_reporttemplatetable` ( `reporttemplateid`, `tablename`, `talbealias`, `ismaster`) 
SELECT reporttemplateid,'view_monthlybill','fee','1'
FROM `pub_reporttemplate` 
WHERE `tempaltename`='月结清单';


INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('0','view_backpaid','回付清单视图',NULL,'backpaidlistno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_backpaid',NULL,NULL,NULL,NULL,'backpaidlistno',NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('0','view_monthlybill','月结清单视图',NULL,'monthlybillno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_monthlybill',NULL,NULL,NULL,NULL,'monthlybillno',NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('43','view_backpaid','回付清单视图',NULL,'backpaidlistno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_backpaid',NULL,NULL,NULL,NULL,'backpaidlistno',NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('43','view_monthlybill','月结清单视图',NULL,'monthlybillno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_monthlybill',NULL,NULL,NULL,NULL,'monthlybillno',NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('46','view_backpaid','回付清单视图',NULL,'backpaidlistno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_backpaid',NULL,NULL,NULL,NULL,'backpaidlistno',NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('46','view_monthlybill','月结清单视图',NULL,'monthlybillno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_monthlybill',NULL,NULL,NULL,NULL,'monthlybillno',NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('47','view_backpaid','回付清单视图',NULL,'backpaidlistno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_backpaid',NULL,NULL,NULL,NULL,'backpaidlistno',NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('47','view_monthlybill','月结清单视图',NULL,'monthlybillno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_monthlybill',NULL,NULL,NULL,NULL,'monthlybillno',NULL,NULL,NULL,NULL,NULL,NULL,NULL);


INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','createTime','月结单创建时间',NULL,'0','D','createtime','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','createTimeDetail','运单创建时间明细',NULL,'0','D','createtimedetail','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','customerName','客户名称',NULL,'0','S','customername','60','0','1','10',NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','monthlyAmount','月结金额',NULL,'0','N','monthlyamount','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','monthlyBillNo','月结单号',NULL,'0','S','monthlybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','prepaidAmount','寄付金额',NULL,'0','N','prepaidamount','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','receiverBranch','目的网点',NULL,'0','S','receiverbranch','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','receiverBranchName','接收网点名称',NULL,'0','S','receiverbranchname','60','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','receiverCustomer','收件客户名称',NULL,'0','S','receivercustomer','601','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','receiverDestination','目的地编号',NULL,'0','S','receiverdestination','30','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','receiverDestinationName','目的地名称',NULL,'0','S','receiverdestinationname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','remark','备注',NULL,'0','S','remark','200','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','waybillNo','运动号',NULL,'0','S','waybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','createTime','月结单创建时间',NULL,'0','D','createtime','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','createTimeDetail','运单创建时间明细',NULL,'0','D','createtimedetail','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','customerName','客户名称',NULL,'0','S','customername','60','0','1','10',NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','monthlyAmount','月结金额',NULL,'0','N','monthlyamount','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','monthlyBillNo','月结单号',NULL,'0','S','monthlybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','prepaidAmount','寄付金额',NULL,'0','N','prepaidamount','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','receiverBranch','目的网点',NULL,'0','S','receiverbranch','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','receiverBranchName','接收网点名称',NULL,'0','S','receiverbranchname','60','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','receiverCustomer','收件客户名称',NULL,'0','S','receivercustomer','601','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','receiverDestination','目的地编号',NULL,'0','S','receiverdestination','30','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','receiverDestinationName','目的地名称',NULL,'0','S','receiverdestinationname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','remark','备注',NULL,'0','S','remark','200','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_monthlybill','waybillNo','运动号',NULL,'0','S','waybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','createTime','月结单创建时间',NULL,'0','D','createtime','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','createTimeDetail','运单创建时间明细',NULL,'0','D','createtimedetail','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','customerName','客户名称',NULL,'0','S','customername','60','0','1','10',NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','monthlyAmount','月结金额',NULL,'0','N','monthlyamount','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','monthlyBillNo','月结单号',NULL,'0','S','monthlybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','prepaidAmount','寄付金额',NULL,'0','N','prepaidamount','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','receiverBranch','目的网点',NULL,'0','S','receiverbranch','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','receiverBranchName','接收网点名称',NULL,'0','S','receiverbranchname','60','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','receiverCustomer','收件客户名称',NULL,'0','S','receivercustomer','601','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','receiverDestination','目的地编号',NULL,'0','S','receiverdestination','30','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','receiverDestinationName','目的地名称',NULL,'0','S','receiverdestinationname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','remark','备注',NULL,'0','S','remark','200','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_monthlybill','waybillNo','运动号',NULL,'0','S','waybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','createTime','月结单创建时间',NULL,'0','D','createtime','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','createTimeDetail','运单创建时间明细',NULL,'0','D','createtimedetail','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','customerName','客户名称',NULL,'0','S','customername','60','0','1','10',NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','monthlyAmount','月结金额',NULL,'0','N','monthlyamount','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','monthlyBillNo','月结单号',NULL,'0','S','monthlybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','prepaidAmount','寄付金额',NULL,'0','N','prepaidamount','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','receiverBranch','目的网点',NULL,'0','S','receiverbranch','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','receiverBranchName','接收网点名称',NULL,'0','S','receiverbranchname','60','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','receiverCustomer','收件客户名称',NULL,'0','S','receivercustomer','601','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','receiverDestination','目的地编号',NULL,'0','S','receiverdestination','30','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','receiverDestinationName','目的地名称',NULL,'0','S','receiverdestinationname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','remark','备注',NULL,'0','S','remark','200','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_monthlybill','waybillNo','运动号',NULL,'0','S','waybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','backpaidamount','回付总金额',NULL,'0','N','backPaidAmount','11','2','1','10',NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','backPaidAmountDetail','运单回付金额',NULL,'0','N','backpaidamountdetail','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','backPaidListNo','回付清单号',NULL,'0','S','backpaidlistno','30','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','createtime','清单创建时间',NULL,'0','D','createTime','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','createTimeDetail','运单创建时间',NULL,'0','D','createtimedetail','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','customerName','客户名称',NULL,'0','S','customername','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','receiverBranch','目的网点',NULL,'0','S','receiverbranch','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','receiverBranchName','网点名称',NULL,'0','S','receiverbranchname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','receiverCustomer','收件客户名称',NULL,'0','S','receivercustomer','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','receiverdestination','目的地编号',NULL,'0','S','receiverdestination','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','receiverDestinationName','目的地名称',NULL,'0','S','receiverdestinationname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','remark','备注',NULL,'0','S','remark','200','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','tenantId','租户Id',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','waybillNo','运单号',NULL,'0','S','waybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','backpaidamount','回付总金额',NULL,'0','N','backPaidAmount','11','2','1','10',NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','backPaidAmountDetail','运单回付金额',NULL,'0','N','backpaidamountdetail','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','backPaidListNo','回付清单号',NULL,'0','S','backpaidlistno','30','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','createtime','清单创建时间',NULL,'0','D','createTime','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','createTimeDetail','运单创建时间',NULL,'0','D','createtimedetail','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','customerName','客户名称',NULL,'0','S','customername','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','receiverBranch','目的网点',NULL,'0','S','receiverbranch','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','receiverBranchName','网点名称',NULL,'0','S','receiverbranchname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','receiverCustomer','收件客户名称',NULL,'0','S','receivercustomer','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','receiverdestination','目的地编号',NULL,'0','S','receiverdestination','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','receiverDestinationName','目的地名称',NULL,'0','S','receiverdestinationname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','remark','备注',NULL,'0','S','remark','200','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','tenantId','租户Id',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('43','view_backpaid','waybillNo','运单号',NULL,'0','S','waybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','backpaidamount','回付总金额',NULL,'0','N','backPaidAmount','11','2','1','10',NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','backPaidAmountDetail','运单回付金额',NULL,'0','N','backpaidamountdetail','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','backPaidListNo','回付清单号',NULL,'0','S','backpaidlistno','30','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','createtime','清单创建时间',NULL,'0','D','createTime','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','createTimeDetail','运单创建时间',NULL,'0','D','createtimedetail','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','customerName','客户名称',NULL,'0','S','customername','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','receiverBranch','目的网点',NULL,'0','S','receiverbranch','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','receiverBranchName','网点名称',NULL,'0','S','receiverbranchname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','receiverCustomer','收件客户名称',NULL,'0','S','receivercustomer','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','receiverdestination','目的地编号',NULL,'0','S','receiverdestination','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','receiverDestinationName','目的地名称',NULL,'0','S','receiverdestinationname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','remark','备注',NULL,'0','S','remark','200','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','tenantId','租户Id',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('46','view_backpaid','waybillNo','运单号',NULL,'0','S','waybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','backpaidamount','回付总金额',NULL,'0','N','backPaidAmount','11','2','1','10',NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','backPaidAmountDetail','运单回付金额',NULL,'0','N','backpaidamountdetail','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','backPaidListNo','回付清单号',NULL,'0','S','backpaidlistno','30','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','createtime','清单创建时间',NULL,'0','D','createTime','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','createTimeDetail','运单创建时间',NULL,'0','D','createtimedetail','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','customerName','客户名称',NULL,'0','S','customername','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','receiverBranch','目的网点',NULL,'0','S','receiverbranch','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','receiverBranchName','网点名称',NULL,'0','S','receiverbranchname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','receiverCustomer','收件客户名称',NULL,'0','S','receivercustomer','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','receiverdestination','目的地编号',NULL,'0','S','receiverdestination','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','receiverDestinationName','目的地名称',NULL,'0','S','receiverdestinationname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','remark','备注',NULL,'0','S','remark','200','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','tenantId','租户Id',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('47','view_backpaid','waybillNo','运单号',NULL,'0','S','waybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


  /*
 Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:N/A
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 事后配载报错问题 -无SQL脚本
 */
 
/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/17
 * Change Description: 解决PDA维修管理、领用管理查询报错的问题 - 无SQL脚本
*/

/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author: Summer.Wu
 * Date: 2015/07/17
 * Change Description: 修改验证问题件签收判断的条件 - 无SQL脚本
*/

/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author: Summer.Wu
 * Date: 2015/07/17
 * Change Description: 修复月结单核销Utils引用错误问题，以及PDA数据导入事后配载重量体积没有跟着一起联动的问题 - 无SQL脚本
*/

/*
 * Feature ID: N/A
 * Bugzilla ID:N/A
 * Author: Lmiky Lin
 * Date: 2015/07/17
 * Change Description:修正合并分支后“登录日志”页面无法显示的BUG，优化“登录日志”查询SQL  - 无SQL脚本
*/

/*
 * Feature ID: N/A
 * Bugzilla ID:N/A
 * Author:Summer.Wu
 * Date: 2015/07/17
 * Change Description:1,修改装车和卸车扫描单号去重方法不合适问题；2,给查询未月结的运单sql子查询里面加上租户限制  - 无SQL脚本
*/

/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/20
 * Change Description: 解决权限不受控制的问题 - 无SQL脚本
*/

 /*
 Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1728
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
事后配载>配载费用删除后，配送路线费用也应该清除掉	-无SQL脚本
 */
 
 /* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/20
 * Change Description: 优化@@check标注的代码 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:N/A
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
运单导入设置，查询出错（口头BUG） -无SQL 脚本
*/

/*
Product Name:Chenlai TBMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1733
Reviewer:Tony Terry.Zhong
Author:Wolf Terry.Zhong
Unit Test:N
Meet Code Standard:Y
Change Description:提货查询：派车绑定页面加载运单较慢，进行了优化
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:N/A
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
部门信息 （代码优化，更正了异常处理） -无SQL
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:N/A
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 代码优化，完善方法注释，去除警告，提取变量等
*/

/*
Feature ID:
Bugzilla ID:
Reviewer:Jerry.Chen
Author:Summer.Wu
Change Description:
1,优化公告阅读记录获取前一周日期的代码，
2,优化公告获取查询参数的代码;
3,把公告提示信息从TMS的message文件里移动到PAAS的message里面；
4,优化短驳页面的PDA导入按钮在辰来急速浏览器里显示错位的问题；
5,优化到货确认PDA数据导入代码；
6,优化获取月结单查询参数的代码；
SQL:  ------------无SQL脚本----------------------
*/

/*
wb_backbillscan 添加索引
*/
Alter table `cl_tms`.`wb_backbillscan`   
  add  FULLTEXT index `回单号索引` (`backbillno`);
 
 
/* 
Bugzilla ID:1779,1773
Reviewer:Jerry.Chen
Author:Summer.Wu
Date: 2015/07/21
Change Description:
1,修复了根据“扫描类型”筛选，数据显示区数据显示有误的bug；
2,修复了“扫描网点”字段初始化显示错误（页面打开时无数据显示，光标进入文本框显示了数据）的bug;
SQL： ------无SQL脚本-----
*/


/* 
Bugzilla ID:1832
Reviewer:Terry.Zhong
Author:Terry.Zhong
Date: 2015/07/21
Change Description:接货派车：修正信息保存成功之后页面上的出车时间、返回时间为空的bug
SQL： ------无SQL脚本-----
*/
-----------------------------------------------------------------------------------------

/* 
Bugzilla ID:1831
Reviewer:Terry.Zhong
Author:Terry.Zhong
Date: 2015/07/21
Change Description:派车绑定：修正了取消运单绑定时返回列表页面，记录状态未更新的bug
SQL： ------无SQL脚本-----
*/
------------------------------------------------------------------------------------
/* 
Bugzilla ID:代码优化
Reviewer:Terry.Zhong
Author:Terry.Zhong
Date: 2015/07/21
Change Description:用户密码修改：密码最小长度由6位改为4位
SQL： ------无SQL脚本-----
*/


/* 
Bugzilla ID:代码优化
Reviewer:Terry.Zhong
Author:Terry.Zhong
Date: 2015/07/21
Change Description:
1、员工基础资料中，员工类型未取消必填
2、职位管理基础资料中，部门未取消必填
3、车辆供应商中，联系电话与结算周期未取消必填
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0 WHERE bocode = 'pub_staff' AND fieldcode = 'staffTypeId';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0 WHERE bocode = 'pub_position' AND fieldcode = 'deptId';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0 WHERE bocode = 'pub_vehiclesupplier' AND fieldcode = 'settlementPeriod';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET required = 0 WHERE bocode = 'pub_vehiclesupplier' AND fieldcode = 'tel';


-- 开始   TMS库建PDA扫描表、PDA签收表 ------------------------------
DROP TABLE IF EXISTS `cl_tms`.`pda_signbill`;

CREATE TABLE `cl_tms`.`pda_signbill` (
  `signbillid` BIGINT(11) NOT NULL AUTO_INCREMENT COMMENT 'signBillId#流水号',
  `staffcode` VARCHAR(14) NOT NULL COMMENT 'staffCode#操作员编号',
  `branchcode` VARCHAR(30) NOT NULL COMMENT 'branchCode#网点编号',
  `operatetime` VARCHAR(14) NOT NULL COMMENT 'operateTime#操作时间 格式:YYYYMMDD(24)hhmiss',
  `orderno` VARCHAR(30) NOT NULL COMMENT 'orderNo#单号',
  `signedpeople` VARCHAR(30) NOT NULL COMMENT 'signedPeople#签收人',
  `realcollectamount` DECIMAL(10,2) DEFAULT NULL COMMENT 'realCollectAmount#实收到付款',
  `realgoodspayment` DECIMAL(10,2) DEFAULT NULL COMMENT 'realGoodsPayment#实收代收货款',
  `collectdifference` VARCHAR(200) DEFAULT NULL COMMENT 'collectDifference#到付款差异说明',
  `paymentdifference` VARCHAR(200) DEFAULT NULL COMMENT 'paymentDifference#代收款差异说明',
  `uploadtime` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'uploadTime#上传时间 格式：YYYYMMDD(24)hhmiss',
  `deviceno` VARCHAR(20) NOT NULL COMMENT 'deviceNo#PDA编号',
  `status` TINYINT(1) NOT NULL COMMENT 'status#上传状态如下： 0：未上传； 1：已上传 2：上传出错',
  `photograph` TINYINT(4) DEFAULT NULL COMMENT 'photoGraph#是否拍照 1=已拍照，0=未拍照',
  `tenantid` INT(11) DEFAULT NULL COMMENT 'tenantId#公司编号',
  `comments` VARCHAR(100) DEFAULT NULL COMMENT 'comments#备注',
  `troubletypename` VARCHAR(60) DEFAULT NULL COMMENT 'troubleTypeName#问题件类型名称',
  `operatetimeconvert` DATETIME DEFAULT NULL COMMENT 'operateTimeConvert#操作时间（时间格式）',
  PRIMARY KEY (`signbillid`)
);


DROP TABLE IF EXISTS `cl_tms`.`pda_transitbill`;

CREATE TABLE `cl_tms`.`pda_transitbill` (
  `transitbillid` BIGINT(11) NOT NULL AUTO_INCREMENT COMMENT 'transitBillId#流水号',
  `staffcode` VARCHAR(14) NOT NULL COMMENT 'staffCode#操作员编号',
  `branchcode` VARCHAR(30) NOT NULL COMMENT 'branchCode#网点编号',
  `operatetime` VARCHAR(14) NOT NULL COMMENT 'operateTime#操作时间 格式:YYYYMMDD(24)hhmiss',
  `orderno` VARCHAR(30) NOT NULL COMMENT 'orderNo#单号',
  `uploadtime` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'uploadTime#上传时间YYYYMMDD(24)hhmiss',
  `deviceno` VARCHAR(20) NOT NULL COMMENT 'deviceNo#PDA编号',
  `weight` DECIMAL(10,2) DEFAULT NULL COMMENT 'weight#重量',
  `volume` DECIMAL(10,2) DEFAULT NULL COMMENT 'volume#体积',
  `sitecode` VARCHAR(14) DEFAULT NULL COMMENT 'siteCode#网点编号：发车网点，目的网点，上一网点，下一网点',
  `customerid` INT(11) DEFAULT NULL COMMENT 'customerId#1-提货客户，2-客户',
  `truckno` VARCHAR(60) DEFAULT NULL COMMENT 'truckNo#1-车辆编号，2-送货员，3-问题件类型，4-留仓件类型',
  `status` TINYINT(4) NOT NULL COMMENT 'status#上传状态如下： 0：未上传； 1：已上传 2：上传出错',
  `scantype` CHAR(2) NOT NULL COMMENT 'scanType#02接货，03收货，04卸车，05装车，06送货，07自提，08问题件，09库存件，10回单收件，11回单发件，12回单返还',
  `photograph` TINYINT(4) DEFAULT NULL COMMENT 'photoGraph#是否拍照 1=已拍照，0=未拍照',
  `tenantid` INT(11) DEFAULT NULL COMMENT 'tenantId#公司编码',
  `comments` VARCHAR(100) DEFAULT NULL COMMENT 'comments#备注',
  `quantity` INT(11) DEFAULT NULL COMMENT 'quantity#备注',
  `operatetimeconvert` DATETIME DEFAULT NULL COMMENT 'operateTimeConvert#操作时间（时间格式）',
  PRIMARY KEY (`transitbillid`)
);
-- 结束   TMS库建PDA扫描表、PDA签收表 ------------------------------

/*
Reviewer:Jerry.Chen
Author:Summer.Wu
Unit Test:N
Date: 2015/07/21
Change Description:
1,新增TtPdaBillScan和TtPdaSignScan两个类的dao,service,impl;
SQL: ---无SQL脚本----------------------
*/


/* 
Bugzilla ID:1846
Reviewer:Terry.Zhong
Author:Terry.Zhong
Date: 2015/07/22
Change Description:运单审核：修正运单删除失败的bug
SQL： ------无SQL脚本-----
*/


/*
Bugzilla ID:1784
Reviewer:Jerry.Chen
Author:Summer.Wu
Date: 2015/07/22
Change Description:
1,修复了异常数据监控>"全部同步"按钮失效的问题；
SQL: ---无SQL脚本----------------------
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:N/A
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 修改权限的问题
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1880
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
基础资料>客户运费报价，客户报价目的区域更新太慢(没刷新缓存问题) -无SQL
*/
--------------------------------------------------------------------------
/*
 添加操作日志菜单
*/
INSERT INTO `cl_tms`.`ui_menu` (`productcode`, `menucode`, `menuname`, `parentmenuid`, `url`, `bocode`, `displayorder`) VALUES ('PAAS', '174', '操作日志', 13, '../bizlog/bizlog.html', '', 7);

INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`, `indexfields`, `readonly`) VALUES (0, 'log_bizlog', '操作日志', 1, 'logId', 'logId', NULL, 'log_bizlog', 'logid', 'logid', '', 1);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`, `indexfields`, `readonly`) VALUES (43, 'log_bizlog', '操作日志', 1, 'logId', 'logId', NULL, 'log_bizlog', 'logid', 'logid', 'logintime desc', 1);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`, `indexfields`, `readonly`) VALUES (46, 'log_bizlog', '操作日志', 1, 'logId', 'logId', NULL, 'log_bizlog', 'logid', 'logid', 'logintime desc', 1);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`, `indexfields`, `readonly`) VALUES (47, 'log_bizlog', '操作日志', 1, 'logId', 'logId', NULL, 'log_bizlog', 'logid', 'logid', 'logintime desc', 1);


INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (0, 'log_bizlog', 'log_bizlog_query', '操作日志', '操作日志');
INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (43, 'log_bizlog', 'log_bizlog_query', '操作日志', '操作日志');
INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (46, 'log_bizlog', 'log_bizlog_query', '操作日志', '操作日志');
INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (47, 'log_bizlog', 'log_bizlog_query', '操作日志', '操作日志');
---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1823,1875
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:1875:问题件登记>”问题描述“字段去掉必填;1828:异常监控>问题件查询>修改问题件记录，点击清除，数据清除错误.
*
/
/*
BUG 1875修改sql：
*/
  ALTER TABLE `cl_tms`.`wb_troublepackage`   
MODIFY `remark` VARCHAR(500) NULL  COMMENT '#问题描述';
------------------------------------------------------------------------------------------------------


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID: 1847
Reviewer:Tony Tong
Author: Terry.Zhong
Unit Test:N
Meet Code Standard:Y
Change Description: 
运单录入：修正子单号输入过长导致后台报错的bug
配载查询：配载界面联系人电话输入过长导致后台报错的bug
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID: 1841
Reviewer:Tony Tong
Author: Terry.Zhong
Unit Test:N
Meet Code Standard:Y
Change Description: 
运单查询：修正运单修改界面中，一直提示子单号重复的bug
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID: N/A
Reviewer:Tony Tong
Author: Wolf.Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
删除租户设置 菜单相关的数据和权限
*/
DELETE FROM `cl_tms`.`auth_permission` WHERE bocode='tenantset_menu';

DELETE FROM `cl_tms`.`bo_bizobjectmeta` WHERE bocode='tenantset_menu';

DELETE  FROM `cl_tms`.`bo_bizaction`  WHERE bocode='tenantset_menu';

DELETE  FROM `cl_tms`.`ui_menu`  WHERE bocode='tenantset_menu';

/*
Bugzilla ID:1843，1861，1864，1871
Reviewer:Terry.zhong
Author:Summer.Wu
Date: 2015/07/22
Change Description:
1, 修复了bug1843 服务管理>公告录入，界面缺少上传图片按钮;
2,修复了bug1861 服务管理>公告录入，接收网点为空，报“服务器错误”;
3,修复了bug1864 服务管理>公告查询/公告维护，发布人信息错误，且公告查询只显示接收网点为发布网点的发布人名称;
4,修复了bug1871 服务管理>公告录入，超过期限的公告信息仍然可以推广显示;
SQL: ---无SQL脚本----------------------
*/



-- 开始   建面单类型表 ------------------------------
CREATE TABLE `cl_tms`.`bo_printsheet` (
  `printsheetid` INT NOT NULL AUTO_INCREMENT COMMENT 'printSheetId#面单类型ID#自增长',
  `printsheetname` VARCHAR(45) NOT NULL COMMENT 'printSheetName#面单类型名称',
  `productcode` VARCHAR(10) NOT NULL COMMENT 'productCode#产品编码',
  `businesstype` TINYINT NOT NULL COMMENT 'businessType#业务场景#关联bo_bizconfig表',
  PRIMARY KEY (`printsheetid`))
COMMENT = '面单类型';


insert into `cl_tms`.`bo_printsheet`(`printsheetname`,`productcode`,`businesstype`)
values('运单','TBMS',1);
insert into `cl_tms`.`bo_printsheet`(`printsheetname`,`productcode`,`businesstype`)
values('子单','TBMS',4);
insert into `cl_tms`.`bo_printsheet`(`printsheetname`,`productcode`,`businesstype`)
values('货物条码','WBMS',5);
-- 结束   建面单类型表 ------------------------------

/*
Reviewer:Jerry.Chen
Author:Summer.Wu
Change Description:
1,注释TBMS,TTMS使用的dubbo服务
SQL: ---无SQL脚本----------------------
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:N/A
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 优化异常监控页面查询速度 - 无SQL脚本
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:N/A
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 新增扫描记录、签收扫描记录直接同步接口 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1931
Reviewer:Terry.Zhong
Author: Terry.Zhong
Unit Test:N
Meet Code Standard:Y
Change Description: 租户管理：移除租户管理页面的删除按钮 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1879
Reviewer:Terry Zhong
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 配载查询>配载单做过车辆到达后，该配载单不能被修改 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1929
Reviewer:Terry Zhong
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
网点营业收入统计>”操作网点“字段根据编号无法筛选 - 无SQL脚本
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1922
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决备用金查询"交易前金额"字段信息未保留小数点后两位的问题 - 无SQL脚本
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1936
Reviewer:Terry.Zhong
Author: Terry.Zhong
Unit Test:N
Meet Code Standard:Y
Change Description: 基础资料模块：导出文件时按业务对象名称来命名文件
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1921
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决网点费用登记>修改功能失效的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1927
Reviewer:Terry.Zhong
Author: Terry.Zhong
Unit Test:N
Meet Code Standard:Y
Change Description: 运单录入：货物的保费金额为0或者为空时不允许保存运单
*/

/*
Author:Summer.Wu
Bugzilla ID:
Date: 2015/07/23
Change Description:
1,把PDA扫描的问题件从手动同步改成自动同步；
2,更改下公告上传图片按钮的样式;
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1869
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决送货登记>已做过自提管理的运单，不能再做送货登记的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1913
Reviewer:Terry.Zhong
Author: Terry.Zhong
Unit Test:N
Meet Code Standard:Y
Change Description: 
1、派车绑定运单界面有权限却无按钮可操作
2、网点费用登记页面有查询权限却无查询按钮可操作
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1866
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决 自提管理>已进行送货登记的运单，再次进行自提登记的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1910
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 基础资料>客户运费报价，报价试算提示没有对应的试算公式（其实是页面完成保存操作后没有刷新缓存）-无SQL
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1631
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决 到货确认时，提示库存为负数，但不显示原来的值的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1644
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决 TTMS >设备管理，若同时注册meid号，接口验证失败的问题 - 无SQL脚本
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:N/A
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 新增租户参数设置功能
*/
UPDATE `cl_tms`.`ui_menu` SET url = '../tenantsetting/tenantsetting.html' WHERE bocode='pub_tenantsetting';

/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:1955
Reviewer:Terry.Zhong
Author:Terry.Zhong
Date: 2015/07/25
Change Description:
1、月结现金收入确认：修正收款明细项不能删除的bug
2、回付现金收入确认：修正了收款明细不能删除的bug
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:1913
Reviewer:Terry.Zhong
Author:Terry.Zhong
Date: 2015/07/25
Change Description:
1、修正派车绑定运单页面权限有误的bug
2、修正网点费用登记页面权限有误的bug
3、修正PDA管理所有页面权限未控制的bug
*/
------------------------------------------------------------------------------------------
/* 租户为0的PDA业务对象数据 */
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('0', 'pda_device', '设备管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('0', 'pda_device_get', '领用管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('0', 'pda_device_fix', '维修管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('0', 'pda_device_state', '状态查询', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('0', 'pda_privilege', '权限管理', '7', 'privilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_privilege', NULL, NULL, NULL, 'privilegeid', 'privilegeid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('0', 'pda_tenant_privilege', '租户授权', '7', 'tenantPrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_tenant_privilege', NULL, NULL, NULL, 'tenantPrivilegeId', 'tenantPrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('0', 'pda_role', '角色管理', '7', 'roleId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_role', NULL, NULL, NULL, 'roleid', 'roleid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('0', 'pda_role_privilege', '用户授权', '7', 'rolePrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_roleprivilege', NULL, NULL, NULL, 'roleprivilegeid', 'roleprivilegeid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);

/* 租户为43的PDA业务对象数据 */
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('43', 'pda_device', '设备管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('43', 'pda_device_get', '领用管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('43', 'pda_device_fix', '维修管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('43', 'pda_device_state', '状态查询', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('43', 'pda_privilege', '权限管理', '7', 'privilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_privilege', NULL, NULL, NULL, 'privilegeid', 'privilegeid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('43', 'pda_tenant_privilege', '租户授权', '7', 'tenantPrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_tenant_privilege', NULL, NULL, NULL, 'tenantPrivilegeId', 'tenantPrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('43', 'pda_role', '角色管理', '7', 'roleId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_role', NULL, NULL, NULL, 'roleid', 'roleid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('43', 'pda_role_privilege', '用户授权', '7', 'rolePrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_roleprivilege', NULL, NULL, NULL, 'roleprivilegeid', 'roleprivilegeid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);

/* 租户为46的PDA业务对象数据 */
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('46', 'pda_device', '设备管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('46', 'pda_device_get', '领用管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('46', 'pda_device_fix', '维修管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('46', 'pda_device_state', '状态查询', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('46', 'pda_privilege', '权限管理', '7', 'privilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_privilege', NULL, NULL, NULL, 'privilegeid', 'privilegeid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('46', 'pda_tenant_privilege', '租户授权', '7', 'tenantPrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_tenant_privilege', NULL, NULL, NULL, 'tenantPrivilegeId', 'tenantPrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('46', 'pda_role', '角色管理', '7', 'roleId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_role', NULL, NULL, NULL, 'roleid', 'roleid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('46', 'pda_role_privilege', '用户授权', '7', 'rolePrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_roleprivilege', NULL, NULL, NULL, 'roleprivilegeid', 'roleprivilegeid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);

/* 租户为47的PDA业务对象数据 */
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('47', 'pda_device', '设备管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('47', 'pda_device_get', '领用管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('47', 'pda_device_fix', '维修管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('47', 'pda_device_state', '状态查询', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('47', 'pda_privilege', '权限管理', '7', 'privilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_privilege', NULL, NULL, NULL, 'privilegeid', 'privilegeid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('47', 'pda_tenant_privilege', '租户授权', '7', 'tenantPrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_tenant_privilege', NULL, NULL, NULL, 'tenantPrivilegeId', 'tenantPrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('47', 'pda_role', '角色管理', '7', 'roleId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_role', NULL, NULL, NULL, 'roleid', 'roleid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('47', 'pda_role_privilege', '用户授权', '7', 'rolePrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_roleprivilege', NULL, NULL, NULL, 'roleprivilegeid', 'roleprivilegeid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);

/* 租户为0的PDA动作数据 */
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device','query','设备查询','设备管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device','edit','设备编辑','设备管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device_get','query','设备领用查询','设备领用管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device_get','edit','设备领用编辑','设备领用管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device_fix','query','设备维修查询','设备维修管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device_fix','edit','设备维修编辑','设备维修管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device_state','query','设备状态查询','设备状态查询');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_privilege','edit','权限编辑','权限管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_tenant_privilege','edit','租户授权','租户授权');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_role','edit','角色编辑','角色管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_role_privilege','query','用户权限查询','用户授权管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_role_privilege','edit','用户权限编辑','用户授权管理');
/* 租户为43的PDA动作数据 */
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_device','query','设备查询','设备管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_device','edit','设备编辑','设备管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_device_get','query','设备领用查询','设备领用管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_device_get','edit','设备领用编辑','设备领用管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_device_fix','query','设备维修查询','设备维修管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_device_fix','edit','设备维修编辑','设备维修管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_device_state','query','设备状态查询','设备状态查询');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_privilege','query','权限查询','权限管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_privilege','edit','权限编辑','权限管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_tenant_privilege','edit','租户授权','租户授权');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_role','edit','角色编辑','角色管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_role_privilege','query','用户权限查询','用户授权管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pda_role_privilege','edit','用户权限编辑','用户授权管理');

/* 租户为46的PDA动作数据 */
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_device','query','设备查询','设备管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_device','edit','设备编辑','设备管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_device_get','query','设备领用查询','设备领用管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_device_get','edit','设备领用编辑','设备领用管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_device_fix','query','设备维修查询','设备维修管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_device_fix','edit','设备维修编辑','设备维修管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_device_state','query','设备状态查询','设备状态查询');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_privilege','query','权限查询','权限管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_privilege','edit','权限编辑','权限管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_tenant_privilege','edit','租户授权','租户授权');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_role','edit','角色编辑','角色管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_role_privilege','query','用户权限查询','用户授权管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pda_role_privilege','edit','用户权限编辑','用户授权管理');

/* 租户为47的PDA动作数据 */
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_device','query','设备查询','设备管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_device','edit','设备编辑','设备管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_device_get','query','设备领用查询','设备领用管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_device_get','edit','设备领用编辑','设备领用管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_device_fix','query','设备维修查询','设备维修管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_device_fix','edit','设备维修编辑','设备维修管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_device_state','query','设备状态查询','设备状态查询');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_privilege','query','权限查询','权限管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_privilege','edit','权限编辑','权限管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_tenant_privilege','edit','租户授权','租户授权');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_role','edit','角色编辑','角色管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_role_privilege','query','用户权限查询','用户授权管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pda_role_privilege','edit','用户权限编辑','用户授权管理');

/*租户ID为0的权限数据*/
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device_get','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device_get','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device_fix','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device_fix','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device_state','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_privilege','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_privilege','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_tenant_privilege','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_role','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_role_privilege','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_role_privilege','edit',1);

/*租户ID为43的权限数据*/
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_device','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_device','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_device_get','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_device_get','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_device_fix','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_device_fix','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_device_state','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_privilege','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_privilege','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_tenant_privilege','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_role','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_role_privilege','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pda_role_privilege','edit',1);

/*租户ID为46的权限数据*/
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_device','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_device','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_device_get','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_device_get','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_device_fix','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_device_fix','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_device_state','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_privilege','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_privilege','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_tenant_privilege','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_role','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_role_privilege','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pda_role_privilege','edit',1);

/*租户ID为47的权限数据*/
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_device','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_device','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_device_get','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_device_get','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_device_fix','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_device_fix','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_device_state','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_privilege','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_privilege','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_tenant_privilege','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_role','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_role_privilege','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pda_role_privilege','edit',1);

/*调整用户授权页面菜单显示的顺序*/
UPDATE `cl_tms`.`ui_menu` SET bocode = 'pda_device' WHERE menuname = '设备管理' AND parentmenuid = 26;
UPDATE `cl_tms`.`ui_menu` SET bocode = 'pda_device_get' WHERE menuname = '领用管理' AND parentmenuid = 26;
UPDATE `cl_tms`.`ui_menu` SET bocode = 'pda_device_fix' WHERE menuname = '维修管理' AND parentmenuid = 26;
UPDATE `cl_tms`.`ui_menu` SET bocode = 'pda_device_state' WHERE menuname = '状态查询' AND parentmenuid = 26;
UPDATE `cl_tms`.`ui_menu` SET bocode = 'pda_privilege' WHERE menuname = '权限管理' AND parentmenuid = 27;
UPDATE `cl_tms`.`ui_menu` SET bocode = 'pda_tenant_privilege' WHERE menuname = '租户授权' AND parentmenuid = 27;
UPDATE `cl_tms`.`ui_menu` SET bocode = 'pda_role' WHERE menuname = '角色管理' AND parentmenuid = 27;
UPDATE `cl_tms`.`ui_menu` SET bocode = 'pda_role_privilege' WHERE menuname = '用户授权' AND parentmenuid = 27;
------------------------------------------------------------------------------------------

/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:1839
Reviewer:Terry.Zhong
Author:Terry.Zhong
Date: 2015/07/25
Change Description:运单打印：修正运单打印页面中没有显示中文名称的bug
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:1964
Reviewer:Terry.Zhong
Author:Terry.Zhong
Date: 2015/07/25
Change Description:子单打印：修正子单打印页面中没有显示中文名称的bug
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1950
Reviewer:terry.zhong
Author:wolf.lang
Unit Test:N
Meet Code Standard:Y
Change Description: 基础资料>客户运费报价，超过失效时间的报价也能够计算 -无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1833
Reviewer:terry.zhong
Author:wolf.lang
Unit Test:N
Meet Code Standard:Y
Change Description: 回单管理>回单返件扫描，订单提示出错 -无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1953
Reviewer:terry.zhong
Author:wolf.lang
Unit Test:N
Meet Code Standard:Y
Change Description: 绑定派车：修正进去运单详情页面时无法关闭的bug
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:N/A
Reviewer:Terry.Zhong
Author:Terry.Zhong
Unit Test:N
Meet Code Standard:Y
Change Description: 
1、将用户编码 改名为 “用户账号”
2、 将用户名称 改名为“用户姓名”
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET fieldname = '用户账号' WHERE bocode = 'pub_user' AND fieldcode = 'userCode';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET fieldname = '用户姓名' WHERE bocode = 'pub_user' AND fieldcode = 'userName';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET fieldname = '用户账号' WHERE bocode = 'pub_user_customer' AND fieldcode = 'userCode';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET fieldname = '用户姓名' WHERE bocode = 'pub_user_customer' AND fieldcode = 'userName';


/*
Product Name:Chenlai TMS
Bugzilla ID:1966
Reviewer:Jerry.Chen
Author:Summer.Wu
Change Description: 
1,修复了bug：1966 运单导入>导入附件后报错
SQL：----------------Summer-SQL-start----------
*/
/* ----生产库已有这些数据-----------------------------------
-- 租户ID为0
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','bocode','业务对象编码',NULL,'0','S','bocode','50','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','businessType','业务场景',NULL,'0','B','businesstype','1','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','configId','业务场景配置ID',NULL,'0','N','configid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','fieldCode','字段编码',NULL,'0','S','fieldcode','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','fieldName','字段名称',NULL,'0','S','fieldname','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','lookupsource','来源业务对象',NULL,'0','S','lookupSource','50','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','required','必填',NULL,'0','B','required','1','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','tabIndex','显示(操作)顺序 ',NULL,'0','N','tabindex','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','tenantId','租户ID',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);

-- 租户ID为43
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','view_importexcel','bocode','业务对象编码',NULL,'0','S','bocode','50','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','view_importexcel','businessType','业务场景',NULL,'0','B','businesstype','1','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','view_importexcel','configId','业务场景配置ID',NULL,'0','N','configid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','view_importexcel','fieldCode','字段编码',NULL,'0','S','fieldcode','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','view_importexcel','fieldName','字段名称',NULL,'0','S','fieldname','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','view_importexcel','lookupsource','来源业务对象',NULL,'0','S','lookupSource','50','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','view_importexcel','required','必填',NULL,'0','B','required','1','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','view_importexcel','tabIndex','显示(操作)顺序 ',NULL,'0','N','tabindex','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','view_importexcel','tenantId','租户ID',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);

-- 租户ID为46
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','view_importexcel','bocode','业务对象编码',NULL,'0','S','bocode','50','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','view_importexcel','businessType','业务场景',NULL,'0','B','businesstype','1','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','view_importexcel','configId','业务场景配置ID',NULL,'0','N','configid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','view_importexcel','fieldCode','字段编码',NULL,'0','S','fieldcode','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','view_importexcel','fieldName','字段名称',NULL,'0','S','fieldname','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','view_importexcel','lookupsource','来源业务对象',NULL,'0','S','lookupSource','50','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','view_importexcel','required','必填',NULL,'0','B','required','1','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','view_importexcel','tabIndex','显示(操作)顺序 ',NULL,'0','N','tabindex','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','view_importexcel','tenantId','租户ID',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);

-- 租户ID为47
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','view_importexcel','bocode','业务对象编码',NULL,'0','S','bocode','50','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','view_importexcel','businessType','业务场景',NULL,'0','B','businesstype','1','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','view_importexcel','configId','业务场景配置ID',NULL,'0','N','configid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','view_importexcel','fieldCode','字段编码',NULL,'0','S','fieldcode','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','view_importexcel','fieldName','字段名称',NULL,'0','S','fieldname','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','view_importexcel','lookupsource','来源业务对象',NULL,'0','S','lookupSource','50','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','view_importexcel','required','必填',NULL,'0','B','required','1','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','view_importexcel','tabIndex','显示(操作)顺序 ',NULL,'0','N','tabindex','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','view_importexcel','tenantId','租户ID',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
-- --------------Summer-SQL-END----------
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1869
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决送货登记>已做过自提管理的运单，不能再做送货登记的问题 - 无SQL脚本
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:N/A
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 将网点维护页面和网点参数配置页面合并成一个页面
*/
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `datasource`='tbms' WHERE `bocode`='pub_branchsetting';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `displayorder` = `displayorder` + 50 WHERE `bocode` = 'pub_branchsetting';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `lookupsource` = '',`editcontrol` = 'DBText' WHERE `bocode` = 'pub_branchsetting' AND `fieldcode` = 'branchcode';



/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1991
Reviewer:Tetty
Author: Elvis.cai
Unit Test:N
Meet Code Standard:Y
Change Description: 月结单修改>需支持批量打印 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:
Reviewer:Jerry.Chen
Author:Summer.Wu
Unit Test:N
Meet Code Standard:Y
Change Description:
1,优化代码，去除tony注释部分;
2,修复了装车扫描跟卸车扫描PDA数据的逻辑漏洞；
SQL:-----无SQL脚本----------------------
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:1988
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决只显示了登录的网点，未显示登录的账号的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2008
Reviewer:terry.zhong
Author:terry.zhong
Unit Test:N
Meet Code Standard:Y
Change Description:外部用户定义：修正页面打不开的bug
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:N/A
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决送货查询，追加的运单货物明细不能删除的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:N/A
Reviewer:Terry.Zhong
Author:Terry.Zhong
Unit Test:N
Meet Code Standard:Y
Change Description:解决除辰来管理之外有其他租户有权限进行单号规则设置的问题
*/
DELETE FROM `cl_tms`.`auth_permission` WHERE tenantid <> 0 AND bocode = 'pub_reporttemplate';
DELETE FROM `cl_tms`.`auth_permission` WHERE tenantid <> 0 AND bocode = 'bo_sequence';

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:2010
Author: Summer.Wu
Change Description: 解决bug 2010 用户授权>超级管理员权限列表中无“操作日志/登录日志”权限项 
SQL:-- --------------Summer-SQL-START----------
*/
INSERT INTO `cl_tms`.`auth_permission` (`permissionid`, `tenantid`, `ownertype`, `owner`, `bocode`, `actioncode`) VALUES (270, 0, 1, '0', 'log_bizlog', 'log_bizlog_query');
INSERT INTO `cl_tms`.`auth_permission` (`permissionid`, `tenantid`, `ownertype`, `owner`, `bocode`, `actioncode`) VALUES (271, 0, 1, '0', 'log_loginlog', 'query');
UPDATE `cl_tms`.`ui_menu` SET `bocode`='log_bizlog' WHERE  `menuid`=174;
-- --------------Summer-SQL-END----------

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: 
Bugzilla ID:1949
Author: Elvis.cai
Change Description: 解决bug 回付单修改>回付清单的信息显示错误
 SQL:-- --------------Elvis-SQL-START----------
*/

-- --------------Elvis-SQL-END----------=======

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1031
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
员工类型只到租户级别，也就是要去掉“所属网点”，同时保证编码和名称不能重复
*/

Alter table `cl_tms`.`pub_stafftype`   
  drop column `branchcode`

DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE  `tenantid`=0 AND `bocode`='pub_stafftype' AND `fieldcode`='branchCode' AND `fieldtype`=0;
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE  `tenantid`=43 AND `bocode`='pub_stafftype' AND `fieldcode`='branchCode' AND `fieldtype`=0;
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE  `tenantid`=46 AND `bocode`='pub_stafftype' AND `fieldcode`='branchCode' AND `fieldtype`=0;
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE  `tenantid`=47 AND `bocode`='pub_stafftype' AND `fieldcode`='branchCode' AND `fieldtype`=0;

DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE  `tenantid`=0 AND `bocode`='pub_stafftype' AND `fieldcode`='branchCode' AND `fieldtype`=1;
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE  `tenantid`=43 AND `bocode`='pub_stafftype' AND `fieldcode`='branchCode' AND `fieldtype`=1;
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE  `tenantid`=46 AND `bocode`='pub_stafftype' AND `fieldcode`='branchCode' AND `fieldtype`=1;
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE  `tenantid`=47 AND `bocode`='pub_stafftype' AND `fieldcode`='branchCode' AND `fieldtype`=1;

/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:2004
Reviewer:Jerry.Chen
Author:Summer.Wu
Unit Test:N
Meet Code Standard:Y
Change Description:
1,修复了bug 2004 短驳>"车目的网点"字段无信息显示（导致无法做短驳）;   --无SQL脚本-----
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2014
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 事后配载>“装车图案”上传按钮没有了
*/
-----------------------------------------------------------------
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1987,1986,1983
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:1987:派件收款登记>“实收货款”字段默认值显示错误;1986:派件收款登记>运单的代收货款为空时，保存时系统报错500;1983:派件收款登记>录入已做过收款登记的运单号，系统报错500.
*/
---------------------------------------------------------------------------------------------------------
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1959
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:1959:回单管理>回单收件扫描，缺少图片上传按钮
*/
------------------------------------------------------------------------------------------------------

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:N/A
Reviewer:jerry.chen
Author:wolf.lang
Unit Test:N
Meet Code Standard:Y
Change Description:修改员工类型 的关联问题
*/
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `contextrule`='[{"status": ["update","other"],"rules":[{"field":"staffCode","meta":{"disabled":true}}]},{"status": ["insert"],"rules":[{"field":"staffCode","meta":{"disabled":false}}]},{"condition": "[branchCode]","rules": [{"field": "positionId", "lookup": {"fixedFilter": "[branchCode] == \\"${branchCode}\\""}},{"field": "deptId", "lookup": {"fixedFilter": "[branchCode] == \\"${branchCode}\\""}}]}]' WHERE  `tenantid`=0 AND `bocode`='pub_staff';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `contextrule`='[{"status": ["update","other"],"rules":[{"field":"staffCode","meta":{"disabled":true}}]},{"status": ["insert"],"rules":[{"field":"staffCode","meta":{"disabled":false}}]},{"condition": "[branchCode]","rules": [{"field": "positionId", "lookup": {"fixedFilter": "[branchCode] == \\"${branchCode}\\""}},{"field": "deptId", "lookup": {"fixedFilter": "[branchCode] == \\"${branchCode}\\""}}]}]' WHERE  `tenantid`=43 AND `bocode`='pub_staff';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `contextrule`='[{"status": ["update","other"],"rules":[{"field":"staffCode","meta":{"disabled":true}}]},{"status": ["insert"],"rules":[{"field":"staffCode","meta":{"disabled":false}}]},{"condition": "[branchCode]","rules": [{"field": "positionId", "lookup": {"fixedFilter": "[branchCode] == \\"${branchCode}\\""}},{"field": "deptId", "lookup": {"fixedFilter": "[branchCode] == \\"${branchCode}\\""}}]}]' WHERE  `tenantid`=46 AND `bocode`='pub_staff';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `contextrule`='[{"status": ["update","other"],"rules":[{"field":"staffCode","meta":{"disabled":true}}]},{"status": ["insert"],"rules":[{"field":"staffCode","meta":{"disabled":false}}]},{"condition": "[branchCode]","rules": [{"field": "positionId", "lookup": {"fixedFilter": "[branchCode] == \\"${branchCode}\\""}},{"field": "deptId", "lookup": {"fixedFilter": "[branchCode] == \\"${branchCode}\\""}}]}]' WHERE  `tenantid`=47 AND `bocode`='pub_staff';

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1976
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 运单录入>“支付方式”默认显示错误，“运费”字段为非必填项，保存不应提示“请输入运费”  -无SQL脚本
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:
Author:Summer.Wu
Change Description:
1,修复了辰来总部部分页面缺失的问题；
SQL:--------Summer-SQL-START----------
*/
UPDATE `cl_tms`.`ui_menu` SET `visible`=1 WHERE  `menuid`=36;
UPDATE `cl_tms`.`ui_menu` SET `visible`=1 WHERE  `menuid`=37;
UPDATE `cl_tms`.`ui_menu` SET `visible`=1 WHERE  `menuid`=38;
UPDATE `cl_tms`.`ui_menu` SET `bocode`='bo_sequence' WHERE  `menuid`=42;
-- ------Summer-SQL-END----------

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:2007
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决送货确认>该运单做过配送异常后，运单状态应为“已入库”，送货确认不应存在该运单的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2013
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 用户密码修改>保存报错500 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2009
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
预配载>车辆信息未保留两位小数 - 无SQL脚本
*/
-------------------------------------------------------------------------------------------
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:562
Bugzilla ID:1961
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:1959:给运单，配置，到货，送货添加操作日志
*/
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='goodsarrivalId', `dbtable`='st_goodstracking' WHERE  `tenantid`=0 AND `bocode`='st_goodsarrival';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='goodsarrivalId', `dbtable`='st_goodstracking' WHERE  `tenantid`=43 AND `bocode`='st_goodsarrival';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='goodsarrivalId', `dbtable`='st_goodstracking' WHERE  `tenantid`=46 AND `bocode`='st_goodsarrival';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='goodsarrivalId', `dbtable`='st_goodstracking' WHERE  `tenantid`=47 AND `bocode`='st_goodsarrival';

UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=0 AND `bocode`='st_delivery';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=0 AND `bocode`='st_deliveryquery';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=0 AND `bocode`='st_deliveryverify';

UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=43 AND `bocode`='st_delivery';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=43 AND `bocode`='st_deliveryquery';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=43 AND `bocode`='st_deliveryverify';

UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=46 AND `bocode`='st_delivery';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=46 AND `bocode`='st_deliveryquery';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=46 AND `bocode`='st_deliveryverify';

UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=47 AND `bocode`='st_delivery';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=47 AND `bocode`='st_deliveryquery';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=47 AND `bocode`='st_deliveryverify';
-----------------------------------------------------------------------------------------------------------------------------


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2022
Reviewer:terry.zhong
Author:terry.zhong
Unit Test:N
Meet Code Standard:Y
Change Description:平台：修正了登录页面及系统主页标题显示错误的bug
*/
UPDATE `sys_product` SET productname = 'WMS 仓储管理系统' WHERE productcode = 'WBMS';
UPDATE `sys_product` SET productname = 'WMS 仓储管理系统' WHERE productcode = 'WMS';
UPDATE `sys_product` SET productname = 'TMS 运输管理系统' WHERE productcode = 'TBMS';
UPDATE `sys_product` SET productname = 'EMS 快递管理系统' WHERE productcode = 'EMS';

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1848
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
网点参数配置>“是否到付/是否代收”、配载权限设置功能失效 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1993
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 运单导入>运单保存报错500- 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2023
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 单据设置>“结算类型”显示错误 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1974
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 设备管理>修改记录是报错500 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2015
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 员工>报错报错500
*/
Alter table `cl_tms`.`pub_staff`   
  change `stafftypeid` `stafftypeid` int(11) NULL   COMMENT 'staffTypeId#员工类型',
  change `sex` `sex` tinyint(4) NULL   COMMENT 'sex#性别#可选值：1-男； 2-女； 0-未知',
  change `deptid` `deptid` int(11) NULL   COMMENT 'deptId#所属部门',
  change `mobile` `mobile` varchar(11) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'mobile#手机',
  change `positionid` `positionid` int(11) NULL   COMMENT 'positionId#职位';
  
/*
Author:Summer.Wu
Change Description：解决系统管理，基础资料页面名称与权限名称一致性的问题；
Sql:------------------SummerSqlStart---------------------------------
*/
	-- 租户ID为0
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='缓存配置' WHERE  `tenantid`=0 AND `bocode`='bo_cacheconfig';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='业务对象定制' WHERE  `tenantid`=0 AND `bocode`='bo_bizobjectmeta';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='租户管理' WHERE  `tenantid`=0 AND `bocode`='sys_tenant';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='单号规则' WHERE  `tenantid`=0 AND `bocode`='bo_sequence';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='地址信息维护' WHERE  `tenantid`=0 AND `bocode`='pub_companyarea';

	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='外部用户定义' WHERE  `tenantid`=0 AND `bocode`='pub_user_customer';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='角色管理' WHERE  `tenantid`=0 AND `bocode`='auth_role';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='用户定义' WHERE  `tenantid`=0 AND `bocode`='pub_user';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='网点维护' WHERE  `tenantid`=0 AND `bocode`='pub_branch';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='目的地维护' WHERE  `tenantid`=0 AND `bocode`='pub_destination';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='客户' WHERE  `tenantid`=0 AND `bocode`='pub_customer';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='支付方式' WHERE  `tenantid`=0 AND `bocode`='pub_paymethod';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='币种' WHERE  `tenantid`=0 AND `bocode`='pub_currency';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='费用类型' WHERE  `tenantid`=0 AND `bocode`='pub_fee';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='部门信息' WHERE  `tenantid`=0 AND `bocode`='pub_department';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='客户类型' WHERE  `tenantid`=0 AND `bocode`='pub_customertype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='货物类型' WHERE  `tenantid`=0 AND `bocode`='pub_goodstype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='货物' WHERE  `tenantid`=0 AND `bocode`='pub_goods';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='收货方式' WHERE  `tenantid`=0 AND `bocode`='pub_pickupmethod';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='员工' WHERE  `tenantid`=0 AND `bocode`='pub_staff';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='包装' WHERE  `tenantid`=0 AND `bocode`='pub_packagetype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='车辆供应商' WHERE  `tenantid`=0 AND `bocode`='pub_vehiclesupplier';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='GPS绑定' WHERE  `tenantid`=0 AND `bocode`='st_gpsbinding';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='结算类型' WHERE  `tenantid`=0 AND `bocode`='pub_settlementtype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='手续费' WHERE  `tenantid`=0 AND `bocode`='pub_servicefee';
		
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='计费方式' WHERE  `tenantid`=0 AND `bocode`='pub_weighingmethod';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='职位管理' WHERE  `tenantid`=0 AND `bocode`='pub_position';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='员工类型' WHERE  `tenantid`=0 AND `bocode`='pub_stafftype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='问题件类型' WHERE  `tenantid`=0 AND `bocode`='pub_troubletype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='车辆类型' WHERE  `tenantid`=0 AND `bocode`='pub_vehicletype';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='送货方式' WHERE  `tenantid`=0 AND `bocode`='pub_shippingmethod';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='运输类型' WHERE  `tenantid`=0 AND `bocode`='pub_transporttype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='车辆信息' WHERE  `tenantid`=0 AND `bocode`='pub_vehicle';
	
	-- 租户ID为43
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='缓存配置' WHERE  `tenantid`=43 AND `bocode`='bo_cacheconfig';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='业务对象定制' WHERE  `tenantid`=43 AND `bocode`='bo_bizobjectmeta';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='租户管理' WHERE  `tenantid`=43 AND `bocode`='sys_tenant';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='单号规则' WHERE  `tenantid`=43 AND `bocode`='bo_sequence';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='地址信息维护' WHERE  `tenantid`=43 AND `bocode`='pub_companyarea';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='角色管理' WHERE  `tenantid`=43 AND `bocode`='auth_role';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='外部用户定义' WHERE  `tenantid`=43 AND `bocode`='pub_user_customer';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='用户定义' WHERE  `tenantid`=43 AND `bocode`='pub_user';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='网点维护' WHERE  `tenantid`=43 AND `bocode`='pub_branch';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='目的地维护' WHERE  `tenantid`=43 AND `bocode`='pub_destination';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='客户' WHERE  `tenantid`=43 AND `bocode`='pub_customer';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='支付方式' WHERE  `tenantid`=43 AND `bocode`='pub_paymethod';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='币种' WHERE  `tenantid`=43 AND `bocode`='pub_currency';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='费用类型' WHERE  `tenantid`=43 AND `bocode`='pub_fee';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='部门信息' WHERE  `tenantid`=43 AND `bocode`='pub_department';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='客户类型' WHERE  `tenantid`=43 AND `bocode`='pub_customertype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='货物类型' WHERE  `tenantid`=43 AND `bocode`='pub_goodstype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='货物' WHERE  `tenantid`=43 AND `bocode`='pub_goods';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='包装' WHERE  `tenantid`=43 AND `bocode`='pub_packagetype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='员工' WHERE  `tenantid`=43 AND `bocode`='pub_staff';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='收货方式' WHERE  `tenantid`=43 AND `bocode`='pub_pickupmethod';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='结算类型' WHERE  `tenantid`=43 AND `bocode`='pub_settlementtype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='车辆供应商' WHERE  `tenantid`=43 AND `bocode`='pub_vehiclesupplier';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='GPS绑定' WHERE  `tenantid`=43 AND `bocode`='st_gpsbinding';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='计费方式' WHERE  `tenantid`=43 AND `bocode`='pub_weighingmethod';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='手续费' WHERE  `tenantid`=43 AND `bocode`='pub_servicefee';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='职位管理' WHERE  `tenantid`=43 AND `bocode`='pub_position';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='员工类型' WHERE  `tenantid`=43 AND `bocode`='pub_stafftype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='问题件类型' WHERE  `tenantid`=43 AND `bocode`='pub_troubletype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='送货方式' WHERE  `tenantid`=43 AND `bocode`='pub_shippingmethod';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='运输类型' WHERE  `tenantid`=43 AND `bocode`='pub_transporttype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='车辆信息' WHERE  `tenantid`=43 AND `bocode`='pub_vehicle';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='车辆类型' WHERE  `tenantid`=43 AND `bocode`='pub_vehicletype';
	
	-- 租户ID为46
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='缓存配置' WHERE  `tenantid`=46 AND `bocode`='bo_cacheconfig';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='业务对象定制' WHERE  `tenantid`=46 AND `bocode`='bo_bizobjectmeta';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='租户管理' WHERE  `tenantid`=46 AND `bocode`='sys_tenant';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='单号规则' WHERE  `tenantid`=46 AND `bocode`='bo_sequence';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='地址信息维护' WHERE  `tenantid`=46 AND `bocode`='pub_companyarea';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='角色管理' WHERE  `tenantid`=46 AND `bocode`='auth_role';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='外部用户定义' WHERE  `tenantid`=46 AND `bocode`='pub_user_customer';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='用户定义' WHERE  `tenantid`=46 AND `bocode`='pub_user';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='网点维护' WHERE  `tenantid`=46 AND `bocode`='pub_branch';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='目的地维护' WHERE  `tenantid`=46 AND `bocode`='pub_destination';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='客户' WHERE  `tenantid`=46 AND `bocode`='pub_customer';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='支付方式' WHERE  `tenantid`=46 AND `bocode`='pub_paymethod';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='币种' WHERE  `tenantid`=46 AND `bocode`='pub_currency';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='费用类型' WHERE  `tenantid`=46 AND `bocode`='pub_fee';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='部门信息' WHERE  `tenantid`=46 AND `bocode`='pub_department';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='客户类型' WHERE  `tenantid`=46 AND `bocode`='pub_customertype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='货物类型' WHERE  `tenantid`=46 AND `bocode`='pub_goodstype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='货物' WHERE  `tenantid`=46 AND `bocode`='pub_goods';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='包装' WHERE  `tenantid`=46 AND `bocode`='pub_packagetype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='员工' WHERE  `tenantid`=46 AND `bocode`='pub_staff';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='收货方式' WHERE  `tenantid`=46 AND `bocode`='pub_pickupmethod';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='结算类型' WHERE  `tenantid`=46 AND `bocode`='pub_settlementtype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='车辆供应商' WHERE  `tenantid`=46 AND `bocode`='pub_vehiclesupplier';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='GPS绑定' WHERE  `tenantid`=46 AND `bocode`='st_gpsbinding';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='计费方式' WHERE  `tenantid`=46 AND `bocode`='pub_weighingmethod';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='手续费' WHERE  `tenantid`=46 AND `bocode`='pub_servicefee';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='职位管理' WHERE  `tenantid`=46 AND `bocode`='pub_position';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='员工类型' WHERE  `tenantid`=46 AND `bocode`='pub_stafftype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='问题件类型' WHERE  `tenantid`=46 AND `bocode`='pub_troubletype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='送货方式' WHERE  `tenantid`=46 AND `bocode`='pub_shippingmethod';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='运输类型' WHERE  `tenantid`=46 AND `bocode`='pub_transporttype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='车辆信息' WHERE  `tenantid`=46 AND `bocode`='pub_vehicle';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='车辆类型' WHERE  `tenantid`=46 AND `bocode`='pub_vehicletype';
	
	-- 租户ID为47
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='缓存配置' WHERE  `tenantid`=47 AND `bocode`='bo_cacheconfig';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='业务对象定制' WHERE  `tenantid`=47 AND `bocode`='bo_bizobjectmeta';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='租户管理' WHERE  `tenantid`=47 AND `bocode`='sys_tenant';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='单号规则' WHERE  `tenantid`=47 AND `bocode`='bo_sequence';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='地址信息维护' WHERE  `tenantid`=47 AND `bocode`='pub_companyarea';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='角色管理' WHERE  `tenantid`=47 AND `bocode`='auth_role';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='外部用户定义' WHERE  `tenantid`=47 AND `bocode`='pub_user_customer';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='用户定义' WHERE  `tenantid`=47 AND `bocode`='pub_user';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='网点维护' WHERE  `tenantid`=47 AND `bocode`='pub_branch';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='目的地维护' WHERE  `tenantid`=47 AND `bocode`='pub_destination';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='客户' WHERE  `tenantid`=47 AND `bocode`='pub_customer';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='支付方式' WHERE  `tenantid`=47 AND `bocode`='pub_paymethod';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='币种' WHERE  `tenantid`=47 AND `bocode`='pub_currency';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='费用类型' WHERE  `tenantid`=47 AND `bocode`='pub_fee';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='部门信息' WHERE  `tenantid`=47 AND `bocode`='pub_department';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='客户类型' WHERE  `tenantid`=47 AND `bocode`='pub_customertype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='货物类型' WHERE  `tenantid`=47 AND `bocode`='pub_goodstype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='货物' WHERE  `tenantid`=47 AND `bocode`='pub_goods';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='包装' WHERE  `tenantid`=47 AND `bocode`='pub_packagetype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='员工' WHERE  `tenantid`=47 AND `bocode`='pub_staff';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='收货方式' WHERE  `tenantid`=47 AND `bocode`='pub_pickupmethod';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='结算类型' WHERE  `tenantid`=47 AND `bocode`='pub_settlementtype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='车辆供应商' WHERE  `tenantid`=47 AND `bocode`='pub_vehiclesupplier';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='GPS绑定' WHERE  `tenantid`=47 AND `bocode`='st_gpsbinding';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='计费方式' WHERE  `tenantid`=47 AND `bocode`='pub_weighingmethod';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='手续费' WHERE  `tenantid`=47 AND `bocode`='pub_servicefee';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='职位管理' WHERE  `tenantid`=47 AND `bocode`='pub_position';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='员工类型' WHERE  `tenantid`=47 AND `bocode`='pub_stafftype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='问题件类型' WHERE  `tenantid`=47 AND `bocode`='pub_troubletype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='送货方式' WHERE  `tenantid`=47 AND `bocode`='pub_shippingmethod';
	
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='运输类型' WHERE  `tenantid`=47 AND `bocode`='pub_transporttype';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='车辆信息' WHERE  `tenantid`=47 AND `bocode`='pub_vehicle';
	UPDATE `cl_tms`.`bo_bizobjectmeta` SET `boname`='车辆类型' WHERE  `tenantid`=47 AND `bocode`='pub_vehicletype';
	
	-- 删除网点设置的权限相关信息
	delete from `cl_tms`.`bo_bizaction` where bocode = 'pub_branchsetting';
	delete from `cl_tms`.`auth_permission` where bocode = 'pub_branchsetting';
-- ----------------SummerSqlEnd---------------------------------


-- 删除打印设置中的"tenantid"
delete from `cl_tms`.`bo_bizconfig` where tenantid=0 and businessType=4 and bocode='wb_waybillgoods' and fieldCode='tenantId';


-- 调整两个字段的长度
ALTER TABLE `cl_tms`.`pub_tenantsetting` 
CHANGE COLUMN `ruleversion` `ruleversion` INT NULL DEFAULT '0' COMMENT '运单规则版本号' ,
CHANGE COLUMN `appversion` `appversion` INT NOT NULL DEFAULT '0' COMMENT 'App版本信息' ;

update `cl_tms`.`bo_bizfieldmeta` set length=11 where bocode='pub_tenantsetting' and fieldcode in ('ruleversion','appversion');

  
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:2016
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决租户参数设置>修改信息报错500的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2019
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 事后配载>配载成功后，在配载查询页面查看不到该记录  - 无SQL脚本
*/
---------------------------------------------------------------------------------------------------------------------
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:562
Bugzilla ID:1985
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:1985:货款查询>IE浏览器下，查看货物详细页面显示“无法显示该页面”.
*/
--------------------------------------------------------------------------------------------------

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2031
Reviewer:Jerry Chen
Author:Elvis.cai
Unit Test:N
Meet Code Standard:Y
Change Description: 
 用户定义>保存报错500
*/
--------Elvis----------sql START-----------------
ALTER TABLE `cl_tms`.`pub_user`   
  CHANGE `tel` `tel` VARCHAR(45) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'tel#电话号码';
  ---------Elvis----------sql end----------
  
 /*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2028
Reviewer:Terry Zhong
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 运输管理>配载查询，配载明细图片名称出错   - 无SQL脚本
*/

/*
Product Name:Chenlai TBMS
Version:1.0
Feature ID: 增加打印时数据过滤
Bugzilla ID:N/A
Reviewer:tony.tong
Author:Honger.zheng
Unit Test:Y
Meet Code Standard:Y
Change Description: 增加打印时数据过滤
*/

/*
Product Name:Chenlai TBMS
Version:1.0
Feature ID: index login 页修改标题 keywords and description
Bugzilla ID:N/A
Reviewer:tony.tong
Author:Honger.zheng
Unit Test:Y
Meet Code Standard:Y
Change Description: index login 页修改标题 keywords and description
*/

/*
Product Name:Chenlai TBMS
Version:1.0
Feature ID: 增加a标签download模式的导出数据
Bugzilla ID:N/A
Reviewer:tony.tong
Author:Honger.zheng
Unit Test:Y
Meet Code Standard:Y
Change Description: 增加a标签download模式的导出数据
*/

/*
Product Name:Chenlai TBMS
Version:1.0
Feature ID: 数据库控制 不同产品间logo，首页不同
Bugzilla ID:N/A
Reviewer:tony.tong
Author:Honger.zheng
Unit Test:Y
Meet Code Standard:Y
Change Description: 数据库控制 不同产品间logo，首页不同
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:2029
Reviewer:Terry.Zhong
Author:Summer.Wu
Unit Test:N
Meet Code Standard:Y
Change Description:
1,修复了bug 2029 基础资料>单据设置，IE11上控件有问题;--------无SQL脚本----------------
*/

/*
Product Name:Chenlai TBMS
Version:1.0
Feature ID: 打印设置类型根据产品区分
Bugzilla ID:N/A
Reviewer:tony.tong
Author:Honger.zheng
Unit Test:Y
Meet Code Standard:Y
Change Description: 打印设置类型根据产品区分
*/


insert into `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values('0','bo_printsheet','面单类型','2','printSheetId',NULL,NULL,NULL,NULL,'tbms',NULL,'bo_printsheet',NULL,NULL,NULL,NULL,'printSheetId',NULL,NULL,NULL,NULL,'0',NULL,NULL);
insert into `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values('43','bo_printsheet','面单类型','2','printSheetId',NULL,NULL,NULL,NULL,'tbms',NULL,'bo_printsheet',NULL,NULL,NULL,NULL,'printSheetId',NULL,NULL,NULL,NULL,'0',NULL,NULL);
insert into `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values('46','bo_printsheet','面单类型','2','printSheetId',NULL,NULL,NULL,NULL,'tbms',NULL,'bo_printsheet',NULL,NULL,NULL,NULL,'printSheetId',NULL,NULL,NULL,NULL,'0',NULL,NULL);
insert into `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values('47','bo_printsheet','面单类型','2','printSheetId',NULL,NULL,NULL,NULL,'tbms',NULL,'bo_printsheet',NULL,NULL,NULL,NULL,'printSheetId',NULL,NULL,NULL,NULL,'0',NULL,NULL);



insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','bo_printsheet','businessType','#业务场景#关联bo_bizconfig表  ',NULL,'0','N','businesstype','4','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','bo_printsheet','printSheetId','面单类型ID',NULL,'0','N','printsheetid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','bo_printsheet','printSheetName','面单类型名称',NULL,'0','S','printsheetname','45','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','bo_printsheet','productCode','产品编码',NULL,'0','S','productcode','10','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);

insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','bo_printsheet','businessType','#业务场景#关联bo_bizconfig表  ',NULL,'0','N','businesstype','4','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','bo_printsheet','printSheetId','面单类型ID',NULL,'0','N','printsheetid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','bo_printsheet','printSheetName','面单类型名称',NULL,'0','S','printsheetname','45','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('43','bo_printsheet','productCode','产品编码',NULL,'0','S','productcode','10','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);

insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','bo_printsheet','businessType','#业务场景#关联bo_bizconfig表  ',NULL,'0','N','businesstype','4','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','bo_printsheet','printSheetId','面单类型ID',NULL,'0','N','printsheetid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','bo_printsheet','printSheetName','面单类型名称',NULL,'0','S','printsheetname','45','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('46','bo_printsheet','productCode','产品编码',NULL,'0','S','productcode','10','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);

insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','bo_printsheet','businessType','#业务场景#关联bo_bizconfig表  ',NULL,'0','N','businesstype','4','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','bo_printsheet','printSheetId','面单类型ID',NULL,'0','N','printsheetid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','bo_printsheet','printSheetName','面单类型名称',NULL,'0','S','printsheetname','45','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('47','bo_printsheet','productCode','产品编码',NULL,'0','S','productcode','10','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


insert into `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) values('0','bo_printsheet','B','0',NULL,NULL);
insert into `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) values('43','bo_printsheet','B','0',NULL,NULL);
insert into `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) values('46','bo_printsheet','B','0',NULL,NULL);
insert into `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) values('47','bo_printsheet','B','0',NULL,NULL);


insert into `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) values('0','bo_printsheet','1');
insert into `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) values('43','bo_printsheet','1');
insert into `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) values('46','bo_printsheet','1');
insert into `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) values('47','bo_printsheet','1');


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:2055
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决租户参数设置>缺少【查询】按钮的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:2042
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决到货确认>"配载单号"列重复显示的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2054
Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 回单管理>网点回单监控，点击回单附件图片无法退出   - 无SQL脚本
*/
------------------------------------------------------------------------
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2038
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:GPS绑定>"车辆类型"编号显示错误   - 无SQL脚本
*/
------------------------------------------------------------------------

/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:2053
Reviewer:Jerry.Chen
Author:Summer.Wu
Unit Test:N
Meet Code Standard:Y
Change Description:
1,修复了bug 2053 设备管理>打开页面默认数据展示区应无数据显示;
*/
------------------------------------------------------------------------


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2061

Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
 回单管理>中心回单监控，出现寄件网点的监控数据   - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2045

Reviewer:Jerry Chen
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
  基础资料>客户运费报价，低于最低费不按最低费计算   - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:2029
Reviewer:Jerry.Chen
Author:Summer.Wu
Unit Test:N
Meet Code Standard:Y
Change Description:
1,修复了bug 2029 基础资料>单据设置，IE11上控件有问题;--------无SQL脚本----------------
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:568
Bugzilla ID:N/A
Reviewer:Jerry Chen
Author:Elvis.cai
Unit Test:N
Meet Code Standard:Y
Change Description: 
 欢迎页的开发   - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:568
Bugzilla ID:N/A
Reviewer:Jerry Chen
Author:Elvis.cai
Unit Test:N
Meet Code Standard:Y
Change Description: 
 欢迎页的开发，添加TBMS判断   - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:2036
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决网点维护>网点组织结构显示错误的问题 - 无SQL脚本
*/

--------------------------------------------------------------------------------------------------------------
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2039
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:货款监控>"业务员"字段信息显示错误 - 无SQL脚本
*/ 
--------------------------------------------------------------------------------------------------------------
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2073,2069
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:2073:异常监控>问题件查询，缺少寄件客户信息;2069:异常监控>问题件登记，清除将上传文件提示一起清除了. - 无SQL脚本
*/
--------------------------------------------------------------------------------------------------------------

/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:2053
Reviewer:Jerry.Chen
Author:Summer.Wu
Unit Test:N
Meet Code Standard:Y
Change Description:
1,修复了bug 2053 设备管理>打开页面默认数据展示区应无数据显示;
*/
------------------------------------------------------------------------

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:2076
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决财务管理>备用金登记，备用金登记不能精确到小数点2位的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:2078
Reviewer:Jerry.Chen
Author:Summer.Wu
Unit Test:N
Meet Code Standard:Y
Change Description:
1,修复了bug 2078 首页>公告，刷新页面，接收网点及发布网点为空;- 无SQL脚本
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:568
Bugzilla ID:N/A
Reviewer:Jerry Chen
Author:Elvis.cai
Unit Test:N
Meet Code Standard:Y
Change Description: 
 欢迎页的开发，详情页面和一般查询页面合并为一个页面  - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:568
Bugzilla ID:N/A
Reviewer:Jerry Chen
Author:Elvis.cai
Unit Test:N
Meet Code Standard:Y
Change Description: 
 欢迎页的开发，权限设置 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:
Bugzilla ID:2077
Reviewer:Jerry Chen
Author:Elvis.cai
Unit Test:N
Meet Code Standard:Y
Change Description: 首页>问题件，谷歌浏览器点击首页问题件，问题件查询数据缺少“接收网点，问题件类型等 -无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:N/A
Reviewer:Jerry Chen
Author:Elvis.cai
Unit Test:N
Meet Code Standard:Y
Change Description: 
 欢迎页的开发，权限设置,提示图标修改 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:2074
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决TTMS >扫描记录查询，收件扫描时，未显示”客户名称’，且扫描人未显示为“用户姓名‘的问题 - 无SQL脚本
*/


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:N/A
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决数据同步时，TBMS失败，不影响TTMS数据插入的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:2095
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决 财务管理>备用金登记, 交易后金额显示错误的问题 - 无SQL脚本
*/

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:2074
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 解决 TTMS >扫描记录查询，收件扫描时，未显示”客户名称’，且扫描人未显示为“用户姓名‘的问题 - 无SQL脚本
*/