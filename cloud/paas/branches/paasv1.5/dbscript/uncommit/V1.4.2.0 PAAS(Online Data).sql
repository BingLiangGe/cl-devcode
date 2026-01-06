
-- V 1.4.2.0----------------------------------------------------------------------------------------------
USE `cl_paas`;

-- 所有租户bo_bizfieldmeta里添加预付款recordno字段 ----------------------------------------------------------
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) select t.tenantid, 'TMS', 'fin_advancerecord', 'recordNo', '预付款记录号', NULL, 0, 'S', 'recordno', 45, 0, 0, 10, NULL, 0, 0, 0, 0, 1, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, 0, NULL, 0, 0, NULL, 0, NULL, NULL, NULL, 'recordno'from cl_paas.sys_tenant t; ;



-- 配载对象增加车辆编号属性（所有租户）-----------------------------------------------------------------------------------------------------------------
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) select t.tenantid, 'TMS', 'sw_stowage', 'truckNo', '车辆编号', NULL, 0, 'S', 'truckno', 60, 0, 0, 10, NULL, 0, 0, 0, 0, 1, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, 0, NULL, 0, 0, NULL, 0, NULL, NULL, NULL, 'truckNo'from cl_paas.sys_tenant t;



-- 统一消息服务的脚本
-- 更新登录日志表中新增字段的数据
UPDATE `cl_paas`.`log_loginlog` INNER JOIN `cl_paas`.`pub_user` ON `cl_paas`.`log_loginlog`.tenantid = `cl_paas`.`pub_user`.tenantid AND `cl_paas`.`log_loginlog`.userid = `cl_paas`.`pub_user`.userid
SET clienttype = 'B', `cl_paas`.`log_loginlog`.branchcode = `cl_paas`.`pub_user`.branchcode;

-- bug2944 问题件类型>是否系统数据，应显示“是，否”
UPDATE `cl_paas`.bo_bizfieldmeta SET editcontrol = 'DBSelect',lookupsource = 'dsSysDefined' WHERE bocode = 'pub_troubletype' AND fieldcode = 'sysDefined';

-- bug3022 用户定义功能中编辑时密码禁止编辑
UPDATE `cl_paas`.bo_bizobjectmeta SET contextrule = '[{"status": ["update","other"],"rules":[{"field":"userCode","meta":{"disabled":true}},{"field":"password","meta":{"disabled":true}}]},{"status": ["insert"],"rules":[{"field":"userCode","meta":{"disabled":false}}]},{"condition": "[branchCode]","rules": [{"field": "staffId", "lookup": {"fixedFilter": "[branchCode] == \\"${branchCode}\\""}}]}]' WHERE bocode = 'pub_user';



-- PDA基础数据更新时，客户与员工按当前网点更新
UPDATE `cl_paas`.bo_cacheconfig SET datarange = 1 WHERE bocode in('pub_customer','pub_staff') AND location = 'M';



-- 新增租户时很多页面打不开的bug的脚本：
UPDATE `cl_paas`.bo_cacheconfig SET productcode = 'PAAS' WHERE tenantid = 0 AND bocode = 'bo_bizobjectmeta' AND location = 'M'; 

	

	
-- bug2983 移除客户类型、车辆类型的财务中心字段【需要手工删除线上的数据】 
DELETE FROM `cl_paas`.`bo_bizfieldmeta` WHERE bocode = 'pub_customertype' AND fieldcode = 'branchCode'; 
DELETE FROM `cl_paas`.`bo_bizfieldmeta` WHERE bocode = 'pub_vehicletype' AND fieldcode = 'branchCode'; 

UPDATE `cl_paas`.`bo_bizfieldmeta` SET uniqued = 1 WHERE bocode = 'pub_customertype' AND fieldcode = 'customerTypeCode'; 
UPDATE `cl_paas`.`bo_bizfieldmeta` SET uniqued = 1 WHERE bocode = 'pub_customertype' AND fieldcode = 'customerTypeName'; 

UPDATE `cl_paas`.`bo_bizfieldmeta` SET uniqued = 1 WHERE bocode = 'pub_vehicletype' AND fieldcode = 'vehicleTypeCode'; 
UPDATE `cl_paas`.`bo_bizfieldmeta` SET uniqued = 1 WHERE bocode = 'pub_vehicletype' AND fieldcode = 'vehicleTypeName';




-- BUG 2986物料维护>重复编码也能够添加成功---------------------------------
UPDATE cl_paas.bo_bizfieldmeta SET uniqued=1 WHERE bocode='pub_material' AND (fieldcode='materialCode' OR fieldcode='materialName'); 
UPDATE cl_paas.bo_bizobjectmeta SET contextrule = '[{"status": ["update","other"],"rules":[{"field":"materialCode","meta":{"disabled":true}}]},{"status": ["insert"],"rules":[{"field":"materialCode","meta":{"disabled":false}}]}]' WHERE bocode='pub_material';

