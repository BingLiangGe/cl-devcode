delete from `cl_wms`.`pub_warehousetype` where tenantid = 63;
insert into `cl_wms`.`pub_warehousetype` (`tenantid`, `warehousetypecode`, `warehousetypename`, `parentid`, `length`, `validchars`, `selfcontain`, `remark`) values('63','1','仓库',NULL,'1','3','0',NULL);
insert into `cl_wms`.`pub_warehousetype` (`tenantid`, `warehousetypecode`, `warehousetypename`, `parentid`, `length`, `validchars`, `selfcontain`, `remark`) values('63','2','区域','1','1','3','0',NULL);
insert into `cl_wms`.`pub_warehousetype` (`tenantid`, `warehousetypecode`, `warehousetypename`, `parentid`, `length`, `validchars`, `selfcontain`, `remark`) values('63','3','库区','2','1','3','0',NULL);
insert into `cl_wms`.`pub_warehousetype` (`tenantid`, `warehousetypecode`, `warehousetypename`, `parentid`, `length`, `validchars`, `selfcontain`, `remark`) values('63','4','巷道','3','2','3','0',NULL);
