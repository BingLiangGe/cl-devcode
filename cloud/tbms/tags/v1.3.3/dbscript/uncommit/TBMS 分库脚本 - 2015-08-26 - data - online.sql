SET FOREIGN_KEY_CHECKS=0;
USE cl_paas;

-- ----------------------------
-- Records of auth_delegation
-- ----------------------------
INSERT INTO `cl_paas`.`auth_delegation`(`delegationid`, `tenantid`, `fromuserid`, `touserid`, `starttime`, `endtime`, `state`, `createtime`) SELECT `delegationid`, `tenantid`, `fromuserid`, `touserid`, `starttime`, `endtime`, `state`, `createtime` FROM `cl_tms`.`auth_delegation`;

-- ----------------------------
-- Records of auth_permission
-- ----------------------------
INSERT INTO `cl_paas`.`auth_permission`(permissionid,tenantid,ownertype,owner,bocode,actioncode,state) SELECT permissionid,tenantid,ownertype,owner,bocode,actioncode,state FROM `cl_tms`.`auth_permission`;

-- ----------------------------
-- Records of auth_role
-- ----------------------------
INSERT INTO `cl_paas`.`auth_role`(`roleid`, `tenantid`, `branchcode`, `rolename`, `remark`, `createtime`, `state`, `creator`, `delflag`) SELECT `roleid`, `tenantid`, `branchcode`, `rolename`, `remark`, `createtime`, `state`, `creator`, `delflag` FROM `cl_tms`.`auth_role`;

-- ----------------------------
-- Records of auth_userrole
-- ----------------------------
INSERT INTO `cl_paas`.`auth_userrole`(`roleid`, `userid`) SELECT `roleid`, `userid` FROM `cl_tms`.`auth_userrole`;

-- ----------------------------
-- Records of bo_bizaction
-- ----------------------------
INSERT INTO `cl_paas`.`bo_bizaction`(`tenantid`, `bocode`, `actioncode`, `actionname`, `remark`) SELECT `tenantid`, `bocode`, `actioncode`, `actionname`, `remark` FROM `cl_tms`.`bo_bizaction`;

-- ----------------------------
-- Records of bo_bizconfig
-- ----------------------------
INSERT INTO `cl_paas`.`bo_bizconfig`(`configid`, `tenantid`, `businesstype`, `bocode`, `fieldcode`, `required`, `tabindex`, `lookupsource`) SELECT `configid`, `tenantid`, `businesstype`, `bocode`, `fieldcode`, `required`, `tabindex`, `lookupsource` FROM `cl_tms`.`bo_bizconfig`;

-- ----------------------------
-- Records of bo_bizconfignavigate
-- ----------------------------
INSERT INTO `cl_paas`.`bo_bizconfignavigate`(`navigateid`, `tenantid`, `ownertype`, `owner`, `configid`, `trackable`, `navigational`) SELECT `navigateid`, `tenantid`, `ownertype`, `owner`, `configid`, `trackable`, `navigational` FROM `cl_tms`.`bo_bizconfignavigate`;

-- ----------------------------
-- Records of bo_bizexporttemplate
-- ----------------------------
INSERT INTO `cl_paas`.`bo_bizexporttemplate`(`exportid`, `tenantid`, `ownertype`, `owner`, `bocode`, `fieldcode`, `templatename`, `tabindex`) SELECT `exportid`, `tenantid`, `ownertype`, `owner`, `bocode`, `fieldcode`, `templatename`, `tabindex` FROM `cl_tms`.`bo_bizexporttemplate`;

-- ----------------------------
-- Records of bo_bizfieldmeta
-- ----------------------------
INSERT INTO `cl_paas`.`bo_bizfieldmeta`(`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) SELECT `tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark` FROM `cl_tms`.`bo_bizfieldmeta`;

-- ----------------------------
-- Records of bo_bizmodule
-- ----------------------------
INSERT INTO `cl_paas`.`bo_bizmodule`(`moduleid`, `tenantid`, `productcode`, `modulecode`, `modulename`, `parentmoduleid`, `remark`) SELECT `moduleid`, `tenantid`, `productcode`, `modulecode`, `modulename`, `parentmoduleid`, `remark` FROM `cl_tms`.`bo_bizmodule`;

-- ----------------------------
-- Records of bo_bizobjectmeta
-- ----------------------------
INSERT INTO `cl_paas`.`bo_bizobjectmeta`(`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) SELECT `tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield` FROM `cl_tms`.`bo_bizobjectmeta`;

-- ----------------------------
-- DELETE Records of bo_bizobjectmeta
-- ----------------------------
DELETE FROM `cl_paas`.`bo_bizobjectmeta` WHERE dbtable = 'bo_changerecordversion';

-- ----------------------------
-- Records of bo_cacheconfig
-- ----------------------------
INSERT INTO `cl_paas`.`bo_cacheconfig`(`tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`) SELECT `tenantid`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields` FROM `cl_tms`.`bo_cacheconfig`;

-- ----------------------------
-- Records of bo_changeversion
-- ----------------------------
INSERT INTO `cl_paas`.`bo_changeversion`(`tenantid`, `bocode`, `version`) SELECT `tenantid`, `bocode`, `version` FROM `cl_tms`.`bo_changeversion`;

-- ----------------------------
-- Records of bo_printsheet
-- ----------------------------
INSERT INTO `cl_paas`.`bo_printsheet`(`printsheetid`, `printsheetname`, `productcode`, `businesstype`) SELECT `printsheetid`, `printsheetname`, `productcode`, `businesstype` FROM `cl_tms`.`bo_printsheet`;

-- ----------------------------
-- Records of bo_sequence
-- ----------------------------
INSERT INTO `cl_paas`.`bo_sequence`(`tenantid`, `bocode`, `fieldcode`, `prefixstr`, `maxsequence`) SELECT `tenantid`, `bocode`, `fieldcode`, `prefixstr`, `maxsequence` FROM `cl_tms`.`bo_sequence`;

-- ----------------------------
-- Records of bo_sequencerule
-- ----------------------------
INSERT INTO `cl_paas`.`bo_sequencerule`(`ruleid`, `tenantid`, `bocode`, `fieldcode`, `ruleversion`, `startdate`, `enddate`, `purpose`, `remark`) SELECT `ruleid`, `tenantid`, `bocode`, `fieldcode`, `ruleversion`, `startdate`, `enddate`, `purpose`, `remark` FROM `cl_tms`.`bo_sequencerule`;

-- ----------------------------
-- Records of bo_sequenceruleitem
-- ----------------------------
INSERT INTO `cl_paas`.`bo_sequenceruleitem`(`ruleitemid`, `tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg`) SELECT `ruleitemid`, `tenantid`, `ruleid`, `itemorder`, `ruleitem`, `itemarg` FROM `cl_tms`.`bo_sequenceruleitem`;

-- ----------------------------
-- Records of log_bizlog
-- ----------------------------
INSERT INTO `cl_paas`.`log_bizlog`(`logid`, `tenantid`, `bocode`, `action`, `keyfield`, `keyvalue`, `operatorid`, `operator`, `operatetime`) SELECT `logid`, `tenantid`, `bocode`, `action`, `keyfield`, `keyvalue`, `operatorid`, `operator`, `operatetime` FROM `cl_tms`.`log_bizlog`;

-- ----------------------------
-- Records of log_bizlogdetail
-- ----------------------------
INSERT INTO `cl_paas`.`log_bizlogdetail`(`tenantid`, `logid`, `fieldcode`, `fieldvalue`, `oldvalue`, `converted`) SELECT `tenantid`, `logid`, `fieldcode`, `fieldvalue`, `oldvalue`, `converted` FROM `cl_tms`.`log_bizlogdetail`;

-- ----------------------------
-- Records of log_loginlog
-- ----------------------------
INSERT INTO `cl_paas`.`log_loginlog`(`logid`, `tenantid`, `userid`, `username`, `usercode`, `logintime`, `logouttime`, `productcode`, `token`, `clientip`) SELECT `logid`, `tenantid`, `userid`, `username`, `usercode`, `logintime`, `logouttime`, `productcode`, `token`, `clientip` FROM `cl_tms`.`log_loginlog`;

-- ----------------------------
-- Records of opr_tenantmodule
-- ----------------------------
INSERT INTO `cl_paas`.`opr_tenantmodule`(`moduleid`, `tenantid`, `bocode`, `actioncode`, `userid`) SELECT `moduleid`, `tenantid`, `bocode`, `actioncode`, `userid` FROM `cl_tms`.`opr_tenantmodule`;

-- ----------------------------
-- Records of pub_branch
-- ----------------------------
INSERT INTO `cl_paas`.`pub_branch`(`tenantid`, `branchcode`, `parentbranch`, `branchname`, `innercode`, `branchtype`, `issettlementcenter`, `settlementcenter`, `largearea`, `province`, `area`, `city`, `district`, `managemode`, `currencyid`, `address`, `chief`, `chieftel`, `servicetel`, `transferpwd`, `remark`, `isenabled`) SELECT `tenantid`, `branchcode`, `parentbranch`, `branchname`, `innercode`, `branchtype`, `issettlementcenter`, `settlementcenter`, `largearea`, `province`, `area`, `city`, `district`, `managemode`, `currencyid`, `address`, `chief`, `chieftel`, `servicetel`, `transferpwd`, `remark`, `isenabled` FROM `cl_tms`.`pub_branch`;

-- ----------------------------
-- Records of pub_bulletin
-- ----------------------------
INSERT INTO `cl_paas`.`pub_bulletin`(`bulletinid`, `tenantid`, `publishbranchcode`, `receivebranchcode`, `bulletinname`, `bulletincontent`, `attachname`, `attachurl`, `creator`, `createtime`, `state`) SELECT `bulletinid`, `tenantid`, `publishbranchcode`, `receivebranchcode`, `bulletinname`, `bulletincontent`, `attachname`, `attachurl`, `creator`, `createtime`, `state` FROM `cl_tms`.`pub_bulletin`;

-- ----------------------------
-- Records of pub_bulletinreadrecord
-- ----------------------------
INSERT INTO `cl_paas`.`pub_bulletinreadrecord`(`recordid`, `tenantid`, `bulletinid`, `branchcode`, `userid`, `readtime`) SELECT `recordid`, `tenantid`, `bulletinid`, `branchcode`, `userid`, `readtime` FROM `cl_tms`.`pub_bulletinreadrecord`;

-- ----------------------------
-- Records of pub_companyarea
-- ----------------------------
INSERT INTO `cl_paas`.`pub_companyarea`(`tenantid`, `areacode`, `areaname`, `arealevel`, `parentarea`, `remark`) SELECT `tenantid`, `areacode`, `areaname`, `arealevel`, `parentarea`, `remark` FROM `cl_tms`.`pub_companyarea`;

-- ----------------------------
-- Records of pub_currency
-- ----------------------------
INSERT INTO `cl_paas`.`pub_currency`(`currencyid`, `tenantid`, `currencycode`, `currencyname`, `rate`, `remark`) SELECT `currencyid`, `tenantid`, `currencycode`, `currencyname`, `rate`, `remark` FROM `cl_tms`.`pub_currency`;

-- ----------------------------
-- Records of pub_customer
-- ----------------------------
INSERT INTO `cl_paas`.`pub_customer`(`customerid`, `tenantid`, `branchcode`, `customercode`, `customername`, `customershortname`, `customertypeid`, `tel`, `chief`, `contactor`, `contacttel`, `salesman`, `settlementtypeid`, `bankaccount`, `settlementperiod`, `settlementfrom`, `receiptprovince`, `receiptcity`, `receiptdistrict`, `receiptplace`, `address`, `maxarreasamount`, `arreasamount`, `remark`) SELECT `customerid`, `tenantid`, `branchcode`, `customercode`, `customername`, `customershortname`, `customertypeid`, `tel`, `chief`, `contactor`, `contacttel`, `salesman`, `settlementtypeid`, `bankaccount`, `settlementperiod`, `settlementfrom`, `receiptprovince`, `receiptcity`, `receiptdistrict`, `receiptplace`, `address`, `maxarreasamount`, `arreasamount`, `remark` FROM `cl_tms`.`pub_customer`;

-- ----------------------------
-- Records of pub_customertype
-- ----------------------------
INSERT INTO `cl_paas`.`pub_customertype`(`customertypeid`, `tenantid`, `branchcode`, `customertypecode`, `customertypename`, `remark`) SELECT `customertypeid`, `tenantid`, `branchcode`, `customertypecode`, `customertypename`, `remark` FROM `cl_tms`.`pub_customertype`;

-- ----------------------------
-- Records of pub_department
-- ----------------------------
INSERT INTO `cl_paas`.`pub_department`(`deptid`, `tenantid`, `deptcode`, `deptname`, `branchcode`, `parentid`, `tel`, `chief`, `remark`) SELECT `deptid`, `tenantid`, `deptcode`, `deptname`, `branchcode`, `parentid`, `tel`, `chief`, `remark` FROM `cl_tms`.`pub_department`;

-- ----------------------------
-- Records of pub_destination
-- ----------------------------
INSERT INTO `cl_paas`.`pub_destination`(`tenantid`, `destinationcode`, `destinationname`, `branchcode`, `province`, `city`, `remark`) SELECT `tenantid`, `destinationcode`, `destinationname`, `branchcode`, `province`, `city`, `remark` FROM `cl_tms`.`pub_destination`;

-- ----------------------------
-- Records of pub_enumvalues
-- ----------------------------
INSERT INTO `cl_paas`.`pub_enumvalues`(`enumid`, `tenantid`, `bocode`, `enumcode`, `enumvalue`) SELECT `enumid`, `tenantid`, `bocode`, `enumcode`, `enumvalue` FROM `cl_tms`.`pub_enumvalues`;

-- ----------------------------
-- Records of pub_paymethod
-- ----------------------------
INSERT INTO `cl_paas`.`pub_paymethod`(`paymethodid`, `paymethodcode`, `paymethodname`, `remark`) SELECT `paymethodid`, `paymethodcode`, `paymethodname`, `remark` FROM `cl_tms`.`pub_paymethod`;

-- ----------------------------
-- Records of pub_position
-- ----------------------------
INSERT INTO `cl_paas`.`pub_position`(`positionid`, `tenantid`, `branchcode`, `positioncode`, `positionname`, `positionlevel`, `deptid`, `remark`, `state`) SELECT `positionid`, `tenantid`, `branchcode`, `positioncode`, `positionname`, `positionlevel`, `deptid`, `remark`, `state` FROM `cl_tms`.`pub_position`;

-- ----------------------------
-- Records of pub_printtemplate
-- ----------------------------
INSERT INTO `cl_paas`.`pub_printtemplate`(`templateid`, `tenantid`, `templatename`, `backimagename`, `backimagenameurl`, `ordertype`, `isdefault`, `remark`, `creator`, `createtime`, `interfaceversion`, `pageheight`, `pagewidth`, `rows`, `columns`, `rowspace`, `columnspace`, `topmargin`, `leftmargin`, `bwidth`, `bheight`, `islabel`) SELECT `templateid`, `tenantid`, `templatename`, `backimagename`, `backimagenameurl`, `ordertype`, `isdefault`, `remark`, `creator`, `createtime`, `interfaceversion`, `pageheight`, `pagewidth`, `rows`, `columns`, `rowspace`, `columnspace`, `topmargin`, `leftmargin`, `bwidth`, `bheight`, `islabel` FROM `cl_tms`.`pub_printtemplate`;

-- ----------------------------
-- Records of pub_printtext
-- ----------------------------
INSERT INTO `cl_paas`.`pub_printtext`(`textid`, `tenantid`, `templateid`, `bocode`, `fieldcode`, `coordinatex`, `coordinatey`, `width`, `visible`, `fontname`, `fontsize`, `fontcolor`, `fontstyle`, `type`, `barcodetype`, `barcodeshowtext`, `height`) SELECT `textid`, `tenantid`, `templateid`, `bocode`, `fieldcode`, `coordinatex`, `coordinatey`, `width`, `visible`, `fontname`, `fontsize`, `fontcolor`, `fontstyle`, `type`, `barcodetype`, `barcodeshowtext`, `height` FROM `cl_tms`.`pub_printtext`;

-- ----------------------------
-- Records of pub_reporttemplate
-- ----------------------------
INSERT INTO `cl_paas`.`pub_reporttemplate`(`reporttemplateid`, `tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml`) SELECT `reporttemplateid`, `tenantid`, `tempaltename`, `tablerelationship`, `createdby`, `createtime`, `templatexml` FROM `cl_tms`.`pub_reporttemplate`;

-- ----------------------------
-- Records of pub_reporttemplatetable
-- ----------------------------
INSERT INTO `cl_paas`.`pub_reporttemplatetable`(`reporttableid`, `reporttemplateid`, `tablename`, `talbealias`, `ismaster`) SELECT `reporttableid`, `reporttemplateid`, `tablename`, `talbealias`, `ismaster` FROM `cl_tms`.`pub_reporttemplatetable`;

-- ----------------------------
-- Records of pub_reportuserdefinedfield
-- ----------------------------
INSERT INTO `cl_paas`.`pub_reportuserdefinedfield`(`reporttemplatedetailid`, `reporttemplateid`, `userdefinedfieddname`, `userdefinedfieldvalue`) SELECT `reporttemplatedetailid`, `reporttemplateid`, `userdefinedfieddname`, `userdefinedfieldvalue` FROM `cl_tms`.`pub_reportuserdefinedfield`;

-- ----------------------------
-- Records of pub_settlementtype
-- ----------------------------
INSERT INTO `cl_paas`.`pub_settlementtype`(`settlementtypeid`, `settlementtypecode`, `settlementtypename`, `remark`) SELECT `settlementtypeid`, `settlementtypecode`, `settlementtypename`, `remark` FROM `cl_tms`.`pub_settlementtype`;

-- ----------------------------
-- Records of pub_shippingmethod
-- ----------------------------
INSERT INTO `cl_paas`.`pub_shippingmethod`(`shippingmethodid`, `tenantid`, `shippingmethodcode`, `shippingmethodname`, `shippingtype`, `remark`) SELECT `shippingmethodid`, `tenantid`, `shippingmethodcode`, `shippingmethodname`, `shippingtype`, `remark` FROM `cl_tms`.`pub_shippingmethod`;

-- ----------------------------
-- 更新Field表中pub_staff的相关属性
-- ----------------------------
UPDATE bo_bizfieldmeta SET required = 0 WHERE bocode = 'pub_staff' AND fieldcode = 'staffTypeId' AND fieldtype = 0;
UPDATE bo_bizfieldmeta SET required = 0 WHERE bocode = 'pub_staff' AND fieldcode = 'sex' AND fieldtype = 0;
UPDATE bo_bizfieldmeta SET required = 0 WHERE bocode = 'pub_staff' AND fieldcode = 'deptId' AND fieldtype = 0;
UPDATE bo_bizfieldmeta SET required = 0 WHERE bocode = 'pub_staff' AND fieldcode = 'mobile' AND fieldtype = 0;
UPDATE bo_bizfieldmeta SET required = 0 WHERE bocode = 'pub_staff' AND fieldcode = 'positionId' AND fieldtype = 0;

-- ----------------------------
-- Records of pub_staff
-- ----------------------------
INSERT INTO `cl_paas`.`pub_staff`(`staffid`, `tenantid`, `staffcode`, `staffname`, `stafftypeid`, `sex`, `birthday`, `branchcode`, `deptid`, `mobile`, `positionid`, `domiciledarea`, `address`, `idnumber`, `pdapwd`, `emergencycontactor`, `emergencycontacttel`, `remark`, `state`, `pushaccount`, `rolename`, `updated`) SELECT `staffid`, `tenantid`, `staffcode`, `staffname`, `stafftypeid`, `sex`, `birthday`, `branchcode`, `deptid`, `mobile`, `positionid`, `domiciledarea`, `address`, `idnumber`, `pdapwd`, `emergencycontactor`, `emergencycontacttel`, `remark`, `state`, `pushaccount`, `rolename`, `updated` FROM `cl_tms`.`pub_staff`;

-- ----------------------------
-- 更新Field表中pub_stafftype的相关属性
-- ----------------------------
DELETE FROM bo_bizfieldmeta WHERE bocode = 'pub_stafftype' AND fieldcode = 'branchCode';

-- ----------------------------
-- Records of pub_stafftype
-- ----------------------------
INSERT INTO `cl_paas`.`pub_stafftype`(`stafftypeid`, `tenantid`, `stafftypecode`, `stafftypename`, `remark`) SELECT `stafftypeid`, `tenantid`, `stafftypecode`, `stafftypename`, `remark` FROM `cl_tms`.`pub_stafftype`;

-- ----------------------------
-- Records of pub_transporttype
-- ----------------------------
INSERT INTO `cl_paas`.`pub_transporttype`(`transporttypeid`, `tenantid`, `transporttypecode`, `transporttypename`, `remark`) SELECT `transporttypeid`, `tenantid`, `transporttypecode`, `transporttypename`, `remark` FROM `cl_tms`.`pub_transporttype`;

-- ----------------------------
-- Records of pub_troubletype
-- ----------------------------
INSERT INTO `cl_paas`.`pub_troubletype`(`troubletypeid`, `tenantid`, `troubletypecode`, `troubletypename`, `remark`, `sysdefined`) SELECT `troubletypeid`, `tenantid`, `troubletypecode`, `troubletypename`, `remark`, `sysdefined` FROM `cl_tms`.`pub_troubletype`;

-- ----------------------------
-- Records of pub_user
-- ----------------------------
INSERT INTO `cl_paas`.`pub_user`(`userid`, `tenantid`, `branchcode`, `staffid`, `usercode`, `isadmin`, `username`, `password`, `tel`, `pushaccount`, `computermarkup`, `computermarkupenabled`, `remark`, `isenabled`, `usertype`, `customerid`) SELECT `userid`, `tenantid`, `branchcode`, `staffid`, `usercode`, `isadmin`, `username`, `password`, `tel`, `pushaccount`, `computermarkup`, `computermarkupenabled`, `remark`, `isenabled`, `usertype`, `customerid` FROM `cl_tms`.`pub_user`;

-- ----------------------------
-- Records of sys_message
-- ----------------------------
INSERT INTO `cl_paas`.`sys_message`(`messagecode`, `messagename`, `productcode`) SELECT `messagecode`, `messagename`, `productcode` FROM `cl_tms`.`sys_message`;

-- ----------------------------
-- Records of sys_product
-- ----------------------------
INSERT INTO `cl_paas`.`sys_product`(`productcode`, `shortcode`, `productname`, `dbschema`, `mainpage`, `remark`) SELECT `productcode`, `shortcode`, `productname`, `dbschema`, `mainpage`, `remark` FROM `cl_tms`.`sys_product`;

-- ----------------------------
-- Records of sys_tenant
-- ----------------------------
INSERT INTO `cl_paas`.`sys_tenant`(`tenantid`, `tenantcode`, `tenantshortcode`, `tenantname`, `shortname`, `startdate`, `enddate`, `status`, `contactman`, `legalperson`, `officephone`, `email`, `province`, `city`, `registedaddress`, `officeaddress`, `address`, `remark`, `loginlogo`, `statusbarlogo`) SELECT `tenantid`, `tenantcode`, `tenantshortcode`, `tenantname`, `shortname`, `startdate`, `enddate`, `status`, `contactman`, `legalperson`, `officephone`, `email`, `province`, `city`, `registedaddress`, `officeaddress`, `address`, `remark`, `loginlogo`, `statusbarlogo` FROM `cl_tms`.`sys_tenant`;

-- ----------------------------
-- Records of sys_vendorapp
-- ----------------------------
INSERT INTO `cl_paas`.`sys_vendorapp`(`appcode`, `appname`, `appversion`, `apptype`, `authcode`, `applink`, `vendorname`, `province`, `city`, `address`, `phone`, `startdate`, `enddate`, `status`, `remark`) SELECT `appcode`, `appname`, `appversion`, `apptype`, `authcode`, `applink`, `vendorname`, `province`, `city`, `address`, `phone`, `startdate`, `enddate`, `status`, `remark` FROM `cl_tms`.`sys_vendorapp`;

-- ----------------------------
-- Records of ui_menu
-- ----------------------------
INSERT INTO `cl_paas`.`ui_menu`(`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`) SELECT `menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible` FROM `cl_tms`.`ui_menu`;

-- ----------------------------
-- UPDATE Records of bo_bizobjectmeta
-- ----------------------------
UPDATE `cl_paas`.`bo_bizobjectmeta` SET datasource = 'paas',dbschema = 'cl_paas' WHERE dbtable IN(
'auth_delegation','auth_permission','auth_role','auth_userrole','bo_bizaction',
'bo_bizconfig','bo_bizconfignavigate','bo_bizexporttemplate','bo_bizfieldmeta','bo_bizmodule',
'bo_bizobjectmeta','bo_businessconfig','bo_cacheconfig','bo_changeversion','bo_printsheet',
'bo_sequence','bo_sequencerule','bo_sequenceruleitem','log_bizlog','log_bizlogdetail',
'log_loginlog','opr_tenantmodule','pub_branch','pub_bulletin','pub_bulletinreadrecord',
'pub_companyarea','pub_currency','pub_customer','pub_customertype','pub_department',
'pub_enumvalues','pub_paymethod','pub_position','pub_printtemplate','pub_printtext',
'pub_reporttemplate','pub_reporttemplatetable','pub_reportuserdefinedfield','pub_settlementtype','pub_staff',
'pub_stafftype','pub_user','sys_message','sys_product','sys_tenant',
'sys_vendorapp','ui_menu',
'view_area','view_bigarea','view_city','view_district','view_province','view_settlementcenter',
'pub_transporttype','pub_troubletype','pub_destination','pub_shippingmethod'
);

UPDATE `cl_paas`.`bo_bizobjectmeta` SET datasource = 'tbms', dbschema = 'cl_tms' WHERE dbtable IN(
'fin_backpaiddetail','fin_backpaidlist','fin_cashinoutconfirm','fin_collectorder','fin_goodspaymentaccount',
'fin_goodspaymentcollect','fin_monthlybill','fin_monthlybilldetail','fin_pettycashbook','fin_quoteprice',
'fin_quotepricedetail','fin_routepayableconfirm','fin_routepayabledetail','pub_branchsetting','pub_customergroup',
'pub_fee','pub_goods','pub_goodstype','pub_ordernorule',
'pub_packagetype','pub_pickupmethod','pub_quoteregion','pub_servicefee',
'pub_tenantsetting','pub_vehicle','pub_vehiclesupplier',
'pub_vehicletype','pub_weighingmethod','st_arrivaldifference','st_delivery','st_deliverydetail',
'st_deliveryfee','st_goodsarrival','st_goodstracking','st_gpsbinding','st_signfor',
'st_stock','st_stockchange','st_vehiclearrival','sw_prestowage','sw_prestowagedetail',
'sw_prestowagesubdetail','sw_stowage','sw_stowagedetail','sw_stowagefee','sw_stowageloadingmap',
'sw_stowagesubdetail','sw_stowageviaroutes','sw_topeerorder','sw_topeerorderdetail','wb_backbillscan',
'wb_orderimportoriginal','wb_orderimportset','wb_pickupdispatch','wb_pickupdispatchdetail','wb_pickupdispatchfee',
'wb_troublepackage','wb_troublepackagereply','wb_waybill','wb_waybillchildbills','wb_waybillfee','wb_waybillgoods'
);

UPDATE `cl_paas`.`bo_bizobjectmeta` SET datasource = 'ttms',productcode = 'TMS',dbschema = 'cl_TTMS' WHERE dbtable in('pda_device','pda_privilege','pda_role','pda_roleprivilege','pda_tenant_privilege');

-- ----------------------------
-- 更新Object表的产品字段
-- ----------------------------
UPDATE `cl_paas`.`bo_bizobjectmeta` SET productcode = 'PAAS' WHERE datasource = 'paas';
UPDATE `cl_paas`.`bo_bizobjectmeta` SET productcode = 'WMS' WHERE datasource = 'wbms';
UPDATE `cl_paas`.`bo_bizobjectmeta` SET productcode = 'TMS' WHERE datasource = 'tbms';
UPDATE `cl_paas`.`bo_bizobjectmeta` SET productcode = 'TMS' WHERE datasource = 'ttms';

-- ----------------------------
-- 更新Field表的产品字段
-- ----------------------------
UPDATE `cl_paas`.`bo_bizfieldmeta` INNER JOIN `cl_paas`.`bo_bizobjectmeta` ON `cl_paas`.`bo_bizfieldmeta`.bocode = `cl_paas`.`bo_bizobjectmeta`.bocode 
SET `cl_paas`.`bo_bizfieldmeta`.productcode = `cl_paas`.`bo_bizobjectmeta`.productcode;

-- ----------------------------
-- 更新bo_bizmodule表的产品名称
-- ----------------------------
update `cl_paas`.`bo_bizmodule` set productcode = 'TMS' where productcode = 'TBMS';

-- ----------------------------
-- 更新bo_printsheet表的产品名称
-- ----------------------------
update `cl_paas`.`bo_printsheet` set productcode = 'TMS' where productcode = 'TBMS';
update `cl_paas`.`bo_printsheet` set productcode = 'WMS' where productcode = 'WBMS';

-- ----------------------------
-- 更新ui_menu表的产品名称
-- ----------------------------
update `cl_paas`.`ui_menu` set productcode = 'WMS' where productcode = 'WBMS';
update `cl_paas`.`ui_menu` set productcode = 'TMS' where productcode = 'TBMS';

-- ----------------------------
-- 更新sys_product表的产品名称
-- ----------------------------
update `cl_paas`.`sys_product` set productcode = 'WMS' where productcode = 'WBMS';
update `cl_paas`.`sys_product` set productcode = 'TMS' where productcode = 'TBMS';

