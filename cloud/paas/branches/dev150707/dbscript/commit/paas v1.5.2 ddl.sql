use `cl_paas`;

update cl_paas.bo_bizobjectmeta set productcode = '' where productcode is null;
update cl_paas.bo_bizfieldmeta set productcode = '' where productcode is null;


ALTER TABLE `cl_paas`.`bo_bizobjectmeta` 
DROP PRIMARY KEY,
ADD PRIMARY KEY (`tenantid`,`prductcode`, `bocode`);

ALTER TABLE `cl_paas`.`bo_bizfieldmeta` 
DROP PRIMARY KEY,
ADD PRIMARY KEY (`tenantid`,`prductcode`, `bocode`, `fieldcode`, `fieldtype`);
