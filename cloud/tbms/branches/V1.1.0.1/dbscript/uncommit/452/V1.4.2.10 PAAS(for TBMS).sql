use cl_paas;


-- TMS打印设置修改BUG(3517)总保费字段显示
UPDATE cl_paas.bo_bizconfig SET fieldcode='totalInsurance' WHERE fieldcode='totalinsurance' and productcode='TMS';
		
-- #########################################################################################################

		
-- 给TSA端配置缓存：支付方式、结算类型、运输类型、目的地、包装类型、服务费（保险费率）、租户参数设置
insert into cl_paas.bo_cacheconfig(tenantid,productcode,bocode,location,updatealone,datarange) values(0,'PAAS','pub_paymethod','M',0,0);
insert into cl_paas.bo_cacheconfig(tenantid,productcode,bocode,location,updatealone,datarange) values(0,'PAAS','pub_settlementtype','M',0,0);
insert into cl_paas.bo_cacheconfig(tenantid,productcode,bocode,location,updatealone,datarange) values(0,'PAAS','pub_transporttype','M',0,0);
insert into cl_paas.bo_cacheconfig(tenantid,productcode,bocode,location,updatealone,datarange) values(0,'PAAS','pub_destination','M',0,0);
insert into cl_paas.bo_cacheconfig(tenantid,productcode,bocode,location,updatealone,datarange) values(0,'TMS','pub_packagetype','M',0,0);
insert into cl_paas.bo_cacheconfig(tenantid,productcode,bocode,location,updatealone,datarange) values(0,'TMS','pub_servicefee','M',0,0);
insert into cl_paas.bo_cacheconfig(tenantid,productcode,bocode,location,updatealone,datarange) values(0,'TMS','pub_tenantsetting','M',0,0);

-- #########################################################################################################


INSERT INTO `cl_paas`.`bo_sequencerule` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `ruleversion`, `startdate`, `enddate`, `purpose`, `remark`) 
SELECT tenantid,'TMS', 'wb_waybill_childbill', 'childbill', NULL, NULL, NULL, NULL, '运单子单号' 
FROM cl_paas.sys_tenant; 

INSERT INTO cl_paas.bo_sequenceruleitem (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) 
SELECT tenantid, ruleid, '1', 'F', 'waybillNo,0' FROM cl_paas.bo_sequencerule WHERE productcode='TMS' AND bocode='wb_waybill_childbill'; 

INSERT INTO cl_paas.bo_sequenceruleitem (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) 
SELECT tenantid, ruleid, '2', 'T', '-' FROM cl_paas.bo_sequencerule WHERE productcode='TMS' AND bocode='wb_waybill_childbill'; 

INSERT INTO cl_paas.bo_sequenceruleitem (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) 
SELECT tenantid, ruleid, '3', 'T', 'Q' FROM cl_paas.bo_sequencerule WHERE productcode='TMS' AND bocode='wb_waybill_childbill'; 

INSERT INTO cl_paas.bo_sequenceruleitem (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) 
SELECT tenantid, ruleid, '4', 'T', '-' FROM cl_paas.bo_sequencerule WHERE productcode='TMS' AND bocode='wb_waybill_childbill'; 

INSERT INTO cl_paas.bo_sequenceruleitem (`tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) 
SELECT tenantid, ruleid, '5', 'T', 'N' FROM cl_paas.bo_sequencerule WHERE productcode='TMS' AND bocode='wb_waybill_childbill';

-- #########################################################################################################


-- 修改货物详情货物名称所带出数据参数值
UPDATE cl_paas.bo_bizfieldmeta SET 
lookupparam='{"returnFieldMap":{"goodsName":"goodsName","goodsTypeId":"goodsTypeId","packageTypeId":"packageTypeId","calFeeMode":"weighingMethodId"}}'
WHERE productcode = 'TMS' AND bocode = 'wb_waybillgoods' AND fieldcode = 'goodsId';

-- #########################################################################################################

-- 修改单号规则表中分隔符字段值
UPDATE cl_paas.bo_sequenceruleitem SET itemarg='-' WHERE 
ruleid in (SELECT ruleid FROM cl_paas.bo_sequencerule WHERE bocode='wb_waybill_childbill') AND itemorder=2;

-- #########################################################################################################

-- 将运单货物明细的件数的长度限制改为5位数字；
update cl_paas.bo_bizfieldmeta
set datarange='{"min": 0, "max": 99999}'
where productcode='TMS' and bocode='wb_waybillgoods'
and fieldcode='quantity';
-- #########################################################################################################


