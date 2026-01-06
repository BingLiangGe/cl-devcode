-- 删除手续费
DELETE FROM `cl_paas`.`auth_permission` WHERE bocode = 'd_pub_servicefee' AND tenantid = 58;

-- 订单导入 不显示
INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) 
VALUES ('0', '1', '0', 'DBMS', 'order_import_data', 'import', '1');

INSERT INTO `cl_paas`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) 
VALUES ('58', '1', '169', 'DBMS', 'order_import_data', 'import', '1');

-- 跟踪信息查询
-- UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid`= ( SELECT moduleid FROM bo_bizmodule  b where b.modulename = '服务管理' AND b.productcode = 'DBMS' AND b.tenantid = '0' )
-- WHERE `tenantid`='0' AND `bocode`= 'd_goodstrackquery' AND `productcode`='DBMS' ;

-- UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid`= ( SELECT moduleid FROM bo_bizmodule  b where b.modulename = '服务管理' AND b.productcode = 'DBMS' AND b.tenantid = '0' )
-- WHERE `tenantid`='58' AND `bocode`= 'd_goodstrackquery' AND `productcode`='DBMS' ;

--  更新服务管理模块id
UPDATE `cl_paas`.`bo_bizmodule`  SET moduleid = (SELECT * FROM (SELECT moduleid FROM cl_paas.bo_bizmodule b where b.productcode = 'TMS' AND b.modulename = '服务管理') a )
WHERE  productcode = 'DBMS' AND modulename = '服务管理';

-- '跟踪信息查询'
UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid`= (SELECT moduleid FROM cl_paas.bo_bizmodule b where b.productcode = 'TMS' AND b.modulename = '服务管理')
WHERE `tenantid`='0' AND `bocode`='d_goodstrackquery' AND productcode = 'DBMS';

-- '跟踪信息查询'
UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid`= (SELECT moduleid FROM cl_paas.bo_bizmodule b where b.productcode = 'TMS' AND b.modulename = '服务管理')
WHERE `tenantid`='58' AND `bocode`='d_goodstrackquery' AND productcode = 'DBMS';



-- 签收人关键字
UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid`= ( SELECT moduleid FROM bo_bizmodule  b where b.modulename = '基础资料' AND b.productcode = 'DBMS' AND b.tenantid = '0' ) 
WHERE `tenantid`='0' AND `bocode`='d_sg_invalidsigner' AND `productcode`='DBMS' ;

UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid`= ( SELECT moduleid FROM bo_bizmodule  b where b.modulename = '基础资料' AND b.productcode = 'DBMS' AND b.tenantid = '0' ) 
WHERE `tenantid`='58' AND `bocode`='d_sg_invalidsigner' AND `productcode`='DBMS' ;

-- 签收说明
UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid`= ( SELECT moduleid FROM bo_bizmodule  b where b.modulename = '基础资料' AND b.productcode = 'DBMS' AND b.tenantid = '0' )
WHERE `tenantid`='0' AND `bocode`='d_sg_signexplanation' AND `productcode`='DBMS' ;

UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid`= ( SELECT moduleid FROM bo_bizmodule  b where b.modulename = '基础资料' AND b.productcode = 'DBMS' AND b.tenantid = '0' )
WHERE `tenantid`='58' AND `bocode`='d_sg_signexplanation' AND `productcode`='DBMS' ;

-- 费用定义（中心）费用类型  修改为费用类型
UPDATE `cl_paas`.`bo_bizobjectmeta` SET  `boname`='费用类型' WHERE `tenantid`='0' AND `bocode`='d_pub_fee' AND `productcode`='DBMS' ;

UPDATE `cl_paas`.`bo_bizobjectmeta` SET  `boname`='费用类型' WHERE `tenantid`='58' AND `bocode`='d_pub_fee' AND `productcode`='DBMS' ;

-- 地址关键字库  修改为地址分拣设置
UPDATE `cl_paas`.`bo_bizobjectmeta` SET  `boname`='地址分拣设置'  WHERE `tenantid`='0' AND `bocode`='d_add_keyword' AND `productcode`='DBMS' ;
UPDATE `cl_paas`.`bo_bizobjectmeta` SET  `boname`='地址分拣设置'  WHERE `tenantid`='58' AND `bocode`='d_add_keyword' AND `productcode`='DBMS' ;

-- 收货方式（中心） 删除
DELETE FROM `cl_paas`.`bo_bizobjectmeta`  WHERE `tenantid`='0'  AND `bocode`='pub_pickupmethod' AND `productcode`='DBMS' ;
DELETE FROM `cl_paas`.`bo_bizobjectmeta`  WHERE `tenantid`='58' AND `bocode`='pub_pickupmethod' AND `productcode`='DBMS' ;
DELETE FROM `cl_paas`.`auth_permission`   WHERE `tenantid`='0'  AND `bocode`='pub_pickupmethod' AND `productcode`='DBMS' ;
DELETE FROM `cl_paas`.`auth_permission`   WHERE `tenantid`='58' AND `bocode`='pub_pickupmethod' AND `productcode`='DBMS' ;
-- 扫描记录查询
INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
VALUES ('0', 'DBMS', 'd_pda_signbill', '扫描记录查询', (SELECT moduleid FROM `cl_paas`.`bo_bizmodule`  b where b.modulename = '操作管理' AND b.productcode = 'DBMS' AND b.tenantid = '0'), 'signbillid', 'signbillid', 'signbillid', NULL, NULL, 'dbms', '', 'scan_signbill', NULL, NULL, NULL, 'signbillid', 'signbillid', NULL, NULL, NULL, NULL, '0', NULL, '1', NULL);

INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
VALUES ('58', 'DBMS', 'd_pda_signbill', '扫描记录查询', (SELECT moduleid FROM `cl_paas`.`bo_bizmodule`  b where b.modulename = '操作管理' AND b.productcode = 'DBMS' AND b.tenantid = '0'), 'signbillid', 'signbillid', 'signbillid', NULL, NULL, 'dbms', '', 'scan_signbill', NULL, NULL, NULL, 'signbillid', 'signbillid', NULL, NULL, NULL, NULL, '0', NULL, '1', NULL);

-- 公告录入
-- UPDATE `cl_paas`.`bo_bizobjectmeta` SET  `moduleid`= ( SELECT moduleid FROM bo_bizmodule  b where b.modulename = '服务管理' AND b.productcode = 'DBMS' AND b.tenantid = '0' )
-- WHERE `tenantid`='0' AND `bocode`='pub_bulletin_create' AND `productcode`='PAAS' ;

-- UPDATE `cl_paas`.`bo_bizobjectmeta` SET  `moduleid`= ( SELECT moduleid FROM bo_bizmodule  b where b.modulename = '服务管理' AND b.productcode = 'DBMS' AND b.tenantid = '0' )
-- WHERE `tenantid`='58' AND `bocode`='pub_bulletin_create' AND `productcode`='PAAS' ;
-- 公告查询
-- UPDATE `cl_paas`.`bo_bizobjectmeta` SET  `moduleid`= ( SELECT moduleid FROM bo_bizmodule  b where b.modulename = '服务管理' AND b.productcode = 'DBMS' AND b.tenantid = '0' ) 
-- WHERE `tenantid`='0' AND `bocode`='pub_bulletin_query' AND `productcode`='PAAS' ;

-- UPDATE `cl_paas`.`bo_bizobjectmeta` SET  `moduleid`= ( SELECT moduleid FROM bo_bizmodule  b where b.modulename = '服务管理' AND b.productcode = 'DBMS' AND b.tenantid = '0' ) 
-- WHERE `tenantid`='5' AND `bocode`='pub_bulletin_query' AND `productcode`='PAAS' ;
-- 公告维护
-- UPDATE `cl_paas`.`bo_bizobjectmeta` SET  `moduleid`= ( SELECT moduleid FROM bo_bizmodule  b where b.modulename = '服务管理' AND b.productcode = 'DBMS' AND b.tenantid = '0' ) 
-- WHERE `tenantid`='0' AND `bocode`='pub_bulletin_update' AND `productcode`='PAAS' ;

-- UPDATE `cl_paas`.`bo_bizobjectmeta` SET  `moduleid`= ( SELECT moduleid FROM bo_bizmodule  b where b.modulename = '服务管理' AND b.productcode = 'DBMS' AND b.tenantid = '0' ) 
-- WHERE `tenantid`='58' AND `bocode`='pub_bulletin_update' AND `productcode`='PAAS' ;

