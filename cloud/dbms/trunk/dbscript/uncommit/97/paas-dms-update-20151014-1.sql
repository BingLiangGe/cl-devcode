UPDATE `cl_paas`.`ui_menu` SET `bocode`='order_import_data' WHERE productcode='DBMS' and menuname='订单导入' ;
SELECT * FROM  `cl_paas`.`pub_branch` WHERE tenantid = (SELECT tenantid FROM sys_tenant WHERE tenantshortcode ='cldms') AND branchcode = '86';
UPDATE `cl_paas`.`pub_branch` SET branchtype = 1, branchname = '配送测试' WHERE tenantid = (SELECT tenantid FROM sys_tenant WHERE tenantshortcode ='cldms') AND branchcode = '86';

INSERT INTO `cl_paas`.`bo_cacheconfig` (`tenantid`, `productcode`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`, `datarange`) VALUES ('50', 'PAAS', 'pub_user', 'M', NULL, NULL, NULL, '0');
INSERT INTO `cl_paas`.`bo_cacheconfig` (`tenantid`, `productcode`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`, `datarange`) VALUES ('51', 'PAAS', 'pub_user', 'M', NULL, NULL, NULL, '0');


UPDATE `cl_paas`.`bo_bizfieldmeta` SET visible=0 WHERE bocode='d_odr_order' AND tenantid='0' AND fieldcode='senderCustomerId' AND productcode = 'DBMS';
UPDATE `cl_paas`.`bo_bizfieldmeta` SET visible=1 WHERE bocode='d_odr_order' AND tenantid='0' AND fieldcode='senderCustomer' AND productcode = 'DBMS';

UPDATE `cl_paas`.`bo_bizfieldmeta` SET visible=0 WHERE bocode='d_odr_order' AND tenantid='50' AND fieldcode='senderCustomerId' AND productcode = 'DBMS';
UPDATE `cl_paas`.`bo_bizfieldmeta` SET visible=1 WHERE bocode='d_odr_order' AND tenantid='50' AND fieldcode='senderCustomer' AND productcode = 'DBMS';

UPDATE `cl_paas`.`bo_bizfieldmeta` SET visible=0 WHERE bocode='d_odr_order' AND tenantid='51' AND fieldcode='senderCustomerId' AND productcode = 'DBMS';
UPDATE `cl_paas`.`bo_bizfieldmeta` SET visible=1 WHERE bocode='d_odr_order' AND tenantid='51' AND fieldcode='senderCustomer' AND productcode = 'DBMS';

DELETE FROM `cl_paas`.`bo_cacheconfig` WHERE tenantid = 50 AND bocode='pub_user' AND productcode = 'PAAS';
DELETE FROM `cl_paas`.`bo_cacheconfig` WHERE tenantid = 51 AND bocode='pub_user' AND productcode = 'PAAS';
INSERT INTO `cl_paas`.`bo_cacheconfig` (`tenantid`, `productcode`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`, `datarange`) VALUES ('50', 'PAAS', 'pub_staff', 'M', NULL, NULL, NULL, '0');
INSERT INTO `cl_paas`.`bo_cacheconfig` (`tenantid`, `productcode`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`, `datarange`) VALUES ('51', 'PAAS', 'pub_staff', 'M', NULL, NULL, NULL, '0');

UPDATE `cl_paas`.`auth_permission` SET OWNER = 129 WHERE tenantid = 50 AND  bocode ='order_import_data';
UPDATE `cl_paas`.`auth_permission` SET OWNER = 130 WHERE tenantid = 51 AND  bocode ='order_import_data';
UPDATE `cl_paas`.`auth_permission` SET OWNER = 131 WHERE tenantid = 51 AND  bocode ='order_import_data';

UPDATE `cl_paas`.`bo_bizobjectmeta` SET moduleid  = (SELECT moduleid FROM `cl_paas`.`bo_bizmodule` WHERE tenantid = 50  AND productcode = 'DBMS' AND modulename = '订单管理') WHERE productcode = 'DBMS' AND tenantid = 50 AND bocode = 'order_import_data';
UPDATE `cl_paas`.`bo_bizobjectmeta` SET moduleid  = (SELECT moduleid FROM `cl_paas`.`bo_bizmodule` WHERE tenantid = 51  AND productcode = 'DBMS' AND modulename = '订单管理') WHERE productcode = 'DBMS' AND tenantid = 51 AND bocode = 'order_import_data';

UPDATE cl_paas.bo_bizfieldmeta set visible=0 WHERE bocode='pub_troubletype' and tenantid='0' and fieldcode='sysDefined';
UPDATE cl_paas.bo_bizfieldmeta set visible=0 WHERE bocode='pub_troubletype' and tenantid='50' and fieldcode='sysDefined';
UPDATE cl_paas.bo_bizfieldmeta set visible=0 WHERE bocode='pub_troubletype' and tenantid='51' and fieldcode='sysDefined';