use `cl_paas`;
--  代收货款修改，需要在paas库bo_bizfieldmeta表增加 货款状态字段 信息
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `fieldname`, `datatype`, `dbcolumn`, `length`, `displayorder`, `displaywidth`, `uniqued`, `readonly`, `disabled`, `visible`, `valuestyle`, `editcontrol`, `urltarget`, `i18nsupport`, `predefined`, `remark`)
select tenantid, 'TMS', 'wb_waybill', 'paymentState', '货款状态', 'S', 'paymentstate',
 11, 55, 10, NULL, NULL, NULL, 0, NULL, 'DBTebo_bizfieldmetabo_bizfieldmetaxt', '_blank', NULL, NULL, 'paymentState' from sys_tenant ;

 
 -- 清除物料相关的所有权限动作
DELETE FROM cl_paas.bo_bizaction WHERE 
bocode IN('pub_material','ma_materialapplication','ma_materialapplication_audit','ma_materialrelease','ma_materialrelease_query','ma_materialreceipt_add','materialreceipts_query','ma_materialstock')
AND (productcode ='TMS' OR productcode IS NULL);

-- 清除物料相关的所有权限
DELETE FROM cl_paas.auth_permission WHERE 
bocode IN('pub_material','ma_materialapplication','ma_materialapplication_audit','ma_materialrelease','ma_materialrelease_query','ma_materialreceipt_add','materialreceipts_query','ma_materialstock')
 AND (productcode ='TMS' OR productcode IS NULL);

-- 物料维护初始化权限动作
INSERT  INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`) 
SELECT tenantid,'pub_material','query','物料维护查询','物料维护查询','TMS' FROM cl_paas.sys_tenant;

INSERT  INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`) 
SELECT tenantid,'pub_material','edit','物料维护编辑','物料维护编辑','TMS' FROM cl_paas.sys_tenant;

-- 物料维护初始化权限
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'pub_material','query',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`) 
SELECT e.tenantid,1,b.userid ,'pub_material','edit',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

-- 物料申购权限动作
INSERT INTO cl_paas.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`,`productcode`)  
SELECT tenantid,'ma_materialapplication','edit','物料申购编辑','物料申购编辑','TMS' FROM cl_paas.sys_tenant;

INSERT INTO cl_paas.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`,`productcode`) 
 SELECT tenantid,'ma_materialapplication','query','物料申购查询','物料申购查询','TMS' FROM cl_paas.sys_tenant;


-- 物料申购权限表
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'ma_materialapplication','query',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'ma_materialapplication','edit',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;


-- 物料申购审核权限动作
INSERT INTO cl_paas.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`,`productcode`)  
SELECT tenantid,'ma_materialapplication_audit','edit','物料申购审核编辑','物料申购审核编辑','TMS' FROM cl_paas.sys_tenant;

INSERT INTO cl_paas.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`,`productcode`)  
SELECT tenantid,'ma_materialapplication_audit','query','物料申购审核查询','物料申购审核查询','TMS' FROM cl_paas.sys_tenant;


-- 物料申购审核权限表
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'ma_materialapplication_audit','query',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'ma_materialapplication_audit','edit',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

-- 物料发放权限动作
INSERT INTO cl_paas.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`,`productcode`) 
SELECT tenantid,'ma_materialrelease','save','物料发放','物料发放','TMS'
FROM cl_paas.sys_tenant;
-- 物料发放查询权限动作
INSERT INTO cl_paas.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`,`productcode`)  
SELECT tenantid,'ma_materialrelease_query','query','物料发放查询','物料发放查询','TMS'
FROM cl_paas.sys_tenant;
-- 物料 入库登记权限动作
INSERT  INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`)  
SELECT tenantid,'ma_materialreceipt_add','save','入库登记','入库登记','TMS'
FROM cl_paas.sys_tenant;

-- 物料发放权限
INSERT INTO cl_paas.auth_permission ( `tenantid`, `ownertype`, `owner`, `bocode`, `actioncode`, `state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'ma_materialrelease','save',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;
-- 物料发放查询权限
INSERT INTO cl_paas.auth_permission ( `tenantid`, `ownertype`, `owner`, `bocode`, `actioncode`, `state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'ma_materialrelease_query','query',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;
-- 物料 入库登记权限
INSERT INTO cl_paas.auth_permission ( `tenantid`, `ownertype`, `owner`, `bocode`, `actioncode`, `state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'ma_materialreceipt_add','save',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

-- 入库查询权限动作
INSERT INTO cl_paas.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`,`productcode`)  
SELECT tenantid,'materialreceipts_query','edit','入库查询编辑','入库查询编辑','TMS' FROM cl_paas.sys_tenant;
INSERT INTO cl_paas.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`,`productcode`)  
SELECT tenantid,'materialreceipts_query','query','入库查询','入库查询','TMS' FROM cl_paas.sys_tenant;

-- 入库查询权限
INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'materialreceipts_query','query',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'materialreceipts_query','edit',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

-- 库存查询权限动作
insert into cl_paas.bo_bizaction (`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`,`productcode`) 
 select tenantid,'ma_materialstock','query','库存查询','库存查询','TMS' from cl_paas.sys_tenant;
-- 库存查询权限
insert  into cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'ma_materialstock','query',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin'  OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

-- 添加一个字段。用户查询时按租户隔离
-- 先删除
DELETE FROM cl_paas.bo_bizfieldmeta WHERE productcode='TMS' AND bocode='pub_material' AND fieldcode='tenantId' AND fieldtype=1;
-- 再添加
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, 
`displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, 
`defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, 
`lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, 
`detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid,'TMS','pub_material','tenantId','租户ID',NULL,'1','N','tenantid','11','0','0','0',NULL,'0','0','0','0','0',NULL,NULL,NULL,NULL,'0',
NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'tenantId' FROM cl_paas.sys_tenant;

-- 库存监控菜单 
INSERT INTO cl_paas.`ui_menu` ( `productcode`, `menucode`, `menuname`, `parentmenuid`, `url`, `bocode`, `actioncode`, `displayorder`, `visible`) 
SELECT productcode,menucode,'库存监控',menuid,'/tbms/view/monitormanage/stockmonitor.html','stock_monitor_menu','query',0,1 FROM cl_paas.ui_menu WHERE productcode ='TMS' AND menuname = '监控管理A'; 

-- 库存监控对象表 

insert into `bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
SELECT tenantid,'TMS','stock_monitor_menu','库存监控','14','stowageNo',NULL,NULL,NULL,NULL,'tbms','cl_tms','sw_stowage',NULL,NULL,NULL,NULL,'tenantid,stowageno',NULL,NULL,NULL,NULL,'0',NULL,'1',NULL 
FROM cl_paas.sys_tenant; 


-- 库存监控权限 
INSERT INTO cl_paas.bo_bizaction(`tenantid`,`bocode`,`actioncode`,`actionname`,`remark`,`productcode`) 
SELECT tenantid,'stock_monitor_menu','stock_monitor_query','库存监控','库存监控','TMS' FROM cl_paas.sys_tenant; 

INSERT INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`) 
SELECT e.tenantid,1,b.userid ,'stock_monitor_menu','stock_monitor_query',1,'TMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL; 
--------------------------------------
-- 删除所有查询的tenantId
DELETE FROM cl_paas.bo_bizfieldmeta WHERE bocode='ma_materialstock' AND fieldtype=1 AND fieldcode='tenantId';

-- 插入所有查询的tenantId
INSERT INTO cl_paas.bo_bizfieldmeta (`tenantid`, `productcode`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) 
SELECT tenantid,'TMS','ma_materialstock','tenantId','租户ID',NULL,'1','N','tenantid','11','0','1','10',NULL,NULL,NULL,NULL,
	NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL
FROM cl_paas.sys_tenant;

-- 运单费用表中的数据，默认值设置为NULL
UPDATE cl_paas.bo_bizfieldmeta SET defaultvalue=NULL
WHERE  bocode='wb_waybillfee' AND productcode='TMS' AND fieldcode='amount';

-- 因为默认打印都是取租户为0的数据，所以删除其他租户的数据，避免产生误解（wolf）
DELETE FROM cl_paas.bo_bizconfig WHERE tenantid<>0 AND businesstype=1;

-- 插入 计费方式（合）（wolf）
INSERT INTO cl_paas.bo_bizconfig (`tenantid`, `businesstype`, `productcode`, `bocode`, `fieldcode`, `required`, `tabindex`, `lookupsource`) VALUES('0','1','TMS','wb_waybill','totalCalFeeMode','0','0',NULL);
