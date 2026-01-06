
-- 删除结算类型中后三个冗余的结算类型
delete from `cl_tms`.`pub_settlementtype` where settlementtypecode not in ('1','2','3');
-- ---------------------------------------------------------------------------------------------------------------------------



-- 删除计费方式中后四个冗余的计费类型
DELETE FROM `pub_weighingmethod` WHERE weighingmethodcode IN ('01','02','03','04');
-- ---------------------------------------------------------------------------------------------------------------------------



-- 删除支付方式中后四个冗余的支付类型
delete from `cl_tms`.`pub_paymethod` where paymethodcode not in ('1','2','3','4');
-- ---------------------------------------------------------------------------------------------------------------------------



-- 对象属性field表增加运单录入的结算类型属性
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values(0,'wb_waybill','settlementTypeId','结算类型',NULL,'0','N',NULL,'11','0','0','10',NULL,NULL,'0',NULL,NULL,'0',NULL,NULL,NULL,'2','0',NULL,NULL,NULL,'DBSelect',NULL,NULL,'_blank',NULL,NULL,'',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0',NULL,NULL,NULL,'settlementTypeId');
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values(43,'wb_waybill','settlementTypeId','结算类型',NULL,'0','N',NULL,'11','0','0','10',NULL,NULL,'0',NULL,NULL,'0',NULL,NULL,NULL,'2','0',NULL,NULL,NULL,'DBSelect',NULL,NULL,'_blank','pub_settlementtype',NULL,'',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0',NULL,NULL,NULL,'settlementTypeId');
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values(46,'wb_waybill','settlementTypeId','结算类型',NULL,'0','N',NULL,'11','0','0','10',NULL,NULL,'0',NULL,NULL,'0',NULL,NULL,NULL,'2','0',NULL,NULL,NULL,'DBSelect',NULL,NULL,'_blank','pub_settlementtype',NULL,'',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0',NULL,NULL,NULL,'settlementTypeId');
insert into `cl_tms`.`bo_bizfieldmeta` (`tenantid`, `bocode`, `fieldcode`, `fieldname`, `displayname`, `fieldtype`, `datatype`, `dbcolumn`, `length`, `scale`, `displayorder`, `displaywidth`, `displaytip`, `uniqued`, `required`, `readonly`, `disabled`, `visible`, `displayformat`, `editmask`, `defaultexpr`, `defaultvalue`, `valuestyle`, `valuecountlimit`, `parentfieldcode`, `nulltext`, `editcontrol`, `formula`, `urlexpr`, `urltarget`, `lookupsource`, `realsource`, `lookupparam`, `datarange`, `customvalidator`, `regularexpr`, `regularmessage`, `i18nsupport`, `predefined`, `detailbocode`, `sysdefined`, `mergesame`, `mergesameby`, `aggraded`, `aggradedby`, `tabindex`, `queryoperator`, `remark`) values(47,'wb_waybill','settlementTypeId','结算类型',NULL,'0','N',NULL,'11','0','0','10',NULL,NULL,'0',NULL,NULL,'0',NULL,NULL,NULL,'2','0',NULL,NULL,NULL,'DBSelect',NULL,NULL,'_blank','pub_settlementtype',NULL,'',NULL,NULL,NULL,NULL,NULL,NULL,NULL,'0','0',NULL,'0',NULL,NULL,NULL,'settlementTypeId');
-- ---------------------------------------------------------------------------------------------------------------------------



-- 权限表中为各租户管理员增加无“操作日志/登录日志”权限项 
INSERT INTO `cl_tms`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `bocode`, `actioncode`) 
  VALUES (43, 1, (select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'), 'log_bizlog', 'log_bizlog_query');
INSERT INTO `cl_tms`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `bocode`, `actioncode`) 
  VALUES (43, 1, (select userid from `cl_tms`.`pub_user` where tenantid=43 and usercode='admin'), 'log_loginlog', 'query');

INSERT INTO `cl_tms`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `bocode`, `actioncode`) 
  VALUES (46, 1, (select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'), 'log_bizlog', 'log_bizlog_query');
INSERT INTO `cl_tms`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `bocode`, `actioncode`) 
  VALUES (46, 1, (select userid from `cl_tms`.`pub_user` where tenantid=46 and usercode='admin'), 'log_loginlog', 'query');
  
INSERT INTO `cl_tms`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `bocode`, `actioncode`) 
  VALUES (47, 1, (select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'), 'log_bizlog', 'log_bizlog_query');
INSERT INTO `cl_tms`.`auth_permission` (`tenantid`, `ownertype`, `owner`, `bocode`, `actioncode`) 
  VALUES (47, 1, (select userid from `cl_tms`.`pub_user` where tenantid=47 and usercode='admin'), 'log_loginlog', 'query');  
-- ---------------------------------------------------------------------------------------------------------------------------



-- 删除其它租户的“租户参数设置”的权限
delete from `cl_tms`.`auth_permission` where `tenantid`<>0 and `bocode`='pub_tenantsetting';
-- ---------------------------------------------------------------------------------------------------------------------------



-- 提供默认导入字段
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','backBillNo',0,38,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','backBillRemark',0,39,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','backPaidAmount',0,29,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','collectAmount',0,28,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','goodsPayment',0,34,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','pickupAddress',0,11,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','pickupMethodId',1,33,'pub_pickupmethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','pickupUserId',0,22,'pub_staff');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','prepaidAmount',0,26,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','prepaidPayMethod',0,27,'pub_paymethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','receiver',0,14,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','receiverAddress',0,21,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','receiverBranch',1,4,'pub_branch');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','receiverCity',0,20,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','receiverCustomer',1,13,'');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','receiverDestination',1,3,'pub_destination');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','receiverProvince',0,16,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','receiverTel',1,15,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','releaseCondition',0,35,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','remark',0,40,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','sender',0,7,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','senderBranch',1,2,'pub_branch');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','senderCity',0,10,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','senderCustomer',1,6,'');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','senderProvince',0,9,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','senderTel',1,8,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','shippingMethodId',1,32,'pub_shippingmethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','transportTypeId',1,31,'pub_transporttype');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybill','waybillNo',1,1,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','calFeeMode',1,14,'pub_weighingmethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','childBill',0,5,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','freight',0,16,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','goodsName',1,4,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','goodsTypeId',1,7,'pub_goodstype');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','goodsValue',0,15,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','height',0,12,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','length',0,10,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','packageTypeId',1,6,'pub_packagetype');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','quantity',1,8,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','volume',0,13,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','weight',0,9,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (0,2,'wb_waybillgoods','width',0,11,NULL);


insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','backBillNo',0,38,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','backBillRemark',0,39,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','backPaidAmount',0,29,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','collectAmount',0,28,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','goodsPayment',0,34,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','pickupAddress',0,11,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','pickupMethodId',1,33,'pub_pickupmethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','pickupUserId',0,22,'pub_staff');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','prepaidAmount',0,26,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','prepaidPayMethod',0,27,'pub_paymethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','receiver',0,14,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','receiverAddress',0,21,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','receiverBranch',1,4,'pub_branch');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','receiverCity',0,20,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','receiverCustomer',1,13,'');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','receiverDestination',1,3,'pub_destination');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','receiverProvince',0,16,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','receiverTel',1,15,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','releaseCondition',0,35,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','remark',0,40,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','sender',0,7,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','senderBranch',1,2,'pub_branch');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','senderCity',0,10,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','senderCustomer',1,6,'');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','senderProvince',0,9,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','senderTel',1,8,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','shippingMethodId',1,32,'pub_shippingmethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','transportTypeId',1,31,'pub_transporttype');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybill','waybillNo',1,1,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','calFeeMode',1,14,'pub_weighingmethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','childBill',0,5,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','freight',0,16,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','goodsName',1,4,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','goodsTypeId',1,7,'pub_goodstype');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','goodsValue',0,15,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','height',0,12,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','length',0,10,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','packageTypeId',1,6,'pub_packagetype');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','quantity',1,8,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','volume',0,13,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','weight',0,9,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (43,2,'wb_waybillgoods','width',0,11,NULL);


insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','backBillNo',0,38,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','backBillRemark',0,39,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','backPaidAmount',0,29,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','collectAmount',0,28,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','goodsPayment',0,34,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','pickupAddress',0,11,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','pickupMethodId',1,33,'pub_pickupmethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','pickupUserId',0,22,'pub_staff');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','prepaidAmount',0,26,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','prepaidPayMethod',0,27,'pub_paymethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','receiver',0,14,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','receiverAddress',0,21,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','receiverBranch',1,4,'pub_branch');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','receiverCity',0,20,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','receiverCustomer',1,13,'');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','receiverDestination',1,3,'pub_destination');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','receiverProvince',0,16,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','receiverTel',1,15,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','releaseCondition',0,35,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','remark',0,40,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','sender',0,7,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','senderBranch',1,2,'pub_branch');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','senderCity',0,10,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','senderCustomer',1,6,'');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','senderProvince',0,9,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','senderTel',1,8,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','shippingMethodId',1,32,'pub_shippingmethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','transportTypeId',1,31,'pub_transporttype');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybill','waybillNo',1,1,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','calFeeMode',1,14,'pub_weighingmethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','childBill',0,5,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','freight',0,16,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','goodsName',1,4,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','goodsTypeId',1,7,'pub_goodstype');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','goodsValue',0,15,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','height',0,12,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','length',0,10,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','packageTypeId',1,6,'pub_packagetype');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','quantity',1,8,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','volume',0,13,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','weight',0,9,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (46,2,'wb_waybillgoods','width',0,11,NULL);


insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','backBillNo',0,38,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','backBillRemark',0,39,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','backPaidAmount',0,29,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','collectAmount',0,28,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','goodsPayment',0,34,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','pickupAddress',0,11,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','pickupMethodId',1,33,'pub_pickupmethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','pickupUserId',0,22,'pub_staff');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','prepaidAmount',0,26,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','prepaidPayMethod',0,27,'pub_paymethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','receiver',0,14,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','receiverAddress',0,21,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','receiverBranch',1,4,'pub_branch');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','receiverCity',0,20,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','receiverCustomer',1,13,'');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','receiverDestination',1,3,'pub_destination');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','receiverProvince',0,16,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','receiverTel',1,15,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','releaseCondition',0,35,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','remark',0,40,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','sender',0,7,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','senderBranch',1,2,'pub_branch');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','senderCity',0,10,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','senderCustomer',1,6,'');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','senderProvince',0,9,'pub_companyarea');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','senderTel',1,8,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','shippingMethodId',1,32,'pub_shippingmethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','transportTypeId',1,31,'pub_transporttype');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybill','waybillNo',1,1,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','calFeeMode',1,14,'pub_weighingmethod');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','childBill',0,5,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','freight',0,16,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','goodsName',1,4,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','goodsTypeId',1,7,'pub_goodstype');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','goodsValue',0,15,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','height',0,12,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','length',0,10,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','packageTypeId',1,6,'pub_packagetype');
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','quantity',1,8,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','volume',0,13,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','weight',0,9,NULL);
insert  into `cl_tms`.`bo_bizconfig`(`tenantid`,`businesstype`,`bocode`,`fieldcode`,`required`,`tabindex`,`lookupsource`) values (47,2,'wb_waybillgoods','width',0,11,NULL);
-- ---------------------------------------------------------------------------------------------------------------------------



-- 清除config表中的重复记录---------------------------------------------------------------------------------------------------
DELETE FROM `cl_tms`.`bo_bizconfig` WHERE configid IN 
(23065,23064,23052,23063,23051,23050,23049,23048,23047,23046,23045,23044,23043,23042,23041,23040,23039,23038,
23037,23036,23035,23034,23062,23033,23032,23031,23030,23029,23061,23060,23059,23058,23057,23028,23056,23055,
23027,23054,23053,23026,23025,23024);
-- ---------------------------------------------------------------------------------------------------------------------------



-- BUG 2212 用户定义>“用户姓名”字段多余，调整“员工姓名”字段信息到“用户账号”字段 ----------------------------------------------
-- 将用户姓名更新为用户账号，  将员工名称更新为用户姓名
UPDATE `cl_tms`.`pub_user` SET remark=usercode
WHERE tenantid=47;

UPDATE `cl_tms`.`pub_user` SET usercode=username
WHERE tenantid=47;

UPDATE `cl_tms`.`pub_user` a SET a.username=(SELECT b.staffname
FROM pub_staff b WHERE b.tenantid=47 AND b.`staffid`=a.staffid)
WHERE a.tenantid=47 AND a.staffid IS NOT NULL;

-- bug2212：将用户定义页面中的员工名称移到列表的最后展示---------------------------------------------------------------------------------------------------
UPDATE bo_bizfieldmeta SET displayorder = 15, fieldname = '员工' WHERE bocode = 'pub_user' AND fieldcode = 'staffId' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET fieldname = '员工' WHERE bocode = 'pub_user' AND fieldcode = 'staffId' AND fieldtype = 1;
-- ---------------------------------------------------------------------------------------------------------------------------



-- 更新菜单名---------------------------------------------------------------------------------------------------
UPDATE `cl_tms`.`ui_menu` SET menuname='寄付现金收入确认' WHERE menuname='寄件现金收入确认';
-- ---------------------------------------------------------------------------------------------------------------------------



-- bug2188：解决了子单打印页面中无法查询出来导入的运单---------------------------------------------------------------------------------------------------
UPDATE wb_waybill SET createbranch = branchcode WHERE createbranch is null;
-- ---------------------------------------------------------------------------------------------------------------------------


-- bug2200：基础资料的编号必须唯一的脚本 ---------------------------------------------------------------------------------------------------
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_companyarea' AND fieldcode = 'areaCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_user' AND fieldcode = 'userCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_user_customer' AND fieldcode = 'userCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_branch' AND fieldcode = 'branchCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_destination' AND fieldcode = 'destinationCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_staff' AND fieldcode = 'staffCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_customer' AND fieldcode = 'customerCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_vehiclesupplier' AND fieldcode = 'supplierCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_paymethod' AND fieldcode = 'payMethodCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_settlementtype' AND fieldcode = 'settlementTypeCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_weighingmethod' AND fieldcode = 'weighingMethodCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_currency' AND fieldcode = 'currencyCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_fee' AND fieldcode = 'feeCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_servicefee' AND fieldcode = 'feeCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_position' AND fieldcode = 'positionCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_stafftype' AND fieldcode = 'staffTypeCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_department' AND fieldcode = 'deptCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_customertype' AND fieldcode = 'customerTypeCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_goodstype' AND fieldcode = 'goodsTypeCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_troubletype' AND fieldcode = 'troubleTypeCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_vehicletype' AND fieldcode = 'vehicleTypeCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_goods' AND fieldcode = 'goodsCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_packagetype' AND fieldcode = 'packageTypeCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_pickupmethod' AND fieldcode = 'pickupMethodCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_shippingmethod' AND fieldcode = 'shippingMethodCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_transporttype' AND fieldcode = 'transportTypeCode' AND fieldtype = 0; 
UPDATE bo_bizfieldmeta SET uniqued = 1 WHERE bocode = 'pub_vehicle' AND fieldcode = 'vehicleNo' AND fieldtype = 0; 
-- ---------------------------------------------------------------------------------------------------------------------------


-- BUG 2208 生成回付单>点击打印报错500 ---------------------------------------------------------------------------------------------------
delete from cl_tms.bo_bizobjectmeta where bocode = 'view_backpaid';
insert into `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values('0','view_backpaid','回付清单视图',NULL,'backpaidlistno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_backpaid','',NULL,NULL,NULL,'backpaidlistno','',NULL,NULL,NULL,NULL,NULL,NULL);
insert into `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values('43','view_backpaid','回付清单视图',NULL,'backpaidlistno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_backpaid','',NULL,NULL,NULL,'backpaidlistno','',NULL,NULL,NULL,NULL,NULL,NULL);
insert into `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values('46','view_backpaid','回付清单视图',NULL,'backpaidlistno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_backpaid','',NULL,NULL,NULL,'backpaidlistno','',NULL,NULL,NULL,NULL,NULL,NULL);
insert into `bo_bizobjectmeta` (`tenantid`, `bocode`, `boname`, `moduleid`, `keyfield`, `codefield`, `namefield`, `parentfield`, `templates`, `datasource`, `dbschema`, `dbtable`, `dbidentifycolumn`, `contextrule`, `querycontextrule`, `autoincfield`, `dbpk`, `recordclass`, `fixedindexfields`, `indexfields`, `filter`, `readonly`, `remark`, `versionfield`) values('47','view_backpaid','回付清单视图',NULL,'backpaidlistno',NULL,NULL,NULL,NULL,'tbms',NULL,'view_backpaid','',NULL,NULL,NULL,'backpaidlistno','',NULL,NULL,NULL,NULL,NULL,NULL);
-- ---------------------------------------------------------------------------------------------------------------------------

-- Test  0812 1418

