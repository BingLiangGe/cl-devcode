use cl_dms;
ALTER TABLE `cl_dms`.`pub_fee`   CHANGE `feetype` `feetype` INT(11) NULL   COMMENT 'feeType#费用类型#可选值：1-应收； 2-应付';
ALTER TABLE `cl_dms`.`pub_fee`   CHANGE `stage` `stage` TINYINT(4) NULL   COMMENT 'stage#业务环节#可选值：1-订单 2-接货 3-运单 4-短驳 5-干线 6-中转 7-送货 8-自提', CHANGE `counttype` `counttype` VARCHAR(200) CHARSET utf8 COLLATE utf8_general_ci NULL   COMMENT 'countType#统计类型#手工输入';
