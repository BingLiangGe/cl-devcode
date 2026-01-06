use cl_paas;


-- 清除投诉单号类型相关的所有权限动作
DELETE FROM cl_paas.bo_bizaction WHERE bocode='cp_complaintwaynotype' AND productcode ='DBMS';

-- 投诉单号类型初始化权限动作
INSERT  INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`) 
VALUES(0,'cp_complaintwaynotype','query','投诉单号类型查询','投诉单号类型查询','DBMS');
INSERT  INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`) 
VALUES(0,'cp_complaintwaynotype','edit','投诉单号类型编辑','投诉单号类型编辑','DBMS');


-- 清除投诉单号类型相关的所有权限
DELETE FROM cl_paas.auth_permission WHERE bocode='cp_complaintwaynotype' AND productcode ='DBMS';

-- 投诉单号类型初始化权限
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'cp_complaintwaynotype','query',1,'DBMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`) 
SELECT e.tenantid,1,b.userid ,'cp_complaintwaynotype','edit',1,'DBMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;


-- 所有菜单
DELETE FROM cl_paas.ui_menu WHERE productcode='DBMS' AND menuname='投诉单号类型维护';

INSERT INTO cl_paas.ui_menu (`menuid`,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`) 
	VALUES(51001,'DBMS','投诉单号类型维护',(SELECT menuid FROM (SELECT menuid FROM cl_paas.ui_menu WHERE menuname='基础资料A' AND productcode='DBMS') a),NULL,'../bizobject/masterplate.html?bocode=cp_complaintwaynotype',NULL,'cp_complaintwaynotype',NULL,'0','1');
-- 复制menuid给menucode
UPDATE cl_paas.ui_menu SET menucode=menuid WHERE productcode='DBMS' AND menuname='投诉单号类型维护';


-- 初始化 cp_complaintwaynotype 业务对象表
DELETE FROM cl_paas.bo_bizobjectmeta WHERE bocode='cp_complaintwaynotype' AND productcode='DBMS';
INSERT INTO cl_paas.bo_bizobjectmeta (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
SELECT tenantid,'DBMS','cp_complaintwaynotype','投诉单号类型维护','2','complaintWayNoTypeId','complaintWayNoTypeCode','complaintWayNoTypeName',NULL,NULL,'complaint',NULL,'pub_complaintwaynotype',NULL,NULL,NULL,'complaintwaynotypeid','complaintwaynotypeid',NULL,NULL,NULL,NULL,'0',NULL,'1',NULL FROM 
cl_paas.sys_tenant;


-- 初始化 cp_complaintwaynotype 业务字段表
DELETE FROM cl_paas.bo_bizfieldmeta WHERE bocode='cp_complaintwaynotype' AND productcode='DBMS';
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complaintwaynotype', 'tenantId', NULL, '租户ID', NULL, '1', 'N', 'tenantid', '11', '0', '0', '0', NULL, '0', '0', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId' FROM
cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complaintwaynotype', 'tenantId', NULL, '租户ID', NULL, '0', 'N', 'tenantid', '11', '0', '0', '0', NULL, '0', '0', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'tenantId' FROM
cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complaintwaynotype', 'complaintWayNoTypeId', NULL, '投诉单号类型ID', NULL, '0', 'N', 'complaintwaynotypeid', '11', '0', '0', '0', NULL, '0', '0', '0', '0', '0', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'complaintWayNoTypeId' FROM
cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complaintwaynotype', 'complaintWayNoTypeCode', NULL, '投诉单号类型编号', NULL, '0', 'S', 'complaintwaynotypecode', '30', '0', '1', '15', NULL, '1', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'complaintWayNoTypeCode' FROM
cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complaintwaynotype', 'complaintWayNoTypeCode', NULL, '投诉单号类型编号', NULL, '1', 'S', 'complaintwaynotypecode', '30', '0', '1', '15', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'complaintWayNoTypeCode' FROM
cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complaintwaynotype', 'complaintWayNoTypeName', NULL, '投诉单号类型名称', NULL, '0', 'S', 'complaintwaynotypename', '60', '0', '2', '15', NULL, '1', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'complaintWayNoTypeName' FROM
cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complaintwaynotype', 'complaintWayNoTypeName', NULL, '投诉单号类型名称', NULL, '1', 'S', 'complaintwaynotypename', '60', '0', '2', '15', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'complaintWayNoTypeName' FROM
cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complaintwaynotype', 'complaintWayNoTypeUrl', NULL, '投诉单号类型地址', NULL, '0', 'S', 'complaintwaynotypeurl', '100', '0', '3', '25', NULL, '0', '1', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'complaintWayNoTypeUrl' FROM
cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complaintwaynotype', 'remark', NULL, '备注', NULL, '0', 'S', 'remark', '200', '0', '4', '15', NULL, '0', '0', '0', '0', '1', NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, 'remark' FROM
cl_paas.sys_tenant;


-- 投诉单号类型缓存业务对象添加
DELETE FROM cl_paas.bo_cacheconfig where bocode='cp_complaintwaynotype' AND productcode='DBMS';
INSERT INTO cl_paas.bo_cacheconfig (`tenantid`, `productcode`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`, `datarange`) 
VALUES(0, 'DBMS', 'cp_complaintwaynotype', 'B', '0', NULL, NULL, '0');


-- 投诉单号类型对象版本添加
DELETE FROM cl_paas.bo_changeversion where bocode='cp_complaintwaynotype' AND productcode='DBMS';
INSERT INTO cl_paas.bo_changeversion (`tenantid`, `productcode`, `bocode`, `version`) 
SELECT tenantid, 'DBMS', 'cp_complaintwaynotype', '1' FROM cl_paas.sys_tenant;



-- 清除投诉相关的所有权限动作
DELETE FROM cl_paas.bo_bizaction WHERE bocode IN('cp_complainttype','cp_complaint_add','cp_complaints_query','cp_complaints_dispose') AND productcode ='DBMS';
-- 投诉类型初始化权限动作
INSERT  INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`) 
value(0,'cp_complainttype','query','投诉类型查询','投诉类型查询','DBMS');
INSERT  INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`) 
value(0,'cp_complainttype','edit','投诉类型编辑','投诉类型编辑','DBMS');


-- 清除投诉相关的所有权限
DELETE FROM cl_paas.auth_permission WHERE bocode IN('cp_complainttype','cp_complaint_add','cp_complaints_query','cp_complaints_dispose') AND productcode ='DBMS';
-- 投诉类型初始化权限
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'cp_complainttype','query',1,'DBMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`) 
SELECT e.tenantid,1,b.userid ,'cp_complainttype','edit',1,'DBMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;


-- 投诉登记初始化权限动作
INSERT  INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`) 
value(0,'cp_complaint_add','save','投诉登记保存','投诉登记保存','DBMS');
-- 投诉登记初始化权限
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'cp_complaint_add','save',1,'DBMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;


-- 投诉查询初始化权限动作
INSERT  INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`) 
value(0,'cp_complaints_query','query','投诉查询','投诉查询','DBMS');
INSERT  INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`) 
value(0,'cp_complaints_query','edit','投诉查询编辑','投诉查询编辑','DBMS');


-- 投诉查询初始化权限
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'cp_complaints_query','query',1,'DBMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`) 
SELECT e.tenantid,1,b.userid ,'cp_complaints_query','edit',1,'DBMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;


-- 投诉处理初始化权限动作
INSERT  INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`) 
value(0,'cp_complaints_dispose','query','投诉处理查询','投诉处理查询','DBMS');
INSERT  INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`) 
value(0,'cp_complaints_dispose','edit','投诉处理编辑','投诉处理编辑','DBMS');


-- 投诉处理初始化权限
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'cp_complaints_dispose','query',1,'DBMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`) 
SELECT e.tenantid,1,b.userid ,'cp_complaints_dispose','edit',1,'DBMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;


-- 模块的SQL
-- 初始化bo_bizmodule
INSERT INTO cl_paas.bo_bizmodule (`moduleid`, `tenantid`, `productcode`, `modulecode`, `modulename`, `parentmoduleid`, `remark`) 
VALUES('20',0,'DBMS','20','投诉管理','0',NULL);


-- 所有菜单
DELETE FROM cl_paas.ui_menu WHERE productcode='DBMS' AND menuname IN('投诉管理','投诉管理A','投诉类型维护','投诉登记','投诉查询','投诉处理');
INSERT INTO cl_paas.ui_menu (`menuid`,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`) 
	VALUES(51002,'DBMS','投诉管理',NULL,NULL,NULL,NULL,NULL,'','12','1');
INSERT INTO cl_paas.ui_menu (`menuid`,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`) 
	VALUES(51003,'DBMS','投诉管理A',(SELECT menuid FROM (SELECT menuid FROM cl_paas.ui_menu WHERE menuname='投诉管理' AND productcode='DBMS') a),NULL,NULL,NULL,NULL,NULL, '0', '1');
INSERT INTO cl_paas.ui_menu (`menuid`,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) 
	VALUES(51004,'DBMS','投诉登记',(SELECT menuid FROM (SELECT menuid FROM cl_paas.ui_menu WHERE menuname='投诉管理A' AND productcode='DBMS') a),NULL,'/lsbc/view/complaint/complaintadd.html',NULL,'cp_complaint_add', NULL, '0', '1', '0');
INSERT INTO cl_paas.ui_menu (`menuid`,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) 
	VALUES(51005,'DBMS','投诉查询',(SELECT menuid FROM (SELECT menuid FROM cl_paas.ui_menu WHERE menuname='投诉管理A' AND productcode='DBMS') a),NULL,'/lsbc/view/complaint/complaintquery.html',NULL,'cp_complaints_query', NULL, '0', '1', '0');
INSERT INTO cl_paas.ui_menu (`menuid`,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) 
	VALUES(51006,'DBMS','投诉处理',(SELECT menuid FROM (SELECT menuid FROM cl_paas.ui_menu WHERE menuname='投诉管理A' AND productcode='DBMS') a),NULL,'/lsbc/view/complaint/complaintdispose.html',NULL,'cp_complaints_dispose', NULL, '0', '1', '0');
INSERT INTO cl_paas.ui_menu (`menuid`,`productcode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) 
	VALUES(51007,'DBMS','投诉类型维护',(SELECT menuid FROM (SELECT menuid FROM cl_paas.ui_menu WHERE menuname='投诉管理A' AND productcode='DBMS') a),NULL,'/lsbc/view/complaint/complainttype.html',NULL,'cp_complainttype', NULL, '0', '1', '0');
-- 复制menuid给menucode
UPDATE cl_paas.ui_menu SET menucode=menuid where menuid>=51002 and menuid<=51007;


-- 投诉类型缓存业务对象添加
DELETE FROM cl_paas.bo_cacheconfig WHERE bocode='cp_complainttype' AND  productcode='DBMS';
INSERT INTO cl_paas.bo_cacheconfig (`tenantid`, `productcode`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`, `datarange`) 
VALUES(0, 'DBMS', 'cp_complainttype', 'B', '0', NULL, NULL, '0');


-- 投诉类型业务对象版本添加
DELETE FROM cl_paas.bo_changeversion WHERE bocode='cp_complainttype' AND productcode='DBMS';
INSERT INTO cl_paas.bo_changeversion (`tenantid`, `productcode`, `bocode`, `version`) 
SELECT tenantid, 'DBMS', 'cp_complainttype', '1' 
FROM cl_paas.sys_tenant;


 -- 投诉类型业务对象数据表添加
DELETE FROM cl_paas.bo_bizobjectmeta WHERE productcode='DBMS' AND bocode='cp_complainttype';
INSERT INTO cl_paas.bo_bizobjectmeta (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complainttype', '投诉类型维护', '20', 'typeId', NULL, NULL, NULL, NULL, 'complaint', NULL, 'pub_complainttype', NULL, '(NULL)', NULL, '', 'typeid', NULL, NULL, NULL, NULL, '0', '(NULL)', '1', NULL
FROM cl_paas.sys_tenant; 


 -- 投诉类型业务对象字段配置
DELETE FROM cl_paas.bo_bizfieldmeta WHERE productcode='DBMS' AND bocode='cp_complainttype';
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complainttype', 'remark', '备注', NULL, '0', 'S', 'remark', '200', '0', '1', '10', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL 
FROM cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complainttype', 'tenantId', '租户ID', NULL, '1', 'N', 'tenantid', '11', '0', '1', '10', NULL, NULL, '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL 
FROM cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complainttype', 'tenantId', '租户ID', NULL, '0', 'N', 'tenantid', '11', '0', '1', '10', NULL, NULL, '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL 
FROM cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complainttype', 'typeCode', '类型编号', NULL, '0', 'S', 'typecode', '30', '0', '1', '10', NULL, NULL, '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL 
FROM cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complainttype', 'typeId', '投诉类型ID', NULL, '0', 'N', 'typeid', '11', '0', '1', '10', NULL, '1', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL 
FROM cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complainttype', 'typeName', '类型名称', NULL, '0', 'S', 'typename', '30', '0', '1', '10', NULL, NULL, '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '_blank', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL 
FROM cl_paas.sys_tenant;


 -- 投诉类型流水号规则添加
DELETE FROM cl_paas.bo_sequencerule WHERE productcode='DBMS' AND bocode='cp_complaint_add';
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `ruleversion`, `startdate`, `enddate`, `purpose`, `remark`) 
SELECT tenantid,'DBMS', 'cp_complaint_add', 'complaintno', NULL, NULL, NULL, NULL, '投诉登记流水号' 
FROM cl_paas.sys_tenant;


 -- 投诉类型流水号拼接规则
DELETE FROM cl_paas.bo_sequenceruleitem WHERE ruleid in (SELECT ruleid FROM cl_paas.bo_sequencerule WHERE productcode='DBMS' AND bocode='cp_complaint_add');
INSERT INTO cl_paas.bo_sequenceruleitem (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) 
SELECT tenantid, ruleid, '1', 'F', 'systemDate,1,yyyyMMdd' FROM cl_paas.bo_sequencerule WHERE productcode='DBMS' AND bocode='cp_complaint_add';
INSERT INTO cl_paas.bo_sequenceruleitem (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) 
SELECT tenantid, ruleid, '2', 'S', '4' FROM cl_paas.bo_sequencerule WHERE productcode='DBMS' AND bocode='cp_complaint_add';


-- 创建投诉登记、投诉查询、投诉处理三个业务对象
DELETE FROM cl_paas.bo_bizobjectmeta WHERE productcode='DBMS' AND bocode='cp_complaint_add';
INSERT INTO cl_paas.bo_bizobjectmeta (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complaint_add', '投诉登记', '20', 'complaintId', NULL, NULL, NULL, NULL, 'complaint', 'cl_complaint', 'wb_complaints', NULL, '(NULL)', NULL, '', 'complaintid', NULL, NULL, NULL, NULL, '0', '(NULL)', '1', NULL
FROM cl_paas.sys_tenant; 

DELETE FROM cl_paas.bo_bizobjectmeta WHERE productcode='DBMS' AND bocode='cp_complaints_query';
INSERT INTO cl_paas.bo_bizobjectmeta (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complaints_query', '投诉查询', '20', 'complaintId', NULL, NULL, NULL, NULL, 'complaint', 'cl_complaint', 'wb_complaints', NULL, '(NULL)', NULL, '', 'complaintid', NULL, NULL, NULL, NULL, '0', '(NULL)', '1', NULL
FROM cl_paas.sys_tenant; 

DELETE FROM cl_paas.bo_bizobjectmeta WHERE productcode='DBMS' AND bocode='cp_complaints_dispose';
INSERT INTO cl_paas.bo_bizobjectmeta (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
SELECT tenantid, 'DBMS', 'cp_complaints_dispose', '投诉处理', '20', 'complaintId', NULL, NULL, NULL, NULL, 'complaint', 'cl_complaint', 'wb_complaints', NULL, '(NULL)', NULL, '', 'complaintid', NULL, NULL, NULL, NULL, '0', '(NULL)', '1', NULL
FROM cl_paas.sys_tenant; 


-- ##############################################################################################################
-- 更新投诉库
UPDATE cl_paas.bo_bizobjectmeta SET dbschema='cl_complaint' WHERE bocode LIKE '%cp_complaint%' AND productcode='DBMS';

