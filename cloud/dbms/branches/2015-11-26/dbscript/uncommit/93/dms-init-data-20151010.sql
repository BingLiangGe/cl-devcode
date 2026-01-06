ALTER TABLE `cl_dms`.`scan_signbill` ADD COLUMN `operationdate`  DATETIME NULL COMMENT 'operationDate#操作时间';
ALTER TABLE `cl_dms`.`fin_accountsheet` ADD COLUMN `senderid` INT(11) NULL COMMENT 'senderid#派件员' AFTER `paygoodsmethod`;
