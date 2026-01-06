USE cl_paas;

INSERT INTO `bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
VALUES('58','PAAS','p_dx_importtemplate','导入模板配置表','1','importId','importId','importId',NULL,NULL,'paas','cl_paas','dx_importtemplate',NULL,NULL,NULL,NULL,'importid',NULL,NULL,NULL,NULL,'0',NULL,'1','dx_importtemplate'),
INSERT INTO `bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
VALUES('50','PAAS','p_dx_importtemplate','导入模板配置表','1','importId','importId','importId',NULL,NULL,'paas','cl_paas','dx_importtemplate',NULL,NULL,NULL,NULL,'importid',NULL,NULL,NULL,NULL,'0',NULL,'1','dx_importtemplate')，
INSERT INTO `bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`) 
VALUES('51','PAAS','p_dx_importtemplate','导入模板配置表','1','importId','importId','importId',NULL,NULL,'paas','cl_paas','dx_importtemplate',NULL,NULL,NULL,NULL,'importid',NULL,NULL,NULL,NULL,'0',NULL,'1','dx_importtemplate');


INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('58','PAAS','p_dx_importtemplate','addfield0',NULL,'附加字段1',NULL,'0','S','addfield0','100','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('58','PAAS','p_dx_importtemplate','addfield1',NULL,'附加字段2',NULL,'0','S','addfield1','100','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('58','PAAS','p_dx_importtemplate','addfield2',NULL,'附加字段3',NULL,'0','S','addfield2','100','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('58','PAAS','p_dx_importtemplate','boCode',NULL,'业务对象编码',NULL,'0','S','bocode','30','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('58','PAAS','p_dx_importtemplate','importId',NULL,'导入模板ID',NULL,'0','N','importid','10','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('58','PAAS','p_dx_importtemplate','tenantId',NULL,'租户ID',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);

-- 50 租户
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('50','PAAS','p_dx_importtemplate','addfield0',NULL,'附加字段1',NULL,'0','S','addfield0','100','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('50','PAAS','p_dx_importtemplate','addfield1',NULL,'附加字段2',NULL,'0','S','addfield1','100','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('50','PAAS','p_dx_importtemplate','addfield2',NULL,'附加字段3',NULL,'0','S','addfield2','100','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('50','PAAS','p_dx_importtemplate','boCode',NULL,'业务对象编码',NULL,'0','S','bocode','30','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('50','PAAS','p_dx_importtemplate','importId',NULL,'导入模板ID',NULL,'0','N','importid','10','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('50','PAAS','p_dx_importtemplate','tenantId',NULL,'租户ID',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
-- 51 租户
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('51','PAAS','p_dx_importtemplate','addfield0',NULL,'附加字段1',NULL,'0','S','addfield0','100','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('51','PAAS','p_dx_importtemplate','addfield1',NULL,'附加字段2',NULL,'0','S','addfield1','100','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('51','PAAS','p_dx_importtemplate','addfield2',NULL,'附加字段3',NULL,'0','S','addfield2','100','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('51','PAAS','p_dx_importtemplate','boCode',NULL,'业务对象编码',NULL,'0','S','bocode','30','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('51','PAAS','p_dx_importtemplate','importId',NULL,'导入模板ID',NULL,'0','N','importid','10','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('51','PAAS','p_dx_importtemplate','tenantId',NULL,'租户ID',NULL,'0','N','tenantid','10','0','0','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);


		     
	
INSERT INTO `dx_importtemplate` (`importid`, `tenantid`, `productcode`, `bocode`, `addfield0`, `addfield1`, `addfield2`) 
VALUES('170','58','DBMS','d_add_keyword',NULL,NULL,NULL);
INSERT INTO `dx_importtemplate` (`importid`, `tenantid`, `productcode`, `bocode`, `addfield0`, `addfield1`, `addfield2`) 
VALUES('171','50','DBMS','d_add_keyword',NULL,NULL,NULL);
INSERT INTO `dx_importtemplate` (`importid`, `tenantid`, `productcode`, `bocode`, `addfield0`, `addfield1`, `addfield2`) 
VALUES('172','51','DBMS','d_add_keyword',NULL,NULL,NULL);


INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('58','170','branchCode','网点名称',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('58','170','cityCode','城市',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('58','170','destinationCode','目的地',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('58','170','districtCode','区县',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('58','170','keyword1','一级关键字',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('58','170','keyword2','二级关键字',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('58','170','keyword3','三级关键字',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('58','170','keyword4','四级关键字',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('58','170','provinceCode','省份',NULL,NULL);



-- 50 租户
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('50','171','branchCode','网点名称',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('50','171','cityCode','城市',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('50','171','destinationCode','目的地',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('50','171','districtCode','区县',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('50','171','keyword1','一级关键字',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('50','171','keyword2','二级关键字',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('50','171','keyword3','三级关键字',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('50','171','keyword4','四级关键字',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('50','171','provinceCode','省份',NULL,NULL);

-- 51 租户
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('51','172','branchCode','网点名称',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('51','172','cityCode','城市',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('51','172','destinationCode','目的地',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('51','172','districtCode','区县',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('51','172','keyword1','一级关键字',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('51','172','keyword2','二级关键字',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('51','172','keyword3','三级关键字',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('51','172','keyword4','四级关键字',NULL,NULL);
INSERT INTO `dx_importmapper` (`tenantid`, `importid`, `fieldcode`, `importheader`, `converter`, `converterargs`) VALUES('51','172','provinceCode','省份',NULL,NULL);


  
  -- 订单导入
UPDATE `cl_paas`.`bo_changeversion` SET  `productcode`='PAAS'  WHERE productcode = 'DBMS' AND `bocode`='p_dx_importset';  
  
-- 运单回车导航的业务对象配置（EBMS）

insert into `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, 
`displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, 
`valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`,
 `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values
('0','DBMS','d_waybill','waybillNo',NULL,'运单编号',NULL,'0','S','waybillno','20','0','1','10',NULL,NULL,'1',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'waybillNo'),
('0','DBMS','d_waybill','receiverDestination',NULL,'目的地',NULL,'0','S','receiverdestination','20','0','2', '10',NULL,NULL,'1',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'receiverDestination'),
('0','DBMS','d_waybill','receiverBranch',NULL,'目的网点',NULL,'0','S','receiverbranch','20','0','3', '10',NULL,NULL,'1' ,NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'receiverBranch'),
('0','DBMS','d_waybill','totalWeight',NULL,'重量',NULL,'0','N','totalweight','20','0','4', '10',NULL,NULL,'1',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'totalWeight'),
('0','DBMS','d_waybill','calWeight',NULL,'计费重量',NULL,'0','N','calweight','20','0','5', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'calWeight'),
('0','DBMS','d_waybill','totalQuantity',NULL,'件数',NULL,'0','N','totalquantity','20','0','6', '10',NULL,NULL,'1',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'totalQuantity'),
('0','DBMS','d_waybill','collectAmount',NULL,'到付金额',NULL,'0','N','collectamount','20','0','7', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'collectAmount'),
('0','DBMS','d_waybill','goodsPayment',NULL,'代收货款',NULL,'0','N','goodspayment','20','0','8', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'goodsPayment'),
('0','DBMS','d_waybill','subBackBillNo',NULL,'子单号',NULL,'0','S','subbackbillno','20','0','9', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'subBackBillNo'),
('0','DBMS','d_waybill','pickupUserCode',NULL,'取件人',NULL,'0','S','pickupusercode','20','0','10', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'pickupUserCode'),
('0','DBMS','d_waybill','totalFreight',NULL,'运费',NULL,'0','N','totalfreight','20','0','11', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'totalFreight'),
('0','DBMS','d_waybill','senderCustomer',NULL,'寄件客户名称',NULL,'0','S',      'sendercustomer','20','0','12', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'senderCustomer'),
('0','DBMS','d_waybill','sender',NULL,'寄件联系人',NULL,'0','S','sender','20','0','13', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'sender'),
('0','DBMS','d_waybill','senderTel',NULL,'寄件联系人电话',NULL,'0','S','sendertel','20','0','14', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'senderTel'),
('0','DBMS','d_waybill','pickupAddress',NULL,'取件地址',NULL,'0','S','pickupaddress','20','0','15', '10',NULL,NULL,'0' ,NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'pickupAddress'),
('0','DBMS','d_waybill','receiverCustomer',NULL,'收件客户名称',NULL,'0','S',      'receivercustomer','20','0','16', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'receiverCustomer'),
('0','DBMS','d_waybill','receiver',NULL,'收件联系人',NULL,'0','S','receiver','20','0','17', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'receiver'),
('0','DBMS','d_waybill','receiverTel',NULL,'收件联系人电话',NULL,'0','S','receivertel','20','0','18', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'receiverTel'),
('0','DBMS','d_waybill','receiverAddress',NULL,'收件地址',NULL,'0','S','receiveraddress','20','0','19', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'receiverAddress'),
('0','DBMS','d_waybill','goodsName',NULL,'货物名称',NULL,'0','S','goodsname','20','0','20', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'goodsName'),
('0','DBMS','d_waybill','goodsType',NULL,'货物类型',NULL,'0','N','goodstype','20','0','21', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'goodsType'),
('0','DBMS','d_waybill','transportTypeId',NULL,'运输类型',NULL,'0','N','transporttypeid','20','0','22', '10',NULL,NULL,'1',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'transportTypeId'),
('0','DBMS','d_waybill','shippingMethodId',NULL,'送货方式',NULL,'0','N','shippingmethodid','20','0','23', '10',NULL,NULL,'1',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'shippingMethodId'),
('0','DBMS','d_waybill','pickupMethodId',NULL,'取货方式',NULL,'0','N','pickupmethodid','20','0','24', '10',NULL,NULL,'1',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'pickupMethodId'),
('0','DBMS','d_waybill','freightPaymethod',NULL,'运费付款方式',NULL,'0','S','freightpaymethod','20','0','25', '10',NULL,NULL,'1',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'freightPaymethod'),
('0','DBMS','d_waybill','prepaidPayMethod',NULL,'运费支付方式',NULL,'0','N','prepaidpaymethod','20','0','26', '10',NULL,NULL,'1',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'prepaidPayMethod'),
('0','DBMS','d_waybill','goodsPaymethod',NULL,'代收货款支付方式',NULL,'0','S','goodspaymethod','20','0','27', '10',NULL,NULL,'1' ,NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'goodsPaymethod'),
('0','DBMS','d_waybill','remark',NULL,'备注',NULL,'0','S','remark','20','0','28', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'remark'),
('0','DBMS','d_waybill','insureMoney',NULL,'保价金额',NULL,'0','N','insuremoney','20','0','29', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'insureMoney'),
('0','DBMS','d_waybill','premium',NULL,'保费',NULL,'0','N','premium','20','0','30', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'premium'),
('0','DBMS','d_waybill','senderBranch',NULL,'寄件网点',NULL,'0','S','senderBranch','20','0','31', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'senderBranch'),
('0','DBMS','d_waybill','sendTime',NULL,'寄件时间',NULL,'0','D','sendtime','20','0','32', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'sendTime'),
('0','DBMS','d_waybill','creatorCode',NULL,'录入人',NULL,'0','S','creatorcode','20','0','33', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'creatorCode'),
('0','DBMS','d_waybill','createBranch',NULL,'创建网点',NULL,'0','S','createbranch','20','0','34','10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'createBranch'),
('0','DBMS','d_waybill','routeNo',NULL,'班次',NULL,'0','S','routeno','20','0','35', '10',NULL,NULL,'0',NULL,NULL,'1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,'DBText',NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'1',NULL,'0','0',NULL,'0',NULL,NULL,NULL,'routeNo');


--运单回车导航字段设置（EBMS）
INSERT INTO `cl_paas`.`bo_bizconfig` (`tenantid`, `businesstype`, `productcode`, `bocode`, `fieldcode`, `required`, `tabindex`, `lookupsource`) VALUES
('0','3','DBMS','d_waybill','waybillNo','1','1',NULL),
('0','3','DBMS','d_waybill','receiverDestination','1','2',NULL),
('0','3','DBMS','d_waybill','receiverBranch','1','3',NULL),
('0','3','DBMS','d_waybill','totalWeight','1','4',NULL),
('0','3','DBMS','d_waybill','calWeight','0','5',NULL),
('0','3','DBMS','d_waybill','totalQuantity','1','6',NULL),
('0','3','DBMS','d_waybill','collectAmount','0','7',NULL),
('0','3','DBMS','d_waybill','goodsPayment','0','8',NULL),
('0','3','DBMS','d_waybill','subBackBillNo','0','9',NULL),
('0','3','DBMS','d_waybill','pickupUserCode','0','10',NULL),
('0','3','DBMS','d_waybill','totalFreight','0','11',NULL),
('0','3','DBMS','d_waybill','senderCustomer','0','12',NULL),
('0','3','DBMS','d_waybill','sender','0','13',NULL),
('0','3','DBMS','d_waybill','senderTel','0','14',NULL),
('0','3','DBMS','d_waybill','pickupAddress','0','15',NULL),
('0','3','DBMS','d_waybill','receiverCustomer','0','16',NULL),
('0','3','DBMS','d_waybill','receiver','0','17',NULL),
('0','3','DBMS','d_waybill','receiverTel','0','18',NULL),
('0','3','DBMS','d_waybill','receiverAddress','0','19',NULL),
('0','3','DBMS','d_waybill','goodsName','0','20',NULL),
('0','3','DBMS','d_waybill','goodsType','0','21',NULL),
('0','3','DBMS','d_waybill','transportTypeId','1','22',NULL),
('0','3','DBMS','d_waybill','shippingMethodId','1','23',NULL),
('0','3','DBMS','d_waybill','pickupMethodId','1','24',NULL),
('0','3','DBMS','d_waybill','freightPaymethod','1','25',NULL),
('0','3','DBMS','d_waybill','prepaidPayMethod','1','26',NULL),
('0','3','DBMS','d_waybill','goodsPaymethod','1','27',NULL),
('0','3','DBMS','d_waybill','remark','0','28',NULL),
('0','3','DBMS','d_waybill','insureMoney','0','29',NULL),
('0','3','DBMS','d_waybill','premium','0','30',NULL),
('0','3','DBMS','d_waybill','senderBranch','0','31',NULL),
('0','3','DBMS','d_waybill','sendTime','0','32',NULL),
('0','3','DBMS','d_waybill','creatorCode','0','33',NULL),
('0','3','DBMS','d_waybill','createBranch','0','34',NULL),
('0','3','DBMS','d_waybill','routeNo','0','35',NULL);
INSERT INTO `cl_paas`.`bo_bizconfig` (`tenantid`, `businesstype`, `productcode`, `bocode`, `fieldcode`, `required`, `tabindex`, `lookupsource`) VALUES
('58','3','DBMS','d_waybill','waybillNo','1','1',NULL),
('58','3','DBMS','d_waybill','receiverDestination','1','2',NULL),
('58','3','DBMS','d_waybill','receiverBranch','1','3',NULL),
('58','3','DBMS','d_waybill','totalWeight','1','4',NULL),
('58','3','DBMS','d_waybill','calWeight','0','5',NULL),
('58','3','DBMS','d_waybill','totalQuantity','1','6',NULL),
('58','3','DBMS','d_waybill','collectAmount','0','7',NULL),
('58','3','DBMS','d_waybill','goodsPayment','0','8',NULL),
('58','3','DBMS','d_waybill','subBackBillNo','0','9',NULL),
('58','3','DBMS','d_waybill','pickupUserCode','0','10',NULL),
('58','3','DBMS','d_waybill','totalFreight','0','11',NULL),
('58','3','DBMS','d_waybill','senderCustomer','0','12',NULL),
('58','3','DBMS','d_waybill','sender','0','13',NULL),
('58','3','DBMS','d_waybill','senderTel','0','14',NULL),
('58','3','DBMS','d_waybill','pickupAddress','0','15',NULL),
('58','3','DBMS','d_waybill','receiverCustomer','0','16',NULL),
('58','3','DBMS','d_waybill','receiver','0','17',NULL),
('58','3','DBMS','d_waybill','receiverTel','0','18',NULL),
('58','3','DBMS','d_waybill','receiverAddress','0','19',NULL),
('58','3','DBMS','d_waybill','goodsName','0','20',NULL),
('58','3','DBMS','d_waybill','goodsType','0','21',NULL),
('58','3','DBMS','d_waybill','transportTypeId','1','22',NULL),
('58','3','DBMS','d_waybill','shippingMethodId','1','23',NULL),
('58','3','DBMS','d_waybill','pickupMethodId','1','24',NULL),
('58','3','DBMS','d_waybill','freightPaymethod','1','25',NULL),
('58','3','DBMS','d_waybill','prepaidPayMethod','1','26',NULL),
('58','3','DBMS','d_waybill','goodsPaymethod','1','27',NULL),
('58','3','DBMS','d_waybill','remark','0','28',NULL),
('58','3','DBMS','d_waybill','insureMoney','0','29',NULL),
('58','3','DBMS','d_waybill','premium','0','30',NULL),
('58','3','DBMS','d_waybill','senderBranch','0','31',NULL),
('58','3','DBMS','d_waybill','sendTime','0','32',NULL),
('58','3','DBMS','d_waybill','creatorCode','0','33',NULL),
('58','3','DBMS','d_waybill','createBranch','0','34',NULL),
('58','3','DBMS','d_waybill','routeNo','0','35',NULL);  

-- 50租户
INSERT INTO `cl_paas`.`bo_bizconfig` (`tenantid`, `businesstype`, `productcode`, `bocode`, `fieldcode`, `required`, `tabindex`, `lookupsource`) VALUES
('50','3','DBMS','d_waybill','waybillNo','1','1',NULL),
('50','3','DBMS','d_waybill','receiverDestination','1','2',NULL),
('50','3','DBMS','d_waybill','receiverBranch','1','3',NULL),
('50','3','DBMS','d_waybill','totalWeight','1','4',NULL),
('50','3','DBMS','d_waybill','calWeight','0','5',NULL),
('50','3','DBMS','d_waybill','totalQuantity','1','6',NULL),
('50','3','DBMS','d_waybill','collectAmount','0','7',NULL),
('50','3','DBMS','d_waybill','goodsPayment','0','8',NULL),
('50','3','DBMS','d_waybill','subBackBillNo','0','9',NULL),
('50','3','DBMS','d_waybill','pickupUserCode','0','10',NULL),
('50','3','DBMS','d_waybill','totalFreight','0','11',NULL),
('50','3','DBMS','d_waybill','senderCustomer','0','12',NULL),
('50','3','DBMS','d_waybill','sender','0','13',NULL),
('50','3','DBMS','d_waybill','senderTel','0','14',NULL),
('50','3','DBMS','d_waybill','pickupAddress','0','15',NULL),
('50','3','DBMS','d_waybill','receiverCustomer','0','16',NULL),
('50','3','DBMS','d_waybill','receiver','0','17',NULL),
('50','3','DBMS','d_waybill','receiverTel','0','18',NULL),
('50','3','DBMS','d_waybill','receiverAddress','0','19',NULL),
('50','3','DBMS','d_waybill','goodsName','0','20',NULL),
('50','3','DBMS','d_waybill','goodsType','0','21',NULL),
('50','3','DBMS','d_waybill','transportTypeId','1','22',NULL),
('50','3','DBMS','d_waybill','shippingMethodId','1','23',NULL),
('50','3','DBMS','d_waybill','pickupMethodId','1','24',NULL),
('50','3','DBMS','d_waybill','freightPaymethod','1','25',NULL),
('50','3','DBMS','d_waybill','prepaidPayMethod','1','26',NULL),
('50','3','DBMS','d_waybill','goodsPaymethod','1','27',NULL),
('50','3','DBMS','d_waybill','remark','0','28',NULL),
('50','3','DBMS','d_waybill','insureMoney','0','29',NULL),
('50','3','DBMS','d_waybill','premium','0','30',NULL),
('50','3','DBMS','d_waybill','senderBranch','0','31',NULL),
('50','3','DBMS','d_waybill','sendTime','0','32',NULL),
('50','3','DBMS','d_waybill','creatorCode','0','33',NULL),
('50','3','DBMS','d_waybill','createBranch','0','34',NULL),
('50','3','DBMS','d_waybill','routeNo','0','35',NULL);  

-- 51租户
INSERT INTO `cl_paas`.`bo_bizconfig` (`tenantid`, `businesstype`, `productcode`, `bocode`, `fieldcode`, `required`, `tabindex`, `lookupsource`) VALUES
('51','3','DBMS','d_waybill','waybillNo','1','1',NULL),
('51','3','DBMS','d_waybill','receiverDestination','1','2',NULL),
('51','3','DBMS','d_waybill','receiverBranch','1','3',NULL),
('51','3','DBMS','d_waybill','totalWeight','1','4',NULL),
('51','3','DBMS','d_waybill','calWeight','0','5',NULL),
('51','3','DBMS','d_waybill','totalQuantity','1','6',NULL),
('51','3','DBMS','d_waybill','collectAmount','0','7',NULL),
('51','3','DBMS','d_waybill','goodsPayment','0','8',NULL),
('51','3','DBMS','d_waybill','subBackBillNo','0','9',NULL),
('51','3','DBMS','d_waybill','pickupUserCode','0','10',NULL),
('51','3','DBMS','d_waybill','totalFreight','0','11',NULL),
('51','3','DBMS','d_waybill','senderCustomer','0','12',NULL),
('51','3','DBMS','d_waybill','sender','0','13',NULL),
('51','3','DBMS','d_waybill','senderTel','0','14',NULL),
('51','3','DBMS','d_waybill','pickupAddress','0','15',NULL),
('51','3','DBMS','d_waybill','receiverCustomer','0','16',NULL),
('51','3','DBMS','d_waybill','receiver','0','17',NULL),
('51','3','DBMS','d_waybill','receiverTel','0','18',NULL),
('51','3','DBMS','d_waybill','receiverAddress','0','19',NULL),
('51','3','DBMS','d_waybill','goodsName','0','20',NULL),
('51','3','DBMS','d_waybill','goodsType','0','21',NULL),
('51','3','DBMS','d_waybill','transportTypeId','1','22',NULL),
('51','3','DBMS','d_waybill','shippingMethodId','1','23',NULL),
('51','3','DBMS','d_waybill','pickupMethodId','1','24',NULL),
('51','3','DBMS','d_waybill','freightPaymethod','1','25',NULL),
('51','3','DBMS','d_waybill','prepaidPayMethod','1','26',NULL),
('51','3','DBMS','d_waybill','goodsPaymethod','1','27',NULL),
('51','3','DBMS','d_waybill','remark','0','28',NULL),
('51','3','DBMS','d_waybill','insureMoney','0','29',NULL),
('51','3','DBMS','d_waybill','premium','0','30',NULL),
('51','3','DBMS','d_waybill','senderBranch','0','31',NULL),
('51','3','DBMS','d_waybill','sendTime','0','32',NULL),
('51','3','DBMS','d_waybill','creatorCode','0','33',NULL),
('51','3','DBMS','d_waybill','createBranch','0','34',NULL),
('51','3','DBMS','d_waybill','routeNo','0','35',NULL);  


-- 班次业务对象表
INSERT INTO `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`, `istenantobject`) VALUES('0','DBMS','d_pub_route','班次',NULL,'routeid',NULL,NULL,NULL,NULL,'dbms','cl_dms','pub_route',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,NULL,'1');

-- 班次业务对象字段
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','DBMS','d_pub_route','routeId',NULL,'班次id',NULL,'0','N','routeid','11','0','0','0',NULL,'0','0','0','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','DBMS','d_pub_route','routeName',NULL,'班次名称',NULL,'0','S','routename','30','0','2','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','DBMS','d_pub_route','routeName',NULL,'班次名称',NULL,'1','S','routename','30','0','2','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'like',NULL);
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','DBMS','d_pub_route','routeNo',NULL,'班次编号',NULL,'0','S','routeno','14','0','1','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','DBMS','d_pub_route','routeNo',NULL,'班次编号',NULL,'1','S','routeno','14','0','1','0',NULL,'0','0','0','0','1',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'like',NULL);
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','DBMS','d_pub_route','tenantId',NULL,'租户ID',NULL,'0','N','tenantid','11','0','0','0',NULL,'0','0','0','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0','0',NULL,'0',NULL,NULL,NULL,NULL);
INSERT INTO `cl_paas`.`bo_bizfieldmeta` (`tenantid`, `productcode`, `bocode`, `fieldcode`, `shortcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) VALUES('0','DBMS','d_pub_route','tenantId',NULL,'租户ID',NULL,'1','N','tenantid','11','0','0','0',NULL,'0','0','0','0','0',NULL,NULL,NULL,NULL,'0',NULL,NULL,NULL,NULL,NULL,NULL,'_blank',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);

-- 班次缓存
INSERT INTO `cl_paas`.`bo_cacheconfig` (`tenantid`, `productcode`, `bocode`, `location`, `updatealone`, `includefields`, `excludefields`, `datarange`) VALUES ('0', 'DBMS', 'd_pub_route', 'B', NULL, NULL, NULL, '0');

-- 班次版本号
INSERT INTO `cl_paas`.`bo_changeversion` (`tenantid`, `productcode`, `bocode`, `version`) VALUES ('58', 'DBMS', 'd_pub_route', '1');

-- 输单
INSERT INTO `cl_paas`.`ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) 
VALUES (NULL, 'DBMS', '109', '运单录入', '220', NULL, '/dbms/view/waybill/waybillinput.html', NULL, 'd_waybill', NULL, '0', '1', '0');

-- 权限
insert into `cl_paas`.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`, `istenantobject`) values('0','DBMS','d_waybill','运单录入','11','tenantId,waybillNo',NULL,NULL,NULL,NULL,'dbms','cl_dms','wb_waybill',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0',NULL,NULL,'1');
insert into `cl_paas`.`auth_permission` (`permissionid`, `tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) values('58183','58','1','169','DBMS','d_waybill','edit','1');
insert into `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) values('58','DBMS','d_waybill','edit','运单录入',NULL);

INSERT INTO `cl_paas`.`ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) 
VALUES (54000, 'DBMS', '109', '运单录入', '220', NULL, '/dbms/view/waybill/waybillinput.html', NULL, 'd_waybill', NULL, '0', '1', '0');

-- 班次管理
INSERT INTO `cl_paas`.`ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) VALUES (54001, 'DBMS', '74', '班次', '218', NULL, '../bizobject/masterplate.html?bocode=d_pub_route', NULL, 'd_pub_route', NULL, '0', '1', '0');

-- 权限
INSERT INTO `cl_paas`.`auth_permission` ( `tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) VALUES ( '58', '1', '169', 'DBMS', 'd_pub_route', 'query', '1');
INSERT INTO `cl_paas`.`auth_permission` ( `tenantid`, `ownertype`, `owner`, `productcode`, `bocode`, `actioncode`, `state`) VALUES ( '58', '1', '169', 'DBMS', 'd_pub_route', 'edit', '1');

-- 修改所属mooduleid =2
UPDATE `cl_paas`.`bo_bizobjectmeta` SET `moduleid` = '2' WHERE `tenantid` = '0' AND `bocode` = 'd_pub_route';

-- 业务动作
INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES ('0', 'DBMS', 'd_pub_route', 'edit', '班次编辑', NULL);
INSERT INTO `cl_paas`.`bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES ('0', 'DBMS', 'd_pub_route', 'query', '班次查询', NULL);

-- 中转费报价菜单 
INSERT INTO `ui_menu` (`menuid`, `productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) 
SELECT '54100','DBMS','54100','中转费报价',menuid,NULL,'/dbms/view/quote/quotepricetransitfee.html',NULL,'fin_transitfee_quoteprice',NULL,'45','1','0' 
FROM cl_paas.ui_menu WHERE menuname = '基础资料E' AND productcode = 'DBMS'; 

INSERT INTO `ui_menu` (`menuid`,`productcode`, `menucode`, `menuname`, `parentmenuid`, `icon`, `url`, `remark`, `bocode`, `actioncode`, `displayorder`, `visible`, `autoopen`) 
SELECT '541001','DBMS','541001','寄件区域维护',menuid,NULL,'/dbms/view/quote/sendregion.html',NULL,'sendregion_menu',NULL,'42','1','0' 
FROM cl_paas.ui_menu WHERE menuname = '基础资料A' AND productcode ='DBMS';


-- 中转费报价
insert into cl_paas.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`)
SELECT tenantid,'DBMS','fin_transitfee_quoteprice','中转费用报价','2','quoteId',NULL,NULL,NULL,NULL,'dbms',NULL,'fin_quoteprice',NULL,NULL,NULL,NULL,'quoteid',NULL,NULL,'createtime desc',NULL,NULL,NULL,'1',NULL
FROM cl_paas.sys_tenant;


INSERT INTO `bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('0','DBMS','fin_transitfee_quoteprice','transit_edit','中转费报价编辑',NULL);

INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'fin_transitfee_quoteprice','transit_edit',1,'DBMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;

-- 寄件区域维护

insert into cl_paas.`bo_bizobjectmeta` (`tenantid`, `productcode`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `versionfield`, `istenantobject`, `remark`)
SELECT tenantid,'DBMS','sendregion_menu','寄件区域维护','2','quoteId',NULL,NULL,NULL,NULL,'tbms',NULL,'fin_quoteprice',NULL,NULL,NULL,NULL,'quoteid',NULL,NULL,'createtime desc',NULL,NULL,NULL,'1',NULL
FROM cl_paas.sys_tenant;

INSERT INTO `bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('0','DBMS','sendregion_menu','sendregion_edit','寄件区域维护编辑',NULL);
INSERT INTO `bo_bizaction` (`tenantid`, `productcode`, `bocode`, `actioncode`, `actionname`, `remark`) VALUES('0','DBMS','sendregion_menu','sendregion_query','寄件区域维护查询',NULL);

INSERT  INTO cl_paas.auth_permission (`tenantid`,`ownertype`,`owner`,`bocode`,`actioncode`,`state`,`productcode`)  
SELECT e.tenantid,1,b.userid ,'sendregion_menu','sendregion_edit',1,'DBMS' FROM cl_paas.sys_tenant e 
LEFT JOIN (SELECT userid,tenantid FROM cl_paas.pub_user WHERE usercode='admin' OR (tenantid=0 AND usercode='cladmin')) b ON e.tenantid=b.tenantid WHERE b.userid IS NOT NULL;


