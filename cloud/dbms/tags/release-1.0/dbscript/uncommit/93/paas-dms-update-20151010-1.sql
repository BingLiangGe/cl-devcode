
DELETE FROM `cl_paas`.`job_defination` WHERE productcode = 'DTMS' AND taskname = 'transitBill';
DELETE FROM `cl_paas`.`job_defination` WHERE productcode = 'DTMS' AND taskname = 'signbill';
DELETE FROM `cl_paas`.`job_defination` WHERE productcode = 'DBMS' AND taskname = 'orderTask';

INSERT INTO `cl_paas`.`job_defination` (`productcode`, `taskname`, `tasktype`, `taskobject`, `description`, `threadnum`, `strategyname`, `maxthreadgroup`, `allmaxthreadgroup`) VALUES('DTMS','transitBill','Schedule','transitBillSynToDmsTask','定时把dtms库中的数据同步到dms库去1','0','transitBill-strategy','1','1');
INSERT INTO `cl_paas`.`job_defination` (`productcode`, `taskname`, `tasktype`, `taskobject`, `description`, `threadnum`, `strategyname`, `maxthreadgroup`, `allmaxthreadgroup`) VALUES('DTMS','signbill','Schedule','signbillSynToDmsTask','定时把dtms中的签收数据同步到dbms库中','0','signbill-strategy','1','1');
INSERT INTO `cl_paas`.`job_defination` (`productcode`, `taskname`, `tasktype`, `taskobject`, `description`, `threadnum`, `strategyname`, `maxthreadgroup`, `allmaxthreadgroup`) VALUES('DBMS','orderTask','Schedule','sortOrderTask','对DMS的订单进行地址匹配，分拣出网点','0','orderTask-strategy','1','1');

UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '基础资料' AND u.tenantid = 50) WHERE  b.boname = '订单导入设置' AND b.tenantid = 50 AND b.productcode = 'DBMS';
UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '操作管理' AND u.tenantid = 50) WHERE  b.boname = '扫描记录查询' AND b.tenantid = 50 AND b.productcode = 'DBMS';
UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '操作管理' AND u.tenantid = 50) WHERE  b.boname = '预分拣管理'   AND b.tenantid = 50 AND b.productcode = 'DBMS';
UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '操作管理' AND u.tenantid = 50) WHERE  b.boname = '柜台到件扫描' AND b.tenantid = 50 AND b.productcode = 'DBMS';

UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '基础资料' AND u.tenantid = 51) WHERE  b.boname = '订单导入设置' AND b.tenantid = 51 AND b.productcode = 'DBMS';
UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '操作管理' AND u.tenantid = 51) WHERE  b.boname = '扫描记录查询' AND b.tenantid = 51 AND b.productcode = 'DBMS';
UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '操作管理' AND u.tenantid = 51) WHERE  b.boname = '预分拣管理'   AND b.tenantid = 51 AND b.productcode = 'DBMS';
UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '操作管理' AND u.tenantid = 51) WHERE  b.boname = '柜台到件扫描' AND b.tenantid = 51 AND b.productcode = 'DBMS';

UPDATE `cl_paas`.`pub_branch` b SET b.parentbranch = '' WHERE b.tenantid = 50 AND b.branchcode = 86 ;

UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '服务管理' AND u.tenantid = 50 ) WHERE  b.boname = '公告查询' AND b.tenantid = 50 AND b.productcode = 'PAAS';
UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '服务管理' AND u.tenantid = 50 ) WHERE  b.boname = '公告录入' AND b.tenantid = 50 AND b.productcode = 'PAAS';
UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '服务管理' AND u.tenantid = 50 ) WHERE  b.boname = '公告维护' AND b.tenantid = 50 AND b.productcode = 'PAAS';

UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '服务管理' AND u.tenantid = 51 ) WHERE  b.boname = '公告查询' AND b.tenantid = 51 AND b.productcode = 'PAAS';
UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '服务管理' AND u.tenantid = 51 ) WHERE  b.boname = '公告录入' AND b.tenantid = 51 AND b.productcode = 'PAAS';
UPDATE `cl_paas`.`bo_bizobjectmeta` b SET b.moduleid = ( SELECT moduleid  FROM bo_bizmodule u where u.productcode = 'DBMS' AND u.modulename = '服务管理' AND u.tenantid = 51 ) WHERE  b.boname = '公告维护' AND b.tenantid = 51 AND b.productcode = 'PAAS';