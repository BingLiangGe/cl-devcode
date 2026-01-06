USE `cl_paas`;



-- 插入产品
insert into cl_paas.sys_product(productcode,shortcode,productname,remark)
values('BOSS','BOSS','BOSS','b-logo');


-- 配置服务支持相关权限
-- 服务支持模块
INSERT INTO `cl_paas`.`bo_bizmodule` (`tenantid`, `productcode`, `moduleid`, `modulecode`, `modulename`, `parentmoduleid`) VALUES (0, 'BOSS', '2', '2', '服务支持', 0);

-- 对应具体页面（服务支持-服务支持A-问题录入&问题查询）
INSERT INTO `cl_paas`.`ui_menu` (menuid,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES(52014,'BOSS','服务支持',NULL,NULL,NULL,NULL,NULL,NULL,'11','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '服务支持') temp) WHERE productcode = 'BOSS' AND menuname = '服务支持';
INSERT INTO `cl_paas`.`ui_menu` (menuid,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES(52015,'BOSS','服务支持-A',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '服务支持') temp),NULL,NULL,NULL,NULL,NULL,'0','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` =(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '服务支持-A') temp) WHERE productcode = 'BOSS' AND menuname = '服务支持-A';
INSERT INTO `cl_paas`.`ui_menu` (menuid,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES(52016,'BOSS','问题查询',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '服务支持-A') temp),NULL,'/boss/view/problemfeedback/problem.html',NULL,'b_problem_query','','1','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '问题查询') temp) WHERE productcode = 'BOSS' AND menuname = '问题查询';
INSERT INTO `cl_paas`.`ui_menu` (menuid,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES(52017,'BOSS','问题录入',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '服务支持-A') temp),NULL,'/boss/view/problemfeedback/problemadd.html',NULL,'b_problem_feedback','','1','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '问题录入') temp) WHERE productcode = 'BOSS' AND menuname = '问题录入';

-- 问题录入页面
INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`) VALUES (0, 'BOSS', 'b_problem_feedback', '问题录入', 2, 'questionid', 'boss', 'problem_register', 'questionid', 'questionid');
INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (0, 'BOSS', 'b_problem_feedback', 'edit', '问题录入', '问题录入');
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'b_problem_feedback', 'edit');

-- 问题查询页面
INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`) VALUES (0, 'BOSS', 'b_problem_query', '问题查询', 2, 'questionid', 'boss', 'problem_register', 'questionid', 'questionid');
INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (0, 'BOSS', 'b_problem_query', 'query', '问题查询', '问题查询');
INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (0, 'BOSS', 'b_problem_query', 'edit', '问题编辑', '问题编辑');
INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (0, 'BOSS', 'b_problem_query', 'handle', '问题处理', '问题处理');
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'b_problem_query', 'query');
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'b_problem_query', 'edit');
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'b_problem_query', 'handle');



 -- 在线消息模块
 INSERT INTO `cl_paas`.`bo_bizmodule` (`tenantid`, `productcode`, `moduleid`, `modulecode`, `modulename`, `parentmoduleid`) VALUES (0, 'BOSS', '3', '3', '在线消息', 0);
 
 -- 群发消息 业务对象,业务动作，权限
 INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`) VALUES (0, 'BOSS', 'b_onlinemessage_sender', '消息群发', 3, 'msgid', 'boss', 'info_msgpublish', 'msgid', 'msgid');
 INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (0, 'BOSS', 'b_onlinemessage_sender', 'sender', '群发消息', '群发消息');
 INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0' , 'BOSS', 'b_onlinemessage_sender', 'sender');

-- 消息查询 业务对象,业务动作,权限
 INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`)VALUES (0, 'BOSS', 'b_onlinemessage_query', '消息查询', 3, 'msgdetailid', 'boss', 'info_msgpublishreceiver', 'msgdetailid', 'msgdetailid');
 INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`)  VALUES (0, 'BOSS', 'b_onlinemessage_query', 'query', '消息查询', '消息查询');
 INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'b_onlinemessage_query', 'query');

-- 在线消息模块菜单
INSERT INTO `cl_paas`.`ui_menu` (menuid,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES(52018,'BOSS','在线消息',NULL,NULL,NULL,'b-logo',NULL,NULL,'0','1','0');
INSERT INTO `cl_paas`.`ui_menu` (menuid,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES(52019,'BOSS','在线消息A',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '在线消息') temp),NULL,NULL,'b-logo',NULL,NULL,'0','1','0');	
-- 消息群发子菜单
INSERT INTO `cl_paas`.`ui_menu` (menuid,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES(52020,'BOSS','消息群发',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '在线消息A') temp),NULL,'/boss/view/onlinemessage/bulkmessaging.html','b-logo',NULL,NULL,'0','1','0');
-- 消息查询子菜单
INSERT INTO `cl_paas`.`ui_menu` (menuid,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES(52021,'BOSS','消息查询',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '在线消息A') temp ),NULL,'/boss/view/onlinemessage/bulkmessagingquery.html','b-logo',NULL,NULL,'0','1','0');





-- 租户管理修改的相关设置
INSERT INTO `cl_paas`.`ui_menu` (menuid,`productcode`, `menucode`, `menuname`, `remark`) VALUES (99998,'BOSS', '7', '租户', '租户'); 
INSERT INTO `cl_paas`.`ui_menu` (menuid,`productcode`, `menucode`, `menuname`, `parentmenuid`, `remark`) VALUES (99999,'BOSS', '8', '租户A', 7, '租户A'); 

-- UPDATE `cl_paas`.`ui_menu` SET `productcode`='BOSS', `parentmenuid`=8 WHERE `menuid`=14; 

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'sys_tenant', 'edit'); 
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'sys_tenant', 'query'); 


UPDATE `cl_paas`.`bo_bizobjectmeta` SET `productcode`='BOSS' WHERE `tenantid`=0 AND `bocode`='sys_tenant'; 
UPDATE `cl_paas`.`bo_bizaction` SET `productcode`='BOSS' WHERE `tenantid`=0 AND `bocode`='sys_tenant' AND `actioncode`='edit'; 
UPDATE `cl_paas`.`bo_bizaction` SET `productcode`='BOSS' WHERE `tenantid`=0 AND `bocode`='sys_tenant' AND `actioncode`='query';




-- 由于服务支持moduleid与之前基础资料相同，修改即可
UPDATE `cl_paas`.`bo_bizmodule` SET `moduleid` = '23' , `modulecode` = '23' WHERE `moduleid` = '3' AND `productcode` = 'BOSS';
UPDATE `cl_paas`.`bo_bizmodule` SET `moduleid` = '22' , `modulecode` = '22' WHERE `moduleid` = '2' AND `productcode` = 'BOSS';

UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid` = '22' WHERE `tenantid` = '0' AND `bocode` = 'b_problem_query'; 
UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid` = '22' WHERE `tenantid` = '0' AND `bocode` = 'b_problem_feedback'; 
UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid` = '23' WHERE `tenantid` = '0' AND `bocode` = 'b_onlinemessage_query'; 
UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid` = '23' WHERE `tenantid` = '0' AND `bocode` = 'b_onlinemessage_sender'; 




-- 修改问题查询页面
UPDATE `cl_paas`.`ui_menu` SET url = '/boss/view/problemfeedback/problemquery.html' WHERE productcode = 'BOSS' AND menuname = '问题查询';

-- 新增问题处理页面
INSERT INTO `cl_paas`.`ui_menu` (`menuid`, `productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES((SELECT temp.tempmenuid FROM (SELECT (MAX(menuid) + 1) tempmenuid FROM ui_menu WHERE productcode = 'BOSS') temp), 'BOSS','问题处理',(SELECT temp2.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '服务支持-A') temp2),NULL,'/boss/view/problemfeedback/problemhandle.html',NULL,'b_problem_handle','','1','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '问题处理') temp) WHERE productcode = 'BOSS' AND menuname = '问题处理';

-- 问题处理页面权限
INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`) VALUES (0, 'BOSS', 'b_problem_handle', '问题处理', 22, 'questionid', 'boss', 'problem_register', 'questionid', 'questionid');
 
INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (0, 'BOSS', 'b_problem_handle', 'query', '问题查询', '问题查询');
INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (0, 'BOSS', 'b_problem_handle', 'handle', '问题处理', '问题处理');
INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (0, 'BOSS', 'b_problem_handle', 'check', '问题处理详情', '问题处理详情');

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'b_problem_handle', 'query');
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'b_problem_handle', 'handle');
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'b_problem_handle', 'check');

-- 去掉原来问题查询页面的处理权限
DELETE FROM `cl_paas`.`bo_bizaction` WHERE `productcode` = 'BOSS' AND `bocode` = 'b_problem_query' AND `actioncode` = 'handle' AND `actionname` = '问题处理' AND `remark` = '问题处理';
DELETE FROM `cl_paas`.`auth_permission` WHERE  `productcode` = 'BOSS' AND `bocode` = 'b_problem_query' AND `actioncode` = 'handle';




-- 更正服务支持二级菜单名
UPDATE cl_paas.ui_menu SET menuname = '服务支持A' WHERE productcode = 'BOSS' AND menuname = '服务支持-A';
-- 删除原来boss多余无用的菜单
DELETE FROM cl_paas.ui_menu WHERE productcode = 'BOSS' AND menuname IN ('租户', '租户A');

-- 服务支持模块
-- INSERT INTO `cl_paas`.`bo_bizmodule` (`tenantid`, `productcode`, `moduleid`, `modulecode`, `modulename`, `parentmoduleid`) VALUES (0, 'BOSS', '24', '24', '租户管理', 0);

-- 新增boss重置用户密码页面
INSERT INTO `cl_paas`.`ui_menu` (`menuid`, `productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES((SELECT temp.tempmenuid FROM (SELECT (MAX(menuid) + 1) tempmenuid FROM ui_menu WHERE productcode = 'BOSS') temp), 'BOSS','租户管理',NULL,NULL,NULL,'租户管理',NULL,NULL,'1','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '租户管理' and menucode is null) temp) WHERE productcode = 'BOSS' AND menuname = '租户管理';
INSERT INTO `cl_paas`.`ui_menu` (`menuid`, `productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES((SELECT temp.tempmenuid FROM (SELECT (MAX(menuid) + 1) tempmenuid FROM ui_menu WHERE productcode = 'BOSS' and url is null) temp), 'BOSS','租户管理A',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '租户管理') temp),NULL,NULL,'租户管理A',NULL,NULL,'0','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '租户管理A') temp) WHERE productcode = 'BOSS' AND menuname = '租户管理A';
INSERT INTO `cl_paas`.`ui_menu` (`menuid`, `productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES((SELECT temp.tempmenuid FROM (SELECT (MAX(menuid) + 1) tempmenuid FROM ui_menu WHERE productcode = 'BOSS' and url is null) temp), 'BOSS','重置用户密码',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '租户管理A') temp),NULL,'/boss/view/resetpwd/resetpwd.html','重置用户密码','b_user_resetpwd','','1','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '重置用户密码') temp) WHERE productcode = 'BOSS' AND menuname = '重置用户密码';

-- 添加boss的重置用户密码权限
INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`) VALUES (0, 'BOSS', 'b_user_resetpwd', '重置用户密码', 16, 'userid', 'paas', 'pub_user', 'userid', 'userid');

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (0, 'BOSS', 'b_user_resetpwd', 'edit', '重置用户密码', '重置用户密码');

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'b_user_resetpwd', 'edit');


-- #######################################################################################################
-- 将租户管理页面移到租户管理模块下面
UPDATE `cl_paas`.ui_menu SET parentmenuid = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '租户管理A' AND url IS NULL) temp) WHERE productcode = 'paas' AND menuname = '租户管理' AND url IS NOT NULL;

-- 将租户管理页面所属模块从paas移到boss
UPDATE `cl_paas`.`bo_bizobjectmeta` SET moduleid = 16 WHERE `tenantid` = 0 AND `productcode` = 'BOSS' AND `bocode` = 'sys_tenant';

-- 删除paas的租户管理页面权限
DELETE FROM `cl_paas`.`bo_bizobjectmeta` WHERE `productcode` = 'paas' AND `bocode` = 'sys_tenant' AND `moduleid` = 1;
DELETE FROM `cl_paas`.`auth_permission` WHERE `productcode` = 'paas' AND `bocode` = 'sys_tenant';

-- 菜单表租户管理页面的所属产品更改
UPDATE `cl_paas`.ui_menu SET productcode = 'BOSS' WHERE productcode = 'paas' AND menuname = '租户管理';

-- 将租户管理页面名改为租户维护
UPDATE `cl_paas`.ui_menu SET menuname = '租户维护' WHERE productcode = 'boss' AND menuname = '租户管理' AND url IS NOT NULL;

-- 将相关表里的"租户管理"改为"租户维护"
UPDATE `cl_paas`.`bo_bizobjectmeta` SET boname = '租户维护' WHERE  productcode = 'boss' AND boname = '租户管理';
UPDATE `cl_paas`.`bo_bizaction` SET remark = '租户维护' WHERE productcode = 'BOSS' AND bocode = 'sys_tenant';


-- #######################################################################################################

#租户统计页面
INSERT INTO `cl_paas`.`ui_menu` (`menuid`, `productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES((SELECT temp.tempmenuid FROM (SELECT (MAX(menuid) + 1) tempmenuid FROM ui_menu WHERE productcode = 'BOSS') temp), 'BOSS','租户统计',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '租户管理A') temp),NULL,'../tenant/tenantstatistics.html','租户统计','b_tenant_statistics','','1','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '租户统计') temp) WHERE productcode = 'BOSS' AND menuname = '租户统计';

 #租户统计 业务对象,业务动作，权限
INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `datasource`, `dbtable`, `autoincfield`, `dbpk`) VALUES (0, 'BOSS', 'b_tenant_statistics', '租户统计', 16, 'tenantid', 'paas', 'sys_tenant', 'tenantid', 'tenantid');

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES (0, 'BOSS', 'b_tenant_statistics', 'statistics', '租户统计', '租户统计');

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'b_tenant_statistics', 'statistics');



-- #######################################################################################################
#系统登录日志数据库脚本

#bo_bizfieldmeta
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'BOSS', 'b_log_loginlog', 'clientIp', NULL, '客户端IP', NULL, '0', 'S', 'clientip', '30', '0', '5', '10', NULL, '0', '1', '1', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '1', '0', NULL, '0', NULL, NULL, NULL, 'clientIp');
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'BOSS', 'b_log_loginlog', 'logId', NULL, '日志ID', NULL, '0', 'N', 'logid', '11', '0', '0', '10', NULL, '1', '1', '1', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, NULL, 'DBText', NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '1', NULL, NULL, NULL, NULL, NULL, NULL, 'logId');
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'BOSS', 'b_log_loginlog', 'loginTime', NULL, '登录时间', NULL, '0', 'D', 'logintime', '20', '0', '3', '10', NULL, NULL, '1', '1', NULL, '1', NULL, NULL, NULL, NULL, '0', '0', NULL, NULL, 'DBDatePicker', NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '1', '0', NULL, '0', NULL, NULL, NULL, 'loginTime');
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'BOSS', 'b_log_loginlog', 'logoutTime', NULL, '退出时间', NULL, '0', 'D', 'logouttime', '20', '0', '4', '10', NULL, NULL, '0', '1', NULL, '1', NULL, NULL, NULL, NULL, '0', '0', NULL, NULL, 'DBDatePicker', NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'logoutTime');
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'BOSS', 'b_log_loginlog', 'productCode', NULL, '产品编码', NULL, '0', 'S', 'productcode', '30', '0', '2', '10', NULL, '0', '1', '1', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '1', '0', NULL, '0', NULL, NULL, NULL, 'productCode');
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'BOSS', 'b_log_loginlog', 'tenantId', NULL, '租户ID ', NULL, '0', 'N', 'tenantid', '10', '0', '0', '0', NULL, '0', '1', '1', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '1', '0', NULL, '0', NULL, NULL, NULL, 'tenantId');
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'BOSS', 'b_log_loginlog', 'token', NULL, '会话令牌', NULL, '0', 'S', 'token', '64', '0', '0', '10', NULL, '0', '1', '1', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '1', '0', NULL, '0', NULL, NULL, NULL, 'token');
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'BOSS', 'b_log_loginlog', 'userCode', NULL, '用户编码', NULL, '0', 'S', 'usercode', '30', '0', '0', '10', NULL, '0', '1', '1', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '1', '0', NULL, '0', NULL, NULL, NULL, 'userCode');
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'BOSS', 'b_log_loginlog', 'userId', NULL, '用户ID', NULL, '0', 'N', 'userid', '10', '0', '0', '10', NULL, '0', '1', '1', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '1', '0', NULL, '0', NULL, NULL, NULL, 'userId');
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('0', 'BOSS', 'b_log_loginlog', 'userName', NULL, '用户名', NULL, '0', 'S', 'username', '30', '0', '1', '10', NULL, '0', '1', '1', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, 'DBText', NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '1', '0', NULL, '0', NULL, NULL, 'like', 'userName');

#bo_bizobjectmeteta
INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) VALUES ('0', 'BOSS', 'b_log_loginlog', '登录日志', '1', 'logId', NULL, NULL, NULL, NULL, 'boss', NULL, 'sys_log_loginlog', NULL, NULL, NULL, 'logid', 'logid', NULL, NULL, 'logintime desc', NULL, '1', NULL, '1', NULL);

#bizaction
INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES ('0', 'BOSS', 'b_log_loginlog', 'query', '系统登录日志', '系统登录日志');

#auth_permission
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) VALUES ('0', '1', '0', 'BOSS', 'b_log_loginlog', 'query', '1');


#ui_menu
INSERT INTO `cl_paas`.`ui_menu` ( `menuid`,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, 
`actioncode`, `displayorder`, `visible`, `autoopen`) VALUES (53011,'BOSS','系统登录日志',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'PAAS' AND menuname = '系统管理C') temp),NULL,'/boss/view/syslog/sysloginlog.html','b-logo','b_log_loginlog',NULL,'29','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM  (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '系统登录日志' ) temp) WHERE productcode = 'BOSS' AND menuname = '系统登录日志';			


-- #######################################################################################################
-- 查询地区信息的file表配置
insert into cl_paas.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
select tenantid,'PAAS','view_province','areaCode',NULL,'省份编码',NULL,'1','S','areacode','30','0','1','10',NULL,NULL,NULL,NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'areaCode'
from cl_paas.sys_tenant;

insert into cl_paas.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
select tenantid,'PAAS','view_province','areaName',NULL,'城市名称',NULL,'1','S','areaname','60','0','1','10',NULL,NULL,NULL,NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'areaName'
from cl_paas.sys_tenant;

insert into cl_paas.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
select tenantid,'PAAS','view_province','parentAreaCode',NULL,'省份父编码',NULL,'1','S','parentareacode','30','0','1','10',NULL,NULL,NULL,NULL,NULL,'1',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL
from cl_paas.sys_tenant;

insert into cl_paas.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
select tenantid,'PAAS','view_province','tenantId',NULL,'租户ID',NULL,'1','N','tenantid','11','0','4','10',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL
from cl_paas.sys_tenant;

