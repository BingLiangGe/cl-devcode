use cl_TTMS;


CREATE TABLE IF NOT EXISTS `cl_TTMS`.`pda_collectbill` (
  `collectbillid` INT NOT NULL AUTO_INCREMENT COMMENT 'collectBillId#揽件表主键',
  `tenantid` INT NOT NULL COMMENT 'tenantId#租户ID',
  `staffcode` VARCHAR(14) NOT NULL COMMENT 'staffCode#操作人员编号',
  `branchcode` VARCHAR(30) NOT NULL COMMENT 'branchCode#操作网点',
  `operationtime` DATETIME NOT NULL COMMENT 'operationTime#操作时间',
  `deviceno` VARCHAR(60) NOT NULL COMMENT 'deviceNo#设备编号',
  `billcode` VARCHAR(30) NOT NULL COMMENT 'billCode#运单号',
  `senderbranch` VARCHAR(30) NULL COMMENT 'senderBranch#寄件网点编号',
  `receiverbranch` VARCHAR(30) NULL COMMENT 'receiverBranch#目的网点编号',
  `receiverdestination` VARCHAR(30) NULL COMMENT 'receiverDestination#目的地编号',
  `sendercustomer` VARCHAR(30) NULL COMMENT 'senderCustomer#寄件客户',
  `sendercustomername` VARCHAR(60) NULL COMMENT 'senderCustomerName#寄件客户名称',
  `sender` VARCHAR(30) NULL COMMENT 'sender#寄件人',
  `sendertel` VARCHAR(60) NULL COMMENT 'senderTel#寄件联系人电话',
  `senderaddress` VARCHAR(200) NULL COMMENT 'senderAddress#寄件地址',
  `receivercustomer` VARCHAR(30) NULL COMMENT 'receiverCustomer#收件客户',
  `receivercustomername` VARCHAR(60) NULL COMMENT 'receiverCustomerName#收件客户名称',
  `receiver` VARCHAR(30) NULL COMMENT 'receiver#收件联系人',
  `receivertel` VARCHAR(60) NULL COMMENT 'receiverTel#收件联系人电话',
  `receiveraddress` VARCHAR(200) NULL COMMENT 'receiverAddress#收件地址',
  `goodsname` VARCHAR(200) NULL COMMENT '货物名称#goodsName',
  `packagetypeid` INT NULL COMMENT 'packageTypeId#包装类型ID',
  `quantity` INT NULL COMMENT 'quantity#总件数',
  `totalweight` DECIMAL(10,2) NULL COMMENT 'totalWeight#总重量',
  `totalvolume` DECIMAL(10,2) NULL COMMENT 'totalVolume#总体积',
  `insurance` DECIMAL(10,2) NULL COMMENT 'insurance#保费',
  `pickupmethodid` INT NULL COMMENT 'pickupMethodId#收货方式',
  `paymethodid` INT NULL COMMENT 'payMethodId#支付方式',
  `transporttypeid` INT NULL COMMENT 'transportTypeId#运输类型',
  `currency` INT NULL COMMENT 'currency#币种',
  `totalfreight` DECIMAL(10,2) NULL COMMENT 'totalFreight#总运费',
  `deliveryfee` DECIMAL(10,2) NULL COMMENT 'deliveryFee#派件费',
  `goodspayment` DECIMAL(10,2) NULL COMMENT 'goodsPayment#代收货款',
  `backbillno` VARCHAR(30) NULL COMMENT 'backBillNo#回单号',
  `waitfornotion` VARCHAR(45) NULL COMMENT 'waitforNotion#等通知放货',
  `remarks` VARCHAR(200) NULL COMMENT 'remarks#备注',
  `updatetime` DATETIME NULL COMMENT 'updateTime#上传时间',
  PRIMARY KEY (`collectbillid`))
ENGINE = InnoDB;


ALTER TABLE `cl_TTMS`.`pda_collectbill`
	ADD COLUMN `childbillcode` VARCHAR(200) NOT NULL COMMENT 'childBillCode#子单号' AFTER `billcode`;

		
ALTER TABLE cl_TTMS.pda_collectbill
	ADD COLUMN `settlementtypecode` VARCHAR(60) NULL DEFAULT NULL COMMENT 'settlementTypeCode#结算类型code#基础资料维护的结算类型' AFTER `updatetime`,
	ADD COLUMN `shippingmethodcode` VARCHAR(60) NULL DEFAULT NULL COMMENT 'shippingMethodCode#送货方式ID#基础资料维护的送货方式' AFTER `settlementtypecode`;
	


-- 修改TTMS PDA运单表结构
ALTER TABLE `cl_TTMS`.`pda_collectbill` 
DROP COLUMN `deliveryfee`,
CHANGE COLUMN `settlementtypecode` `settlementtypeid` INT(11) NULL DEFAULT NULL COMMENT 'settlementTypeId#结算类型Id#基础资料维护的结算类型' ,
CHANGE COLUMN `shippingmethodcode` `shippingmethodid` INT(11) NULL DEFAULT NULL COMMENT 'shippingMethodId#送货方式Id#基础资料维护的送货方式' ,
ADD COLUMN `goodsvalue` DECIMAL(10,2) NULL DEFAULT NULL COMMENT 'goodsValue#报价金额' AFTER `shippingmethodid`;


-- 更改cl_TTMS和cl_tms扫描表里扫描类型字段的备注信息，去除“07自提”保证备注的准确性。 
ALTER TABLE `cl_TTMS`.`pda_transitbill`
	CHANGE COLUMN `scantype` `scantype` CHAR(2) NOT NULL COMMENT 'scanType#02接货，03收货，04卸车，05装车，06送货，08问题件，09库存件，10回单收件，11回单发件，12回单返还' AFTER `status`;
	
