/* 
BUG ID: 1628，解决用户授权页面权限列表显示所有的权限项的问题
*/
DELETE FROM 
cl_tms.auth_permission
WHERE bocode IN (SELECT bocode FROM cl_tms.ui_menu WHERE menuname IN ('缓存配置管理','菜单管理','业务对象定制',
'租户管理','租户图标管理','打印设置','打印设置修改','支付方式','结算类型','计费方式'))
AND ownertype=1 AND owner NOT IN (SELECT userid FROM pub_user WHERE usercode='cladmin');
-- ---------------------------------------------------------------------------------------------------------------



/* 
TASK ID: 565，
Description: 一期功能优化，修复了TBMS边界值的有关问题 
from: summer.wu
SQL:----------Summer-SQL-start--------------------------------------
*/
-- 租户ID为2
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `datatype` = 'N',`length`=10, `scale`=2 WHERE  `tenantid`=2 AND `bocode`='pub_branch' AND `fieldcode`='paymentCollectLimit' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `length`=10 WHERE  `tenantid`=2 AND `bocode`='wb_waybill' AND `fieldcode`='collectAmount' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='^[A-Za-z0-9]+$', `regularmessage`='网点编号仅字母或数字组成！' WHERE  `tenantid`=2 AND `bocode`='pub_branch' AND `fieldcode`='branchCode' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='^[0-9\\(\\),/|\\-]{0,45}$', `regularmessage`='电话格式不正确' WHERE  `tenantid`=2 AND `bocode`='pub_branch' AND `fieldcode`='serviceTel' AND `fieldtype`=0;

-- 租户ID为0
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `datatype` = 'N',`length`=10, `scale`=2 WHERE  `tenantid`=0 AND `bocode`='pub_branch' AND `fieldcode`='paymentCollectLimit' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `length`=10 WHERE  `tenantid`=0 AND `bocode`='wb_waybill' AND `fieldcode`='collectAmount' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='^[A-Za-z0-9]+$', `regularmessage`='网点编号仅字母或数字组成！' WHERE  `tenantid`=0 AND `bocode`='pub_branch' AND `fieldcode`='branchCode' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='^[0-9\\(\\),/|\\-]{0,45}$', `regularmessage`='电话格式不正确' WHERE  `tenantid`=0 AND `bocode`='pub_branch' AND `fieldcode`='serviceTel' AND `fieldtype`=0;
-- ----------------------Summer-SQL-end-----------------------------



/* 
BUG ID: 空。  Task ID:空   PDA权限菜单修复
*/
UPDATE cl_tms.ui_menu SET url='/ttms/view/pdaprivilege/pdarole.html',remark='修改之前的地址：../permission/role.html'
WHERE productcode='TBMS' AND menuname='角色管理';

UPDATE cl_tms.ui_menu SET url='/ttms/view/pdaprivilege/pdastaff.html',remark='修改之前的地址：../permission/userauth.html'
WHERE productcode='TBMS' AND menuname='用户授权';
-- -------------------------------------



/*
网点维护：1）币种取消必填；  2）“是否财...”、“代收金额...”需显示完整
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_branch' AND `fieldcode`='currencyId';
  ALTER TABLE `cl_tms`.`pub_branch`   
  MODIFY `currencyid` VARCHAR(11) NULL   COMMENT 'currencyId#币种id#源自中心币种表';

UPDATE `cl_tms`.`bo_bizfieldmeta` SET `fieldname`='财务中心' WHERE  `bocode`='pub_branch' AND `fieldcode`='isSettlementCenter';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `fieldname`='代收额度' WHERE  `bocode`='pub_branch' AND `fieldcode`='paymentCollectLimit';
-- -----------------------------------------------------------------------------------------------------------------------------



/*
员工：性别、员工类型、职位、所属部门、手机 取消必填
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_staff' AND `fieldcode`='sex';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_staff' AND `fieldcode`='staffTypeId' AND `fieldtype`='1';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_staff' AND `fieldcode`='positionId';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_staff' AND `fieldcode`='deptId';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_staff' AND `fieldcode`='mobile';
-- --------------------------------------------------------------------------------------------------------------------------------



/*
用户定义：新增用户“是否启用”需默认为“启用”
*/
UPDATE bo_bizfieldmeta SET defaultvalue = 1 WHERE bocode = 'pub_user' AND fieldcode = 'isEnabled';
--  --------------------------------------------------------------------------------------------------------------------



/*
职位管理：1）新增职位时，“状态”需默认为“有效”；2）部门取消必填
*/
UPDATE bo_bizfieldmeta SET defaultvalue = 1 WHERE bocode = 'pub_position' AND fieldcode = 'state';
--  --------------------------------------------------------------------------------------------------------------------



/*
客户：结算周期、结算类型 取消必填
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_customer' AND `fieldcode`='settlementPeriod';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_customer' AND `fieldcode`='settlementTypeId';
--  --------------------------------------------------------------------------------------------------------------------



/*
车辆供应商：联系电话 取消必填
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_customer' AND `fieldcode`='settlementTypeId';
--  --------------------------------------------------------------------------------------------------------------------



/* 
 * Feature ID: 581
 * Bugzilla ID: N/A
 * Author: Lmiky Lin
 * Date: 2015/07/09
 * TMS系统新开通租户的基础资料初始化
*/
ALTER TABLE `cl_tms`.`pub_vehiclesupplier`   
MODIFY `settlementperiod` VARCHAR(3) NULL   COMMENT 'settlementPeriod#结算周期#正整数转换来的字符串';
-- --------------------------------------



/*
BUG ID: 空。  Task ID:空 
客户组维护菜单显示
*/
UPDATE `cl_tms`.`ui_menu` SET `bocode`='customergroupmaintain_menu' WHERE  `menucode`=77;
--  --------------------------------------------------------------------------------------------------------------------



--  库存表等表的索引优化
ALTER TABLE `cl_tms`.`st_stock` 
ADD INDEX `ix_st_stock_1` (`branchcode` ASC, `waybillno` ASC);

ALTER TABLE `cl_tms`.`st_goodsarrival` 
ADD INDEX `ix_st_goodsarrival_1` (`stowageno` ASC);

ALTER TABLE `cl_tms`.`wb_waybillgoods` 
ADD INDEX `ix_wb_waybillgoods_1` (`waybillno` ASC);

ALTER TABLE `cl_tms`.`st_goodsarrival` 
ADD INDEX `ix_st_goodsarrival_2` (`waybillno` ASC);
--  --------------------------------------------------------------------------------------------------------------------



/*
	Feature ID: N/A
	Bugzilla ID:1723
	Author:Terry.Zhong
	Date: 2015/07/15
	Change Description:运单录入：短信通知字段输入超长字符串导致运单保存失败
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET fieldname='手机号码',length = 11 WHERE bocode = 'pub_customer' AND fieldcode= 'tel';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET lookupparam='{"returnFieldMap":{"receiverCustomer":"customerName", "receiver": "contactor","receiverTel":"contactTel","receiverProvince":"receiptProvince","receiverCity":"receiptCity","receiverAddress":"receiptPlace","smsMobileNo":"tel"}}' WHERE bocode = 'wb_waybill' AND fieldcode= 'receiverCustomerId';
--  --------------------------------------------------------------------------------------------------------------------



-- 运单录入表增加创建网点字段
ALTER TABLE `cl_tms`.`wb_waybill` 
ADD COLUMN `createbranch` VARCHAR(30) NULL COMMENT 'createBranch#创建网点' AFTER `version`;
--  --------------------------------------------------------------------------------------------------------------------



/*
Reviewer:Terry.Zhong
Author:Terry.Zhong
Date: 2015/07/16
Change Description: 运单查询：修正了运单查询列表中当前位置的读取
*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'wb_waybill', 'createBranch', '创建网点', NULL, '0', 'S', 'createbranch', '30', '0', '57', '10', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'wb_waybill', 'createBranch', '创建网点', NULL, '0', 'S', 'createbranch', '30', '0', '57', '10', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
-- --------------------------------------------------------



/* 
 * Feature ID: 581
 * Bugzilla ID: N/A
 * Author: Lmiky Lin
 * Date: 2015/07/09
 * TMS系统新开通租户的基础资料初始化
*/
-- ----------------SQL BEGIN----------------------
ALTER TABLE `cl_tms`.`pub_vehiclesupplier`   
MODIFY `settlementperiod` VARCHAR(3) NULL   COMMENT 'settlementPeriod#结算周期#正整数转换来的字符串';

UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_customer' AND `fieldcode`='settlementPeriod';
-- ----------------SQL END----------------------



/* 
 * Feature ID: 579
 * Bugzilla ID: N/A
 * Author: Terry.Zhong
 * Date: 2015/07/17
 * 租户表、网点表的字段按平台、TMS两个库分开，涉及引用字段的地方、基础资料页面等都需要修改
*/
-- ----------------SQL BEGIN----------------------
/*新增网点参数配置表*/
DROP TABLE IF EXISTS `pub_branchsetting`;
CREATE TABLE `pub_branchsetting` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `branchcode` varchar(30) NOT NULL COMMENT 'branchCode#分支机构编码',
  `stowagerights` tinyint(3) DEFAULT NULL COMMENT '配载权限#可选值：1- 短驳； 2- 干线',
  `isfreightcollect` tinyint(3) DEFAULT NULL COMMENT '是否到付#可选值：1-支持到付； 0-不支持',
  `ispaymentcollect` tinyint(3) DEFAULT NULL COMMENT '代收货款#可选值：1-是； 0-否',
  `paymentcollectlimit` decimal(10,2) DEFAULT NULL COMMENT '代收金额额度#支持代收货款时，该字段有效',
  `dispatchrange` varchar(2000) DEFAULT NULL COMMENT '送货范围',
  PRIMARY KEY (`tenantid`,`branchcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='存储租户的各级分支机构的业务选项';


/*新增租户参数配置配置表*/
DROP TABLE IF EXISTS `pub_tenantsetting`;
CREATE TABLE `pub_tenantsetting` (
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `scanchildbilltype` tinyint(3) NOT NULL DEFAULT '1' COMMENT 'scanChildBillType#子单扫描设置#可选值：0- 无需扫描子单；1-需扫描子单',
  `goodsarrivaltype` tinyint(3) NOT NULL DEFAULT '1' COMMENT 'goodsArrivalType#先到货确认#可选值： 0- 不需要； 1- 需要# 即是否先到车确认，再到货确认 \r',
  `ruleversion` tinyint(3) DEFAULT '0' COMMENT '运单规则版本号',
  `expresstraceurl` varchar(200) DEFAULT NULL COMMENT '快件跟踪web service地址',
  `managedevice` tinyint(3) DEFAULT '1' COMMENT '设备管理状态：1启用 0禁用',
  `interfacetype` varchar(3) DEFAULT NULL COMMENT '接口类型',
  `aschildbill` tinyint(3) NOT NULL COMMENT '主单作为子单#可选值：1-是；0-否。是表示子单数比件数少1.',
  `appversion` tinyint(3) NOT NULL DEFAULT '0' COMMENT 'App版本信息',
  `applink` varchar(200) NOT NULL COMMENT 'App升级版本地址',
  PRIMARY KEY (`tenantid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='存储各个租户的业务选项';


/*转存原先租户及网点的数据*/
INSERT INTO `cl_tms`.`pub_branchsetting` (`tenantid`, `branchcode`, `stowagerights`, `isfreightcollect`, `ispaymentcollect`, `paymentcollectlimit`, `dispatchrange`)
SELECT `tenantid`, `branchcode`, `stowagerights`, `isfreightcollect`, `ispaymentcollect`, `paymentcollectlimit`, `dispatchrange` FROM `cl_tms`.`pub_branch`;
INSERT INTO `cl_tms`.`pub_tenantsetting` (`tenantid`, `scanchildbilltype`, `goodsarrivaltype`, `ruleversion`, `expresstraceurl`, `managedevice`, `interfacetype`, `aschildbill`, `appversion`, `applink`) SELECT `tenantid`, 1, 1, `ruleversion`, `expresstraceurl`, `managedevice`, `interfacetype`, 0, `appversion`, `applink` FROM `cl_tms`.`sys_tenant`;
UPDATE `cl_tms`.`pub_tenantsetting` INNER JOIN `cl_tms`.`pub_childbillstart` ON pub_tenantsetting.tenantid=pub_childbillstart.tenantid
SET pub_tenantsetting.aschildbill=pub_childbillstart.aschildbill;


/*删除网点表多余字段*/
alter table `cl_tms`.`pub_branch` drop column stowagerights;
alter table `cl_tms`.`pub_branch` drop column isfreightcollect;
alter table `cl_tms`.`pub_branch` drop column ispaymentcollect;
alter table `cl_tms`.`pub_branch` drop column paymentcollectlimit;
alter table `cl_tms`.`pub_branch` drop column dispatchrange;


/*删除租户表多余字段*/
alter table `cl_tms`.`sys_tenant` drop column ruleversion;
alter table `cl_tms`.`sys_tenant` drop column expresstraceurl;
alter table `cl_tms`.`sys_tenant` drop column managedevice;
alter table `cl_tms`.`sys_tenant` drop column interfacetype;
alter table `cl_tms`.`sys_tenant` drop column appversion;
alter table `cl_tms`.`sys_tenant` drop column applink;


/*删除对象属性表多余配置*/
/*网点表配置*/
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'pub_branch' AND fieldcode = 'stowageRights';
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'pub_branch' AND fieldcode = 'isFreightCollect';
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'pub_branch' AND fieldcode = 'isPaymentCollect';
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'pub_branch' AND fieldcode = 'paymentCollectLimit';
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'pub_branch' AND fieldcode = 'dispatchRange';
/*租户表配置*/
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'sys_tenant' AND fieldcode = 'ruleVersion';
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'sys_tenant' AND fieldcode = 'expressTraceUrl';
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'sys_tenant' AND fieldcode = 'manageDevice';
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'sys_tenant' AND fieldcode = 'interfaceType';
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'sys_tenant' AND fieldcode = 'asChildBill';
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'sys_tenant' AND fieldcode = 'appVersion';
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'sys_tenant' AND fieldcode = 'appLink';


/*删除子单起始表及其权限数据*/
DROP TABLE IF EXISTS `pub_childbillstart`;
DELETE FROM `cl_tms`.`bo_bizobjectmeta` WHERE bocode = 'pub_childbillstart';
DELETE FROM `cl_tms`.`bo_bizfieldmeta` WHERE bocode = 'pub_childbillstart';
DELETE FROM `cl_tms`.`ui_menu` WHERE menuname = '子单号起始配置';
DELETE FROM `cl_tms`.`auth_permission` WHERE bocode = 'pub_childbillstart';
DELETE FROM `cl_tms`.`bo_bizaction` WHERE bocode = 'pub_childbillstart';


/*新增租户及网点配置的菜单*/
INSERT INTO `cl_tms`.`ui_menu` (`productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`) VALUES ('TBMS', NULL, '租户参数配置', '12', NULL, '../bizobject/template.html?bocode=pub_tenantsetting', NULL, 'pub_tenantsetting', NULL, '0', '1');
UPDATE `cl_tms`.`ui_menu` SET menucode = menuid WHERE menuname = '租户参数配置';
INSERT INTO `cl_tms`.`ui_menu` (`productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`) VALUES ('TBMS', NULL, '网点参数配置', '14', NULL, '../bizobject/template.html?bocode=pub_branchsetting', NULL, 'pub_branchsetting', NULL, '0', '1');
UPDATE `cl_tms`.`ui_menu` SET menucode = menuid WHERE menuname = '网点参数配置';


/*费用类型默认值*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET defaultvalue = 1 WHERE bocode = 'pub_fee' AND fieldcode = 'isDefault' ;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET defaultvalue = 1 WHERE bocode = 'pub_fee' AND fieldcode = 'isEnabled' ;


/*新增业务对象表配置*/
/*租户参数配置*/
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('0', 'pub_tenantsetting', '租户参数配置', '1', 'tenantId', 'tenantId', 'tenantId', NULL, NULL, 'paas', NULL, 'pub_tenantsetting', NULL, NULL, NULL, NULL, 'tenantid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('2', 'pub_tenantsetting', '租户参数配置', '1', 'tenantId', 'tenantId', 'tenantId', NULL, NULL, 'paas', NULL, 'pub_tenantsetting', NULL, NULL, NULL, NULL, 'tenantid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
/*网点参数配置*/
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('0', 'pub_branchsetting', '网点参数配置', '2', 'tenantId', 'branchCode', 'branchCode', NULL, NULL, 'paas', NULL, 'pub_branchsetting', NULL, NULL, NULL, NULL, 'tenantid,branchcode', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('2', 'pub_branchsetting', '网点参数配置', '2', 'tenantId', 'branchCode', 'branchCode', NULL, NULL, 'paas', NULL, 'pub_branchsetting', NULL, NULL, NULL, NULL, 'tenantid,branchcode', NULL, NULL, NULL, NULL, NULL, NULL, NULL);


/*新增业务对象属性表配置*/
/*网点参数配置、租户ID为0的数据*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '10', '0', '1', '10', NULL, '0', '1', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'branchCode', '网点编号', NULL, '0', 'S', 'branchcode', '30', '0', '2', '10', NULL, '1', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, '{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetBranchFilterField\"}', NULL, NULL, NULL, 'pub_branch', NULL, NULL, NULL, NULL, '^[A-Za-z0-9]+$', '网点编号由英文字母和数字组成！', '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'branchCode');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'dispatchRange', '送货范围', NULL, '0', 'S', 'dispatchrange', '2000', '0', '3', '10', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'dispatchRange');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'isFreightCollect', '是否到付', NULL, '0', 'N', 'isfreightcollect', '3', '0', '4', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsIsFreightCollect', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'isFreightCollect');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'isPaymentCollect', '是否代收', NULL, '0', 'N', 'ispaymentcollect', '3', '0', '5', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsIsPaymentCollect', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'isPaymentCollect');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'paymentCollectLimit', '代收额度', NULL, '0', 'N', 'paymentcollectlimit', '10', '2', '6', '10', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'paymentCollectLimit');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'stowageRights', '配载权限', NULL, '0', 'N', 'stowagerights', '3', '0', '7', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsStowageRights', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'stowageRights');
/*网点参数配置、租户ID为2的数据*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_branchsetting', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '10', '0', '1', '10', NULL, '0', '1', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_branchsetting', 'branchCode', '网点编号', NULL, '0', 'S', 'branchcode', '30', '0', '2', '10', NULL, '1', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, '{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetBranchFilterField\"}', NULL, NULL, NULL, 'pub_branch', NULL, NULL, NULL, NULL, '^[A-Za-z0-9]+$', '网点编号由英文字母和数字组成！', '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'branchCode');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_branchsetting', 'dispatchRange', '送货范围', NULL, '0', 'S', 'dispatchrange', '2000', '0', '3', '10', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'dispatchRange');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_branchsetting', 'isFreightCollect', '是否到付', NULL, '0', 'N', 'isfreightcollect', '3', '0', '4', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsIsFreightCollect', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'isFreightCollect');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_branchsetting', 'isPaymentCollect', '是否代收', NULL, '0', 'N', 'ispaymentcollect', '3', '0', '5', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsIsPaymentCollect', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'isPaymentCollect');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_branchsetting', 'paymentCollectLimit', '代收额度', NULL, '0', 'N', 'paymentcollectlimit', '10', '2', '6', '10', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'paymentCollectLimit');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_branchsetting', 'stowageRights', '配载权限', NULL, '0', 'N', 'stowagerights', '3', '0', '7', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsStowageRights', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'stowageRights');
/*租户参数配置配置、租户ID为0的数据*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '10', '0', '1', '10', NULL, '0', '1', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'scanChildBillType', '子单扫描设置', NULL, '0', 'N', 'scanchildbilltype', '3', '0', '3', '10', '子单扫描设置#可选值：0- 无需扫描子单；1-需扫描子单', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsScanChildBillType', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'asChildBill', '主单作为子单', NULL, '0', 'N', 'aschildbill', '3', '0', '2', '10', 'asChildBill#主单作为子单#可选值：1-是； 0-否。   是表示子单数比件数少1.', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsAsChildBill', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'goodsArrivalType', '先到货确认', NULL, '0', 'N', 'goodsarrivaltype', '3', '0', '4', '10', '先到货确认#可选值： 0- 不需要； 1- 需要# 即是否先到车确认，再到货确认', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsGoodsArrivalType', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'ruleVersion', '运单规则版本号', NULL, '0', 'N', 'ruleversion', '3', '0', '13', '10', '运单规则版本号', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'expressTraceUrl', '快件跟踪地址', NULL, '0', 'S', 'expresstraceurl', '200', '0', '14', '10', '快件跟踪web service地址', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'manageDevice', '设备管理状态', NULL, '0', 'N', 'managedevice', '3', '0', '15', '10', '设备管理状态：1启用 0禁用', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsManageDevice', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'appVersion', 'App版本信息', NULL, '0', 'N', 'appversion', '3', '0', '16', '10', 'App版本信息', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'interfaceType', '接口类型', NULL, '0', 'S', 'interfacetype', '3', '0', '17', '10', '接口类型', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'appLink', 'App升级地址', NULL, '0', 'S', 'applink', '200', '0', '18', '10', 'App升级版本地址', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
/*租户参数配置配置、租户ID为2的数据*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_tenantsetting', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '10', '0', '1', '10', NULL, '0', '1', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_tenantsetting', 'scanChildBillType', '子单扫描设置', NULL, '0', 'N', 'scanchildbilltype', '3', '0', '3', '10', '子单扫描设置#可选值：0- 无需扫描子单；1-需扫描子单', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsScanChildBillType', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_tenantsetting', 'asChildBill', '主单作为子单', NULL, '0', 'N', 'aschildbill', '3', '0', '2', '10', 'asChildBill#主单作为子单#可选值：1-是； 0-否。   是表示子单数比件数少1.', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsAsChildBill', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_tenantsetting', 'goodsArrivalType', '先到货确认', NULL, '0', 'N', 'goodsarrivaltype', '3', '0', '4', '10', '先到货确认#可选值： 0- 不需要； 1- 需要# 即是否先到车确认，再到货确认', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsGoodsArrivalType', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_tenantsetting', 'ruleVersion', '运单规则版本号', NULL, '0', 'N', 'ruleversion', '3', '0', '13', '10', '运单规则版本号', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_tenantsetting', 'expressTraceUrl', '快件跟踪地址', NULL, '0', 'S', 'expresstraceurl', '200', '0', '14', '10', '快件跟踪web service地址', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_tenantsetting', 'manageDevice', '设备管理状态', NULL, '0', 'N', 'managedevice', '3', '0', '15', '10', '设备管理状态：1启用 0禁用', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsManageDevice', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_tenantsetting', 'appVersion', 'App版本信息', NULL, '0', 'N', 'appversion', '3', '0', '16', '10', 'App版本信息', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_tenantsetting', 'interfaceType', '接口类型', NULL, '0', 'S', 'interfacetype', '3', '0', '17', '10', '接口类型', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('2', 'pub_tenantsetting', 'appLink', 'App升级地址', NULL, '0', 'S', 'applink', '200', '0', '18', '10', 'App升级版本地址', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);


/*网点参数配置表动作数据*/
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pub_branchsetting','edit','网点参数配置修改','网点参数配置管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pub_branchsetting','query','网点参数配置查询','网点参数配置管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pub_branchsetting','edit','网点参数配置修改','网点参数配置管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pub_branchsetting','query','网点参数配置查询','网点参数配置管理');


/*租户参数配置表动作数据*/
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pub_tenantsetting','edit','租户参数配置修改','租户参数配置管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pub_tenantsetting','query','租户参数配置查询','租户参数配置管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pub_tenantsetting','edit','租户参数配置修改','租户参数配置管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pub_tenantsetting','query','租户参数配置查询','租户参数配置管理');


/*网点参数配置表及租户参数配置表权限数据*/
/*租户ID为0的数据*/
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pub_branchsetting','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pub_branchsetting','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pub_tenantsetting','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pub_tenantsetting','query',1);
/*租户ID为2的数据*/
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pub_branchsetting','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pub_branchsetting','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pub_tenantsetting','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pub_tenantsetting','query',1);


/*将网点业务配置表及租户业务配置表加入客户端缓存中*/
INSERT INTO `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) VALUES ('0', 'pub_branchsetting', 'B', NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) VALUES ('0', 'pub_tenantsetting', 'B', NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) VALUES ('2', 'pub_branchsetting', 'B', NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) VALUES ('2', 'pub_tenantsetting', 'B', NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) VALUES ('0', 'pub_branchsetting', '1');
INSERT INTO `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) VALUES ('0', 'pub_tenantsetting', '1');
INSERT INTO `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) VALUES ('2', 'pub_branchsetting', '1');
INSERT INTO `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) VALUES ('2', 'pub_tenantsetting', '1');
-- ----------------SQL END----------------------



/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author:Summer.Wu
 * Date: 2015/07/17
 * Change Description:
 * 1,修改调用运单明细页面的路径;
 * 2,修改问题件上传代码;
 * SQL： --------summerSql---start ------------ 
*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displaywidth`, `remark`) VALUES (0, 'st_signfor', 'tenantId', '租户ID', 'N', 'tenantid', 11, 10, 'tenantid');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displaywidth`, `remark`) VALUES (0, 'st_signfor', 'wayBillNo', '运单编号', 'S', 'waybillno', 30, 10, 'waybillno');

INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displaywidth`, `remark`) VALUES (2, 'st_signfor', 'tenantId', '租户ID', 'N', 'tenantid', 11, 10, 'tenantid');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displaywidth`, `remark`) VALUES (2, 'st_signfor', 'wayBillNo', '运单编号', 'S', 'waybillno', 30, 10, 'waybillno');
-- --------------summerSql -----end-------------------------



/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author:Terry.Zhong
 * Date: 2015/07/17
 * Change Description:
 * 1,用户定义新增重置密码的功能
 * SQL： --------Sql---start ------------ 
*/
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pub_user','resetpwd','用户密码重置','用户定义（网点）');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pub_user','resetpwd','用户密码重置','用户定义（网点）');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pub_user_customer','resetpwd','用户密码重置','外部用户定义（网点）');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pub_user_customer','resetpwd','用户密码重置','外部用户定义（网点）');
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pub_user','resetpwd',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pub_user_customer','resetpwd',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pub_user','resetpwd',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pub_user_customer','resetpwd',1);
-- --------------Sql -----end-------------------------



/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author:Terry.Zhong
 * Date: 2015/07/17
 * Change Description:
 * 1,租户设置及单据设置权限初始化脚本
 * SQL： --------Sql---start ------------ 
*/
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,0,'billsset_menu','billsset_edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,0,'billsset_menu','billsset_query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,0,'tenantset_menu','tenantset_edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,13,'billsset_menu','billsset_edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,13,'billsset_menu','billsset_query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,13,'tenantset_menu','tenantset_edit',1);
-- --------------Sql -----end-------------------------



/* 
 * Feature ID: 581
 * Bugzilla ID: N/A
 * Author: Lmiky Lin
 * Date: 2015/07/20
 * Description: TMS系统新开通租户的基础资料初始化 
*/
-- ----------------lmiky SQL begin-------------------------------

-- 车辆供应商
INSERT INTO cl_tms.pub_vehiclesupplier (tenantid, branchcode, suppliercode, suppliername) 
SELECT tenantid, branchcode, '001', '自有' 
FROM cl_tms.pub_branch b 
WHERE (parentbranch IS NULL OR length(parentbranch) = 0) AND NOT EXISTS 
 (
  SELECT * FROM cl_tms.pub_vehiclesupplier p 
  WHERE p.tenantid = b.tenantid 
    AND p.branchcode = b.branchcode 
    AND p.suppliercode = '001'
 ) ;
 
-- 币种
INSERT INTO cl_tms.pub_currency ( tenantid, currencycode, currencyname, rate) 
SELECT tenantid, '001', '人民币', 1 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_currency p WHERE p.tenantid = s.tenantid AND p.currencycode = '001')
UNION ALL
SELECT tenantid, '002', '港币', 0.8 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_currency p WHERE p.tenantid = s.tenantid AND p.currencycode = '002')
UNION ALL
SELECT tenantid, '003', '美元', 6.2 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_currency p WHERE p.tenantid = s.tenantid AND p.currencycode = '003');


-- 费用类型
INSERT INTO cl_tms.pub_fee (tenantid, feecode, feename, feetype, stage, counttype, isdefault, isenabled) 
SELECT tenantid, '001','运费',1, 3, '运费', 1, 1 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_fee p WHERE p.tenantid = s.tenantid AND p.feecode = '001')
UNION ALL
SELECT tenantid, '002','送货费',1, 3, '运费', 1, 1 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_fee p WHERE p.tenantid = s.tenantid AND p.feecode = '002')
UNION ALL
SELECT tenantid, '003','干线费',1, 5, '干线费', 1, 1 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_fee p WHERE p.tenantid = s.tenantid AND p.feecode = '003')
UNION ALL
SELECT tenantid, '004','路桥费',1, 5, '干线费', 1, 1 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_fee p WHERE p.tenantid = s.tenantid AND p.feecode = '004')
UNION ALL
SELECT tenantid, '005','派送费',1, 7, '派送费', 1, 1 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_fee p WHERE p.tenantid = s.tenantid AND p.feecode = '005');

-- 部门
INSERT INTO cl_tms.pub_department (tenantid, deptcode, deptname, branchcode) 
SELECT tenantid, '001', '信息部', branchcode 
FROM cl_tms.pub_branch b 
WHERE (parentbranch IS NULL OR length(parentbranch) = 0) AND NOT EXISTS 
 (
  SELECT * FROM
    cl_tms.pub_department p 
  WHERE p.tenantid = b.tenantid 
    AND p.branchcode = b.branchcode 
    AND p.deptcode = '001'
 ) ;


-- 职位：所属部门值为编号“001”的部门
INSERT INTO cl_tms.pub_position (tenantid, branchcode, positioncode, positionname, positionlevel, deptid, state) 
SELECT b.tenantid, b.branchcode, '001', '管理员', 0, d.deptid, 1
FROM cl_tms.pub_branch b, cl_tms.pub_department d
WHERE b.tenantid = d.tenantid AND (parentbranch IS NULL OR length(parentbranch) = 0) AND d.deptcode = '001' 
AND NOT EXISTS 
 (
  SELECT * FROM cl_tms.pub_position p 
  WHERE p.tenantid = b.tenantid 
    AND p.branchcode = b.branchcode 
    AND p.positioncode = '001'
 ) ;
 
 
-- 员工类型 
INSERT INTO cl_tms.pub_stafftype (tenantid, stafftypecode, stafftypename, branchcode) 
SELECT tenantid, '001', '管理员', branchcode
FROM cl_tms.pub_branch b 
WHERE (parentbranch IS NULL OR length(parentbranch) = 0) AND NOT EXISTS 
 (
  SELECT * FROM cl_tms.pub_stafftype p 
  WHERE p.tenantid = b.tenantid 
    AND p.branchcode = b.branchcode 
    AND p.stafftypecode = '001'
 ) ;
 
 
-- 客户类型
INSERT INTO cl_tms.pub_customertype (tenantid, branchcode, customertypecode, customertypename) 
SELECT tenantid, branchcode, '001', '普通用户' 
FROM cl_tms.pub_branch b 
WHERE (parentbranch IS NULL OR length(parentbranch) = 0) AND NOT EXISTS 
 (
  SELECT * FROM cl_tms.pub_customertype p 
  WHERE p.tenantid = b.tenantid 
    AND p.branchcode = b.branchcode 
    AND p.customertypecode = '001'
 ) 
UNION ALL
SELECT tenantid, branchcode, '002', '月结用户' 
FROM cl_tms.pub_branch b 
WHERE (parentbranch IS NULL OR length(parentbranch) = 0) AND NOT EXISTS 
 (
  SELECT * FROM cl_tms.pub_customertype p 
  WHERE p.tenantid = b.tenantid 
    AND p.branchcode = b.branchcode 
    AND p.customertypecode = '002'
 ) ; 
 
-- 货物类型
INSERT INTO cl_tms.pub_goodstype (tenantid, goodstypecode, goodstypename) 
SELECT tenantid, '001', '普货' FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_goodstype p WHERE p.tenantid = s.tenantid AND p.goodstypecode = '001')
UNION ALL
SELECT tenantid, '002', '文件' FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_goodstype p WHERE p.tenantid = s.tenantid AND p.goodstypecode = '002')
UNION ALL
SELECT tenantid, '003', '贵重物品' FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_goodstype p WHERE p.tenantid = s.tenantid AND p.goodstypecode = '003');


-- 车辆类型
INSERT INTO cl_tms.pub_vehicletype (tenantid, branchcode, vehicletypecode, vehicletypename, weightcapacity, volumecapacity, length) 
SELECT tenantid, branchcode, '001', '7.2米箱式', 10, 38, 7.2
FROM cl_tms.pub_branch b 
WHERE (parentbranch IS NULL OR length(parentbranch) = 0) AND NOT EXISTS 
 (
  SELECT * FROM cl_tms.pub_vehicletype p 
  WHERE p.tenantid = b.tenantid 
    AND p.branchcode = b.branchcode 
    AND p.vehicletypecode = '001'
 ) ;
 
 
-- 包装类型
INSERT INTO cl_tms.pub_packagetype (tenantid, packagetypecode, packagetypename) 
SELECT tenantid, '001', '纸箱' FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_packagetype p WHERE p.tenantid = s.tenantid AND p.packagetypecode = '001')
UNION ALL
SELECT tenantid, '002', '木箱' FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_packagetype p WHERE p.tenantid = s.tenantid AND p.packagetypecode = '002')
UNION ALL
SELECT tenantid, '003', '铁箱' FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_packagetype p WHERE p.tenantid = s.tenantid AND p.packagetypecode = '003')
UNION ALL
SELECT tenantid, '004', '木架' FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_packagetype p WHERE p.tenantid = s.tenantid AND p.packagetypecode = '004')
UNION ALL
SELECT tenantid, '005', '其他' FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_packagetype p WHERE p.tenantid = s.tenantid AND p.packagetypecode = '005'); 
 
-- 收货方式
INSERT INTO cl_tms.pub_pickupmethod (tenantid, pickupmethodcode, pickupmethodname, needpickup) 
SELECT tenantid, '001', '自提', 0 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_pickupmethod p WHERE p.tenantid = s.tenantid AND p.pickupmethodcode = '001')
UNION ALL
SELECT tenantid, '002', '接货', 1 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_pickupmethod p WHERE p.tenantid = s.tenantid AND p.pickupmethodcode = '002');
 
 
-- 送货方式
INSERT INTO cl_tms.pub_shippingmethod (tenantid, shippingmethodcode, shippingmethodname, shippingtype)
SELECT tenantid, '001', '自提', 1 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_shippingmethod p WHERE p.tenantid = s.tenantid AND p.shippingmethodcode = '001')
UNION ALL
SELECT tenantid, '002', '送货不上楼', 2 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_shippingmethod p WHERE p.tenantid = s.tenantid AND p.shippingmethodcode = '002')
UNION ALL
SELECT tenantid, '003', '送货上门', 2 FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_shippingmethod p WHERE p.tenantid = s.tenantid AND p.shippingmethodcode = '003'); 

-- 运输类型
INSERT INTO cl_tms.pub_transporttype (tenantid, transporttypecode, transporttypename) 
SELECT tenantid, '001', '汽运' FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_transporttype p WHERE p.tenantid = s.tenantid AND p.transporttypecode = '001')
UNION ALL
SELECT tenantid, '002', '铁路' FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_transporttype p WHERE p.tenantid = s.tenantid AND p.transporttypecode = '002')
UNION ALL
SELECT tenantid, '003', '空运' FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_transporttype p WHERE p.tenantid = s.tenantid AND p.transporttypecode = '003')
UNION ALL
SELECT tenantid, '004', '高铁' FROM cl_tms.sys_tenant s WHERE NOT EXISTS (SELECT * FROM cl_tms.pub_transporttype p WHERE p.tenantid = s.tenantid AND p.transporttypecode = '004');

-- ----------------lmiky SQL end-------------------------------



/*创建登录日志表*/
create table cl_tms.log_loginlog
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

alter table cl_tms.log_loginlog comment '用户登录日志';

/*菜单*/
insert into cl_tms.`ui_menu` (`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`) values('PAAS','登录日志','13',NULL,'../log/loginlog.html',NULL,'log_loginlog','query','6','1');
update cl_tms.ui_menu set menucode = menuid where menuname = '登录日志';

/*插入数据到业务对象表*/
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('0','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('2','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('27','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('28','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('40','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('42','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('44','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('45','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('46','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('50','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('51','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('52','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);
insert into cl_tms.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) 
values
('53','log_loginlog','登录日志','1','logId',NULL,NULL,NULL,NULL,NULL,NULL,'log_loginlog',NULL,NULL,NULL,'logid','logid',NULL,NULL,'logintime desc',NULL,'1',NULL,NULL);


/*插入数据到业务字段*/
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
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
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('2','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('2','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('2','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('2','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('2','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('2','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('2','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('2','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('2','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('2','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('27','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('27','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('27','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('27','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('27','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('27','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('27','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('27','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('27','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('27','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('28','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('28','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('28','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('28','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('28','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('28','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('28','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('28','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('28','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('28','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('40','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('40','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('40','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('40','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('40','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('40','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('40','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('40','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('40','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('40','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('42','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('42','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('42','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('42','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('42','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('42','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('42','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('42','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('42','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('42','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('44','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('44','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('44','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('44','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('44','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('44','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('44','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('44','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('44','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('44','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('45','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('45','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('45','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('45','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('45','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('45','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('45','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('45','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('45','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('45','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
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
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('50','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('50','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('50','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('50','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('50','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('50','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('50','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('50','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('50','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('50','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('51','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('51','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('51','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('51','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('51','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('51','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('51','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('51','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('51','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('51','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('52','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('52','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('52','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('52','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('52','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('52','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('52','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('52','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('52','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('52','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');
insert into cl_tms.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`)
 values
('53','log_loginlog','clientIp','客户端IP',NULL,'0','S','clientip','30','0','5','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'clientIp'),
('53','log_loginlog','logId','日志ID',NULL,'0','N','logid','11','0','0','10',NULL,'1','1','1',NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'logId'),
('53','log_loginlog','loginTime','登录时间',NULL,'0','D','logintime','20','0','3','10',NULL,NULL,'1','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'loginTime'),
('53','log_loginlog','logoutTime','退出时间',NULL,'0','D','logouttime','20','0','4','10',NULL,NULL,'0','1',NULL,'1',NULL,NULL,NULL,NULL,'0','0',NULL,NULL,'DBDatePicker',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,'0',NULL,NULL,NULL,'logoutTime'),
('53','log_loginlog','productCode','产品编码',NULL,'0','S','productcode','30','0','2','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'productCode'),
('53','log_loginlog','tenantId','租户ID ',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId'),
('53','log_loginlog','token','会话令牌',NULL,'0','S','token','64','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'token'),
('53','log_loginlog','userCode','用户编码',NULL,'0','S','usercode','30','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userCode'),
('53','log_loginlog','userId','用户ID',NULL,'0','N','userid','10','0','0','10',NULL,'0','1','1','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'userId'),
('53','log_loginlog','userName','用户名',NULL,'0','S','username','30','0','1','10',NULL,'0','1','1','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,'like','userName');


/*权限*/
insert into cl_tms.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) values('0','log_loginlog','query','登录日志','登录日志');

/* ----------lmiky-SQL-end----------*/



/*
Feature ID:574
Author:Summer.Wu
Description: 1,卸车扫描基本完成；2，接货扫描基本完成；
SQL: -----------------------SummerSqlStart---------------------
*/
ALTER TABLE cl_tms.st_delivery ADD COLUMN `truckno` VARCHAR(60) NULL COMMENT 'truckNo#车辆编号';
ALTER TABLE cl_tms.sw_stowage ADD COLUMN `truckno` VARCHAR(60) NULL COMMENT 'truckNo#车辆编号';
ALTER TABLE cl_tms.wb_pickupdispatch ADD COLUMN `truckno` VARCHAR(60) NULL COMMENT 'truckNo#车辆编号';
-- ---------------------SummerSqlEnd---------------------



/* 
 * Feature ID: ：560
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/14
 * Change Description: 到货是否必须做车辆到达确认的节点控制配置
*/
ALTER TABLE `st_vehiclearrival` ADD COLUMN `ignorearrivalstate` TINYINT(4) NULL DEFAULT '0' COMMENT 'ignoreArrivalState#忽略车辆到达状态#可选值：0- 不忽略；1-忽略' AFTER `createtime`;

UPDATE st_vehiclearrival SET ignorearrivalstate = 0;

INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `remark`) VALUES (0, 'st_vehiclearrival', 'ignoreArrivalState', '忽略到达状态', 'N', 'ignorearrivalstate', 4, 'ignoreArrivalState');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `remark`) VALUES (2, 'st_vehiclearrival', 'ignoreArrivalState', '忽略到达状态', 'N', 'ignorearrivalstate', 4, 'ignoreArrivalState');
--  --------------------------------------------------------------------------------------------------------------------


/*
添加 租户设置对象
*/
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `dbpk`) VALUES 
(0, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(2, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(27, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(28, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(40, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(42, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(44, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(45, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(46, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(50, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(51, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(52, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(53, 'tenantset_menu', '租户设置', 4, 'stowageNo', 'sw_stowage', 'tenantid,stowageno');

/*
添加 租户设置编辑权限
*/
INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES 
(0, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(2, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(27, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(28, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(40, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(42, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(44, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(45, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(46, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(50, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(51, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(52, 'tenantset_menu', 'tenantset_edit', '租户设置编辑'),
(53, 'tenantset_menu', 'tenantset_edit', '租户设置编辑');

/*
添加 单据设置业务对象
*/
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `dbtable`, `dbpk`) VALUES 
(0, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(2, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(27, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(28, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(40, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(42, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(44, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(45, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(46, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(50, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(51, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(52, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno'),
(53, 'billsset_menu', '单据设置', 2, 'stowageNo', 'sw_stowage', 'tenantid,stowageno');

/*
添加 单号设置编辑权限
*/
INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES 
(0, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(2, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(27, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(28, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(40, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(42, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(44, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(45, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(46, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(50, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(51, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(52, 'billsset_menu', 'billsset_edit', '单号设置编辑'),
(53, 'billsset_menu', 'billsset_edit', '单号设置编辑');

/*
添加 单号设置查询权限
*/
INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`) VALUES 
(0, 'billsset_menu', 'billsset_query', '单号设置查询'),
(2, 'billsset_menu', 'billsset_query', '单号设置查询'),
(27, 'billsset_menu', 'billsset_query', '单号设置查询'),
(28, 'billsset_menu', 'billsset_query', '单号设置查询'),
(40, 'billsset_menu', 'billsset_query', '单号设置查询'),
(42, 'billsset_menu', 'billsset_query', '单号设置查询'),
(44, 'billsset_menu', 'billsset_query', '单号设置查询'),
(45, 'billsset_menu', 'billsset_query', '单号设置查询'),
(46, 'billsset_menu', 'billsset_query', '单号设置查询'),
(50, 'billsset_menu', 'billsset_query', '单号设置查询'),
(51, 'billsset_menu', 'billsset_query', '单号设置查询'),
(52, 'billsset_menu', 'billsset_query', '单号设置查询'),
(53, 'billsset_menu', 'billsset_query', '单号设置查询');

/*
添加 租户设置 菜单
*/
insert into `ui_menu` (`productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`) values('TBMS','171','租户设置','15',NULL,'../bizobject/tenantset.html',NULL,'tenantset_menu',NULL,'0','1');

/*
添加 单据设置 菜单
*/
insert into `ui_menu` (`productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`) values('TBMS','173','单据设置','15',NULL,'/tbms/view/billsset/billsset.html',NULL,'billsset_menu',NULL,'0','1');



/* 
 * Feature ID: 586
 * Bugzilla ID: N/A
 * Author: Elvis.cai
 * Date: 2015/07/16
 * Change Description: 所属供应商取消必填，联系人、联系电话 改为必填；
*/
UPDATE cl_tms.bo_bizfieldmeta SET required = 0 WHERE tenantid = 2 AND bocode ='pub_vehicle' AND fieldtype=0 AND fieldcode ='supplierId';
UPDATE cl_tms.bo_bizfieldmeta SET required = 1 WHERE tenantid = 2 AND bocode ='pub_vehicle' AND fieldtype = 0 AND fieldcode = 'tel';
UPDATE cl_tms.bo_bizfieldmeta SET required = 1 WHERE tenantid = 2 AND bocode = 'pub_vehicle' AND fieldtype = 0 AND fieldcode = 'contactor';
UPDATE cl_tms.bo_bizfieldmeta SET required = 0 WHERE tenantid = 0 AND bocode ='pub_vehicle' AND fieldtype=0 AND fieldcode ='supplierId';
UPDATE cl_tms.bo_bizfieldmeta SET required = 1 WHERE tenantid = 0 AND bocode ='pub_vehicle' AND fieldtype = 0 AND fieldcode = 'tel';
UPDATE cl_tms.bo_bizfieldmeta SET required = 1 WHERE tenantid = 0 AND bocode = 'pub_vehicle' AND fieldtype = 0 AND fieldcode = 'contactor';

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
  UPDATE cl_tms.bo_bizfieldmeta SET required = 0,disabled = 1,visible = 1,editcontrol = 'DBText' WHERE  bocode = 'pub_user' AND fieldcode = 'password' AND tenantid = 0;
  UPDATE cl_tms.bo_bizfieldmeta SET required = 0,disabled = 1,visible = 1,editcontrol = 'DBText' WHERE  bocode = 'pub_user' AND fieldcode = 'password' AND tenantid = 2;

  UPDATE cl_tms.bo_bizfieldmeta SET required = 0,disabled = 1,visible = 1,editcontrol = 'DBText' WHERE  bocode = 'pub_user_customer' AND fieldcode = 'password' AND tenantid = 0;
  UPDATE cl_tms.bo_bizfieldmeta SET required = 0,disabled = 1,visible = 1,editcontrol = 'DBText' WHERE  bocode = 'pub_user_customer' AND fieldcode = 'password' AND tenantid = 2;
  
  UPDATE cl_tms.bo_bizfieldmeta SET required = 0  WHERE bocode = 'pub_user' AND fieldcode = 'tel' AND tenantid = 2;
  UPDATE cl_tms.bo_bizfieldmeta SET required = 0  WHERE bocode = 'pub_user' AND fieldcode = 'tel' AND tenantid = 0;
  
  UPDATE cl_tms.bo_bizfieldmeta SET required = 0  WHERE bocode = 'pub_user_customer' AND fieldcode = 'tel' AND tenantid = 2;
  UPDATE cl_tms.bo_bizfieldmeta SET required = 0  WHERE bocode = 'pub_user_customer' AND fieldcode = 'tel' AND tenantid = 0;
  
  
 
  /* 
 * Feature ID: 567
 * Bugzilla ID: N/A
 * Author: Elvis.cai
 * Date: 2015/07/20
 * Change Description: 打印：月结清单、回付清单打印模板的设置
*/
CREATE VIEW view_monthlybill AS 
SELECT monthbill.tenantid,monthbill.customername,monthbill.monthlybillno,monthbill.monthlyamount,monthbill.createtime, 
detail.waybillno,waybill.createtime AS createtimedetail,waybill.prepaidamount,waybill.receivercustomer,waybill.receiverdestination,waybill.receiverbranch,waybill.remark, 
pb.branchname AS receiverbranchname,pd.destinationname AS receiverdestinationname 
FROM cl_tms.fin_monthlybill monthbill 
INNER JOIN cl_tms.fin_monthlybilldetail detail ON monthbill.monthlybillno = detail.monthlybillno AND monthbill.tenantid = detail.tenantid 
INNER JOIN cl_tms.wb_waybill waybill ON detail.waybillno=waybill.waybillno AND detail.tenantid=waybill.tenantid 
INNER JOIN cl_tms.pub_branch pb ON waybill.senderbranch = pb.branchcode AND waybill.tenantid= pb.tenantid 
INNER JOIN cl_tms.pub_destination pd ON waybill.receiverdestination = pd.destinationcode AND waybill.tenantid= pd.tenantid;

CREATE VIEW view_backpaid AS 
SELECT paid.tenantid,paid.backpaidlistno,paid.backpaidamount backpaidamount,paid.customername,paid.createtime AS createtime, 
detail.waybillno,waybill.createtime AS createtimedetail,waybill.backpaidamount AS backpaidamountdetail,waybill.receivercustomer,waybill.receiverdestination,waybill.receiverbranch,waybill.remark, 
pb.branchname AS receiverbranchname,pd.destinationname AS receiverdestinationname
FROM cl_tms.fin_backpaidlist paid 
INNER JOIN cl_tms.fin_backpaiddetail detail ON paid.backpaidlistno=detail.backpaidlistno AND paid.tenantid=detail.tenantid 
INNER JOIN cl_tms.wb_waybill waybill ON detail.waybillno=waybill.waybillno AND detail.tenantid=waybill.tenantid 
INNER JOIN pub_branch pb ON waybill.senderbranch = pb.branchcode AND waybill.tenantid= pb.tenantid 
INNER JOIN pub_destination pd ON waybill.receiverdestination = pd.destinationcode AND waybill.tenantid= pd.tenantid; 


INSERT INTO `pub_reporttemplate` （`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) 
VALUES('0','回付清单',NULL,NULL,'2015-07-01 16:14:54','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n\r<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42191.4477770023\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\n\r  <Datasets>\n\r    <item DataSetName=\"view_backpaid\"/>\n\r  </Datasets>\n\r  <Variables>\n\r    <item Name=\" 自定义变量\"/>\n\r  </Variables>\n\r  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\n\r  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\n\r    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo1\" Left=\"257.00804\" Top=\"15.11812\" Width=\"230.55133\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"优派信息公司\"/>\n\r      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"75.5906\" Width=\"124.72449\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"回付清单\"/>\n\r      <TfrxMemoView Name=\"Memo3\" Left=\"34.01577\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"客户名称：\"/>\n\r      <TfrxMemoView Name=\"Memo4\" Left=\"408.18924\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付日期：\"/>\n\r      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付清单号：\"/>\n\r      <TfrxMemoView Name=\"Memo6\" Left=\"408.18924\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付金额：\"/>\n\r      <TfrxMemoView Name=\"Memo7\" Left=\"3.77953\" Top=\"230.55133\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\n\r      <TfrxMemoView Name=\"Memo8\" Left=\"60.47248\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\n\r      <TfrxMemoView Name=\"Memo9\" Left=\"154.96073\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\n\r      <TfrxMemoView Name=\"Memo10\" Left=\"249.44898\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\n\r      <TfrxMemoView Name=\"Memo11\" Left=\"343.93723\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\n\r      <TfrxMemoView Name=\"Memo12\" Left=\"438.42548\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\n\r      <TfrxMemoView Name=\"Memo13\" Left=\"532.91373\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\n\r      <TfrxMemoView Name=\"Memo14\" Left=\"627.40198\" Top=\"230.55133\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\n\r      <TfrxMemoView Name=\"Memo25\" Left=\"483.77984\" Top=\"185.19697\" Width=\"200.31509\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo26\" Left=\"483.77984\" Top=\"143.62214\" Width=\"196.53556\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;createtime&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo27\" Left=\"117.16543\" Top=\"139.84261\" Width=\"245.66945\" Height=\"41.57483\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;customername&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo28\" Left=\"124.72449\" Top=\"188.9765\" Width=\"238.11039\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;backpaidlistno&#34;]\"/>\n\r    </TfrxPageHeader>\n\r    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_backpaid\" RowCount=\"20\" Stretched=\"True\">\n\r      <TfrxMemoView Name=\"Memo16\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"createtimedetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;createtimedetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo17\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"waybillno\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;waybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo18\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"backpaidamountdetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamountdetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo19\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receivercustomer\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receivercustomer&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo20\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverdestinationname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverdestinationname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo21\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverbranchname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverbranchname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo29\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;remark&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo15\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line#]\"/>\n\r    </TfrxMasterData>\n\r    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"22.67718\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo22\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"合计\"/>\n\r      <TfrxMemoView Name=\"Memo23\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"[COUNT(MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo24\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_backpaid.&#34;backpaidamountdetail&#34;&#62;,MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo30\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo31\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo32\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo33\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo34\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r    </TfrxReportSummary>\n\r    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"52.91342\" Left=\"0\" Top=\"453.5436\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo35\" Left=\"317.48052\" Top=\"18.89765\" Width=\"207.87415\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页\"/>\n\r    </TfrxPageFooter>\n\r  </TfrxReportPage>\n\r</TfrxReport>\n\r');
INSERT INTO `pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) 
VALUES('0','月结清单',NULL,NULL,'2015-07-03 10:25:34','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n\r<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42191.4507726157\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\n\r  <Datasets>\n\r    <item DataSetName=\"view_monthlybill\"/>\n\r  </Datasets>\n\r  <Variables>\n\r    <item Name=\" 自定义变量\"/>\n\r  </Variables>\n\r  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\n\r  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\n\r    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo1\" Left=\"158.74026\" Top=\"18.89765\" Width=\"411.96877\" Height=\"30.23624\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"辰来信息科技有限公司\"/>\n\r      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"83.14966\" Width=\"94.48825\" Height=\"30.23624\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结清单\"/>\n\r      <TfrxMemoView Name=\"Memo3\" Left=\"37.7953\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"客户名称：\"/>\n\r      <TfrxMemoView Name=\"Memo4\" Left=\"411.96877\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结日期：\"/>\n\r      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结单号：\"/>\n\r      <TfrxMemoView Name=\"Memo6\" Left=\"411.96877\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结金额：\"/>\n\r      <TfrxMemoView Name=\"Memo7\" Left=\"117.16543\" Top=\"143.62214\" Width=\"207.87415\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;customername&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo8\" Left=\"506.45702\" Top=\"143.62214\" Width=\"188.9765\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;createtime&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo9\" Left=\"117.16543\" Top=\"188.9765\" Width=\"207.87415\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;monthlybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo10\" Left=\"506.45702\" Top=\"188.9765\" Width=\"188.9765\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;monthlyamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo11\" Left=\"7.55906\" Top=\"230.55133\" Width=\"41.57483\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\n\r      <TfrxMemoView Name=\"Memo12\" Left=\"49.13389\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\n\r      <TfrxMemoView Name=\"Memo13\" Left=\"143.62214\" Top=\"230.55133\" Width=\"124.72449\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\n\r      <TfrxMemoView Name=\"Memo14\" Left=\"268.34663\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\n\r      <TfrxMemoView Name=\"Memo15\" Left=\"362.83488\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\n\r      <TfrxMemoView Name=\"Memo16\" Left=\"457.32313\" Top=\"230.55133\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\n\r      <TfrxMemoView Name=\"Memo17\" Left=\"544.25232\" Top=\"230.55133\" Width=\"79.37013\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\n\r      <TfrxMemoView Name=\"Memo18\" Left=\"623.62245\" Top=\"230.55133\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\n\r    </TfrxPageHeader>\n\r    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_monthlybill\" RowCount=\"20\" Stretched=\"True\">\n\r      <TfrxMemoView Name=\"Memo19\" Left=\"7.55906\" Top=\"0\" Width=\"41.57483\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line]\"/>\n\r      <TfrxMemoView Name=\"Memo20\" Left=\"49.13389\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;createtimedetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo21\" Left=\"143.62214\" Top=\"0\" Width=\"124.72449\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;waybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo22\" Left=\"268.34663\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;prepaidamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo23\" Left=\"362.83488\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receivercustomer&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo24\" Left=\"457.32313\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receiverdestinationname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo25\" Left=\"544.25232\" Top=\"0\" Width=\"79.37013\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receiverbranchname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo26\" Left=\"623.62245\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;remark&#34;]\"/>\n\r    </TfrxMasterData>\n\r    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo27\" Left=\"7.55906\" Top=\"0\" Width=\"41.57483\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"合计\"/>\n\r      <TfrxMemoView Name=\"Memo28\" Left=\"49.13389\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[COUNT(MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo29\" Left=\"143.62214\" Top=\"0\" Width=\"124.72449\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo30\" Left=\"268.34663\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_monthlybill.&#34;prepaidamount&#34;&#62;,MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo31\" Left=\"362.83488\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo32\" Left=\"457.32313\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo33\" Left=\"544.25232\" Top=\"0\" Width=\"79.37013\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo34\" Left=\"623.62245\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r    </TfrxReportSummary>\n\r    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"45.35436\" Left=\"0\" Top=\"449.76407\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo35\" Left=\"302.3624\" Top=\"18.89765\" Width=\"211.65368\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页 \">\n\r        <Formats>\n\r          <item/>\n\r          <item/>\n\r        </Formats>\n\r      </TfrxMemoView>\n\r    </TfrxPageFooter>\n\r  </TfrxReportPage>\n\r</TfrxReport>\n\r');
INSERT INTO `pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) 
VALUES('2','回付清单',NULL,NULL,'2015-07-01 16:14:54','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n\r<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42191.4477770023\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\n\r  <Datasets>\n\r    <item DataSetName=\"view_backpaid\"/>\n\r  </Datasets>\n\r  <Variables>\n\r    <item Name=\" 自定义变量\"/>\n\r  </Variables>\n\r  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\n\r  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\n\r    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo1\" Left=\"257.00804\" Top=\"15.11812\" Width=\"230.55133\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"优派信息公司\"/>\n\r      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"75.5906\" Width=\"124.72449\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"回付清单\"/>\n\r      <TfrxMemoView Name=\"Memo3\" Left=\"34.01577\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"客户名称：\"/>\n\r      <TfrxMemoView Name=\"Memo4\" Left=\"408.18924\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付日期：\"/>\n\r      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付清单号：\"/>\n\r      <TfrxMemoView Name=\"Memo6\" Left=\"408.18924\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付金额：\"/>\n\r      <TfrxMemoView Name=\"Memo7\" Left=\"3.77953\" Top=\"230.55133\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\n\r      <TfrxMemoView Name=\"Memo8\" Left=\"60.47248\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\n\r      <TfrxMemoView Name=\"Memo9\" Left=\"154.96073\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\n\r      <TfrxMemoView Name=\"Memo10\" Left=\"249.44898\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\n\r      <TfrxMemoView Name=\"Memo11\" Left=\"343.93723\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\n\r      <TfrxMemoView Name=\"Memo12\" Left=\"438.42548\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\n\r      <TfrxMemoView Name=\"Memo13\" Left=\"532.91373\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\n\r      <TfrxMemoView Name=\"Memo14\" Left=\"627.40198\" Top=\"230.55133\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\n\r      <TfrxMemoView Name=\"Memo25\" Left=\"483.77984\" Top=\"185.19697\" Width=\"200.31509\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo26\" Left=\"483.77984\" Top=\"143.62214\" Width=\"196.53556\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;createtime&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo27\" Left=\"117.16543\" Top=\"139.84261\" Width=\"245.66945\" Height=\"41.57483\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;customername&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo28\" Left=\"124.72449\" Top=\"188.9765\" Width=\"238.11039\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;backpaidlistno&#34;]\"/>\n\r    </TfrxPageHeader>\n\r    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_backpaid\" RowCount=\"20\" Stretched=\"True\">\n\r      <TfrxMemoView Name=\"Memo16\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"createtimedetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;createtimedetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo17\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"waybillno\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;waybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo18\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"backpaidamountdetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamountdetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo19\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receivercustomer\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receivercustomer&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo20\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverdestinationname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverdestinationname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo21\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverbranchname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverbranchname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo29\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;remark&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo15\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line#]\"/>\n\r    </TfrxMasterData>\n\r    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"22.67718\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo22\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"合计\"/>\n\r      <TfrxMemoView Name=\"Memo23\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"[COUNT(MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo24\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_backpaid.&#34;backpaidamountdetail&#34;&#62;,MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo30\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo31\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo32\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo33\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo34\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r    </TfrxReportSummary>\n\r    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"52.91342\" Left=\"0\" Top=\"453.5436\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo35\" Left=\"317.48052\" Top=\"18.89765\" Width=\"207.87415\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页\"/>\n\r    </TfrxPageFooter>\n\r  </TfrxReportPage>\n\r</TfrxReport>\n\r');
INSERT INTO `pub_reporttemplate` (`tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) 
VALUES('2','月结清单',NULL,NULL,'2015-07-03 10:25:34','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n\r<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42191.4507726157\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\n\r  <Datasets>\n\r    <item DataSetName=\"view_monthlybill\"/>\n\r  </Datasets>\n\r  <Variables>\n\r    <item Name=\" 自定义变量\"/>\n\r  </Variables>\n\r  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\n\r  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\n\r    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo1\" Left=\"158.74026\" Top=\"18.89765\" Width=\"411.96877\" Height=\"30.23624\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"辰来信息科技有限公司\"/>\n\r      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"83.14966\" Width=\"94.48825\" Height=\"30.23624\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结清单\"/>\n\r      <TfrxMemoView Name=\"Memo3\" Left=\"37.7953\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"客户名称：\"/>\n\r      <TfrxMemoView Name=\"Memo4\" Left=\"411.96877\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结日期：\"/>\n\r      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结单号：\"/>\n\r      <TfrxMemoView Name=\"Memo6\" Left=\"411.96877\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"月结金额：\"/>\n\r      <TfrxMemoView Name=\"Memo7\" Left=\"117.16543\" Top=\"143.62214\" Width=\"207.87415\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;customername&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo8\" Left=\"506.45702\" Top=\"143.62214\" Width=\"188.9765\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;createtime&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo9\" Left=\"117.16543\" Top=\"188.9765\" Width=\"207.87415\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;monthlybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo10\" Left=\"506.45702\" Top=\"188.9765\" Width=\"188.9765\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;monthlyamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo11\" Left=\"7.55906\" Top=\"230.55133\" Width=\"41.57483\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\n\r      <TfrxMemoView Name=\"Memo12\" Left=\"49.13389\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\n\r      <TfrxMemoView Name=\"Memo13\" Left=\"143.62214\" Top=\"230.55133\" Width=\"124.72449\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\n\r      <TfrxMemoView Name=\"Memo14\" Left=\"268.34663\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\n\r      <TfrxMemoView Name=\"Memo15\" Left=\"362.83488\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\n\r      <TfrxMemoView Name=\"Memo16\" Left=\"457.32313\" Top=\"230.55133\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\n\r      <TfrxMemoView Name=\"Memo17\" Left=\"544.25232\" Top=\"230.55133\" Width=\"79.37013\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\n\r      <TfrxMemoView Name=\"Memo18\" Left=\"623.62245\" Top=\"230.55133\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\n\r    </TfrxPageHeader>\n\r    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_monthlybill\" RowCount=\"20\" Stretched=\"True\">\n\r      <TfrxMemoView Name=\"Memo19\" Left=\"7.55906\" Top=\"0\" Width=\"41.57483\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line]\"/>\n\r      <TfrxMemoView Name=\"Memo20\" Left=\"49.13389\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;createtimedetail&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo21\" Left=\"143.62214\" Top=\"0\" Width=\"124.72449\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;waybillno&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo22\" Left=\"268.34663\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;prepaidamount&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo23\" Left=\"362.83488\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receivercustomer&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo24\" Left=\"457.32313\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receiverdestinationname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo25\" Left=\"544.25232\" Top=\"0\" Width=\"79.37013\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;receiverbranchname&#34;]\"/>\n\r      <TfrxMemoView Name=\"Memo26\" Left=\"623.62245\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_monthlybill.&#34;remark&#34;]\"/>\n\r    </TfrxMasterData>\n\r    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo27\" Left=\"7.55906\" Top=\"0\" Width=\"41.57483\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"合计\"/>\n\r      <TfrxMemoView Name=\"Memo28\" Left=\"49.13389\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[COUNT(MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo29\" Left=\"143.62214\" Top=\"0\" Width=\"124.72449\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo30\" Left=\"268.34663\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_monthlybill.&#34;prepaidamount&#34;&#62;,MasterData1)]\"/>\n\r      <TfrxMemoView Name=\"Memo31\" Left=\"362.83488\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo32\" Left=\"457.32313\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo33\" Left=\"544.25232\" Top=\"0\" Width=\"79.37013\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r      <TfrxMemoView Name=\"Memo34\" Left=\"623.62245\" Top=\"0\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\n\r    </TfrxReportSummary>\n\r    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"45.35436\" Left=\"0\" Top=\"449.76407\" Width=\"718.1107\">\n\r      <TfrxMemoView Name=\"Memo35\" Left=\"302.3624\" Top=\"18.89765\" Width=\"211.65368\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页 \">\n\r        <Formats>\n\r          <item/>\n\r          <item/>\n\r        </Formats>\n\r      </TfrxMemoView>\n\r    </TfrxPageFooter>\n\r  </TfrxReportPage>\n\r</TfrxReport>\n\r');


INSERT INTO `pub_reporttemplatetable` ( `reporttemplateid`, `tablename`, `talbealias`, `ismaster`) 
SELECT reporttemplateid,'view_backpaid','fee','1'
FROM `pub_reporttemplate` 
WHERE `tempaltename`='回付清单';

INSERT INTO `pub_reporttemplatetable` ( `reporttemplateid`, `tablename`, `talbealias`, `ismaster`) 
SELECT reporttemplateid,'view_monthlybill','fee','1'
FROM `pub_reporttemplate` 
WHERE `tempaltename`='月结清单';


INSERT INTO `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('0','view_backpaid','回付清单视图',NULL,'backpaidlistno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_backpaid',NULL,NULL,NULL,NULL,'backpaidlistno',NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('0','view_monthlybill','月结清单视图',NULL,'monthlybillno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_monthlybill',NULL,NULL,NULL,NULL,'monthlybillno',NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('2','view_backpaid','回付清单视图',NULL,'backpaidlistno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_backpaid',NULL,NULL,NULL,NULL,'backpaidlistno',NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES('2','view_monthlybill','月结清单视图',NULL,'monthlybillno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_monthlybill',NULL,NULL,NULL,NULL,'monthlybillno',NULL,NULL,NULL,NULL,NULL,NULL,NULL);

INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','createTime','月结单创建时间',NULL,'0','D','createtime','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','createTimeDetail','运单创建时间明细',NULL,'0','D','createtimedetail','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','customerName','客户名称',NULL,'0','S','customername','60','0','1','10',NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','monthlyAmount','月结金额',NULL,'0','N','monthlyamount','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','monthlyBillNo','月结单号',NULL,'0','S','monthlybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','prepaidAmount','寄付金额',NULL,'0','N','prepaidamount','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','receiverBranch','目的网点',NULL,'0','S','receiverbranch','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','receiverBranchName','接收网点名称',NULL,'0','S','receiverbranchname','60','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','receiverCustomer','收件客户名称',NULL,'0','S','receivercustomer','601','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','receiverDestination','目的地编号',NULL,'0','S','receiverdestination','30','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','receiverDestinationName','目的地名称',NULL,'0','S','receiverdestinationname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','remark','备注',NULL,'0','S','remark','200','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_monthlybill','waybillNo','运动号',NULL,'0','S','waybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','createTime','月结单创建时间',NULL,'0','D','createtime','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','createTimeDetail','运单创建时间明细',NULL,'0','D','createtimedetail','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','customerName','客户名称',NULL,'0','S','customername','60','0','1','10',NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','monthlyAmount','月结金额',NULL,'0','N','monthlyamount','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','monthlyBillNo','月结单号',NULL,'0','S','monthlybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','prepaidAmount','寄付金额',NULL,'0','N','prepaidamount','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','receiverBranch','目的网点',NULL,'0','S','receiverbranch','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','receiverBranchName','接收网点名称',NULL,'0','S','receiverbranchname','60','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','receiverCustomer','收件客户名称',NULL,'0','S','receivercustomer','601','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','receiverDestination','目的地编号',NULL,'0','S','receiverdestination','30','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','receiverDestinationName','目的地名称',NULL,'0','S','receiverdestinationname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','remark','备注',NULL,'0','S','remark','200','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_monthlybill','waybillNo','运动号',NULL,'0','S','waybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);

INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','backpaidamount','回付总金额',NULL,'0','N','backPaidAmount','11','2','1','10',NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','backPaidAmountDetail','运单回付金额',NULL,'0','N','backpaidamountdetail','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','backPaidListNo','回付清单号',NULL,'0','S','backpaidlistno','30','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','createtime','清单创建时间',NULL,'0','D','createTime','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','createTimeDetail','运单创建时间',NULL,'0','D','createtimedetail','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','customerName','客户名称',NULL,'0','S','customername','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','receiverBranch','目的网点',NULL,'0','S','receiverbranch','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','receiverBranchName','网点名称',NULL,'0','S','receiverbranchname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','receiverCustomer','收件客户名称',NULL,'0','S','receivercustomer','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','receiverdestination','目的地编号',NULL,'0','S','receiverdestination','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','receiverDestinationName','目的地名称',NULL,'0','S','receiverdestinationname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','remark','备注',NULL,'0','S','remark','200','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','tenantId','租户Id',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','view_backpaid','waybillNo','运单号',NULL,'0','S','waybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','backpaidamount','回付总金额',NULL,'0','N','backPaidAmount','11','2','1','10',NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','backPaidAmountDetail','运单回付金额',NULL,'0','N','backpaidamountdetail','10','2','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','backPaidListNo','回付清单号',NULL,'0','S','backpaidlistno','30','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','createtime','清单创建时间',NULL,'0','D','createTime','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','createTimeDetail','运单创建时间',NULL,'0','D','createtimedetail','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','customerName','客户名称',NULL,'0','S','customername','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','receiverBranch','目的网点',NULL,'0','S','receiverbranch','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','receiverBranchName','网点名称',NULL,'0','S','receiverbranchname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','receiverCustomer','收件客户名称',NULL,'0','S','receivercustomer','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','receiverdestination','目的地编号',NULL,'0','S','receiverdestination','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','receiverDestinationName','目的地名称',NULL,'0','S','receiverdestinationname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','remark','备注',NULL,'0','S','remark','200','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','tenantId','租户Id',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('2','view_backpaid','waybillNo','运单号',NULL,'0','S','waybillno','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


/*
wb_backbillscan 添加索引
*/
Alter table `cl_tms`.`wb_backbillscan`   
  add  FULLTEXT index `回单号索引` (`backbillno`);
--  --------------------------------------------------------------------------------------------------------------------
  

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
--  --------------------------------------------------------------------------------------------------------------------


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
---------------------------------------------------------------------------------------------/*
添加日志菜单
*/
INSERT INTO `cl_tms`.`ui_menu` (`productcode`, `menucode`, `menuname`, `parentmenuid`, `url`, `bocode`, `displayorder`) VALUES ('PAAS', '174', '操作日志', 13, '../bizlog/bizlog.html', '', 7);

INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`, `indexfields`, `readonly`) VALUES (2, 'log_bizlog', '操作日志', 1, 'logId', 'logId', NULL, 'log_bizlog', 'logid', 'logid', 'logintime desc', 1);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`, `indexfields`, `readonly`) VALUES (0, 'log_bizlog', '操作日志', 1, 'logId', 'logId', NULL, 'log_bizlog', 'logid', 'logid', '', 1);


INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (2, 'log_bizlog', 'log_bizlog_query', '操作日志', '操作日志');
INSERT INTO `cl_tms`.`bo_bizaction` (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (0, 'log_bizlog', 'log_bizlog_query', '操作日志', '操作日志');
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------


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
Bugzilla ID: N/A
Reviewer:Tony Tong
Author: Wolf.Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 
删除租户设置 菜单相关的数据和权限
*/
DELETE FROM auth_permission WHERE bocode='tenantset_menu';

DELETE FROM bo_bizobjectmeta WHERE bocode='tenantset_menu';

DELETE  FROM bo_bizaction  WHERE bocode='tenantset_menu';

DELETE  FROM ui_menu  WHERE bocode='tenantset_menu';
--  --------------------------------------------------------------------------------------------------------------------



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
CREATE TABLE `cl_paas`.`bo_printsheet` (
  `printsheetid` INT NOT NULL AUTO_INCREMENT COMMENT 'printSheetId#面单类型ID#自增长',
  `printsheetname` VARCHAR(45) NOT NULL COMMENT 'printSheetName#面单类型名称',
  `productcode` VARCHAR(10) NOT NULL COMMENT 'productCode#产品编码',
  `businesstype` TINYINT NOT NULL COMMENT 'businessType#业务场景#关联bo_bizconfig表',
  PRIMARY KEY (`printsheetid`))
COMMENT = '面单类型';


insert into `cl_paas`.`bo_printsheet`(`printsheetname`,`productcode`,`businesstype`)
values('运单','TBMS',1);
insert into `cl_paas`.`bo_printsheet`(`printsheetname`,`productcode`,`businesstype`)
values('子单','TBMS',4);
insert into `cl_paas`.`bo_printsheet`(`printsheetname`,`productcode`,`businesstype`)
values('货物条码','WBMS',5);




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
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1909
Reviewer:Terry Zhong
Author:Terry Zhong
Unit Test:N
Meet Code Standard:Y
Change Description: 用户授权：系统管理模块，去掉“接货派车表”相关权限
*/
DELETE FROM bo_bizaction WHERE bocode = 'wb_pickupdispatch';
DELETE FROM auth_permission WHERE bocode = 'wb_pickupdispatch';
UPDATE bo_bizobjectmeta SET moduleid = 4 WHERE bocode = 'wb_pickupdispatch';
--  --------------------------------------------------------------------------------------------------------------------



/*
创建日志表 和日志明细表
*/
CREATE TABLE `log_bizlog` (
	`logid` INT(11) NOT NULL AUTO_INCREMENT COMMENT 'logId#操作日志ID',
	`tenantid` INT(11) NOT NULL COMMENT 'tenantId#租户ID',
	`bocode` VARCHAR(50) NOT NULL COMMENT 'boCode#业务对象编码',
	`action` VARCHAR(3) NOT NULL COMMENT 'actionCode#动作编码#U-修改，D-删除',
	`keyfield` VARCHAR(100) NOT NULL COMMENT 'keyField#关键字字段名',
	`keyvalue` VARCHAR(100) NOT NULL COMMENT 'keyValue#关键字值#关键字值用于标识某个业务对象的某一行记录',
	`operatorid` INT(11) NOT NULL COMMENT 'operatorId#操作人ID',
	`operator` VARCHAR(60) NOT NULL COMMENT 'operator#操作人#此字段的值内容为：用户名（用户编码）,冗余字段，用于显示',
	`operatetime` DATETIME NOT NULL COMMENT 'operateTime#操作时间',
	PRIMARY KEY (`logid`)
)
COMMENT='业务操作日志'
COLLATE='utf8_general_ci'
ENGINE=InnoDB
AUTO_INCREMENT=176;

CREATE TABLE `log_bizlogdetail` (
	`tenantid` INT(11) NOT NULL COMMENT 'tenantId#租户ID',
	`logid` INT(11) NOT NULL COMMENT 'logId#操作日志ID',
	`fieldcode` VARCHAR(30) NOT NULL COMMENT 'fieldCode#字段名#对于明细数据的字段名为：明细数据集.明细字段名，例如：waybillgoods.quantiry',
	`fieldvalue` VARCHAR(200) NOT NULL COMMENT 'fieldValue#当前值',
	`oldvalue` VARCHAR(200) NULL DEFAULT NULL COMMENT 'oldvalue#原值'
)
COMMENT='用户操作日志明细'
COLLATE='utf8_general_ci'
ENGINE=InnoDB;
--  --------------------------------------------------------------------------------------------------------------------



/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1960、1958
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description：基础资料：员工页面、职位页面打不开
*/
UPDATE bo_bizfieldmeta SET lookupsource = null, realsource = null WHERE bocode = 'pub_department' AND fieldcode = 'parentId';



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
UPDATE ui_menu SET url = '../tenantsetting/tenantsetting.html' WHERE bocode='pub_tenantsetting';
--  --------------------------------------------------------------------------------------------------------------------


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
/* 租户为2的PDA业务对象数据 */
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('2', 'pda_device', '设备管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('2', 'pda_device_get', '领用管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('2', 'pda_device_fix', '维修管理', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('2', 'pda_device_state', '状态查询', '7', 'deviceSerialNo', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_device', NULL, NULL, NULL, 'deviceserialno', 'deviceserialno', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('2', 'pda_privilege', '权限管理', '7', 'privilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_privilege', NULL, NULL, NULL, 'privilegeid', 'privilegeid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('2', 'pda_tenant_privilege', '租户授权', '7', 'tenantPrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_tenant_privilege', NULL, NULL, NULL, 'tenantPrivilegeId', 'tenantPrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('2', 'pda_role', '角色管理', '7', 'roleId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_role', NULL, NULL, NULL, 'roleid', 'roleid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('2', 'pda_role_privilege', '用户授权', '7', 'rolePrivilegeId', NULL, NULL, NULL, NULL, NULL, NULL, 'pda_roleprivilege', NULL, NULL, NULL, 'roleprivilegeid', 'roleprivilegeid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);

/* 租户为0的PDA动作数据 */
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device','query','设备查询','设备管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device','edit','设备编辑','设备管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device_get','query','设备领用查询','设备领用管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device_get','edit','设备领用编辑','设备领用管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device_fix','query','设备维修查询','设备维修管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device_fix','edit','设备维修编辑','设备维修管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_device_state','query','设备状态查询','设备状态查询');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_privilege','edit','权限编辑','权限管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_tenant_privilege','edit','租户授权','租户授权');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_role','edit','角色编辑','角色管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_role_privilege','query','用户权限查询','用户授权管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pda_role_privilege','edit','用户权限编辑','用户授权管理');
/* 租户为2的PDA动作数据 */
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_device','query','设备查询','设备管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_device','edit','设备编辑','设备管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_device_get','query','设备领用查询','设备领用管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_device_get','edit','设备领用编辑','设备领用管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_device_fix','query','设备维修查询','设备维修管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_device_fix','edit','设备维修编辑','设备维修管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_device_state','query','设备状态查询','设备状态查询');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_privilege','query','权限查询','权限管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_privilege','edit','权限编辑','权限管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_tenant_privilege','edit','租户授权','租户授权');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_role','edit','角色编辑','角色管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_role_privilege','query','用户权限查询','用户授权管理');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (2,'pda_role_privilege','edit','用户权限编辑','用户授权管理');

/*租户ID为0的权限数据*/
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device_get','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device_get','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device_fix','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device_fix','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_device_state','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_privilege','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_privilege','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_tenant_privilege','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_role','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_role_privilege','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pda_role_privilege','edit',1);
/*租户ID为2的权限数据*/
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_device','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_device','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_device_get','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_device_get','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_device_fix','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_device_fix','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_device_state','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_privilege','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_privilege','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_tenant_privilege','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_role','edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_role_privilege','query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (2,1,'13','pda_role_privilege','edit',1);

/*调整用户授权页面菜单显示的顺序*/
UPDATE ui_menu SET bocode = 'pda_device' WHERE menuname = '设备管理' AND parentmenuid = 26;
UPDATE ui_menu SET bocode = 'pda_device_get' WHERE menuname = '领用管理' AND parentmenuid = 26;
UPDATE ui_menu SET bocode = 'pda_device_fix' WHERE menuname = '维修管理' AND parentmenuid = 26;
UPDATE ui_menu SET bocode = 'pda_device_state' WHERE menuname = '状态查询' AND parentmenuid = 26;
UPDATE ui_menu SET bocode = 'pda_privilege' WHERE menuname = '权限管理' AND parentmenuid = 27;
UPDATE ui_menu SET bocode = 'pda_tenant_privilege' WHERE menuname = '租户授权' AND parentmenuid = 27;
UPDATE ui_menu SET bocode = 'pda_role' WHERE menuname = '角色管理' AND parentmenuid = 27;
UPDATE ui_menu SET bocode = 'pda_role_privilege' WHERE menuname = '用户授权' AND parentmenuid = 27;
-----------------------------------------------------------------------------------------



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
UPDATE bo_bizfieldmeta SET fieldname = '用户账号' WHERE bocode = 'pub_user' AND fieldcode = 'userCode';
UPDATE bo_bizfieldmeta SET fieldname = '用户姓名' WHERE bocode = 'pub_user' AND fieldcode = 'userName';
UPDATE bo_bizfieldmeta SET fieldname = '用户账号' WHERE bocode = 'pub_user_customer' AND fieldcode = 'userCode';
UPDATE bo_bizfieldmeta SET fieldname = '用户姓名' WHERE bocode = 'pub_user_customer' AND fieldcode = 'userName';


/*
Product Name:Chenlai TMS
Bugzilla ID:1966
Reviewer:Jerry.Chen
Author:Summer.Wu
Change Description: 
1,修复了bug：1966 运单导入>导入附件后报错
SQL：----------------Summer-SQL-start----------
*/
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','bocode','业务对象编码',NULL,'0','S','bocode','50','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','businessType','业务场景',NULL,'0','B','businesstype','1','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','configId','业务场景配置ID',NULL,'0','N','configid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','fieldCode','字段编码',NULL,'0','S','fieldcode','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','fieldName','字段名称',NULL,'0','S','fieldname','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','lookupsource','来源业务对象',NULL,'0','S','lookupSource','50','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','required','必填',NULL,'0','B','required','1','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','tabIndex','显示(操作)顺序 ',NULL,'0','N','tabindex','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','view_importexcel','tenantId','租户ID',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','view_importexcel','bocode','业务对象编码',NULL,'0','S','bocode','50','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','view_importexcel','businessType','业务场景',NULL,'0','B','businesstype','1','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','view_importexcel','configId','业务场景配置ID',NULL,'0','N','configid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','view_importexcel','fieldCode','字段编码',NULL,'0','S','fieldcode','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','view_importexcel','fieldName','字段名称',NULL,'0','S','fieldname','30','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','view_importexcel','lookupsource','来源业务对象',NULL,'0','S','lookupSource','50','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','view_importexcel','required','必填',NULL,'0','B','required','1','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','view_importexcel','tabIndex','显示(操作)顺序 ',NULL,'0','N','tabindex','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','view_importexcel','tenantId','租户ID',NULL,'0','N','tenantid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
-- --------------Summer-SQL-END----------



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
DELETE FROM auth_permission WHERE tenantid <> 0 AND bocode = 'pub_reporttemplate';
DELETE FROM auth_permission WHERE tenantid <> 0 AND bocode = 'bo_sequence';



/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: 
Bugzilla ID:1949
Author: Elvis.cai
Change Description: 解决bug 回付单修改>回付清单的信息显示错误
 SQL:-- --------------Elvis-SQL-START----------
*/
DELETE FROM bo_bizobjectmeta WHERE  bocode = 'view_backpaid';
insert into `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values('0','view_backpaid','回付清单视图',NULL,'backpaidlistno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_backpaid','',NULL,NULL,NULL,'backpaidlistno','',NULL,NULL,NULL,NULL,NULL,NULL);
insert into `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values('2','view_backpaid','回付清单视图',NULL,'backpaidlistno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_backpaid','',NULL,NULL,NULL,'backpaidlistno','',NULL,NULL,NULL,NULL,NULL,NULL);
DELETE FROM pub_reporttemplate WHERE reporttemplateid = 18 AND tempaltename = '回付清单';
insert into `pub_reporttemplate` (`reporttemplateid`, `tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) values('18','0','回付清单',NULL,NULL,'2015-07-01 16:14:54','<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\r\n\r\n<TfrxReport Version=\"5.2.3\" DotMatrixReport=\"False\" IniFile=\"\\Software\\Fast Reports\" PreviewOptions.Buttons=\"4095\" PreviewOptions.Zoom=\"1\" PrintOptions.Printer=\"预设\" PrintOptions.PrintOnSheet=\"0\" ReportOptions.CreateDate=\"42143.4375779745\" ReportOptions.Description.Text=\"\" ReportOptions.LastChange=\"42209.6555332639\" ScriptLanguage=\"PascalScript\" ScriptText.Text=\"begin&#13;&#10;&#13;&#10;end.\" StoreInDFM=\"False\">\r\n\r\n  <Datasets>\r\n\r\n    <item DataSetName=\"view_backpaid\"/>\r\n\r\n  </Datasets>\r\n\r\n  <Variables>\r\n\r\n    <item Name=\" 自定义变量\"/>\r\n\r\n  </Variables>\r\n\r\n  <TfrxDataPage Name=\"Data\" Height=\"1000\" Left=\"0\" Top=\"0\" Width=\"1000\"/>\r\n\r\n  <TfrxReportPage Name=\"Page1\" PaperWidth=\"210\" PaperHeight=\"297\" PaperSize=\"9\" LeftMargin=\"10\" RightMargin=\"10\" TopMargin=\"10\" BottomMargin=\"10\" ColumnWidth=\"0\" ColumnPositions.Text=\"\" HGuides.Text=\"\" VGuides.Text=\"\">\r\n\r\n    <TfrxPageHeader Name=\"PageHeader1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"249.44898\" Left=\"0\" Top=\"18.89765\" Width=\"718.1107\">\r\n\r\n      <TfrxMemoView Name=\"Memo1\" Left=\"257.00804\" Top=\"15.11812\" Width=\"230.55133\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-29\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"优派信息公司\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo2\" Left=\"313.70099\" Top=\"75.5906\" Width=\"124.72449\" Height=\"34.01577\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-21\" Font.Name=\"Arial\" Font.Style=\"1\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"回付清单\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo3\" Left=\"34.01577\" Top=\"143.62214\" Width=\"75.5906\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"客户名称：\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo4\" Left=\"408.18924\" Top=\"143.62214\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付日期：\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo5\" Left=\"34.01577\" Top=\"188.9765\" Width=\"86.92919\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付清单号：\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo6\" Left=\"408.18924\" Top=\"188.9765\" Width=\"71.81107\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"回付金额：\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo7\" Left=\"3.77953\" Top=\"230.55133\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"序号\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo8\" Left=\"60.47248\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"寄件日期\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo9\" Left=\"154.96073\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"运单号\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo10\" Left=\"249.44898\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"金额\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo11\" Left=\"343.93723\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"收件客户\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo12\" Left=\"438.42548\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的地\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo13\" Left=\"532.91373\" Top=\"230.55133\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"目的网点\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo14\" Left=\"627.40198\" Top=\"230.55133\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"0\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"备注\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo25\" Left=\"483.77984\" Top=\"185.19697\" Width=\"200.31509\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamount&#34;]\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo26\" Left=\"483.77984\" Top=\"143.62214\" Width=\"196.53556\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;createtime&#34;]\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo27\" Left=\"117.16543\" Top=\"139.84261\" Width=\"245.66945\" Height=\"41.57483\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;customername&#34;]\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo28\" Left=\"124.72449\" Top=\"188.9765\" Width=\"238.11039\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;backpaidlistno&#34;]\"/>\r\n\r\n    </TfrxPageHeader>\r\n\r\n    <TfrxMasterData Name=\"MasterData1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"18.89765\" Left=\"0\" Top=\"328.81911\" Width=\"718.1107\" ColumnWidth=\"0\" ColumnGap=\"0\" DataSetName=\"view_backpaid\" RowCount=\"0\" Stretched=\"True\">\r\n\r\n      <TfrxMemoView Name=\"Memo16\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"createtimedetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;createtimedetail&#34;]\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo17\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"waybillno\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;waybillno&#34;]\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo18\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"backpaidamountdetail\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;backpaidamountdetail&#34;]\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo19\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receivercustomer\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receivercustomer&#34;]\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo20\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverdestinationname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverdestinationname&#34;]\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo21\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataField=\"receiverbranchname\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[view_backpaid.&#34;receiverbranchname&#34;]\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo29\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" DataSetName=\"view_backpaid\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" ParentFont=\"False\" Text=\"[view_backpaid.&#34;remark&#34;]\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo15\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" StretchMode=\"smMaxHeight\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[Line#]\"/>\r\n\r\n    </TfrxMasterData>\r\n\r\n    <TfrxReportSummary Name=\"ReportSummary1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"22.67718\" Left=\"0\" Top=\"408.18924\" Width=\"718.1107\">\r\n\r\n      <TfrxMemoView Name=\"Memo22\" Left=\"3.77953\" Top=\"0\" Width=\"56.69295\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"合计\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo23\" Left=\"60.47248\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" Text=\"[COUNT(MasterData1)]\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo24\" Left=\"249.44898\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"[SUM(&#60;view_backpaid.&#34;backpaidamountdetail&#34;&#62;,MasterData1)]\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo30\" Left=\"154.96073\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo31\" Left=\"343.93723\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo32\" Left=\"438.42548\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo33\" Left=\"532.91373\" Top=\"0\" Width=\"94.48825\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\r\n\r\n      <TfrxMemoView Name=\"Memo34\" Left=\"627.40198\" Top=\"0\" Width=\"83.14966\" Height=\"18.89765\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" Frame.Typ=\"15\" HAlign=\"haCenter\" ParentFont=\"False\" VAlign=\"vaCenter\" Text=\"\"/>\r\n\r\n    </TfrxReportSummary>\r\n\r\n    <TfrxPageFooter Name=\"PageFooter1\" FillType=\"ftBrush\" FillGap.Top=\"0\" FillGap.Left=\"0\" FillGap.Bottom=\"0\" FillGap.Right=\"0\" Height=\"52.91342\" Left=\"0\" Top=\"453.5436\" Width=\"718.1107\">\r\n\r\n      <TfrxMemoView Name=\"Memo35\" Left=\"317.48052\" Top=\"18.89765\" Width=\"207.87415\" Height=\"22.67718\" Font.Charset=\"1\" Font.Color=\"-16777208\" Font.Height=\"-13\" Font.Name=\"Arial\" Font.Style=\"0\" ParentFont=\"False\" Text=\"第 [Page#] 页  共 [TotalPages#] 页\"/>\r\n\r\n    </TfrxPageFooter>\r\n\r\n  </TfrxReportPage>\r\n\r\n</TfrxReport>\r\n\r\n');

-- --------------Elvis-SQL-END----------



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
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `contextrule`='[{"status": ["update","other"],"rules":[{"field":"staffCode","meta":{"disabled":true}}]},{"status": ["insert"],"rules":[{"field":"staffCode","meta":{"disabled":false}}]},{"condition": "[branchCode]","rules": [{"field": "positionId", "lookup": {"fixedFilter": "[branchCode] == \\"${branchCode}\\""}},{"field": "deptId", "lookup": {"fixedFilter": "[branchCode] == \\"${branchCode}\\""}}]}]' WHERE  `tenantid`=2 AND `bocode`='pub_staff';
--  --------------------------------------------------------------------------------------------------------------------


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
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='goodsarrivalId', `dbtable`='st_goodstracking' WHERE  `tenantid`=2 AND `bocode`='st_goodsarrival';

UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=0 AND `bocode`='st_delivery';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=0 AND `bocode`='st_deliveryquery';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=0 AND `bocode`='st_deliveryverify';

UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=2 AND `bocode`='st_delivery';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=2 AND `bocode`='st_deliveryquery';
UPDATE `cl_tms`.`bo_bizobjectmeta` SET `keyfield`='deliveryNo' WHERE  `tenantid`=2 AND `bocode`='st_deliveryverify';
--------------------------------------------------------------------------------------------------------------------------------------------------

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
--  --------------------------------------------------------------------------------------------------------------------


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
  
  
  -- 删除打印设置中的"tenantid"
delete from `cl_tms`.`bo_bizconfig` where tenantid=0 and businessType=4 and bocode='wb_waybillgoods' and fieldCode='tenantId';


-- 调整两个字段的长度
ALTER TABLE `cl_tms`.`pub_tenantsetting` 
CHANGE COLUMN `ruleversion` `ruleversion` INT NULL DEFAULT '0' COMMENT '运单规则版本号' ,
CHANGE COLUMN `appversion` `appversion` INT NOT NULL DEFAULT '0' COMMENT 'App版本信息' ;

update bo_bizfieldmeta set length=11 where bocode='pub_tenantsetting' and fieldcode in ('ruleversion','appversion');
--  --------------------------------------------------------------------------------------------------------------------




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

insert into `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values('0','bo_printsheet','面单类型','2','printSheetId',NULL,NULL,NULL,NULL,'tbms',NULL,'bo_printsheet',NULL,NULL,NULL,NULL,'printSheetId',NULL,NULL,NULL,NULL,'0',NULL,NULL);
insert into `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values('2','bo_printsheet','面单类型','2','printSheetId',NULL,NULL,NULL,NULL,'tbms',NULL,'bo_printsheet',NULL,NULL,NULL,NULL,'printSheetId',NULL,NULL,NULL,NULL,'0',NULL,NULL);

insert into `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','bo_printsheet','businessType','#业务场景#关联bo_bizconfig表  ',NULL,'0','N','businesstype','4','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','bo_printsheet','printSheetId','面单类型ID',NULL,'0','N','printsheetid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','bo_printsheet','printSheetName','面单类型名称',NULL,'0','S','printsheetname','45','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('0','bo_printsheet','productCode','产品编码',NULL,'0','S','productcode','10','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','bo_printsheet','businessType','#业务场景#关联bo_bizconfig表  ',NULL,'0','N','businesstype','4','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','bo_printsheet','printSheetId','面单类型ID',NULL,'0','N','printsheetid','11','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','bo_printsheet','printSheetName','面单类型名称',NULL,'0','S','printsheetname','45','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
insert into `bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values('2','bo_printsheet','productCode','产品编码',NULL,'0','S','productcode','10','0','1','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);


insert into `bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) values('0','bo_printsheet','B','0',NULL,NULL);
insert into `bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) values('2','bo_printsheet','B','0',NULL,NULL);


insert into `bo_changeversion` (`tenantid`, `bocode`, `version`) values('0','bo_printsheet','1');
insert into `bo_changeversion` (`tenantid`, `bocode`, `version`) values('2','bo_printsheet','1');
--  --------------------------------------------------------------------------------------------------------------------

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
--  --------------------------------------------------------------------------------------------------------------------



/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID: N/A
Bugzilla ID:N/A
Reviewer:Tony Tong
Author: Jerry.chen
Unit Test:N
Meet Code Standard:Y
Change Description: 将租户参数配置从平台移到TBMS
*/
UPDATE `cl_tms`.`ui_menu` SET `url`='/tbms/view/tenantsetting/tenantsetting.html' WHERE  `bocode`='pub_tenantsetting';

---------------------------------------------------------------------------------------------------------------------------
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2051
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:2051:操作日志>网点信息显示错误（没有显示名称，显示的编码）.
*/

UPDATE `cl_tms`.`bo_bizfieldmeta` SET `realsource`='pub_transporttype' WHERE  `tenantid`=0 AND `bocode`='wb_waybill' AND `fieldcode`='transportTypeId' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `realsource`='pub_pickupmethod' WHERE  `tenantid`=0 AND `bocode`='wb_waybill' AND `fieldcode`='pickupMethodId' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `realsource`='pub_paymethod' WHERE  `tenantid`=0 AND `bocode`='wb_waybill' AND `fieldcode`='prepaidPayMethod' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `realsource`='pub_shippingmethod' WHERE  `tenantid`=0 AND `bocode`='wb_waybill' AND `fieldcode`='shippingMethodId' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `realsource`='pub_branch' WHERE  `tenantid`=0 AND `bocode`='sw_stowage' AND `fieldcode`='targetBranch' AND `fieldtype`=0;

UPDATE `cl_tms`.`bo_bizfieldmeta` SET `realsource`='pub_transporttype' WHERE  `tenantid`=2 AND `bocode`='wb_waybill' AND `fieldcode`='transportTypeId' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `realsource`='pub_pickupmethod' WHERE  `tenantid`=2 AND `bocode`='wb_waybill' AND `fieldcode`='pickupMethodId' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `realsource`='pub_paymethod' WHERE  `tenantid`=2 AND `bocode`='wb_waybill' AND `fieldcode`='prepaidPayMethod' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `realsource`='pub_shippingmethod' WHERE  `tenantid`=2 AND `bocode`='wb_waybill' AND `fieldcode`='shippingMethodId' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `realsource`='pub_branch' WHERE  `tenantid`=2 AND `bocode`='sw_stowage' AND `fieldcode`='targetBranch' AND `fieldtype`=0;



INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displayorder`, `displaywidth`, `urltarget`, `i18nsupport`, `predefined`, `sysdefined`, `mergesame`, `aggraded`, `remark`) VALUES (0, 'st_delivery', 'vehicleNo', '车牌号', 'S', 'vehicleno', 11, 1, 10, '_blank', NULL, NULL, NULL, NULL, NULL, 'businessType');

INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displayorder`, `displaywidth`, `urltarget`, `i18nsupport`, `predefined`, `sysdefined`, `mergesame`, `aggraded`, `remark`) VALUES (0, 'st_delivery', 'vehicleSupplier', '车辆供应商', 'S', 'supplierid', 11, 1, 10, '_blank', NULL, NULL, NULL, NULL, NULL, 'businessType');

INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displayorder`, `displaywidth`, `urltarget`, `i18nsupport`, `predefined`, `sysdefined`, `mergesame`, `aggraded`, `remark`) VALUES (0, 'st_delivery', 'remark', '备注', 'S', 'remark', 11, 1, 10, '_blank', NULL, NULL, NULL, NULL, NULL, 'businessType');

INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displayorder`, `displaywidth`, `urltarget`, `i18nsupport`, `predefined`, `sysdefined`, `mergesame`, `aggraded`, `remark`) VALUES (2, 'st_delivery', 'vehicleNo', '车牌号', 'S', 'vehicleno', 11, 1, 10, '_blank', NULL, NULL, NULL, NULL, NULL, 'businessType');

INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displayorder`, `displaywidth`, `urltarget`, `i18nsupport`, `predefined`, `sysdefined`, `mergesame`, `aggraded`, `remark`) VALUES (2, 'st_delivery', 'vehicleSupplier', '车辆供应商', 'S', 'supplierid', 11, 1, 10, '_blank', NULL, NULL, NULL, NULL, NULL, 'businessType');

INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displayorder`, `displaywidth`, `urltarget`, `i18nsupport`, `predefined`, `sysdefined`, `mergesame`, `aggraded`, `remark`) VALUES (2, 'st_delivery', 'remark', '备注', 'S', 'remark', 11, 1, 10, '_blank', NULL, NULL, NULL, NULL, NULL, 'businessType');
-- ---------------------------------------------------------------------------------------------------------------------------------------------------------



/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2106
Reviewer:terry.zhong
Author:terry.zhong
Unit Test:N
Meet Code Standard:Y
Change Description:用户定义：修正了所属网点字段模糊匹配时定位不准确的问题
*/
UPDATE bo_bizobjectmeta SET fixedindexfields = 'branchcode asc' WHERE bocode = 'pub_branch';
--  --------------------------------------------------------------------------------------------------------------------



/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2099
Reviewer:terry.zhong
Author:terry.zhong
Unit Test:N
Meet Code Standard:Y
Change Description:运单查询：修正寄付金额过大时导致运单保存失败的bug
*/
UPDATE bo_bizfieldmeta SET length = 9, datarange = '{"min": 0, "max": 9999999}' WHERE bocode = 'wb_waybillfee' AND fieldcode = 'amount';
UPDATE bo_bizfieldmeta SET length = 9, datarange = '{"min": 0, "max": 9999999}' WHERE bocode = 'wb_waybillgoods' AND fieldcode = 'freight';
--  --------------------------------------------------------------------------------------------------------------------


/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2051
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:2051:操作日志>网点信息显示错误（没有显示名称，显示的编码）.
*/
ALTER TABLE `cl_tms`.`log_bizlogdetail` 
ADD COLUMN `converted` TINYINT(1) NULL COMMENT 'converted#值已转换' AFTER `oldvalue`;


INSERT INTO `cl_tms`.`pub_enumvalues` (`tenantid`, `bocode`, `enumcode`, `enumvalue`) VALUES (0, 'stowageType', '1', '干线');
INSERT INTO `cl_tms`.`pub_enumvalues` (`tenantid`, `bocode`, `enumcode`, `enumvalue`) VALUES (0, 'stowageType', '2', '短驳');

INSERT INTO `cl_tms`.`pub_enumvalues` (`tenantid`, `bocode`, `enumcode`, `enumvalue`) VALUES (2, 'stowageType', '1', '干线');
INSERT INTO `cl_tms`.`pub_enumvalues` (`tenantid`, `bocode`, `enumcode`, `enumvalue`) VALUES (2, 'stowageType', '2', '短驳');
---------------------------------------------------------------------------------------------------------------------------------



/*
Product Name:Chenlai TMS
Version:1.0.0
Bugzilla ID:2122
Reviewer:Jerry.Chen
Author:Summer.Wu
Unit Test:N
Meet Code Standard:Y
Change Description:
1,修复了bug 2122 设备管理>新增重复的数据后，报错500;     - 无SQL脚本
*/

-- 更新打印模板表的字段ordertype注释---------------------------------------------------------------------------------------------
ALTER TABLE `cl_tms`.`pub_printtemplate` 
CHANGE COLUMN `ordertype` `ordertype` TINYINT(4) NOT NULL DEFAULT '2' COMMENT 'orderType#单据类型#可选值：1-运单； 4-子单' ;

ALTER TABLE `cl_paas`.`pub_printtemplate` 
CHANGE COLUMN `ordertype` `ordertype` TINYINT(4) NOT NULL DEFAULT '2' COMMENT 'orderType#单据类型#可选值：1-运单； 4-子单' ;
--  --------------------------------------------------------------------------------------------------------------------



/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:2051
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:2051:操作日志>网点信息显示错误（没有显示名称，显示的编码）.2,
问题件查不到pda扫描件
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `realsource`='pub_destination' WHERE  `tenantid`=0 AND `bocode`='wb_waybill' AND `fieldcode`='receiverDestination' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `realsource`='pub_destination' WHERE  `tenantid`=2 AND `bocode`='wb_waybill' AND `fieldcode`='receiverDestination' AND `fieldtype`=0;
-------------------------------------------------------------------------------------------------------------------------------------------------------------------



-- 创建枚举参数集合表
CREATE TABLE `pub_enumvalues` (
  `enumid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'enumId#枚举ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `bocode` varchar(50) NOT NULL COMMENT 'boCode#业务对象编码',
  `enumcode` varchar(100) NOT NULL COMMENT 'enumCode#参数',
  `enumvalue` varchar(200) NOT NULL COMMENT 'enumValue#参数值',
  PRIMARY KEY (`enumid`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8 COMMENT='枚举参数集合表';