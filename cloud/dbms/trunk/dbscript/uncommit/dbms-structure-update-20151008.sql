use cl_dms;
drop table DROP TABLE IF EXISTS `pub_returntype`;
CREATE TABLE `pub_returntype` (
  `returntypeid` int(11) NOT NULL AUTO_INCREMENT COMMENT 'returntypeid#主键，自增长',
  `tenantid` int(11) DEFAULT NULL COMMENT 'tenantid#租户ID,对应租户表',
  `returntypecode` varchar(10) NOT NULL COMMENT 'returntypecode#退件编码',
  `returndesc` varchar(45) DEFAULT NULL COMMENT 'returndesc#退件原因描述',
  PRIMARY KEY (`returntypeid`),
  UNIQUE KEY `returntypecode_UNIQUE` (`returntypecode`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8 COMMENT='退件原因表';