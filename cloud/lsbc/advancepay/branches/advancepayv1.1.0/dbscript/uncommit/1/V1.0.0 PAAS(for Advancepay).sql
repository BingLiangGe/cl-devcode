
use cl_paas;

-- ############################################业务对象#######################################################
	-- 货款预付款账户管理---- 业务对象
	DELETE FROM cl_paas.bo_bizobjectmeta WHERE bocode='ap_advanceaccount_add' AND productcode='DBMS';
	
	INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
	SELECT tenantid, 'DBMS', 'ap_advanceaccount_add', '货款预付款账户管理', '8', 'accountid', 'accountId', NULL, NULL, NULL, 'advancepay', NULL, 'fin_advanceaccount', NULL, NULL, NULL, 'accountid', 'accountid', NULL, NULL, NULL, NULL, '0', NULL, '1', NULL 
	FROM cl_paas.sys_tenant;
	
	-- 货款预付款充值 --业务对象
	DELETE FROM cl_paas.bo_bizobjectmeta WHERE bocode='ap_fin_advancerecord_recharge' AND productcode='DBMS';
	
	INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
	SELECT tenantid, 'DBMS', 'ap_fin_advancerecord_recharge', '货款预付款充值', '8', 'recordid', 'recordid', NULL, NULL, NULL, 'advancepay', NULL, 'fin_advancerecord', NULL, NULL, NULL, 'recordid', 'recordid', NULL, NULL, NULL, NULL, '0', NULL, '1', NULL 
	FROM cl_paas.sys_tenant;

	-- 货款预付款冲账 -- 业务对象
	DELETE FROM cl_paas.bo_bizobjectmeta WHERE bocode='ap_fin_advancerecord_strike_balance' AND productcode='DBMS';
	
	INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
	SELECT tenantid, 'DBMS', 'ap_fin_advancerecord_strike_balance', '货款预付款冲账', '8', 'recordId', NULL, NULL, NULL, NULL, 'advancepay', NULL, 'fin_advancerecord', NULL, NULL, NULL, 'recordid', 'recordid', NULL, NULL, NULL, NULL, '0', NULL, '1', NULL
	FROM cl_paas.sys_tenant;
	
	-- 货款预付款查询 -- 业务对象
	DELETE FROM cl_paas.bo_bizobjectmeta WHERE bocode='ap_fin_advancerecord_query' AND productcode='DBMS';
	
	INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
	SELECT tenantid, 'DBMS', 'ap_fin_advancerecord_query', '货款预付款查询', '8', 'recordId', NULL, NULL, NULL, NULL, 'advancepay', NULL, 'fin_advancerecord', NULL, NULL, NULL, 'recordid', 'recordid', NULL, NULL, NULL, NULL, '0', NULL, '1', NULL 
	FROM cl_paas.sys_tenant;
	
	
	
		-- 结算预付款账户管理---- 业务对象
	DELETE FROM cl_paas.bo_bizobjectmeta WHERE bocode='ap_js_advanceaccount_add' AND productcode='DBMS';
	
	INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
	SELECT tenantid, 'DBMS', 'ap_js_advanceaccount_add', '结算预付款账户管理', '8', 'accountid', 'accountId', NULL, NULL, NULL, 'advancepay', NULL, 'fin_advanceaccount', NULL, NULL, NULL, 'accountid', 'accountid', NULL, NULL, NULL, NULL, '0', NULL, '1', NULL 
	FROM cl_paas.sys_tenant;
	
	-- 结算预付款充值 --业务对象
	DELETE FROM cl_paas.bo_bizobjectmeta WHERE bocode='ap_js_fin_advancerecord_recharge' AND productcode='DBMS';
	
	INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
	SELECT tenantid, 'DBMS', 'ap_js_fin_advancerecord_recharge', '结算预付款充值', '8', 'recordid', 'recordid', NULL, NULL, NULL, 'advancepay', NULL, 'fin_advancerecord', NULL, NULL, NULL, 'recordid', 'recordid', NULL, NULL, NULL, NULL, '0', NULL, '1', NULL 
	FROM cl_paas.sys_tenant;

	-- 结算预付款冲账 -- 业务对象
	DELETE FROM cl_paas.bo_bizobjectmeta WHERE bocode='ap_js_fin_advancerecord_strike_balance' AND productcode='DBMS';
	
	INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
	SELECT tenantid, 'DBMS', 'ap_js_fin_advancerecord_strike_balance', '结算预付款冲账', '8', 'recordId', NULL, NULL, NULL, NULL, 'advancepay', NULL, 'fin_advancerecord', NULL, NULL, NULL, 'recordid', 'recordid', NULL, NULL, NULL, NULL, '0', NULL, '1', NULL
	FROM cl_paas.sys_tenant;
	
	-- 结算预付款查询 -- 业务对象
	DELETE FROM cl_paas.bo_bizobjectmeta WHERE bocode='ap_js_fin_advancerecord_query' AND productcode='DBMS';
	
	INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
	SELECT tenantid, 'DBMS', 'ap_js_fin_advancerecord_query', '结算预付款查询', '8', 'recordId', NULL, NULL, NULL, NULL, 'advancepay', NULL, 'fin_advancerecord', NULL, NULL, NULL, 'recordid', 'recordid', NULL, NULL, NULL, NULL, '0', NULL, '1', NULL 
	FROM cl_paas.sys_tenant;

	-- 预付款费用类型  -- 业务对象
	DELETE FROM cl_paas.bo_bizobjectmeta WHERE bocode='ap_fin_advancefeetype' AND productcode='DBMS';
	
	INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
	SELECT tenantid, 'DBMS', 'ap_fin_advancefeetype', '预付款费用类型', '8', 'accountfeetypeid', NULL, NULL, NULL, NULL, 'advancepay', NULL, 'fin_accountfeetype', NULL, NULL, NULL, 'accountfeetypeid', 'accountfeetypeid', NULL, NULL, NULL, NULL, '0', NULL, '1', NULL 
	FROM cl_paas.sys_tenant;
 
-- ##############################################################################################################


-- ############################################ 菜单 #######################################################
DELETE FROM ui_menu  WHERE menuid IN (50001,50002,50003,50004,50005,50006,53001,53002,53003,53004,53005,53006,53007) AND productcode='DBMS' ;

INSERT INTO `ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('50001','DBMS','50001','货款预付款充值','53007',NULL,'/lsbc/view/advancepay/advancerecharge.html',NULL,'ap_fin_advancerecord_recharge',NULL,'0','1','0');
INSERT INTO `ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('50002','DBMS','50002','货款预付款冲账','53007',NULL,'/lsbc/view/advancepay/advancestrikebalance.html',NULL,'ap_fin_advancerecord_strike_balance',NULL,'0','1','0');
INSERT INTO `ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('50003','DBMS','50003','货款预付款查询','53007',NULL,'/lsbc/view/advancepay/advancequery.html',NULL,'ap_fin_advancerecord_query',NULL,'0','1','0');
INSERT INTO `ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('50004','DBMS','50004','货款预付款账户管理','53007',NULL,'/lsbc/view/advancepay/advancepayaccount.html',NULL,'ap_advanceaccount_add',NULL,'0','1','0');
INSERT INTO `ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('50005','DBMS','50005','预付款费用设置','53007',NULL,'/lsbc/view/advancepay/accountfeetype.html',NULL,'ap_fin_advancefeetype',NULL,'0','1','0');
INSERT INTO `ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('53001','DBMS','53001','结算预付款充值','53006',NULL,'/lsbc/view/settlementadvancepay/sadvancerecharge.html',NULL,'ap_js_fin_advancerecord_recharge',NULL,'0','1','0');
INSERT INTO `ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('53002','DBMS','53002','结算预付款冲账','53006',NULL,'/lsbc/view/settlementadvancepay/sadvancestrikebalance.html',NULL,'ap_js_fin_advancerecord_strike_balance',NULL,'0','1','0');
INSERT INTO `ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('53003','DBMS','53003','结算预付款查询','53006',NULL,'/lsbc/view/settlementadvancepay/sadvancequery.html',NULL,'ap_js_fin_advancerecord_query',NULL,'0','1','0');
INSERT INTO `ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('53004','DBMS','53004','结算预付款账户管理','53006',NULL,'/lsbc/view/settlementadvancepay/sadvancepayaccount.html',NULL,'ap_js_advanceaccount_add',NULL,'0','1','0');
INSERT INTO `ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('53006','DBMS','53006','财务管理C','208',NULL,'',NULL,NULL,NULL,'2','1','0');
INSERT INTO `ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES('53007','DBMS','53007','财务管理B','208',NULL,'',NULL,NULL,NULL,'1','1','0');

-- ##############################################################################################################

-- ############################################ 功能action #######################################################
-- 预付款账户管理---- 功能action
DELETE FROM cl_paas.bo_bizaction WHERE productcode='DBMS' AND bocode = 'ap_advanceaccount_add';

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) 
SELECT tenantid, 'DBMS', 'ap_advanceaccount_add', 'save', '货款预付款账户管理操作', '货款预付款账户管理操作' FROM cl_paas.sys_tenant where tenantid=0;

-- 货款预付款充值---- 功能Action
DELETE FROM cl_paas.bo_bizaction WHERE productcode='DBMS' AND bocode = 'ap_fin_advancerecord_recharge';

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) 
SELECT tenantid, 'DBMS', 'ap_fin_advancerecord_recharge', 'recharge_save', '货款预付款充值操作', '货款预付款充值操作' FROM cl_paas.sys_tenant where tenantid=0;


-- 货款预付款冲账 -- 功能action
DELETE FROM cl_paas.bo_bizaction WHERE productcode='DBMS' AND bocode = 'ap_fin_advancerecord_strike_balance';

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) 
SELECT tenantid, 'DBMS', 'ap_fin_advancerecord_strike_balance', 'strike_balance_save', '货款预付款冲账操作', '货款预付款冲账操作' FROM cl_paas.sys_tenant where tenantid=0;


-- 货款预付款查询 -- 功能action
DELETE FROM cl_paas.bo_bizaction WHERE productcode='DBMS' AND bocode = 'ap_fin_advancerecord_query';

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) 
SELECT tenantid, 'DBMS', 'ap_fin_advancerecord_query', 'advacerecord_query', '货款预付款查询操作', '货款预付款查询操作' FROM cl_paas.sys_tenant where tenantid=0;


 
 -- 结算预付款账户管理---- 功能action
DELETE FROM cl_paas.bo_bizaction WHERE productcode='DBMS' AND bocode = 'ap_js_advanceaccount_add';

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) 
SELECT tenantid, 'DBMS', 'ap_js_advanceaccount_add', 'save', '结算预付款账户管理操作', '结算预付款账户管理操作' FROM cl_paas.sys_tenant where tenantid=0;

-- 结算预付款充值---- 功能Action
DELETE FROM cl_paas.bo_bizaction WHERE productcode='DBMS' AND bocode = 'ap_js_fin_advancerecord_recharge';

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) 
SELECT tenantid, 'DBMS', 'ap_js_fin_advancerecord_recharge', 'recharge_save', '结算预付款充值操作', '结算预付款充值操作' FROM cl_paas.sys_tenant where tenantid=0;


-- 结算预付款冲账 -- 功能action
DELETE FROM cl_paas.bo_bizaction WHERE productcode='DBMS' AND bocode = 'ap_js_fin_advancerecord_strike_balance';

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) 
SELECT tenantid, 'DBMS', 'ap_js_fin_advancerecord_strike_balance', 'strike_balance_save', '结算预付款冲账操作', '结算预付款冲账操作' FROM cl_paas.sys_tenant where tenantid=0;


-- 结算预付款查询 -- 功能action
DELETE FROM cl_paas.bo_bizaction WHERE productcode='DBMS' AND bocode = 'ap_js_fin_advancerecord_query';

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) 
SELECT tenantid, 'DBMS', 'ap_js_fin_advancerecord_query', 'advacerecord_query', '结算预付款查询操作', '结算预付款查询操作' FROM cl_paas.sys_tenant where tenantid=0;

-- 预付款费用类型 -- 功能action
DELETE FROM cl_paas.bo_bizaction WHERE productcode='DBMS' AND bocode = 'ap_fin_advancefeetype';

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) 
SELECT tenantid, 'DBMS', 'ap_fin_advancefeetype', 'query', '预付款费用类型查询', '预付款费用类型查询' FROM cl_paas.sys_tenant where tenantid=0;

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) 
SELECT tenantid, 'DBMS', 'ap_fin_advancefeetype', 'edit', '预付款费用类型编辑', '预付款费用类型编辑' FROM cl_paas.sys_tenant where tenantid=0;
-- ##############################################################################################################


-- ############################################ 权限 #######################################################

-- 货款预付款账户管理---- 权限
DELETE FROM cl_paas.auth_permission WHERE productcode='DBMS' AND bocode = 'ap_advanceaccount_add';

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) 
SELECT e.tenantid, 1, b.userid ,'DBMS', 'ap_advanceaccount_add', 'save', '1' FROM cl_paas.sys_tenant e 
LEFT JOIN 
(SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b
 ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

-- 货款预付款充值---- 权限
DELETE FROM cl_paas.auth_permission WHERE productcode='DBMS' AND bocode = 'ap_fin_advancerecord_recharge';

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`)
SELECT e.tenantid, 1, b.userid ,'DBMS', 'ap_fin_advancerecord_recharge', 'recharge_save', '1' FROM cl_paas.sys_tenant e 
LEFT JOIN 
(SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b
 ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

-- 货款预付款冲账 -- 权限
DELETE FROM cl_paas.auth_permission WHERE productcode='DBMS' AND bocode = 'ap_fin_advancerecord_strike_balance';

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`)  
SELECT e.tenantid, 1, b.userid ,'DBMS', 'ap_fin_advancerecord_strike_balance', 'strike_balance_save', '1' FROM cl_paas.sys_tenant e 
LEFT JOIN 
(SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b
 ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;


-- 货款预付款查询 -- 权限
DELETE FROM cl_paas.auth_permission WHERE productcode='DBMS' AND bocode = 'ap_fin_advancerecord_query';

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) 
SELECT e.tenantid, 1, b.userid ,'DBMS', 'ap_fin_advancerecord_query', 'advacerecord_query', '1' FROM cl_paas.sys_tenant e 
LEFT JOIN 
(SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b
 ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

 
 
 
 -- 结算预付款账户管理---- 权限
DELETE FROM cl_paas.auth_permission WHERE productcode='DBMS' AND bocode = 'ap_js_advanceaccount_add';

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) 
SELECT e.tenantid, 1, b.userid ,'DBMS', 'ap_js_advanceaccount_add', 'save', '1' FROM cl_paas.sys_tenant e 
LEFT JOIN 
(SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b
 ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

-- 结算预付款充值---- 权限
DELETE FROM cl_paas.auth_permission WHERE productcode='DBMS' AND bocode = 'ap_js_fin_advancerecord_recharge';

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`)
SELECT e.tenantid, 1, b.userid ,'DBMS', 'ap_js_fin_advancerecord_recharge', 'recharge_save', '1' FROM cl_paas.sys_tenant e 
LEFT JOIN 
(SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b
 ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

-- 结算预付款冲账 -- 权限
DELETE FROM cl_paas.auth_permission WHERE productcode='DBMS' AND bocode = 'ap_js_fin_advancerecord_strike_balance';

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`)  
SELECT e.tenantid, 1, b.userid ,'DBMS', 'ap_js_fin_advancerecord_strike_balance', 'strike_balance_save', '1' FROM cl_paas.sys_tenant e 
LEFT JOIN 
(SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b
 ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;


-- 结算预付款查询 -- 权限
DELETE FROM cl_paas.auth_permission WHERE productcode='DBMS' AND bocode = 'ap_js_fin_advancerecord_query';

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) 
SELECT e.tenantid, 1, b.userid ,'DBMS', 'ap_js_fin_advancerecord_query', 'advacerecord_query', '1' FROM cl_paas.sys_tenant e 
LEFT JOIN 
(SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b
 ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;
 
 
 -- 预付款费用类型 -- 权限
DELETE FROM cl_paas.auth_permission WHERE productcode='DBMS' AND bocode = 'ap_fin_advancefeetype';

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) 
SELECT e.tenantid, 1, b.userid ,'DBMS', 'ap_fin_advancefeetype', 'query', '1' FROM cl_paas.sys_tenant e 
LEFT JOIN 
(SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b
 ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;
 
 INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) 
SELECT e.tenantid, 1, b.userid ,'DBMS', 'ap_fin_advancefeetype', 'edit', '1' FROM cl_paas.sys_tenant e 
LEFT JOIN 
(SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b
 ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;
-- ##############################################################################################################

-- 预付款SQL
DELETE FROM `cl_paas`.`bo_sequencerule` WHERE productcode='DBMS' AND bocode='fin_advancerecord'; 
DELETE FROM `cl_paas`.`bo_sequenceruleitem` WHERE ruleid=345;

INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `ruleversion`, `startdate`, `enddate`, `purpose`, `remark`) 
SELECT tenantid,'DBMS', 'fin_advancerecord', 'recordno', NULL, NULL, NULL, NULL, '预付款流水号' 
FROM cl_paas.sys_tenant; 


INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) 
SELECT tenantid, ruleid, '1', 'F', 'branchCode,0' FROM cl_paas.bo_sequencerule WHERE productcode='DBMS' AND bocode='fin_advancerecord'; 

INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) 
SELECT tenantid, ruleid, '2', 'F', 'systemDate,1,yyyyMMddHHmmss' FROM cl_paas.bo_sequencerule WHERE productcode='DBMS' AND bocode='fin_advancerecord'; 


INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) 
SELECT tenantid, ruleid, '3', 'S', '3' FROM cl_paas.bo_sequencerule WHERE productcode='DBMS' AND bocode='fin_advancerecord'; 
-- ##############################################################################################################

