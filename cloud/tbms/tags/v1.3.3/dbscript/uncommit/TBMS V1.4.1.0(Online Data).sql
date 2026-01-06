
-- V 1.4.1.0----------------------------------------------------------------------------------------------

-- 修改用户定义页面的员工为必填；
UPDATE cl_paas.bo_bizfieldmeta SET required = 1, displayorder = 3 WHERE bocode = 'pub_user' AND fieldcode = 'staffId' AND fieldtype = 0 ;
-----------------------------------------------------------------------------------------------------------------------------------



-- 配载清单视图修改1----------------------------------------------------------------------------------------------
create or replace view cl_tms.view_stowagesubdetaillist as
SELECT `sw`.`tenantid` AS `tenantid`,`sw`.`prestowageno` AS `prestowageno`,`wbwg`.`billdetailid` AS `billdetailid`,`sw`.`stowageno` AS `stowageno`,`sws`.`waybillno` AS `waybillno`,(CASE `sw`.`stowagetype` WHEN 1 THEN '预配载确认' WHEN 2 THEN '事后配载' END) AS `stowagetype`,(CASE `sw`.`jobtype` WHEN 1 THEN '干线' WHEN 2 THEN '短驳' END) AS `jobtype`,`sw`.`etd` AS `etd`,`sw`.`eta` AS `eta`,`sw`.`depaturebranch` AS `depaturebranch`,`sw`.`viabranch` AS `viabranch`,`sw`.`targetbranch` AS `targetbranch`,`sw`.`vehiclesupplier` AS `vehiclesupplier`,`sw`.`contactor` AS `contactor`,`sw`.`tel` AS `tel`,`sw`.`vehicleno` AS `vehicleno`,`sw`.`driver` AS `driver`,`sw`.`branchcode` AS `createbranch`,`sw`.`remark` AS `remark`,`sw`.`creator` AS `creator`,`sw`.`createtime` AS `createtime`,`wbwg`.`goodsname` AS `goodsname`,`sws`.`quantity` AS `quantity`,`sws`.`volume` AS `volume`,`sws`.`weight` AS `weight`,`wb`.`transporttypeid` AS `transporttypeid`,`wb`.`shippingmethodid` AS `shippingmethodid`,`pubp`.`pickupmethodname` AS `pickupmethodid`,`wb`.`receivercustomer` AS `receivercustomer`,`wb`.`senderbranch` AS `senderbranch`,`wb`.`receiverdestination` AS `receiverdestination`,`wb`.`receiverbranch` AS `receiverbranch`,(
SELECT SUM(`swf`.`amount`)
FROM `sw_stowagefee` `swf`
WHERE ((`swf`.`tenantid` = `sw`.`tenantid`) AND (`swf`.`stowageno` = `sw`.`stowageno`))) AS `totalfee`
FROM (((((`sw_stowage` `sw`
LEFT JOIN `sw_stowagesubdetail` `sws` ON(((`sws`.`tenantid` = `sw`.`tenantid`) AND (`sws`.`stowageno` = `sw`.`stowageno`))))
LEFT JOIN `wb_waybillgoods` `wbwg` ON(((`wbwg`.`tenantid` = `sw`.`tenantid`) AND (`wbwg`.`billdetailid` = `sws`.`billdetailid`))))
LEFT JOIN `wb_waybill` `wb` ON(((`sws`.`waybillno` = `wb`.`waybillno`) AND (`sw`.`tenantid` = `wb`.`tenantid`))))
LEFT JOIN `pub_pickupmethod` `pubp` ON(((`pubp`.`tenantid` = `sw`.`tenantid`) AND (`pubp`.`pickupmethodid` = `wb`.`pickupmethodid`)))))

-----------------------------------------------------------------------------------------------------------------------------------


-- 配载清单视图修改2----------------------------------------------------------------------------------------------
delete from cl_paas.bo_bizfieldmeta  where  bocode = 'view_stowagesubdetaillist' and  fieldcode = 'arrivalWeight';
delete from cl_paas.bo_bizfieldmeta  where  bocode = 'view_stowagesubdetaillist' and  fieldcode = 'arrivalVolume';
delete from cl_paas.bo_bizfieldmeta  where  bocode = 'view_stowagesubdetaillist' and  fieldcode = 'arrivalCount';
delete from cl_paas.bo_bizfieldmeta  where  bocode = 'view_stowagesubdetaillist' and  fieldcode = 'deliveryNo';

-----------------------------------------------------------------------------------------------------------------------------------



-- 更正客户类型唯一性校验----------------------------------------------------------------------------------------------
UPDATE cl_paas.bo_bizfieldmeta SET uniqued = 0 WHERE bocode = 'pub_customertype' AND fieldtype = 0;
-----------------------------------------------------------------------------------------------------------------------------------



-- 更正职位类型唯一性校验----------------------------------------------------------------------------------------------
UPDATE cl_paas.bo_bizfieldmeta SET uniqued = 0 WHERE bocode = 'pub_position' AND fieldtype = 0;
-----------------------------------------------------------------------------------------------------------------------------------