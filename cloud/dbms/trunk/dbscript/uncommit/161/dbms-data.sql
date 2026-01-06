ALTER TABLE `cl_dms`.`wb_waybill` ADD COLUMN `subbackbillno` VARCHAR(30) NULL   COMMENT 'subbackbillno#子单号' AFTER `backbillremark`;
ALTER TABLE `cl_dms`.`wb_waybill` ADD COLUMN `insuremoney` DECIMAL(10,2) NULL   COMMENT 'insuremoney#保价金额' AFTER `createbranch`, ADD COLUMN `premium` DECIMAL(10,2) NULL   COMMENT 'premium#保费' AFTER `insuremoney`;

ALTER TABLE `cl_dms`.`wb_waybill` CHANGE `creator` `creatorcode` VARCHAR(20) NOT NULL   COMMENT 'creatorcode#创建人编号';
ALTER TABLE `cl_dms`.`fin_accountsheet`    
  CHANGE `senderbranch` `senderbranch` VARCHAR(30) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'senderBranch#寄件网点编号',
  ADD COLUMN `clientcode` VARCHAR(20) NULL   COMMENT 'clientcode#寄件客户编号' AFTER `sendercode`;
  
ALTER TABLE `cl_dms`.`fin_accountsheet`   
  ADD COLUMN `premium` DECIMAL(10,2) NULL   COMMENT 'premium#保费' AFTER `clientcode`;  
  
ALTER TABLE `cl_dms`.`wb_waybill`   
  ADD COLUMN `routeno` VARCHAR(20) NULL   COMMENT 'routeNo#班次' AFTER `premium`,
  ADD COLUMN `freightpaymethod` VARCHAR(2) NULL   COMMENT 'freightPaymethod#运费付款方式' AFTER `routeno`,
  ADD COLUMN `goodspaymethod` VARCHAR(2) NULL   COMMENT 'goodsPaymethod#代收货款付款方式' AFTER `freightpaymethod`,
  ADD COLUMN `calweight` DECIMAL(10,2) NULL   COMMENT 'calWeight#计费重量' AFTER `goodspaymethod`,
  ADD COLUMN `sendtime` DATETIME NULL   COMMENT 'sendTime#寄件时间' AFTER `calweight`,
  ADD COLUMN `goodsname` VARCHAR(20) NULL   COMMENT 'goodsName#货物名称' AFTER `sendtime`,
  ADD COLUMN `goodstype` VARCHAR(14) NULL   COMMENT 'goodsType#货物类型' AFTER `goodsname`;
  
ALTER TABLE `cl_dms`.`wb_waybill`  CHANGE `pickupuserid` `pickupusercode` VARCHAR(14) NULL   COMMENT 'pickupUserCode#取件人CODE#关联基础资料维护的员工信息表，加载寄件网点下的所有员工。';  

CREATE TABLE `wb_waybillchildbills` (
  `childbilldetailid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'childBillDetailId#明细ID#自增长',
  `tenantid` int(11) NOT NULL COMMENT 'tenantId#租户ID',
  `waybillno` varchar(30) NOT NULL COMMENT 'waybillNo#运单编号#可关联运单信息表',
  `billdetailid` int(11) DEFAULT NULL COMMENT 'billDetailId#运单货物明细ID',
  `childbillno` varchar(30) NOT NULL COMMENT 'childBillNo#子单号',
  `branchcode` varchar(30) DEFAULT NULL COMMENT 'branchCode#操作网点编号',
  PRIMARY KEY (`childbilldetailid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='子单明细表';

-- 子运单表修改
ALTER TABLE `cl_dms`.`wb_waybillchildbills`   
  CHANGE `billdetailid` `billdetailid` INT(11) NULL   COMMENT 'billDetailId#运单货物明细ID',
  CHANGE `branchcode` `branchcode` VARCHAR(30) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'branchCode#操作网点编号';

-- 运单表修改
ALTER TABLE `cl_dms`.`wb_waybill`   
  CHANGE `sendercustomer` `sendercustomer` VARCHAR(60) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'senderCustomer#寄件客户名称#关联基础资料维护的客户信息表，加载寄件网点下的所有客户信息，如果客户不存在则手动输入。表中保存客户的名称。自动带出联系人及联系人电话及地址信息。',
  CHANGE `sendertel` `sendertel` VARCHAR(60) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'senderTel#寄件联系人电话#可手动输入也可由寄件客户带出。',
  CHANGE `receivercustomer` `receivercustomer` VARCHAR(60) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'receiverCustomer#收件客户名称#关联基础资料维护的客户信息表，加载本网点定义的客户信息列表，如果客户不存在则手动输入。表中保存客户的名称。自动带出客户对应的收件联系人和联系人电话及地址信息。',
  CHANGE `receivertel` `receivertel` VARCHAR(60) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'receiverTel#收件联系人电话#可手动输入也可由收件客户带出。',
  CHANGE `subbackbillno` `subbackbillno` LONGTEXT NULL   COMMENT 'subbackbillno#子单号',
  CHANGE `state` `state` TINYINT(4) NULL   COMMENT 'state#运单状态#可选值：10-已入库，20-运输中，30-短驳中，40-配送中，50-已签收';
  
CREATE TABLE `cl_dms`.`pub_route`(  
  `routeid` INT(11) NOT NULL AUTO_INCREMENT COMMENT 'routeId#班次id',
  `routeno` VARCHAR(14) COMMENT 'routeNo#班次编号',
  `routename` VARCHAR(30) COMMENT 'routeName#班次名称',
  `tenantid` INT(11) COMMENT 'tenantId#租户ID',
  PRIMARY KEY (`routeid`)
);
  