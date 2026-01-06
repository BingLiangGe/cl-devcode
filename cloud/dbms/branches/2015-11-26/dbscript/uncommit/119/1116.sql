
ALTER TABLE `cl_dms`.`fin_accountsheet` CHANGE `senderid` `sendercode` VARCHAR(10) NULL   COMMENT 'senderCode#派件员';
ALTER TABLE `cl_dms`.`fin_goodspaymentcollect` CHANGE `dispatcher` `dispatcher` VARCHAR(11) NULL   COMMENT 'dispatcher#派件人编号';
ALTER TABLE `cl_dms`.`odr_troublepackage` CHANGE `booker` `booker` VARCHAR(11) NULL   COMMENT 'booker#登记人编号#staffcode';


ALTER TABLE `cl_dms`.`fin_accountsheet` CHANGE `scanner` `scanner` VARCHAR(14) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'scanner#扫描人';