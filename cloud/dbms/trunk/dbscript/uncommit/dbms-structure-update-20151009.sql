USE cl_dms;
ALTER TABLE `cl_dms`.`fin_goodspaymentcollect` ADD  INDEX `FK_ORDERNO` (`orderno`);
INSERT INTO `pub_weighingmethod` (`weighingmethodid`, `weighingmethodcode`, `weighingmethodname`, `remark`) VALUES('1','1','重量',NULL);
