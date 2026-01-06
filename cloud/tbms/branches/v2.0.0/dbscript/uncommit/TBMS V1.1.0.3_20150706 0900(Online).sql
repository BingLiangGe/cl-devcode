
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
SQL:----------Summer-SQL-start----------
*/
-- 租户ID为0
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `datatype` = 'N',`length`=10, `scale`=2 WHERE  `tenantid`=0 AND `bocode`='pub_branch' AND `fieldcode`='paymentCollectLimit' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `length`=10 WHERE  `tenantid`=0 AND `bocode`='wb_waybill' AND `fieldcode`='collectAmount' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='^[A-Za-z0-9]+$', `regularmessage`='网点编号仅字母或数字组成！' WHERE  `tenantid`=0 AND `bocode`='pub_branch' AND `fieldcode`='branchCode' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='^[0-9\\(\\),/|\\-]{0,45}$', `regularmessage`='电话格式不正确' WHERE  `tenantid`=0 AND `bocode`='pub_branch' AND `fieldcode`='serviceTel' AND `fieldtype`=0;

-- 租户ID为43
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `datatype` = 'N',`length`=10, `scale`=2 WHERE  `tenantid`=43 AND `bocode`='pub_branch' AND `fieldcode`='paymentCollectLimit' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `length`=10 WHERE  `tenantid`=43 AND `bocode`='wb_waybill' AND `fieldcode`='collectAmount' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='^[A-Za-z0-9]+$', `regularmessage`='网点编号仅字母或数字组成！' WHERE  `tenantid`=43 AND `bocode`='pub_branch' AND `fieldcode`='branchCode' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='^[0-9\\(\\),/|\\-]{0,45}$', `regularmessage`='电话格式不正确' WHERE  `tenantid`=43 AND `bocode`='pub_branch' AND `fieldcode`='serviceTel' AND `fieldtype`=0;

-- 租户ID为46
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `datatype` = 'N',`length`=10, `scale`=2 WHERE  `tenantid`=46 AND `bocode`='pub_branch' AND `fieldcode`='paymentCollectLimit' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `length`=10 WHERE  `tenantid`=46 AND `bocode`='wb_waybill' AND `fieldcode`='collectAmount' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='^[A-Za-z0-9]+$', `regularmessage`='网点编号仅字母或数字组成！' WHERE  `tenantid`=46 AND `bocode`='pub_branch' AND `fieldcode`='branchCode' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='^[0-9\\(\\),/|\\-]{0,45}$', `regularmessage`='电话格式不正确' WHERE  `tenantid`=46 AND `bocode`='pub_branch' AND `fieldcode`='serviceTel' AND `fieldtype`=0;

-- 租户ID为47
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `datatype` = 'N',`length`=10, `scale`=2 WHERE  `tenantid`=47 AND `bocode`='pub_branch' AND `fieldcode`='paymentCollectLimit' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `length`=10 WHERE  `tenantid`=47 AND `bocode`='wb_waybill' AND `fieldcode`='collectAmount' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='^[A-Za-z0-9]+$', `regularmessage`='网点编号仅字母或数字组成！' WHERE  `tenantid`=47 AND `bocode`='pub_branch' AND `fieldcode`='branchCode' AND `fieldtype`=0;
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr`='^[0-9\\(\\),/|\\-]{0,45}$', `regularmessage`='电话格式不正确' WHERE  `tenantid`=47 AND `bocode`='pub_branch' AND `fieldcode`='serviceTel' AND `fieldtype`=0;
-- ----------Summer-SQL-end-----------


/* 
BUG ID: 空。  Task ID:空   PDA权限菜单修复
*/
UPDATE cl_tms.ui_menu SET url='/ttms/view/pdaprivilege/pdarole.html',remark='修改之前的地址：../permission/role.html'
WHERE productcode='TBMS' AND menuname='角色管理';

UPDATE cl_tms.ui_menu SET url='/ttms/view/pdaprivilege/pdastaff.html',remark='修改之前的地址：../permission/userauth.html'
WHERE productcode='TBMS' AND menuname='用户授权';
-- -------------------------------------


/*
BUG ID: 空。  Task ID:空 
客户组维护菜单显示
*/
UPDATE `cl_tms`.`ui_menu` SET `bocode`='customergroupmaintain_menu' WHERE  `menucode`=77;
-- -------------------------------------


-- 库存表等表的索引优化
ALTER TABLE `cl_tms`.`st_stock` 
ADD INDEX `ix_st_stock_1` (`branchcode` ASC, `waybillno` ASC);

ALTER TABLE `cl_tms`.`st_goodsarrival` 
ADD INDEX `ix_st_goodsarrival_1` (`stowageno` ASC);

ALTER TABLE `cl_tms`.`wb_waybillgoods` 
ADD INDEX `ix_wb_waybillgoods_1` (`waybillno` ASC);

ALTER TABLE `cl_tms`.`st_goodsarrival` 
ADD INDEX `ix_st_goodsarrival_2` (`waybillno` ASC);

-- -------------------------------------



/*
	Feature ID: N/A
	Bugzilla ID:1723
	Author:Terry.Zhong
	Date: 2015/07/15
	Change Description:运单录入：短信通知字段输入超长字符串导致运单保存失败
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET fieldname='手机号码',length = 11 WHERE bocode = 'pub_customer' AND fieldcode= 'tel';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET lookupparam='{"returnFieldMap":{"receiverCustomer":"customerName", "receiver": "contactor","receiverTel":"contactTel","receiverProvince":"receiptProvince","receiverCity":"receiptCity","receiverAddress":"receiptPlace","smsMobileNo":"tel"}}' WHERE bocode = 'wb_waybill' AND fieldcode= 'receiverCustomerId';


/*
	Feature ID: 优化前端代码结构。
	Bugzilla ID:N/A
	Author:Honger.zheng
	Date: 2015/07/06
	Change Description: 优化前端代码结构。
*/
-------------------------------------------

/*
	Feature ID: 回滚到前一版本。
	Bugzilla ID:N/A
	Author:Honger.zheng
	Date: 2015/07/07
	Change Description: 回滚到前一版本。
*/
-------------------------------------------

/*
	Feature ID: tbms代码结构修改-修改 sea-config
	Bugzilla ID:N/A
	Author:Honger.zheng
	Date: 2015/07/09
	Change Description: tbms代码结构修改-修改 sea-config
*/
-------------------------------------------

/*
	Feature ID: sea-config datasetfactory 写错了
	Bugzilla ID:N/A
	Author:Honger.zheng
	Date: 2015/07/10
	Change Description: sea-config datasetfactory 写成 datasetfactroy 了
*/
-------------------------------------------

/*
	Feature ID: tbms代码结构修改 两次提交
	Bugzilla ID:N/A
	Author:Honger.zheng
	Date: 2015/07/13
	Change Description: tbms代码结构修改- src 下的文件全部移动出来，且引入公共库代码方式需要修改。
*/
-------------------------------------------


/* 
 * Feature ID: N/A
 * Bugzilla ID: 1630
 * Author: Jerry.chen
 * Date: 2015/07/14
 * Change Description: 解决PDA管理》状态查询页面打开500异常的问题 - 无SQL脚本
*/
-------------------------------------------

/* 
 * Feature ID: N/A
 * Bugzilla ID: 1631
 * Author: Jerry.chen
 * Date: 2015/07/14
 * Change Description: 解决多数据源下事务不能回滚的问题 - 无SQL脚本
*/
-------------------------------------------

/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/14
 * Change Description: 去掉单号规则中没被调用的接口及实现 - 无SQL脚本
*/
-------------------------------------------

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:N/A
Reviewer:Tony Tong
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description:动态实体 添加dbColumn判空 - 无SQL脚本
*/
-------------------------------------------

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:577
Bugzilla ID:N/A
Reviewer:Tony Tong
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description: 签收扫描数据->TBMS：1、已签收的不能再签收；2、有库存的运单才能签收（与TBMS中判断一致） - 无SQL脚本
*/
-------------------------------------------

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1598
Reviewer:Tony Tong
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description:运输作业单修改 > 配载明细中，’拆单件数‘大于’件数‘时，提示信息不能消除 - 无SQL脚本
*/
-------------------------------------------

/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1599
Reviewer:Tony Tong
Author:Wolf Lang
Unit Test:N
Meet Code Standard:Y
Change Description:运输作业单修改 > 配载单‘S075520150701005’无法查看明细 
*/
-------------------------------------------

/*
BUG ID:1623
接货查询>1024*768分辨率下，派车绑定运单页面查看不到关闭按钮 - 无SQL脚本
     
*/
-----------------------------------------------------------------------
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1597
Reviewer:Tony.Tong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description:1，签收扫描两个错误提示问题-          无SQL脚本
*/
--------------------------------------------------------------------------------
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1688
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description: 问题件>回复功能失效                     -- 无SQL脚本
*/
----------------------------------------------------------------------------------------

/*
	Feature ID: 取消对二级菜单的支持
	Bugzilla ID:N/A
	Author:Honger.zheng
	Date: 2015/07/15
	Change Description: 取消对二级菜单的支持
*/
-- -----------------------------------------
/*
Reviewer:Terry.Zhong
Author:Summer.Wu
Date: 2015/07/16
Meet Code Standard:Y
Change Description:
1,修复到货确认页面打不开问题;                           -- 无SQL脚本
*/
-- -----------------------------------------


-- 运单录入表增加创建网点字段
ALTER TABLE `cl_tms`.`wb_waybill` 
ADD COLUMN `createbranch` VARCHAR(30) NULL COMMENT 'createBranch#创建网点' AFTER `version`;

/*
Reviewer:Terry.Zhong
Author:Terry.Zhong
Date: 2015/07/16
Change Description: 运单查询：修正了运单查询列表中当前位置的读取
*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'wb_waybill', 'createBranch', '创建网点', NULL, '0', 'S', 'createbranch', '30', '0', '57', '10', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'wb_waybill', 'createBranch', '创建网点', NULL, '0', 'S', 'createbranch', '30', '0', '57', '10', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'wb_waybill', 'createBranch', '创建网点', NULL, '0', 'S', 'createbranch', '30', '0', '57', '10', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'wb_waybill', 'createBranch', '创建网点', NULL, '0', 'S', 'createbranch', '30', '0', '57', '10', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

-- --------------------------------------------------------
/*
Reviewer:Jerry.Chen
Author:Summer.Wu
Date: 2015/07/16
Meet Code Standard:Y
Change Description:
1,修复到货确认页面查询报错的问题;                          -- 无SQL脚本
*/
-- -----------------------------------------


/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/16
 * Change Description: 增加修改运单状态时同时修改操作网点为本网点 - 无SQL脚本
*/
--------------------------------------------------------------------------------------------------
/*
Product Name:Chenlai TMS
Version:1.0.0
Feature ID:N/A
Bugzilla ID:1731
Reviewer:terry.zhong
Author:vincent.deng
Unit Test:N
Meet Code Standard:Y
Change Description: 1,1731: 跟踪信息查询>详情报错               - 无SQL脚本
*/
------------------------------------------------------------------------------------------------------
/*

  无bugId，修复付款页面展示。                                - 无SQL脚本

*/
--------------------------------------------------------------------------------------------------------

/* 
 * Feature ID: 581
 * Bugzilla ID: N/A
 * Author: Lmiky Lin
 * Date: 2015/07/16
 * TMS系统新开通租户的基础资料初始化
*/
-- ----------------SQL BEGIN----------------------

ALTER TABLE `cl_tms`.`pub_vehiclesupplier`   
MODIFY `settlementperiod` VARCHAR(3) NULL   COMMENT 'settlementPeriod#结算周期#正整数转换来的字符串';

UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_customer' AND `fieldcode`='settlementPeriod';
-- ----------------SQL END----------------------
/*
Reviewer:Jerry.Chen
Author:Summer.Wu
Date: 2015/07/16
Meet Code Standard:Y
Change Description:
1,修复到货确认页面查询报错的问题;                          -- 无SQL脚本
*/
-- -----------------------------------------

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


/*新增租户参数配置表*/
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
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('43', 'pub_tenantsetting', '租户参数配置', '1', 'tenantId', 'tenantId', 'tenantId', NULL, NULL, 'paas', NULL, 'pub_tenantsetting', NULL, NULL, NULL, NULL, 'tenantid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('46', 'pub_tenantsetting', '租户参数配置', '1', 'tenantId', 'tenantId', 'tenantId', NULL, NULL, 'paas', NULL, 'pub_tenantsetting', NULL, NULL, NULL, NULL, 'tenantid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('47', 'pub_tenantsetting', '租户参数配置', '1', 'tenantId', 'tenantId', 'tenantId', NULL, NULL, 'paas', NULL, 'pub_tenantsetting', NULL, NULL, NULL, NULL, 'tenantid', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
/*网点参数配置*/
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('0', 'pub_branchsetting', '网点参数配置', '2', 'tenantId', 'branchCode', 'branchCode', NULL, NULL, 'paas', NULL, 'pub_branchsetting', NULL, NULL, NULL, NULL, 'tenantid,branchcode', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('43', 'pub_branchsetting', '网点参数配置', '2', 'tenantId', 'branchCode', 'branchCode', NULL, NULL, 'paas', NULL, 'pub_branchsetting', NULL, NULL, NULL, NULL, 'tenantid,branchcode', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('46', 'pub_branchsetting', '网点参数配置', '2', 'tenantId', 'branchCode', 'branchCode', NULL, NULL, 'paas', NULL, 'pub_branchsetting', NULL, NULL, NULL, NULL, 'tenantid,branchcode', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) VALUES ('47', 'pub_branchsetting', '网点参数配置', '2', 'tenantId', 'branchCode', 'branchCode', NULL, NULL, 'paas', NULL, 'pub_branchsetting', NULL, NULL, NULL, NULL, 'tenantid,branchcode', NULL, NULL, NULL, NULL, NULL, NULL, NULL);


/*新增业务对象属性表配置*/
/*网点参数配置、租户ID为0的数据*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '10', '0', '1', '10', NULL, '0', '1', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'branchCode', '网点编号', NULL, '0', 'S', 'branchcode', '30', '0', '2', '10', NULL, '1', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, '{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetBranchFilterField\"}', NULL, NULL, NULL, 'pub_branch', NULL, NULL, NULL, NULL, '^[A-Za-z0-9]+$', '网点编号由英文字母和数字组成！', '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'branchCode');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'dispatchRange', '送货范围', NULL, '0', 'S', 'dispatchrange', '2000', '0', '3', '10', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'dispatchRange');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'isFreightCollect', '是否到付', NULL, '0', 'N', 'isfreightcollect', '3', '0', '4', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsIsFreightCollect', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'isFreightCollect');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'isPaymentCollect', '是否代收', NULL, '0', 'N', 'ispaymentcollect', '3', '0', '5', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsIsPaymentCollect', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'isPaymentCollect');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'paymentCollectLimit', '代收额度', NULL, '0', 'N', 'paymentcollectlimit', '10', '2', '6', '10', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'paymentCollectLimit');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_branchsetting', 'stowageRights', '配载权限', NULL, '0', 'N', 'stowagerights', '3', '0', '7', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsStowageRights', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'stowageRights');
/*网点参数配置、租户ID为43的数据*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_branchsetting', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '10', '0', '1', '10', NULL, '0', '1', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_branchsetting', 'branchCode', '网点编号', NULL, '0', 'S', 'branchcode', '30', '0', '2', '10', NULL, '1', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, '{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetBranchFilterField\"}', NULL, NULL, NULL, 'pub_branch', NULL, NULL, NULL, NULL, '^[A-Za-z0-9]+$', '网点编号由英文字母和数字组成！', '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'branchCode');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_branchsetting', 'dispatchRange', '送货范围', NULL, '0', 'S', 'dispatchrange', '2000', '0', '3', '10', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'dispatchRange');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_branchsetting', 'isFreightCollect', '是否到付', NULL, '0', 'N', 'isfreightcollect', '3', '0', '4', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsIsFreightCollect', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'isFreightCollect');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_branchsetting', 'isPaymentCollect', '是否代收', NULL, '0', 'N', 'ispaymentcollect', '3', '0', '5', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsIsPaymentCollect', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'isPaymentCollect');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_branchsetting', 'paymentCollectLimit', '代收额度', NULL, '0', 'N', 'paymentcollectlimit', '10', '2', '6', '10', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'paymentCollectLimit');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_branchsetting', 'stowageRights', '配载权限', NULL, '0', 'N', 'stowagerights', '3', '0', '7', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsStowageRights', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'stowageRights');
/*网点参数配置、租户ID为46的数据*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_branchsetting', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '10', '0', '1', '10', NULL, '0', '1', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_branchsetting', 'branchCode', '网点编号', NULL, '0', 'S', 'branchcode', '30', '0', '2', '10', NULL, '1', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, '{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetBranchFilterField\"}', NULL, NULL, NULL, 'pub_branch', NULL, NULL, NULL, NULL, '^[A-Za-z0-9]+$', '网点编号由英文字母和数字组成！', '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'branchCode');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_branchsetting', 'dispatchRange', '送货范围', NULL, '0', 'S', 'dispatchrange', '2000', '0', '3', '10', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'dispatchRange');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_branchsetting', 'isFreightCollect', '是否到付', NULL, '0', 'N', 'isfreightcollect', '3', '0', '4', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsIsFreightCollect', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'isFreightCollect');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_branchsetting', 'isPaymentCollect', '是否代收', NULL, '0', 'N', 'ispaymentcollect', '3', '0', '5', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsIsPaymentCollect', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'isPaymentCollect');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_branchsetting', 'paymentCollectLimit', '代收额度', NULL, '0', 'N', 'paymentcollectlimit', '10', '2', '6', '10', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'paymentCollectLimit');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_branchsetting', 'stowageRights', '配载权限', NULL, '0', 'N', 'stowagerights', '3', '0', '7', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsStowageRights', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'stowageRights');
/*网点参数配置、租户ID为47的数据*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_branchsetting', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '10', '0', '1', '10', NULL, '0', '1', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_branchsetting', 'branchCode', '网点编号', NULL, '0', 'S', 'branchcode', '30', '0', '2', '10', NULL, '1', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, '{\"type\": \"DBAutoComplete\",\"onGetFilterField\":\"doGetBranchFilterField\"}', NULL, NULL, NULL, 'pub_branch', NULL, NULL, NULL, NULL, '^[A-Za-z0-9]+$', '网点编号由英文字母和数字组成！', '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'branchCode');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_branchsetting', 'dispatchRange', '送货范围', NULL, '0', 'S', 'dispatchrange', '2000', '0', '3', '10', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'dispatchRange');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_branchsetting', 'isFreightCollect', '是否到付', NULL, '0', 'N', 'isfreightcollect', '3', '0', '4', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsIsFreightCollect', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'isFreightCollect');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_branchsetting', 'isPaymentCollect', '是否代收', NULL, '0', 'N', 'ispaymentcollect', '3', '0', '5', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsIsPaymentCollect', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'isPaymentCollect');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_branchsetting', 'paymentCollectLimit', '代收额度', NULL, '0', 'N', 'paymentcollectlimit', '10', '2', '6', '10', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'paymentCollectLimit');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_branchsetting', 'stowageRights', '配载权限', NULL, '0', 'N', 'stowagerights', '3', '0', '7', '10', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsStowageRights', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'stowageRights');
/*租户参数配置、租户ID为0的数据*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '10', '0', '1', '10', NULL, '0', '1', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'scanChildBillType', '子单扫描设置', NULL, '0', 'N', 'scanchildbilltype', '3', '0', '3', '10', '子单扫描设置#可选值：0- 无需扫描子单；1-需扫描子单', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsScanChildBillType', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'asChildBill', '主单是否作为子单', NULL, '0', 'N', 'aschildbill', '3', '0', '2', '10', 'asChildBill#主单作为子单#可选值：1-是； 0-否。   是表示子单数比件数少1.', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsAsChildBill', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'goodsArrivalType', '先到货确认', NULL, '0', 'N', 'goodsarrivaltype', '3', '0', '4', '10', '先到货确认#可选值： 0- 不需要； 1- 需要# 即是否先到车确认，再到货确认', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsGoodsArrivalType', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'ruleVersion', '运单规则版本号', NULL, '0', 'N', 'ruleversion', '3', '0', '13', '10', '运单规则版本号', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'expressTraceUrl', '快件跟踪地址', NULL, '0', 'S', 'expresstraceurl', '200', '0', '14', '10', '快件跟踪web service地址', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'manageDevice', '设备管理状态', NULL, '0', 'N', 'managedevice', '3', '0', '15', '10', '设备管理状态：1启用 0禁用', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsManageDevice', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'appVersion', 'App版本信息', NULL, '0', 'N', 'appversion', '3', '0', '16', '10', 'App版本信息', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'interfaceType', '接口类型', NULL, '0', 'S', 'interfacetype', '3', '0', '17', '10', '接口类型', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'pub_tenantsetting', 'appLink', 'App升级版本地址', NULL, '0', 'S', 'applink', '200', '0', '18', '10', 'App升级版本地址', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
/*租户参数配置、租户ID为43的数据*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_tenantsetting', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '10', '0', '1', '10', NULL, '0', '1', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_tenantsetting', 'scanChildBillType', '子单扫描设置', NULL, '0', 'N', 'scanchildbilltype', '3', '0', '3', '10', '子单扫描设置#可选值：0- 无需扫描子单；1-需扫描子单', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsScanChildBillType', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_tenantsetting', 'asChildBill', '主单是否作为子单', NULL, '0', 'N', 'aschildbill', '3', '0', '2', '10', 'asChildBill#主单作为子单#可选值：1-是； 0-否。   是表示子单数比件数少1.', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsAsChildBill', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_tenantsetting', 'goodsArrivalType', '先到货确认', NULL, '0', 'N', 'goodsarrivaltype', '3', '0', '4', '10', '先到货确认#可选值： 0- 不需要； 1- 需要# 即是否先到车确认，再到货确认', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsGoodsArrivalType', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_tenantsetting', 'ruleVersion', '运单规则版本号', NULL, '0', 'N', 'ruleversion', '3', '0', '13', '10', '运单规则版本号', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_tenantsetting', 'expressTraceUrl', '快件跟踪地址', NULL, '0', 'S', 'expresstraceurl', '200', '0', '14', '10', '快件跟踪web service地址', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_tenantsetting', 'manageDevice', '设备管理状态', NULL, '0', 'N', 'managedevice', '3', '0', '15', '10', '设备管理状态：1启用 0禁用', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsManageDevice', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_tenantsetting', 'appVersion', 'App版本信息', NULL, '0', 'N', 'appversion', '3', '0', '16', '10', 'App版本信息', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_tenantsetting', 'interfaceType', '接口类型', NULL, '0', 'S', 'interfacetype', '3', '0', '17', '10', '接口类型', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('43', 'pub_tenantsetting', 'appLink', 'App升级版本地址', NULL, '0', 'S', 'applink', '200', '0', '18', '10', 'App升级版本地址', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
/*租户参数配置、租户ID为46的数据*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_tenantsetting', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '10', '0', '1', '10', NULL, '0', '1', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_tenantsetting', 'scanChildBillType', '子单扫描设置', NULL, '0', 'N', 'scanchildbilltype', '3', '0', '3', '10', '子单扫描设置#可选值：0- 无需扫描子单；1-需扫描子单', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsScanChildBillType', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_tenantsetting', 'asChildBill', '主单是否作为子单', NULL, '0', 'N', 'aschildbill', '3', '0', '2', '10', 'asChildBill#主单作为子单#可选值：1-是； 0-否。   是表示子单数比件数少1.', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsAsChildBill', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_tenantsetting', 'goodsArrivalType', '先到货确认', NULL, '0', 'N', 'goodsarrivaltype', '3', '0', '4', '10', '先到货确认#可选值： 0- 不需要； 1- 需要# 即是否先到车确认，再到货确认', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsGoodsArrivalType', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_tenantsetting', 'ruleVersion', '运单规则版本号', NULL, '0', 'N', 'ruleversion', '3', '0', '13', '10', '运单规则版本号', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_tenantsetting', 'expressTraceUrl', '快件跟踪地址', NULL, '0', 'S', 'expresstraceurl', '200', '0', '14', '10', '快件跟踪web service地址', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_tenantsetting', 'manageDevice', '设备管理状态', NULL, '0', 'N', 'managedevice', '3', '0', '15', '10', '设备管理状态：1启用 0禁用', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsManageDevice', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_tenantsetting', 'appVersion', 'App版本信息', NULL, '0', 'N', 'appversion', '3', '0', '16', '10', 'App版本信息', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_tenantsetting', 'interfaceType', '接口类型', NULL, '0', 'S', 'interfacetype', '3', '0', '17', '10', '接口类型', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('46', 'pub_tenantsetting', 'appLink', 'App升级版本地址', NULL, '0', 'S', 'applink', '200', '0', '18', '10', 'App升级版本地址', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
/*租户参数配置、租户ID为47的数据*/
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_tenantsetting', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '10', '0', '1', '10', NULL, '0', '1', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_tenantsetting', 'scanChildBillType', '子单扫描设置', NULL, '0', 'N', 'scanchildbilltype', '3', '0', '3', '10', '子单扫描设置#可选值：0- 无需扫描子单；1-需扫描子单', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsScanChildBillType', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_tenantsetting', 'asChildBill', '主单是否作为子单', NULL, '0', 'N', 'aschildbill', '3', '0', '2', '10', 'asChildBill#主单作为子单#可选值：1-是； 0-否。   是表示子单数比件数少1.', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsAsChildBill', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_tenantsetting', 'goodsArrivalType', '先到货确认', NULL, '0', 'N', 'goodsarrivaltype', '3', '0', '4', '10', '先到货确认#可选值： 0- 不需要； 1- 需要# 即是否先到车确认，再到货确认', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsGoodsArrivalType', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_tenantsetting', 'ruleVersion', '运单规则版本号', NULL, '0', 'N', 'ruleversion', '3', '0', '13', '10', '运单规则版本号', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_tenantsetting', 'expressTraceUrl', '快件跟踪地址', NULL, '0', 'S', 'expresstraceurl', '200', '0', '14', '10', '快件跟踪web service地址', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_tenantsetting', 'manageDevice', '设备管理状态', NULL, '0', 'N', 'managedevice', '3', '0', '15', '10', '设备管理状态：1启用 0禁用', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DBSelect', NULL, NULL, '_blank', 'dsManageDevice', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_tenantsetting', 'appVersion', 'App版本信息', NULL, '0', 'N', 'appversion', '3', '0', '16', '10', 'App版本信息', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_tenantsetting', 'interfaceType', '接口类型', NULL, '0', 'S', 'interfacetype', '3', '0', '17', '10', '接口类型', NULL, NULL, NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('47', 'pub_tenantsetting', 'appLink', 'App升级版本地址', NULL, '0', 'S', 'applink', '200', '0', '18', '10', 'App升级版本地址', NULL, '1', NULL, '0', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);


/*网点参数配置表动作数据*/
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pub_branchsetting','edit','网点参数配置修改','网点参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pub_branchsetting','query','网点参数配置查询','网点参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pub_branchsetting','edit','网点参数配置修改','网点参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pub_branchsetting','query','网点参数配置查询','网点参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pub_branchsetting','edit','网点参数配置修改','网点参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pub_branchsetting','query','网点参数配置查询','网点参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pub_branchsetting','edit','网点参数配置修改','网点参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pub_branchsetting','query','网点参数配置查询','网点参数配置管理');


/*租户参数配置表动作数据*/
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pub_tenantsetting','edit','租户参数配置修改','租户参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pub_tenantsetting','query','租户参数配置查询','租户参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pub_tenantsetting','edit','租户参数配置修改','租户参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pub_tenantsetting','query','租户参数配置查询','租户参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pub_tenantsetting','edit','租户参数配置修改','租户参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pub_tenantsetting','query','租户参数配置查询','租户参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pub_tenantsetting','edit','租户参数配置修改','租户参数配置管理');
insert  into `cl_tms`.`bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pub_tenantsetting','query','租户参数配置查询','租户参数配置管理');


/*网点参数配置表及租户参数配置表权限数据*/
/*租户ID为0的数据*/
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pub_branchsetting','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pub_branchsetting','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pub_tenantsetting','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,'0','pub_tenantsetting','query',1);
/*租户ID为43的数据*/
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pub_branchsetting','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pub_branchsetting','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pub_tenantsetting','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pub_tenantsetting','query',1);
/*租户ID为46的数据*/
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pub_branchsetting','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pub_branchsetting','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pub_tenantsetting','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pub_tenantsetting','query',1);
/*租户ID为47的数据*/
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pub_branchsetting','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pub_branchsetting','query',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pub_tenantsetting','edit',1);
insert  into `cl_tms`.`auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pub_tenantsetting','query',1);


/*将网点业务配置表及租户业务配置表加入客户端缓存中*/
INSERT INTO `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) VALUES ('0', 'pub_branchsetting', 'B', NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) VALUES ('0', 'pub_tenantsetting', 'B', NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) VALUES ('43', 'pub_branchsetting', 'B', NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) VALUES ('43', 'pub_tenantsetting', 'B', NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) VALUES ('46', 'pub_branchsetting', 'B', NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) VALUES ('46', 'pub_tenantsetting', 'B', NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) VALUES ('47', 'pub_branchsetting', 'B', NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_cacheconfig` (`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) VALUES ('47', 'pub_tenantsetting', 'B', NULL, NULL, NULL);
INSERT INTO `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) VALUES ('0', 'pub_branchsetting', '1');
INSERT INTO `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) VALUES ('0', 'pub_tenantsetting', '1');
INSERT INTO `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) VALUES ('43', 'pub_branchsetting', '1');
INSERT INTO `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) VALUES ('43', 'pub_tenantsetting', '1');
INSERT INTO `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) VALUES ('46', 'pub_branchsetting', '1');
INSERT INTO `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) VALUES ('46', 'pub_tenantsetting', '1');
INSERT INTO `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) VALUES ('47', 'pub_branchsetting', '1');
INSERT INTO `cl_tms`.`bo_changeversion` (`tenantid`, `bocode`, `version`) VALUES ('47', 'pub_tenantsetting', '1');

-- ----------------SQL END----------------------


/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author: Jerry.chen
 * Date: 2015/07/17
 * Change Description: 合并分支的代码到主干，包括二期新功能开发 - 无SQL脚本
*/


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

INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displaywidth`, `remark`) VALUES (43, 'st_signfor', 'tenantId', '租户ID', 'N', 'tenantid', 11, 10, 'tenantid');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displaywidth`, `remark`) VALUES (43, 'st_signfor', 'wayBillNo', '运单编号', 'S', 'waybillno', 30, 10, 'waybillno');

INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displaywidth`, `remark`) VALUES (46, 'st_signfor', 'tenantId', '租户ID', 'N', 'tenantid', 11, 10, 'tenantid');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displaywidth`, `remark`) VALUES (46, 'st_signfor', 'wayBillNo', '运单编号', 'S', 'waybillno', 30, 10, 'waybillno');

INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displaywidth`, `remark`) VALUES (47, 'st_signfor', 'tenantId', '租户ID', 'N', 'tenantid', 11, 10, 'tenantid');
INSERT INTO `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displaywidth`, `remark`) VALUES (47, 'st_signfor', 'wayBillNo', '运单编号', 'S', 'waybillno', 30, 10, 'waybillno');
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
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pub_user','resetpwd','用户密码重置','用户定义（网点）');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pub_user','resetpwd','用户密码重置','用户定义（网点）');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pub_user','resetpwd','用户密码重置','用户定义（网点）');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (0,'pub_user_customer','resetpwd','用户密码重置','外部用户定义（网点）');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (43,'pub_user_customer','resetpwd','用户密码重置','外部用户定义（网点）');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (46,'pub_user_customer','resetpwd','用户密码重置','外部用户定义（网点）');
insert  into `bo_bizaction`(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`) values (47,'pub_user_customer','resetpwd','用户密码重置','外部用户定义（网点）');
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,(select userid from `cl_tms`.`pub_user` where tenantid=0 and usercode='admin'),'pub_user','resetpwd',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,(select userid from `cl_tms`.`pub_user` where tenantid=0 and usercode='admin'),'pub_user_customer','resetpwd',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pub_user','resetpwd',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'pub_user_customer','resetpwd',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pub_user','resetpwd',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'pub_user_customer','resetpwd',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pub_user','resetpwd',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'pub_user_customer','resetpwd',1);
-- --------------Sql -----end-------------------------


/*
网点维护：1）币种取消必填；  2）“是否财...”、“代收金额...”需显示完整
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_branch' AND `fieldcode`='currencyId';
  ALTER TABLE `cl_tms`.`pub_branch`   
  MODIFY `currencyid` VARCHAR(11) NULL   COMMENT 'currencyId#币种id#源自中心币种表';

UPDATE `cl_tms`.`bo_bizfieldmeta` SET `fieldname`='财务中心' WHERE  `bocode`='pub_branch' AND `fieldcode`='isSettlementCenter';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `fieldname`='代收额度' WHERE  `bocode`='pub_branch' AND `fieldcode`='paymentCollectLimit';

-------------------------------------------------------------------------------------------------------------------------------
/*
员工：性别、员工类型、职位、所属部门、手机 取消必填
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_staff' AND `fieldcode`='sex';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_staff' AND `fieldcode`='staffTypeId' AND `fieldtype`='1';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_staff' AND `fieldcode`='positionId';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_staff' AND `fieldcode`='deptId';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_staff' AND `fieldcode`='mobile';

----------------------------------------------------------------------------------------------------------------------------------
/*
用户定义：新增用户“是否启用”需默认为“启用”
*/
UPDATE bo_bizfieldmeta SET defaultvalue = 1 WHERE bocode = 'pub_user' AND fieldcode = 'isEnabled';
----------------------------------------------------------------------------------------------------------------------
/*
职位管理：1）新增职位时，“状态”需默认为“有效”；2）部门取消必填
*/
UPDATE bo_bizfieldmeta SET defaultvalue = 1 WHERE bocode = 'pub_position' AND fieldcode = 'state';

/*
客户：结算周期、结算类型 取消必填
*/
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_customer' AND `fieldcode`='settlementPeriod';
UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_customer' AND `fieldcode`='settlementTypeId';

------------------------------------------------------------------------------------------------------------------------------------
/*
车辆供应商：联系电话 取消必填
*/

UPDATE `cl_tms`.`bo_bizfieldmeta` SET `required`='0' WHERE  `bocode`='pub_customer' AND `fieldcode`='settlementTypeId';

------------------------------------------------------------------------------------------------------------------------


/* 
 * Feature ID: 581
 * Bugzilla ID: N/A
 * Author: Lmiky Lin
 * Date: 2015/07/17
 * Change Description:修正“运单录入”提交失败提示框的图标显示错误问题
*/
-- ----------------无SQL---------------------


/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author:Terry.Zhong
 * Date: 2015/07/17
 * Change Description:
 * 1,租户设置及单据设置权限初始化脚本
 * SQL： --------Sql---start ------------ 
*/
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,(select userid from `cl_tms`.`pub_user` where tenantid=0 and usercode='admin'),'billsset_menu','billsset_edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,(select userid from `cl_tms`.`pub_user` where tenantid=0 and usercode='admin'),'billsset_menu','billsset_query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (0,1,(select userid from `cl_tms`.`pub_user` where tenantid=0 and usercode='admin'),'tenantset_menu','tenantset_edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'billsset_menu','billsset_edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'billsset_menu','billsset_query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (43,1,(select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'),'tenantset_menu','tenantset_edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'billsset_menu','billsset_edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'billsset_menu','billsset_query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (46,1,(select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'),'tenantset_menu','tenantset_edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'billsset_menu','billsset_edit',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'billsset_menu','billsset_query',1);
insert  into `auth_permission`(`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`) values (47,1,(select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'),'tenantset_menu','tenantset_edit',1);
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
 
/* 
 * Feature ID: 581
 * Bugzilla ID: N/A
 * Author: Lmiky Lin
 * Date: 2015/07/21
 * Description: 修改“TMS系统新开通租户的基础资料初始化”的mapper文件SQL语句  -- 无SQL
*/


/* 
 * Feature ID: N/A
 * Bugzilla ID: N/A
 * Author: Lmiky Lin
 * Date: 2015/07/21
 * Description: 代码优化：“用户授权”的权限列表顺序保持跟菜单顺序一致  -- 无SQL
*/

/* 
 * Feature ID: 580
 * Bugzilla ID: N/A
 * Author: Lmiky Lin
 * Date: 2015/07/21
 * Description: 
 * 修改“PAD管理”：
 * 1.修正“租户授权”无法勾选权限的问题
 * 2.“用户授权”将给租户授权改为给用户授权（目前页面存在以下问题：同时修改两条数据，在提交完成之后，页面两条不同记录的数据显示成一样了）
 * -- 无SQL
*/