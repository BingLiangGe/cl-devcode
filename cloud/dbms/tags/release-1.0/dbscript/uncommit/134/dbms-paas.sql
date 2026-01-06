
UPDATE cl_paas.bo_bizfieldmeta SET fieldname = '客户名称' , required = 1 WHERE productcode = 'DBMS' AND bocode = 'd_odr_order' AND fieldname = '寄件客户ID';

-- 订单导入 
INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`, `istenantobject`) VALUES ('0', 'DBMS', 'order_import_data', '订单导入', '11', '', NULL, NULL, NULL, NULL, 'paas', 'dbms', 'order_import_data', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', '订单导入', NULL, NULL); 


-- 目的区域维护 
INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`, `istenantobject`) VALUES ('0', 'DBMS', 'd_targetregion', '目的区域维护', '2', 'd_targetregion', NULL, NULL, NULL, NULL, 'paas', NULL, 'd_targetregion', NULL, NULL, NULL, 'd_targetregion', 'd_targetregion', NULL, NULL, NULL, NULL, '0', NULL, NULL, '1'); 

-- 客户组维护 
INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`, `istenantobject`) VALUES ('0', 'DBMS', 'd_customergroupmaintain', '客户组维护', '2', 'd_customergroupmaintain', NULL, NULL, NULL, NULL, 'paas', NULL, 'd_customergroupmaintain', NULL, NULL, NULL, 'd_customergroupmaintain', 'd_customergroupmaintain', NULL, NULL, NULL, NULL, '0', NULL, NULL, '1'); 

-- 订单导入设置 
UPDATE `cl_paas`.`auth_permission` SET `actioncode`='import' WHERE `permissionid`='54098'; 

UPDATE `cl_paas`.`bo_bizobjectmeta` SET `boname`='订单导入设置' , `moduleid` = '2'  WHERE `tenantid`='0' AND `bocode`='d_orderimport' and productcode = 'DBMS';

-- 订单导入
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) VALUES ('58', '1', '172', 'DBMS', 'order_import_data', 'import', '1');
-- 客户组维护
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) VALUES ('58', '1', '172', 'DBMS', 'd_customergroupmaintain', 'query', '1');
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) VALUES ('58', '1', '172', 'DBMS', 'd_customergroupmaintain', 'edit', '1');
-- 目的区域维护
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) VALUES ('58', '1', '172', 'DBMS', 'd_targetregion', 'query', '1');
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) VALUES ('58', '1', '172', 'DBMS', 'd_targetregion', 'edit', '1');
-- 订单导入设置
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) VALUES ('58', '1', '172', 'DBMS', 'd_orderimport', 'import', '1');
