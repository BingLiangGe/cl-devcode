USE `cl_paas`;


-- 配置服务支持相关权限
-- 服务支持模块
INSERT INTO `cl_paas`.`bo_bizmodule` (`tenantid`, `productcode`, `moduleid`, `modulecode`, `modulename`, `parentmoduleid`) VALUES (0, 'BOSS', '2', '2', '服务支持', 0);

-- 对应具体页面（服务支持-服务支持A-问题录入&问题查询）
INSERT INTO `cl_paas`.`ui_menu` (`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('BOSS','服务支持',NULL,NULL,NULL,NULL,NULL,NULL,'11','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '服务支持') temp) WHERE productcode = 'BOSS' AND menuname = '服务支持';
INSERT INTO `cl_paas`.`ui_menu` (`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('BOSS','服务支持-A',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '服务支持') temp),NULL,NULL,NULL,NULL,NULL,'0','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '服务支持-A') temp) WHERE productcode = 'BOSS' AND menuname = '服务支持-A';
INSERT INTO `cl_paas`.`ui_menu` (`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('BOSS','问题查询',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '服务支持-A') temp),NULL,'/boss/view/problemfeedback/problem.html',NULL,'b_problem_query','','1','1','0');
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '问题查询') temp) WHERE productcode = 'BOSS' AND menuname = '问题查询';
INSERT INTO `cl_paas`.`ui_menu` (`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('BOSS','问题录入',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '服务支持-A') temp),NULL,'/boss/view/problemfeedback/problemadd.html',NULL,'b_problem_feedback','','1','1','0');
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
INSERT INTO `cl_paas`.`ui_menu` ( `productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('BOSS','在线消息',NULL,NULL,NULL,'b-logo',NULL,NULL,'0','1','0');
INSERT INTO `cl_paas`.`ui_menu` ( `productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('BOSS','在线消息A',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '在线消息') temp),NULL,NULL,'b-logo',NULL,NULL,'0','1','0');	
-- 消息群发子菜单
INSERT INTO `cl_paas`.`ui_menu` ( `productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('BOSS','消息群发',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '在线消息A') temp),NULL,'/boss/view/onlinemessage/bulkmessaging.html','b-logo',NULL,NULL,'0','1','0');
-- 消息查询子菜单
INSERT INTO `cl_paas`.`ui_menu` ( `productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('BOSS','消息查询',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '在线消息A') temp ),NULL,'/boss/view/onlinemessage/bulkmessagingquery.html','b-logo',NULL,NULL,'0','1','0');





-- 租户管理修改的相关设置
INSERT INTO `cl_paas`.`ui_menu` (`productcode`, `menucode`, `menuname`, `remark`) VALUES ('BOSS', '7', '租户', '租户'); 
UPDATE `cl_paas`.`ui_menu` SET `menucode` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '租户') temp) WHERE productcode = 'BOSS' AND menuname = '租户'; 

INSERT INTO `cl_paas`.`ui_menu` (`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('BOSS','租户A',(SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '租户') temp),NULL,NULL,NULL,NULL,NULL,'0','1','0'); 

UPDATE `cl_paas`.`ui_menu` SET `productcode`='BOSS',`parentmenuid` = (SELECT temp.menuid FROM (SELECT * FROM ui_menu WHERE productcode = 'BOSS' AND menuname = '租户A') temp) WHERE productcode = 'BOSS' AND menuname = '租户管理'; 

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'sys_tenant', 'edit'); 
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`) VALUES (0, 1, '0', 'BOSS', 'sys_tenant', 'query'); 


UPDATE `cl_paas`.`bo_bizobjectmeta` SET `productcode`='BOSS' WHERE `tenantid`=0 AND `bocode`='sys_tenant'; 
UPDATE `cl_paas`.`bo_bizaction` SET `productcode`='BOSS' WHERE `tenantid`=0 AND `bocode`='sys_tenant' AND `actioncode`='edit'; 
UPDATE `cl_paas`.`bo_bizaction` SET `productcode`='BOSS' WHERE `tenantid`=0 AND `bocode`='sys_tenant' AND `actioncode`='query';
