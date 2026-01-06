
use cl_paas;

-- ############################################业务对象#######################################################
INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
SELECT tenantid,'DBMS','fin_advancerecord','预付款管理','8','recordId',NULL,NULL,NULL,NULL,'dbms',NULL,'fin_advancerecord',NULL,NULL,NULL,'recordid','recordid',NULL,NULL,NULL,NULL,'0',NULL,'1',NULL FROM cl_paas.sys_tenant; 


insert into `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid,'DBMS','fin_advancerecord','recordNo',NULL,'预付款流水号',NULL,'0','S','recordno','45','0','0','10',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'1','0',NULL,'0',NULL,NULL,NULL,'recordno' FROM cl_paas.sys_tenant; 




-- ############################################修改“费用类型”业务对象属性#######################################################
	
	-- 结算预付款费用类型  -- 业务对象
	DELETE FROM cl_paas.bo_bizobjectmeta WHERE bocode='ap_js_advancefeetype' AND productcode='DBMS';
	
	INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
	SELECT tenantid, 'DBMS', 'ap_js_advancefeetype', '结算预付款费用类型', '8', 'accountfeetypeid', NULL, NULL, NULL, NULL, 'advancepay', NULL, 'fin_accountfeetype', NULL, NULL, NULL, 'accountfeetypeid', 'accountfeetypeid', NULL, NULL, NULL, NULL, '0', NULL, '1', NULL 
	FROM cl_paas.sys_tenant;
 
	-- 货款预付款费用类型  -- 业务对象
    UPDATE `cl_paas`.`bo_bizobjectmeta` SET `boname`='货款预付款费用类型' WHERE  `bocode`='ap_fin_advancefeetype' AND `productcode`='DBMS';


	
-- ############################################ 菜单更改 #######################################################
UPDATE `cl_paas`.`ui_menu` SET `menuname`='货款预付款费用设置', `url`='/lsbc/view/advancepay/accountfeetype.html?accounttype=1' WHERE  `menuid`=50005;
UPDATE `cl_paas`.`ui_menu` SET `url`='/lsbc/view/advancepay/advancerecharge.html?accounttype=1' WHERE  `menuid`=50001;
UPDATE `cl_paas`.`ui_menu` SET `url`='/lsbc/view/advancepay/advancestrikebalance.html?accounttype=1' WHERE  `menuid`=50002;
UPDATE `cl_paas`.`ui_menu` SET `url`='/lsbc/view/advancepay/advancequery.html?accounttype=1' WHERE  `menuid`=50003;
UPDATE `cl_paas`.`ui_menu` SET `url`='/lsbc/view/advancepay/advancepayaccount.html?accounttype=1' WHERE  `menuid`=50004;

INSERT INTO `cl_paas`.`ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `url`, `bocode`) VALUES (53005, 'DBMS', '53005', '结算预付款费用设置', 53006, '/lsbc/view/settlementadvancepay/saccountfeetype.html?accounttype=0', 'ap_js_advancefeetype');

UPDATE `cl_paas`.`ui_menu` SET `url`='/lsbc/view/settlementadvancepay/sadvancerecharge.html?accounttype=0' WHERE  `menuid`=53001;
UPDATE `cl_paas`.`ui_menu` SET `url`='/lsbc/view/settlementadvancepay/sadvancestrikebalance.html?accounttype=0' WHERE  `menuid`=53002;
UPDATE `cl_paas`.`ui_menu` SET `url`='/lsbc/view/settlementadvancepay/sadvancequery.html?accounttype=0' WHERE  `menuid`=53003;
UPDATE `cl_paas`.`ui_menu` SET `url`='/lsbc/view/settlementadvancepay/sadvancepayaccount.html?accounttype=0' WHERE  `menuid`=53004;

-- ############################################ 功能action更改 #######################################################

-- 结算预付款费用类型 -- 功能action
DELETE FROM cl_paas.bo_bizaction WHERE productcode='DBMS' AND bocode = 'ap_js_advancefeetype';

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) 
SELECT tenantid, 'DBMS', 'ap_js_advancefeetype', 'query', '结算预付款费用类型查询', '结算预付款费用类型查询' FROM cl_paas.sys_tenant where tenantid=0;

INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) 
SELECT tenantid, 'DBMS', 'ap_js_advancefeetype', 'edit', '结算预付款费用类型编辑', '结算预付款费用类型编辑' FROM cl_paas.sys_tenant where tenantid=0;

-- 货款预付款费用类型 -- 功能action
UPDATE `cl_paas`.`bo_bizaction` SET `actionname`='货款预付款费用类型查询', `remark`='货款预付款费用类型查询' WHERE   `productcode`='DBMS' AND `bocode`='ap_fin_advancefeetype' AND `actioncode`='query';
UPDATE `cl_paas`.`bo_bizaction` SET `actionname`='货款预付款费用类型编辑', `remark`='货款预付款费用类型编辑' WHERE   `productcode`='DBMS' AND `bocode`='ap_fin_advancefeetype' AND `actioncode`='edit';


-- ############################################ 权限更改 #######################################################

 
 -- 结算预付款费用类型 -- 权限
DELETE FROM cl_paas.auth_permission WHERE productcode='DBMS' AND bocode = 'ap_js_advancefeetype';

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) 
SELECT e.tenantid, 1, b.userid ,'DBMS', 'ap_js_advancefeetype', 'query', '1' FROM cl_paas.sys_tenant e 
LEFT JOIN 
(SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b
 ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;
 
 INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) 
SELECT e.tenantid, 1, b.userid ,'DBMS', 'ap_js_advancefeetype', 'edit', '1' FROM cl_paas.sys_tenant e 
LEFT JOIN 
(SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b
 ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;
 
-- ##############################################################################################################

-- 隐藏货款预付款费用类型页面sql
UPDATE `cl_paas`.`ui_menu` SET `visible`=0 WHERE  `menuid`=50005;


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
