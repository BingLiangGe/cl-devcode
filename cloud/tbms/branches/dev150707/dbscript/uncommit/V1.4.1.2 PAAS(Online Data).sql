
-- V 1.4.1.2---------------------------------------------------------------------------------------------
USE `cl_paas`;


--  Bug2505 【生产线上】运单录入>其他费用不合计 --------------------------------------------------------
UPDATE bo_bizfieldmeta  SET aggraded=1  WHERE bocode='wb_waybillfee' AND fieldcode='amount'; 



--  清除其他租户的PDA管理页面权限--------------------------------------------------------
DELETE FROM cl_paas.auth_permission WHERE productcode = 'TMS' AND (bocode = 'pda_device' OR bocode='pda_privilege' OR bocode='pda_tenant_privilege') AND tenantid != 0;
 
 
 
 
-- 初始化各租户的单号规则--------------------------------------------------------
  /*
删除除租户ID为47以外的所有租户的单号规则
*/
DELETE FROM `cl_paas`.`bo_sequence` where productcode='TMS' and tenantid<>47 ;
delete from `cl_paas`.`bo_sequenceruleitem` where tenantid<>47;
delete from `cl_paas`.`bo_sequencerule` where productcode='TMS' and tenantid<>47;

  /*
收款单号
*/
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `remark`) select t.tenantid, 'TMS', 'fin_collectorder', 'collectorderno', '收款单号' from cl_paas.sys_tenant t where t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 1, 'T', 'SK' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='fin_collectorder' and fieldcode='collectorderno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 2, 'F', 'branchCode,0' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='fin_collectorder' and fieldcode='collectorderno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 3, 'F', 'systemDate,1,yyyyMMdd' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='fin_collectorder' and fieldcode='collectorderno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 4, 'S', '3' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='fin_collectorder' and fieldcode='collectorderno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 


/*
预付款单号 
*/
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `remark`) select t.tenantid, 'TMS', 'fin_advancerecord', 'recordno', '预付款单号' from cl_paas.sys_tenant t where t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 1, 'F', 'branchCode,0' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='fin_advancerecord' and fieldcode='recordno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 2, 'F', 'systemDate,1,yyyyMMddHHmmss' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='fin_advancerecord' and fieldcode='recordno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 3, 'S', '3' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='fin_advancerecord' and fieldcode='recordno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 


/*
预配载单号
*/
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `remark`) select t.tenantid, 'TMS', 'sw_prestowage', 'prestowageno', '预配载单号' from cl_paas.sys_tenant t where t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 1, 'T', 'P' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='sw_prestowage' and fieldcode='prestowageno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 2, 'F', 'branchCode,0' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='sw_prestowage' and fieldcode='prestowageno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 3, 'F', 'systemDate,1,yyyyMMdd' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='sw_prestowage' and fieldcode='prestowageno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 


/*
配载单号
*/
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `remark`) select t.tenantid, 'TMS', 'sw_stowage', 'stowageno', '配载单号' from cl_paas.sys_tenant t where t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 1, 'T', 'S' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='sw_stowage' and fieldcode='stowageno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 2, 'F', 'branchCode,0' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='sw_stowage' and fieldcode='stowageno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 3, 'F', 'systemDate,1,yyyyMMdd' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='sw_stowage' and fieldcode='stowageno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 4, 'S', '3' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='sw_stowage' and fieldcode='stowageno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 


/*
转同行单号
*/
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `remark`) select t.tenantid, 'TMS', 'sw_topeerorder', 'topeerorderno', '转同行单号' from cl_paas.sys_tenant t where t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 1, 'T', 'Z' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='sw_topeerorder' and fieldcode='topeerorderno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 2, 'F', 'branchCode,0' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='sw_topeerorder' and fieldcode='topeerorderno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 3, 'F', 'systemDate,1,yyyyMMdd' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='sw_topeerorder' and fieldcode='topeerorderno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 4, 'S', '3' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='sw_topeerorder' and fieldcode='topeerorderno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 


/*
月结单号
*/
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `remark`) select t.tenantid, 'TMS', 'fin_monthlybill', 'monthlybillno', '月结单号' from cl_paas.sys_tenant t where t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 1, 'S', '8' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='fin_monthlybill' and fieldcode='monthlybillno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 


/*
回复清单号
*/
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `remark`) select t.tenantid, 'TMS', 'fin_backpaidlist', 'backpaidlistno', '回复清单号' from cl_paas.sys_tenant t where t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 1, 'S', '8' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='fin_backpaidlist' and fieldcode='backpaidlistno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 


/*
pub_customer 单号规则
*/
insert into `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`,`remark`) select t.tenantid, 'TMS',  'pub_customer', 'customercode', '客户编号' from cl_paas.sys_tenant t where t.tenantid<>47;
insert into `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) SELECT t.tenantid, b.ruleid, 1, 'S', '5' FROM cl_paas.sys_tenant t LEFT JOIN (SELECT ruleid,tenantid FROM cl_paas.bo_sequencerule WHERE bocode='pub_customer' AND fieldcode='customercode' AND productcode='TMS') b ON t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;


/*
接货派车 单号规则
*/
insert into `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`,`remark`) select t.tenantid, 'TMS',  'wb_pickupdispatch', 'dispatchno', '派车编号' from cl_paas.sys_tenant t where t.tenantid<>47;
insert into `cl_paas`.`bo_sequenceruleitem` (`tenantid`,`ruleid`, `itemorder`, `ruleitem`, `itemarg`) SELECT t.tenantid, b.ruleid, 1, 'T', 'C' FROM cl_paas.sys_tenant t LEFT JOIN (SELECT ruleid,tenantid FROM cl_paas.bo_sequencerule WHERE bocode='wb_pickupdispatch' AND fieldcode='dispatchno' AND productcode='TMS') b ON t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;
insert into `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) SELECT t.tenantid, b.ruleid, 2, 'F', 'branchCode,0' FROM cl_paas.sys_tenant t LEFT JOIN (SELECT ruleid,tenantid FROM cl_paas.bo_sequencerule WHERE bocode='wb_pickupdispatch' AND fieldcode='dispatchno' AND productcode='TMS') b ON t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;
insert into `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) SELECT t.tenantid, b.ruleid, 3, 'F', 'systemDate,1,yyyyMMdd' FROM cl_paas.sys_tenant t LEFT JOIN (SELECT ruleid,tenantid FROM cl_paas.bo_sequencerule WHERE bocode='wb_pickupdispatch' AND fieldcode='dispatchno' AND productcode='TMS') b ON t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;
insert into `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) SELECT t.tenantid, b.ruleid, 4, 'S', '3' FROM cl_paas.sys_tenant t LEFT JOIN (SELECT ruleid,tenantid FROM cl_paas.bo_sequencerule WHERE bocode='wb_pickupdispatch' AND fieldcode='dispatchno' AND productcode='TMS') b ON t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;


/* 
*物料发放序号生成 
*/ 
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `remark`) select t.tenantid, 'TMS', 'ma_materialrelease', 'releaseno', '物料发放流水号' from cl_paas.sys_tenant t where t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 1, 'F', 'systemDate,1,yyyyMMdd' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='ma_materialrelease' and fieldcode='releaseno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 2, 'S', '4' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='ma_materialrelease' and fieldcode='releaseno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 


/* 
*生成入库序号 
*/ 
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `remark`) select t.tenantid, 'TMS', 'ma_materialreceipt_add', 'receiptsno', '入库登记流水号' from cl_paas.sys_tenant t where t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 1, 'F', 'systemDate,1,yyyyMMdd' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='ma_materialreceipt_add' and fieldcode='receiptsno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 2, 'S', '4' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='ma_materialreceipt_add' and fieldcode='receiptsno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47; 


/*
送货单号
*/
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`,  `bocode`, `fieldcode`, `remark`) select t.tenantid, 'TMS',  'st_delivery', 'deliveryno', '送货单号' from cl_paas.sys_tenant t where t.tenantid<>47;
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 1, 'T', 'D' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='st_delivery' and fieldcode='deliveryno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 2, 'F', 'branchCode,0' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='st_delivery' and fieldcode='deliveryno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 3, 'F', 'systemDate,1,yyyyMMdd' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='st_delivery' and fieldcode='deliveryno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 4, 'S', '3' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='st_delivery' and fieldcode='deliveryno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;


/*
投诉登记流水号
*/
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `remark`) select t.tenantid, 'TMS',  'wb_complaint_add', 'complaintno', '投诉登记流水号' from cl_paas.sys_tenant t where t.tenantid<>47;
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 1, 'F', 'systemDate,1,yyyyMMdd' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='wb_complaint_add' and fieldcode='complaintno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 2, 'S', '5' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='wb_complaint_add' and fieldcode='complaintno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;


/*
对账单流水号
*/
INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `remark`) select t.tenantid, 'TMS', 'fin_accountsheet', 'sheetno', '投诉登记流水号' from cl_paas.sys_tenant t where t.tenantid<>47;
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 1, 'F', 'systemDate,1,yyyyMMdd' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='fin_accountsheet' and fieldcode='sheetno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;
INSERT INTO `cl_paas`.`bo_sequenceruleitem` (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) select t.tenantid, b.ruleid, 2, 'S', '5' from cl_paas.sys_tenant t left join (select ruleid,tenantid from bo_sequencerule where bocode='fin_accountsheet' and fieldcode='sheetno' AND productcode='TMS') b on t.tenantid = b.tenantid WHERE b.ruleid IS NOT NULL and t.tenantid<>47;

