
ALTER TABLE `cl_dms`.`fin_accountsheet` CHANGE `senderid` `sendercode` VARCHAR(10) NULL   COMMENT 'senderCode#派件员';
ALTER TABLE `cl_dms`.`fin_goodspaymentcollect` CHANGE `dispatcher` `dispatcher` VARCHAR(11) NULL   COMMENT 'dispatcher#派件人编号';
ALTER TABLE `cl_dms`.`odr_troublepackage` CHANGE `booker` `booker` VARCHAR(11) NULL   COMMENT 'booker#登记人编号#staffcode';
