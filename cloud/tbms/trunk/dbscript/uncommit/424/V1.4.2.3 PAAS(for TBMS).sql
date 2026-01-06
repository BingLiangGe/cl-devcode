use cl_paas;


-- 补全业务对象pub_fee缺失的产品代码
UPDATE cl_paas.bo_bizfieldmeta SET productcode = 'TMS' WHERE bocode = 'pub_fee' AND fieldcode = 'sysDefined';

-- 补全业务属性sysDefined字段数据
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES ('60', 'TMS', 'pub_fee', 'sysDefined', NULL, '是否系统字段', NULL, '0', 'N', 'sysdefined', '4', '0', '10', '10', NULL, '0', '1', '1', '0', '1', NULL, NULL, NULL, '0', '0', NULL, NULL, NULL, 'DBSelect', NULL, NULL, NULL, 'dsSysDefined', NULL, NULL, NULL, NULL, NULL, NULL, '0', '0', NULL, '0', '0', NULL, '0', NULL, NULL, NULL, NULL);

-- 更新业务对象pub_servicefee无唯一性字段，由代码去控制费用名称的唯一性
UPDATE cl_paas.bo_bizfieldmeta SET uniqued = 0 WHERE bocode = 'pub_servicefee' AND productcode = 'TMS';



-- 线上禁止显示监控、物料的菜单，取消各租户对这些菜单的权限
delete from cl_paas.auth_permission where productcode='TMS'  and bocode in 
(select bocode from cl_paas.ui_menu where productcode='TMS' and menuname in ('库存监控','物料申购','物料申购审核','物料发放','物料发放查询','入库登记','入库查询','库存查询'));
