DROP VIEW IF EXISTS `cl_tms`.`import_excel` ;
USE `cl_tms`;
CREATE 
     OR REPLACE ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_importexcel` AS
    select distinct
        `e`.`configid` AS `configId`,
        `e`.`tenantid` AS `tenantId`,
        `e`.`businesstype` AS `businessType`,
        `e`.`bocode` AS `boCode`,
        `e`.`fieldcode` AS `fieldCode`,
        `e`.`required` AS `required`,
        `e`.`tabindex` AS `tabIndex`,
        `e`.`lookupsource` AS `lookupSource`,
        `t`.`fieldname` AS `fieldName`
    from
        (`cl_tms`.`bo_bizconfig` `e`
        left join `cl_tms`.`bo_bizfieldmeta` `t` ON (((`e`.`fieldcode` = `t`.`fieldcode`)
            and (`t`.`bocode` in ('wb_waybill' , 'wb_waybillgoods')))))
    where
        (`e`.`businesstype` = 2);


UPDATE cl_tms.bo_bizobjectmeta SET bocode='view_importexcel' WHERE bocode='import_excel';

UPDATE cl_tms.bo_bizfieldmeta SET bocode='view_importexcel' WHERE bocode='import_excel';


DROP VIEW IF EXISTS `cl_tms`.`view_stowagelist` ;
USE `cl_tms`;
CREATE 
    ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_stowagelist` AS
    select 
        `sw`.`tenantid` AS `tenantid`,
        `sw`.`prestowageno` AS `prestowageno`,
        (case `sw`.`stowagetype`
            when 1 then '预配载确认'
            when 2 then '事后配载'
        end) AS `stowagetype`,
        (case `sw`.`jobtype`
            when 1 then '干线'
            when 2 then '短驳'
        end) AS `jobtype`,
        `sw`.`stowageno` AS `stowageno`,
        `sw`.`transportjobno` AS `transportjobno`,
        `sw`.`etd` AS `etd`,
        `sw`.`eta` AS `eta`,
        `pubbd`.`branchname` AS `depaturebranch`,
        (select fn_getbranchnames(`sw`.`viabranch`, `sw`.`tenantid`)) AS `viabranch`,
        `pubbt`.`branchname` AS `targetbranch`,
        `sw`.`vehiclesupplierid` AS `vehiclesupplierid`,
        `sw`.`vehiclesupplier` AS `vehiclesupplier`,
        `sw`.`contactor` AS `contactor`,
        `sw`.`tel` AS `tel`,
        `sw`.`vehicleno` AS `vehicleno`,
        `sw`.`vehiclelicense` AS `vehiclelicense`,
        `sw`.`driver` AS `driver`,
        `sw`.`vehiclelicensename` AS `vehiclelicensename`,
        `sw`.`vehiclelicenseattach` AS `vehiclelicenseattach`,
        `sw`.`drivinglicense` AS `drivinglicense`,
        `sw`.`drivinglicensename` AS `drivinglicensename`,
        `sw`.`drivinglicenseattach` AS `drivinglicenseattach`,
        `pubbs`.`branchname` AS `branchcode`,
        `sw`.`remark` AS `remark`,
        `pubu`.`username` AS `creator`,
        `sw`.`createtime` AS `createtime`
    from
        ((((`sw_stowage` `sw`
        left join `pub_branch` `pubbt` ON (((`sw`.`tenantid` = `pubbt`.`tenantid`)
            and (`sw`.`targetbranch` = `pubbt`.`branchcode`))))
        left join `pub_branch` `pubbd` ON (((`sw`.`tenantid` = `pubbd`.`tenantid`)
            and (`sw`.`depaturebranch` = `pubbd`.`branchcode`))))
        left join `pub_branch` `pubbs` ON (((`sw`.`tenantid` = `pubbs`.`tenantid`)
            and (`sw`.`branchcode` = `pubbs`.`branchcode`))))
        left join `pub_user` `pubu` ON (((`sw`.`creator` = `pubu`.`userid`)
            and (`sw`.`tenantid` = `pubu`.`tenantid`))));
			
		
	
DROP VIEW IF EXISTS `cl_tms`.`view_stowagesubdetaillist` ;
USE `cl_tms`;	
	CREATE 
    ALGORITHM = UNDEFINED 
    DEFINER = `tms`@`%` 
    SQL SECURITY DEFINER
VIEW `cl_tms`.`view_stowagesubdetaillist` AS
    select 
        `sw`.`tenantid` AS `tenantid`,
        `sw`.`prestowageno` AS `prestowageno`,
        `std`.`billdetailid` AS `billdetailid`,
        `sw`.`stowageno` AS `stowageno`,
        `sws`.`waybillno` AS `waybillno`,
        (case `sw`.`stowagetype`
            when 1 then '预配载确认'
            when 2 then '事后配载'
        end) AS `stowagetype`,
        (case `sw`.`jobtype`
            when 1 then '干线'
            when 2 then '短驳'
        end) AS `jobtype`,
        `sw`.`etd` AS `etd`,
        `sw`.`eta` AS `eta`,
        `pubbd`.`branchname` AS `depaturebranch`,
        (select fn_getbranchnames(`sw`.`viabranch`, `sw`.`tenantid`)) AS `viabranch`,
        `pubbt`.`branchname` AS `targetbranch`,
        `sw`.`vehiclesupplier` AS `vehiclesupplier`,
        `sw`.`contactor` AS `contactor`,
        `sw`.`tel` AS `tel`,
        `sw`.`vehicleno` AS `vehicleno`,
        `sw`.`driver` AS `driver`,
        `pubbs`.`branchname` AS `createbranch`,
        `sw`.`remark` AS `remark`,
        `pubu`.`username` AS `creator`,
        `sw`.`createtime` AS `createtime`,
        `wbwg`.`goodsname` AS `goodsname`,
        `sws`.`quantity` AS `quantity`,
        `sws`.`volume` AS `volume`,
        `sws`.`weight` AS `weight`,
        `pubt`.`transporttypename` AS `transporttypeid`,
        `pubs`.`shippingmethodname` AS `shippingmethodid`,
        `pubp`.`pickupmethodname` AS `pickupmethodid`,
        `wb`.`receivercustomer` AS `receivercustomer`,
        `pubw`.`branchname` AS `senderbranch`,
        `pubd`.`destinationname` AS `receiverdestination`,
        `pubr`.`branchname` AS `receiverbranch`,
        `std`.`quantity` AS `arrivalcount`,
        `std`.`volume` AS `arrivalvolume`,
        `std`.`weight` AS `arrivalweight`,
        `std`.`deliveryno` AS `deliveryno`,
        (select 
                sum(`swf`.`amount`)
            from
                `sw_stowagefee` `swf`
            where
                ((`swf`.`tenantid` = `sw`.`tenantid`)
                    and (`swf`.`stowageno` = `sw`.`stowageno`))) AS `totalfee`
    from
        ((((((((((((((`sw_stowage` `sw`
        left join `pub_branch` `pubbt` ON (((`sw`.`tenantid` = `pubbt`.`tenantid`)
            and (`sw`.`targetbranch` = `pubbt`.`branchcode`))))
        left join `pub_branch` `pubbd` ON (((`sw`.`tenantid` = `pubbd`.`tenantid`)
            and (`sw`.`depaturebranch` = `pubbd`.`branchcode`))))
        left join `pub_branch` `pubbs` ON (((`sw`.`tenantid` = `pubbs`.`tenantid`)
            and (`sw`.`branchcode` = `pubbs`.`branchcode`))))
        left join `sw_stowagesubdetail` `sws` ON (((`sws`.`tenantid` = `sw`.`tenantid`)
            and (`sws`.`stowageno` = `sw`.`stowageno`))))
        left join `wb_waybillgoods` `wbwg` ON (((`wbwg`.`tenantid` = `sw`.`tenantid`)
            and (`wbwg`.`billdetailid` = `sws`.`billdetailid`))))
        left join `pub_user` `pubu` ON (((`sw`.`creator` = `pubu`.`userid`)
            and (`sw`.`tenantid` = `pubu`.`tenantid`))))
        left join `wb_waybill` `wb` ON (((`sws`.`waybillno` = `wb`.`waybillno`)
            and (`sw`.`tenantid` = `wb`.`tenantid`))))
        left join `pub_transporttype` `pubt` ON (((`pubt`.`transporttypeid` = `wb`.`transporttypeid`)
            and (`pubt`.`tenantid` = `sw`.`tenantid`))))
        left join `pub_shippingmethod` `pubs` ON (((`pubs`.`tenantid` = `sw`.`tenantid`)
            and (`pubs`.`shippingmethodid` = `wb`.`shippingmethodid`))))
        left join `pub_pickupmethod` `pubp` ON (((`pubp`.`tenantid` = `sw`.`tenantid`)
            and (`pubp`.`pickupmethodid` = `wb`.`pickupmethodid`))))
        left join `pub_branch` `pubw` ON (((`pubw`.`tenantid` = `sw`.`tenantid`)
            and (`pubw`.`branchcode` = `wb`.`senderbranch`))))
        left join `pub_branch` `pubr` ON (((`pubr`.`tenantid` = `sw`.`tenantid`)
            and (`pubr`.`branchcode` = `wb`.`receiverbranch`))))
        left join `pub_destination` `pubd` ON (((`pubd`.`tenantid` = `sw`.`tenantid`)
            and (`pubd`.`destinationcode` = `wb`.`receiverdestination`))))
        left join `st_deliverydetail` `std` ON (((`std`.`tenantid` = `sw`.`tenantid`)
            and (`std`.`waybillno` = `wb`.`waybillno`)
            and (`std`.`billdetailid` = `wbwg`.`billdetailid`))));
					

UPDATE `cl_tms`.`bo_bizfieldmeta` SET `regularexpr` = '^[0-9\(\),/|\-]{0,30}$',`regularmessage` = '联系电话格式不正确' WHERE
      	`bocode` = 'sys_tenant' AND `fieldcode` = 'officePhone' AND `fieldtype` = '0';
	
ALTER TABLE `cl_tms`.`sys_tenant` 
CHANGE COLUMN `tenantshortcode` `tenantshortcode` VARCHAR(10) NOT NULL COMMENT 'tenantShortCode#租户代号#用于系统单号的生成。  仅英文字母组成。' ;

DELETE FROM cl_tms.bo_bizmodule WHERE tenantid<>2;
UPDATE cl_tms.bo_bizmodule SET tenantid=0 WHERE tenantid=2;
UPDATE bo_bizobjectmeta SET moduleid=3 WHERE moduleid IS NULL;


-- --------------------------------------------------------------------------------
-- Routine DDL
-- Note: comments before and after the routine body will not be stored by the server
-- --------------------------------------------------------------------------------
DELIMITER $$

CREATE DEFINER=`admin`@`%` FUNCTION `fn_getbranchnames`(branchcodes varchar(2000),tenant int) RETURNS varchar(4000) CHARSET utf8
BEGIN
declare _branchname  varchar(60);         -- 网点名称  
declare _branchcode  varchar(30);     -- 网点代码   
declare branchnames varchar(4000);   -- 网点名称集合

set branchnames='';

while (LOCATE(',',branchcodes)>0) do

  set _branchcode=substring(branchcodes,1,LOCATE(',',branchcodes)-1);

  select branchname into _branchname from pub_branch where tenantid=tenant and branchcode=_branchcode;

  if (length(branchnames)=0) then
    set branchnames=_branchname;
  else
    set branchnames=concat(branchnames,',',_branchname);
  end if;

  set branchcodes = substring(branchcodes,LOCATE(',',branchcodes)+1) ;

   if (LOCATE(',',branchcodes)=0 ) then
     select branchname into _branchname from pub_branch where tenantid=tenant and branchcode=branchcodes;
     set branchnames=concat(branchnames,',',_branchname);
   end if;

end while;

RETURN branchnames;

END